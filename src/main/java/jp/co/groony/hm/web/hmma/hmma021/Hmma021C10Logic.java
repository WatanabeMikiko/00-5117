package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dao.PDiscountTicketDao;
import jp.co.groony.hm.dto.PDiscountTicketDto;

public class Hmma021C10Logic extends Hmma021Logic {

	public PDiscountTicketDao pDiscountTicketDao;

	List<PDiscountTicketDto> getDiscountNamePrice(Integer companyCd,Integer officeCd,String termId,Integer salesNo){
		return pDiscountTicketDao.selectByIdSalesNo(companyCd, officeCd, termId, salesNo);
	}

}
