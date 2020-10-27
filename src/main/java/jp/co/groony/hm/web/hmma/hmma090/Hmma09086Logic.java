/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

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

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * マスタメンテ - スタッフ休日設定画面 ロジック
 * @author t.yasojima
 *
 */
public class Hmma09086Logic extends Hmma090Logic {

	private static final float DOC_A4_WIDTH 		= 842f;		// A4用紙 幅
	private static final float DOC_A4_HEIGHT 		= 595f;		// A4用紙 高さ
	private static final float DOC_MARGIN_LEFT		= 50f;		// Document Margin Left
	private static final float DOC_MARGIN_RIGHT		= 50f;		// Document Margin Right
	private static final float DOC_MARGIN_TOP		= 50f;		// Document Margin Top
	private static final float DOC_MARGIN_BOTTOM	= 50f;		// Document Margin Bottom
	private static final float SHIFT_TABLE_WIDTH 	= 742f;		// Table幅
	private static final float PATTERN_TABLE_WIDTH 	= 280f;		// Table幅

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ゴシック12pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;

	/**
	 * 販促ユーザ Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード、店舗グループNoによる販促ユーザ取得
* 	 * @param companyCd 店舗グループNo
	 * @param officeCd 店舗グループNo
	 * @return 販促ユーザ
	 */
	public List<HansokuUserDto> selectStaffNames(Integer companyCd, Integer officeCd) {

		return this.hansokuUserDao.selectPosTermTantouOrderDsp(companyCd, officeCd, null);
	}

	/**
	 * 店舗の有効定休日を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<HolidayDto> selectHolidayList(Integer companyCd, Integer officeCd) {
		return this.holidayDao.selectAllNotCancelHolidayList(companyCd, officeCd);
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 店舗名
	 * @param 出力対象年
	 * @param 出力対象月
	 * @param 日数
	 * @param 作成日
	 * @param シフトデータ Dto
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String tenpoName, Integer companyCd, String targetYear, String targetMonth, int dayColCount, String reportDate,
			List<ShiftTableRowDto> shiftTableRowItems, Integer officeCd) throws Exception{

		int tableRow = 0;
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SHIFT_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// A4横
		Document doc = new Document(PageSize.A4.rotate(), DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "shift_pattern.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle( DOC_A4_WIDTH, DOC_A4_HEIGHT ));

		//(ゴシック12pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),12,Font.BOLD);

		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( title + GrDate.getSysDateTimeStr("　　　　　yyyy/MM/dd　出力"), font_header), false);
		header.setAlignment(Element.ALIGN_CENTER);
		doc.setHeader(header);

		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//文章出力開始。
		doc.open();

		//シフト表の出力 ※列数は対象年月によって異なる
		PdfPTable shiftTable = new PdfPTable(dayColCount+1);

		//シフト表の列比率
		int shiftTableWidth[] = new int[dayColCount+1];
		shiftTableWidth[0] = 2;
		for ( int i = 1; i < shiftTableWidth.length; i++ ) {
			shiftTableWidth[i] = 1;
		}
		shiftTable.setWidths(shiftTableWidth);

		//シフト表のヘッダを設定
		setShiftTableHeader(shiftTable, dayColCount);

		//シフト表のボディを設定
		tableRow = 0;
		for( ShiftTableRowDto shiftTableRowDto : (List<ShiftTableRowDto>) shiftTableRowItems ){

			//改ページ処理
			if (tableRow > 20) {
				//シフト表の表示
				shiftTable.writeSelectedRows(0, -1, 50, 505, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				shiftTable.deleteBodyRows();
				//表ヘッダを設定
				setShiftTableHeader(shiftTable, dayColCount);
				//初期化
				tableRow = 0;
			}

			//スタッフ名
			PdfPCell cellName = createDataFieldCell(shiftTableRowDto.daySetItems.get(0).staffName);
			shiftTable.addCell(cellName);

			//対象年月の1日～末日まで
			PdfPCell cellDay;
			for ( int i = 0; i < dayColCount; i++ ) {
				if (shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).teikyubi ||
						shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).tenkyubi) {
					//店舗の休日の場合
					cellDay = createDataFieldCell("店休");

				} else if (shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).holidayEnable
						|| shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).holidayDisable) {
					//スタッフの休日の場合
					cellDay = createDataFieldCell("休");

				} else if (null != shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).shiftPatternNm) {
					//シフトパターンの場合
					cellDay = createDataFieldCell(shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).shiftPatternNm);
				} else {
					cellDay = createDataFieldCell("");
				}
				shiftTable.addCell( cellDay );
			}

			//ページあたりの行数
			tableRow++;
		}

		//シフト表の表示
		if (0 != tableRow) {
			shiftTable.writeSelectedRows(0, -1, 50, 505, pdfwriter.getDirectContent());
		}

		//1ページ目のパターン表の行数
		int patternFirstRow = 20 - tableRow;

		//パターン表の出力開始位置
		int patternStartPosY = (505 / 21) * patternFirstRow;
		if (patternStartPosY == 0) {
			patternStartPosY = 505;
		}

		//パターン表の出力
		PdfPTable patternTable = new PdfPTable(4);

		//パターン表の列比率
		int patternTableWidth[] = { 5, 5, 5, 15 };
		patternTable.setWidths(patternTableWidth);
		patternTable.getDefaultCell().setPadding(0f);

		//パターン表のヘッダを設定
		setPaternTableHeader(patternTable);

		List<ShiftPatternDto> shiftpattern = shiftPatternDao.selectByUseShift(companyCd, officeCd, targetYear+"/"+targetMonth );
		tableRow = 0;
		if (patternFirstRow == 0) {
			patternFirstRow=20;
		}
		int maxRow = patternFirstRow;
		for (ShiftPatternDto spDto: shiftpattern) {

			//改ページ処理
			if (tableRow >= maxRow) {
				//パターン表の表示
				patternTable.writeSelectedRows(0, -1, 50, patternStartPosY, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				patternTable.deleteBodyRows();
				//パターン表のヘッダを設定
				setPaternTableHeader(patternTable);
				//初期化
				tableRow = 0;
				maxRow=20;
				patternStartPosY=505;
			}

			//パターン名
			PdfPCell cellName = createDataFieldCellNosize(spDto.getShift_pattern_nm());
			patternTable.addCell(cellName);

			//出勤
			PdfPCell cellWorkStartTime = createDataFieldCellNosize(GrDate.timestampToStr(spDto.getWork_start_time(), ShiftPatternLogic.FORMAT_HHMM));
			patternTable.addCell(cellWorkStartTime);

			//退勤
			PdfPCell cellWorkEndTime = createDataFieldCellNosize(GrDate.timestampToStr(spDto.getWork_end_time(), ShiftPatternLogic.FORMAT_HHMM));
			patternTable.addCell(cellWorkEndTime);

			//予約不可時間
			PdfPCell cellRestTime;
			//予約不可時間１も２もnullの場合
			if (null == spDto.getImpossible_first_start_time() && null == spDto.getImpossible_second_start_time()) {
				cellRestTime = createDataFieldCellNosize("－");
			} else if(null == spDto.getImpossible_second_start_time()) {
				//予約不可時間が1のみの場合
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_first_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_first_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			} else if(null == spDto.getImpossible_first_start_time()) {
				//予約不可時間が2のみの場合
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_second_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			} else {
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s　%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_first_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_first_end_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			}
			patternTable.addCell(cellRestTime);

			//ページあたりの行数
			tableRow++;
		}

		if (0 != tableRow) {
			//パターン表の表示
			patternTable.writeSelectedRows(0, -1, 50, patternStartPosY, pdfwriter.getDirectContent());
		}
		doc.close();
		return dir;
	}

	/**
	 * シフト表ヘッダ設定
	 * @param table
	 * @param dayColCount
	 */
	private void setShiftTableHeader(PdfPTable table, int dayColCount){
		//スタッフ名
		PdfPCell cellName = createTitleCell("スタッフ名");
		table.addCell(cellName);
		//対象年月の日数分列名を出力する
		for (int i = 1; i <= dayColCount; i++ ) {
			PdfPCell cellDay = createTitleCell(new Integer(i).toString() + "日");
			table.addCell(cellDay);
		}
		//表の幅
        table.setTotalWidth(SHIFT_TABLE_WIDTH);
		return;
	}

	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		Color fieldColor = new Color(0xd5,0xd5,0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
        cell.setFixedHeight(20f);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCellNosize(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		return cell;
	}

	/**
	 * パターン表ヘッダ設定
	 * @param table
	 * @param colCount
	 */
	private void setPaternTableHeader(PdfPTable table){

		PdfPCell cellName = createTitleCell("パターン名");
		table.addCell(cellName);
		cellName = createTitleCell("出勤");
		table.addCell(cellName);
		cellName = createTitleCell("退勤");
		table.addCell(cellName);
		cellName = createTitleCell("予約不可時間");
		table.addCell(cellName);

		//表の幅
        table.setTotalWidth(PATTERN_TABLE_WIDTH);
		return;
	}

}
