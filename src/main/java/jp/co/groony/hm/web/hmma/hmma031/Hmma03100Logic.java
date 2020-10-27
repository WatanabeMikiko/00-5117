package jp.co.groony.hm.web.hmma.hmma031;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CashbookDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CashbookDto;
import jp.co.groony.hm.dto.ConsumptionTaxRateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma03100Logic extends Hmma031Logic {

	/*----------------------------------------------*/
	/* メンバ変数                                   */
	/*----------------------------------------------*/

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 出納簿DAO
	 */
	public transient CashbookDao cashbookDao;

	/**
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * ゴシック25pt(太字)
	 */
	private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;

	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * 明朝15pt
	 */
	private Font font_m15;

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/

	/**
	 * 会社に紐付く店舗をすべて取得
	 * 
	 * @param companyCd 会社コード
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(final Hmma031Page page) {

		List<OfficeDto> OfficeDtoList = this.officeDao.selectByTenpoGroupNo(
				page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getTenpoGroupNo());

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(
					officeDto.getOfName(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}


	/**
	 * 会社に紐付く税率をすべて取得
	 * 
	 * @param companyCd 会社コード
	 * @return
	 */
	public List<ConsumptionTaxRateDto> getConsumptionTax(Integer companyCd) {
		
		return this.consumptionTaxRateDao.selectByCompanyCd(companyCd);
		
	}
	
	/**
	 * 出納簿リスト(OFFSET指定有り)の取得
	 * 
	 * @param companyCd      会社コード
	 * @param officeCd       店舗コード
	 * @param searchFromDate 検索開始日時
	 * @param searchToDate   検索終了日時
	 * @return 出納簿リスト
	 */
	public List<CashbookDto> getCashbookListLimit(final Hmma03100Page page) {

		int offset = page.dispCntFrom-1;
		int limit = (page.dispCntTo-page.dispCntFrom+1);

		if(page.outputFormatFlg) {	//現金出納形式の場合、繰越を考慮する。
			if (page.pageNum03100 == 1) {
				limit=limit-1;
			} else {
				offset=offset-1;
			}
		}

		// 検索実行
		return cashbookDao.selectCashbookListLimit(
				page.getHansokuUserDto().getCompanyCd(),
				page.schOfficeCd,
				page.schOfficeCdList,
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"),
				GrDate.timestampToStr(page.searchToDateTmp, "yyyyMMddHHmmss"),
				offset,
				limit,
				page.availableManagementType,
				page.outputFormatFlg);
	}

	/**
	 * 出納簿リスト(OFFSET指定無し)の取得
	 * 
	 * @param companyCd      会社コード
	 * @param officeCd       店舗コード
	 * @param searchFromDate 検索開始日時
	 * @param searchToDate   検索終了日時
	 * @return 出納簿リスト
	 */
	public List<CashbookDto> getCashbookListAll(final Hmma03100Page page) {

		// 検索実行
		return this.cashbookDao.selectCashbookListAll(
				page.getHansokuUserDto().getCompanyCd(),
				page.schOfficeCd,
				page.schOfficeCdList,
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"),
				GrDate.timestampToStr(page.searchToDateTmp, "yyyyMMddHHmmss"),
				page.availableManagementType,
				page.outputFormatFlg);
	}

	/**
	 * 出納簿リスト(OFFSET指定無し)の取得
	 * 
	 * @param companyCd      会社コード
	 * @param officeCd       店舗コード
	 * @param searchFromDate 検索開始日時(固定)
	 * @param searchToDate   検索終了日時(検索対象の前日)
	 * @return 出納簿リスト
	 */
	public List<CashbookDto> getCashbookListPrevAll(final Hmma03100Page page) {

		// 検索実行
		return this.cashbookDao.selectCashbookListAll(
				page.getHansokuUserDto().getCompanyCd(),
				page.schOfficeCd,
				page.schOfficeCdList,
				"19000101000000",
				GrDate.timestampToStr(GrDate.addDate(page.searchFromDateTmp, -1), "yyyyMMddHHmmss"),
				page.availableManagementType,
				page.outputFormatFlg);
	}

	/**
	 * 全件数取得
	 * @return
	 */
	public int getCashbookCnt(final Hmma03100Page page) {

		return this.cashbookDao.selectCashbookCnt(
				page.getHansokuUserDto().getCompanyCd(), 
				page.schOfficeCd,
				page.schOfficeCdList,
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"), 
				GrDate.timestampToStr(page.searchToDateTmp, "yyyyMMddHHmmss"),
				page.availableManagementType,
				page.outputFormatFlg);

	}

	/**
	 * 入出金額合計取得
	 * @return
	 */
	public CashbookDto getCashbookAmountSummary(final Hmma03100Page page) {

		return this.cashbookDao.selectCashbookAmountSummary(
				page.getHansokuUserDto().getCompanyCd(), 
				page.schOfficeCd,
				page.schOfficeCdList,
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"), 
				GrDate.timestampToStr(page.searchToDateTmp, "yyyyMMddHHmmss"),
				page.availableManagementType,
				page.outputFormatFlg);

	}

	/**
	 * 前ページの現金残高合計取得
	 * @return
	 */
	public Integer getPrevPageCashbookAmountSummary(final Hmma03100Page page) {

		if (!page.outputFormatFlg) return 0;

		int limit = page.dispCntFrom-1;
		if (limit == 0) return 0;

		if(page.outputFormatFlg) {	//現金出納形式の場合、繰越を考慮する。
			if (page.pageNum03100 != 1) {
				limit=limit-1;
			}
		}

		List<CashbookDto> list = this.cashbookDao.selectPrevCashbookListLimit(
				page.getHansokuUserDto().getCompanyCd(), 
				page.schOfficeCd,
				page.schOfficeCdList,
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"), 
				GrDate.timestampToStr(page.searchToDateTmp, "yyyyMMddHHmmss"),
				limit,
				page.availableManagementType,
				page.outputFormatFlg
				);
		if (list == null) return 0;

		Integer balanceAmount = 0;
		for (CashbookDto cashbookDto : list) {
			if ("1".equals(cashbookDto.getAmountKbn())) {
				balanceAmount += cashbookDto.getAmount();
			} else {
				balanceAmount -= cashbookDto.getAmount();
			}
		}
		return balanceAmount;

	}

	/**
	 * 検索対象日以前の現金残高合計取得
	 * @return
	 */
	public Integer getPrevTermCashbookAmountSummary(final Hmma03100Page page) {

		if (!page.outputFormatFlg) return 0;

		List<CashbookDto> list = this.cashbookDao.selectCashbookListAll(
				page.getHansokuUserDto().getCompanyCd(), 
				page.schOfficeCd,
				page.schOfficeCdList,
				"19000101000000", 
				GrDate.timestampToStr(page.searchFromDateTmp, "yyyyMMddHHmmss"),
				page.availableManagementType,
				page.outputFormatFlg
				);
		if (list == null) return 0;

		Integer balanceAmount = 0;
		for (CashbookDto cashbookDto : list) {
			if ("1".equals(cashbookDto.getAmountKbn())) {
				balanceAmount += cashbookDto.getAmount();
			} else {
				balanceAmount -= cashbookDto.getAmount();
			}
		}
		return balanceAmount;

	}

	/**
	 * 現在有効なmanagement_typeを取得する
	 * @param companyCd
	 * @return
	 */
	public Integer getAvailableManagementType(Integer companyCd) {
		//現在のmanagement_type
		int managementType = getManagementType(companyCd);
		//有効でなければ、もう一方の設定を返す
		if (isAvailableManagementType(companyCd)) {
			return managementType;
		} else {
			if (managementType == 1) {
				return 2;
			} else {
				return 1;
			}
		}
	}

	/**
	 * 前の期間までの現金残高を繰越として表示に必要なレベルのcashbookdtoを作成する
	 * @return
	 */
	public CashbookDto createTransferCashbook(final Hmma03100Page page) {
		String strAmountKbn = (page.prevTermBalanceAmount < 0) ? AMOUNT_KBN_OUT : AMOUNT_KBN_IN;
		Date createDate = null;
		try {
			createDate = GrDate.timestampToDate(page.searchFromDateTmp);
		} catch (ParseException e) {
		}

		CashbookDto cashbookDto = new CashbookDto();
		cashbookDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		cashbookDto.setOfficeCd(page.schOfficeCd);
		cashbookDto.setPtTermId("0");
		cashbookDto.setCreateDate(createDate);
		cashbookDto.setJournalName(JOURNAL_TYPE_TRANSFER);
		cashbookDto.setRemarksName(REMARKS_TYPE_TRANSFER);
		cashbookDto.setAmountKbn(strAmountKbn);
		cashbookDto.setAmount(0);
		cashbookDto.setDeleteFlag(FLAG_OFF);
		cashbookDto.setNote(NOTE_AUTOMATIC);
		cashbookDto.setEditableFlag(FLAG_OFF);
		return cashbookDto;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * 
	 * @param tmpFolder              テンポラリフォルダ
	 * @param page                   リクエストページ情報
	 * @param cashbookDtoExportItems 出納簿リスト(エクスポート用)
	 * @throws IOException
	 */
	public void createExportFile(
			String tmpFolder,
			final Hmma03100Page page,
			List<CashbookDto> cashbookDtoExportItems) throws IOException {

		// エクスポートファイルパスの作成
		String dir = this.getExportResultDirectoryPath(
				page.getHansokuUserDto().getCompanyCd()) + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;

		// ファイル削除(exportdataを利用する)
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(
				new OutputStreamWriter(new FileOutputStream(filename), "windows-31J"), ',');

		// ////////////////////////////////////////////////////////////
		// エクスポートループ
		// ////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>(); // 1行
		if (page.schUsesLimitOverFlg) {
			ttmpLine.add("日時");
		}
		ttmpLine.add("店舗名");
		ttmpLine.add("税率（％）");

		// 現金出納形式の場合
		if (page.outputFormatFlg) {
			ttmpLine.add("仕訳科目");
			ttmpLine.add("取引先名");
			ttmpLine.add("摘要項目");
			ttmpLine.add("入金額");
			ttmpLine.add("出金額");
			ttmpLine.add("現金残高");
		// 仕訳帳形式の場合
		} else {
			ttmpLine.add("借方科目");
			ttmpLine.add("貸方科目");
			ttmpLine.add("取引先名");
			ttmpLine.add("摘要項目");
			ttmpLine.add("取引金額");
		}

		// CSV出力
		csvWriter.writeNext((String[]) ttmpLine.toArray(new String[0]));

		List<String> tmpLine = null;

		for (CashbookDto cashbookDto : cashbookDtoExportItems) {

			// CSVに出力する1行を作成（順番は画面表示に準拠する）
			tmpLine = new ArrayList<String>(); // 1行

			if (page.schUsesLimitOverFlg) {
				// 1.日時
				tmpLine.add(GrDate.dateToStr(cashbookDto.getCreateDate(), "yyyy/MM/dd"));
			}
			// 2.店舗名
			tmpLine.add(cashbookDto.getOfficeName());
			// 3.税率（％）
			String consumptionTaxRate = "0.0";
			if (cashbookDto.getConsumptionTaxRate() != null) {
				consumptionTaxRate = String.valueOf(cashbookDto.getConsumptionTaxRate());
			}
			tmpLine.add(consumptionTaxRate);
			// 現金出納形式の場合
			if (page.outputFormatFlg) {
				// 4.仕訳科目
				tmpLine.add(GrStr.nullChanged(cashbookDto.getJournalName(), StringUtils.EMPTY));
				// 5.取引先名
				tmpLine.add(GrStr.nullChanged(cashbookDto.getMerchantName(), StringUtils.EMPTY));
				// 5.摘要項目
				tmpLine.add(GrStr.nullChanged(cashbookDto.getRemarksName(), StringUtils.EMPTY));
				// 6.入金額
				String inputAmount = "0";
				if (cashbookDto.getInputAmount() != null) {
					inputAmount = String.valueOf(cashbookDto.getInputAmount());
				}
				tmpLine.add(inputAmount);
				// 7.出金額
				String outputAmount = "0";
				if (cashbookDto.getOutputAmount() != null) {
					outputAmount = String.valueOf(cashbookDto.getOutputAmount());
				}
				tmpLine.add(outputAmount);
				// 8.現金残高
				String balanceAmount = "0";
				if (cashbookDto.getBalanceAmount() != null) {
					balanceAmount = String.valueOf(cashbookDto.getBalanceAmount());
				}
				tmpLine.add(String.valueOf(balanceAmount));

			// 仕訳帳形式の場合
			} else {
			
				// 4.借方科目
				tmpLine.add(GrStr.nullChanged(cashbookDto.getDebitJournalName(), StringUtils.EMPTY));
				// 5.貸方科目
				tmpLine.add(GrStr.nullChanged(cashbookDto.getCreditJournalName(), StringUtils.EMPTY));
				// 6.取引先名
				tmpLine.add(GrStr.nullChanged(cashbookDto.getMerchantName(), StringUtils.EMPTY));
				// 7.摘要項目
				tmpLine.add(GrStr.nullChanged(cashbookDto.getRemarksName(), StringUtils.EMPTY));
				// 8.取引金額
				String amount = "0";
				if (cashbookDto.getAmount() != null) {
					amount = String.valueOf(cashbookDto.getAmount());
				}
				tmpLine.add(amount);
			}
			// CSV出力
			csvWriter.writeNext((String[]) tmpLine.toArray(new String[0]));
		}

		if (null != csvWriter) {
			csvWriter.close(); // エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 出納簿エクスポート処理結果ディレクトリーパスの取得
	 * 
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd)
			throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator
				+ companyCd + File.separator + HmConst.CAHSHBOOK_FOLDER_NAME
				+ File.separator + HmConst.CAHSHBOOK_EXPORT_FOLDER_NAME;

		return ret;
	}

	/**
	 * PDFファイルの作成
	 * 
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(final Hmma03100Page page, String tmpFolder,
			String title, List<CashbookDto> cashbookDtoExportItems)
			throws Exception {

		// A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator + HmConst.CAHSHBOOK_FOLDER_NAME
				+ File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		PdfWriter pdfwriter = PdfWriter.getInstance(
				doc, new FileOutputStream(dir + File.separator + HmConst.CAHSHBOOK_FOLDER_NAME + ".pdf"));

		// (ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 25, Font.BOLD);
		// (ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15, Font.BOLD);
		// ゴシック8pt
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 8);
		// ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15);
		// 明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED), 15);

		// 数値表記
		NumberFormat exObject1 = NumberFormat.getNumberInstance();
		// 小数点表記
		DecimalFormat exObject2 = new DecimalFormat("#,###.0");

		// 文章の出力を開始。
		doc.open();

		// ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase(title, font_header), false);
		header.setAlignment(Element.ALIGN_CENTER);
		doc.setHeader(header);

		// フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		// 表紙
		PdfPTable htable1 = new PdfPTable(2);
		int htable1_width[] = { 30, 70 };
		htable1.setWidths(htable1_width);

		// 表紙タイトル
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new Color(255, 255, 255));
		htable1.addCell(htCell1);

		// 作成日
		PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
		hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell1);
		PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrDate.getSysDateTimeStr("yyyy/MM/dd"), font_m15));
		htable1.addCell(hcell2);

		// 作成者
		PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
		hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell3);
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim(page.getHansokuUserDto().getHaUserName()), font_m15));
		htable1.addCell(hcell4);

		// 参照店(選択店舗グループ名)
		PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim(page.schOfficeName), font_m15));
		htable1.addCell(hcell6);

		// 表の幅
		htable1.setTotalWidth(500f);
		// rowStart - 書き始める0から始まる行目
		// rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		// xPos - 書かれるテーブルの左上の x 座標
		// yPos - 書かれるテーブルの左上の y 座標
		htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());

		doc.resetPageCount();
		// 改ページ
		doc.newPage();
		// 表の出力
		// 現金出納形式と仕訳帳形式でカラム数が変わったこと、日単位での集計がもうないことから
		// 判断基準をpage.schUsesLimitOverFlgからoutputFormatFlgに変更しました
//		PdfPTable table = new PdfPTable(page.schUsesLimitOverFlg ? 8 : 7);
		PdfPTable table = new PdfPTable(page.outputFormatFlg ? 9 : 8);
		int table_width9[] = { 9, 14, 7, 14, 14, 14, 10, 10, 10 };
		int table_width8[] = { 10, 14, 9, 14, 14, 14, 14, 13 };
//		int table_width7[] = { 14, 14, 14, 14, 14, 14, 16 };
//		table.setWidths(page.schUsesLimitOverFlg ? table_width9 : table_width7);
		table.setWidths(page.outputFormatFlg ? table_width9 : table_width8);
		Color titleColor = new Color(255, 204, 153);
		table.setHeaderRows(1);
		if (page.schUsesLimitOverFlg) {
			PdfPCell dCell = new PdfPCell(new Phrase("日時", font_gm));
			dCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			dCell.setBackgroundColor(titleColor);
			table.addCell(dCell);
		}
		PdfPCell tCell = new PdfPCell(new Phrase("店舗名", font_gm));
		tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell.setBackgroundColor(titleColor);
		table.addCell(tCell);
		PdfPCell cRCell = new PdfPCell(new Phrase("税率（％）", font_gm));
		cRCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cRCell.setBackgroundColor(titleColor);
		table.addCell(cRCell);
		// 現金出納形式の場合
		if (page.outputFormatFlg) {
			PdfPCell dSCell = new PdfPCell(new Phrase("仕訳科目", font_gm));
			dSCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			dSCell.setBackgroundColor(titleColor);
			table.addCell(dSCell);
			PdfPCell jCell = new PdfPCell(new Phrase("取引先名", font_gm));
			jCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			jCell.setBackgroundColor(titleColor);
			table.addCell(jCell);
			PdfPCell rCell = new PdfPCell(new Phrase("摘要項目", font_gm));
			rCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			rCell.setBackgroundColor(titleColor);
			table.addCell(rCell);
			PdfPCell iCell = new PdfPCell(new Phrase("入金額", font_gm));
			iCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			iCell.setBackgroundColor(titleColor);
			table.addCell(iCell);
			PdfPCell oCell = new PdfPCell(new Phrase("出金額", font_gm));
			oCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			oCell.setBackgroundColor(titleColor);
			table.addCell(oCell);
			PdfPCell bCell = new PdfPCell(new Phrase("現金残高", font_gm));
			bCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			bCell.setBackgroundColor(titleColor);
			table.addCell(bCell);
		// 仕訳帳形式の場合
		} else {
			PdfPCell dSCell = new PdfPCell(new Phrase("借方科目", font_gm));
			dSCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			dSCell.setBackgroundColor(titleColor);
			table.addCell(dSCell);
			PdfPCell cSCell = new PdfPCell(new Phrase("貸方科目", font_gm));
			cSCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cSCell.setBackgroundColor(titleColor);
			table.addCell(cSCell);
			PdfPCell jCell = new PdfPCell(new Phrase("取引先名", font_gm));
			jCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			jCell.setBackgroundColor(titleColor);
			table.addCell(jCell);
			PdfPCell rCell = new PdfPCell(new Phrase("摘要項目", font_gm));
			rCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			rCell.setBackgroundColor(titleColor);
			table.addCell(rCell);
			PdfPCell tACell = new PdfPCell(new Phrase("取引金額", font_gm));
			tACell.setHorizontalAlignment(Element.ALIGN_CENTER);
			tACell.setBackgroundColor(titleColor);
			table.addCell(tACell);
		}

		// 表の幅
		table.setTotalWidth(500f);

		int tableRow = 0;
		int additionalRows = 0;
		// テーブル内データ作成
		for (CashbookDto cashbookDto : cashbookDtoExportItems) {
//			tableRow++;
			if (page.schUsesLimitOverFlg) {
				// 日時
				PdfPCell cell1 = new PdfPCell(new Phrase(GrDate.dateToStr(cashbookDto.getCreateDate(), "yyyy/MM/dd"), font_gm));
				cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell1);
			}
			// 店舗名
			PdfPCell cell_sum2 = new PdfPCell(new Phrase(cashbookDto.getOfficeName(), font_gm));
			cell_sum2.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell_sum2);
			additionalRows = getRows(cashbookDto.getOfficeName(), additionalRows);
			// 税率（％）
			Float consumptionTaxRate = Float.valueOf("0.0");
			String strConsumptionTaxRate = consumptionTaxRate.toString();
			if (cashbookDto.getConsumptionTaxRate() != null) {
				consumptionTaxRate = cashbookDto.getConsumptionTaxRate();
				if (consumptionTaxRate > 0F) {
					strConsumptionTaxRate = exObject2.format(consumptionTaxRate);
				}
			}
//			PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject2.format(consumptionTaxRate), font_gm));
			PdfPCell cell_sum3 = new PdfPCell(new Phrase(strConsumptionTaxRate, font_gm));
			cell_sum3.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell_sum3);
			// 現金出納形式の場合
			if (page.outputFormatFlg) {
				// 仕訳科目
				PdfPCell cell_sum4 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getJournalName(), StringUtils.EMPTY), font_gm));
				cell_sum4.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum4);
				additionalRows = getRows(cashbookDto.getJournalName(), additionalRows);
				// 取引先名
				PdfPCell cell_sum5 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getMerchantName(), StringUtils.EMPTY), font_gm));
				cell_sum5.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum5);
				additionalRows = getRows(cashbookDto.getMerchantName(), additionalRows);
				// 摘要項目
				PdfPCell cell_sum6 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getRemarksName(), StringUtils.EMPTY), font_gm));
				cell_sum6.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum6);
				additionalRows = getRows(cashbookDto.getRemarksName(), additionalRows);
				// 入金額
				Integer inputAmount = Integer.valueOf(0);
				if (cashbookDto.getAmount() != null) {
					inputAmount = cashbookDto.getInputAmount();
				}
				PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(inputAmount) + "円", font_gm));
				cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum7);
				// 出金額
				Integer outputAmount = Integer.valueOf(0);
				if (cashbookDto.getAmount() != null) {
					outputAmount = cashbookDto.getOutputAmount();
				}
				PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(outputAmount) + "円", font_gm));
				cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum8);
				// 現金残高
				Long balanceAmount = Long.valueOf(0);
				if (cashbookDto.getBalanceAmount() != null) {
					balanceAmount = cashbookDto.getBalanceAmount();
				}
				PdfPCell cell_sum9 = new PdfPCell(new Phrase(exObject1.format(balanceAmount) + "円", font_gm));
				cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum9);
			// 仕訳帳形式の場合
			} else {
				// 借方科目
				PdfPCell cell_sum4 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getDebitJournalName(), StringUtils.EMPTY), font_gm));
				cell_sum4.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum4);
				additionalRows = getRows(cashbookDto.getDebitJournalName(), additionalRows);
				// 貸方科目
				PdfPCell cell_sum5 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getCreditJournalName(), StringUtils.EMPTY), font_gm));
				cell_sum5.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum5);
				additionalRows = getRows(cashbookDto.getCreditJournalName(), additionalRows);
				// 取引先名
				PdfPCell cell_sum6 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getMerchantName(), StringUtils.EMPTY), font_gm));
				cell_sum6.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum6);
				additionalRows = getRows(cashbookDto.getMerchantName(), additionalRows);
				// 摘要項目
				PdfPCell cell_sum7 = new PdfPCell(new Phrase(GrStr.nullChanged(cashbookDto.getRemarksName(), StringUtils.EMPTY), font_gm));
				cell_sum7.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell_sum7);
				additionalRows = getRows(cashbookDto.getRemarksName(), additionalRows);
				// 取引金額
				Integer amount = Integer.valueOf(0);
				if (cashbookDto.getAmount() != null) {
					amount = cashbookDto.getAmount();
				}
				PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(amount) + "円", font_gm));
				cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum8);
			}
			tableRow+=(additionalRows > 1) ? additionalRows : 1;
			additionalRows=0;

			// 改ページ処理
			if (tableRow >= 50) {
				// 表の表示
				table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
				// 改ページ
				doc.newPage();
				// テーブルのクリア
				table.deleteBodyRows();

				tableRow = 0;
			}
		}

		// 現金出納形式の場合
		if (page.outputFormatFlg) {
			//合計
	        PdfPCell cell1 = new PdfPCell(new Phrase("合計", font_gm));
	        cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell1.setBackgroundColor(Color.LIGHT_GRAY);
	        cell1.setColspan(5);
			if (page.schUsesLimitOverFlg) {
		        cell1.setColspan(6);
	        }
	        table.addCell(cell1);
			// 入金額合計
	        PdfPCell cell_sum6 = new PdfPCell(new Phrase(exObject1.format(page.inputAmountSummaryExport) + "円" , font_gm));
	        cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        cell_sum6.setBackgroundColor(Color.LIGHT_GRAY);
	        table.addCell(cell_sum6);
			// 出金額合計
	        PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(page.outputAmountSummaryExport) + "円" , font_gm));
	        cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        cell_sum7.setBackgroundColor(Color.LIGHT_GRAY);
	        table.addCell(cell_sum7);
	        // 残高合計
//	        PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(page.totalAmountSummaryExport) + "円" , font_gm));
	        PdfPCell cell_sum8 = new PdfPCell();
	        cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        cell_sum8.setBackgroundColor(Color.LIGHT_GRAY);
	        table.addCell(cell_sum8);
		}
            
		// 表の表示
		table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
		doc.close();

		return dir;
	}
	
	/**
	 * 出力データの文字数から行数を算出してセットする
	 * @param str
	 * @param rows
	 * @return
	 */
	private int getRows(String str, int rows) {
		int _rows = 0;
		if (str != null) {
			int MAX_BYTES = 24; //1行の最大バイト数
			int byteLength;
			try {
				byteLength = str.getBytes("UTF-8").length;
				_rows = byteLength / MAX_BYTES;
				if (byteLength % MAX_BYTES != 0) {
					_rows++;
				}
			} catch (UnsupportedEncodingException e) {
			}
		}
		return (rows < _rows) ? _rows : rows;
	}
}
