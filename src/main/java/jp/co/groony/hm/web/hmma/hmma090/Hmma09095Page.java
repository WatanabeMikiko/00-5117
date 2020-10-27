/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *
 * 社販設定
 * @author ikemoto
 *
 */
public class Hmma09095Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma09095Logic hmma09095Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09080";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 社販フラグ（true：有効、false：無効）
	 */
	@PageScope
	public Boolean companySalesFlag;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09095Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		this.companySalesFlag =
			this.hmma09095Logic.getCompanySalesFlag(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;

	}



	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 更新
	 * @return
	 */
	public String doUpdate() throws IOException {

		//更新処理
		hmma09095Logic.update(this.companySalesFlag, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1921");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
