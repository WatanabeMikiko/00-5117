/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.swing.text.MutableAttributeSet;
import javax.swing.text.html.HTML;
import javax.swing.text.html.HTML.Tag;
import javax.swing.text.html.HTMLEditorKit.ParserCallback;

import jp.co.groony.util.GrStr;



/**
 * POP作成テキストHTMLタグの解析ロジック
 * テキストをHTMLタグに合わせて出力する
 *
 * @author ikemoto
 *
 */
public class POPTxtImgSizeParserCallback extends ParserCallback {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * HttpServletRequest
	 */
	protected HttpServletRequest request;

//	/**
//	 * POPフォント名(ＭＳ 明朝)
//	 */
//	public static final String POP_FONT_MIN = "ｍｓ 明朝,ｍｓ 明朝";
	/**
	 * POPフォント(ＭＳ 明朝)
	 */
	public static final String POP_FONT_MIN_DEF = "Serif";
//	/**
//	 * POPフォント名(ＭＳ ゴシック)
//	 */
//	public static final String POP_FONT_GO = "ｍｓ ゴシック,ｍｓ ゴシック";

	/**
	 * POPフォント(ＭＳ ゴシック)
	 */
	public static final String POP_FONT_GO_DEF = "Dialog";

	/**
	 * 現在のフォント
	 */
	protected List<String> currentFontDef = new ArrayList<String>();
	/**
	 * 現在のフォントインデックス
	 */
	protected int currentFontIdx = 0;

	/**
	 * 現在のフォントサイズ
	 */
	protected List<Integer> currentFontSize = new ArrayList<Integer>();

	/**
	 * 現在のフォントサイズインデックス
	 */
	protected int currentFontSizeIdx = 0;

	/**
	 * 現在のフォントカラー
	 */
	protected List<String> currentFontColor = new ArrayList<String>();

	/**
	 * 現在のフォントカラーインデックス
	 */
	protected int currentFontColorIdx = 0;

	/**
	 * ボールドフラグ
	 */
	protected boolean currentStrongFlg = false;

	/**
	 * イタリックフラグ
	 */
	protected boolean currentItaricFlg = false;

	/**
	 * アンダーラインフラグ
	 */
	protected boolean currentUnderLineFlg = false;

	/**
	 * 現在のspanタグのstyle
	 */
	protected List<String> currentSpanStyle = new ArrayList<String>();

	/**
	 * 現在のspanタグのstyleのインデックス
	 */
	protected int currentSpanStyleIdx = 0;

	/**
	 * 現在のX座標
	 */
	protected double currentX = 0.0;

	/**
	 * 現在のY座標
	 */
	protected double currentY = 0.0;

	/**
	 * コールバックで発生した例外
	 */
	protected Exception exp;

	/**
	 * フォントの比率
	 */
	protected float fontRate = 1f;

	/**
	 * フォントの縦比率（半角ゴシック）
	 */
	protected float fontSpaceYRateHanGo = 1.26f;

	/**
	 * フォントの縦比率（全角ゴシック）
	 */
	protected float fontSpaceYRateZenGo = 1.7f;

	/**
	 * フォントの縦比率（半角明朝）
	 */
	protected float fontSpaceYRateHanMin = 1.24f;

	/**
	 * フォントの縦比率（全角明朝）
	 */
	protected float fontSpaceYRateZenMin = 1.95f;

	/**
	 * フォントの横比率（半角ゴシック）
	 */
	protected float fontSpaceXRateHanGo = 0.68f;

	/**
	 * フォントの横比率（半角明朝）
	 */
	protected float fontSpaceXRateHanMin = 0.56f;

	/**
	 * フォントの横比率（全角ゴシック）
	 */
	protected float fontSpaceXRateZenGo = 1.0f;

	/**
	 * フォントの横比率（全角明朝）
	 */
	protected float fontSpaceXRateZenMin = 1.0f;

	/**
	 * 各行の最大フォントサイズ
	 */
	protected List<Integer> maxFontSize = new ArrayList<Integer>();
	/**
	 * 各行の最大フォント名
	 */
	protected List<String> maxFontSizeName = new ArrayList<String>();

	/**
	 * 各行で全角文字が含まれている場合はtrue
	 */
	protected List<Boolean> zenkakuInLine = new ArrayList<Boolean>();

	/**
	 * 現在行
	 */
	protected int currentLine = 0;

	/**
	 * 画像の幅
	 */
	protected int width;

	/**
	 * 画像の高さ
	 */
	protected int height;

	/**
	 * 画像クラス
	 */
	protected BufferedImage image;

	/**
	 * 画像描画クラス
	 */
	protected Graphics2D graphics;

	/**
	 * 立て文字フラグ
	 */
	protected boolean tateFlg;

	protected Integer intString=0;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @param pdfwriter
	 */
	public POPTxtImgSizeParserCallback(
			List<Integer> maxFontSize, List<String> maxFontSizeName, List<Boolean> zenkakuInLine, boolean tateFlg,
			String putFont) {

		super();

		this.maxFontSize = maxFontSize;
		this.maxFontSizeName = maxFontSizeName;
		this.zenkakuInLine = zenkakuInLine;
		this.tateFlg = tateFlg;

		//デフォルトのフォント
//    	this.currentFontDef.add(POP_FONT_GO_DEF);
    	this.currentFontDef.add(putFont);
    	this.currentFontSize.add(12);
    	this.currentFontColor.add("#000000");

		this.currentSpanStyle.add("");

		//横書きならば実行
		if (!this.tateFlg) {
        	//改行処理
        	this.setYPoint();
		}

    	//縦書きならば最大フォント、全角の有無より横幅を決定する
    	if (this.tateFlg && this.getClass().getName().indexOf("POPTxtImgSizeParserCallback") != -1) {
           	//X座標の移動
        	this.setXPoint(this.zenkakuInLine.get(this.currentLine), this.maxFontSize.get(this.currentLine), "");
    	}

	}


	/**
	 * 閉じタグ無しの処理
	 * @param tag
	 * @param attr
	 * @param pos
	 */
	public void handleSimpleTag(Tag tag, MutableAttributeSet attr, int pos) {
		//改行
		if (tag.equals(HTML.Tag.BR)) {
			this.currentLine++;
        	//改行処理
        	this.setYPoint();
		}
		super.handleSimpleTag(tag, attr, pos);
	}

	/**
	 * 閉じタグ有りの開始処理
	 * @param tag
	 * @param attr
	 * @param pos
	 */
	public void handleStartTag(Tag tag, MutableAttributeSet attr, int pos) {

		//Pタグの処理
		if (tag.equals(HTML.Tag.P)) {
			//2行目以降で出現したら改行
			if (this.currentLine > 0) {
				this.currentLine++;
            	//改行処理
            	this.setYPoint();
			}
		}
		//P、SPANタグの処理
		if (tag.equals(HTML.Tag.SPAN) || tag.equals(HTML.Tag.P)) {
			//STYLE属性の取得
			String spanStyle = (String)attr.getAttribute(HTML.Attribute.STYLE);
			if (GrStr.isBlank(spanStyle)) {
				spanStyle = "";
			}
			// 下線の処理
			if (spanStyle.equals("text-decoration: underline;")) {
				currentUnderLineFlg = true;
			}

			this.currentSpanStyle.add(spanStyle);
			this.currentSpanStyleIdx++;



//画面からフォント選択の為、削除
//			//比較のため小文字に変換
//			spanStyle = spanStyle.toLowerCase();
//			//font-family
//			if (spanStyle.indexOf("font-family") != -1) {
//				//ＭＳ 明朝
//				if (spanStyle.indexOf(POP_FONT_MIN) != -1) {
//					this.currentFontDef.add(POP_FONT_MIN_DEF);
//				}
//				//ＭＳ ゴシック
//				if (spanStyle.indexOf(POP_FONT_GO) != -1) {
//					this.currentFontDef.add(POP_FONT_GO_DEF);
//				}
//				this.currentFontIdx++;
//			}
			//フォントサイズ
			if (spanStyle.indexOf("font-size") != -1) {
				int si = spanStyle.indexOf("font-size: ");
				int ei = spanStyle.indexOf("px");
				String fpStr = spanStyle.substring(si+11, ei);
				this.currentFontSize.add(new Integer(fpStr));
				this.currentFontSizeIdx++;
			}
			//フォントカラー
			if (spanStyle.indexOf("color") != -1) {
				int si = spanStyle.indexOf("color: ");
				String fcStr = spanStyle.substring(si+7, si+7+7);
				this.currentFontColor.add(fcStr);
				this.currentFontColorIdx++;
			}
		}
		//STRONGタグの処理
		if (tag.equals(HTML.Tag.STRONG)) {
			this.currentStrongFlg = true;
		}

		//EMタグの処理
		if (tag.equals(HTML.Tag.EM)) {
			this.currentItaricFlg = true;
		}

		super.handleStartTag(tag, attr, pos);
	}

	/**
	 * 閉じタグ有りの終了処理
	 * @param tag
	 * @param attr
	 * @param pos
	 */
	public void handleEndTag(Tag tag, int pos) {


		//P、SPANタグの処理
		if (tag.equals(HTML.Tag.SPAN) || tag.equals(HTML.Tag.P)) {
			String spanStyle = this.currentSpanStyle.get(this.currentSpanStyleIdx);
			//比較のため小文字に変換
			spanStyle = spanStyle.toLowerCase();
			//font-family
			if (spanStyle.indexOf("font-family") != -1) {
				//フォントを一つ前に戻す
				if (this.currentFontIdx > 0) {
    				this.currentFontDef.remove(this.currentFontIdx);
    				this.currentFontIdx--;
				}
			}
			//フォントサイズ
			if (spanStyle.indexOf("font-size") != -1) {
				//フォントサイズを一つ前に戻す
				if (this.currentFontSizeIdx > 0) {
    				this.currentFontSize.remove(this.currentFontSizeIdx);
    				this.currentFontSizeIdx--;
				}
			}
			//フォントカラー
			if (spanStyle.indexOf("color") != -1) {
				//フォントサイズを一つ前に戻す
				if (this.currentFontColorIdx > 0) {
    				this.currentFontColor.remove(this.currentFontColorIdx);
    				this.currentFontColorIdx--;
				}
			}
			// 下線
			if (spanStyle.indexOf("underline") != -1 ) {
				//フォントサイズを一つ前に戻す
				if (this.currentFontColorIdx > 0) {
    				this.currentFontColor.remove(this.currentFontColorIdx);
    				this.currentFontColorIdx--;
				}
				this.currentUnderLineFlg = false;
			}
			//style属性を1つ前に戻す
			if (this.currentSpanStyleIdx > 0) {
    			this.currentSpanStyle.remove(this.currentSpanStyleIdx);
    			this.currentSpanStyleIdx--;
			}
		}
		//STRONGタグの処理
		if (tag.equals(HTML.Tag.STRONG)) {
			//ボールドのフラグを戻す
			this.currentStrongFlg = false;
		}

		//EMタグの処理
		if (tag.equals(HTML.Tag.EM)) {
			this.currentItaricFlg = false;
		}


		super.handleEndTag(tag, pos);
	}

	/**
	 * タグで囲われた文字を出力
	 * @param data
	 * @param pos
	 */
	public void handleText(char[] data, int pos) {
		try {
    		//フォントサイズ
            float fontSize = this.currentFontSize.get(this.currentFontSizeIdx)*this.fontRate;

            for (int i = 0; i < data.length; i++) {
                //this.intString++;

        		//2行目から＞が入るので一文字目を削除する
        		if (this.currentLine > 0 && i == 0) {
        			continue;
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
        	}

		} catch (Exception e) {
			this.exp = e;
		}

		//super.handleText(data, pos);
	}


	/**
	 * X座標の移動
	 *
	 */
	protected void setXPoint(boolean zenkaku, float fontSize, String str) {

        //空白の場合横幅が狭くなる
        float hanSpaceRate = 1.0f;
        float zenSpaceRate = 1.0f;
        double np = 0.0;

    	if (zenkaku) {
    		np += (fontSize*fontSpaceXRateZenGo)*zenSpaceRate*0.9;
    	} else {
    		np += (fontSize*fontSpaceXRateHanGo)*hanSpaceRate*0.9;
    	}

		this.currentX += np;

		//～の場合に次の文字との間が狭くなる（windowsは大丈夫。サーバに持っていくとダメ）
		if ("～".equals(str)) {
			this.currentX += np*0.6;
		}
	}

	/**
	 * Y座標の移動
	 *
	 */
	protected void setYPoint() {

		if (this.tateFlg) {
        	//全角
        	if (this.zenkakuInLine.get(this.currentLine)) {
        		this.currentY += currentFontSize.get(this.currentFontSizeIdx)*this.fontRate;
        	} else {
        		this.currentY += currentFontSize.get(this.currentFontSizeIdx)*this.fontRate;
        	}
		} else {
        	//全角
        	if (this.zenkakuInLine.get(this.currentLine)) {
        		this.currentY += maxFontSize.get(this.currentLine)*this.fontRate;
        	} else {
        		this.currentY += maxFontSize.get(this.currentLine)*this.fontRate;
        	}
		}
        return;
	}

	/**
	 * @return exp
	 */
	public String replaceBar(String s) {

		s = s.replace('-', 'l');
		s = s.replace('－', 'ｌ');
		s = s.replace('―', 'ｌ');
		s = s.replace('ー', 'ｌ');

		return s;
	}

	/**
	 * @return exp
	 */
	public Exception getExp() {
		return exp;
	}

	/**
	 * @return currentX
	 */
	public double getCurrentX() {
		return currentX*1.2;
	}

	/**
	 * @return currentY
	 */
	public double getCurrentY() {
		return currentY*1.2;
	}

	/**
	 * @param request セットする request
	 */
	public void setRequest(HttpServletRequest request) {
		this.request = request;
	}

}
