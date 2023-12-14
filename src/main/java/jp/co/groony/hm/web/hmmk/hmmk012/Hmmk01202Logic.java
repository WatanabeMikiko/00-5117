/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 *
 * PC用会員ページ － 未使用月会費・回数券 Logicクラス
 *
 * @author Sumukha
 *
 */
public class Hmmk01202Logic extends HmmkLogic {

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


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 未使用月会費情報取得
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> getSalesMonthlyMembershipFeeTicketsList( final Integer companyCd, final Integer kokyakuCd, final Integer officeCd) {

		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd);
		
		// 未使用分のある販売済み月会費 取得
		List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyTicketsDtoList = this.salesMonthlyMembershipFeePaymentDao.selectAvailableByKokyakuCd( companyCd, kokyakuCd, psmAvailableReserveTerm, null );

		for( SalesMonthlyMembershipFeePaymentDto salesMonthlyTicketsDto : salesMonthlyTicketsDtoList ) {
			// 販売済み月会費詳細 取得
			List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList = this.salesMonthlyMembershipFeeTicketsDao.selectAvailableBySalesMonthlyTicketsNo( salesMonthlyTicketsDto.getCompanyCd(), salesMonthlyTicketsDto.getOfficeCd(), salesMonthlyTicketsDto.getTermId(), salesMonthlyTicketsDto.getSmmfgNo(), salesMonthlyTicketsDto.getSmmfpNo() ,salesMonthlyTicketsDto.getRegistKbn() );
			salesMonthlyTicketsDto.setSalesMonthlyMembershipFeeTicketsDtoItems(salesMonthlyMembershipFeeTicketsDtoList);

		}

		return salesMonthlyTicketsDtoList;
	}
	
	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @return
	 */
	public int getPsmAvailableReserveTerm( Integer companyCd,  Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

	}
}
