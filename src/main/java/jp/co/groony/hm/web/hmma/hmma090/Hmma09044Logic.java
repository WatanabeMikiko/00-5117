/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;


/**
 * 店舗グループ一覧
 * @author fukuie
 *
 */
public class Hmma09044Logic extends Hmma090Logic {
	
	/**
	 * 店舗TBL Dao
	 */	
	public OfficeDao officeDao;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}
	
	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<OfficeDto> selectCoGrp(final Hmma09044Page page) {
	
		return this.officeDao.selectByPointSetting(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getTenpoGroupNo(),
				page.sortType09044,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}
}
