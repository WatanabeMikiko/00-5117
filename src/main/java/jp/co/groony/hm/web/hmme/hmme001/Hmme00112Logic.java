package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;

/**
 *  ECサイト － 特定商取引法に基づく表記 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00112Logic extends HmmeLogic {

	/**
	 * 特定商取引法の取得
	 * @param page
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws IOException
	 */
	public void setPageTradeLaw(Hmme00112Page page, Integer companyCd, Integer officeCd) {

		EcPropertyDto ecPropertyDto = ecPropertyDao.selectById(companyCd, officeCd);

		if (ecPropertyDto == null) {
        	page.ecpBusinessPerson = null;
        	page.ecpPersonInCharge = null;
        	page.ecpContactInformation = null;
        	page.ecpPaymentMethod = null;
        	page.ecpPrice = null;
        	page.ecpReturnedGoods = null;
        	page.ecpDeliveryTime = null;
        	page.ecpPaymentTime = null;
        	page.ecpValidityTime = null;
			return;
		}

    	//販売事業者
    	page.ecpBusinessPerson = ecPropertyDto.getEcpBusinessPerson();
    	//販売責任者
    	page.ecpPersonInCharge = ecPropertyDto.getEcpPersonInCharge();
    	//お問合せ先
    	page.ecpContactInformation = ecPropertyDto.getEcpContactInformation();
    	//お支払い方法
    	page.ecpPaymentMethod = ecPropertyDto.getEcpPaymentMethod();
    	//料金説明
    	page.ecpPrice = ecPropertyDto.getEcpPrice();
    	//返品・キャンセル
    	page.ecpReturnedGoods = ecPropertyDto.getEcpReturnedGoods();
    	//引渡し時期
    	page.ecpDeliveryTime = ecPropertyDto.getEcpDeliveryTime();
    	//お支払時期
    	page.ecpPaymentTime = ecPropertyDto.getEcpPaymentTime();
    	//申込有効期限
    	page.ecpValidityTime = ecPropertyDto.getEcpValidityTime();
	}

}
