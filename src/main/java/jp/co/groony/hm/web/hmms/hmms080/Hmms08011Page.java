package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;

import org.apache.log4j.Logger;

/**
 * android POS 同期処理（下り・一時テーブル作成確認） ページクラス
 * @author shirokawa
 */
public class Hmms08011Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08011Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08011Logic hmms08011Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08011Page> prerender() throws Exception {
		
		try{
			// 同期処理（下り）一時テーブル作成確認
			this.syncDownCheckTempTable();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * 同期処理（下り）一時テーブル作成確認
	 */
	private void syncDownCheckTempTable() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		
		//開始ログ
		logger.debug("hmms08011(android POS 同期処理（下り・一時テーブル作成確認）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		//同期処理（下り・一時テーブル作成確認）を行いPOS端末に返すデータを取得。
		String ret = null;
		try {
			ret = this.hmms08011Logic.checkTempTableSyncDown(companyCd, officeCd, termId);
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}
		
		// 同期対象データ出力。
		this.responseWrite( ret );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08011(android POS 同期処理（下り・一時テーブル作成確認）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
