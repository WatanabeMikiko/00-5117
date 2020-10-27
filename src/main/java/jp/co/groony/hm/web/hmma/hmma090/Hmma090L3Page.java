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
 * 保険対象商品割引設定
 *
 * @author h.takahashi
 *
 */
public class Hmma090L3Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma090L3Logic hmma090L3Logic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 保険対象商品割引設定（true：割引可、false：割引不可）
	 */
	@PageScope
	public Boolean insuranceDiscountFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.insuranceDiscountFlg =
			this.hmma090L3Logic.getInsuranceDiscountFlg(this.hansokuUserDto.getCompanyCd());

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
		hmma090L3Logic.update(this.insuranceDiscountFlg, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1980");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
