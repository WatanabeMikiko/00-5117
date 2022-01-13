package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryReceiptDao;
import jp.co.groony.hm.dao.SeikyuToukeiSummaryTaskDao;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryReceiptDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma021O1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 請求統計集計 Dao
	 */
	public SeikyuToukeiMonthlySummaryDao seikyuToukeiMonthlySummaryDao;
	/**
	 * 請求統計集計レセコンDao
	 */
	public SeikyuToukeiMonthlySummaryReceiptDao seikyuToukeiMonthlySummaryReceiptDao;
	/**
	 * 請求統計集計レセコン Dao
	 */
	public SeikyuToukeiSummaryTaskDao seikyuToukeiSummaryTaskDao;

//	private static final float DOC_A4_WIDTH 		= 595f;		// A4用紙 縦 幅
//	private static final float DOC_A4_HEIGHT 		= 842f;		// A4用紙 縦 高さ
	private static final float DOC_A4_WIDTH 		= 842f;		// A4用紙 横 幅
	private static final float DOC_A4_HEIGHT 		= 595f;		// A4用紙 横 高さ
	private static final float DOC_MARGIN_LEFT		= 50f;		// Document Margin Left
	private static final float DOC_MARGIN_RIGHT		= 50f;		// Document Margin Right
	private static final float DOC_MARGIN_TOP		= 50f;		// Document Margin Top
	private static final float DOC_MARGIN_BOTTOM	= 50f;		// Document Margin Bottom
	private static final float HEADER_HEIGTH		= 22f;		// Header 高さ
	private static final float COVER_TITLE_WIDTH	= 650f;		// 表紙 テーブル幅
	private static final float TABLE_SPACING_AFTER	= 5f;		// TABLE後のスペースサイズ

	/*----------------------------------------------*/
	/* PDF											*/
	/*----------------------------------------------*/
	/**
	 * ゴシック25pt(太字)
	 */
	private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;
	/**
	 * 明朝8pt
	 */
	private Font font_mm;
	/**
	 * 明朝15pt
	 */
	private Font font_m15;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 請求統計集計(自費)の取得
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryDto> getSeikyuToukeiDailySummaryList(Integer companyCd, Integer officeCd, Date openDate, String receiptKbn) {

		List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiMonthlySummaryDtoList = this.seikyuToukeiMonthlySummaryDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"),receiptKbn);

		for(SeikyuToukeiMonthlySummaryDto stmsDto : seikyuToukeiMonthlySummaryDtoList) {
			if(0 < stmsDto.getVisitCount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfVisitCountRate((float) stmsDto.getVisitCount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stmsDto.getKarteOfVisitCountRate()));
			}else {
				stmsDto.setKarteOfVisitCountRateDsp("0.0");
			}

			if(0 < stmsDto.getTotalAmount() && 0 < stmsDto.getKarteCount()) {
				stmsDto.setKarteOfTotalAmountRate((float) stmsDto.getTotalAmount() / (float) stmsDto.getKarteCount());
				stmsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stmsDto.getKarteOfTotalAmountRate()));
			}else {
				stmsDto.setKarteOfTotalAmountRateDsp("0");
			}
		}

		return seikyuToukeiMonthlySummaryDtoList;
	}

	/**
	 * 請求統計集計の取得 - レセコン健康保険
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> getSeikyuToukeiMonthlySummaryReceiptKenkouList(Integer companyCd, Integer officeCd, Date openDate) {
		//健康保険リストの取得
		List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiDailyMonthlyReceiptList = this.seikyuToukeiMonthlySummaryReceiptDao.selectDailySummaryKehkou(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"));
		//未集計の時に空データ作成
		if(seikyuToukeiDailyMonthlyReceiptList == null|| seikyuToukeiDailyMonthlyReceiptList.size() == 0) {
			List<String> receiptKindNameList = new ArrayList<String>() ;
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KOKUHO_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUKAI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KUMIAI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUSAI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_KOUKOU_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_HIYATOI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SENIN_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_TAISYOKU_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIEIKAN_NAME);
			for(String rckn : receiptKindNameList) {
				SeikyuToukeiMonthlySummaryReceiptDto stmsrDto = new SeikyuToukeiMonthlySummaryReceiptDto();
				stmsrDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
				stmsrDto.setReceiptKindName(rckn);
				seikyuToukeiDailyMonthlyReceiptList.add(stmsrDto);
			}
		}
		//平均項目の算出
		seikyuToukeiDailyMonthlyReceiptList = this.receiptAverageCalc(seikyuToukeiDailyMonthlyReceiptList);

		return seikyuToukeiDailyMonthlyReceiptList;
	}

	/**
	 * 請求統計集計の取得 - レセコン医療助成
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> getSeikyuToukeiMonthlySummaryReceiptIryouList(Integer companyCd, Integer officeCd, Date openDate) {
		//健康保険リストの取得
		List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiDailyMonthlyReceiptList = this.seikyuToukeiMonthlySummaryReceiptDao.selectDailySummaryIryou(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"));
		//未集計の時に空データ作成
		if(seikyuToukeiDailyMonthlyReceiptList == null|| seikyuToukeiDailyMonthlyReceiptList.size() == 0) {
			List<String> receiptKindNameList = new ArrayList<String>() ;
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_BOSHI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SHINSYOUSYA_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_HIBAKU_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_NYUUYOUZI_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_ROUZIN_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SEIKATSUHOGO_NAME);
			receiptKindNameList.add(HmConst.SEIKYU_TOUKEI_SUMMARY_SONOTA_NAME);
			for(String rckn : receiptKindNameList) {
				SeikyuToukeiMonthlySummaryReceiptDto stmsrDto = new SeikyuToukeiMonthlySummaryReceiptDto();
				stmsrDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
				stmsrDto.setReceiptKindName(rckn);
				seikyuToukeiDailyMonthlyReceiptList.add(stmsrDto);
			}
		}
		//平均項目の算出
		seikyuToukeiDailyMonthlyReceiptList = this.receiptAverageCalc(seikyuToukeiDailyMonthlyReceiptList);

		return seikyuToukeiDailyMonthlyReceiptList;
	}

	/**
	 * 請求統計集計の取得 - レセコン項目別
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> getSeikyuToukeiMonthlySummaryReceiptList(Integer companyCd, Integer officeCd, Date openDate, String receiptKbn) {

		List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiTotalMonthlySummaryDtoList = this.seikyuToukeiMonthlySummaryReceiptDao.selectDailySummary(companyCd, officeCd, GrDate.dateToStr(openDate, "yyyyMM"),receiptKbn);

		//平均項目の算出
		seikyuToukeiTotalMonthlySummaryDtoList = this.receiptAverageCalc(seikyuToukeiTotalMonthlySummaryDtoList);

		return seikyuToukeiTotalMonthlySummaryDtoList;
	}

	/**
	 * 請求統計集計の総合計
	 * @return
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> getSeikyuToukeiTotal(List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptKenkouTotal,
			List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptIryouTotal, List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyPrimaryItemReceiptList, List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiTotalMonthlyZihiList) {

		List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiTotalMonthlySummaryList = new ArrayList<SeikyuToukeiMonthlySummaryReceiptDto>();
		SeikyuToukeiMonthlySummaryReceiptDto totalDto = new SeikyuToukeiMonthlySummaryReceiptDto();

		//健康保険合計の合算
		totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiMonthlyReceiptKenkouTotal);
		//医療助成合計の合算
		totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiMonthlyReceiptIryouTotal);
		//自賠責、労災の合算
		totalDto = receiptDtoSumCalc(totalDto, seikyuToukeiMonthlyPrimaryItemReceiptList);
		//窓口負担額(POS会計)を取得
		for(SeikyuToukeiMonthlySummaryReceiptDto stdrDto : seikyuToukeiMonthlyReceiptKenkouTotal) {
			totalDto.setCopaymentAmountPos(stdrDto.getCopaymentAmountPos());
		}
		//自費合計の合算
		for(SeikyuToukeiMonthlySummaryDto stdsDto : seikyuToukeiTotalMonthlyZihiList) {
			totalDto.setKarteCount(totalDto.getKarteCount() + stdsDto.getKarteCount());
			totalDto.setVisitCount(totalDto.getVisitCount() + stdsDto.getVisitCount());
			totalDto.setTotalAmount(totalDto.getTotalAmount() + stdsDto.getTotalAmount());
		}
		seikyuToukeiTotalMonthlySummaryList.add(totalDto);

		seikyuToukeiTotalMonthlySummaryList = this.receiptAverageCalc(seikyuToukeiTotalMonthlySummaryList);

		return seikyuToukeiTotalMonthlySummaryList;
	}

	/**
	 * 健康保険の合計
	 *
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiReceiptSum(List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiMonthlyReceiptItems, Integer receiptKindKbn) {
		//健康保険合計を作成
		SeikyuToukeiMonthlySummaryReceiptDto kenhoDto = new SeikyuToukeiMonthlySummaryReceiptDto();
		List<SeikyuToukeiMonthlySummaryReceiptDto> resultReceiptList = new ArrayList<SeikyuToukeiMonthlySummaryReceiptDto>();
		if(receiptKindKbn == HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_ID) {
			kenhoDto.setReceiptKindName(HmConst.SEIKYU_TOUKEI_SUMMARY_KENKOUHOKEN_NAME);
		}else{
			kenhoDto.setReceiptKindName(HmConst.SEIKYU_TOUKEI_SUMMARY_IRYOUZYOSEI_NAME);
		}

		for(SeikyuToukeiMonthlySummaryReceiptDto stdsDto : seikyuToukeiMonthlyReceiptItems) {
			kenhoDto.setKarteCount(kenhoDto.getKarteCount() + stdsDto.getKarteCount());
			kenhoDto.setVisitCount(kenhoDto.getVisitCount() + stdsDto.getVisitCount());
			kenhoDto.setTotalInjuredCount(kenhoDto.getTotalInjuredCount() + stdsDto.getTotalInjuredCount());
			kenhoDto.setOnePart(kenhoDto.getOnePart() + stdsDto.getOnePart());
			kenhoDto.setTwoPart(kenhoDto.getTwoPart() + stdsDto.getTwoPart());
			kenhoDto.setThreePart(kenhoDto.getThreePart() + stdsDto.getThreePart());
			kenhoDto.setFourPart(kenhoDto.getFourPart() + stdsDto.getFourPart());
			kenhoDto.setFiveOrMorePart(kenhoDto.getFiveOrMorePart() + stdsDto.getFiveOrMorePart());
			kenhoDto.setCopaymentAmount(kenhoDto.getCopaymentAmount() + stdsDto.getCopaymentAmount());
			kenhoDto.setBillingAmount(kenhoDto.getBillingAmount() + stdsDto.getBillingAmount());
			kenhoDto.setTotalAmount(kenhoDto.getTotalAmount() + stdsDto.getTotalAmount());
		}
		//1カルテ当たりの平均来院回数
		if(0 < kenhoDto.getVisitCount() && 0 < kenhoDto.getKarteCount()) {
			kenhoDto.setKarteOfVisitCountRate((float) kenhoDto.getVisitCount() / (float) kenhoDto.getKarteCount());
			kenhoDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(kenhoDto.getKarteOfVisitCountRate()));
		}else {
			kenhoDto.setKarteOfVisitCountRateDsp("0.0");
		}
		//1カルテ当たりの平均負傷数
		if(0 < kenhoDto.getTotalInjuredCount() && 0 < kenhoDto.getKarteCount()) {
			kenhoDto.setKarteOfInjuredCountRate((float) kenhoDto.getTotalInjuredCount() / (float) kenhoDto.getKarteCount());
			kenhoDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(kenhoDto.getKarteOfInjuredCountRate()));
		}else {
			kenhoDto.setKarteOfInjuredCountRateDsp("0.0");
		}
		//1カルテ当たりの金額
		if(0 < kenhoDto.getTotalAmount() && 0 < kenhoDto.getKarteCount()) {
			kenhoDto.setKarteOfTotalAmountRate((float) kenhoDto.getTotalAmount() / (float) kenhoDto.getKarteCount());
			kenhoDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(kenhoDto.getKarteOfTotalAmountRate()));
		}else {
			kenhoDto.setKarteOfTotalAmountRateDsp("0");
		}
		//先頭行に健康保険合計
		resultReceiptList.add(0, kenhoDto);
		return resultReceiptList;
	}

	/**
	 * 総来店客数
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	public Long getTotalHeadCountDays(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate ) {
		return seikyuToukeiMonthlySummaryDao.selectTotalHeadCountMonth(companyCd, officeCd, startDate, endDate);
	}

    /**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 小数点以下第1位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp2(Float val) {

		return val != null ? roundHalfUp(val.toString(), 0) : roundHalfUp("0.0", 0);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * レセコン平均項目の算出
	 * @param seikyuToukeiTotalDailySummaryList
	 * @return
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> receiptAverageCalc(List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiSummaryList){
		for(SeikyuToukeiMonthlySummaryReceiptDto stdsDto : seikyuToukeiSummaryList) {
			//1カルテ当たりの平均来院回数
			if(0 < stdsDto.getVisitCount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfVisitCountRate((float) stdsDto.getVisitCount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfVisitCountRateDsp(floatRoundHalfUp(stdsDto.getKarteOfVisitCountRate()));
			}else {
				stdsDto.setKarteOfVisitCountRateDsp("0.0");
			}
			//1カルテ当たりの平均負傷数
			if(0 < stdsDto.getTotalInjuredCount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfInjuredCountRate((float) stdsDto.getTotalInjuredCount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfInjuredCountRateDsp(floatRoundHalfUp(stdsDto.getKarteOfInjuredCountRate()));
			}else {
				stdsDto.setKarteOfInjuredCountRateDsp("0.0");
			}
			//1カルテ当たりの金額
			if(0 < stdsDto.getTotalAmount() && 0 < stdsDto.getKarteCount()) {
				stdsDto.setKarteOfTotalAmountRate((float) stdsDto.getTotalAmount() / (float) stdsDto.getKarteCount());
				stdsDto.setKarteOfTotalAmountRateDsp(floatRoundHalfUp2(stdsDto.getKarteOfTotalAmountRate()));
			}else {
				stdsDto.setKarteOfTotalAmountRateDsp("0");
			}
		}
		return seikyuToukeiSummaryList;
	}


	/**
	 * 請求統計集計
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 */
	public boolean executionTaskCheck(Integer companyCd,Integer officeCd, Date openDate){
		return this.seikyuToukeiSummaryTaskDao.selectIsExistProcessing(null, null, null, null);
	}

	/**
	 * 窓口負担額(POS会計)を取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 */
	public List<SeikyuToukeiMonthlySummaryReceiptDto> getCopaymentAmountPos(List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiSummaryList, Integer companyCd,Integer officeCd, Timestamp startDate, Timestamp endDate){
		Integer copaymentAmountPos = 0;
		//集計がされている場合に取得
		if(this.seikyuToukeiSummaryTaskDao.selectIsExistProcessed(companyCd, officeCd, GrDate.dateToStr(startDate, "yyyyMM"),GrDate.dateToStr(startDate, "yyyyMM"))) {
			Integer fetchResult = this.seikyuToukeiMonthlySummaryReceiptDao.selectCopaymentAmountPos(companyCd, officeCd, startDate, endDate);
			if(fetchResult != null) {
				copaymentAmountPos = fetchResult;
			}
		}
		for(SeikyuToukeiMonthlySummaryReceiptDto stmsrDto : seikyuToukeiSummaryList) {
			stmsrDto.setCopaymentAmountPos(copaymentAmountPos);
		}
		return seikyuToukeiSummaryList;
	}

	/**
	 * SeikyuToukeiMonthlySummaryReceiptDto同士の合算
	 *
	 */
	public SeikyuToukeiMonthlySummaryReceiptDto receiptDtoSumCalc(SeikyuToukeiMonthlySummaryReceiptDto resultTotalDto, List<SeikyuToukeiMonthlySummaryReceiptDto> seikyuToukeiSummaryList){
		for(SeikyuToukeiMonthlySummaryReceiptDto stmrDto : seikyuToukeiSummaryList) {
			resultTotalDto.setKarteCount(resultTotalDto.getKarteCount() + stmrDto.getKarteCount());
			resultTotalDto.setVisitCount(resultTotalDto.getVisitCount() + stmrDto.getVisitCount());
			resultTotalDto.setTotalInjuredCount(resultTotalDto.getTotalInjuredCount() + stmrDto.getTotalInjuredCount());
			resultTotalDto.setOnePart(resultTotalDto.getOnePart() + stmrDto.getOnePart());
			resultTotalDto.setTwoPart(resultTotalDto.getTwoPart() + stmrDto.getTwoPart());
			resultTotalDto.setThreePart(resultTotalDto.getThreePart() + stmrDto.getThreePart());
			resultTotalDto.setFourPart(resultTotalDto.getFourPart() + stmrDto.getFourPart());
			resultTotalDto.setFiveOrMorePart(resultTotalDto.getFiveOrMorePart() + stmrDto.getFiveOrMorePart());
			resultTotalDto.setCopaymentAmount(resultTotalDto.getCopaymentAmount() + stmrDto.getCopaymentAmount());
			resultTotalDto.setBillingAmount(resultTotalDto.getBillingAmount() + stmrDto.getBillingAmount());
			resultTotalDto.setTotalAmount(resultTotalDto.getTotalAmount() + stmrDto.getTotalAmount());
		}
		return resultTotalDto;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, final Hmma021O1Page page ) throws IOException {
		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("");
		ttmpLine.add("");
		ttmpLine.add("カルテ枚数（枚）");
		ttmpLine.add("延べ来院数（回）");
		ttmpLine.add("1カルテ当たりの平均来院回数（回/枚）");
		ttmpLine.add("総負傷数（部位）");
		ttmpLine.add("1カルテ当たりの平均負傷数（部位/枚）");
		ttmpLine.add("1部位（枚）");
		ttmpLine.add("2部位（枚）");
		ttmpLine.add("3部位（枚）");
		ttmpLine.add("4部位（枚）");
		ttmpLine.add("5部位以上（枚）");
		ttmpLine.add("窓口負担額（POS会計）");
		ttmpLine.add("窓口負担額（円）");
		ttmpLine.add("請求額（円）");
		ttmpLine.add("総金額（円）");
		ttmpLine.add("1カルテ当たりの金額（円/枚）");

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptKenkouItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("健康保険");
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptKenkouTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("健康保険合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmountPos()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptIryouItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("医療助成");
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptIryouTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("医療助成合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyPrimaryItemReceiptItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(dto.getReceiptKindName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryDto dto : page.seikyuToukeiMonthlyZihiItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("自費");
			tmpLine.add(dto.getGoodsGroupName());
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf("-"));
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryDto dto : page.seikyuToukeiMonthlyZihiTotalItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("自費合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf("-"));
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add("-");
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiTotalMonthlyItems ) {
			// CSVに出力する1行を作成
			tmpLine = new ArrayList<String>();	//1行

			//行にデータ追加
			tmpLine.add("総合計");
			tmpLine.add("");
			tmpLine.add(String.valueOf(dto.getKarteCount()));
			tmpLine.add(String.valueOf(dto.getVisitCount()));
			tmpLine.add(dto.getKarteOfVisitCountRateDsp());
			tmpLine.add(String.valueOf(dto.getTotalInjuredCount()));
			tmpLine.add(dto.getKarteOfInjuredCountRateDsp());
			tmpLine.add(String.valueOf(dto.getOnePart()));
			tmpLine.add(String.valueOf(dto.getTwoPart()));
			tmpLine.add(String.valueOf(dto.getThreePart()));
			tmpLine.add(String.valueOf(dto.getFourPart()));
			tmpLine.add(String.valueOf(dto.getFiveOrMorePart()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmountPos()));
			tmpLine.add(String.valueOf(dto.getCopaymentAmount()));
			tmpLine.add(String.valueOf(dto.getBillingAmount()));
			tmpLine.add(String.valueOf(dto.getTotalAmount()));
			tmpLine.add(dto.getKarteOfTotalAmountRateDsp());

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}
		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}


	/**
	 * PDFファイルの作成
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder ,String haUserName, String reportDate, int tableColumnCnt, int[] tableWidth, final Hmma021O1Page page) throws Exception{

		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4.rotate(), DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);
        PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "sales_total.pdf"));
        pdfwriter.setBoxSize("art", new Rectangle(DOC_A4_WIDTH, DOC_A4_HEIGHT));

		//(ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
		//(ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),6);
		//ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
        // 背景色
 		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);

        //文章の出力を開始。
        doc.open();

        //ヘッダーの設定
        HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

        //表紙
        PdfPTable htable1 = new PdfPTable(2);
        int htable1_width[] = {30,70};
        htable1.setWidths(htable1_width);
        //表紙タイトル
        PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n", font_title));
        htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htCell1.setColspan(2);
        htCell1.setBorderColor(new BaseColor(255, 255, 255));
        htable1.addCell(htCell1);
		//作成日
        PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
        hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell1);
        PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrDate.getSysDateTimeStr("yyyy/MM/dd"), font_m15));
        htable1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( haUserName ), font_m15));
        htable1.addCell(hcell4);
		//参照店(選択店舗グループ名)
        PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
        hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell5);
        PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( page.selectTenpoGroupName ), font_m15));
        htable1.addCell(hcell6);

        //表の幅
        htable1.setTotalWidth(COVER_TITLE_WIDTH);
        //rowStart - 書き始める0から始まる行目
        //rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
        //xPos - 書かれるテーブルの左上の x 座標
        //yPos - 書かれるテーブルの左上の y 座標
        htable1.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) / 2, 450, pdfwriter.getDirectContent());

        doc.resetPageCount();
        //改ページ
        doc.newPage();
		//表の出力
        PdfPTable table = new PdfPTable(tableColumnCnt);
        table.setWidths(tableWidth);
        BaseColor titleColor = new BaseColor(255,204,153);
        //ヘッダー
        table.setHeaderRows(1);
    	//
		PdfPCell cell1 = new PdfPCell(new Phrase( "　　　", font_gm));
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setBackgroundColor(titleColor);
		table.addCell(cell1);
		PdfPCell cell2 = new PdfPCell(new Phrase( "　　　" , font_gm));
		cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell2.setBackgroundColor(titleColor);
		table.addCell(cell2);
		PdfPCell cell7 = new PdfPCell(new Phrase( "カルテ枚数(枚)" , font_gm));
		cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell7.setBackgroundColor(titleColor);
		table.addCell(cell7);
		PdfPCell cell3 = new PdfPCell(new Phrase( "延べ来院数(回)" , font_gm));
		cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell3.setBackgroundColor(titleColor);
		table.addCell(cell3);
		PdfPCell cell4 = new PdfPCell(new Phrase( "1カルテ当たりの平均来院回数(回/枚)" , font_gm));
		cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell4.setBackgroundColor(titleColor);
		table.addCell(cell4);
		PdfPCell cell5 = new PdfPCell(new Phrase( "総負傷数(部位）" , font_gm));
		cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell5.setBackgroundColor(titleColor);
		table.addCell(cell5);
		PdfPCell cell6 = new PdfPCell(new Phrase( "1カルテ当たりの平均負傷数(部位/枚)" , font_gm));
		cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell6.setBackgroundColor(titleColor);
		table.addCell(cell6);
		PdfPCell cell8 = new PdfPCell(new Phrase( "1部位(枚)" , font_gm));
		cell8.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell8.setBackgroundColor(titleColor);
		table.addCell(cell8);
		PdfPCell cell9 = new PdfPCell(new Phrase( "2部位(枚)" , font_gm));
		cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell9.setBackgroundColor(titleColor);
		table.addCell(cell9);
		PdfPCell cell10 = new PdfPCell(new Phrase( "3部位(枚)" , font_gm));
		cell10.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell10.setBackgroundColor(titleColor);
		table.addCell(cell10);
		PdfPCell cell11 = new PdfPCell(new Phrase( "4部位(枚)" , font_gm));
		cell11.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell11.setBackgroundColor(titleColor);
		table.addCell(cell11);
		PdfPCell cell12 = new PdfPCell(new Phrase( "5部位以上(枚)" , font_gm));
		cell12.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell12.setBackgroundColor(titleColor);
		table.addCell(cell12);
		PdfPCell cell13 = new PdfPCell(new Phrase( "窓口負担額(POS会計)" , font_gm));
		cell13.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell13.setBackgroundColor(titleColor);
		table.addCell(cell13);
		PdfPCell cell14 = new PdfPCell(new Phrase( "窓口負担額(円)" , font_gm));
		cell14.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell14.setBackgroundColor(titleColor);
		table.addCell(cell14);
		PdfPCell cell15 = new PdfPCell(new Phrase( "請求額(円)" , font_gm));
		cell15.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell15.setBackgroundColor(titleColor);
		table.addCell(cell15);
		PdfPCell cell16 = new PdfPCell(new Phrase( "総金額(円)" , font_gm));
		cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell16.setBackgroundColor(titleColor);
		table.addCell(cell16);
		PdfPCell cell17 = new PdfPCell(new Phrase( "1カルテ当たりの金額(円/枚)" , font_gm));
		cell17.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell17.setBackgroundColor(titleColor);
		table.addCell(cell17);

		//表の幅
        table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);

        int tableRow = 0;
        int index = 0;
      //テーブル内データ作成
        //健康保険
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptKenkouItems ) {
        	index++;
        	tableRow++;
			//大項目名
        	if(index == 1) {
        		PdfPCell cell_kenkou1 =  new PdfPCell(new Phrase("健康保険", font_gm));
    		    cell_kenkou1.setHorizontalAlignment(Element.ALIGN_CENTER);
    		    cell_kenkou1.setRowspan(9);
    		    cell_kenkou1.setBackgroundColor(fieldColor);
    		    table.addCell(cell_kenkou1);
        	}
		    //項目名
		    PdfPCell cell_kenkou2 =  new PdfPCell(new Phrase(dto.getReceiptKindName(), font_gm));
		    cell_kenkou2.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou2);
		    //カルテ枚数（枚）
		    PdfPCell cell_kenkou3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_kenkou3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou3);
		    //延べ来院数（回）
		    PdfPCell cell_kenkou4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_kenkou4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_kenkou5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_kenkou5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou5);
		    //総負傷数（部位）
		    PdfPCell cell_kenkou6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_kenkou6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_kenkou7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_kenkou7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou7);
		    //1部位（枚）
		    PdfPCell cell_kenkou8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_kenkou8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou8);
		    //2部位（枚）
		    PdfPCell cell_kenkou9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_kenkou9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou9);
		    //3部位（枚）
		    PdfPCell cell_kenkou10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_kenkou10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou10);
		    //4部位（枚）
		    PdfPCell cell_kenkou11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_kenkou11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou11);
		    //5部位以上（枚）
		    PdfPCell cell_kenkou12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_kenkou12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_kenkou13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_kenkou13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou13);
		    //窓口負担額（円）
		    PdfPCell cell_kenkou14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_kenkou14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou14);
		    //請求額（円）
		    PdfPCell cell_kenkou15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_kenkou15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou15);
		    //総金額（円）
		    PdfPCell cell_kenkou16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_kenkou16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_kenkou17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_kenkou17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou17);
		}
        //健康保険合計
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptKenkouTotalItems ) {
        	tableRow++;
			//大項目名
        	PdfPCell cell_kenkou1 =  new PdfPCell(new Phrase("健康保険合計", font_gm));
		    cell_kenkou1.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell_kenkou1.setColspan(2);
		    cell_kenkou1.setBackgroundColor(fieldColor);
		    table.addCell(cell_kenkou1);
		    //カルテ枚数（枚）
		    PdfPCell cell_kenkou3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_kenkou3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou3);
		    //延べ来院数（回）
		    PdfPCell cell_kenkou4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_kenkou4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_kenkou5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_kenkou5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou5);
		    //総負傷数（部位）
		    PdfPCell cell_kenkou6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_kenkou6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_kenkou7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_kenkou7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou7);
		    //1部位（枚）
		    PdfPCell cell_kenkou8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_kenkou8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou8);
		    //2部位（枚）
		    PdfPCell cell_kenkou9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_kenkou9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou9);
		    //3部位（枚）
		    PdfPCell cell_kenkou10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_kenkou10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou10);
		    //4部位（枚）
		    PdfPCell cell_kenkou11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_kenkou11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou11);
		    //5部位以上（枚）
		    PdfPCell cell_kenkou12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_kenkou12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_kenkou13 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmountPos()), font_gm));
		    cell_kenkou13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou13);
		    //窓口負担額（円）
		    PdfPCell cell_kenkou14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_kenkou14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou14);
		    //請求額（円）
		    PdfPCell cell_kenkou15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_kenkou15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou15);
		    //総金額（円）
		    PdfPCell cell_kenkou16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_kenkou16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_kenkou17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_kenkou17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_kenkou17);
		}

        index = 0;
        //医療助成
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptIryouItems ) {
        	tableRow++;
        	index++;
        	//大項目名
        	if(index == 1) {
        		PdfPCell cell_iryou1 =  new PdfPCell(new Phrase("医療助成", font_gm));
            	cell_iryou1.setHorizontalAlignment(Element.ALIGN_CENTER);
            	cell_iryou1.setRowspan(7);
            	cell_iryou1.setBackgroundColor(fieldColor);
    		    table.addCell(cell_iryou1);
        	}
		    //項目名
		    PdfPCell cell_iryou2 =  new PdfPCell(new Phrase(dto.getReceiptKindName(), font_gm));
		    cell_iryou2.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou2);
		    //カルテ枚数（枚）
		    PdfPCell cell_iryou3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_iryou3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou3);
		    //延べ来院数（回）
		    PdfPCell cell_iryou4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_iryou4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_iryou5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_iryou5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou5);
		    //総負傷数（部位）
		    PdfPCell cell_iryou6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_iryou6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_iryou7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_iryou7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou7);
		    //1部位（枚）
		    PdfPCell cell_iryou8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_iryou8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou8);
		    //2部位（枚）
		    PdfPCell cell_iryou9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_iryou9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou9);
		    //3部位（枚）
		    PdfPCell cell_iryou10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_iryou10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou10);
		    //4部位（枚）
		    PdfPCell cell_iryou11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_iryou11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou11);
		    //5部位以上（枚）
		    PdfPCell cell_iryou12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_iryou12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_iryou13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_iryou13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou13);
		    //窓口負担額（円）
		    PdfPCell cell_iryou14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_iryou14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou14);
		    //請求額（円）
		    PdfPCell cell_iryou15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_iryou15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou15);
		    //総金額（円）
		    PdfPCell cell_iryou16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_iryou16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_iryou17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_iryou17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou17);
		}

        //医療助成合計
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptIryouTotalItems ) {

        	tableRow++;
			//大項目名
        	PdfPCell cell_iryou1 =  new PdfPCell(new Phrase("医療助成合計", font_gm));
        	cell_iryou1.setHorizontalAlignment(Element.ALIGN_CENTER);
        	cell_iryou1.setColspan(2);
        	cell_iryou1.setBackgroundColor(fieldColor);
		    table.addCell(cell_iryou1);
		    //カルテ枚数（枚）
		    PdfPCell cell_iryou3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_iryou3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou3);
		    //延べ来院数（回）
		    PdfPCell cell_iryou4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_iryou4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_iryou5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_iryou5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou5);
		    //総負傷数（部位）
		    PdfPCell cell_iryou6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_iryou6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_iryou7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_iryou7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou7);
		    //1部位（枚）
		    PdfPCell cell_iryou8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_iryou8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou8);
		    //2部位（枚）
		    PdfPCell cell_iryou9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_iryou9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou9);
		    //3部位（枚）
		    PdfPCell cell_iryou10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_iryou10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou10);
		    //4部位（枚）
		    PdfPCell cell_iryou11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_iryou11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou11);
		    //5部位以上（枚）
		    PdfPCell cell_iryou12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_iryou12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_iryou13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_iryou13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou13);
		    //窓口負担額（円）
		    PdfPCell cell_iryou14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_iryou14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou14);
		    //請求額（円）
		    PdfPCell cell_iryou15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_iryou15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou15);
		    //総金額（円）
		    PdfPCell cell_iryou16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_iryou16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_iryou17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_iryou17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_iryou17);
		}

        //自賠責、労災
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyPrimaryItemReceiptItems ) {
        	tableRow++;
			//大項目名
        	PdfPCell cell_primary1 =  new PdfPCell(new Phrase(dto.getReceiptKindName(), font_gm));
        	cell_primary1.setHorizontalAlignment(Element.ALIGN_CENTER);
        	cell_primary1.setColspan(2);
        	cell_primary1.setBackgroundColor(fieldColor);
		    table.addCell(cell_primary1);
		    //カルテ枚数（枚）
		    PdfPCell cell_primary3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_primary3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary3);
		    //延べ来院数（回）
		    PdfPCell cell_primary4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_primary4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_primary5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_primary5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary5);
		    //総負傷数（部位）
		    PdfPCell cell_primary6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_primary6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_primary7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_primary7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary7);
		    //1部位（枚）
		    PdfPCell cell_primary8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_primary8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary8);
		    //2部位（枚）
		    PdfPCell cell_primary9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_primary9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary9);
		    //3部位（枚）
		    PdfPCell cell_primary10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_primary10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary10);
		    //4部位（枚）
		    PdfPCell cell_primary11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_primary11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary11);
		    //5部位以上（枚）
		    PdfPCell cell_primary12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_primary12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_primary13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_primary13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary13);
		    //窓口負担額（円）
		    PdfPCell cell_primary14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_primary14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary14);
		    //請求額（円）
		    PdfPCell cell_primary15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_primary15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary15);
		    //総金額（円）
		    PdfPCell cell_primary16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_primary16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_primary17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_primary17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_primary17);
		}
		/*        table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		doc.add(table);
				// 改ページ
				doc.newPage();
				//テーブルのクリア
		table.deleteBodyRows();*/
		//
		//PdfPTable zihiTable = new PdfPTable(max_ticket_column + 4);

      //自費
        for( SeikyuToukeiMonthlySummaryDto dto : page.seikyuToukeiMonthlyZihiItems ) {
        	tableRow++;
        	//大項目名
    		PdfPCell cell_zihi1 =  new PdfPCell(new Phrase("自費", font_gm));
    		cell_zihi1.setHorizontalAlignment(Element.ALIGN_CENTER);
    		cell_zihi1.setBackgroundColor(fieldColor);
		    table.addCell(cell_zihi1);
		    //商品グループ名
		    PdfPCell cell_zihi2 =  new PdfPCell(new Phrase(dto.getGoodsGroupName(), font_gm));
		    cell_zihi2.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi2);
		    //カルテ枚数（枚）
		    PdfPCell cell_zihi3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_zihi3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi3);
		    //延べ来院数（回）
		    PdfPCell cell_zihi4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_zihi4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_zihi5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_zihi5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi5);
		    //総負傷数（部位）
		    PdfPCell cell_zihi6 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_zihi7 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi7);
		    //1部位（枚）
		    PdfPCell cell_zihi8 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi8);
		    //2部位（枚）
		    PdfPCell cell_zihi9 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi9);
		    //3部位（枚）
		    PdfPCell cell_zihi10 = new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi10);
		    //4部位（枚）
		    PdfPCell cell_zihi11 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi11);
		    //5部位以上（枚）
		    PdfPCell cell_zihi12 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_zihi13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi13);
		    //窓口負担額（円）
		    PdfPCell cell_zihi14 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi14);
		    //請求額（円）
		    PdfPCell cell_zihi15 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi15);
		    //総金額（円）
		    PdfPCell cell_zihi16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_zihi16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_zihi17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_zihi17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi17);

		    //改ページ処理
        	if (tableRow >= 35) {
        		table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
                table.setLockedWidth(true);
                table.setSpacingAfter(TABLE_SPACING_AFTER);
                doc.add(table);
        		// 改ページ
        		doc.newPage();
        		//テーブルのクリア
                table.deleteBodyRows();
                tableRow = 0;
        	}
		}

      //自費合計
        for( SeikyuToukeiMonthlySummaryDto dto : page.seikyuToukeiMonthlyZihiTotalItems ) {
        	tableRow++;
			//大項目名
        	PdfPCell cell_zihi1 =  new PdfPCell(new Phrase("自費合計", font_gm));
        	cell_zihi1.setHorizontalAlignment(Element.ALIGN_CENTER);
        	cell_zihi1.setColspan(2);
        	cell_zihi1.setBackgroundColor(fieldColor);
		    table.addCell(cell_zihi1);
		    //カルテ枚数（枚）
		    PdfPCell cell_zihi3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_zihi3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi3);
		    //延べ来院数（回）
		    PdfPCell cell_zihi4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_zihi4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_zihi5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_zihi5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi5);
		    //総負傷数（部位）
		    PdfPCell cell_zihi6 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_zihi7 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi7);
		    //1部位（枚）
		    PdfPCell cell_zihi8 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi8);
		    //2部位（枚）
		    PdfPCell cell_zihi9 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi9);
		    //3部位（枚）
		    PdfPCell cell_zihi10 = new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi10);
		    //4部位（枚）
		    PdfPCell cell_zihi11 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi11);
		    //5部位以上（枚）
		    PdfPCell cell_zihi12 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_zihi13 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi13);
		    //窓口負担額（円）
		    PdfPCell cell_zihi14 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi14);
		    //請求額（円）
		    PdfPCell cell_zihi15 =  new PdfPCell(new Phrase("-", font_gm));
		    cell_zihi15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi15);
		    //総金額（円）
		    PdfPCell cell_zihi16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_zihi16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_zihi17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_zihi17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_zihi17);
		}
      //総合計
        for( SeikyuToukeiMonthlySummaryReceiptDto dto : page.seikyuToukeiMonthlyReceiptIryouTotalItems ) {
        	tableRow++;
			//大項目名
        	PdfPCell cell_total1 =  new PdfPCell(new Phrase("総合計", font_gm));
        	cell_total1.setHorizontalAlignment(Element.ALIGN_CENTER);
        	cell_total1.setColspan(2);
        	cell_total1.setBackgroundColor(fieldColor);
		    table.addCell(cell_total1);
		    //カルテ枚数（枚）
		    PdfPCell cell_total3 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteCount()), font_gm));
		    cell_total3.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total3);
		    //延べ来院数（回）
		    PdfPCell cell_total4 =  new PdfPCell(new Phrase(String.valueOf(dto.getVisitCount()), font_gm));
		    cell_total4.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total4);
		    //1カルテ当たりの平均来院回数（回/枚）
		    PdfPCell cell_total5 =  new PdfPCell(new Phrase(dto.getKarteOfVisitCountRateDsp(), font_gm));
		    cell_total5.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total5);
		    //総負傷数（部位）
		    PdfPCell cell_total6 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalInjuredCount()), font_gm));
		    cell_total6.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total6);
		    //1カルテ当たりの平均負傷数（部位/枚）
		    PdfPCell cell_total7 =  new PdfPCell(new Phrase(dto.getKarteOfInjuredCountRateDsp(), font_gm));
		    cell_total7.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total7);
		    //1部位（枚）
		    PdfPCell cell_total8 =  new PdfPCell(new Phrase(String.valueOf(dto.getOnePart()), font_gm));
		    cell_total8.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total8);
		    //2部位（枚）
		    PdfPCell cell_total9 =  new PdfPCell(new Phrase(String.valueOf(dto.getTwoPart()), font_gm));
		    cell_total9.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total9);
		    //3部位（枚）
		    PdfPCell cell_total10 =  new PdfPCell(new Phrase(String.valueOf(dto.getThreePart()), font_gm));
		    cell_total10.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total10);
		    //4部位（枚）
		    PdfPCell cell_total11 =  new PdfPCell(new Phrase(String.valueOf(dto.getFourPart()), font_gm));
		    cell_total11.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total11);
		    //5部位以上（枚）
		    PdfPCell cell_total12 =  new PdfPCell(new Phrase(String.valueOf(dto.getFiveOrMorePart()), font_gm));
		    cell_total12.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total12);
		    //窓口負担額（POS会計）
		    PdfPCell cell_total13 =  new PdfPCell(new Phrase(String.valueOf(page.seikyuToukeiMonthlyReceiptKenkouTotalItems.get(0).getCopaymentAmountPos()), font_gm));
		    cell_total13.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total13);
		    //窓口負担額（円）
		    PdfPCell cell_total14 =  new PdfPCell(new Phrase(String.valueOf(dto.getCopaymentAmount()), font_gm));
		    cell_total14.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total14);
		    //請求額（円）
		    PdfPCell cell_total15 =  new PdfPCell(new Phrase(String.valueOf(dto.getBillingAmount()), font_gm));
		    cell_total15.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total15);
		    //総金額（円）
		    PdfPCell cell_total16 =  new PdfPCell(new Phrase(String.valueOf(dto.getTotalAmount()), font_gm));
		    cell_total16.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total16);
		    //1カルテ当たりの金額（円/枚）
		    PdfPCell cell_total17 =  new PdfPCell(new Phrase(String.valueOf(dto.getKarteOfTotalAmountRateDsp()), font_gm));
		    cell_total17.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell_total17);
		}

        //大項目名
    	PdfPCell cell_raiin1 =  new PdfPCell(new Phrase("総来院人数", font_gm));
    	cell_raiin1.setHorizontalAlignment(Element.ALIGN_CENTER);
    	cell_raiin1.setColspan(2);
	    table.addCell(cell_raiin1);
	    PdfPCell cell_raiin2 =  new PdfPCell(new Phrase(String.valueOf(page.totalHeadCount) + "人", font_gm));
	    cell_raiin2.setHorizontalAlignment(Element.ALIGN_CENTER);
	    table.addCell(cell_raiin2);

   		//表の表示
	    table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
        table.setLockedWidth(true);
        table.setSpacingAfter(TABLE_SPACING_AFTER);
        doc.add(table);
        doc.close();

        return dir;
	}

	/**
	 * HeaderFooter
	 *
	 */
	class HeaderFooter extends PdfPageEventHelper {

		int pagenumber = -1;
		Phrase header = null;

		public void setHeader(String h) {
			pagenumber = -1;
			header = new Phrase(h, font_header);
		}

		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			pagenumber++;

			if (pagenumber < 1)
				return;

			PdfPTable table = new PdfPTable(1);
			table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			table.setLockedWidth(true);
			table.getDefaultCell().setFixedHeight(HEADER_HEIGTH);
			table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(header);
			table.writeSelectedRows(0, -1, DOC_MARGIN_LEFT, DOC_A4_HEIGHT - (DOC_MARGIN_TOP / 2), writer.getDirectContent());

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, page, DOC_A4_WIDTH / 2, DOC_MARGIN_BOTTOM / 2, 0);
		}
	}



}
