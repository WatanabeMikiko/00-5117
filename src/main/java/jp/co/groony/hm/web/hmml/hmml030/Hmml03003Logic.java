/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml030;

import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 予約登録確認画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml03003Logic extends HmmlAppLogic {

	/**
	 * 商品明細DAO
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * 予約詳細 DTOリスト インデックス
	 */
	@PageScope
	public int rsvDetailsDtoIndex;


	/**
	 * 予約商品の金額を取得する
	 *
	 */
	public List<ReservationDetailsDto> getReservationGoodsPrice(List<ReservationDetailsDto> rsvDetailsDtoList, List<ReservationDetailsDto> rsvDetailsMonthlyMembershipDtoList, Integer companyCd ,Integer officeCd){
		GoodsDetailsDto dtoGoods  = null;
		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		List<ReservationDetailsDto> rsvDetailsPriceList = new ArrayList<ReservationDetailsDto>();
		
		if(rsvDetailsDtoList != null) {
			rsvDetailsPriceList.addAll(rsvDetailsDtoList);
			for(ReservationDetailsDto detail : rsvDetailsDtoList) {
				dtoGoods = goodsDetailsDao.selectById(companyCd, detail.getGoodsId(), officeCd);
				if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
					// 店舗.LiveMembers商品価格表示区分が税込のとき
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						Integer value = goodsLogic.getTaxInPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
						rsvDetailsDtoIndex++;
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						// 税抜価格を取得
						Integer value = goodsLogic.getTaxOutPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
						//総額を取得
						Integer valueInTax = goodsLogic.getTaxInPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPriceIncludeTax(valueInTax);
						rsvDetailsDtoIndex++;
					}
				}
			}
		}
		
		if(rsvDetailsMonthlyMembershipDtoList != null) {
			rsvDetailsPriceList.addAll(rsvDetailsMonthlyMembershipDtoList);	
			for(ReservationDetailsDto detail : rsvDetailsMonthlyMembershipDtoList) {
				dtoGoods = goodsDetailsDao.selectById(companyCd, detail.getGoodsId(), officeCd);
				if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
					// 店舗.LiveMembers商品価格表示区分が税込のとき
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						Integer value = goodsLogic.getTaxInPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
						rsvDetailsDtoIndex++;
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						// 税抜価格を取得
						Integer value = goodsLogic.getTaxOutPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
						//総額を取得
						Integer valueInTax = goodsLogic.getTaxInPrice(companyCd, detail.getGoodsId(), officeCd);
						rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPriceIncludeTax(valueInTax);
						rsvDetailsDtoIndex++;
					}
				}
			}
		}
		
		return rsvDetailsPriceList;
	}


}