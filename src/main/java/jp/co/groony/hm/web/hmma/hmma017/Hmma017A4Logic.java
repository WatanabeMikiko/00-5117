/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.SalesChargeTicketsUsedHistoryDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;



/**
 * メモ確認・編集ダイアログ
 * @author yamada
 *
 */
public class Hmma017A4Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 販売済チャージチケット利用済み履歴Dao
	 */
	public SalesChargeTicketsUsedHistoryDao sctuhDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 売上を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 *
	 * @return
	 */
	public SalesDto selectSales(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {
		SalesDto salesDto = this.salesDao.selectById(companyCd, officeCd, termId, salesNo);
		if(null == salesDto) return null;

		// チケット使用額
		SalesChargeTicketsUsedHistoryDto sctuhDto =
			this.sctuhDao.selectUsePriceByKaiinNo(
					companyCd, officeCd, termId, salesNo, salesDto.getSalKaiinNo());
		if (null != sctuhDto) {
			salesDto.setUsedChargePrice(sctuhDto.getUsedPrice());
		}
		return salesDto;
	}

	/**
	 * 顧客を取得する
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto selectKokyaku(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * ユーザを取得する
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public HansokuUserDto selectSalHaUser(Integer companyCd, String haUserId) {
		return this.hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * 明細を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public List<SalesDetailsDto> selectSalesDetails(Integer companyCd, Integer officeCd, String termId, Integer salesNo) {

		List<SalesDetailsDto> lstDetail = this.salesDetailsDao.selectListBySalesNo(companyCd, officeCd, termId, salesNo);

		List<SalesCourseTicketsDetailsDto> lstTicket =
			this.salesCourseTicketsDetailsDao.selectListUseTicket(companyCd, officeCd, termId, salesNo);

		SalesDetailsDto dtoDetail = null;
		for(SalesCourseTicketsDetailsDto dtoSctd : lstTicket) {
			dtoDetail = new SalesDetailsDto();
			StringBuffer sbCtd = new StringBuffer();
			sbCtd.append(dtoSctd.getGoodsName());
			sbCtd.append(" ");
			sbCtd.append(dtoSctd.getSalesRoundNo());
			sbCtd.append(".");
			sbCtd.append(dtoSctd.getCtdName());
			dtoDetail.setSadGoodsName(sbCtd.toString());
			lstDetail.add(dtoDetail);
		}
		return lstDetail;
	}

	/**
	 * メモ更新
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param memo
	 * @param userId
	 * @return
	 */
	public Integer updateMemo(Integer companyCd, Integer officeCd, String termId, Integer salesNo, String memo, String userId) {
		return this.salesDao.updateSalesMemo(companyCd, officeCd, termId, salesNo, memo, userId);
	}
}
