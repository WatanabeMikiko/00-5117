/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;

import jp.co.groony.util.GrStr;


/**
 * 分析データ情報DTO
 * (営業日単位)
 * @author matuda
 *
 */
public class SalesAddDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5720286377437908473L;

	/**
	 * 売上営業日
	 */
	private Date openDate;
	
	/**
	 * 曜日コード
	 */
	private String weekCd;
	
	/**
	 * 曜日テキスト
	 */
	private String weekText;
	
	/**
	 * 休日フラグ
	 */
	private boolean holidayFlg;
	/**
	 * 座席数(Hmma02209)
	 */
	private Float scSeatCount;
	
	/**
	 * 客席回転数(Hmma02209,Hmma02219)
	 */
	private Float headCntPerSeatCnt;
	/**
	 * 座席フラグ
	 */
	private boolean seatFlg;
	
	/**
	 * 売上データ存在フラグ
	 */
	private boolean salFlg;
	
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float salTotalPerHeadCnt;
	
	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float sadAmountPerHeadCnt;
	
	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float salTotalPerGroupCnt;
	
	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float sadAmountPerGroupCnt;
	
	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */	
	private Float sumSalHeadCount;
	
	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float sumSalTotal;


	/*-------------男性--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float mensSalTotalPerHeadCnt;
	
	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float mensSadAmountPerHeadCnt;
	
	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float mensSalTotalPerGroupCnt;
	
	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float mensSadAmountPerGroupCnt;
	
	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */	
	private Float mensSumSalHeadCount;
	
	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float mensSumSalTotal;
	/**
	 * 客席回転数
	 * @author shimajiri;2010/12/29
	 */
	private Float mensHeadCntPerSeatCnt;
	/**
	 * 新規客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrFirstHeadCount;
	/**
	 * 新規客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrFirstTotal;
	/**
	 * 新規客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrFirstUnitTotal;
	/**
	 * 新規客-一人当たり注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrFirstAmount;
	/**
	 * リピート客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrRepeaterHeadCount;
	/**
	 * リピート客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrRepeaterTotal;
	/**
	 * リピート客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrRepeaterUnitTotal;
	/**
	 * リピート客-一人当たり注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float mensSrRepeaterAmount;
	
	/*-------------女性--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float wemensSalTotalPerHeadCnt;
	
	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float wemensSadAmountPerHeadCnt;
	
	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float wemensSalTotalPerGroupCnt;
	
	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float wemensSadAmountPerGroupCnt;
	
	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */	
	private Float wemensSumSalHeadCount;
	
	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float wemensSumSalTotal;
	/**
	 * 客席回転数
	 * @author shimajiri;2010/12/29
	 */
	private Float wemensHeadCntPerSeatCnt;

	/**
	 * 新規客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrFirstHeadCount;
	/**
	 * 新規客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrFirstTotal;
	/**
	 * 新規客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrFirstUnitTotal;
	/**
	 * 新規客-一人当たり注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrFirstAmount;
	/**
	 * リピート客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrRepeaterHeadCount;
	/**
	 * リピート客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrRepeaterTotal;
	/**
	 * リピート客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrRepeaterUnitTotal;
	/**
	 * リピート客-注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float wemensSrRepeaterAmount;
	
	

	/*-------------その他--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float otherSalTotalPerHeadCnt;
	
	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float otherSadAmountPerHeadCnt;
	
	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float otherSalTotalPerGroupCnt;
	
	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float otherSadAmountPerGroupCnt;
	
	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */	
	private Float otherSumSalHeadCount;
	
	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float otherSumSalTotal;
	/**
	 * 客席回転数
	 * @author shimajiri;2010/12/29
	 */
	private Float otherHeadCntPerSeatCnt;

	/**
	 * 新規客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrFirstHeadCount;
	/**
	 * 新規客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrFirstTotal;
	/**
	 * 新規客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrFirstUnitTotal;
	/**
	 * 新規客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrFirstAmount;
	/**
	 * リピート客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrRepeaterHeadCount;
	/**
	 * リピート客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrRepeaterTotal;
	/**
	 * リピート客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrRepeaterUnitTotal;
	/**
	 * リピート客-
	 * @author shimajiri;2010/12/30
	 */
	private Float otherSrRepeaterAmount;

	
	/*-------------全体--------------*/
	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float allsSalTotalPerHeadCnt;
	
	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float allsSadAmountPerHeadCnt;
	
	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float allsSalTotalPerGroupCnt;
	
	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float allsSadAmountPerGroupCnt;
	
	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */	
	private Float allsSumSalHeadCount;
	
	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float allsSumSalTotal;

	/**
	 * 客席回転数
	 * @author shimajiri;2010/12/29
	 */
	private Float allsHeadCntPerSeatCnt;

	/**
	 * 新規客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrFirstHeadCount;
	/**
	 * 新規客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrFirstTotal;
	/**
	 * 新規客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrFirstUnitTotal;
	/**
	 * 新規客-注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrFirstAmount;
	/**
	 * リピート客-入客数
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrRepeaterHeadCount;
	/**
	 * リピート客-売上
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrRepeaterTotal;
	/**
	 * リピート客-単価
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrRepeaterUnitTotal;
	/**
	 * リピート客-注文数
	 * @author shimajiri;2010/12/30
	 */
	private Float allsSrRepeaterAmount;

	/*-----------グラフ用------------*/
	/**
	 * リピート客売上
	 * @author shimajiri;2011/01/10
	 */
	private Float srSalRepeaterTotal;
	/**
	 * リピート客入客
	 * @author shimajiri;2011/01/10
	 */
	private Float srRepeaterHeadCount;
	/**
	 * リピート客単価
	 * @author shimajiri;2011/01/10
	 */
	private Float srRepeaterUnitTotal;
	/**
	 * リピート客注文数
	 * @author shimajiri;2011/01/10
	 */
	private Float srRepeaterAmount;
	/**
	 * 新規客売上
	 * @author shimajiri;2011/01/10
	 */
	private Float srSalFirstTotal;
	/**
	 * 新規客入客
	 * @author shimajiri;2011/01/10
	 */
	private Float srFirstHeadCount;
	/**
	 * 新規客単価
	 * @author shimajiri;2011/01/10
	 */
	private Float srFirstUnitTotal;
	/**
	 * 新規客注文数
	 * @author shimajiri;2011/01/10
	 */
	private Float srFirstAmount;
	
	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSalTotalPerHeadCnt
	 */
	public String getMensSalTotalPerHeadCntText() {
		return mensSalTotalPerHeadCnt != null ? GrStr.fractionSpace(mensSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) :  GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSalTotalPerHeadCnt セットする mensSalTotalPerHeadCnt
	 */
	public void setMensSalTotalPerHeadCnt(Float mensSalTotalPerHeadCnt) {
		this.mensSalTotalPerHeadCnt = mensSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSadAmountPerHeadCnt
	 */
	public String getMensSadAmountPerHeadCntText() {
		return mensSadAmountPerHeadCnt != null ? GrStr.fractionSpace(mensSadAmountPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSadAmountPerHeadCnt セットする mensSadAmountPerHeadCnt
	 */
	public void setMensSadAmountPerHeadCnt(Float mensSadAmountPerHeadCnt) {
		this.mensSadAmountPerHeadCnt = mensSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSalTotalPerGroupCnt
	 */
	public String getMensSalTotalPerGroupCntText() {
		return mensSalTotalPerGroupCnt != null ? GrStr.fractionSpace(mensSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) :  GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSalTotalPerGroupCnt セットする mensSalTotalPerGroupCnt
	 */
	public void setMensSalTotalPerGroupCnt(Float mensSalTotalPerGroupCnt) {
		this.mensSalTotalPerGroupCnt = mensSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSadAmountPerGroupCnt
	 */
	public String getMensSadAmountPerGroupCntText() {
		return mensSadAmountPerGroupCnt != null ? GrStr.fractionSpace(mensSadAmountPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSadAmountPerGroupCnt セットする mensSadAmountPerGroupCnt
	 */
	public void setMensSadAmountPerGroupCnt(Float mensSadAmountPerGroupCnt) {
		this.mensSadAmountPerGroupCnt = mensSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSumSalHeadCount
	 */
	public String getMensSumSalHeadCountText() {
		return mensSumSalHeadCount != null ? GrStr.fractionSpace(mensSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSumSalHeadCount セットする mensSumSalHeadCount
	 */
	public void setMensSumSalHeadCount(Float mensSumSalHeadCount) {
		this.mensSumSalHeadCount = mensSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSumSalTotal
	 */
	public String getMensSumSalTotalText() {
		return mensSumSalTotal != null ? GrStr.fractionSpace(mensSumSalTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param mensSumSalTotal セットする mensSumSalTotal
	 */
	public void setMensSumSalTotal(Float mensSumSalTotal) {
		this.mensSumSalTotal = mensSumSalTotal;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSalTotalPerHeadCnt
	 */
	public String getWemensSalTotalPerHeadCntText() {
		return wemensSalTotalPerHeadCnt != null ? GrStr.fractionSpace(wemensSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSalTotalPerHeadCnt セットする wemensSalTotalPerHeadCnt
	 */
	public void setWemensSalTotalPerHeadCnt(Float wemensSalTotalPerHeadCnt) {
		this.wemensSalTotalPerHeadCnt = wemensSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSadAmountPerHeadCnt
	 */
	public String getWemensSadAmountPerHeadCntText() {
		return wemensSadAmountPerHeadCnt != null ? GrStr.fractionSpace(wemensSadAmountPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSadAmountPerHeadCnt セットする wemensSadAmountPerHeadCnt
	 */
	public void setWemensSadAmountPerHeadCnt(Float wemensSadAmountPerHeadCnt) {
		this.wemensSadAmountPerHeadCnt = wemensSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSalTotalPerGroupCnt
	 */
	public String getWemensSalTotalPerGroupCntText() {
		return wemensSalTotalPerGroupCnt != null ? GrStr.fractionSpace(wemensSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSalTotalPerGroupCnt セットする wemensSalTotalPerGroupCnt
	 */
	public void setWemensSalTotalPerGroupCnt(Float wemensSalTotalPerGroupCnt) {
		this.wemensSalTotalPerGroupCnt = wemensSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSadAmountPerGroupCnt
	 */
	public String getWemensSadAmountPerGroupCntText() {
		return wemensSadAmountPerGroupCnt != null ? GrStr.fractionSpace(wemensSadAmountPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSadAmountPerGroupCnt セットする wemensSadAmountPerGroupCnt
	 */
	public void setWemensSadAmountPerGroupCnt(Float wemensSadAmountPerGroupCnt) {
		this.wemensSadAmountPerGroupCnt = wemensSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSumSalHeadCount
	 */
	public String getWemensSumSalHeadCountText() {
		return wemensSumSalHeadCount != null ? GrStr.fractionSpace(wemensSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSumSalHeadCount セットする wemensSumSalHeadCount
	 */
	public void setWemensSumSalHeadCount(Float wemensSumSalHeadCount) {
		this.wemensSumSalHeadCount = wemensSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return wemensSumSalTotal
	 */
	public String getWemensSumSalTotalText() {
		return wemensSumSalTotal != null ? GrStr.fractionSpace(wemensSumSalTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param wemensSumSalTotal セットする wemensSumSalTotal
	 */
	public void setWemensSumSalTotal(Float wemensSumSalTotal) {
		this.wemensSumSalTotal = wemensSumSalTotal;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSalTotalPerHeadCnt
	 */
	public String getOtherSalTotalPerHeadCntText() {
		return otherSalTotalPerHeadCnt != null ? GrStr.fractionSpace(otherSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSalTotalPerHeadCnt セットする otherSalTotalPerHeadCnt
	 */
	public void setOtherSalTotalPerHeadCnt(Float otherSalTotalPerHeadCnt) {
		this.otherSalTotalPerHeadCnt = otherSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSadAmountPerHeadCnt
	 */
	public String getOtherSadAmountPerHeadCntText() {
		return otherSadAmountPerHeadCnt != null ? GrStr.fractionSpace(otherSadAmountPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSadAmountPerHeadCnt セットする otherSadAmountPerHeadCnt
	 */
	public void setOtherSadAmountPerHeadCnt(Float otherSadAmountPerHeadCnt) {
		this.otherSadAmountPerHeadCnt = otherSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSalTotalPerGroupCnt
	 */
	public String getOtherSalTotalPerGroupCntText() {
		return otherSalTotalPerGroupCnt != null ? GrStr.fractionSpace(otherSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSalTotalPerGroupCnt セットする otherSalTotalPerGroupCnt
	 */
	public void setOtherSalTotalPerGroupCnt(Float otherSalTotalPerGroupCnt) {
		this.otherSalTotalPerGroupCnt = otherSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSadAmountPerGroupCnt
	 */
	public String getOtherSadAmountPerGroupCntText() {
		return otherSadAmountPerGroupCnt != null ? GrStr.fractionSpace(otherSadAmountPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSadAmountPerGroupCnt セットする otherSadAmountPerGroupCnt
	 */
	public void setOtherSadAmountPerGroupCnt(Float otherSadAmountPerGroupCnt) {
		this.otherSadAmountPerGroupCnt = otherSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSumSalHeadCount
	 */
	public String getOtherSumSalHeadCountText() {
		return otherSumSalHeadCount != null ? GrStr.fractionSpace(otherSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSumSalHeadCount セットする otherSumSalHeadCount
	 */
	public void setOtherSumSalHeadCount(Float otherSumSalHeadCount) {
		this.otherSumSalHeadCount = otherSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return otherSumSalTotal
	 */
	public String getOtherSumSalTotalText() {
		return otherSumSalTotal != null ? GrStr.fractionSpace(otherSumSalTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param otherSumSalTotal セットする otherSumSalTotal
	 */
	public void setOtherSumSalTotal(Float otherSumSalTotal) {
		this.otherSumSalTotal = otherSumSalTotal;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSalTotalPerHeadCnt
	 */
	public String getAllsSalTotalPerHeadCntText() {
		return allsSalTotalPerHeadCnt != null ? GrStr.fractionSpace(allsSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSalTotalPerHeadCnt セットする allSalTotalPerHeadCnt
	 */
	public void setAllsSalTotalPerHeadCnt(Float allSalTotalPerHeadCnt) {
		this.allsSalTotalPerHeadCnt = allSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSadAmountPerHeadCnt
	 */
	public String getAllsSadAmountPerHeadCntText() {
		return allsSadAmountPerHeadCnt != null ? GrStr.fractionSpace(allsSadAmountPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSadAmountPerHeadCnt セットする allSadAmountPerHeadCnt
	 */
	public void setAllsSadAmountPerHeadCnt(Float allSadAmountPerHeadCnt) {
		this.allsSadAmountPerHeadCnt = allSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSalTotalPerGroupCnt
	 */
	public String getAllsSalTotalPerGroupCntText() {
		return allsSalTotalPerGroupCnt != null ? GrStr.fractionSpace(allsSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSalTotalPerGroupCnt セットする allSalTotalPerGroupCnt
	 */
	public void setAllsSalTotalPerGroupCnt(Float allSalTotalPerGroupCnt) {
		this.allsSalTotalPerGroupCnt = allSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSadAmountPerGroupCnt
	 */
	public String getAllsSadAmountPerGroupCntText() {
		return allsSadAmountPerGroupCnt != null ? GrStr.fractionSpace(allsSadAmountPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSadAmountPerGroupCnt セットする allSadAmountPerGroupCnt
	 */
	public void setAllsSadAmountPerGroupCnt(Float allSadAmountPerGroupCnt) {
		this.allsSadAmountPerGroupCnt = allSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSumSalHeadCount
	 */
	public String getAllsSumSalHeadCountText() {
		return allsSumSalHeadCount != null ? GrStr.fractionSpace(allsSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSumSalHeadCount セットする allSumSalHeadCount
	 */
	public void setAllsSumSalHeadCount(Float allSumSalHeadCount) {
		this.allsSumSalHeadCount = allSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return allSumSalTotal
	 */
	public String getAllsSumSalTotalText() {
		return allsSumSalTotal != null ? GrStr.fractionSpace(allsSumSalTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @param allSumSalTotal セットする allSumSalTotal
	 */
	public void setAllsSumSalTotal(Float allSumSalTotal) {
		this.allsSumSalTotal = allSumSalTotal;
	}

	
	
	
	
	public Float getHeadCntPerSeatCnt() {
		return headCntPerSeatCnt;
	}

	public void setHeadCntPerSeatCnt(Float headCntPerSeatCnt) {
		this.headCntPerSeatCnt = headCntPerSeatCnt;
	}

	public boolean isHolidayFlg() {
		return holidayFlg;
	}

	public void setHolidayFlg(boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}

	public Date getOpenDate() {
		return openDate;
	}

	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	public Float getSadAmountPerGroupCnt() {
		return sadAmountPerGroupCnt;
	}

	public void setSadAmountPerGroupCnt(Float sadAmountPerGroupCnt) {
		this.sadAmountPerGroupCnt = sadAmountPerGroupCnt;
	}

	public Float getSadAmountPerHeadCnt() {
		return sadAmountPerHeadCnt;
	}

	public void setSadAmountPerHeadCnt(Float sadAmountPerHeadCnt) {
		this.sadAmountPerHeadCnt = sadAmountPerHeadCnt;
	}

	public boolean isSalFlg() {
		return salFlg;
	}

	public void setSalFlg(boolean salFlg) {
		this.salFlg = salFlg;
	}

	public Float getSalTotalPerGroupCnt() {
		return salTotalPerGroupCnt;
	}

	public void setSalTotalPerGroupCnt(Float salTotalPerGroupCnt) {
		this.salTotalPerGroupCnt = salTotalPerGroupCnt;
	}

	public Float getSalTotalPerHeadCnt() {
		return salTotalPerHeadCnt;
	}

	public void setSalTotalPerHeadCnt(Float salTotalPerHeadCnt) {
		this.salTotalPerHeadCnt = salTotalPerHeadCnt;
	}

	public Float getScSeatCount() {
		return scSeatCount;
	}

	public void setScSeatCount(Float scSeatCount) {
		this.scSeatCount = scSeatCount;
	}

	public Float getSumSalHeadCount() {
		return sumSalHeadCount;
	}

	public void setSumSalHeadCount(Float sumSalHeadCount) {
		this.sumSalHeadCount = sumSalHeadCount;
	}

	public Float getSumSalTotal() {
		return sumSalTotal;
	}

	public void setSumSalTotal(Float sumSalTotal) {
		this.sumSalTotal = sumSalTotal;
	}

	public String getWeekCd() {
		return weekCd;
	}

	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}

	public String getWeekText() {
		return weekText;
	}

	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	public boolean isSeatFlg() {
		return seatFlg;
	}

	public void setSeatFlg(boolean seatFlg) {
		this.seatFlg = seatFlg;
	}
	
	
//	public String getHeadCntPerSeatCntText() {
//		return (this.headCntPerSeatCnt != null) ? GrStr.fractionSpace(this.headCntPerSeatCnt,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSadAmountPerGroupCntText() {
//		return (this.sadAmountPerGroupCnt != null) ? GrStr.fractionSpace(this.sadAmountPerGroupCnt,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSadAmountPerHeadCntText() {
//		return (this.sadAmountPerHeadCnt != null) ? GrStr.fractionSpace(this.sadAmountPerHeadCnt,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSalTotalPerGroupCntText() {
//		return (this.salTotalPerGroupCnt != null) ? GrStr.fractionSpace(this.salTotalPerGroupCnt,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSalTotalPerHeadCntText() {
//		return (this.salTotalPerHeadCnt != null) ? GrStr.fractionSpace(this.salTotalPerHeadCnt,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSumSalHeadCountText() {
//		return (this.sumSalHeadCount != null) ? GrStr.fractionSpace(this.sumSalHeadCount,1,"&nbsp;",true) : null;
//	}
//	
//	public String getScSeatCountText() {
//		return (this.scSeatCount != null) ? GrStr.fractionSpace(this.scSeatCount,1,"&nbsp;",true) : null;
//	}
//	
//	public String getSumSalTotalText() {
//		return (this.sumSalTotal != null) ? GrStr.fractionSpace(this.sumSalTotal,1,"&nbsp;",true) : null;
//	}

	
	public String getHeadCntPerSeatCntTextText() {
		return (this.headCntPerSeatCnt != null) ? GrStr.fractionSpace(this.headCntPerSeatCnt.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSadAmountPerGroupCntTextText() {
		return (this.sadAmountPerGroupCnt != null) ? GrStr.fractionSpace(this.sadAmountPerGroupCnt.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSadAmountPerHeadCntText() {
		return (this.sadAmountPerHeadCnt != null) ? GrStr.fractionSpace(this.sadAmountPerHeadCnt.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSalTotalPerGroupCntText() {
		return (this.salTotalPerGroupCnt != null) ? GrStr.fractionSpace(this.salTotalPerGroupCnt.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSalTotalPerHeadCntText() {
		return (this.salTotalPerHeadCnt != null) ? GrStr.fractionSpace(this.salTotalPerHeadCnt.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSumSalHeadCountText() {
		return (this.sumSalHeadCount != null) ? GrStr.fractionSpace(this.sumSalHeadCount.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getScSeatCountText() {
		return (this.scSeatCount != null) ? GrStr.fractionSpace(this.scSeatCount.toString(),1,"&nbsp;",true) : null;
	}
	
	public String getSumSalTotalText() {
		return (this.sumSalTotal != null) ? GrStr.fractionSpace(this.sumSalTotal.toString(),1,"&nbsp;",true) : null;
	}

	
	/**
	 * @author shimajiri;2010/12/29
	 * @return mensHeadCntPerSeatCnt
	 */
	public String getMensHeadCntPerSeatCntText() {
		return (mensHeadCntPerSeatCnt != null) ? GrStr.fractionSpace(mensHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : Integer.toString(0) ;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @param mensHeadCntPerSeatCnt セットする mensHeadCntPerSeatCnt
	 */
	public void setMensHeadCntPerSeatCnt(Float mensHeadCntPerSeatCnt) {
		this.mensHeadCntPerSeatCnt = mensHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @return wemensHeadCntPerSeatCnt
	 */
	public String getWemensHeadCntPerSeatCntText() {
		return wemensHeadCntPerSeatCnt != null ? GrStr.fractionSpace(wemensHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @param wemensHeadCntPerSeatCnt セットする wemensHeadCntPerSeatCnt
	 */
	public void setWemensHeadCntPerSeatCnt(Float wemensHeadCntPerSeatCnt) {
		this.wemensHeadCntPerSeatCnt = wemensHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @return otherHeadCntPerSeatCnt
	 */
	public String getOtherHeadCntPerSeatCntText() {
		return otherHeadCntPerSeatCnt != null ? GrStr.fractionSpace(otherHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @param otherHeadCntPerSeatCnt セットする otherHeadCntPerSeatCnt
	 */
	public void setOtherHeadCntPerSeatCnt(Float otherHeadCntPerSeatCnt) {
		this.otherHeadCntPerSeatCnt = otherHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @return allHeadCntPerSeatCnt
	 */
	public String getAllsHeadCntPerSeatCntText() {
		return allsHeadCntPerSeatCnt != null ? GrStr.fractionSpace(allsHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/29
	 * @param allHeadCntPerSeatCnt セットする allHeadCntPerSeatCnt
	 */
	public void setAllsHeadCntPerSeatCnt(Float allHeadCntPerSeatCnt) {
		this.allsHeadCntPerSeatCnt = allHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrFirstHeadCount
	 */
	public String getMensSrFirstHeadCountText() {
		return mensSrFirstHeadCount != null ? GrStr.fractionSpace(mensSrFirstHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrFirstHeadCount セットする mensSrFirstHeadCount
	 */
	public void setMensSrFirstHeadCount(Float mensSrFirstHeadCount) {
		this.mensSrFirstHeadCount = mensSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrFirstTotal
	 */
	public String getMensSrFirstTotalText() {
		return mensSrFirstTotal != null ? GrStr.fractionSpace(mensSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrFirstTotal セットする mensSrFirstTotal
	 */
	public void setMensSrFirstTotal(Float mensSrFirstTotal) {
		this.mensSrFirstTotal = mensSrFirstTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrFirstUnitTotal
	 */
	public String getMensSrFirstUnitTotalText() {
		return mensSrFirstUnitTotal != null ? GrStr.fractionSpace(mensSrFirstUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrFirstUnitTotal セットする mensSrFirstUnitTotal
	 */
	public void setMensSrFirstUnitTotal(Float mensSrFirstUnitTotal) {
		this.mensSrFirstUnitTotal = mensSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrFirstAmount
	 */
	public String getMensSrFirstAmountText() {
		return mensSrFirstAmount != null ? GrStr.fractionSpace(mensSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrFirstAmount セットする mensSrFirstAmount
	 */
	public void setMensSrFirstAmount(Float mensSrFirstAmount) {
		this.mensSrFirstAmount = mensSrFirstAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrRepeaterHeadCount
	 */
	public String getMensSrRepeaterHeadCountText() {
		return mensSrRepeaterHeadCount != null ? GrStr.fractionSpace(mensSrRepeaterHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrRepeaterHeadCount セットする mensSrRepeaterHeadCount
	 */
	public void setMensSrRepeaterHeadCount(Float mensSrRepeaterHeadCount) {
		this.mensSrRepeaterHeadCount = mensSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrRepeaterTotal
	 */
	public String getMensSrRepeaterTotalText() {
		return mensSrRepeaterTotal != null ? GrStr.fractionSpace(mensSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrRepeaterTotal セットする mensSrRepeaterTotal
	 */
	public void setMensSrRepeaterTotal(Float mensSrRepeaterTotal) {
		this.mensSrRepeaterTotal = mensSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrRepeaterUnitTotal
	 */
	public String getMensSrRepeaterUnitTotalText() {
		return mensSrRepeaterUnitTotal != null ? GrStr.fractionSpace(mensSrRepeaterUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrRepeaterUnitTotal セットする mensSrRepeaterUnitTotal
	 */
	public void setMensSrRepeaterUnitTotal(Float mensSrRepeaterUnitTotal) {
		this.mensSrRepeaterUnitTotal = mensSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return mensSrRepeaterAmount
	 */
	public String getMensSrRepeaterAmountText() {
		return mensSrRepeaterAmount != null ? GrStr.fractionSpace(mensSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param mensSrRepeaterAmount セットする mensSrRepeaterAmount
	 */
	public void setMensSrRepeaterAmount(Float mensSrRepeaterAmount) {
		this.mensSrRepeaterAmount = mensSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrFirstHeadCount
	 */
	public String getWemensSrFirstHeadCountText() {
		return wemensSrFirstHeadCount != null ? GrStr.fractionSpace(wemensSrFirstHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrFirstHeadCount セットする wemensSrFirstHeadCount
	 */
	public void setWemensSrFirstHeadCount(Float wemensSrFirstHeadCount) {
		this.wemensSrFirstHeadCount = wemensSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrFirstTotal
	 */
	public String getWemensSrFirstTotalText() {
		return wemensSrFirstTotal != null ? GrStr.fractionSpace(wemensSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrFirstTotal セットする wemensSrFirstTotal
	 */
	public void setWemensSrFirstTotal(Float wemensSrFirstTotal) {
		this.wemensSrFirstTotal = wemensSrFirstTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrFirstUnitTotal
	 */
	public String getWemensSrFirstUnitTotalText() {
		return wemensSrFirstUnitTotal != null ? GrStr.fractionSpace(wemensSrFirstUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrFirstUnitTotal セットする wemensSrFirstUnitTotal
	 */
	public void setWemensSrFirstUnitTotal(Float wemensSrFirstUnitTotal) {
		this.wemensSrFirstUnitTotal = wemensSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrFirstAmount
	 */
	public String getWemensSrFirstAmountText() {
		return wemensSrFirstAmount != null ? GrStr.fractionSpace(wemensSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrFirstAmount セットする wemensSrFirstAmount
	 */
	public void setWemensSrFirstAmount(Float wemensSrFirstAmount) {
		this.wemensSrFirstAmount = wemensSrFirstAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrRepeaterHeadCount
	 */
	public String getWemensSrRepeaterHeadCountText() {
		return wemensSrRepeaterHeadCount != null ? GrStr.fractionSpace(wemensSrRepeaterHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrRepeaterHeadCount セットする wemensSrRepeaterHeadCount
	 */
	public void setWemensSrRepeaterHeadCount(Float wemensSrRepeaterHeadCount) {
		this.wemensSrRepeaterHeadCount = wemensSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrRepeaterTotal
	 */
	public String getWemensSrRepeaterTotalText() {
		return wemensSrRepeaterTotal != null ? GrStr.fractionSpace(wemensSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrRepeaterTotal セットする wemensSrRepeaterTotal
	 */
	public void setWemensSrRepeaterTotal(Float wemensSrRepeaterTotal) {
		this.wemensSrRepeaterTotal = wemensSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrRepeaterUnitTotal
	 */
	public String getWemensSrRepeaterUnitTotalText() {
		return wemensSrRepeaterUnitTotal != null ? GrStr.fractionSpace(wemensSrRepeaterUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrRepeaterUnitTotal セットする wemensSrRepeaterUnitTotal
	 */
	public void setWemensSrRepeaterUnitTotal(Float wemensSrRepeaterUnitTotal) {
		this.wemensSrRepeaterUnitTotal = wemensSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return wemensSrRepeaterAmount
	 */
	public String getWemensSrRepeaterAmountText() {
		return wemensSrRepeaterAmount != null ? GrStr.fractionSpace(wemensSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param wemensSrRepeaterAmount セットする wemensSrRepeaterAmount
	 */
	public void setWemensSrRepeaterAmount(Float wemensSrRepeaterAmount) {
		this.wemensSrRepeaterAmount = wemensSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrFirstHeadCount
	 */
	public String getOtherSrFirstHeadCountText() {
		return otherSrFirstHeadCount != null ? GrStr.fractionSpace(otherSrFirstHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrFirstHeadCount セットする otherSrFirstHeadCount
	 */
	public void setOtherSrFirstHeadCount(Float otherSrFirstHeadCount) {
		this.otherSrFirstHeadCount = otherSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrFirstTotal
	 */
	public String getOtherSrFirstTotalText() {
		return otherSrFirstTotal != null ? GrStr.fractionSpace(otherSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrFirstTotal セットする otherSrFirstTotal
	 */
	public void setOtherSrFirstTotal(Float otherSrFirstTotal) {
		this.otherSrFirstTotal = otherSrFirstTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrFirstUnitTotal
	 */
	public String getOtherSrFirstUnitTotalText() {
		return otherSrFirstUnitTotal != null ? GrStr.fractionSpace(otherSrFirstUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrFirstUnitTotal セットする otherSrFirstUnitTotal
	 */
	public void setOtherSrFirstUnitTotal(Float otherSrFirstUnitTotal) {
		this.otherSrFirstUnitTotal = otherSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrFirstAmount
	 */
	public String getOtherSrFirstAmountText() {
		return otherSrFirstAmount != null ? GrStr.fractionSpace(otherSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrFirstAmount セットする otherSrFirstAmount
	 */
	public void setOtherSrFirstAmount(Float otherSrFirstAmount) {
		this.otherSrFirstAmount = otherSrFirstAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrRepeaterHeadCount
	 */
	public String getOtherSrRepeaterHeadCountText() {
		return otherSrRepeaterHeadCount != null ? GrStr.fractionSpace(otherSrRepeaterHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrRepeaterHeadCount セットする otherSrRepeaterHeadCount
	 */
	public void setOtherSrRepeaterHeadCount(Float otherSrRepeaterHeadCount) {
		this.otherSrRepeaterHeadCount = otherSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrRepeaterTotal
	 */
	public String getOtherSrRepeaterTotalText() {
		return otherSrRepeaterTotal != null ? GrStr.fractionSpace(otherSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrRepeaterTotal セットする otherSrRepeaterTotal
	 */
	public void setOtherSrRepeaterTotal(Float otherSrRepeaterTotal) {
		this.otherSrRepeaterTotal = otherSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrRepeaterUnitTotal
	 */
	public String getOtherSrRepeaterUnitTotalText() {
		return otherSrRepeaterUnitTotal != null ? GrStr.fractionSpace(otherSrRepeaterUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrRepeaterUnitTotal セットする otherSrRepeaterUnitTotal
	 */
	public void setOtherSrRepeaterUnitTotal(Float otherSrRepeaterUnitTotal) {
		this.otherSrRepeaterUnitTotal = otherSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return otherSrRepeaterAmount
	 */
	public String getOtherSrRepeaterAmountText() {
		return otherSrRepeaterAmount != null ? GrStr.fractionSpace(otherSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param otherSrRepeaterAmount セットする otherSrRepeaterAmount
	 */
	public void setOtherSrRepeaterAmount(Float otherSrRepeaterAmount) {
		this.otherSrRepeaterAmount = otherSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrFirstHeadCount
	 */
	public String getAllsSrFirstHeadCountText() {
		return allsSrFirstHeadCount != null ? GrStr.fractionSpace(allsSrFirstHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrFirstHeadCount セットする allsSrFirstHeadCount
	 */
	public void setAllsSrFirstHeadCount(Float allsSrFirstHeadCount) {
		this.allsSrFirstHeadCount = allsSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrFirstTotal
	 */
	public String getAllsSrFirstTotalText() {
		return allsSrFirstTotal != null ? GrStr.fractionSpace(allsSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrFirstTotal セットする allsSrFirstTotal
	 */
	public void setAllsSrFirstTotal(Float allsSrFirstTotal) {
		this.allsSrFirstTotal = allsSrFirstTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrFirstUnitTotal
	 */
	public String getAllsSrFirstUnitTotalText() {
		return allsSrFirstUnitTotal != null ? GrStr.fractionSpace(allsSrFirstUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrFirstUnitTotal セットする allsSrFirstUnitTotal
	 */
	public void setAllsSrFirstUnitTotal(Float allsSrFirstUnitTotal) {
		this.allsSrFirstUnitTotal = allsSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrFirstAmount
	 */
	public String getAllsSrFirstAmountText() {
		return allsSrFirstAmount != null ? GrStr.fractionSpace(allsSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrFirstAmount セットする allsSrFirstAmount
	 */
	public void setAllsSrFirstAmount(Float allsSrFirstAmount) {
		this.allsSrFirstAmount = allsSrFirstAmount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrRepeaterHeadCount
	 */
	public String getAllsSrRepeaterHeadCountText() {
		return allsSrRepeaterHeadCount != null ? GrStr.fractionSpace(allsSrRepeaterHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrRepeaterHeadCount セットする allsSrRepeaterHeadCount
	 */
	public void setAllsSrRepeaterHeadCount(Float allsSrRepeaterHeadCount) {
		this.allsSrRepeaterHeadCount = allsSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrRepeaterTotal
	 */
	public String getAllsSrRepeaterTotalText() {
		return allsSrRepeaterTotal != null ? GrStr.fractionSpace(allsSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrRepeaterTotal セットする allsSrRepeaterTotal
	 */
	public void setAllsSrRepeaterTotal(Float allsSrRepeaterTotal) {
		this.allsSrRepeaterTotal = allsSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrRepeaterUnitTotal
	 */
	public String getAllsSrRepeaterUnitTotalText() {
		return allsSrRepeaterUnitTotal != null ? GrStr.fractionSpace(allsSrRepeaterUnitTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrRepeaterUnitTotal セットする allsSrRepeaterUnitTotal
	 */
	public void setAllsSrRepeaterUnitTotal(Float allsSrRepeaterUnitTotal) {
		this.allsSrRepeaterUnitTotal = allsSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @return allsSrRepeaterAmount
	 */
	public String getAllsSrRepeaterAmountText() {
		return allsSrRepeaterAmount != null ? GrStr.fractionSpace(allsSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @author shimajiri;2010/12/30
	 * @param allsSrRepeaterAmount セットする allsSrRepeaterAmount
	 */
	public void setAllsSrRepeaterAmount(Float allsSrRepeaterAmount) {
		this.allsSrRepeaterAmount = allsSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srSalRepeaterTotal
	 */
	public Float getSrSalRepeaterTotal() {
		return srSalRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srSalRepeaterTotal セットする srSalRepeaterTotal
	 */
	public void setSrSalRepeaterTotal(Float srSalRepeaterTotal) {
		this.srSalRepeaterTotal = srSalRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srRepeaterHeadCount
	 */
	public Float getSrRepeaterHeadCount() {
		return srRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srRepeaterHeadCount セットする srRepeaterHeadCount
	 */
	public void setSrRepeaterHeadCount(Float srRepeaterHeadCount) {
		this.srRepeaterHeadCount = srRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srRepeaterUnitTotal
	 */
	public Float getSrRepeaterUnitTotal() {
		return srRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srRepeaterUnitTotal セットする srRepeaterUnitTotal
	 */
	public void setSrRepeaterUnitTotal(Float srRepeaterUnitTotal) {
		this.srRepeaterUnitTotal = srRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srRepeaterAmount
	 */
	public Float getSrRepeaterAmount() {
		return srRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srRepeaterAmount セットする srRepeaterAmount
	 */
	public void setSrRepeaterAmount(Float srRepeaterAmount) {
		this.srRepeaterAmount = srRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srSalFirstTotal
	 */
	public Float getSrSalFirstTotal() {
		return srSalFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srSalFirstTotal セットする srSalFirstTotal
	 */
	public void setSrSalFirstTotal(Float srSalFirstTotal) {
		this.srSalFirstTotal = srSalFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srFirstHeadCount
	 */
	public Float getSrFirstHeadCount() {
		return srFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srFirstHeadCount セットする srFirstHeadCount
	 */
	public void setSrFirstHeadCount(Float srFirstHeadCount) {
		this.srFirstHeadCount = srFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srFirstUnitTotal
	 */
	public Float getSrFirstUnitTotal() {
		return srFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srFirstUnitTotal セットする srFirstUnitTotal
	 */
	public void setSrFirstUnitTotal(Float srFirstUnitTotal) {
		this.srFirstUnitTotal = srFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @return srFirstAmount
	 */
	public Float getSrFirstAmount() {
		return srFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/10
	 * @param srFirstAmount セットする srFirstAmount
	 */
	public void setSrFirstAmount(Float srFirstAmount) {
		this.srFirstAmount = srFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSalTotalPerHeadCnt
	 */
	public Float getMensSalTotalPerHeadCnt() {
		return mensSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSadAmountPerHeadCnt
	 */
	public Float getMensSadAmountPerHeadCnt() {
		return mensSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSalTotalPerGroupCnt
	 */
	public Float getMensSalTotalPerGroupCnt() {
		return mensSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSadAmountPerGroupCnt
	 */
	public Float getMensSadAmountPerGroupCnt() {
		return mensSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSumSalHeadCount
	 */
	public Float getMensSumSalHeadCount() {
		return mensSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSumSalTotal
	 */
	public Float getMensSumSalTotal() {
		return mensSumSalTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensHeadCntPerSeatCnt
	 */
	public Float getMensHeadCntPerSeatCnt() {
		return mensHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrFirstHeadCount
	 */
	public Float getMensSrFirstHeadCount() {
		return mensSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrFirstTotal
	 */
	public Float getMensSrFirstTotal() {
		return mensSrFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrFirstUnitTotal
	 */
	public Float getMensSrFirstUnitTotal() {
		return mensSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrFirstAmount
	 */
	public Float getMensSrFirstAmount() {
		return mensSrFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrRepeaterHeadCount
	 */
	public Float getMensSrRepeaterHeadCount() {
		return mensSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrRepeaterTotal
	 */
	public Float getMensSrRepeaterTotal() {
		return mensSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrRepeaterUnitTotal
	 */
	public Float getMensSrRepeaterUnitTotal() {
		return mensSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return mensSrRepeaterAmount
	 */
	public Float getMensSrRepeaterAmount() {
		return mensSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSalTotalPerHeadCnt
	 */
	public Float getWemensSalTotalPerHeadCnt() {
		return wemensSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSadAmountPerHeadCnt
	 */
	public Float getWemensSadAmountPerHeadCnt() {
		return wemensSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSalTotalPerGroupCnt
	 */
	public Float getWemensSalTotalPerGroupCnt() {
		return wemensSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSadAmountPerGroupCnt
	 */
	public Float getWemensSadAmountPerGroupCnt() {
		return wemensSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSumSalHeadCount
	 */
	public Float getWemensSumSalHeadCount() {
		return wemensSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSumSalTotal
	 */
	public Float getWemensSumSalTotal() {
		return wemensSumSalTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensHeadCntPerSeatCnt
	 */
	public Float getWemensHeadCntPerSeatCnt() {
		return wemensHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrFirstHeadCount
	 */
	public Float getWemensSrFirstHeadCount() {
		return wemensSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrFirstTotal
	 */
	public Float getWemensSrFirstTotal() {
		return wemensSrFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrFirstUnitTotal
	 */
	public Float getWemensSrFirstUnitTotal() {
		return wemensSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrFirstAmount
	 */
	public Float getWemensSrFirstAmount() {
		return wemensSrFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrRepeaterHeadCount
	 */
	public Float getWemensSrRepeaterHeadCount() {
		return wemensSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrRepeaterTotal
	 */
	public Float getWemensSrRepeaterTotal() {
		return wemensSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrRepeaterUnitTotal
	 */
	public Float getWemensSrRepeaterUnitTotal() {
		return wemensSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return wemensSrRepeaterAmount
	 */
	public Float getWemensSrRepeaterAmount() {
		return wemensSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSalTotalPerHeadCnt
	 */
	public Float getOtherSalTotalPerHeadCnt() {
		return otherSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSadAmountPerHeadCnt
	 */
	public Float getOtherSadAmountPerHeadCnt() {
		return otherSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSalTotalPerGroupCnt
	 */
	public Float getOtherSalTotalPerGroupCnt() {
		return otherSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSadAmountPerGroupCnt
	 */
	public Float getOtherSadAmountPerGroupCnt() {
		return otherSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSumSalHeadCount
	 */
	public Float getOtherSumSalHeadCount() {
		return otherSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSumSalTotal
	 */
	public Float getOtherSumSalTotal() {
		return otherSumSalTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherHeadCntPerSeatCnt
	 */
	public Float getOtherHeadCntPerSeatCnt() {
		return otherHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrFirstHeadCount
	 */
	public Float getOtherSrFirstHeadCount() {
		return otherSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrFirstTotal
	 */
	public Float getOtherSrFirstTotal() {
		return otherSrFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrFirstUnitTotal
	 */
	public Float getOtherSrFirstUnitTotal() {
		return otherSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrFirstAmount
	 */
	public Float getOtherSrFirstAmount() {
		return otherSrFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrRepeaterHeadCount
	 */
	public Float getOtherSrRepeaterHeadCount() {
		return otherSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrRepeaterTotal
	 */
	public Float getOtherSrRepeaterTotal() {
		return otherSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrRepeaterUnitTotal
	 */
	public Float getOtherSrRepeaterUnitTotal() {
		return otherSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return otherSrRepeaterAmount
	 */
	public Float getOtherSrRepeaterAmount() {
		return otherSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSalTotalPerHeadCnt
	 */
	public Float getAllsSalTotalPerHeadCnt() {
		return allsSalTotalPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSadAmountPerHeadCnt
	 */
	public Float getAllsSadAmountPerHeadCnt() {
		return allsSadAmountPerHeadCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSalTotalPerGroupCnt
	 */
	public Float getAllsSalTotalPerGroupCnt() {
		return allsSalTotalPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSadAmountPerGroupCnt
	 */
	public Float getAllsSadAmountPerGroupCnt() {
		return allsSadAmountPerGroupCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSumSalHeadCount
	 */
	public Float getAllsSumSalHeadCount() {
		return allsSumSalHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSumSalTotal
	 */
	public Float getAllsSumSalTotal() {
		return allsSumSalTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsHeadCntPerSeatCnt
	 */
	public Float getAllsHeadCntPerSeatCnt() {
		return allsHeadCntPerSeatCnt;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrFirstHeadCount
	 */
	public Float getAllsSrFirstHeadCount() {
		return allsSrFirstHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrFirstTotal
	 */
	public Float getAllsSrFirstTotal() {
		return allsSrFirstTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrFirstUnitTotal
	 */
	public Float getAllsSrFirstUnitTotal() {
		return allsSrFirstUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrFirstAmount
	 */
	public Float getAllsSrFirstAmount() {
		return allsSrFirstAmount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrRepeaterHeadCount
	 */
	public Float getAllsSrRepeaterHeadCount() {
		return allsSrRepeaterHeadCount;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrRepeaterTotal
	 */
	public Float getAllsSrRepeaterTotal() {
		return allsSrRepeaterTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrRepeaterUnitTotal
	 */
	public Float getAllsSrRepeaterUnitTotal() {
		return allsSrRepeaterUnitTotal;
	}

	/**
	 * @author shimajiri;2011/01/11
	 * @return allsSrRepeaterAmount
	 */
	public Float getAllsSrRepeaterAmount() {
		return allsSrRepeaterAmount;
	}	
	
}
