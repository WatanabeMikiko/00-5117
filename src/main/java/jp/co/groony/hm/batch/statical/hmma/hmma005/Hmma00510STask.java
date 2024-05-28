package jp.co.groony.hm.batch.statical.hmma.hmma005;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;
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

			//システム共通プロパティファイルのインスタンス生成
			HmProp hmProp = new HmProp();
			String server = hmProp.rPropStr(HmConst.HM_FQDN_NAME);

			for(StepSendMailMagazineDto stepSendMailMagazineDto : (List<StepSendMailMagazineDto>) stepSendMailMagazineDtoList){

				stepItemCd = stepSendMailMagazineDto.getStmgStepItemCd()-1;

				if(stepSendMailMagazineDto.isStmgOshiraseFlag()) {

					//対象顧客件数
					cnt = this.getTargetKokyakuCount(stepSendMailMagazineDto);

					clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]対象顧客件数：" + cnt + " [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );
					if (cnt == 0) {
						continue;
					}

					stepSendMailMagazineDto.setStmgSendDatetime(GrDate.getSysTimestamp());

					//今回宛先登録
					this.insertStepOshiraseDelivery(stepSendMailMagazineDto);

					//プッシュ通知を開くパラメータ
					String openParam = "steposhirase-" + stepSendMailMagazineDto.getCompanyCd() + "-" + stepSendMailMagazineDto.getStmgNo() + "-" + stepSendMailMagazineDto.getStmgSendDatetime().getTime();

					List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList = null;
					List<String> tokenList = null;
					HashMap<String, Object> pushResults = null;
					while (true) {

						kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectSteposhiraseByStmgNoStmgSendDatetime(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getStmgNo(), stepSendMailMagazineDto.getStmgSendDatetime(), offset, pushPageLimit);
						if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
							break;
						}
						//対象顧客トークンリスト
						tokenList = new ArrayList<String>();
						for (KokyakuLmappRegistrationDto dto : kokyakuLmappRegistrationDtoList) {
							tokenList.add(dto.getFcmToken());
						}

						//push通知
						pushResults = this.https_push(server, openParam, tokenList,
								stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd());

						Timestamp pushDate = GrDate.getSysTimestamp();

						//レスポンス
						if (pushResults != null) {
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

						} else {
							clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startSendStepOshirase]ステップメールLMお知らせpush レスポンス無し [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + " offset=" + offset + "]" );
						}

						offset += pushPageLimit;

						if (tokenList != null) tokenList.clear();
						tokenList = null;

						if (pushResults != null) pushResults.clear();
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
	 * @param stepSendMailMagazineDto
	 * @return
	 */
	private int getTargetKokyakuCount(StepSendMailMagazineDto stepSendMailMagazineDto){

		int cnt = 0;

		//ステップメール配信先作成
		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//誕生月ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay());

		} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//特定商品ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId());

		} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//新規来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 1);

		} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//2回目来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 2);

		} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//3回目来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 3);

		} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//4回目以降来店ステップメール
			cnt = this.stepOshiraseDeliveryDao.selectCntStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgStepDay(), 4);

		}

		return cnt;
	}

	/**
	 * ステップメール配信先の登録
	 *
	 * ※トランザクション
	 * @param stepSendMailMagazineDto
	 * @return
	 */
	private void insertStepOshiraseDelivery(StepSendMailMagazineDto stepSendMailMagazineDto){

		//ステップメール配信先作成
		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//誕生月ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgSendDatetime());

		} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//特定商品ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId(), stepSendMailMagazineDto.getStmgSendDatetime());

		} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//新規来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 1, stepSendMailMagazineDto.getStmgSendDatetime());

		} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//2回目来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 2, stepSendMailMagazineDto.getStmgSendDatetime());

		} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//3回目来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 3, stepSendMailMagazineDto.getStmgSendDatetime());

		} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

			//4回目以降来店ステップメール
			this.stepOshiraseDeliveryDao.insertStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
					stepSendMailMagazineDto.getStmgNo(), HmConst.BATCH_SYSTEM_USERID,
					stepSendMailMagazineDto.getStmgStepDay(), 4, stepSendMailMagazineDto.getStmgSendDatetime());
		}

	}


	/**
	 * push通知
	 *
	 * @param server
	 * @param openParam
	 * @param tokenList
	 * @param companyCd
	 * @param officeCd
	 * @return 処理結果。エラーが発生した場合は、nullを返す。
	 */
	private HashMap<String, Object> https_push (String server, String openParam,
			List<String> tokenList, Integer companyCd, Integer officeCd) {

		DefaultHttpClient httpclient = null;
		HttpPost post = null;
		HttpEntity entity = null;
		ParamMastDto paramMastDto;
		Map<String, Object> map = null;
		HashMap<String, Object> data_map;
		HttpResponse response = null;
		String strRequestJson = null;
		String buf = "";

		try {
			httpclient = new DefaultHttpClient();

			// java8サーバ
			paramMastDto = this.hmCommonLogic.getParam("firebase.message.send.url");
			post = new HttpPost(paramMastDto.getParamValue());
			post.setHeader("Content-Type", "application/json; charset=UTF-8");

			map = new HashMap<String, Object>();
			map.put("tokenList", tokenList);
			map.put("title", "Live Members お知らせ");
			map.put("body", "お知らせが公開されました");

            data_map = new HashMap<String, Object>();
			data_map.put("server", server);
			data_map.put("companyCd", companyCd.toString());
			data_map.put("officeCd", officeCd.toString());
			data_map.put("openParam", openParam);
			map.put("data", data_map);

			strRequestJson = JSON.encode(map);
			post.setEntity(new StringEntity(strRequestJson, ContentType.APPLICATION_JSON));

			response = httpclient.execute(post);
	        if(response.getStatusLine().getStatusCode() != 200 ){
				clog.error("[executeTask]LM お知らせpush タスクを終了します。HTTPステータスコード:"
						+ response.getStatusLine().getStatusCode());
			}

			entity = response.getEntity();
			if (entity != null) {
				buf = EntityUtils.toString(entity);
				EntityUtils.consume(entity);
				post.abort();
			}

		} catch (Exception e) {
			clog.error("[executeTask]LM お知らせpush タスクを終了します。", e);
			return null;
		} finally {
			httpclient.getConnectionManager().shutdown();
		}

		return JSON.decode( buf );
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
