package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.SeikyuToukeiSummaryLogic;
import jp.co.groony.util.GrDate;

public abstract class Hmma021O0STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma021O0STask.class);


	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 請求統計表集計 ロジック
	 */
	public SeikyuToukeiSummaryLogic seikyuToukeiSummaryLogic;

	/**
	 * 対象日
	 */
	private String bOpenDateStr;

	/**
	 * バッチ処理の実行
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("[executeTask]請求統計集計タスクのメイン処理を開始します。 ");

		//初期化
		boolean exceptionFlg = false;

		try {
			//前日
    		this.bOpenDateStr = GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1),"yyyyMMdd");

			//請求統計集計作成
			this.createSeikyuToukeiSummary();

		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

			if( exceptionFlg ) {
				clog.error("[executeTask]請求統計集計タスクを終了します。(予期しない例外)");
			} else {
				clog.info("[executeTask]請求統計集計タスクを終了します。(停止指示により正常終了)");
			}
		}

		clog.info("[executeTask]請求統計集計登録タスクのメイン処理を終了します。 ");
	}

	/**
	 * 請求統計集計作成
	 */
	public void createSeikyuToukeiSummary() throws Exception {
		//ｃパラで利用会社の取得をし、対象店舗の取得をする。
		List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd(HmConst.HMMA021_SEIKYU_TOUKEI);
		List<Integer> companyList = new ArrayList<Integer>();
		for(CParamMastDto cParamMastDto : cParamMastDtoList) {
			companyList.add(cParamMastDto.getCompanyCd());
		}
		//カスタマイズ利用対象店舗リスト
		List<OfficeDto> officeList = this.officeDao.selectByCompanyCdList(companyList);

		//請求統計表集計バッチ制御のデータ作成
		for(OfficeDto officeDto : officeList) {
			int cnt = this.seikyuToukeiSummaryLogic.insertSeikyuToukeiSummaryTask(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.bOpenDateStr, this.bOpenDateStr, HmConst.BATCH_SYSTEM_USERID);
			clog.debug("請求統計表集計" +
					"会社:" + Integer.valueOf(officeDto.getCompanyCd()).toString() + " " +
					"店舗:" + Integer.valueOf(officeDto.getOfficeCd()).toString() + " " +
					"インサート:" + Integer.valueOf(cnt).toString() + "件");

			int cnt2 = this.seikyuToukeiSummaryLogic.insertSeikyuToukeiMonthlySummaryTask(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.bOpenDateStr, this.bOpenDateStr, HmConst.BATCH_SYSTEM_USERID);

			clog.debug("請求統計表集計" +
					"会社:" + Integer.valueOf(officeDto.getCompanyCd()).toString() + " " +
					"店舗:" + Integer.valueOf(officeDto.getOfficeCd()).toString() + " " +
					"インサート:" + Integer.valueOf(cnt2).toString() + "件");
		}
		//レセコンデータの登録
		for(OfficeDto officeDto : officeList) {
			this.seikyuToukeiSummaryLogic.createReceiptData(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.bOpenDateStr, this.bOpenDateStr, HmConst.BATCH_SYSTEM_USERID);
		}
		//未処理データ分の集計データを作成する（会社指定無し、店舗指定無し、期間指定無し →環境全ての未処理データ分作成する）
		List<Exception> exceptionList = this.seikyuToukeiSummaryLogic.create(null, null, null, null, HmConst.BATCH_SYSTEM_USERID);

		//エラーログ
		for(Exception exception : exceptionList){
			this.exceptionPrint(exception);
		}
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
					elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}


}
