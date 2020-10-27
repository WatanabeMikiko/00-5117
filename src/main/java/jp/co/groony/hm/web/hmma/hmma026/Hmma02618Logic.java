/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.List;

import jp.co.groony.hm.dao.NewsLetterSignDao;
import jp.co.groony.hm.dto.NewsLetterSignDto;
import jp.co.groony.util.GrDate;

/**
 * ニュースレター署名登録画面
 * @author shirokawa
 *
 */
public class Hmma02618Logic extends Hmma026Logic {

	/**
	 * ニュースレター署名TBL DAO
	 */
	public NewsLetterSignDao newsLetterSignDao;
	
	
	/**
	 * 署名取得
	 * @param
	 * @return
	 */
	public NewsLetterSignDto getSig( final Integer companyCd, Integer nlsNo ) { 
		
		return this.newsLetterSignDao.selectById(companyCd, nlsNo);
		
	}
	
	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<NewsLetterSignDto> selectSign( final Integer companyCd ) {
	
		return this.newsLetterSignDao.selectByCompanyCd( companyCd );
	}	
	
	
	/**
	 * 署名登録
	 * @param
	 * @return
	 */
	public void regSig( final Hmma02618Page page ) {
		
		NewsLetterSignDto dto = new NewsLetterSignDto();
   		
		//新規登録
		if (page.selectedNlsNo == null) {
    		
    		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    		dto.setNlsName(page.nlsName);
    		dto.setNlsText(page.nlsText);
    		dto.setRegDate(GrDate.getSysTimestamp());
    		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
    		dto.setTimestamp(GrDate.getSysTimestamp());
    		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    		
    		this.newsLetterSignDao.insert(dto);
		} else {
		//更新	
			dto = this.newsLetterSignDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.selectedNlsNo);
			
    		dto.setNlsName(page.nlsName);
    		dto.setNlsText(page.nlsText);
    		dto.setTimestamp(page.updDate);
    		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    		
    		this.newsLetterSignDao.update(dto);
		}
	}
}
