/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.util.LinkedHashMap;

import jp.co.groony.hm.HmSyncConst;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;



/**
 * android POS 同期処理（下り） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08001Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08001Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08001Logic hmms08001Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08001Page> prerender() throws Exception {
		
		// JSONデータ出力処理
		this.outPutJsonData();
		
		return null;
	}
	
	/**
	 * JSONデータ出力処理
	 */
	private void outPutJsonData() throws Exception {
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、対象のDBテーブル情報リストを取得。
		final String tableList = this.request.getParameter( "tableList" );
		final LinkedHashMap<String, String> tableInfoMap = JSON.decode( tableList );
		
		// POS端末に反映する対象データを取得。
		String ret = null;
		try {
			ret = this.hmms08001Logic.createJsonData( companyCd, officeCd, tableInfoMap );
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}
		
		
		// 同期対象データ出力。
		this.responseWrite( ret );
		
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}
}
