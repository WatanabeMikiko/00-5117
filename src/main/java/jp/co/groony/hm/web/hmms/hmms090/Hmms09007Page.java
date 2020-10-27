/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携
 * OCRオプションありなしの判断（レセコンから実行される）
 *
 * パラメータ：
 * outsideRezeptCsvDir 会社、店舗の識別子（会社コード-店舗コード-yyyyMMddhhmmssSSS+連番）
 *
 * 戻り：
 *
 * OCRあり 1
 * OCRなし 0
 * エラー（対象の会社が無いなど） -1
 *
 */
public class Hmms09007Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09007Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09007Logic hmms09007Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09007Page> prerender() throws Exception {

		//OCR契約
		boolean outsideOcrFlg = false;

		try{

			//会社、店舗の識別子
			String p_outsideRezeptCsvDir = this.request.getParameter( "outsideRezeptCsvDir" );
			if (GrStr.isBlank(p_outsideRezeptCsvDir)) {
				this.errWrite("-1", "パラメータ：会社、店舗の識別子 無し");
				return null;
			}

			String val[] = p_outsideRezeptCsvDir.split("-");
			if (val.length != 3) {
				this.errWrite("-1", "パラメータ：会社、店舗の識別子 不正");
				return null;
			}

			if (!this.isInteger(val[0])) {
				this.errWrite("-1", "パラメータ：会社コード不正 " + val[0]);
				return null;
			}

			int companyCd = Integer.parseInt(val[0]);

			//他社連携レセコン種別
			String outsideRezeptCd = "";
			CompanyDto companyDto = this.hmms09007Logic.getCompanyDto(companyCd);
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

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);

			//JSONデータ出力
			this.responseWrite("-1");
			//レスポンス出力が完了したことを通知
			this.responseComplete();
			return null;
		}

		//OCRあり
		if (outsideOcrFlg) {

			//JSONデータ出力
			this.responseWrite("1");
		//OCRなし
		} else {

			//JSONデータ出力
			this.responseWrite("0");
		}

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
