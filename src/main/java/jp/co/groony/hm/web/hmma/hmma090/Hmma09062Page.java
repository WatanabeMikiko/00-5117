/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcPurchaseCompleteMailAddressDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *
 * ECサイト メール通知
 * @author ikemoto
 *
 */
public class Hmma09062Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 購入手続き完了を通知する店舗管理者のメールアドレス一覧
	 */
	@PageScope
	public List<EcPurchaseCompleteMailAddressDto> ecPurchaseCompleteMailAddressDtoItems;
	@PageScope
	public int ecPurchaseCompleteMailAddressDtoIndex;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	@Required(target="doUpdate")
	public String epcmMailAddress;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09062Logic hmma09062Logic;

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

		if (ecPurchaseCompleteMailAddressDtoItems == null) {
			ecPurchaseCompleteMailAddressDtoItems = hmma09062Logic.getEcPurchaseCompleteMailAddressDtoList(getHansokuUserDto().getCompanyCd());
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
	 * １行追加
	 *
	 * @return
	 */
	public Class doAddRow() {

		if (ecPurchaseCompleteMailAddressDtoItems == null) {
			ecPurchaseCompleteMailAddressDtoItems = new ArrayList<EcPurchaseCompleteMailAddressDto>();
		}
		ecPurchaseCompleteMailAddressDtoItems.add(new EcPurchaseCompleteMailAddressDto());
		return null;
	}
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() throws IOException {

		//更新処理
		hmma09062Logic.doUpdate(this);
		FacesMessageUtil.addInfoMessage("Iapp1919");

		return null;
	}

	/**
	 * 削除ボタン
	 * @return
	 */
	public Class doDeleteRow() {

		if (ecPurchaseCompleteMailAddressDtoItems != null) {
    		hmma09062Logic.doDeleteRow(getHansokuUserDto().getCompanyCd(),
    				ecPurchaseCompleteMailAddressDtoItems.get(ecPurchaseCompleteMailAddressDtoIndex).getEpcmMailAddress());

    		ecPurchaseCompleteMailAddressDtoItems.remove(ecPurchaseCompleteMailAddressDtoIndex);
		}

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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * メールアドレス追加可
	 */
	public boolean isAddRowAble() {

		if (ecPurchaseCompleteMailAddressDtoItems != null) {
			if (ecPurchaseCompleteMailAddressDtoItems.size() >= 30) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 削除ボタンのonclick
	 * @return
	 */
	public String getdoDeleteRowLinkOnclick() {

		if (ecPurchaseCompleteMailAddressDtoItems != null) {
			return "linkSubmit('includeChildBody:hmma09062Form:ecPurchaseCompleteMailAddressDtoItems:" + ecPurchaseCompleteMailAddressDtoIndex + ":doDeleteRow')";
		}

		return "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getecPurchaseCompleteMailAddressRowStyleClass() {
		return (this.ecPurchaseCompleteMailAddressDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

}
