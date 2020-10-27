/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.util.List;

import jp.co.groony.hm.HmSyncConst;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;



/**
 * android POS 同期処理（下り - param_mast取得） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08005Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08005Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08005Logic hmms08005Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08005Page> prerender() throws Exception {
		
		try{
			// JSONデータ出力処理
			this.outPutJsonData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * JSONデータ出力処理
	 */
	private void outPutJsonData() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、対象のparam_cdリストを取得。
		final String paramCdList = this.request.getParameter( "paramCdList" );
		final List<String> list = JSON.decode( paramCdList );
		
		//開始ログ
		logger.debug("hmms08005(android POS 同期処理（下り - param_mast取得）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// POS端末に反映する対象データを取得。
		String ret = null;
		try {
			ret = this.hmms08005Logic.createJsonData( list );
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}
		
		// 同期対象データ出力。
		this.responseWrite( ret );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08005(android POS 同期処理（下り - param_mast取得）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
