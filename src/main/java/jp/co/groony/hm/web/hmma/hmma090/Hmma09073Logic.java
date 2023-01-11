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
import jp.co.groony.hm.dao.CreditSettleFeeRangeDao;
import jp.co.groony.hm.dto.CreditSettleActingInfoDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;
import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;
import jp.co.groony.hm.dto.CreditSettleFeeDto;
import jp.co.groony.hm.dto.CreditSettleFeeRangeDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 決済手数料編集
 *
 * @author ikemoto
 */
public class Hmma09073Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/


	/**
	 * クレジット決済手数料DAO
	 *
	 */
	public CreditSettleFeeDao creditSettleFeeDao;

	/**
	 * クレジット決済手数料範囲指定DAO
	 *
	 */
	public CreditSettleFeeRangeDao creditSettleFeeRangeDao;

	/**
	 * クレジット決済画面への遷移情報DAO
	 *
	 */
	public CreditSettleActingInfoDao creditSettleActingInfoDao;

	/**
	 * クレジット決済画面への遷移情報DAO（ベリトランス）
	 *
	 */
	public CreditSettleActingInfoVeritransDao creditSettleActingInfoVeritransDao;

	/**
	 * クレジット決済画面への遷移情報DAO（ROBOTPAYMENT）
	 *
	 */
	public CreditSettleActingInfoRobotPaymentDao creditSettleActingInfoRobotPaymentDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 決済手数料の取得
	 */
	public CreditSettleFeeDto getCreditSettleFeeDto(Integer companyCd, String csfMethodCd) {

		return creditSettleFeeDao.selectByCompanyCdMethod(companyCd, csfMethodCd);
	}

	/**
	 * 決済手数料範囲指定の取得
	 */
	public List<CreditSettleFeeRangeDto> getCreditSettleFeeRangeDtoList(Integer companyCd, String csfMethodCd) {

		return creditSettleFeeRangeDao.selectCsfrFeeByMethodCd(companyCd, csfMethodCd);
	}

	/**
	 * 更新
	 * @param page
	 */
	public void doUpdate(Hmma09073Page page) throws SRuntimeException {

		//エラーチェック
		validate(page);

		//クレジット決済手数料の更新
		CreditSettleFeeDto creditSettleFeeDto = getCreditSettleFeeDto(page.getHansokuUserDto().getCompanyCd(), page.paramCsfMethodCd);
        //決済手数料区分
        creditSettleFeeDto.setCsfFeeKbn(page.csfFeeKbn);
        //決済手数料一律料金
		if (HmConst.UNIFORMLY_FEE.equals(page.csfFeeKbn)) {
			creditSettleFeeDto.setCsfUniformlyFee(page.csfUniformlyFee);
		} else {
			creditSettleFeeDto.setCsfUniformlyFee(null);
		}
        //手数料計算方法
        creditSettleFeeDto.setCsfCalculationKbn(page.csfCalculationKbn);

        //備考表示有り
        if (page.csfExceptionFlg) {
        	creditSettleFeeDto.setCsfExceptionFlg(true);
        } else {
        	creditSettleFeeDto.setCsfExceptionFlg(false);
        }
    	//備考
    	creditSettleFeeDto.setCsfExceptionText(page.csfExceptionText);

		creditSettleFeeDao.update(creditSettleFeeDto);

		//クレジット決済手数料範囲指定を削除
		creditSettleFeeRangeDao.deleteCsfrFeeByMethodCd(page.getHansokuUserDto().getCompanyCd(), page.paramCsfMethodCd);

		//クレジット決済手数料範囲指定
		if (HmConst.RANGE_FEE.equals(page.csfFeeKbn)) {

			//0円以上
			CreditSettleFeeRangeDto firstCreditSettleFeeRangeDto = new CreditSettleFeeRangeDto();
			firstCreditSettleFeeRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//決済方法
            firstCreditSettleFeeRangeDto.setCsfrMethodCd(page.csfMethodCd);
            //開始金額（以上）
            firstCreditSettleFeeRangeDto.setCsfrFromMoney(0);
            //終了金額（未満）
            firstCreditSettleFeeRangeDto.setCsfrToMoney(page.csfrToMoneyFirst);
            //決済手数料
            firstCreditSettleFeeRangeDto.setCsfrFee(page.csfrFeeFirst);
       		creditSettleFeeRangeDao.insert(firstCreditSettleFeeRangeDto);

    		Integer preCsfrToMoney = page.csfrToMoneyFirst;
    		for (CreditSettleFeeRangeDto creditSettleFeeRangeDto : page.creditSettleFeeRangeItems) {
        		creditSettleFeeRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        		//決済方法
                creditSettleFeeRangeDto.setCsfrMethodCd(page.csfMethodCd);
                //開始金額（以上）
                creditSettleFeeRangeDto.setCsfrFromMoney(preCsfrToMoney);
        		creditSettleFeeRangeDao.insert(creditSettleFeeRangeDto);
    			//金額の保持
    			preCsfrToMoney = creditSettleFeeRangeDto.getCsfrToMoney();
    		}

    		//上記金額以上
			CreditSettleFeeRangeDto endCreditSettleFeeRangeDto = new CreditSettleFeeRangeDto();
			endCreditSettleFeeRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//決済方法
            endCreditSettleFeeRangeDto.setCsfrMethodCd(page.csfMethodCd);
            //開始金額（以上）
            endCreditSettleFeeRangeDto.setCsfrFromMoney(preCsfrToMoney);
            //終了金額（未満）
            endCreditSettleFeeRangeDto.setCsfrToMoney(999999999);
            //決済手数料
            endCreditSettleFeeRangeDto.setCsfrFee(page.feeRangeOverMoney);
       		creditSettleFeeRangeDao.insert(endCreditSettleFeeRangeDto);

		}

		//クレジットカードの場合のみ
		if (HmConst.SETTLEMENT_CREDIT.equals(page.csfMethodCd) && !GrStr.isBlank(page.csaiSettleUrl) && !GrStr.isBlank(page.csaiContractCode)) {
    		//決済代行会社
    		//（以前、別画面にしてたので既にデータが存在するためinsertも実装している）
    		CreditSettleActingInfoDto creditSettleActingInfoDto = new CreditSettleActingInfoDto();
    		creditSettleActingInfoDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    		creditSettleActingInfoDto.setCsaiSettleUrl(page.csaiSettleUrl);
    		creditSettleActingInfoDto.setCsaiContractCode(page.csaiContractCode);
    		creditSettleActingInfoDto.setCsaiUse3dsecure(page.csaiUse3dsecure);
    		creditSettleActingInfoDto.setCsai3dsecureVersion(page.csai3dsecureVersion);

    		if (creditSettleActingInfoDao.selectById(page.getHansokuUserDto().getCompanyCd()) == null) {

    			creditSettleActingInfoDao.insert(creditSettleActingInfoDto);
    		} else {

    			creditSettleActingInfoDao.update(creditSettleActingInfoDto);
    		}
		}

		//クレジットカード（ベリトランス）の場合のみ
		else if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(page.csfMethodCd) && !GrStr.isBlank(page.csaivSettleUrl) && !GrStr.isBlank(page.csaivPopServerKey) && !GrStr.isBlank(page.csaivPopClientKey)) {
    		CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto = new CreditSettleActingInfoVeritransDto();
    		creditSettleActingInfoVeritransDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    		creditSettleActingInfoVeritransDto.setCsaivSettleUrl(page.csaivSettleUrl);
    		creditSettleActingInfoVeritransDto.setCsaivPopServerKey(page.csaivPopServerKey);
    		creditSettleActingInfoVeritransDto.setCsaivPopClientKey(page.csaivPopClientKey);
    		creditSettleActingInfoVeritransDto.setCsaivUse3dsecure(page.csaivUse3dsecure);
    		creditSettleActingInfoVeritransDto.setCsaiv3dsecureVersion(page.csaiv3dsecureVersion);
    		if (null == creditSettleActingInfoVeritransDao.selectById(page.getHansokuUserDto().getCompanyCd())) {
    			creditSettleActingInfoVeritransDao.insert(creditSettleActingInfoVeritransDto);
    		} else {
    			creditSettleActingInfoVeritransDao.update(creditSettleActingInfoVeritransDto);
    		}
		}

		//クレジットカード（ROBOTPAYMENT）の場合のみ
		else if (HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(page.csfMethodCd) && !GrStr.isBlank(page.csairpSettleUrl)  && !GrStr.isBlank(page.csairpContractCode) && 0 < page.csairpUpperLimitTotalAmount && 0 < page.csairpLowerLimitTotalAmount) {
    		CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotDto = new CreditSettleActingInfoRobotPaymentDto();
    		creditSettleActingInfoRobotDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    		creditSettleActingInfoRobotDto.setCsairpSettleUrl(page.csairpSettleUrl);
    		creditSettleActingInfoRobotDto.setCsairpContractCode(page.csairpContractCode);
    		creditSettleActingInfoRobotDto.setUpperLimitTotalAmount(page.csairpUpperLimitTotalAmount);
    		creditSettleActingInfoRobotDto.setLowerLimitTotalAmount(page.csairpLowerLimitTotalAmount);
    		creditSettleActingInfoRobotDto.setCsairpUse3dsecure(page.csairpUse3dsecure);
    		if (null == creditSettleActingInfoRobotPaymentDao.selectById(page.getHansokuUserDto().getCompanyCd())) {
    			creditSettleActingInfoRobotPaymentDao.insert(creditSettleActingInfoRobotDto);
    		} else {
    			creditSettleActingInfoRobotPaymentDao.update(creditSettleActingInfoRobotDto);
    		}
		}

	}

	/**
	 * エラーチェック
	 * @param page
	 */
	private void validate(Hmma09073Page page) {

		//一律を選んだ場合、金額は必須
		if (HmConst.UNIFORMLY_FEE.equals(page.csfFeeKbn)) {
			if (page.csfUniformlyFee == null) {
				throw new SRuntimeException("Eapp6004");
			}
		}

		//範囲指定を選んだ場合、金額、手数料は必須
		if (HmConst.RANGE_FEE.equals(page.csfFeeKbn)) {

			//0円から金額
			if (page.csfrToMoneyFirst == null) {
				throw new SRuntimeException("Eapp6005");
			}
			//0円から手数料
			if (page.csfrFeeFirst == null) {
				throw new SRuntimeException("Eapp6005");
			}

			Integer preCsfrToMoney = page.csfrToMoneyFirst;
			boolean preCsfrToMoneyErr = false;
			for (CreditSettleFeeRangeDto creditSettleFeeRangeDto : page.creditSettleFeeRangeItems) {

				//金額
				if (creditSettleFeeRangeDto.getCsfrToMoney() == null) {
					throw new SRuntimeException("Eapp6013");
				}
				//手数料
				if (creditSettleFeeRangeDto.getCsfrFee() == null) {
					throw new SRuntimeException("Eapp6013");
				}
				//金額の大小関係
				if (preCsfrToMoney >= creditSettleFeeRangeDto.getCsfrToMoney()) {
					preCsfrToMoneyErr = true;
					break;
				}
				//金額の保持
				preCsfrToMoney = creditSettleFeeRangeDto.getCsfrToMoney();
			}

			//0円から金額が0円
			if (page.csfrToMoneyFirst == 0) {
    			preCsfrToMoneyErr = true;
			}

			if (preCsfrToMoneyErr) {
				throw new SRuntimeException("Eapp6007");
			}

			//上記金額以上
			if (page.feeRangeOverMoney == null) {
				throw new SRuntimeException("Eapp6006");
			}
		}

		//備考
		if (page.csfExceptionFlg && GrStr.isBlank(page.csfExceptionText)) {
			throw new SRuntimeException("Eapp6012");
		}

		//クレジットカードの場合は決済代行会社が必須
		if (HmConst.SETTLEMENT_CREDIT.equals(page.csfMethodCd)) {
			if (GrStr.isBlank(page.csaiSettleUrl)) {
				throw new SRuntimeException("Eapp1925");
			}
			if (GrStr.isBlank(page.csaiContractCode)) {
				throw new SRuntimeException("Eapp1926");
			}
			if (false == validate3dsecureParamEpsilon(page.csaiUse3dsecure, page.csai3dsecureVersion)) {
				throw new SRuntimeException("Eapp1996");
			}
		}
		if (HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(page.csfMethodCd)) {
			if (GrStr.isBlank(page.csaivSettleUrl)) {
				throw new SRuntimeException("Eapp1988");
			}
			if (GrStr.isBlank(page.csaivPopServerKey)) {
				throw new SRuntimeException("Eapp1989");
			}
			if (GrStr.isBlank(page.csaivPopClientKey)) {
				throw new SRuntimeException("Eapp1990");
			}
			if (false == validate3dsecureParamVeritrans(page.csaivUse3dsecure, page.csaiv3dsecureVersion)) {
				throw new SRuntimeException("Eapp1995");
			}
		}
		if (HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(page.csfMethodCd)) {
			if (GrStr.isBlank(page.csairpSettleUrl)) {
				throw new SRuntimeException("Eapp1991");
			}
			if (GrStr.isBlank(page.csairpContractCode)) {
				throw new SRuntimeException("Eapp1992");
			}
			if (page.csairpUpperLimitTotalAmount < 0) {
				throw new SRuntimeException("Eapp1993");
			}
			if (page.csairpLowerLimitTotalAmount < 0) {
				throw new SRuntimeException("Eapp1994");
			}
		}
	}

	/**
	 * クレジット決済画面への遷移情報の取得
	 */
	public CreditSettleActingInfoDto getCreditSettleActingInfoDto(Integer companyCd) {
		return creditSettleActingInfoDao.selectById(companyCd);
	}

	/**
	 * クレジット決済画面への遷移情報の取得（ベリトランス）
	 */
	public CreditSettleActingInfoVeritransDto getCreditSettleActingInfoVeritransDto(Integer companyCd) {
		return creditSettleActingInfoVeritransDao.selectById(companyCd);
	}

	/**
	 * クレジット決済画面への遷移情報の取得（ROBOTPAYMENT）
	 */
	public CreditSettleActingInfoRobotPaymentDto getCreditSettleActingInfoRobotPaymentDto(Integer companyCd) {
		return creditSettleActingInfoRobotPaymentDao.selectById(companyCd);
	}

}
