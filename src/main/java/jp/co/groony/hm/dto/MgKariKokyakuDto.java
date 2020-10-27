/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="mg_kari_kokyaku")
public class MgKariKokyakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6394737139969773744L;

	/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer mgNo;

	/**
	 * 
	 */
	private String mkkMailAddress;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String mkkRandomKey;

	/**
	 * 
	 */
	private String mkkMakKbn;
	
	/**
	 * 
	 */
	private String mkkName;

	/**
	 * 
	 */
	private String mkkNameSei;

	/**
	 * 
	 */
	private String mkkNameMei;
	
	/**
	 * 
	 */
	private String mkkTel1;

	/**
	 * 
	 */
	private String mkkTel2;

	/**
	 * 
	 */
	private String mkkTel3;

	/**
	 * 
	 */
	private String mkkMTel1;

	/**
	 * 
	 */
	private String mkkMTel2;

	/**
	 * 
	 */
	private String mkkMTel3;

	/**
	 * 
	 */
	private Date mkkBirthday;

	/**
	 * 
	 */
	private String mkkSex;

	/**
	 * 
	 */
	private String mkkPostNo1;

	/**
	 * 
	 */
	private String mkkPostNo2;
	
	/**
	 * 
	 */
	private String mkkAddCd;

	/**
	 * 
	 */
	private String mkkAddress1;

	/**
	 * 
	 */
	private String mkkAddress2;

	/**
	 * 
	 */
	private String mkkAddress3;

	/**
	 * 
	 */
	private String mkkSyokugyoCd;

	/**
	 * 
	 */
	private String mkkBikou;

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

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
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
	 * @return mgNo
	 */
	@Column("mg_no")
	public Integer getMgNo() {
		return mgNo;
	}

	/**
	 * @param mgNo 設定する mgNo
	 */
	public void setMgNo(Integer mgNo) {
		this.mgNo = mgNo;
	}

	/**
	 * @return mkkMailAddress
	 */
	@Column("mkk_mail_address")
	public String getMkkMailAddress() {
		return mkkMailAddress;
	}

	/**
	 * @param mkkMailAddress 設定する mkkMailAddress
	 */
	public void setMkkMailAddress(String mkkMailAddress) {
		this.mkkMailAddress = mkkMailAddress;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return mkkRandomKey
	 */
	@Column("mkk_random_key")
	public String getMkkRandomKey() {
		return mkkRandomKey;
	}

	/**
	 * @param mkkRandomKey 設定する mkkRandomKey
	 */
	public void setMkkRandomKey(String mkkRandomKey) {
		this.mkkRandomKey = mkkRandomKey;
	}

	/**
	 * @return mkkMakKbn
	 */
	@Column("mkk_mak_kbn")
	public String getMkkMakKbn() {
		return mkkMakKbn;
	}

	/**
	 * @param mkkMakKbn 設定する mkkMakKbn
	 */
	public void setMkkMakKbn(String mkkMakKbn) {
		this.mkkMakKbn = mkkMakKbn;
	}
	
	/**
	 * @return mkkName
	 */
	@Column("mkk_name")
	public String getMkkName() {
		return mkkName;
	}

	/**
	 * @param mkkName 設定する mkkName
	 */
	public void setMkkName(String mkkName) {
		this.mkkName = mkkName;
	}

	/**
	 * @return mkkNameMei
	 */
	@Column("mkk_name_mei")
	public String getMkkNameMei() {
		return mkkNameMei;
	}

	public void setMkkNameMei(String mkkNameMei) {
		this.mkkNameMei = mkkNameMei;
	}

	/**
	 * @return mkkNameSei
	 */
	@Column("mkk_name_sei")
	public String getMkkNameSei() {
		return mkkNameSei;
	}

	public void setMkkNameSei(String mkkNameSei) {
		this.mkkNameSei = mkkNameSei;
	}

	/**
	 * @return mkkTel1
	 */
	@Column("mkk_tel1")
	public String getMkkTel1() {
		return mkkTel1;
	}

	/**
	 * @param mkkTel1 設定する mkkTel1
	 */
	public void setMkkTel1(String mkkTel1) {
		this.mkkTel1 = mkkTel1;
	}

	/**
	 * @return mkkTel2
	 */
	@Column("mkk_tel2")
	public String getMkkTel2() {
		return mkkTel2;
	}

	/**
	 * @param mkkTel2 設定する mkkTel2
	 */
	public void setMkkTel2(String mkkTel2) {
		this.mkkTel2 = mkkTel2;
	}

	/**
	 * @return mkkTel3
	 */
	@Column("mkk_tel3")
	public String getMkkTel3() {
		return mkkTel3;
	}

	/**
	 * @param mkkTel3 設定する mkkTel3
	 */
	public void setMkkTel3(String mkkTel3) {
		this.mkkTel3 = mkkTel3;
	}

	/**
	 * @return mkkMTel1
	 */
	@Column("mkk_m_tel1")
	public String getMkkMTel1() {
		return mkkMTel1;
	}

	/**
	 * @param mkkMTel1 設定する mkkMTel1
	 */
	public void setMkkMTel1(String mkkMTel1) {
		this.mkkMTel1 = mkkMTel1;
	}

	/**
	 * @return mkkMTel2
	 */
	@Column("mkk_m_tel2")
	public String getMkkMTel2() {
		return mkkMTel2;
	}

	/**
	 * @param mkkMTel2 設定する mkkMTel2
	 */
	public void setMkkMTel2(String mkkMTel2) {
		this.mkkMTel2 = mkkMTel2;
	}

	/**
	 * @return mkkMTel3
	 */
	@Column("mkk_m_tel3")
	public String getMkkMTel3() {
		return mkkMTel3;
	}

	/**
	 * @param mkkMTel3 設定する mkkMTel3
	 */
	public void setMkkMTel3(String mkkMTel3) {
		this.mkkMTel3 = mkkMTel3;
	}

	/**
	 * @return mkkBirthday
	 */
	@Column("mkk_birthday")
	public Date getMkkBirthday() {
		return mkkBirthday;
	}

	/**
	 * @param mkkBirthday 設定する mkkBirthday
	 */
	public void setMkkBirthday(Date mkkBirthday) {
		this.mkkBirthday = mkkBirthday;
	}

	/**
	 * @return mkkSex
	 */
	@Column("mkk_sex")
	public String getMkkSex() {
		return mkkSex;
	}

	/**
	 * @param mkkSex 設定する mkkSex
	 */
	public void setMkkSex(String mkkSex) {
		this.mkkSex = mkkSex;
	}

	@Column("mkk_post_no1")
	public String getMkkPostNo1() {
		return mkkPostNo1;
	}

	public void setMkkPostNo1(String mkkPostNo1) {
		this.mkkPostNo1 = mkkPostNo1;
	}

	@Column("mkk_post_no2")
	public String getMkkPostNo2() {
		return mkkPostNo2;
	}

	public void setMkkPostNo2(String mkkPostNo2) {
		this.mkkPostNo2 = mkkPostNo2;
	}

	/**
	 * @return mkkAddCd
	 */
	@Column("mkk_add_cd")
	public String getMkkAddCd() {
		return mkkAddCd;
	}

	/**
	 * @param mkkAddCd 設定する mkkAddCd
	 */
	public void setMkkAddCd(String mkkAddCd) {
		this.mkkAddCd = mkkAddCd;
	}

	/**
	 * @return mkkAddress1
	 */
	@Column("mkk_address1")
	public String getMkkAddress1() {
		return mkkAddress1;
	}

	/**
	 * @param mkkAddress1 設定する mkkAddress1
	 */
	public void setMkkAddress1(String mkkAddress1) {
		this.mkkAddress1 = mkkAddress1;
	}

	/**
	 * @return mkkAddress2
	 */
	@Column("mkk_address2")
	public String getMkkAddress2() {
		return mkkAddress2;
	}

	/**
	 * @param mkkAddress2 設定する mkkAddress2
	 */
	public void setMkkAddress2(String mkkAddress2) {
		this.mkkAddress2 = mkkAddress2;
	}

	/**
	 * @return mkkAddress3
	 */
	@Column("mkk_address3")
	public String getMkkAddress3() {
		return mkkAddress3;
	}

	/**
	 * @param mkkAddress3 設定する mkkAddress3
	 */
	public void setMkkAddress3(String mkkAddress3) {
		this.mkkAddress3 = mkkAddress3;
	}

	/**
	 * @return mkkSyokugyoCd
	 */
	@Column("mkk_syokugyo_cd")
	public String getMkkSyokugyoCd() {
		return mkkSyokugyoCd;
	}

	/**
	 * @param mkkSyokugyoCd 設定する mkkSyokugyoCd
	 */
	public void setMkkSyokugyoCd(String mkkSyokugyoCd) {
		this.mkkSyokugyoCd = mkkSyokugyoCd;
	}

	/**
	 * @return mkkBikou
	 */
	@Column("mkk_bikou")
	public String getMkkBikou() {
		return mkkBikou;
	}

	/**
	 * @param mkkBikou 設定する mkkBikou
	 */
	public void setMkkBikou(String mkkBikou) {
		this.mkkBikou = mkkBikou;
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


}
