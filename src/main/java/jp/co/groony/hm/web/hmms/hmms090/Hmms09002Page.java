/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.HmConst;

import org.apache.log4j.Logger;

/**
 * groonyレセコン連携
 * 顧客情報更新
 *
 * 顧客識別
 * 会社コード、顧客コード
 *
 * 更新項目
 * 姓、名、性別、生年月日
 *
 * 暗号化のため、店舗コードも必要
 *
 */
public class Hmms09002Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09002Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09002Logic hmms09002Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09002Page> prerender() throws Exception {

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
		String chkKokyakuCd = null;
		String retParamErr = null;

		Integer companyCd = 0;
		Integer officeCd = 0;
		Integer kokyakuCd = 0;

		long startTime = System.currentTimeMillis();

		//requestパラメータより、対象の会社コードを取得
		final String paramCompanyCd = this.request.getParameter( "companyCd" );
		//requestパラメータより、対象のオフィスコードを取得
		final String paramOfficeCd = this.request.getParameter( "officeCd" );
		//requestパラメータより、対象の顧客コードを取得
		final String paramKokyakuCd = this.request.getParameter( "kokyakuCd" );

		//requestパラメータより、対象の姓を取得
		final String paramSei = this.request.getParameter( "sei" );
		//requestパラメータより、対象の名を取得
		final String paramMei = this.request.getParameter( "mei" );
		//requestパラメータより、対象の性別を取得
		final String paramSex = this.request.getParameter( "sex" );
		//requestパラメータより、対象の生年月日を取得
		final String paramBirthday = this.request.getParameter( "birthday" );

		//requestオブジェクトより、レセコンサーバのIPアドレスを取得
		final String remoteAddr = this.request.getRemoteAddr();

		//パラメタチェック
		if (paramCompanyCd == null || paramOfficeCd == null || paramKokyakuCd == null) {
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

		if (!isInteger(paramKokyakuCd)) {
			chkKokyakuCd = HmConst.RZPT_RET_CD_ERR_ILLEGAL_PARAM_KOKYAKU_CD;
		} else {
			kokyakuCd = Integer.valueOf( paramKokyakuCd );
		}

		//パラメタエラーには会社コードエラーを先に設定

		if (chkCompanyCd != null) {
			retParamErr = chkCompanyCd;
		} else if (chkParam != null) {
			retParamErr = chkParam;
		} else if (chkOfficeCd != null) {
			retParamErr = chkOfficeCd;
		} else if (chkKokyakuCd != null) {
			retParamErr = chkKokyakuCd;
		}

		//開始ログ
		logger.debug("hmms09002(レセコン連携 顧客更新) 開始 " + this.getRemoteInfo(companyCd, officeCd, kokyakuCd, remoteAddr));

		//レセコンサーバに送信する対象データを取得
		String[] paramArray = new String[3];
		paramArray = this.hmms09002Logic.createRezeptLinkData(companyCd, officeCd, kokyakuCd,
				paramSei, paramMei, paramSex, paramBirthday,
				retParamErr);

		String retCd = paramArray[0];
		String count = paramArray[1];
		String sendData = paramArray[2]; //リターンコード、件数を含む

		//JSONデータ出力
		this.responseWrite( sendData );

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		//レセコン連携ログ
		logger.info( this.getRezeptLinkInfo(retCd, count, paramCompanyCd, paramOfficeCd, paramKokyakuCd, remoteAddr) );

		//完了ログ
		logger.debug("hmms09002(レセコン連携 顧客更新) 完了 " + this.getRemoteInfo(companyCd, officeCd, kokyakuCd, remoteAddr) + " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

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

	/**
	 * 要求元情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param remoteAddr
	 * @return
	 */
	protected String getRemoteInfo( Integer companyCd, Integer officeCd, Integer kokyakuCd, String remoteAddr ) {

		String ret = "";
		ret += "会社コード：" + companyCd + "、" + "オフィスコード：" + officeCd + "、" + "顧客コード：" + kokyakuCd + "、" +  "要求元IPアドレス：" + remoteAddr;
		return ret;
	}

	/**
	 * レセコン連携情報取得
	 * @param e
	 * @return
	 */
	protected String getRezeptLinkInfo(String retCd, String count, String paramCompanyCd, String paramOfficeCd, String paramKokyakuCd, String remoteAddr) {

		String ret = "";
		ret += "要求元IPアドレス：" + remoteAddr + "\n";
		ret += "レセコン連携 " + "会社コード：" + paramCompanyCd + "、" + "オフィスコード：" + paramOfficeCd + "、" + "顧客コード：" + paramKokyakuCd + "、" +  "リターンコード：" + (retCd != null ? retCd : "0") + "、" + "データ件数：" + count;

		return ret;
	}


}
