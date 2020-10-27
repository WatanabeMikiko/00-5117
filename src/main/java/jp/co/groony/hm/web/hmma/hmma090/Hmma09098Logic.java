/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.UserRoleDao;
import jp.co.groony.hm.dto.UserRoleDto;
import jp.co.groony.util.GrDate;

/**
 * 職種メンテナンス　ロジック
 * @author ikemoto
 *
 */
public class Hmma09098Logic extends Hmma090Logic {

	/**
	 * ユーザ職種DAO
	 */
	public UserRoleDao userRoleDao;

	/**
	 * ユーザ職種リストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<UserRoleDto> getUserRoleDtoList(Integer companyCd) {

		return userRoleDao.selectByCompanyCd(companyCd);
	}

	/**
	 * ユーザ職種の登録
	 */
	public void insUserRole(final Hmma09098Page page){

		UserRoleDto userRoleDto = new UserRoleDto();

		userRoleDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		userRoleDto.setUserRoleName(page.userRoleNameForIns);
		userRoleDto.setReservationDisp(page.reservationDispForIns);
		userRoleDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		userRoleDto.setRegDate(GrDate.getSysTimestamp());
		userRoleDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		userRoleDto.setTimestamp(GrDate.getSysTimestamp());

		userRoleDao.insert(userRoleDto);

	}

	/**
	 * ユーザ職種の更新
	 */
	public void updUserRole(UserRoleDto userRoleDto, String userId){

		userRoleDto.setUpdUser(userId);

		userRoleDao.update(userRoleDto);

	}

	/**
	 * ユーザ職種の削除
	 */
	public void delUserRole(UserRoleDto userRoleDto){

		userRoleDao.delete(userRoleDto);

	}
}
