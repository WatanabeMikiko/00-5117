package jp.co.groony.hm.web.hmml.hmml025;

import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

public class Hmml02501Logic extends HmmlAppLogic{

	/**
	 * 顧客ログイン情報 Dao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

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
	 * 販売済みコースチケットDAO
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;
	
	/**
	 * 購入済月会費商品チケットDAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 顧客ログイン情報（顧客マスタ)
	 * @param 顧客コード
	 * @return 顧客ログイン情報 Dto
	 */
	public KokyakuLoginDto getKokyakuData(Integer kokyakuCd){

		return this.kokyakuLoginDao.selectById(kokyakuCd);
	}

	/**
	 * 予約商品の金額を取得する
	 *
	 */
	public List<ReservationDetailsDto> getReservationGoodsPrice(List<ReservationDetailsDto> rsvDetailsDtoList, Integer officeCd){
		GoodsDetailsDto dtoGoods  = null;
		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		List<ReservationDetailsDto> rsvDetailsPriceList = rsvDetailsDtoList;
		for(ReservationDetailsDto detail : rsvDetailsDtoList) {
			dtoGoods = goodsDetailsDao.selectById(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
			if(dtoGoods != null && null != dtoGoods.getGddGoodsPrice()) {
				// 店舗.LiveMembers商品価格表示区分が税込のとき
				if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
					// 税込価格を取得
					Integer value = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
					rsvDetailsDtoIndex++;
				}
				// 店舗.LiveMembers商品価格表示区分が税抜のとき
				else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					// 税抜価格を取得
					Integer value = goodsLogic.getTaxOutPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPrice(value);
					//総額を取得
					Integer valueInTax = goodsLogic.getTaxInPrice(detail.getCompanyCd(), detail.getGoodsId(), detail.getOfficeCd());
					rsvDetailsPriceList.get(rsvDetailsDtoIndex).setReservationGoodsPriceIncludeTax(valueInTax);
					rsvDetailsDtoIndex++;
				}
			}
		}
		return rsvDetailsPriceList;
	}

	/**
	 * 予約詳細（コースチケット）を取得する
	 * @param reservationDto
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getReservationCourseTickets(ReservationDto reservationDto) {
		List<SalesCourseTicketsDetailsDto> lstCourseTicket =
			salesCourseTicketsDetailsDao.selectByreservationCd(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		return lstCourseTicket;
	}
	
	/**
	 * 予約詳細（コースチケット）を取得する
	 * @param reservationDto
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getReservationMonthlyMembershipFeeTickets(ReservationDto reservationDto) {
		List<SalesMonthlyMembershipFeeTicketsDto> lstMonthlyMembershipFeeTicket =
				salesMonthlyMembershipFeeTicketsDao.selectByreservationCd(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		return lstMonthlyMembershipFeeTicket;
	}
}
