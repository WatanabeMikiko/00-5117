/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.OfficeDto;


/**
 * ステップメール店舗一覧
 *
 * @author ikemoto
 *
 */
public class Hmma00558Logic extends Hmma005Logic {

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループマッピングTBL Dao
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 * 店舗一覧取得
	 * @param
	 * @return
	 */
	public List<OfficeDto> selectCoGrp(final Hmma00558Page page) {

		return this.officeDao.selectStepMailCntByCompany(
				page.getHansokuUserDto().getTenpoGroupNo(), page.getHansokuUserDto().getCompanyCd(), page.stmgStepItemCd,
				page.sortType00558,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

}
