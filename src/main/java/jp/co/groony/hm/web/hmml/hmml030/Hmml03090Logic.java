package jp.co.groony.hm.web.hmml.hmml030;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;

/**
 * LMアプリ用会員ページ － ログイン画面
 *
 *
 */
public class Hmml03090Logic extends HmmlLogic{

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 会社コードから店舗コードを返す
	 * TODO:正式なロジックができたらこれは消す
	 * @param companyCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd){
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

}
