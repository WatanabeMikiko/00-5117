/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;


/**
 * 特定機材の店舗ごと数量設定 追加
 *
 * @author ikemoto
 *
 */
public class Hmma02497Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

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
	 * @param  tenpoGroupNo
	 */
	public List<SpecificEquipmentQuantityDto> getOfficeDtoList(final Integer tenpoGroupNo) {

		List<SpecificEquipmentQuantityDto> specificEquipmentQuantityDtoList = new ArrayList<SpecificEquipmentQuantityDto>();

		List<OfficeDto> officeDtoList = this.officeDao.selectOnCompany(tenpoGroupNo, HmConst.SORT_OF_SORT_NO_ASC, 0, 999999);
		SpecificEquipmentQuantityDto specificEquipmentQuantityDto = null;
		for (OfficeDto officeDto : officeDtoList) {

			specificEquipmentQuantityDto = new SpecificEquipmentQuantityDto();
			specificEquipmentQuantityDto.setOfficeCd(officeDto.getOfficeCd());
			specificEquipmentQuantityDto.setOfName(officeDto.getOfName());
			specificEquipmentQuantityDto.setOfNameDisp(officeDto.getOfNameDisp());
			specificEquipmentQuantityDto.setSeqEquipmentQuantity(0);

			specificEquipmentQuantityDtoList.add(specificEquipmentQuantityDto);

		}
		officeDtoList = null;

		return specificEquipmentQuantityDtoList;

	}

}
