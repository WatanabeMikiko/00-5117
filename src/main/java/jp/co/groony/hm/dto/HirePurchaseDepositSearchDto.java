/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 売掛金入金検索DTO
 * @author hyamada
 *
 */
public class HirePurchaseDepositSearchDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7564258683804716790L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 会員No
	 */
	private String kaiinNo;

	/**
	 * 最終支払日開始
	 */
	private Timestamp lastPayDayStart;

	/**
	 * 最終支払日終了
	 */
	private Timestamp lastPayDayEnd;

	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 契約担当者ID
	 */
	private String haUserId;

	/**
	 * ログインユーザーＩＤ
	 */
	private String loginUserId;

	/**
	 * 限定検索設定
	 */
	private boolean limitedDisplayKokyaku1;

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kaiinNo
	 */
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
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
	 * @return officeCd
	 */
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
	 * @return companyCd
	 */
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
	 * @return lastPayDayStart
	 */
	public Timestamp getLastPayDayStart() {
		return lastPayDayStart;
	}

	/**
	 * @param lastPayDayStart セットする lastPayDayStart
	 */
	public void setLastPayDayStart(Timestamp lastPayDayStart) {
		this.lastPayDayStart = lastPayDayStart;
	}

	/**
	 * @return lastPayDayEnd
	 */
	public Timestamp getLastPayDayEnd() {
		return lastPayDayEnd;
	}

	/**
	 * @param lastPayDayEnd セットする lastPayDayEnd
	 */
	public void setLastPayDayEnd(Timestamp lastPayDayEnd) {
		this.lastPayDayEnd = lastPayDayEnd;
	}

	/**
	 * @return loginUserId
	 */
	public String getLoginUserId() {
		return loginUserId;
	}

	/**
	 * @param loginUserId セットする loginUserId
	 */
	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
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

}
