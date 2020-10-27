package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembers予約一覧
 * @author shirokawa
 */
public class Hmms08515Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08515Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08515Logic hmms08515Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08515Page> prerender() throws Exception {

		try{
			// 予約一覧
			this.reservationList();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 予約一覧
	 */
	private void reservationList() throws Exception {

		Integer retCd = RET_OK;

		ArrayList<HashMap<String, Object>> reservationList = null;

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

			if(!this.hmms08515Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new Exception("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08515Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				throw new Exception("アプリ状態区分 利用中以外 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " appStatusKbn:" + kokyakuLmappRegistration.getAppStatusKbn());
			}

			//予約一覧取得
			reservationList = this.hmms08515Logic.getReservationList(companyCd, officeCd, kokyakuCd);

		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(reservationList != null)map.put("reservationList", reservationList);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
