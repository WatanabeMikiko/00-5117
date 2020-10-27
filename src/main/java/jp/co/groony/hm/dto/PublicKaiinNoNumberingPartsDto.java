package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開会員番号発番部品DTO
 * @author shirokawa
 */
@Bean(table="public_kaiin_no_numbering_parts")
public class PublicKaiinNoNumberingPartsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7796089418101044936L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 部品コード
	 */
	private Integer pknpPartsCd;
	/**
	 * 部品区分（1:一括連番、2:一括固定値、3:店舗連番、4:店舗固定値）
	 */
	private String pknpPartsKbn;
	/**
	 * 桁数
	 */
	private Integer pknpDigit;
	/**
	 * シーケンス名
	 */
	private String pknpSequenceName;
	/**
	 * 固定値
	 */
	private String pknpFixedValue;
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
	private String pknpPartsDisp;
	/**
	 * プレビュー用
	 */
	private String pknpPartsPreview;
	/**
	 * シーケンス値（変更前）
	 */
	private Integer pknpSequenceValueOld;
	/**
	 * シーケンス値
	 */
	private Integer pknpSequenceValue;
	
	/**
	 * 公開会員番号発番部品明細リスト
	 */
	private List<PublicKaiinNoNumberingPartsDetailsDto> pknpDetailsList;
	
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
	 * @return pknpPartsCd
	 */
	@Column("pknp_parts_cd")
	public Integer getPknpPartsCd() {
		return pknpPartsCd;
	}

	/**
	 * @param pknpPartsCd セットする pknpPartsCd
	 */
	public void setPknpPartsCd(Integer pknpPartsCd) {
		this.pknpPartsCd = pknpPartsCd;
	}

	/**
	 * @return pknpPartsKbn
	 */
	@Column("pknp_parts_kbn")
	public String getPknpPartsKbn() {
		return pknpPartsKbn;
	}

	/**
	 * @param pknpPartsKbn セットする pknpPartsKbn
	 */
	public void setPknpPartsKbn(String pknpPartsKbn) {
		this.pknpPartsKbn = pknpPartsKbn;
	}

	/**
	 * @return pknpDigit
	 */
	@Column("pknp_digit")
	public Integer getPknpDigit() {
		return pknpDigit;
	}

	/**
	 * @param pknpDigit セットする pknpDigit
	 */
	public void setPknpDigit(Integer pknpDigit) {
		this.pknpDigit = pknpDigit;
	}

	/**
	 * @return pknpSequenceValueOld
	 */
	public Integer getPknpSequenceValueOld() {
		return pknpSequenceValueOld;
	}

	/**
	 * @param pknpSequenceValueOld セットする pknpSequenceValueOld
	 */
	public void setPknpSequenceValueOld(Integer pknpSequenceValueOld) {
		this.pknpSequenceValueOld = pknpSequenceValueOld;
	}

	/**
	 * @return pknpSequenceName
	 */
	@Column("pknp_sequence_name")
	public String getPknpSequenceName() {
		return pknpSequenceName;
	}

	/**
	 * @param pknpSequenceName セットする pknpSequenceName
	 */
	public void setPknpSequenceName(String pknpSequenceName) {
		this.pknpSequenceName = pknpSequenceName;
	}

	/**
	 * @return pknpFixedValue
	 */
	@Column("pknp_fixed_value")
	public String getPknpFixedValue() {
		return pknpFixedValue;
	}

	/**
	 * @param pknpFixedValue セットする pknpFixedValue
	 */
	public void setPknpFixedValue(String pknpFixedValue) {
		this.pknpFixedValue = pknpFixedValue;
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
	 * @return pknpPartsDisp
	 */
	public String getPknpPartsDisp() {
		return pknpPartsDisp;
	}

	/**
	 * @param pknpPartsDisp セットする pknpPartsDisp
	 */
	public void setPknpPartsDisp(String pknpPartsDisp) {
		this.pknpPartsDisp = pknpPartsDisp;
	}

	/**
	 * @return pknpPartsPreview
	 */
	public String getPknpPartsPreview() {
		return pknpPartsPreview;
	}

	/**
	 * @param pknpPartsPreview セットする pknpPartsPreview
	 */
	public void setPknpPartsPreview(String pknpPartsPreview) {
		this.pknpPartsPreview = pknpPartsPreview;
	}

	/**
	 * @return pknpSequenceValue
	 */
	public Integer getPknpSequenceValue() {
		return pknpSequenceValue;
	}

	/**
	 * @param pknpSequenceValue セットする pknpSequenceValue
	 */
	public void setPknpSequenceValue(Integer pknpSequenceValue) {
		this.pknpSequenceValue = pknpSequenceValue;
	}

	/**
	 * @return pknpDetailsList
	 */
	public List<PublicKaiinNoNumberingPartsDetailsDto> getPknpDetailsList() {
		return pknpDetailsList;
	}

	/**
	 * @param pknpDetailsList セットする pknpDetailsList
	 */
	public void setPknpDetailsList(
			List<PublicKaiinNoNumberingPartsDetailsDto> pknpDetailsList) {
		this.pknpDetailsList = pknpDetailsList;
	}

}
