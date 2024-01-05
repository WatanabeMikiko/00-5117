/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table = "sales_course_ticket_process_charge")
public class SalesCourseTicketProcessChargeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6224363000407208594L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String termId;
	/**
	 *
	 */
	private Integer salesNo;
	/**
	 *
	 */
	private Integer salesCourseTicketsNo;
	/**
	 *
	 */
	private Integer salesRoundNo;
	/**
	 *
	 */
	private Integer salesCourseTicketsOfficeCd;
	/**
	 *
	 */
	private String salesCourseTicketsTermId;
	/**
	 *
	 */
	private String goodsId;
	/**
	 *
	 */
	private Integer processId;
	/**
	 *
	 */
	private String processName;
	/**
	 *
	 */
	private String haUserId;
	/**
	 *
	 */
	private String haUserName;
	/**
	 *
	 */
	private Boolean rpcPowerFlg;
	/**
	 *
	 */
	private Integer rpcSaleProceeds;
	/**
	 *
	 */
	private Float rpcWorkPoint;
	/**
	 *
	 */
	private Boolean rpcDeleteFlg;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;
	/**
	 *
	 */
	private Integer salesDetailsNo;
	/**
	 *
	 */
	private Integer salesCourseTicketProcessChargeNo;
	/**
	 *
	 */
	private Integer rpcMasterDispOrder;
	/**
	 *
	 */
	private Integer rpcMasterMoneyDivision;
	/**
	 *
	 */
	private Integer rpcMasterWorkPoint;
	/**
	 *
	 */
	private Integer rpcMasterMoneyDivisionKbn;
	/**
	 * 販売時利用金額
	 */
	private Integer availablePrice;

	/**
	 * 売上明細の売上金額（割引後の金額）
	 */
	private Integer goodsProcessSadSaleProceeds;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return salesCourseTicketsNo
	 */
	@Column("sales_course_tickets_no")
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo セットする salesCourseTicketsNo
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
	}

	/**
	 * @return salesRoundNo
	 */
	@Column("sales_round_no")
	public Integer getSalesRoundNo() {
		return salesRoundNo;
	}

	/**
	 * @param salesRoundNo セットする salesRoundNo
	 */
	public void setSalesRoundNo(Integer salesRoundNo) {
		this.salesRoundNo = salesRoundNo;
	}

	/**
	 * @return salesCourseTicketsOfficeCd
	 */
	@Column("sales_course_tickets_office_cd")
	public Integer getSalesCourseTicketsOfficeCd() {
		return salesCourseTicketsOfficeCd;
	}

	/**
	 * @param salesCourseTicketsOfficeCd セットする salesCourseTicketsOfficeCd
	 */
	public void setSalesCourseTicketsOfficeCd(Integer salesCourseTicketsOfficeCd) {
		this.salesCourseTicketsOfficeCd = salesCourseTicketsOfficeCd;
	}

	/**
	 * @return salesCourseTicketsTermId
	 */
	@Column("sales_course_tickets_term_id")
	public String getSalesCourseTicketsTermId() {
		return salesCourseTicketsTermId;
	}

	/**
	 * @param salesCourseTicketsTermId セットする salesCourseTicketsTermId
	 */
	public void setSalesCourseTicketsTermId(String salesCourseTicketsTermId) {
		this.salesCourseTicketsTermId = salesCourseTicketsTermId;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return processId
	 */
	@Column("process_id")
	public Integer getProcessId() {
		return processId;
	}

	/**
	 * @param processId セットする processId
	 */
	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	/**
	 * @return processName
	 */
	@Column("process_name")
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return rpcPowerFlg
	 */
	@Column("rpc_power_flg")
	public Boolean getRpcPowerFlg() {
		return rpcPowerFlg;
	}

	/**
	 * @param rpcPowerFlg セットする rpcPowerFlg
	 */
	public void setRpcPowerFlg(Boolean rpcPowerFlg) {
		this.rpcPowerFlg = rpcPowerFlg;
	}

	/**
	 * @return rpcSaleProceeds
	 */
	@Column("rpc_sale_proceeds")
	public Integer getRpcSaleProceeds() {
		return rpcSaleProceeds;
	}

	/**
	 * @param rpcSaleProceeds セットする rpcSaleProceeds
	 */
	public void setRpcSaleProceeds(Integer rpcSaleProceeds) {
		this.rpcSaleProceeds = rpcSaleProceeds;
	}

	/**
	 * @return rpcWorkPoint
	 */
	@Column("rpc_work_point")
	public Float getRpcWorkPoint() {
		return rpcWorkPoint;
	}

	/**
	 * @param rpcWorkPoint セットする rpcWorkPoint
	 */
	public void setRpcWorkPoint(Float rpcWorkPoint) {
		this.rpcWorkPoint = rpcWorkPoint;
	}

	/**
	 * @return rpcDeleteFlg
	 */
	@Column("rpc_delete_flg")
	public Boolean getRpcDeleteFlg() {
		return rpcDeleteFlg;
	}

	/**
	 * @param rpcDeleteFlg セットする rpcDeleteFlg
	 */
	public void setRpcDeleteFlg(Boolean rpcDeleteFlg) {
		this.rpcDeleteFlg = rpcDeleteFlg;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo セットする salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}

	/**
	 * @return salesCourseTicketProcessChargeNo
	 */
	@Column("sales_course_ticket_process_charge_no")
	public Integer getSalesCourseTicketProcessChargeNo() {
		return salesCourseTicketProcessChargeNo;
	}

	/**
	 * @param salesCourseTicketProcessChargeNo セットする
	 *                                         salesCourseTicketProcessChargeNo
	 */
	public void setSalesCourseTicketProcessChargeNo(Integer salesCourseTicketProcessChargeNo) {
		this.salesCourseTicketProcessChargeNo = salesCourseTicketProcessChargeNo;
	}

	/**
	 * @return rpcMasterDispOrder
	 */
	@Column("rpc_master_disp_order")
	public Integer getRpcMasterDispOrder() {
		return rpcMasterDispOrder;
	}

	/**
	 * @param rpcMasterDispOrder セットする rpcMasterDispOrder
	 */
	public void setRpcMasterDispOrder(Integer rpcMasterDispOrder) {
		this.rpcMasterDispOrder = rpcMasterDispOrder;
	}

	/**
	 * @return rpcMasterMoneyDivision
	 */
	@Column("rpc_master_money_division")
	public Integer getRpcMasterMoneyDivision() {
		return rpcMasterMoneyDivision;
	}

	/**
	 * @param rpcMasterMoneyDivision セットする rpcMasterMoneyDivision
	 */
	public void setRpcMasterMoneyDivision(Integer rpcMasterMoneyDivision) {
		this.rpcMasterMoneyDivision = rpcMasterMoneyDivision;
	}

	/**
	 * @return rpcMasterWorkPoint
	 */
	@Column("rpc_master_work_point")
	public Integer getRpcMasterWorkPoint() {
		return rpcMasterWorkPoint;
	}

	/**
	 * @param rpcMasterWorkPoint セットする rpcMasterWorkPoint
	 */
	public void setRpcMasterWorkPoint(Integer rpcMasterWorkPoint) {
		this.rpcMasterWorkPoint = rpcMasterWorkPoint;
	}

	/**
	 * @return rpcMasterMoneyDivisionKbn
	 */
	@Column("rpc_master_money_division_kbn")
	public Integer getRpcMasterMoneyDivisionKbn() {
		return rpcMasterMoneyDivisionKbn;
	}

	/**
	 * @param rpcMasterMoneyDivisionKbn セットする rpcMasterMoneyDivisionKbn
	 */
	public void setRpcMasterMoneyDivisionKbn(Integer rpcMasterMoneyDivisionKbn) {
		this.rpcMasterMoneyDivisionKbn = rpcMasterMoneyDivisionKbn;
	}

	/**
	 * @return the availablePrice
	 */
	public Integer getAvailablePrice() {
		return availablePrice;
	}

	/**
	 * @param availablePrice the availablePrice to set
	 */
	public void setAvailablePrice(Integer availablePrice) {
		this.availablePrice = availablePrice;
	}

	/**
	 * @return goodsProcessSadSaleProceeds
	 */
	public Integer getGoodsProcessSadSaleProceeds() {
		return goodsProcessSadSaleProceeds;
	}

	/**
	 * @param goodsProcessSadSaleProceeds セットする goodsProcessSadSaleProceeds
	 */
	public void setGoodsProcessSadSaleProceeds(Integer goodsProcessSadSaleProceeds) {
		this.goodsProcessSadSaleProceeds = goodsProcessSadSaleProceeds;
	}
}
