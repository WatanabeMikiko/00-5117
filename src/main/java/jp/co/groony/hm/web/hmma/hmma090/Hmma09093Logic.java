/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.SupplierDao;
import jp.co.groony.hm.dto.SupplierDto;

/**
 * 仕入先編集ロジック
 * @author shirokawa
 */
public class Hmma09093Logic extends Hmma090Logic {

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
	 * 仕入先アップデート
	 * @param supplierDto
	 * @return
	 */
	public int update(SupplierDto supplierDto){
		return this.supplierDao.update(supplierDto);
	}
	
}
