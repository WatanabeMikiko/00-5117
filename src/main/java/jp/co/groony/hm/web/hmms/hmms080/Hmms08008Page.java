package jp.co.groony.hm.web.hmms.hmms080;

import java.sql.Timestamp;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmSyncConst;

/**
 * android POS 同期処理（下り・開始処理） ページクラス
 * @author shirokawa
 */
public class Hmms08008Page extends Hmms080Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08008Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08008Logic hmms08008Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08008Page> prerender() throws Exception {

		try{
			// 同期処理（下り）開始処理
			this.syncDownStart();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 同期処理（下り）開始処理
	 */
	private void syncDownStart() throws Exception {

		long startTime = System.currentTimeMillis();

		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		// requestパラメータより、テーブル名を取得
		final String tableName = this.request.getParameter( "tableName" );
		// requestパラメータより、同期日時を取得
		String syncKeyDateStr = this.request.getParameter( "syncKeyDate" );
		//初回同期フラグ（syncKeyDateStrがnullの時初回同期）
		final boolean firstSyncFlag = syncKeyDateStr == null;
		if(syncKeyDateStr == null){
			syncKeyDateStr = "1970-01-01 00:00:00";
		}
		final Timestamp syncKeyDate = Timestamp.valueOf( syncKeyDateStr );
		String syncKeyDateEndStr = this.request.getParameter( "syncKeyDateEndStr" );
		final Timestamp syncKeyDateEnd = (syncKeyDateEndStr == null) ? null : Timestamp.valueOf( syncKeyDateEndStr );
		// requestパラメータより、キャンセル可能フラグを取得
		String cancelableFlgStr = this.request.getParameter( "cancelableFlg" );
		final boolean cancelableFlg = (cancelableFlgStr == null) ? false : Boolean.valueOf(cancelableFlgStr);

		//開始ログ
		logger.debug("hmms08008(android POS 同期処理（下り・開始処理）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));

		//同期処理（下り・開始処理）を行いPOS端末に返すデータを取得。
		String ret = null;
		try {
			ret = this.hmms08008Logic.startSyncDown(companyCd, officeCd, termId, tableName, syncKeyDate, syncKeyDateEnd, cancelableFlg, firstSyncFlag);
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId, tableName, syncKeyDate, syncKeyDateEnd) );
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}

		// 同期対象データ出力。
		this.responseWrite( ret );

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

		//完了ログ
		logger.debug("hmms08008(android POS 同期処理（下り・開始処理）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

	}
}
