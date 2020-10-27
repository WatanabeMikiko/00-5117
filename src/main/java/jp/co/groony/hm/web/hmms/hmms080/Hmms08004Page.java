/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;

import org.apache.log4j.Logger;





/**
 * android POS 同期処理（アプリケーションログ アップロード） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08004Page extends Hmms080Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08004Page.class);
		
/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08004Logic hmms08004Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08004Page> prerender() throws Exception {
		
		try{
			// アプリケーションログ アップロード
			this.appLogUpload();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * アプリケーションログ アップロード
	 * @throws Exception
	 */
	private void appLogUpload() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final String companyCd = this.request.getParameter( "companyCd" );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final String officeCd = this.request.getParameter( "officeCd" );
		// requestパラメータより、対象の端末番号を取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、対象のシステム日時文字列を取得。
		final String dateStr = this.request.getParameter( "dateStr" );
		// requestパラメータより、ログの内容を取得。
		final String log = this.request.getParameter( "log" );
		
		//開始ログ
		logger.debug("hmms08004(android POS 同期処理（アプリケーションログ アップロード）) 開始 " + this.getErrorTermInfo(Integer.valueOf( companyCd ),Integer.valueOf( officeCd ),termId));
		
		// アプリケーションログ アップロード
		String status;
		try {
			this.hmms08004Logic.appLogUpload( companyCd, officeCd, termId, dateStr, log );
			status = HmSyncConst.LOG_UPLOAD_STATUS_COMP;
		} catch( Exception e ) {
			status = HmSyncConst.LOG_UPLOAD_STATUS_ERROR;
			logger.error( this.getErrorInfo( e, Integer.valueOf( companyCd ), Integer.valueOf( officeCd ), termId ) );
		}
		
		// 処理結果出力。
		this.responseWrite( status );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08004(android POS 同期処理（アプリケーションログ アップロード）) 完了 " + this.getErrorTermInfo(Integer.valueOf( companyCd ),Integer.valueOf( officeCd ),termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
