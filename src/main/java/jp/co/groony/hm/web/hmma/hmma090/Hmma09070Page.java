/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;

/**
 *
 * 決済代行会社設定
 * @author ikemoto
 *
 */
public class Hmma09070Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 決済画面URL
	 */
	@PageScope
	@RegularExpression( messageId="Eapp6002",pattern = HmConst.PATTERN_URL, target="doUpdate")
	@Length(maximum=500, target="doUpdate")
	public String csaiSettleUrl;

	/**
	 * 契約コード
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String csaiContractCode;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09070Logic hmma09070Logic;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09080";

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

		CreditSettleActingInfoDto CreditSettleActingInfoDto = hmma09070Logic.getCreditSettleActingInfoDto(this.getHansokuUserDto().getCompanyCd());
		if (CreditSettleActingInfoDto != null) {

        	//決済画面URL
        	csaiSettleUrl = CreditSettleActingInfoDto.getCsaiSettleUrl();
        	//契約コード
        	csaiContractCode = CreditSettleActingInfoDto.getCsaiContractCode();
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
		hmma09070Logic.doUpdate(this);
		FacesMessageUtil.addInfoMessage("Iapp1918");

		return null;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/

}
