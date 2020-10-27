package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.ShiftPatternDto;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * シフトパターン設定 ロジック
 *
 * @author ube
 */
public class Hmma090B4Logic extends Hmma090Logic {

	// /*----------------------------------------------*/
	// /* メンバ変数 */
	// /*----------------------------------------------*/

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * シフトパターン件数の取得
	 */
	public int getShiftPatternCnt(final Hmma090B4Page page) {

		return shiftPatternDao.selectCntByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());
	}

	/**
	 * シフトパターンリストの取得
	 */
	public List<ShiftPatternDto> getShiftPatternItems(final Hmma090B4Page page, int dispCntFrom, int dispCnt) {

		return shiftPatternDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd(), page.sortType090B4, dispCntFrom, dispCnt);
	}

	/**
	 * シフトパターンの削除
	 */
	public int delShiftPattern(final ShiftPatternDto dto) {

		int cnt;

		try {
			// 登録済みの未来日シフトを削除する
			haUserHolidayTimeDao.deleteByShiftPatternCdFuture(dto.getCompany_cd(), dto.getShift_pattern_cd());

			// パターンを論理削除
			dto.setDelete_flag(true);
			cnt = shiftPatternDao.update(dto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

}
