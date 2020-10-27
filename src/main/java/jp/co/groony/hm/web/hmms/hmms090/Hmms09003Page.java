/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携
 * OCR ログイン認証
 *
 * パラメータ：
 * companyCd 会社コード
 * userId ユーザID
 * pass パスワード
 *
 * 戻り：
 * 成功 0
 * 失敗 -1
 *
 */
public class Hmms09003Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09003Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09003Logic hmms09003Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09003Page> prerender() throws Exception {

		try{

			//会社コード
			String p_companyCd = this.request.getParameter( "companyCd" );
			int companyCd = 0;
			if (!GrStr.isBlank(p_companyCd)) {

				if (!this.isInteger(p_companyCd)) {
					this.errWrite("-1", "パラメータ：会社コード不正 " + p_companyCd);
					return null;
				}
			} else {
				this.errWrite("-1", "パラメータ：会社コード無し");
				return null;
			}
			companyCd = Integer.parseInt(p_companyCd);

			//ユーザID
			String userId = this.request.getParameter( "userId" );
			if (GrStr.isBlank(userId)) {
				this.errWrite("-1", "パラメータ：ユーザID無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			//パスワード
			String pass = this.request.getParameter( "pass" );
			if (GrStr.isBlank(pass)) {
				this.errWrite("-1", "パラメータ：パスワード無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			//他社連携レセコン種別
			String outsideRezeptCd = "";
			boolean outsideOcrFlg = false;
			CompanyDto companyDto = this.hmms09003Logic.getCompanyDto(companyCd);
			if (companyDto != null) {
				outsideRezeptCd = companyDto.getOutsideRezeptCd();
				outsideOcrFlg = companyDto.isOutsideOcrFlg();
			} else {

				this.errWrite("-1", "会社無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			if (GrStr.isBlank(outsideRezeptCd)) {
				this.errWrite("-1", "レセコン連携の契約無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			if (!outsideOcrFlg) {
				this.errWrite("-1", "OCRの契約無し" + " (会社コード：" + companyCd + ")");
				return null;
			}

			//ログイン認証
			HansokuUserDto hansokuUserDto = this.hmms09003Logic.getHansokuUserDto(companyCd, userId, pass);
			if (hansokuUserDto == null) {
				this.errWrite("-1", "ログイン認証エラー" + " (会社コード：" + companyCd + " ユーザID：" + userId + ")");
				return null;
			}

			//OCRアプリ利用権限
			UserServicePartDto userServicePartDto = this.hmms09003Logic.getUserServicePartDto(userId, companyCd, "11", "64");
			if (userServicePartDto == null) {
				this.errWrite("-1", "OCRアプリ利用権限無し" + " (会社コード：" + companyCd + " ユーザID：" + userId + ")");
				return null;
			}

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);

			//JSONデータ出力
			this.responseWrite("-1");
			//レスポンス出力が完了したことを通知
			this.responseComplete();
			return null;
		}

		//JSONデータ出力
		this.responseWrite("0");

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		return null;
	}

	/**
	 * エラー設定
	 *
	 * @param errCode
	 * @param errMsg
	 * @throws Exception
	 */
	private void errWrite(String errCode, String errMsg) throws Exception {

		//JSONデータ出力
		this.responseWrite(errCode);

		//レスポンス出力が完了したことを通知
		this.responseComplete();

		//レセコン連携ログ
		logger.error(errMsg);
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
