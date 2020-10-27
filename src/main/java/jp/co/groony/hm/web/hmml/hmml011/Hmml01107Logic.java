package jp.co.groony.hm.web.hmml.hmml011;

import jp.co.groony.hm.dao.KokyakuDao;

/**
 * セルフ属性登録 顧客メールアドレス編集 ロジック
 * @author shirokawa
 */
public class Hmml01107Logic extends Hmml011Logic {

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * メールアドレスが存在するか？
	 * @param companyCd
	 * @param kyaMailAddress
	 * @return
	 */
	public boolean isExistsKyaMailAddress(Integer companyCd, String kyaMailAddress, Integer notKokyakuCd){
		return this.kokyakuDao.isExistsKyaMailAddress(companyCd, kyaMailAddress, notKokyakuCd);
	}

}
