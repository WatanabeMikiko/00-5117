/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CardReconciliationDao;
import jp.co.groony.hm.dao.CardTypeDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CardReconciliationDto;
import jp.co.groony.hm.dto.CardReconciliationForExportDto;
import jp.co.groony.hm.dto.CardTypeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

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
 * クレジットカード消込処理
 * @author t.minamikawa
 *
 */
public class Hmma021E1Logic extends Hmma021Logic {

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;
	/**
	 * カードタイプDAO
	 */
	public CardTypeDao cardTypeDao;
	/**
	 * 消込DAO
	 */
	public CardReconciliationDao cardReconciliationDao;
//	/**
//	 * 消込DTO
//	 */
//	public CardReconciliationDto cardReconciliationDto;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * CONSTな文字列
	 */
	private static String SALES_DIVISION_TECH = "通常技術";
	private static String SALES_DIVISION_SHOP = "店販";
	private static String SALES_DIVISION_COURSE = "コースチケット";
	private static String SALES_DIVISION_CHARGE = "チャージチケット";

	public static String RECONCILIATION_COMPLETION = "消込済";
	public static String RECONCILIATION_YET = "未消込";

	/**
	 * カウンタ
	 */
	private Integer divRow;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	public void getCardReconciliationPaidAmount() {
//		return;
//	}
//	public void getCardReconciliationDepositAmount() {
//		return;
//	}

	/**
	 * 顧客名称取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public String getKyaName( Integer companyCd, String kaiinNo ) {
		return this.cardReconciliationDao.getKyaName( companyCd, kaiinNo );
	}
	/**
	 * 顧客名称取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getKyaNameByKyaKokyakuCd( Integer companyCd, String kokyakuCd ) {
		Integer kokyakuCdInteger;
		if (kokyakuCd == null) {
			kokyakuCdInteger = 0;
		} else {
			kokyakuCdInteger = Integer.parseInt(kokyakuCd);
		}
		return this.cardReconciliationDao.getKyaNameByKyaKokyakuCd( companyCd, kokyakuCdInteger );
	}
	/**
	 * 顧客名称取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getKaiinNoByKyaKokyakuCd( Integer companyCd, String kokyakuCd ) {
		Integer kokyakuCdInteger;
		if (kokyakuCd == null) {
			kokyakuCdInteger = 0;
		} else {
			kokyakuCdInteger = Integer.parseInt(kokyakuCd);
		}
		return this.cardReconciliationDao.getKaiinNoByKyaKokyakuCd( companyCd, kokyakuCdInteger );
	}

	/**
	 * カード名称取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public String getCardTypeName( Integer companyCd, Integer cardTypeCd ) {
		return this.cardReconciliationDao.getCardTypeName( companyCd, cardTypeCd );
	}

	/**
	 * 表示順でcard_typeにあるカード名称を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public String getCardTypeCd( Integer companyCd, Integer dispOrder ) {
		return this.cardReconciliationDao.getCardTypeCd( companyCd, dispOrder );
	}

	/**
	 * 店舗名称取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getOfficeName(Integer companyCd, Integer officeCd){

		String ret = null;
		ret = this.cardReconciliationDao.getOfficeName( companyCd, officeCd );
		return ret;
	}

	/**
	 * 表示用店舗名称取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getOfficeNameDisp(Integer companyCd, Integer officeCd){

		String ret = null;
		ret = this.cardReconciliationDao.getOfficeNameDisp( companyCd, officeCd );
		return ret;
	}

// 売上区分のフラグ取得
	/**
	 * 通常技術取得
	 * @param companyCd
	 * @return
	 */
	public boolean getTechnicFlag( Integer companyCd, Integer salesNo, Integer cardTypeCd ) {
		if( companyCd == null || salesNo == null || cardTypeCd == null) return false;
		return this.cardReconciliationDao.getTechnicFlag( companyCd, salesNo, cardTypeCd );
	}

	/**
	 * 店販取得
	 * @param companyCd
	 * @return
	 */
	public boolean getStoreSalesFlag( Integer companyCd, Integer salesNo, Integer cardTypeCd ) {
		if( companyCd == null || salesNo == null || cardTypeCd == null) return false;
		return this.cardReconciliationDao.getStoreSalesFlag( companyCd, salesNo, cardTypeCd );
	}

	/**
	 * コースチケット取得
	 * @param companyCd
	 * @return
	 */
	public boolean getCourseTicketFlag( Integer companyCd, Integer salesNo, Integer cardTypeCd ) {
		if( companyCd == null || salesNo == null || cardTypeCd == null) return false;
		return this.cardReconciliationDao.getCourseTicketFlag( companyCd, salesNo, cardTypeCd );
	}

	/**
	 * チャージチケット取得
	 * @param companyCd
	 * @return
	 */
	public boolean getChargeTicketFlag( Integer companyCd, Integer salesNo, Integer cardTypeCd ) {
		if( companyCd == null || salesNo == null || cardTypeCd == null) return false;
		return this.cardReconciliationDao.getChargeTicketFlag( companyCd, salesNo, cardTypeCd );
	}

//	/**
//	 * 消込リスト取得
//	 */
//	public List<CardReconciliationDto> getReconciliationDtoList( Integer companyCd ){
//
//		//リスト取得
//		List<CardReconciliationDto> crDtoList = this.cardReconciliationDao.selectByCompanyIdList( companyCd );
//
//		return crDtoList;
//	}


	/**
	 * 消込件数取得
	 * @param companyCd
	 * @return
	 */
	public int getReconciliationCnt( final Hmma021E1Page page, Integer companyCd ){

		int num = 0;
		Integer rf = 0;
		Integer sd = 0;
		if( page.reconSearchFlg != null ) {
			rf = Integer.parseInt(page.reconSearchFlg);
		}
		if( page.schSalesDivision != null ) {
			sd = Integer.parseInt(page.schSalesDivision);
		}

				Timestamp pDateEnd = null;
				if (page.paymentDateEnd != null) pDateEnd = GrDate.addDate( page.paymentDateEnd, 1);
				num = this.cardReconciliationDao.selectByCompanyCdCnt(
						companyCd,
						page.schOfficeCd,
						page.paymentDateSta,
						pDateEnd,
						page.cardCorpName,
						rf,
						sd,
						page.kaiinNo,
						page.kyaNameCond,
						page.listDateRD,
						(page.dispCntFrom-1),
						(page.dispCntTo-page.dispCntFrom+1)
				);
		return num;
	}

	/**
	 * カード会社名リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getCardCorpNameList(final Integer companyCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//リスト取得
		List<CardTypeDto> cardTypeDtoList = this.cardTypeDao.selectByCompanyCd( companyCd );
		 for(CardTypeDto cardTypeDto : (List<CardTypeDto>) cardTypeDtoList) {
				final FormListDto fldto = new FormListDto(cardTypeDto.getCardName(), (cardTypeDto.getCardTypeCd()).toString());
	    		formList.add(fldto);
		 }

		return formList;
	}

	/**
	 * 消込処理リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getReconciliationItemList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//消込処理リスト取得
		FormListDto fldto = new FormListDto(Hmma021E1Logic.RECONCILIATION_YET , "1");
   		formList.add(fldto);
		fldto = new FormListDto(Hmma021E1Logic.RECONCILIATION_COMPLETION , "2");
   		formList.add(fldto);

		return formList;
	}

	/**
	 * 店舗リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getOfficeList(final Integer companyCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//店舗リスト取得
		List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd( companyCd );
		 for(OfficeDto officeDto : (List<OfficeDto>) officeDtoList) {
				final FormListDto fldto = new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfficeCd().toString());
	    		formList.add(fldto);
		 }

		return formList;
	}

	/**
	 * 売上区分処理リスト取得
	 * @return
	 */
	public List<FormListDto> getSalesDivisionItemList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//消込処理リスト取得
		FormListDto fldto = new FormListDto(Hmma021E1Logic.SALES_DIVISION_TECH , "1");
   		formList.add(fldto);
		fldto = new FormListDto(Hmma021E1Logic.SALES_DIVISION_SHOP , "2");
   		formList.add(fldto);
		fldto = new FormListDto(Hmma021E1Logic.SALES_DIVISION_COURSE , "3");
   		formList.add(fldto);
		fldto = new FormListDto(Hmma021E1Logic.SALES_DIVISION_CHARGE , "4");
   		formList.add(fldto);

		//TODO
		return formList;
	}

	/**
	 * 合計（支払額）
	 * @param companyCd
	 * @return
	 */
	public Integer getSumPaidAmount(
			final Hmma021E1Page page, Integer companyCd ) {
		Integer sum = 0;
		Integer rf = 0;
		Integer sd = 0;
		if( page.reconSearchFlg != null ) {
			rf = Integer.parseInt(page.reconSearchFlg);
		}
		if( page.schSalesDivision != null ) {
			sd = Integer.parseInt(page.schSalesDivision);
		}

		Timestamp pDateEnd = null;
		if (page.paymentDateEnd != null) pDateEnd = GrDate.addDate( page.paymentDateEnd, 1);
		sum = this.cardReconciliationDao.getSumPaidAmount(
				companyCd,
				page.schOfficeCd,
				page.paymentDateSta,
				pDateEnd,
				page.cardCorpName,
				rf,
				sd,
				page.kyaNameCond,
				page.kaiinNo,
				page.listDateRD,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1)
		);
		return sum;
	}

	/**
	 * 合計（入金額）
	 * @param companyCd
	 * @return
	 */
	public Integer getSumDepositAmount(
			final Hmma021E1Page page, Integer companyCd ) {
		Integer sum = 0;
		Integer rf = 0;
		Integer sd = 0;
		if( page.reconSearchFlg != null ) {
			rf = Integer.parseInt(page.reconSearchFlg);
		}
		if( page.schSalesDivision != null ) {
			sd = Integer.parseInt(page.schSalesDivision);
		}

		Timestamp pDateEnd = null;
		if (page.paymentDateEnd != null) pDateEnd = GrDate.addDate( page.paymentDateEnd, 1);
		sum = this.cardReconciliationDao.getSumDepositAmount(
				companyCd,
				page.schOfficeCd,
				page.paymentDateSta,
				pDateEnd,
				page.cardCorpName,
				rf,
				sd,
				page.kyaNameCond,
				page.kaiinNo,
				page.listDateRD,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1)
		);
		return sum;
	}

	/**
	 * ページあたりの表示リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<CardReconciliationDto> selectListsBySkey(final Hmma021E1Page page, Integer companyCd ) {

		Integer rf = 0;
		Integer sd = 0;
		if( page.reconSearchFlg != null ) {
			rf = Integer.parseInt(page.reconSearchFlg);
		}
		if( page.schSalesDivision != null ) {
			sd = Integer.parseInt(page.schSalesDivision);
		}

			Timestamp pDateEnd = null;
			if (page.paymentDateEnd != null) pDateEnd = GrDate.addDate( page.paymentDateEnd, 1);
			return this.cardReconciliationDao.selectListsBySkey(
					companyCd,
					page.schOfficeCd,
					page.paymentDateSta,
					pDateEnd,
					page.cardCorpName,
					rf,
					sd,
					page.kaiinNo,
					page.kyaNameCond,
					page.listDateRD,
					page.sortType021E1,
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * CSV出力用リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<CardReconciliationForExportDto> selectListsBySkeyForExport(final Hmma021E1Page page, Integer companyCd ) {

		Integer rf = 0;
		Integer sd = 0;
		if( page.reconSearchFlg != null ) {
			rf = Integer.parseInt(page.reconSearchFlg);
		}
		if( page.schSalesDivision != null ) {
			sd = Integer.parseInt(page.schSalesDivision);
		}

			Timestamp pDateEnd = null;
			if (page.paymentDateEnd != null) pDateEnd = GrDate.addDate( page.paymentDateEnd, 1);
			return this.cardReconciliationDao.selectListsBySkeyForExport(
					companyCd,
					page.schOfficeCd,
					page.paymentDateSta,
					pDateEnd,
					page.cardCorpName,
					rf,
					sd,
					page.kaiinNo,
					page.kyaNameCond,
					page.listDateRD,
					page.sortType021E1);
	}

	/**
	 * 消込日付 一括設定
	 * @param
	 * @return
	 */
	public void setBundleDate(Timestamp bundleDate, final List<CardReconciliationDto> crItems){

        for(CardReconciliationDto crDto : (List<CardReconciliationDto>) crItems){
        	//設定チェックありの収集
        	if(true == crDto.isSetChk()){
        		crDto.setReconciliationDate(bundleDate);

        	}
        }
	}

	/**
	 * 更新
	 * @param
	 * @return
	 */
	public int submitCardReconciliation(final List<CardReconciliationDto> crItems){

		int cnt = 0;
		int rcCnt = 0;
		int ret = 0;
        for(CardReconciliationDto crDto : (List<CardReconciliationDto>) crItems){
			//支払額がnullの時は0を設定
			if(crDto.getDepositAmount() == null) {
				crDto.setDepositAmount(0);
			}
        	//消込日付が入力されていれば消込と判断
   			if( crDto.getReconciliationDate() != null ) {
   				crDto.setReconciliationFlag(true);
   			}else{									//消込日付入力されていない
   				if(crDto.getDepositAmount() != 0) { 	//入金額が入力されている
   					if(rcCnt==0) {
   						rcCnt ++;
   	   					//メッセージを表示 「消込処理日が入力されていないため、更新されないデータがありました。」
   	   					List<Object> olist = new ArrayList<Object>();
   	   					olist.add(rcCnt);
   	   					FacesMessageUtil.addInfoMessage("Iapp1218", olist.toArray());
   					}
   				}
   			}
        	//消込キャンセルがチェックされていれば消込解除と判断
   			if( crDto.isCancelFlag() == true ) {
   				crDto.setReconciliationFlag(false);
   			}

        	//更新
       		try{
       			//DB Update
       			if (crDto.isImportReceivableFlg()) {
       				// インポート売掛金に対してのクレジット精算の場合
       				this.cardReconciliationDao.updateHirePurchaseImportCardReconciliation(crDto);
       			} else {
           			this.cardReconciliationDao.update(crDto);
       			}
       			cnt++;
       		}catch (NotSingleRowUpdatedRuntimeException e){
    			//排他エラー
    			cnt = 0;	//初期化
    			List<Object> olist = new ArrayList<Object>();
    			olist.add("[レシート番号=" + crDto.getOfficeCd() +
    										 "-" + crDto.getCrTermId() +
    										 "-" + crDto.getSalesNo() +
    										 "]");
    			throw new SRuntimeException("Wapp0007", olist.toArray());
       		}
        }

        //メッセージの優先表示および択一表示
        //TODOもうすこしなんとか・・
        if(rcCnt != 0) {		//消込あり
        	ret = -1;
        }else{
        	ret = cnt;
        }

		return ret;
	}



	/**
	 * PDFファイルの作成
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(
			String haUserName,
			String tmpFolder,
			String title ,
			Integer sumPaidAmount,
			Integer sumDepositAmount,
			List<CardReconciliationForExportDto> crItems
			) throws Exception{

		//A4横で指定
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
        PdfPTable htablE1 = new PdfPTable(2);
        int htablE1_width[] = {30,70};
        htablE1.setWidths(htablE1_width);
        //表紙タイトル
        PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n", font_title));
        htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htCell1.setVerticalAlignment(Element.ALIGN_CENTER);
        htCell1.setColspan(2);
        htCell1.setBorderColor(new Color(255, 255, 255));
        htablE1.addCell(htCell1);
		//作成日
        PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
        hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htablE1.addCell(hcell1);
        PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrDate.getSysDateTimeStr("yyyy/MM/dd"), font_m15));
        htablE1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htablE1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( haUserName ), font_m15));
        htablE1.addCell(hcell4);
		//表の幅
        htablE1.setTotalWidth(700f);


        //rowStart - 書き始める0から始まる行目
        //rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
        //xPos - 書かれるテーブルの左上の x 座標
        //yPos - 書かれるテーブルの左上の y 座標
        htablE1.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());

        doc.resetPageCount();
        //改ページ
        doc.newPage();


        //合計
        PdfPTable sumTable = new PdfPTable(4);
        int table_width4[] = {8,28,28,28};
        sumTable.setWidths(table_width4);
        Color titleColor = new Color(255,204,153);
        sumTable.setHeaderRows(1);

		//１Rowが１行ではないのでこれらの変数でコントロールする
		//備考と売上区分の行数がデータに依存する
        int tableRow = 2;
		int wkTblRow = 2;
		int svTblRow = 0;
		boolean npFlg = false;

        //見出し
        PdfPCell sum1Cell = new PdfPCell(new Phrase( "", font_gm));
        sum1Cell.setBackgroundColor(titleColor);
        sum1Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sumTable.addCell(sum1Cell);
        PdfPCell sum2Cell = new PdfPCell(new Phrase( "支払い金額", font_gm));
        sum2Cell.setBackgroundColor(titleColor);
        sum2Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sumTable.addCell(sum2Cell);
        PdfPCell sum3Cell = new PdfPCell(new Phrase( "入金額", font_gm));
        sum3Cell.setBackgroundColor(titleColor);
        sum3Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sumTable.addCell(sum3Cell);
        PdfPCell sum4Cell = new PdfPCell(new Phrase( "未入金額", font_gm));
        sum4Cell.setBackgroundColor(titleColor);
        sum4Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sumTable.addCell(sum4Cell);
        //合計値
        PdfPCell sum5Cell = new PdfPCell(new Phrase( "合計", font_gm));
        sum5Cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sumTable.addCell(sum5Cell);
        PdfPCell sum6Cell = new PdfPCell(new Phrase(exObject1.format(sumPaidAmount) + "円", font_gm));
        sum6Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        sumTable.addCell(sum6Cell);
        PdfPCell sum7Cell = new PdfPCell(new Phrase(exObject1.format(sumDepositAmount) + "円", font_gm));
        sum7Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        sumTable.addCell(sum7Cell);
        Integer zSum = sumPaidAmount - sumDepositAmount;
        PdfPCell sum8Cell = new PdfPCell(new Phrase(exObject1.format(zSum) + "円", font_gm));
        sum8Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        sumTable.addCell(sum8Cell);
		//表の幅
        sumTable.setTotalWidth(700f);
		//表の表示
        sumTable.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());
        //改ページ
//        doc.newPage();


        //クレジットカード消込データ
		//表の出力
        int gCnt;	//データの行数
        int pageCnt = 0;
        PdfPTable table = new PdfPTable(10);
        int table_width10[] = {28,17,17,24,16,28,28,16,28,18};
        table.setWidths(table_width10);
        table.setHeaderRows(1);

        PdfPCell dCell = new PdfPCell(new Phrase( "顧客名", font_gm));
        dCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        dCell.setBackgroundColor(titleColor);
        table.addCell(dCell);
        PdfPCell hCell = new PdfPCell(new Phrase("レシート番号", font_gm));
        hCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        hCell.setBackgroundColor(titleColor);
        table.addCell(hCell);
        PdfPCell fCell = new PdfPCell(new Phrase("カード支払日", font_gm));
        fCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        fCell.setBackgroundColor(titleColor);
        table.addCell(fCell);
        PdfPCell rCell = new PdfPCell(new Phrase("売上区分\n店舗\nレジ担当", font_gm));
        rCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        rCell.setBackgroundColor(titleColor);
        table.addCell(rCell);
        PdfPCell kCell = new PdfPCell(new Phrase("カード会社", font_gm));
        kCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        kCell.setBackgroundColor(titleColor);
        table.addCell(kCell);
        PdfPCell tCell = new PdfPCell(new Phrase("支払金額", font_gm));
        tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        tCell.setBackgroundColor(titleColor);
        table.addCell(tCell);
        PdfPCell zCell = new PdfPCell(new Phrase( "入金額\n残高", font_gm));
        zCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        zCell.setBackgroundColor(titleColor);
        table.addCell(zCell);
        PdfPCell sCell = new PdfPCell(new Phrase( "消込処理日", font_gm));
        sCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        sCell.setBackgroundColor(titleColor);
        table.addCell(sCell);
        PdfPCell nCell = new PdfPCell(new Phrase( "備考", font_gm));
        nCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        nCell.setBackgroundColor(titleColor);
        table.addCell(nCell);
        PdfPCell oCell = new PdfPCell(new Phrase( "作業者", font_gm));
        oCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        oCell.setBackgroundColor(titleColor);
        table.addCell(oCell);

		//表の幅
        table.setTotalWidth(700f);

		//テーブル内データ作成
		for( CardReconciliationForExportDto crDto : (List<CardReconciliationForExportDto>) crItems ){
			this.divRow = 0;
			if(pageCnt == 0) {
				gCnt = 40;		//１ページ目で合計が表示されてたら、４行分調整
			} else {
				gCnt = 44;
			}

			//会員番号＋顧客名
            PdfPCell cell1 = new PdfPCell(new Phrase(GrStr.trim(crDto.getKaiinNo())+"\n"+GrStr.trim(crDto.getKyaName()), font_gm));
            cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
			//レシート番号
            PdfPCell cell2 = new PdfPCell(new Phrase(crDto.getOfficeCd().toString() + "-" +
            											crDto.getCrTermId().toString() + "-" +
            											crDto.getSalesNo().toString(), font_gm));
            cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
			//カード支払日
            String pdfDate=null;
            pdfDate = this.timestampToDate(crDto.getPaidDate());
            PdfPCell cell3 = new PdfPCell(new Phrase(GrStr.trim(pdfDate), font_gm));
            cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
			//売上区分/店舗/レジ担当者
            String salesDiv = null;
            salesDiv = salesDivisionToString( crDto );
            String shopName = crDto.getOfName();
            if( shopName == null ) shopName = "該当店舗名なし";							//CompanyCdとOfficeCdで店舗名が返らない事があるのか？null表示防止
            PdfPCell cell4 = new PdfPCell(new Phrase(GrStr.trim(salesDiv)+GrStr.trim(shopName)+"\n"+GrStr.trim(crDto.getShopOperator()), font_gm));
            cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
			//カード会社
            String cardName = crDto.getCardName();
            PdfPCell cell5 = new PdfPCell(new Phrase(GrStr.trim(cardName), font_gm));
            cell5.setHorizontalAlignment(Element.ALIGN_LEFT);
			//支払金額
    		PdfPCell cell6 = new PdfPCell(new Phrase(exObject1.format( crDto.getPaidAmount() ) + "円" , font_gm));
            cell6.setHorizontalAlignment(Element.ALIGN_RIGHT);
			//入金額/残高
            Integer wk=0;
            wk =crDto.getPaidAmount()-crDto.getDepositAmount();
    		PdfPCell cell7 = new PdfPCell(new Phrase(exObject1.format( crDto.getDepositAmount()) +  "円" +"\n"+exObject1.format(wk) + "円" , font_gm));
            cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
			//消込処理日
            pdfDate=null;
            if(crDto.getReconciliationFlag() == false) { 						//未消込なら処理日は表示しない
            	pdfDate = null;
            } else {
            	pdfDate = this.timestampToDate(crDto.getReconciliationDate());	//消込済の時だけ日付を取得
            	pdfDate = pdfDate + "\n消込済み";
            }
            PdfPCell cell8 = new PdfPCell(new Phrase(GrStr.trim(pdfDate), font_gm));
            cell8.setHorizontalAlignment(Element.ALIGN_LEFT);
			//備考
            String note = null;
            note = crDto.getNote();
            Integer noteCrCnt = 0;
            if( note != null ) {
            	noteCrCnt = cntCrNote(note);
            }
            PdfPCell cell9 = new PdfPCell(new Phrase(GrStr.trim(note), font_gm));
            cell9.setHorizontalAlignment(Element.ALIGN_LEFT);
			//作業者
            PdfPCell cell10 = new PdfPCell(new Phrase(GrStr.trim(crDto.getUpdUser()), font_gm));
            cell10.setHorizontalAlignment(Element.ALIGN_LEFT);

			//改ページ処理
            if(svTblRow!=0) {
               	npFlg = false;
               	tableRow = svTblRow;
               	svTblRow = 0;
            }
            if(noteCrCnt > 2 || this.divRow > 2) {
	            if(this.divRow >= noteCrCnt) {
	            	wkTblRow = this.divRow;
	            } else {
	            	wkTblRow = noteCrCnt;
	            }
            } else {
            	wkTblRow = 2;
            }

            if(wkTblRow + tableRow > gCnt) {
            	npFlg = true;
            } else {
                table.addCell(cell1);
                table.addCell(cell2);
                table.addCell(cell3);
                table.addCell(cell4);
                table.addCell(cell5);
                table.addCell(cell6);
                table.addCell(cell7);
                table.addCell(cell8);
                table.addCell(cell9);
                table.addCell(cell10);
                tableRow += wkTblRow;
                wkTblRow = 0;
            }

            if( npFlg ) {
				//表の表示
            	if( pageCnt == 0 ) {
            		table.writeSelectedRows(0, -1, 50, 470, pdfwriter.getDirectContent());
            	} else {
            		table.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());
            	}
            	//改ページ
				doc.newPage();
				table.deleteBodyRows();

				//セルを追加
                table.addCell(cell1);
                table.addCell(cell2);
                table.addCell(cell3);
                table.addCell(cell4);
                table.addCell(cell5);
                table.addCell(cell6);
                table.addCell(cell7);
                table.addCell(cell8);
                table.addCell(cell9);
                table.addCell(cell10);
                svTblRow = wkTblRow;
                tableRow += wkTblRow;
                wkTblRow = 0;
            	pageCnt ++;
			}

		}

   		//表の表示
		table.writeSelectedRows(0, -1, 50, 523, pdfwriter.getDirectContent());

        doc.close();

        return dir;
	}

	private String timestampToDate( Timestamp time )throws ParseException{

		if( time == null ){
			return null;
		}
		return GrDate.timestampToStr(time, "yyyy/MM/dd");
	}


	/**
	 * 売上区分文字列取得
	 * @return
	 */
	public String salesDivisionToString(CardReconciliationDto crDto) {

		Integer count=2;	//店舗名とレジ担当者の2行を追加
		String ret = null;

		if( crDto == null ) {
			return null;
		}

		boolean tf = crDto.getTechnicFlag();
		boolean ss = crDto.getStoreSalesFlag();
		boolean cot = crDto.getCourseTicketFlag();
		boolean cht = crDto.getChargeTicketFlag();

		StringBuffer str = new StringBuffer();
		if(tf){
			count ++;
			str.append("通常技術\n");
		}
		if(ss){
			count ++;
			str.append("店販\n");
		}
		if(cot){
			count ++;
			str.append("コースチケット\n");
		}
		if(cht){
			count ++;
			str.append("チャージチケット\n");
		}
		ret = str.toString();
		this.divRow = count;

		return ret;

	}

	private Integer cntCrNote(String note) {

		if(note == null) return null;

		String s1 = note;
		String s2 = s1.replaceAll("[\n]", "");

		int i = s1.length() - s2.length();
		return i;
	}




}
