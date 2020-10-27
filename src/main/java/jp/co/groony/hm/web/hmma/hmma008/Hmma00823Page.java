package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.util.GrDate;

/**
 * ユーザ定義用紙新規作成 はがき・封筒
 * @author shirokawa
 */
public class Hmma00823Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙名
	 */
	@SubapplicationScope
	public String putName;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public double putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public double putFormX;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;

	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	public String pRegType1;

	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	public String pRegType2;

	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;

	/**
	 * 宛先指名テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteTP;

	/**
	 * 差出人住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiAddTP;

	/**
	 * 差出人氏名テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiTP;

	/**
	 * 用紙上余白
	 */
	@SubapplicationScope
	public float ueYohaku;

	/**
	 * 用紙左余白
	 */
	@SubapplicationScope
	public float hidariYohaku;

	/**
	 * シール横幅
	 */
	@SubapplicationScope
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	@SubapplicationScope
	public float sheTate;

	/**
	 * 宛名シール横間隔
	 */
	@SubapplicationScope
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	@SubapplicationScope
	public float verticalSP;

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * フォントリスト
	 */
	@PageScope
	public List<FormListDto> putFontItems;

	/**
	 * フォント
	 */
	@SubapplicationScope
	public String putFont;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public double putKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public double putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public double putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public double putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public double putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public double putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public double putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public double putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public double putSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public double putSashiAddNoX;

	@SubapplicationScope
	public boolean fontStyle;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashi;

	/**
	 * 表裏
	 */
	@SubapplicationScope
	public Integer omoteUra;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public float fputKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public float fputKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public float fputAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public float fputAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public float fputAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoX;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public float fputFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public float fputFormX;

	/**
	 * 裏面フラグ
	 */
	@SubapplicationScope
	public boolean uraFlag;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma00823Logic hmma00823Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if(this.previousViewId.indexOf("hmma00822") <= 0 && this.previousViewId.indexOf("Hmma00822") <= 0){
			return Hmma00820Page.class;
		}

		//フォントリストの設定
		this.putFontItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FONT_KBN);
		if(this.putFontItems != null && this.putFontItems.size() > 0){
			this.putFont = this.putFontItems.get(0).getValue();
		}

		//テキスト横位置の初期値
		this.putAteAddTP = HmConst.TEXT_LEFT;
		this.putAteTP = HmConst.TEXT_LEFT;
		this.putSashiAddTP = HmConst.TEXT_LEFT;
		this.putSashiTP = HmConst.TEXT_LEFT;

		// 宛先郵便番号フォントサイズを初期化
		this.putFontSizeAtePost = BigDecimal.valueOf(22);
		// 宛先住所フォントサイズを初期化
		this.putFontSizeAteAddress = BigDecimal.valueOf(14);
		// 宛先氏名フォントサイズを初期化
		this.putFontSizeAte = BigDecimal.valueOf(20);
		// 差出人郵便番号フォントサイズを初期化
		this.putFontSizeSashiPost = BigDecimal.valueOf(11);
		// 差出人住所フォントサイズを初期化
		this.putFontSizeSashiAddress = BigDecimal.valueOf(11.5);
		// 差出人氏名フォントサイズを初期化
		this.putFontSizeSashi = BigDecimal.valueOf(12);

		this.putPrintDest = true;
		this.putAtesaki = true;
		this.putSashi = true;

		this.setXYFlg = false;
		this.initFlg = false;

		//裏面の場合、宛先なし
		if(this.uraFlag){
			this.putAtesaki = false;
		}

		return null;
	}

	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
		return null;
	}

	/**
	 * 名前を付けて保存
	 * @return
	 */
	public Class<?> doSaveAs(){

		PrintUserTypeDto put = new PrintUserTypeDto();

		//会社コード
		put.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		//用紙名
		put.setPutName(this.putName);
		//用紙縦サイズ
		put.setPutFormY(this.putFormY);
		//用紙横サイズ
		put.setPutFormX(this.putFormX);
		//印刷向き
		put.setPutPrintDest(this.putPrintDest);
		//テキスト向き
		put.setPutTextDest(this.putTextDest);
		//郵便番号枠
		put.setPutAddWaku(this.putAddWaku);
		//切手スペース
		put.setPutPostSp(this.putPostSp);
		//宛先
		put.setPutAtesaki(this.putAtesaki);
		//差出人
		put.setPutSashi(this.putSashi);
		//後納縦位置
		put.setPutKouY(this.putKouY);
		//後納横位置
		put.setPutKouX(this.putKouX);
		//郵便番号縦位置
		put.setPutAddNoY(this.putAddNoY);
		//郵便番号横位置
		put.setPutAddNoX(this.putAddNoX);
		//宛先縦位置
		put.setPutAtesakiY(this.putAtesakiY);
		//宛先横位置
		put.setPutAtesakiX(this.putAtesakiX);
		//差出人縦位置
		put.setPutSashiY(this.putSashiY);
		//差出人横位置
		put.setPutSashiX(this.putSashiX);
		//フォント
		put.setPutFont(this.putFont);
		//フォント（太字）
		put.setPutFontStyle(this.fontStyle);
		//登録ユーザ
		put.setRegUser(this.getHansokuUserDto().getHaUserId());
		//登録日付
		put.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		put.setUpdUser(this.getHansokuUserDto().getHaUserId());
		//更新日付
		put.setTimestamp(GrDate.getSysTimestamp());
		//宛先住所縦位置
		put.setPutAtesakiAddY(this.putAtesakiAddY);
		//宛先住所横位置
		put.setPutAtesakiAddX(this.putAtesakiAddX);
		//差出人住所縦位置
		put.setPutSashiAddY(this.putSashiAddY);
		//差出人住所横位置
		put.setPutSashiAddX(this.putSashiAddX);
		//宛名テキスト表示位置
		put.setPutAtesakiTextP(this.putAteTP);
		//宛名住所テキスト表示位置
		put.setPutAtesakiAddTextP(this.putAteAddTP);
		//差出人テキスト表示位置
		put.setPutSashiTextP(this.putSashiTP);
		//差出人住所テキスト表示位置
		put.setPutSashiAddTextP(this.putSashiAddTP);
		//差出人郵便番号縦位置
		put.setPutSashiAddNoY(this.putSashiAddNoY);
		//差出人郵便番号横位置
		put.setPutSashiAddNoX(this.putSashiAddNoX);
		//ポストカード上部記載文字
		put.setPutPostCardStr(this.putPostCardStr);
		//宛先郵便番号フォントサイズ
		put.setPutFontSizeAtePost(this.putFontSizeAtePost);
		//宛先住所フォントサイズ
		put.setPutFontSizeAteAddress(this.putFontSizeAteAddress);
		//宛先氏名フォントサイズ
		put.setPutFontSizeAte(this.putFontSizeAte);
		//差出人郵便番号フォントサイズ
		put.setPutFontSizeSashiPost(this.putFontSizeSashiPost);
		//差出人住所フォントサイズ
		put.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
		//差出人氏名フォントサイズ
		put.setPutFontSizeSashi(this.putFontSizeSashi);
		//種類区分
		put.setPutTypeKbn(!this.uraFlag ? HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE : HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA);

		put = this.hmma00823Logic.insertPrintUserType(put);

		if(put != null){
			//保存したユーザ定義用紙を選択状態にする
			this.pRegType1 = HmConst.DM_USER_PAPER;
			this.pRegType2 = put.getPutNo().toString();
		}

		//裏面の場合、ポストカード上部記載文字をなし、切手スペースを無しに強制設定する
		if(this.uraFlag){
			this.putPostCardStr = "2";
			this.putPostSp = true;
		}

		this.firstFlg = true;

		return Hmma00802Page.class;

	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

}
