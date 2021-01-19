/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * ToDoの画面 ロジック
 * @author kubota
 *
 */
public class Hmma02449Dialog01Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	public HansokuUserDao hansokuUserDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 責任者ユーザ一覧取得
	 * @param
	 * @return
	 */
	public List<HansokuUserDto> selectHaAdminUser(Integer companyCd) {

		List<HansokuUserDto> data = this.hansokuUserDao.getAdminUser(companyCd) ;

		return data ;
	}

	/**
	 * 承認権限ユーザ一覧取得
	 * @param
	 * @return
	 */
	public List<HansokuUserDto> selectHaAuthUser(Integer companyCd, String funcCd) {

		List<HansokuUserDto> data = this.hansokuUserDao.getAuthUser(companyCd, funcCd) ;

		return data ;
	}

	/**
	 * 承認権限ユーザ一覧取得
	 * @param
	 * @return
	 */
	public List<HansokuUserDto> selectHaAuthUserCst(Integer companyCd, String funcCd) {

		List<HansokuUserDto> data = this.hansokuUserDao.getAuthUserCst(companyCd, funcCd) ;

		return data ;
	}

}
