package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersオリーブスパ用現在予約可能
 * @author shirokawa
 */
public class Hmms08552Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08552Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08552Logic hmms08552Logic;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

	/**
	 * 現在予約可能 予約可能
	 */
	private static final int RESERVABLE_OK = 0;
	/**
	 * 現在予約可能 予約不可
	 */
	private static final int RESERVABLE_NG = 1;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08552Page> prerender() throws Exception {

		try{
			// 現在予約可能
			this.reservable();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 現在予約可能
	 */
	private void reservable() throws Exception {

		Integer retCd = RET_OK;

		Integer companyCd = null;
		Integer reservable = null;

		try {

			// requestパラメータより、会社コードを取得。
			companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
			// requestパラメータより、アプリ用パスワードを取得。
			String appPassword = this.request.getParameter( "appPassword" );

			//入力チェック
			OfficeDto office = this.hmms08552Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new Exception("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			if(!this.isCustomizeOlivespa(companyCd)) {
				throw new Exception("オリーブスパカスタマイズが無効");
			}
			KokyakuDto kokyaku = this.hmms08552Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new Exception("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08552Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new Exception("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08552Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(kokyakuLmappRegistration == null) {
				throw new Exception("顧客LiveMembersアプリ登録情報なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				throw new Exception("アプリ状態区分 利用中以外 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " appStatusKbn:" + kokyakuLmappRegistration.getAppStatusKbn());
			}

			if(this.hmms08552Logic.reservable(companyCd, officeCd, kokyakuCd)) {
				reservable = RESERVABLE_OK;
			}else {
				reservable = RESERVABLE_NG;
			}

		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(reservable != null)map.put("reservable", reservable);

		if(this.isCustomizeHmma08552Log(companyCd)) {
			logger.info("hmms08552log" + "\n" + this.getParameterLog() + "\nresponse\nretCd:" + retCd + "\nreservable:" + reservable);
		}

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}

}
