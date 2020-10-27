/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客データエクスポート ロジック
 *
 * @author matuda
 *
 */
public class Hmma01763Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客データエクスポートタスク機能ID
	 */
	public static final String DTASK_EXPORT_FID = "hmma01790";

	/**
	 * 顧客データエクスポートタスク備考
	 */
	public static final String DTASK_EXPORT_NOTE = "顧客ｴｸｽﾎﾟｰﾄ";

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * エクスポートString
	 */
	public String exColumnStr;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * アイテムコード取得
	 */
	public int[] getAllItemCd(String hanyouCd) {

		return hanyouMastDao.selectByHanyouCdItemCdint(hanyouCd);

	}

	/**
	 * int[]をカンマ区切りStringに変換
	 *
	 * @param exColumn
	 * @return
	 */
	public String getStrComma(int[] exColumn) {

		String exColumnStr = null;

		if (exColumn.length != 0) {
			for (int i = 0; i < exColumn.length; i++) {
				if (GrStr.isBlank(exColumnStr)) {
					exColumnStr = String.valueOf(exColumn[i]);
				} else {
					exColumnStr = exColumnStr + ","
							+ String.valueOf(exColumn[i]);
				}
			}
		}

		return exColumnStr;

	}

	public void getExColumnStr(final Hmma01763Page page) {

		this.exColumnStr = "000";
		if(page.kojinFlg)this.exColumnStr = this.exColumnStr + ",100";
		if(page.kigyouFlg)this.exColumnStr = this.exColumnStr + ",200";
		if(page.dispFlg)this.exColumnStr = this.exColumnStr + ",301";
		if(page.codeFlg)this.exColumnStr = this.exColumnStr + ",302";
		if(page.ketugouFlg)this.exColumnStr = this.exColumnStr + ",303";
		if(page.bunkatuFlg)this.exColumnStr = this.exColumnStr + ",304";
		if(page.seimeiFlg)this.exColumnStr = this.exColumnStr + ",101";
		if(page.keisyouFlg)this.exColumnStr = this.exColumnStr + ",102";
		if(page.hpFlg)this.exColumnStr = this.exColumnStr + ",305";
		if(page.mailFlg)this.exColumnStr = this.exColumnStr + ",306";
		if(page.telFlg)this.exColumnStr = this.exColumnStr + ",307";
		if(page.mTelFlg)this.exColumnStr = this.exColumnStr + ",103";
		if(page.faxFlg)this.exColumnStr = this.exColumnStr + ",309";
		if(page.karteFlg)this.exColumnStr = this.exColumnStr + ",310";
		if(page.lastPurchaseDateFlg)this.exColumnStr = this.exColumnStr + ",311";
		if(page.KaiinNoFlg)this.exColumnStr = this.exColumnStr + ",104";
		if(page.kojinSyousaiFlg)this.exColumnStr = this.exColumnStr + ",105";
		if(page.kinmuSakiMeiFlg)this.exColumnStr = this.exColumnStr + ",106";
		if(page.kinmuSakiKihonFlg)this.exColumnStr = this.exColumnStr + ",107";
		if(page.kinmuSakiSyousaiFlg)this.exColumnStr = this.exColumnStr + ",108";
		if(page.renmeiFlg)this.exColumnStr = this.exColumnStr + ",109";
		if(page.kigyouSyousaiFlg)this.exColumnStr = this.exColumnStr + ",201";
		if(page.tanNameFlg)this.exColumnStr = this.exColumnStr + ",202";
		if(page.tanRenrakuFlg)this.exColumnStr = this.exColumnStr + ",203";
		if(page.tanSyousaiFlg)this.exColumnStr = this.exColumnStr + ",204";

		// 権限
		if(page.doHmma017AddrRefAuthFlg)this.exColumnStr = this.exColumnStr + ",501";
		if(page.doHmma017MailRefAuthFlg)this.exColumnStr = this.exColumnStr + ",502";

		//カスタマイズ
		if(page.isCustomizePatientRegistrationCard()) this.exColumnStr = this.exColumnStr + ",601";

	}

	/**
	 * 顧客データエクスポート設定
	 */
	public void export(final Hmma01763Page page) throws IOException {

		//会社コードセット
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		//前回のファイル削除（ＣＳＶ）
//		String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
//		HmConst.COMPANY_FOLDER_NAME + File.separator  +
//		companyCd + File.separator  +
//		HmConst.KKANRI_FOLDER_NAME + File.separator  +
//		HmConst.EXPORT_DATA_FOLDER_NAME + File.separator  +
//		HmConst.EXPDATA_CSV_PATH;
//		GrFile.del(	path );

		//前回のファイル削除（ＣＳＶ）
		String sPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
		HmConst.COMPANY_FOLDER_NAME + File.separator  +
		companyCd + File.separator  +
		HmConst.KKANRI_FOLDER_NAME + File.separator  +
		HmConst.EXPORT_DATA_FOLDER_NAME + File.separator  +
		HmConst.RESULT_TXT_PATH;
		GrFile.del(	sPath );

		//顧客データエクスポートタスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString()); // 会社コード
		dtParamList.add(this.exColumnStr); // 出力項目コード

		//検索条件をファイルに保持
		String schFilePath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
		HmConst.COMPANY_FOLDER_NAME + File.separator  +
		companyCd + File.separator  +
		HmConst.KKANRI_SEARCH_CRITERIA_FOLDER_NAME + File.separator;

		GrFile.makeDirectory(schFilePath);

   		//ファイル名（日時＋3ケタ乱数）
   		double i = Math.floor(Math.random() * (999 - 0 + 1)) + 0 ;
   		String fName = GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + String.format("%1$03d", (int)i) + ".ser";

		schFilePath += fName;

    	GrFile.serialize(schFilePath, page.skey);
    	dtParamList.add(schFilePath);

		// 即時起動
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_EXPORT_FID, companyCd,
				DTASK_EXPORT_NOTE, dtParamList, page.getHansokuUserDto().getHaUserId());
		//顧客データエクスポートステータスの更新(処理待ち)
		this.companyDao.updateExportStatus(
				companyCd,
				HmConst.EXPORT_STATUS_EXPECTED,
				page.getHansokuUserDto().getHaUserId());
		//顧客データエクスポート処理パーセント設定
		this.companyDao.updateExPercent(
				companyCd,
				0,
				page.getHansokuUserDto().getHaUserId());


		return;
	}

	/**
	 * 出力項目データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmma01763Page page)
	throws SRuntimeException{

		if( !page.kojinFlg && !page.kigyouFlg ){
			throw new SRuntimeException("Eapp1176");
		}
		if( !page.dispFlg && !page.codeFlg ){
			throw new SRuntimeException("Eapp1177");
		}
		if( !page.ketugouFlg && !page.bunkatuFlg ){
			throw new SRuntimeException("Eapp1178");
		}
	}

}
