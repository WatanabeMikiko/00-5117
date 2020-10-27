/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.PopCategoryDao;
import jp.co.groony.hm.dao.PopDesignDao;
import jp.co.groony.hm.dto.PopCategoryDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * POPカテゴリ一覧画面
 * @author ikemoto
 *
 */
public class Hmma01100Logic extends HmmaLogic {
	
	/**
	 * POPカテゴリテーブル共通DAO
	 */
	public PopCategoryDao popCategoryDao;

	/**
	 * POPデザインDAO
	 */
	public PopDesignDao popDesignDao;   
	
	/**
	 * POPカテゴリ一覧取得
	 * 指定された列数でリストをまとめる
	 * 
	 * @param
	 * @return
	 */
	public List<PopCategoryRowDto> selectPopCategory(int col){
	
		//List<PopCategoryDto> popCatList = this.popCategoryDao.selectAll();
		List<PopCategoryDto> popCatList = this.popCategoryDao.selectAllPlusCount();
		
		List<PopCategoryRowDto> rowList = new ArrayList<PopCategoryRowDto>();
		PopCategoryRowDto rowDto = new PopCategoryRowDto();
		rowDto.setPopCategoryColItems(new ArrayList<PopCategoryDto>());
		
		if (col <= 0) {
			return rowList;
		}
		if (popCatList == null || popCatList.size() <= 0) {
			return rowList;
		}
		
        for(int i = 0; i < popCatList.size(); i++) {
        	if (i != 0 && (i % col) == 0) {
        		rowList.add(rowDto);
        		rowDto = new PopCategoryRowDto();
        		rowDto.setPopCategoryColItems(new ArrayList<PopCategoryDto>());
        	}
        	rowDto.getPopCategoryColItems().add(popCatList.get(i));
        }
        if (rowDto.getPopCategoryColItems().size() > 0) {
        	rowList.add(rowDto);
        }
		return rowList;
	}
	
}
