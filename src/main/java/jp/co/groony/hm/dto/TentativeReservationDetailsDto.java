/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 仮予約詳細
 * @author mcea-yamada
 *
 */
@Bean(table="tentative_reservation_details")
public class TentativeReservationDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1488560267174678377L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/

	/**
	 * 仮予約番号
	 */
	private Long tReservationCd;

	/**
	 * 仮予約詳細番号
	 */
	private Integer tReservationDetailsCd;

	/**
	 * 商品ID
	 */
	private String goodsId;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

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
	private Timestamp updDate;

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/
	/**
	 * @return tReservationCd
	 */
	@Column("t_reservation_cd")
	public Long gettReservationCd() {
		return tReservationCd;
	}

	/**
	 * @param tReservationCd セットする tReservationCd
	 */
	public void settReservationCd(Long tReservationCd) {
		this.tReservationCd = tReservationCd;
	}

	/**
	 * @return tReservationDetailsCd
	 */
	@Column("t_reservation_details_cd")
	public Integer gettReservationDetailsCd() {
		return tReservationDetailsCd;
	}

	/**
	 * @param tReservationDetailsCd セットする tReservationDetailsCd
	 */
	public void settReservationDetailsCd(Integer tReservationDetailsCd) {
		this.tReservationDetailsCd = tReservationDetailsCd;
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
	 * @return regDate
	 */
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	@Column("reg_date")
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updDate
	 */
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	@Column("upd_date")
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
