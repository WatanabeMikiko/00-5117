/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 特定機材登録
 *
 * @author ikemoto
 *
 */
public class Hmma02496Logic extends Hmma024Logic {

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
	 * 特定機材の登録
	 *
	 * @param  page
	 */
	public void insSpecificEquipment(final Hmma02496Page page) {

		SpecificEquipmentDto specificEquipmentDto = new SpecificEquipmentDto();

		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String hansokuUser = page.getHansokuUserDto().getHaUserId();


    	//会社コード
    	specificEquipmentDto.setCompanyCd(companyCd);
    	//機材名
    	specificEquipmentDto.setSeEquipmentName(page.seEquipmentName);
    	//機材名フリガナ
    	specificEquipmentDto.setSeEquipmentNameFurigana(page.seEquipmentNameFurigana);
    	//頭文字
		specificEquipmentDto.setSeEquipmentNameKashira(page.seEquipmentNameFurigana.substring(0,1));

    	//機材名略称
    	if (!GrStr.isBlank(page.seEquipmentNameShort)) {
    		specificEquipmentDto.setSeEquipmentNameShort(page.seEquipmentNameShort);
    	}

    	//登録ユーザ
    	specificEquipmentDto.setRegUser(hansokuUser);
    	//登録日付
    	specificEquipmentDto.setRegDate(GrDate.getSysTimestamp());
    	//更新ユーザ
    	specificEquipmentDto.setUpdUser(hansokuUser);
    	//更新日付
    	specificEquipmentDto.setTimestamp(GrDate.getSysTimestamp());

    	this.specificEquipmentDao.insert(specificEquipmentDto);
    	specificEquipmentDto = null;

    	Integer equipmentId = this.specificEquipmentDao.getCurrvalEquipmentIdSeq();

    	//店舗ごと機材数量
		for (SpecificEquipmentQuantityDto specificEquipmentQuantityDto : page.specificEquipmentQuantityItems) {

			if (specificEquipmentQuantityDto.isNoUseFlg()) {
				continue;
			}
        	//会社コード
        	specificEquipmentQuantityDto.setCompanyCd(companyCd);
        	//機材ID
        	specificEquipmentQuantityDto.setEquipmentId(equipmentId);
        	//表示順序
        	specificEquipmentQuantityDto.setDspOrder(null);
        	//登録ユーザ
        	specificEquipmentQuantityDto.setRegUser(hansokuUser);
        	//登録日付
        	specificEquipmentQuantityDto.setRegDate(GrDate.getSysTimestamp());
        	//更新ユーザ
        	specificEquipmentQuantityDto.setUpdUser(hansokuUser);
        	//更新日付
        	specificEquipmentQuantityDto.setTimestamp(GrDate.getSysTimestamp());

        	this.specificEquipmentQuantityDao.insert(specificEquipmentQuantityDto);
		}

	}

}
