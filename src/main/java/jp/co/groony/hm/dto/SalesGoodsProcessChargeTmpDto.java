/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品工程施術担当者(会計前保存用)
 * @author y.tamura
 *
 */
@Bean(table="sales_goods_process_charge_tmp")
public class SalesGoodsProcessChargeTmpDto implements Serializable {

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
	 * 売上一時保存No
	 */
	private Integer salSaveNo;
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
	private String goodsProcesshaUserName;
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
	private Timestamp syncKeyDate;
	/**
	 *
	 */
	private String syncKbn;
	/**
	 *
	 */
	private Integer salesDetailsNo;
	/**
	 *
	 */
	private Integer salesGoodsProcessChargeNo;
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
	 * 予約・会計判定Flg(1:予約・2:会計)
	 */
	private Integer salResSalesFlg;

/**
 * 以下表示項目
 */

	/**
	 * 売上明細の売上金額（割引後の金額）
	 */
	private Integer goodsProcessSadSaleProceeds;

	/**
	 * 担当設定時の金額
	 */
	private Integer reservationSalesGoodsPrice;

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
	 * @return salSaveNo
	 */
	@Column("sal_save_no")
	public Integer getSalSaveNo() {
		return salSaveNo;
	}

	/**
	 * @param salSaveNo セットする salSaveNo
	 */
	public void setSalSaveNo(Integer salSaveNo) {
		this.salSaveNo = salSaveNo;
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
	public String getGoodsProcesshaUserName() {
		return goodsProcesshaUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setGoodsProcesshaUserName(String goodsProcesshaUserName) {
		this.goodsProcesshaUserName = goodsProcesshaUserName;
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
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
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
	 * @return salesGoodsProcessChargeNo
	 */
	@Column("sales_goods_process_charge_no")
	public Integer getSalesGoodsProcessChargeNo() {
		return salesGoodsProcessChargeNo;
	}

	/**
	 * @param salesGoodsProcessChargeNo セットする salesGoodsProcessChargeNo
	 */
	public void setSalesGoodsProcessChargeNo(Integer salesGoodsProcessChargeNo) {
		this.salesGoodsProcessChargeNo = salesGoodsProcessChargeNo;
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
	 * @return salResSalesFlg
	 */
	@Column("sal_res_sales_flg")
	public Integer getSalResSalesFlg() {
		return salResSalesFlg;
	}

	/**
	 * @param salResSalesFlg セットする salResSalesFlg
	 */
	public void setSalResSalesFlg(Integer salResSalesFlg) {
		this.salResSalesFlg = salResSalesFlg;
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

	/**
	 * @return reservationSalesGoodsPrice
	 */
	public Integer getReservationSalesGoodsPrice() {
		return reservationSalesGoodsPrice;
	}

	/**
	 * @param reservationSalesGoodsPrice セットする reservationSalesGoodsPrice
	 */
	public void setReservationSalesGoodsPrice(Integer reservationSalesGoodsPrice) {
		this.reservationSalesGoodsPrice = reservationSalesGoodsPrice;
	}

}
