package jp.co.groony.hm.logic;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.CustomizeReservationReceptLogicDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;

public class CustomizeReservationReceptLogic {

	private static final String customizeReservationReceptTag = "customizeReservationReceptTag.pdf";
	private static final String customizeReservationReceptTagWork = "customizeReservationReceptTag_.pdf";

	/**
	 * 売上履歴1ページ目行数
	 */
	private static final int PAGE_FIRST_BODY2_ROW_SIZE = 4;

	/**
	 * 売上履歴2ページ目以降行数
	 */
	private static final int PAGE_NEXT_BODY2_ROW_SIZE = 7;

	/**
	 * 使用薬品1ページ目行数
	 */
	private static final int PAGE_FIRST_BODY3_ROW_SIZE = 2;

	/**
	 * 使用薬品2ページ目以降行数
	 */
	private static final int PAGE_NEXT_BODY3_ROW_SIZE = 6;

	private Font font_big;
	private Font font_normal;
	private BaseFont bf;

	private int denNo;
	private String publicKaiinNo;
	private String kyaName;
	private String kyaNote;
	private String dir;
	private OfficeDto office;
	private List<FormListDto> dataOfBody1;
	private List<SalesExpHistoryDto> dataOfBody2;
	private List<SalesHistoryDto> dataOfBody3;

	protected OfficeDto getOffice() {
		return office;
	}

	protected List<FormListDto> getDataOfBody1() {
		return dataOfBody1;
	}

	protected List<SalesExpHistoryDto> getDataOfBody2() {
		return dataOfBody2;
	}

	protected List<SalesHistoryDto> getDataOfBody3() {
		return dataOfBody3;
	}

	public CustomizeReservationReceptLogic(CustomizeReservationReceptLogicDto customizeReservationReceptLogic) {
		this.denNo = customizeReservationReceptLogic.getDenNo();
		this.dir = customizeReservationReceptLogic.getDir();
		this.office = customizeReservationReceptLogic.getOffice();
		this.dataOfBody1 = customizeReservationReceptLogic.getDataOfBody1();
		this.dataOfBody2 = customizeReservationReceptLogic.getDataOfBody2();
		this.dataOfBody3 = customizeReservationReceptLogic.getDataOfBody3();
		this.publicKaiinNo = customizeReservationReceptLogic.getPublicKaiinNo();
		this.kyaName = customizeReservationReceptLogic.getKyaName();
		this.kyaNote = customizeReservationReceptLogic.getKyaNote();
	}

	private String getCustomizeReservationReceptTagWorkPath() {
		return dir + File.separator + customizeReservationReceptTagWork;
	}

	private String getCustomizeReservationReceptTagPath() {
		return dir + File.separator + customizeReservationReceptTag;
	}
	private void setPrivateItextFont() throws Exception {

		font_normal = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 8);
		font_big = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 12);
		bf = BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED);
	}

	private PdfWriter getPdfWriter(Document doc) throws Exception {
		return PdfWriter.getInstance(doc, new FileOutputStream(getCustomizeReservationReceptTagWorkPath()));
	}

	private PdfReader getPdfReader() throws IOException {
		PdfReader reader = new PdfReader(getCustomizeReservationReceptTagWorkPath());
		return reader;
	}

	private PdfStamper getPdfStamper(PdfReader reader) throws DocumentException, IOException,
			FileNotFoundException {
		PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(getCustomizeReservationReceptTagPath()));
		return stamper;
	}

	public HmCommonLogic hmCommonLogic;
	public SalesDao salesDao;

	public String createPdf() throws Exception {

		Document doc = new Document(PageSize.A5, 10, 10, 10, 40);
		PdfWriter pdfwriter = getPdfWriter(doc);

		// fontの設定
		setPrivateItextFont();

		// 文章の出力を開始。
		doc.open();

		getHeader1(doc, pdfwriter);
		//getHeader2(doc, pdfwriter);

		getBody1(doc, pdfwriter);

		List<SalesExpHistoryDto> body2Items = getDataOfBody2();
		List<SalesHistoryDto> body3Items = getDataOfBody3();
		int body2Size = body2Items.size();
		int body3Size = body3Items.size();

		// 売上明細のページサイズを取得する
		int body2PageSize = 1;
		if(body2Size > PAGE_FIRST_BODY2_ROW_SIZE) {
			body2Size -= PAGE_FIRST_BODY2_ROW_SIZE;
			body2PageSize += (Math.floor(body2Size / PAGE_NEXT_BODY2_ROW_SIZE) + 1);
		}
		int body3PageSize = 1;
		if(body3Size > PAGE_FIRST_BODY3_ROW_SIZE) {
			body3Size -= (PAGE_FIRST_BODY3_ROW_SIZE * 2);
			body3PageSize += (Math.floor(body3Size / (PAGE_NEXT_BODY3_ROW_SIZE * 2)) + 1);
		}

		int pageSize = body2PageSize;
		if(body3PageSize > body2PageSize) pageSize = body3PageSize;

		int startBody2 = 0;
		int startBody3 = 0;
		for(int i = 0; i < pageSize; i++) {

			int endBody2 = PAGE_NEXT_BODY2_ROW_SIZE;
			int endBody3 = PAGE_NEXT_BODY3_ROW_SIZE;
			if(i == 0) {
				endBody2 = PAGE_FIRST_BODY2_ROW_SIZE;
				endBody3 = PAGE_FIRST_BODY3_ROW_SIZE;
			}

			getBody2(doc, pdfwriter, startBody2, endBody2);
			getBody3(doc, pdfwriter, startBody3, endBody3);
			doc.newPage();

			startBody2 += endBody2;
			startBody3 += (endBody3 * 2);
		}

		doc.close();

		// フッタをオーバーレイで出力する
		PdfReader reader = getPdfReader();
		PdfStamper stamper = getPdfStamper(reader);
		setOverRay(reader, stamper);
		return customizeReservationReceptTag;
	}

	private void setOverRay(PdfReader reader, PdfStamper stamper) throws DocumentException,
			IOException {

		int total = reader.getNumberOfPages();
		PdfContentByte under;

		for (int i = 0; i < total; i++) {

			under = stamper.getUnderContent(i + 1);

			// ページ番号を追加する、フォント設定、位置設定
			under.beginText();
			under.setFontAndSize(bf, 15);
			under.moveText(50, 10);
			under.showText(getOffice().getOfName());

			under.setFontAndSize(bf, 10);
			under.moveText(270, 15);
			under.showText(i + 1 + " / " + total + " ページ");
			under.endText();
		}
		stamper.close();
		GrFile.del(getCustomizeReservationReceptTagWorkPath());
	}

	private void getHeader1(Document doc, PdfWriter pdfwriter) throws DocumentException {
		int headerTable1Width[] = { 120, 180, 80, 140, 50, 100 };
		PdfPTable headerTable1 = new PdfPTable(6);
		headerTable1.setWidths(headerTable1Width);

		// 表示セルの値設定
		PdfPCell cellSalesNo = new PdfPCell(new Phrase("会計伝票番号", font_normal));
		PdfPCell cellSalesNoDsip = new PdfPCell(new Phrase(String.valueOf(denNo), font_normal));
		PdfPCell cellKaino = new PdfPCell(new Phrase("お客様NO", font_normal));
		PdfPCell cellKainoDisp = new PdfPCell(new Phrase(publicKaiinNo, font_big));
		PdfPCell insCellDay = new PdfPCell(new Phrase("日付", font_normal));

		PdfPCell cellGuestName = new PdfPCell(new Phrase(kyaName + "　　様", font_big));
		cellGuestName.setColspan(2);
		PdfPCell cellStaffName = new PdfPCell(new Phrase("スタッフ名", font_normal));
		PdfPCell cellStaffNameDisp = new PdfPCell(new Phrase(" ", font_big));

		Timestamp currentTimeStamp = GrDate.getSysTimestamp();
		PdfPCell insCellDaｙDisp = new PdfPCell(new Phrase(GrDate.timestampToStr(currentTimeStamp,
				"yyyy/MM/dd"), font_normal));
		PdfPCell insCellTime = new PdfPCell(new Phrase("時刻", font_normal));
		PdfPCell insCellTimeDisp = new PdfPCell(new Phrase(GrDate.timestampToStr(currentTimeStamp,
				"hh:mm:ss"), font_normal));

		// 縦位置
		cellSalesNo.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellSalesNoDsip.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellKaino.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellKainoDisp.setVerticalAlignment(Element.ALIGN_MIDDLE);
		insCellDay.setVerticalAlignment(Element.ALIGN_MIDDLE);
		insCellDaｙDisp.setVerticalAlignment(Element.ALIGN_MIDDLE);
		insCellTime.setVerticalAlignment(Element.ALIGN_MIDDLE);
		insCellTimeDisp.setVerticalAlignment(Element.ALIGN_MIDDLE);

		cellGuestName.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellStaffName.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellStaffNameDisp.setVerticalAlignment(Element.ALIGN_MIDDLE);

		// 横位置
		cellSalesNo.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellSalesNoDsip.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellKaino.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellKainoDisp.setHorizontalAlignment(Element.ALIGN_CENTER);
		insCellDay.setHorizontalAlignment(Element.ALIGN_CENTER);
		insCellDaｙDisp.setHorizontalAlignment(Element.ALIGN_CENTER);
		insCellTime.setHorizontalAlignment(Element.ALIGN_CENTER);
		insCellTimeDisp.setHorizontalAlignment(Element.ALIGN_CENTER);

		cellGuestName.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellStaffName.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellStaffNameDisp.setHorizontalAlignment(Element.ALIGN_CENTER);

		// 罫線
		cellSalesNo.setBorder(Rectangle.NO_BORDER);
		cellSalesNoDsip.setBorder(Rectangle.NO_BORDER);
		cellKaino.setBorder(Rectangle.NO_BORDER);
		cellKainoDisp.setBorder(Rectangle.NO_BORDER);
		insCellDay.setBorder(Rectangle.NO_BORDER);
		insCellDaｙDisp.setBorder(Rectangle.NO_BORDER);
		insCellTime.setBorder(Rectangle.NO_BORDER);
		insCellTimeDisp.setBorder(Rectangle.NO_BORDER);

		cellGuestName.setBorder(Rectangle.BOTTOM);
		cellStaffName.setBorder(Rectangle.BOTTOM);
		cellStaffNameDisp.setBorder(Rectangle.BOTTOM);

		headerTable1.addCell(cellSalesNo);
		headerTable1.addCell(cellSalesNoDsip);
		headerTable1.addCell(cellKaino);
		headerTable1.addCell(cellKainoDisp);
		headerTable1.addCell(insCellDay);
		headerTable1.addCell(insCellDaｙDisp);
		headerTable1.addCell(cellGuestName);
		headerTable1.addCell(cellStaffName);
		headerTable1.addCell(cellStaffNameDisp);
		headerTable1.addCell(insCellTime);
		headerTable1.addCell(insCellTimeDisp);

		// テーブルの幅の設定
		headerTable1.setWidthPercentage(100f);
		doc.add(headerTable1);
		doc.add(new Paragraph(" ", font_normal));
	}

	private void getBody1(Document doc, PdfWriter pdfwriter) throws DocumentException {
		int bodyTableWidth[] = { 65, 65, 65, 5, 220 };
		PdfPTable bodyTable = new PdfPTable(5);
		bodyTable.setWidths(bodyTableWidth);

		// 備考
		String note = GrStr.cutStringByByteLength(kyaNote, 1000);
		if(note == null || note.length() == 0) {
			note = " ";
		}

		// 表示ヘッダセル値設定
		bodyTable.setHeaderRows(1);
		PdfPCell cellItem = new PdfPCell(new Phrase("科目", font_normal));
		PdfPCell cellMemo = new PdfPCell(new Phrase("memo", font_normal));
		PdfPCell cellAmount = new PdfPCell(new Phrase("金額", font_normal));
		PdfPCell blank = new PdfPCell(new Phrase("", font_normal));
		PdfPCell cellNote = new PdfPCell(new Phrase("備考", font_normal));
		PdfPCell cellNoteDisp = new PdfPCell(new Phrase(note, font_normal));

		// 計算で備考内容のROWSPANを設定する
		cellNoteDisp.setRowspan(getDataOfBody1().size()+2);

		// 横位置
		cellItem.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellMemo.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellAmount.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellNote.setHorizontalAlignment(Element.ALIGN_LEFT);

		/*
		 * 罫線 表内に備考との間の空白設定用
		 */
		blank.setBorder(Rectangle.NO_BORDER);
		cellNote.setBorder(Rectangle.NO_BORDER);

		bodyTable.addCell(cellItem);
		bodyTable.addCell(cellMemo);
		bodyTable.addCell(cellAmount);
		bodyTable.addCell(blank);
		bodyTable.addCell(cellNote);

		// 表示する終了カウントを設定
		List<FormListDto> items = getDataOfBody1();
		int end = items.size();
		for (int i = 0; i < end; i++) {

			// 表示セルの値設定
			PdfPCell cellItemWork = new PdfPCell(new Phrase(items.get(i).getLabel(), font_normal));
			PdfPCell cellMemoWork = new PdfPCell(new Phrase("", font_normal));
			PdfPCell cellAmountWork = new PdfPCell(new Phrase("", font_normal));

			// 縦位置
			cellItemWork.setVerticalAlignment(Element.ALIGN_MIDDLE);

			// 横位置
			cellItemWork.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellMemoWork.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellAmountWork.setHorizontalAlignment(Element.ALIGN_RIGHT);

			// 高さ設定
			cellItemWork.setFixedHeight(20f);

			bodyTable.addCell(cellItemWork);
			bodyTable.addCell(cellMemoWork);
			bodyTable.addCell(cellAmountWork);
			bodyTable.addCell(blank);

			// 初回だけ備考欄の内容は設定しなければレイアウトが崩れる
			if (i == 0)
				bodyTable.addCell(cellNoteDisp);
		}

		// 表示フッタセル値設定
		PdfPCell cellOther = new PdfPCell(new Phrase("その他", font_normal));
		PdfPCell cellTotal = new PdfPCell(new Phrase("合計", font_normal));

		// 縦位置
		cellOther.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellTotal.setVerticalAlignment(Element.ALIGN_MIDDLE);

		// 横位置
		cellOther.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellTotal.setHorizontalAlignment(Element.ALIGN_LEFT);

		// 高さ設定
		cellOther.setFixedHeight(20f);
		cellTotal.setFixedHeight(20f);

		bodyTable.addCell(cellOther);
		bodyTable.addCell(new PdfPCell(new Phrase("", font_normal)));
		bodyTable.addCell(new PdfPCell(new Phrase("", font_normal)));
		bodyTable.addCell(blank);
		bodyTable.addCell(cellTotal);
		bodyTable.addCell(new PdfPCell(new Phrase("", font_normal)));
		bodyTable.addCell(new PdfPCell(new Phrase("", font_normal)));
		bodyTable.addCell(blank);

		bodyTable.setWidthPercentage(100f);
		doc.add(bodyTable);
		doc.add(new Paragraph(" ", font_normal));
	}

	private void getBody2(Document doc, PdfWriter pdfwriter, int start, int end) throws DocumentException {
		int bodyTableWidth[] = { 50, 240, 60, 50 };
		PdfPTable bodyTable = new PdfPTable(4);
		bodyTable.setWidths(bodyTableWidth);

		// 表示ヘッダセル値設定
		bodyTable.setHeaderRows(2);
		PdfPCell cellTitle = new PdfPCell(new Phrase("会計伝票_売上履歴", font_normal));
		PdfPCell cellDay = new PdfPCell(new Phrase("日付", font_normal));
		PdfPCell cellMenu = new PdfPCell(new Phrase("メニュー名", font_normal));
		PdfPCell cellStaff = new PdfPCell(new Phrase("スタッフ名", font_normal));
		PdfPCell cellAmount = new PdfPCell(new Phrase("金額", font_normal));

		cellTitle.setColspan(4);

		// 横位置
		cellTitle.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellDay.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellMenu.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellStaff.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellAmount.setHorizontalAlignment(Element.ALIGN_CENTER);

		// 罫線
		cellTitle.setBorder(Rectangle.NO_BORDER);

		bodyTable.addCell(cellTitle);
		bodyTable.addCell(cellDay);
		bodyTable.addCell(cellMenu);
		bodyTable.addCell(cellStaff);
		bodyTable.addCell(cellAmount);

		// 表示する終了カウントを設定
		List<SalesExpHistoryDto> items = getDataOfBody2();

		if(items.size() == 0) {
			// データ無しの場合にはデフォルト１行作成する
			items = new ArrayList<SalesExpHistoryDto>();
			SalesExpHistoryDto workItem = new SalesExpHistoryDto();
			workItem.setSalesDetailsItems(new ArrayList<SalesDetailsDto>());
			workItem.setSalesCourseTicketsDetailsDtoItems(new ArrayList<SalesCourseTicketsDetailsDto>());
			items.add(workItem);
			end = items.size();
		}

		int pos = start;
		SalesExpHistoryDto item = null;
		for (int i = 0; i < end; i++) {

			if((pos + i) >= items.size()) {
				item = new SalesExpHistoryDto();
			} else {
				item = items.get(pos + i);
			}

			// 表示セルの値設定
			// 初期値に半角スペースを入れているのはデフォルトの高さを使用したいので設定
			String work = " ";
			List<SalesDetailsDto> salesDetailsItems = item.getSalesDetailsItems();
			if(null != salesDetailsItems) {
				for (SalesDetailsDto m : salesDetailsItems) {
					work = work + m.getSadGoodsName();
				}
			}

			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsItems =
				item.getSalesCourseTicketsDetailsDtoItems();

			if(null != salesCourseTicketsDetailsItems) {
				for (SalesCourseTicketsDetailsDto m : salesCourseTicketsDetailsItems) {
					work = work + m.getGoodsName();
				}
			}
			if(!GrStr.isBlank(work)) {
				work = GrStr.cutStringByByteLength(work, 120);
			}
			if(GrStr.getByteLength(work) <= 60) work += "\n ";

			PdfPCell cellDayWork = new PdfPCell(new Phrase(GrDate.dateToStr(item.getSalOpenDate(), "yyyy/MM/dd"), font_normal));
			PdfPCell cellMenuWork = new PdfPCell(new Phrase(work, font_normal));
			PdfPCell cellStaffWork = new PdfPCell(new Phrase(item.getCutSalHaUserName(), font_normal));
			PdfPCell cellAmountWork = new PdfPCell(new Phrase(getAmountString(item.getSalTotal()), font_normal));

			// 横位置
			cellDayWork.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellMenuWork.setHorizontalAlignment(Element.ALIGN_CENTER);
			cellStaffWork.setHorizontalAlignment(Element.ALIGN_CENTER);
			cellAmountWork.setHorizontalAlignment(Element.ALIGN_RIGHT);

			bodyTable.addCell(cellDayWork);
			bodyTable.addCell(cellMenuWork);
			bodyTable.addCell(cellStaffWork);
			bodyTable.addCell(cellAmountWork);
		}

		bodyTable.setWidthPercentage(100f);
		doc.add(bodyTable);
		doc.add(new Paragraph(" ", font_normal));
		return;
	}

	private String getAmountString(Integer salTotal) {
		if (salTotal == null)
			return null;
		NumberFormat numFormat = NumberFormat.getNumberInstance();
		return "￥"+numFormat.format(salTotal);
	}

	private void getBody3(Document doc, PdfWriter pdfwriter, int start, int end) throws DocumentException {
		int bodyTableWidth[] = { 50, 150, 50, 150 };
		PdfPTable bodyTable = new PdfPTable(4);
		bodyTable.setWidths(bodyTableWidth);

		// 表示ヘッダセル値設定
		bodyTable.setHeaderRows(2);
		PdfPCell cellTitle = new PdfPCell(new Phrase("会計伝票_使用薬品", font_normal));
		PdfPCell cellDay1 = new PdfPCell(new Phrase("日付", font_normal));
		PdfPCell cellNote1 = new PdfPCell(new Phrase("使用薬品名", font_normal));
		PdfPCell cellDay2 = new PdfPCell(new Phrase("日付", font_normal));
		PdfPCell cellNote2 = new PdfPCell(new Phrase("使用薬品名", font_normal));

		cellTitle.setColspan(4);

		// 横位置
		cellTitle.setHorizontalAlignment(Element.ALIGN_LEFT);
		cellDay1.setHorizontalAlignment(Rectangle.ALIGN_CENTER);
		cellNote1.setHorizontalAlignment(Rectangle.ALIGN_LEFT);
		cellDay2.setHorizontalAlignment(Rectangle.ALIGN_CENTER);
		cellNote2.setHorizontalAlignment(Rectangle.ALIGN_LEFT);


		// 罫線
		cellTitle.setBorder(Rectangle.NO_BORDER);

		bodyTable.addCell(cellTitle);
		bodyTable.addCell(cellDay1);
		bodyTable.addCell(cellNote1);
		bodyTable.addCell(cellDay2);
		bodyTable.addCell(cellNote2);

		// 表示する終了カウントを設定
		List<SalesHistoryDto> items = getDataOfBody3();

		if(items.size() == 0) {
			items = new ArrayList<SalesHistoryDto>();
			items.add(new SalesHistoryDto());
			end = items.size();
		}

		SalesHistoryDto item = null;
		SalesHistoryDto item2 = null;
		int pos = start;
		for (int i = 0; i < end; i++) {

			if((pos + (i * 2)) >= items.size()) {
				item = new SalesHistoryDto();
			} else {
				item = items.get(pos + (i * 2));
			}

			if((pos + (i * 2) + 1) >= items.size()) {
				item2 = new SalesHistoryDto();
			} else {
				item2 = items.get(pos + (i * 2) + 1 );
			}

			// 表示セルの値設定
			String work1 = GrDate.timestampToStr(item.getSalSalesDate(), "yyyy/MM/dd");
			if(GrStr.isBlank(work1)) work1 = " ";
			PdfPCell cellDayWork1 = new PdfPCell(new Phrase(work1, font_normal));
			String memo1 = item.getSalMemo();
			if(GrStr.isBlank(memo1)) memo1 = " ";
			memo1 = GrStr.cutStringByByteLength(memo1, 88);
			if(GrStr.getByteLength(memo1) <= 44) memo1 += "\n ";
			PdfPCell cellNoteWork1 = new PdfPCell(new Phrase(memo1, font_normal));
			String work2 = GrDate.timestampToStr(item2.getSalSalesDate(), "yyyy/MM/dd");
			if(GrStr.isBlank(work2)) work2 = " ";
			PdfPCell cellDayWork2 = new PdfPCell(new Phrase(work2, font_normal));
			String memo2 = item2.getSalMemo();
			if(GrStr.isBlank(memo2)) memo2 = " ";
			memo2 = GrStr.cutStringByByteLength(memo2, 88);
			if(GrStr.getByteLength(memo2) <= 44) memo2 += "\n ";
			PdfPCell cellNoteWork2 = new PdfPCell(new Phrase(memo2, font_normal));

			// 横位置
			cellDayWork1.setHorizontalAlignment(Rectangle.ALIGN_LEFT);
			cellNoteWork1.setHorizontalAlignment(Rectangle.ALIGN_LEFT);
			cellDayWork2.setHorizontalAlignment(Rectangle.ALIGN_LEFT);
			cellNoteWork2.setHorizontalAlignment(Rectangle.ALIGN_LEFT);

			bodyTable.addCell(cellDayWork1);
			bodyTable.addCell(cellNoteWork1);
			bodyTable.addCell(cellDayWork2);
			bodyTable.addCell(cellNoteWork2);
		}

		bodyTable.setWidthPercentage(100f);
		doc.add(bodyTable);
		return;
	}

	public String execute() throws Exception {

		// PDF格納ディレクトリ作成
		GrFile.makeDirectory(dir);

		return createPdf();
	}
}
