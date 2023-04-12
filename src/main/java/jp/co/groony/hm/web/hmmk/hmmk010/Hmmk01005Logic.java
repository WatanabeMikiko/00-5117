/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.logic.GoodsLogic;


/**
 * 予約詳細
 *
 * @author kakuta
 *
 */
public class Hmmk01005Logic extends Hmmk010Logic {

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/***
	 * 予約したサービス（商品グループ）を取得する。
	 *
	 * @param reservationDto 予約DTO
	 * @return 予約商品グループリスト
	 */
	public List<ReservationDetailsDto> getReservationService(ReservationDto reservationDto) {

		// 予約詳細（商品名含む）リスト取得
		List<ReservationDetailsDto> reservationServiceList =
			this.reservationDetailsDao.selectGoodsByReservation(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd(), false);
//		// 商品名が存在したら商品グループ名にコピー
//		for(ReservationDetailsDto rdDto : reservationServiceList) {
//			if(true != GrStr.isBlank(rdDto.getGoodsName()))
//				rdDto.setGoodsGroupName(rdDto.getGoodsName());
//		}

		// コースチケット
		List<SalesCourseTicketsDetailsDto> courseItems = this.getReservationCourseTickets(reservationDto);
		
		if(courseItems != null) {
			for(SalesCourseTicketsDetailsDto ticket : courseItems) {
				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

				// 商品グループ
				reservationDetailsDto.setGoodsGroup(null);
				// 商品ID
				reservationDetailsDto.setGoodsId(null);
				// 商品グループ名
				reservationDetailsDto.setGoodsGroupName(null);
				// 商品名
				reservationDetailsDto.setGoodsName(ticket.getCtdName());

				reservationServiceList.add(reservationDetailsDto);
			}
		}
		
		// 月額会員チケット
		List<SalesMonthlyMembershipFeeTicketsDto> monthlyMembershipItems = this.getReservationMonthlyMembershipFeeTickets(reservationDto);
		
		if(monthlyMembershipItems != null) {
			for(SalesMonthlyMembershipFeeTicketsDto ticket : monthlyMembershipItems) {
				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

				// 商品グループ
				reservationDetailsDto.setGoodsGroup(null);
				// 商品ID
				reservationDetailsDto.setGoodsId(null);
				// 商品グループ名
				reservationDetailsDto.setGoodsGroupName(null);
				// 商品名
				reservationDetailsDto.setGoodsName(ticket.getSmmfgName());

				reservationServiceList.add(reservationDetailsDto);
			}
		}	

		if (0 == reservationServiceList.size()) {
			ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

			// 商品グループ
			reservationDetailsDto.setGoodsGroup(null);
			// 商品ID
			reservationDetailsDto.setGoodsId(null);
			// 商品グループ名
			reservationDetailsDto.setGoodsGroupName(Hmmk010Logic.UNDECIDED_NAME);
			// 商品名
			reservationDetailsDto.setGoodsName(Hmmk010Logic.UNDECIDED_NAME);

			reservationServiceList.add(reservationDetailsDto);
		}

		return reservationServiceList;
	}

	/**
	 * 引数の商品リストの中で金額が「会計時に入力」の商品があればtrue
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @return
	 */
	public boolean isCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
		int cnt = goodsDetailsDao.selectCountPriceInputFlg(companyCd, officeCd, goodsIdList);
		if (cnt == 0) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 合計金額を取得する
	 * @param rsvDetailsList
	 * @return
	 */
	public Integer getTotalPrice(List<ReservationDetailsDto> rsvDetailsList, Integer officeCd) {
		BigDecimal bdPrice = new BigDecimal(0);
		GoodsDetailsDto dtoGoods  = null;
		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		for(ReservationDetailsDto detail : rsvDetailsList) {

			if (detail.getGoodsId() == null) {
				continue;
			}
			dtoGoods = goodsDetailsDao.selectById(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
			if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
				// 店舗.LiveMembers商品価格表示区分が税込のとき
				if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
					// 税込価格を取得
					Integer value = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					bdPrice = bdPrice.add(new BigDecimal(value));
				}
				// 店舗.LiveMembers商品価格表示区分が税抜のとき
				else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					Integer value = goodsLogic.getTaxOutPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					bdPrice = bdPrice.add(new BigDecimal(value));
				}

//				// 税込価格を取得
//				Integer value = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
//				bdPrice = bdPrice.add(new BigDecimal(value));
			}
		}
		return bdPrice.intValue();
	}

	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
	}

	/**
	 * 合計金額を取得する（総額表示）
	 * @param rsvDetailsList
	 * @return
	 */
	public Integer getTotalPriceIncludeTax(List<ReservationDetailsDto> rsvDetailsList, Integer officeCd, String lmGoodsDispTaxKbn) {
		BigDecimal bdPrice = new BigDecimal(0);
		GoodsDetailsDto dtoGoods  = null;
		for(ReservationDetailsDto detail : rsvDetailsList) {
			if (detail.getGoodsId() == null) {
				continue;
			}
			dtoGoods = goodsDetailsDao.selectById(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
			if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
				// 店舗.LiveMembers商品価格表示区分が税込のとき
				if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					// 税込価格を取得
					Integer value = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					bdPrice = bdPrice.add(new BigDecimal(value));
				}
			}
		}
		return bdPrice.intValue();
	}
}
