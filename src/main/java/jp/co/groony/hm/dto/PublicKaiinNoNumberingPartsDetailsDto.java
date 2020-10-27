package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 公開会員番号発番部品明細DTO
 * @author shirokawa
 */
@Bean(table="public_kaiin_no_numbering_parts_details")
public class PublicKaiinNoNumberingPartsDetailsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8531077727173555330L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 部品コード
	 */
	private Integer pknpdPartsCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * シーケンス名
	 */
	private String pknpdSequenceName;
	/**
	 * 固定値
	 */
	private String pknpdFixedValue;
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
	private Integer pknpdSequenceValueOld;
	/**
	 * シーケンス値
	 */
	private Integer pknpdSequenceValue;

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * 表示用オフィス名
	 * 略称有り：略称表示/略称無し：名称表示
	 */
	private String ofNameDisp;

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
	 * @return pknpdPartsCd
	 */
	@Column("pknpd_parts_cd")
	public Integer getPknpdPartsCd() {
		return pknpdPartsCd;
	}

	/**
	 * @param pknpdPartsCd セットする pknpdPartsCd
	 */
	public void setPknpdPartsCd(Integer pknpdPartsCd) {
		this.pknpdPartsCd = pknpdPartsCd;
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
	 * @return pknpdSequenceName
	 */
	@Column("pknpd_sequence_name")
	public String getPknpdSequenceName() {
		return pknpdSequenceName;
	}

	/**
	 * @param pknpdSequenceName セットする pknpdSequenceName
	 */
	public void setPknpdSequenceName(String pknpdSequenceName) {
		this.pknpdSequenceName = pknpdSequenceName;
	}

	/**
	 * @return pknpdFixedValue
	 */
	@Column("pknpd_fixed_value")
	public String getPknpdFixedValue() {
		return pknpdFixedValue;
	}

	/**
	 * @param pknpdFixedValue セットする pknpdFixedValue
	 */
	public void setPknpdFixedValue(String pknpdFixedValue) {
		this.pknpdFixedValue = pknpdFixedValue;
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
	 * @return pknpdSequenceValueOld
	 */
	public Integer getPknpdSequenceValueOld() {
		return pknpdSequenceValueOld;
	}

	/**
	 * @param pknpdSequenceValueOld セットする pknpdSequenceValueOld
	 */
	public void setPknpdSequenceValueOld(Integer pknpdSequenceValueOld) {
		this.pknpdSequenceValueOld = pknpdSequenceValueOld;
	}

	/**
	 * @return pknpdSequenceValue
	 */
	public Integer getPknpdSequenceValue() {
		return pknpdSequenceValue;
	}

	/**
	 * @param pknpdSequenceValue セットする pknpdSequenceValue
	 */
	public void setPknpdSequenceValue(Integer pknpdSequenceValue) {
		this.pknpdSequenceValue = pknpdSequenceValue;
	}

	/**
	 * @return of_name
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param of_name セットする of_name
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return of_name_disp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param of_name_disp セットする of_name_disp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

}
