/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 *
 * チケットID入力設定
 * @author ikemoto
 *
 */
public class Hmma09096Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma09096Logic hmma09096Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09080";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * コースチケットID入力有無（true：有効、false：無効）
	 */
	@PageScope
	public Boolean courseTicketsIdInputFlg;

	/**
	 * チャージチケットID入力有無（true：有効、false：無効）
	 */
	@PageScope
	public Boolean chargeTicketsIdInputFlg;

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
			appFunctionCds = hmma09096Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.hmma09096Logic.getPosSystemManageCompanyDto(this.hansokuUserDto.getCompanyCd());
		if (posSystemManageCompanyDto != null) {
			if (posSystemManageCompanyDto.isCourseTicketsIdInputFlg() != null) {
				courseTicketsIdInputFlg = posSystemManageCompanyDto.isCourseTicketsIdInputFlg();
			} else {
				courseTicketsIdInputFlg = false;
			}

			if (posSystemManageCompanyDto.isChargeTicketsIdInputFlg() != null) {
				chargeTicketsIdInputFlg = posSystemManageCompanyDto.isChargeTicketsIdInputFlg();
			} else {
				chargeTicketsIdInputFlg = false;
			}

		} else {
			courseTicketsIdInputFlg = false;
			chargeTicketsIdInputFlg = false;
		}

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
		hmma09096Logic.update(this.courseTicketsIdInputFlg, this.chargeTicketsIdInputFlg, this.hansokuUserDto);

		FacesMessageUtil.addInfoMessage("Iapp1922");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
