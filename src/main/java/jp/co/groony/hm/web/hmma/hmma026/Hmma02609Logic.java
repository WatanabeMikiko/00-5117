/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NewsLetterSignDao;
import jp.co.groony.hm.dao.NewsLetterTemplateDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterSignDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;


/**
 * ニュースレター編集画面　ロジック
 * @author shirokawa
 *
 */
public class Hmma02609Logic extends Hmma026Logic {
	
	/**
	 * ニュースレターテンプレートテーブルDAO
	 */
	public NewsLetterTemplateDao newsLetterTemplateDao;
	
	
	public NewsLetterSignDao newsLetterSignDao;
	
	/**
	 * ニュースレターテンプレート取得
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public NewsLetterTemplateDto selectNewsLetterTemplate(final Integer nltNo){
		return this.newsLetterTemplateDao.selectById(nltNo);
	}
	
	
	/**
	 * ニュースレター署名の一覧を返す
	 * 
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getNlSignDtoList(Integer companyCd) {
		
		List<NewsLetterSignDto> list = this.newsLetterSignDao.selectByCompanyCd( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();
		
       	for(NewsLetterSignDto dto : (List<NewsLetterSignDto>) list) {
       		retList.add(new FormListDto(dto.getNlsName(), dto.getNlsNo().toString()));
       	}
       	
       	return retList;
	}	
	
	/**
	 * ニュースレター署名の取得
	 * 
	 * @param companyCd
	 * @return
	 */
	public NewsLetterSignDto getNlSignDto(Integer companyCd, Integer nlsNo) {
	
		return newsLetterSignDao.selectById(companyCd, nlsNo);
	}	
	
}
