/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携
 * OCR用のQRコードを表示する前に実行
 * 顧客編集中テーブル作成
 *
 * これはレセコン用（POSはs2axis2の[createOutsideRezeptOcrKokyakuQrcode()]でやってる）
 *
 * パラメータ：
 * outsideRezeptCsvDir 会社、店舗の識別子（会社コード-店舗コード-yyyyMMddhhmmssSSS+連番）
 * editOutsideRezeptKokyakuCd レセコン患者識別コード（新規の場合は仮コード[tmp-yyyyMMddhhmmssSSS-ランダム4文字]、更新の場合は患者番号。）
 * rezeptLinkKey 顧客連携キー（PK、レセコンで共通の顧客識別子）（無ければnull）
 *
 * 戻り：
 * 成功 0
 * 失敗 -1
 *
 */
public class Hmms09005Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09005Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09005Logic hmms09005Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09005Page> prerender() throws Exception {

		boolean state = false;

		try{

			//会社、店舗の識別子
			Integer companyCd = null;
			Integer officeCd = null;
			String outsideRezeptCsvDir = this.request.getParameter( "outsideRezeptCsvDir" );
			if (!GrStr.isBlank(outsideRezeptCsvDir)) {

				String[] val = outsideRezeptCsvDir.split("-");
				if (val == null || val.length != 3) {
					this.errWrite("-1", "パラメータ：会社、店舗の識別子 " + outsideRezeptCsvDir);
					return null;
				}
				//会社コード
				if (!this.isInteger(val[0])) {
					this.errWrite("-1", "パラメータ：会社コード不正 " + val[0]);
					return null;
				}
				companyCd = Integer.parseInt(val[0]);
				//店舗コード
				if (!this.isInteger(val[1])) {
					this.errWrite("-1", "パラメータ：店舗コード不正 " + val[1]);
					return null;
				}
				officeCd = Integer.parseInt(val[1]);

			} else {
				this.errWrite("-1", "パラメータ：会社、店舗の識別子無し");
				return null;
			}

			//レセコン患者識別コード
			String editOutsideRezeptKokyakuCd = this.request.getParameter( "editOutsideRezeptKokyakuCd" );
			if (GrStr.isBlank(editOutsideRezeptKokyakuCd)) {
				this.errWrite("-1", "パラメータ：レセコン患者識別コード無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}

			//顧客連携キー
			String rezeptLinkKey = this.request.getParameter( "rezeptLinkKey" );
			if (GrStr.isBlank(rezeptLinkKey)) {
				rezeptLinkKey = null;
			}

			//exeKbn 起動区分（1:POS、0:レセコン）
			String exeKbn = "0";
			//editPkKokyakuCd PK顧客コード（新規の場合は仮コード[tmp-yyyyMMddhhmmssSSS-ランダム4文字]、更新の場合はPK顧客コード。レセコンからの登録なら0）
			String editPkKokyakuCd = "0";

			//OCR顧客編集中登録
			this.hmms09005Logic.ocrStartPost(companyCd, officeCd, exeKbn, editPkKokyakuCd, editOutsideRezeptKokyakuCd, rezeptLinkKey);

			state = true;

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);

			//JSONデータ出力
			this.responseWrite("-1");
			//レスポンス出力が完了したことを通知
			this.responseComplete();
			return null;
		}

		if (state){

			//JSONデータ出力
			this.responseWrite("0");
		} else {

			//JSONデータ出力
			this.responseWrite("-1");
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
	private boolean isInteger(String num) {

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
