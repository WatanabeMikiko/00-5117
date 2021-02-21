/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CreditSettleActingInfoDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoVeritransDao;
import jp.co.groony.hm.dao.CreditSettleActingInfoRobotPaymentDao;
import jp.co.groony.hm.dao.CreditSettleFeeDao;
import jp.co.groony.hm.dao.EcCustomerMailBodyDao;
import jp.co.groony.hm.dto.CreditSettleFeeDto;


/**
 * 決済手数料一覧
 *
 * @author ikemoto
 */
public class Hmma09071Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * クレジット決済手数料DAO
	 *
	 */
	public CreditSettleFeeDao creditSettleFeeDao;

	/**
	 * ECサイト購入者宛て手続き完了メールDAO
	 *
	 */
	public EcCustomerMailBodyDao ecCustomerMailBodyDao;

	/**
	 * クレジット決済画面への遷移情報DAO
	 *
	 */
	public CreditSettleActingInfoDao creditSettleActingInfoDao;

	/**
	 * ベリトランス クレジット決済画面への遷移情報DAO
	 *
	 */
	public CreditSettleActingInfoVeritransDao creditSettleActingInfoVeritransDao;

	/**
	 * ROBOT_PAYMENT クレジット決済画面への遷移情報DAO
	 *
	 */
	public CreditSettleActingInfoRobotPaymentDao creditSettleActingInfoRobotPaymentDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * クレジット決済画面への遷移情報の更新
	 * @param page
	 */
	public List<CreditSettleFeeDto> getCreditSettleFeeDtoList(Integer companyCd) {

		return creditSettleFeeDao.selectByCompanyCd(companyCd);
	}

	/**
	 * １件削除
	 * @param page
	 */
	public void deleteCreditSettleFeeDto(Integer companyCd, String csfMethodCd) {

		CreditSettleFeeDto creditSettleFeeDto = new CreditSettleFeeDto();
		creditSettleFeeDto.setCompanyCd(companyCd);
		creditSettleFeeDto.setCsfMethodCd(csfMethodCd);
		creditSettleFeeDao.delete(creditSettleFeeDto);

		//削除するときにec_customer_mail_bodyも削除（配送完了があるので外部キー貼れなかった）
		ecCustomerMailBodyDao.deleteByEcmMethodCd(companyCd, csfMethodCd);

		//クレジットカードの場合は決済代行会社も削除
		if (HmConst.SETTLEMENT_CREDIT.equals(csfMethodCd)) {
			creditSettleActingInfoDao.deleteByCompanyCd(companyCd);
		}
		else if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(csfMethodCd)) {
			creditSettleActingInfoVeritransDao.deleteByCompanyCd(companyCd);
		}
		else if (HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(csfMethodCd)) {
			creditSettleActingInfoRobotPaymentDao.deleteByCompanyCd(companyCd);
		}
	}
}
