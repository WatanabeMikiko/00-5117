package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客管理グループテーブルDTO
 * @author kakuta
 *
 */
@Bean(table="kokyaku_kanri_group")
public class KokyakuKanriGroupDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1433723263035689252L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/

	/**
	 * 顧客グループコード
	 */
	public Integer kokyakuGroupCode;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 顧客グループ名
	 */
	public String kokyakuGroupName;

	/**
	 * 表示順序
	 */
	public Integer dspOrder;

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
	 * チェックフラグ
	 */
	public boolean checkFlag;

	/**
	 * チェックボックス用dummyメンバ
	 */
	private int chkDumHide;

	/**
	 * 顧客グループ項目の行数
	 */
	private int itemRowCnt;

	/**
	 * ECサイトから登録された顧客の所属グループ
	 */
	private boolean ecNewKokyakuAttacheFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer kokyakuGroupCode){

		this.kokyakuGroupCode = kokyakuGroupCode;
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
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode 設定する kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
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
	 * @return kokyakuGroupName
	 */
	@Column("kokyaku_group_name")
	public String getKokyakuGroupName() {
		return kokyakuGroupName;
	}

	/**
	 * @param kokyakuGroupName 設定する kokyakuGroupName
	 */
	public void setKokyakuGroupName(String kokyakuGroupName) {
		this.kokyakuGroupName = kokyakuGroupName;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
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
	 * @return chekFlag
	 */
	public boolean isChekFlag() {
		return checkFlag;
	}

	/**
	 * @param checkFlag 設定する checkFlag
	 */
	public void setChekFlag(boolean checkFlag) {
		this.checkFlag = checkFlag;
	}

	/**
	 * @return chkDumHide
	 */
	public int getChkDumHide() {
		return chkDumHide;
	}

	/**
	 * @param chkDumHide 設定する chkDumHide
	 */
	public void setChkDumHide(int chkDumHide) {
		this.chkDumHide = chkDumHide;
	}

	/**
	 * @return itemRowCnt
	 */
	public int getItemRowCnt() {
		return itemRowCnt;
	}

	/**
	 * @param itemRowCnt セットする itemRowCnt
	 */
	public void setItemRowCnt(int itemRowCnt) {
		this.itemRowCnt = itemRowCnt;
	}

	/**
	 * @return ecNewKokyakuAttacheFlg
	 */
	@Column("ec_new_kokyaku_attache_flg")
	public boolean isEcNewKokyakuAttacheFlg() {
		return ecNewKokyakuAttacheFlg;
	}

	/**
	 * @param ecNewKokyakuAttacheFlg セットする ecNewKokyakuAttacheFlg
	 */
	public void setEcNewKokyakuAttacheFlg(boolean ecNewKokyakuAttacheFlg) {
		this.ecNewKokyakuAttacheFlg = ecNewKokyakuAttacheFlg;
	}

}
