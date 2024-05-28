package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.io.IOException;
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

		//システム共通プロパティファイルのインスタンス生成
		HmProp hmProp = new HmProp();
		String server = hmProp.rPropStr(HmConst.HM_FQDN_NAME);

		List<ReservationDto> reservationDtoList = null;
		List<KokyakuLmappRegistrationDto> kokyakuLmappRegistrationDtoList = null;
		List<String> tokenList = null;
		HashMap<String, Object> pushResults = null;
		while (true) {

			reservationDtoList = this.reservationDao.selectReservationReminderPush(offset, pushPageLimit);
			if (reservationDtoList == null || reservationDtoList.size() == 0) {
				break;
			}

			for (ReservationDto dto : reservationDtoList) {

				kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectUseByOfficeCdKokyakuCd(dto.getCompanyCd(), dto.getOfficeCd(), dto.getKokyakuCd());
				if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
					break;
				}
				//対象顧客トークンリスト
				tokenList = new ArrayList<String>();
				for (KokyakuLmappRegistrationDto klrDto : kokyakuLmappRegistrationDtoList) {
					tokenList.add(klrDto.getFcmToken());
				}

				//プッシュ通知を開くパラメータ
				String openParam = "reservation-" + dto.getCompanyCd() + "-" + dto.getOfficeCd() + "-" + dto.getTermId() + "-" + dto.getReservationCd();

    			//push通知
    			pushResults = this.https_push(server, openParam, dto, tokenList);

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
							clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果件数不一致 [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
						}
					} else {
						clog.warn("[executeTask]LM 予約リマインダpush レスポンス 個別処理結果無し [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
					}

    			} else {
    				clog.warn("[executeTask]LM 予約リマインダpush レスポンス無し [会社CD=" + dto.getCompanyCd() + " 店舗CD=" + dto.getOfficeCd()  + " 端末ID=" + dto.getTermId() + " 予約コード=" + dto.getReservationCd() + "]");
    			}

				if (pushResults != null) pushResults.clear();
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
	 * @param server
	 * @param openParam
	 * @param reservationDto
	 * @param tokenList
	 * @return 処理結果。エラーが発生した場合は、nullを返す。
	 */
	private HashMap<String, Object> https_push (String server, String openParam, ReservationDto reservationDto,
			List<String> tokenList) {

		ReservationTextManagementDto reservationTextManagementDto = null;
        if (reservationDto != null) {
			reservationTextManagementDto = this.reservationTextManagementDao.selectById(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd());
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
			map.put("title", "Live Members 予約通知");

			String body = "";

			if (reservationDto != null) {
				if (!GrStr.isBlank(shopName)) {
					body += shopName + "の予約が";
				} else {
					body += "予約が";
				}
				if (reservationDto.getReservationStartTime() != null) {

					body += " " + GrDate.timestampToStr( reservationDto.getReservationStartTime(),
							"yyyy/M/d HH:mm" ) + " に入っています。";
				} else {
					body += "入っています。";
				}
			} else {
				body = "予約が入っています";
			}
			map.put("body", body);

            data_map = new HashMap<String, Object>();
			data_map.put("server", server);
			data_map.put("companyCd", reservationDto.getCompanyCd().toString());
			data_map.put("officeCd", reservationDto.getOfficeCd().toString());
			data_map.put("kokyakuCd", reservationDto.getKokyakuCd().toString());
			data_map.put("openParam", openParam);
			map.put("data", data_map);

			strRequestJson = JSON.encode(map);
			post.setEntity(new StringEntity(strRequestJson, ContentType.APPLICATION_JSON));

			response = httpclient.execute(post);
	        if(response.getStatusLine().getStatusCode() != 200 ){
				clog.error("[executeTask]LM 予約リマインダpush タスクを終了します。HTTPステータスコード:"
						+ response.getStatusLine().getStatusCode());
			}

			entity = response.getEntity();
			if (entity != null) {
				buf = EntityUtils.toString(entity);
				EntityUtils.consume(entity);
				post.abort();
			}

		} catch (Exception e) {
			clog.error("[executeTask]LM 予約リマインダpush タスクを終了します。", e);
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
