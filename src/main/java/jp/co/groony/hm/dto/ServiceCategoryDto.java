/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * サービスカテゴリーテーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="service_category")
public class ServiceCategoryDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8701967434866381892L;

	/**
	 * サービスコード
	 */
	private String serviceCd;
	
	/**
	 * サービスカテゴリーコード
	 */
	private String serviceCatCd;

	/**
	 * サービスカテゴリー名
	 */
	private String serviceCatName;

	/**
	 * サービス価格
	 */
	private Integer servicePrice;
	
	/**
	 * サービス区分
	 */
	private String serviceKbn;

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
	
	/**
	 * 価格表示フラグ
	 */
	private boolean priceFlg;

	/**
	 * 契約種別
	 */
	private String keiyakuSyubetu;
	
	/**
	 * @return serviceCatCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCatCd 設定する serviceCatCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}	
	
	
	/**
	 * @return serviceCatCd
	 */
	@Column("service_cat_cd")
	public String getServiceCatCd() {
		return serviceCatCd;
	}

	/**
	 * @param serviceCatCd 設定する serviceCatCd
	 */
	public void setServiceCatCd(String serviceCatCd) {
		this.serviceCatCd = serviceCatCd;
	}

	/**
	 * @return serviceCatName
	 */
	@Column("service_cat_name")
	public String getServiceCatName() {
		return serviceCatName;
	}

	/**
	 * @param serviceCatName 設定する serviceCatName
	 */
	public void setServiceCatName(String serviceCatName) {
		this.serviceCatName = serviceCatName;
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
	 * @return serviceKbn
	 */
	public String getServiceKbn() {
		return serviceKbn;
	}

	/**
	 * @param serviceKbn 設定する serviceKbn
	 */
	public void setServiceKbn(String serviceKbn) {
		this.serviceKbn = serviceKbn;
	}

	/**
	 * @return servicePrice
	 */
	public Integer getServicePrice() {
		return servicePrice;
	}

	/**
	 * @param servicePrice 設定する servicePrice
	 */
	public void setServicePrice(Integer servicePrice) {
		this.servicePrice = servicePrice;
	}

	public boolean isPriceFlg() {
		return priceFlg;
	}

	public void setPriceFlg(boolean priceFlg) {
		this.priceFlg = priceFlg;
	}

	
	public String getKeiyakuSyubetu() {
		return keiyakuSyubetu;
	}
	
	public void setKeiyakuSyubetu(String keiyakuSyubetu) {
		this.keiyakuSyubetu = keiyakuSyubetu;
	}
	
}
