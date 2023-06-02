package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.KokyakuMileageKokyakuGroupDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuMileageKokyakuGroupDto;

/**
 * ヘルプ設定 ロジック
 *
 * @author kyoya
 */
public class Hmma017B1Logic extends Hmma017Logic {

	// /*----------------------------------------------*/
	// /* メンバ変数 */
	// /*----------------------------------------------*/

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ユーザ職種DAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;

	/**
	 * 顧客マイレージ顧客グループDao
	 */
	public KokyakuMileageKokyakuGroupDao kokyakuMileageKokyakuGroupDao;

	/**
	 * 顧客マイレージ件数の取得
	 */
	public int getKmMileageCnt(final Hmma017B1Page page) {

		return kokyakuMileageDao.selectCntByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());
	}

	/**
	 * 顧客マイレージリストの取得
	 */
	public List<KokyakuMileageDto> getKmMileageItems(final Hmma017B1Page page, int dispCntFrom, int dispCnt) {

		List<KokyakuMileageDto> kmMileageItems = kokyakuMileageDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd(), page.sortType017B1, dispCntFrom, dispCnt);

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

	/**
	 * 販促ユーザヘルプの削除
	 */
	public int delKokyakuMileage(final KokyakuMileageDto dto) {

		int cnt;

		try {
			cnt = kokyakuMileageDao.delete(dto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

}
