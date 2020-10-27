package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 商品工程設定 店舗一覧 ロジック
 * @author shirokawa
 */
public class Hmma090A3Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * オフィスDao
	 */
	public OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗一覧件数取得
	 * @param companyCd
	 * @return
	 */
	public Integer selectOfficeCount(Integer companyCd, Integer tenpoGroupNo){
		return this.officeDao.selectCountByTenpoGroupNo2(companyCd, tenpoGroupNo);
	}

	/**
	 * 店舗一覧取得
	 * @param companyCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<OfficeDto> selectOffice(Integer companyCd, Integer tenpoGroupNo, int dispCntFrom, int dispCnt){
		return this.officeDao.selectByTenpoGroupNo2(companyCd, tenpoGroupNo, HmConst.SORT_OF_SORT_NO_ASC, dispCntFrom, dispCnt);
	}

}
