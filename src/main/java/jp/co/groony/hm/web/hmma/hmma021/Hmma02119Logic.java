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
import jp.co.groony.hm.dto.HanyouMastDto;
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
 * 商品別売上－曜日別
 * @author matuda
 *
 */
public class Hmma02119Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	/**
	 * 表示する小数点以下桁数
	 */	
	final private int fraction = 1;
	
	/**
	 * 割り切れた場合の小数点以下桁数まで埋めるスペース文字
	 */	
	final private String space = "";
	
	/**
	 * カンマ付き表示可否
	 */	
	final private boolean comma = true;
	
	
	
	public List<HanyouMastDto> getCutItemNameLis( String hanyouCd, Integer cutItemNameSize ){
		
		return this.hanyouMastDao.selectCutItemNameByHanyouCd(hanyouCd, cutItemNameSize);
		
	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	
//	/**
//	 * 店舗のFastOpenTime取得
//	 * @param companyCd
//	 * @return
//	 */
//	public Time getFastOpenTime(Integer companyCd){
//				
//		return this.changeDateTimeDao.selFastOpenTimeByCompanyCd(companyCd);
//		
//	}
//	
//	/**
//	 * 一番早い営業開始時間から時間帯リスト２４時間分取得
//	 * 	曜日毎に営業開始日登録可能の為、営業開始時間の一番早いのを基準に設定
//	 * @return
//	 */
//	public List<AnalyzeDataDto> setAnalyzeTermWeekly( final Integer companyCd , final Integer fastWeekCd) {
//		//時間帯リスト生成
//		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();
//
//		//開始日セット
//		AnalyzeDataDto anaDto = new AnalyzeDataDto(null,null,null,false);
//		//初回曜日コードセット
//		anaDto.setWeekCd(fastWeekCd.toString());
//		//曜日テキストセット
//		anaDto.setWeekText( this.getWeekText(fastWeekCd));
//		//初回リストに追加
//		unitPriceList.add(anaDto);
//		for( Integer i = this.addWeekCd(fastWeekCd) ; !i.equals(fastWeekCd) ; i = this.addWeekCd(i) ){
//			anaDto = new AnalyzeDataDto(null,null,null,false);
//			//曜日コードセット
//			anaDto.setWeekCd( i.toString() );
//			//曜日テキストセット
//			anaDto.setWeekText( this.getWeekText(i));
//			//リストにセット
//			unitPriceList.add(anaDto);
//		}
//		return unitPriceList;
//	}
	
//	/**
//	 * 曜日コードから表示曜日取得
//	 * @param i
//	 * @return
//	 */
//	private String getWeekText(Integer i) {
//
//		switch (i) {
//		case 1:
//			return "日";
//		case 2:
//			return "月";
//		case 3:
//			return "火";
//		case 4:
//			return "水";
//		case 5:
//			return "木";
//		case 6:
//			return "金";
//		case 7:
//			return "土";
//		default:
//			return null;
//		}
//		
//		
//	}
	
	
	/**
	 * PDFファイルの作成(時間帯別)
	 * 
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(
			String haUserName,
			String selectTenpoGroupName,
			String tmpFolder,
			String title,
			List<AnalyzeDataDto> timelyItems,
			int mFontSize,
			int columnCnt, 
			int[] table_width, 
			boolean goodsFlg ) throws Exception{
		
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
//        NumberFormat exObject2 = NumberFormat.getPercentInstance();
        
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
        int htable1_width[] = {35,65};    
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
        PdfPCell hcell7 = new PdfPCell(new Phrase("参照店舗", font_g15));
        hcell7.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell7);
        PdfPCell hcell8 = new PdfPCell(new Phrase("　" + GrStr.trim( selectTenpoGroupName ), font_m15));
        htable1.addCell(hcell8);
        //最大値単位セット
        String maxTani = goodsFlg ? "個" : "円";
		//最大値
        PdfPCell hcell5 = new PdfPCell(new Phrase( "期間最大値", font_g15));
        hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell5);
        PdfPCell hcell6 = new PdfPCell(new Phrase( exObject1.format( this.max1 ) + maxTani , font_m15));
        hcell6.setHorizontalAlignment(Element.ALIGN_RIGHT);
        htable1.addCell( hcell6);
       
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
        table.setWidths(table_width);
        Color titleColor = new Color(255,204,153);
        //ヘッダー
        table.setHeaderRows(1);
    	//会計時間帯
        PdfPCell cell1 = new PdfPCell(new Phrase( "曜日", font_gm));
        cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell1.setBackgroundColor(titleColor);
        table.addCell(cell1);
        if( goodsFlg ){
            PdfPCell cell2 = new PdfPCell(new Phrase( "販売数平均（小計）" , font_gm));
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setBackgroundColor(titleColor);
            table.addCell(cell2);
        }else{
        	//商品以外
            PdfPCell cell2 = new PdfPCell(new Phrase( "組数平均（小計）" , font_gm));
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell2.setBackgroundColor(titleColor);
            table.addCell(cell2);
            PdfPCell cell3 = new PdfPCell(new Phrase( "客数平均（小計）" , font_gm));
            cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell3.setBackgroundColor(titleColor);
            table.addCell(cell3);
        }
        PdfPCell cell4 = new PdfPCell(new Phrase( "売上高平均（小計）" , font_gm));
        cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell4.setBackgroundColor(titleColor);
        table.addCell(cell4);
      
		//表の幅
        table.setTotalWidth(500f);
            
		int tableRow = 0;
		//テーブル内データ作成
		for( AnalyzeDataDto dto : (List<AnalyzeDataDto>) timelyItems ){
			tableRow++;
			//会計時間帯
            PdfPCell cell_sum1 =  new PdfPCell(new Phrase( dto.getWeekText() + "曜日" , font_gm));
            cell_sum1.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell_sum1);
            if( goodsFlg ){
            	//販売数平均（小計）
                PdfPCell cell_sum2 = new PdfPCell(new Phrase(GrStr.fractionSpace( String.valueOf(dto.getAveSadAmount()), fraction, space, comma) + "(" +  exObject1.format(dto.getSumSadAmount()) + ")個", font_gm));
                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum2);
            }else{
            	//組数平均（小計）
                PdfPCell cell_sum2 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getAveSalGroupCount()), fraction, space, comma) + "(" +  exObject1.format(dto.getSumSalGroupCount()) + ")組", font_gm));
                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum2);
            	//客数平均（小計）
                PdfPCell cell_sum3 =  new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getAveSalHeadCount()), fraction, space, comma) + "(" +  exObject1.format(dto.getSumSalHeadCount()) + ")人", font_gm));
                cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum3);
            }
        	//売上高
            PdfPCell cell_sum4 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(dto.getAveSalTotal()), fraction, space, comma) + "(" +  exObject1.format(dto.getSumSalTotal()) + ")円", font_gm));
            cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum4);
            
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
		//合計
    	if( goodsFlg ){
    		//１列目
            PdfPCell total1 = new PdfPCell(new Phrase("販売数平均（合計） ", font_gm));
            total1.setHorizontalAlignment(Element.ALIGN_CENTER);
            total1.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(total1);
    		//２列目
            PdfPCell total2 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(this.totalAveSadAmount), fraction, space, comma) + "(" +  exObject1.format(this.totalSadAmount) + ")個", font_gm));
            total2.setHorizontalAlignment(Element.ALIGN_RIGHT);
            total2.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(total2);
    	}else{
    		//１列目
            PdfPCell total1 = new PdfPCell(new Phrase("組数・人数平均（合計） ", font_gm));
            total1.setHorizontalAlignment(Element.ALIGN_CENTER);
            total1.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(total1);
    		//２列目
            PdfPCell total2 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(this.totalAveSalGroupCount), fraction, space, comma) + "(" +  exObject1.format(this.totalSalGroupCount) + ")組", font_gm));
            total2.setHorizontalAlignment(Element.ALIGN_RIGHT);
            total2.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(total2);
    		//３列目
            PdfPCell total3 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(this.totalAveSalHeadCount), fraction, space, comma) + "(" +  exObject1.format(this.totalSalHeadCount) + ")人", font_gm));
            total3.setHorizontalAlignment(Element.ALIGN_RIGHT);
            total3.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(total3);
    		
    	}
		//４列目　売上高
        PdfPCell total3 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(this.totalAveSalTotal), fraction, space, comma) + "(" +  exObject1.format(this.totalSalTotal) + ")円", font_gm));
        total3.setHorizontalAlignment(Element.ALIGN_RIGHT);
        total3.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(total3);
            
   		//表の表示
        table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
        doc.close(); 
		
        return dir;
	}


}
