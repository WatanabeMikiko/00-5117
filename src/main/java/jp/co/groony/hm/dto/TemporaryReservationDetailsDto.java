/**
 * 一時会員用予約詳細 Dto
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 一時会員用予約詳細 Dto
 *
 * @author abe
 *
 */
@Bean(table="temporary_reservation_details")
public class TemporaryReservationDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -265757325371748244L;
	/**
	 * 一時会員予約番号
	 */
	private Integer temporaryNo;
	/**
	 * 一時会員予約明細番号
	 */
	private Integer temporaryDetailsNo;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品グループ（互換性を保つための項目 将来的には未使用となる）
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名（互換性を保つための項目 将来的には未使用となる）
	 */
	private String goodsGroupName;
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
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * @return temporaryNo
	 */
	@Column("temporary_no")
	public Integer getTemporaryNo() {
		return temporaryNo;
	}

	/**
	 * @param temporaryNo セットする temporaryNo
	 */
	public void setTemporaryNo(Integer temporaryNo) {
		this.temporaryNo = temporaryNo;
	}

	/**
	 * @return temporaryDetailsNo
	 */
	@Column("temporary_details_no")
	public Integer getTemporaryDetailsNo() {
		return temporaryDetailsNo;
	}

	/**
	 * @param temporaryDetailsNo セットする temporaryDetailsNo
	 */
	public void setTemporaryDetailsNo(Integer temporaryDetailsNo) {
		this.temporaryDetailsNo = temporaryDetailsNo;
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
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroupName
	 */
	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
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
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

}
