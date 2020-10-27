/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author T.Ohuchi
 *
 */
@Bean(table="card_brand_info")
public class CardBrandInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6389696451455791367L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 端末ID
	 */
	private String crTermId;
	/**
	 * ブランド種類seqNo
	 */
	private Integer cardBrandCd;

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
	 * 決済種類（1：クレジット　2：入金お任せ 3:コンビニ）
	 */
	private String settlementType;

	/**
	 * クレジットカード決済区分 利用する/利用しない（一覧用）
	 */
	public boolean kobetuCardBrandKbn;

	/**
	  * 一覧のチェックOBXフラグ隠し領域（ないと値が保持できない）
	  */
	 public String cardBrandNameUse;

	/**
	 * Visa（一覧用）
	 */
	public boolean kobetuChkVisaFlg;

	/**
	 * MasterCard（一覧用）
	 */
	public boolean kobetuChkMasterFlg;

	/**
	 * JCB（一覧用）
	 */
	public boolean kobetuChkJcbFlg;

	/**
	 * AmericanExpress（一覧用）
	 */
	public boolean kobetuChkAmexFlg;

	/**
	 * DinersClubInternational（一覧用）
	 */
	public boolean kobetuChkDinersFlg;


	/**
	 * 決済利用区分（0：利用しない　1：利用する）
	 */
	private String cardSettlementKbn;
	/**
	 * IPコード
	 */
	private Integer cardIpCd;
	/**
	 * クイックチャージ利用区分（0：利用しない　1：利用する）
	 */
	private String quickChargeKbn;
	/**
	 * ３Dセキュア利用区分（0：利用しない　1：利用する）
	 */
	private String secureKbn;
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
	private Timestamp updDate;

	/**
	 * カード決済契約有効開始日
	 */
	private Timestamp cardSettlementFrom;

	/**
	 * カード決済契約有効終了日
	 */
	private Timestamp cardSettlementTo;

	/**
	 * 対象カード名
	 */
	private String targetCardName;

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
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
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
	 * @return cardBrandCd
	 */
	@Column("card_brand_cd")
	public Integer getCardBrandCd() {
		return cardBrandCd;
	}

	/**
	 * @param cardBrandCd セットする cardBrandCd
	 */
	public void setCardBrandCd(Integer cardBrandCd) {
		this.cardBrandCd = cardBrandCd;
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

		if(cardBrand.equals(HmConst.HCD_VISA_CARD_COUNT)){
			// VISAクレジットカード
			this.kobetuChkVisaFlg = true;
//			this.kobetuChkBrandFlg = true;
		}else if(cardBrand.equals(HmConst.HCD_MASTER_CARD_COUNT)){
			// MasterCardクレジットカード
			this.kobetuChkMasterFlg = true;
//			this.kobetuChkBrandFlg = true;
		}else if(cardBrand.equals(HmConst.HCD_JCB_CARD_COUNT)){
			// JCBクレジットカード
			this.kobetuChkJcbFlg = true;
//			this.kobetuChkBrandFlg = true;
		}else if(cardBrand.equals(HmConst.HCD_AMERICANEXP_CARD_COUNT)){
			// AmericanExpressクレジットカード
			this.kobetuChkAmexFlg = true;
//			this.kobetuChkBrandFlg = true;
		}else if(cardBrand.equals(HmConst.HCD_DINERSCLUB_CARD_COUNT)){
			// DinersClubInternationalクレジットカード
			this.kobetuChkDinersFlg = true;
//			this.kobetuChkBrandFlg = true;
		}else{
//			this.kobetuChkBrandFlg = false;
			this.kobetuChkVisaFlg = false;
			this.kobetuChkMasterFlg = false;
			this.kobetuChkJcbFlg = false;
			this.kobetuChkAmexFlg = false;
			this.kobetuChkDinersFlg = false;
		}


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
	 * @return settlementType
	 */
	@Column("settlement_type")
	public String getSettlementType() {
		return settlementType;
	}

	/**
	 * @param settlementType セットする settlementType
	 */
	public void setSettlementType(String settlementType) {
		this.settlementType = settlementType;
	}

	/**
	 * @return cardSettlementKbn
	 */
	@Column("card_settlement_kbn")
	public String getCardSettlementKbn() {
		return cardSettlementKbn;
	}

	/**
	 * @param cardSettlementKbn セットする cardSettlementKbn
	 */
	public void setCardSettlementKbn(String cardSettlementKbn) {
		if(cardSettlementKbn.equals("0")){
			this.kobetuCardBrandKbn = false;
		}else{
			this.kobetuCardBrandKbn = true;
		}

		this.cardSettlementKbn = cardSettlementKbn;
	}

	/**
	 * クレジットカード決済区分 利用する/利用しない（一覧用）
	 */
	/**
	 * @return kobetuCardBrandKbn
	 */
	public boolean isKobetuCardBrandKbn() {
		return kobetuCardBrandKbn;
	}

	/**
	 * @param kobetuCardBrandKbn セットする kobetuCardBrandKbn
	 */
	public void setKobetuCardBrandKbn(boolean kobetuCardBrandKbn) {
		this.kobetuCardBrandKbn = kobetuCardBrandKbn;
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
	 * @return quickChargeKbn
	 */
	@Column("quick_charge_kbn")
	public String getQuickChargeKbn() {
		return quickChargeKbn;
	}

	/**
	 * @param quickChargeKbn セットする quickChargeKbn
	 */
	public void setQuickChargeKbn(String quickChargeKbn) {
		this.quickChargeKbn = quickChargeKbn;
	}


	/**
	 * @return secureKbn
	 */
	@Column("secure_kbn")
	public String getSecureKbn() {
		return secureKbn;
	}

	/**
	 * @param secureKbn セットする secureKbn
	 */
	public void setSecureKbn(String secureKbn) {
		this.secureKbn = secureKbn;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate,	String updUser, Timestamp updDate){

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
		if(null != updDate){
			this.updDate = updDate;
		}

	}

	/**
	 * @return cardSettlementFrom
	 */
	public Timestamp getCardSettlementFrom() {
		return cardSettlementFrom;
	}

	/**
	 * @param cardSettlementFrom セットする cardSettlementFrom
	 */
	public void setCardSettlementFrom(Timestamp cardSettlementFrom) {
		this.cardSettlementFrom = cardSettlementFrom;
	}

	/**
	 * @return cardSettlementTo
	 */
	public Timestamp getCardSettlementTo() {
		return cardSettlementTo;
	}

	/**
	 * @param cardSettlementTo セットする cardSettlementTo
	 */
	public void setCardSettlementTo(Timestamp cardSettlementTo) {
		this.cardSettlementTo = cardSettlementTo;
	}

	/**
	 * @return targetCardName
	 */
	public String getTargetCardName() {
		return targetCardName;
	}

	/**
	 * @param targetCardName セットする targetCardName
	 */
	public void setTargetCardName(String targetCardName) {
		this.targetCardName = targetCardName;
	}
}
