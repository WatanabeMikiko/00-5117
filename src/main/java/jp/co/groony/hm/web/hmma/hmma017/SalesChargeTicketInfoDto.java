package jp.co.groony.hm.web.hmma.hmma017;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.SalesChargeTicketsHistoryCommonInterface;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;
import jp.co.groony.hm.dto.SalesDto;

/**
 * チャージチケット履歴画面表示用 チケット基本情報
 * @author t.kitagawa
 */
public class SalesChargeTicketInfoDto implements Serializable {
	/** シリアル化バージョンＩＤ */
	private static final long serialVersionUID = 7085285110038720011L;

	/* ---------- キー情報 ---------- */
	/** 会社コード */
	private final Integer companyCd;

	/** 店舗コード */
	private final Integer officeCd;

	/** 端末ＩＤ */
	private final String termId;

	/** 販売済みチャージチケット番号 */
	private final Integer salesChargeTicketsNo;

	/** 会員番号 */
	private final String kaiinNo;

	/** 登録ユーザー */
	private final String regUser;

	/** 登録日付 */
	private final Timestamp regDate;

	/* ---------- チャージチケット基本情報 ---------- */
	/** チャージチケットＩＤ */
	private String ticketsNoRemarks;

	/** チャージチケット名 */
	private String ticketName;

	/** 有効期限 */
	private Timestamp limitDate;

	/** 利用可能金額累計 */
	private Integer totalAvailablePrice;

	/** 購入金額累計 */
	private Integer totalUsedPrice;

	/** 現在の利用可能金額 */
	private Integer servicesRemainder;

	/** チャージ回数 */
	private Integer chargeCount;

	/** 切替チャージチケット名（切替区分0：切替後名称、切替区分1：切替前名称） */
	private String changeGoodsName;

	/** チケット状況区分（購入：null、解約：1、返品：2、切替：3、購入済み：4、インポート：5） */
	private Integer salesCancelTicketsKbn;

	/** 切替区分（切替前：0、切替先：1） */
	private String changeSalesKbn;

	/* ---------- 直近の取引情報 ---------- */
	/** 直近のチャージチケット利用店舗コード */
	private Integer latestOfficeCd;

	/** 直近のチャージチケット利用端末ＩＤ */
	private String latestTermId;

	/** 直近のチャージチケット利用レシート番号 */
	private Integer latestSalesNo;

	/** 直近のチャージチケット利用営業日付 */
	private Timestamp latestSalesDate;

	/** 直近のチャージチケット利用チケット状況区分 */
	private Integer latestSalesTicketsKbn;

	/** 直近のチャージチケット利用マイナス会計フラグ */
	private Boolean latestMinusSalesFlg;

	/** 直近のチャージチケット履歴 */
	private SalesChargeTicketsHistoryCommonInterface latestHistory;

	/* ---------- 履歴情報 ---------- */
	/** チケット履歴情報の一覧 */
	private List<SalesChargeTicketHistoryDto> historyItems;

	/**
	 * チャージチケットの基本情報を初期化する
	 * 会社コード・店舗コード・端末ＩＤ・会員番号・販売済みチャージチケット番号は変更不能情報として利用するため、コンストラクタで設定する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 */
	SalesChargeTicketInfoDto(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo, String regUser, Timestamp regDate) {
		this.companyCd = companyCd;
		this.officeCd = officeCd;
		this.termId = termId;
		this.kaiinNo = kaiinNo;
		this.salesChargeTicketsNo = salesChargeTicketsNo;
		this.regUser = regUser;
		this.regDate = regDate;
		this.latestMinusSalesFlg = false;
		this.latestSalesTicketsKbn = 0;
		return;
	}

	/* ---------- キー情報 ---------- */
	/**
	 * 会社コードを取得する
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {return companyCd;}

	/**
	 * 店舗コードを取得する
	 * @return 店舗コード
	 */
	public Integer getOfficeCd() {return officeCd;}

	/**
	 * 端末ＩＤを取得する
	 * @return 端末ＩＤ
	 */
	public String getTermId() {return termId;}

	/**
	 * 会員番号を取得する
	 * @return 会員番号
	 */
	public String getKaiinNo() {return kaiinNo;}

	/**
	 * 販売済みチャージチケット番号を取得する
	 * @return 販売済みチャージチケット番号
	 */
	public Integer getSalesChargeTicketsNo() {return salesChargeTicketsNo;}

	/* ---------- チャージチケット基本情報 ---------- */
	/**
	 * チャージチケットＩＤを設定する
	 * @param ticketsNoRemarks チャージチケットＩＤ
	 */
	public void setTicketsNoRemarks(String ticketsNoRemarks) {this.ticketsNoRemarks = ticketsNoRemarks;}

	/**
	 * チャージチケットＩＤを取得する
	 * @return チャージチケットＩＤ
	 */
	public String getTicketsNoRemarks() {return ticketsNoRemarks;}

	/**
	 * チャージチケット名を設定する
	 * @param ticketName チャージチケット名
	 */
	public void setTicketName(String ticketName) {this.ticketName = ticketName;}

	/**
	 * チャージチケット名を取得する
	 * @return チャージチケット名
	 */
	public String getTicketName() {return ticketName;}

	/**
	 * 有効期限を設定する
	 * @param limitDate 有効期限
	 */
	public void setLimitDate(Timestamp limitDate) {this.limitDate = limitDate;}

	/**
	 * 有効期限を取得する
	 * @return 有効期限
	 */
	public Timestamp getLimitDate() {return limitDate;}

	/**
	 * 利用可能金額累計を設定する
	 * @param totalAvailablePrice 利用可能金額
	 */
	public void setTotalAvailablePrice(Integer totalAvailablePrice) {this.totalAvailablePrice = totalAvailablePrice;}

	/**
	 * 利用可能金額累計を取得する
	 * @return 利用可能金額累計
	 */
	public Integer getTotalAvailablePrice() {return totalAvailablePrice;}

	/**
	 * 購入金額累計を設定する
	 * @param totalUsedPrice 購入金額累計
	 */
	public void setTotalUsedPrice(Integer totalUsedPrice) {this.totalUsedPrice = totalUsedPrice;}

	/**
	 * 購入金額累計を取得する
	 * @return 購入金額累計
	 */
	public Integer getTotalUsedPrice() {return totalUsedPrice;}

	/**
	 * 現在の利用可能金額を設定する
	 * @param servicesRemainder 現在の利用可能金額
	 */
	public void setServicesRemainder(Integer servicesRemainder) {this.servicesRemainder = servicesRemainder;}

	/**
	 * 現在の利用可能金額を取得する
	 * @return 現在の利用可能金額
	 */
	public Integer getServicesRemainder() {return servicesRemainder;}

	/**
	 * チャージ回数を設定する
	 * @param chargeCount チャージ回数
	 */
	public void setChargeCount(Integer chargeCount) {this.chargeCount = chargeCount;}

	/**
	 * チャージ回数を取得する
	 * @return チャージ回数
	 */
	public Integer getChargeCount() {return chargeCount;}

	/**
	 * 切替チャージチケット名を設定する
	 * @param changeGoodsName 切替チャージチケット名
	 */
	public void setChangeGoodsName(String changeGoodsName) {this.changeGoodsName = changeGoodsName;}

	/**
	 * 切替チャージチケット名を取得する
	 * @return 切替チャージチケット名
	 */
	public String getChangeGoodsName() {return changeGoodsName;}

	/**
	 * チケット状況区分を設定する
	 * @param salesCancelTicketsKbn チケット状況区分
	 */
	public void setSalesCancelTicketsKbn(Integer salesCancelTicketsKbn) {this.salesCancelTicketsKbn = salesCancelTicketsKbn;}

	/**
	 * チケット状況区分を取得する
	 * @return チケット状況区分
	 */
	public Integer getSalesCancelTicketsKbn() {return salesCancelTicketsKbn;}

	/**
	 * 切替区分を設定する
	 * @param changeSalesKbn 切替区分
	 */
	public void setChangeSalesKbn(String changeSalesKbn) {this.changeSalesKbn = changeSalesKbn;}

	/**
	 * 切替区分を取得する
	 * @return 切替区分
	 */
	public String getChangeSalesKbn() {return changeSalesKbn;}

	/* ---------- 直近の取引情報 ---------- */
	/**
	 * 直近のチャージチケット利用店舗コードを設定する
	 * @param latestOfficeCd 直近のチャージチケット利用店舗コード
	 */
	public void setLatestOfficeCd(Integer latestOfficeCd) {this.latestOfficeCd = latestOfficeCd;}

	/**
	 * 直近のチャージチケット利用店舗コードを取得する
	 * @return 直近のチャージチケット利用店舗コード
	 */
	public Integer getLatestOfficeCd() {return latestOfficeCd;}

	/**
	 * 直近のチャージチケット利用端末ＩＤを設定する
	 * @param latestTermId 直近のチャージチケット利用端末ＩＤ
	 */
	public void setLatestTermId(String latestTermId) {this.latestTermId = latestTermId;}

	/**
	 * 直近のチャージチケット利用端末ＩＤを取得する
	 * @return 直近のチャージチケット利用端末ＩＤ
	 */
	public String getLatestTermId() {return latestTermId;}

	/**
	 * 直近のチャージチケット利用レシート番号を設定する
	 * @param latestSalesNo 直近のチャージチケット利用レシート番号
	 */
	public void setLatestSalesNo(Integer latestSalesNo) {this.latestSalesNo = latestSalesNo;}

	/**
	 * 直近のチャージチケット利用レシート番号を取得する
	 * @return 直近のチャージチケット利用レシート番号
	 */
	public Integer getLatestSalesNo() {return latestSalesNo;}

	/**
	 * 直近のチャージチケット利用営業日付を設定する
	 * @param latestSalesDate 直近のチャージチケット利用営業日付
	 */
	public void setLatestSalesDate(Timestamp latestSalesDate) {this.latestSalesDate = latestSalesDate;}

	/**
	 * 直近のチャージチケット利用営業日付を取得する
	 * @return 直近のチャージチケット利用営業日付
	 */
	public Timestamp getLatestSalesDate() {return (latestSalesDate != null) ? latestSalesDate : regDate;}

	/**
	 * 直近のチャージチケット利用チケット状況区分を設定する
	 * @param latestCancelTicketsKbn 直近のチャージチケット利用チケット状況区分（null の場合は０(=購入)とみなす）
	 */
	public void setLatestSalesTicketsKbn(Integer latestSalesTicketsKbn) {if (latestSalesTicketsKbn != null) this.latestSalesTicketsKbn = latestSalesTicketsKbn;}

	/**
	 * 直近のチャージチケット利用チケット状況区分を取得する
	 * @return 直近のチャージチケット利用チケット状況区分
	 */
	public Integer getLatestSalesTicketsKbn() {return latestSalesTicketsKbn;}

	/**
	 * 直近のチャージチケット利用マイナス会計フラグを設定する
	 * @param latestMinusSalesFlg 直近のチャージチケット利用マイナス会計フラグ（null の場合は fasle とみなす）
	 */
	public void setLatestMinusSalesFlg(Boolean latestMinusSalesFlg) {if (latestMinusSalesFlg != null) this.latestMinusSalesFlg = latestMinusSalesFlg;}

	/**
	 * 直近のチャージチケット利用マイナス会計フラグを取得する
	 * @return 直近のチャージチケット利用マイナス会計フラグ
	 */
	public Boolean getLatestMinusSalesFlg() {return latestMinusSalesFlg;}


	/**
	 * 直近の履歴情報と売上情報から以下の項目を取得する
	 * ・店舗コード
	 * ・端末ＩＤ
	 * ・レシート番号
	 * ・営業日
	 * ・チケット状況区分
	 * ・マイナス会計フラグ
	 * @param latestHistory 直近の履歴情報
	 * @param latestSalesInfo 直近の売上情報
	 */
	void setLatestInfo(SalesChargeTicketsHistoryCommonInterface latestHistory, SalesDto latestSalesInfo) {
		this.latestHistory = latestHistory;
		if (latestHistory != null) {
			this.setLatestOfficeCd(latestHistory.getOfficeCd());
			this.setLatestTermId(latestHistory.getTermId());
			this.setLatestSalesNo(latestHistory.getSalesNo());
		}

		if (latestSalesInfo != null) {
			this.setLatestSalesDate(latestSalesInfo.getSalSalesDate());
			this.setLatestSalesTicketsKbn(latestSalesInfo.getSalesTicketsKbn());
			this.setLatestMinusSalesFlg(latestSalesInfo.getMinusSalesFlg());
		} else {
			if ("bSysUser".equals(latestHistory.getRegUser())) this.setLatestSalesTicketsKbn(5);
			else this.setLatestSalesTicketsKbn(4);
			this.setLatestMinusSalesFlg(false);
			this.setLatestSalesDate(latestHistory.getRegDate());
		}
		return;
	}

	/* ---------- 履歴情報 ---------- */
	/**
	 * チケット履歴情報の一覧を設定する
	 * @param histories チケット履歴情報の一覧
	 */
	public void setHistoryItems(List<SalesChargeTicketHistoryDto> historyItems) {
		this.historyItems = historyItems;
	}

	/**
	 * チケット履歴情報の一覧を取得する
	 * @return チケット履歴情報の一覧
	 */
	public List<SalesChargeTicketHistoryDto> getHistoryItems() {
		return this.historyItems;
	}

	/* ---------- 取引項目表示判断用メソッド ---------- */
	/**
	 * 取引項目「購入」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「購入」と表示する
	 */
	public boolean isSales() {
		boolean result = true;
		result &= !isMinusSales();                                              // マイナス会計ではないこと
		result &= (this.latestSalesTicketsKbn == 0);                            // 直近のチケット状況区分が「０：購入」であること
		result &= (this.latestHistory instanceof SalesChargeTicketsHistoryDto); // 直近の履歴が sales_charge_tickets_history に登録されていること
		result &= (this.chargeCount == 1);                                      // チャージ回数が「１：初回」であること
		return result;
	}

	/**
	 * 取引項目「追加チャージ」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「追加チャージ」と表示する
	 */
	public boolean isCharge() {
		boolean result = true;
		result &= !isMinusSales();                                              // マイナス会計ではないこと
		result &= (this.latestSalesTicketsKbn == 0);                            // 直近のチケット状況区分が「０：購入」であること
		result &= (this.latestHistory instanceof SalesChargeTicketsHistoryDto); // 直近の履歴が sales_charge_tickets_history に登録されていること
		result &= (this.chargeCount > 1);                                       // チャージ回数が「１」より大きいこと
		return result;
	}

	/**
	 * 取引項目「チャージ利用」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「チャージ利用」と表示する
	 */
	public boolean isUse() {
		boolean result = true;
		result &= !isMinusSales();                                                  // マイナス会計ではないこと
		result &= (this.latestSalesTicketsKbn == 0);                                // 直近のチケット状況区分が「０：購入」であること
		result &= (this.latestHistory instanceof SalesChargeTicketsUsedHistoryDto); // 直近の履歴が sales_charge_tickets_used_history に登録されていること
		return result;
	}

	/**
	 * 取引項目「解約」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「解約」と表示する
	 */
	public boolean isCancel() {return (this.latestSalesTicketsKbn == 1);}

	/**
	 * 取引項目「返品」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「返品」と表示する
	 */
	public boolean isReturnTicket() {return (this.latestSalesTicketsKbn == 2 && this.latestHistory instanceof SalesChargeTicketsHistoryDto);}

	/**
	 * 取引項目「チャージ返金」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「チャージ返金」と表示する
	 */
	public boolean isReturnService() {return (this.latestSalesTicketsKbn == 2 && this.latestHistory instanceof SalesChargeTicketsUsedHistoryDto);}

	/**
	 * 取引項目「切替」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「切替」と表示する
	 */
	public boolean isChange() {return (this.latestSalesTicketsKbn == 3);}

	/**
	 * 取引項目「購入済み」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「購入済み」と表示する
	 */
	public boolean isSold() {return ((this.latestHistory == null && !"bSysUser".equals(this.regUser)) || (this.latestSalesTicketsKbn == 4));}

	/**
	 * 取引項目「インポート」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「インポート」と表示する
	 */
	public boolean isImport() {return ((this.latestHistory == null && "bSysUser".equals(this.regUser)) || (this.latestSalesTicketsKbn == 5));}

	/**
	 * 取引項目「マイナス会計」を表示可能かどうかを判断する
	 * @return true の場合、取引項目に「マイナス会計」と表示する
	 */
	public boolean isMinusSales() {return this.latestMinusSalesFlg;}
}
