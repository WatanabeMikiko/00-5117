/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Time;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POS管理DTO
 * @author Administrator
 */
@Bean(table="pos_system_manage")
public class PosSystemManageDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8881824734018841041L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 担当者切り替え時間
	 */
	private Integer psmAutoLogoutTime;

	/**
	 * レシートロゴ画像
	 */
	private String psmReceiptImage;

	/**
	 * レシート表示店名
	 */
	private String psmReceiptTenNm;

	/**
	 * レシート表示電話番号
	 */
	private String psmReceiptTenTel;

	/**
	 * レシート表示住所
	 */
	private String psmReceiptTenAdd;

	/**
	 * レシートヘッダ
	 */
	private String psmReceiptHeader;

	/**
	 * レシートフッタ
	 */
	private String psmReceiptTenFooter;

	/**
	 * ポイントシステム(TRUE:利用する、FALSE:利用しない)
	 */
	private boolean psmPointActive;

	/**
	 * 来店ポイント
	 */
	private Integer psmPointVisit;

	/**
	 * 消費税の扱い(TRUE:税抜きで計算、FALSE:税込みで計算)
	 */
	private boolean psmPointConsumptionTaxKbn;

	/**
	 * ポイント付与対象[現金](TRUE:対象に含める、FALSE:対象に含めない)
	 */
	private boolean psmPointCashKbn;

	/**
	 * ポイント付与対象[クレジット](TRUE:対象に含める、FALSE:対象に含めない)
	 */
	private boolean psmPointCreditKbn;

	/**
	 * ポイント付与対象[金券](TRUE:対象に含める、FALSE:対象に含めない)
	 */
	private boolean psmPointTicketKbn;

	/**
	 * ポイント付与対象[ポイント](TRUE:対象に含める、FALSE:対象に含めない)
	 */
	private boolean psmPointPointKbn;

	/**
	 * ポイント付与対象[売掛金](TRUE:対象に含める、FALSE:対象に含めない)
	 */
	private boolean psmPointReceivableKbn;

	/**
	 * ポイント対象除外[割引](TRUE:除外する、FALSE:除外しない)
	 */
	private boolean psmPointDiscountKbn;

	/**
	 *  ポイント対象除外[クーポン](TRUE:除外する、FALSE:除外しない)
	 */
	private boolean psmPointCouponKbn;

	/**
	 * ポイント対象除外[特定割引](TRUE:除外する、FALSE:除外しない)
	 */
	private boolean psmPointSpecialDiscountKbn;

	/**
	 * ポイント対象除外[割引券](TRUE:除外する、FALSE:除外しない)
	 */
	private boolean psmPointDiscountTicketKbn;

	/**
	 * ポイント付与方法(1:合計支払い金額、2:商品ごと支払金額、3:来店ごと)
	 */
	private String psmPointTarget;

	/**
	 * ポイント付与基準(1:基準金額、2:付与率)
	 */
	private String psmPointCreateKbn;

	/**
	 * ポイント付与単価：金額
	 */
	private Integer psmPointCreatePrice;

	/**
	 * ポイント付与単価：率
	 */
	private Integer psmPointCreatePercent;

	/**
	 * ポイントシステム利用期間(from)
	 */
	private Timestamp psmPointUseTermFrom;

	/**
	 * ポイントシステム利用期間(to)
	 */
	private Timestamp psmPointUseTermTo;

	/**
	 * 営業日切り替え時間
	 */
	private Time psmDateChangeTime;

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
	 * 予約基準時間
	 */
	private Integer psmReserveBaseTime;

	/**
	 * 会員募集区分(TRUE:する、FLASE:しない)
	 */
	private boolean psmKaiinRecruitKbn;

    /**
	 * LiveMembersアプリ版 QRコード印字(TRUE:使用する、FALSE:使用しない)
	 */
	private boolean psmLiveMembersQrKbn;

	/**
	 * 新規会員クーポンマスタ番号
	 */
	private Integer psmKaiinCouponMastNo;

	/**
	 * 金券お釣り区分
	 */
	private boolean psmTicketChangeKbn;

	/**
	 * 予約単位時間
	 */
	private Integer psmReservationUnitTime;

	/**
	 * オンタイムから予約不可時間
	 */
	private Integer psmReservationImpossibleOnTime;

	/**
	 * 予約可能期間日数
	 */
	private Integer psmAvailableReserveTerm;

	/**
	 * レシート発行区分（自動発行:0、後発行:1）
	 */
	private String receiptKbn;

	/**
	 * 顧客削除猶予期間区分（顧客削除猶予期間区分（3ヶ月:0、6ヶ月:1、1年:2）
	 */
	private String psmSimpleKyaDelGracePeriodKbn;

	/**
	 * バーコード予約設定
	 * ※デフォルト値でFalseが指定されているがSQLite側はTrueになっている。
	 * SQLiteは一度定義した値を変更することができない為、差分が出てしまう。
	 * 処理上問題ないため、一旦このままとする。
	 */
	private boolean psmBarCodeReserve;

	/**
	 * バーコード会計設定
	 * ※デフォルト値でFalseが指定されているがSQLite側はTrueになっている。
	 * SQLiteは一度定義した値を変更することができない為、差分が出てしまう。
	 * 処理上問題ないため、一旦このままとする。
	 */
	private boolean psmBarCodeAccount;

	/**
	 * バーコード在庫設定
	 * ※デフォルト値でFalseが指定されているがSQLite側はTrueになっている。
	 * SQLiteは一度定義した値を変更することができない為、差分が出てしまう。
	 * 処理上問題ないため、一旦このままとする。
	 */
	private boolean psmBarCodeStock;

	/**
	 * 初回来店動機設定(true:必須にする、false:必須にしない)
	 */
	private boolean psmRaitenDouki = false;

	/**
	 * 割引税区分（表示用）
	 */
	private boolean dspPsmDiscountTaxKbn;

	/**
	 * 割引税区分(0:税込 1:税抜)
	 */
	private String psmDiscountTaxKbn;

	/**
	 * ポイント対象除外[マイレージ](TRUE:除外する、FALSE:除外しない)
	 */
	private boolean psmPointKmKbn;

	/**
	 * キャンセルカウント区分(0:カウントしない, 1:カウントする)
	 */
	private String psmCancelCountKbn;

	/**
	 * 予約管理満席アラート：true 有
	 */
	private boolean psmAlertSeatFull;

	/**
	 * 予約管理スタッフ休日アラート：true 有
	 */
	private boolean psmAlertStaffHoliday;

	/**
	 * 予約管理スタッフ予約可能時間外アラート：true 有
	 */
    private boolean psmAlertStaffTime;

    /**
     * 予約管理スタッフ対応不可能商品アラート：true 有
     */
    private boolean psmAlertStaffGoods;

    /**
     * 予約管理特定機材最大数超過アラート：true 有
     */
    private boolean psmAlertMaxEquipment;

    /**
     * レシート印刷設定－施術担当：true 印刷する
     */
    private boolean psmReceiptTanto;

    /**
     * レシート印刷設定－レジ担当：true 印刷する
     */
    private boolean psmReceiptRegTanto;

    /**
     * 予約表の表示形式 0:通常VIEW/ 1:商品部門別VIEW/ 2:スタッフ別VIEW
     */
    private String reservationViewKbn;

    /**
     * 予約表の表示比率(0.0の時は1画面表示)
     */
    private double reserveViewRatio;

	/**
	 * 当月内予備日数
	 *
	 * エクスパンド様専用帳票、数値管理シートの2回目リピート率などで使用
	 */
	private Integer preliminaryDays;

	/**
     * 院内回数券ＭＡＸ商品ID
     */
    private String ticketsMaxGoodsId;

    /**
     * レシート出力タイプ 0:レシートのみ出力、1:レシートと接骨院向け領収証を出力、2:接骨院向け領収証のみ出力
     */
    private String psmReceiptOutputType;

    /**
     * 領収書 宛名 0:顧客名を印字する、1:印字しない
     */
    private String psmReceiptNameKbn;

	/**
	 * ポイント金種別設定フラグ(false:金種共通 true:金種別)
	 */
	private boolean psmPointDenominationFlag;
	/**
	 * 金種別ポイント付与単価：率[現金]
	 */
	private Integer psmPointCreateCashPercent;
	/**
	 * 金種別ポイント付与単価：率[クレジット]
	 */
	private Integer psmPointCreateCreditPercent;
	/**
	 * 金種別ポイント付与単価：率[金券]
	 */
	private Integer psmPointCreateTicketPercent;
	/**
	 * 金種別ポイント付与単価：率[ポイント]
	 */
	private Integer psmPointCreatePointPercent;
	/**
	 * 金種別ポイント付与単価：率[売掛金]
	 */
	private Integer psmPointCreateReceivablePercent;
	/**
	 * 金種別ポイント付与単価：金額[現金]
	 */
	private Integer psmPointCreateCashPrice;
	/**
	 * 金種別ポイント付与単価：金額[クレジット]
	 */
	private Integer psmPointCreateCreditPrice;
	/**
	 * 金種別ポイント付与単価：金額[金券]
	 */
	private Integer psmPointCreateTicketPrice;
	/**
	 * 金種別ポイント付与単価：金額[ポイント]
	 */
	private Integer psmPointCreatePointPrice;
	/**
	 * 金種別ポイント付与単価：金額[売掛金]
	 */
	private Integer psmPointCreateReceivablePrice;

	/**
	 * 付加ポイントボタン表示(TRUE:表示する、FALSE:表示しない)
	 */
	private boolean psmAddPointBtnViewFlag;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * 表示用オフィス名
	 * 略称有り：略称/略称無し：オフィス名
	 */
	private String ofNameDisp;

	/**
	 * 商品名
	 */
	private String goodsName;

	private boolean isTaxIncluded;

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate,	String updUser, Timestamp timestamp){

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
//	/**
//	 * ポイント付与単価名称 09-09-06仕様変更により未使用削除matu
//	 */
//	private String psmPointCreatePriceName;

	/**
	 * ポイントシステム利用期間内かどうかのフラグ
	 */
	private boolean InPointUseTermFlg;

	/**
	 * 会社コード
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

//	/**
//	 * 自動マーケティング期間(from)
//	 * @return psmAutoMarketingPFrom
//	 */
//	@Column("psm_auto_marketing_p_from")
//	public Timestamp getPsmAutoMarketingPFrom() {
//		return psmAutoMarketingPFrom;
//	}
//
//	/**
//	 * @param psmAutoMarketingPFrom 設定する psmAutoMarketingPFrom
//	 */
//	public void setPsmAutoMarketingPFrom(
//			Timestamp psmAutoMarketingPFrom) {
//		this.psmAutoMarketingPFrom = psmAutoMarketingPFrom;
//	}
//
//	/**
//	 * 自動マーケティング期間(to)
//	 * @return psmAutoMarketingPTo
//	 */
//	@Column("psm_auto_marketing_p_to")
//	public Timestamp getPsmAutoMarketingPTo() {
//		return psmAutoMarketingPTo;
//	}
//
//	/**
//	 * @param psmAutoMarketingPTo 設定する psmAutoMarketingPTo
//	 */
//	public void setPsmAutoMarketingPTo(Timestamp psmAutoMarketingPTo) {
//		this.psmAutoMarketingPTo = psmAutoMarketingPTo;
//	}

	/**
	 * レシートロゴ画像
	 * @return psmReceiptImage
	 */
	@Column("psm_receipt_image")
	public String getPsmReceiptImage() {
		return psmReceiptImage;
	}

	/**
	 * @param psmReceiptImage 設定する psmReceiptImage
	 */
	public void setPsmReceiptImage(String psmReceiptImage) {
		this.psmReceiptImage = psmReceiptImage;
	}

	/**
	 * レシート表示店名
	 * @return psmReceiptTenNm
	 */
	@Column("psm_receipt_ten_nm")
	public String getPsmReceiptTenNm() {
		return psmReceiptTenNm;
	}

	/**
	 * @param psmReceiptTenNm 設定する psmReceiptTenNm
	 */
	public void setPsmReceiptTenNm(String psmReceiptTenNm) {
		this.psmReceiptTenNm = psmReceiptTenNm;
	}

	/**
	 * レシート表示電話番号
	 * @return psmReceiptTenTel
	 */
	@Column("psm_receipt_ten_tel")
	public String getPsmReceiptTenTel() {
		return psmReceiptTenTel;
	}

	/**
	 * @param psmReceiptTenTel 設定する psmReceiptTenTel
	 */
	public void setPsmReceiptTenTel(String psmReceiptTenTel) {
		this.psmReceiptTenTel = psmReceiptTenTel;
	}

	/**
	 * レシート表示住所
	 * @return psmReceiptTenAdd
	 */
	@Column("psm_receipt_ten_add")
	public String getPsmReceiptTenAdd() {
		return psmReceiptTenAdd;
	}

	/**
	 * @param psmReceiptTenAdd 設定する psmReceiptTenAdd
	 */
	public void setPsmReceiptTenAdd(String psmReceiptTenAdd) {
		this.psmReceiptTenAdd = psmReceiptTenAdd;
	}

	/**
	 * レシートヘッダ
	 * @return psmReceiptHeader
	 */
	@Column("psm_receipt_header")
	public String getPsmReceiptHeader() {
		return psmReceiptHeader;
	}

	/**
	 *
	 * @param psmReceiptHeader 設定する psmReceiptHeader
	 */
	public void setPsmReceiptHeader(String psmReceiptHeader) {
		this.psmReceiptHeader = psmReceiptHeader;
	}

	/**
	 * レシートフッタ
	 * @return psmReceiptTenFooter
	 */
	@Column("psm_receipt_ten_footer")
	public String getPsmReceiptTenFooter() {
		return psmReceiptTenFooter;
	}

	/**
	 * @param psmReceiptTenFooter 設定する psmReceiptTenFooter
	 */
	public void setPsmReceiptTenFooter(String psmReceiptTenFooter) {
		this.psmReceiptTenFooter = psmReceiptTenFooter;
	}

	/**
	 * ポイントシステム有効
	 * @return psmPointActive
	 */
	@Column("psm_point_active")
	public boolean isPsmPointActive() {
		return psmPointActive;
	}

	/**
	 * @param psmPointActive 設定する psmPointActive
	 */
	public void setPsmPointActive(boolean psmPointActive) {
		this.psmPointActive = psmPointActive;
	}

	/**
	 * ポイント対象（1:会計金額or2:商品単位）
	 * @return psmPointTarget
	 */
	@Column("psm_point_target")
	public String getPsmPointTarget() {
		return psmPointTarget;
	}

	/**
	 * @param psmPointTarget 設定する psmPointTarget
	 */
	public void setPsmPointTarget(String psmPointTarget) {
		this.psmPointTarget = psmPointTarget;
	}

	/**
	 * ポイント付与単価円
	 * @return psmPointCreatePrice
	 */
	@Column("psm_point_create_price")
	public Integer getPsmPointCreatePrice() {
		return psmPointCreatePrice;
	}

	/**
	 * @param psmPointCreatePrice 設定する psmPointCreatePrice
	 */
	public void setPsmPointCreatePrice(Integer psmPointCreatePrice) {
		this.psmPointCreatePrice = psmPointCreatePrice;
	}

	/**
	 * ポイント付与単価％
	 * @return psmPointCreatePercent
	 */
	@Column("psm_point_create_percent")
	public Integer getPsmPointCreatePercent() {
		return psmPointCreatePercent;
	}

	/**
	 * @param psmPointCreatePercent 設定する psmPointCreatePercent
	 */
	public void setPsmPointCreatePercent(Integer psmPointCreatePercent) {
		this.psmPointCreatePercent = psmPointCreatePercent;
	}

	/**
	 * ポイントシステム利用期間(from)
	 * @return psmPointUseTermFrom
	 */
	@Column("psm_point_use_term_from")
	public Timestamp getPsmPointUseTermFrom() {
		return psmPointUseTermFrom;
	}

	/**
	 * @param psmPointUseTermFrom 設定する psmPointUseTermFrom
	 */
	public void setPsmPointUseTermFrom(Timestamp psmPointUseTermFrom) {
		this.psmPointUseTermFrom = psmPointUseTermFrom;
	}

	/**
	 * ポイントシステム利用期間(to)
	 * @return psmPointUseTermTo
	 */
	@Column("psm_point_use_term_to")
	public Timestamp getPsmPointUseTermTo() {
		return psmPointUseTermTo;
	}

	/**
	 * @param psmPointUseTermTo 設定する psmPointUseTermTo
	 */
	public void setPsmPointUseTermTo(Timestamp psmPointUseTermTo) {
		this.psmPointUseTermTo = psmPointUseTermTo;
	}

	/**
	 * 営業日切り替え時間
	 * @return psmDateChangeTime
	 */
	@Column("psm_date_change_time")
	public Time getPsmDateChangeTime() {
		return psmDateChangeTime;
	}

	/**
	 * @param psmDateChangeTime 設定する psmDateChangeTime
	 */
	public void setPsmDateChangeTime(Time psmDateChangeTime) {
		this.psmDateChangeTime = psmDateChangeTime;
	}

	/**
	 * 登録ユーザ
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
	 * 登録日付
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
	 * 更新ユーザ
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
	 * 更新日付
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

// 09-09-06仕様変更により未使用削除matu
//	public String getPsmPointCreatePriceName() {
//		return psmPointCreatePriceName;
//	}
//
//	public void setPsmPointCreatePriceName(String psmPointCreatePriceName) {
//		this.psmPointCreatePriceName = psmPointCreatePriceName;
//	}

	/**
	 * ポイントシステム利用期間内かどうかのフラグ
	 * @return InPointUseTermFlg
	 */
	public boolean isInPointUseTermFlg() {
		return InPointUseTermFlg;
	}

	/**
	 *
	 * @param inPointUseTermFlg 設定する InPointUseTermFlg
	 */
	public void setInPointUseTermFlg(boolean inPointUseTermFlg) {
		InPointUseTermFlg = inPointUseTermFlg;
	}

	/**
	 * ポイント付与区分[現金]
	 * @return psmPointCashKbn
	 */
	@Column("psm_point_cash_kbn")
	public boolean getPsmPointCashKbn() {
		return psmPointCashKbn;
	}

	/**
	 * @param psmPointCashKbn 設定する psmPointCashKbn
	 */
	public void setPsmPointCashKbn(boolean psmPointCashKbn) {
		this.psmPointCashKbn = psmPointCashKbn;
	}

	/**
	 * ポイント付与区分[カード]
	 * @return psmPointCreditKbn
	 */
	@Column("psm_point_credit_kbn")
	public boolean getPsmPointCreditKbn() {
		return psmPointCreditKbn;
	}

	/**
	 * @param psmPointCreditKbn 設定する psmPointCreditKbn
	 */
	public void setPsmPointCreditKbn(boolean psmPointCreditKbn) {
		this.psmPointCreditKbn = psmPointCreditKbn;
	}

	/**
	 * ポイント付与区分[金券]
	 * @return psmPointTicketKbn
	 */
	@Column("psm_point_ticket_kbn")
	public boolean getPsmPointTicketKbn() {
		return psmPointTicketKbn;
	}

	/**
	 * @param psmPointTicketKbn 設定する psmPointTicketKbn
	 */
	public void setPsmPointTicketKbn(boolean psmPointTicketKbn) {
		this.psmPointTicketKbn = psmPointTicketKbn;
	}

	/**
	 * ポイント付与区分[売掛金]
	 * @return psmPointPointKbn
	 */
	@Column("psm_point_receivable_kbn")
	public boolean getPsmPointReceivableKbn() {
		return psmPointReceivableKbn;
	}

	/**
	 * @param psmPointReceivableKbn 設定する psmPointReceivableKbn
	 */
	public void setPsmPointReceivableKbn(boolean psmPointReceivableKbn) {
		this.psmPointReceivableKbn = psmPointReceivableKbn;
	}

	/**
	 * ポイント付与区分[ポイント]
	 * @return psmPointPointKbn
	 */
	@Column("psm_point_point_kbn")
	public boolean getPsmPointPointKbn() {
		return psmPointPointKbn;
	}

	/**
	 * @param psmPointPointKbn 設定する psmPointPointKbn
	 */
	public void setPsmPointPointKbn(boolean psmPointPointKbn) {
		this.psmPointPointKbn = psmPointPointKbn;
	}

	/**
	 * ポイント付与区分[割引]
	 * @return psmPointDiscountKbn
	 */
	@Column("psm_point_discount_kbn")
	public boolean getPsmPointDiscountKbn() {
		return psmPointDiscountKbn;
	}

	/**
	 * @param psmPointDiscountKbn 設定する psmPointDiscountKbn
	 */
	public void setPsmPointDiscountKbn(boolean psmPointDiscountKbn) {
		this.psmPointDiscountKbn = psmPointDiscountKbn;
	}
	/**
	 * ポイント付与区分[クーポン]
	 * @return psmPointCouponKbn
	 */
	@Column("psm_point_coupon_kbn")
	public boolean getPsmPointCouponKbn() {
		return psmPointCouponKbn;
	}

	/**
	 * @param psmPointCouponKbn 設定する psmPointCouponKbn
	 */
	public void setPsmPointCouponKbn(boolean psmPointCouponKbn) {
		this.psmPointCouponKbn = psmPointCouponKbn;
	}
	/**
	 * ポイント付与単価区分
	 * @return psmPointCreateKbn
	 */
	@Column("psm_point_create_kbn")
	public String getPsmPointCreateKbn() {
		return psmPointCreateKbn;
	}

	/**
	 * @param psmPointCreateKbn 設定する psmPointCreateKbn
	 */
	public void setPsmPointCreateKbn(String psmPointCreateKbn) {
		this.psmPointCreateKbn = psmPointCreateKbn;
	}

	/**
	 * @return psmAutoLogoutTime
	 */
	@Column("psm_auto_logout_time")
	public Integer getPsmAutoLogoutTime() {
		return psmAutoLogoutTime;
	}

	/**
	 * @param psmAutoLogoutTime 設定する psmAutoLogoutTime
	 */
	public void setPsmAutoLogoutTime(Integer psmAutoLogoutTime) {
		this.psmAutoLogoutTime = psmAutoLogoutTime;
	}

	/**
	 * @officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return psmReserveBaseTime
	 */
	@Column("psm_reserve_base_time")
	public Integer getPsmReserveBaseTime() {
		return psmReserveBaseTime;
	}

	/**
	 * @param psmReserveBaseTime 設定する psmReserveBaseTime
	 */
	public void setPsmReserveBaseTime(Integer psmReserveBaseTime) {
		this.psmReserveBaseTime = psmReserveBaseTime;
	}

	/**
	 * @return psmKaiinRecruitKbn
	 */
	@Column("psm_kaiin_recruit_kbn")
	public boolean isPsmKaiinRecruitKbn() {
		return psmKaiinRecruitKbn;
	}

	/**
	 * @param psmKaiinRecruitKbn 設定する psmKaiinRecruitKbn
	 */
	public void setPsmKaiinrecruitKbn(boolean psmKaiinRecruitKbn) {
		this.psmKaiinRecruitKbn = psmKaiinRecruitKbn;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp 設定する ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return psmKaiinCouponMastNo
	 */
	@Column("psm_kaiin_coupon_mast_no")
	public Integer getPsmKaiinCouponMastNo() {
		return psmKaiinCouponMastNo;
	}

	/**
	 * @param psmKaiinCouponMastNo 設定する psmKaiinCouponMastNo
	 */
	public void setPsmKaiinCouponMastNo(Integer psmKaiinCouponMastNo) {
		this.psmKaiinCouponMastNo = psmKaiinCouponMastNo;
	}

	/**
	 * @return psmTicketChangeKbn
	 */
	public boolean isPsmTicketChangeKbn() {
		return psmTicketChangeKbn;
	}

	/**
	 * @param psmTicketChangeKbn セットする psmTicketChangeKbn
	 */
	public void setPsmTicketChangeKbn(boolean psmTicketChangeKbn) {
		this.psmTicketChangeKbn = psmTicketChangeKbn;
	}

	/**
	 * @return psmPointVisit
	 */
	@Column("psm_point_visit")
	public Integer getPsmPointVisit() {
		return psmPointVisit;
	}

	/**
	 * @param psmPointVisit セットする psmPointVisit
	 */
	public void setPsmPointVisit(Integer psmPointVisit) {
		this.psmPointVisit = psmPointVisit;
	}

	/**
	 * @return psmPointConsumptionTaxKbn
	 */
	@Column("psm_point_consumption_tax_kbn")
	public boolean getPsmPointConsumptionTaxKbn() {
		return psmPointConsumptionTaxKbn;
	}

	/**
	 * @param psmPointConsumptionTaxKbn セットする psmPointConsumptionTaxKbn
	 */
	public void setPsmPointConsumptionTaxKbn(boolean psmPointConsumptionTaxKbn) {
		this.psmPointConsumptionTaxKbn = psmPointConsumptionTaxKbn;
	}

	/**
	 * @return psmPointSpecialDiscountKbn
	 */
	public boolean isPsmPointSpecialDiscountKbn() {
		return psmPointSpecialDiscountKbn;
	}

	/**
	 * @param psmPointSpecialDiscountKbn セットする psmPointSpecialDiscountKbn
	 */
	public void setPsmPointSpecialDiscountKbn(boolean psmPointSpecialDiscountKbn) {
		this.psmPointSpecialDiscountKbn = psmPointSpecialDiscountKbn;
	}

	/**
	 * @return ポイント対象除外[割引券]区分を取得する
	 */
	public boolean isPsmPointDiscountTicketKbn() {
		return psmPointDiscountTicketKbn;
	}

	/**
	 * @param ポイント対象除外[割引券]区分をセットする
	 */
	public void setPsmPointDiscountTicketKbn(boolean psmPointDiscountTicketKbn) {
		this.psmPointDiscountTicketKbn = psmPointDiscountTicketKbn;
	}

	/**
	 * @return psmReservationUnitTime
	 */
	public Integer getPsmReservationUnitTime() {
		return psmReservationUnitTime;
	}

	/**
	 * @param psmReservationUnitTime セットする psmReservationUnitTime
	 */
	public void setPsmReservationUnitTime(Integer psmReservationUnitTime) {
		this.psmReservationUnitTime = psmReservationUnitTime;
	}

	/**
	 * @return psmReservationImpossibleOnTime
	 */
	@Column("psm_reservation_impossible_on_time")
	public Integer getPsmReservationImpossibleOnTime() {
		return psmReservationImpossibleOnTime;
	}

	/**
	 * @param psmReservationImpossibleOnTime セットする psmReservationImpossibleOnTime
	 */
	public void setPsmReservationImpossibleOnTime(
			Integer psmReservationImpossibleOnTime) {
		this.psmReservationImpossibleOnTime = psmReservationImpossibleOnTime;
	}

	/**
	 * @return psmAvailableReserveTerm
	 */
	@Column("psm_available_reserve_term")
	public Integer getPsmAvailableReserveTerm() {
		return psmAvailableReserveTerm;
	}

	/**
	 * @param psmAvailableReserveTerm セットする psmAvailableReserveTerm
	 */
	public void setPsmAvailableReserveTerm(Integer psmAvailableReserveTerm) {
		this.psmAvailableReserveTerm = psmAvailableReserveTerm;
	}

	/**
	 * レシート発行区分
	 * @return receiptKbn
	 */
	@Column("receipt_kbn")
	public String getReceiptKbn() {
		return receiptKbn;
	}

	/**
	 * @param receiptKbn 設定する receiptKbn
	 */
	public void setReceiptKbn(String receiptKbn) {
		this.receiptKbn = receiptKbn;
	}

	/**
	 * @return psmSimpleKyaDelGracePeriodKbn
	 */
	@Column("psm_simple_kya_del_grace_period_kbn")
	public  String getPsmSimpleKyaDelGracePeriodKbn() {
		return psmSimpleKyaDelGracePeriodKbn;
	}

	/**
	 * @param psmSimpleKyaDelGracePeriodKbn セットする psmSimpleKyaDelGracePeriodKbn
	 */
	public void setPsmSimpleKyaDelGracePeriodKbn(
			String psmSimpleKyaDelGracePeriodKbn) {
		this.psmSimpleKyaDelGracePeriodKbn = psmSimpleKyaDelGracePeriodKbn;
	}

	public boolean isPsmBarCodeReserve() {
		return psmBarCodeReserve;
	}

	public void setPsmBarCodeReserve(boolean psmBarCodeReserve) {
		this.psmBarCodeReserve = psmBarCodeReserve;
	}

	public boolean isPsmBarCodeAccount() {
		return psmBarCodeAccount;
	}

	public void setPsmBarCodeAccount(boolean psmBarCodeAccount) {
		this.psmBarCodeAccount = psmBarCodeAccount;
	}

	public boolean isPsmBarCodeStock() {
		return psmBarCodeStock;
	}

	public void setPsmBarCodeStock(boolean psmBarCodeStock) {
		this.psmBarCodeStock = psmBarCodeStock;
	}

	/**
	 * @param psmRaitenDouki セットする psmRaitenDouki
	 */
	public void setPsmRaitenDouki(boolean psmRaitenDouki) {
		this.psmRaitenDouki = psmRaitenDouki;
	}

	/**
	 * @return psmRaitenDouki
	 */
	public boolean isPsmRaitenDouki() {
		return psmRaitenDouki;
	}

	/**
	 * 割引税区分
	 * @return psmDiscountTaxKbn
	 */
	@Column("psm_discount_tax_kbn")
	public String getPsmDiscountTaxKbn() {
		return psmDiscountTaxKbn;
	}

	/**
	 * @param psmDiscountTaxKbn 設定する psmDiscountTaxKbn
	 */
	public void setPsmDiscountTaxKbn(String psmDiscountTaxKbn) {
		if(psmDiscountTaxKbn.equals("0")){
			this.dspPsmDiscountTaxKbn = true;
		}else{
			this.dspPsmDiscountTaxKbn = false;
		}
		this.psmDiscountTaxKbn = psmDiscountTaxKbn;
	}

	/**
	 * @return dspPsmDiscountTaxKbn
	 */
	public boolean isDspPsmDiscountTaxKbn() {
		return dspPsmDiscountTaxKbn;
	}

	/**
	 * @param dspPsmDiscountTaxKbn セットする dspPsmDiscountTaxKbn
	 */
	public void setDspPsmDiscountTaxKbn(boolean dspPsmDiscountTaxKbn) {
		this.dspPsmDiscountTaxKbn = dspPsmDiscountTaxKbn;
	}

	/**
	 * @return psmPointKmKbn
	 */
	@Column("psm_point_km_kbn")
	public boolean isPsmPointKmKbn() {
		return psmPointKmKbn;
	}

	/**
	 * @param psmPointKmKbn セットする psmPointKmKbn
	 */
	public void setPsmPointKmKbn(boolean psmPointKmKbn) {
		this.psmPointKmKbn = psmPointKmKbn;
	}

	/**
	 * @return psmCancelCountKbn
	 */
	@Column("psm_cancel_count_kbn")
	public String getPsmCancelCountKbn() {
		return psmCancelCountKbn;
	}

	/**
	 * @param psmCancelCountKbn セットする psmCancelCountKbn
	 */
	public void setPsmCancelCountKbn(String psmCancelCountKbn) {
		this.psmCancelCountKbn = psmCancelCountKbn;
	}

	/**
	 * @return psmAlertSeatFull
	 */
	public boolean isPsmAlertSeatFull() {
		return psmAlertSeatFull;
	}

	/**
	 * @param psmAlertSeatFull セットする psmAlertSeatFull
	 */
	public void setPsmAlertSeatFull(boolean psmAlertSeatFull) {
		this.psmAlertSeatFull = psmAlertSeatFull;
	}

	/**
	 * @return psmAlertStaffHoliday
	 */
	public boolean isPsmAlertStaffHoliday() {
		return psmAlertStaffHoliday;
	}

	/**
	 * @param psmAlertStaffHoliday セットする psmAlertStaffHoliday
	 */
	public void setPsmAlertStaffHoliday(boolean psmAlertStaffHoliday) {
		this.psmAlertStaffHoliday = psmAlertStaffHoliday;
	}

	/**
	 * @return psmAlertStaffTime
	 */
	public boolean isPsmAlertStaffTime() {
		return psmAlertStaffTime;
	}

	/**
	 * @param psmAlertStaffTime セットする psmAlertStaffTime
	 */
	public void setPsmAlertStaffTime(boolean psmAlertStaffTime) {
		this.psmAlertStaffTime = psmAlertStaffTime;
	}

	/**
	 * @return psmAlertStaffGoods
	 */
	public boolean isPsmAlertStaffGoods() {
		return psmAlertStaffGoods;
	}

	/**
	 * @param psmAlertStaffGoods セットする psmAlertStaffGoods
	 */
	public void setPsmAlertStaffGoods(boolean psmAlertStaffGoods) {
		this.psmAlertStaffGoods = psmAlertStaffGoods;
	}

	/**
	 * @return psmAlertMaxEquipment
	 */
	public boolean isPsmAlertMaxEquipment() {
		return psmAlertMaxEquipment;
	}

	/**
	 * @param psmAlertMaxEquipment セットする psmAlertMaxEquipment
	 */
	public void setPsmAlertMaxEquipment(boolean psmAlertMaxEquipment) {
		this.psmAlertMaxEquipment = psmAlertMaxEquipment;
	}

	/**
	 * @param psmKaiinRecruitKbn セットする psmKaiinRecruitKbn
	 */
	public void setPsmKaiinRecruitKbn(boolean psmKaiinRecruitKbn) {
		this.psmKaiinRecruitKbn = psmKaiinRecruitKbn;
	}

	/**
	 * @return psmReceiptTanto
	 */
	@Column("psm_receipt_tanto")
	public boolean isPsmReceiptTanto() {
		return psmReceiptTanto;
	}

	/**
	 * @param psmReceiptTanto セットする psmReceiptTanto
	 */
	public void setPsmReceiptTanto(boolean psmReceiptTanto) {
		this.psmReceiptTanto = psmReceiptTanto;
	}

	/**
	 * @return psmReceiptRegTanto
	 */
	@Column("psm_receipt_reg_tanto")
	public boolean isPsmReceiptRegTanto() {
		return psmReceiptRegTanto;
	}

	/**
	 * @param psmReceiptRegTanto セットする psmReceiptRegTanto
	 */
	public void setPsmReceiptRegTanto(boolean psmReceiptRegTanto) {
		this.psmReceiptRegTanto = psmReceiptRegTanto;
	}

	/**
	 * @return reservationViewKbn
	 */
	public String getReservationViewKbn() {
		return reservationViewKbn;
	}

	/**
	 * @param reservationViewKbn セットする reservationViewKbn
	 */
	public void setReservationViewKbn(String reservationViewKbn) {
		this.reservationViewKbn = reservationViewKbn;
	}

	/**
	 * @return reserveViewRatio
	 */
	public double getReserveViewRatio() {
		return reserveViewRatio;
	}

	/**
	 * @param reserveViewRatio セットする reserveViewRatio
	 */
	public void setReserveViewRatio(double reserveViewRatio) {
		this.reserveViewRatio = reserveViewRatio;
	}

	/**
	 * @return preliminaryDays
	 */
	public Integer getPreliminaryDays() {
		return preliminaryDays;
	}

	/**
	 * @param preliminaryDays セットする preliminaryDays
	 */
	public void setPreliminaryDays(Integer preliminaryDays) {
		this.preliminaryDays = preliminaryDays;
	}

	/**
	 * @return ticketsMaxGoodsId
	 */
	public String getTicketsMaxGoodsId() {
		return ticketsMaxGoodsId;
	}

	/**
	 * @param ticketsMaxGoodsId セットする ticketsMaxGoodsId
	 */
	public void setTicketsMaxGoodsId(String ticketsMaxGoodsId) {
		this.ticketsMaxGoodsId = ticketsMaxGoodsId;
	}

	/**
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return psmReceiptOutputType
	 */
	public String getPsmReceiptOutputType() {
		return psmReceiptOutputType;
	}

	/**
	 * @param psmReceiptOutputType セットする psmReceiptOutputType
	 */
	public void setPsmReceiptOutputType(String psmReceiptOutputType) {
		this.psmReceiptOutputType = psmReceiptOutputType;
	}

	/**
	 * @return psmReceiptNameKbn
	 */
	public String getPsmReceiptNameKbn() {
		return psmReceiptNameKbn;
	}

	/**
	 * @param psmReceiptNameKbn セットする psmReceiptNameKbn
	 */
	public void setPsmReceiptNameKbn(String psmReceiptNameKbn) {
		this.psmReceiptNameKbn = psmReceiptNameKbn;
	}

	/**
	 *
	 * @return
	 */
	@Column("psm_live_members_qr_Kbn")
	public boolean isPsmLiveMembersQrKbn() {
		return psmLiveMembersQrKbn;
	}

	/**
	 *
	 * @param psmLiveMembersQrKbn
	 */
	public void setPsmLiveMembersQrKbn(boolean psmLiveMembersQrKbn) {
		this.psmLiveMembersQrKbn = psmLiveMembersQrKbn;
	}

	/**
	 * @return psmPointDenominationFlag
	 */
	@Column("psm_point_denomination_flag")
	public boolean isPsmPointDenominationFlag() {
		return psmPointDenominationFlag;
	}

	/**
	 * @param psmPointDenominationFlag セットする psmPointDenominationFlag
	 */
	public void setPsmPointDenominationFlag(boolean psmPointDenominationFlag) {
		this.psmPointDenominationFlag = psmPointDenominationFlag;
	}

	/**
	 * @return psmPointCreateCashPercent
	 */
	@Column("psm_point_create_cash_percent")
	public Integer getPsmPointCreateCashPercent() {
		return psmPointCreateCashPercent;
	}

	/**
	 * @param psmPointCreateCashPercent セットする psmPointCreateCashPercent
	 */
	public void setPsmPointCreateCashPercent(Integer psmPointCreateCashPercent) {
		this.psmPointCreateCashPercent = psmPointCreateCashPercent;
	}

	/**
	 * @return psmPointCreateCreditPercent
	 */
	@Column("psm_point_create_credit_percent")
	public Integer getPsmPointCreateCreditPercent() {
		return psmPointCreateCreditPercent;
	}

	/**
	 * @param psmPointCreateCreditPercent セットする psmPointCreateCreditPercent
	 */
	public void setPsmPointCreateCreditPercent(Integer psmPointCreateCreditPercent) {
		this.psmPointCreateCreditPercent = psmPointCreateCreditPercent;
	}

	/**
	 * @return psmPointCreateTicketPercent
	 */
	@Column("psm_point_create_ticket_percent")
	public Integer getPsmPointCreateTicketPercent() {
		return psmPointCreateTicketPercent;
	}

	/**
	 * @param psmPointCreateTicketPercent セットする psmPointCreateTicketPercent
	 */
	public void setPsmPointCreateTicketPercent(Integer psmPointCreateTicketPercent) {
		this.psmPointCreateTicketPercent = psmPointCreateTicketPercent;
	}

	/**
	 * @return psmPointCreatePointPercent
	 */
	@Column("psm_point_create_point_percent")
	public Integer getPsmPointCreatePointPercent() {
		return psmPointCreatePointPercent;
	}

	/**
	 * @param psmPointCreatePointPercent セットする psmPointCreatePointPercent
	 */
	public void setPsmPointCreatePointPercent(Integer psmPointCreatePointPercent) {
		this.psmPointCreatePointPercent = psmPointCreatePointPercent;
	}

	/**
	 * @return psmPointCreateReceivablePercent
	 */
	@Column("psm_point_create_receivable_percent")
	public Integer getPsmPointCreateReceivablePercent() {
		return psmPointCreateReceivablePercent;
	}

	/**
	 * @param psmPointCreateReceivablePercent セットする psmPointCreateReceivablePercent
	 */
	public void setPsmPointCreateReceivablePercent(Integer psmPointCreateReceivablePercent) {
		this.psmPointCreateReceivablePercent = psmPointCreateReceivablePercent;
	}

	/**
	 * @return psmPointCreateCashPrice
	 */
	@Column("psm_point_create_cash_price")
	public Integer getPsmPointCreateCashPrice() {
		return psmPointCreateCashPrice;
	}

	/**
	 * @param psmPointCreateCashPrice セットする psmPointCreateCashPrice
	 */
	public void setPsmPointCreateCashPrice(Integer psmPointCreateCashPrice) {
		this.psmPointCreateCashPrice = psmPointCreateCashPrice;
	}

	/**
	 * @return psmPointCreateCreditPrice
	 */
	@Column("psm_point_create_credit_price")
	public Integer getPsmPointCreateCreditPrice() {
		return psmPointCreateCreditPrice;
	}

	/**
	 * @param psmPointCreateCreditPrice セットする psmPointCreateCreditPrice
	 */
	public void setPsmPointCreateCreditPrice(Integer psmPointCreateCreditPrice) {
		this.psmPointCreateCreditPrice = psmPointCreateCreditPrice;
	}

	/**
	 * @return psmPointCreateTicketPrice
	 */
	@Column("psm_point_create_ticket_price")
	public Integer getPsmPointCreateTicketPrice() {
		return psmPointCreateTicketPrice;
	}

	/**
	 * @param psmPointCreateTicketPrice セットする psmPointCreateTicketPrice
	 */
	public void setPsmPointCreateTicketPrice(Integer psmPointCreateTicketPrice) {
		this.psmPointCreateTicketPrice = psmPointCreateTicketPrice;
	}

	/**
	 * @return psmPointCreatePointPrice
	 */
	@Column("psm_point_create_point_price")
	public Integer getPsmPointCreatePointPrice() {
		return psmPointCreatePointPrice;
	}

	/**
	 * @param psmPointCreatePointPrice セットする psmPointCreatePointPrice
	 */
	public void setPsmPointCreatePointPrice(Integer psmPointCreatePointPrice) {
		this.psmPointCreatePointPrice = psmPointCreatePointPrice;
	}

	/**
	 * @return psmPointCreateReceivablePrice
	 */
	@Column("psm_point_create_receivable_price")
	public Integer getPsmPointCreateReceivablePrice() {
		return psmPointCreateReceivablePrice;
	}

	/**
	 * @param psmPointCreateReceivablePrice セットする psmPointCreateReceivablePrice
	 */
	public void setPsmPointCreateReceivablePrice(Integer psmPointCreateReceivablePrice) {
		this.psmPointCreateReceivablePrice = psmPointCreateReceivablePrice;
	}

	/**
	 * @return psmAddPointBtnViewFlag
	 */
	@Column("psm_add_point_btn_view_flag")
	public boolean isPsmAddPointBtnViewFlag() {
		return psmAddPointBtnViewFlag;
	}

	/**
	 * @param psmAddPointBtnViewFlag セットする psmAddPointBtnViewFlag
	 */
	public void setPsmAddPointBtnViewFlag(boolean psmAddPointBtnViewFlag) {
		this.psmAddPointBtnViewFlag = psmAddPointBtnViewFlag;
	}

	@Column("is_tax_included")
	public boolean isTaxIncluded() {
		return isTaxIncluded;
	}

	public void setTaxIncluded(boolean isTaxIncluded) {
		this.isTaxIncluded = isTaxIncluded;
	}



}
