/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;



import java.io.IOException;

import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * テンプレート詳細画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma00414Logic extends HmmaLogic {

	/**
	 * クーポンテンプレートTBL DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * テンプレート情報取得(KEY)
	 * @param
	 * @return
	 * @throws IOException
	 */
	public CouponTemplateDto selMgcTemplateById(Integer ctNo, Integer companyCd)
	throws IOException{

		//クーポンテンプレート情報をDBより取得
		return this.couponTemplateDao.selectById(ctNo, companyCd);
	}


}
