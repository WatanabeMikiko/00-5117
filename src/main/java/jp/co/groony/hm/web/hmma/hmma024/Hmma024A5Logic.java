/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dto.SpecificEquipmentDto;

/**
 * 特定機材を選択する
 *
 * @author ikemoto
 *
 */
public class Hmma024A5Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 特定機材テーブルDAO
	 */
	public SpecificEquipmentDao specificEquipmentDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 特定機材の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<SpecificEquipmentDto> getSpecificEquipmentDtoList(final Integer companyCd) {

		return specificEquipmentDao.selectByCompanyCd(companyCd);

	}


}
