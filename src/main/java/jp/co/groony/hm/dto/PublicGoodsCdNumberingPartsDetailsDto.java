package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開商品コード発番部品明細DTO
 * @author shirokawa
 */
@Bean(table="public_goods_cd_numbering_parts_details")
public class PublicGoodsCdNumberingPartsDetailsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5539500430152081367L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 部品コード
	 */
	private Integer pgnpdPartsCd;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 業務商品グループフラグ
	 */
	private boolean pgnpdGoodsGroupWorkFlg;
	/**
	 * シーケンス名
	 */
	private String pgnpdSequenceName;
	/**
	 * 固定値
	 */
	private String pgnpdFixedValue;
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
	 * シーケンス値（変更前）
	 */
	private Integer pgnpdSequenceValueOld;
	/**
	 * シーケンス値
	 */
	private Integer pgnpdSequenceValue;
	
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	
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
	 * @return pgnpdPartsCd
	 */
	@Column("pgnpd_parts_cd")
	public Integer getPgnpdPartsCd() {
		return pgnpdPartsCd;
	}

	/**
	 * @param pgnpdPartsCd セットする pgnpdPartsCd
	 */
	public void setPgnpdPartsCd(Integer pgnpdPartsCd) {
		this.pgnpdPartsCd = pgnpdPartsCd;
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
	 * @return pgnpdGoodsGroupWorkFlg
	 */
	@Column("pgnpd_goods_group_work_flg")
	public boolean isPgnpdGoodsGroupWorkFlg() {
		return pgnpdGoodsGroupWorkFlg;
	}

	/**
	 * @param pgnpdGoodsGroupWorkFlg セットする pgnpdGoodsGroupWorkFlg
	 */
	public void setPgnpdGoodsGroupWorkFlg(boolean pgnpdGoodsGroupWorkFlg) {
		this.pgnpdGoodsGroupWorkFlg = pgnpdGoodsGroupWorkFlg;
	}

	/**
	 * @return pgnpdSequenceName
	 */
	@Column("pgnpd_sequence_name")
	public String getPgnpdSequenceName() {
		return pgnpdSequenceName;
	}

	/**
	 * @param pgnpdSequenceName セットする pgnpdSequenceName
	 */
	public void setPgnpdSequenceName(String pgnpdSequenceName) {
		this.pgnpdSequenceName = pgnpdSequenceName;
	}

	/**
	 * @return pgnpdFixedValue
	 */
	@Column("pgnpd_fixed_value")
	public String getPgnpdFixedValue() {
		return pgnpdFixedValue;
	}

	/**
	 * @param pgnpdFixedValue セットする pgnpdFixedValue
	 */
	public void setPgnpdFixedValue(String pgnpdFixedValue) {
		this.pgnpdFixedValue = pgnpdFixedValue;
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
	 * @return pgnpdSequenceValueOld
	 */
	public Integer getPgnpdSequenceValueOld() {
		return pgnpdSequenceValueOld;
	}

	/**
	 * @param pgnpdSequenceValueOld セットする pgnpdSequenceValueOld
	 */
	public void setPgnpdSequenceValueOld(Integer pgnpdSequenceValueOld) {
		this.pgnpdSequenceValueOld = pgnpdSequenceValueOld;
	}

	/**
	 * @return pgnpdSequenceValue
	 */
	public Integer getPgnpdSequenceValue() {
		return pgnpdSequenceValue;
	}

	/**
	 * @param pgnpdSequenceValue セットする pgnpdSequenceValue
	 */
	public void setPgnpdSequenceValue(Integer pgnpdSequenceValue) {
		this.pgnpdSequenceValue = pgnpdSequenceValue;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

}
