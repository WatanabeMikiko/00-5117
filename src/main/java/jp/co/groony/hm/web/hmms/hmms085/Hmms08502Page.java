package jp.co.groony.hm.web.hmms.hmms085;

import org.apache.log4j.Logger;

/**
 * LiveMembersアプリ用パスワード認証
 * @author shirokawa
 */
public class Hmms08502Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08502Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08502Logic hmms08502Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08502Page> prerender() throws Exception {

		try{
			// ログイン認証処理
			this.loginAuthentication();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * ログイン認証処理
	 */
	private void loginAuthentication() throws Exception {

//		if(this.isLmappMultiLogin()) {
//			throw new Exception("LiveMembersアプリ マルチログイン対応後");
//		}

		// requestパラメータより、顧客コードを取得。
		Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
		// requestパラメータより、パスワードを取得。
		String kyaPass = this.request.getParameter( "kyaPass" );
		// requestパラメータより、店舗コードを取得。
		String officeCdStr = this.request.getParameter( "officeCd" );
		Integer officeCd = null;
		if(officeCdStr != null){
			officeCd = Integer.parseInt(officeCdStr);
		}
		// requestパラメータより、FCMトークンを取得。
		String fcmToken = this.request.getParameter( "fcmToken" );

		boolean authenticationSuccess = this.hmms08502Logic.loginAuthentication(kokyakuCd, kyaPass, officeCd, fcmToken);

		// POS端末のデータを反映。
		String status;
		if(authenticationSuccess){
			status = RETURN_CD_OK;
		}else{
			status = RETURN_CD_NG;
		}

		// 処理結果出力。
		this.responseWrite( status );

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

	}
}
