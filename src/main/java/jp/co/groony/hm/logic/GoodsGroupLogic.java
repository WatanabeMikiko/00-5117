/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.util.GrStr;

/**
 * 商品グループ共通ロジック
 * 
 * @author kakuta
 *
 */
public class GoodsGroupLogic {

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 商品グループのリスト取得
	 * 
	 * @author kakuta
	 * @param companyCd
	 *            ：会社コード（必須）
	 * @param tenpoGroupCd
	 *            ：オフィスコード（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getGoodsGroupList(final Integer companyCd, final Integer officeCd) {

		if (companyCd == null || officeCd == null) {
			return null;
		}

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 汎用マスタ（会社単位）取得
		final List<GoodsGroupDto> ggList = this.goodsGroupDao.selectByOfficeCd(companyCd, officeCd);

		for (GoodsGroupDto ggdto : (List<GoodsGroupDto>) ggList) {
			final FormListDto fldto = new FormListDto(ggdto.getGoodsGroupName(), ggdto.getGoodsGroup());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 商品グループのリスト取得
	 * 
	 * @author kakuta
	 * @param companyCd
	 *            ：会社コード（必須）
	 * @param tenpoGroupNo
	 *            ：店舗グループNO（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormList(final Integer companyCd, final Integer tenpoGroupNo) {

		if (tenpoGroupNo == null) {
			return null;
		}

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 汎用マスタ（会社単位）取得
		final List<GoodsGroupDto> ggList = this.goodsGroupDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);

		for (GoodsGroupDto ggdto : (List<GoodsGroupDto>) ggList) {
			String label = ggdto.getGoodsGroupName();
			if (!GrStr.isBlank(ggdto.getSectionName())) {
				label += " （部門：" + ggdto.getSectionName() + "）";
			}
			final FormListDto fldto = new FormListDto(label, ggdto.getGoodsGroup());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 商品グループのリスト取得
	 * 
	 * @author kakuta
	 * @param companyCd
	 *            ：会社コード（必須）
	 * @param tenpoGroupNo
	 *            ：店舗グループNO（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormList2(final Integer companyCd, final Integer tenpoGroupNo) {

		if (tenpoGroupNo == null) {
			return null;
		}

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 汎用マスタ（会社単位）取得
		final List<GoodsGroupDto> ggList = this.goodsGroupDao.selectByTenpoGroupNo2(companyCd, tenpoGroupNo);

		for (GoodsGroupDto ggdto : (List<GoodsGroupDto>) ggList) {
			final FormListDto fldto = new FormListDto(ggdto.getGoodsGroupName(), ggdto.getGoodsGroup());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 商品グループをフォームリストに変換
	 * 
	 * @author kakuta
	 * @param 商品グループDTOリスト
	 * @return フォーム用リスト
	 */
	public List<FormListDto> convFormList(final List<GoodsGroupDto> ggList) {

		if (ggList == null) {
			return null;
		}

		// フォーム用リスト生成
		List<FormListDto> formList = new ArrayList<FormListDto>();

		for (GoodsGroupDto ggdto : (List<GoodsGroupDto>) ggList) {
			final FormListDto fldto = new FormListDto(ggdto.getGoodsGroupName(), ggdto.getGoodsGroup());
			formList.add(fldto);
		}

		return formList;
	}
}
