/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;




/**
 * android POS 同期処理（レシートロゴダウンロード） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08002Page extends Hmms080Page {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08002Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08002Logic hmms08002Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08002Page> prerender() throws Exception {
		
		try{
			// requestパラメータより、対象の端末の会社コードを取得。
			final boolean checkLogoFileDateFlg = Boolean.valueOf( this.request.getParameter( "checkLogoFileDateFlg" ) );
			
			if( checkLogoFileDateFlg == true ) {
				// ロゴファイルの更新日付取得
				this.getLastModifyTime();
			} else {
				// レシートロゴダウンロード
				this.receiptLogoDownload();
			}
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		
		return null;
	}
	
	/**
	 * ロゴファイル更新日時取得
	 * @throws Exception
	 */
	private void getLastModifyTime() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		
		//開始ログ
		logger.debug("hmms08002(android POS 同期処理（ロゴファイル更新日時取得）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// ロゴファイル更新日時
		long lastModified = 0;
		try {
			lastModified = this.hmms08002Logic.getLastModifyTime( companyCd, officeCd );
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
		}
		
		// 同期対象データ出力。
		this.responseWrite( lastModified );
		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08002(android POS 同期処理（ロゴファイル更新日時取得）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
	
	/**
	 * レシートロゴダウンロード
	 * @throws Exception
	 */
	private void receiptLogoDownload() throws Exception {
		
		long startTime = System.currentTimeMillis();
		
		// requestパラメータより、対象の端末の会社コードを取得。
		final Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
		// requestパラメータより、対象の端末の営業所コードを取得。
		final Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
		// requestパラメータより、対象の端末IDを取得。
		final String termId = this.request.getParameter( "termId" );
		
		//開始ログ
		logger.debug("hmms08002(android POS 同期処理（レシートロゴダウンロード）) 開始 " + this.getErrorTermInfo(companyCd,officeCd,termId));
		
		// ロゴファイルパス
		String filePath = null;
		try {
			filePath = this.hmms08002Logic.getReceiptImagePath( companyCd, officeCd );
			
			// 画像ファイルが存在しない場合
			if( GrStr.isBlank( filePath ) == true ) {
				// レスポンス結果出力。
				this.responseWrite( HmSyncConst.LOGO_DOWNLOAD_STATUS_NOT_FOUND );
				// レスポンス出力が完了したことを通知する。
				this.responseComplete();
				return;
			}
			
		} catch( Exception e ) {
			logger.error( this.getErrorInfo( e, companyCd, officeCd, termId ) );
			// レスポンス結果出力。
			this.responseWrite( HmSyncConst.LOGO_DOWNLOAD_STATUS_ERROR );
			// レスポンス出力が完了したことを通知する。
			this.responseComplete();
			return;
		}
		
		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp( this.hmProp );
		hmDynamicResponse.setRequest( this.request );
		hmDynamicResponse.setResponse( this.response );
		hmDynamicResponse.outBinaryData( filePath );
		
		// レスポンス出力が完了したことを通知する
		this.responseComplete();
		
		//完了ログ
		logger.debug("hmms08002(android POS 同期処理（レシートロゴダウンロード）) 完了 " + this.getErrorTermInfo(companyCd,officeCd,termId) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
		
	}
}
