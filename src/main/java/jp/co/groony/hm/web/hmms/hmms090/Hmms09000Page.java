/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;


/**
 * レセコン連携 ページクラス
 * 
 * @author s.takahashi
 *
 */
public class Hmms09000Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09000Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09000Logic hmms09000Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09000Page> prerender() throws Exception {

		try{
			// レセコン連携処理
			this.outputRezeptLinkData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * レセコン連携処理
	 */
	private void outputRezeptLinkData() throws Exception {

		String chkParam = null;
		String chkCompanyCd = null;
		String chkOfficeCd = null;
		String chkOpenDate = null;
		String retParamErr = null;

		Integer companyCd = 0;
		Integer officeCd = 0;

		long startTime = System.currentTimeMillis();

		//requestパラメータより、対象の会社コードを取得
		final String paramCompanyCd = this.request.getParameter( "companyCd" );
		//requestパラメータより、対象のオフィスコードを取得
		final String paramOfficeCd = this.request.getParameter( "officeCd" );
		//requestパラメータより、対象の営業日を取得
		final String openDate = this.request.getParameter( "openDate" );
		//requestオブジェクトより、レセコンサーバのIPアドレスを取得
		final String remoteAddr = this.request.getRemoteAddr();		

		//パラメタチェック
		if (paramCompanyCd == null || paramOfficeCd == null || openDate == null) {
			chkParam = HmConst.RZPT_RET_CD_ERR_INSUFFICIENT_PARAM;
		}

		if (!isInteger(paramCompanyCd)) {
			chkCompanyCd = HmConst.RZPT_RET_CD_ERR_ILLEGAL_PARAM_COMPANY_CD;
			companyCd = 0; //会社コード不正の場合、暗号化キーを取得できない
		} else {
			companyCd = Integer.valueOf( paramCompanyCd );
		}

		if (!isInteger(paramOfficeCd)) {
			chkOfficeCd = HmConst.RZPT_RET_CD_ERR_ILLEGAL_PARAM_OFFICE_CD;
		} else {
			officeCd = Integer.valueOf( paramOfficeCd );
		}

		if (!GrDate.isParseDate(openDate, "yyyy-MM-dd")) {
			chkOpenDate = HmConst.RZPT_RET_CD_ERR_ILLEGAL_PARAM_OPNE_DATE;
		}

		//パラメタエラーには会社コードエラーを先に設定

		if (chkCompanyCd != null) { 
			retParamErr = chkCompanyCd;
		} else if (chkParam != null) {
			retParamErr = chkParam;
		} else if (chkOfficeCd != null) {
			retParamErr = chkOfficeCd;
		} else if (chkOpenDate != null) {
			retParamErr = chkOpenDate;
		}

		//開始ログ
		logger.debug("hmms09000(レセコン連携) 開始 " + this.getRemoteInfo(companyCd, officeCd, openDate, remoteAddr));

		//レセコンサーバに送信する対象データを取得
		String[] paramArray = new String[3];
		paramArray = this.hmms09000Logic.createRezeptLinkData(companyCd, officeCd, openDate, retParamErr);
		
		String retCd = paramArray[0];
		String count = paramArray[1];
		String sendData = paramArray[2]; //リターンコード、件数を含む

		//JSONデータ出力
		this.responseWrite( sendData );

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		//レセコン連携ログ
		logger.info( this.getRezeptLinkInfo(retCd, count, paramCompanyCd, paramOfficeCd, openDate, remoteAddr) );

		//完了ログ
		logger.debug("hmms09000(レセコン連携) 完了 " + this.getRemoteInfo(companyCd, officeCd, openDate, remoteAddr) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

	}

	/**
	 * 整数パラメタチェック
	 */
	static boolean isInteger(String num) {
		
		if (num == null || num.length() == 0) {
			return false;
		} else {
			try {
				int n = Integer.parseInt(num);
				if (n > 0) {
					return true;
				} else {
					return false;
				}
			} catch (NumberFormatException e) {
				return false;
			}
		}

	}

}
