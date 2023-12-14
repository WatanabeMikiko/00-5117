package jp.co.groony.hm.web.hmml.hmml010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;


/**
 * PC用会員ページ － 未使用月会費・回数券 Logicクラス
 *
 * @author Sumukha
 *
 */
public class Hmml01082Logic extends Hmml010Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販売済み月会費 DAO
	 */
	public transient SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * 販売済み月会費詳細 DAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 商品 DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 未使用月会費情報取得
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> getSalesMonthlyMembershipFeeTicketsList( final Integer companyCd, final Integer kokyakuCd, int psmAvailableReserveTerm, final String sortType ) {

		// 未使用分のある販売済み月会費 取得
		List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyTicketsDtoList = this.salesMonthlyMembershipFeePaymentDao.selectAvailableByKokyakuCd( companyCd, kokyakuCd, psmAvailableReserveTerm, sortType );

		for( SalesMonthlyMembershipFeePaymentDto salesMonthlyTicketsDto : salesMonthlyTicketsDtoList ) {
			// 販売済み月会費詳細 取得
			List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList = this.salesMonthlyMembershipFeeTicketsDao.selectAvailableBySalesMonthlyTicketsNo( salesMonthlyTicketsDto.getCompanyCd(), salesMonthlyTicketsDto.getOfficeCd(), salesMonthlyTicketsDto.getTermId(), salesMonthlyTicketsDto.getSmmfgNo(), salesMonthlyTicketsDto.getSmmfpNo(),  salesMonthlyTicketsDto.getRegistKbn()  );
			salesMonthlyTicketsDto.setSalesMonthlyMembershipFeeTicketsDtoItems(salesMonthlyMembershipFeeTicketsDtoList);
			//商品説明取得
			GoodsDto goodsDto = goodsDao.selectByGoodsId(salesMonthlyTicketsDto.getCompanyCd(), salesMonthlyTicketsDto.getGoodsId());
			if(goodsDto != null) {
				salesMonthlyTicketsDto.setGdsSdGoodsText(goodsDto.getGdsSdGoodsText());
			}else {
				salesMonthlyTicketsDto.setGdsSdGoodsText("");
			}

		}

		return salesMonthlyTicketsDtoList;
	}

	/**
	 * 予約リスト取得　LMアプリ
	 * @param 会社コード
	 * @param 会員番号
	 * @return 予約リスト
	 */
	public List<ReservationDto> getReservationList(Integer companyCd, String kyaKaiinNo,String sortType) {

		List<ReservationDto> reservationList =
			this.reservationDao.selectReservationByKaiinNoLM(companyCd, kyaKaiinNo, 0, Integer.MAX_VALUE,sortType);

		return reservationList != null ? reservationList : new ArrayList<ReservationDto>();
	}

	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getPsmAvailableReserveTerm( Integer companyCd, Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

	}
}
