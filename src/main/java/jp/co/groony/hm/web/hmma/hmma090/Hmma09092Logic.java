/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.SupplierDao;
import jp.co.groony.hm.dto.SupplierDto;

/**
 * 仕入先詳細ロジック
 * @author shirokawa
 */
public class Hmma09092Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先Dao
	 */
	public SupplierDao supplierDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先を主キーで取得する
	 * @param companyCd
	 * @param supplierCd
	 * @return
	 */
	public SupplierDto selectById(Integer companyCd, Integer supplierCd){
		return supplierDao.selectById(companyCd, supplierCd);
	}
	
}
