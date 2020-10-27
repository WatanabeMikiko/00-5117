/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 *
 * PC用会員ページ － 未使用コースチケット・回数券 Logicクラス
 *
 * @author ootsubo
 *
 */
public class Hmmk01200Logic extends HmmkLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販売済みコースチケット DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 未使用コースチケット情報取得
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsList( final Integer companyCd, final String kaiinNo ) {

		// 未使用分のある販売済みコースチケット 取得
		List<SalesCourseTicketsDto> salesCourseTicketsDtoList = this.salesCourseTicketsDao.selectAvailableByKaiinNo( companyCd, kaiinNo, null );

		for( SalesCourseTicketsDto salesCourseTicketsDto : salesCourseTicketsDtoList ) {
			// 販売済みコースチケット詳細 取得
			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = this.salesCourseTicketsDetailsDao.selectAvailableBySalesCourseTicketsNo( salesCourseTicketsDto.getCompanyCd(), salesCourseTicketsDto.getOfficeCd(), salesCourseTicketsDto.getTermId(), salesCourseTicketsDto.getSalesCourseTicketsNo() );
			salesCourseTicketsDto.setSalesCourseTicketsDetailsDtoItems( salesCourseTicketsDetailsDtoList );

		}

		return salesCourseTicketsDtoList;
	}
}
