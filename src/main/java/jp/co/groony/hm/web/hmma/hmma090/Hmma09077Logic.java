/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CreditSettlePostageAreaDao;
import jp.co.groony.hm.dao.CreditSettlePostageDao;
import jp.co.groony.hm.dao.CreditSettlePostageRangeAreaDao;
import jp.co.groony.hm.dao.CreditSettlePostageRangeDao;
import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeAreaDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 送料編集
 *
 * @author ikemoto
 */
public class Hmma09077Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 送料DAO
	 *
	 */
	public CreditSettlePostageDao creditSettlePostageDao;

	/**
	 * 送料商品合計金額別DAO
	 *
	 */
	public CreditSettlePostageRangeDao creditSettlePostageRangeDao;

	/**
	 * 送料都道府県別DAO
	 *
	 */
	public CreditSettlePostageAreaDao creditSettlePostageAreaDao;

	/**
	 * 商品金額別の都道府県別送料DAO
	 *
	 */
	public CreditSettlePostageRangeAreaDao creditSettlePostageRangeAreaDao;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 送料の取得
	 */
	public CreditSettlePostageDto getCreditSettlePostageDto(Integer companyCd, Integer cspPostageCd) {

		return creditSettlePostageDao.selectById(companyCd, cspPostageCd);
	}

	/**
	 * 商品金額別の送料の取得
	 */
	public List<CreditSettlePostageRangeDto> getCreditSettlePostageRangeDtoList(Integer companyCd, Integer cspPostageCd) {

		List<CreditSettlePostageRangeDto> creditSettlePostageRangeDtoList = creditSettlePostageRangeDao.selectCsprPostageByPostageCd(companyCd, cspPostageCd);

		if (creditSettlePostageRangeDtoList != null) {

			for (CreditSettlePostageRangeDto creditSettlePostageRangeDto : creditSettlePostageRangeDtoList) {
				//都道府県別送料
				if ("1".equals(creditSettlePostageRangeDto.getCsprPostageKbn())) {

					creditSettlePostageRangeDto.setCreditSettlePostageAreaDtoList(creditSettlePostageRangeAreaDao.selectByCspraFromMoneyAsCreditSettlePostageAreaDto(creditSettlePostageRangeDto.getCompanyCd(),
							creditSettlePostageRangeDto.getCsprPostageCd(), creditSettlePostageRangeDto.getCsprFromMoney()));
				}
			}
		}

		return creditSettlePostageRangeDtoList;
	}

	/**
	 * 都道府県別の送料の取得
	 */
	public List<CreditSettlePostageAreaDto> getCreditSettlePostageAreaDtoList(Integer companyCd, Integer cspPostageCd) {

		return creditSettlePostageAreaDao.selectCspaPostageByPostageCd(companyCd, cspPostageCd);
	}

	/**
	 * 更新
	 * @param page
	 */
	public void doUpdate(Hmma09077Page page) throws SRuntimeException {

		//エラーチェック
		validate(page);

		//送料の更新
		CreditSettlePostageDto creditSettlePostageDto = getCreditSettlePostageDto(page.getHansokuUserDto().getCompanyCd(), page.paramCspPostageCd);
		//配送会社
        creditSettlePostageDto.setCspDeliveryCompanyName(page.cspDeliveryCompanyName);
        //送料区分
        creditSettlePostageDto.setCspPostageKbn(page.cspPostageKbn);
        //一部地域の送料説明有り
        if (page.cspExceptionFlg) {
        	creditSettlePostageDto.setCspExceptionFlg(true);
        } else {
        	creditSettlePostageDto.setCspExceptionFlg(false);
        	creditSettlePostageDto.setCspExceptionText(null);
        }
    	//一部地域の説明文
    	creditSettlePostageDto.setCspExceptionText(page.cspExceptionText);
        //送料一律料金
		if (HmConst.UNIFORMLY_POSTAGE.equals(page.cspPostageKbn)) {
			creditSettlePostageDto.setCspUniformlyPostage(page.cspUniformlyPostage);
		} else {
			creditSettlePostageDto.setCspUniformlyPostage(null);
		}
		creditSettlePostageDao.update(creditSettlePostageDto);

		//都道府県別料金の削除
		creditSettlePostageAreaDao.deleteCspaPostageByPostageCd(page.getHansokuUserDto().getCompanyCd(), page.paramCspPostageCd);

		//都道府県別を選んだ場合、都道府県別金額は必須
		if (HmConst.BYADDRESS_POSTAGE.equals(page.cspPostageKbn)) {
			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaItems) {
				creditSettlePostageAreaDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				creditSettlePostageAreaDto.setCspaPostageCd(page.paramCspPostageCd);
    			creditSettlePostageAreaDao.insert(creditSettlePostageAreaDto);
			}
		}

		//商品合計金額別を削除
		creditSettlePostageRangeDao.deleteCsprPostageByPostageCd(page.getHansokuUserDto().getCompanyCd(), page.paramCspPostageCd);

		//商品合計金額別
		if (HmConst.BYGOODSPRICE_POSTAGE.equals(page.cspPostageKbn)) {

			//0円以上
			CreditSettlePostageRangeDto firstCreditSettlePostageRangeDto = new CreditSettlePostageRangeDto();
			firstCreditSettlePostageRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//送料コード
            firstCreditSettlePostageRangeDto.setCsprPostageCd(page.paramCspPostageCd);
            //開始金額（以上）
            firstCreditSettlePostageRangeDto.setCsprFromMoney(0);
            //終了金額（未満）
            firstCreditSettlePostageRangeDto.setCsprToMoney(page.csprToMoneyFirst);
            //送料
            //一律
       		if ("0".equals(page.csprPostageKbnFirst)) {
       			firstCreditSettlePostageRangeDto.setCsprPostage(page.csprPostageFirst);
       		} else {
       			firstCreditSettlePostageRangeDto.setCsprPostage(null);
       		}
            //一律or都道府県別
            firstCreditSettlePostageRangeDto.setCsprPostageKbn(page.csprPostageKbnFirst);
       		creditSettlePostageRangeDao.insert(firstCreditSettlePostageRangeDto);
       		//都道府県別送料
       		if ("1".equals(page.csprPostageKbnFirst)) {
       			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto = null;
    			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaDtoListFirst) {
    				creditSettlePostageRangeAreaDto = new CreditSettlePostageRangeAreaDto();
                	creditSettlePostageRangeAreaDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
                	creditSettlePostageRangeAreaDto.setCspraPostageCd(page.paramCspPostageCd);
                	creditSettlePostageRangeAreaDto.setCspraFromMoney(0);
                	creditSettlePostageRangeAreaDto.setCspraAddCd(creditSettlePostageAreaDto.getCspaAddCd());
                	creditSettlePostageRangeAreaDto.setCspraPostage(creditSettlePostageAreaDto.getCspaPostage());
        			creditSettlePostageRangeAreaDao.insert(creditSettlePostageRangeAreaDto);
        			creditSettlePostageRangeAreaDto = null;
    			}
       		}

    		Integer preCsprToMoney = page.csprToMoneyFirst;
    		for (CreditSettlePostageRangeDto creditSettlePostageRangeDto : page.creditSettlePostageRangeItems) {
        		creditSettlePostageRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
        		//送料コード
                creditSettlePostageRangeDto.setCsprPostageCd(page.paramCspPostageCd);
                //開始金額（以上）
                creditSettlePostageRangeDto.setCsprFromMoney(preCsprToMoney);
                //送料
                //都道府県別ならば一律金額をnull
           		if ("1".equals(creditSettlePostageRangeDto.getCsprPostageKbn())) {
           			creditSettlePostageRangeDto.setCsprPostage(null);
           		}
        		creditSettlePostageRangeDao.insert(creditSettlePostageRangeDto);
           		//都道府県別送料
           		if ("1".equals(creditSettlePostageRangeDto.getCsprPostageKbn())) {
           			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto = null;
        			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : creditSettlePostageRangeDto.getCreditSettlePostageAreaDtoList()) {
        				creditSettlePostageRangeAreaDto = new CreditSettlePostageRangeAreaDto();
                    	creditSettlePostageRangeAreaDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
                    	creditSettlePostageRangeAreaDto.setCspraPostageCd(page.paramCspPostageCd);
                    	creditSettlePostageRangeAreaDto.setCspraFromMoney(preCsprToMoney);
                    	creditSettlePostageRangeAreaDto.setCspraAddCd(creditSettlePostageAreaDto.getCspaAddCd());
                    	creditSettlePostageRangeAreaDto.setCspraPostage(creditSettlePostageAreaDto.getCspaPostage());
            			creditSettlePostageRangeAreaDao.insert(creditSettlePostageRangeAreaDto);
            			creditSettlePostageRangeAreaDto = null;
        			}
           		}

    			//金額の保持
    			preCsprToMoney = creditSettlePostageRangeDto.getCsprToMoney();
    		}

    		//上記金額以上
			CreditSettlePostageRangeDto endCreditSettlePostageRangeDto = new CreditSettlePostageRangeDto();
			endCreditSettlePostageRangeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//送料コード
            endCreditSettlePostageRangeDto.setCsprPostageCd(page.paramCspPostageCd);
            //開始金額（以上）
            endCreditSettlePostageRangeDto.setCsprFromMoney(preCsprToMoney);
            //終了金額（未満）
            endCreditSettlePostageRangeDto.setCsprToMoney(999999999);
            //送料
            //一律
       		if ("0".equals(page.csprPostageKbnOverMoney)) {
       			endCreditSettlePostageRangeDto.setCsprPostage(page.postageRangeOverMoney);
       		} else {
       			endCreditSettlePostageRangeDto.setCsprPostage(null);
       		}
            //一律or都道府県別
            endCreditSettlePostageRangeDto.setCsprPostageKbn(page.csprPostageKbnOverMoney);
       		creditSettlePostageRangeDao.insert(endCreditSettlePostageRangeDto);
       		//都道府県別送料
       		if ("1".equals(page.csprPostageKbnOverMoney)) {
       			CreditSettlePostageRangeAreaDto creditSettlePostageRangeAreaDto = null;
    			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaDtoListOverMoney) {
    				creditSettlePostageRangeAreaDto = new CreditSettlePostageRangeAreaDto();
                	creditSettlePostageRangeAreaDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
                	creditSettlePostageRangeAreaDto.setCspraPostageCd(page.paramCspPostageCd);
                	creditSettlePostageRangeAreaDto.setCspraFromMoney(preCsprToMoney);
                	creditSettlePostageRangeAreaDto.setCspraAddCd(creditSettlePostageAreaDto.getCspaAddCd());
                	creditSettlePostageRangeAreaDto.setCspraPostage(creditSettlePostageAreaDto.getCspaPostage());
        			creditSettlePostageRangeAreaDao.insert(creditSettlePostageRangeAreaDto);
           			creditSettlePostageRangeAreaDto = null;
    			}
       		}

		}

	}

	/**
	 * エラーチェック
	 * @param page
	 */
	private void validate(Hmma09077Page page) {

		//一律を選んだ場合、金額は必須
		if (HmConst.UNIFORMLY_POSTAGE.equals(page.cspPostageKbn)) {
			if (page.cspUniformlyPostage == null) {
				throw new SRuntimeException("Eapp6008");
			}
		}

		//都道府県別を選んだ場合、都道府県別金額は必須
		if (HmConst.BYADDRESS_POSTAGE.equals(page.cspPostageKbn)) {
			boolean postageAreaErr = false;
			if (page.creditSettlePostageAreaItems == null) {
				throw new SRuntimeException("Eapp6015");
			}
			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaItems) {
				if (creditSettlePostageAreaDto.getCspaPostage() == null) {
					postageAreaErr = true;
				}
			}
			if (postageAreaErr) {
				throw new SRuntimeException("Eapp6015");
			}
		}

		//商品合計金額別を選んだ場合、金額、手数料は必須
		if (HmConst.BYGOODSPRICE_POSTAGE.equals(page.cspPostageKbn)) {

			//0円から金額
			if (page.csprToMoneyFirst == null) {
				throw new SRuntimeException("Eapp6009");
			}
			//0円から送料
			//一律
			if ("0".equals(page.csprPostageKbnFirst)) {
    			if (page.csprPostageFirst == null) {

        			String[] olist = new String[1];
        			olist[0] =String.valueOf(page.csprToMoneyFirst);
        			throw new SRuntimeException("Eapp6039", olist);
    			}
			//都道府県別
			} else {

				if (page.creditSettlePostageAreaDtoListFirst == null) {
        			String[] olist = new String[1];
        			olist[0] =String.valueOf(page.csprToMoneyFirst);
        			throw new SRuntimeException("Eapp6040", olist);
				}
    			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaDtoListFirst) {
    				if (creditSettlePostageAreaDto.getCspaPostage() == null) {

            			String[] olist = new String[1];
            			olist[0] =String.valueOf(page.csprToMoneyFirst);
            			throw new SRuntimeException("Eapp6040", olist);
    				}
    			}
			}

			Integer preCsprToMoney = page.csprToMoneyFirst;
			boolean preCsprToMoneyErr = false;
			for (CreditSettlePostageRangeDto creditSettlePostageRangeDto : page.creditSettlePostageRangeItems) {

				//金額
				if (creditSettlePostageRangeDto.getCsprToMoney() == null) {
					throw new SRuntimeException("Eapp6014");
				}
				//送料
				//一律
				if ("0".equals(creditSettlePostageRangeDto.getCsprPostageKbn())) {

    				if (creditSettlePostageRangeDto.getCsprPostage() == null) {

            			String[] olist = new String[1];
            			olist[0] =String.valueOf(creditSettlePostageRangeDto.getCsprToMoney());
            			throw new SRuntimeException("Eapp6041", olist);
    				}
				//都道府県別
				} else {

    				if (creditSettlePostageRangeDto.getCreditSettlePostageAreaDtoList() == null) {
            			String[] olist = new String[1];
            			olist[0] =String.valueOf(creditSettlePostageRangeDto.getCsprToMoney());
            			throw new SRuntimeException("Eapp6042", olist);
    				}
        			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : creditSettlePostageRangeDto.getCreditSettlePostageAreaDtoList()) {
        				if (creditSettlePostageAreaDto.getCspaPostage() == null) {

                			String[] olist = new String[1];
                			olist[0] =String.valueOf(creditSettlePostageRangeDto.getCsprToMoney());
                			throw new SRuntimeException("Eapp6042", olist);
        				}
        			}

				}

				//金額の大小関係
				if (preCsprToMoney >= creditSettlePostageRangeDto.getCsprToMoney()) {
					preCsprToMoneyErr = true;
					break;
				}
				//金額の保持
				preCsprToMoney = creditSettlePostageRangeDto.getCsprToMoney();
			}

			//0円から金額が0円
			if (page.csprToMoneyFirst == 0) {
    			preCsprToMoneyErr = true;
			}

			if (preCsprToMoneyErr) {
				throw new SRuntimeException("Eapp6011");
			}

			//上記金額以上
			//一律
			if ("0".equals(page.csprPostageKbnOverMoney)) {

    			if (page.postageRangeOverMoney == null) {
    				throw new SRuntimeException("Eapp6010");
    			}
			//都道府県別
			} else {

				if (page.creditSettlePostageAreaDtoListOverMoney == null) {
    				throw new SRuntimeException("Eapp6043");
				}
    			for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : page.creditSettlePostageAreaDtoListOverMoney) {
    				if (creditSettlePostageAreaDto.getCspaPostage() == null) {

    					throw new SRuntimeException("Eapp6043");
    				}
    			}
			}
		}

		//一部地域の送料説明
		if (page.cspExceptionFlg && GrStr.isBlank(page.cspExceptionText)) {
			throw new SRuntimeException("Eapp6012");
		}

	}
}
