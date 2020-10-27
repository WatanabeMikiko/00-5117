/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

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


/**
 * 客層別売上－日別
 * （商品別売上－日別・担当別売上－日別の詳細画面兼用）
 * @author matuda
 */
public class Hmma02133Logic extends Hmma021PdfLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	
//	/**
//	 * 商品DAO
//	 */
//	public GoodsDao goodsDao;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	
	/**
	 * PDFファイルの作成（担当別）
	 * ※担当別以外の処理はHmma021PdfLogic
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(
			String haUserName,
			String selectTenpoGroupName,
			String tmpFolder,
			String title,
			List<HikakuDto> hikakuItems,
			String hikakuDate1,
			String hikakuDate2,
			String hikakuDate3,
			String hikakuDate5,
			int mFontSize,
			boolean posKbn ) throws Exception{
		
		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4.rotate(), 50, 50, 50, 50); 
		
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + 
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		
		//ディレクトリの作成
		GrFile.makeDirectory(dir);
		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		
		//(ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
		//(ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//明朝マスターサイズ
		font_mm = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),15);
		//明朝マスターサイズ赤
		font_gm_red = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//赤をセット
		font_gm_red.setColor(Color.RED);
		//明朝マスターサイズ青
		font_gm_blue = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//青をセット
		font_gm_blue.setColor(Color.BLUE);
		//明朝マスターサイズグレイ
		font_gm_gray = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),mFontSize);
		//グレイをセット
		font_gm_gray.setColor(Color.GRAY);
		//数値表記
		NumberFormat exObject1 = NumberFormat.getNumberInstance();
		//パーセント表記
//		NumberFormat exObject2 = NumberFormat.getPercentInstance();
		
		//文章の出力を開始。
		doc.open(); 
		
		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(
				new Phrase( title, font_header), false);
		header.setAlignment(Element.ALIGN_CENTER);
		doc.setHeader(header);
		
		//フッターの設定
		HeaderFooter footer = new HeaderFooter(
				new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);
		//表紙
		PdfPTable htable1 = new PdfPTable(2);
		int htable1_width[] = {40,60};    
		htable1.setWidths(htable1_width);   
		//表紙タイトル
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new Color(255, 255, 255));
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

		//最大値（当日）
		PdfPCell hcell7 = new PdfPCell(new Phrase( "当日" + hikakuDate1 + "最大値", font_g15));
		hcell7.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell7);
		PdfPCell hcell8 = new PdfPCell(new Phrase(exObject1.format( this.max1 ) + "円" , font_m15));
		hcell8.setHorizontalAlignment(Element.ALIGN_RIGHT);
		htable1.addCell( hcell8);
		//最大値（前日）
		PdfPCell hcell9 = new PdfPCell(new Phrase( "前日" + hikakuDate2 + "最大値", font_g15));
		hcell9.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell9);
		PdfPCell hcell10 = new PdfPCell(new Phrase(exObject1.format( this.max2 ) + "円" , font_m15));
		hcell10.setHorizontalAlignment(Element.ALIGN_RIGHT);
		htable1.addCell( hcell10);
		//最大値（前週）
		PdfPCell hcell11 = new PdfPCell(new Phrase( "前週" + hikakuDate3 + "最大値", font_g15));
		hcell11.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell11);
		PdfPCell hcell12 = new PdfPCell(new Phrase(exObject1.format( this.max3 ) + "円" , font_m15));
		hcell12.setHorizontalAlignment(Element.ALIGN_RIGHT);
		htable1.addCell( hcell12);
		//最大値（前年）
		PdfPCell hcell13 = new PdfPCell(new Phrase( "前年" + hikakuDate5 + "最大値", font_g15));
		hcell13.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable1.addCell(hcell13);
		PdfPCell hcell14 = new PdfPCell(new Phrase(exObject1.format( this.max5 ) + "円" , font_m15));
		hcell14.setHorizontalAlignment(Element.ALIGN_RIGHT);
		htable1.addCell( hcell14);

		//表の幅
		htable1.setTotalWidth(742f);
		//rowStart - 書き始める0から始まる行目 
		//rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます 
		//xPos - 書かれるテーブルの左上の x 座標 
		//yPos - 書かれるテーブルの左上の y 座標
		htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());
		
		doc.resetPageCount();
		//改ページ
		doc.newPage();
		//表の出力
		PdfPTable table = new PdfPTable(posKbn ? 32 : 28);
		int table_width32[] = {7,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3};
		int table_width28[] = {11,3,3,3,3,3,5,3,3,3,3,3,3,5,3,3,3,3,3,3,5,3,3,3,3,3,3,5};
		table.setWidths(posKbn ? table_width32 : table_width28);
		Color titleColor = new Color(255,204,153);
		table.setHeaderRows(2);
		//表の幅
		table.setTotalWidth(742f);
		
		//一覧ヘッダ１行目
		PdfPCell cell1 = new PdfPCell(new Phrase( "比較日", font_gm));
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setBackgroundColor(titleColor);
		table.addCell(cell1);

		PdfPCell cell2 = new PdfPCell(new Phrase(  "当日" +hikakuDate1 , font_gm));
		cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell2.setBackgroundColor(titleColor);
		cell2.setColspan(posKbn ? 7 : 6);
		table.addCell(cell2);
		
		PdfPCell cell3 = new PdfPCell(new Phrase(  "前日" +hikakuDate2 , font_gm));
		cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell3.setBackgroundColor(titleColor);
		cell3.setColspan(posKbn ? 8 : 7);
		table.addCell(cell3);
		
		PdfPCell cell4 = new PdfPCell(new Phrase(  "前週" +hikakuDate3 , font_gm));
		cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell4.setBackgroundColor(titleColor);
		cell4.setColspan(posKbn ? 8 : 7);
		table.addCell(cell4);
		
		PdfPCell cell5 = new PdfPCell(new Phrase(  "前年" +hikakuDate5 , font_gm));
		cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell5.setBackgroundColor(titleColor);
		cell5.setColspan(posKbn ? 8 : 7);
		table.addCell(cell5);
		
		//一覧ヘッダ２行目
		PdfPCell cell11 = new PdfPCell(new Phrase( "客層種別", font_gm));
		cell11.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell11.setBackgroundColor(titleColor);
		table.addCell(cell11);
		//当日
		if (posKbn) {
			PdfPCell cell12 = new PdfPCell(new Phrase( "組数", font_gm));
			cell12.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell12.setBackgroundColor(titleColor);
			table.addCell(cell12);
		}
		PdfPCell cell13 = new PdfPCell(new Phrase( "客数", font_gm));
		cell13.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell13.setBackgroundColor(titleColor);
		table.addCell(cell13);
		PdfPCell cell14 = new PdfPCell(new Phrase( "新規", font_gm));
		cell14.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell14.setBackgroundColor(titleColor);
		table.addCell(cell14);
		PdfPCell cell15 = new PdfPCell(new Phrase( "リピート", font_gm));
		cell15.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell15.setBackgroundColor(titleColor);
		table.addCell(cell15);
		PdfPCell cell16 = new PdfPCell(new Phrase( "客単価", font_gm));
		cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell16.setBackgroundColor(titleColor);
		table.addCell(cell16);
		PdfPCell cell17 = new PdfPCell(new Phrase( "指名数", font_gm));
		cell17.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell17.setBackgroundColor(titleColor);
		table.addCell(cell17);
		PdfPCell cell18 = new PdfPCell(new Phrase( "売上高", font_gm));
		cell18.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell18.setBackgroundColor(titleColor);
		table.addCell(cell18);
		//前日
		if (posKbn) {
			PdfPCell cell19 = new PdfPCell(new Phrase( "組数", font_gm));
			cell19.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell19.setBackgroundColor(titleColor);
			table.addCell(cell19);
		}
		PdfPCell cell20 = new PdfPCell(new Phrase( "客数", font_gm));
		cell20.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell20.setBackgroundColor(titleColor);
		table.addCell(cell20);
		PdfPCell cell21 = new PdfPCell(new Phrase( "新規", font_gm));
		cell21.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell21.setBackgroundColor(titleColor);
		table.addCell(cell21);
		PdfPCell cell22 = new PdfPCell(new Phrase( "リピート", font_gm));
		cell22.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell22.setBackgroundColor(titleColor);
		table.addCell(cell22);
		PdfPCell cell23 = new PdfPCell(new Phrase( "客単価", font_gm));
		cell23.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell23.setBackgroundColor(titleColor);
		table.addCell(cell23);
		PdfPCell cell24 = new PdfPCell(new Phrase( "指名数", font_gm));
		cell24.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell24.setBackgroundColor(titleColor);
		table.addCell(cell24);
		PdfPCell cell25 = new PdfPCell(new Phrase( "売上高", font_gm));
		cell25.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell25.setBackgroundColor(titleColor);
		table.addCell(cell25);
		PdfPCell cell26 = new PdfPCell(new Phrase( "当日／比較日", font_gm));
		cell26.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell26.setBackgroundColor(titleColor);
		table.addCell(cell26);
		//前週
		if (posKbn) {
			PdfPCell cell27 = new PdfPCell(new Phrase( "組数", font_gm));
			cell27.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell27.setBackgroundColor(titleColor);
			table.addCell(cell27);
		}
		PdfPCell cell28 = new PdfPCell(new Phrase( "客数", font_gm));
		cell28.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell28.setBackgroundColor(titleColor);
		table.addCell(cell28);
		PdfPCell cell29 = new PdfPCell(new Phrase( "新規", font_gm));
		cell29.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell29.setBackgroundColor(titleColor);
		table.addCell(cell29);
		PdfPCell cell30 = new PdfPCell(new Phrase( "リピート", font_gm));
		cell30.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell30.setBackgroundColor(titleColor);
		table.addCell(cell30);
		PdfPCell cell31 = new PdfPCell(new Phrase( "客単価", font_gm));
		cell31.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell31.setBackgroundColor(titleColor);
		table.addCell(cell31);
		PdfPCell cell32 = new PdfPCell(new Phrase( "指名数", font_gm));
		cell32.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell32.setBackgroundColor(titleColor);
		table.addCell(cell32);
		PdfPCell cell33 = new PdfPCell(new Phrase( "売上高", font_gm));
		cell33.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell33.setBackgroundColor(titleColor);
		table.addCell(cell33);
		PdfPCell cell34 = new PdfPCell(new Phrase( "当日／比較日", font_gm));
		cell34.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell34.setBackgroundColor(titleColor);
		table.addCell(cell34);
		//前年
		if (posKbn) {
			PdfPCell cell35 = new PdfPCell(new Phrase( "組数", font_gm));
			cell35.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell35.setBackgroundColor(titleColor);
			table.addCell(cell35);
		}
		PdfPCell cell36 = new PdfPCell(new Phrase( "客数", font_gm));
		cell36.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell36.setBackgroundColor(titleColor);
		table.addCell(cell36);
		PdfPCell cell37 = new PdfPCell(new Phrase( "新規", font_gm));
		cell37.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell37.setBackgroundColor(titleColor);
		table.addCell(cell37);
		PdfPCell cell38 = new PdfPCell(new Phrase( "リピート", font_gm));
		cell38.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell38.setBackgroundColor(titleColor);
		table.addCell(cell38);
		PdfPCell cell39 = new PdfPCell(new Phrase( "客単価", font_gm));
		cell39.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell39.setBackgroundColor(titleColor);
		table.addCell(cell39);
		PdfPCell cell40 = new PdfPCell(new Phrase( "指名数", font_gm));
		cell40.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell40.setBackgroundColor(titleColor);
		table.addCell(cell40);
		PdfPCell cell41 = new PdfPCell(new Phrase( "売上高", font_gm));
		cell41.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell41.setBackgroundColor(titleColor);
		table.addCell(cell41);
		PdfPCell cell42 = new PdfPCell(new Phrase( "当日／比較日", font_gm));
		cell42.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell42.setBackgroundColor(titleColor);
		table.addCell(cell42);
		
		int tableRow = 0;
		//テーブル内データ作成
		for( HikakuDto dto : (List<HikakuDto>) hikakuItems ){
			tableRow++;
			//比較区分名
			PdfPCell cell_sum1 =  new PdfPCell(new Phrase( dto.getKbnName() , font_gm));
			cell_sum1.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell_sum1);
			
			//当日
			//組数
			if (posKbn) {
				PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount1()) + "組", font_gm));
				cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum2);
			}
			//客数
			PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount1()) + "人", font_gm));
			cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum3);
			//新規
			PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(dto.getFirstHeadCount1()) + "人", font_gm));
			cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum4);
			//リピート
			PdfPCell cell_sum5 = new PdfPCell(new Phrase(exObject1.format(dto.getRepeaterHeadCount1()) + "人", font_gm));
			cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum5);
			//客単価
			PdfPCell cell_sum6 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt1()), fraction, space, comma) + "円", font_gm));
			cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum6);
			//指名数
			PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(dto.getNominateCount1()) + "人", font_gm));
			cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum7);
			//売上高
			PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal1()) + "円", font_gm));
			cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum8);
			
			//前日
			//組数
			if (posKbn) {
				PdfPCell cell_sum9 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount2()) + "組", font_gm));
				cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum9);
			}
			//客数
			PdfPCell cell_sum10 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount2()) + "人", font_gm));
			cell_sum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum10);
			//新規
			PdfPCell cell_sum11 = new PdfPCell(new Phrase(exObject1.format(dto.getFirstHeadCount2()) + "人", font_gm));
			cell_sum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum11);
			//リピート
			PdfPCell cell_sum12 = new PdfPCell(new Phrase(exObject1.format(dto.getRepeaterHeadCount2()) + "人", font_gm));
			cell_sum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum12);
			//客単価
			PdfPCell cell_sum13 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt2()), fraction, space, comma) + "円", font_gm));
			cell_sum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum13);
			//指名数
			PdfPCell cell_sum14 = new PdfPCell(new Phrase(exObject1.format(dto.getNominateCount2()) + "人", font_gm));
			cell_sum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum14);
			//売上高
			PdfPCell cell_sum15 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal2()) + "円", font_gm));
			cell_sum15.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum15);
			//比較割合
			PdfPCell cell_sum16 = null;
			if( null != dto.getSalPercent2() ){
				//比較割合
				cell_sum16 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent2()) + "％" , font_gm));
				cell_sum16.setHorizontalAlignment(Element.ALIGN_RIGHT);
			}else{
				//比較割合
				cell_sum16 = new PdfPCell(new Phrase( "－" , font_gm));
				cell_sum16.setHorizontalAlignment(Element.ALIGN_CENTER);
			}
			table.addCell(cell_sum16);
			
			//前週
			//組数
			if (posKbn) {
				PdfPCell cell_sum17 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount3()) + "組", font_gm));
				cell_sum17.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum17);
			}
			//客数
			PdfPCell cell_sum18 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount3()) + "人", font_gm));
			cell_sum18.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum18);
			//新規
			PdfPCell cell_sum19 = new PdfPCell(new Phrase(exObject1.format(dto.getFirstHeadCount3()) + "人", font_gm));
			cell_sum19.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum19);
			//リピート
			PdfPCell cell_sum20 = new PdfPCell(new Phrase(exObject1.format(dto.getRepeaterHeadCount3()) + "人", font_gm));
			cell_sum20.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum20);
			//客単価
			PdfPCell cell_sum21 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt3()), fraction, space, comma) + "円", font_gm));
			cell_sum21.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum21);
			//指名数
			PdfPCell cell_sum22 = new PdfPCell(new Phrase(exObject1.format(dto.getNominateCount3()) + "人", font_gm));
			cell_sum22.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum22);
			//売上高
			PdfPCell cell_sum23 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal3()) + "円", font_gm));
			cell_sum23.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum23);
			//比較割合
			PdfPCell cell_sum24 = null;
			if( null != dto.getSalPercent3() ){
				//比較割合
				cell_sum24 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent3()) + "％" , font_gm));
				cell_sum24.setHorizontalAlignment(Element.ALIGN_RIGHT);
			}else{
				//比較割合
				cell_sum24 = new PdfPCell(new Phrase( "－" , font_gm));
				cell_sum24.setHorizontalAlignment(Element.ALIGN_CENTER);
			}
			table.addCell( cell_sum24 );
			
			//前年
			//組数
			if (posKbn) {
				PdfPCell cell_sum25 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount5()) + "組", font_gm));
				cell_sum25.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell_sum25);
			}
			//客数
			PdfPCell cell_sum26 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount5()) + "人", font_gm));
			cell_sum26.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum26);
			//新規
			PdfPCell cell_sum27 = new PdfPCell(new Phrase(exObject1.format(dto.getFirstHeadCount5()) + "人", font_gm));
			cell_sum27.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum27);
			//リピート
			PdfPCell cell_sum28 = new PdfPCell(new Phrase(exObject1.format(dto.getRepeaterHeadCount5()) + "人", font_gm));
			cell_sum28.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum28);
			//客単価
			PdfPCell cell_sum29 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt5()), fraction, space, comma) + "円", font_gm));
			cell_sum29.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum29);
			//指名数
			PdfPCell cell_sum30 = new PdfPCell(new Phrase(exObject1.format(dto.getNominateCount5()) + "人", font_gm));
			cell_sum30.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum30);
			//売上高
			PdfPCell cell_sum31 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal5()) + "円", font_gm));
			cell_sum31.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell_sum31);
			//比較割合
			PdfPCell cell_sum32 = null;
			if( null != dto.getSalPercent5() ){
				//比較割合
				cell_sum32 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent5()) + "％" , font_gm));
				cell_sum32.setHorizontalAlignment(Element.ALIGN_RIGHT);
			}else{
				//比較割合
				cell_sum32 = new PdfPCell(new Phrase( "－" , font_gm));
				cell_sum32.setHorizontalAlignment(Element.ALIGN_CENTER);
			}
			table.addCell( cell_sum32 );
			
			//改ページ処理
			if (tableRow >= 40) {
				//表の表示
				table.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();
				tableRow = 0;
			}
		}
		
		//表の表示
		table.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());
		doc.close(); 
		
		return dir;
	}

	public String createPdf(
			String haUserName,
			String selectTenpoGroupName,
			String tmpFolder,
			String title,
			List<HikakuDto> hikakuItems,
			String hikakuDate1,
			String hikakuDate2,
			String hikakuDate3,
			String hikakuDate5,
			String hikakuDateName,
			String hikakuDateName1,
			String hikakuDateName2,
			String hikakuDateName3,
			String hikakuDateName5,
			String kbnTitle,
			String hikakuName,
			int mFontSize,
			int columnCnt, 
			int[] table_width, 
			boolean goodsFlg,
			boolean posKbn) throws Exception{

		return createPdf(haUserName, selectTenpoGroupName, tmpFolder, title,
				hikakuItems, hikakuDate1, hikakuDate2, hikakuDate3, hikakuDate5, hikakuDateName,
				hikakuDateName1, hikakuDateName2, hikakuDateName3, hikakuDateName5, kbnTitle,
				hikakuName, mFontSize, columnCnt, table_width, goodsFlg, posKbn, false);
	}
}
