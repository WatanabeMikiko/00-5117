/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EcCustomerMailBodyDao;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;



/**
 * ECサイト 自動送信メール内容 編集
 *
 * @author ikemoto
 */
public class Hmma09064Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ECサイト購入者宛て手続き完了メール
	 */
	public EcCustomerMailBodyDao ecCustomerMailBodyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 手続き完了メールの取得
	 */
	public EcCustomerMailBodyDto getEcCustomerMailBodyDto(Integer companyCd, String ecmMethodCd) {
		return ecCustomerMailBodyDao.selectByEcmMethodCd(companyCd, ecmMethodCd);
	}

	/**
	 * デフォルトメール件名
	 * @param ecmMethodCd
	 * @return
	 */
	public String getDefaultMailTitle(String ecmMethodCd) {

		//クレジットカード
		if (HmConst.SETTLEMENT_CREDIT.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_CARD_COMPLETE_SUBJECT);

		//コンビニ決済
		} else if (HmConst.SETTLEMENT_CONVENI.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_CONVENI_COMPLETE_SUBJECT);

		//銀行振込
		} else if (HmConst.SETTLEMENT_BANK.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_BANK_COMPLETE_SUBJECT);

		//代引き
		} else if (HmConst.SETTLEMENT_ACT.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_ACT_COMPLETE_SUBJECT);

		//配送完了
		} else if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_DELIVERY_COMPLETE_SUBJECT);

		}

		return "";
	}

	/**
	 * デフォルトメール本文
	 * @param ecmMethodCd
	 * @return
	 */
	public String getDefaultMailBody(String ecmMethodCd) {

		//クレジットカード
		if (HmConst.SETTLEMENT_CREDIT.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecmMethodCd) || HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_CARD_COMPLETE_BODY);

		//コンビニ決済
		} else if (HmConst.SETTLEMENT_CONVENI.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_CONVENI_COMPLETE_BODY);

		//銀行振込
		} else if (HmConst.SETTLEMENT_BANK.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_BANK_COMPLETE_BODY);

		//代引き
		} else if (HmConst.SETTLEMENT_ACT.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_ACT_COMPLETE_BODY);

		//配送完了
		} else if (HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE.equals(ecmMethodCd)) {

			return hmCommonLogic.getStrParam(null, null, HmConst.EC_DELIVERY_COMPLETE_BODY);

		}

		return "";
	}

	/**
	 * 更新
	 *
	 * @param page
	 */
	public void doUpdate(Hmma09064Page page) {

		EcCustomerMailBodyDto ecCustomerMailBodyDto = ecCustomerMailBodyDao.selectByEcmMethodCd(page.getHansokuUserDto().getCompanyCd(), page.ecmMethodCd);

		if (ecCustomerMailBodyDto == null) {
			ecCustomerMailBodyDto = new EcCustomerMailBodyDto();

        	ecCustomerMailBodyDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        	ecCustomerMailBodyDto.setEcmMethodCd(page.ecmMethodCd);
        	ecCustomerMailBodyDto.setEcmSendFlg(page.ecmSendFlg);
        	ecCustomerMailBodyDto.setEcmBodyText(page.ecmBodyText);
        	ecCustomerMailBodyDto.setEcmTitle(page.ecmTitle);
        	ecCustomerMailBodyDao.insert(ecCustomerMailBodyDto);
		} else {

        	ecCustomerMailBodyDto.setEcmSendFlg(page.ecmSendFlg);
        	ecCustomerMailBodyDto.setEcmBodyText(page.ecmBodyText);
        	ecCustomerMailBodyDto.setEcmTitle(page.ecmTitle);
        	ecCustomerMailBodyDao.update(ecCustomerMailBodyDto);
		}


	}
}
