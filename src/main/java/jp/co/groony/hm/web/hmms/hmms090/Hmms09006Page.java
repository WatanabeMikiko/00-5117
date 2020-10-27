/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import java.util.HashMap;

import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携
 * レセコン→PKへの顧客連携
 * 顧客登録、更新画面で画面を閉じるとき（登録、更新、削除）に実行する
 * 顧客画面でのキャンセルでもOCR用のQRコードを表示していれば実行する
 *
 * レセコン用のOCRの後処理も含まれる（POSはs2axis2の[insertKokyakuRezept()、updateKokyakuRezept()、cancelKokyakuRezept()]でやってる）
 * ocrKbn = 1なら、[OCR顧客編集中]のレコードを削除
 * tmpCd != -1なら、[OCR仮顧客紐付けコード]を登録
 *
 *
 * パラメータ：
 * outsideRezeptCsvDir 会社、店舗の識別子（会社コード-店舗コード-yyyyMMddhhmmssSSS+連番）
 * tmpCd 仮コード（顧客新規登録での仮顧客（患者）コード。tmp-yyyyMMddhhmmssSSS-ランダム4文字。POS、レセコンで同じフォーマット）新規登録以外は-1
 * outsideRezeptKokyakuCd レセコン患者識別コード（キャンセルの場合はnull)
 * rezeptLinkKey 顧客連携キー（PK、レセコンで共通の顧客識別子）（無ければnull）
 * ocrKbn OCRの実行区分 顧客画面で保険証の取込を実行（OCRのQRコードを表示）していたら1、そのほかは0
 * zipFileName 顧客連携ファイル名
 *
 * 戻り：
 * 成功 0
 * 失敗 -1
 *
 */
public class Hmms09006Page extends Hmms090Page {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09006Page.class);

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms09006Logic hmms09006Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms09006Page> prerender() throws Exception {

		boolean state = false;

		Integer companyCd = null;
		Integer officeCd = null;

		try{

			//会社、店舗の識別子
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

			//仮コード
			String tmpCd = this.request.getParameter( "tmpCd" );
			if (GrStr.isBlank(tmpCd)) {
				this.errWrite("-1", "パラメータ：仮コード無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}

			//レセコン患者識別コード
			String outsideRezeptKokyakuCd = this.request.getParameter( "outsideRezeptKokyakuCd" );
			if (GrStr.isBlank(outsideRezeptKokyakuCd)) {
				outsideRezeptKokyakuCd = null;
			}

			//顧客連携キー
			String rezeptLinkKey = this.request.getParameter( "rezeptLinkKey" );
			if (GrStr.isBlank(rezeptLinkKey)) {
				rezeptLinkKey = null;
			}

			//OCRの実行区分
			String ocrKbn = this.request.getParameter( "ocrKbn" );
			if (!GrStr.isBlank(ocrKbn)) {

				if (!("1".equals(ocrKbn) || "0".equals(ocrKbn))) {
					this.errWrite("-1", "パラメータ：OCRの実行区分不正 " + ocrKbn + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
					return null;
				}
			} else {

				this.errWrite("-1", "パラメータ：OCRの実行区分無し" + " (会社コード：" + companyCd + " 店舗コード：" + officeCd + ")");
				return null;
			}

			//exeKbn 起動区分（1:POS、0:レセコン）
			String exeKbn = "0";
			//editPkKokyakuCd PK顧客コード（レセコンからの登録なら0）
			String editPkKokyakuCd = "0";

			//OCR顧客の後処理
			if ("1".equals(ocrKbn)) {
				this.hmms09006Logic.ocrEndPost(companyCd, officeCd, exeKbn, tmpCd, editPkKokyakuCd, outsideRezeptKokyakuCd, rezeptLinkKey);
			}

			state = true;

		}catch(Exception e){
			logger.error(this.getParameterLog(), e);

			//JSONデータ出力
			this.responseWrite("-1");
			//レスポンス出力が完了したことを通知
			this.responseComplete();
			return null;
		}

		//csv顧客連携
		String zipFileName = this.request.getParameter( "zipFileName" );
		//顧客連携キー
		String rezeptLinkKey = "";
		if (!GrStr.isBlank(zipFileName)) {
			state = this.hmms09006Logic.kokyakuRezeptLink(companyCd, officeCd, zipFileName);
			rezeptLinkKey = this.hmms09006Logic.getRezeptLinkKey();
		}

		HashMap<String, String> result = new HashMap<String, String>();
		result.put("rezept_link_key", rezeptLinkKey);

		if (state){
			result.put("status", "0");
		} else {
			result.put("status", "-1");
		}

		//JSONデータ出力
		this.responseWrite(JSON.encode(result));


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
