package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersFCMトークン更新
 * @author shirokawa
 */
public class Hmms08516Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08516Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08516Logic hmms08516Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08516Page> prerender() throws Exception {

		try{
			// FCMトークン更新
			this.updateFcmToken();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * FCMトークン更新
	 */
	private void updateFcmToken() throws Exception {

		Integer retCd = RET_OK;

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

			if(!this.hmms08516Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new Exception("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			//顧客LiveMembersアプリ登録情報取得
			KokyakuLmappRegistrationDto kokyakuLmappRegistration = this.hmms08516Logic.getKokyakuLmappRegistration(companyCd, officeCd, kokyakuCd, appPassword);

			if(!HmConst.KOKYAKU_LMAPP_REGISTRATION_USE.equals(kokyakuLmappRegistration.getAppStatusKbn())) {
				throw new Exception("アプリ状態区分 利用中以外 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd + " appStatusKbn:" + kokyakuLmappRegistration.getAppStatusKbn());
			}

			//顧客LiveMembersアプリ登録情報更新
			this.hmms08516Logic.updateFcmTokenKokyakuLmappRegistration(kokyakuLmappRegistration, fcmToken, Integer.valueOf(kokyakuCd).toString());

		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
