/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約一覧画面ロジック
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmml.HmmlLogic;

/**
 *  PC用会員ページ － 予約一覧画面
 *
 * @author abe
 *
 */
public class Hmml00500Logic extends HmmlLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * POS管理Dao
	 */
	public transient PosSystemManageDao posSystemManageDao;

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

	/**
	 * 販促ユーザーDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 予約詳細DAO
	 */
	public transient ReservationDetailsDao reservationDetailsDao;

	/**
	 * 販売済みコースチケットDAO
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 商品明細DAO
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	/**
	 * オフィスDAO
	 */
	public transient OfficeDao officeDao;
	
	/**
	 * 購入済月会費商品チケットDAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * ポイントシステム利用フラグ取得
	 * @param 会社コード
	 * @return
	 */
	public boolean getPointActiveFlg(Integer companyCd) {

		int cnt = posSystemManageDao.selectPointActiveCount(companyCd);

		if (cnt > 0) return true;

		return false;
	}

	/**
	 * 予約リスト取得
	 * @param 会社コード
	 * @param 会員番号
	 * @return 予約リスト
	 */
	public List<ReservationDto> getReservationList(Integer companyCd, String kyaKaiinNo,String sortType) {

		List<ReservationDto> reservationList =
			this.reservationDao.selectReservationByKaiinNo(companyCd, kyaKaiinNo, 0, Integer.MAX_VALUE,sortType);

		return reservationList != null ? reservationList : new ArrayList<ReservationDto>();
	}

	/**
	 * 担当者データを取得する
	 * @param 会社コード
	 * @param 販促ユーザID(担当者ID)
	 * @return 担当者データ
	 */
	public HansokuUserDto getTantouData(Integer companyCd, String haUserId) {

		HansokuUserDto haUserDto = this.hansokuUserDao.selectById(companyCd, haUserId);

		return haUserDto;
	}

	/**
	 * 予約詳細（商品グループ）を取得する。
	 * @param 予約 Dto
	 * @return 予約商品グループリスト
	 */
	public List<ReservationDetailsDto> getReservationService(ReservationDto reservationDto) {

		List<ReservationDetailsDto> reservationServiceList =
			this.reservationDetailsDao.selectGoodsByReservation(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd(), false);

		return reservationServiceList;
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
	 * 合計金額を取得する
	 * @param rsvDetailsList
	 * @return
	 */
	public Integer getServiceTotalPrice(List<ReservationDetailsDto> rsvDetailsList, Integer officeCd) {
		BigDecimal bdPrice = new BigDecimal(0);
		GoodsDetailsDto dtoGoods  = null;
		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		for(ReservationDetailsDto detail : rsvDetailsList) {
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
			}
		}
		return bdPrice.intValue();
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
	public Integer getServiceTotalPriceIncludeTax(List<ReservationDetailsDto> rsvDetailsList, Integer officeCd,String lmGoodsDispTaxKbn) {
		BigDecimal bdPrice = new BigDecimal(0);
		GoodsDetailsDto dtoGoods  = null;
		for(ReservationDetailsDto detail : rsvDetailsList) {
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

	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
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
