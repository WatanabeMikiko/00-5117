package jp.co.groony.hm.web.hmms.hmms085;

import org.apache.log4j.Logger;

/**
 * LiveMembersアプリ用本人認証
 * @author shirokawa
 */
public class Hmms08501Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08501Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08501Logic hmms08501Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08501Page> prerender() throws Exception {

		try{
			// 本人認証処理
			this.authentication();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 本人認証処理
	 */
	private void authentication() throws Exception {

//		if(this.isLmappMultiLogin()) {
//			throw new Exception("LiveMembersアプリ マルチログイン対応後");
//		}

		// requestパラメータより、顧客コードを取得。
		Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );
		// requestパラメータより、本人認証を取得。
		String authentication = this.request.getParameter( "authentication" );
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

		boolean authenticationSuccess = this.hmms08501Logic.authentication(kokyakuCd, authentication, kyaPass, officeCd, fcmToken);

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
