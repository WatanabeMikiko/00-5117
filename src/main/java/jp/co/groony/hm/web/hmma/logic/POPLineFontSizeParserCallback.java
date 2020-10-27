/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.util.ArrayList;
import java.util.List;

import javax.swing.text.MutableAttributeSet;
import javax.swing.text.html.HTML;
import javax.swing.text.html.HTML.Tag;
import javax.swing.text.html.HTMLEditorKit.ParserCallback;

import jp.co.groony.util.GrStr;



/**
 * POP作成テキストHTMLタグの解析ロジック
 * 各行ごとの最大フォントサイズとフォント名を取得する
 * @author ikemoto
 *
 */
public class POPLineFontSizeParserCallback extends ParserCallback {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * POPフォント名(ＭＳ 明朝)
	 */
	public static final String POP_FONT_MIN = "ｍｓ 明朝,ｍｓ 明朝";
	/**
	 * POPフォント名(ＭＳ ゴシック)
	 */
	public static final String POP_FONT_GO = "ｍｓ ゴシック,ｍｓ ゴシック";

	/**
	 * 各行の最大フォントサイズ
	 */
	private List<Integer> maxFontSize = new ArrayList<Integer>();
	/**
	 * 現在の最大フォントサイズ
	 */
	private int currentMaxFontSize = 0;
	/**
	 * 各行の最大フォント名
	 */
	private List<String> maxFontSizeName = new ArrayList<String>();
	/**
	 * 現在の最大フォント名
	 */
	private String currentMaxFontName = "";

	/**
	 * 全角文字が含まれている場合はtrue
	 */
	private List<Boolean> zenkakuInLine = new ArrayList<Boolean>();

	/**
	 * カレント行での全角含み
	 */
	private boolean zenkakuInFlg = false;

	/**
	 * 現在のspanタグのstyle
	 */
	private List<String> currentSpanStyle = new ArrayList<String>();

	/**
	 * 現在のspanタグのstyleのインデックス
	 */
	private int currentSpanStyleIdx = 0;

	/**
	 * 現在行
	 */
	private int currentLine = 0;

	/**
	 * 現在のフォント
	 */
	private List<String> currentFontName = new ArrayList<String>();
	/**
	 * 現在のフォントインデックス
	 */
	private int currentFontNameIdx = 0;
	/**
	 * 現在のフォントサイズ
	 */
	private List<Integer> currentFontSize = new ArrayList<Integer>();
	/**
	 * 現在のフォントサイズインデックス
	 */
	private int currentFontSizeIdx = 0;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @param pdfwriter
	 */
	public POPLineFontSizeParserCallback() {
		super();

		//デフォルトのフォント
    	this.currentFontName.add(POP_FONT_GO);
    	this.currentFontSize.add(12);

		this.currentSpanStyle.add("");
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
        	this.inToNewLine();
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
            	this.inToNewLine();
			}
		}
		//P、SPANタグの処理
		if (tag.equals(HTML.Tag.SPAN) || tag.equals(HTML.Tag.P)) {
			//STYLE属性の取得
			String spanStyle = (String)attr.getAttribute(HTML.Attribute.STYLE);
			if (GrStr.isBlank(spanStyle)) {
				spanStyle = "";
			}
			this.currentSpanStyle.add(spanStyle);
			this.currentSpanStyleIdx++;
			//比較のため小文字に変換
			spanStyle = spanStyle.toLowerCase();
			//font-family
			if (spanStyle.indexOf("font-family") != -1) {
				//ＭＳ 明朝
				if (spanStyle.indexOf(POP_FONT_MIN) != -1) {
					this.currentFontName.add(POP_FONT_MIN);
				}
				//ＭＳ ゴシック
				if (spanStyle.indexOf(POP_FONT_GO) != -1) {
					this.currentFontName.add(POP_FONT_GO);
				}
				this.currentFontNameIdx++;
			}
			//フォントサイズ
			if (spanStyle.indexOf("font-size") != -1) {
				int si = spanStyle.indexOf("font-size: ");
				int ei = spanStyle.indexOf("px");
				String fpStr = spanStyle.substring(si+11, ei);
				this.currentFontSize.add(new Integer(fpStr));
				this.currentFontSizeIdx++;
			}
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
				if (this.currentFontNameIdx > 0) {
    				this.currentFontName.remove(this.currentFontNameIdx);
    				this.currentFontNameIdx--;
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
			//style属性を1つ前に戻す
			if (this.currentSpanStyleIdx > 0) {
    			this.currentSpanStyle.remove(this.currentSpanStyleIdx);
    			this.currentSpanStyleIdx--;
			}
		}
	}


	/**
	 * タグで囲われた文字を出力
	 * @param data
	 * @param pos
	 */
	public void handleText(char[] data, int pos) {

		String tgtStr = new String(data);

        byte[] bytes = tgtStr.getBytes();

        //カレント行に全角を含む
        if(data.length != bytes.length) {
        	this.zenkakuInFlg = true;
        }

        //各行の最大フォント
        int fs = this.currentFontSize.get(this.currentFontSizeIdx);

		//現在の最大と比較し大きければそれを最大とする
		if (this.currentMaxFontSize < fs) {
			this.currentMaxFontSize = fs;
			this.currentMaxFontName = this.currentFontName.get(this.currentFontNameIdx);
		}
		//フォントサイズが同じ場合、現在のフォントがゴシックならば入れ替える（ゴシックのほうが明朝より大きいため）
		else if (this.currentMaxFontSize == fs) {
			if (POP_FONT_GO.equals(this.currentFontName.get(this.currentFontNameIdx))) {
				this.currentMaxFontName = this.currentFontName.get(this.currentFontNameIdx);
			}
		}
	}

	/**
	 * 改行処理
	 *
	 */
	private void inToNewLine() {

		//最大のフォントを保存する
    	this.maxFontSize.add(this.currentMaxFontSize);
    	this.maxFontSizeName.add(this.currentMaxFontName);
    	//現在のフォントを最大とする
    	this.currentMaxFontSize = currentFontSize.get(this.currentFontSizeIdx);
    	this.currentMaxFontName = currentFontName.get(this.currentFontNameIdx);

    	//全角、半角文字含み判断を保存
		this.zenkakuInLine.add(this.zenkakuInFlg);
		this.zenkakuInFlg = false;
	}

	/**
	 * @return maxFontSize
	 */
	public List<Integer> getMaxFontSize() {

		//最後の最大が保存されないのでここで保存する
		this.maxFontSize.add(this.currentMaxFontSize);
		return maxFontSize;
	}

	/**
	 * @return maxFontSizeName
	 */
	public List<String> getMaxFontSizeName() {

		//最後の最大が保存されないのでここで保存する
		this.maxFontSizeName.add(this.currentMaxFontName);
		return maxFontSizeName;
	}

	/**
	 * @return zenkakuInLine
	 */
	public List<Boolean> getZenkakuInLine() {
		//最後の判断が保存されないのでここで保存する
		this.zenkakuInLine.add(this.zenkakuInFlg);
		return zenkakuInLine;
	}
}
