package jp.co.groony.hm.web.hmms.hmms080;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * POS同期（上り）の1回あたりの上限件数取得
 * 下りの同期日時（終了）も同時に取得する(2014-07-17追加)
 * @author shirokawa
 */
public class Hmms08007Page extends Hmms080Page {
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08007Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08007Logic hmms08007Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08007Page> prerender() throws Exception {

		try{
			//POS同期（上り）の1回あたりの上限件数取得
			this.getPosSyncUpLimit();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * POS同期（上り）の1回あたりの上限件数取得
	 */
	private void getPosSyncUpLimit() throws Exception {

		long startTime = System.currentTimeMillis();

		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );

		// requestパラメータより、テーブル一覧を取得。
		final String tableListStr = this.request.getParameter( "tableList" );
		Map<String, String> tableList = null;
		if(!GrStr.isBlank(tableListStr)){
			tableList = JSON.decode(tableListStr);
		}

		//POS同期時間外チェック
		if(this.hmms08007Logic.isPosSyncNotTime(companyCd + "-" + officeCd + "-" + termId)) {
			// 処理結果出力。
			this.responseWrite(JSON.encode(new HashMap<String, String>()));

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();

			//完了ログ
			logger.debug("hmms08007(POS同期（上り）の1回あたりの上限件数取得) 同期抑止中");

			return;
		}

		//開始ログ
		logger.debug("hmms08007(POS同期（上り）の1回あたりの上限件数取得) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId) );

		//POS同期（上り）の1回あたりの上限件数取得
		String ret = null;
		try {
			ret = this.hmms08007Logic.createJsonData(companyCd, officeCd, termId, tableList);
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}

		// 処理結果出力。
		this.responseWrite( ret );

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

		//完了ログ
		logger.debug("hmms08007(POS同期（上り）の1回あたりの上限件数取得) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

	}
}
