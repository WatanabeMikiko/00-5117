/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import org.apache.log4j.Logger;




/**
 * android POS 同期処理（recovery_sequence） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08003Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * レスポンスとして返すステータス　[エラー] 
	 */
	private final int STATUS_ERROR = -1;

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08003Logic hmms08003Logic;
	
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08003Page.class);

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08003Page> prerender() throws Exception {
		
		try{
			// シーケンスのカレント値を取得。
			this.getSequenceValue();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * シーケンスのカレント値を取得。
	 */
	private void getSequenceValue() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、対象のテーブル名を取得。
		final String tableName = this.request.getParameter( "tableName" );
		// requestパラメータより、対象のカラム名を取得。
		final String columnName = this.request.getParameter( "columnName" );
		
		//開始ログ
		logger.debug("hmms08003(android POS 同期処理（recovery_sequence）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// シーケンスのカレント値を取得。
		Integer ret = STATUS_ERROR;
		try {
			ret = this.hmms08003Logic.getSequenceValue( companyCd, officeCd, tableName, columnName );
			if( ret == null ) {
				ret = 0;
			}
		} catch( Exception e ) {
			ret = STATUS_ERROR;
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
		}
		
		// 同期対象データ出力。
		this.responseWrite( ret );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08003(android POS 同期処理（recovery_sequence）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
