/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;

import jp.co.groony.hm.util.HmProp;

/**
 * POP作成テキストHTMLタグの解析ロジック
 * テキストをHTMLタグに合わせて出力する
 *
 * @author ikemoto
 *
 */
public class POPTxtImgParserCallback extends POPTxtImgSizeParserCallback {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//  フォントによって正しい値を返さないので削除
//	/**
//	 * 画像の最大幅
//	 */
//	protected int maxWidth = 0;
//
//	/**
//	 * 画像の最大高さ
//	 */
//	protected int maxHeight = 0;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @param pdfwriter
	 */
	public POPTxtImgParserCallback(int width, int height,
			List<Integer> maxFontSize, List<String> maxFontSizeName, List<Boolean> zenkakuInLine, boolean tateFlg,
			String putFont) {

		super(maxFontSize, maxFontSizeName, zenkakuInLine, tateFlg, putFont);

		this.maxFontSize = maxFontSize;
		this.maxFontSizeName = maxFontSizeName;
		this.zenkakuInLine = zenkakuInLine;
		this.width = width+1;
		this.height = height;
		this.tateFlg = tateFlg;

		image = new BufferedImage(this.width, this.height, BufferedImage.TYPE_INT_ARGB);
        graphics = image.createGraphics();
	}


	/**
	 * タグで囲われた文字を出力
	 * @param data
	 * @param pos
	 */
	public void handleText(char[] data, int pos) {
		try {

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

            Font defaultFont;
            if ("1".equals(fontDef)) {
// Hamada Add Start
//            	defaultFont = Font.decode(POP_FONT_MIN_DEF).deriveFont(fontSize);
            	if (this.currentStrongFlg == true) {
            		if (this.currentItaricFlg == true) {
                    	defaultFont = Font.decode(POP_FONT_MIN_DEF).deriveFont(Font.BOLD |Font.ITALIC, fontSize);
            		} else {
                    	defaultFont = Font.decode(POP_FONT_MIN_DEF).deriveFont(Font.BOLD, fontSize);
            		}
            	} else if (this.currentItaricFlg == true) {
                	defaultFont = Font.decode(POP_FONT_MIN_DEF).deriveFont(Font.ITALIC, fontSize);
            	} else {
                	defaultFont = Font.decode(POP_FONT_MIN_DEF).deriveFont(fontSize);
            	}
// Hamada Add End
            } else if ("3".equals(fontDef)) {
// Hamada Add Start
//            	defaultFont = Font.decode(POP_FONT_GO_DEF).deriveFont(fontSize);
            	if (this.currentStrongFlg == true) {
            		if (this.currentItaricFlg == true) {
                    	defaultFont = Font.decode(POP_FONT_GO_DEF).deriveFont(Font.BOLD | Font.ITALIC, fontSize);
            		} else {
                    	defaultFont = Font.decode(POP_FONT_GO_DEF).deriveFont(Font.BOLD, fontSize);
            		}
            	} else if (this.currentItaricFlg == true) {
                	defaultFont = Font.decode(POP_FONT_GO_DEF).deriveFont(Font.ITALIC, fontSize);
            	} else {
                	defaultFont = Font.decode(POP_FONT_GO_DEF).deriveFont(fontSize);
            	}
// Hamada Add End
            } else {
// Hamada Add Start
//            	defaultFont = Font.createFont(Font.TRUETYPE_FONT,
//            			new FileInputStream(fontsPath + File.separator + fontDef)).deriveFont(fontSize);
            	if (this.currentStrongFlg == true) {
            		if (this.currentItaricFlg == true) {
            			defaultFont = Font.createFont(Font.TRUETYPE_FONT,
            					new FileInputStream(fontsPath + File.separator + fontDef)).deriveFont(Font.BOLD | Font.ITALIC , fontSize);
            		} else {
            			defaultFont = Font.createFont(Font.TRUETYPE_FONT,
            					new FileInputStream(fontsPath + File.separator + fontDef)).deriveFont(Font.BOLD, fontSize);
            		}
            	} else if (this.currentItaricFlg == true) {
            		defaultFont = Font.createFont(Font.TRUETYPE_FONT,
            				new FileInputStream(fontsPath + File.separator + fontDef)).deriveFont(Font.ITALIC, fontSize);
            	} else {
                	defaultFont = Font.createFont(Font.TRUETYPE_FONT,
        			new FileInputStream(fontsPath + File.separator + fontDef)).deriveFont(fontSize);
            	}
// Hamada Add End
            }

            //defaultFont = Font.decode("青柳衡山フォント2").deriveFont(fontSize);

            graphics.setFont(defaultFont);

        	//フォントカラー
            String fc = this.currentFontColor.get(this.currentFontColorIdx);
            int r = Integer.parseInt(fc.substring(1, 3), 16);
            int g = Integer.parseInt(fc.substring(3, 5), 16);
            int b = Integer.parseInt(fc.substring(5, 7), 16);
            graphics.setColor(new Color(r, g, b));
            FontMetrics fo = graphics.getFontMetrics();

            int hig = (int)((currentFontSize.get(this.currentFontSizeIdx)*this.fontRate));

            if (this.currentUnderLineFlg == true) {
            	if (this.tateFlg == false) {
            		graphics.drawLine((int)(this.currentX+2), (int)this.currentY, (int)(this.currentX+((fo.stringWidth(String.valueOf(data[0]))*0.9)*data.length)), (int)this.currentY);
            	} else {
            		graphics.drawLine(fo.stringWidth(String.valueOf(data[0])), (int)(this.currentY*0.9f), fo.stringWidth(String.valueOf(data[0])), (int)((this.currentY*0.9)+((hig*data.length)*0.9)));
            	}
            }

            //          フォントによって正しい値を返さないので削除
//			FontMetrics fm = graphics.getFontMetrics();

        	for (int i = 0; i < data.length; i++) {

        		//2行目から＞が入るので一文字目を削除する
        		if (this.currentLine > 0 && i == 0) {
        			continue;
        		}
        		/*
        		graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        		*/
        		//横書きならばここで一文字出力
        		//前回のフォントサイズで横位置を決定した後に出力する
        		if (!this.tateFlg) {

        			//縦の位置が下がるので0.9倍した
        			//graphics.drawString(String.valueOf(data[i]), (float)this.currentX, (float)this.currentY*0.9f);

        			//2010/07/30 ikemoto 半角filrtIが左によるので中心に開始位置を移動（明朝、ゴシックのみ）
        			String str = String.valueOf(data[i]);
        			if (defaultFont != null &&
        					(POP_FONT_MIN_DEF.equals(defaultFont.getName()) || POP_FONT_GO_DEF.equals(defaultFont.getName()))
        					&& ("f".equals(str) || "i".equals(str) || "l".equals(str) || "r".equals(str)
        					|| "t".equals(str) || "I".equals(str))) {

                        double np = 0.0;
                    	np += (fontSize*fontSpaceXRateHanGo)*0.9;
                    	if ("I".equals(str)) {
                    		graphics.drawString(str, (int)(this.currentX+(np/2)), (int)(this.currentY*0.9f));
                    	} else {
                    		graphics.drawString(str, (int)(this.currentX+(np/3.5)), (int)(this.currentY*0.9f));
                    	}
        			} else {
        				graphics.drawString(str, (int)this.currentX, (int)(this.currentY*0.9f));
        			}

//        			フォントによって正しい値を返さないので削除
//            		maxWidth += fm.stringWidth(String.valueOf(data[i])) + 1;
////                	int height = fm.getHeight()-fm.getDescent();
//                	int height = fm.getHeight();
//                	if (this.maxHeight < height) {
//                		maxHeight = height;
//                	}
        		}

                if (this.tateFlg) {
                	//Y座標の移動
                	this.setYPoint();
                } else {

               		//半角、全角の判断
                	String str = String.valueOf(data[i]);
            		boolean zenkaku = false;
            		//2010/07/30 ikemoto 半角でもmとwは横幅が他と比べて大きい
            		if (str.getBytes().length >= 2 || "m".equals(str) || "w".equals(str)
            				|| "W".equals(str) || "G".equals(str) || "M".equals(str) || "Q".equals(str)) {
            			zenkaku = true;
            		}

                   	//X座標の移動
                	this.setXPoint(zenkaku, fontSize, str);
                }

        		//縦がきならばここで一文字出力
                //現在のフォントサイズで縦位置を決定した後に出力する
                if (this.tateFlg) {
                	String s = this.replaceBar(String.valueOf(data[i]));

                	//縦の位置が下がるので0.9倍した
                	//graphics.drawString(s, (float)this.currentX,(float)this.currentY*0.9f);

                	if (s.equals("、") | s.equals("。") ) {
                		float zenSpaceRate = 1.0f;
                		// 元々の表示位置を退避
                		double dblSaveX = this.currentX;
                		double dblSaveY = this.currentY;

                		// 描画
                    	graphics.drawString(s, (float)(this.currentX + (fontSize*fontSpaceXRateZenGo)*zenSpaceRate*0.9*0.6f)  ,(float)this.currentY*0.9f - (currentFontSize.get(this.currentFontSizeIdx)*this.fontRate*0.4f));

                    	// 退避させていた値を戻す
                    	this.currentX = dblSaveX;
                    	this.currentY = dblSaveY;

                	} else {

            				graphics.drawString(s, (float)this.currentX,(float)this.currentY*0.9f);

                	}


//                	フォントによって正しい値を返さないので削除
//                	int width = fm.stringWidth(String.valueOf(data[i]));
//                	if (this.maxWidth < width) {
//                		maxWidth = width;
//                	}
////        			maxHeight += fm.getHeight()-fm.getDescent();
//        			maxHeight += fm.getHeight();
                }
        	}

		} catch (Exception e) {
			this.exp = e;
		}

		//親の処理でthis.setXPointが実行されるためコメント
		//super.handleText(data, pos);
	}

	/**
	 * @return graphics
	 */
	public Graphics2D getGraphics() {
		return graphics;
	}

	/**
	 * @return image
	 */
	public BufferedImage getImage() {

//		フォントによって正しい値を返さないので削除
//		//サイズ変更
//		BufferedImage imagew;
//    	imagew = new BufferedImage(maxWidth, maxHeight, BufferedImage.TYPE_INT_ARGB);
//        Graphics2D graphicsw = imagew.createGraphics();
//		graphicsw.drawImage(image, 0,0, null);
//		image = imagew;

		return image;
	}
}
