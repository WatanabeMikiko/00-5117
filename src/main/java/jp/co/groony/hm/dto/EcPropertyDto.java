/**
 *
 */
package jp.co.groony.hm.dto;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 *
 * ECサイト用属性データ
 *
 * @author h.ikemoto
 *
 *
 */
/**
 * @author s.miki
 *
 */
/**
 * @author s.miki
 *
 */
@Bean(table="ec_property")
public class EcPropertyDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 販売事業者
	 */
	private String ecpBusinessPerson;
	/**
	 * 販売責任者
	 */
	private String ecpPersonInCharge;
	/**
	 * お問合せ先
	 */
	private String ecpContactInformation;
	/**
	 * お支払い方法
	 */
	private String ecpPaymentMethod;
	/**
	 * 価格
	 */
	private String ecpPrice;
	/**
	 * 返品・キャンセル
	 */
	private String ecpReturnedGoods;
	/**
	 * プライバシーポリシー
	 */
	private String ecpPrivacyPolicy;
	/**
	 * ロゴ画像ファイル名
	 */
	private String ecpLogoFile;
	/**
	 * メイン画像ファイル名
	 */
	private String ecpMainimgFile;
	/**
	 * 商品ノーイメージ画像ファイル名
	 */
	private String ecpNoimageFile;
	/**
	 * 商品ノーイメージサムネイル画像ファイル名
	 */
	private String ecpNoimageSFile;
	/**
	 * 引渡し時期
	 */
	private String ecpDeliveryTime;
	/**
	 * お支払時期
	 */
	private String ecpPaymentTime;
	/**
	 * 申込有効期限
	 */
	private String ecpValidityTime;
	/**
	 * ユーザ新規登録有効
	 */
	private boolean ecpUserRegAbleFlg;

	/**
	 * レイアウト番号
	 */
	private Integer ecpLayoutNo;

	/**
	 * 一見様許可
	 */
	private boolean ecpNotRegularCustomer;


	/**
	 * 共通ヘッダスフリーペース
	 */
	private String ecpCommonHeaderFreeSpace;

	/**
	 * 共通フッタフリースペース
	 */
	private String ecpCommonFooterFreeSpace;

	/**
	 * 共通サイドフリースペース
	 */
	private String ecpCommonSidebarFreeSpace;

	/**
	 * トップヘッダフリースペース
	 */
	private String ecpTopHeaderFreeSpace;

	/**
	 * トップフッタフリーペース
	 */
	private String ecpTopFooterFreeSpace;

	/**
	 * 残り在庫表示数
	 */
	private Integer ecpStockDisplayLimit;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return ecpBusinessPerson
	 */
	@Column("ecp_business_person")
	public String getEcpBusinessPerson() {
		return ecpBusinessPerson;
	}

	/**
	 * @param ecpBusinessPerson セットする ecpBusinessPerson
	 */
	public void setEcpBusinessPerson(String ecpBusinessPerson) {
		this.ecpBusinessPerson = ecpBusinessPerson;
	}

	/**
	 * @return ecpPersonInCharge
	 */
	@Column("ecp_person_in_charge")
	public String getEcpPersonInCharge() {
		return ecpPersonInCharge;
	}

	/**
	 * @param ecpPersonInCharge セットする ecpPersonInCharge
	 */
	public void setEcpPersonInCharge(String ecpPersonInCharge) {
		this.ecpPersonInCharge = ecpPersonInCharge;
	}

	/**
	 * @return ecpContactInformation
	 */
	@Column("ecp_contact_information")
	public String getEcpContactInformation() {
		return ecpContactInformation;
	}

	/**
	 * @param ecpContactInformation セットする ecpContactInformation
	 */
	public void setEcpContactInformation(String ecpContactInformation) {
		this.ecpContactInformation = ecpContactInformation;
	}

	/**
	 * @return ecpPaymentMethod
	 */
	@Column("ecp_payment_method")
	public String getEcpPaymentMethod() {
		return ecpPaymentMethod;
	}

	/**
	 * @param ecpPaymentMethod セットする ecpPaymentMethod
	 */
	public void setEcpPaymentMethod(String ecpPaymentMethod) {
		this.ecpPaymentMethod = ecpPaymentMethod;
	}

	/**
	 * @return ecpPrice
	 */
	@Column("ecp_price")
	public String getEcpPrice() {
		return ecpPrice;
	}

	/**
	 * @param ecpPrice セットする ecpPrice
	 */
	public void setEcpPrice(String ecpPrice) {
		this.ecpPrice = ecpPrice;
	}

	/**
	 * @return ecpReturnedGoods
	 */
	@Column("ecp_returned_goods")
	public String getEcpReturnedGoods() {
		return ecpReturnedGoods;
	}

	/**
	 * @param ecpReturnedGoods セットする ecpReturnedGoods
	 */
	public void setEcpReturnedGoods(String ecpReturnedGoods) {
		this.ecpReturnedGoods = ecpReturnedGoods;
	}

	/**
	 * @return ecpPrivacyPolicy
	 */
	@Column("ecp_privacy_policy")
	public String getEcpPrivacyPolicy() {
		return ecpPrivacyPolicy;
	}

	/**
	 * @param ecpPrivacyPolicy セットする ecpPrivacyPolicy
	 */
	public void setEcpPrivacyPolicy(String ecpPrivacyPolicy) {
		this.ecpPrivacyPolicy = ecpPrivacyPolicy;
	}

	/**
	 * @return ecpLogoFile
	 */
	@Column("ecp_logo_file")
	public String getEcpLogoFile() {
		return ecpLogoFile;
	}

	/**
	 * @param ecpLogoFile セットする ecpLogoFile
	 */
	public void setEcpLogoFile(String ecpLogoFile) {
		this.ecpLogoFile = ecpLogoFile;
	}

	/**
	 * @return ecpMainimgFile
	 */
	@Column("ecp_mainimg_file")
	public String getEcpMainimgFile() {
		return ecpMainimgFile;
	}

	/**
	 * @param ecpMainimgFile セットする ecpMainimgFile
	 */
	public void setEcpMainimgFile(String ecpMainimgFile) {
		this.ecpMainimgFile = ecpMainimgFile;
	}

	/**
	 * @return ecpNoimageFile
	 */
	@Column("ecp_noimage_file")
	public String getEcpNoimageFile() {
		return ecpNoimageFile;
	}

	/**
	 * @param ecpNoimageFile セットする ecpNoimageFile
	 */
	public void setEcpNoimageFile(String ecpNoimageFile) {
		this.ecpNoimageFile = ecpNoimageFile;
	}

	/**
	 * @return ecpNoimageSFile
	 */
	@Column("ecp_noimage_s_file")
	public String getEcpNoimageSFile() {
		return ecpNoimageSFile;
	}

	/**
	 * @param ecpNoimageSFile セットする ecpNoimageSFile
	 */
	public void setEcpNoimageSFile(String ecpNoimageSFile) {
		this.ecpNoimageSFile = ecpNoimageSFile;
	}

	/**
	 * @return ecpDeliveryTime
	 */
	@Column("ecp_delivery_time")
	public String getEcpDeliveryTime() {
		return ecpDeliveryTime;
	}

	/**
	 * @param ecpDeliveryTime セットする ecpDeliveryTime
	 */
	public void setEcpDeliveryTime(String ecpDeliveryTime) {
		this.ecpDeliveryTime = ecpDeliveryTime;
	}

	/**
	 * @return ecpPaymentTime
	 */
	@Column("ecp_payment_time")
	public String getEcpPaymentTime() {
		return ecpPaymentTime;
	}

	/**
	 * @param ecpPaymentTime セットする ecpPaymentTime
	 */
	public void setEcpPaymentTime(String ecpPaymentTime) {
		this.ecpPaymentTime = ecpPaymentTime;
	}

	/**
	 * @return ecpValidityTime
	 */
	@Column("ecp_validity_time")
	public String getEcpValidityTime() {
		return ecpValidityTime;
	}

	/**
	 * @param ecpValidityTime セットする ecpValidityTime
	 */
	public void setEcpValidityTime(String ecpValidityTime) {
		this.ecpValidityTime = ecpValidityTime;
	}

	/**
	 * @return ecpUserRegAbleFlg
	 */
	@Column("ecp_user_reg_able_flg")
	public boolean isEcpUserRegAbleFlg() {
		return ecpUserRegAbleFlg;
	}

	/**
	 * @param ecpUserRegAbleFlg セットする ecpUserRegAbleFlg
	 */
	public void setEcpUserRegAbleFlg(boolean ecpUserRegAbleFlg) {
		this.ecpUserRegAbleFlg = ecpUserRegAbleFlg;
	}

	/**
	 * @return ecpLayoutNo
	 */
	public Integer getEcpLayoutNo() {
		return ecpLayoutNo;
	}

	/**
	 * @param ecpLayoutNo セットする ecpLayoutNo
	 */
	public void setEcpLayoutNo(Integer ecpLayoutNo) {
		this.ecpLayoutNo = ecpLayoutNo;
	}

	/**
	 * @return ecpNotRegularCustomer
	 */
	@Column("ecp_not_regular_customer")
	public boolean isEcpNotRegularCustomer() {
		return ecpNotRegularCustomer;
	}

	/**
	 * @param ecpNotRegularCustomer セットする ecpNotRegularCustomer
	 */
	public void setEcpNotRegularCustomer(boolean ecpNotRegularCustomer) {
		this.ecpNotRegularCustomer = ecpNotRegularCustomer;
	}

	/**
	 * @return ecpCommonHeaderFreeSpace
	 */
	@Column("ecp_common_header_free_space")
	public String getEcpCommonHeaderFreeSpace() {
		return ecpCommonHeaderFreeSpace;
	}

	/**
	 * @param ecpCommonHeaderFreeSpace セットする ecpCommonHeaderFreeSpace
	 */
	public void setEcpCommonHeaderFreeSpace(String ecpCommonHeaderFreeSpace) {
		this.ecpCommonHeaderFreeSpace = ecpCommonHeaderFreeSpace;
	}

	/**
	 * @return ecpCommonFooterFreeSpace
	 */
	@Column("ecp_common_footer_free_space")
	public String getecpCommonFooterFreeSpace() {
		return ecpCommonFooterFreeSpace;
	}

	/**
	 * @param ecpCommonFooterFreeSpace セットする ecpCommonFooterFreeSpace
	 */
	public void setecpCommonFooterFreeSpace(String ecpCommonFooterFreeSpace) {
		this.ecpCommonFooterFreeSpace = ecpCommonFooterFreeSpace;
	}

	/**
	 * @return ecpCommonSidebarFreeSpace
	 */
	@Column("ecp_common_sidebar_free_space")
	public String getEcpCommonSidebarFreeSpace() {
		return ecpCommonSidebarFreeSpace;
	}

	/**
	 * @param ecpCommonSidebarFreeSpace セットする ecpCommonSidebarFreeSpace
	 */
	public void setEcpCommonSidebarFreeSpace(String ecpCommonSidebarFreeSpace) {
		this.ecpCommonSidebarFreeSpace = ecpCommonSidebarFreeSpace;
	}

	/**
	 * @return ecpTopHeaderFreeSpace
	 */
	@Column("ecp_top_header_free_space")
	public String getEcpTopHeaderFreeSpace() {
		return ecpTopHeaderFreeSpace;
	}

	/**
	 * @param ecpTopHeaderFreeSpace セットする ecpTopHeaderFreeSpace
	 */
	public void setEcpTopHeaderFreeSpace(String ecpTopHeaderFreeSpace) {
		this.ecpTopHeaderFreeSpace = ecpTopHeaderFreeSpace;
	}

	/**
	 * @return ecpTopFooterFreeSpace
	 */
	@Column("ecp_top_footer_free_space")
	public String getEcpTopFooterFreeSpace() {
		return ecpTopFooterFreeSpace;
	}

	/**
	 * @param ecpTopFooterFreeSpace セットする ecpTopFooterFreeSpace
	 */
	public void setEcpTopFooterFreeSpace(String ecpTopFooterFreeSpace) {
		this.ecpTopFooterFreeSpace = ecpTopFooterFreeSpace;
	}

	/**
	 * @return ecpStockDisplayLimit
	 */
	public Integer getEcpStockDisplayLimit() {
		return ecpStockDisplayLimit;
	}

	/**
	 * @param ecpStockDisplayLimit セットする ecpStockDisplayLimit
	 */
	public void setEcpStockDisplayLimit(Integer ecpStockDisplayLimit) {
		this.ecpStockDisplayLimit = ecpStockDisplayLimit;
	}

}
