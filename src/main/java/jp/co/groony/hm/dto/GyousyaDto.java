/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="gyousya")
public class GyousyaDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -1050131829077380720L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 業者コード
	 */
	public String gyousyaCd;

	/**
	 * 業種コード
	 */
	public String gyGyousyuCd;

	/**
	 * 業者名
	 */
	public String gySyaMei;

	/**
	 * フリガナ
	 */
	public String gyFurigana;

	/**
	 * 頭文字
	 */
	public String gyKashira;

	/**
	 * 都道府県コード
	 */
	public String gyAddCd;

	/**
	 * 住所1
	 */
	public String gyAddress1;

	/**
	 * 住所2
	 */
	public String gyAddress2;

	/**
	 * 住所3
	 */
	public String gyAddress3;

	/**
	 * メールアドレス
	 */
	public String gyMailAddress;

	/**
	 * ＨＰアドレス
	 */
	public String gyHpUrl;

	/**
	 *
	 */
	public String regUser;

	/**
	 *
	 */
	public Timestamp regDate;

	/**
	 *
	 */
	public String updUser;

	/**
	 *
	 */
	public Timestamp timestamp;

	/**
	 * 電話番号1(市外局番)
	 */
	public String gyTel1;

	/**
	 * 電話番号2(市内局番)
	 */
	public String gyTel2;

	/**
	 * 電話番号3(加入者番号)
	 */
	public String gyTel3;

	/**
	 * 郵便番号1
	 */
	public String gyPostNo1;

	/**
	 * 郵便番号2
	 */
	public String gyPostNo2;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/

	/**
	 * 削除フラグ
	 */
	private boolean delflg;
	/**
	 * 表示電話番号
	 */
	public String gyTel;
	/**
	 * 表示郵便番号
	 */
	public String gyPostNo;
	/**
	 * 表示住所
	 */
	public String gyAddress;

	/**
	 * 業種コード
	 */
	public String gyGyousyuName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * キー情報設定
	 */
	public void setPkey(String gyousyaCd){

		this.gyousyaCd = gyousyaCd;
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

	@Column("gy_add_cd")
	public String getGyAddCd() {
		return gyAddCd;
	}

	public void setGyAddCd(String gyAddCd) {
		this.gyAddCd = gyAddCd;
	}

	@Column("gy_address1")
	public String getGyAddress1() {
		return gyAddress1;
	}

	public void setGyAddress1(String gyAddress1) {
		this.gyAddress1 = gyAddress1;
	}
	@Column("gy_address2")
	public String getGyAddress2() {
		return gyAddress2;
	}

	public void setGyAddress2(String gyAddress2) {
		this.gyAddress2 = gyAddress2;
	}
	@Column("gy_address3")
	public String getGyAddress3() {
		return gyAddress3;
	}

	public void setGyAddress3(String gyAddress3) {
		this.gyAddress3 = gyAddress3;
	}

	@Column("gy_furigana")
	public String getGyFurigana() {
		return gyFurigana;
	}

	public void setGyFurigana(String gyFurigana) {
		this.gyFurigana = gyFurigana;
	}
	@Column("gy_gyousyu_cd")
	public String getGyGyousyuCd() {
		return gyGyousyuCd;
	}

	public void setGyGyousyuCd(String gyGyousyuCd) {
		this.gyGyousyuCd = gyGyousyuCd;
	}
	@Column("gy_hp_url")
	public String getGyHpUrl() {
		return gyHpUrl;
	}

	public void setGyHpUrl(String gyHpUrl) {
		this.gyHpUrl = gyHpUrl;
	}
	@Column("gy_mail_address")
	public String getGyMailAddress() {
		return gyMailAddress;
	}

	public void setGyMailAddress(String gyMailAddress) {
		this.gyMailAddress = gyMailAddress;
	}
	@Column("gyousya_cd")
	public String getGyousyaCd() {
		return gyousyaCd;
	}

	public void setGyousyaCd(String gyousyaCd) {
		this.gyousyaCd = gyousyaCd;
	}
	@Column("gy_post_no1")
	public String getGyPostNo1() {
		return gyPostNo1;
	}

	public void setGyPostNo1(String gyPostNo1) {
		this.gyPostNo1 = gyPostNo1;
	}
	@Column("gy_post_no2")
	public String getGyPostNo2() {
		return gyPostNo2;
	}

	public void setGyPostNo2(String gyPostNo2) {
		this.gyPostNo2 = gyPostNo2;
	}
	@Column("gy_sya_mei")
	public String getGySyaMei() {
		return gySyaMei;
	}

	public void setGySyaMei(String gySyaMei) {
		this.gySyaMei = gySyaMei;
	}
	@Column("gy_tel1")
	public String getGyTel1() {
		return gyTel1;
	}

	public void setGyTel1(String gyTel1) {
		this.gyTel1 = gyTel1;
	}
	@Column("gy_tel2")
	public String getGyTel2() {
		return gyTel2;
	}

	public void setGyTel2(String gyTel2) {
		this.gyTel2 = gyTel2;
	}
	@Column("gy_tel3")
	public String getGyTel3() {
		return gyTel3;
	}

	public void setGyTel3(String gyTel3) {
		this.gyTel3 = gyTel3;
	}
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public String getGyAddress() {
		return gyAddress;
	}

	public void setGyAddress(String gyAddress) {
		this.gyAddress = gyAddress;
	}

	public String getGyPostNo() {
		return gyPostNo;
	}

	public void setGyPostNo(String gyPostNo) {
		this.gyPostNo = gyPostNo;
	}

	public String getGyTel() {
		return gyTel;
	}

	public void setGyTel(String gyTel) {
		this.gyTel = gyTel;
	}
	@Column("gy_kashira")
	public String getGyKashira() {
		return gyKashira;
	}

	public void setGyKashira(String gyKashira) {
		this.gyKashira = gyKashira;
	}

	public String getGyGyousyuName() {
		return gyGyousyuName;
	}

	public void setGyGyousyuName(String gyGyousyuName) {
		this.gyGyousyuName = gyGyousyuName;
	}
}
