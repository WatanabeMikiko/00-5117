/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * DM差出人テーブルDTO
 * @author Administrator
 *
 */
@Bean(table="dm_sender")
public class DmSenderDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -6823640940146432358L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * 差出人No
	 */
	private Integer dmsNo;

	/**
	 * 部署
	 */
	private String dmsBusyo;

	/**
	 * 部課
	 */
	private String dmsBuka;

	/**
	 * 差出人名
	 */
	private String dmsName;

	/**
	 * 郵便番号１
	 */
	private String dmsPostNo1;

	/**
	 * 郵便番号２
	 */
	private String dmsPostNo2;

	/**
	 * 都道府県コード
	 */
	private String dmsAddCd;

	/**
	 * 住所１
	 */
	private String dmsAddress1;

	/**
	 * 住所２
	 */
	private String dmsAddress2;

	/**
	 * 住所３
	 */
	private String dmsAddress3;

	/**
	 * 電話番号１
	 */
	private String dmsTel1;

	/**
	 * 電話番号２
	 */
	private String dmsTel2;

	/**
	 * 電話番号３
	 */
	private String dmsTel3;

	/**
	 * 会社名
	 */
	private String dmsCoName;

	/**
	 * 会社名表示フラグ
	 */
	private boolean dmsCoNameFlg;

	/**
	 * 部署表示フラグ
	 */
	private boolean dmsBusyoFlg;

	/**
	 * 氏名表示フラグ
	 */
	private boolean dmsNameFlg;

	/**
	 * 住所表示フラグ
	 */
	private boolean dmsAddressFlg;

	/**
	 * 電話番号表示フラグ
	 */
	private boolean dmsTelFlg;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 郵便番号
	 */
	private String dmsPostNo;

	/**
	 * 都道府県名
	 */
	private String dmsAddName;

	/**
	 * 電話番号
	 */
	private String dmsTel;

	/**
	 * キー情報設定
	 */
	public void setPkey(int companyCd, int dmsNo){

		this.companyCd = companyCd;
		this.dmsNo = dmsNo;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg 設定する delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return dmsNo
	 */
	@Column("dms_no")
	public Integer getDmsNo() {
		return dmsNo;
	}

	/**
	 * @param dmsNo 設定する dmsNo
	 */
	public void setDmsNo(Integer dmsNo) {
		this.dmsNo = dmsNo;
	}

	/**
	 * @return dmsBusyo
	 */
	@Column("dms_busyo")
	public String getDmsBusyo() {
		return dmsBusyo;
	}

	/**
	 * @param dmsBusyo 設定する dmsBusyo
	 */
	public void setDmsBusyo(String dmsBusyo) {
		this.dmsBusyo = dmsBusyo;
	}

	/**
	 * @return dmsBuka
	 */
	@Column("dms_buka")
	public String getDmsBuka() {
		return dmsBuka;
	}

	/**
	 * @param dmsBuka 設定する dmsBuka
	 */
	public void setDmsBuka(String dmsBuka) {
		this.dmsBuka = dmsBuka;
	}

	/**
	 * @return dmsName
	 */
	@Column("dms_name")
	public String getDmsName() {
		return dmsName;
	}

	/**
	 * @param dmsName 設定する dmsName
	 */
	public void setDmsName(String dmsName) {
		this.dmsName = dmsName;
	}

	/**
	 * @return dmsAddress1
	 */
	@Column("dms_address1")
	public String getDmsAddress1() {
		return dmsAddress1;
	}

	/**
	 * @param dmsAddress1 設定する dmsAddress1
	 */
	public void setDmsAddress1(String dmsAddress1) {
		this.dmsAddress1 = dmsAddress1;
	}

	/**
	 * @return dmsAddress2
	 */
	@Column("dms_address2")
	public String getDmsAddress2() {
		return dmsAddress2;
	}

	/**
	 * @param dmsAddress2 設定する dmsAddress2
	 */
	public void setDmsAddress2(String dmsAddress2) {
		this.dmsAddress2 = dmsAddress2;
	}

	/**
	 * @return dmsPostNo1
	 */
	public String getDmsPostNo1() {
		return dmsPostNo1;
	}

	/**
	 * @param dmsPostNo1 設定する dmsPostNo1
	 */
	public void setDmsPostNo1(String dmsPostNo1) {
		this.dmsPostNo1 = dmsPostNo1;
	}

	/**
	 * @return dmsPostNo2
	 */
	public String getDmsPostNo2() {
		return dmsPostNo2;
	}

	/**
	 * @param dmsPostNo2 設定する dmsPostNo2
	 */
	public void setDmsPostNo2(String dmsPostNo2) {
		this.dmsPostNo2 = dmsPostNo2;
	}

	/**
	 * @return dmsTel1
	 */
	public String getDmsTel1() {
		return dmsTel1;
	}

	/**
	 * @param dmsTel1 設定する dmsTel1
	 */
	public void setDmsTel1(String dmsTel1) {
		this.dmsTel1 = dmsTel1;
	}

	/**
	 * @return dmsTel2
	 */
	public String getDmsTel2() {
		return dmsTel2;
	}

	/**
	 * @param dmsTel2 設定する dmsTel2
	 */
	public void setDmsTel2(String dmsTel2) {
		this.dmsTel2 = dmsTel2;
	}

	/**
	 * @return dmsTel3
	 */
	public String getDmsTel3() {
		return dmsTel3;
	}

	/**
	 * @param dmsTel3 設定する dmsTel3
	 */
	public void setDmsTel3(String dmsTel3) {
		this.dmsTel3 = dmsTel3;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return dmsAddCd
	 */
	public String getDmsAddCd() {
		return dmsAddCd;
	}

	/**
	 * @param dmsAddCd 設定する dmsAddCd
	 */
	public void setDmsAddCd(String dmsAddCd) {
		this.dmsAddCd = dmsAddCd;
	}

	/**
	 * @return dmsAddress3
	 */
	public String getDmsAddress3() {
		return dmsAddress3;
	}

	/**
	 * @param dmsAddress3 設定する dmsAddress3
	 */
	public void setDmsAddress3(String dmsAddress3) {
		this.dmsAddress3 = dmsAddress3;
	}

	/**
	 * @return dmsAddressFlg
	 */
	public boolean isDmsAddressFlg() {
		return dmsAddressFlg;
	}

	/**
	 * @param dmsAddressFlg 設定する dmsAddressFlg
	 */
	public void setDmsAddressFlg(boolean dmsAddressFlg) {
		this.dmsAddressFlg = dmsAddressFlg;
	}

	/**
	 * @return dmsBusyoFlg
	 */
	public boolean isDmsBusyoFlg() {
		return dmsBusyoFlg;
	}

	/**
	 * @param dmsBusyoFlg 設定する dmsBusyoFlg
	 */
	public void setDmsBusyoFlg(boolean dmsBusyoFlg) {
		this.dmsBusyoFlg = dmsBusyoFlg;
	}

	/**
	 * @return dmsCoName
	 */
	public String getDmsCoName() {
		return dmsCoName;
	}

	/**
	 * @param dmsCoName 設定する dmsCoName
	 */
	public void setDmsCoName(String dmsCoName) {
		this.dmsCoName = dmsCoName;
	}

	/**
	 * @return dmsCoNameFlg
	 */
	public boolean isDmsCoNameFlg() {
		return dmsCoNameFlg;
	}

	/**
	 * @param dmsCoNameFlg 設定する dmsCoNameFlg
	 */
	public void setDmsCoNameFlg(boolean dmsCoNameFlg) {
		this.dmsCoNameFlg = dmsCoNameFlg;
	}

	/**
	 * @return dmsNameFlg
	 */
	public boolean isDmsNameFlg() {
		return dmsNameFlg;
	}

	/**
	 * @param dmsNameFlg 設定する dmsNameFlg
	 */
	public void setDmsNameFlg(boolean dmsNameFlg) {
		this.dmsNameFlg = dmsNameFlg;
	}

	/**
	 * @return dmsTelFlg
	 */
	public boolean isDmsTelFlg() {
		return dmsTelFlg;
	}

	/**
	 * @param dmsTelFlg 設定する dmsTelFlg
	 */
	public void setDmsTelFlg(boolean dmsTelFlg) {
		this.dmsTelFlg = dmsTelFlg;
	}

	/**
	 * @return dmsAddName
	 */
	public String getDmsAddName() {
		return dmsAddName;
	}

	/**
	 * @param dmsAddName 設定する dmsAddName
	 */
	public void setDmsAddName(String dmsAddName) {
		this.dmsAddName = dmsAddName;
	}

	/**
	 * @return dmsPostNo
	 */
	public String getDmsPostNo() {
		return dmsPostNo;
	}

	/**
	 * @param dmsPostNo 設定する dmsPostNo
	 */
	public void setDmsPostNo(String dmsPostNo) {
		this.dmsPostNo = dmsPostNo;
	}

	/**
	 * @return dmsTel
	 */
	public String getDmsTel() {
		return dmsTel;
	}

	/**
	 * @param dmsTel 設定する dmsTel
	 */
	public void setDmsTel(String dmsTel) {
		this.dmsTel = dmsTel;
	}

}
