/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;

import org.apache.log4j.Logger;




/**
 * android POS 同期処理（最終同期日時更新） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08006Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08006Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08006Logic hmms08006Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08006Page> prerender() throws Exception {
		
		try{
			// 最終同期日時更新処理
			this.updateSyncDate();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * 最終同期日時更新処理
	 */
	private void updateSyncDate() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		
		//開始ログ
		logger.debug("hmms08006(android POS 同期処理（最終同期日時更新）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// POS端末のデータを反映。
		String status;
		try {
			this.hmms08006Logic.txSyncDate( companyCd, officeCd, termId );
			status = HmSyncConst.SRV_COMMIT_STATUS_COMP;
		} catch( Exception e ) {
			status = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
		}

		// 処理結果出力。
		this.responseWrite( status );

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08006(android POS 同期処理（最終同期日時更新）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
