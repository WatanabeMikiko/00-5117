/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import jp.co.groony.hm.dto.BbsCategoryDto;
import jp.co.groony.hm.dto.BbsThreadDto;



/**
 * 掲示板Top - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05604Logic extends Hmmb056Logic{
	
	/**
	 * 
	 * @author shimajiri;2010/05/31
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public String bbsCategoryName(final Integer companyCd,final long categoryCd){
		
		BbsCategoryDto dto = new BbsCategoryDto();
		dto = this.bbsCategoryDao.selectById(companyCd, categoryCd);
		return dto.getBbsCategoryName();
	}
	/**
	 * 
	 * @author shimajiri;2010/05/31
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @return
	 */
	public String bbsThreadName(Integer companyCd, long bbsCategoryCd,long bbsThreadCd){
		BbsThreadDto dto = new BbsThreadDto();
		dto = this.bbsThreadDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd);
		return dto.getBbsThreadName();
	}
	
}