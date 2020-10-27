/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;


/**
 * 特定機材 店舗ごと機材数量 詳細
 *
 * @author ikemoto
 *
 */
public class Hmma02499Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * 特定機材テーブルDAO
	 */
	public SpecificEquipmentDao specificEquipmentDao;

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
	 * 特定機材を取得しページクラスにセット
	 *
	 * @param  page
	 */
	public void getSpecificEquipment(Hmma02499Page page) {

		SpecificEquipmentDto specificEquipmentDto = this.specificEquipmentDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.equipmentId4Param);

		if (specificEquipmentDto == null) {
			return;
		}

    	//機材名
    	page.seEquipmentName = specificEquipmentDto.getSeEquipmentName();

	}

	/**
	 * 店舗ごと機材数量リストの取得
	 *
	 * @param  companyCd
	 * @param  equipmentId
	 */
	public List<SpecificEquipmentQuantityDto> getSpecificEquipmentQuantityDtoList(final Integer companyCd, final Integer tenpoGroupNo, final Integer equipmentId) {

		return this.specificEquipmentQuantityDao.selectByEquipmentIdInner(companyCd, tenpoGroupNo, equipmentId);

	}

}
