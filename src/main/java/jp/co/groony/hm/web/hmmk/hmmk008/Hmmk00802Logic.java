/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk008;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 *モバイル－既存会員用会員情報入力完了　ロジック
 * @author shirokawa
 *
 */
public class Hmmk00802Logic extends HmmkLogic {

	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;

	/**
	 * 会社Dao
	 */
	public CompanyDao companyDao;

	/**
	 * 会員メール登録Dto取得
	 * @param kaiinMailRegisterNo 会員メール登録番号
	 * @return
	 */
	public KaiinMailRegisterDto getKaiinMailRegisterDto(Integer kaiinMailRegisterNo) {
		return this.kaiinMailRegisterDao.selectById(kaiinMailRegisterNo);
	}

	/**
	 * 会社Dto取得
	 * @param companyCd 会社コード
	 * @return
	 */
	public CompanyDto getCompanyDto(Integer companyCd) {
		return this.companyDao.selectById(companyCd);
	}
}
