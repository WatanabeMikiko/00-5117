package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers店舗情報取得
 * @author shirokawa
 */
public class Hmms08513Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08513Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08513Logic hmms08513Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08513Page> prerender() throws Exception {

		try{
			// 店舗情報取得
			this.officeInfo();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 店舗情報取得
	 */
	private void officeInfo() throws Exception {

		Integer retCd = RET_OK;

		String officeImgUrl = null;
		String officeName = null;
		String officeMoyoriEki = null;
		Boolean pointActiveFlg = null;
		String kyaName = null;
		Integer kyaPoint = null;
		Long lastVisit = null;
		Integer reservationCount = null;

		//オリーブスパカスタマイズ用
		String prefectures = null;
		String geocode = null;

		try {

			if(!this.isLmappMultiLogin()) {
				throw new Exception("LiveMembersアプリ リリース前");
			}

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、アプリ用パスワードを取得。
			String appPassword = this.request.getParameter( "appPassword" );
			// requestパラメータより、Firebase Cloud Messagingの更新トークンを取得。
			String fcmToken = this.request.getParameter( "fcmToken" );

			//入力チェック
			OfficeDto office = this.hmms08513Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new Exception("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			KokyakuDto kokyaku = this.hmms08513Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08513Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(!this.hmms08513Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				retCd = RET_WARN1;
			} else if(kokyakuLmappRegistration == null) {
				retCd = RET_INFO3;
			} else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				retCd = RET_INFO1;
			} else if(HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				retCd = RET_INFO2;
			}

			ReservationTextManagementDto reservationTextManagement = this.hmms08513Logic.getReservationTextManagement(companyCd, officeCd);
			if(reservationTextManagement != null) {
				if(!GrStr.isBlank(reservationTextManagement.getSyoukaiEyeCatchingImgUrl())) {
					officeImgUrl = reservationTextManagement.getSyoukaiEyeCatchingImgUrl();
				}else {
					officeImgUrl = "";
				}
				if(!GrStr.isBlank(reservationTextManagement.getOfName())) {
					officeName = reservationTextManagement.getOfName();
				}else {
					officeName = "";
				}
				if(!GrStr.isBlank(reservationTextManagement.getSyoukaiMoyoriEkiText())) {
					officeMoyoriEki = reservationTextManagement.getSyoukaiMoyoriEkiText();
				}else {
					officeMoyoriEki = "";
				}
			}else {
				officeImgUrl = "";
				officeName = "";
				officeMoyoriEki = "";
			}

			pointActiveFlg = this.hmms08513Logic.isPointActive(companyCd, officeCd);

			if(RET_OK == retCd) {

				//FCMトークンが入っていれば顧客LiveMembersアプリ登録情報に設定する
				if(!GrStr.isBlank(fcmToken)) {
					//Firebase Cloud Messaging トークン
					kokyakuLmappRegistration.setFcmToken(fcmToken);
				}
				//顧客LiveMembersアプリ登録情報更新
				this.hmms08513Logic.updateKokyakuLmappRegistration(kokyakuLmappRegistration, Integer.valueOf(kokyakuCd).toString());

				if(!GrStr.isBlank(kokyaku.getKyaName())) {
					kyaName = kokyaku.getKyaName();
				}else {
					kyaName = "";
				}
				if(kokyaku.getKyaPoint() != null) {
					kyaPoint = kokyaku.getKyaPoint();
				}else {
					kyaPoint = 0;
				}

				lastVisit = this.hmms08513Logic.getLastVisit(companyCd, officeCd, kokyaku.getKyaKaiinNo());
				reservationCount = this.hmms08513Logic.getCntReservation(companyCd, officeCd, kokyaku.getKyaKaiinNo());

				if(this.isCustomizeOlivespa(companyCd)) {
					prefectures = GrStr.convNull(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, office.getOfAddCd()), "東京都");
					geocode = reservationTextManagement.getGeocode();
				}

			}

		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(officeImgUrl != null)map.put("officeImgUrl", officeImgUrl);
		if(officeName != null)map.put("officeName", officeName);
		if(officeMoyoriEki != null)map.put("officeMoyoriEki", officeMoyoriEki);
		if(pointActiveFlg != null)map.put("pointActiveFlg", pointActiveFlg);
		if(kyaName != null)map.put("kyaName", kyaName);
		if(kyaPoint != null)map.put("kyaPoint", kyaPoint);
		if(lastVisit != null)map.put("lastVisit", lastVisit);
		if(reservationCount != null)map.put("reservationCount", reservationCount);
		if(prefectures != null)map.put("prefectures", prefectures);
		if(geocode != null)map.put("geocode", geocode);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
