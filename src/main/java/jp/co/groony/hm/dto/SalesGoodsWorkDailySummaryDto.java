/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別業務商品集計 Dto
 * @author a.satou
 *
 */
@Bean(table="sales_goods_work_daily_summary")
public class SalesGoodsWorkDailySummaryDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 業務商品ID
	 */
	private String goodsWorkId;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * 業務商品名
	 */
	private String goodsWorkName;
	/**
	 * 業務商品グループ
	 */
	private String goodsGroupWork;
	/**
	 * 業務商品グループ名
	 */
	private String goodsGroupWorkName;
	/**
	 * 使用回数算出表示順
	 */
	private Integer usageCountDspOrder;
	/**
	 * 出庫数
	 */
	private Integer goodsOutCnt;
	/**
	 * 使用人数フラグ
	 */
	private boolean headCountFlag;
	/**
	 * 使用人数
	 */
	private Integer headCount;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timeStamp;

	//------- DB以外 -------
	/**
	 * 出庫数合計値用
	 */
	public Integer goodsOutCntValues;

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
	 * @return goodsWorkId
	 */
	@Column("goods_work_id")
	public String getGoodsWorkId() {
		return goodsWorkId;
	}

	/**
	 * @param goodsWorkId セットする goodsWorkId
	 */
	public void setGoodsWorkId(String goodsWorkId) {
		this.goodsWorkId = goodsWorkId;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return goodsWorkName
	 */
	@Column("goods_work_name")
	public String getGoodsWorkName() {
		return goodsWorkName;
	}

	/**
	 * @param goodsWorkName セットする goodsWorkName
	 */
	public void setGoodsWorkName(String goodsWorkName) {
		this.goodsWorkName = goodsWorkName;
	}

	/**
	 * @return goodsGroupWork
	 */
	@Column("goods_group_work")
	public String getGoodsGroupWork() {
		return goodsGroupWork;
	}

	/**
	 * @param goodsGroupWork セットする goodsGroupWork
	 */
	public void setGoodsGroupWork(String goodsGroupWork) {
		this.goodsGroupWork = goodsGroupWork;
	}

	/**
	 * @return goodsGroupWorkName
	 */
	@Column("goods_group_work_name")
	public String getGoodsGroupWorkName() {
		return goodsGroupWorkName;
	}

	/**
	 * @param goodsGroupWorkName セットする goodsGroupWorkName
	 */
	public void setGoodsGroupWorkName(String goodsGroupWorkName) {
		this.goodsGroupWorkName = goodsGroupWorkName;
	}

	/**
	 * @return usageCountDspOrder
	 */
	@Column("usage_count_dsp_order")
	public Integer getUsageCountDspOrder() {
		return usageCountDspOrder;
	}

	/**
	 * @param usageCountDspOrder セットする usageCountDspOrder
	 */
	public void setUsageCountDspOrder(Integer usageCountDspOrder) {
		this.usageCountDspOrder = usageCountDspOrder;
	}

	/**
	 * @return goodsOutCnt
	 */
	@Column("goods_out_cnt")
	public Integer getGoodsOutCnt() {
		return goodsOutCnt;
	}

	/**
	 * @param goodsOutCnt セットする goodsOutCnt
	 */
	public void setGoodsOutCnt(Integer goodsOutCnt) {
		this.goodsOutCnt = goodsOutCnt;
	}

	/**
	 * @return headCountFlag
	 */
	@Column("head_count_flag")
	public boolean isHeadCountFlag() {
		return headCountFlag;
	}

	/**
	 * @param headCountFlag セットする headCountFlag
	 */
	public void setHeadCountFlag(boolean headCountFlag) {
		this.headCountFlag = headCountFlag;
	}

	/**
	 * @return headCount
	 */
	@Column("head_count")
	public Integer getHeadCount() {
		return headCount;
	}

	/**
	 * @param headCount セットする headCount
	 */
	public void setHeadCount(Integer headCount) {
		this.headCount = headCount;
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
	 * @return timeStamp
	 */
	@Column("upd_date")
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp セットする timeStamp
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	public Integer getGoodsOutCntValues() {
		return goodsOutCntValues;
	}

	public void setGoodsOutCntValues(Integer goodsOutCntValues) {
		this.goodsOutCntValues = goodsOutCntValues;
	}

}
