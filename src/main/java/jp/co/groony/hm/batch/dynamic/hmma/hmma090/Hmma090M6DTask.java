package jp.co.groony.hm.batch.dynamic.hmma.hmma090;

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

				//システム共通プロパティファイルのインスタンス生成
				HmProp hmProp = new HmProp();
				String server = hmProp.rPropStr(HmConst.HM_FQDN_NAME);

				//プッシュ通知を開くパラメータ
				String openParam = "oshirase-" + this.pCompanyCd + "-" + this.pReservationOshiraseId;

				ReservationOshiraseDto reservationOshiraseDto = this.reservationOshiraseDao.selectById(this.pCompanyCd, this.pReservationOshiraseId);
				//公開範囲区分が店舗の場合、該当する店舗の顧客を公開顧客に入れる
				if("1".equals(reservationOshiraseDto.getRoRangeKbn())) {
					this.reservationOshiraseKokyakuDao.deleteByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId);
					this.reservationOshiraseKokyakuDao.insertByReservationOshiraseOffice(this.pCompanyCd, this.pReservationOshiraseId, HmConst.BATCH_SYSTEM_USERID);
				}

				List<Integer> officeCdList = new ArrayList<Integer>();
				if("1".equals(reservationOshiraseDto.getRoRangeKbn())) {
					List<ReservationOshiraseOfficeDto> rooDtoList = this.reservationOshiraseOfficeDao.selectByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId, null);
					for(ReservationOshiraseOfficeDto rooDto : rooDtoList) {
						officeCdList.add(rooDto.getOfficeCd());
					}
				}else {
					officeCdList = this.reservationOshiraseKokyakuDao.selectLmappOfficeCdByOshiraseId(this.pCompanyCd, this.pReservationOshiraseId);
				}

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

						kokyakuLmappRegistrationDtoList = this.kokyakuLmappRegistrationDao.selectUseByOfficeCdOshiraseId(this.pCompanyCd, officeCd, this.pReservationOshiraseId, offset, pushPageLimit);
						if(kokyakuLmappRegistrationDtoList == null || kokyakuLmappRegistrationDtoList.size() == 0) {
							break;
						}
						//対象顧客トークンリスト
						tokenList = new ArrayList<String>();
						for (KokyakuLmappRegistrationDto klrDto : kokyakuLmappRegistrationDtoList) {
							tokenList.add(klrDto.getFcmToken());
						}

						//push通知
						pushResults = this.https_push(server, this.pCompanyCd,officeCd, openParam, tokenList);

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
									clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果件数不一致 [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
								}
							} else {
								clog.warn("[executeTask]LM お知らせpush レスポンス 個別処理結果無し [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
							}

						} else {
							clog.warn("[executeTask]LM お知らせpush レスポンス無し [会社CD=" + this.pCompanyCd + " お知らせ=" + this.pReservationOshiraseId  + " offset=" + offset + "]");
						}

						offset += pushPageLimit;

						if (tokenList != null) tokenList.clear();
						tokenList = null;

						if (pushResults != null) pushResults.clear();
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
	 * @param server
	 * @param companyCd
	 * @param officeCd
	 * @param openParam
	 * @param tokenList
	 * @return 処理結果。エラーが発生した場合は、nullを返す。
	 */
	private HashMap<String, Object> https_push (String server, Integer companyCd, Integer officeCd, String openParam,
			List<String> tokenList) {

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