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

			StringBuffer sbCtd = null;
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {

				// サービス
				sbCtd = new StringBuffer();
	    		sbCtd.append(salesCourseTicketsDetailsDto.getGoodsName());
	    		sbCtd.append(" ");
	    		sbCtd.append(salesCourseTicketsDetailsDto.getSalesRoundNo());
	    		sbCtd.append(".");
	    		sbCtd.append(salesCourseTicketsDetailsDto.getCtdName());

            	salesCourseTicketsDetailsDto.setGoodsName(sbCtd.toString());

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
}
