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
@Bean(table="hanyou_mast")
public class HanyouMastDto implements Serializable{

	/**
	 * 汎用マスタDTO
	 */
	private static final long serialVersionUID = -8568564951567087346L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/

	/**
	 * 汎用コード
	 */
	private String hanyouCd;

	/**
	 * アイテムコード
	 */
	private String itemCd;

	/**
	 * アイテム名
	 */
	private String itemName;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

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
	 * 削除項目表示フラグ
	 */
	private boolean delDispFlg = true;

	/**
	 * 備考
	 */
	private String haNote;

	/**
	 * 予備項目番号
	 */
	private String colNum;

	/**
	 * 予備項目名
	 */
	private String colLab;

	/**
	 * 文字数カットアイテムネーム
	 */
	private String cutItemNameDsp;

	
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
	 * @return hanyouCd
	 */
	@Column("hanyou_cd")
	public String getHanyouCd() {
		return hanyouCd;
	}

	/**
	 * @param hanyouCd 設定する hanyouCd
	 */
	public void setHanyouCd(String hanyouCd) {
		this.hanyouCd = hanyouCd;
	}

	/**
	 * @return itemCd
	 */
	@Column("item_cd")
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd 設定する itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * @return itemName
	 */
	@Column("item_name")
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName 設定する itemName
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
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

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public Integer getDspOrder() {
		return dspOrder;
	}

	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	public boolean isDelDispFlg() {
		return delDispFlg;
	}

	public void setDelDispFlg(boolean delDispFlg) {
		this.delDispFlg = delDispFlg;
	}

	/**
	 * @return haNote
	 */
	public String getHaNote() {
		return haNote;
	}

	/**
	 * @param haNote 設定する haNote
	 */
	public void setHaNote(String haNote) {
		this.haNote = haNote;
	}

	/**
	 * @return colLab
	 */
	public String getColLab() {
		return colLab;
	}

	/**
	 * @param colLab 設定する colLab
	 */
	public void setColLab(String colLab) {
		this.colLab = colLab;
	}

	/**
	 * @return colNum
	 */
	public String getColNum() {
		return colNum;
	}

	/**
	 * @param colNum 設定する colNum
	 */
	public void setColNum(String colNum) {
		this.colNum = colNum;
	}

	public String getCutItemNameDsp() {
		return cutItemNameDsp;
	}

	public void setCutItemNameDsp(String cutItemNameDsp) {
		this.cutItemNameDsp = cutItemNameDsp;
	}


}
