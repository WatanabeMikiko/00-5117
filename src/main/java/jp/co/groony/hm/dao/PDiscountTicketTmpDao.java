package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.PDiscountTicketTmpDto;

@S2Dao(bean=PDiscountTicketTmpDto.class)
public interface PDiscountTicketTmpDao {

	public PDiscountTicketTmpDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "term_id", "sal_save_no",
			"sales_details_no", "discount_ticket_id", "discount_ticket_no" })
	public PDiscountTicketTmpDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer salSaveNo,
			Integer salesDetailsNo, Integer discountTicketId,
			Integer discountTicketNo);

	@Arguments({ "company_cd", "office_cd", "term_id", "sal_save_no" })
	public List<PDiscountTicketTmpDto> selectByIdSalSaveNo(Integer companyCd,
			Integer officeCd, String termId, Integer salSaveNo);

	public int insert(PDiscountTicketTmpDto pDiscountTicketTmpDto);

	public int update(PDiscountTicketTmpDto pDiscountTicketTmpDto);

	public int delete(PDiscountTicketTmpDto pDiscountTicketTmpDto);

}
