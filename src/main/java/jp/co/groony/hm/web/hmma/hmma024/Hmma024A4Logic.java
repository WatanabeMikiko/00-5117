/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;

/**
 * 担当者表示順設定 ロジック
 * @author abe
 *
 */
public class Hmma024A4Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 特定機材数量テーブル Dao
	 */
	public transient SpecificEquipmentQuantityDao specificEquipmentQuantityDao;

	/**
	 * 店舗テーブル Dao
	 */
	public transient OfficeDao offceDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗の取得
	 *
	 * @param  オフィスコード
	 */
	public OfficeDto getOffceDto(Integer officeCd) {

		return offceDao.selectById(officeCd);
	}

	/**
	 * 特定機材一覧の取得
	 *
	 * @param 会社コード
	 * @param  オフィスコード
	 */
	public List<SpecificEquipmentQuantityDto> getSpecificEquipmentQuantityDtoList(Integer companyCd, Integer officeCd) {

		return this.specificEquipmentQuantityDao.selectByOfficeCd(companyCd, officeCd);

	}

	/**
	 * 特定機材表示順序の更新
	 *
	 * @param  page
	 */
	public void updSpecificEquipmentQuantity(Hmma024A4Page page) {

		String hansokuUser = page.getHansokuUserDto().getHaUserId();

		for (SpecificEquipmentQuantityDto specificEquipmentQuantityDto : page.specificEquipmentQuantityItems) {

        	//更新ユーザ
        	specificEquipmentQuantityDto.setUpdUser(hansokuUser);
			this.specificEquipmentQuantityDao.update(specificEquipmentQuantityDto);
		}
	}

}
