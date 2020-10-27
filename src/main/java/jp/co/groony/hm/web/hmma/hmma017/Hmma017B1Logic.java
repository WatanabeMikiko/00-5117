package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.KokyakuMileageDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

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

		return kokyakuMileageDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd(), page.sortType017B1, dispCntFrom, dispCnt);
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
