/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.KokyakuMileageKokyakuGroupDao;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuMileageKokyakuGroupDto;

/**
 * 顧客詳細：顧客マイレージG表示
 *
 * @author tamura
 */
public class Hmma017B4Logic extends Hmma017Logic {

	 /*----------------------------------------------*/
	 /* メンバ変数 */
	 /*----------------------------------------------*/

	/**
	 * 顧客マイレージDAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;

	/**
	 * 顧客マイレージ顧客グループDao
	 */
	public KokyakuMileageKokyakuGroupDao kokyakuMileageKokyakuGroupDao;

	/**
	 * 顧客マイレージ件数の取得
	 */
	public int getKmMileageCnt(final Hmma017B4Page page) {

		return kokyakuMileageDao.selectCntById(page.kyaMileageNo);
	}

	/**
	 * 顧客マイレージリストの取得
	 */
	public List<KokyakuMileageDto> getKmMileageItems(final Hmma017B4Page page, int dispCntFrom, int dispCnt) {

		List<KokyakuMileageDto> kmMileageItems = kokyakuMileageDao.selectListById(page.kyaMileageNo, page.sortType017B4, dispCntFrom, dispCnt);

		//顧客マイレージに設定されている顧客グループコードと表示名を設定
		for(KokyakuMileageDto kmMileage : kmMileageItems) {

			List<KokyakuMileageKokyakuGroupDto> kmkgList = this.kokyakuMileageKokyakuGroupDao.selectByKyaMileageNo(kmMileage.getCompanyCd(), kmMileage.getKyaMileageNo());
			if(kmkgList != null && kmkgList.size() > 0) {

				List<Integer> kokyakuGroup = new ArrayList<Integer>();
				StringBuilder kokyakuGroupNameDisp = new StringBuilder();
				boolean kokyakuGroupNameDispComma = false;

				for(KokyakuMileageKokyakuGroupDto kmkg : kmkgList) {
					kokyakuGroup.add(kmkg.getKokyakuGroupCode());
					if(kokyakuGroupNameDispComma) kokyakuGroupNameDisp.append(",");
					kokyakuGroupNameDispComma = true;
					kokyakuGroupNameDisp.append(kmkg.getKokyakuGroupName());
				}

				kmMileage.setKokyakuGroup(kokyakuGroup.toArray(new Integer[0]));
				kmMileage.setKokyakuGroupNameDisp(kokyakuGroupNameDisp.toString());

			}

		}

		return kmMileageItems;
	}
}
