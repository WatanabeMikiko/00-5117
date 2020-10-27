/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.util.Collections;
import java.util.List;

import jp.co.groony.hm.dao.EcPurchaseCompleteMailAddressDao;
import jp.co.groony.hm.dto.EcPurchaseCompleteMailAddressDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;



/**
 * ECサイト メール通知
 *
 * @author ikemoto
 */
public class Hmma09062Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 購入手続き完了を通知する店舗管理者のメールアドレス
	 */
	public EcPurchaseCompleteMailAddressDao ecPurchaseCompleteMailAddressDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * メールアドレスリストの取得
	 */
	public List<EcPurchaseCompleteMailAddressDto> getEcPurchaseCompleteMailAddressDtoList(Integer companyCd) {
		return ecPurchaseCompleteMailAddressDao.selectByCompanyCd(companyCd);
	}

	/**
	 * １件削除
	 *
	 * @param companyCd
	 * @param epcmMailAddress
	 */
	public void doDeleteRow(Integer companyCd, String epcmMailAddress) {

		EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto = ecPurchaseCompleteMailAddressDao.selectByEpcmMailAddress(companyCd, epcmMailAddress);
		if (ecPurchaseCompleteMailAddressDto != null) {
			ecPurchaseCompleteMailAddressDao.delete(ecPurchaseCompleteMailAddressDto);
		}
	}
	/**
	 * 更新
	 */
	public void doUpdate(Hmma09062Page page) {

		if (page.ecPurchaseCompleteMailAddressDtoItems != null) {

            //メールアドレスでソート
            Collections.sort(page.ecPurchaseCompleteMailAddressDtoItems, new EcPurchaseCompleteMailAddressDtoComparator());
            String preEpcmMailAddress = "";
    		for (EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto : page.ecPurchaseCompleteMailAddressDtoItems) {
        		//同じメールアドレスが有ればエラー
    			if (preEpcmMailAddress.equals(ecPurchaseCompleteMailAddressDto.getEpcmMailAddress())) {

    				throw new SRuntimeException("Eapp1914");
    			}
    			preEpcmMailAddress = ecPurchaseCompleteMailAddressDto.getEpcmMailAddress();
    		}

    		ecPurchaseCompleteMailAddressDao.deleteByCompanyCd(page.getHansokuUserDto().getCompanyCd());

    		for (EcPurchaseCompleteMailAddressDto ecPurchaseCompleteMailAddressDto : page.ecPurchaseCompleteMailAddressDtoItems) {
    			ecPurchaseCompleteMailAddressDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    			ecPurchaseCompleteMailAddressDto.setRegDate(GrDate.getSysTimestamp());

    			ecPurchaseCompleteMailAddressDao.insert(ecPurchaseCompleteMailAddressDto);
    		}

		}
	}
}
