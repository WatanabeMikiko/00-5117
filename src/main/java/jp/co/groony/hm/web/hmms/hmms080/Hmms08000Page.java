/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.util.LinkedHashMap;
import java.util.List;

import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.hm.dto.PosSyncDataDto;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;




/**
 * android POS 同期処理（上り） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08000Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08000Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08000Logic hmms08000Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08000Page> prerender() throws Exception {
		
		try{
			// POS端末データ反映処理
			this.syncPosData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * POS端末データ反映処理
	 */
	private void syncPosData() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、対象データを取得。
		final String syncData = this.request.getParameter( "syncData" );
		final List<LinkedHashMap<String, PosSyncDataDto>> syncDataList = JSON.decode( syncData );
		
		//開始ログ
		logger.debug("hmms08000(android POS 同期処理（上り）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// POS端末のデータを反映。
		String status;
		try {
			this.hmms08000Logic.txSyncPosData( syncDataList );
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
		logger.debug("hmms08000(android POS 同期処理（上り）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
