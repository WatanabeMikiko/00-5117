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
@Bean(table="c_hanyou_mast")
public class CHanyouMastDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8213605259492310994L;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String hanyouCd;

	/**
	 *
	 */
	private String itemCd;

	/**
	 *
	 */
	private String itemName;

	/**
	 *
	 */
	private Integer dspOrder;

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
	private int count;

    /**
     *
     */
    private String itemValue1;

    /**
     *
     */
    private String itemValue2;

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
	 * cloneメソッド
	 */
	public CHanyouMastDto clone() {

		CHanyouMastDto cloneDto = new CHanyouMastDto();

    	cloneDto.companyCd = this.companyCd;
    	cloneDto.hanyouCd = this.hanyouCd;
    	cloneDto.itemCd = this.itemCd;
    	cloneDto.itemName = this.itemName;
    	cloneDto.dspOrder = this.dspOrder;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
    	cloneDto.count = this.count;
    	cloneDto.itemValue1 = this.itemValue1;
    	cloneDto.itemValue2 = this.itemValue2;

    	return cloneDto;
	}

	/**
	 * 引数に指定されたオブジェクトと自分自身が同一かどうかを判定する
	 * @param o 同一判定を行うオブジェクト
	 */
	public boolean equals(Object o) {
		if (!(o instanceof CHanyouMastDto)) return false;
		CHanyouMastDto t = (CHanyouMastDto) o;

		boolean result = true;
		// 会社コードが一致しているか？
		result &= ((this.companyCd  != null && t.companyCd  != null && this.companyCd.equals(t.companyCd))   || (this.companyCd  == null && t.companyCd  == null));
		// 汎用コードが一致しているか？
		result &= ((this.hanyouCd   != null && t.hanyouCd   != null && this.hanyouCd.equals(t.hanyouCd))     || (this.hanyouCd   == null && t.hanyouCd   == null));
		// アイテムコードが一致しているか？
		result &= ((this.itemCd     != null && t.itemCd     != null && this.itemCd.equals(t.itemCd))         || (this.itemCd     == null && t.itemCd     == null));
		// アイテム名が一致しているか？
		result &= ((this.itemName   != null && t.itemName   != null && this.itemName.equals(t.itemName))     || (this.itemName   == null && t.itemName   == null));
		// 表示順が一致しているか？
		result &= ((this.dspOrder   != null && t.dspOrder   != null && this.dspOrder.equals(t.dspOrder))     || (this.dspOrder   == null && t.dspOrder   == null));
		// アイテム値１が一致しているか？
		result &= ((this.itemValue1 != null && t.itemValue1 != null && this.itemValue1.equals(t.itemValue1)) || (this.itemValue1 == null && t.itemValue1 == null));
		// アイテム値２が一致しているか？
		result &= ((this.itemValue2 != null && t.itemValue2 != null && this.itemValue2.equals(t.itemValue2)) || (this.itemValue2 == null && t.itemValue2 == null));

		return result;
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

	public Integer getDspOrder() {
		return dspOrder;
	}

	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	/**
	 * @return itemValue1
	 */
	@Column("item_value1")
	public String getItemValue1() {
		return itemValue1;
	}

	/**
	 * @param itemValue1 セットする itemValue1
	 */
	public void setItemValue1(String itemValue1) {
		this.itemValue1 = itemValue1;
	}

	/**
	 * @return itemValue2
	 */
	@Column("item_value2")
	public String getItemValue2() {
		return itemValue2;
	}

	/**
	 * @param itemValue2 セットする itemValue2
	 */
	public void setItemValue2(String itemValue2) {
		this.itemValue2 = itemValue2;
	}
}
