/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dto.EnqTemplateDto;







/**
 * メールテンプレート詳細
 * @author ootsubo
 *
 */
public class Hmma01395Logic extends Hmma013Logic {

	/**
	 * アンケートテンプレートTBL DAO
	 */
	public EnqTemplateDao enqTemplateDao;
	
	/**
	 * メールテンプレ情報取得
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	public EnqTemplateDto selectEnqt( final Integer enqtNo ) throws IOException {
		
		return this.enqTemplateDao.selectById(enqtNo, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
	}
	

}
