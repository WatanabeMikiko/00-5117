/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 用途別顧客情報表示項目(個人）DTO
 * @author Administrator
 *
 */
@Bean(table="dis_kojin_kokyaku_item")
public class DisKojinKokyakuItemDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = 1809282109477400256L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 用途区分
	 */
	public String dkoYoutoKbn;

	/**
	 * 顧客グループ表示
	 */
	public boolean dkoKokyakuGrp;

	/**
	 * 登録日付表示
	 */
	public boolean dkoRegDate;

	/**
	 * 担当表示
	 */
	public boolean dkoTantou;

	/**
	 * 氏名表示
	 */
	public boolean dkoName;

	/**
	 * フリガナ表示
	 */
	public boolean dkoFurigana;

	/**
	 * 敬称表示
	 */
	public boolean dkoKeisyo;

	/**
	 * 続柄表示
	 */
	public boolean dkoZokug;

	/**
	 * 性別表示
	 */
	public boolean dkoSex;

	/**
	 * 血液型表示
	 */
	public boolean dkoBType;

	/**
	 * 郵便番号表示
	 */
	public boolean dkoPostNo;

	/**
	 * 都道府県表示
	 */
	public boolean dkoAdd;

	/**
	 * 住所表示
	 */
	public boolean dkoAddress;

	/**
	 * 誕生日表示
	 */
	public boolean dkoBirthday;

	/**
	 * 電話番号表示
	 */
	public boolean dkoTel;

	/**
	 * 携帯電話番号表示
	 */
	public boolean dkoMTel;

	/**
	 * FAX番号表示
	 */
	public boolean dkoFax;

	/**
	 * ホームページURL表示
	 */
	public boolean dkoHpUrl;

	/**
	 * メールアドレス表示
	 */
	public boolean dkoMailAddress;

	/**
	 * 会員番号表示
	 */
	public boolean dkoKaiinNo;

	/**
	 * 職業表示
	 */
	public boolean dkoSyokugyo;

	/**
	 * 勤務先名表示
	 */
	public boolean dkoKinmuSakiMei;

	/**
	 * 部署表示
	 */
	public boolean dkoBusyo;

	/**
	 * 役職表示
	 */
	public boolean dkoYakus;

	/**
	 * 勤務先住所表示
	 */
	public boolean dkoKinmuSakiAdd;

	/**
	 * 勤務先電話番号表示
	 */
	public boolean dkoKinmuSakiTel;

	/**
	 * 備考表示
	 */
	public boolean dkoBikou;

	/**
	 * 登録ユーザ
	 */
	public String regUser;

	/**
	 * 登録日付
	 */
	public Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	public String updUser;

	/**
	 * 更新日付
	 */
	public Timestamp timestamp;

	/**
	 * 来店周期
	 */
	public boolean dkoRaitenCycle;

	/**
	 * 支払額合計
	 */
	public boolean dkoSalesTotal;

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
	 * @return dkoAdd
	 */
	@Column("dko_add")
	public boolean isDkoAdd() {
		return dkoAdd;
	}

	/**
	 * @param dkoAdd 設定する dkoAdd
	 */
	public void setDkoAdd(boolean dkoAdd) {
		this.dkoAdd = dkoAdd;
	}

	/**
	 * @return dkoAddress
	 */
	@Column("dko_address")
	public boolean isDkoAddress() {
		return dkoAddress;
	}

	/**
	 * @param dkoAddress 設定する dkoAddress
	 */
	public void setDkoAddress(boolean dkoAddress) {
		this.dkoAddress = dkoAddress;
	}

	/**
	 * @return dkoBikou
	 */
	@Column("dko_bikou")
	public boolean isDkoBikou() {
		return dkoBikou;
	}

	/**
	 * @param dkoBikou 設定する dkoBikou
	 */
	public void setDkoBikou(boolean dkoBikou) {
		this.dkoBikou = dkoBikou;
	}

	/**
	 * @return dkoBirthday
	 */
	@Column("dko_birthday")
	public boolean isDkoBirthday() {
		return dkoBirthday;
	}

	/**
	 * @param dkoBirthday 設定する dkoBirthday
	 */
	public void setDkoBirthday(boolean dkoBirthday) {
		this.dkoBirthday = dkoBirthday;
	}

	/**
	 * @return dkoBType
	 */
	@Column("dko_b_type")
	public boolean isDkoBType() {
		return dkoBType;
	}

	/**
	 * @param dkoBType 設定する dkoBType
	 */
	public void setDkoBType(boolean dkoBType) {
		this.dkoBType = dkoBType;
	}

	/**
	 * @return dkoBusyo
	 */
	@Column("dko_busyo")
	public boolean isDkoBusyo() {
		return dkoBusyo;
	}

	/**
	 * @param dkoBusyo 設定する dkoBusyo
	 */
	public void setDkoBusyo(boolean dkoBusyo) {
		this.dkoBusyo = dkoBusyo;
	}

	/**
	 * @return dkoFax
	 */
	@Column("dko_fax")
	public boolean isDkoFax() {
		return dkoFax;
	}

	/**
	 * @param dkoFax 設定する dkoFax
	 */
	public void setDkoFax(boolean dkoFax) {
		this.dkoFax = dkoFax;
	}

	/**
	 * @return dkoFurigana
	 */
	@Column("dko_furigana")
	public boolean isDkoFurigana() {
		return dkoFurigana;
	}

	/**
	 * @param dkoFurigana 設定する dkoFurigana
	 */
	public void setDkoFurigana(boolean dkoFurigana) {
		this.dkoFurigana = dkoFurigana;
	}

	/**
	 * @return dkoHpUrl
	 */
	@Column("dko_hp_url")
	public boolean isDkoHpUrl() {
		return dkoHpUrl;
	}

	/**
	 * @param dkoHpUrl 設定する dkoHpUrl
	 */
	public void setDkoHpUrl(boolean dkoHpUrl) {
		this.dkoHpUrl = dkoHpUrl;
	}

	/**
	 * @return dkoKaiinNo
	 */
	@Column("dko_kaiin_no")
	public boolean isDkoKaiinNo() {
		return dkoKaiinNo;
	}

	/**
	 * @param dkoKaiinNo 設定する dkoKaiinNo
	 */
	public void setDkoKaiinNo(boolean dkoKaiinNo) {
		this.dkoKaiinNo = dkoKaiinNo;
	}

	/**
	 * @return dkoKeisyo
	 */
	@Column("dko_keisyo")
	public boolean isDkoKeisyo() {
		return dkoKeisyo;
	}

	/**
	 * @param dkoKeisyo 設定する dkoKeisyo
	 */
	public void setDkoKeisyo(boolean dkoKeisyo) {
		this.dkoKeisyo = dkoKeisyo;
	}

	/**
	 * @return dkoKinmuSakiAdd
	 */
	@Column("dko_kinmu_saki_add")
	public boolean isDkoKinmuSakiAdd() {
		return dkoKinmuSakiAdd;
	}

	/**
	 * @param dkoKinmuSakiAdd 設定する dkoKinmuSakiAdd
	 */
	public void setDkoKinmuSakiAdd(boolean dkoKinmuSakiAdd) {
		this.dkoKinmuSakiAdd = dkoKinmuSakiAdd;
	}

	/**
	 * @return dkoKinmuSakiMei
	 */
	@Column("dko_kinmu_saki_mei")
	public boolean isDkoKinmuSakiMei() {
		return dkoKinmuSakiMei;
	}

	/**
	 * @param dkoKinmuSakiMei 設定する dkoKinmuSakiMei
	 */
	public void setDkoKinmuSakiMei(boolean dkoKinmuSakiMei) {
		this.dkoKinmuSakiMei = dkoKinmuSakiMei;
	}

	/**
	 * @return dkoKinmuSakiTel
	 */
	@Column("dko_kinmu_saki_tel")
	public boolean isDkoKinmuSakiTel() {
		return dkoKinmuSakiTel;
	}

	/**
	 * @param dkoKinmuSakiTel 設定する dkoKinmuSakiTel
	 */
	public void setDkoKinmuSakiTel(boolean dkoKinmuSakiTel) {
		this.dkoKinmuSakiTel = dkoKinmuSakiTel;
	}

	/**
	 * @return dkoKokyakuGrp
	 */
	@Column("dko_kokyaku_grp")
	public boolean isDkoKokyakuGrp() {
		return dkoKokyakuGrp;
	}

	/**
	 * @param dkoKokyakuGrp 設定する dkoKokyakuGrp
	 */
	public void setDkoKokyakuGrp(boolean dkoKokyakuGrp) {
		this.dkoKokyakuGrp = dkoKokyakuGrp;
	}

	/**
	 * @return dkoMailAddress
	 */
	@Column("dko_mail_address")
	public boolean isDkoMailAddress() {
		return dkoMailAddress;
	}

	/**
	 * @param dkoMailAddress 設定する dkoMailAddress
	 */
	public void setDkoMailAddress(boolean dkoMailAddress) {
		this.dkoMailAddress = dkoMailAddress;
	}

	/**
	 * @return dkoMTel
	 */
	@Column("dko_m_tel")
	public boolean isDkoMTel() {
		return dkoMTel;
	}

	/**
	 * @param dkoMTel 設定する dkoMTel
	 */
	public void setDkoMTel(boolean dkoMTel) {
		this.dkoMTel = dkoMTel;
	}

	/**
	 * @return dkoName
	 */
	@Column("dko_name")
	public boolean isDkoName() {
		return dkoName;
	}

	/**
	 * @param dkoName 設定する dkoName
	 */
	public void setDkoName(boolean dkoName) {
		this.dkoName = dkoName;
	}

	/**
	 * @return dkoPostNo
	 */
	@Column("dko_post_no")
	public boolean isDkoPostNo() {
		return dkoPostNo;
	}

	/**
	 * @param dkoPostNo 設定する dkoPostNo
	 */
	public void setDkoPostNo(boolean dkoPostNo) {
		this.dkoPostNo = dkoPostNo;
	}

	/**
	 * @return dkoRegDate
	 */
	@Column("dko_reg_date")
	public boolean isDkoRegDate() {
		return dkoRegDate;
	}

	/**
	 * @param dkoRegDate 設定する dkoRegDate
	 */
	public void setDkoRegDate(boolean dkoRegDate) {
		this.dkoRegDate = dkoRegDate;
	}

	/**
	 * @return dkoSex
	 */
	@Column("dko_sex")
	public boolean isDkoSex() {
		return dkoSex;
	}

	/**
	 * @param dkoSex 設定する dkoSex
	 */
	public void setDkoSex(boolean dkoSex) {
		this.dkoSex = dkoSex;
	}

	/**
	 * @return dkoSyokugyo
	 */
	@Column("dko_syokugyo")
	public boolean isDkoSyokugyo() {
		return dkoSyokugyo;
	}

	/**
	 * @param dkoSyokugyo 設定する dkoSyokugyo
	 */
	public void setDkoSyokugyo(boolean dkoSyokugyo) {
		this.dkoSyokugyo = dkoSyokugyo;
	}

	/**
	 * @return dkoTantou
	 */
	@Column("dko_tantou")
	public boolean isDkoTantou() {
		return dkoTantou;
	}

	/**
	 * @param dkoTantou 設定する dkoTantou
	 */
	public void setDkoTantou(boolean dkoTantou) {
		this.dkoTantou = dkoTantou;
	}

	/**
	 * @return dkoTel
	 */
	@Column("dko_tel")
	public boolean isDkoTel() {
		return dkoTel;
	}

	/**
	 * @param dkoTel 設定する dkoTel
	 */
	public void setDkoTel(boolean dkoTel) {
		this.dkoTel = dkoTel;
	}

	/**
	 * @return dkoYakus
	 */
	@Column("dko_yakus")
	public boolean isDkoYakus() {
		return dkoYakus;
	}

	/**
	 * @param dkoYakus 設定する dkoYakus
	 */
	public void setDkoYakus(boolean dkoYakus) {
		this.dkoYakus = dkoYakus;
	}

	/**
	 * @return dkoYoutoKbn
	 */
	@Column("dko_youto_kbn")
	public String getDkoYoutoKbn() {
		return dkoYoutoKbn;
	}

	/**
	 * @param dkoYoutoKbn 設定する dkoYoutoKbn
	 */
	public void setDkoYoutoKbn(String dkoYoutoKbn) {
		this.dkoYoutoKbn = dkoYoutoKbn;
	}

	/**
	 * @return dkoZokug
	 */
	@Column("dko_zokug")
	public boolean isDkoZokug() {
		return dkoZokug;
	}

	/**
	 * @param dkoZokug 設定する dkoZokug
	 */
	public void setDkoZokug(boolean dkoZokug) {
		this.dkoZokug = dkoZokug;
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
	 * @return dkoRaitenCycle
	 */
	public boolean isDkoRaitenCycle() {
		return dkoRaitenCycle;
	}

	/**
	 * @param dkoRaitenCycle セットする dkoRaitenCycle
	 */
	public void setDkoRaitenCycle(boolean dkoRaitenCycle) {
		this.dkoRaitenCycle = dkoRaitenCycle;
	}

	/**
	 * @return dkoSalesTotal
	 */
	public boolean isDkoSalesTotal() {
		return dkoSalesTotal;
	}

	/**
	 * @param dkoSalesTotal セットする dkoSalesTotal
	 */
	public void setDkoSalesTotal(boolean dkoSalesTotal) {
		this.dkoSalesTotal = dkoSalesTotal;
	}

}
