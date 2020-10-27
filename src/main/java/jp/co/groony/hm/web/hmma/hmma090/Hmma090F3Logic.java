package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.KarteSettingDao;
import jp.co.groony.hm.dto.KarteSettingDto;

/**
 * 電子カルテ設定
 * @author shirokawa
 */
public class Hmma090F3Logic extends Hmma090Logic {

	/**
	 * カルテ設定DAO
	 */
	public KarteSettingDao karteSettingDao;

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
	public List<KarteSettingDto> selectCoGrp(final Hmma090F3Page page) {

		return this.karteSettingDao.selectOnCompany(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getTenpoGroupNo(),
				page.sortType090F3,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 
	 * 店舗グループNoに対応する情報を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}
}
