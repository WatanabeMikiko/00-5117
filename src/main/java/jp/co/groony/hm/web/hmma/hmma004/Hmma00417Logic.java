/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;

import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;

/**
 * クーポンテンプレート詳細
 * @author ikemoto
 *
 */
public class Hmma00417Logic extends Hmma004Logic {

	/**
	 * クーポンテンプレートTBL DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * メールテンプレ情報取得
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	public CouponTemplateDto selectCt( final Integer ctNo, final Integer companyCd ) throws IOException {

		return this.couponTemplateDao.selectById(ctNo, companyCd);
	}
}
