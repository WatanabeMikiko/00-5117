/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NewsLetterSignDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterSignDto;


/**
 * ニュースレター追加画面（本文）　ロジック
 * @author shirokawa
 *
 */
public class Hmma02606Logic extends Hmma026Logic {

	/**
	 * ニュースレター署名DAO
	 */
	public NewsLetterSignDao newsLetterSignDao;
	
	/**
	 * ニュースレター署名の取得
	 * 
	 * @param companyCd、nlsNo
	 * @return
	 */
	public NewsLetterSignDto getNewsLetterSignDto(Integer companyCd, Integer nlsNo) {
		return newsLetterSignDao.selectById(companyCd, nlsNo);
	}	
	
	/**
	 * ニュースレター署名の一覧を返す
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getNewsLetterSignDtoList(Integer companyCd) {
		
		List<NewsLetterSignDto> list = this.newsLetterSignDao.selectByCompanyCd( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();
		
       	for(NewsLetterSignDto dto : (List<NewsLetterSignDto>) list) {
       		retList.add(new FormListDto(dto.getNlsName(), dto.getNlsNo().toString()));
       	}
       	
       	return retList;
	}	
	
}
