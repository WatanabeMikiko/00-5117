/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuGroupItemDao;
import jp.co.groony.hm.dao.KokyakuGroupItemLayoutDao;
import jp.co.groony.hm.dao.KokyakuGroupItemOptionDao;
import jp.co.groony.hm.dao.KokyakuGroupKokyakuInfoDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.hm.dto.KokyakuGroupKokyakuInfoDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;

/**
 * 顧客グループ項目の親クラス。
 * @author ikemoto
 *
 */
public abstract class Hmma01790Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループ項目レイアウトDAO
	 */
	public KokyakuGroupItemLayoutDao kokyakuGroupItemLayoutDao;

	/**
	 * 顧客グループ項目DAO
	 */
	public KokyakuGroupItemDao kokyakuGroupItemDao;

	/**
	 * 顧客グループ項目オプション（selectのoption）DAO
	 */
	public KokyakuGroupItemOptionDao kokyakuGroupItemOptionDao;

	/**
	 * 顧客グループ顧客情報DAO
	 */
	public KokyakuGroupKokyakuInfoDao kokyakuGroupKokyakuInfoDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


	/**
	 * 登録済項目の取得
	 */
	public List<KokyakuGroupItemLayoutDto> getKokyakuGroupItemLayoutList(Integer companyCd, Integer kokyakuCd, Integer kokyakuGroupCode) {

		List<KokyakuGroupKokyakuInfoDto> kokyakuGroupKokyakuInfoDtoList = null;

		//顧客情報の取得
		if (kokyakuCd != null) {
    		kokyakuGroupKokyakuInfoDtoList = kokyakuGroupKokyakuInfoDao.selectByKokyakuCd(companyCd, kokyakuGroupCode, kokyakuCd);
		}

		//行取得
		List<KokyakuGroupItemLayoutDto> kokyakuGroupItemLayoutDtoList = kokyakuGroupItemLayoutDao.selectByKGrpCd(companyCd, kokyakuGroupCode);

		if (kokyakuGroupItemLayoutDtoList != null) {
			for (KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto : kokyakuGroupItemLayoutDtoList) {
				//列取得
				List<KokyakuGroupItemDto> kokyakuGroupItemDtoList = kokyakuGroupItemDao.selectByRowNo
					(companyCd, kokyakuGroupCode, kokyakuGroupItemLayoutDto.getRowNo());

				if (kokyakuGroupItemDtoList != null) {
					kokyakuGroupItemLayoutDto.setKokyakuGroupItemDtoItems(kokyakuGroupItemDtoList);

					for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemDtoList) {

        				//入力形式がリスト
        				if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

        					List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoList =
        						kokyakuGroupItemOptionDao.selectByKgiItemCd(companyCd, kokyakuGroupCode, kokyakuGroupItemDto.getKgiItemCd());

        					if (kokyakuGroupItemOptionDtoList != null) {
        						kokyakuGroupItemDto.setKokyakuGroupItemOptionDtoItems(kokyakuGroupItemOptionDtoList);
        					}
        				}

        				//顧客情報の取得
        				if (kokyakuGroupKokyakuInfoDtoList != null && kokyakuGroupKokyakuInfoDtoList.size() > 0) {
        					for (KokyakuGroupKokyakuInfoDto kokyakuGroupKokyakuInfoDto : kokyakuGroupKokyakuInfoDtoList) {
        						//入力項目の一致
        						if (kokyakuGroupItemDto.getKgiItemCd().compareTo(kokyakuGroupKokyakuInfoDto.getKgiItemCd()) == 0) {
        							kokyakuGroupItemDto.setItemColumnValue(kokyakuGroupKokyakuInfoDto.getItemValue());
        							break;
        						}
							}
        				}

					}
				}

			}
		}

		return kokyakuGroupItemLayoutDtoList;
	}

	/**
	 * 顧客グループ名の取得
	 */
	public String getKokyakuGrpName(Integer kokyakuGroupCode) {
		KokyakuKanriGroupDto kokyakuKanriGroupDto = kokyakuKanriGroupDao.selectById(kokyakuGroupCode);
		if (kokyakuKanriGroupDto != null) {
			return kokyakuKanriGroupDto.getKokyakuGroupName();
		}

		return "";
	}

	/**
	 * 顧客情報の取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto getKokyakuInfo(Integer companyCd, Integer kokyakuCd) {

		return kokyakuDao.selectById(companyCd, kokyakuCd);

	}
}
