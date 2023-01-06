package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrFile;

public class Hmma017E2Logic extends Hmma017Logic  {
	/**
	 * 顧客データエクスポートタスク機能ID
	 */
	public static final String DTASK_EXPORT_FID = "hmma017E4";

	/**
	 * 顧客データエクスポートタスク備考
	 */
	public static final String DTASK_EXPORT_NOTE = "Beauty診断のエクスポート";

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	private KarteFeatureBeautyDiagnosisDao isaDao;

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
	public int validateDates(final Hmma017E2Page page) throws SRuntimeException {
		/*
		 Check the dates. It should not be more than a month Apart and it should be valid. Start date should not be more than end date
		*/
		if (page.exportFromDate == null || page.exportToDate == null) {
			FacesMessageUtil.addErrorMessage("Eapp11700");	// ERR: Both date are required
			return 0 ;
		}

		//check that export end date is not greater than export start date
		if (page.exportFromDate != null && page.exportToDate != null) {
			if(page.exportFromDate.compareTo(page.exportToDate) > 0) {
				FacesMessageUtil.addErrorMessage("Eapp11701");	// ERR: Start date cannot be greater than End date
				return 0 ;
			}
		}

		//check that start date and end date are not more than a month apart
		long diff = page.exportToDate.getTime() - page.exportFromDate.getTime();
		long diffInDays = TimeUnit.MILLISECONDS.toDays(diff);
		int maximumDaysAllowed = this.hmCommonLogic.getIntegerParam(page.getHansokuUserDto().getCompanyCd(), null,
				HmConst.BEAUTY_DIAGNOSIS_EXPORT_DATE_MAX_PERIOD);
		if(diffInDays > maximumDaysAllowed) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(maximumDaysAllowed);
			FacesMessageUtil.addErrorMessage("Eapp11702",olist.toArray()); // ERR: Dates cannot be more than what is defined in the param
			return 0 ;
		}
		return 1;
	}


	/**
	 * 出力項目データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int checkIfAnyDataExists(final Hmma017E2Page page) throws SRuntimeException
	{
		int cnt = this.isaDao.getAllKokyakuDiagnosisAnswerCount(page.getHansokuUserDto().getCompanyCd(),
				new SimpleDateFormat("yyyy-MM-dd").format(page.exportFromDate),
				new SimpleDateFormat("yyyy-MM-dd").format(page.exportToDate));
		if(cnt == 0)
		{
			FacesMessageUtil.addErrorMessage("Iapp1177"); // ERR: No Data Found to export error
			return 0;
		}
		return 1;
	}


	/**
	 * Beauty診断のエクスポート設定
	 */
	public void export(final Hmma017E2Page page) throws IOException {

		//会社コードセット
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();

		//前回のファイル削除（ＣＳＶ）
		String sPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator  +
		HmConst.COMPANY_FOLDER_NAME + File.separator  +
		companyCd + File.separator  +
		HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator  +
		HmConst.EXPORT_DATA_FOLDER_NAME + File.separator  +
		HmConst.RESULT_TXT_PATH;
		GrFile.del(sPath);

		String fromDate = new SimpleDateFormat("yyyy-MM-dd").format(page.exportFromDate);
		String toDate = new SimpleDateFormat("yyyy-MM-dd").format(page.exportToDate);

		//Beauty診断のエクスポートタスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString()); 	// 会社コード
		dtParamList.add(fromDate); 				// from date
		dtParamList.add(toDate); 				// to date

		// 即時起動
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_EXPORT_FID, companyCd,
				DTASK_EXPORT_NOTE, dtParamList, page.getHansokuUserDto().getHaUserId());
		//Beauty診断のエクスポートステータスの更新(処理待ち)
		this.companyDao.updateKfbdExportStatus(
				companyCd,
				HmConst.EXPORT_STATUS_EXPECTED,
				page.getHansokuUserDto().getHaUserId());
		//Beauty診断のエクスポート処理パーセント設定
		this.companyDao.updateKfbdExPercent(
				companyCd,
				0,
				page.getHansokuUserDto().getHaUserId());
		return;
	}

	public void setKarteFeatureBeautyDiagnosisDao(KarteFeatureBeautyDiagnosisDao isaDao) {
		this.isaDao = isaDao;
	}
}
