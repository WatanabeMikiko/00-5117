/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigDecimal;

import javax.faces.context.FacesContext;

import org.seasar.framework.exception.SRuntimeException;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * レシート表示設定 確認画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma09047Logic extends HmmaLogic {
	
	/**
	 * ショップロゴファイル名
	 */
	public String psmReceiptImageFileName;	

	/**
	 * ショップロゴ アップロードフラグ
	 */
	public boolean uplImageFileFlg;
	
	/**
	 * 店名
	 */
	public String psmReceiptTenNm;
	
	/**
	 * 電話番号
	 */
	public String psmReceiptTenTel;
	
	/**
	 * 住所
	 */
	public String psmReceiptTenAdd;
	
	/**
	 * ヘッダコメント
	 */
	public String psmReceiptHeader;
	
	/**
	 * フッタコメント
	 */
	public String psmReceiptTenFooter;
	/**
	 * レシート印刷設定－施術担当
	 */
	public String psmReceiptTanto;
	/**
	 * レシート印刷設定－レジ担当
	 */
	public String psmReceiptRegTanto;
	/**
	 * 柔整版カスタマイズフラグ
	 */
	public boolean isCustomizeNotKeizAndJyusei;
	
	public boolean isTaxIncluded;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * PDFへの出力
	 * @return
	 */
	public void exec(String psmReceiptImageFilePath){
		
        //出力用のStreamをインスタンス化
        ByteArrayOutputStream byteout = new ByteArrayOutputStream();
        
        //レシートサイズの横(57mm)
        float wakuX = mmToPx(57f);
        
        //レシートサイズの縦
        float wakuY;
        
        //印字幅(50mm)
        float printWidth = mmToPx(50f);
        
        //上余白(25mm)
        float yohakuTop = mmToPx(15f);
        
        //下余白(11mm)
        float yohakuBottom = mmToPx(12f);
        
        //左余白(3mm)
        float yohakuLeft = mmToPx(3f);
        
        //改行(3.5mm・文字サイズ9)
        float kaiGyou = mmToPx(3.5f);
        
        //改行大(5mm・文字サイズ13)
        float kaiGyouL = mmToPx(5f);

        //文字サイズ
        float fontSize = 6.2f;
        
        //文字サイズ大
        float fontSizeL = 10f;
        
        //詳細１
        String syousai1Str = "2011/01/01 24:00\r\n" +
        					 "番号 999-999-999999999\r\n" + 
        					 "\r\n" +
        					 "商品１\r\n" +
        					 "税込　\u00A5999　　　　　　　 1　　　　　　　\u00A51000\r\n" +
        					 "\r\n" +
        					 "小計　　　　　　 1　　　　　　　　　　　\u00A51000\r\n" +
        					 "（内税　　　　　　　　　　　　　　　　　\u00A51000\r\n" +
        					 "---------------------------------------------";
        
        //詳細２
        String syousai2Str = "合計　　　　　　　　　 \u00A51000";

        //詳細7
        String syousai7Str= "お預かり金　　　　　   \u00A51000";
        
        //詳細３
        String syousai3Str = "（現金　　　　　　　　　　　　　　　　　\u00A51000";
        
        //詳細４
        String syousai4Str = "お釣銭 　　　　　　　　　 \u00A50";
        
        //詳細５
        String syousai5Str = "（内消費税等　　　　　　　　　　　　　　　\u00A547\r\n" +
        					 "---------------------------------------------\r\n" +
        					 "支店 99　　 端末 99\r\n" +
        					 (!Boolean.parseBoolean(this.psmReceiptRegTanto) ? "" : "レジ レジ担当者\r\n") +
        					 (!Boolean.parseBoolean(this.psmReceiptTanto) ? "\r\n\r\n" : "担当 担当者\r\n\r\n") +
        					 (this.isCustomizeNotKeizAndJyusei ? "" : "　お買い上げ明細は上記のとおりです。\r\n");

        String 	syousai6Str	="本体価格(税抜)　　　　　　　　　　　　　　\u00A525";

    	try{
    		//使用フォント
    		Font receiptFont = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
    		receiptFont.setSize(fontSize);
    		
    		//使用フォント（大）
    		Font receiptFontL = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
    		receiptFontL.setSize(fontSizeL);
    		
    		/*----------------------------------------------*/
    		/* ↓nullだとエラーが出るため空にする			*/
    		/*----------------------------------------------*/	
    		/**
    		 * 店名
    		 */
    		if(psmReceiptTenNm == null)psmReceiptTenNm = " ";
    		
    		/**
    		 * 電話番号
    		 */
    		if(psmReceiptTenTel == null)psmReceiptTenTel = " ";
    		
    		/**
    		 * 住所
    		 */
    		if(psmReceiptTenAdd == null)psmReceiptTenAdd = " ";
    		
    		/**
    		 * ヘッダコメント
    		 */
    		if(psmReceiptHeader == null)psmReceiptHeader = " ";
    		
    		/**
    		 * フッタコメント
    		 */
    		if(psmReceiptTenFooter == null)psmReceiptTenFooter = " ";
    		
    		/*----------------------------------------------*/
    		/* ↑nullだとエラーが出るため空にする			*/
    		/*----------------------------------------------*/	
    		
            //店名行数
            float tenNmGyousu = kaiGyouCount(psmReceiptTenNm, printWidth, kaiGyou, receiptFont);
            
            //住所行数
            float tenAddGyousu = kaiGyouCount(psmReceiptTenAdd, printWidth, kaiGyou, receiptFont);
            
            //電話行数
            float tenTelGyousu = kaiGyouCount(psmReceiptTenTel, printWidth, kaiGyou, receiptFont);
            
            //ヘッダコメント行数
            float headerGyousu = kaiGyouCount(psmReceiptHeader, printWidth, kaiGyou, receiptFont);
            
            //詳細行数
            float syousai1Gyousu = kaiGyouCount(syousai1Str, printWidth, kaiGyou, receiptFont);
            float syousai2Gyousu = kaiGyouCount(syousai2Str, printWidth, kaiGyouL, receiptFontL);
            float syousai7Gyousu = kaiGyouCount(syousai7Str, printWidth, kaiGyouL, receiptFontL);
            float syousai3Gyousu = kaiGyouCount(syousai3Str, printWidth, kaiGyou, receiptFont);
            float syousai4Gyousu = kaiGyouCount(syousai4Str, printWidth, kaiGyou, receiptFont);
            float syousai6Gyousu = kaiGyouCount(syousai6Str, printWidth, kaiGyou, receiptFont);
            float syousai5Gyousu = kaiGyouCount(syousai5Str, printWidth, kaiGyou, receiptFont);
            
            //フッタコメント行数
            float tenFooterGyousu = kaiGyouCount(psmReceiptTenFooter, printWidth, kaiGyou, receiptFont);
    		
            //ショップロゴの高さ
            float receiptImageHeight;
            
            ////ショップロゴの表示倍率（PDFとレシートプリンタの差異）
            //float receiptImageRate = 63f;
            
            //ショップロゴ
            Image receiptImage = null;
            try{
                receiptImage = Image.getInstance(psmReceiptImageFilePath);
                receiptImage.scalePercent( 140f / receiptImage.getWidth() * 100);
                receiptImage.setAlignment(Element.ALIGN_MIDDLE);
                //ショップロゴの高さを設定
                receiptImageHeight = receiptImage.getPlainHeight();
            }catch(Exception e){
            	//読み込みに失敗した場合、ショップロゴの高さを0に設定
            	receiptImageHeight = 0;
            }
            
            //レシートサイズの縦を設定
            wakuY = yohakuTop +
            		receiptImageHeight+
            		tenNmGyousu * kaiGyou +
            		tenTelGyousu * kaiGyou +
            		tenAddGyousu * kaiGyou +
            		headerGyousu * kaiGyou +
            		syousai1Gyousu * kaiGyou +
            		syousai2Gyousu * kaiGyouL +
            		syousai7Gyousu * kaiGyouL +
            		syousai3Gyousu * kaiGyou +
            		syousai4Gyousu * kaiGyou +
            		syousai5Gyousu * kaiGyou +
            		syousai6Gyousu * kaiGyou +
            		tenFooterGyousu * kaiGyou +
            		yohakuBottom;
            
            //初期出力位置
            float putX = yohakuLeft;
            float putY = wakuY - yohakuTop;
            
            //文書オブジェクトを生成
            //ページサイズを設定します。
    		Document doc; 
        	Rectangle rec = new Rectangle(0, 0, wakuX, wakuY);
        	rec.setBorderWidth(0);
        	rec.setBorderWidthBottom(0);
        	rec.setBorderWidthLeft(0);
        	rec.setBorderWidthRight(0);
        	rec.setBorderWidthTop(0);
        	rec.setUseVariableBorders(false);
        	doc = new Document(rec, 0, 0, 0, 0); 
        	
    		//アウトプットストリームをPDFWriterに設定。
    		PdfWriter pdfwriter = PdfWriter.getInstance(doc, byteout);
    		
    		//文章の出力を開始。
    		doc.open();
    		
    		PdfContentByte cb = pdfwriter.getDirectContent();
    		
            //ショップロゴの縦位置設定
            putY -= receiptImageHeight;
            //ショップロゴの出力
            if(receiptImage != null){
                receiptImage.setAbsolutePosition(putX,putY);
                doc.add(receiptImage);           	
            }
            
            //店名
            ColumnText tenNm = new ColumnText(cb);
            //店名の縦位置設定
            putY -= (kaiGyou * tenNmGyousu);
            //店名の出力
            tenNm.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * tenNmGyousu), kaiGyou, Element.ALIGN_CENTER);
            tenNm.addText(new Chunk(this.psmReceiptTenNm, receiptFont));
            tenNm.go();
    		
            //電話番号
            ColumnText tenTel = new ColumnText(cb);
            //電話番号の縦位置設定
            putY -= (kaiGyou * tenTelGyousu);
            //電話番号の出力
            tenTel.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * tenTelGyousu), kaiGyou, Element.ALIGN_CENTER);
            tenTel.addText(new Chunk(this.psmReceiptTenTel, receiptFont));
            tenTel.go();
            
            //住所
            ColumnText tenAdd = new ColumnText(cb);
            //住所の縦位置設定
            putY -= (kaiGyou * tenAddGyousu);
            //住所の出力
            tenAdd.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * tenAddGyousu), kaiGyou, Element.ALIGN_CENTER);
            tenAdd.addText(new Chunk(this.psmReceiptTenAdd, receiptFont));
            tenAdd.go();
            
            //ヘッダ
            ColumnText header = new ColumnText(cb);
            //ヘッダの縦位置設定
            putY -= (kaiGyou * headerGyousu + 10);
            //ヘッダの出力
            header.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * headerGyousu), kaiGyou, Element.ALIGN_MIDDLE);
            header.addText(new Chunk(this.psmReceiptHeader, receiptFont));
            header.go();
            
            //詳細１
            ColumnText syousai1 = new ColumnText(cb);
            //詳細１の縦位置設定
            putY -= (kaiGyou * syousai1Gyousu + 10);
            //詳細１の出力
            syousai1.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * syousai1Gyousu), kaiGyou, Element.ALIGN_MIDDLE);
            syousai1.addText(new Chunk(syousai1Str, receiptFont));
            syousai1.go();
            
            //詳細２
            ColumnText syousai2 = new ColumnText(cb);
            //詳細２の縦位置設定
            putY -= (kaiGyouL * syousai2Gyousu);
            //詳細２の出力
            syousai2.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyouL * syousai2Gyousu), kaiGyouL, Element.ALIGN_MIDDLE);
            syousai2.addText(new Chunk(syousai2Str, receiptFontL));
            syousai2.go();
            
            if(this.isTaxIncluded) {
            	ColumnText syousai6 = new ColumnText(cb);
                //詳細6の縦位置設定
                putY -= (kaiGyou * syousai6Gyousu);
                //詳細6の出力
                syousai6.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * syousai6Gyousu), kaiGyou, Element.ALIGN_MIDDLE);
                syousai6.addText(new Chunk(syousai6Str, receiptFont));
                syousai6.go();
            }


          //詳細7
            ColumnText syousai7 = new ColumnText(cb);
            //詳細２の縦位置設定
            putY -= (kaiGyouL * syousai7Gyousu);
            //詳細２の出力
            syousai7.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyouL * syousai7Gyousu), kaiGyouL, Element.ALIGN_MIDDLE);
            syousai7.addText(new Chunk(syousai7Str, receiptFontL));
            syousai7.go();

            //詳細３
            ColumnText syousai3 = new ColumnText(cb);
            //詳細３の縦位置設定
            putY -= (kaiGyou * syousai3Gyousu);
            //詳細３の出力
            syousai3.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * syousai3Gyousu), kaiGyou, Element.ALIGN_MIDDLE);
            syousai3.addText(new Chunk(syousai3Str, receiptFont));
            syousai3.go();
            
            //詳細４
            ColumnText syousai4 = new ColumnText(cb);
            //詳細４の縦位置設定
            putY -= (kaiGyou * syousai4Gyousu);
            //詳細４の出力
            syousai4.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * syousai4Gyousu), kaiGyou, Element.ALIGN_MIDDLE);
            syousai4.addText(new Chunk(syousai4Str, receiptFontL));
            syousai4.go();
            
            //詳細４
            ColumnText syousai5 = new ColumnText(cb);
            //詳細４の縦位置設定
            putY -= (kaiGyou * syousai5Gyousu);
            //詳細４の出力
            syousai5.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * syousai5Gyousu), kaiGyou, Element.ALIGN_MIDDLE);
            syousai5.addText(new Chunk(syousai5Str, receiptFont));
            syousai5.go();
            
            //フッタ
            ColumnText tenFooter = new ColumnText(cb);
            //フッタの縦位置設定
            putY -= (kaiGyou * tenFooterGyousu);
            //フッタの出力
            tenFooter.setSimpleColumn(putX, putY, yohakuLeft + printWidth, putY + (kaiGyou * tenFooterGyousu), kaiGyou, Element.ALIGN_MIDDLE);
            tenFooter.addText(new Chunk(this.psmReceiptTenFooter, receiptFont));
            tenFooter.go();

    		// 出力を終了します。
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
    		
    		
    	}catch(Exception e){
	    	throw new SRuntimeException("Eapp0001", null);
    	}
	}
	
	/**
	 * 改行数を求める
	 * @param str, width,kaiGyou,font
	 * @return
	 */
	public Integer kaiGyouCount(String str, float width, float kaiGyou, Font font){
        try{
        	
        	//改行で終了している場合半角スペースを追加
        	if(str.endsWith("\r\n")){
        		str += " ";
        	}
        	
        	//strが収まるまで１行ずつ増やす
            for(Integer i = 1 ; true ; i++){
                ColumnText ct = new ColumnText(null);
                ct.addText(new Chunk(str, font));
            	ct.setSimpleColumn(0f, 0f, width, (kaiGyou * i), kaiGyou, Element.ALIGN_MIDDLE);
            	
            	//strがi行で表示できるときiを返す
            	if(ct.go(true) == ColumnText.NO_MORE_TEXT ){
            		return i;
            	}
            }
            
        }catch(Exception e){
        	return 0;
        }
	}
	
	/**
	 * mm単位をピクセル単位に変更
	 * @param mmVal
	 * @return
	 */
	public float mmToPx(float mmVal) {
		//A4 This is the a4 format 595.0,842.0 209.90277,297.03888 
		//A4サイズの比率から取得
		float su = (mmVal*595.0f) / 209.90277f;
		//float su = (mmVal*842.0f) / 297.03888f;
		BigDecimal bi = new BigDecimal(String.valueOf(su));

        //小数第一位で四捨五入
		return bi.setScale(0,BigDecimal.ROUND_HALF_UP).intValue();
	}
	
	/**
	 * @param psmReceiptImageFileName 設定する psmReceiptImageFileName
	 */
	public void setPsmReceiptImageFileName(String psmReceiptImageFileName) {
		this.psmReceiptImageFileName = psmReceiptImageFileName;
	}
	
	/**
	 * @param psmReceiptTenNm 設定する psmReceiptTenNm
	 */
	public void setPsmReceiptTenNm(String psmReceiptTenNm) {
		this.psmReceiptTenNm = psmReceiptTenNm;
	}
	
	/**
	 * @param psmReceiptTenTel 設定する psmReceiptTenTel
	 */
	public void setPsmReceiptTenTel(String psmReceiptTenTel) {
		this.psmReceiptTenTel = psmReceiptTenTel;
	}
	
	/**
	 * @param psmReceiptTenAdd 設定する psmReceiptTenAdd
	 */
	public void setPsmReceiptTenAdd(String psmReceiptTenAdd) {
		this.psmReceiptTenAdd = psmReceiptTenAdd;
	}
	
	/**
	 * @param psmReceiptHeader 設定する psmReceiptHeader
	 */
	public void setPsmReceiptHeader(String psmReceiptHeader) {
		this.psmReceiptHeader = psmReceiptHeader;
	}
	
	/**
	 * @param psmReceiptTenFooter 設定する psmReceiptTenFooter
	 */
	public void setPsmReceiptTenFooter(String psmReceiptTenFooter) {
		this.psmReceiptTenFooter = psmReceiptTenFooter;
	}
	
	/**
	 * @param psmReceiptTanto 設定する psmReceiptTanto
	 */
	public void setPsmReceiptTanto(String psmReceiptTanto) {
		this.psmReceiptTanto = psmReceiptTanto;
	}
	
	/**
	 * @param psmReceiptRegTanto 設定する psmReceiptRegTanto
	 */
	public void setPsmReceiptRegTanto(String psmReceiptRegTanto) {
		this.psmReceiptRegTanto = psmReceiptRegTanto;
	}
	
	/**
	 * @param isCustomizeNotKeizAndJyusei 設定する isCustomizeNotKeizAndJyusei
	 */
	public void setIsCustomizeNotKeizAndJyusei(boolean isCustomizeNotKeizAndJyusei) {
		this.isCustomizeNotKeizAndJyusei = isCustomizeNotKeizAndJyusei;
	}

	public boolean isTaxIncluded() {
		return isTaxIncluded;
	}

	public void setTaxIncluded(boolean isTaxIncluded) {
		this.isTaxIncluded = isTaxIncluded;
	}


}
