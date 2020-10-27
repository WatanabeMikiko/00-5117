/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author k.nishikawa
 *
 */
@Bean(table="kokyaku_koumoku_kbn")
public class KokyakuKoumokuKbnDto {

	/**
	 * 
	 */
	private Integer companyCd;
	/**
	 * 
	 */
	private Integer officeCd;
	/**
	 * 
	 */
	private Integer kokyakuCd;
	/**
	 * 
	 */
	private String kyaKoumokuKbn;
	/**
	 * 
	 */
	private Timestamp openDate;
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
	 * 
	 */
	private Timestamp syncKeyDate;
	/**
	 * 
	 */
	private String syncKbn;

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
	 * @return kyaKoumokuKbn
	 */
	@Column("kya_koumoku_kbn")
	public String getKyaKoumokuKbn() {
		return kyaKoumokuKbn;
	}

	/**
	 * @param kyaKoumokuKbn セットする kyaKoumokuKbn
	 */
	public void setKyaKoumokuKbn(String kyaKoumokuKbn) {
		this.kyaKoumokuKbn = kyaKoumokuKbn;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public Timestamp getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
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
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

}
