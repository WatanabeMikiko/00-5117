package jp.co.groony.hm.web.hmma.hmma008;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;

/**
 * ユーザ定義用紙新規作成 はがき・封筒
 * @author shirokawa
 */
public class Hmma00822Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙名
	 */
	@SubapplicationScope
	@Required(target="doHmma00823")
	@Length(maximum=100, target="doHmma00823")
	public String putName;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	@Required(target="doHmma00823")
	@LongRange(minimum = 100, maximum = 382, target="doHmma00823")
	public double putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	@Required(target="doHmma00823")
	@LongRange(minimum = 90, maximum = 270, target="doHmma00823")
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
	 * 裏面フラグ
	 */
	@SubapplicationScope
	public boolean uraFlag;

	/**
	 * ラジオボタン
	 */
	@PageScope
	public String paperSizeRadio = "officialPostcard";

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00820";

	/**
	 * 画面ロジック
	 */
	public Hmma00822Logic hmma00822Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> initialize(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//用紙名
		this.putName = null;

		//用紙サイズ（縦）
		this.putFormY = 148d;
		//用紙サイズ（横）
		this.putFormX = 100d;
		//テキストの向き
		this.putTextDest = true;
		//ポストカード上部記載文字
		this.putPostCardStr = "0";
		//郵便番号枠
		this.putAddWaku = "0";
		//切手スペース
		this.putPostSp = true;

		//裏面の場合、ポストカード上部記載文字をなし、切手スペースを無しに強制設定する
		if(this.uraFlag){
			this.putPostCardStr = "2";
			this.putPostSp = true;
		}

		return null;
	}

	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority(PAGE_ID);
		return null;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma00820() {
		return Hmma00820Page.class;
	}

	/**
	 * 保存してデザイン編集
	 * @return
	 */
	public Class<?> doHmma00823(){
		//名前がかぶってるか？
		if(this.hmma00822Logic.isExistsNamePrintUserType(this.getHansokuUserDto().getCompanyCd(), this.putName)){
			FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma00822Form:putName", "Wapp1082", new Object[]{this.putName});
			return null;
		}
		if("officialPostcard".equals(paperSizeRadio)){
			//用紙サイズ（縦）
			this.putFormY = 148d;
			//用紙サイズ（横）
			this.putFormX = 100d;
		}
		return Hmma00823Page.class;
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
