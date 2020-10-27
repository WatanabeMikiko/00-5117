/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/GoodsGroupDto.java,v 1.5 2010/06/03 11:28:29 fukuie Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/06/03 11:28:29 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品グループ
 *
 * @author kakuta
 */
@Bean(table="goods_group")
public class GoodsGroupDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -24214627890790691L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 店舗グループ
	 */
	private Integer tenpoGroupNo;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 売上分類CD
	 */
	private String salesGroupingCd;

	/**
	 * 領収書区分CD
	 */
	private String receiptGroupingCd;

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
	 * 部門コード
	 */
	private Integer sectionCd;

	/**
	 * true:帳票[スタッフ別入金ランキング]に人数を表示
	 */
	private boolean staffMoneyRankingHeadCountFlg;

	/**
	 * LM背景色(#ffffff)
	 */
	private String lmBackgroundColor;

	/**
	 * LMフォント色(#ffffff)
	 */
	private String lmFontColor;

	// 2018/10/11 追加
	/**
	 * 商品グループ内での商品複数選択不可フラグ
	 */
	private boolean goodsGroupDoubleNoFlg;


/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/

	/**
	 * 編集可否フラグ
	 */
	private boolean editFlg;

	/**
	 * 店舗グループネーム
	 */
	private String tenpoGroupName;

	/**
	 * 表示用店舗グループ名
	 */
	private String tenpoGroupNameDisp;

	/**
	 * 売上合計(表示用)
	 */
	private Integer columnSalesTotal;

	/**
	 * 商品グループ名（文字数制限）
	 */
	private String goodsGroupCutName;

	/**
	 * 店舗グループ(比較用)
	 */
	private Integer tenpoGroupNoTemp;

	/**
	 * 部門名
	 */
	private String sectionName;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

	/**
	 * チェック
	 */
	private Boolean goodsGroupCheck;

	/**
	 * 作業時間(時)デフォルト値設定
	 */
	private String workHh;

	/**
	 * 作業時間(時)
	 */
	private List<HashMap<String, String>> workHhItems;

	/**
	 * 作業時間(時)デフォルト値設定
	 */
	private String workMm;

	/**
	 * 作業時間(分)
	 */
	private List<HashMap<String, String>> workMmItems;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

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

	/**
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

	/**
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

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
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
	 * @param goodsGroupName 設定する goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupCd 設定する tenpoGroupCd
	 */
	public void setTenpoGroupNo(Integer tenpoGroupCd) {
		this.tenpoGroupNo = tenpoGroupCd;
	}

	public boolean isEditFlg() {
		return editFlg;
	}

	public void setEditFlg(boolean editFlg) {
		this.editFlg = editFlg;
	}

	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	public Integer getColumnSalesTotal() {
		return columnSalesTotal;
	}

	public void setColumnSalesTotal(Integer columnSalesTotal) {
		this.columnSalesTotal = columnSalesTotal;
	}

	/**
	 * @return goodsGroupCutName
	 */
	public String getGoodsGroupCutName() {
		return goodsGroupCutName;
	}

	/**
	 * @param goodsGroupCutName 設定する goodsGroupCutName
	 */
	public void setGoodsGroupCutName(String goodsGroupCutName) {
		this.goodsGroupCutName = goodsGroupCutName;
	}

	/**
	 * @return tenpoGroupNoTemp
	 */
	public Integer getTenpoGroupNoTemp() {
		return tenpoGroupNoTemp;
	}

	/**
	 * @param tenpoGroupNoTemp セットする tenpoGroupNoTemp
	 */
	public void setTenpoGroupNoTemp(Integer tenpoGroupNoTemp) {
		this.tenpoGroupNoTemp = tenpoGroupNoTemp;
	}

	/**
	 * @return goodsGroupCheck
	 */
	public Boolean getGoodsGroupCheck() {
		return goodsGroupCheck;
	}

	/**
	 * @param goodsGroupCheck セットする goodsGroupCheck
	 */
	public void setGoodsGroupCheck(Boolean goodsGroupCheck) {
		this.goodsGroupCheck = goodsGroupCheck;
	}

	/**
	 * @return workingHours
	 */
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
	}

	/**
	 * @return workHh
	 */
	public String getWorkHh() {
		return workHh;
	}

	/**
	 * @param workHh セットする workHh
	 */
	public void setWorkHh(String workHh) {
		this.workHh = workHh;
	}

	/**
	 * @return workHhItems
	 */
	public List<HashMap<String, String>> getWorkHhItems() {
		return workHhItems;
	}

	/**
	 * @param workHhItems セットする workHhItems
	 */
	public void setWorkHhItems(List<HashMap<String, String>> workHhItems) {
		this.workHhItems = workHhItems;
	}

	/**
	 * @return workMm
	 */
	public String getWorkMm() {
		return workMm;
	}

	/**
	 * @param workMm セットする workMm
	 */
	public void setWorkMm(String workMm) {
		this.workMm = workMm;
	}

	/**
	 * @return workMmItems
	 */
	public List<HashMap<String, String>> getWorkMmItems() {
		return workMmItems;
	}

	/**
	 * @param workMmItems セットする workMmItems
	 */
	public void setWorkMmItems(List<HashMap<String, String>> workMmItems) {
		this.workMmItems = workMmItems;
	}

	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return
	 */
	@Column("sales_grouping_cd")
	public String getSalesGroupingCd() {
		return salesGroupingCd;
	}

	/**
	 * @param salesGroupingCd 設定する salesGroupingCd
	 */
	public void setSalesGroupingCd(String salesGroupingCd) {
		this.salesGroupingCd = salesGroupingCd;
	}

	/**
	 * @return
	 */
	@Column("receipt_grouping_cd")
	public String getReceiptGroupingCd() {
		return receiptGroupingCd;
	}

	/**
	 * @param receiptGroupingCd 設定する receiptGroupingCd
	 */
	public void setReceiptGroupingCd(String receiptGroupingCd) {
		this.receiptGroupingCd = receiptGroupingCd;
	}

	/**
	 * @return sectionCd
	 */
	@Column("section_cd")
	public Integer getSectionCd() {
		return sectionCd;
	}

	/**
	 * @param sectionCd セットする sectionCd
	 */
	public void setSectionCd(Integer sectionCd) {
		this.sectionCd = sectionCd;
	}

	/**
	 * @return sectionName
	 */
	@Column("section_name")
	public String getSectionName() {
		return sectionName;
	}

	/**
	 * @param sectionName セットする sectionName
	 */
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}

	/**
	 * @return staffMoneyRankingHeadCountFlg
	 */
	public boolean isStaffMoneyRankingHeadCountFlg() {
		return staffMoneyRankingHeadCountFlg;
	}

	/**
	 * @param staffMoneyRankingHeadCountFlg セットする staffMoneyRankingHeadCountFlg
	 */
	public void setStaffMoneyRankingHeadCountFlg(
			boolean staffMoneyRankingHeadCountFlg) {
		this.staffMoneyRankingHeadCountFlg = staffMoneyRankingHeadCountFlg;
	}

	public String getLmBackgroundColor() {
		return lmBackgroundColor;
	}

	public void setLmBackgroundColor(String lmBackgroundColor) {
		this.lmBackgroundColor = lmBackgroundColor;
	}

	public String getLmFontColor() {
		return lmFontColor;
	}

	public void setLmFontColor(String lmFontColor) {
		this.lmFontColor = lmFontColor;
	}

	// 2018/10/11 追加
	public boolean getGoodsGroupDoubleNoFlg() {
		return goodsGroupDoubleNoFlg;
	}

	// 2018/10/11 追加
	public void setGoodsGroupDoubleNoFlg(boolean goodsGroupDoubleNoFlg){
		this.goodsGroupDoubleNoFlg = goodsGroupDoubleNoFlg;
	}

}
