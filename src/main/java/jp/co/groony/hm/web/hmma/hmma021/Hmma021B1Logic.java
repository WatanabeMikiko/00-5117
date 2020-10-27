/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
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
import jp.co.groony.hm.dao.SalesTechSellDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.SalesTechSellDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 技術・店販売上表 ロジック
 * @author kakuta
 */
public class Hmma021B1Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ゴシック25pt(太字)
	 */
    protected Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
    protected Font font_header;
	/**
	 * ゴシック8pt
	 */
    protected Font font_gm;
	/**
	 * 明朝8pt
	 */
    protected Font font_mm;

	/**
	 * ゴシック15pt
	 */
    protected Font font_g15;
	/**
	 * 明朝15pt
	 */
    protected Font font_m15;
	/**
	 * ゴシック8pt赤
	 */
    protected Font font_gm_red;
	/**
	 * ゴシック8pt青
	 */
    protected Font font_gm_blue;
	/**
	 * ゴシック8ptグレイ
	 */
    protected Font font_gm_gray;

	/**
	 * 技術・店販別売上DAO
	 */
	public SalesTechSellDao salesTechSellDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 技術・店販別売上明細取得
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param targetYYYYMM 基準年日
	 */
	public List<SalesTechSellDto> getSalesTechSellList(Integer companyCd, Integer officeCd, Integer accountingPeriod) {

		AccountingPeriodDto apdto = accountingPeriodDao.selectById(companyCd, accountingPeriod);

		List<SalesTechSellDto> salesTechSellList = this.salesTechSellDao.selectTechSellMonthly(companyCd, officeCd, apdto.getBeginning(), apdto.getEnding());

		return salesTechSellList;
	}

	/**
	 * 技術・店販別売上明細取得
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param targetYYYYMM 基準年日
	 */
	public List<SalesTechSellDto> getSalesTechSellListRange(Integer companyCd, Integer officeCd, Date startDate, Date endDate) {

		List<SalesTechSellDto> salesTechSellList = this.salesTechSellDao.selectTechSellMonthly(companyCd, officeCd, startDate, endDate);

		return salesTechSellList;
	}

	/**
	 * 技術・店販別売上合計取得
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param targetYYYYMM 基準年日
	 */
	public SalesTechSellDto getSalesTechSellTotal(Integer companyCd, Integer officeCd, Integer accountingPeriod) {

		AccountingPeriodDto apdto = accountingPeriodDao.selectById(companyCd, accountingPeriod);

		SalesTechSellDto salesTechSellDto = this.salesTechSellDao.selectTechSellAllMonthly(companyCd, officeCd, apdto.getBeginning(), apdto.getEnding());

		return salesTechSellDto;
	}

	/**
	 * 技術・店販別売上合計取得
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param targetYYYYMM 基準年日
	 */
	public SalesTechSellDto getSalesTechSellTotalRange(Integer companyCd, Integer officeCd, Date startDate, Date endDate) {

		SalesTechSellDto salesTechSellDto = this.salesTechSellDao.selectTechSellAllMonthly(companyCd, officeCd, startDate, endDate);

		return salesTechSellDto;
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author kakuta
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salesTechSellItems エクスポートするデータ
	 * @throws IOException
	 */
	public void createExportFile(String tmpFolder, List<SalesTechSellDto> salesTechSellItems) throws IOException {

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
		ttmpLine.add( "月" );
		ttmpLine.add( "客数" );
		ttmpLine.add( "客数累計" );
		ttmpLine.add( "金種別" );
		ttmpLine.add( "技術" );
		ttmpLine.add( "店販" );
		ttmpLine.add( "合計" );
		ttmpLine.add( "技術累計" );
		ttmpLine.add( "店販累計" );
		ttmpLine.add( "合計累計" );

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesTechSellDto salesTechSellDto : salesTechSellItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 1.月
			tmpLine.add( salesTechSellDto.getMonthly() );
			// 2.客数
			tmpLine.add( String.valueOf(salesTechSellDto.getSalHeadCount()) );
			// 3.客数累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalHeadCountCumulative()) );
			// 4.金種別
			tmpLine.add( "現金" );
			// 5.技術
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSum1()) );
			// 6.店販
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSum2()) );
			// 7.合計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSum3()) );
			// 8.技術累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSumCumulative1()) );
			// 9.店販累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSumCumulative2()) );
			// 10.合計累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCashSumCumulative3()) );

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 1.月
			tmpLine.add( salesTechSellDto.getMonthly() );
			// 2.客数
			tmpLine.add( "" );
			// 3.客数累計
			tmpLine.add( "" );
			// 4.金種別
			tmpLine.add( "クレジット" );
			// 5.技術
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSum1()) );
			// 6.店販
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSum2()) );
			// 7.合計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSum3()) );
			// 8.技術累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSumCumulative1()) );
			// 9.店販累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSumCumulative2()) );
			// 10.合計累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositCreditSumCumulative3()) );

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 1.月
			tmpLine.add( salesTechSellDto.getMonthly() );
			// 2.客数
			tmpLine.add( "" );
			// 3.客数累計
			tmpLine.add( "" );
			// 4.金種別
			tmpLine.add( "金券" );
			// 5.技術
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSum1()) );
			// 6.店販
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSum2()) );
			// 7.合計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSum3()) );
			// 8.技術累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSumCumulative1()) );
			// 9.店販累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSumCumulative2()) );
			// 10.合計累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositTicketSumCumulative3()) );

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 1.日
			tmpLine.add( salesTechSellDto.getMonthly() );
			// 2.客数
			tmpLine.add( "" );
			// 3.客数累計
			tmpLine.add( "" );
			// 4.金種別
			tmpLine.add( "売掛金" );
			// 5.技術
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSum1()) );
			// 6.店販
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSum2()) );
			// 7.合計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSum3()) );
			// 8.技術累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSumCumulative1()) );
			// 9.店販累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSumCumulative2()) );
			// 10.合計累計
			tmpLine.add( String.valueOf(salesTechSellDto.getSalDepositReceivableSumCumulative3()) );

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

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

			if (pagenumber < 1) return;

			Rectangle rect = writer.getBoxSize("art");
			PdfPTable table = new PdfPTable(1);
			try {
				table.setWidths(new int[]{100});
				table.setTotalWidth(475f);
				table.setLockedWidth(true);
				table.getDefaultCell().setFixedHeight(22);
				table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
				table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(header);
				table.writeSelectedRows(0, -1, 60, 800, writer.getDirectContent());
			} catch (DocumentException de) {
				de.printStackTrace();
			}

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(
					writer.getDirectContent(),
					Element.ALIGN_CENTER,
					page,
					(rect.getLeft() + rect.getRight()) / 2,
					rect.getBottom() - 18,
					0);
		}
	}

	/**
	 * PDFファイルの作成
	 * @author kakuta
	 *
	 * @param haUserName			作成者
	 * @param selectTenpoGroupName	参照店舗
	 * @param tmpFolder				tempフォルダ
	 * @param title					表題
	 * @param salesTechSellItems	技術・店販売上リスト
	 * @param salesTechSellTotal	技術・店販売上合計
	 * @param mFontSize				フォントサイズ
	 * @param columnCnt				カラム数
	 * @param table_width			カラムの幅
	 * @throws DocumentException
	 * @throws IOException
	 */
	public void createPdf(
			String haUserName,
			String selectTenpoGroupName,
			String tmpFolder,
			String title,
			List<SalesTechSellDto> salesTechSellItems,
			SalesTechSellDto salesTechSellTotal,
			int mFontSize,
			int columnCnt,
			int[] table_width) throws Exception {

		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4, 0, 0, 75, 50);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle(50, 50, 500, 800));

		//(ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
		//(ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//明朝マスターサイズ
		font_mm = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝マスターサイズ赤
		font_gm_red = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//赤をセット
		font_gm_red.setColor(BaseColor.RED);
		//明朝マスターサイズ青
		font_gm_blue = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//青をセット
		font_gm_blue.setColor(BaseColor.BLUE);
		//明朝マスターサイズグレイ
		font_gm_gray = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//グレイをセット
		font_gm_gray.setColor(BaseColor.GRAY);

		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		//文章の出力を開始。
		doc.open();

		//表紙
		PdfPTable htable1 = new PdfPTable(2);
		int htable1_width[] = {35,65};
		htable1.setWidths(htable1_width);
		//表紙タイトル
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", font_title));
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
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( selectTenpoGroupName ), font_m15));
		htable1.addCell(hcell6);

		//表の幅
		htable1.setTotalWidth(500f);
		//rowStart - 書き始める0から始まる行目
		//rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		//xPos - 書かれるテーブルの左上の x 座標
		//yPos - 書かれるテーブルの左上の y 座標
		htable1.writeSelectedRows(0, -1, 50, 600, pdfwriter.getDirectContent());

		doc.resetPageCount();
		//改ページ
		doc.newPage();
		//表の出力
		PdfPTable  table = new PdfPTable (columnCnt);
		table.setWidths(table_width);
		BaseColor titleColor = new BaseColor(255,204,153);
		//ヘッダー
		table.setHeaderRows(1);
    	//会計時間帯
		PdfPCell cell1 = new PdfPCell(new Phrase( "月", font_gm));
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setBackgroundColor(titleColor);
		table.addCell(cell1);
		PdfPCell cell2 = new PdfPCell(new Phrase( "客数" , font_gm));
		cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell2.setBackgroundColor(titleColor);
		table.addCell(cell2);
		PdfPCell cell7 = new PdfPCell(new Phrase( "客数累計" , font_gm));
		cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell7.setBackgroundColor(titleColor);
		table.addCell(cell7);
		PdfPCell cell3 = new PdfPCell(new Phrase( "金種別" , font_gm));
		cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell3.setBackgroundColor(titleColor);
		table.addCell(cell3);
		PdfPCell cell4 = new PdfPCell(new Phrase( "技術" , font_gm));
		cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell4.setBackgroundColor(titleColor);
		table.addCell(cell4);
		PdfPCell cell5 = new PdfPCell(new Phrase( "店販" , font_gm));
		cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell5.setBackgroundColor(titleColor);
		table.addCell(cell5);
		PdfPCell cell6 = new PdfPCell(new Phrase( "合計" , font_gm));
		cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell6.setBackgroundColor(titleColor);
		table.addCell(cell6);
		PdfPCell cell8 = new PdfPCell(new Phrase( "技術累計" , font_gm));
		cell8.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell8.setBackgroundColor(titleColor);
		table.addCell(cell8);
		PdfPCell cell9 = new PdfPCell(new Phrase( "店販累計" , font_gm));
		cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell9.setBackgroundColor(titleColor);
		table.addCell(cell9);
		PdfPCell cell10 = new PdfPCell(new Phrase( "合計累計" , font_gm));
		cell10.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell10.setBackgroundColor(titleColor);
		table.addCell(cell10);

		//表の幅
		table.setTotalWidth(500f);

		int tableRow = 0;
		int[] rowSpan1 = {5,5,5,1,1,1,1,1,1,1};
		int[] rowSpan2 = {0,0,0,1,1,1,1,1,1,1};

		//テーブル内データ作成
		for( SalesTechSellDto salesTechSellDto : (List<SalesTechSellDto>) salesTechSellItems ){


			tableRow =
				this.addRowTable(
						table, 														//追加するテーブル
						tableRow, 													//追加前の行数
						salesTechSellDto.getMonthly(), 								//月
						salesTechSellDto.getSalHeadCount(),							//客数
						salesTechSellDto.getSalHeadCountCumulative(),				//客数累計
						"現金",														//金種別
						salesTechSellDto.getSalDepositCashSum1(), 					//技術
						salesTechSellDto.getSalDepositCashSum2(), 					//店販
						salesTechSellDto.getSalDepositCashSum3(), 					//合計
						salesTechSellDto.getSalDepositCashSumCumulative1(),			//技術累計
						salesTechSellDto.getSalDepositCashSumCumulative2(),			//店販累計
						salesTechSellDto.getSalDepositCashSumCumulative3(),			//合計累計
						rowSpan1);

			tableRow =
				this.addRowTable(
						table, 														//追加するテーブル
						tableRow, 													//追加前の行数
						salesTechSellDto.getMonthly(), 								//月
						0,															//客数
						0,															//客数累計
						"クレジット",												//金種別
						salesTechSellDto.getSalDepositCreditSum1(), 				//技術
						salesTechSellDto.getSalDepositCreditSum2(), 				//店販
						salesTechSellDto.getSalDepositCreditSum3(), 				//合計
						salesTechSellDto.getSalDepositCreditSumCumulative1(), 		//技術累計
						salesTechSellDto.getSalDepositCreditSumCumulative2(), 		//店販累計
						salesTechSellDto.getSalDepositCreditSumCumulative3(), 		//合計累計
						rowSpan2);

			tableRow =
				this.addRowTable(
						table, 														//追加するテーブル
						tableRow, 													//追加前の行数
						salesTechSellDto.getMonthly(),  							//月
						0,															//客数
						0,															//客数累計
						"金券",														//金種別
						salesTechSellDto.getSalDepositTicketSum1(), 				//技術
						salesTechSellDto.getSalDepositTicketSum2(), 				//店販
						salesTechSellDto.getSalDepositTicketSum3(), 				//合計
						salesTechSellDto.getSalDepositTicketSumCumulative1(),	 	//技術累計
						salesTechSellDto.getSalDepositTicketSumCumulative2(), 		//店販累計
						salesTechSellDto.getSalDepositTicketSumCumulative3(), 		//合計累計
						rowSpan2);

			tableRow =
				this.addRowTable(
						table, 														//追加するテーブル
						tableRow, 													//追加前の行数
						salesTechSellDto.getMonthly(), 								//月
						0,															//客数
						0,															//客数累計
						"売掛金",													//金種別
						salesTechSellDto.getSalDepositReceivableSum1(), 			//技術
						salesTechSellDto.getSalDepositReceivableSum2(), 			//店販
						salesTechSellDto.getSalDepositReceivableSum3(), 			//合計
						salesTechSellDto.getSalDepositReceivableSumCumulative1(), 	//技術累計
						salesTechSellDto.getSalDepositReceivableSumCumulative2(), 	//店販累計
						salesTechSellDto.getSalDepositReceivableSumCumulative3(), 	//合計累計
						rowSpan2);

			tableRow =
				this.addRowTable(
						table, 														//追加するテーブル
						tableRow, 													//追加前の行数
						salesTechSellDto.getMonthly(), 								//月
						0,															//客数
						0,															//客数累計
						"全体",														//金種別
						salesTechSellDto.getSalDepositTotalSum1(), 					//技術
						salesTechSellDto.getSalDepositTotalSum2(), 					//店販
						salesTechSellDto.getSalDepositTotalSum3(), 					//合計
						salesTechSellDto.getSalDepositTotalSumCumulative1(), 		//技術累計
						salesTechSellDto.getSalDepositTotalSumCumulative2(), 		//店販累計
						salesTechSellDto.getSalDepositTotalSumCumulative3(), 		//合計累計
						rowSpan2);

			//改ページ処理
			if (tableRow >= 55) {
				//表の表示
//				table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
				doc.add(table);
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();

				tableRow = 0;
			}
		}

		this.addRowTable(
				table,
				tableRow,
				"合計",
				salesTechSellTotal.getSalHeadCount(),
				null,
				"現金",
				salesTechSellTotal.getSalesTechCashAll(),
				salesTechSellTotal.getSalesSellCashAll(),
				salesTechSellTotal.getSalesTotalCashAll(),
				null,
				null,
				null,
				BaseColor.LIGHT_GRAY,
				rowSpan1);

		this.addRowTable(
				table,
				tableRow,
				"合計",
				0,
				null,
				"クレジット",
				salesTechSellTotal.getSalesTechCreditAll(),
				salesTechSellTotal.getSalesSellCreditAll(),
				salesTechSellTotal.getSalesTotalCreditAll(),
				null,
				null,
				null,
				BaseColor.LIGHT_GRAY,
				rowSpan2);

		this.addRowTable(
				table,
				tableRow,
				"合計",
				0,
				null,
				"金券",
				salesTechSellTotal.getSalesTechTicketAll(),
				salesTechSellTotal.getSalesSellTicketAll(),
				salesTechSellTotal.getSalesTotalTicketAll(),
				null,
				null,
				null,
				BaseColor.LIGHT_GRAY,
				rowSpan2);

		this.addRowTable(
				table,
				tableRow,
				"合計",
				0,
				null,
				"売掛金",
				salesTechSellTotal.getSalesTechReceivableAll(),
				salesTechSellTotal.getSalesSellReceivableAll(),
				salesTechSellTotal.getSalesTotalReceivableAll(),
				null,
				null,
				null,
				BaseColor.LIGHT_GRAY,
				rowSpan2);

		this.addRowTable(
				table,
				tableRow,
				"合計",
				0,
				null,
				"全体",
				salesTechSellTotal.getSalesTechAll(),
				salesTechSellTotal.getSalesSellAll(),
				salesTechSellTotal.getSalesTotalAll(),
				null,
				null,
				null,
				BaseColor.LIGHT_GRAY,
				rowSpan2);

		//表の表示
//		table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
		doc.add(table);
		doc.close();
	}

	/**
	 * テーブルに行を追加する
	 * @author kakuta
	 *
	 * @param table					追加するテーブル
	 * @param tableRow				追加前の行数
	 * @param monthly				月
	 * @param headCount				客数
	 * @param headCountCumulative	客数累計
	 * @param salTypeName			金種別
	 * @param salDeposit1			技術
	 * @param salDeposit2			店販
	 * @param salDeposit3			合計
	 * @param salDepositCumulative1	技術累計
	 * @param salDepositCumulative2	店販累計
	 * @param salDepositCumulative3	合計累計
	 * @return 追加後の行数
	 */
	private int addRowTable(
			PdfPTable table,
			int tableRow,
			String monthly,
			Integer headCount,
			Integer headCountCumulative,
			String salTypeName,
			Integer salDeposit1,
			Integer salDeposit2,
			Integer salDeposit3,
			Integer salDepositCumulative1,
			Integer salDepositCumulative2,
			Integer salDepositCumulative3,
			int rowSpan[]) {

		return addRowTable(
				table,
				tableRow,
				monthly,
				headCount,
				headCountCumulative,
				salTypeName,
				salDeposit1,
				salDeposit2,
				salDeposit3,
				salDepositCumulative1,
				salDepositCumulative2,
				salDepositCumulative3,
				null,
				rowSpan);
	}

	/**
	 * テーブルに行を追加する
	 * @author kakuta
	 *
	 * @param table					追加するテーブル
	 * @param tableRow				追加前の行数
	 * @param salOpenDate			合計
	 * @param headCount				客数
	 * @param headCountCumulative	客数累計
	 * @param salTypeName			金種別
	 * @param salDeposit1			技術
	 * @param salDeposit2			店販
	 * @param salDeposit3			合計
	 * @param salDepositCumulative1	技術累計
	 * @param salDepositCumulative2	店販累計
	 * @param salDepositCumulative3	合計累計
	 * @param rowColor				行の色
	 * @param rowSpan				行の結合
	 * @return 追加後の行数
	 */
	private int addRowTable(
			PdfPTable table,
			int tableRow,
			String salOpenDate,
			Integer headCount,
			Integer headCountCumulative,
			String salTypeName,
			Integer salDeposit1,
			Integer salDeposit2,
			Integer salDeposit3,
			Integer salDepositCumulative1,
			Integer salDepositCumulative2,
			Integer salDepositCumulative3,
			BaseColor rowColor,
			int rowSpan[]) {

		//数値表記
		NumberFormat exObject1 = NumberFormat.getNumberInstance();

		tableRow++;

		//日付
		int idx = 0;
		if(rowSpan[idx] > 0) {
			PdfPCell cell1 =  new PdfPCell(new Paragraph(salOpenDate, font_gm));
			cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
			if(rowColor != null) cell1.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell1.setRowspan(rowSpan[idx]);
				cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell1);
		}

		//客数
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell10 =  new PdfPCell(new Paragraph(exObject1.format(headCount) + "人", font_gm));
			cell10.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell10.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell10.setRowspan(rowSpan[idx]);
				cell10.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell10);
		}

		//客数累計
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell9 =  null;
			if (headCountCumulative != null) {
				cell9 =  new PdfPCell(new Paragraph(exObject1.format(headCountCumulative) + "人", font_gm));
			} else {
				cell9 =  new PdfPCell(new Paragraph("", font_gm));
			}
			cell9.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell9.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell9.setRowspan(rowSpan[idx]);
				cell9.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell9);
		}

		//金種別
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell2 =  new PdfPCell(new Paragraph(salTypeName, font_gm));
			cell2.setHorizontalAlignment(Element.ALIGN_LEFT);
			if(rowColor != null) cell2.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell2.setRowspan(rowSpan[idx]);
				cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell2);
		}

		//技術
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell3 =  new PdfPCell(new Paragraph(exObject1.format(salDeposit1)+ "円", font_gm));
			cell3.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell3.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell3.setRowspan(rowSpan[idx]);
				cell3.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell3);
		}

		//店販
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell4 =  new PdfPCell(new Paragraph(exObject1.format(salDeposit2)+ "円", font_gm));
			cell4.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell4.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell4.setRowspan(rowSpan[idx]);
				cell4.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell4);
		}

		//合計
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell5 =  new PdfPCell(new Paragraph(exObject1.format(salDeposit3)+ "円", font_gm));
			cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell5.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell5.setRowspan(rowSpan[idx]);
				cell5.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell5);
		}

		//技術累計
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell6 =  null;
			if (salDepositCumulative1 != null) {
				cell6 =  new PdfPCell(new Paragraph(exObject1.format(salDepositCumulative1)+ "円", font_gm));
			} else {
				cell6 =  new PdfPCell(new Paragraph("", font_gm));
			}
			cell6.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell6.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell6.setRowspan(rowSpan[idx]);
				cell6.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell6);
		}

		//店販累計
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell7 = null;
			if (salDepositCumulative2 != null) {
				cell7 =  new PdfPCell(new Paragraph(exObject1.format(salDepositCumulative2)+ "円", font_gm));
			} else {
				cell7 =  new PdfPCell(new Paragraph("", font_gm));
			}
			cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell7.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell7.setRowspan(rowSpan[idx]);
				cell7.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell7);
		}

		//合計累計
		idx++;
		if(rowSpan[idx] > 0) {
			PdfPCell cell8 = null;
			if (salDepositCumulative3 != null) {
				cell8 =  new PdfPCell(new Paragraph(exObject1.format(salDepositCumulative3)+ "円", font_gm));
			} else {
				cell8 =  new PdfPCell(new Paragraph("", font_gm));
			}
			cell8.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if(rowColor != null) cell8.setBackgroundColor(rowColor);
			if(rowSpan[idx] > 1) {
				cell8.setRowspan(rowSpan[idx]);
				cell8.setVerticalAlignment(Element.ALIGN_MIDDLE);
			}
			table.addCell(cell8);
		}

		return tableRow;
	}
}
