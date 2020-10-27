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
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 特定機材編集
 *
 * @author ikemoto
 *
 */
public class Hmma024A1Logic extends Hmma024Logic {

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
	public void getSpecificEquipment(Hmma024A1Page page) {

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

	/**
	 * 特定機材の更新
	 *
	 * @param  page
	 */
	public void updSpecificEquipment(final Hmma024A1Page page) {

		SpecificEquipmentDto specificEquipmentDto = this.specificEquipmentDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.equipmentId4Param);

		String hansokuUser = page.getHansokuUserDto().getHaUserId();


    	//機材名
    	specificEquipmentDto.setSeEquipmentName(page.seEquipmentName);
    	//機材名フリガナ
    	specificEquipmentDto.setSeEquipmentNameFurigana(page.seEquipmentNameFurigana);
    	//頭文字
		specificEquipmentDto.setSeEquipmentNameKashira(page.seEquipmentNameFurigana.substring(0,1));

    	//機材名略称
    	if (!GrStr.isBlank(page.seEquipmentNameShort)) {
    		specificEquipmentDto.setSeEquipmentNameShort(page.seEquipmentNameShort);
    	} else {
    		specificEquipmentDto.setSeEquipmentNameShort(null);
    	}

    	//更新ユーザ
    	specificEquipmentDto.setUpdUser(hansokuUser);

    	this.specificEquipmentDao.update(specificEquipmentDto);
    	specificEquipmentDto = null;

    	//店舗ごと機材数量

		//specificEquipmentQuantityItemsがNULLの場合は数量変更なし
		if (page.specificEquipmentQuantityItems == null) {
			return;
		}

		//更新対象の店舗
		List<SpecificEquipmentQuantityDto> specificEquipmentQuantityDtoList = this.specificEquipmentQuantityDao.selectByEquipmentId(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getTenpoGroupNo(), page.equipmentId4Param);
		SpecificEquipmentQuantityDto targetDto = null;
		for (SpecificEquipmentQuantityDto specificEquipmentQuantityDto : specificEquipmentQuantityDtoList) {

			targetDto = null;
			//画面から対象店舗の機材数量を取得
			for (SpecificEquipmentQuantityDto quantityDto : page.specificEquipmentQuantityItems) {

				if (quantityDto.getOfficeCd().equals(specificEquipmentQuantityDto.getOfficeCd())) {
					targetDto = quantityDto;
					break;
				}
			}

			if (targetDto.getSeqEquipmentQuantity() == null) {
				continue;
			}

			//未使用ならば削除
			if (targetDto.isNoUseFlg()) {
				if (targetDto.getEquipmentId() != null && this.specificEquipmentQuantityDao.selectById(targetDto.getCompanyCd(), targetDto.getEquipmentId(), targetDto.getOfficeCd()) != null) {
					this.specificEquipmentQuantityDao.delete(targetDto);
				}
				continue;
			}

			//機材IDがNULLの場合は新規登録する
			if (specificEquipmentQuantityDto.getEquipmentId() == null) {

            	//機材ID
            	specificEquipmentQuantityDto.setEquipmentId(page.equipmentId4Param);
            	//店舗ごと機材数量
            	specificEquipmentQuantityDto.setSeqEquipmentQuantity(targetDto.getSeqEquipmentQuantity());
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

			//対象レコードを画面から入力した機材数量で更新
			} else {

				//店舗ごと機材数量
				specificEquipmentQuantityDto.setSeqEquipmentQuantity(targetDto.getSeqEquipmentQuantity());
            	//更新ユーザ
            	specificEquipmentQuantityDto.setUpdUser(hansokuUser);
				this.specificEquipmentQuantityDao.update(specificEquipmentQuantityDto);

			}
		}

		specificEquipmentQuantityDtoList = null;
	}
}
