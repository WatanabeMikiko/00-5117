package jp.co.groony.hm.web.hmms.hmms085;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers予約一覧 ロジック
 * @author shirokawa
 */
public class Hmms08515Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 予約 Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * 予約詳細DAO
	 */
	public ReservationDetailsDao reservationDetailsDao;

	/**
	 * 販売済みコースチケットDAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品管理共通ロジック
	 */
	public GoodsLogic goodsLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 予約一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public ArrayList<HashMap<String, Object>> getReservationList(Integer companyCd, Integer officeCd, Integer kokyakuCd){

		//顧客コードで顧客DTOを取得して、会員番号を取得する
		KokyakuDto kokyaku = this.kokyakuDao.selectById(companyCd, kokyakuCd);
		String kyaKaiinNo = kokyaku.getKyaKaiinNo();

		//予約一覧DTOで取得
		List<ReservationDto> reservationDtoList = this.reservationDao.selectReservationByOfficeCdKaiinNo(companyCd, officeCd, kyaKaiinNo);

		ArrayList<HashMap<String, Object>> reservationMapList = new ArrayList<HashMap<String, Object>>();

		HashMap<String, Object> reservationMap;

		//DTOのリストから端末へ渡すデータを作成する
		for(ReservationDto reservationDto : reservationDtoList) {

			reservationMap = new HashMap<String, Object>();

			//予約日時（開始時間）
			reservationMap.put("rsvStartTime", reservationDto.getReservationStartTime().getTime());

			//スタッフ名
			if(null == reservationDto.getTantouId()) {
				reservationMap.put("rsvStaffName", "指名なし");// 指名なし
			} else {
				reservationMap.put("rsvStaffName", reservationDto.getTantouName());
			}

			// サービス名称
			List<ReservationDetailsDto> rsvDetailsList = this.getReservationService(reservationDto);

			StringBuilder dspName = new StringBuilder();
			List<String> goodsIdList = new ArrayList<String>();

			if(null != rsvDetailsList) {
				for(ReservationDetailsDto rsvDetailsDto : rsvDetailsList) {
					if(0 < dspName.length())
						dspName.append("　⁄　");
					if(true != GrStr.isBlank(rsvDetailsDto.getGoodsName()))
						dspName.append(rsvDetailsDto.getGoodsName());
					else
						dspName.append(rsvDetailsDto.getGoodsGroupName());

					goodsIdList.add(rsvDetailsDto.getGoodsId());
				}
			}

			// コース
			List<SalesCourseTicketsDetailsDto> lstCourseTicket = this.getReservationCourseTickets(reservationDto);
			for(SalesCourseTicketsDetailsDto courseTicket : lstCourseTicket) {
				if(0 < dspName.length()) dspName.append("　⁄　");
				dspName.append(courseTicket.getCtdName());
			}

			if(0 < dspName.length())
				reservationMap.put("rsvServiceName", new String(dspName));
			else
				reservationMap.put("rsvServiceName", "未定");	// 未定

			// 合計金額
			reservationMap.put("serviceTotalPrice", this.getServiceTotalPrice(rsvDetailsList, reservationDto.getOfficeCd()));	// 未定

			reservationMapList.add(reservationMap);
		}

		return reservationMapList;
	}


	/*
	 * 以下Hmml00500Logicからコピー
	 */

	/**
	 * 予約詳細（商品グループ）を取得する。
	 * @param 予約 Dto
	 * @return 予約商品グループリスト
	 */
	private List<ReservationDetailsDto> getReservationService(ReservationDto reservationDto) {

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
	private List<SalesCourseTicketsDetailsDto> getReservationCourseTickets(ReservationDto reservationDto) {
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
	private Integer getServiceTotalPrice(List<ReservationDetailsDto> rsvDetailsList, Integer officeCd) {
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

}
