/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shirokawa
 *
 */
@Bean(table="goods_proper_stock_temp")
public class GoodsProperStockTempDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7050084334907485264L;
	
	/**
	 * セッションID
	 */
	private String sessionId;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String goodsId;
	/**
	 * 売上区分
	 */
	private String goodsSalesKbn;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * フリガナ
	 */
	private String goodsNameKana;
	/**
	 * 頭文字
	 */
	private String goodsKashira;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 先月の出庫
	 */
	private Integer lastMonthGoodsOutCnt;
	/**
	 * 先週の出庫
	 */
	private Integer lastWeekGoodsOutCnt;
	/**
	 * 平均出庫（月）
	 */
	private Integer monthlyAverageGoodsOutCnt;
	/**
	 * 平均出庫（週）
	 */
	private Integer weeklyAverageGoodsOutCnt;
	/**
	 * 適正在庫
	 */
	private Integer goodsProperStockCnt;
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
	
	//画面使用項目
	/**
	 * 適正在庫（変更前の値）
	 */
	private Integer goodsProperStockCntOld;

	/**
	 * @return sessionId
	 */
	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * @param sessionId セットする sessionId
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsSalesKbn
	 */
	@Column("goods_sales_kbn")
	public String getGoodsSalesKbn() {
		return goodsSalesKbn;
	}

	/**
	 * @param goodsSalesKbn セットする goodsSalesKbn
	 */
	public void setGoodsSalesKbn(String goodsSalesKbn) {
		this.goodsSalesKbn = goodsSalesKbn;
	}

	/**
	 * @return goodsName
	 */
	@Column("goods_name")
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
	 * @return goodsNameKana
	 */
	@Column("goods_name_kana")
	public String getGoodsNameKana() {
		return goodsNameKana;
	}

	/**
	 * @param goodsNameKana セットする goodsNameKana
	 */
	public void setGoodsNameKana(String goodsNameKana) {
		this.goodsNameKana = goodsNameKana;
	}

	/**
	 * @return goodsKashira
	 */
	@Column("goods_kashira")
	public String getGoodsKashira() {
		return goodsKashira;
	}

	/**
	 * @param goodsKashira セットする goodsKashira
	 */
	public void setGoodsKashira(String goodsKashira) {
		this.goodsKashira = goodsKashira;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroupName
	 */
	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return lastMonthGoodsOutCnt
	 */
	@Column("last_month_goods_out_cnt")
	public Integer getLastMonthGoodsOutCnt() {
		return lastMonthGoodsOutCnt;
	}

	/**
	 * @param lastMonthGoodsOutCnt セットする lastMonthGoodsOutCnt
	 */
	public void setLastMonthGoodsOutCnt(Integer lastMonthGoodsOutCnt) {
		this.lastMonthGoodsOutCnt = lastMonthGoodsOutCnt;
	}

	/**
	 * @return lastWeekGoodsOutCnt
	 */
	@Column("last_week_goods_out_cnt")
	public Integer getLastWeekGoodsOutCnt() {
		return lastWeekGoodsOutCnt;
	}

	/**
	 * @param lastWeekGoodsOutCnt セットする lastWeekGoodsOutCnt
	 */
	public void setLastWeekGoodsOutCnt(Integer lastWeekGoodsOutCnt) {
		this.lastWeekGoodsOutCnt = lastWeekGoodsOutCnt;
	}

	/**
	 * @return monthlyAverageGoodsOutCnt
	 */
	@Column("monthly_average_goods_out_cnt")
	public Integer getMonthlyAverageGoodsOutCnt() {
		return monthlyAverageGoodsOutCnt;
	}

	/**
	 * @param monthlyAverageGoodsOutCnt セットする monthlyAverageGoodsOutCnt
	 */
	public void setMonthlyAverageGoodsOutCnt(Integer monthlyAverageGoodsOutCnt) {
		this.monthlyAverageGoodsOutCnt = monthlyAverageGoodsOutCnt;
	}

	/**
	 * @return weeklyAverageGoodsOutCnt
	 */
	@Column("weekly_average_goods_out_cnt")
	public Integer getWeeklyAverageGoodsOutCnt() {
		return weeklyAverageGoodsOutCnt;
	}

	/**
	 * @param weeklyAverageGoodsOutCnt セットする weeklyAverageGoodsOutCnt
	 */
	public void setWeeklyAverageGoodsOutCnt(Integer weeklyAverageGoodsOutCnt) {
		this.weeklyAverageGoodsOutCnt = weeklyAverageGoodsOutCnt;
	}

	/**
	 * @return goodsProperStockCnt
	 */
	@Column("goods_proper_stock_cnt")
	public Integer getGoodsProperStockCnt() {
		return goodsProperStockCnt;
	}

	/**
	 * @param goodsProperStockCnt セットする goodsProperStockCnt
	 */
	public void setGoodsProperStockCnt(Integer goodsProperStockCnt) {
		this.goodsProperStockCnt = goodsProperStockCnt;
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

	/**
	 * @return goodsProperStockCntOld
	 */
	public Integer getGoodsProperStockCntOld() {
		return goodsProperStockCntOld;
	}

	/**
	 * @param goodsProperStockCntOld セットする goodsProperStockCntOld
	 */
	public void setGoodsProperStockCntOld(Integer goodsProperStockCntOld) {
		this.goodsProperStockCntOld = goodsProperStockCntOld;
	}

}
