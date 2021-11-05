package jp.co.groony.hm.batch.statical.hmma.hmma005;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuLmappPushResultsDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.StepOshiraseDeliveryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dto.KokyakuLmappPushResultsDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.StepOshiraseDeliveryDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import net.arnx.jsonic.JSON;

/**
 * ステップメール LiveMembersお知らせ共通
 * @author shirokawa
 */
public abstract class Hmma00510STask extends HmSTask {

	protected static Logger clog = Logger.getLogger(Hmma00510STask.class);

	private String[] stepItemNameArray = {"誕生月メールLiveMembersお知らせ", "特定商品購入後メールLiveMembersお知らせ", "新規来店後メールLiveMembersお知らせ", "2回目来店後メールLiveMembersお知らせ", "3回目来店後メールLiveMembersお知らせ", "4回目以降来店後メールLiveMembersお知らせ"};
	private Integer stepItemCd;

	/**
	 * ステップメールTBL DAO
	 */
	protected StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール LiveMembersお知らせ配信DAO
	 */
	protected StepOshiraseDeliveryDao stepOshiraseDeliveryDao;

	/**
	 * パラメータマスタ共通DAO
	 */
	protected ParamMastDao paramMastDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	protected KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果DAO
	 */
	protected KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao;

	/**
	 * Hmサブシステム共通ロジック
	 */
	protected HmCommonLogic hmCommonLogic;

	/**
	 * バッチ処理の実行
	 * ※子クラスで実装する
	 */
	public void executeTask() throws Exception {}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	protected void startSendStepOshirase(List<StepSendMailMagazineDto> stepSendMailMagazineDtoList){

		try {

			int cnt = 0;

			ParamMastDto paramMastDto = null;

			//1回のpush通知で送る顧客数
			int pushPageLimit = 100;
			int offset = 0;
			paramMastDto = this.paramMastDao.selectById("push.page.limit");
			if (paramMastDto != null && paramMastDto.getParamValue() != null) {
				pushPageLimit = Integer.parseInt(paramMastDto.getParamValue());
			}

			//push通知 Authorization
			String pushAuthorization = "key=aaaa2zhvoxi:apa91bf-kvwnjrzbsgig6lt2wvc8-0lvy6phv3syjgzfojfy7rd8zd6qp9u6monw2lk6b1k49fyxyv382xcybru2yf8kgbttjsuwf7crsbsh9mki35en8k5nms_gxl6rsj4g_hvlbp3g";
			paramMastDto = this.paramMastDao.selectById("push.authorization");
			if (paramMastDto != null && paramMastDto.getParamValue() != null) {
				pushAuthorization = paramMastDto.getParamValue();
			}

			//LiveMembersアプリ マルチログイン
			boolean lmappMultiLogin = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_LMAPP_MULTI_LOGIN));

			//システム共通プロパティファイルのインスタンス生成
			HmProp hmProp = new HmProp();
			String server = hmProp.rPropStr(HmConst.HM_FQDN_NAME);

			for(StepSendMailMagazineDto stepSendMailMagazineDto : (List<StepSendMailMagazineDto>) stepSendMailMagazineDtoList){

				stepItemCd = stepSendMailMagazineDto.getStmgStepItemCd()-1;

				if(stepSendMailMagazineDto.isStmgOshiraseFlag()) {

					//対象顧客件数
					cnt = this.getTargetKokyakuCount(stepSendMailMagazineDto, lmappMultiLogin);

					clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]対象顧客件数：" + cnt + " [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );
					if (cnt == 0) {
						continue;
					}

					stepSendMailMagazineDto.setStmgSendDatetime(GrDate.getSysTimestamp());

					//今回宛先登録
					this.insertStepOshiraseDelivery(stepSendMailMagazineDto, lmappMultiLogin);

					//プッシュ通知を開くパラメータ
					String openParam = "steposhirase-" + stepSendMailMagazineDto.getCompanyCd() + "-" + stepSendMailMagazineDto.getStmgNo() + "-" + stepSendMailMagazineDto.getStmgSendDatetime().getTime();

					List<StepOshiraseDeliveryDto> stepOshiraseDeliveryDtoList = null;
					List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList = null;
					List<String> tokenList = null;
					HashMap<String, Object> pushResults = null;
					while (true) {

						if(lmappMultiLogin) {
							kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectSteposhiraseByStmgNoStmgSendDatetime(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getStmgNo(), stepSendMailMagazineDto.getStmgSendDatetime(), offset, pushPageLimit);
							if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
								break;
							}
							//対象顧客トークンリスト
							tokenList = new ArrayList<String>();
							for (KokyakuLmappRegistrationDto dto : kokyakuLmappRegistrationDtoList) {
								tokenList.add(dto.getFcmToken());
							}
						}else {
							stepOshiraseDeliveryDtoList = this.stepOshiraseDeliveryDao.selectByStmgNoStmgSendDatetime(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getStmgNo(), stepSendMailMagazineDto.getStmgSendDatetime(), offset, pushPageLimit);
							if (stepOshiraseDeliveryDtoList == null || stepOshiraseDeliveryDtoList.size() == 0) {
								break;
							}
							//対象顧客トークンリスト
							tokenList = new ArrayList<String>();
							for (StepOshiraseDeliveryDto dto : stepOshiraseDeliveryDtoList) {
								tokenList.add(dto.getFcmToken());
							}
						}

						//push通知
						pushResults = this.https_push(lmappMultiLogin, pushAuthorization, server, openParam, tokenList, stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(), stepSendMailMagazineDto.getStmgNo(), stepSendMailMagazineDto.getStmgSendDatetime());

						Timestamp pushDate = GrDate.getSysTimestamp();

						//レスポンス
						if (pushResults != null) {
							if(lmappMultiLogin) {
								@SuppressWarnings("unchecked")
								List<HashMap<String, Object>> resultsList = (List<HashMap<String, Object>>)pushResults.get("results");
								if (resultsList != null && resultsList.size() > 0) {

									if (resultsList.size() == tokenList.size()) {

										//処理結果更新
										this.insertPushResults(kokyakuLmappRegistrationDtoList, resultsList, openParam, pushDate);

									} else {
										clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス 個別処理結果件数不一致 [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
									}
								} else {
									clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス 個別処理結果無し [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
								}
							}else {
								//処理件数が一致
								if (String.valueOf(tokenList.size()).equals(String.valueOf(pushResults.get("success")))) {

									@SuppressWarnings("unchecked")
									List<HashMap<String, Object>> resultsList = (List<HashMap<String, Object>>)pushResults.get("results");
									if (resultsList != null && resultsList.size() > 0) {

										if (resultsList.size() == tokenList.size()) {

											//処理結果更新
											this.updatePushResults(stepOshiraseDeliveryDtoList, resultsList, pushDate);

										} else {
											clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス 個別処理結果件数不一致 [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
										}
									} else {
										clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス 個別処理結果無し [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
									}
								} else {
									clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス 処理件数が不一致 [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
								}
							}

						} else {
							clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス無し [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
						}

						offset += pushPageLimit;

						tokenList.clear();
						tokenList = null;

						pushResults.clear();
						pushResults = null;

						Thread.sleep(100);
					}

					try{
						Thread.sleep(500);
					}catch(InterruptedException e){}

				}else {
					clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]お知らせ無効によりスキップ [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );
				}

			}

		} catch (Exception e) {
			this.exceptionPrint(e);
		}
	}

	/**
	 * 対象顧客件数の取得
	 *
	 */
	private int getTargetKokyakuCount(StepSendMailMagazineDto stepSendMailMagazineDto, boolean lmappMultiLogin){

		int cnt = 0;

		//ステップメール配信先作成
		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//誕生月ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//特定商品ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//新規来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 1, lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//2回目来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 2, lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//3回目来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 3, lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//4回目以降来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 4, lmappMultiLogin);

		}

		return cnt;
	}

	/**
	 * ステップメール配信先の登録
	 *
	 * ※トランザクション
	 */
	private void insertStepOshiraseDelivery(StepSendMailMagazineDto stepSendMailMagazineDto, boolean lmappMultiLogin){

		//ステップメール配信先作成
		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//誕生月ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//特定商品ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId(), stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//新規来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 1, stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//2回目来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 2, stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//3回目来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 3, stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);

		} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//4回目以降来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 4, stepSendMailMagazineDto.getStmgSendDatetime(), lmappMultiLogin);
		}

	}


	/**
	 * push通知
	 *
	 * @param authorization
	 * @param tokenList
	 * @return
	 */
	private HashMap<String, Object> https_push (boolean lmappMultiLogin, String authorization, String server, String openParam, List<String> tokenList, Integer companyCd, Integer officeCd, Integer stmgNo, Timestamp stmgSendDatetime) {

		String buf = "";

		String urlString = "https://fcm.googleapis.com/fcm/send";
		try {
			HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {
				@Override
				public boolean verify(String hostname, SSLSession session) {
					return true;
				}
			});
			URL url = new URL(urlString);
			URLConnection uc = url.openConnection();
			uc.setDoOutput(true);//POST可能にする

			uc.setRequestProperty("Authorization", authorization);// ヘッダを設定
			uc.setRequestProperty("Content-Type", "application/json");// ヘッダを設定

			OutputStream os = uc.getOutputStream();//POST用のOutputStreamを取得

			HashMap<String, Object> map = new HashMap<String, Object>();

			//顧客リスト
			map.put("registration_ids", (String[])tokenList.toArray(new String[0]));
			map.put("content_available", true);
			map.put("priority", "high");

			//push内容
			HashMap<String, Object> notification_map = new HashMap<String, Object>();
			notification_map.put("title", "Live Members お知らせ");
			notification_map.put("body", "お知らせが公開されました。");
			notification_map.put("sound", "default");
			map.put("notification", notification_map);

			HashMap<String, Object> data_map = new HashMap<String, Object>();
			if(lmappMultiLogin) {
				data_map.put("server", server);
				data_map.put("companyCd", companyCd);
				data_map.put("officeCd", officeCd);
			}
			data_map.put("openParam", openParam);
			map.put("data", data_map);

			PrintStream ps = new PrintStream(os, false, "UTF-8");
			ps.print(JSON.encode( map ));//データをPOSTする
			ps.close();

			InputStream is = uc.getInputStream();//POSTした結果を取得
			BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			String s = "";
			while ((s = reader.readLine()) != null) {
				buf += s;
			}
			reader.close();

		} catch (MalformedURLException e) {
			clog.error("[executeTask]LM お知らせpush タスクを終了します。（Invalid URL format: " + urlString);

		} catch (IOException e) {
			clog.error("[executeTask]LM お知らせpush タスクを終了します。（Can't connect to " + urlString);
		}

		return JSON.decode( buf );
	}

	/**
	 * 処理結果更新
	 * @param stepOshiraseDeliveryDtoList
	 * @param resultsList
	 * @param pushDate
	 * @throws InterruptedException
	 */
	public void updatePushResults(List<StepOshiraseDeliveryDto> stepOshiraseDeliveryDtoList, List<HashMap<String, Object>> resultsList, Timestamp pushDate) throws InterruptedException {

		StepOshiraseDeliveryDto dto = null;
		HashMap<String, Object> results = null;
		for (int i = 0; i < resultsList.size(); i++) {
			dto = stepOshiraseDeliveryDtoList.get(i);
			results = resultsList.get(i);

			this.stepOshiraseDeliveryDao.updatePushResults(
					dto.getCompanyCd(), dto.getStmgNo(), dto.getStmgSendDatetime(), dto.getKokyakuCd(), results.toString(), pushDate);

			Thread.sleep(10);
		}
	}

	/**
	 * 処理結果記録（マルチログイン対応後）
	 * @param kokyakuLmappRegistrationDtoList
	 * @param resultsList
	 * @param openParam
	 * @param pushDate
	 * @throws InterruptedException
	 */
	public void insertPushResults(List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList, List<HashMap<String, Object>> resultsList, String openParam, Timestamp pushDate) throws InterruptedException {

		KokyakuLmappRegistrationDto dto = null;
		HashMap<String, Object> results = null;
		for (int i = 0; i < resultsList.size(); i++) {
			dto = kokyakuLmappRegistrationDtoList.get(i);
			results = resultsList.get(i);

			KokyakuLmappPushResultsDto resultsDto = new KokyakuLmappPushResultsDto();
			resultsDto.setCompanyCd(dto.getCompanyCd());
			resultsDto.setOfficeCd(dto.getOfficeCd());
			resultsDto.setKokyakuCd(dto.getKokyakuCd());
			resultsDto.setAppPassword(dto.getAppPassword());
			resultsDto.setPushOpenParam(openParam);
			resultsDto.setPushResults(results.toString());
			resultsDto.setPushDate(pushDate);
			resultsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			resultsDto.setRegDate(GrDate.getSysTimestamp());
			resultsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			resultsDto.setTimestamp(GrDate.getSysTimestamp());

			this.kokyakuLmappPushResultsDao.insert(resultsDto);

			Thread.sleep(10);
		}
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
					elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}

	/**
	 * @param stepSendMailMagazineDao セットする stepSendMailMagazineDao
	 */
	public void setStepSendMailMagazineDao(
			StepSendMailMagazineDao stepSendMailMagazineDao) {
		this.stepSendMailMagazineDao = stepSendMailMagazineDao;
	}

	/**
	 * @param stepOshiraseDeliveryDao セットする stepOshiraseDeliveryDao
	 */
	public void setStepOshiraseDeliveryDao(StepOshiraseDeliveryDao stepOshiraseDeliveryDao) {
		this.stepOshiraseDeliveryDao = stepOshiraseDeliveryDao;
	}

	/**
	 * @param paramMastDao セットする paramMastDao
	 */
	public void setParamMastDao(ParamMastDao paramMastDao) {
		this.paramMastDao = paramMastDao;
	}

	/**
	 * @param kokyakuLmappRegistrationDao セットする kokyakuLmappRegistrationDao
	 */
	public void setKokyakuLmappRegistrationDao(KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao) {
		this.kokyakuLmappRegistrationDao = kokyakuLmappRegistrationDao;
	}

	/**
	 * @param kokyakuLmappPushResultsDao セットする kokyakuLmappPushResultsDao
	 */
	public void setKokyakuLmappPushResultsDao(KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao) {
		this.kokyakuLmappPushResultsDao = kokyakuLmappPushResultsDao;
	}

	/**
	 * @param hmCommonLogic セットする hmCommonLogic
	 */
	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}

}
