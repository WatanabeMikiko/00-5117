/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesCombineBaseDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dao.SalesTrendTotalDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.SalesTrendTotalDto;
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
 * 購入動向分析 ロジック
 * @author shimajiri
 *
 */
public class Hmma02219Logic extends Hmma022Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 売上集計一覧
	 */
	public SalesAddDao salesAddDao;

	/**
	 * 売上動向集計済み
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;

    /**
	 * 売上動向集計データDAO（集計処理）
	 */
	public SalesTrendTotalDao salesTrendTotalDao;

    /**
	 * 合算前売上DAO
	 */
	public SalesCombineBaseDao salesCombineBaseDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 指定期間の一人当たり単価情報取得
	 */
	public List<SalesTrendTotalDto> getSalesAdd( final SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList) {

		return this.salesTrendTotalExpDao.selectBySkey(skey,mensCustomerList,wemensCustomerList,otherCustomerList);

	}

	/**
	 * 売上集計最大取得
	 * @param skey
	 * @return
	 */
	public SalesTrendTotalDto getMax( final SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList){
		//売上集計最大値取得
		return this.salesTrendTotalExpDao.selectMaxBySkey(skey,mensCustomerList,wemensCustomerList,otherCustomerList);

	}

	/**
	 * 売上集計平均値取得
	 * @param skey
	 * @return
	 */
	public SalesTrendTotalDto getAvg( final SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList){
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectAvgBySkey(skey,mensCustomerList,wemensCustomerList,otherCustomerList);

	}

	/**
	 * 売上集計合計値取得
	 * @param skey
	 * @return
	 */
	public SalesTrendTotalDto getSum( final SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList){
		//売上集計合計値取得
		return this.salesTrendTotalExpDao.selectSumBySkey(skey,mensCustomerList,wemensCustomerList,otherCustomerList);

	}

	/**
	 * PDFファイルの作成
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(String haUserName, String holidayColumnName, String selectTenpoGroupName, String tmpFolder ,String title, List<SalesTrendTotalDto> saItems, Long totalSalGroupCount, Long totalSalHeadCount, Long totalSalTotal ) throws Exception{

		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.ANALYZE_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

        PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "analyze_graph.pdf"));

        //(ゴシック25pt(太字)
        font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
        //(ゴシック15pt(太字)
        font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
        //ゴシック8pt
        font_g8 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
        //明朝8pt
        font_m8 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //ゴシック15pt
        font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
        //明朝15pt
        font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),15);
        //明朝8pt赤
        font_g8_red = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //赤をセット
        font_g8_red.setColor(Color.RED);
        //明朝8pt青
        font_g8_blue = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //青をセット
        font_g8_blue.setColor(Color.BLUE);
        //明朝8ptグレイ
        font_g8_gray = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),8);
        //グレイをセット
        font_g8_gray.setColor(Color.GRAY);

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
        htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());

        doc.resetPageCount();
        //改ページ
        doc.newPage();
		//表の出力
        PdfPTable table = new PdfPTable(2);
        int table_width[] = {12,165};
        table.setWidths(table_width);
        Color titleColor = new Color(255,204,153);
        table.setHeaderRows(1);
        PdfPCell cell0 = new PdfPCell(new Phrase( "会計日", font_g8));
        cell0.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell0.setBackgroundColor(titleColor);
        table.addCell(cell0);

        PdfPTable innerTable = new PdfPTable(15);
        int innerTable_width[] = {11,11,11,11,11,11,11,11,11,11,11,11,11,11,11};
        innerTable.setWidths(innerTable_width);


        PdfPCell cell1 = new PdfPCell(new Phrase( "性別", font_g8));
        cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell1.setBackgroundColor(titleColor);
        innerTable.addCell(cell1);
        PdfPCell cell2 = new PdfPCell(new Phrase("客数", font_g8));
        cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell2.setBackgroundColor(titleColor);
        innerTable.addCell(cell2);
        PdfPCell cell3 = new PdfPCell(new Phrase("売上", font_g8));
        cell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell3.setBackgroundColor(titleColor);
        innerTable.addCell(cell3);
//        PdfPCell cell4 = new PdfPCell(new Phrase("一組あたり\n単価", font_g8));
//        cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
//        cell4.setBackgroundColor(titleColor);
//        table.addCell(cell4);
//        PdfPCell cell5 = new PdfPCell(new Phrase("一組あたり\n注文商品数", font_g8));
//        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
//        cell5.setBackgroundColor(titleColor);
//        table.addCell(cell5);
        PdfPCell cell4 = new PdfPCell(new Phrase("単価", font_g8));
        cell4.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell4.setBackgroundColor(titleColor);
        innerTable.addCell(cell4);
        PdfPCell cell5 = new PdfPCell(new Phrase("注文商品数", font_g8));
        cell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell5.setBackgroundColor(titleColor);
        innerTable.addCell(cell5);
        PdfPCell cell6 = new PdfPCell(new Phrase("座席数", font_g8));
        cell6.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell6.setBackgroundColor(titleColor);
        innerTable.addCell(cell6);
        PdfPCell cell7 = new PdfPCell(new Phrase("回転数", font_g8));
        cell7.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell7.setBackgroundColor(titleColor);
        innerTable.addCell(cell7);
        PdfPCell cell8 = new PdfPCell(new Phrase("新規客\n客数", font_g8));
        cell8.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell8.setBackgroundColor(titleColor);
        innerTable.addCell(cell8);
        PdfPCell cell9 = new PdfPCell(new Phrase("新規客\n売上", font_g8));
        cell9.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell9.setBackgroundColor(titleColor);
        innerTable.addCell(cell9);
        PdfPCell cell10 = new PdfPCell(new Phrase("新規客\n単価", font_g8));
        cell10.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell10.setBackgroundColor(titleColor);
        innerTable.addCell(cell10);
        PdfPCell cell11 = new PdfPCell(new Phrase("新規客\n注文数", font_g8));
        cell11.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell11.setBackgroundColor(titleColor);
        innerTable.addCell(cell11);
        PdfPCell cell12 = new PdfPCell(new Phrase("リピート客\n客数", font_g8));
        cell12.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell12.setBackgroundColor(titleColor);
        innerTable.addCell(cell12);
        PdfPCell cell13 = new PdfPCell(new Phrase("リピート客\n売上", font_g8));
        cell13.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell13.setBackgroundColor(titleColor);
        innerTable.addCell(cell13);
        PdfPCell cell14 = new PdfPCell(new Phrase("リピート客\n単価", font_g8));
        cell14.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell14.setBackgroundColor(titleColor);
        innerTable.addCell(cell14);
        PdfPCell cell15 = new PdfPCell(new Phrase("リピート客\n注文数", font_g8));
        cell15.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell15.setBackgroundColor(titleColor);
        innerTable.addCell(cell15);


        PdfPCell cell16 = new PdfPCell(innerTable);
        cell16.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell16);

        //数値表記
        NumberFormat exObject1 = NumberFormat.getNumberInstance();
        exObject1.setMaximumFractionDigits(1);
        //パーセント表記
//      NumberFormat exObject2 = NumberFormat.getPercentInstance();


		//表の幅
        table.setTotalWidth(500f);

		int tableRow = 0;

		Color holColor = null;//Color.GRAY;
		Color wemenColor = null;//Color.GRAY;
		Color menColor = Color.LIGHT_GRAY;
		Color otherColor = null;//Color.GRAY;
		Color allColor = Color.LIGHT_GRAY;
		//テーブル内データ作成
		for( SalesTrendTotalDto saDto : (List<SalesTrendTotalDto>) saItems ){
			PdfPCell cellDate = new PdfPCell(
					new Phrase(GrDate.dateToStr(saDto.getOpenDate(), "yyyy/MM/dd") + "(" +  saDto.getWeekText() + ")" ,
							saDto.isHolidayFlg()? font_g8_gray : saDto.getWeekCd().equals(HmConst.WEEK_SATURDAY)? font_g8_blue: saDto.getWeekCd().equals(HmConst.WEEK_SUNDAY)? font_g8_red : font_g8 ));
			cellDate.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cellDate);
			PdfPTable insTable = new PdfPTable(15);
			int insTable_width[] = {11,11,11,11,11,11,11,11,11,11,11,11,11,11,11};
			insTable.setWidths(insTable_width);
			tableRow++;
			for(int cnt = 1; cnt <= 4; cnt++){

				//会計日
				if(cnt == 1){

					//性別
					PdfPCell cellSum0 = new PdfPCell(new Phrase("女性", font_g8));
					cellSum0.setHorizontalAlignment(Element.ALIGN_RIGHT);
			        cellSum0.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum0);

					//客数
					PdfPCell cellSum1 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSumSalHeadCount()) + "人", font_g8));
					cellSum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
			        cellSum1.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum1);

					//売上
					PdfPCell cellSum2 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSumSalTotal()) + "円", font_g8));
					cellSum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum2.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum2);

					//単価
					PdfPCell cellSum3 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSalTotalPerHeadCnt()) + "円", font_g8));
					cellSum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum3.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum3);

					//一組あたり注文数
					PdfPCell cellSum4 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSadAmountPerHeadCnt()) + "個", font_g8));
					cellSum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum4.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum4);

					if(saDto.isSeatFlg()){
						//座席数
						PdfPCell cellSum5 = new PdfPCell(new Phrase("", font_g8));
						cellSum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum5.setBackgroundColor(wemenColor);
						insTable.addCell(cellSum5);

						//回転数
						PdfPCell cellSum6 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensHeadCntPerSeatCnt()) + "回転" , font_g8));
						cellSum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum6.setBackgroundColor(wemenColor);
						insTable.addCell(cellSum6);
					}else{
						PdfPCell cellSeat = new PdfPCell(new Phrase( "座席設定をしてください。" , font_g8));
						cellSeat.setHorizontalAlignment(Element.ALIGN_CENTER);
						cellSeat.setColspan(2);
						insTable.addCell(cellSeat);
					}
					//客数
					PdfPCell cellSum7 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrFirstHeadCount()) + "人", font_g8));
					cellSum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum7.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum7);
					//売上
					PdfPCell cellSum8 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrFirstTotal()) + "円", font_g8));
					cellSum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum8.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum8);
					//単価
					PdfPCell cellSum9 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrFirstUnitTotal()) + "円", font_g8));
					cellSum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum9.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum9);
					//注文数
					PdfPCell cellSum10 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrFirstUnitAmount()) + "個", font_g8));
					cellSum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum10.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum10);

					//客数
					PdfPCell cellSum11 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrRepeaterHeadCount()) + "人", font_g8));
					cellSum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum11.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum11);
					//売上
					PdfPCell cellSum12 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrRepeaterTotal()) + "円", font_g8));
					cellSum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum12.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum12);
					//単価
					PdfPCell cellSum13 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrRepeaterUnitTotal()) + "円", font_g8));
					cellSum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum13.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum13);
					//注文数
					PdfPCell cellSum14 = new PdfPCell(new Phrase(exObject1.format(saDto.getWemensSrRepeaterUnitAmount()) + "個", font_g8));
					cellSum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum14.setBackgroundColor(wemenColor);
					insTable.addCell(cellSum14);
				}else
				if(cnt == 2){

					//性別
					PdfPCell cellSum0 = new PdfPCell(new Phrase("男性", font_g8));
					cellSum0.setHorizontalAlignment(Element.ALIGN_RIGHT);
			        cellSum0.setBackgroundColor(titleColor);
			        cellSum0.setBackgroundColor(menColor);
					insTable.addCell(cellSum0);

					//客数
					PdfPCell cellSum1 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSumSalHeadCount()) + "人", font_g8));
					cellSum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum1.setBackgroundColor(menColor);
					insTable.addCell(cellSum1);

					//売上
					PdfPCell cellSum2 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSumSalTotal()) + "円", font_g8));
					cellSum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum2.setBackgroundColor(menColor);
					insTable.addCell(cellSum2);

					//単価
					PdfPCell cellSum3 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSalTotalPerHeadCnt()) + "円", font_g8));
					cellSum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum3.setBackgroundColor(menColor);
					insTable.addCell(cellSum3);

					//一組あたり注文数
					PdfPCell cellSum4 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSadAmountPerHeadCnt()) + "個", font_g8));
					cellSum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum4.setBackgroundColor(menColor);
					insTable.addCell(cellSum4);

					if(saDto.isSeatFlg()){
						//座席数
						PdfPCell cellSum5 = new PdfPCell(new Phrase("", font_g8));
						cellSum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum5.setBackgroundColor(menColor);
						insTable.addCell(cellSum5);

						//回転数
						PdfPCell cellSum6 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensHeadCntPerSeatCnt()) + "回転" , font_g8));
						cellSum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum6.setBackgroundColor(menColor);
						insTable.addCell(cellSum6);
					}else{
						PdfPCell cellSeat = new PdfPCell(new Phrase( "座席設定をしてください。" , font_g8));
						cellSeat.setHorizontalAlignment(Element.ALIGN_CENTER);
						cellSeat.setColspan(2);
						insTable.addCell(cellSeat);
					}
					//客数
					PdfPCell cellSum7 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrFirstHeadCount()) + "人", font_g8));
					cellSum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum7.setBackgroundColor(menColor);
					insTable.addCell(cellSum7);
					//売上
					PdfPCell cellSum8 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrFirstTotal()) + "円", font_g8));
					cellSum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum8.setBackgroundColor(menColor);
					insTable.addCell(cellSum8);
					//単価
					PdfPCell cellSum9 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrFirstUnitTotal()) + "円", font_g8));
					cellSum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum9.setBackgroundColor(menColor);
					insTable.addCell(cellSum9);
					//注文数
					PdfPCell cellSum10 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrFirstUnitAmount()) + "個", font_g8));
					cellSum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum10.setBackgroundColor(menColor);
					insTable.addCell(cellSum10);

					//客数
					PdfPCell cellSum11 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrRepeaterHeadCount()) + "人", font_g8));
					cellSum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum11.setBackgroundColor(menColor);
					insTable.addCell(cellSum11);
					//売上
					PdfPCell cellSum12 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrRepeaterTotal()) + "円", font_g8));
					cellSum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum12.setBackgroundColor(menColor);
					insTable.addCell(cellSum12);
					//単価
					PdfPCell cellSum13 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrRepeaterUnitTotal()) + "円", font_g8));
					cellSum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum13.setBackgroundColor(menColor);
					insTable.addCell(cellSum13);
					//注文数
					PdfPCell cellSum14 = new PdfPCell(new Phrase(exObject1.format(saDto.getMensSrRepeaterUnitAmount()) + "個", font_g8));
					cellSum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum14.setBackgroundColor(menColor);
					insTable.addCell(cellSum14);
				}else
				if(cnt == 3){
					//性別
					PdfPCell cellSum0 = new PdfPCell(new Phrase("その他", font_g8));
					cellSum0.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum0.setBackgroundColor(otherColor);
					insTable.addCell(cellSum0);

					//客数
					PdfPCell cellSum1 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSumSalHeadCount()) + "人", font_g8));
					cellSum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum1.setBackgroundColor(otherColor);
					insTable.addCell(cellSum1);

					//売上
					PdfPCell cellSum2 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSumSalTotal()) + "円", font_g8));
					cellSum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum2.setBackgroundColor(otherColor);
					insTable.addCell(cellSum2);

					//単価
					PdfPCell cellSum3 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSalTotalPerHeadCnt()) + "円", font_g8));
					cellSum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum3.setBackgroundColor(otherColor);
					insTable.addCell(cellSum3);

					//一組あたり注文数
					PdfPCell cellSum4 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSadAmountPerHeadCnt()) + "個", font_g8));
					cellSum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum4.setBackgroundColor(otherColor);
					insTable.addCell(cellSum4);

					if(saDto.isSeatFlg()){
						//座席数
						PdfPCell cellSum5 = new PdfPCell(new Phrase("", font_g8));
						cellSum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum5.setBackgroundColor(otherColor);
						insTable.addCell(cellSum5);

						//回転数
						PdfPCell cellSum6 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherHeadCntPerSeatCnt()) + "回転" , font_g8));
						cellSum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum6.setBackgroundColor(otherColor);
						insTable.addCell(cellSum6);
					}else{
						PdfPCell cellSeat = new PdfPCell(new Phrase( "座席設定をしてください。" , font_g8));
						cellSeat.setHorizontalAlignment(Element.ALIGN_CENTER);
						cellSeat.setColspan(2);
						insTable.addCell(cellSeat);
					}
					//客数
					PdfPCell cellSum7 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrFirstHeadCount()) + "人", font_g8));
					cellSum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum7.setBackgroundColor(otherColor);
					insTable.addCell(cellSum7);
					//売上
					PdfPCell cellSum8 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrFirstTotal()) + "円", font_g8));
					cellSum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum8.setBackgroundColor(otherColor);
					insTable.addCell(cellSum8);
					//単価
					PdfPCell cellSum9 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrFirstUnitTotal()) + "円", font_g8));
					cellSum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum9.setBackgroundColor(otherColor);
					insTable.addCell(cellSum9);
					//注文数
					PdfPCell cellSum10 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrFirstUnitAmount()) + "個", font_g8));
					cellSum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum10.setBackgroundColor(otherColor);
					insTable.addCell(cellSum10);

					//客数
					PdfPCell cellSum11 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrRepeaterHeadCount()) + "人", font_g8));
					cellSum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum11.setBackgroundColor(otherColor);
					insTable.addCell(cellSum11);
					//売上
					PdfPCell cellSum12 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrRepeaterTotal()) + "円", font_g8));
					cellSum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum12.setBackgroundColor(otherColor);
					insTable.addCell(cellSum12);
					//単価
					PdfPCell cellSum13 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrRepeaterUnitTotal()) + "円", font_g8));
					cellSum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum13.setBackgroundColor(otherColor);
					insTable.addCell(cellSum13);
					//注文数
					PdfPCell cellSum14 = new PdfPCell(new Phrase(exObject1.format(saDto.getOtherSrRepeaterUnitAmount()) + "個", font_g8));
					cellSum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum14.setBackgroundColor(otherColor);
					insTable.addCell(cellSum14);
				}else if(cnt == 4){
					//性別
					PdfPCell cellSum0 = new PdfPCell(new Phrase("全体", font_g8));
					cellSum0.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum0.setBackgroundColor(allColor);
					insTable.addCell(cellSum0);

					//客数
					PdfPCell cellSum1 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSumSalHeadCount()) + "人", font_g8));
					cellSum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum1.setBackgroundColor(allColor);
					insTable.addCell(cellSum1);

					//売上
					PdfPCell cellSum2 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSumSalTotal()) + "円", font_g8));
					cellSum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum2.setBackgroundColor(allColor);
					insTable.addCell(cellSum2);

					//単価
					PdfPCell cellSum3 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSalTotalPerHeadCnt()) + "円", font_g8));
					cellSum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum3.setBackgroundColor(allColor);
					insTable.addCell(cellSum3);

					//一組あたり注文数
					PdfPCell cellSum4 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSadAmountPerHeadCnt()) + "個", font_g8));
					cellSum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum4.setBackgroundColor(allColor);
					insTable.addCell(cellSum4);

					if(saDto.isSeatFlg()){
						//座席数
						PdfPCell cellSum5 = new PdfPCell(new Phrase(exObject1.format(saDto.getScSeatCount()) + "席", font_g8));
						cellSum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum5.setBackgroundColor(allColor);
						insTable.addCell(cellSum5);

						//回転数
						PdfPCell cellSum6 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsHeadCntPerSeatCnt()) + "回転" , font_g8));
						cellSum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
						cellSum6.setBackgroundColor(allColor);
						insTable.addCell(cellSum6);
					}else{
						PdfPCell cellSeat = new PdfPCell(new Phrase( "座席設定をしてください。" , font_g8));
						cellSeat.setHorizontalAlignment(Element.ALIGN_CENTER);
						cellSeat.setColspan(2);
						insTable.addCell(cellSeat);
					}
					//客数
					PdfPCell cellSum7 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrFirstHeadCount()) + "人", font_g8));
					cellSum7.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum7.setBackgroundColor(allColor);
					insTable.addCell(cellSum7);
					//売上
					PdfPCell cellSum8 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrFirstTotal()) + "円", font_g8));
					cellSum8.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum8.setBackgroundColor(allColor);
					insTable.addCell(cellSum8);
					//単価
					PdfPCell cellSum9 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrFirstUnitTotal()) + "円", font_g8));
					cellSum9.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum9.setBackgroundColor(allColor);
					insTable.addCell(cellSum9);
					//注文数
					PdfPCell cellSum10 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrFirstUnitAmount()) + "個", font_g8));
					cellSum10.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum10.setBackgroundColor(allColor);
					insTable.addCell(cellSum10);

					//客数
					PdfPCell cellSum11 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrRepeaterHeadCount()) + "人", font_g8));
					cellSum11.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum11.setBackgroundColor(allColor);
					insTable.addCell(cellSum11);
					//売上
					PdfPCell cellSum12 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrRepeaterTotal()) + "円", font_g8));
					cellSum12.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum12.setBackgroundColor(allColor);
					insTable.addCell(cellSum12);
					//単価
					PdfPCell cellSum13 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrRepeaterUnitTotal()) + "円", font_g8));
					cellSum13.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum13.setBackgroundColor(allColor);
					insTable.addCell(cellSum13);
					//注文数
					PdfPCell cellSum14 = new PdfPCell(new Phrase(exObject1.format(saDto.getAllsSrRepeaterUnitAmount()) + "個", font_g8));
					cellSum14.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cellSum14.setBackgroundColor(allColor);
					insTable.addCell(cellSum14);
				}
			}

			PdfPCell insTableCell = new PdfPCell(insTable);
			insTableCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(insTableCell);
			//改ページ処理
			if (tableRow >= 12) {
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
        table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
        doc.close();

        return dir;
	}

	public void getList(Hmma02219Page page, Integer companyCd){
		// 顧客区分リストの作成
		page.mensCustomerList=page.wemensCustomerList=page.otherCustomerList = null ;	// daoパラメータ
		List<String> menslist = new ArrayList<String>();
		List<String> wemenslist = new ArrayList<String>();
		List<String> otherlist = new ArrayList<String>();
		// DBから取得
/* Change start n.shinki 年代マスタの設定 */
//		List<FormListDto> hanyouList = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONSUMER_KBN);
//		for(FormListDto dto: hanyouList){
//			if(dto.getLabel().indexOf("男性") > -1){
//				menslist.add(dto.getValue());
//				otherlist.add(dto.getValue());
//				continue;
//			}else if(dto.getLabel().indexOf("女性") > -1){
//				wemenslist.add(dto.getValue());
//				otherlist.add(dto.getValue());
//				continue;
//			}
//		}
		List<ConsumerKbnDto> consumerKbnList = this.getConsumerKbnList(companyCd);
		for(ConsumerKbnDto dto: consumerKbnList){
			if(dto.getSex().equals("1")){
				menslist.add(dto.getConsumerKbnCd());
				otherlist.add(dto.getConsumerKbnCd());
				continue;
			}else if(dto.getSex().equals("2")){
				wemenslist.add(dto.getConsumerKbnCd());
				otherlist.add(dto.getConsumerKbnCd());
				continue;
			}
		}
/* Change end n.shinki 年代マスタの設定 */
		// 変換
		page.mensCustomerList = (String[])menslist.toArray(new String[0]);
		page.wemensCustomerList = (String[])wemenslist.toArray(new String[0]);
		page.otherCustomerList = (String[])otherlist.toArray(new String[0]);

	}

    /**
     * 合算会計の「別に会計」売上のある営業日を未集計にする。
     * 売上動向集計テーブルから未集計にした営業日のレコードを削除する。
     * 合算前売上テーブルの「売上動向集計済みフラグ」を集計済み(true)にする。
     */
    public void cancelSalesCombineBase() {
		salesDao.updateSalesTrendTotalFlgCancel();
		salesTrendTotalDao.deleteBySalesCombineBase();
		salesCombineBaseDao.updateSalesTrendTotalFlg();
    }

	/**
	 * 売上動向のリアルタイム集計
	 * @param companyCd
	 */
	public void salesTrendTotal(Integer companyCd, Integer officeCd, Hmma02219Page page) {

		//処理対象売上日時
		Timestamp targetUpdDate = salesDao.getNoCommitSalesTrendMaxUpdDate(companyCd, officeCd, page.from_date);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

/* Change start n.shinki 年代マスタの設定 */
//    		getList(page);
    		getList(page, companyCd);
/* Change end n.shinki 年代マスタの設定 */

    		String upReturnFlgs[] = {HmConst.POS_RETURNED_SAL, HmConst.POS_RETURNED_ORI, HmConst.POS_RETURNED_RET};
    		String insReturnFlgs[] = {HmConst.POS_RETURNED_SAL};

			//対象データ 一時テーブル作成
			salesTrendTotalDao.createHmma02200SalesTrendTmp( targetUpdDateStr, companyCd, officeCd,
						page.mensCustomerList,page.wemensCustomerList,page.otherCustomerList, upReturnFlgs, page.from_date );

			salesTrendTotalDao.createHmma02200SalesTrendTmpIndex();


    		//集計データが存在する未集計売上→返品伝票区分:0
    		//返品データの消し込み(元売上の加算。既に集計済みならばなにもしない）→返品伝票区分:2
    		//返品データの消し込み(消し込みデータの減算。）→返品伝票区分:1
    		salesTrendTotalDao.updateTotal( targetUpdDateStr, companyCd, officeCd ,
    				page.mensCustomerList,page.wemensCustomerList,page.otherCustomerList, upReturnFlgs, page.from_date);

    		//集計データが存在しない未集計売上
    		salesTrendTotalDao.insertTotal( targetUpdDateStr, companyCd, officeCd ,
    				page.mensCustomerList,page.wemensCustomerList,page.otherCustomerList, insReturnFlgs, page.from_date );

			//対象データ 一時テーブル削除
			salesTrendTotalDao.deleteHmma02200SalesTrendTmp();

    		//処理した売上データの集計済みフラグを更新
    		salesDao.updateSalesTrendTotalFlg(targetUpdDateStr, companyCd, officeCd, page.from_date);
		}


	}
}
