/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dto.SpecificEquipmentDto;


/**
 * 特定機材登録
 *
 * @author ikemoto
 *
 */
public class Hmma02495Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * 特定機材テーブルDAO
	 */
	public SpecificEquipmentDao specificEquipmentDao;


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 特定機材件数の取得
	 *
	 * @param  page
	 */
	public int selectSpecificEquipmentCnt(final Hmma02495Page page) {

		return this.specificEquipmentDao.selCntBySchKey(page.getHansokuUserDto().getCompanyCd(), page.schSeEquipmentName, page.schSeEquipmentNameShort, page.schSeEquipmentNameKashira);

	}

	/**
	 * 特定機材リストの取得
	 *
	 * @param  page
	 */
	public List<SpecificEquipmentDto> selectSpecificEquipment(final Hmma02495Page page) {

		return this.specificEquipmentDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(), page.schSeEquipmentName, page.schSeEquipmentNameShort, page.schSeEquipmentNameKashira,
				page.sortType02495,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));


	}

	/**
	 * 特定機材削除
	 *
	 * @param
	 * @return
	 */
	public int deleteEquipment(final List<SpecificEquipmentDto> specificEquipmentItems){

		int delCnt = 0;
        for(SpecificEquipmentDto specificEquipmentDto : (List<SpecificEquipmentDto>) specificEquipmentItems){

        	if (specificEquipmentDto.isDelflg()) {

        		specificEquipmentDao.delete(specificEquipmentDto);
        		delCnt++;
        	}
        }

        return delCnt;
	}
}
