/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;

/**
 * サービスカテゴリに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmServiceCategoryLogic {
	/**
	 * サービステーブル共通DAO
	 */
	public ServiceCategoryDao serviceCategoryDao;
	
	/**
	 * サービスアプリケーションリスト取得
	 * 
	 * @return アプリリスト
	 */
	public List<FormListDto> getServiceCategoryList( String serviceKbn ) {

		List<ServiceCategoryDto> list = this.serviceCategoryDao.selectByServiceKbn( serviceKbn );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( ServiceCategoryDto dto : (List<ServiceCategoryDto>) list ) {
			
			 final FormListDto fldto = new FormListDto(dto.getServiceCatName(), dto.getServiceCatCd());
			 formList.add(fldto);
		 }

	    return formList;
	}
}
