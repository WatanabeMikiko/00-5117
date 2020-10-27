/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 用途別顧客情報表示項目(企業）DTO
 * @author Administrator
 */
@Bean(table="dis_kigyo_kokyaku_item")
public class DisKigyoKokyakuItemDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1968744097232916289L;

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
	public String dkiYoutoKbn;

	/**
	 * 顧客グループ
	 */
	public boolean dkiKokyakuGrp;

	/**
	 * 登録日付表示
	 */
	public boolean dkiRegDate;

	/**
	 * 担当表示
	 */
	public boolean dkiTantou;

	/**
	 * 企業名表示
	 */
	public boolean dkiName;

	/**
	 * 敬称表示
	 */
	public boolean dkiKeisyo;

	/**
	 * フリガナ表示
	 */
	public boolean dkiFurigana;

	/**
	 * 郵便番号表示
	 */
	public boolean dkiPostNo;

	/**
	 * 都道府県表示
	 */
	public boolean dkiAdd;

	/**
	 * 住所表示
	 */
	public boolean dkiAddress;

	/**
	 * 電話番号表示
	 */
	public boolean dkiTel;

	/**
	 * FAX番号表示
	 */
	public boolean dkiFax;

	/**
	 * ホームページURL表示
	 */
	public boolean dkiHpUrl;

	/**
	 * メールアドレス表示
	 */
	public boolean dkiMailAddress;

	/**
	 * 会員番号表示
	 */
	public boolean dkiKaiinNo;

	/**
	 * 設立年月日表示
	 */
	public boolean dkiEstDate;

	/**
	 * 業種表示
	 */
	public boolean dkiGyousyu;

	/**
	 * グループ企業表示
	 */
	public boolean dkiGrpKgyo;

	/**
	 *  担当者表示
	 */
	public boolean dkiTan;

	/**
	 * 決裁者表示
	 */
	public boolean dkiKet;

	/**
	 * 代表者表示
	 */
	public boolean dkiDaih;

	/**
	 * 資本金表示
	 */
	public boolean dkiShihon;

	/**
	 * 従業員数表示
	 */
	public boolean dkiEmp;

	/**
	 * 年商表示
	 */
	public boolean dkiNensyo;

	/**
	 * 備考表示
	 */
	public boolean dkiBikou;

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
	public boolean dkiRaitenCycle;

	/**
	 * 支払額合計
	 */
	public boolean dkiSalesTotal;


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
	 * @return dkiAdd
	 */
	@Column("dki_add")
	public boolean isDkiAdd() {
		return dkiAdd;
	}

	/**
	 * @param dkiAdd 設定する dkiAdd
	 */
	public void setDkiAdd(boolean dkiAdd) {
		this.dkiAdd = dkiAdd;
	}

	/**
	 * @return dkiAddress
	 */
	@Column("dki_address")
	public boolean isDkiAddress() {
		return dkiAddress;
	}

	/**
	 * @param dkiAddress 設定する dkiAddress
	 */
	public void setDkiAddress(boolean dkiAddress) {
		this.dkiAddress = dkiAddress;
	}

	/**
	 * @return dkiBikou
	 */
	@Column("dki_bikou")
	public boolean isDkiBikou() {
		return dkiBikou;
	}

	/**
	 * @param dkiBikou 設定する dkiBikou
	 */
	public void setDkiBikou(boolean dkiBikou) {
		this.dkiBikou = dkiBikou;
	}

	/**
	 * @return dkiDaih
	 */
	@Column("dki_daih")
	public boolean isDkiDaih() {
		return dkiDaih;
	}

	/**
	 * @param dkiDaih 設定する dkiDaih
	 */
	public void setDkiDaih(boolean dkiDaih) {
		this.dkiDaih = dkiDaih;
	}

	/**
	 * @return dkiEmp
	 */
	@Column("dki_emp")
	public boolean isDkiEmp() {
		return dkiEmp;
	}

	/**
	 * @param dkiEmp 設定する dkiEmp
	 */
	public void setDkiEmp(boolean dkiEmp) {
		this.dkiEmp = dkiEmp;
	}

	/**
	 * @return dkiEstDate
	 */
	@Column("dki_est_date")
	public boolean isDkiEstDate() {
		return dkiEstDate;
	}

	/**
	 * @param dkiEstDate 設定する dkiEstDate
	 */
	public void setDkiEstDate(boolean dkiEstDate) {
		this.dkiEstDate = dkiEstDate;
	}

	/**
	 * @return dkiFax
	 */
	@Column("dki_fax")
	public boolean isDkiFax() {
		return dkiFax;
	}

	/**
	 * @param dkiFax 設定する dkiFax
	 */
	public void setDkiFax(boolean dkiFax) {
		this.dkiFax = dkiFax;
	}

	/**
	 * @return dkiFurigana
	 */
	@Column("dki_furigana")
	public boolean isDkiFurigana() {
		return dkiFurigana;
	}

	/**
	 * @param dkiFurigana 設定する dkiFurigana
	 */
	public void setDkiFurigana(boolean dkiFurigana) {
		this.dkiFurigana = dkiFurigana;
	}

	/**
	 * @return dkiGrpKgyo
	 */
	@Column("dki_grp_kgyo")
	public boolean isDkiGrpKgyo() {
		return dkiGrpKgyo;
	}

	/**
	 * @param dkiGrpKgyo 設定する dkiGrpKgyo
	 */
	public void setDkiGrpKgyo(boolean dkiGrpKgyo) {
		this.dkiGrpKgyo = dkiGrpKgyo;
	}

	/**
	 * @return dkiGyousyu
	 */
	@Column("dki_gyousyu")
	public boolean isDkiGyousyu() {
		return dkiGyousyu;
	}

	/**
	 * @param dkiGyousyu 設定する dkiGyousyu
	 */
	public void setDkiGyousyu(boolean dkiGyousyu) {
		this.dkiGyousyu = dkiGyousyu;
	}

	/**
	 * @return dkiHpUrl
	 */
	@Column("dki_hp_url")
	public boolean isDkiHpUrl() {
		return dkiHpUrl;
	}

	/**
	 * @param dkiHpUrl 設定する dkiHpUrl
	 */
	public void setDkiHpUrl(boolean dkiHpUrl) {
		this.dkiHpUrl = dkiHpUrl;
	}

	/**
	 * @return dkiKet
	 */
	@Column("dki_ket")
	public boolean isDkiKet() {
		return dkiKet;
	}

	/**
	 * @param dkiKet 設定する dkiKet
	 */
	public void setDkiKet(boolean dkiKet) {
		this.dkiKet = dkiKet;
	}

	/**
	 * @return dkiKokyakuGrp
	 */
	@Column("dki_kokyaku_grp")
	public boolean isDkiKokyakuGrp() {
		return dkiKokyakuGrp;
	}

	/**
	 * @param dkiKokyakuGrp 設定する dkiKokyakuGrp
	 */
	public void setDkiKokyakuGrp(boolean dkiKokyakuGrp) {
		this.dkiKokyakuGrp = dkiKokyakuGrp;
	}

	/**
	 * @return dkiMailAddress
	 */
	@Column("dki_mail_address")
	public boolean isDkiMailAddress() {
		return dkiMailAddress;
	}

	/**
	 * @param dkiMailAddress 設定する dkiMailAddress
	 */
	public void setDkiMailAddress(boolean dkiMailAddress) {
		this.dkiMailAddress = dkiMailAddress;
	}

	/**
	 * @return dkiName
	 */
	@Column("dki_name")
	public boolean isDkiName() {
		return dkiName;
	}

	/**
	 * @param dkiName 設定する dkiName
	 */
	public void setDkiName(boolean dkiName) {
		this.dkiName = dkiName;
	}

	/**
	 * @return dkiNensyo
	 */
	@Column("dki_nensyo")
	public boolean isDkiNensyo() {
		return dkiNensyo;
	}

	/**
	 * @param dkiNensyo 設定する dkiNensyo
	 */
	public void setDkiNensyo(boolean dkiNensyo) {
		this.dkiNensyo = dkiNensyo;
	}

	/**
	 * @return dkiPostNo
	 */
	@Column("dki_post_no")
	public boolean isDkiPostNo() {
		return dkiPostNo;
	}

	/**
	 * @param dkiPostNo 設定する dkiPostNo
	 */
	public void setDkiPostNo(boolean dkiPostNo) {
		this.dkiPostNo = dkiPostNo;
	}

	/**
	 * @return dkiRegDate
	 */
	@Column("dki_reg_date")
	public boolean isDkiRegDate() {
		return dkiRegDate;
	}

	/**
	 * @param dkiRegDate 設定する dkiRegDate
	 */
	public void setDkiRegDate(boolean dkiRegDate) {
		this.dkiRegDate = dkiRegDate;
	}

	/**
	 * @return dkiTan
	 */
	@Column("dki_tan")
	public boolean isDkiTan() {
		return dkiTan;
	}

	/**
	 * @param dkiTan 設定する dkiTan
	 */
	public void setDkiTan(boolean dkiTan) {
		this.dkiTan = dkiTan;
	}

	/**
	 * @return dkiTantou
	 */
	@Column("dki_tantou")
	public boolean isDkiTantou() {
		return dkiTantou;
	}

	/**
	 * @param dkiTantou 設定する dkiTantou
	 */
	public void setDkiTantou(boolean dkiTantou) {
		this.dkiTantou = dkiTantou;
	}

	/**
	 * @return dkiTel
	 */
	@Column("dki_tel")
	public boolean isDkiTel() {
		return dkiTel;
	}

	/**
	 * @param dkiTel 設定する dkiTel
	 */
	public void setDkiTel(boolean dkiTel) {
		this.dkiTel = dkiTel;
	}

	/**
	 * @return dkiYoutoKbn
	 */
	@Column("dki_youto_kbn")
	public String getDkiYoutoKbn() {
		return dkiYoutoKbn;
	}

	/**
	 * @param dkiYoutoKbn 設定する dkiYoutoKbn
	 */
	public void setDkiYoutoKbn(String dkiYoutoKbn) {
		this.dkiYoutoKbn = dkiYoutoKbn;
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
	 * @return dkiShihon
	 */
	@Column("dki_shihon")
	public boolean isDkiShihon() {
		return dkiShihon;
	}


	/**
	 * @param dkiShihon 設定する dkiShihon
	 */
	public void setDkiShihon(boolean dkiShihon) {
		this.dkiShihon = dkiShihon;
	}

	@Column("dki_kaiin_no")
	public boolean isDkiKaiinNo() {
		return dkiKaiinNo;
	}


	public void setDkiKaiinNo(boolean dkiKaiinNo) {
		this.dkiKaiinNo = dkiKaiinNo;
	}

	@Column("dki_keisyo")
	public boolean isDkiKeisyo() {
		return dkiKeisyo;
	}


	public void setDkiKeisyo(boolean dkiKeisyo) {
		this.dkiKeisyo = dkiKeisyo;
	}

	/**
	 * @return dkiRaitenCycle
	 */
	public boolean isDkiRaitenCycle() {
		return dkiRaitenCycle;
	}

	/**
	 * @param dkiRaitenCycle セットする dkiRaitenCycle
	 */
	public void setDkiRaitenCycle(boolean dkiRaitenCycle) {
		this.dkiRaitenCycle = dkiRaitenCycle;
	}

	/**
	 * @return dkiSalesTotal
	 */
	public boolean isDkiSalesTotal() {
		return dkiSalesTotal;
	}

	/**
	 * @param dkiSalesTotal セットする dkiSalesTotal
	 */
	public void setDkiSalesTotal(boolean dkiSalesTotal) {
		this.dkiSalesTotal = dkiSalesTotal;
	}

}
