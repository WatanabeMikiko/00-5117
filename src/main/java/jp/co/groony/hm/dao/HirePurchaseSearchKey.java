package jp.co.groony.hm.dao;

import java.io.Serializable;

/**
 * 分割払TBL、売掛金支払履歴TBL 検索キー
 * @author css m.fujiwara
 * @since 2014.06.17
 *
 */
public class HirePurchaseSearchKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6849144944287800270L;

	/**
	 * 会社コード
	 */
	private Integer schCompanyCd;
	/**
	 * 売掛出力対象期間From（検索キー）
	 */
	private String schReceivableDateFrom;

	/**
	 * 売掛出力対象期間To（検索キー）
	 */
	private String schReceivableDateTo;
	/**
	 * 顧客名（検索キー）
	 */
	private String schKyaName;
	/**
	 * 頭文字（検索キー）
	 */
	private String schKyaKashira;
	/**
	 * 担当コード（検索キー）
	 */
	private String schSalesTantouCd;
	/**
	 * 商品ID（検索キー）
	 */
	private String schGoodsId;
	/**
	 * 売上店舗コード（検索キー）
	 */
	private Integer schOfficeCd;

	/**
	 * 売上担当者名（検索キー）
	 */
	private String schRegTantouCd;

	/**
	 * 入金日From（検索キー）
	 */
	private String schPaidDateFrom;

	/**
	 * 入金日To（検索キー）
	 */
	private String schPaidDateTo;

	/**
	 * 返品を除く
	 */
	private boolean schReturnExclude;

	/**
	 * 解約を除く
	 */
	private boolean schCancelExclude;

	/**
	 * ログインユーザーＩＤ
	 */
	private String haUserId;

	/**
	 * 限定検索設定
	 */
	private boolean limitedDisplayKokyaku1;

	/**
	 * ダミー入金を除く
	 */
	private boolean schDummyExclude;

	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}

	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}

	public void setSchReceivableDateFrom(String schReceivableDateFrom) {
		this.schReceivableDateFrom = schReceivableDateFrom;
	}

	public String getSchReceivableDateFrom() {
		return schReceivableDateFrom;
	}

	public void setSchReceivableDateTo(String schReceivableDateTo) {
		this.schReceivableDateTo = schReceivableDateTo;
	}

	public String getSchReceivableDateTo() {
		return schReceivableDateTo;
	}

	public void setSchKyaName(String schKyaName) {
		this.schKyaName = schKyaName;
	}

	public String getSchKyaName() {
		return schKyaName;
	}

	public void setSchKyaKashira(String schKyaKashira) {
		this.schKyaKashira = schKyaKashira;
	}

	public String getSchKyaKashira() {
		return schKyaKashira;
	}

	public void setSchSalesTantouCd(String schSalesTantouCd) {
		this.schSalesTantouCd = schSalesTantouCd;
	}

	public String getSchSalesTantouCd() {
		return schSalesTantouCd;
	}

	public void setSchGoodsId(String schGoodsId) {
		this.schGoodsId = schGoodsId;
	}

	public String getSchGoodsId() {
		return schGoodsId;
	}

	public void setSchOfficeCd(Integer schOfficeCd) {
		this.schOfficeCd = schOfficeCd;
	}

	public Integer getSchOfficeCd() {
		return schOfficeCd;
	}

	public void setSchRegTantouCd(String schRegTantouCd) {
		this.schRegTantouCd = schRegTantouCd;
	}

	public String getSchRegTantouCd() {
		return schRegTantouCd;
	}

	/**
	 * @return schPaidDateFrom
	 */
	public String getSchPaidDateFrom() {
		return schPaidDateFrom;
	}

	/**
	 * @param schPaidDateFrom セットする schPaidDateFrom
	 */
	public void setSchPaidDateFrom(String schPaidDateFrom) {
		this.schPaidDateFrom = schPaidDateFrom;
	}

	/**
	 * @return schPaidDateTo
	 */
	public String getSchPaidDateTo() {
		return schPaidDateTo;
	}

	/**
	 * @param schPaidDateTo セットする schPaidDateTo
	 */
	public void setSchPaidDateTo(String schPaidDateTo) {
		this.schPaidDateTo = schPaidDateTo;
	}

	/**
	 * @return schReturnExclude
	 */
	public boolean isSchReturnExclude() {
		return schReturnExclude;
	}

	/**
	 * @param schReturnExclude セットする schReturnExclude
	 */
	public void setSchReturnExclude(boolean schReturnExclude) {
		this.schReturnExclude = schReturnExclude;
	}

	/**
	 * @return schCancelExclude
	 */
	public boolean isSchCancelExclude() {
		return schCancelExclude;
	}

	/**
	 * @param schCancelExclude セットする schCancelExclude
	 */
	public void setSchCancelExclude(boolean schCancelExclude) {
		this.schCancelExclude = schCancelExclude;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return limitedDisplayKokyaku1
	 */
	public boolean isLimitedDisplayKokyaku1() {
		return limitedDisplayKokyaku1;
	}

	/**
	 * @param limitedDisplayKokyaku1 セットする limitedDisplayKokyaku1
	 */
	public void setLimitedDisplayKokyaku1(boolean limitedDisplayKokyaku1) {
		this.limitedDisplayKokyaku1 = limitedDisplayKokyaku1;
	}

	/**
	 * @return schDummyExclude
	 */
	public boolean isSchDummyExclude() {
		return schDummyExclude;
	}

	/**
	 * @param schDummyExclude セットする schDummyExclude
	 */
	public void setSchDummyExclude(boolean schDummyExclude) {
		this.schDummyExclude = schDummyExclude;
	}

}
