/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms090;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;



/**
 * 他社レセコン連携
 * OCRオプションありなしの判断（レセコンから実行される）
 *
 */
public class Hmms09007Logic extends Hmms090Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/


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

}
