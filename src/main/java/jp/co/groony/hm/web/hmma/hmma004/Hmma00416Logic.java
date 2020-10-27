/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.util.List;

import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;




/**
 * クーポンテンプレート参照
 * @author ikemoto
 *
 */
public class Hmma00416Logic extends Hmma004Logic {

	/**
	 * クーポンテンプレートTBL DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * クーポンテンプレ全件数取得
	 * @return
	 */
	public int selectCtCnt( final Integer companyCd, final String mgctNameCond ) {

		return this.couponTemplateDao.selCntBySchKey(
				companyCd,
				mgctNameCond == null ? null : '%' + mgctNameCond + '%');
	}

	/**
	 * クーポンテンプレ一覧取得
	 * @param
	 * @return
	 */
	public List<CouponTemplateDto> selectCt( final Hmma00416Page page, final Integer companyCd ){

		return this.couponTemplateDao.selPageBySchKey(
				companyCd,
				page.mgctNameCond == null ? null : '%' + page.mgctNameCond + '%',
				page.sortType00412,
				(page.dispCntFrom-1),
				99999);
	}
}
