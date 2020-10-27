/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;


/**
 * 業務商品グループ共通ロジック
 * @author shirokawa
 *
 */
public class GoodsGroupWorkLogic{

	/**
	 * 業務用商品グループDAO
	 */
	public GoodsGroupWorkDao goodsGroupWorkDao;

	/**
	 * 業務用商品グループのリスト取得
	 * @author shirokawa
	 * @param companyCd 	：会社コード（必須）
	 * @param tenpoGroupNo	：店舗グループNO（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormList(final Integer companyCd, final Integer tenpoGroupNo) {

		if( tenpoGroupNo == null ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//汎用マスタ（会社単位）取得
		final List<GoodsGroupWorkDto> ggfwList = this.goodsGroupWorkDao.selectByTenpoGroupNo( companyCd, tenpoGroupNo );

		for(GoodsGroupWorkDto ggfwdto : (List<GoodsGroupWorkDto>) ggfwList)
		{
			final FormListDto fldto = new FormListDto(ggfwdto.getGoodsGroupWorkName(), ggfwdto.getGoodsGroupWork());
			formList.add(fldto);
		}

		return formList;
	}
}
