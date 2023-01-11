package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrFile;

public class Hmma021P0Logic extends Hmma021Logic  {
	/**
	 * 顧客データエクスポートタスク機能ID
	 */
	public static final String DTASK_EXPORT_FID = "hmma021P1";

	/**
	 * 顧客データエクスポートタスク備考
	 */
	public static final String DTASK_EXPORT_NOTE = "会計詳細のエクスポート";

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma021C9Logic hmma021C9Logic;

	/**
	 * エクスポートString
	 */
	public String exColumnStr;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 日付を確認する
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int validateData(String tenpoNo, Timestamp analyzeSta, Timestamp analyzeEnd, String targetSalesNo) throws SRuntimeException {

		//check store number is valid or not
		if(tenpoNo == null){
			FacesMessageUtil.addErrorMessage("Eapp12100");	// ERR: Store number is missing
			return 0 ;
		}

		/*
		 Check the dates. It should not be more than a month Apart and it should be valid. Start date should not be more than end date
		*/
		if (targetSalesNo == null && (analyzeSta == null || analyzeEnd == null)) {
			FacesMessageUtil.addErrorMessage("Eapp12100");	// ERR: Both date are required
			return 0 ;
		}

		//check that export end date is not greater than export start date
		if (analyzeSta != null && analyzeEnd != null && targetSalesNo == null) {
			if(analyzeSta.compareTo(analyzeEnd) > 0) {
				FacesMessageUtil.addErrorMessage("Eapp12101");	// ERR: Start date cannot be greater than End date
				return 0 ;
			}
			long diff = analyzeEnd.getTime() - analyzeSta.getTime();
			long diffInDays = TimeUnit.MILLISECONDS.toDays(diff);
			if(diffInDays > 31) {
				FacesMessageUtil.addErrorMessage("Eapp12102"); // ERR: Dates cannot be more than 1 month apart
				return 0 ;
			}
		}
		return 1;
	}


	/**
	 * 出力項目データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int checkIfAnyDataExists(Integer companyCd,Integer tenpoNo, Timestamp analyzeSta, Timestamp analyzeEnd, String targetSalesNo, String showAccountReceivable) throws SRuntimeException
	{
		int cnt = hmma021C9Logic.selectCountSalesReportTotalUpData(companyCd, tenpoNo,  analyzeSta,  analyzeEnd, showAccountReceivable, targetSalesNo);
		if(cnt == 0)
		{
			FacesMessageUtil.addErrorMessage("Iapp1177"); // ERR: No Data Found to export error
			return 0;
		}
		return 1;
	}


	/**
	 * 問診票のエクスポート設定
	 */
	public void export(final Hmma021P0Page page) throws IOException {

		//会社コードセット
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();

		//前回のファイル削除（ＣＳＶ）
		String sPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
		HmConst.COMPANY_FOLDER_NAME + File.separator  +
		companyCd + File.separator  +
		HmConst.SALES_FOLDER_NAME + File.separator  +
		HmConst.EXPORT_DATA_FOLDER_NAME + File.separator  +
		HmConst.RESULT_TXT_PATH;
		GrFile.del(sPath);

		String fromDate = null;
		String toDate = null;
		if (page.analyzeSta != null)
			fromDate = new SimpleDateFormat("yyyy-MM-dd").format(page.analyzeSta);
		if(page.analyzeEnd!=null)
			toDate = new SimpleDateFormat("yyyy-MM-dd").format(page.analyzeEnd);
		

		//問診票のエクスポートタスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString()); 	// 会社コード
		dtParamList.add(fromDate); 						// from date
		dtParamList.add(toDate); 						// to date
		dtParamList.add(page.schTenpoGroup); 			// store number
		dtParamList.add(page.targetSalesNo); 			// receipt no
		dtParamList.add(page.showAccountReceivable); 	// whether to show account receiveable or not


		// 即時起動
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_EXPORT_FID, companyCd,
				DTASK_EXPORT_NOTE, dtParamList, page.getHansokuUserDto().getHaUserId());
		//問診票のエクスポートステータスの更新(処理待ち)
		this.companyDao.updateSalesExportStatus(
				companyCd,
				HmConst.EXPORT_STATUS_EXPECTED,
				page.getHansokuUserDto().getHaUserId());
		//問診票のエクスポート処理パーセント設定
		this.companyDao.updateSalesExPercent(
				companyCd,
				0,
		page.getHansokuUserDto().getHaUserId());
		return;
	}
}
