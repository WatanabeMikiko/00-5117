package jp.co.groony.hm.web.hmma.hmma090;

import java.util.Comparator;

import jp.co.groony.hm.dto.EcPurchaseCompleteMailAddressDto;

/**
 *  ECサイト － 購入手続き完了を通知する店舗管理者のメールアドレスリストのソート
 *
 * @author ikemoto
 *
 */
public class EcPurchaseCompleteMailAddressDtoComparator implements Comparator {

	public int compare(Object s, Object t) {

		return ((EcPurchaseCompleteMailAddressDto) s).getEpcmMailAddress().compareTo(((EcPurchaseCompleteMailAddressDto) t).getEpcmMailAddress());
	}


}
