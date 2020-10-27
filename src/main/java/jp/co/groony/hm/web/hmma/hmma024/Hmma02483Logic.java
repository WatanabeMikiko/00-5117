/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 販売済チャージチケット更新
 * @author ikemoto
 *
 */
public class Hmma02483Logic extends Hmma024Logic {


	/**
	 * 販売済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * チケットIDの重複チェック（会社で一意）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesChargeTicketsNo
	 * @param ticketsNoRemarks
	 */
	public void checkTicketId(Integer companyCd, Integer officeCd, String termId, Integer salesChargeTicketsNo, String ticketsNoRemarks) {

		if (GrStr.isBlank(ticketsNoRemarks)) {
			return;
		}

		int cnt = salesChargeTicketsDao.selectCntByNotIdTicketsNoRemarks(companyCd, officeCd, termId, salesChargeTicketsNo, ticketsNoRemarks);
		if (cnt > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(ticketsNoRemarks);
			throw new SRuntimeException("Eapp1259", olist.toArray());
		}

	}

	/**
	 * 販売済コースチケットの更新
	 *
	 * @param page
	 */
	public void updateSalesChargeTickets(Hmma02483Page page) {

		SalesChargeTicketsDto salesChargeTicketsDto = salesChargeTicketsDao.selectById(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd4Param, page.termId4Param, page.salesChargeTicketsNo4Param);

		//有効期限のチェック（最後にチャージした日より前の日付を有効期限にした）
		if (page.limitDate != null && GrDate.rdownTimestamp(salesChargeTicketsDto.getLastestChargeDate(), "HOUR").compareTo(page.limitDate) > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(GrDate.timestampToStr(salesChargeTicketsDto.getLastestChargeDate(), "yyyy/MM/dd"));
			throw new SRuntimeException("Eapp1263", olist.toArray());
		}
		//有効期限
		salesChargeTicketsDto.setLimitDate(page.limitDate);
		//チケットID
		salesChargeTicketsDto.setTicketsNoRemarks(page.ticketsNoRemarks);
		//顧客
		salesChargeTicketsDto.setKaiinNo(page.kaiinNo);
		salesChargeTicketsDto.setKyaName(page.kyaName);
		//備考
		salesChargeTicketsDto.setRemarks(page.remarks);

		salesChargeTicketsDao.update(salesChargeTicketsDto);

	}
}
