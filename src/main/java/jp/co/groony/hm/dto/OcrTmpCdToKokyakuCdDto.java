/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 他社レセコン OCR仮顧客紐付けコードテーブル
 *
 * @author h.ikemoto
 *
 */
@Bean(table="ocr_tmp_cd_to_kokyaku_cd")
public class OcrTmpCdToKokyakuCdDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6998083352851594681L;
	/**
	 *会社コード
	 */
	private Integer companyCd;
	/**
	 *店舗コード
	 */
	private Integer officeCd;
	/**
	 *起動区分（1:POS、0:レセコン）
	 */
	private String exeKbn;
	/**
	 *仮コード（顧客登録での仮顧客（患者）コード。tmp-yyyyMMddhhmmssSSS-ランダム4文字。POS、レセコンで同じフォーマット）
	 */
	private String tmpCd;
	/**
	 *PK顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 *レセコン患者識別コード
	 */
	private String outsideRezeptKokyakuCd;
	/**
	 *顧客連携キー（PK、レセコンで共通の顧客識別子）（無ければnull）
	 */
	private String rezeptLinkKey;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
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
	 * @return exeKbn
	 */
	@Column("exe_kbn")
	public String getExeKbn() {
		return exeKbn;
	}

	/**
	 * @param exeKbn セットする exeKbn
	 */
	public void setExeKbn(String exeKbn) {
		this.exeKbn = exeKbn;
	}

	/**
	 * @return tmpCd
	 */
	@Column("tmp_cd")
	public String getTmpCd() {
		return tmpCd;
	}

	/**
	 * @param tmpCd セットする tmpCd
	 */
	public void setTmpCd(String tmpCd) {
		this.tmpCd = tmpCd;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return outsideRezeptKokyakuCd
	 */
	@Column("outside_rezept_kokyaku_cd")
	public String getOutsideRezeptKokyakuCd() {
		return outsideRezeptKokyakuCd;
	}

	/**
	 * @param outsideRezeptKokyakuCd セットする outsideRezeptKokyakuCd
	 */
	public void setOutsideRezeptKokyakuCd(String outsideRezeptKokyakuCd) {
		this.outsideRezeptKokyakuCd = outsideRezeptKokyakuCd;
	}

	/**
	 * @return rezeptLinkKey
	 */
	@Column("rezept_link_key")
	public String getRezeptLinkKey() {
		return rezeptLinkKey;
	}

	/**
	 * @param rezeptLinkKey セットする rezeptLinkKey
	 */
	public void setRezeptLinkKey(String rezeptLinkKey) {
		this.rezeptLinkKey = rezeptLinkKey;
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
