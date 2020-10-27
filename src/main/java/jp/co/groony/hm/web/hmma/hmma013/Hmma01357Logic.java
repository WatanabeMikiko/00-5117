/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;

import javax.faces.context.FacesContext;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqCrossTotalDao;
import jp.co.groony.hm.dao.EnqOneqAnsitemDao;
import jp.co.groony.hm.dto.EnqCrossTotalDto;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqSimpleTotalDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;



/**
 * アンケート集計PDFの作成
 * @author ikemoto
 *
 */
public class Hmma01357Logic extends Hmma013Logic {

	/**
	 * アンケート集計ロジック
	 */
	public EnqTotalChartLogic enqTotalChartLogic;

	/**
	 * アンケートクロス集計TBL DAO
	 */
	public EnqCrossTotalDao enqCrossTotalDao;

	/**
	 * アンケート回答TBL DAO
	 */
	public EnqOneqAnsitemDao enqOneqAnsitemDao;

	/**
	 * フリー回答の一覧 DAO
	 */
	public TextAnswerListDao textAnswerListDao;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 画像ファイルとPDFの出力比
	 */
	private float imgRate = 64.0f / 96.0f;

	/**
	 * ゴシック25pt(太字)
	 */
    private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
    private Font font_header;
	/**
	 * ゴシック8pt
	 */
    private Font font_g8;
	/**
	 * 明朝8pt
	 */
    private Font font_m8;

	/**
	 * ゴシック15pt
	 */
    private Font font_g15;
	/**
	 * 明朝15pt
	 */
    private Font font_m15;

// 20100330 Hamada Add Start
    /**
     *  複数選択棒グラフの高さ
     */
    private Integer customHeight = 600;

    /**
     *  グラフの高さ（基準値）
     */
    private Integer baseHeight = 400;
// 20100330 Hamada Add End

//	/**
//	 * ファイル出力フラグ
//	 */
//	public boolean blnOutPut;

	/**
	 * PDFファイルの作成
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public String createPdf(final Hmma01357Page page) throws Exception{


		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + page.tmpFolder;

        //出力用のStreamをインスタンス化
        ByteArrayOutputStream byteout = new ByteArrayOutputStream();

//		//ディレクトリの作成
//		GrFile.makeDirectory(dir);

//        PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "enq_total.pdf"));

        PdfWriter pdfwriter = PdfWriter.getInstance(doc, byteout);

		// pdfをブラウザに表示する時に1ページを全体表示するようにパラメーター指定
        pdfwriter.setViewerPreferences(PdfWriter.PageLayoutSinglePage);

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

        //文章の出力を開始。
        doc.open();



        //ヘッダーの設定
        HeaderFooter header = new HeaderFooter(
            new Phrase(page.etoTitle, font_header), false);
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
        PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(page.etoTitle) + "\n\n\n\n\n\n\n\n\n\n", font_title));
        htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htCell1.setColspan(2);
        htCell1.setBorderColor(new Color(255, 255, 255));
        htable1.addCell(htCell1);
		//作成日
        PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
        hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell1);
        PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrStr.trim(GrDate.timestampToStr(page.etoCreateDate, "yyyy/MM/dd")) , font_m15));
        htable1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim(page.etoCreator), font_m15));
        htable1.addCell(hcell4);
		//表の幅
        htable1.setTotalWidth(500f);
        //rowStart - 書き始める0から始まる行目
        //rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
        //xPos - 書かれるテーブルの左上の x 座標
        //yPos - 書かれるテーブルの左上の y 座標
        htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());

        doc.resetPageCount();
        doc.newPage();

		//選択された設問の単純集計
		for(EnqQuestionTotalDto totalDto : (List<EnqQuestionTotalDto>) page.simpleEnqqItems){
			if (totalDto.isCheckFlg()) {
				this.simpleTotal(totalDto, page, doc, pdfwriter);
			}
		}

		//選択された設問のクロス集計
		for(EnqQuestionTotalDto totalDto : (List<EnqQuestionTotalDto>) page.crossEnqqItems){
			if (totalDto.isCheckFlg()) {
                //年齢
                if (totalDto.isEnqQageFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_GENERATION_KBN,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_GENERATION_KBN,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_GENERATION_KBN,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
                //性別
                if (totalDto.isEnqQsexFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_SEX_CD,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_SEX_CD,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_SEX_CD,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
                //職業
                if (totalDto.isEnqQjobFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_JOB_CD,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_JOB_CD,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_JOB_CD,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
                //都道府県
                if (totalDto.isEnqQaddFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_AREA_CD,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_AREA_CD,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_AREA_CD,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
                //年収
                if (totalDto.isEnqQincomeFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_INCOME_KBN,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_INCOME_KBN,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_INCOME_KBN,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
                //家族構成
                if (totalDto.isEnqQfamilyFlg()) {
                	// 20100329 Hamada Add Start
                	if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE) ) {
                    	this.crossTotalCircle(totalDto, HmConst.HCD_FAMILY_STRUCT,  page, doc, pdfwriter);
                	} else {
                    	this.crossTotal(totalDto, HmConst.HCD_FAMILY_STRUCT,  page, doc, pdfwriter);
                	}
                	// this.crossTotal(totalDto, HmConst.HCD_FAMILY_STRUCT,  page, doc, pdfwriter);
                	// 20100329 Hamada Add End
                }
			}
		}

		//フリー回答一覧
		for(EnqQuestionTotalDto totalDto : (List<EnqQuestionTotalDto>) page.freeEnqqItems){
			if (totalDto.isCheckFlg()) {
            	this.freeAnswerList(totalDto, page, doc, pdfwriter);
			}
		}

        doc.close();

        	// ブラウザへのデータを送信
        	//(出力するコンテキストタイプにPDFを指定)。
        	response.setContentType("application/pdf");
        	response.setContentLength(byteout.size());
        	OutputStream out = response.getOutputStream();
        	out.write(byteout.toByteArray());
        	out.close();
        	// レスポンス出力が完了したことを通知する
        	final FacesContext context = FacesContext.getCurrentInstance();
        	context.responseComplete();

    		String folderPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + page.tmpFolder;

    		GrFile.del(folderPath);

        return dir;
	}

    /**
     * 単純集計の出力
     *
     * @param page
     * @param doc
     * @param pdfwriter
     * @throws Exception
     */
	private void simpleTotal(EnqQuestionTotalDto totalDto, final Hmma01357Page page,
			Document doc, PdfWriter pdfwriter) throws Exception {

			String title = totalDto.getEnqqText();
			//チャート画像の生成
// 20100329 Hamada Add Start
			String chartImgPath = "";
			if (totalDto.getEnqqKbn().equals(HmConst.ENQQ_QKBN_ONE)) {
				enqTotalChartLogic.setChartHeight(baseHeight);
				// タイトルの文字が切れたため微調整
				enqTotalChartLogic.setChartWidth(710);
				chartImgPath =
					enqTotalChartLogic.createSimpleChartCircleJpeg(page.getHansokuUserDto().getCompanyCd(),
							totalDto.getEnqqNo(), title, page.tmpFolder, false);

			} else {
				enqTotalChartLogic.setChartHeight(customHeight);
				// タイトルの文字が切れたため微調整
				enqTotalChartLogic.setChartWidth(710);
				chartImgPath =
					enqTotalChartLogic.createSimpleChartJpeg(page.getHansokuUserDto().getCompanyCd(),
							totalDto.getEnqqNo(), title, page.tmpFolder, false);
			}

//			String chartImgPath =
//				enqTotalChartLogic.createSimpleChartJpeg(page.getHansokuUserDto().getCompanyCd(),
//						totalDto.getEnqqNo(), title, page.tmpFolder, false);

// 20100329 Hamada Add End







			//チャート画像の出力
            Image chartImg = Image.getInstance(chartImgPath);
            chartImg.scalePercent(this.imgRate*100f);
            chartImg.setAlignment(Element.ALIGN_MIDDLE);
            chartImg.setAbsolutePosition(60, doc.top()-enqTotalChartLogic.getChartHeight()/1.4f);
            doc.add(chartImg);
//            GrFile.del(chartImgPath);
			//表データの取得
            List<EnqSimpleTotalDto> dtoList = enqTotalChartLogic.getSimpleData(
            		page.getHansokuUserDto().getCompanyCd(), totalDto.getEnqqNo());
			//表の出力
            PdfPTable table = new PdfPTable(3);
            int table_width[] = {60,20,20};
            table.setWidths(table_width);
            Color titleColor = new Color(255,204,153);
            table.setHeaderRows(1);


            PdfPCell tCell = new PdfPCell(new Phrase(title, font_g8));
            tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            tCell.setBackgroundColor(titleColor);
            table.addCell(tCell);
            PdfPCell cCell = new PdfPCell(new Phrase("カウント", font_g8));
            cCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cCell.setBackgroundColor(titleColor);
            table.addCell(cCell);
            PdfPCell pCell = new PdfPCell(new Phrase("％", font_g8));
            pCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pCell.setBackgroundColor(titleColor);
            table.addCell(pCell);
            NumberFormat exObject1 = NumberFormat.getNumberInstance();
            NumberFormat exObject2 = NumberFormat.getPercentInstance();
            //横幅最大文字数と合計の取得
            BigDecimal sum = new BigDecimal(0);
    		for(EnqSimpleTotalDto totalDataDto : (List<EnqSimpleTotalDto>) dtoList){
                //合計
                sum = sum.add(totalDataDto.getTotalCnt());
    		}
    		//表の幅
            table.setTotalWidth(500f);

    		boolean newPageFlg = false;
    		int pageCnt = 1;
    		int tableRow = 0;
    		//テーブル
    		for(EnqSimpleTotalDto totalDataDto : (List<EnqSimpleTotalDto>) dtoList){
    			tableRow++;
    			//回答項目名
                PdfPCell cell1 = new PdfPCell(new Phrase(totalDataDto.getAitemText(), font_g8));
                table.addCell(cell1);
    			//カウント
                PdfPCell cell_sum1 = new PdfPCell(new Phrase(exObject1.format(totalDataDto.getTotalCnt()), font_m8));
                cell_sum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum1);
    			//％
                PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject2.format(totalDataDto.getTotalRate()/100f), font_m8));
                cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                table.addCell(cell_sum2);
                //改ページ処理
                //グラフを表示した1ページ目は16行で改ページ
                if (pageCnt == 1) {
                	if (tableRow >= 16) {
                		//表の表示
                        table.writeSelectedRows(0, -1, 45, 330, pdfwriter.getDirectContent());
                        doc.newPage();
                        //テーブルのクリア
                        table.deleteBodyRows();
                        newPageFlg = true;
                        tableRow = 0;
                        pageCnt++;
                	}
                } else {
                //グラフのない2ページ以降は48行で改ページ
                	if (tableRow >= 48) {
                		//表の表示
                        table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
                        doc.newPage();
                        //テーブルのクリア
                        table.deleteBodyRows();
                        newPageFlg = true;
                        tableRow = 0;
                        pageCnt++;
                	}
                }
    		}
    		//集計母数
			//回答項目名
            PdfPCell cell1 = new PdfPCell(new Phrase("集計母数", font_g8));
            cell1.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell1);
			//カウント
            PdfPCell cell_sum1 = new PdfPCell(new Phrase(exObject1.format(sum), font_m8));
            cell_sum1.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum1);
			//％
            PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject2.format(1f), font_m8));
            cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(cell_sum2);

            if (newPageFlg) {
           		//表の表示
                table.writeSelectedRows(0, -1, 45, 770, pdfwriter.getDirectContent());
            } else {
           		//表の表示
                table.writeSelectedRows(0, -1, 45, 330, pdfwriter.getDirectContent());
            }
            doc.newPage();
	}

	/**
	 * クロス集計の出力
	 *
	 * @param totalDto
	 * @param enqBitemKbn
	 * @param page
	 * @param doc
	 * @param pdfwriter
	 * @throws Exception
	 */
	private void crossTotal(EnqQuestionTotalDto totalDto, String enqBitemKbn, final Hmma01357Page page,
			Document doc, PdfWriter pdfwriter) throws Exception {

			String title = totalDto.getEnqqText();

			//チャート画像の生成
			enqTotalChartLogic.setChartHeight(baseHeight);
			// タイトルの文字が切れたため微調整
			enqTotalChartLogic.setChartWidth(710);
			String chartImgPath =
				enqTotalChartLogic.createCrossChartJpeg(page.getHansokuUserDto().getCompanyCd(),
						totalDto.getEnqqNo(), enqBitemKbn, title, page.tmpFolder, false);

			//チャート画像の出力
            Image chartImg = Image.getInstance(chartImgPath);
            chartImg.scalePercent(this.imgRate*100f);
            chartImg.setAlignment(Element.ALIGN_MIDDLE);
			//都道府県別、職業の場合は表示位置の変更
            if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)) {
            	chartImg.setAbsolutePosition(60, doc.top()-enqTotalChartLogic.getChartHeight()/0.68f);
            } else {
            	chartImg.setAbsolutePosition(60, doc.top()-enqTotalChartLogic.getChartHeight()/1.4f);
            }
            doc.add(chartImg);

//            GrFile.del(chartImgPath);

			//クロス集計で都道府県別、職業の場合は改ページ
            if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)
            		|| HmConst.HCD_JOB_CD.equals(enqBitemKbn)) {
            	doc.newPage();
            }

            //表の出力
            //回答凡例
            List<EnqOneqAnsitemDto> aItems = enqOneqAnsitemDao.selByEnqqNo(page.getHansokuUserDto().getCompanyCd(), totalDto.getEnqqNo());
            PdfPTable table = new PdfPTable(aItems.size()+1);
            Color titleColor = new Color(255,204,153);
            table.setHeaderRows(1);
    		//表の表示
            table.setTotalWidth(500f);

            //基本項目名の出力
            String bItemNm = this.labelHelper.getLabelValue(enqBitemKbn);
            PdfPCell tCell = new PdfPCell(new Phrase(bItemNm, font_g8));
            tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            tCell.setBackgroundColor(titleColor);
            table.addCell(tCell);
            //回答凡例の出力
    		for(EnqOneqAnsitemDto aItemDto : (List<EnqOneqAnsitemDto>) aItems){
                tCell = new PdfPCell(new Phrase(aItemDto.getAitemText(), font_g8));
                tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tCell.setBackgroundColor(titleColor);
                table.addCell(tCell);
    		}

            NumberFormat exObject1 = NumberFormat.getNumberInstance();
            NumberFormat exObject2 = NumberFormat.getPercentInstance();
            //基本項目のリスト
			List<FormListDto> bItems;
			if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
				bItems = this.generationLogic.getFormList(page.getHansokuUserDto().getCompanyCd());
			}
			else {
				bItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
			}
			for(FormListDto fDto : (List<FormListDto>) bItems) {
    			//縦軸項目
                tCell = new PdfPCell(new Phrase(fDto.getLabel(), font_g8));
                tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tCell.setBackgroundColor(titleColor);
                table.addCell(tCell);

    			//基本項目ごとの集計結果
    			List<EnqCrossTotalDto> totalList = enqCrossTotalDao.selectTotal(
    					totalDto.getCompanyCd(), totalDto.getEnqqNo(), enqBitemKbn, fDto.getValue());
    			for(EnqCrossTotalDto ctDto : (List<EnqCrossTotalDto>) totalList){
        			//％
                    PdfPCell cell_sum2 = new PdfPCell(new Phrase(
                    		exObject2.format(ctDto.getTotalRate()/100f) + " (" + exObject1.format(ctDto.getTotalCnt()) + ")", font_m8));
                    cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum2);

    			}
    			//集計結果が無い場合は０を出力
    			if (totalList.size() == 0) {
    				for(int i = 0; i < aItems.size(); i++){
            			//％
                        PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject2.format(0f), font_m8));
                        cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum2);
    				}
    			}
    		}

       		//表の表示
    		if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)
            		|| HmConst.HCD_JOB_CD.equals(enqBitemKbn)) {
    			table.writeSelectedRows(0, -1, 45, 750, pdfwriter.getDirectContent());
    		} else {
    			table.writeSelectedRows(0, -1, 45, 330, pdfwriter.getDirectContent());
    		}
            doc.newPage();
	}

// 20100329 Hamada Add Start
	/**
	 * クロス集計の出力
	 *
	 * @param totalDto
	 * @param enqBitemKbn
	 * @param page
	 * @param doc
	 * @param pdfwriter
	 * @throws Exception
	 */
	private void crossTotalCircle(EnqQuestionTotalDto totalDto, String enqBitemKbn, final Hmma01357Page page,
			Document doc, PdfWriter pdfwriter) throws Exception {

			String title = totalDto.getEnqqText();

			//チャート画像の生成
			String chartImgPath = "";

			Integer loopCount = 0;

			List<FormListDto> bEqItems;
			if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
				bEqItems = this.generationLogic.getFormList(page.getHansokuUserDto().getCompanyCd());
			}
			else {
				bEqItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
			}
			for(FormListDto fDto : (List<FormListDto>) bEqItems) {
				enqTotalChartLogic.setChartHeight(baseHeight);
				// タイトルの文字が切れたため微調整
				enqTotalChartLogic.setChartWidth(710);
				chartImgPath =
					enqTotalChartLogic.createCrossChartCircleJpeg(page.getHansokuUserDto().getCompanyCd(),
							totalDto.getEnqqNo(), enqBitemKbn, title + "\n(" + this.labelHelper.getLabelValue(enqBitemKbn) + "別：" +  fDto.getLabel()  + ")" , page.tmpFolder, false, fDto.getValue());

				//チャート画像の出力
	            Image chartImg = Image.getInstance(chartImgPath);
	            chartImg.scalePercent(this.imgRate*100f);
	            chartImg.setAlignment(Element.ALIGN_MIDDLE);
				//都道府県別、職業の場合は表示位置の変更
//	            if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)) {
//	            	chartImg.setAbsolutePosition(30, doc.top()-enqTotalChartLogic.getChartHeight()/0.83f);
//	            } else {
//	            	chartImg.setAbsolutePosition(30, doc.top()-enqTotalChartLogic.getChartHeight()/1.4f);
//	            }


				//クロス集計で都道府県別、職業の場合は改ページ
//	            if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)
//	            		|| HmConst.HCD_JOB_CD.equals(enqBitemKbn)) {
//            		chartImg.setAbsolutePosition(30, doc.top()-enqTotalChartLogic.getChartHeight()/1.4f);
//            		doc.add(chartImg);
//	            	doc.newPage();
//	            } else {

	            	if (loopCount.equals(0)) {
	            		chartImg.setAbsolutePosition(60, doc.top()-enqTotalChartLogic.getChartHeight()/1.4f);
	            		doc.add(chartImg);
	            		loopCount++;
	            	} else {
	            		chartImg.setAbsolutePosition(60, enqTotalChartLogic.getChartHeight()/2);
	            		doc.add(chartImg);
	            		doc.newPage();
	            		loopCount = 0;
	            	}
//	            }

			}
            if ((HmConst.HCD_AREA_CD.equals(enqBitemKbn)
            		|| HmConst.HCD_JOB_CD.equals(enqBitemKbn))
            		&& (loopCount.equals(1))) {
				doc.newPage();
            }


            //表の出力
            //回答凡例
            List<EnqOneqAnsitemDto> aItems = enqOneqAnsitemDao.selByEnqqNo(page.getHansokuUserDto().getCompanyCd(), totalDto.getEnqqNo());
            PdfPTable table = new PdfPTable(aItems.size()+1);
            Color titleColor = new Color(255,204,153);
            table.setHeaderRows(1);
    		//表の表示
            table.setTotalWidth(500f);

            //基本項目名の出力
            String bItemNm = this.labelHelper.getLabelValue(enqBitemKbn);
            PdfPCell tCell = new PdfPCell(new Phrase(bItemNm, font_g8));
            tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            tCell.setBackgroundColor(titleColor);
            table.addCell(tCell);
            //回答凡例の出力
    		for(EnqOneqAnsitemDto aItemDto : (List<EnqOneqAnsitemDto>) aItems){
                tCell = new PdfPCell(new Phrase(aItemDto.getAitemText(), font_g8));
                tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tCell.setBackgroundColor(titleColor);
                table.addCell(tCell);
    		}

            NumberFormat exObject1 = NumberFormat.getNumberInstance();
            NumberFormat exObject2 = NumberFormat.getPercentInstance();
            //基本項目のリスト
			List<FormListDto> bItems;
			if (HmConst.HCD_GENERATION_KBN.equals(enqBitemKbn)) {
				bItems = this.generationLogic.getFormList(page.getHansokuUserDto().getCompanyCd());
			}
			else {
				bItems = this.hmCommonLogic.getFormList(null, enqBitemKbn);
			}
			for(FormListDto fDto : (List<FormListDto>) bItems) {
    			//縦軸項目
                tCell = new PdfPCell(new Phrase(fDto.getLabel(), font_g8));
                tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                tCell.setBackgroundColor(titleColor);
                table.addCell(tCell);

    			//基本項目ごとの集計結果
    			List<EnqCrossTotalDto> totalList = enqCrossTotalDao.selectTotal(
    					totalDto.getCompanyCd(), totalDto.getEnqqNo(), enqBitemKbn, fDto.getValue());
    			for(EnqCrossTotalDto ctDto : (List<EnqCrossTotalDto>) totalList){
        			//％
                    PdfPCell cell_sum2 = new PdfPCell(new Phrase(
                    		exObject2.format(ctDto.getTotalRate()/100f) + " (" + exObject1.format(ctDto.getTotalCnt()) + ")", font_m8));
                    cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table.addCell(cell_sum2);

    			}
    			//集計結果が無い場合は０を出力
    			if (totalList.size() == 0) {
    				for(int i = 0; i < aItems.size(); i++){
            			//％
                        PdfPCell cell_sum2 = new PdfPCell(new Phrase(exObject2.format(0f), font_m8));
                        cell_sum2.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        table.addCell(cell_sum2);
    				}
    			}
    		}

       		//表の表示
    		if (HmConst.HCD_AREA_CD.equals(enqBitemKbn)
            		|| HmConst.HCD_JOB_CD.equals(enqBitemKbn)) {
    			table.writeSelectedRows(0, -1, 45, 750, pdfwriter.getDirectContent());
    		} else {

    			if (loopCount.equals(0)) {
    				table.writeSelectedRows(0, -1, 45, 750, pdfwriter.getDirectContent());
    			} else {
    				table.writeSelectedRows(0, -1, 45, 330, pdfwriter.getDirectContent());
    			}
    		}
            doc.newPage();

	}
// 20100329 Hamada Add End



	/**
     * フリー回答一覧の出力
     *
     * @param page
     * @param doc
     * @param pdfwriter
     * @throws Exception
     */
	private void freeAnswerList(EnqQuestionTotalDto totalDto, final Hmma01357Page page,
			Document doc, PdfWriter pdfwriter) throws Exception {

			//表の出力
            PdfPTable table = new PdfPTable(2);
            int table_width[] = {30,70};
            table.setWidths(table_width);
            Color titleColor = new Color(255,204,153);
            table.setHeaderRows(2);
    		//表の幅
            table.setTotalWidth(500f);

            PdfPCell tCell = new PdfPCell(new Phrase(totalDto.getEnqqText(), font_g15));
            tCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            tCell.setBackgroundColor(titleColor);
            tCell.setColspan(2);
            table.addCell(tCell);
            PdfPCell cCell = new PdfPCell(new Phrase("基本設問", font_g8));
            cCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cCell.setBackgroundColor(titleColor);
            table.addCell(cCell);
            PdfPCell pCell = new PdfPCell(new Phrase("回答内容", font_g8));
            pCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pCell.setBackgroundColor(titleColor);
            table.addCell(pCell);
			//フリー回答一覧の取得
			List<TextAnswerListDto> ansList = textAnswerListDao.select(totalDto.getCompanyCd(), totalDto.getEnqqNo());
			for(TextAnswerListDto ansDto : (List<TextAnswerListDto>) ansList){

    			//基本設問
				String bText = "";
            	//基本設問フラグ（年齢）
				if (!GrStr.isBlank(ansDto.getRepAge())) {
					bText += "年齢： " + ansDto.getRepAge() + "\n";
				}
            	//基本設問フラグ（性別）
				if (!GrStr.isBlank(ansDto.getRepSex())) {
					bText += "性別： " + ansDto.getRepSex() + "\n";
				}
            	//基本設問フラグ（職業）
				if (!GrStr.isBlank(ansDto.getRepJob())) {
					bText += "職業： " + ansDto.getRepJob() + "\n";
				}
            	//基本設問フラグ（都道府県コード）
				if (!GrStr.isBlank(ansDto.getRepAddCd())) {
					bText += "都道府県： " + ansDto.getRepAddCd() + "\n";
				}
            	//基本設問フラグ（年収）
				if (!GrStr.isBlank(ansDto.getRepNensyu())) {
					bText += "年収： " + ansDto.getRepNensyu() + "\n";
				}
            	//基本設問フラグ（家族構成）
				if (!GrStr.isBlank(ansDto.getRepFamily())) {
					bText += "家族構成： " + ansDto.getRepFamily() + "\n";
				}
                PdfPCell cell1 = new PdfPCell(new Phrase(bText, font_m8));
                table.addCell(cell1);
    			//回答内容
                PdfPCell cell2 = new PdfPCell(new Phrase(ansDto.getRepFreeqAns(), font_m8));
                table.addCell(cell2);

                if (table.getTotalHeight() > 650) {
                	//超えた一行を削除
                	table.deleteLastRow();
                	table.writeSelectedRows(0, -1, 50, 750, pdfwriter.getDirectContent());
                	doc.newPage();
                    //テーブルのクリア
                    table.deleteBodyRows();
                    //消した一行を追加
                    table.addCell(cell1);
                    table.addCell(cell2);
                }
			}

       		//表の表示
            table.writeSelectedRows(0, -1, 50, 750, pdfwriter.getDirectContent());
            doc.newPage();

	}

}
