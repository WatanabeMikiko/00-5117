/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;



import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * テンプレート詳細画面ロジッククラス
 * @author ikemoto
 *
 */
public class Hmma01392Logic extends HmmaLogic {
	
	/**
	 * アンケートメールテンプレートTBL DAO
	 */
	public EnqTemplateDao enqTemplateDao;
	
	/**
	 * テンプレート情報取得(KEY)
	 * @param
	 * @return
	 * @throws IOException 
	 */
	public EnqTemplateDto selEnqTemplateById(Integer enqtNo) 
	throws IOException{
	
		HmProp hmProp = new HmProp();
		//アンケートメールテンプレート情報をDBより取得
		return this.enqTemplateDao.selectById(enqtNo, hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
	}


}
