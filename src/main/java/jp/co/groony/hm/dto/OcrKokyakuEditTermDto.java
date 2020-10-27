/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 他社レセコン OCR顧客編集中テーブル
 *
 * @author h.ikemoto
 *
 */
@Bean(table="ocr_kokyaku_edit_term")
public class OcrKokyakuEditTermDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7601366374748896609L;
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
	 *PK顧客コード（新規の場合は仮コード[tmp-yyyyMMddhhmmssSSS-ランダム4文字]、更新の場合はPK顧客コード。レセコンからの登録なら0）
	 */
	private String editPkKokyakuCd;
	/**
	 *レセコン患者識別コード（新規の場合は仮コード[tmp-yyyyMMddhhmmssSSS-ランダム4文字]、更新の場合は患者番号。POSからの登録なら0）
	 */
	private String editOutsideRezeptKokyakuCd;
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
	 * @return editPkKokyakuCd
	 */
	@Column("edit_pk_kokyaku_cd")
	public String getEditPkKokyakuCd() {
		return editPkKokyakuCd;
	}

	/**
	 * @param editPkKokyakuCd セットする editPkKokyakuCd
	 */
	public void setEditPkKokyakuCd(String editPkKokyakuCd) {
		this.editPkKokyakuCd = editPkKokyakuCd;
	}

	/**
	 * @return editOutsideRezeptKokyakuCd
	 */
	@Column("edit_outside_rezept_kokyaku_cd")
	public String getEditOutsideRezeptKokyakuCd() {
		return editOutsideRezeptKokyakuCd;
	}

	/**
	 * @param editOutsideRezeptKokyakuCd セットする editOutsideRezeptKokyakuCd
	 */
	public void setEditOutsideRezeptKokyakuCd(String editOutsideRezeptKokyakuCd) {
		this.editOutsideRezeptKokyakuCd = editOutsideRezeptKokyakuCd;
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
