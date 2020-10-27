/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品予約可能日時 DTO
 * @author kakuta
 *
 */
@Bean(table="goods_reservation_datetime")
public class GoodsReservationDatetimeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3132377130411598129L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品予約可能日時No
	 */
	private Integer grdNo;
	/**
	 * 商品予約日
	 */
	private Timestamp grdDate;
	/**
	 * 商品予約開始時間
	 */
	private Timestamp grdStartTime;
	/**
	 * 商品予約終了時間
	 */
	private Timestamp grdEndTime;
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
	 * @return grdNo
	 */
	@Column("grd_no")
	public Integer getGrdNo() {
		return grdNo;
	}

	/**
	 * @param grdNo セットする grdNo
	 */
	public void setGrdNo(Integer grdNo) {
		this.grdNo = grdNo;
	}

	/**
	 * @return grdDate
	 */
	@Column("grd_date")
	public Timestamp getGrdDate() {
		return grdDate;
	}

	/**
	 * @param grdDate セットする grdDate
	 */
	public void setGrdDate(Timestamp grdDate) {
		this.grdDate = grdDate;
	}

	/**
	 * @return grdStartTime
	 */
	@Column("grd_start_time")
	public Timestamp getGrdStartTime() {
		return grdStartTime;
	}

	/**
	 * @param grdStartTime セットする grdStartTime
	 */
	public void setGrdStartTime(Timestamp grdStartTime) {
		this.grdStartTime = grdStartTime;
	}

	/**
	 * @return grdEndTime
	 */
	@Column("grd_end_time")
	public Timestamp getGrdEndTime() {
		return grdEndTime;
	}

	/**
	 * @param grdEndTime セットする grdEndTime
	 */
	public void setGrdEndTime(Timestamp grdEndTime) {
		this.grdEndTime = grdEndTime;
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

}
