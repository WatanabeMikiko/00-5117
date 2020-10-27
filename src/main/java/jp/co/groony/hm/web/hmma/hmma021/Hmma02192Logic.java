/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.UserRoleDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.UserRoleDto;

/**
 * 会計別売上－日別
 * @author matuda
 *
 */
public class Hmma02192Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 売上TBL DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上スタッフTBL DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * ユーザ職種テーブル
	 */
	public UserRoleDao userRoleDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 担当者リストの取得
	 */
	public List<HansokuUserDto> getHansokuUserList(Integer companyCd, Integer officeCd) {

		return hansokuUserDao.selectByOfficeCd(companyCd, officeCd, 0, 99999999);

	}

	/**
	 * 担当者職種名を返す
	 *
	 * @param companyCd
	 * @param userRoleCd
	 * @return
	 */
	public String getUserRoleName(Integer companyCd, Integer userRoleCd) {

		UserRoleDto userRoleDto = userRoleDao.selectById(companyCd, userRoleCd);

		if (userRoleDto != null) {
			return userRoleDto.getUserRoleName();
		} else {
			return "";
		}
	}

}
