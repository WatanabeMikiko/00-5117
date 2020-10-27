/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.NumberFormat;
import java.text.ParseException;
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
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－月別
 * @author matuda
 *
 */
public class Hmma02105Logic extends Hmma021Logic {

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

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 集計項目取得
	 */
	public SalesExpDto getSumDto( Integer companyCd,Integer officeCd, String schMonthly, boolean isZeinuki ){

		//営業時間登録されているかチェック営業時間未登録の場合null
		if(this.validateTermAnalyze(companyCd,officeCd))return new SalesExpDto();
		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);		//会社コード
		skey.setSchOpenMonth(schMonthly);		//検索営業月
		skey.setFormat(HmConst.FORMAT_YYYYMM);	//検索期間フォーマット
		skey.setSchOfficeCd(officeCd);			//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);			//税抜フラグ

		return this.salesExpDao.selSumBySchKey(skey);
	}

	/**
	 * 集計項目取得（同時期）
	 * @throws ParseException
	 */
	public SalesExpDto getSumDtoDouziki( Integer companyCd,Integer officeCd, String schMonthly, boolean isZeinuki ) throws ParseException{

		Date startOpenDate = GrDate.strToDate3(schMonthly + "/01", HmConst.FORMAT_YYYYMMDD);
		Date endOpenDate = this.getMonthlyDouzikiEndDate(schMonthly);

		//営業時間登録されているかチェック営業時間未登録の場合null
		if(this.validateTermAnalyze(companyCd,officeCd))return new SalesExpDto();
		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);		//会社コード
//		skey.setSchOpenMonth(schMonthly);		//検索営業月
//		skey.setFormat(HmConst.FORMAT_YYYYMM);	//検索期間フォーマット
		skey.setStartOpenDate(startOpenDate);
		skey.setEndOpenDate(endOpenDate);
		skey.setSchOfficeCd(officeCd);			//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);			//税抜フラグ

		return this.salesExpDao.selSumBySchKey(skey);
	}

	/**
	 * 集計項目取得(出力期間)
	 */
	public SalesExpDto getSumDtoRange( Integer companyCd,Integer officeCd, Date outputStartDate, Date outputEndDate, boolean isZeinuki ){

		//営業時間登録されているかチェック営業時間未登録の場合null
		if(this.validateTermAnalyze(companyCd,officeCd))return new SalesExpDto();
		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);		//会社コード
		skey.setStartOpenDate(outputStartDate);
		skey.setEndOpenDate(outputEndDate);
		skey.setSchOfficeCd(officeCd);			//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);			//税抜フラグ

		return this.salesExpDao.selSumBySchKey(skey);
	}


	/**
	 * PDFファイルの作成
	 * @param outputRangeSelected
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(String haUserName, String holidayColumnName, String selectTenpoGroupName, String tmpFolder, String title, List<SalesAddDto> saItems, Long totalSalGroupCount, Long totalSalHeadCount, Long totalSalFirstHeadCount, Long totalSalRepeaterHeadCount, BigDecimal totalSalTotalPerHeadCnt, Long totalSalTotal, boolean posKbn) throws Exception{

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
        //ゴシック8pt
        font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
        //明朝8pt
        font_mm = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //ゴシック15pt
        font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
        //明朝15pt
        font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),15);
        //明朝8pt赤
        font_gm_red = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //赤をセット
        font_gm_red.setColor(Color.RED);
        //明朝8pt青
        font_gm_blue = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //青をセット
        font_gm_blue.setColor(Color.BLUE);
        //明朝8ptグレイ
        font_gm_gray = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //グレイをセット
        font_gm_gray.setColor(Color.GRAY);
        //数値表記
        NumberFormat exObject1 = NumberFormat.getNumberInstance();
        //パーセント表記
//      NumberFormat exObject2 = NumberFormat.getPercentInstance();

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
        int htable1_width[] = {30,70};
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
        hcell2.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( haUserName ), font_m15));
        hcell4.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell4);
		//参照店(選択店舗グループ名)
        PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
        hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell5);
        PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( selectTenpoGroupName ), font_m15));
        hcell6.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell6);
		//最大値
        PdfPCell mcell1 = new PdfPCell(new Phrase( "期間最大値", font_g15));
        mcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(mcell1);
        PdfPCell mcell2 = new PdfPCell(new Phrase(exObject1.format( this.max1 ) + "円", font_m15));
        mcell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
        htable1.addCell( mcell2);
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
        PdfPTable table = new PdfPTable(posKbn?7:6);
        int table_width7[] = {14,14,14,14,14,14,16};
        int table_width6[] = {16,16,16,16,16,20};
        table.setWidths(posKbn?table_width7:table_width6);
        Color titleColor = new Color(255,204,153);
        table.setHeaderRows(1);
        PdfPCell dCell = new PdfPCell(new Phrase( "日", font_gm));
        dCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        dCell.setBackgroundColor(titleColor);
        table.addCell(dCell);
        if(posKbn){
            PdfPCell gCell = new PdfPCell(new Phrase("組数", font_gm));
            gCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            gCell.setBackgroundColor(titleColor);
            table.addCell(gCell);
        }
        PdfPCell hCell = new PdfPCell(new Phrase("客数", font_gm));
        hCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        hCell.setBackgroundColor(titleColor);
        table.addCell(hCell);
        PdfPCell fCell = new PdfPCell(new Phrase("新規", font_gm));
        fCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        fCell.setBackgroundColor(titleColor);
        table.addCell(fCell);
        PdfPCell rCell = new PdfPCell(new Phrase("リピート", font_gm));
        rCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        rCell.setBackgroundColor(titleColor);
        table.addCell(rCell);
        PdfPCell kCell = new PdfPCell(new Phrase("客単価", font_gm));
        kCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        kCell.setBackgroundColor(titleColor);
        table.addCell(kCell);
        PdfPCell tCell = new PdfPCell(new Phrase("売上高", font_gm));
        tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tCell.setBackgroundColor(titleColor);
        table.addCell(tCell);


		//表の幅
        table.setTotalWidth(500f);

		int tableRow = 0;
		//テーブル内データ作成
		for( SalesAddDto saDto : (List<SalesAddDto>) saItems ){
			tableRow++;
			//会計日
            PdfPCell cell1 = new PdfPCell(
            		new Phrase(GrDate.dateToStr(saDto.getOpenDate(), "yyyy/MM/dd") + "（"+ saDto.getWeekText() + "）",
            				saDto.isHolidayFlg()? font_gm_gray : saDto.getWeekCd().equals(HmConst.WEEK_SATURDAY)? font_gm_blue: saDto.getWeekCd().equals(HmConst.WEEK_SUNDAY)? font_gm_red : font_gm ));
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
//            cell1.setColor(new Color(255, 0, 0));
            table.addCell(cell1);
            if( saDto.isHolidayFlg() ){
            	//休業日設定
            	//組数
                PdfPCell cell_sum1 = new PdfPCell(new Phrase( holidayColumnName , font_gm));
                cell_sum1.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell_sum1.setColspan(posKbn?6:5);
                table.addCell(cell_sum1);
            }else{
            	//営業日設定
            	//組数
            	if(posKbn){
                    PdfPCell cell_sum1 = new PdfPCell(new Phrase(exObject1.format(saDto.getSumSalGroupCount()) + "組", font_gm));
                    cell_sum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum1);
            	}
    			//客数
                PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(saDto.getSumSalHeadCount()) + "人", font_gm));
                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum2);
    			//新規
                PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(saDto.getSumSalFirstHeadCount()) + "人" , font_gm));
                cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum3);
    			//リピート
                PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(saDto.getSumSalRepeaterHeadCount()) + "人" , font_gm));
                cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum4);
    			//客単価
                PdfPCell cell_sum5 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(saDto.getSumSalTotalPerHeadCnt()), fraction, space, comma) + "円" , font_gm));
                cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum5);
    			//売上高
                PdfPCell cell_sum6 = new PdfPCell(new Phrase(exObject1.format(saDto.getSumSalTotal()) + "円" , font_gm));
                cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum6);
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
		//合計
		//会計時間帯
        PdfPCell cell1 = new PdfPCell(new Phrase("合計", font_gm));
        cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell1.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell1);
        if(posKbn){
    		//組数
            PdfPCell cell_sum1 = new PdfPCell(new Phrase(exObject1.format(totalSalGroupCount) + "組" , font_gm));
            cell_sum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell_sum1.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(cell_sum1);
        }
		//客数
        PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(totalSalHeadCount) + "人" , font_gm));
        cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell_sum2.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell_sum2);
		//新規
        PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(totalSalFirstHeadCount) + "人" , font_gm));
        cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell_sum3.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell_sum3);
		//リピート
        PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(totalSalRepeaterHeadCount) + "人" , font_gm));
        cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell_sum4.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell_sum4);
		//客単価
        PdfPCell cell_sum5 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(totalSalTotalPerHeadCnt), fraction, space, comma) + "円" , font_gm));
        cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell_sum5.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell_sum5);
		//売上高
        PdfPCell cell_sum6 = new PdfPCell(new Phrase(exObject1.format(totalSalTotal) + "円" , font_gm));
        cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell_sum6.setBackgroundColor(Color.LIGHT_GRAY);
        table.addCell(cell_sum6);

   		//表の表示
        table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
        doc.close();

        return dir;
	}

}
