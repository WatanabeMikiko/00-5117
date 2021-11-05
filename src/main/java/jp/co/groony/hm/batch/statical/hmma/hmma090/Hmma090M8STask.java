package jp.co.groony.hm.batch.statical.hmma.hmma090;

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
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuLmappPushResultsDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLmappPushResultsDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LM予約リマインダ push通知 バッチ
 * @author ikemoto
 */
public abstract class Hmma090M8STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma090M8STask.class);

	/**
	 * 会社Dao
	 */
	public CompanyDao companyDao;

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * パラメータマスタ共通DAO
	 */
	public ParamMastDao paramMastDao;

	/**
	 * 予約ページ設定Dao
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果DAO
	 */
	public KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public HmCommonLogic hmCommonLogic;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			this.reserve_push();
		}catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * ダミーメソッド
	 * DBのトランザクションをautocommitにさせるため
	 *
	 */
	public void dummyProc(){

	}

	/**
	 * LM予約リマインダ
	 * @throws InterruptedException
	 *
	 */
	public void reserve_push() throws IOException, InterruptedException {
		clog.info("■■■■■LM予約リマインダ push通知 START■■■■■");

		ParamMastDto paramMastDto = null;

		//1回の予約取得件数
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

		List<ReservationDto> reservationDtoList = null;
		List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList = null;
		List<String> tokenList = null;
		HashMap<String, Object> pushResults = null;
		while (true) {

			reservationDtoList = this.reservationDao.selectReservationReminderPush(offset, pushPageLimit, lmappMultiLogin);
			if (reservationDtoList == null || reservationDtoList.size() == 0) {
				break;
			}

			for (ReservationDto dto : reservationDtoList) {

				if(lmappMultiLogin) {
					kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectUseByOfficeCdKokyakuCd(dto.getCompanyCd(), dto.getOfficeCd(), dto.getKokyakuCd());
					if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
						break;
					}
					//対象顧客トークンリスト
					tokenList = new ArrayList<String>();
					for (KokyakuLmappRegistrationDto klrDto : kokyakuLmappRegistrationDtoList) {
						tokenList.add(klrDto.getFcmToken());
					}
				}else {
					//対象顧客トークンリスト
					tokenList = new ArrayList<String>();
					tokenList.add(dto.getFcmToken());
				}

				//プッシュ通知を開くパラメータ
				String openParam = "reservation-" + dto.getCompanyCd() + "-" + dto.getOfficeCd() + "-" + dto.getTermId() + "-" + dto.getReservationCd();

    			//push通知
    			pushResults = this.https_push(lmappMultiLogin, pushAuthorization, server, openParam, dto, tokenList);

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
								clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果件数不一致 [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
							}
						} else {
							clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果無し [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
						}
					}else {
        				//処理件数が一致
        				if ("1".equals(String.valueOf(pushResults.get("success")))) {

        					List<HashMap<String, Object>> resultsList = (List<HashMap<String, Object>>)pushResults.get("results");
        					if (resultsList != null && resultsList.size() > 0) {

        						if (resultsList.size() == 1) {

        							//処理結果更新
        							this.reservationDao.updateReminderPushResults(dto.getCompanyCd(), dto.getOfficeCd(), dto.getTermId(), dto.getReservationCd(),
        									resultsList.get(0).toString(), pushDate);

        						} else {
        							clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果件数不一致 [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
        						}
        					} else {
        						clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果無し [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
        					}
        				} else {
        					clog.warn("[executeTask]LM 予約リマインダpush レスポンス 処理件数が不一致 [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
        				}
    				}

    			} else {
    				clog.warn("[executeTask]LM 予約リマインダpush レスポンス無し [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
    			}

    			pushResults.clear();
    			pushResults = null;

    			Thread.sleep(10);
			}

			offset += pushPageLimit;

		}

		clog.info("■■■■■LM予約リマインダ push通知 ■■■■■");
	}


	/**
	 * push通知
	 *
	 * @param authorization
	 * @param reservationDto
	 * @return
	 */
	private HashMap<String, Object> https_push (boolean lmappMultiLogin, String authorization, String server, String openParam, ReservationDto reservationDto, List<String> tokenList) {

		ReservationTextManagementDto reservationTextManagementDto = null;
        if (reservationDto != null) {
			reservationTextManagementDto = this.reservationTextManagementDao.selectById(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());
		}

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		if (reservationDto != null) {
			if (mailTenpoNameKbn != 1) {
				coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(reservationDto.getCompanyCd()), "");
			}
			ofName = GrStr.nullChanged(reservationDto.getOfName(), "");
		}

		shopName = ofName;
		switch (mailTenpoNameKbn) {
		//店舗名のみ
		case 1:
			break;
		//会社名 店舗名
		case 2:
			shopName = coKaiinSyaMei + " " + ofName;
			break;
		//会社名のみ
		case 3:
			shopName = coKaiinSyaMei;
			break;
		}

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

            //顧客
            //map.put("to", reservationDto.getFcmToken());
            map.put("registration_ids", (String[])tokenList.toArray(new String[0]));
            map.put("content_available", true);
            map.put("priority", "high");

            //push内容
            HashMap<String, Object> notification_map = new HashMap<String, Object>();
            notification_map.put("title", "Live Members 予約通知");

            String body = "";

            if (reservationDto != null) {
            	if (!GrStr.isBlank(shopName)) {
            		body += shopName + "の予約が";
            	} else {
            		body += "予約が";
            	}
            	if (reservationDto.getReservationStartTime() != null) {

            		body += " " + GrDate.timestampToStr( reservationDto.getReservationStartTime(), "yyyy/M/d HH:mm" ) + " に入っています。";
            	} else {
            		body += "入っています。";
            	}
            } else {
            	body = "予約が入っています";
            }

            notification_map.put("body", body);
            notification_map.put("sound", "default");
            map.put("notification", notification_map);

            HashMap<String, Object> data_map = new HashMap<String, Object>();
			if(lmappMultiLogin) {
				data_map.put("server", server);
				data_map.put("companyCd", reservationDto.getCompanyCd());
				data_map.put("officeCd", reservationDto.getOfficeCd());
				data_map.put("kokyakuCd", reservationDto.getKokyakuCd());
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
            clog.error("[executeTask]LM 予約リマインダpush タスクを終了します。（Invalid URL format: " + urlString);

        } catch (IOException e) {
            clog.error("[executeTask]LM 予約リマインダpush タスクを終了します。（Can't connect to " + urlString);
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
	 * 会員向け会社名 取得
	 *
	 * @param 会社コード
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	protected  String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}
}
