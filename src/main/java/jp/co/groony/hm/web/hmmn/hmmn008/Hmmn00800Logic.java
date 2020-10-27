/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn008;

import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;

/**
 * 商品金額変更日設定
 * @author kakuta
 *
 */
public class Hmmn00800Logic extends HmmnLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 利用会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 適用年月日一覧取得
	 * 
	 * @author kakuta
	 * 
	 * @param coSyaMeiCond
	 * @param sortType
	 */
	public List<CompanyDto> selectCompanyList(String coSyaMeiCond, String sortType) {
		return companyDao.selectPsmcApplyNewPriceDate(coSyaMeiCond, sortType);
	}

	/**
	 * 適用年月日保存
	 * 
	 * @author kakuta
	 * 
	 * @param hmmn00800Page
	 */
	public void save(Hmmn00800Page page) {
		PosSystemManageCompanyDto psmcDto = null;
		for (CompanyDto cDto: page.companyItems) {
			if (!cDto.isApplyNewPriceDateSetFlag()) {
				continue;
			}
			if (cDto.getPsmcCompanyCd() == null) {
				psmcDto = new PosSystemManageCompanyDto();
				psmcDto.setCompanyCd(cDto.getCompanyCd());
				psmcDto.setApplyNewPriceDate(cDto.getApplyNewPriceDate());
				psmcDto.setApplyNewPriceFlag(false);
				psmcDto.setRegUser(page.getTantouEigyouDto().getTaEigyoCd());
				psmcDto.setRegDate(GrDate.getSysTimestamp());
				psmcDto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
				psmcDto.setTimestamp(GrDate.getSysTimestamp());
				this.posSystemManageCompanyDao.insert(psmcDto);
			} else {
				this.posSystemManageCompanyDao.updateApplyNewPriceDate(
						cDto.getCompanyCd(), 
						cDto.getApplyNewPriceDate(), 
						false, 
						page.getTantouEigyouDto().getTaEigyoCd());
			}
		}
	}
}
