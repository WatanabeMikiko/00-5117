/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSectionDto;

/**
 * 商品部門に関する共通ロジック
 * @author kyoya
 *
 */
public class GoodsSectionLogic {
	/**
	 * 商品部門共通DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * 商品部門リストからフォーム用リストへ
	 * @author kyoya
	 * @return
	 */
	public List<FormListDto> getFormList( final Integer companyCd ) {

		List<GoodsSectionDto> goodsSectionList =
			this.goodsSectionDao.selectByCompanyCd( companyCd );

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		 for( GoodsSectionDto goodsSectionDto : goodsSectionList ) {

			 final FormListDto fldto = new FormListDto( goodsSectionDto.getSectionName(), goodsSectionDto.getSectionCd().toString() );
			 formList.add(fldto);
		 }

	    return formList;
	}
}
