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
@Bean(table = "process_round")
public class ProcessRoundDto implements Serializable, Cloneable {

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
	 * 回目
	 */
	private Integer prcRoundNo;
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
	 * 金額分配率区分（1:円、2:%）
	 */
	private Integer moneyDivisionKbn;
	/**
	 * 作業ポイント
	 */
	private Integer workPoint;
	/**
	 * 削除フラグ
	 */
	private boolean deleteFlg;
	/**
	 * 工程設定フラグ（0：一括、1：店舗毎）
	 */
	private String processSetFlg;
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
//
//	//以下DB項目以外

	/**
	 * コースチケット商品工程担当者リスト（予約用）
	 */
	private List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoItems;

	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 金額
	 */
	private Integer money;
	/**
	 * 分配率
	 */
	private Integer division;

//	/**
//	 * Product Type
//	 */
//	private Integer productType;

	@Override
	public ProcessRoundDto clone() {

		ProcessRoundDto result = null;

		try {
			result = (ProcessRoundDto) super.clone();
			if (this.reservationCourseTicketProcessChargeDtoItems != null) {
				result.setReservationCourseTicketProcessChargeDtoItems(
						new ArrayList<ReservationCourseTicketProcessChargeDto>(
								this.reservationCourseTicketProcessChargeDtoItems));
			}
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
	 * @return prcRoundNo
	 */
	@Column("prc_round_no")
	public Integer getPrcRoundNo() {
		return prcRoundNo;
	}

	/**
	 * @param prcRoundNo セットする prcRoundNo
	 */
	public void setPrcRoundNo(Integer prcRoundNo) {
		this.prcRoundNo = prcRoundNo;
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
	 * @return reservationCourseTicketProcessChargeDtoItems
	 */
	public List<ReservationCourseTicketProcessChargeDto> getReservationCourseTicketProcessChargeDtoItems() {
		return reservationCourseTicketProcessChargeDtoItems;
	}

	/**
	 * @param reservationCourseTicketProcessChargeDtoItems セットする
	 *                                                     reservationCourseTicketProcessChargeDtoItems
	 */
	public void setReservationCourseTicketProcessChargeDtoItems(
			List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoItems) {
		this.reservationCourseTicketProcessChargeDtoItems = reservationCourseTicketProcessChargeDtoItems;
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

//	/**
//	 * @param productType セットする productType
//	 */
//	public void setProductType(Integer productType) {
//		this.productType = productType;
//	}
//
//	/**
//	 * @return productType
//	 */
//	public Integer getProductType() {
//		return productType;
//	}

//	/**
//	 * @return salesCourseTicketProcessChargeDtoItems
//	 */
//	public List<SalesCourseTicketProcessChargeDto> getSalesCourseTicketProcessChargeDtoItems() {
//		return salesCourseTicketProcessChargeDtoItems;
//	}
//
//	/**
//	 * @param salesCourseTicketProcessChargeDtoItems セットする
//	 *                                               salesCourseTicketProcessChargeDtoItems
//	 */
//	public void setSalesCourseTicketProcessChargeDtoItems(
//			List<SalesCourseTicketProcessChargeDto> salesCourseTicketProcessChargeDtoItems) {
//		this.salesCourseTicketProcessChargeDtoItems = salesCourseTicketProcessChargeDtoItems;
//	}
}
