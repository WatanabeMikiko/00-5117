/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.SpecificEquipmentDto;


/**
 * 特定機材詳細
 *
 * @author ikemoto
 *
 */
public class Hmma02498Logic extends Hmma024Logic {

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
	public void getSpecificEquipment(Hmma02498Page page) {

		SpecificEquipmentDto specificEquipmentDto = this.specificEquipmentDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.equipmentId4Param);

		if (specificEquipmentDto == null) {
			return;
		}

    	//機材名
    	page.seEquipmentName = specificEquipmentDto.getSeEquipmentName();

    	//機材名フリガナ
    	page.seEquipmentNameFurigana = specificEquipmentDto.getSeEquipmentNameFurigana();

    	//機材名略称
    	page.seEquipmentNameShort = specificEquipmentDto.getSeEquipmentNameShort();

	}

}
