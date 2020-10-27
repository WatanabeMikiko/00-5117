/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;



/**
 * ECサイト 自動送信メール内容 編集
 *
 * @author ikemoto
 */
public class Hmma09065Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	public HanyouMastDao hanyouMastDao;

	/**
	 * 会社 Dao
	 */
	public transient CompanyDao companyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 決済方法名の取得
	 */
	public String getSettleMethodName(String ecmMethodCd){

		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_CREDIT_SETTLE_METHOD, ecmMethodCd);

		if (hanyouMastDto != null) {
			return hanyouMastDto.getItemName();
		} else {
			return "";
		}
	}

	/**
	 * 会社メールアドレスの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public String getCompanyMailAddress(Integer companyCd) {

    		CompanyDto companyDto = companyDao.selectById(companyCd);
    		if (companyDto != null) {
    			return companyDto.getCoMailAddress();
    		} else {
    			return null;
    		}
	}
}
