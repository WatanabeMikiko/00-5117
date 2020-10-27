package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開商品コード発番部品DTO
 * @author shirokawa
 */
@Bean(table="public_goods_cd_numbering_parts")
public class PublicGoodsCdNumberingPartsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5142806366029614994L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 部品コード
	 */
	private Integer pgnpPartsCd;
	/**
	 * 部品区分（1:一括連番、2:一括固定値、3:商品グループ連番、4:商品グループ固定値）
	 */
	private String pgnpPartsKbn;
	/**
	 * 桁数
	 */
	private Integer pgnpDigit;
	/**
	 * シーケンス名
	 */
	private String pgnpSequenceName;
	/**
	 * 固定値
	 */
	private String pgnpFixedValue;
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
	 * 表示名
	 */
	private String pgnpPartsDisp;
	/**
	 * プレビュー用
	 */
	private String pgnpPartsPreview;
	/**
	 * シーケンス値（変更前）
	 */
	private Integer pgnpSequenceValueOld;
	/**
	 * シーケンス値
	 */
	private Integer pgnpSequenceValue;
	
	/**
	 * 公開商品コード発番部品明細リスト
	 */
	private List<PublicGoodsCdNumberingPartsDetailsDto> pgnpDetailsList;
	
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
	 * @return pgnpPartsCd
	 */
	@Column("pgnp_parts_cd")
	public Integer getPgnpPartsCd() {
		return pgnpPartsCd;
	}

	/**
	 * @param pgnpPartsCd セットする pgnpPartsCd
	 */
	public void setPgnpPartsCd(Integer pgnpPartsCd) {
		this.pgnpPartsCd = pgnpPartsCd;
	}

	/**
	 * @return pgnpPartsKbn
	 */
	@Column("pgnp_parts_kbn")
	public String getPgnpPartsKbn() {
		return pgnpPartsKbn;
	}

	/**
	 * @param pgnpPartsKbn セットする pgnpPartsKbn
	 */
	public void setPgnpPartsKbn(String pgnpPartsKbn) {
		this.pgnpPartsKbn = pgnpPartsKbn;
	}

	/**
	 * @return pgnpDigit
	 */
	@Column("pgnp_digit")
	public Integer getPgnpDigit() {
		return pgnpDigit;
	}

	/**
	 * @param pgnpDigit セットする pgnpDigit
	 */
	public void setPgnpDigit(Integer pgnpDigit) {
		this.pgnpDigit = pgnpDigit;
	}

	/**
	 * @return pgnpSequenceName
	 */
	@Column("pgnp_sequence_name")
	public String getPgnpSequenceName() {
		return pgnpSequenceName;
	}

	/**
	 * @param pgnpSequenceName セットする pgnpSequenceName
	 */
	public void setPgnpSequenceName(String pgnpSequenceName) {
		this.pgnpSequenceName = pgnpSequenceName;
	}

	/**
	 * @return pgnpFixedValue
	 */
	@Column("pgnp_fixed_value")
	public String getPgnpFixedValue() {
		return pgnpFixedValue;
	}

	/**
	 * @param pgnpFixedValue セットする pgnpFixedValue
	 */
	public void setPgnpFixedValue(String pgnpFixedValue) {
		this.pgnpFixedValue = pgnpFixedValue;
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
	 * @return pgnpPartsDisp
	 */
	public String getPgnpPartsDisp() {
		return pgnpPartsDisp;
	}

	/**
	 * @param pgnpPartsDisp セットする pgnpPartsDisp
	 */
	public void setPgnpPartsDisp(String pgnpPartsDisp) {
		this.pgnpPartsDisp = pgnpPartsDisp;
	}

	/**
	 * @return pgnpPartsPreview
	 */
	public String getPgnpPartsPreview() {
		return pgnpPartsPreview;
	}

	/**
	 * @param pgnpPartsPreview セットする pgnpPartsPreview
	 */
	public void setPgnpPartsPreview(String pgnpPartsPreview) {
		this.pgnpPartsPreview = pgnpPartsPreview;
	}

	/**
	 * @return pgnpSequenceValueOld
	 */
	public Integer getPgnpSequenceValueOld() {
		return pgnpSequenceValueOld;
	}

	/**
	 * @param pgnpSequenceValueOld セットする pgnpSequenceValueOld
	 */
	public void setPgnpSequenceValueOld(Integer pgnpSequenceValueOld) {
		this.pgnpSequenceValueOld = pgnpSequenceValueOld;
	}

	/**
	 * @return pgnpSequenceValue
	 */
	public Integer getPgnpSequenceValue() {
		return pgnpSequenceValue;
	}

	/**
	 * @param pgnpSequenceValue セットする pgnpSequenceValue
	 */
	public void setPgnpSequenceValue(Integer pgnpSequenceValue) {
		this.pgnpSequenceValue = pgnpSequenceValue;
	}

	/**
	 * @return pgnpDetailsList
	 */
	public List<PublicGoodsCdNumberingPartsDetailsDto> getPgnpDetailsList() {
		return pgnpDetailsList;
	}

	/**
	 * @param pgnpDetailsList セットする pgnpDetailsList
	 */
	public void setPgnpDetailsList(
			List<PublicGoodsCdNumberingPartsDetailsDto> pgnpDetailsList) {
		this.pgnpDetailsList = pgnpDetailsList;
	}

}
