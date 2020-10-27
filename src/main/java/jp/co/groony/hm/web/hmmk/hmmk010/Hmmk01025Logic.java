/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;

/**
 * ご予約 サービスグループ選択 ロジッククラス
 *
 * @author nishiki
 *
 */
public class Hmmk01025Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	public transient GoodsLogic goodsLogic;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 商品グループリストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループリスト
	 */
	private List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
		return this.goodsGroupDao.selectByOfficeCdServiceDisp(companyCd, officeCd);
	}

	/**
	 * 商品グループ絞り込みチェックボックス用に商品グループを取得する(OMGカスタマイズ)
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return List 商品グループ名リスト
	 */
	public List<SelectBoxDto> getGoodsGroupNameList(Integer companyCd, Integer officeCd) {
		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);

		// 戻り値
		List<SelectBoxDto> retList = new ArrayList<SelectBoxDto>();
		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			SelectBoxDto selectBoxDto = new SelectBoxDto();
			List<GoodsDto> goodsItems;
			// 商品一覧取得
			goodsItems = goodsLogic.getOptionGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), null, officeCd);

			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			else{
				selectBoxDto.setChecked(false);
				selectBoxDto.setNeme(gdsGrpDto.getGoodsGroupName());
				retList.add(selectBoxDto);
			}
		}
		return retList;
	}


}
