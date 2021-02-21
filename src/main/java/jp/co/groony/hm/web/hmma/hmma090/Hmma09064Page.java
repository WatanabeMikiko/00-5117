/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 *
 * ECサイト 自動送信メール内容 編集
 * @author ikemoto
 *
 */
public class Hmma09064Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 */
	@SubapplicationScope
	public EcCustomerMailBodyDto ecCustomerMailBodyDto;

	/**
	 * 決済方法コード
	 */
	@SubapplicationScope
	public String ecmMethodCd;

	/**
	 * 自動送信設定する
	 */
	@SubapplicationScope
	public boolean ecmSendFlg;

	/**
	 * 件名
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doUpdate")
	@Required(target="doUpdate")
	public String ecmTitle;

	/**
	 * 本文
	 */
	@SubapplicationScope
	@Length(maximum=2000, target="doUpdate")
	@Required(target="doUpdate")
	public String ecmBodyText;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09064Logic hmma09064Logic;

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

		if (ecCustomerMailBodyDto.getCompanyCd() == null) {

    		ecCustomerMailBodyDto = hmma09064Logic.getEcCustomerMailBodyDto(getHansokuUserDto().getCompanyCd(), ecmMethodCd);

    		if (ecCustomerMailBodyDto != null) {

            	//自動送信設定する
            	ecmSendFlg = ecCustomerMailBodyDto.isEcmSendFlg();
            	//件名
    			ecmTitle = ecCustomerMailBodyDto.getEcmTitle();
            	//本文
    			ecmBodyText = ecCustomerMailBodyDto.getEcmBodyText();

    		//デフォルト値
    		} else {

            	//自動送信設定する
            	ecmSendFlg = false;
            	//件名
    			ecmTitle = hmma09064Logic.getDefaultMailTitle(ecmMethodCd);
            	//本文
    			ecmBodyText = hmma09064Logic.getDefaultMailBody(ecmMethodCd);

    			ecCustomerMailBodyDto = new EcCustomerMailBodyDto();
    			ecCustomerMailBodyDto.setCompanyCd(getHansokuUserDto().getCompanyCd());
    			ecCustomerMailBodyDto.setEcmBodyText(ecmBodyText);
    			ecCustomerMailBodyDto.setEcmMethodCd(ecmMethodCd);
    			ecCustomerMailBodyDto.setEcmSendFlg(ecmSendFlg);
    			ecCustomerMailBodyDto.setEcmTitle(ecmTitle);

    		}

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
	 * プレビュー
	 *
	 * @return
	 */
	public Class doHmma09065() {

		return Hmma09065Page.class;
	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE, properties="ecCustomerMailBodyDto")
	public Class doUpdate() throws IOException {

		//更新処理
		hmma09064Logic.doUpdate(this);

		return Hmma09063Page.class;
	}

	/**
	 * 自動送信メール内容一覧
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE, properties="ecCustomerMailBodyDto")
	public Class doHmma09063() {

		return Hmma09063Page.class;
	}


	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * クレジットカード
	 */
	public boolean isCreditCard() {

		if (HmConst.SETTLEMENT_CREDIT.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecmMethodCd)) {
			return true;
		}
		return false;
	}
	/**
	 * コンビニ決済
	 */
	public boolean isConveni() {

		if (HmConst.SETTLEMENT_CONVENI.equals(ecmMethodCd)) {
			return true;
		}
		return false;
	}
	/**
	 * 銀行振込
	 */
	public boolean isBank() {

		if (HmConst.SETTLEMENT_BANK.equals(ecmMethodCd)) {
			return true;
		}
		return false;
	}
	/**
	 * 代引き
	 */
	public boolean isAct() {

		if (HmConst.SETTLEMENT_ACT.equals(ecmMethodCd)) {
			return true;
		}
		return false;
	}
	/**
	 * 配送完了
	 */
	public boolean isDelivery() {

		if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecmMethodCd)) {
			return true;
		}
		return false;
	}

}
