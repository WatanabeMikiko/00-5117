/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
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
import jp.co.groony.hm.web.hmma.hmma021.DaysOfMonth.DaysOfMonthTitle;
import jp.co.groony.hm.web.hmma.hmma021.HikakuDto.DayCntTotal;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * PDFロジック
 * @author matuda
 */
public class Hmma021PdfLogic extends Hmma021Logic {

	/**
	 * 表示する小数点以下桁数
	 */
	final protected int fraction = 1;

	/**
	 * 割り切れた場合の小数点以下桁数まで埋めるスペース文字
	 */
	final protected String space = "";

	/**
	 * カンマ付き表示可否
	 */
	final protected boolean comma = true;

	/**
	 * １行目ヘッダーカラム数（最左のタイトル分含ない）
	 * 動的に内容が変わる部分のカラム数
	 */
	static final private int SHOW_COL_VALUE_OF_ROW1 = 4;

	/**
	 * カラムの最初を定義
	 * ソース中に＋１でカラム移動する際にわかりやすくする為に使用
	 */
	static final private int SHOW_COL_ORIGINAL_NO = 0;

	static final private int SHOW_COL_LEFT = 0;
	static final private int SHOW_COL_RIGT = 1;

	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE1 = 0;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE2 = 4;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE3 = 8;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE4 = 12;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE5 = 16;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE6 = 20;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE7 = 24;
	/**
	 * 配列操作の為、0(origin)で指定
	 */
	static final private int BIGIN_DAY_FROM_TABLE8 = 28;

	/**
	 * PDFファイルの作成
	 * @param daysOfMonthDispOn
	 * @param page
	 *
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
			boolean posKbn, boolean daysOfMonthDispOn ) throws Exception{
		return this.createPdf(
				haUserName,
				selectTenpoGroupName,
				tmpFolder,
				title,
				hikakuItems,
				hikakuDate1,
				hikakuDate2,
				hikakuDate3,
				null,
				hikakuDate5,
				hikakuDateName,
				hikakuDateName1,
				hikakuDateName2,
				hikakuDateName3,
				null,
				hikakuDateName5,
				kbnTitle,
				hikakuName,
				mFontSize,
				columnCnt,
				table_width,
				goodsFlg,
				posKbn,
				daysOfMonthDispOn,
				false);
	}

	/**
	 * PDFファイルの作成
	 * @param daysOfMonthDispOn
	 * @param page
	 *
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
			String hikakuDate4,
			String hikakuDate5,
			String hikakuDateName,
			String hikakuDateName1,
			String hikakuDateName2,
			String hikakuDateName3,
			String hikakuDateName4,
			String hikakuDateName5,
			String kbnTitle,
			String hikakuName,
			int mFontSize,
			int columnCnt,
			int[] table_width,
			boolean goodsFlg,
			boolean posKbn, boolean daysOfMonthDispOn, boolean douzikiFlag ) throws Exception{

		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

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
        //ゴシック13pt
        font_g13 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),13);
        //明朝15pt
        font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),15);
        //明朝13pt
        font_m13 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),13);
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
        NumberFormat exObject2 = NumberFormat.getPercentInstance();

        //文章の出力を開始。
        doc.open();

        //ヘッダーの設定
        HeaderFooter header = new HeaderFooter(
            new Phrase( title.replaceAll("\n",""), font_header), false);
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
        int htable1_width[] = {48,52};
        htable1.setWidths(htable1_width);
        //表紙タイトル
        PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n", font_title));
        htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htCell1.setColspan(2);
        htCell1.setBorderColor(new Color(255, 255, 255));
        htable1.addCell(htCell1);
		//作成日
        PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g13));
        hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell1);
        PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrDate.getSysDateTimeStr("yyyy/MM/dd"), font_m13));
        hcell2.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g13));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( haUserName ), font_m13));
        hcell4.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell4);
		//参照店(選択店舗グループ名)
        PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g13));
        hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell5);
        PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( selectTenpoGroupName ), font_m13));
        hcell6.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell6);
        //最大値単位セット
        String maxTani = goodsFlg ? "個" : "円";
        if( !GrStr.isBlank(hikakuDate1) && !goodsFlg ){
    		//最大値
            PdfPCell hcell7 = new PdfPCell(new Phrase( hikakuDateName1 + hikakuDate1 + "最大値", font_g13));
            hcell7.setHorizontalAlignment(Element.ALIGN_CENTER);
            htable1.addCell(hcell7);
            PdfPCell hcell8 = new PdfPCell(new Phrase(exObject1.format( this.max1 ) + maxTani , font_m13));
            hcell8.setHorizontalAlignment(Element.ALIGN_RIGHT);
            htable1.addCell( hcell8);
        }
        if( !GrStr.isBlank(hikakuDate2) && !goodsFlg ){
    		//最大値
            PdfPCell hcell9 = new PdfPCell(new Phrase( hikakuDateName2 + hikakuDate2 + "最大値", font_g13));
            hcell9.setHorizontalAlignment(Element.ALIGN_CENTER);
            htable1.addCell(hcell9);
            PdfPCell hcell10 = new PdfPCell(new Phrase(exObject1.format( this.max2 ) + maxTani , font_m13));
            hcell10.setHorizontalAlignment(Element.ALIGN_RIGHT);
            htable1.addCell( hcell10);
        }
        if(douzikiFlag){
            if( !GrStr.isBlank(hikakuDate4) && !goodsFlg ){
        		//最大値
                PdfPCell hcell13 = new PdfPCell(new Phrase( hikakuDateName4 + hikakuDate4 + "\n" + "最大値", font_g13));
                hcell13.setHorizontalAlignment(Element.ALIGN_CENTER);
                htable1.addCell(hcell13);
                PdfPCell hcell14 = new PdfPCell(new Phrase(exObject1.format( this.max4 ) + maxTani , font_m13));
                hcell14.setHorizontalAlignment(Element.ALIGN_RIGHT);
                htable1.addCell( hcell14);
            }
            if( !GrStr.isBlank(hikakuDate3) && !goodsFlg ){
        		//最大値
                PdfPCell hcell11 = new PdfPCell(new Phrase( hikakuDateName3 + hikakuDate3 + "最大値", font_g13));
                hcell11.setHorizontalAlignment(Element.ALIGN_CENTER);
                htable1.addCell(hcell11);
                PdfPCell hcell12 = new PdfPCell(new Phrase(exObject1.format( this.max3 ) + maxTani , font_m13));
                hcell12.setHorizontalAlignment(Element.ALIGN_RIGHT);
                htable1.addCell( hcell12);
            }
        }else{
            if( !GrStr.isBlank(hikakuDate3) && !goodsFlg ){
        		//最大値
                PdfPCell hcell11 = new PdfPCell(new Phrase( hikakuDateName3 + hikakuDate3 + "最大値", font_g13));
                hcell11.setHorizontalAlignment(Element.ALIGN_CENTER);
                htable1.addCell(hcell11);
                PdfPCell hcell12 = new PdfPCell(new Phrase(exObject1.format( this.max3 ) + maxTani , font_m13));
                hcell12.setHorizontalAlignment(Element.ALIGN_RIGHT);
                htable1.addCell( hcell12);
            }
//            if( !GrStr.isBlank(hikakuDate4) && !goodsFlg ){
//        		//最大値
//                PdfPCell hcell13 = new PdfPCell(new Phrase( hikakuDateName4 + hikakuDate4 + "最大値", font_g13));
//                hcell13.setHorizontalAlignment(Element.ALIGN_CENTER);
//                htable1.addCell(hcell13);
//                PdfPCell hcell14 = new PdfPCell(new Phrase(exObject1.format( this.max4 ) + maxTani , font_m13));
//                hcell14.setHorizontalAlignment(Element.ALIGN_RIGHT);
//                htable1.addCell( hcell14);
//            }
        }
        if(douzikiFlag){
	        if( !GrStr.isBlank(hikakuDate5) && !goodsFlg ){
	    		//最大値
	            PdfPCell hcell15 = new PdfPCell(new Phrase( hikakuDateName5 + hikakuDate5 + "\n" + "最大値", font_g13));
	            hcell15.setHorizontalAlignment(Element.ALIGN_CENTER);
	            htable1.addCell(hcell15);
	            PdfPCell hcell16 = new PdfPCell(new Phrase(exObject1.format( this.max5 ) + maxTani , font_m13));
	            hcell16.setHorizontalAlignment(Element.ALIGN_RIGHT);
	            htable1.addCell( hcell16);
	        }
        }

		//表の幅
        htable1.setTotalWidth(500f);
        //rowStart - 書き始める0から始まる行目
        //rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
        //xPos - 書かれるテーブルの左上の x 座標
        //yPos - 書かれるテーブルの左上の y 座標
        htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());

        doc.resetPageCount();
        //改ページ
        doc.newPage();
		//表の出力
        PdfPTable table = new PdfPTable(columnCnt);
//        int table_width[] = {20,20,20,};
        table.setWidths(table_width);
        Color titleColor = new Color(255,204,153);
        table.setHeaderRows(2);
        if( goodsFlg ){
        	//商品別
            PdfPCell cell1 = new PdfPCell(new Phrase( hikakuDateName, font_gm));
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setBackgroundColor(titleColor);
            table.addCell(cell1);
            if( columnCnt >= 2 ){
	            PdfPCell cell2 = new PdfPCell(new Phrase( hikakuDateName1 + hikakuDate1 , font_gm));
	            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell2.setBackgroundColor(titleColor);
	            cell2.setColspan(2);
	            table.addCell(cell2);
            }
            if( columnCnt >= 4 ){
	            PdfPCell cell3 = new PdfPCell(new Phrase( hikakuDateName2 +  hikakuDate2 , font_gm));
	            cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell3.setBackgroundColor(titleColor);
	            cell3.setColspan(3);
	            table.addCell(cell3);
            }
            if(douzikiFlag){
                if( columnCnt >= 7  ){
    	            PdfPCell cell4 = new PdfPCell(new Phrase( hikakuDateName4 + hikakuDate4 , font_gm));
    	            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
    	            cell4.setBackgroundColor(titleColor);
    	            cell4.setColspan(3);
    	            table.addCell(cell4);
                }
                if( columnCnt >= 10 ){
    		        PdfPCell cell5 = new PdfPCell(new Phrase( hikakuDateName3 +  hikakuDate3 , font_gm));
    		        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
    		        cell5.setBackgroundColor(titleColor);
    	            cell5.setColspan(3);
    		        table.addCell(cell5);
                }
                if( columnCnt >= 13 ){
    		        PdfPCell cell6 = new PdfPCell(new Phrase( hikakuDateName5 +  hikakuDate5 , font_gm));
    		        cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
    		        cell6.setBackgroundColor(titleColor);
    	            cell6.setColspan(3);
    		        table.addCell(cell6);
                }
            }else{
                if( columnCnt >= 7  ){
    	            PdfPCell cell4 = new PdfPCell(new Phrase( hikakuDateName3 + hikakuDate3 , font_gm));
    	            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
    	            cell4.setBackgroundColor(titleColor);
    	            cell4.setColspan(3);
    	            table.addCell(cell4);
                }
                if( columnCnt >= 10 ){
    		        PdfPCell cell5 = new PdfPCell(new Phrase( hikakuDateName5 +  hikakuDate5 , font_gm));
    		        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
    		        cell5.setBackgroundColor(titleColor);
    	            cell5.setColspan(3);
    		        table.addCell(cell5);
                }
            }
        	//一覧ヘッダ２行目
            PdfPCell cell11 = new PdfPCell(new Phrase( kbnTitle, font_gm));
            cell11.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell11.setBackgroundColor(titleColor);
            table.addCell(cell11);
            if( columnCnt >= 2 ){
                PdfPCell cell12 = new PdfPCell(new Phrase( "販売数", font_gm));
                cell12.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell12.setBackgroundColor(titleColor);
                table.addCell(cell12);
                PdfPCell cell13 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell13.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell13.setBackgroundColor(titleColor);
                table.addCell(cell13);
            }
            if( columnCnt >= 4 ){
                PdfPCell cell14 = new PdfPCell(new Phrase( "販売数", font_gm));
                cell14.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell14.setBackgroundColor(titleColor);
                table.addCell(cell14);
                PdfPCell cell15 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell15.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell15.setBackgroundColor(titleColor);
                table.addCell(cell15);
                PdfPCell cell16 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell16.setBackgroundColor(titleColor);
                table.addCell(cell16);
            }
            if( columnCnt >= 7  ){
                PdfPCell cell17 = new PdfPCell(new Phrase( "販売数", font_gm));
                cell17.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell17.setBackgroundColor(titleColor);
                table.addCell(cell17);
                PdfPCell cell18 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell18.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell18.setBackgroundColor(titleColor);
                table.addCell(cell18);
                PdfPCell cell19 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell19.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell19.setBackgroundColor(titleColor);
                table.addCell(cell19);
            }
            if( columnCnt >= 10 ){
                PdfPCell cell20 = new PdfPCell(new Phrase( "販売数", font_gm));
                cell20.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell20.setBackgroundColor(titleColor);
                table.addCell(cell20);
                PdfPCell cell21 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell21.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell21.setBackgroundColor(titleColor);
                table.addCell(cell21);
                PdfPCell cell22 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell22.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell22.setBackgroundColor(titleColor);
                table.addCell(cell22);
            }
            if( columnCnt >= 13 ){
                PdfPCell cell23 = new PdfPCell(new Phrase( "販売数", font_gm));
                cell23.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell23.setBackgroundColor(titleColor);
                table.addCell(cell23);
                PdfPCell cell24 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell24.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell24.setBackgroundColor(titleColor);
                table.addCell(cell24);
                PdfPCell cell25 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell25.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell25.setBackgroundColor(titleColor);
                table.addCell(cell25);
            }
        }else{
        	//商品以外
            PdfPCell cell1 = new PdfPCell(new Phrase( hikakuDateName, font_gm));
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell1.setBackgroundColor(titleColor);
            table.addCell(cell1);
            if( columnCnt >= 2 ){
	            PdfPCell cell2 = new PdfPCell(new Phrase(  hikakuDateName1 +hikakuDate1 , font_gm));
	            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell2.setBackgroundColor(titleColor);
	            cell2.setColspan(posKbn?4:3);
	            table.addCell(cell2);
            }
            if( columnCnt >= 5 ){
	            PdfPCell cell3 = new PdfPCell(new Phrase(  hikakuDateName2 +hikakuDate2 , font_gm));
	            cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell3.setBackgroundColor(titleColor);
	            cell3.setColspan(posKbn?5:4);
	            table.addCell(cell3);
            }
            if(douzikiFlag){
	            if( columnCnt >= 9  ){
		            PdfPCell cell4 = new PdfPCell(new Phrase(  hikakuDateName4 +hikakuDate4 , font_gm));
		            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
		            cell4.setBackgroundColor(titleColor);
		            cell4.setColspan(posKbn?5:4);
		            table.addCell(cell4);
	            }
	            if( columnCnt >= 13 ){
			        PdfPCell cell5 = new PdfPCell(new Phrase(  hikakuDateName3 +hikakuDate3 , font_gm));
			        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			        cell5.setBackgroundColor(titleColor);
		            cell5.setColspan(posKbn?5:4);
			        table.addCell(cell5);
	            }
	            if( columnCnt >= 17 ){
			        PdfPCell cell6 = new PdfPCell(new Phrase(  hikakuDateName5 +hikakuDate5 , font_gm));
			        cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
			        cell6.setBackgroundColor(titleColor);
		            cell6.setColspan(posKbn?5:4);
			        table.addCell(cell6);
	            }
            }else{
	            if( columnCnt >= 9  ){
		            PdfPCell cell4 = new PdfPCell(new Phrase(  hikakuDateName3 +hikakuDate3 , font_gm));
		            cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
		            cell4.setBackgroundColor(titleColor);
		            cell4.setColspan(posKbn?5:4);
		            table.addCell(cell4);
	            }
	            if( columnCnt >= 13 ){
			        PdfPCell cell5 = new PdfPCell(new Phrase(  hikakuDateName5 +hikakuDate5 , font_gm));
			        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
			        cell5.setBackgroundColor(titleColor);
		            cell5.setColspan(posKbn?5:4);
			        table.addCell(cell5);
	            }
            }
        	//一覧ヘッダ２行目
            PdfPCell cell11 = new PdfPCell(new Phrase( kbnTitle, font_gm));
            cell11.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell11.setBackgroundColor(titleColor);
            table.addCell(cell11);
            if( columnCnt >= 2 ){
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
                PdfPCell cell24 = new PdfPCell(new Phrase( "客単価", font_gm));
                cell24.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell24.setBackgroundColor(titleColor);
                table.addCell(cell24);
                PdfPCell cell14 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell14.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell14.setBackgroundColor(titleColor);
                table.addCell(cell14);
            }
            if( columnCnt >= 5 ){
            	if (posKbn) {
	                PdfPCell cell15 = new PdfPCell(new Phrase( "組数", font_gm));
	                cell15.setHorizontalAlignment(Element.ALIGN_CENTER);
	                cell15.setBackgroundColor(titleColor);
	                table.addCell(cell15);
            	}
                PdfPCell cell16 = new PdfPCell(new Phrase( "客数", font_gm));
                cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell16.setBackgroundColor(titleColor);
                table.addCell(cell16);
                PdfPCell cell26 = new PdfPCell(new Phrase( "客単価", font_gm));
                cell26.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell26.setBackgroundColor(titleColor);
                table.addCell(cell26);
                PdfPCell cell17 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell17.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell17.setBackgroundColor(titleColor);
                table.addCell(cell17);
                PdfPCell cell18 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell18.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell18.setBackgroundColor(titleColor);
                table.addCell(cell18);
            }
            if( columnCnt >= 9  ){
            	if (posKbn) {
	                PdfPCell cell16 = new PdfPCell(new Phrase( "組数", font_gm));
	                cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
	                cell16.setBackgroundColor(titleColor);
	                table.addCell(cell16);
            	}
                PdfPCell cell17 = new PdfPCell(new Phrase( "客数", font_gm));
                cell17.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell17.setBackgroundColor(titleColor);
                table.addCell(cell17);
                PdfPCell cell27 = new PdfPCell(new Phrase( "客単価", font_gm));
                cell27.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell27.setBackgroundColor(titleColor);
                table.addCell(cell27);
                PdfPCell cell18 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell18.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell18.setBackgroundColor(titleColor);
                table.addCell(cell18);
                PdfPCell cell19 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell19.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell19.setBackgroundColor(titleColor);
                table.addCell(cell19);
            }
            if( columnCnt >= 13 ){
            	if (posKbn) {
	                PdfPCell cell20 = new PdfPCell(new Phrase( "組数", font_gm));
	                cell20.setHorizontalAlignment(Element.ALIGN_CENTER);
	                cell20.setBackgroundColor(titleColor);
	                table.addCell(cell20);
            	}
                PdfPCell cell21 = new PdfPCell(new Phrase( "客数", font_gm));
                cell21.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell21.setBackgroundColor(titleColor);
                table.addCell(cell21);
                PdfPCell cell28 = new PdfPCell(new Phrase( "客単価", font_gm));
                cell28.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell28.setBackgroundColor(titleColor);
                table.addCell(cell28);
                PdfPCell cell22 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell22.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell22.setBackgroundColor(titleColor);
                table.addCell(cell22);
                PdfPCell cell23 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell23.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell23.setBackgroundColor(titleColor);
                table.addCell(cell23);
            }
            if( columnCnt >= 17 ){
            	if (posKbn) {
	                PdfPCell cell29 = new PdfPCell(new Phrase( "組数", font_gm));
	                cell29.setHorizontalAlignment(Element.ALIGN_CENTER);
	                cell29.setBackgroundColor(titleColor);
	                table.addCell(cell29);
            	}
                PdfPCell cell30 = new PdfPCell(new Phrase( "客数", font_gm));
                cell30.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell30.setBackgroundColor(titleColor);
                table.addCell(cell30);
                PdfPCell cell31 = new PdfPCell(new Phrase( "客単価", font_gm));
                cell31.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell31.setBackgroundColor(titleColor);
                table.addCell(cell31);
                PdfPCell cell32 = new PdfPCell(new Phrase( "売上高", font_gm));
                cell32.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell32.setBackgroundColor(titleColor);
                table.addCell(cell32);
                PdfPCell cell33 = new PdfPCell(new Phrase( hikakuName, font_gm));
                cell33.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell33.setBackgroundColor(titleColor);
                table.addCell(cell33);
            }
        }

		//表の幅
        table.setTotalWidth(500f);

		int tableRow = 0;
		//テーブル内データ作成
		for( HikakuDto dto : (List<HikakuDto>) hikakuItems ){
			tableRow++;
			//比較区分名
			if(douzikiFlag && !goodsFlg){
			//途中で折り返してしまうので、後ろから二文字で改行処理
				StringBuilder tmpKbnName = new StringBuilder(dto.getKbnName());
				int NameCount = tmpKbnName.length();
				tmpKbnName.insert(NameCount -2 ,"\n");
				String KbnName2 = tmpKbnName.toString();
				PdfPCell cell_sum1 =  new PdfPCell(new Phrase( KbnName2 , font_gm));
				cell_sum1.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell_sum1);
			}else{
				//改行なし
				PdfPCell cell_sum1 =  new PdfPCell(new Phrase( dto.getKbnName() , font_gm));
				cell_sum1.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell_sum1);
			}
            if( goodsFlg ){
            	//販売数
                PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt1()) + "個", font_gm));
                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum2);
            	//売上高
                PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal1()) + "円", font_gm));
                cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum3);
                //比較2
                if( columnCnt >= 4 ){
	            	//販売数
	                PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt2()) + "個", font_gm));
	                cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                table.addCell(cell_sum4);
	            	//売上高
	                PdfPCell cell_sum5 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal2()) + "円", font_gm));
	                cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                table.addCell(cell_sum5);
	                //比較割合
	                PdfPCell cell_sum6 = null;
	                if( null != dto.getSalPercent2() ){
		            	//比較割合
		                cell_sum6 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent2()) + "％", font_gm));
		                cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                }else{
		            	//比較割合
		                cell_sum6 = new PdfPCell(new Phrase( "－" , font_gm));
		                cell_sum6.setHorizontalAlignment(Element.ALIGN_CENTER);
	                }
	                table.addCell(cell_sum6);
                }
                if(douzikiFlag){
                    //比較4
                    if( columnCnt >= 7 ){
    	            	//販売数
    	                PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt4()) + "個", font_gm));
    	                cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum7);
    	            	//売上高
    	                PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal4()) + "円", font_gm));
    	                cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum8);
    	                //比較割合
    	                PdfPCell cell_sum9 = null;
    	                if( null != dto.getSalPercent4() ){
    		            	//比較割合
    		                cell_sum9 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent4()) + "％" , font_gm));
    		                cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    		                cell_sum9 = new PdfPCell(new Phrase( "－" , font_gm));
    		                cell_sum9.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell(cell_sum9);
                    }
                    //比較3
                    if( columnCnt >= 10 ){
    	            	//販売数
    	                PdfPCell cell_sum10 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt3()) + "個", font_gm));
    	                cell_sum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum10);
    	            	//売上高
    	                PdfPCell cell_sum11 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal3()) + "円", font_gm));
    	                cell_sum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum11);
    	                //比較割合
    	                PdfPCell cell_sum12 = null;
    	                if( null != dto.getSalPercent3() ){
    		            	//比較割合
    		                cell_sum12 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent3()) + "％" , font_gm));
    		                cell_sum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    		                cell_sum12 = new PdfPCell(new Phrase( "－" , font_gm));
    		                cell_sum12.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell(cell_sum12);
                    }
                    //比較5
                    if( columnCnt >= 13 ){
    	            	//販売数
    	                PdfPCell cell_sum13 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt5()) + "個", font_gm));
    	                cell_sum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum13);
    	            	//売上高
    	                PdfPCell cell_sum14 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal5()) + "円", font_gm));
    	                cell_sum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum14);
    	                //比較割合
    	                PdfPCell cell_sum15 = null;
    	                if( null != dto.getSalPercent5() ){
    		            	//比較割合
    		                cell_sum15 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent5()) + "％" , font_gm));
    		                cell_sum15.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    		                cell_sum15 = new PdfPCell(new Phrase( "－" , font_gm));
    		                cell_sum15.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell(cell_sum15);
                    }
                }else{
                    //比較3
                    if( columnCnt >= 7 ){
    	            	//販売数
    	                PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt3()) + "個", font_gm));
    	                cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum7);
    	            	//売上高
    	                PdfPCell cell_sum8 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal3()) + "円", font_gm));
    	                cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum8);
    	                //比較割合
    	                PdfPCell cell_sum9 = null;
    	                if( null != dto.getSalPercent3() ){
    		            	//比較割合
    		                cell_sum9 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent3()) + "％" , font_gm));
    		                cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    		                cell_sum9 = new PdfPCell(new Phrase( "－" , font_gm));
    		                cell_sum9.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell(cell_sum9);
                    }
                    //比較5
                    if( columnCnt >= 10 ){
    	            	//販売数
    	                PdfPCell cell_sum10 = new PdfPCell(new Phrase(exObject1.format(dto.getSalCnt5()) + "個", font_gm));
    	                cell_sum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum10);
    	            	//売上高
    	                PdfPCell cell_sum11 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal5()) + "円", font_gm));
    	                cell_sum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                table.addCell(cell_sum11);
    	                //比較割合
    	                PdfPCell cell_sum12 = null;
    	                if( null != dto.getSalPercent5() ){
    		            	//比較割合
    		                cell_sum12 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent5()) + "％" , font_gm));
    		                cell_sum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    		                cell_sum12 = new PdfPCell(new Phrase( "－" , font_gm));
    		                cell_sum12.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell(cell_sum12);
                    }
                }
            }else{
            	if (posKbn) {
	            	//組数
	                PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount1()) + "組", font_gm));
	                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                table.addCell(cell_sum2);
            	}
            	//客数
                PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount1()) + "人", font_gm));
                cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum3);
            	//客単価
                PdfPCell cell_sum17 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt1()), fraction, space, comma) + "円", font_gm));
                cell_sum17.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum17);
            	//売上高
                PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal1()) + "円", font_gm));
                cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum4);
                //比較2
                if( columnCnt >= (posKbn?6:5) ){
                	if (posKbn) {
	                	//組数
	                    PdfPCell cell_sum5 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount2()) + "組", font_gm));
	                    cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    table.addCell(cell_sum5);
                	}
                	//客数
                    PdfPCell cell_sum6 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount2()) + "人", font_gm));
                    cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum6);
                	//客単価
                    PdfPCell cell_sum18 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt2()), fraction, space, comma) + "円", font_gm));
                    cell_sum18.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum18);
                	//売上高
                    PdfPCell cell_sum7 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal2()) + "円", font_gm));
                    cell_sum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum7);
	                //比較割合
	                PdfPCell cell_sum8 = null;
	                if( null != dto.getSalPercent2() ){
		            	//比較割合
	                	cell_sum8 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent2()) + "％" , font_gm));
	                	cell_sum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                }else{
		            	//比較割合
	                	cell_sum8 = new PdfPCell(new Phrase( "－" , font_gm));
	                	cell_sum8.setHorizontalAlignment(Element.ALIGN_CENTER);
	                }
	                table.addCell(cell_sum8);
                }
                if(douzikiFlag){
                    //比較4
                    if( columnCnt >= (posKbn?11:9) ){
                    	if (posKbn) {
    	                	//組数
    	                    PdfPCell cell_sum9 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount4()) + "組", font_gm));
    	                    cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                    table.addCell(cell_sum9);
                    	}
                    	//客数
                        PdfPCell cell_sum10 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount4()) + "人", font_gm));
                        cell_sum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum10);
                    	//客単価
                        PdfPCell cell_sum19 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt4()), fraction, space, comma) + "円", font_gm));
                        cell_sum19.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum19);
                    	//売上高
                        PdfPCell cell_sum11 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal4()) + "円", font_gm));
                        cell_sum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum11);
    	                //比較割合
    	                PdfPCell cell_sum12 = null;
    	                if( null != dto.getSalPercent4() ){
    		            	//比較割合
    	                	cell_sum12 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent4()) + "％" , font_gm));
    	                	cell_sum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    	                	cell_sum12 = new PdfPCell(new Phrase( "－" , font_gm));
    	                	cell_sum12.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell( cell_sum12 );
                    }
                    //比較3
                    if( columnCnt >= (posKbn?16:13) ){
                    	if (posKbn) {
    	                	//組数
    	                    PdfPCell cell_sum13 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount3()) + "組", font_gm));
    	                    cell_sum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                    table.addCell(cell_sum13);
                    	}
                    	//客数
                        PdfPCell cell_sum14 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount3()) + "人", font_gm));
                        cell_sum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum14);
                    	//客単価
                        PdfPCell cell_sum19 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt3()), fraction, space, comma) + "円", font_gm));
                        cell_sum19.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum19);
                    	//売上高
                        PdfPCell cell_sum15 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal3()) + "円", font_gm));
                        cell_sum15.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum15);
    	                //比較割合
    	                PdfPCell cell_sum16 = null;
    	                if( null != dto.getSalPercent3() ){
    		            	//比較割合
    	                	cell_sum16 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent3()) + "％" , font_gm));
    	                	cell_sum16.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    	                	cell_sum16 = new PdfPCell(new Phrase( "－" , font_gm));
    	                	cell_sum16.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell( cell_sum16 );
                    }
                    //比較5
                    if( columnCnt >= (posKbn?21:17) ){
                    	if (posKbn) {
    	                	//組数
    	                    PdfPCell cell_sum20 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount5()) + "組", font_gm));
    	                    cell_sum20.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                    table.addCell(cell_sum20);
                    	}
                    	//客数
                        PdfPCell cell_sum21 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount5()) + "人", font_gm));
                        cell_sum21.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum21);
                    	//客単価
                        PdfPCell cell_sum22 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt5()), fraction, space, comma) + "円", font_gm));
                        cell_sum22.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum22);
                    	//売上高
                        PdfPCell cell_sum23 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal5()) + "円", font_gm));
                        cell_sum23.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum23);
    	                //比較割合
    	                PdfPCell cell_sum24 = null;
    	                if( null != dto.getSalPercent5() ){
    		            	//比較割合
    	                	cell_sum24 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent5()) + "％" , font_gm));
    	                	cell_sum24.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    	                	cell_sum24 = new PdfPCell(new Phrase( "－" , font_gm));
    	                	cell_sum24.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell( cell_sum24 );
                    }
                }else{
                    //比較3
                    if( columnCnt >= (posKbn?11:9) ){
                    	if (posKbn) {
    	                	//組数
    	                    PdfPCell cell_sum9 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount3()) + "組", font_gm));
    	                    cell_sum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                    table.addCell(cell_sum9);
                    	}
                    	//客数
                        PdfPCell cell_sum10 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount3()) + "人", font_gm));
                        cell_sum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum10);
                    	//客単価
                        PdfPCell cell_sum19 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt3()), fraction, space, comma) + "円", font_gm));
                        cell_sum19.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum19);
                    	//売上高
                        PdfPCell cell_sum11 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal3()) + "円", font_gm));
                        cell_sum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum11);
    	                //比較割合
    	                PdfPCell cell_sum12 = null;
    	                if( null != dto.getSalPercent3() ){
    		            	//比較割合
    	                	cell_sum12 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent3()) + "％" , font_gm));
    	                	cell_sum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    	                	cell_sum12 = new PdfPCell(new Phrase( "－" , font_gm));
    	                	cell_sum12.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell( cell_sum12 );
                    }
                    //比較5
                    if( columnCnt >= (posKbn?16:13) ){
                    	if (posKbn) {
    	                	//組数
    	                    PdfPCell cell_sum13 = new PdfPCell(new Phrase(exObject1.format(dto.getGroupCount5()) + "組", font_gm));
    	                    cell_sum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                    table.addCell(cell_sum13);
                    	}
                    	//客数
                        PdfPCell cell_sum14 = new PdfPCell(new Phrase(exObject1.format(dto.getHeadCount5()) + "人", font_gm));
                        cell_sum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum14);
                    	//客単価
                        PdfPCell cell_sum19 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getSalTotalPerHeadCnt5()), fraction, space, comma) + "円", font_gm));
                        cell_sum19.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum19);
                    	//売上高
                        PdfPCell cell_sum15 = new PdfPCell(new Phrase(exObject1.format(dto.getSalTotal5()) + "円", font_gm));
                        cell_sum15.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum15);
    	                //比較割合
    	                PdfPCell cell_sum16 = null;
    	                if( null != dto.getSalPercent5() ){
    		            	//比較割合
    	                	cell_sum16 = new PdfPCell(new Phrase(exObject1.format(dto.getSalPercent5()) + "％" , font_gm));
    	                	cell_sum16.setHorizontalAlignment(Element.ALIGN_RIGHT);
    	                }else{
    		            	//比較割合
    	                	cell_sum16 = new PdfPCell(new Phrase( "－" , font_gm));
    	                	cell_sum16.setHorizontalAlignment(Element.ALIGN_CENTER);
    	                }
    	                table.addCell( cell_sum16 );
                    }
                }
            }

            //改ページ処理
        	if (tableRow >= 50) {
        		//表の表示
                table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
                //改ページ
                doc.newPage();
                //テーブルのクリア
                table.deleteBodyRows();

                tableRow = 0;
        	}
        }

   		//表の表示
		if(tableRow != 0){
			table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
		}
        if(!daysOfMonthDispOn) {
    		doc.close();
    		return dir;

        }
        // TODO 対象月初～末日までの表を作成する。場合によってはメソッド化する方が良いとおもう。
		PdfPTable[] tableDaysOfMonths = new PdfPTable[] {
				new PdfPTable(9), 	// 1日-4日
				new PdfPTable(9), 	// 5日-8日
				new PdfPTable(9), 	// 9日-12日
				new PdfPTable(9), 	// 13日-16日
				new PdfPTable(9), 	// 27日-20日
				new PdfPTable(9), 	// 21日-24日
				new PdfPTable(9), 	// 25日-28日
				new PdfPTable(9)	// 29日-31日
		};
		// テーブルの初期設定
		for(int tableNo = 0; tableNo < tableDaysOfMonths.length; tableNo++) {
			tableDaysOfMonths[tableNo].setWidths(new int[]{15,10,10,10,10,10,10,10,10});
			tableDaysOfMonths[tableNo].setTotalWidth(500f);
			tableDaysOfMonths[tableNo].setHeaderRows(2);
			tableDaysOfMonths[tableNo].setWidthPercentage(100f);
		}
		DaysOfMonth daysOfMonthObj = new DaysOfMonth();
		daysOfMonthObj.setDaysOfMonth(hikakuDate1.replace("/", ""));
		DaysOfMonthTitle[] daysOfMonthTitle = daysOfMonthObj.getDaysOfMonthTitle();

		boolean headerCreateOn = true;
		for (HikakuDto dto : (List<HikakuDto>) hikakuItems) {
			List<DayCntTotal> dayOfMonthList = dto.getListFromDaysOfMonth();
			if(headerCreateOn) {
				/*
				 * １行目のヘッダー
				 * セルの設定もあらかじめ設定し、２列１カラムで結合したセルを取得
				 */
				List<PdfPCell[]> headerTitleOfRow1 = createHeaderTitleOfRow1(hikakuDate1, titleColor, daysOfMonthTitle.length);
				for(int tableNo = 0; tableNo < tableDaysOfMonths.length; tableNo++) {
					PdfPCell cell1 = new PdfPCell(new Phrase(hikakuDateName, font_gm));
					cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell1.setBackgroundColor(titleColor);
					tableDaysOfMonths[tableNo].addCell(cell1);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow1.get(tableNo)[SHOW_COL_ORIGINAL_NO]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow1.get(tableNo)[SHOW_COL_ORIGINAL_NO + 1]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow1.get(tableNo)[SHOW_COL_ORIGINAL_NO + 2]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow1.get(tableNo)[SHOW_COL_ORIGINAL_NO + 3]);
				}
				/*
				 * ２行目のヘッダー
				 * セルの設定をあらかじめ設定したセルを取得
				 */
				List<PdfPCell[]> headerTitleOfRow2 = new ArrayList<PdfPCell[]>();
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE1, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE2, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE3, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE4, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE5, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE6, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE7, SHOW_COL_VALUE_OF_ROW1));
				headerTitleOfRow2.add(createHeaderTitleOfRow2(daysOfMonthTitle, titleColor, BIGIN_DAY_FROM_TABLE8, SHOW_COL_VALUE_OF_ROW1));

				for(int tableNo = 0; tableNo < tableDaysOfMonths.length; tableNo++) {
					PdfPCell cell1 = new PdfPCell(new Phrase(kbnTitle, font_gm));
					cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell1.setBackgroundColor(titleColor);
					tableDaysOfMonths[tableNo].addCell(cell1);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 1]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 2]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 3]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 4]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 5]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 6]);
					tableDaysOfMonths[tableNo].addCell(headerTitleOfRow2.get(tableNo)[SHOW_COL_ORIGINAL_NO + 7]);
				}
				headerCreateOn = false;
			}

			List<PdfPCell[]> bodyDataOfTables = new ArrayList<PdfPCell[]>();
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE1, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE2, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE3, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE4, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE5, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE6, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE7, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));
			bodyDataOfTables.add(createBodyData(dayOfMonthList, BIGIN_DAY_FROM_TABLE8, SHOW_COL_VALUE_OF_ROW1, daysOfMonthTitle.length));

			for(int tableNo = 0; tableNo < tableDaysOfMonths.length; tableNo++) {
				tableDaysOfMonths[tableNo].addCell(new Phrase(dto.getKbnName(), font_gm));
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 1]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 2]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 3]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 4]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 5]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 6]);
				tableDaysOfMonths[tableNo].addCell(bodyDataOfTables.get(tableNo)[SHOW_COL_ORIGINAL_NO + 7]);
			}
		}
		for(int i = 0; i < tableDaysOfMonths.length; i++) {

			if(i == tableDaysOfMonths.length -1) {
				/*
				 * うるう年じゃない場合は２９日～末日までのページ抑止制御
				 */
				if(daysOfMonthTitle.length == 28) break;
			}
			doc.newPage();
			doc.add(tableDaysOfMonths[i]);
		}

		doc.close();

		return dir;
	}

	/**
	 * 表内のデータ部を作成
	 * @param dayCntTotalList 対象データ
	 * @param beginDay 取得したい日付の開始日（0：origin）
	 * @param showColValue 表示カラム数（２列１カラムとして指定）
	 * @param endDay 末日
	 * @return １ページ表示数分のデータ（２列１カラムとして指定）
	 */
	private PdfPCell[] createBodyData(List<DayCntTotal> dayCntTotalList, int beginDay,
			int showColValue, int endDay) {

		PdfPCell[][] result = new PdfPCell[showColValue][2];
		NumberFormat exObject1 = NumberFormat.getNumberInstance();
		for (int dayTitleColNo = 0; dayTitleColNo < showColValue; dayTitleColNo++) {
			if (endDay > beginDay + dayTitleColNo) {
				result[dayTitleColNo][SHOW_COL_LEFT] = new PdfPCell(new Phrase(dayCntTotalList.get(
						beginDay + dayTitleColNo).getCnt()
						+ "個", font_gm));

				String tmp = dayCntTotalList.get(beginDay + dayTitleColNo).getTotal();
				result[dayTitleColNo][SHOW_COL_RIGT] = new PdfPCell(new Phrase(exObject1.format(tmp == null ? 0
						: Long.valueOf(tmp)) + "円", font_gm));
				result[dayTitleColNo][SHOW_COL_LEFT].setHorizontalAlignment(Rectangle.ALIGN_RIGHT);
				result[dayTitleColNo][SHOW_COL_RIGT].setHorizontalAlignment(Rectangle.ALIGN_RIGHT);
			} else {
				result[dayTitleColNo][SHOW_COL_LEFT] = new PdfPCell(new Phrase("－", font_gm));
				result[dayTitleColNo][1] = new PdfPCell(new Phrase("－", font_gm));
				result[dayTitleColNo][SHOW_COL_LEFT].setHorizontalAlignment(Rectangle.ALIGN_CENTER);
				result[dayTitleColNo][1].setHorizontalAlignment(Rectangle.ALIGN_CENTER);
			}
		}

		return new PdfPCell[] { result[0][SHOW_COL_LEFT], result[0][SHOW_COL_RIGT],
				result[1][SHOW_COL_LEFT], result[1][SHOW_COL_RIGT], result[2][SHOW_COL_LEFT],
				result[2][SHOW_COL_RIGT], result[3][SHOW_COL_LEFT], result[3][SHOW_COL_RIGT] };
	}

	private PdfPCell[] createHeaderTitleOfRow2(DaysOfMonthTitle[] daysOfMonthTitle,
			Color titleColor, int beginDay, int showColValue) {

		PdfPCell[][] result = new PdfPCell[showColValue][2];

		for (int dayTitleColNo = 0; dayTitleColNo < showColValue; dayTitleColNo++) {
			if (daysOfMonthTitle.length > beginDay + dayTitleColNo) {
				result[dayTitleColNo][SHOW_COL_LEFT] = new PdfPCell(new Phrase(
						daysOfMonthTitle[beginDay + dayTitleColNo].cntTitle, font_gm));
				result[dayTitleColNo][SHOW_COL_RIGT] = new PdfPCell(new Phrase(
						daysOfMonthTitle[beginDay + dayTitleColNo].totalTitle, font_gm));
			} else {
				result[dayTitleColNo][SHOW_COL_LEFT] = new PdfPCell(new Phrase("－", font_gm));
				result[dayTitleColNo][SHOW_COL_RIGT] = new PdfPCell(new Phrase("－", font_gm));
			}
			result[dayTitleColNo][SHOW_COL_LEFT].setHorizontalAlignment(Rectangle.ALIGN_CENTER);
			result[dayTitleColNo][SHOW_COL_RIGT].setHorizontalAlignment(Rectangle.ALIGN_CENTER);
			result[dayTitleColNo][SHOW_COL_LEFT].setBackgroundColor(titleColor);
			result[dayTitleColNo][SHOW_COL_RIGT].setBackgroundColor(titleColor);
		}

		return new PdfPCell[] { result[0][SHOW_COL_LEFT], result[0][SHOW_COL_RIGT],
				result[1][SHOW_COL_LEFT], result[1][SHOW_COL_RIGT], result[2][SHOW_COL_LEFT],
				result[2][SHOW_COL_RIGT], result[3][SHOW_COL_LEFT], result[3][SHOW_COL_RIGT] };
	}

	private List<PdfPCell[]> createHeaderTitleOfRow1(String hikakuDate1, Color titleColor, int endDay) {

		List<PdfPCell[]> result = new ArrayList<PdfPCell[]>();

		int day = 0;
		for(int i = 0; i < 8; i++) {
			PdfPCell[] work = new PdfPCell[4];
			for(int j = 0; j < 4; j++) {

				day++;

				work[j] = new PdfPCell(new Phrase( hikakuDate1+"/"+String.format("%1$02d", day), font_gm));
				if(endDay < day) {
					work[j] = new PdfPCell(new Phrase("－", font_gm));
				}
				work[j].setHorizontalAlignment(Rectangle.ALIGN_CENTER);
				work[j].setBackgroundColor(titleColor);
				work[j].setColspan(2);
			}
			result.add(work);
		}
		return result;
	}


}
