/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.math.BigDecimal;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.util.GrStr;



/**
 * DMテキスト共通ロジック
 * @author ikemoto
 *
 */
public class DMTextLogic{

	/**
	 * フォント
	 */
	protected String putFont;

	/**
	 * 印刷の種類①
	 */
	protected String pRegType1;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 印刷の向き
	 */
	protected Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	protected Boolean putTextDest;

	/**
	 * 用紙サイズ横 mm
	 */
	protected float putFormX;

	/**
	 * 用紙サイズ縦 mm
	 */
	protected float putFormY;

	/**
	 * 用紙によるフォントの倍率
	 */
	protected float fontRate = 1.0f;

	/**
	 * 枠の縮小率
	 * フォントサイズの決定時に枠ぎりぎりにしないため
	 */
	private static float wakuSyukusyou = 1.0f;

	/**
	 * 部署名前の空白数
	 */
	public int bsyoSpace = 2;

//	/**
//	 * フォント設定範囲
//	 */
//	public String fontSettingScope;

	/**
	 * 宛先住所フォントサイズ
	 */
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人住所フォントサイズ
	 */
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	public BigDecimal putFontSizeSashi;

	/**
	 * 宛先住所改行入力領域
	 */
	public String putTextAteAddress;

	/**
	 * 宛先氏名改行入力領域
	 */
	public String putTextAte;

	/**
	 * 差出人住所改行入力領域
	 */
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	public String putTextSashi;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * テキストの表示開始位置を返す。単位はmm
	 * @param strLen
	 * @param aligin
	 * @param wSize
	 * @return
	 */
	protected float getStartPoint(float strLen, float fontSize, String aligin, float sPoint, float wSize) {

		//枠の終了座標
		float boxBotm = wSize+sPoint;

		//一文字のサイズを取得
		float mas = this.getFontMMSize(fontSize);

		float lp =strLen*mas;

		//宛名が枠のサイズを超えている場合は開始位置0
		if (boxBotm <= lp) {
			//テキスト向き縦
			if (this.putTextDest) {
				return putFormY-sPoint;
			//テキスト向き横
			} else {
				return sPoint;
			}
		}
		wSize *= wakuSyukusyou;

		//テキスト表示開始位置
		//左または上
		if (HmConst.TEXT_LEFT.equals(aligin) || HmConst.TEXT_UP.equals(aligin)) {
			//テキスト向き縦
			if (this.putTextDest) {
				return putFormY-sPoint;
			//テキスト向き横
			} else {
				return sPoint;
			}
		//中央
		} else if (HmConst.TEXT_CENTER.equals(aligin)) {
			//テキスト向き縦
			if (this.putTextDest) {
				//開始位置が枠を超えた場合
				if (putFormY-sPoint-(wSize-lp)/2 >= putFormY-sPoint) {
					return putFormY-sPoint;
				} else {
					return putFormY-sPoint-(wSize-lp)/2;
				}
			//テキスト向き横
			} else {
				return (boxBotm - lp)/2;
			}
		//右または下
		} else if (HmConst.TEXT_RIGHT.equals(aligin) || HmConst.TEXT_DOWN.equals(aligin)) {
			//テキスト向き縦
			if (this.putTextDest) {
				if (putFormY-sPoint-(wSize-lp) >= putFormY-sPoint) {
					return putFormY-sPoint;
				} else {
					return putFormY-sPoint-(wSize-lp);
				}
			//テキスト向き横
			} else {
				return boxBotm-lp;
			}
		} else {
			return 0;
		}
	}

	/**
	 * 文字列が枠内に収まるまでフォントサイズを減らす。
	 * @param wakuSize
	 * @param fontSize
	 * @param strLen
	 * @return
	 */
	protected float fixFontSize(float wakuSize, float fontSize, float strLen) {

		float mas = 0;
		//文字が枠に収まるまでフォントサイズを調整
		while (fontSize >= 0) {
			//一文字のサイズを取得
			mas = this.getFontMMSize(fontSize);
			//枠内に収まれば終了
			int a = (new Float(wakuSize*wakuSyukusyou)).intValue();
			int b = (new Float(mas*strLen)).intValue();

			if (a >= b) {
				break;
			} else {
				//フォントサイズを減らす
				fontSize -= 1.0f;
			}
		}
		return fontSize;
	}
	/**
	 * フォントサイズにより一文字のmmを返す
	 * @param fontSize
	 * @return
	 */
	protected float getFontMMSize(float fontSize) {

		return fontSize*0.36f;
	}
	/**
	 * 引数numが正ならば0に変える
	 * @param num
	 * @return
	 */
	protected float plusTo0 (float num) {
		if (num > 0) {
			return 0;
		} else {
			return num/2;
		}
	}

	/**
	 * 改行を含んだ文字を引数に受取
	 * 各行での最大文字数を返す
	 *
	 * @param str
	 * @return
	 */
	protected float getMaxLength(String str) {
		String sline[] = str.split("\n");
		float maxl = 0;

		for (int i = 0; i < sline.length; i++ ) {
			if (maxl < sline[i].length()) {
				maxl = sline[i].length();
			}
		}

		return maxl;
	}

	/**
	 * 勤務先と氏名の間の空白数を返す
	 * @param atesakiNm
	 * @param kName
	 * @param spaceFlg
	 * @return
	 */
	public int nameSpaceCnt(String atesakiNm, String kName, boolean spaceFlg) {

		if (GrStr.isBlank(atesakiNm) || GrStr.isBlank(kName)) {
			return 0;
		}
		//最後から改行までの文字列
		int idx = atesakiNm.lastIndexOf("\n");
		String buf;
		//改行がある場合
		if (idx >= 0) {
			buf = atesakiNm.substring(idx, atesakiNm.length());
			//改行後の文字がなければ、改行を取ってやり直し
			buf = GrStr.trim(buf.replaceAll("　", " "));
			if (GrStr.isBlank(buf)) {
				return nameSpaceCnt(atesakiNm.substring(0, idx), kName, spaceFlg);
			}
		} else {
		//改行がない場合
			buf = GrStr.trim(atesakiNm);
		}
		int ret = buf.length() - kName.length();
		//氏名の隣の行頭に段落があればその分を加える
		if (spaceFlg) {
			ret += this.bsyoSpace;
		}
		//勤務先の最後の行が氏名より長い場合
		if (ret > 0) {
			return ret;
		} else {
			return 0;
		}
	}

	/**
	 * 改行を含む文字列の中で一番文字数の多い行を返す
	 * @param pStr
	 * @return
	 */
	public String largeLengthRowStr(String pStr) {

		if (pStr.indexOf("\n") < 0) {
			return pStr;
		}

		String buf[] = pStr.split("\n");
		String chkStr = "";
		for (int i = 0; i < buf.length; i++) {
			if (chkStr.length() < buf[i].length()) {
				chkStr = buf[i];
			}
		}

		return chkStr;
	}

	/**
	 * @param putTextDest 設定する putTextDest
	 */
	public void setPutTextDest(Boolean putTextDest) {
		this.putTextDest = putTextDest;
	}

	/**
	 * @param putPrintDest 設定する putPrintDest
	 */
	public void setPutPrintDest(Boolean putPrintDest) {
		this.putPrintDest = putPrintDest;
	}

	/**
	 * @param regType1 設定する pRegType1
	 */
	public void setPRegType1(String regType1) {
		pRegType1 = regType1;
	}

	/**
	 * @param putFormX 設定する putFormX
	 */
	public void setPutFormX(float putFormX) {
		this.putFormX = putFormX;
	}

	/**
	 * @param putFormY 設定する putFormY
	 */
	public void setPutFormY(float putFormY) {
		this.putFormY = putFormY;
	}

	/**
	 * @param fontRate 設定する fontRate
	 */
	public void setFontRate(float fontRate) {
		this.fontRate = fontRate;
	}

	/**
	 * @return putFont
	 */
	public String getPutFont() {
		return putFont;
	}

	/**
	 * @param putFont 設定する putFont
	 */
	public void setPutFont(String putFont) {
		this.putFont = putFont;
	}

//	/**
//	 * @param fontSettingScope 設定する fontSettingScope
//	 */
//	public void setFontSettingScope(String fontSettingScope) {
//		this.fontSettingScope = fontSettingScope;
//	}

	/**
	 * @param putFontSizeAteAddress 設定する putFontSizeAteAddress
	 */
	public void setPutFontSizeAteAddress(BigDecimal putFontSizeAteAddress) {
		this.putFontSizeAteAddress = putFontSizeAteAddress;
	}

	/**
	 * @param putTextAteAddress 設定する putTextAteAddress
	 */
	public void setPutTextAteAddress(String putTextAteAddress) {
		this.putTextAteAddress = putTextAteAddress;
	}

	/**
	 * @param putFontSizeAte 設定する putFontSizeAte
	 */
	public void setPutFontSizeAte(BigDecimal putFontSizeAte) {
		this.putFontSizeAte = putFontSizeAte;
	}

	/**
	 * @param putFontSizeSashiAddress 設定する putFontSizeSashiAddress
	 */
	public void setPutFontSizeSashiAddress(BigDecimal putFontSizeSashiAddress) {
		this.putFontSizeSashiAddress = putFontSizeSashiAddress;
	}

	/**
	 * @param putFontSizeSashi 設定する putFontSizeSashi
	 */
	public void setPutFontSizeSashi(BigDecimal putFontSizeSashi) {
		this.putFontSizeSashi = putFontSizeSashi;
	}

	/**
	 * @param putTextAte 設定する putTextAte
	 */
	public void setPutTextAte(String putTextAte) {
		this.putTextAte = putTextAte;
	}

	/**
	 * @param putTextSashiAddress 設定する putTextSashiAddress
	 */
	public void setPutTextSashiAddress(String putTextSashiAddress) {
		this.putTextSashiAddress = putTextSashiAddress;
	}

	/**
	 * @param putTextSashi 設定する putTextSashi
	 */
	public void setPutTextSashi(String putTextSashi) {
		this.putTextSashi = putTextSashi;
	}
}
