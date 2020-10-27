/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;


/**
 * 特定機材の店舗ごと数量設定 編集
 *
 * @author ikemoto
 *
 */
public class Hmma024A2Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * 特定機材数量テーブルDAO
	 */
	public SpecificEquipmentQuantityDao specificEquipmentQuantityDao;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 店舗リストの取得
	 *
	 * @param  companyCd
	 * @param  equipmentId
	 */
	public List<SpecificEquipmentQuantityDto> getOfficeDtoList(final Integer companyCd, final Integer tenpoGroupNo, final Integer equipmentId) {

		return this.specificEquipmentQuantityDao.selectByEquipmentId(companyCd, tenpoGroupNo, equipmentId);

	}

}
