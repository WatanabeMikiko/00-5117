package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;

import org.apache.log4j.Logger;

/**
 * android POS 同期処理（下り・伝送） ページクラス
 * @author shirokawa
 */
public class Hmms08009Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08009Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08009Logic hmms08009Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08009Page> prerender() throws Exception {
		
		try{
			// 同期処理（下り）伝送
			this.outPutSyncDownJson();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * 同期処理（下り）伝送
	 */
	private void outPutSyncDownJson() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、テーブル名を取得
		final String tableName = this.request.getParameter( "tableName" );
		// requestパラメータより、同期モードを取得
		final String syncModeKbn = this.request.getParameter( "syncModeKbn" );
		// requestパラメータより、同期回数を取得
		final Integer syncCount = Integer.valueOf( this.request.getParameter( "syncCount" ) );
		
		//同期処理（下り・開始処理）を行いPOS端末に返すデータを取得。
		String ret = null;
		try {
			ret = this.hmms08009Logic.createJsonData(companyCd, officeCd, termId, tableName, syncModeKbn, syncCount);
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}
		
		// 同期対象データ出力。
		this.responseWrite( ret );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08009(android POS 同期処理（下り・伝送）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
