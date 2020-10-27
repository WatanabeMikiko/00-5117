/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新コースチケット利用額DTO
 * @author kakuta
 *
 */
@Bean(table="course_tickets_available_price_new")
public class CourseTicketsAvailablePriceNewDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7677822311048137707L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 回目
	 */
	private Integer roundNo;
	/**
	 * 新利用金額
	 */
	private Integer availablePriceNew;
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

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/
	
	/**
	 * 施術名称
	 */
	private String ctdName;
	/**
	 * 施術時間
	 */
	private Timestamp workingMins;
	/**
	 * 旧利用金額
	 */
	private Integer availablePriceOld;
	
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
	 * @return roundNo
	 */
	@Column("round_no")
	public Integer getRoundNo() {
		return roundNo;
	}

	/**
	 * @param roundNo セットする roundNo
	 */
	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}

	/**
	 * @return availablePriceNew
	 */
	@Column("available_price_new")
	public Integer getAvailablePriceNew() {
		return availablePriceNew;
	}

	/**
	 * @param availablePriceNew セットする availablePriceNew
	 */
	public void setAvailablePriceNew(Integer availablePriceNew) {
		this.availablePriceNew = availablePriceNew;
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
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
	}

	/**
	 * @return ctdName
	 */
	public String getCtdName() {
		return ctdName;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Timestamp workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return workingMins
	 */
	public Timestamp getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param availablePriceOld セットする availablePriceOld
	 */
	public void setAvailablePriceOld(Integer availablePriceOld) {
		this.availablePriceOld = availablePriceOld;
	}

	/**
	 * @return availablePriceOld
	 */
	public Integer getAvailablePriceOld() {
		return availablePriceOld;
	}

}
