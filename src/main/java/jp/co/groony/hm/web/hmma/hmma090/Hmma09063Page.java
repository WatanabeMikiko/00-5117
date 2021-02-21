/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 *
 * ECサイト 自動送信メール内容
 * @author ikemoto
 *
 */
public class Hmma09063Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * ECサイト購入者宛て手続き完了メール一覧
	 */
	@PageScope
	public List<EcCustomerMailBodyDto> ecCustomerMailBodyDtoItems;
	@PageScope
	public int ecCustomerMailBodyDtoIndex;

	/**
	 * 決済方法名
	 */
	@PageScope
	public String ecmMethodName;

	/**
	 * 決済方法コード
	 */
	@SubapplicationScope
	public String ecmMethodCd;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09063Logic hmma09063Logic;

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

		if (ecCustomerMailBodyDtoItems == null) {
			ecCustomerMailBodyDtoItems = hmma09063Logic.getEcCustomerMailBodyDtoList(getHansokuUserDto().getCompanyCd());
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
	 * 編集ボタン
	 *
	 * @return
	 */
	public Class doHmma09064() {

		if (ecCustomerMailBodyDtoItems != null) {
			ecmMethodCd = ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd();
			return Hmma09064Page.class;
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
	 * 編集ボタンのonclick
	 * @return
	 */
	public String getdoHmma09064LinkOnclick() {

		if (ecCustomerMailBodyDtoItems != null) {
			return "linkSubmit('includeChildBody:hmma09063Form:ecCustomerMailBodyDtoItems:" + ecCustomerMailBodyDtoIndex + ":doHmma09064')";
		}

		return "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getecCustomerMailBodyRowStyleClass() {
		return (this.ecCustomerMailBodyDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}

	/**
	 * 自動送信有り
	 *
	 * @return
	 */
	public boolean isSendFlg() {

		if (ecCustomerMailBodyDtoItems != null) {
			if (ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).isEcmSendFlg()) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 配送完了
	 * @return
	 */
	public boolean isDeliveryComplete() {

		if (ecCustomerMailBodyDtoItems != null) {
			if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 件名
	 * @return
	 */
	public String getecmTitle() {

		if (ecCustomerMailBodyDtoItems != null) {
			if (GrStr.isBlank(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmTitle())) {

				//クレジットカードでの購入者宛てメールタイトル"
				if (HmConst.SETTLEMENT_CREDIT.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())
						|| HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())
						|| HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {

					return hmCommonLogic.getStrParam(null, null, HmConst.EC_CARD_COMPLETE_SUBJECT);
				//コンビニ決済での購入者宛てメールタイトル"
				} else if (HmConst.SETTLEMENT_CONVENI.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {

					return hmCommonLogic.getStrParam(null, null, HmConst.EC_CONVENI_COMPLETE_SUBJECT);
				//銀行振込での購入者宛てメールタイトル"
				} else if (HmConst.SETTLEMENT_BANK.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {

					return hmCommonLogic.getStrParam(null, null, HmConst.EC_BANK_COMPLETE_SUBJECT);
				//代引きでの購入者宛てメールタイトル"
				} else if (HmConst.SETTLEMENT_ACT.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {

					return hmCommonLogic.getStrParam(null, null, HmConst.EC_ACT_COMPLETE_SUBJECT);
				//配送完了での購入者宛てメールタイトル"
				} else if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmMethodCd())) {

					return hmCommonLogic.getStrParam(null, null, HmConst.EC_DELIVERY_COMPLETE_SUBJECT);
				}

			} else {
				return ecCustomerMailBodyDtoItems.get(ecCustomerMailBodyDtoIndex).getEcmTitle();
			}
		}
		return "";
	}
}
