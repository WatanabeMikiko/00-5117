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
import java.util.ArrayList;
import java.util.Calendar;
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
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－年別
 * @author matuda
 *
 */
public class Hmma02107Logic extends Hmma021Logic {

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
	public SalesExpDto getSumDto( Integer companyCd, Integer officeCd, Integer schApNo, boolean isZeinuki ){

//		//営業時間登録されているかチェック営業時間未登録の場合null
//		if(this.validateTermAnalyze(companyCd,officeCd))return new SalesExpDto();

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,schApNo);

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);			//会社コード
		skey.setStartOpenDate(apDto.getBeginning());//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(apDto.getEnding());//検索終了開始（会計期間 期末）
		skey.setSchOfficeCd(officeCd);				//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);				//税抜フラグ
		return this.salesExpDao.selSumBySchKey(skey);
	}

	/**
	 * 集計項目取得（同時期）
	 * @throws ParseException
	 */
	public SalesExpDto getSumDtoDouziki( Integer companyCd, Integer officeCd, Integer schApNo, boolean isZeinuki ) throws ParseException{

//		//営業時間登録されているかチェック営業時間未登録の場合null
//		if(this.validateTermAnalyze(companyCd,officeCd))return new SalesExpDto();

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,schApNo);

		Date endDate = this.getAccountingPeriodDouzikiEndDate(companyCd, apDto);

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);			//会社コード
		skey.setStartOpenDate(apDto.getBeginning());//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(endDate);//検索終了開始（会計期間 期末）
		skey.setSchOfficeCd(officeCd);				//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);				//税抜フラグ
		return this.salesExpDao.selSumBySchKey(skey);
	}

	/**
	 * 集計項目取得（同時期）
	 * @throws ParseException
	 */
	public SalesExpDto getSumDtoRange( Integer companyCd, Integer officeCd, Date startDate, Date endDate, boolean isZeinuki ) throws ParseException{

		SalesSKey skey = new SalesSKey();
		//検索キーにセット
		skey.setSchCompanyCd(companyCd);			//会社コード
		skey.setStartOpenDate(startDate);//検索開始売上営業日（会計期間 期首）
		skey.setEndOpenDate(endDate);//検索終了開始（会計期間 期末）
		skey.setSchOfficeCd(officeCd);				//支店コード（店舗コード）
		skey.setFirstAndRepeaterFlg(true);//新規・リピート取得フラグ
		skey.setIsZeinuki(isZeinuki);				//税抜フラグ
		return this.salesExpDao.selSumBySchKey(skey);
	}

	/**
	 * 年間の売上リスト取得
	 *Hmma02207Logic
	 */
	public List<AnalyzeDataDto> getAnalyzeDataInfoYear( final Integer companyCd, final Integer officeCd, final Integer selApNo, final boolean isZeinuki ) {
//		this.totalSalGroupCount = 0L;
//		this.totalSalHeadCount = 0L;
//		this.totalSalTotal = 0L;
		//最大値初期化
		this.max1 = 0L;
		//指定期間分の月をリストに格納
		final List<AnalyzeDataDto> analyzeDataList =
			this.setAnalyzeTermMonth( companyCd, selApNo );

		calculateSalesByMonth(companyCd, officeCd, isZeinuki, analyzeDataList);

		return analyzeDataList;
	}

	/**
	 * 年間の売上リスト取得
	 *Hmma02207Logic
	 */
	public List<AnalyzeDataDto> getAnalyzeDataInfoYear2( final Integer companyCd, final Integer officeCd, final Date startDate, final Date endDate, final boolean isZeinuki ) {
		//最大値初期化
		this.max1 = 0L;

		//指定期間分の月をリストに格納
		final List<AnalyzeDataDto> analyzeDataList = new ArrayList<AnalyzeDataDto>();

		Calendar targetCalYm = Calendar.getInstance();
		targetCalYm.setTime(startDate);
		Calendar calToYm = Calendar.getInstance();
		calToYm.setTime(endDate);
		int endYm = Integer.parseInt(GrDate.dateToStr(endDate, "yyyyMM"));

		int targetYm = 999999;
		do {
			AnalyzeDataDto anaDto = new AnalyzeDataDto(GrDate.calendarToTimestamp(targetCalYm), null, null, false);
			anaDto.setOpenMonthly( GrDate.dateToStr(GrDate.calendarToDate(targetCalYm), HmConst.FORMAT_YYYYMM) );

			// 年月リストに追加
			analyzeDataList.add(anaDto);

			// 次の対象年月へ
			targetCalYm.add(Calendar.MONTH, 1);
			targetYm = Integer.parseInt(GrDate.dateToStr(GrDate.calendarToDate(targetCalYm), "yyyyMM"));

		} while (targetYm < endYm || targetYm == endYm);

		calculateSalesByMonth(companyCd, officeCd, isZeinuki, analyzeDataList);

		return analyzeDataList;
	}

	/**
	 * 売上集計(月毎)
	 * @param companyCd
	 * @param officeCd
	 * @param isZeinuki
	 * @param analyzeDataList
	 */
	private void calculateSalesByMonth(final Integer companyCd, final Integer officeCd, final boolean isZeinuki,
			final List<AnalyzeDataDto> analyzeDataList) {
		SalesSKey ske = new SalesSKey();
		//会社コードセット
		ske.setSchCompanyCd(companyCd);
		//支店コード（店舗コード）
		ske.setSchOfficeCd(officeCd);
		//新規・リピート取得フラグ
		ske.setFirstAndRepeaterFlg(true);
		//税抜フラグ
		ske.setIsZeinuki(isZeinuki);

		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {
			 try {
					//検索月セット
					ske.setSchOpenMonth(GrDate.dateToStr(adDto.getUpSalesDate(), HmConst.FORMAT_YYYYMM));
					//検索フォーマット
					ske.setFormat(HmConst.FORMAT_YYYYMM);

					SalesExpDto salDto = this.salesExpDao.selectSalesSum(ske, isDbVerUnder9());

					if(  null == salDto.getSalHeadCountSum() ) {
						//小計に0セット
						adDto.setSumSalGroupCount( 0L );
						adDto.setSumSalHeadCount( 0L );
						adDto.setSumSalTotal( 0L );
						adDto.setSumSalFirstHeadCount( 0L );
						adDto.setSumSalRepeaterHeadCount( 0L );
						adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
						adDto.setDetailDispFlg(false);
					} else {
						//小計にセット
						adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
						adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
						adDto.setSumSalTotal( salDto.getSalTotalSum() );
						adDto.setSumSalFirstHeadCount( salDto.getSalFirstHeadCountSum() );
						adDto.setSumSalRepeaterHeadCount( salDto.getSalRepeaterHeadCountSum() );
						adDto.setSumSalTotalPerHeadCnt( salDto.getSalTotalPerHeadCnt() );
						adDto.setDetailDispFlg(true);

						// 返品(負数)対応
						if(0 > salDto.getSalTotalSum() || 0 > salDto.getSalHeadCountSum()) {
							adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
						}

//						//合計に加算
//						this.totalSalGroupCount = this.totalSalGroupCount + salDto.getSalGroupCountSum();
//						this.totalSalHeadCount = this.totalSalHeadCount + salDto.getSalHeadCountSum();
//						this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
						//最大値にセット
						if( this.max1 < salDto.getSalTotalSum() )this.max1 = salDto.getSalTotalSum();
					}
				} catch (Exception e) {
					//小計に0セット
					adDto.setSumSalGroupCount( 0L );
					adDto.setSumSalHeadCount( 0L );
					adDto.setSumSalTotal( 0L );
					adDto.setSumSalFirstHeadCount( 0L );
					adDto.setSumSalRepeaterHeadCount( 0L );
					adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
				}

		}
	}

	/**
	 * 指定年の月をリストに格納
	 * @return
	 */
	protected List<AnalyzeDataDto> setAnalyzeTermMonth( final Integer companyCd, final Integer apNo ) {

		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();

		//会計期間から月一覧を取得
		List<Date> monthly = this.accountingPeriodDao.selectAccountingPeriodMonthly(companyCd,apNo);

		//月一覧を設定
		for(Date month : monthly){
			AnalyzeDataDto anaDto = new AnalyzeDataDto(GrDate.dateToTimestamp(month),null,null,false);
			anaDto.setOpenMonthly( GrDate.dateToStr(month, HmConst.FORMAT_YYYYMM) );
			unitPriceList.add(anaDto);
		}

		return unitPriceList;
	}

	/**
	 * PDFファイルの作成
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(String haUserName, String tmpFolder , String selectTenpoGroupName, String title, List<AnalyzeDataDto> anaItems, Long totalSalGroupCount, Long totalSalHeadCount, Long totalSalFirstHeadCount, Long totalSalRepeaterHeadCount, BigDecimal totalSalTotalPerHeadCnt, Long totalSalTotal, boolean posKbn ) throws Exception{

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

        //数値表記
        NumberFormat exObject1 = NumberFormat.getNumberInstance();
        //パーセント表記
//        NumberFormat exObject2 = NumberFormat.getPercentInstance();
//        NumberFormat exObject3 = NumberFormat.getNumberInstance();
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
        PdfPCell dCell = new PdfPCell(new Phrase( "月", font_gm));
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
		for( AnalyzeDataDto anaDto : (List<AnalyzeDataDto>) anaItems ){
			tableRow++;
			//会計時間帯
            PdfPCell cell1 = new PdfPCell(new Phrase(GrDate.dateToStr(anaDto.getUpSalesDate(), "yyyy/MM"), font_gm));
            cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell1);
			//組数
            if(posKbn){
                PdfPCell cell_sum1 = new PdfPCell(new Phrase(exObject1.format(anaDto.getSumSalGroupCount()) + "組", font_gm));
                cell_sum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum1);
            }
			//客数
            PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject1.format(anaDto.getSumSalHeadCount()) + "人", font_gm));
            cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum2);
			//新規
            PdfPCell cell_sum3 = new PdfPCell(new Phrase(exObject1.format(anaDto.getSumSalFirstHeadCount()) + "人" , font_gm));
            cell_sum3.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum3);
			//リピート
            PdfPCell cell_sum4 = new PdfPCell(new Phrase(exObject1.format(anaDto.getSumSalRepeaterHeadCount()) + "人" , font_gm));
            cell_sum4.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum4);
			//客単価
            PdfPCell cell_sum5 = new PdfPCell(new Phrase(GrStr.fractionSpace(String.valueOf(anaDto.getSumSalTotalPerHeadCnt()), fraction, space, comma) + "円" , font_gm));
            cell_sum5.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum5);
			//売上高
            PdfPCell cell_sum6 = new PdfPCell(new Phrase(exObject1.format(anaDto.getSumSalTotal()) + "円" , font_gm));
            cell_sum6.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum6);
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
		//組数
        if(posKbn){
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
