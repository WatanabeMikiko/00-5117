/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettleFeeDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 決済手数料一覧
 * @author ikemoto
 *
 */
public class Hmma09071Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 決済方法
	 */
	@PageScope
	public String csfMethodName;

	/**
	 * クレジット決済手数料一覧
	 */
	@PageScope
	public List<CreditSettleFeeDto> creditSettleFeeItems;
	@PageScope
	public int creditSettleFeeIndex;

	/**
	 * 決済手数料一律料金
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer csfUniformlyFee;

	/**
	 * 新規追加可能
	 */
	@PageScope
	public boolean addAble;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 編集画面へ渡す決済方法コード
	 */
	@SubapplicationScope
	public String paramCsfMethodCd;

	/**
	 * 画面ロジック
	 */
	public transient Hmma09071Logic hmma09071Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09033";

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
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//決済手数料一覧の取得
		creditSettleFeeItems = hmma09071Logic.getCreditSettleFeeDtoList(this.getHansokuUserDto().getCompanyCd());

		//全ての決済方法が登録されている場合は新規追加はできない
		if (creditSettleFeeItems == null || creditSettleFeeItems.size() == 0) {
			addAble = true;
		} else if (creditSettleFeeItems.size() == this.hmCommonLogic.getFormList(null, HmConst.HCD_CREDIT_SETTLE_METHOD).size()) {
			addAble = false;
		} else {
			addAble = true;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 新規追加画面遷移
	 * @return
	 */
	public Class doHmma09072() {

		return Hmma09072Page.class;
	}

	/**
	 * 編集ボタン
	 * @return
	 */
	public Class doHmma09073() {

		paramCsfMethodCd = creditSettleFeeItems.get(creditSettleFeeIndex).getCsfMethodCd();

		return Hmma09073Page.class;
	}

	/**
	 * 削除ボタン
	 *
	 * @return
	 */
	public Class doDelete() {

		//削除するときにec_customer_mail_bodyも削除（配送完了があるので外部キー貼れなかった）
		hmma09071Logic.deleteCreditSettleFeeDto(getHansokuUserDto().getCompanyCd(),
				creditSettleFeeItems.get(creditSettleFeeIndex).getCsfMethodCd());

		return Hmma09071Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	public String getFeerowStyleClass(){

		return (this.creditSettleFeeIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * 決済種別が無料
	 * @return
	 */
	public boolean isFree(){

		if (creditSettleFeeItems == null) {
			return false;
		}
		if (creditSettleFeeItems.get(creditSettleFeeIndex).getCsfFeeKbn() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 決済種別が一律
	 * @return
	 */
	public boolean isUniformly(){

		if (creditSettleFeeItems == null) {
			return false;
		}
		if (creditSettleFeeItems.get(creditSettleFeeIndex).getCsfFeeKbn() == 2) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 決済種別が範囲指定
	 * @return
	 */
	public boolean isRange(){

		if (creditSettleFeeItems == null) {
			return false;
		}
		if (creditSettleFeeItems.get(creditSettleFeeIndex).getCsfFeeKbn() == 3) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma09073LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09071Form:creditSettleFeeItems:" + creditSettleFeeIndex + ":doHmma09073');";

	}

	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09071Form:creditSettleFeeItems:" + creditSettleFeeIndex + ":doDelete');";

	}


}
