package jp.co.groony.hm.web.hmml.hmml010;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;


/**
 * PC用会員ページ － 未使用コースチケット・回数券 Logicクラス
 *
 * @author ootsubo
 *
 */
public class Hmml01080Logic extends Hmml010Logic {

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
	 * 未使用コースチケット情報取得
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsList( final Integer companyCd, final String kaiinNo, final String sortType) {



		// 未使用分のある販売済みコースチケット 取得
		List<SalesCourseTicketsDto> salesCourseTicketsDtoList = this.salesCourseTicketsDao.selectAvailableByKaiinNo( companyCd, kaiinNo ,sortType);


		for( SalesCourseTicketsDto salesCourseTicketsDto : salesCourseTicketsDtoList ) {
			// 販売済みコースチケット詳細 取得
			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = this.salesCourseTicketsDetailsDao.selectAvailableBySalesCourseTicketsNo( salesCourseTicketsDto.getCompanyCd(),
					salesCourseTicketsDto.getOfficeCd(), salesCourseTicketsDto.getTermId(), salesCourseTicketsDto.getSalesCourseTicketsNo() );
			salesCourseTicketsDto.setSalesCourseTicketsDetailsDtoItems( salesCourseTicketsDetailsDtoList );

			//商品説明取得
			GoodsDto goodsDto = goodsDao.selectByGoodsId(salesCourseTicketsDto.getCompanyCd(), salesCourseTicketsDto.getGoodsId());
			if(goodsDto != null) {
				salesCourseTicketsDto.setGdsSdGoodsText(goodsDto.getGdsSdGoodsText());
			}else {
				salesCourseTicketsDto.setGdsSdGoodsText("");
			}

		}

		return salesCourseTicketsDtoList;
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

}
