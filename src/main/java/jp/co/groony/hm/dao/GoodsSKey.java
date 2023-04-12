/**
 *
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;



/**
 * 商品TBL 検索キー
 * @author T.Anzawa
 *
 */
public class GoodsSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3599750730901030430L;

	/**
	 * 会社コード（検索キー）
	 */
	private Integer schCompanyCd;
	/**
	 * 商品ID（検索キー）
	 */
	private String schGoodsId;
	/**
	 * メーカー番号（検索キー）
	 */
	private String schMakerCd;
	/**
	 * 商品名（検索キー）
	 */
	private String schGoodsName;
	/**
	 * 商品グループ（検索キー）
	 */
	private String schGoodsGroup;
	
	/**
	 * チケットタブのフラグ
	 */
	private boolean ticketsTab;

	/**
	 * 全チケットのフラグ
	 */
	private boolean ticketsTabAll;

	/**
	 *コースチケットのフラグ
	 */
	private boolean schCourse;

	/**
	 * チャージチケットのフラグ
	 */
	private boolean schCharge;

	/**
	 * 月会費商品 のフラグ
	 */
	private boolean schMonthly;
	
	/**
	 * 原材料グループ（検索キー）
	 */
	private String schMaterialGroup;
	/**
	 * 頭文字（検索キー） ※正規表現
	 */
	private String schKashira;
//	/**
//	 * 店舗グループNOリスト
//	 */
//	private List<Integer> schTenpoGroupNoList;
	/**
	 * 親店舗グループNOリスト
	 */
	private List<Integer> parentTenpoGroup = new ArrayList<Integer>();
	/**
	 * 子店舗グループNOリスト
	 */
	private List<Integer> childTenpoGroup = new ArrayList<Integer>();

	/**
	 * 技術商品
	 */
	private boolean schTechFlg;

	/**
	 * 店販商品
	 */
	private boolean schSellFlg;

	/**
	 * 業務商品
	 */
	private boolean schWorkFlg;

	/**
	 * 検索結果から除外する商品ID
	 */
	private String excludeGoodsId;

	/**
	 * 除外商品リスト
	 */
	private ArrayList<String> excludeGoodsIdList;

	/**
	 * チケット区分
	 */
	private String schTicketKbn;

	/**
	 * 店舗グループリスト
	 */
	private List<Integer> schTenpoGroupNo = new ArrayList<Integer>();

	/**
	 * 会計時入力チケットを除外
	 */
	private boolean excludeFlexibleTicket;

	/**
	 * 部門コード
	 */
	private Integer schSectionCd;

	/**
	 * 診療区分
	 */
	private String schMedicalKbn;

	/**
	 * 店舗グループNO
	 */
	private Integer schTenpoGroupNoSingle;


	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}
	public String getSchGoodsGroup() {
		return schGoodsGroup;
	}
	public void setSchGoodsGroup(String schGoodsGroup) {
		this.schGoodsGroup = schGoodsGroup;
	}
	public String getSchGoodsId() {
		return schGoodsId;
	}
	public void setSchGoodsId(String schGoodsId) {
		this.schGoodsId = schGoodsId;
	}
	public String getSchGoodsName() {
		return schGoodsName;
	}
	public String getSchMakerCd() {
		return schMakerCd;
	}
	public void setSchMakerCd(String schMakerCd) {
		this.schMakerCd = schMakerCd;
	}
	public void setSchGoodsName(String schGoodsName) {
		this.schGoodsName = schGoodsName;
	}
	public String getSchKashira() {
		return schKashira;
	}
	public void setSchKashira(String schKashira) {
		this.schKashira = schKashira;
	}
	public String getSchMaterialGroup() {
		return schMaterialGroup;
	}
	public void setSchMaterialGroup(String schMaterialCd) {
		this.schMaterialGroup = schMaterialCd;
	}
//	/**
//	 * @return schTenpoGroupNoList
//	 */
//	public List<Integer> getSchTenpoGroupNoList() {
//		return schTenpoGroupNoList;
//	}
//	/**
//	 * @param schTenpoGroupNoList 設定する schTenpoGroupNoList
//	 */
//	public void setSchTenpoGroupNoList(List<Integer> schTenpoGroupNoList) {
//		this.schTenpoGroupNoList = schTenpoGroupNoList;
//	}
	/**
	 * @return parentTenpoGroup
	 */
	public List<Integer> getParentTenpoGroup() {
		return parentTenpoGroup;
	}
	/**
	 * @param parentTenpoGroup セットする parentTenpoGroup
	 */
	public void setParentTenpoGroup(List<Integer> parentTenpoGroup) {
		this.parentTenpoGroup = parentTenpoGroup;
	}
	/**
	 * @return childTenpoGroup
	 */
	public List<Integer> getChildTenpoGroup() {
		return childTenpoGroup;
	}
	/**
	 * @param childTenpoGroup セットする childTenpoGroup
	 */
	public void setChildTenpoGroup(List<Integer> childTenpoGroup) {
		this.childTenpoGroup = childTenpoGroup;
	}
	/**
	 * @return schTechFlg
	 */
	public boolean isSchTechFlg() {
		return schTechFlg;
	}
	/**
	 * @param schTechFlg セットする schTechFlg
	 */
	public void setSchTechFlg(boolean schTechFlg) {
		this.schTechFlg = schTechFlg;
	}
	/**
	 * @return schSellFlg
	 */
	public boolean isSchSellFlg() {
		return schSellFlg;
	}
	/**
	 * @param schSellFlg セットする schSellFlg
	 */
	public void setSchSellFlg(boolean schSellFlg) {
		this.schSellFlg = schSellFlg;
	}
	/**
	 * @return schWorkFlg
	 */
	public boolean isSchWorkFlg() {
		return schWorkFlg;
	}
	/**
	 * @param schWorkFlg セットする schWorkFlg
	 */
	public void setSchWorkFlg(boolean schWorkFlg) {
		this.schWorkFlg = schWorkFlg;
	}
	/**
	 * @return excludeGoodsId
	 */
	public String getExcludeGoodsId() {
		return excludeGoodsId;
	}
	/**
	 * @param excludeGoodsId セットする excludeGoodsId
	 */
	public void setExcludeGoodsId(String excludeGoodsId) {
		this.excludeGoodsId = excludeGoodsId;
	}

	/**
	 * 除外商品リスト取得処理
	 * @return 除外商品リスト
	 */
	public ArrayList<String> getExcludeGoodsIdList() {
		return excludeGoodsIdList;
	}

	/**
	 * 除外商品リスト設定処理
	 * @param 除外商品リスト
	 */
	public void setExcludeGoodsIdList(ArrayList<String> excludeGoodsIdList) {
		this.excludeGoodsIdList = excludeGoodsIdList;
	}

	/**
	 * @return schTicketKbn
	 */
	public String getSchTicketKbn() {
		return schTicketKbn;
	}
	/**
	 * @param schTicketKbn セットする schTicketKbn
	 */
	public void setSchTicketKbn(String schTicketKbn) {
		this.schTicketKbn = schTicketKbn;
	}
	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setSchTenpoGroupNo(List<Integer> schTenpoGroupNo) {
		this.schTenpoGroupNo = schTenpoGroupNo;
	}
	/**
	 * @return tenpoGroupNo
	 */
	public List<Integer> getSchTenpoGroupNo() {
		return schTenpoGroupNo;
	}
	/**
	 * @return excludeFlexibleTicket
	 */
	public boolean isExcludeFlexibleTicket() {
		return excludeFlexibleTicket;
	}
	/**
	 * @param excludeFlexibleTicket セットする excludeFlexibleTicket
	 */
	public void setExcludeFlexibleTicket(boolean excludeFlexibleTicket) {
		this.excludeFlexibleTicket = excludeFlexibleTicket;
	}
	/**
	 * @return schSectionCd
	 */
	public Integer getSchSectionCd() {
		return schSectionCd;
	}
	/**
	 * @param schSectionCd セットする schSectionCd
	 */
	public void setSchSectionCd(Integer schSectionCd) {
		this.schSectionCd = schSectionCd;
	}
	/**
	 * @return schMedicalKbn
	 */
	public String getSchMedicalKbn() {
		return schMedicalKbn;
	}
	/**
	 * @param schMedicalKbn セットする schMedicalKbn
	 */
	public void setSchMedicalKbn(String schMedicalKbn) {
		this.schMedicalKbn = schMedicalKbn;
	}
	/**
	 * @return schTenpoGroupNoSingle
	 */
	public Integer getSchTenpoGroupNoSingle() {
		return schTenpoGroupNoSingle;
	}
	/**
	 * @param schTenpoGroupNoSingle セットする schTenpoGroupNoSingle
	 */
	public void setSchTenpoGroupNoSingle(Integer schTenpoGroupNoSingle) {
		this.schTenpoGroupNoSingle = schTenpoGroupNoSingle;
	}


	/**
	 * 
	 * @return ticketsTab
	 */
	public boolean isTicketsTab() {
		return ticketsTab;
	}

	/**
	 * 
	 * @param ticketsTab　セットする　ticketsTab
	 */
	public void setTicketsTab(boolean ticketsTab) {
		this.ticketsTab = ticketsTab;
	}

	/**
	 * 
	 * @return　ticketsTabAll
	 */
	public boolean isTicketsTabAll() {
		return ticketsTabAll;
	}
	/**
	 * 
	 * @param ticketsTabAll　セットする　ticketsTabAll
	 */
	public void setTicketsTabAll(boolean ticketsTabAll) {
		this.ticketsTabAll = ticketsTabAll;
	}

	/**
	 *
	 * @return　schCourse
	 */
	public boolean isSchCourse() {
		return schCourse;
	}

	/**
	 * 
　	 * @param schCourse　セットする　schCourse
	 */
	public void setSchCourse(boolean schCourse) {
		this.schCourse = schCourse;
	}

	/**
	 * 
	 * @return　schCharge
	 */
	public boolean isSchCharge() {
		return schCharge;
	}

	/**
　	 * 
	 * @param schCharge　セットする　schCharge
	 */
	public void setSchCharge(boolean schCharge) {
		this.schCharge = schCharge;
	}

	/**
	 * 
	 * @return　schMonthly
	 */
	public boolean isSchMonthly() {
		return schMonthly;
	}

	/**
	 * 
	 * @param schMonthly　セットする　schMonthly
	 */
	public void setSchMonthly(boolean schMonthly) {
		this.schMonthly = schMonthly;
	}


}
