/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;

import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;

/**
 * アンケートクーポンテンプレート詳細
 * @author ootsubo
 *
 */
public class Hmma01387Logic extends Hmma013Logic {

	/**
	 * アンケートクーポンテンプレートTBL DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * クーポンテンプレ情報取得
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	public CouponTemplateDto selectCt( final Integer ctNo, final Integer companyCd ) throws IOException {

		return this.couponTemplateDao.selectById(ctNo, companyCd);
	}
}
