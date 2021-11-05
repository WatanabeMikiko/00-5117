package jp.co.groony.hm.batch.dynamic.hmma.hmma090;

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
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.KokyakuLmappPushResultsDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.ReservationOshiraseOfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.KokyakuLmappPushResultsDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import net.arnx.jsonic.JSON;


/**
 * push通知 お知らせ
 *
 * @author ikemoto
*/
public class Hmma090M6DTask extends HmDTask{

	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma090M6DTask.class);

    /**
     * 会社コード（パラメータ）
     */
    private Integer pCompanyCd;

    /**
     * お知らせID（パラメータ）
     */
    private Integer pReservationOshiraseId;

    /**
     * キャンセルフラグ
     */
	private boolean cancelFlg;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

	/**
	 * LiveMembers お知らせ DAO
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * LiveMembers お知らせ 公開顧客 DAO
	 *
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * パラメータマスタ共通DAO
	 */
	public ParamMastDao paramMastDao;

	/**
	 * LiveMembers お知らせ 公開店舗
	 */
	public ReservationOshiraseOfficeDao reservationOshiraseOfficeDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果DAO
	 */
	public KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao;


	/**
	 * 予約ページ設定DAO
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma090M6DTask( String name ) {

		// スレッド名称を設定
		super(name);
	}


	/**
	 * タスクメイン処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]LM お知らせpush タスクを開始します。---------------------------------------------");

		//初期化
		cancelFlg = false;
		exceptionFlg = false;

		try {
			// タスク初期処理
			if( this.initProc() ) {

				// 会社コード（パラメータ）
				this.pCompanyCd = this.getDtParamInteger(1);
				// お知らせID（パラメータ）
				this.pReservationOshiraseId = this.getDtParamInteger(2);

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

				//プッシュ通知を開くパラメータ
				String openParam = "oshirase-" + this.pCompanyCd + "-" + this.pReservationOshiraseId;

				ReservationOshiraseDto reservationOshiraseDto = this.reservationOshiraseDao.selectById(this.pCompanyCd, this.pReservationOshiraseId);
				//公開範囲区分が店舗の場合、該当する店舗の顧客を公開顧客に入れる
				if("1".equals(reservationOshiraseDto.getRoRangeKbn())) {
					this.reservationOshiraseKokyakuDao.deleteByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId);
					this.reservationOshiraseKokyakuDao.insertByReservationOshiraseOffice(this.pCompanyCd, this.pReservationOshiraseId, HmConst.BATCH_SYSTEM_USERID, lmappMultiLogin);
				}

				List<Integer> officeCdList = new ArrayList<Integer>();
				if(lmappMultiLogin) {
					if("1".equals(reservationOshiraseDto.getRoRangeKbn())) {
						List<ReservationOshiraseOfficeDto> rooDtoList = this.reservationOshiraseOfficeDao.selectByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId, null);
						for(ReservationOshiraseOfficeDto rooDto : rooDtoList) {
							officeCdList.add(rooDto.getOfficeCd());
						}
					}else {
						officeCdList = this.reservationOshiraseKokyakuDao.selectLmappOfficeCdByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId);
					}
				}else {
					officeCdList.add(Integer.valueOf(0));
				}

				List<ReservationOshiraseKokyakuDto> reservationOshiraseKokyakuDtoList = null;
				List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList = null;
				List<String> tokenList = null;
				HashMap<String, Object> pushResults = null;
				ReservationTextManagementDto rtmDto = null;
				for(Integer officeCd : officeCdList) {

					rtmDto = reservationTextManagementDao.selectById(this.pCompanyCd, officeCd);
					if (rtmDto != null && !rtmDto.isPushOshiraseUpdateFlg()) {
						continue;
					}

					while (true) {

						if(lmappMultiLogin) {
							kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectUseByOfficeCdOshiraseId(this.pCompanyCd, officeCd, this.pReservationOshiraseId, offset, pushPageLimit);
							if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
								break;
							}
							//対象顧客トークンリスト
							tokenList = new ArrayList<String>();
							for (KokyakuLmappRegistrationDto klrDto : kokyakuLmappRegistrationDtoList) {
								tokenList.add(klrDto.getFcmToken());
							}
						}else {
							reservationOshiraseKokyakuDtoList = this.reservationOshiraseKokyakuDao.selectTokenByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId, offset, pushPageLimit);
							if (reservationOshiraseKokyakuDtoList == null || reservationOshiraseKokyakuDtoList.size() == 0) {
								break;
							}

							//対象顧客トークンリスト
		                    tokenList = new ArrayList<String>();
							for (ReservationOshiraseKokyakuDto dto : reservationOshiraseKokyakuDtoList) {
								tokenList.add(dto.getFcmToken());
							}
						}

						//push通知
						pushResults = this.https_push(lmappMultiLogin, pushAuthorization, server, this.pCompanyCd,officeCd, openParam, tokenList);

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
										clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果件数不一致 [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
									}
								} else {
									clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果無し [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
								}
							}else {
								//処理件数が一致
								if (String.valueOf(tokenList.size()).equals(String.valueOf(pushResults.get("success")))) {

									@SuppressWarnings("unchecked")
									List<HashMap<String, Object>> resultsList = (List<HashMap<String, Object>>)pushResults.get("results");
									if (resultsList != null && resultsList.size() > 0) {

										if (resultsList.size() == tokenList.size()) {

											//処理結果更新
											this.updatePushResults(reservationOshiraseKokyakuDtoList, resultsList, pushDate);

										} else {
											clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果件数不一致 [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
										}
									} else {
										clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果無し [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
									}
								} else {
									clog.warn("[executeTask]LM お知らせpush レスポンス 処理件数が不一致 [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
								}
							}

						} else {
							clog.warn("[executeTask]LM お知らせpush レスポンス無し [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
						}

						offset += pushPageLimit;

						tokenList.clear();
						tokenList = null;

						pushResults.clear();
						pushResults = null;

						Thread.sleep(100);
					}
				}

			} else {
				this.cancelFlg = true;
			}

		} catch( Exception e ) {
			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生[会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId + "]");
			this.exceptionFlg = true;

		} finally {
			try{
				// タスク終了処理
				this.endProc();
			} catch( Exception e ) {
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生[会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId + "]");
				this.exceptionFlg = true;
			}

			if( this.exceptionFlg ) {
				clog.error("[executeTask]LM お知らせpush タスクを終了します。（予期しない例外）--------------------------");
			} else if( this.cancelFlg ) {
				clog.warn("[executeTask]LM お知らせpush タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]LM お知らせpush タスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
	}

	/**
	 * push通知
	 *
	 * @param authorization
	 * @param tokenList
	 * @return
	 */
	private HashMap<String, Object> https_push (boolean lmappMultiLogin, String authorization, String server, Integer companyCd, Integer officeCd, String openParam, List<String> tokenList) {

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
            //uc.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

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
	 *
	 * @param reservationOshiraseKokyakuDtoList
	 * @param resultsList
	 * @param pushDate
	 * @throws InterruptedException
	 */
	public void updatePushResults(List<ReservationOshiraseKokyakuDto> reservationOshiraseKokyakuDtoList, List<HashMap<String, Object>> resultsList, Timestamp pushDate) throws InterruptedException {

		ReservationOshiraseKokyakuDto dto = null;
		HashMap<String, Object> results = null;
		for (int i = 0; i < resultsList.size(); i++) {
			dto = reservationOshiraseKokyakuDtoList.get(i);
			results = resultsList.get(i);

			this.reservationOshiraseKokyakuDao.updatePushResults(
					this.pCompanyCd, this.pReservationOshiraseId, dto.getKokyakuCd(), results.toString(), pushDate);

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
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（のため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException {

		// タスクパラメータ１の会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(1);

		clog.info("[initProc]LM お知らせpush タスク初期処理完了[会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId + "]" );

		return true;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){


		clog.info("[endProc]お知らせpush タスク終了処理完了[会社CD:" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId + "]" );

		return;
	}

}