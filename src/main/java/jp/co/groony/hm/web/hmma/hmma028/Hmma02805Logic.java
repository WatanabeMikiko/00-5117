package jp.co.groony.hm.web.hmma.hmma028;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesExpHistoryDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.util.GrStr;


/**
 * 施術履歴
 * @author shirokawa
 */
public class Hmma02805Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 売上 拡張DAO（施術履歴）
	 */
	public SalesExpHistoryDao salesExpHistoryDao;

	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 予約詳細テーブルDAO
	 */
	public ReservationDetailsDao reservationDetailsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 施術履歴取得
	 * @param companyCd
	 * @param officdCd
	 * @param kaiinNo
	 * @param cutSalHuNameSizeOn
	 */
	public List<SalesExpHistoryDto> selectSalesHistoryByKaiinNo(Integer companyCd, Integer officdCd, String kaiinNo, boolean cutSalHuNameSizeOn){
		Integer cutSalHuNameSize = new Integer(100);
		if(cutSalHuNameSizeOn) {
			cutSalHuNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02804.HistHuName.cutsize");
		}
		List<SalesExpHistoryDto> salList = this.salesExpHistoryDao.selectSalesHistoryByKaiinNo2(companyCd,officdCd,kaiinNo,cutSalHuNameSize,20);
		for(SalesExpHistoryDto sal : salList){
			//改行を置換する
			sal.setSalMemo(this.replaceNewLineToBrTag(sal.getSalMemo()));
			sal.setReservationKarteMemo(this.replaceNewLineToBrTag(sal.getReservationKarteMemo()));

			sal.setSalesDetailsItems(this.salesDetailsDao.selectBySalesNo(sal.getCompanyCd(), sal.getOfficeCd(), sal.getSalTermId(), sal.getSalesNo()));
			//利用コースチケット
			sal.setSalesCourseTicketsDetailsDtoItems(this.getUsedCourseTicketsList(sal.getCompanyCd(), sal.getOfficeCd(), sal.getSalTermId(), sal.getSalesNo()));
		}
		return salList;
	}

	/**
	 * 予約・施術メモで表示する形式のコースチケット名文字列を作成し返す
	 *
	 * @param goodsName
	 * @param salesRoundNo
	 * @param ctdName
	 * @return
	 */
	public String compileCourseTicketsDisplayName(String goodsName, Integer salesRoundNo, String ctdName) {
		// "チケット名 回数.販売時施術名称" の形式
		StringBuffer sbCtd = new StringBuffer();
		sbCtd.append(goodsName);
		sbCtd.append(" ");
		sbCtd.append(salesRoundNo);
		sbCtd.append(".");
		sbCtd.append(ctdName);
		return sbCtd.toString();
	}

	/**
	 * 利用コースチケット
	 *
	 * @param companyCd
	 * @param usedOfficeCd
	 * @param usedTermId
	 * @param usedSalesNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getUsedCourseTicketsList(Integer companyCd, Integer usedOfficeCd, String usedTermId, Integer usedSalesNo) {

		//List<SalesCourseTicketsDetailsDto> list = new ArrayList<SalesCourseTicketsDetailsDto>();
		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = salesCourseTicketsDetailsDao.selectUsedBySalesNo(companyCd, usedOfficeCd, usedTermId, usedSalesNo);
		if (salesCourseTicketsDetailsDtoList != null && salesCourseTicketsDetailsDtoList.size() > 0) {

    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {

				// サービス
    			salesCourseTicketsDetailsDto.setGoodsName(this.compileCourseTicketsDisplayName(
    					salesCourseTicketsDetailsDto.getGoodsName()
    					, salesCourseTicketsDetailsDto.getSalesRoundNo()
    					, salesCourseTicketsDetailsDto.getCtdName())
    			);

    		}
    		/*
			SalesCourseTicketsDetailsDto preDto = salesCourseTicketsDetailsDtoList.get(0);
			//施術名
			String ctdName = "";

    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {

    			if (preDto.getOfficeCd().equals(salesCourseTicketsDetailsDto.getOfficeCd()) &&
    					preDto.getTermId().equals(salesCourseTicketsDetailsDto.getTermId()) &&
    					preDto.getSalesCourseTicketsNo().equals(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo())) {
    				if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

    					if (GrStr.isBlank(ctdName)) {

    						ctdName += salesCourseTicketsDetailsDto.getCtdName();
    					} else {

    						ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
    					}
    				}
    			} else {

        			if (!GrStr.isBlank(ctdName)) {
        				ctdName = "[" + ctdName + "]";
        			}
                	//商品名
                	preDto.setGoodsName(preDto.getGoodsName() + ctdName);

                	list.add(preDto);

                	ctdName = "";

    				if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

    					if (GrStr.isBlank(ctdName)) {

    						ctdName += salesCourseTicketsDetailsDto.getCtdName();
    					} else {

    						ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
    					}
    				}
    			}

    			preDto = salesCourseTicketsDetailsDto;
			}


			if (!GrStr.isBlank(ctdName)) {
				ctdName = "[" + ctdName + "]";
			}
        	//商品名
        	preDto.setGoodsName(preDto.getGoodsName() + ctdName);

        	list.add(preDto);
        	*/

		}
		//return list;
		return salesCourseTicketsDetailsDtoList;
	}

	/**
	 * 未会計予約の商品名リスト
	 */
	public List<ReservationDetailsDto> selectUnaccountedReservationDetailsList(Integer companyCd,Integer officeCd, List<Long> reservationCdList) {
		List<ReservationDetailsDto> rdList = new ArrayList<ReservationDetailsDto>();
		if (reservationCdList != null && reservationCdList.isEmpty() != true) {
			rdList = reservationDetailsDao.selectByReservationCdList(companyCd, officeCd, reservationCdList);
		}
		return rdList;
	}

	/**
	 * 未会計予約のコースチケット詳細リスト
	 *
	 * @param companyCd
	 * @param reservationCdList
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> selectReservedCourseTicketsDetailsList(Integer companyCd, List<Long> reservationCdList) {
		List<SalesCourseTicketsDetailsDto> sctdList = new ArrayList<SalesCourseTicketsDetailsDto>();
		if (reservationCdList != null && reservationCdList.isEmpty() != true) {
			sctdList = this.salesCourseTicketsDetailsDao.selectReservedListByReservationCd(companyCd, reservationCdList);
		}
		return sctdList;
	}
}
