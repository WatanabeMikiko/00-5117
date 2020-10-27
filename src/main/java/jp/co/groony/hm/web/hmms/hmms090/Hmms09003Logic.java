/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.UserServicePartDto;

import org.apache.log4j.Logger;



/**
 * 他社レセコン連携
 * OCR ログイン認証
 *
 */
public class Hmms09003Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms09003Logic.class);


/*----------------------------------------------*/
/* メンバ変数（Logic）							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 会社 Dao
	 */
	public CompanyDao companyDao;

 	/**
 	 * 販促ユーザDAO
 	 */
	public HansokuUserDao hansokuUserDao;

 	/**
 	 * ユーザ個別使用サービス権限テーブルDAO
 	 */
 	public UserServicePartDao userServicePartDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 会社情報の取得
	 *
	 * @return
	 */
	public CompanyDto getCompanyDto(int companyCd) {
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * ログイン認証
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param haPass
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto(Integer companyCd, String haUserId, String haPass) {
		return this.hansokuUserDao.selectByIdPass(companyCd, haUserId, haPass);
	}

	/**
	 * アプリ利用権限
	 *
	 * @param haUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	public UserServicePartDto getUserServicePartDto(String haUserId, Integer companyCd, String serviceCd, String funcCd) {
		return this.userServicePartDao.selectByServiceFunc(haUserId, companyCd, serviceCd, funcCd );
	}

}
