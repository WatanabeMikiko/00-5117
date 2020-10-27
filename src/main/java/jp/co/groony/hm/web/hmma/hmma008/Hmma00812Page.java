package jp.co.groony.hm.web.hmma.hmma008;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;

/**
 * 用紙設定
 * @author shirokawa
 */
public class Hmma00812Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 用紙サイズ（縦）
	 */
	@PageScope
	@Required(target="doNext")
	@LongRange(minimum = 100, maximum = 297, target="doNext")
	public double inputPutFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@PageScope
	@Required(target="doNext")
	@LongRange(minimum = 90, maximum = 210, target="doNext")
	public double inputPutFormX;

	/**
	 * テキストの向き
	 */
	@PageScope
	public Boolean inputPutTextDest;

	/**
	 * ポストカード上部記載文字
	 */
	@PageScope
	public String inputPutPostCardStr;

	/**
	 * 郵便番号枠
	 */
	@PageScope
	public String inputPutAddWaku;

	/**
	 * 切手スペース
	 */
	@PageScope
	public Boolean inputPutPostSp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00802";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期表示
	 *
	 * @return
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.inputPutFormY = this.putFormY;
		this.inputPutFormX = this.putFormX;
		this.inputPutTextDest = this.putTextDest;
		this.inputPutPostCardStr = this.putPostCardStr;
		this.inputPutAddWaku = this.putAddWaku;
		this.inputPutPostSp = this.putPostSp;

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority(PAGE_ID);

		return null;
	}

	public Class<?> doHmma00802(){
		return Hmma00802Page.class;
	}

	public Class<?> doConfirm(){

		this.putFormY = this.inputPutFormY;
		this.putFormX = this.inputPutFormX;
		this.putTextDest = this.inputPutTextDest;
		this.putPostCardStr = this.inputPutPostCardStr;
		this.putAddWaku = this.inputPutAddWaku;
		this.putPostSp = this.inputPutPostSp;

		this.initFormFlg = true;

		return Hmma00802Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
