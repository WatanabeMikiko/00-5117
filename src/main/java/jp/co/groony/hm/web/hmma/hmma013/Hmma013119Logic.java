/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dto.EnqTemplateDto;




/**
 * メールテンプレート参照
 * @author ikemoto
 *
 */
public class Hmma013119Logic extends Hmma013Logic {

	/**
	 * アンケートテンプレートTBL DAO
	 */
	public EnqTemplateDao enqTemplateDao;
	
	/**
	 * メールテンプレ全件数取得
	 * @return
	 */
	public int selectEnqtCnt( final Integer companyCd, final String enqtNameCond ) {
		
		return this.enqTemplateDao.selCntBySchKey( 
				companyCd, 
				enqtNameCond == null ? null : '%' + enqtNameCond + '%'); 
	}
	
	/**
	 * メールテンプレ一覧取得
	 * @param
	 * @return
	 */
	public List<EnqTemplateDto> selectEnqt( final Hmma013119Page page, final Integer companyCd ){
	
		return this.enqTemplateDao.selPageBySchKey( 
				companyCd, 
				page.enqtNameCond == null ? null : '%' + page.enqtNameCond + '%',
				page.sortType013119,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
