/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;

public class Hmma024E4Logic extends Hmma024Logic {

	/**
	 * 特定機材利用商品テーブルDao
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getGoodsSpecificEquipmentDtoList(final Integer companyCd,
			final String goodsId) {

		return goodsSpecificEquipmentDao.selectByMmGoodsId(companyCd, goodsId);
	}

	/**
	 * Get monthly membership fee tickets
	 *
	 * @param page
	 * 
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDetailsDto> getMonthlyMembershipFeeGoodsDetailsDtoDispItems(
			Hmma024E4Page page) {

		List<MonthlyMembershipFeeGoodsDetailsDto> monthlyMembershipFeeGoodsDetailsDtoDispItems = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();

		int idx = 0;
		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto : page.monthlyMembershipFeeGoodsDetailsDtoItems) {
			if ((page.dispCntFrom - 1) <= idx) {
				monthlyMembershipFeeGoodsDetailsDtoDispItems.add(mmfgDto.clone());
			}
			idx++;
			if ((page.dispCntTo - 1) < idx) {
				break;
			}
		}

		return monthlyMembershipFeeGoodsDetailsDtoDispItems;
	}
}
