/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジットカード決済情報DTO
 * @author kakuta
 */
@Bean(table="card_settlement_info")
public class CardSettlementInfoDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String crTermId;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 処理通番
	 */
	private Integer cardSettlementCd;
	/**
	 * 実機番号
	 */
	private String androidId;
	/**
	 * ブランド
	 */
	private String cardBrand;
	/**
	 * カード種類コード
	 */
	private Integer cardTypeCd;
	/**
	 * カード区分
	 */
	private String cardKbn;
	/**
	 * 伝票番号
	 */
	private Integer posSlipNo;
	/**
	 * 売上区分
	 */
	private String orderType;
	/**
	 * 決済金額
	 */
	private Integer orderAmount;
	/**
	 * 分割回数
	 */
	private String orderCount;
	/**
	 * 承認番号
	 */
	private String recognitionNo;
	/**
	 * IPコード
	 */
	private Integer cardIpCd;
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
	 * @return crTermId
	 */
	@Column("cr_term_id")
	public String getCrTermId() {
		return crTermId;
	}

	/**
	 * @param crTermId セットする crTermId
	 */
	public void setCrTermId(String crTermId) {
		this.crTermId = crTermId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return cardSettlementCd
	 */
	@Column("card_settlement_cd")
	public Integer getCardSettlementCd() {
		return cardSettlementCd;
	}

	/**
	 * @param cardSettlementCd セットする cardSettlementCd
	 */
	public void setCardSettlementCd(Integer cardSettlementCd) {
		this.cardSettlementCd = cardSettlementCd;
	}

	/**
	 * @return androidId
	 */
	@Column("android_id")
	public String getAndroidId() {
		return androidId;
	}

	/**
	 * @param androidId セットする androidId
	 */
	public void setAndroidId(String androidId) {
		this.androidId = androidId;
	}

	/**
	 * @return cardBrand
	 */
	@Column("card_brand")
	public String getCardBrand() {
		return cardBrand;
	}

	/**
	 * @param cardBrand セットする cardBrand
	 */
	public void setCardBrand(String cardBrand) {
		this.cardBrand = cardBrand;
	}

	/**
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return cardKbn
	 */
	@Column("card_kbn")
	public String getCardKbn() {
		return cardKbn;
	}

	/**
	 * @param cardKbn セットする cardKbn
	 */
	public void setCardKbn(String cardKbn) {
		this.cardKbn = cardKbn;
	}

	/**
	 * @return posSlipNo
	 */
	@Column("pos_slip_no")
	public Integer getPosSlipNo() {
		return posSlipNo;
	}

	/**
	 * @param posSlipNo セットする posSlipNo
	 */
	public void setPosSlipNo(Integer posSlipNo) {
		this.posSlipNo = posSlipNo;
	}

	/**
	 * @return orderType
	 */
	@Column("order_type")
	public String getOrderType() {
		return orderType;
	}

	/**
	 * @param orderType セットする orderType
	 */
	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	/**
	 * @return orderAmount
	 */
	@Column("order_amount")
	public Integer getOrderAmount() {
		return orderAmount;
	}

	/**
	 * @param orderAmount セットする orderAmount
	 */
	public void setOrderAmount(Integer orderAmount) {
		this.orderAmount = orderAmount;
	}

	/**
	 * @return orderCount
	 */
	@Column("order_count")
	public String getOrderCount() {
		return orderCount;
	}

	/**
	 * @param orderCount セットする orderCount
	 */
	public void setOrderCount(String orderCount) {
		this.orderCount = orderCount;
	}

	/**
	 * @return recognitionNo
	 */
	@Column("recognition_no")
	public String getRecognitionNo() {
		return recognitionNo;
	}

	/**
	 * @param recognitionNo セットする recognitionNo
	 */
	public void setRecognitionNo(String recognitionNo) {
		this.recognitionNo = recognitionNo;
	}

	/**
	 * @return cardIpCd
	 */
	@Column("card_ip_cd")
	public Integer getCardIpCd() {
		return cardIpCd;
	}

	/**
	 * @param cardIpCd セットする cardIpCd
	 */
	public void setCardIpCd(Integer cardIpCd) {
		this.cardIpCd = cardIpCd;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
}
