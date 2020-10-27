/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.awt.Font;
import java.util.List;

import jp.co.groony.hm.util.HmProp;

import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

/**
 * POP作成テキストHTMLタグの解析ロジック
 * テキストをHTMLタグに合わせて出力する
 *
 * @author ikemoto
 *
 */
public class POPTxtOutPutParserCallback extends POPTxtImgSizeParserCallback {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * PDF出力
	 */
	private PdfWriter pdfwriter;

	/**
	 * X座標
	 */
	private float xPos;

	/**
	 * Y座標
	 */
	private float yPos;

	/**
	 * 用紙サイズ
	 */
	private float wakuX;

	/**
	 * 用紙サイズ
	 */
	private float wakuY;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @param pdfwriter
	 */
	public POPTxtOutPutParserCallback(PdfWriter pdfwriter, float wakuX, float wakuY,
			int width, int height, float xPos, float yPos,
			List<Integer> maxFontSize, List<String> maxFontSizeName, List<Boolean> zenkakuInLine, boolean tateFlg,
			String putFont) {

		super(maxFontSize, maxFontSizeName, zenkakuInLine, tateFlg, putFont);

		this.maxFontSize = maxFontSize;
		this.maxFontSizeName = maxFontSizeName;
		this.zenkakuInLine = zenkakuInLine;
		this.tateFlg = tateFlg;
		this.pdfwriter = pdfwriter;
		this.width = width;
		this.height = height;
		this.xPos = xPos;
		this.yPos = yPos;
		this.wakuX = wakuX;
		this.wakuY = wakuY;

	}


	/**
	 * タグで囲われた文字を出力
	 * @param data
	 * @param pos
	 */
	public void handleText(char[] data, int pos) {
		try {

			// フォントの比率
			//fontRate = 0.65f;
			fontRate = 0.6f;


            PdfContentByte cb = pdfwriter.getDirectContent();

			//フォントのパス
            HmProp hmProp = new HmProp();
    		String fontsPath = hmProp.rPropStr("fonts.path");

    		// 10/11/18 ikemoto フォント格納フォルダを実URLに合わせる
    		try {
    			String[] path = this.request.getRequestURI().split( "/" );
    			fontsPath = fontsPath.replaceAll("hm-hmma", path[1]);
    		} catch( Exception e ) {
    		}

    		//フォントサイズ
            float fontSize = this.currentFontSize.get(this.currentFontSizeIdx)*this.fontRate;
            String fontDef = this.currentFontDef.get(this.currentFontIdx);

            BaseFont bf;
            Font defaultFont;
            if ("1".equals(fontDef) || fontDef == null) {
            	bf = BaseFont.createFont("KozMinPro-Regular", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED);
            } else if ("3".equals(fontDef)) {
            	bf = BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED);
            } else {
	    		bf = BaseFont.createFont(fontsPath + "/" + fontDef, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
            }


        	cb.setFontAndSize(bf, fontSize);

        	//フォントカラー
            String fc = this.currentFontColor.get(this.currentFontColorIdx);
            int r = Integer.parseInt(fc.substring(1, 3), 16);
            int g = Integer.parseInt(fc.substring(3, 5), 16);
            int b = Integer.parseInt(fc.substring(5, 7), 16);
        	cb.setRGBColorFill(r, g, b);
        	// 線の色
        	cb.setRGBColorStrokeF(r, g, b);


        	float range[] = new float[4];
        	range = xyToRange((float)(this.currentX), (float)(this.currentY));

        	// setTextRenderingModeは伝播する
        	if (this.currentStrongFlg == true) {
        		// 文字の縁に線を引き擬似的に太字にする為、線のサイズを設定
        		cb.setLineWidth(0.6f);
        		// 太字
        		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL_STROKE);
        	} else {
        		// 通常　
        		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL);
        	}


            float hig = (currentFontSize.get(this.currentFontSizeIdx)*this.fontRate);

        	// 下線
        	if (this.currentUnderLineFlg == true) {
        		// 線の太さ
        		cb.setLineWidth(0.3f);
        		if (!this.tateFlg) {
        			// 横書き
        			// 開始位置 moveTo(left, bottom)
        			//cb.moveTo((float)(range[0]+1),(float)(this.wakuY-this.yPos-this.currentY/1.8)-4);
        			cb.moveTo((float)(range[0]),(float)(this.wakuY-this.yPos-this.currentY/1.9)-1);

        			// 終了位置 lineTo(right, top)
        			//cb.lineTo((float)((range[0]-1)+(bf.getWidthPoint(data[0], fontSize)*data.length)), (float)(this.wakuY-this.yPos-this.currentY/1.8)-4);
        			cb.lineTo((float)(((bf.getWidthPoint(data[0], fontSize)*data.length)*0.8f)+1), (float)(this.wakuY-this.yPos-this.currentY/1.9)-1);

        			cb.stroke();
        		}
        		// 描画
        	}
        	for (int i = 0; i < data.length; i++) {

        		//2行目から＞が入るので一文字目を削除する
        		if (this.currentLine > 0 && i == 0) {
        			continue;
        		}
        		//横書き
        		//前回のフォントサイズで横位置を決定した後に出力する
        		if (!this.tateFlg) {
        			/*
        			cb.beginText();
	            	cb.moveText((float)(this.xPos+this.currentX+1), (float)(this.wakuY-this.yPos-this.currentY/1.8)-1);
	            	cb.showText(String.valueOf(data[i]));
	            	cb.endText();
					*/

        			cb.beginText();
	            	//cb.moveText((float)(this.xPos+this.currentX+1), (float)(this.wakuY-this.yPos-this.currentY/1.8)-1);

	            	cb.moveText((float)(this.xPos+(this.currentX*0.9f)), (float)(this.wakuY-this.yPos-this.currentY/1.9)+1);

	            	if (this.currentItaricFlg == true) {
	            		//cb.setTextMatrix(1f, 0f, 0.3f, 1f, (float)(this.xPos+this.currentX+1), (float)(this.wakuY-this.yPos-this.currentY/1.8)-1);
	            		cb.setTextMatrix(1f, 0f, 0.3f, 1f, (float)(this.xPos+(this.currentX*0.9f)), (float)(this.wakuY-this.yPos-this.currentY/1.9)+1);

	            	}
	            	cb.showText(String.valueOf(data[i]));
	            	cb.endText();
        		}

                if (this.tateFlg) {
                	//Y座標の移動
                	this.setYPoint();
                } else {
               		//半角、全角の判断
                	String str = String.valueOf(data[i]);
            		boolean zenkaku = false;
            		if (str.getBytes().length >= 2) {
            			zenkaku = true;
            		}

                   	//X座標の移動
                	this.setXPoint(zenkaku, fontSize, str);
                }

                //縦書き
        		//今回のフォントサイズで縦位置を決定した後に出力する
                if (this.tateFlg) {
                	/*
                	cb.beginText();
	            	cb.moveText((float)(this.xPos+this.currentX+2), (float)(this.wakuY-this.yPos-this.currentY+1));
	    			cb.showText(s);
	    			cb.endText();
	    			*/

                	if (this.currentUnderLineFlg) {
                		// 開始位置 moveTo(left, bottom)
                		cb.moveTo((float)(this.xPos+this.currentX+2)+bf.getWidthPoint(data[0], fontSize)
                				, (float)(this.wakuY-this.yPos-(this.currentY*0.9f))+(hig));
                		// 終了位置 lineTo(right, top)
                		cb.lineTo((float)(this.xPos+this.currentX+2)+bf.getWidthPoint(data[0], fontSize)
                				, (float)(this.wakuY-this.yPos-(this.currentY*0.9f)));
                		// 描画
                		cb.stroke();
                	}

                	String s = this.replaceBar(String.valueOf(data[i]));
        			cb.beginText();
	            	//cb.moveText((float)(this.xPos+this.currentX+1), (float)(this.wakuY-this.yPos-this.currentY+1));

	            	cb.moveText((float)(this.xPos+(this.currentX*0.9f)), (float)(this.wakuY-this.yPos-(this.currentY*0.9f)));



	            	if (this.currentItaricFlg == true) {
		            	if (s.equals("、") | s.equals("。") ) {
	                		float zenSpaceRate = 1.0f;
	                		// 元々の表示位置を退避
	                		double dblSaveX = this.currentX;
	                		double dblSaveY = this.currentY;

		            		cb.setTextMatrix(1f, 0f, 0.3f, 1f, (float)((this.xPos+this.currentX)+((fontSize*fontSpaceXRateZenGo)*zenSpaceRate*0.9*0.6f))
		            				, (float)(this.wakuY-this.yPos-(this.currentY*0.9f)+5 - (currentFontSize.get(this.currentFontSizeIdx)*this.fontRate*0.4f)));


	                    	// 退避させていた値を戻す
	                    	this.currentX = dblSaveX;
	                    	this.currentY = dblSaveY;
		            	} else {
		            		cb.setTextMatrix(1f, 0f, 0.3f, 1f, (float)(this.xPos+(this.currentX*0.9f)), (float)(this.wakuY-this.yPos-(this.currentY*0.9f)));
		            	}
	            	} else {
		            	if (s.equals("、") | s.equals("。") ) {
	                		float zenSpaceRate = 1.0f;
	                		// 元々の表示位置を退避
	                		double dblSaveX = this.currentX;
	                		double dblSaveY = this.currentY;

		            		cb.setTextMatrix(1f, 0f, 0f, 1f, (float)((this.xPos+this.currentX)+((fontSize*fontSpaceXRateZenGo)*zenSpaceRate*0.9*0.6f))
		            				, (float)(this.wakuY-this.yPos-(this.currentY*0.9f)+5 - (currentFontSize.get(this.currentFontSizeIdx)*this.fontRate*0.4f)));


	                    	// 退避させていた値を戻す
	                    	this.currentX = dblSaveX;
	                    	this.currentY = dblSaveY;
		            	}
	            	}

	            	cb.showText(s);
	            	cb.endText();
                }
        	}
		} catch (Exception e) {
			this.exp = e;
		}

		//親の処理でthis.setXPointが実行されるためコメント
		//super.handleText(data, pos);
	}

	/**
	 * xy座標から印字範囲に変換
	 * 引数がピクセル単位
	 *
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @return
	 */
	public float[] xyToRange(float x, float y) {

		float range[] = new float[4];

        //llx
        range[0] = x+this.xPos; //余白を画面上のtextareaに合わせる
        //lly
        if (this.tateFlg) {
        	range[1] = this.wakuY-this.yPos-this.height*0.7f;
        } else {
        	range[1] = this.wakuY-this.yPos-this.height*1.80f;
        }
        //urx
        range[2] = range[0] + this.width;
        //ury
        if (this.tateFlg) {
        	range[3] = this.wakuY-this.yPos-y;
        } else {
        	range[3] = range[1] + this.height;
        }

		return range;

	}
}
