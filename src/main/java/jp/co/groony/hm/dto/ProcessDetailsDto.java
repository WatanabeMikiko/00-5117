/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 工程詳細DTO
 *
 * @author kakuta
 */
@Bean(table="process_details")
public class ProcessDetailsDto implements Serializable, Cloneable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5399256912151828807L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String prcGoodsId;
	/**
	 * 工程ID
	 */
	private Integer processId;
	/**
	 * 表示順序
	 */
	private Integer dispOrder;
	/**
	 * 金額分配率
	 */
	private Integer moneyDivision;
	/**
	 * 作業ポイント
	 */
	private Integer workPoint;
	/**
	 *  削除フラグ
	 */
	private boolean deleteFlg;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * 金額分配率区分（1:円、2:%）
	 */
	private Integer moneyDivisionKbn;

	//以下DB項目以外

	/**
	 * 商品工程担当者リスト（予約用）
	 */
	private List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoItems;

	/**
	 * 商品工程担当者リスト（会計後用）
	 */
	private List<SalesGoodsProcessChargeDto> salesGoodsProcessChargeDtoItems;

	/**
	 * コースチケット商品工程担当者リスト（会計後用）
	 */
	private List<SalesCourseTicketProcessChargeDto> salesCourseTicketProcessChargeDtoItems;

	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 工程設定フラグ（0：一括、1：店舗毎）
	 */
	private String processSetFlg;
	/**
	 * 金額
	 */
	private Integer money;
	/**
	 * 分配率
	 */
	private Integer division;

	/**
	 * Product Type
	 */
	private Integer productType;

	@Override
	public ProcessDetailsDto clone() {

		ProcessDetailsDto result = null;

		try {
			result = (ProcessDetailsDto) super.clone();
			result.setReservationGoodsProcessChargeDtoItems(
					new ArrayList<ReservationGoodsProcessChargeDto>(this.reservationGoodsProcessChargeDtoItems));
        } catch (CloneNotSupportedException cnse) {
        	//
        }
        return result;
	}
//	public ProcessDetailsDto clone() {
//		ProcessDetailsDto pdDto = new ProcessDetailsDto();
//
//		pdDto.setCompanyCd(companyCd);
//		pdDto.setOfficeCd(officeCd);
//		pdDto.setPrcGoodsId(prcGoodsId);
//		pdDto.setProcessId(companyCd);
//		pdDto.setDispOrder(companyCd);
//		pdDto.setMoneyDivision(companyCd);
//		pdDto.setWorkPoint(companyCd);
//		pdDto.setDeleteFlg(companyCd);
//		pdDto.setRegUser(companyCd);
//		pdDto.setRegDate(companyCd);
//		pdDto.setUpdUser(companyCd);
//		pdDto.setTimestamp(companyCd);
//		pdDto.setMoneyDivisionKbn(companyCd);
//		pdDto.setMoneyDivisionKbn(companyCd);
//		pdDto.setMoneyDivisionKbn(companyCd);
//		pdDto.setMoneyDivisionKbn(companyCd);
//
//		return pdDto;
//	}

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
	 * @return prcGoodsId
	 */
	@Column("prc_goods_id")
	public String getPrcGoodsId() {
		return prcGoodsId;
	}

	/**
	 * @param prcGoodsId セットする prcGoodsId
	 */
	public void setPrcGoodsId(String prcGoodsId) {
		this.prcGoodsId = prcGoodsId;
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
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return moneyDivision
	 */
	@Column("money_division")
	public Integer getMoneyDivision() {
		return moneyDivision;
	}

	/**
	 * @param moneyDivision セットする moneyDivision
	 */
	public void setMoneyDivision(Integer moneyDivision) {
		this.moneyDivision = moneyDivision;
	}

	/**
	 * @return workPoint
	 */
	@Column("work_point")
	public Integer getWorkPoint() {
		return workPoint;
	}

	/**
	 * @param workPoint セットする workPoint
	 */
	public void setWorkPoint(Integer workPoint) {
		this.workPoint = workPoint;
	}

	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public boolean isDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg セットする deleteFlg
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return moneyDivisionKbn
	 */
	@Column("money_division_kbn")
	public Integer getMoneyDivisionKbn() {
		return moneyDivisionKbn;
	}

	/**
	 * @param moneyDivisionKbn セットする moneyDivisionKbn
	 */
	public void setMoneyDivisionKbn(Integer moneyDivisionKbn) {
		this.moneyDivisionKbn = moneyDivisionKbn;
	}

	/**
	 * @return reservationGoodsProcessChargeDtoItems
	 */
	public List<ReservationGoodsProcessChargeDto> getReservationGoodsProcessChargeDtoItems() {
		return reservationGoodsProcessChargeDtoItems;
	}

	/**
	 * @param reservationGoodsProcessChargeDtoItems セットする reservationGoodsProcessChargeDtoItems
	 */
	public void setReservationGoodsProcessChargeDtoItems(
			List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoItems) {
		this.reservationGoodsProcessChargeDtoItems = reservationGoodsProcessChargeDtoItems;
	}

	/**
	 * @return processName
	 */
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
	 * @param processSetFlg セットする processSetFlg
	 */
	public void setProcessSetFlg(String processSetFlg) {
		this.processSetFlg = processSetFlg;
	}

	/**
	 * @return processSetFlg
	 */
	public String getProcessSetFlg() {
		return processSetFlg;
	}

	/**
	 * @param money セットする money
	 */
	public void setMoney(Integer money) {
		this.money = money;
	}

	/**
	 * @return money
	 */
	public Integer getMoney() {
		return money;
	}

	/**
	 * @param division セットする division
	 */
	public void setDivision(Integer division) {
		this.division = division;
	}

	/**
	 * @return division
	 */
	public Integer getDivision() {
		return division;
	}

	/**
	 * @param productType セットする productType
	 */
	public void setProductType(Integer productType) {
		this.productType = productType;
	}

	/**
	 * @return productType
	 */
	public Integer getProductType() {
		return productType;
	}

	/**
	 * @return salesGoodsProcessChargeDtoItems
	 */
	public List<SalesGoodsProcessChargeDto> getSalesGoodsProcessChargeDtoItems() {
		return salesGoodsProcessChargeDtoItems;
	}

	/**
	 * @param salesGoodsProcessChargeDtoItems セットする salesGoodsProcessChargeDtoItems
	 */
	public void setSalesGoodsProcessChargeDtoItems(
			List<SalesGoodsProcessChargeDto> salesGoodsProcessChargeDtoItems) {
		this.salesGoodsProcessChargeDtoItems = salesGoodsProcessChargeDtoItems;
	}

	/**
	 * @return salesCourseTicketProcessChargeDtoItems
	 */
	public List<SalesCourseTicketProcessChargeDto> getSalesCourseTicketProcessChargeDtoItems() {
		return salesCourseTicketProcessChargeDtoItems;
	}

	/**
	 * @param salesCourseTicketProcessChargeDtoItems セットする
	 *                                               salesCourseTicketProcessChargeDtoItems
	 */
	public void setSalesCourseTicketProcessChargeDtoItems(
			List<SalesCourseTicketProcessChargeDto> salesCourseTicketProcessChargeDtoItems) {
		this.salesCourseTicketProcessChargeDtoItems = salesCourseTicketProcessChargeDtoItems;
	}
}
