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
 * 診療詳細設定
 *
 * @author h.takahashi
 *
 */
public class Hmma090L0Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma090L0Logic hmma090L0Logic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 診療詳細使用有無（true：有効、false：無効）
	 */
	@PageScope
	public Boolean useMedicalDetailKbn;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.useMedicalDetailKbn =
			this.hmma090L0Logic.getUseMedicalDetailKbn(this.hansokuUserDto.getCompanyCd());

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
		hmma090L0Logic.update(this.useMedicalDetailKbn, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1978");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
