package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PDiscountTicketDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;

public class Hmma021C10Page extends Hmma021Page {

	@PageScope
	public String discountTicketTitle;

	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer discountTicketAll;

	@PageScope
	public int dspIndex;

	@PageScope
	public boolean authBrowseCost;

	@SubapplicationScope
	public List<PDiscountTicketDto> pDiscountTicketItems;

	@PageScope
	public int pDiscountTicketIndex;

	public transient Hmma021C10Logic hmma021c10Logic;

	private static final String PAGE_ID = "hmma_hmma021_hmma021C10";

	public Class initialize() throws Exception {

		this.setSessionObjects();
		this.companyCd = Integer.valueOf(this.request.getParameter("companyCd"));
		this.officeCd = Integer.valueOf(this.request.getParameter("officeCd"));
		this.salesNo = Integer.valueOf(this.request.getParameter("salesNo"));
        if(this.companyCd != null && this.officeCd != null && this.salesNo != null && this.request.getParameter("termId") != null)
        {
        	pDiscountTicketItems = hmma021c10Logic.getDiscountNamePrice(this.companyCd, this.officeCd,
    				this.request.getParameter("termId"), this.salesNo);
        }
		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		this.setSessionObjects();

		this.setInfoForLayout();

		return null;
	}

	public String getpDiscountTicketItemsrowStyleClass() {
		return (pDiscountTicketIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

}
