package jp.co.groony.hm.web.hmma.logic;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.AcroFields;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfCopyFields;
import com.lowagie.text.pdf.PdfImportedPage;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ContractIssueCourseTicketsDao;
import jp.co.groony.hm.dao.ContractIssueDao;
import jp.co.groony.hm.dao.ContractIssueGoodsSellDao;
import jp.co.groony.hm.dao.ContractSettingDao;
import jp.co.groony.hm.dto.ContractIssueCourseTicketsDto;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractIssueGoodsSellDto;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.hm.logic.JapaneseDateLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 契約書PDFロジック
 * @author shirokawa
 */
public class ContractPdfLogic extends HmmaLogic {

	/**
	 * 契約書発行データDAO
	 */
	public ContractIssueDao contractIssueDao;
	/**
	 * 契約書発行データ（コースチケット）DAO
	 */
	public ContractIssueCourseTicketsDao contractIssueCourseTicketsDao;
	/**
	 * 契約書発行データ（店販商品）DAO
	 */
	public ContractIssueGoodsSellDao contractIssueGoodsSellDao;
	/**
	 * 契約書設定DAO
	 */
	public ContractSettingDao contractSettingDao;

	/**
	 * PDFの入ってるパス
	 */
	private static final String PDF_PATH = "contractpdf";
	/**
	 * 概要書面（入会金有り）のテンプレートPDFのファイル名
	 */
	private static final String OUTLINE_TEMPLATE_PDF_A_FILE_NAME = "g1_a.pdf";
	/**
	 * 概要書面（入会金無し）のテンプレートPDFのファイル名
	 */
	private static final String OUTLINE_TEMPLATE_PDF_B_FILE_NAME = "g1_b.pdf";
	/**
	 * 契約書（2枚目）のデフォルトPDFのファイル名
	 */
	private static final String OUTLINE_DEFAULT_PDF_FILE_NAME = "g2.pdf";
	/**
	 * 契約書（入会金有り）のテンプレートPDFのファイル名
	 */
	private static final String CLAUSE_TEMPLATE_PDF_A_FILE_NAME = "k1_a.pdf";
	/**
	 * 契約書（入会金無し）のテンプレートPDFのファイル名
	 */
	private static final String CLAUSE_TEMPLATE_PDF_B_FILE_NAME = "k1_b.pdf";
	/**
	 * 契約書（約款）のデフォルトPDFのファイル名
	 */
	private static final String CLAUSE_DEFAULT_PDF_FILE_NAME = "k2.pdf";

	/**
	 * 日付用のフォーマット
	 */
	private static final String DATE_FORMAT = "yyyy年MM月dd日";
	/**
	 * 日付用のフォーマット（nullの時）
	 */
	private static final String DATE_FORMAT_BLANK = "　　年　月　日";

	/**
	 * お客様控
	 */
	private static final String HIKAE_KYAKU = "お 客 様 控";
	/**
	 * 店舗控
	 */
	private static final String HIKAE_TENPO = "店　舗　控";

	/**
	 * 出力するPDFの区分（概要書面）
	 */
	private static final String PDF_KBN_OUTLINE = "1";
	/**
	 * 出力するPDFの区分（契約書）
	 */
	private static final String PDF_KBN_CLAUSE = "2";

	/**
	 * 概要書面PDFを作成する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	public String createPdfOutline(Integer companyCd, Integer officeCd, String termId, Long reservationCd) throws IOException, DocumentException{

		ContractSettingDto cs = this.contractSettingDao.selectById(companyCd, officeCd);
		if(cs == null)return null;

		ContractIssueDto ci = this.contractIssueDao.selectById(companyCd, officeCd, termId, reservationCd);
		if(ci == null || !ci.isContractIssueFlag())return null;

		List<ContractIssueCourseTicketsDto> cictList = this.contractIssueCourseTicketsDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
		List<ContractIssueGoodsSellDto>  cigsList = this.contractIssueGoodsSellDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);

		//一時書き込み先
		String tempPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + cs.getCompanyCd().toString() + "_" + GrStr.getRandomStr() + File.separator;

		GrFile.makeDirectory(tempPath);

		String page1Path = this.createTemplatePdf(tempPath, PDF_KBN_OUTLINE, HIKAE_KYAKU, cs, ci, cictList, cigsList);

		String page2Path = this.createPdfOutline2Page(tempPath, cs, ci);

		String page3Path = this.createTemplatePdf(tempPath, PDF_KBN_OUTLINE, HIKAE_TENPO, cs, ci, cictList, cigsList);

		String page4Path = page2Path;

		String outlinePdfPath = tempPath + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".pdf";

		PdfCopyFields copy = new PdfCopyFields(new FileOutputStream(outlinePdfPath), PdfWriter.VERSION_1_7);

		PdfReader reader1 = new PdfReader(page1Path);
		copy.addDocument(reader1);
		reader1.close();

		PdfReader reader2 = new PdfReader(page2Path);
		copy.addDocument(reader2);
		reader2.close();

		PdfReader reader3 = new PdfReader(page3Path);
		copy.addDocument(reader3);
		reader3.close();

		PdfReader reader4 = new PdfReader(page4Path);
		copy.addDocument(reader4);
		reader4.close();


		copy.close();

		return outlinePdfPath;

	}

	/**
	 * 契約書PDFを作成する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	public String createPdfClause(Integer companyCd, Integer officeCd, String termId, Long reservationCd) throws IOException, DocumentException{

		ContractSettingDto cs = this.contractSettingDao.selectById(companyCd, officeCd);
		if(cs == null)return null;

		ContractIssueDto ci = this.contractIssueDao.selectById(companyCd, officeCd, termId, reservationCd);
		if(ci == null || !ci.isContractIssueFlag())return null;

		List<ContractIssueCourseTicketsDto> cictList = this.contractIssueCourseTicketsDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
		List<ContractIssueGoodsSellDto>  cigsList = this.contractIssueGoodsSellDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);

		//一時書き込み先
		String tempPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + cs.getCompanyCd().toString() + "_" + GrStr.getRandomStr() + File.separator;

		GrFile.makeDirectory(tempPath);

		String page1Path = this.createTemplatePdf(tempPath, PDF_KBN_CLAUSE, HIKAE_KYAKU, cs, ci, cictList, cigsList);

		String page2Path;
		if(cs.isCsOutlinePdfUploadFlag()){
			page2Path =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				cs.getCompanyCd().toString() + File.separator +
				HmConst.OFFICE_FOLDER_NAME + File.separator +
				cs.getOfficeCd().toString() + File.separator +
				HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
				HmConst.CLAUSE_PDF_FILE_NAME;
		}else{
			page2Path =
				this.hmProp.rPropStr(HmConst.WEBAPP_PATH_PROPKEY) + File.separator +
				HmConst.IMAGE_FOLDER__NAME + File.separator +
				PDF_PATH + File.separator +
				CLAUSE_DEFAULT_PDF_FILE_NAME;
		}

		String page3Path = this.createTemplatePdf(tempPath, PDF_KBN_CLAUSE, HIKAE_TENPO, cs, ci, cictList, cigsList);

		String page4Path = page2Path;

		String clausePdfPath = tempPath + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".pdf";

		PdfCopyFields copy = new PdfCopyFields(new FileOutputStream(clausePdfPath), PdfWriter.VERSION_1_7);

		PdfReader reader1 = new PdfReader(page1Path);
		copy.addDocument(reader1);
		reader1.close();

		PdfReader reader2 = new PdfReader(page2Path);
		copy.addDocument(reader2);
		reader2.close();

		PdfReader reader3 = new PdfReader(page3Path);
		copy.addDocument(reader3);
		reader3.close();

		PdfReader reader4 = new PdfReader(page4Path);
		copy.addDocument(reader4);
		reader4.close();

		copy.close();

		return clausePdfPath;

	}

	/**
	 * プレビュー用の概要書面（2枚目）PDF作成
	 * @param companyCd
	 * @param basePdfPath
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	public String createPdfOutlinePreview(String basePdfPath, String tempPath) throws IOException, DocumentException{

		if(basePdfPath == null){
			basePdfPath =
				this.hmProp.rPropStr(HmConst.WEBAPP_PATH_PROPKEY) + File.separator +
				HmConst.IMAGE_FOLDER__NAME + File.separator +
				PDF_PATH + File.separator +
				OUTLINE_DEFAULT_PDF_FILE_NAME;
		}

		return this.createPdfOutline2PagePdf(tempPath, basePdfPath, GrDate.getSysTimestamp(), "担当者名");

	}

	/**
	 * テンプレートを元にPDFを作成する
	 * @param tempPath
	 * @param pdfKbn
	 * @param cs
	 * @param ci
	 * @param cictList
	 * @param cigsList
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	private String createTemplatePdf(String tempPath, String pdfKbn, String hikae, ContractSettingDto cs, ContractIssueDto ci,
			List<ContractIssueCourseTicketsDto> cictList, List<ContractIssueGoodsSellDto> cigsList) throws IOException, DocumentException{

		String templatePdfPath =
			this.hmProp.rPropStr(HmConst.WEBAPP_PATH_PROPKEY) + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator +
			PDF_PATH + File.separator;

		if(pdfKbn.equals(PDF_KBN_OUTLINE)){
			if(cs.isCsEntranceFeeFlag()){
				templatePdfPath += OUTLINE_TEMPLATE_PDF_A_FILE_NAME;
			}else{
				templatePdfPath += OUTLINE_TEMPLATE_PDF_B_FILE_NAME;
			}
		}else if(pdfKbn.equals(PDF_KBN_CLAUSE)){
			if(cs.isCsEntranceFeeFlag()){
				templatePdfPath += CLAUSE_TEMPLATE_PDF_A_FILE_NAME;
			}else{
				templatePdfPath += CLAUSE_TEMPLATE_PDF_B_FILE_NAME;
			}
		}else{
			return null;
		}

		String tempPdfPath = tempPath + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".pdf";

		PdfReader reader = new PdfReader(templatePdfPath);
		PdfStamper stamper= new PdfStamper(reader, new FileOutputStream(tempPdfPath), PdfWriter.VERSION_1_7);
		AcroFields form = stamper.getAcroFields();

		HmProp hmProp = new HmProp();
		String fontsPath = hmProp.rPropStr("fonts.path");
		BaseFont bf = BaseFont.createFont(fontsPath + File.separator + "Kosugi-Regular.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
		form.addSubstitutionFont(bf);
		for (Object key : form.getFields().keySet()) {
			form.setFieldProperty(String.valueOf(key), "textfont", bf, null);
		}

		form.setField("hikae", hikae);

		if(pdfKbn.equals(PDF_KBN_OUTLINE) || ci.isCiPrintKyaNamePrintFlag()){
			form.setField("kokyakuname", ci.getCiPrintKyaName());
		}

		form.setField("keiyakubi", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintContractDate(), DATE_FORMAT), DATE_FORMAT_BLANK));

		if(pdfKbn.equals(PDF_KBN_CLAUSE)){
			//契約書のみの項目
			form.setField("keiyakubanngou", ci.getCiPrintContractNo());
			form.setField("tanntousya", ci.getCiPrintTantouName());
			form.setField("furigana", ci.getCiPrintKyaFurigana());
			if(ci.isCiPrintKyaBirthdayWarekiFlag()){
				form.setField("seinenngappi", GrStr.nullChanged(JapaneseDateLogic.getJapaneseDateFormat(ci.getCiPrintKyaBirthday()), DATE_FORMAT_BLANK));
			}else{
				form.setField("seinenngappi", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintKyaBirthday(), DATE_FORMAT), DATE_FORMAT_BLANK));
			}
			form.setField("kaiinnbanngou", ci.getCiPrintKyaPublicKaiinNo());
			form.setField("jitakuyuubinnbanngou", ci.getCiPrintKyaPostNo());
			form.setField("rennrakusaki", ci.getCiPrintKyaTel());
			form.setField("jitakujyuusyo", ci.getCiPrintKyaAddress());
			if(ci.getCiPrintKyaSyokugyoCd() != null){
				form.setField("syokugyou", this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD, ci.getCiPrintKyaSyokugyoCd()));
			}
			form.setField("kinnmusaki", ci.getCiPrintKyaKinmuSakiMei());
			form.setField("kinnmusakiyuubinnbanngou", ci.getCiPrintKyaKinmuSakiPost());
			form.setField("kinnmusakijyuusyo", ci.getCiPrintKyaKinmuSakiAdd());
		}

		if(cs.isCsEntranceFeeFlag()){
			form.setField("nyuukaikikan1", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintEntranceStartDate(), DATE_FORMAT), DATE_FORMAT_BLANK));
			form.setField("nyuukaikikan2", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintEntranceEndDate(), DATE_FORMAT), DATE_FORMAT_BLANK));
			form.setField("nyuukaikinn", GrNumeric.convNumberFormat(ci.getEntranceFeeTotal().longValue()));
		}
		form.setField("teikyoukikann1", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintServiceStartDate(), DATE_FORMAT), DATE_FORMAT_BLANK));
		form.setField("teikyoukikann2", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintServiceEndDate(), DATE_FORMAT), DATE_FORMAT_BLANK));


		Integer courseTicketsSaleProceedsTotal = 0;
		Integer courseTicketsWorkingMinsTotal = 0;
		Integer courseTicketsTotalRoundTotal = 0;

		if(cictList.size() >= 1){
			ContractIssueCourseTicketsDto cict = cictList.get(0);
			Integer saleProceeds = cict.getSaleProceeds();
			courseTicketsSaleProceedsTotal += saleProceeds;
			Integer workingMins = GrDate.TimestampToMinute(cict.getTotalWorkingMins());
			courseTicketsWorkingMinsTotal += workingMins;
			Integer totalRound = cict.getTotalRound();
			courseTicketsTotalRoundTotal += totalRound;
			form.setField("ticket1", cict.getGoodsName());
			form.setField("jikann1", Integer.valueOf(Double.valueOf(Math.ceil(workingMins.doubleValue() / totalRound.doubleValue())).intValue()).toString());
			form.setField("tanka1", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / totalRound.doubleValue())).longValue()));
			form.setField("kaisuu1", totalRound.toString());
			form.setField("soujikann1", workingMins.toString());
			form.setField("kinngaku1", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("ticket1", "");
			form.setField("jikann1", "");
			form.setField("tanka1", "");
			form.setField("kaisuu1", "");
			form.setField("soujikann1", "");
			form.setField("kinngaku1", "");
		}

		if(cictList.size() >= 2){
			ContractIssueCourseTicketsDto cict = cictList.get(1);
			Integer saleProceeds = cict.getSaleProceeds();
			courseTicketsSaleProceedsTotal += saleProceeds;
			Integer workingMins = GrDate.TimestampToMinute(cict.getTotalWorkingMins());
			courseTicketsWorkingMinsTotal += workingMins;
			Integer totalRound = cict.getTotalRound();
			courseTicketsTotalRoundTotal += totalRound;
			form.setField("ticket2", cict.getGoodsName());
			form.setField("jikann2", Integer.valueOf(Double.valueOf(Math.ceil(workingMins.doubleValue() / totalRound.doubleValue())).intValue()).toString());
			form.setField("tanka2", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / totalRound.doubleValue())).longValue()));
			form.setField("kaisuu2", totalRound.toString());
			form.setField("soujikann2", workingMins.toString());
			form.setField("kinngaku2", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("ticket2", "");
			form.setField("jikann2", "");
			form.setField("tanka2", "");
			form.setField("kaisuu2", "");
			form.setField("soujikann2", "");
			form.setField("kinngaku2", "");
		}

		if(cictList.size() >= 3){
			ContractIssueCourseTicketsDto cict = cictList.get(2);
			Integer saleProceeds = cict.getSaleProceeds();
			courseTicketsSaleProceedsTotal += saleProceeds;
			Integer workingMins = GrDate.TimestampToMinute(cict.getTotalWorkingMins());
			courseTicketsWorkingMinsTotal += workingMins;
			Integer totalRound = cict.getTotalRound();
			courseTicketsTotalRoundTotal += totalRound;
			form.setField("ticket3", cict.getGoodsName());
			form.setField("jikann3", Integer.valueOf(Double.valueOf(Math.ceil(workingMins.doubleValue() / totalRound.doubleValue())).intValue()).toString());
			form.setField("tanka3", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / totalRound.doubleValue())).longValue()));
			form.setField("kaisuu3", totalRound.toString());
			form.setField("soujikann3", workingMins.toString());
			form.setField("kinngaku3", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("ticket3", "");
			form.setField("jikann3", "");
			form.setField("tanka3", "");
			form.setField("kaisuu3", "");
			form.setField("soujikann3", "");
			form.setField("kinngaku3", "");
		}

		if(cictList.size() >= 4){
			ContractIssueCourseTicketsDto cict = cictList.get(3);
			Integer saleProceeds = cict.getSaleProceeds();
			courseTicketsSaleProceedsTotal += saleProceeds;
			Integer workingMins = GrDate.TimestampToMinute(cict.getTotalWorkingMins());
			courseTicketsWorkingMinsTotal += workingMins;
			Integer totalRound = cict.getTotalRound();
			courseTicketsTotalRoundTotal += totalRound;
			form.setField("ticket4", cict.getGoodsName());
			form.setField("jikann4", Integer.valueOf(Double.valueOf(Math.ceil(workingMins.doubleValue() / totalRound.doubleValue())).intValue()).toString());
			form.setField("tanka4", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / totalRound.doubleValue())).longValue()));
			form.setField("kaisuu4", totalRound.toString());
			form.setField("soujikann4", workingMins.toString());
			form.setField("kinngaku4", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("jikann4", "");
			form.setField("tanka4", "");
			form.setField("kaisuu4", "");
			form.setField("soujikann4", "");
			form.setField("kinngaku4", "");
		}

		form.setField("soukaisuu", courseTicketsTotalRoundTotal.toString());
		form.setField("goukeijikann", courseTicketsWorkingMinsTotal.toString());
		form.setField("kinngaku5", GrNumeric.convNumberFormat(courseTicketsSaleProceedsTotal.longValue()));


		Integer goodsSelSaleProceedsTotal = 0;
		Integer goodsSelSaleAmountTotal = 0;

		if(cigsList.size() >= 1){
			ContractIssueGoodsSellDto cigs = cigsList.get(0);
			Integer amount = cigs.getAmount();
			goodsSelSaleAmountTotal += amount;
			Integer saleProceeds = cigs.getSaleProceeds();
			goodsSelSaleProceedsTotal += saleProceeds;
			form.setField("tennpan1", cigs.getGoodsName());
			form.setField("syurui1", cigs.getGoodsSellKind());
			form.setField("tanka5", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / amount.doubleValue())).longValue()));
			form.setField("suuryou1", amount.toString());
			form.setField("kinngaku6", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("tennpan1", "");
			form.setField("syurui1", "");
			form.setField("tanka5", "");
			form.setField("suuryou1", "");
			form.setField("kinngaku6", "");
		}

		if(cigsList.size() >= 2){
			ContractIssueGoodsSellDto cigs = cigsList.get(1);
			Integer amount = cigs.getAmount();
			goodsSelSaleAmountTotal += amount;
			Integer saleProceeds = cigs.getSaleProceeds();
			goodsSelSaleProceedsTotal += saleProceeds;
			form.setField("tennpan2", cigs.getGoodsName());
			form.setField("syurui2", cigs.getGoodsSellKind());
			form.setField("tanka6", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / amount.doubleValue())).longValue()));
			form.setField("suuryou2", amount.toString());
			form.setField("kinngaku7", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("tennpan2", "");
			form.setField("syurui2", "");
			form.setField("tanka6", "");
			form.setField("suuryou2", "");
			form.setField("kinngaku7", "");
		}

		if(cigsList.size() >= 3){
			ContractIssueGoodsSellDto cigs = cigsList.get(2);
			Integer amount = cigs.getAmount();
			goodsSelSaleAmountTotal += amount;
			Integer saleProceeds = cigs.getSaleProceeds();
			goodsSelSaleProceedsTotal += saleProceeds;
			form.setField("tennpan3", cigs.getGoodsName());
			form.setField("syurui3", cigs.getGoodsSellKind());
			form.setField("tanka7", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / amount.doubleValue())).longValue()));
			form.setField("suuryou3", amount.toString());
			form.setField("kinngaku8", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("tennpan3", "");
			form.setField("syurui3", "");
			form.setField("tanka7", "");
			form.setField("suuryou3", "");
			form.setField("kinngaku8", "");
		}

		if(cigsList.size() >= 4){
			ContractIssueGoodsSellDto cigs = cigsList.get(3);
			Integer amount = cigs.getAmount();
			goodsSelSaleAmountTotal += amount;
			Integer saleProceeds = cigs.getSaleProceeds();
			goodsSelSaleProceedsTotal += saleProceeds;
			form.setField("tennpan4", cigs.getGoodsName());
			form.setField("syurui4", cigs.getGoodsSellKind());
			form.setField("tanka8", GrNumeric.convNumberFormat(Double.valueOf(Math.ceil(saleProceeds.doubleValue() / amount.doubleValue())).longValue()));
			form.setField("suuryou4", amount.toString());
			form.setField("kinngaku9", GrNumeric.convNumberFormat(saleProceeds.longValue()));
		}else{
			form.setField("tennpan4", "");
			form.setField("syurui4", "");
			form.setField("tanka8", "");
			form.setField("suuryou4", "");
			form.setField("kinngaku9", "");
		}

		form.setField("suuryou5", goodsSelSaleAmountTotal.toString());
		form.setField("kinngaku10", GrNumeric.convNumberFormat(goodsSelSaleProceedsTotal.longValue()));

		Integer saleProceedsTotal = ci.getEntranceFeeTotal() + courseTicketsSaleProceedsTotal + goodsSelSaleProceedsTotal;
		form.setField("kinngaku11", GrNumeric.convNumberFormat(saleProceedsTotal.longValue()));

		//お支払方法区分 ショッピングクレジットの場合
		if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_SHOPPING_CREDIT.equals(ci.getCiPrintPaymentKbn())){

			form.setField("shiharaihouhou1", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPaymentKbn()) + "（" + ci.getCiPrintPaymentCount().toString() + "回）");
			form.setField("shiharaihouhou2", "");
			form.setField("shiharaihouhou3", "");

			form.setField("oshiharaijiki1", "クレジット会社名：" + GrStr.nullChanged(ci.getCiPrintPaymentCreditCompanyName(), "       　"));//最後の半角スペース切り捨てられるからnullとき埋めるスペースの最後を全角にする
			String paymentDebitDay = (ci.getCiPrintPaymentDebitDay() != null) ? ci.getCiPrintPaymentDebitDay().toString() : "  ";
			String paymentDate = (ci.getCiPrintPaymentDate() != null) ? GrDate.timestampToStr(ci.getCiPrintPaymentDate(), "yyyy年MM月") : "    年  月";
			form.setField("oshiharaijiki2", paymentDate + "より毎月" + paymentDebitDay + "日引落");
			form.setField("oshiharaijiki3", "");

			form.setField("kinngaku12", shapePaymentAmount(pdfKbn, "初回：", (ci.getCiPrintPaymentAmountFirst() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPaymentAmountFirst().longValue()) : ""));
			form.setField("kinngaku13", shapePaymentAmount(pdfKbn, "最終回：", (ci.getCiPrintPaymentAmountLast() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPaymentAmountLast().longValue()) : ""));
			form.setField("kinngaku14", shapePaymentAmount(pdfKbn, "通常各回：", (ci.getCiPrintPaymentAmountUsually() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPaymentAmountUsually().longValue()) : ""));
		}
		//お支払方法区分 ショッピングクレジット以外の場合
		else {

			//お支払方法区分 現金 又は お振込み 又は デビットカード 又は クレジット一括 又は 商品券 又は 電子マネー 又は 後払い
			if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_BRING.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_TRANSFER.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEBIT_CARD.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_SINGLE.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_GIFT_CERTIFICATES.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_ELECTRONIC_MONEY.equals(ci.getCiPrintPaymentKbn())
					|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEFERRED_PAYMENT.equals(ci.getCiPrintPaymentKbn())){

				form.setField("shiharaihouhou1", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPaymentKbn()));
				form.setField("oshiharaijiki1", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPaymentDate(), DATE_FORMAT), DATE_FORMAT_BLANK));
				form.setField("kinngaku12", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPaymentAmount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPaymentAmount().longValue()) : ""));
			}
			//お支払方法区分 クレジット分割
			else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_INSTALLMENTS.equals(ci.getCiPrintPaymentKbn())){

				form.setField("shiharaihouhou1", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPaymentKbn()) + "（" + ci.getCiPrintPaymentCount().toString() + "回）");
				form.setField("oshiharaijiki1", "各カード会社の規定による");
				form.setField("kinngaku12", "各カード会社の規定による");
			}
			//お支払方法区分 その他
			else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_OTHER.equals(ci.getCiPrintPaymentKbn())) {

				String paymentName = this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPaymentKbn()) + "（" + (ci.getCiPrintPaymentOther() != null ? ci.getCiPrintPaymentOther() : "");
				for(int length = GrStr.getByteLength(paymentName) ; length < 29 ; length = GrStr.getByteLength(paymentName += " "));
				paymentName += "）";
				paymentName = paymentName.replaceAll("  ", "　");
				form.setField("shiharaihouhou1", paymentName);
				form.setField("oshiharaijiki1", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPaymentDate(), DATE_FORMAT), DATE_FORMAT_BLANK));
				form.setField("kinngaku12", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPaymentAmount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPaymentAmount().longValue()) : ""));
			}

			//お支払方法2が有効
			if(ci.isCiPrintPayment2Enable()) {

				//お支払方法区分 現金 又は お振込み 又は デビットカード 又は クレジット一括 又は 商品券 又は 電子マネー 又は 後払い
				if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_BRING.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_TRANSFER.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEBIT_CARD.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_SINGLE.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_GIFT_CERTIFICATES.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_ELECTRONIC_MONEY.equals(ci.getCiPrintPayment2Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEFERRED_PAYMENT.equals(ci.getCiPrintPayment2Kbn())){

					form.setField("shiharaihouhou2", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment2Kbn()));
					form.setField("oshiharaijiki2", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPayment2Date(), DATE_FORMAT), DATE_FORMAT_BLANK));
					form.setField("kinngaku13", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPayment2Amount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPayment2Amount().longValue()) : ""));
				}
				//お支払方法区分 クレジット分割
				else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_INSTALLMENTS.equals(ci.getCiPrintPayment2Kbn())){

					form.setField("shiharaihouhou2", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment2Kbn()) + "（" + ci.getCiPrintPayment2Count().toString() + "回）");
					form.setField("oshiharaijiki2", "各カード会社の規定による");
					form.setField("kinngaku13", "各カード会社の規定による");
				}
				//お支払方法区分 その他
				else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_OTHER.equals(ci.getCiPrintPayment2Kbn())) {

					String paymentName = this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment2Kbn()) + "（" + (ci.getCiPrintPayment2Other() != null ? ci.getCiPrintPayment2Other() : "");
					for(int length = GrStr.getByteLength(paymentName) ; length < 29 ; length = GrStr.getByteLength(paymentName += " "));
					paymentName += "）";
					paymentName = paymentName.replaceAll("  ", "　");
					form.setField("shiharaihouhou2", paymentName);
					form.setField("oshiharaijiki2", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPayment2Date(), DATE_FORMAT), DATE_FORMAT_BLANK));
					form.setField("kinngaku13", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPayment2Amount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPayment2Amount().longValue()) : ""));
				}

			}else {

				form.setField("shiharaihouhou2", "");
				form.setField("oshiharaijiki2", "");
				form.setField("kinngaku13", "");
			}

			//お支払方法3が有効
			if(ci.isCiPrintPayment2Enable() && ci.isCiPrintPayment3Enable()) {

				//お支払方法区分 現金 又は お振込み 又は デビットカード 又は クレジット一括 又は 商品券 又は 電子マネー 又は 後払い
				if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_BRING.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CASH_TRANSFER.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEBIT_CARD.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_SINGLE.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_GIFT_CERTIFICATES.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_ELECTRONIC_MONEY.equals(ci.getCiPrintPayment3Kbn())
						|| HmConst.CONTRACT_ISSUE_PAYMENT_KBN_DEFERRED_PAYMENT.equals(ci.getCiPrintPayment3Kbn())){

					form.setField("shiharaihouhou3", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment3Kbn()));
					form.setField("oshiharaijiki3", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPayment3Date(), DATE_FORMAT), DATE_FORMAT_BLANK));
					form.setField("kinngaku14", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPayment3Amount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPayment3Amount().longValue()) : ""));
				}
				//お支払方法区分 クレジット分割
				else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_CREDIT_CARD_INSTALLMENTS.equals(ci.getCiPrintPayment3Kbn())){

					form.setField("shiharaihouhou3", this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment3Kbn()) + "（" + ci.getCiPrintPayment3Count().toString() + "回）");
					form.setField("oshiharaijiki3", "各カード会社の規定による");
					form.setField("kinngaku14", "各カード会社の規定による");
				}
				//お支払方法区分 その他
				else if(HmConst.CONTRACT_ISSUE_PAYMENT_KBN_OTHER.equals(ci.getCiPrintPayment3Kbn())) {

					String paymentName = this.hmCommonLogic.getItemName(HmConst.HCD_CONTRACT_ISSUE_PAYMENT_KBN, ci.getCiPrintPayment3Kbn()) + "（" + (ci.getCiPrintPayment3Other() != null ? ci.getCiPrintPayment3Other() : "");
					for(int length = GrStr.getByteLength(paymentName) ; length < 29 ; length = GrStr.getByteLength(paymentName += " "));
					paymentName += "）";
					paymentName = paymentName.replaceAll("  ", "　");
					form.setField("shiharaihouhou3", paymentName);
					form.setField("oshiharaijiki3", GrStr.nullChanged(GrDate.timestampToStr(ci.getCiPrintPayment3Date(), DATE_FORMAT), DATE_FORMAT_BLANK));
					form.setField("kinngaku14", shapePaymentAmount(pdfKbn, "", (ci.getCiPrintPayment3Amount() != null) ? "￥" + GrNumeric.convNumberFormat(ci.getCiPrintPayment3Amount().longValue()) : ""));
				}
			}else {

				form.setField("shiharaihouhou3", "");
				form.setField("oshiharaijiki3", "");
				form.setField("kinngaku14", "");
			}

		}

		if(pdfKbn.equals(PDF_KBN_CLAUSE)){
			//契約書のみの項目
			if(cs.isCsAdvancesConservationFlag()){
				form.setField("maeukekinnhozennsochi", "・行っています。具体的には" + GrStr.nullChanged(cs.getCsAdvancesConservationContent(), ""));
			}else{
				form.setField("maeukekinnhozennsochi", "・行っていません。");
			}
		}

		form.setField("kaisyamei", ci.getCiPrintCorporateName());
		form.setField("daihyousyamei", ci.getCiPrintCorporateRepresentativeName());
		form.setField("syozaichi", ci.getCiPrintCorporateAddress());
		form.setField("TEL", ci.getCiPrintCorporateTel());

		if(pdfKbn.equals(PDF_KBN_CLAUSE)){
			//契約書のみの項目
			if(ci.isCiPrintCorporateSellerFlag()){
				form.setField("kaisyamei2", ci.getCiPrintCorporateSellerName());
				form.setField("daihyousyamei2", ci.getCiPrintCorporateSellerRepresentativeName());
				form.setField("syozaichi2", ci.getCiPrintCorporateSellerAddress());
				form.setField("TEL2", ci.getCiPrintCorporateSellerTel());
			}else{
				form.setField("kaisyamei2", "");
				form.setField("daihyousyamei2", "");
				form.setField("syozaichi2", "");
				form.setField("TEL2", "");
			}
		}

		stamper.setFormFlattening(true);
		stamper.close();
		reader.close();

		return tempPdfPath;

	}

	/**
	 * お支払方法の金額の部分を整形する
	 * @param pdfKbn
	 * @param leftVal
	 * @param rightVal
	 * @return
	 */
	private String shapePaymentAmount(String pdfKbn, String leftVal, String rightVal) {
		int charCnt = 0;
		if(pdfKbn.equals(PDF_KBN_OUTLINE)) charCnt = 27;
		else if(pdfKbn.equals(PDF_KBN_CLAUSE)) charCnt = 32;
		for(int length = GrStr.getByteLength(leftVal) ; length < charCnt - GrStr.getByteLength(rightVal) ; length = GrStr.getByteLength(leftVal+=" "));
		return leftVal + rightVal;
	}

	/**
	 * 概要書面の2ページ目を作成する
	 * @param tempPath
	 * @param cs
	 * @param ci
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	private String createPdfOutline2Page(String tempPath, ContractSettingDto cs, ContractIssueDto ci) throws IOException, DocumentException{

		String basePdfPath;
		if(cs.isCsOutlinePdfUploadFlag()){
			basePdfPath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				cs.getCompanyCd().toString() + File.separator +
				HmConst.OFFICE_FOLDER_NAME + File.separator +
				cs.getOfficeCd().toString() + File.separator +
				HmConst.CONTRACT_PDF_FOLDER_NAME + File.separator +
				HmConst.OUTLINE_PDF_FILE_NAME;
		}else{
			basePdfPath =
				this.hmProp.rPropStr(HmConst.WEBAPP_PATH_PROPKEY) + File.separator +
				HmConst.IMAGE_FOLDER__NAME + File.separator +
				PDF_PATH + File.separator +
				OUTLINE_DEFAULT_PDF_FILE_NAME;
		}

		return this.createPdfOutline2PagePdf(tempPath, basePdfPath, ci.getCiPrintContractDate(), ci.getCiPrintTantouName());

	}

	/**
	 * 概要書面の2ページ目を作成する（PDF作成部分）
	 * @param tempPath
	 * @param basePdfPath
	 * @param contractDate
	 * @param tantouName
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	private String createPdfOutline2PagePdf(String tempPath, String basePdfPath, Timestamp contractDate, String tantouName) throws IOException, DocumentException{

		String contractDateStr = (contractDate != null) ? GrDate.timestampToStr(contractDate, DATE_FORMAT) : "　　年　月　日";

		String tempPdfPath = tempPath + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + ".pdf";

		Document doc = new Document(PageSize.A4, 40, 40, 710, 40);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(tempPdfPath));
		pdfwriter.setPdfVersion(PdfWriter.VERSION_1_7);

		doc.open();

		PdfReader pr = new PdfReader(basePdfPath);
		PdfImportedPage page = pdfwriter.getImportedPage(pr, 1);
		PdfContentByte pcb = pdfwriter.getDirectContent();
		pcb.addTemplate(page, 0, 0);

		Font font16 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H",BaseFont.NOT_EMBEDDED), 16F, -1, Color.BLACK);
		Font font10_5 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H",BaseFont.NOT_EMBEDDED), 10.5F, -1, Color.BLACK);

		PdfPTable table1 = new PdfPTable(1);
		table1.setWidthPercentage(100);

		Phrase signature = new Phrase();
		signature.add(new Paragraph("ご署名欄", font16));
		signature.add(new Paragraph("（ご署名捺印ください）", font10_5));
		PdfPCell cell1 = new PdfPCell(signature);
		cell1.setBorder(Rectangle.NO_BORDER);
		cell1.setPaddingBottom(10f);
		table1.addCell(cell1);
		PdfPCell cell2 = new PdfPCell(new Paragraph("本人：" + contractDateStr + "                                                                ㊞", font16));
		cell2.setBorder(Rectangle.NO_BORDER);
		table1.addCell(cell2);
		PdfPCell cell3 = new PdfPCell(new Paragraph("担当：" + contractDateStr + "  " + GrStr.nullChanged(tantouName, ""), font16));
		cell3.setBorder(Rectangle.NO_BORDER);
		table1.addCell(cell3);

		PdfPTable table = new PdfPTable(1);
		table.setWidthPercentage(100);
		PdfPCell cell = new PdfPCell(table1);
		cell.setBorderColor(Color.BLACK);
		cell.setBackgroundColor(Color.WHITE);
		cell.setPadding(20f);

		cell.setPaddingTop(5f);
		cell.setPaddingBottom(5f);
		cell.setPaddingLeft(20f);
		cell.setPaddingRight(20f);

		table.addCell(cell);

		doc.add(table);

		doc.newPage();

		doc.close();

		return tempPdfPath;

	}

}
