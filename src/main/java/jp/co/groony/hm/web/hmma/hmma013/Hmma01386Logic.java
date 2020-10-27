/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;




/**
 * クーポンテンプレート参照
 * @author ikemoto
 *
 */
public class Hmma01386Logic extends Hmma013Logic {

	/**
	 * クーポンテンプレートTBL DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * クーポンテンプレ全件数取得
	 * @return
	 */
	public int selectCtCnt( final Integer companyCd, final String ctNameCond ) {

		return this.couponTemplateDao.selCntBySchKey(
				companyCd,
				ctNameCond == null ? null : '%' + ctNameCond + '%');
	}

	/**
	 * クーポンテンプレ一覧取得
	 * @param
	 * @return
	 */
	public List<CouponTemplateDto> selectCt( final Hmma01386Page page, final Integer companyCd ){

		return this.couponTemplateDao.selPageBySchKey(
				companyCd,
				page.ctNameCond == null ? null : '%' + page.ctNameCond + '%',
				page.sortType01386,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
