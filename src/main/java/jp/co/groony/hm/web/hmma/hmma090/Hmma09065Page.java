/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 *
 * ECサイト 自動送信メール内容 プレビュー
 * @author ikemoto
 *
 */
public class Hmma09065Page extends Hmma090Page  {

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
	 * 差出人
	 */
	@SubapplicationScope
	public String ecmSender;

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String ecmTitle;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String ecmBodyText;

	/**
	 * 本文プレビュー
	 */
	@PageScope
	public String preViewecmBodyText;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09065Logic hmma09065Logic;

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

		preViewecmBodyText = ecmBodyText;
		//連絡先メールアドレス
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_CONTACT) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_CONTACT, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.shop.mailaddress"));
		}
		//店舗名
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_SHOP) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_SHOP, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.shop"));
		}

		//顧客名
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_NAME) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_NAME, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.name") );
		}
		//顧客住所
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_ADDRESS) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_ADDRESS, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.address") );
		}
		//顧客電話番号
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_TEL) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_TEL, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.tel") );
		}


		//購入商品
		if (preViewecmBodyText.indexOf(HmConst.EC_MAIL_BODY_LABEL_ORDER) != -1) {
			preViewecmBodyText = preViewecmBodyText.replace( HmConst.EC_MAIL_BODY_LABEL_ORDER, hmCommonLogic.getStrParam(null, null, "ec.mail.body.sample.order") );

			//決済方法名
			String settleMethodName;
			//配送完了ならば決済方法はクレジット
			if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecmMethodCd)) {
				settleMethodName = hmma09065Logic.getSettleMethodName(ecmMethodCd);	// クレジット＝イプシロン では決め打てなくなったので配送完了の場合もecmMethodCdで名称取得する
			} else {
				settleMethodName = hmma09065Logic.getSettleMethodName(ecmMethodCd);
			}
			preViewecmBodyText = preViewecmBodyText.replace( "{method}", settleMethodName );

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
	 * 編集
	 *
	 * @return
	 */
	public Class doHmma09064() {

		return Hmma09064Page.class;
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

		if (HmConst.SETTLEMENT_CREDIT.equals(ecmMethodCd) ||
				HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecmMethodCd) ||
				HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecmMethodCd)) {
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
