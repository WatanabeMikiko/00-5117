package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客マイレージ顧客グループDao
 * @author shirokawa
 */
@Bean(table="kokyaku_mileage_kokyaku_group")
public class KokyakuMileageKokyakuGroupDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8585861566641183514L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客マイレージNo.
	 */
	private Integer kyaMileageNo;

	/**
	 * 顧客グループコード
	 */
	private Integer kokyakuGroupCode;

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

/*-------------------------------------------*/
/*-画面表示用								-*/
/*-------------------------------------------*/
	/**
	 * 顧客グループ名
	 */
	private String kokyakuGroupName;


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
	 * @return kyaMileageNo
	 */
	@Column("kya_mileage_no")
	public Integer getKyaMileageNo() {
		return kyaMileageNo;
	}

	/**
	 * @param kyaMileageNo セットする kyaMileageNo
	 */
	public void setKyaMileageNo(Integer kyaMileageNo) {
		this.kyaMileageNo = kyaMileageNo;
	}

	/**
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode セットする kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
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
	 * @return kokyakuGroupName
	 */
	public String getKokyakuGroupName() {
		return kokyakuGroupName;
	}

	/**
	 * @param kokyakuGroupName セットする kokyakuGroupName
	 */
	public void setKokyakuGroupName(String kokyakuGroupName) {
		this.kokyakuGroupName = kokyakuGroupName;
	}

}
