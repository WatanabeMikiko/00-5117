package jp.co.groony.hm.web.hmma.hmma017;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * チャージチケット履歴画面表示用 チケット履歴情報
 * @author t.kitagawa
 */
public class SalesChargeTicketHistoryDto implements Serializable, Comparable<SalesChargeTicketHistoryDto> {
	/** シリアル化バージョンＩＤ */
	private static final long serialVersionUID = 7085285110038720011L;

	/** 会社コード */
	private final Integer companyCd;

	/** 店舗コード */
	private final Integer officeCd;

	/** 端末ＩＤ */
	private final String termId;

	/** レシート番号 */
	private final Integer salesNo;

	/** 登録日付 */
	private final Timestamp regDate;


	/** 店舗グループ区分 */
	private String tenpoGroupKbn;

	/** 店舗グループ番号 */
	private Integer tenpoGroupNo;

	/** 実日 */
	private Timestamp salSalesDate;

	/** 営業日 */
	private Date openDate;

	/** 店舗名 */
	private String officeName;

	/** 担当者性別 */
	private String sexType;

	/** 担当者名 */
	private String staffName;

	/** チケット状況区分 */
	private Integer salesTicketsKbn;

	/** 利用額 */
	private Integer usedPrice;

	/** 購入金額 */
	private Integer purchasePrice;

	/** 利用可能金額 */
	private Integer chargedPrice;

	/** 利用可能金額累積 */
	private Integer availablePrice;

	/** マイナス会計フラグ */
	private Boolean minusSalesFlg;

	/** 初回購入フラグ */
	private Boolean firstSalesFlg;

	/**
	 * チャージチケットの履歴情報を初期化する
	 */
	SalesChargeTicketHistoryDto(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Timestamp regDate) {
		this.companyCd = companyCd;
		this.officeCd = officeCd;
		this.termId = termId;
		this.salesNo = salesNo;
		this.regDate = regDate;
		this.salesTicketsKbn = 0;
		this.minusSalesFlg = false;
		this.firstSalesFlg = false;
	}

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
	 * レシート番号を取得する
	 * @return レシート番号
	 */
	public Integer getSalesNo() {return salesNo;}

	/**
	 * 登録日付を取得する
	 * @return 登録日付
	 */
	public Timestamp getRegDate() {return regDate;}



	/**
	 * 実日を設定する
	 * @param salSalesDate 実日
	 */
	public void setSalSalesDate(Timestamp salSalesDate) {this.salSalesDate = salSalesDate;}

	/**
	 * 実日を取得する
	 * @return 実日
	 */
	public Timestamp getSalSalesDate() {return salSalesDate;}

	/**
	 * 営業日を設定する
	 * @param openDate 営業日
	 */
	public void setOpenDate(Date openDate) {this.openDate = openDate;}

	/**
	 * 営業日を取得する
	 * @return 営業日
	 */
	public Date getOpenDate() {return openDate;}

	/**
	 * 店舗名を設定する
	 * @param officeName 店舗名
	 */
	public void setOfficeName(String officeName) {this.officeName = officeName;}

	/**
	 * 店舗名を取得する
	 * @return 店舗名
	 */
	public String getOfficeName() {return officeName;}

	/**
	 * 担当者性別を設定する
	 * @param sexType 担当者性別
	 */
	public void setSexType(String sexType) {this.sexType = sexType;}

	/**
	 * 担当者性別を取得する
	 * @return 担当者性別
	 */
	public String getSexType() {return sexType;}

	/**
	 * 担当者名を設定する
	 * @param staffName 担当者名
	 */
	public void setStaffName(String staffName) {this.staffName = staffName;}

	/**
	 * 担当者名を取得する
	 * @return 担当者名
	 */
	public String getStaffName() {return staffName;}

	/**
	 * チケット状況区分を設定する
	 * @param salesTicketsKbn チケット状況区分（null の場合は０(=購入)とみなす）
	 */
	public void setSalesTicketsKbn(Integer salesTicketsKbn) {if (salesTicketsKbn != null) this.salesTicketsKbn = salesTicketsKbn;}

	/**
	 * チケット状況区分を取得する
	 * @return チケット状況区分
	 */
	public Integer getSalesTicketsKbn() {return salesTicketsKbn;}

	/**
	 * 利用額を設定する
	 * @param usedPrice 利用額
	 */
	public void setUsedPrice(Integer usedPrice) {this.usedPrice = usedPrice;}

	/**
	 * 利用額を取得する
	 * @return 利用額
	 */
	public Integer getUsedPrice() {return usedPrice;}

	/**
	 * 購入金額を設定する
	 * @param purchasePrice 購入金額
	 */
	public void setPurchasePrice(Integer purchasePrice) {this.purchasePrice = purchasePrice;}

	/**
	 * 購入金額を取得する
	 * @return 購入金額
	 */
	public Integer getPurchasePrice() {return purchasePrice;}

	/**
	 * 利用可能金額を設定する
	 * @param chargedPrice 利用可能金額
	 */
	public void setChargedPrice(Integer chargedPrice) {this.chargedPrice = chargedPrice;}

	/**
	 * 利用可能金額を取得する
	 * @return 利用可能金額
	 */
	public Integer getChargedPrice() {return chargedPrice;}

	/**
	 * 利用可能額累積を設定する
	 * @param availablePrice 利用可能額累積
	 */
	public void setAvailablePrice(Integer availablePrice) {this.availablePrice = availablePrice;}

	/**
	 * 利用可能額累積を取得する
	 * @return 利用可能額累積
	 */
	public Integer getAvailablePrice() {return availablePrice;}

	/**
	 * マイナス会計フラグを設定する
	 * @param minusSalesFlg マイナス会計フラグ（null の場合は fasle とみなす）
	 */
	public void setMinusSalesFlg(Boolean minusSalesFlg) {if (minusSalesFlg != null) this.minusSalesFlg = minusSalesFlg;}

	/**
	 * マイナス会計フラグを取得する
	 * @return マイナス会計フラグ
	 */
	public Boolean isMinusSalesFlg() {return minusSalesFlg;}

	/**
	 * 初回購入フラグを設定する
	 * @param firstSalesFlg 初回購入フラグ
	 */
	public void setFirstSalesFlg(Boolean firstSalesFlg) {this.firstSalesFlg = firstSalesFlg;}

	/**
	 * 初回購入フラグを取得する
	 * @return 初回購入フラグ
	 */
	public Boolean isFirstSalesFlg() {return firstSalesFlg;}

	/**
	 * 店舗グループ区分を設定する
	 * @param tenpoGroupKbn 店舗グループ区分
	 */
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
	}

	/**
	 * 店舗グループ区分を取得する
	 * @return 店舗グループ区分
	 */
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}

	/**
	 * 店舗グループ番号を設定する
	 * @param tenpoGroupNo 店舗グループ番号
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * 店舗グループ番号を取得する
	 * @return 店舗グループ番号
	 */
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * Comparable インターフェースの実装メソッド
	 * 履歴情報の一覧をソートするために使用する
	 */
	public int compareTo(SalesChargeTicketHistoryDto o) {
		if (this.getRegDate().equals(o.getRegDate())) return -1 * this.getSalesNo().compareTo(o.getSalesNo());
		return -1 * this.getRegDate().compareTo(o.getRegDate());
	}
}
