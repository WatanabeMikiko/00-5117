/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

import jp.co.groony.util.GrStr;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上動向集計DTO
 * @author h.ikemoto
 *
 */
@Bean(table="sales_trend_total")
public class SalesTrendTotalDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 499749621167932878L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業曜日
	 */
	private Integer weekCd;
	/**
	 * 営業日
	 */
	private Date openDate;
	/**
	 * 休日フラグ
	 */
	private Boolean holidayFlg;
	/**
	 * 座席フラグ
	 */
	private Boolean seatFlg;
	/**
	 * 売上フラグ
	 */
	private Boolean salFlg;
	/**
	 * 男性_客席回転数
	 */
	private Float mensHeadCntPerSeatCnt;
	/**
	 * 男性_一人当たり単価
	 */
	private Float mensSalTotalPerHeadCnt;
	/**
	 * 男性_一人当たり注文商品数
	 */
	private Float mensSadAmountPerHeadCnt;
	/**
	 * 男性_一組あたり単価
	 */
	private Float mensSalTotalPerGroupCnt;
	/**
	 * 男性_一組あたり注文商品数
	 */
	private Float mensSadAmountPerGroupCnt;
	/**
	 * 男性_全顧客_客数
	 */
	private Float mensSumSalHeadCount;
	/**
	 * 男性_全顧客_売上
	 */
	private Float mensSumSalTotal;
	/**
	 * 男性_新規客_客数
	 */
	private Float mensSrFirstHeadCount;
	/**
	 * 男性_新規客_売上
	 */
	private Float mensSrFirstTotal;
	/**
	 * 男性_新規客-単価
	 */
	private Float mensSrFirstUnitTotal;
	/**
	 * 男性_新規客-一人当たり注文数
	 */
	private Float mensSrFirstAmount;
	/**
	 * 男性_リピート客_客数
	 */
	private Float mensSrRepeaterHeadCount;
	/**
	 * 男性_リピート客_客数
	 */
	private Float mensSrRepeaterTotal;
	/**
	 * 男性_リピート客-単価
	 */
	private Float mensSrRepeaterUnitTotal;
	/**
	 * 男性_リピート客-一人当たり注文数
	 */
	private Float mensSrRepeaterAmount;
	/**
	 * 女性_客席回転数
	 */
	private Float wemensHeadCntPerSeatCnt;
	/**
	 * 女性_一人当たり単価
	 */
	private Float wemensSalTotalPerHeadCnt;
	/**
	 * 女性_一人当たり注文商品数
	 */
	private Float wemensSadAmountPerHeadCnt;
	/**
	 * 女性_一組あたり単価
	 */
	private Float wemensSalTotalPerGroupCnt;
	/**
	 * 女性_一組あたり注文商品数
	 */
	private Float wemensSadAmountPerGroupCnt;
	/**
	 * 女性_全顧客_客数
	 */
	private Float wemensSumSalHeadCount;
	/**
	 * 女性_全顧客_売上
	 */
	private Float wemensSumSalTotal;
	/**
	 * 女性_新規客_客数
	 */
	private Float wemensSrFirstHeadCount;
	/**
	 * 女性_新規客_売上
	 */
	private Float wemensSrFirstTotal;
	/**
	 * 女性_新規客-単価
	 */
	private Float wemensSrFirstUnitTotal;
	/**
	 * 女性_新規客-一人当たり注文数
	 */
	private Float wemensSrFirstAmount;
	/**
	 * 女性_リピート客_客数
	 */
	private Float wemensSrRepeaterHeadCount;
	/**
	 * 女性_リピート客_売上
	 */
	private Float wemensSrRepeaterTotal;
	/**
	 * 女性_リピート客-単価
	 */
	private Float wemensSrRepeaterUnitTotal;
	/**
	 * 女性_リピート客-一人当たり注文数
	 */
	private Float wemensSrRepeaterAmount;
	/**
	 * その他_客席回転数
	 */
	private Float otherHeadCntPerSeatCnt;
	/**
	 * その他_一人当たり単価
	 */
	private Float otherSalTotalPerHeadCnt;
	/**
	 * その他_一人当たり注文商品数
	 */
	private Float otherSadAmountPerHeadCnt;
	/**
	 * その他_一組あたり単価
	 */
	private Float otherSalTotalPerGroupCnt;
	/**
	 * その他_一組あたり注文商品数
	 */
	private Float otherSadAmountPerGroupCnt;
	/**
	 * その他_全顧客_客数
	 */
	private Float otherSumSalHeadCount;
	/**
	 * その他_全顧客_売上
	 */
	private Float otherSumSalTotal;
	/**
	 * その他_新規客_客数
	 */
	private Float otherSrFirstHeadCount;
	/**
	 * その他_新規客_売上
	 */
	private Float otherSrFirstTotal;
	/**
	 * その他_新規客-単価
	 */
	private Float otherSrFirstUnitTotal;
	/**
	 * その他_新規客-一人当たり注文数
	 */
	private Float otherSrFirstAmount;
	/**
	 * その他_リピート客_客数
	 */
	private Float otherSrRepeaterHeadCount;
	/**
	 *　その他_リピート客_売上
	 */
	private Float otherSrRepeaterTotal;
	/**
	 * その他_リピート客-単価
	 */
	private Float otherSrRepeaterUnitTotal;
	/**
	 * その他_リピート客-一人当たり注文数
	 */
	private Float otherSrRepeaterAmount;
	/**
	 * 全体_客席回転数
	 */
	private Float allsHeadCntPerSeatCnt;
	/**
	 * 全体_一人当たり単価
	 */
	private Float allsSalTotalPerHeadCnt;
	/**
	 * 全体_一人当たり注文商品数
	 */
	private Float allsSadAmountPerHeadCnt;
	/**
	 * 全体_一組あたり単価
	 */
	private Float allsSalTotalPerGroupCnt;
	/**
	 * 全体_一組あたり注文商品数
	 */
	private Float allsSadAmountPerGroupCnt;
	/**
	 * 全体_全顧客_客数
	 */
	private Float allsSumSalHeadCount;
	/**
	 * 全体_全顧客_売上
	 */
	private Float allsSumSalTotal;
	/**
	 * 全体_新規客_客数
	 */
	private Float allsSrFirstHeadCount;
	/**
	 * 全体_新規客_売上
	 */
	private Float allsSrFirstTotal;
	/**
	 * 男性_新規客-単価
	 */
	private Float allsSrFirstUnitTotal;
	/**
	 * 男性_新規客-一人当たり注文数
	 */
	private Float allsSrFirstAmount;
	/**
	 * 全体_リピート客_客数
	 */
	private Float allsSrRepeaterHeadCount;
	/**
	 * 全体_リピート客_売上
	 */
	private Float allsSrRepeaterTotal;
	/**
	 * 全体_リピート客-単価
	 */
	private Float allsSrRepeaterUnitTotal;
	/**
	 * 全体_リピート客-一人当たり注文数
	 */
	private Float allsSrRepeaterAmount;


	/**
	 * 曜日テキスト
	 */
	private String weekText;

	/**
	 * 客席回転数(Hmma02209,Hmma02219)
	 */
	private Float headCntPerSeatCnt;

	/**
	 * 一組あたり注文商品数(Hmma02218,Hmma02219)
	 */
	private Float sadAmountPerGroupCnt;

	/**
	 * 一人当たり注文商品数(Hmma02208,Hmma02219)
	 */
	private Float sadAmountPerHeadCnt;

	/**
	 * 一組あたり単価(Hmma02217,Hmma02219)
	 */
	private Float salTotalPerGroupCnt;

	/**
	 * 一人当たり単価(Hmma02207,Hmma02219)
	 */
	private Float salTotalPerHeadCnt;


	/**
	 * 来店客数(Hmma02209,Hmma02210,Hmma02219)
	 */
	private Float sumSalHeadCount;

	/**
	 * 座席数(Hmma02209)
	 */
	private Float scSeatCount;

	/**
	 * 売上高(Hmma02211,Hmma02219)
	 */
	private Float sumSalTotal;



	private Float allsSrFirstUnitAmount;

	private Float allsSrRepeaterUnitAmount;

	private Float mensSrFirstUnitAmount;

	private Float mensSrRepeaterUnitAmount;

	private Float wemensSrFirstUnitAmount;

	private Float wemensSrRepeaterUnitAmount;

	private Float otherSrFirstUnitAmount;

	private Float otherSrRepeaterUnitAmount;


	/**
	 * 新規客入客
	 * @author shimajiri;2011/01/10
	 */
	private Float srFirstHeadCount;

	/**
	 * 新規客売上
	 * @author shimajiri;2011/01/10
	 */
	private Float srSalFirstTotal;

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

	/**
	 * リピート客入客
	 * @author shimajiri;2011/01/10
	 */
	private Float srRepeaterHeadCount;

	/**
	 * リピート客売上
	 * @author shimajiri;2011/01/10
	 */
	private Float srSalRepeaterTotal;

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
	 * @return allsSrFirstUnitAmount
	 */
	public Float getAllsSrFirstUnitAmount() {
		return allsSrFirstUnitAmount;
	}

	/**
	 * @param allsSrFirstUnitAmount セットする allsSrFirstUnitAmount
	 */
	public void setAllsSrFirstUnitAmount(Float allsSrFirstUnitAmount) {
		this.allsSrFirstUnitAmount = allsSrFirstUnitAmount;
	}

	/**
	 * @return allsSrRepeaterUnitAmount
	 */
	public Float getAllsSrRepeaterUnitAmount() {
		return allsSrRepeaterUnitAmount;
	}

	/**
	 * @param allsSrRepeaterUnitAmount セットする allsSrRepeaterUnitAmount
	 */
	public void setAllsSrRepeaterUnitAmount(Float allsSrRepeaterUnitAmount) {
		this.allsSrRepeaterUnitAmount = allsSrRepeaterUnitAmount;
	}

	/**
	 * @return mensSrFirstUnitAmount
	 */
	public Float getMensSrFirstUnitAmount() {
		return mensSrFirstUnitAmount;
	}

	/**
	 * @param mensSrFirstUnitAmount セットする mensSrFirstUnitAmount
	 */
	public void setMensSrFirstUnitAmount(Float mensSrFirstUnitAmount) {
		this.mensSrFirstUnitAmount = mensSrFirstUnitAmount;
	}

	/**
	 * @return mensSrRepeaterUnitAmount
	 */
	public Float getMensSrRepeaterUnitAmount() {
		return mensSrRepeaterUnitAmount;
	}

	/**
	 * @param mensSrRepeaterUnitAmount セットする mensSrRepeaterUnitAmount
	 */
	public void setMensSrRepeaterUnitAmount(Float mensSrRepeaterUnitAmount) {
		this.mensSrRepeaterUnitAmount = mensSrRepeaterUnitAmount;
	}

	/**
	 * @return wemensSrFirstUnitAmount
	 */
	public Float getWemensSrFirstUnitAmount() {
		return wemensSrFirstUnitAmount;
	}

	/**
	 * @param wemensSrFirstUnitAmount セットする wemensSrFirstUnitAmount
	 */
	public void setWemensSrFirstUnitAmount(Float wemensSrFirstUnitAmount) {
		this.wemensSrFirstUnitAmount = wemensSrFirstUnitAmount;
	}

	/**
	 * @return wemensSrRepeaterUnitAmount
	 */
	public Float getWemensSrRepeaterUnitAmount() {
		return wemensSrRepeaterUnitAmount;
	}

	/**
	 * @param wemensSrRepeaterUnitAmount セットする wemensSrRepeaterUnitAmount
	 */
	public void setWemensSrRepeaterUnitAmount(Float wemensSrRepeaterUnitAmount) {
		this.wemensSrRepeaterUnitAmount = wemensSrRepeaterUnitAmount;
	}

	/**
	 * @return otherSrFirstUnitAmount
	 */
	public Float getOtherSrFirstUnitAmount() {
		return otherSrFirstUnitAmount;
	}

	/**
	 * @param otherSrFirstUnitAmount セットする otherSrFirstUnitAmount
	 */
	public void setOtherSrFirstUnitAmount(Float otherSrFirstUnitAmount) {
		this.otherSrFirstUnitAmount = otherSrFirstUnitAmount;
	}

	/**
	 * @return otherSrRepeaterUnitAmount
	 */
	public Float getOtherSrRepeaterUnitAmount() {
		return otherSrRepeaterUnitAmount;
	}

	/**
	 * @param otherSrRepeaterUnitAmount セットする otherSrRepeaterUnitAmount
	 */
	public void setOtherSrRepeaterUnitAmount(Float otherSrRepeaterUnitAmount) {
		this.otherSrRepeaterUnitAmount = otherSrRepeaterUnitAmount;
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
	 * @return weekCd
	 */
	@Column("week_cd")
	public Integer getWeekCd() {
		return weekCd;
	}

	/**
	 * @param weekCd セットする weekCd
	 */
	public void setWeekCd(Integer weekCd) {
		this.weekCd = weekCd;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public Date getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return scSeatCount
	 */
	@Column("sc_seat_count")
	public Float getScSeatCount() {
		return scSeatCount;
	}

	/**
	 * @param scSeatCount セットする scSeatCount
	 */
	public void setScSeatCount(Float scSeatCount) {
		this.scSeatCount = scSeatCount;
	}

	/**
	 * @return holidayFlg
	 */
	@Column("holiday_flg")
	public Boolean isHolidayFlg() {
		return holidayFlg;
	}

	/**
	 * @param holidayFlg セットする holidayFlg
	 */
	public void setHolidayFlg(Boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}

	/**
	 * @return seatFlg
	 */
	@Column("seat_flg")
	public Boolean isSeatFlg() {
		return seatFlg;
	}

	/**
	 * @param seatFlg セットする seatFlg
	 */
	public void setSeatFlg(Boolean seatFlg) {
		this.seatFlg = seatFlg;
	}

	/**
	 * @return salFlg
	 */
	@Column("sal_flg")
	public Boolean isSalFlg() {
		return salFlg;
	}

	/**
	 * @param salFlg セットする salFlg
	 */
	public void setSalFlg(Boolean salFlg) {
		this.salFlg = salFlg;
	}

	/**
	 * @return mensHeadCntPerSeatCnt
	 */
	@Column("mens_head_cnt_per_seat_cnt")
	public Float getMensHeadCntPerSeatCnt() {
		return mensHeadCntPerSeatCnt;
	}

	/**
	 * @param mensHeadCntPerSeatCnt セットする mensHeadCntPerSeatCnt
	 */
	public void setMensHeadCntPerSeatCnt(Float mensHeadCntPerSeatCnt) {
		this.mensHeadCntPerSeatCnt = mensHeadCntPerSeatCnt;
	}

	/**
	 * @return mensSalTotalPerHeadCnt
	 */
	@Column("mens_sal_total_per_head_cnt")
	public Float getMensSalTotalPerHeadCnt() {
		return mensSalTotalPerHeadCnt;
	}

	/**
	 * @param mensSalTotalPerHeadCnt セットする mensSalTotalPerHeadCnt
	 */
	public void setMensSalTotalPerHeadCnt(Float mensSalTotalPerHeadCnt) {
		this.mensSalTotalPerHeadCnt = mensSalTotalPerHeadCnt;
	}

	/**
	 * @return mensSadAmountPerHeadCnt
	 */
	@Column("mens_sad_amount_per_head_cnt")
	public Float getMensSadAmountPerHeadCnt() {
		return mensSadAmountPerHeadCnt;
	}

	/**
	 * @param mensSadAmountPerHeadCnt セットする mensSadAmountPerHeadCnt
	 */
	public void setMensSadAmountPerHeadCnt(Float mensSadAmountPerHeadCnt) {
		this.mensSadAmountPerHeadCnt = mensSadAmountPerHeadCnt;
	}

	/**
	 * @return mensSalTotalPerGroupCnt
	 */
	@Column("mens_sal_total_per_group_cnt")
	public Float getMensSalTotalPerGroupCnt() {
		return mensSalTotalPerGroupCnt;
	}

	/**
	 * @param mensSalTotalPerGroupCnt セットする mensSalTotalPerGroupCnt
	 */
	public void setMensSalTotalPerGroupCnt(Float mensSalTotalPerGroupCnt) {
		this.mensSalTotalPerGroupCnt = mensSalTotalPerGroupCnt;
	}

	/**
	 * @return mensSadAmountPerGroupCnt
	 */
	@Column("mens_sad_amount_per_group_cnt")
	public Float getMensSadAmountPerGroupCnt() {
		return mensSadAmountPerGroupCnt;
	}

	/**
	 * @param mensSadAmountPerGroupCnt セットする mensSadAmountPerGroupCnt
	 */
	public void setMensSadAmountPerGroupCnt(Float mensSadAmountPerGroupCnt) {
		this.mensSadAmountPerGroupCnt = mensSadAmountPerGroupCnt;
	}

	/**
	 * @return mensSumSalHeadCount
	 */
	@Column("mens_sum_sal_head_count")
	public Float getMensSumSalHeadCount() {
		return mensSumSalHeadCount;
	}

	/**
	 * @param mensSumSalHeadCount セットする mensSumSalHeadCount
	 */
	public void setMensSumSalHeadCount(Float mensSumSalHeadCount) {
		this.mensSumSalHeadCount = mensSumSalHeadCount;
	}

	/**
	 * @return mensSumSalTotal
	 */
	@Column("mens_sum_sal_total")
	public Float getMensSumSalTotal() {
		return mensSumSalTotal;
	}

	/**
	 * @param mensSumSalTotal セットする mensSumSalTotal
	 */
	public void setMensSumSalTotal(Float mensSumSalTotal) {
		this.mensSumSalTotal = mensSumSalTotal;
	}

	/**
	 * @return mensSrFirstHeadCount
	 */
	@Column("mens_sr_first_head_count")
	public Float getMensSrFirstHeadCount() {
		return mensSrFirstHeadCount;
	}

	/**
	 * @param mensSrFirstHeadCount セットする mensSrFirstHeadCount
	 */
	public void setMensSrFirstHeadCount(Float mensSrFirstHeadCount) {
		this.mensSrFirstHeadCount = mensSrFirstHeadCount;
	}

	/**
	 * @return mensSrFirstTotal
	 */
	@Column("mens_sr_first_total")
	public Float getMensSrFirstTotal() {
		return mensSrFirstTotal;
	}

	/**
	 * @param mensSrFirstTotal セットする mensSrFirstTotal
	 */
	public void setMensSrFirstTotal(Float mensSrFirstTotal) {
		this.mensSrFirstTotal = mensSrFirstTotal;
	}

	/**
	 * @return mensSrFirstUnitTotal
	 */
	@Column("mens_sr_first_unit_total")
	public Float getMensSrFirstUnitTotal() {
		return mensSrFirstUnitTotal;
	}

	/**
	 * @param mensSrFirstUnitTotal セットする mensSrFirstUnitTotal
	 */
	public void setMensSrFirstUnitTotal(Float mensSrFirstUnitTotal) {
		this.mensSrFirstUnitTotal = mensSrFirstUnitTotal;
	}

	/**
	 * @return mensSrFirstAmount
	 */
	@Column("mens_sr_first_amount")
	public Float getMensSrFirstAmount() {
		return mensSrFirstAmount;
	}

	/**
	 * @param mensSrFirstAmount セットする mensSrFirstAmount
	 */
	public void setMensSrFirstAmount(Float mensSrFirstAmount) {
		this.mensSrFirstAmount = mensSrFirstAmount;
	}

	/**
	 * @return mensSrRepeaterHeadCount
	 */
	@Column("mens_sr_repeater_head_count")
	public Float getMensSrRepeaterHeadCount() {
		return mensSrRepeaterHeadCount;
	}

	/**
	 * @param mensSrRepeaterHeadCount セットする mensSrRepeaterHeadCount
	 */
	public void setMensSrRepeaterHeadCount(Float mensSrRepeaterHeadCount) {
		this.mensSrRepeaterHeadCount = mensSrRepeaterHeadCount;
	}

	/**
	 * @return mensSrRepeaterTotal
	 */
	@Column("mens_sr_repeater_total")
	public Float getMensSrRepeaterTotal() {
		return mensSrRepeaterTotal;
	}

	/**
	 * @param mensSrRepeaterTotal セットする mensSrRepeaterTotal
	 */
	public void setMensSrRepeaterTotal(Float mensSrRepeaterTotal) {
		this.mensSrRepeaterTotal = mensSrRepeaterTotal;
	}

	/**
	 * @return mensSrRepeaterUnitTotal
	 */
	@Column("mens_sr_repeater_unit_total")
	public Float getMensSrRepeaterUnitTotal() {
		return mensSrRepeaterUnitTotal;
	}

	/**
	 * @param mensSrRepeaterUnitTotal セットする mensSrRepeaterUnitTotal
	 */
	public void setMensSrRepeaterUnitTotal(Float mensSrRepeaterUnitTotal) {
		this.mensSrRepeaterUnitTotal = mensSrRepeaterUnitTotal;
	}

	/**
	 * @return mensSrRepeaterAmount
	 */
	@Column("mens_sr_repeater_amount")
	public Float getMensSrRepeaterAmount() {
		return mensSrRepeaterAmount;
	}

	/**
	 * @param mensSrRepeaterAmount セットする mensSrRepeaterAmount
	 */
	public void setMensSrRepeaterAmount(Float mensSrRepeaterAmount) {
		this.mensSrRepeaterAmount = mensSrRepeaterAmount;
	}

	/**
	 * @return wemensHeadCntPerSeatCnt
	 */
	@Column("wemens_head_cnt_per_seat_cnt")
	public Float getWemensHeadCntPerSeatCnt() {
		return wemensHeadCntPerSeatCnt;
	}

	/**
	 * @param wemensHeadCntPerSeatCnt セットする wemensHeadCntPerSeatCnt
	 */
	public void setWemensHeadCntPerSeatCnt(Float wemensHeadCntPerSeatCnt) {
		this.wemensHeadCntPerSeatCnt = wemensHeadCntPerSeatCnt;
	}

	/**
	 * @return wemensSalTotalPerHeadCnt
	 */
	@Column("wemens_sal_total_per_head_cnt")
	public Float getWemensSalTotalPerHeadCnt() {
		return wemensSalTotalPerHeadCnt;
	}

	/**
	 * @param wemensSalTotalPerHeadCnt セットする wemensSalTotalPerHeadCnt
	 */
	public void setWemensSalTotalPerHeadCnt(Float wemensSalTotalPerHeadCnt) {
		this.wemensSalTotalPerHeadCnt = wemensSalTotalPerHeadCnt;
	}

	/**
	 * @return wemensSadAmountPerHeadCnt
	 */
	@Column("wemens_sad_amount_per_head_cnt")
	public Float getWemensSadAmountPerHeadCnt() {
		return wemensSadAmountPerHeadCnt;
	}

	/**
	 * @param wemensSadAmountPerHeadCnt セットする wemensSadAmountPerHeadCnt
	 */
	public void setWemensSadAmountPerHeadCnt(
			Float wemensSadAmountPerHeadCnt) {
		this.wemensSadAmountPerHeadCnt = wemensSadAmountPerHeadCnt;
	}

	/**
	 * @return wemensSalTotalPerGroupCnt
	 */
	@Column("wemens_sal_total_per_group_cnt")
	public Float getWemensSalTotalPerGroupCnt() {
		return wemensSalTotalPerGroupCnt;
	}

	/**
	 * @param wemensSalTotalPerGroupCnt セットする wemensSalTotalPerGroupCnt
	 */
	public void setWemensSalTotalPerGroupCnt(
			Float wemensSalTotalPerGroupCnt) {
		this.wemensSalTotalPerGroupCnt = wemensSalTotalPerGroupCnt;
	}

	/**
	 * @return wemensSadAmountPerGroupCnt
	 */
	@Column("wemens_sad_amount_per_group_cnt")
	public Float getWemensSadAmountPerGroupCnt() {
		return wemensSadAmountPerGroupCnt;
	}

	/**
	 * @param wemensSadAmountPerGroupCnt セットする wemensSadAmountPerGroupCnt
	 */
	public void setWemensSadAmountPerGroupCnt(
			Float wemensSadAmountPerGroupCnt) {
		this.wemensSadAmountPerGroupCnt = wemensSadAmountPerGroupCnt;
	}

	/**
	 * @return wemensSumSalHeadCount
	 */
	@Column("wemens_sum_sal_head_count")
	public Float getWemensSumSalHeadCount() {
		return wemensSumSalHeadCount;
	}

	/**
	 * @param wemensSumSalHeadCount セットする wemensSumSalHeadCount
	 */
	public void setWemensSumSalHeadCount(Float wemensSumSalHeadCount) {
		this.wemensSumSalHeadCount = wemensSumSalHeadCount;
	}

	/**
	 * @return wemensSumSalTotal
	 */
	@Column("wemens_sum_sal_total")
	public Float getWemensSumSalTotal() {
		return wemensSumSalTotal;
	}

	/**
	 * @param wemensSumSalTotal セットする wemensSumSalTotal
	 */
	public void setWemensSumSalTotal(Float wemensSumSalTotal) {
		this.wemensSumSalTotal = wemensSumSalTotal;
	}

	/**
	 * @return wemensSrFirstHeadCount
	 */
	@Column("wemens_sr_first_head_count")
	public Float getWemensSrFirstHeadCount() {
		return wemensSrFirstHeadCount;
	}

	/**
	 * @param wemensSrFirstHeadCount セットする wemensSrFirstHeadCount
	 */
	public void setWemensSrFirstHeadCount(Float wemensSrFirstHeadCount) {
		this.wemensSrFirstHeadCount = wemensSrFirstHeadCount;
	}

	/**
	 * @return wemensSrFirstTotal
	 */
	@Column("wemens_sr_first_total")
	public Float getWemensSrFirstTotal() {
		return wemensSrFirstTotal;
	}

	/**
	 * @param wemensSrFirstTotal セットする wemensSrFirstTotal
	 */
	public void setWemensSrFirstTotal(Float wemensSrFirstTotal) {
		this.wemensSrFirstTotal = wemensSrFirstTotal;
	}

	/**
	 * @return wemensSrFirstUnitTotal
	 */
	@Column("wemens_sr_first_unit_total")
	public Float getWemensSrFirstUnitTotal() {
		return wemensSrFirstUnitTotal;
	}

	/**
	 * @param wemensSrFirstUnitTotal セットする wemensSrFirstUnitTotal
	 */
	public void setWemensSrFirstUnitTotal(Float wemensSrFirstUnitTotal) {
		this.wemensSrFirstUnitTotal = wemensSrFirstUnitTotal;
	}

	/**
	 * @return wemensSrFirstAmount
	 */
	@Column("wemens_sr_first_amount")
	public Float getWemensSrFirstAmount() {
		return wemensSrFirstAmount;
	}

	/**
	 * @param wemensSrFirstAmount セットする wemensSrFirstAmount
	 */
	public void setWemensSrFirstAmount(Float wemensSrFirstAmount) {
		this.wemensSrFirstAmount = wemensSrFirstAmount;
	}

	/**
	 * @return wemensSrRepeaterHeadCount
	 */
	@Column("wemens_sr_repeater_head_count")
	public Float getWemensSrRepeaterHeadCount() {
		return wemensSrRepeaterHeadCount;
	}

	/**
	 * @param wemensSrRepeaterHeadCount セットする wemensSrRepeaterHeadCount
	 */
	public void setWemensSrRepeaterHeadCount(
			Float wemensSrRepeaterHeadCount) {
		this.wemensSrRepeaterHeadCount = wemensSrRepeaterHeadCount;
	}

	/**
	 * @return wemensSrRepeaterTotal
	 */
	@Column("wemens_sr_repeater_total")
	public Float getWemensSrRepeaterTotal() {
		return wemensSrRepeaterTotal;
	}

	/**
	 * @param wemensSrRepeaterTotal セットする wemensSrRepeaterTotal
	 */
	public void setWemensSrRepeaterTotal(Float wemensSrRepeaterTotal) {
		this.wemensSrRepeaterTotal = wemensSrRepeaterTotal;
	}

	/**
	 * @return wemensSrRepeaterUnitTotal
	 */
	@Column("wemens_sr_repeater_unit_total")
	public Float getWemensSrRepeaterUnitTotal() {
		return wemensSrRepeaterUnitTotal;
	}

	/**
	 * @param wemensSrRepeaterUnitTotal セットする wemensSrRepeaterUnitTotal
	 */
	public void setWemensSrRepeaterUnitTotal(
			Float wemensSrRepeaterUnitTotal) {
		this.wemensSrRepeaterUnitTotal = wemensSrRepeaterUnitTotal;
	}

	/**
	 * @return wemensSrRepeaterAmount
	 */
	@Column("wemens_sr_repeater_amount")
	public Float getWemensSrRepeaterAmount() {
		return wemensSrRepeaterAmount;
	}

	/**
	 * @param wemensSrRepeaterAmount セットする wemensSrRepeaterAmount
	 */
	public void setWemensSrRepeaterAmount(Float wemensSrRepeaterAmount) {
		this.wemensSrRepeaterAmount = wemensSrRepeaterAmount;
	}

	/**
	 * @return otherHeadCntPerSeatCnt
	 */
	@Column("other_head_cnt_per_seat_cnt")
	public Float getOtherHeadCntPerSeatCnt() {
		return otherHeadCntPerSeatCnt;
	}

	/**
	 * @param otherHeadCntPerSeatCnt セットする otherHeadCntPerSeatCnt
	 */
	public void setOtherHeadCntPerSeatCnt(Float otherHeadCntPerSeatCnt) {
		this.otherHeadCntPerSeatCnt = otherHeadCntPerSeatCnt;
	}

	/**
	 * @return otherSalTotalPerHeadCnt
	 */
	@Column("other_sal_total_per_head_cnt")
	public Float getOtherSalTotalPerHeadCnt() {
		return otherSalTotalPerHeadCnt;
	}

	/**
	 * @param otherSalTotalPerHeadCnt セットする otherSalTotalPerHeadCnt
	 */
	public void setOtherSalTotalPerHeadCnt(Float otherSalTotalPerHeadCnt) {
		this.otherSalTotalPerHeadCnt = otherSalTotalPerHeadCnt;
	}

	/**
	 * @return otherSadAmountPerHeadCnt
	 */
	@Column("other_sad_amount_per_head_cnt")
	public Float getOtherSadAmountPerHeadCnt() {
		return otherSadAmountPerHeadCnt;
	}

	/**
	 * @param otherSadAmountPerHeadCnt セットする otherSadAmountPerHeadCnt
	 */
	public void setOtherSadAmountPerHeadCnt(Float otherSadAmountPerHeadCnt) {
		this.otherSadAmountPerHeadCnt = otherSadAmountPerHeadCnt;
	}

	/**
	 * @return otherSaltotalPergroupCnt
	 */
	@Column("other_sal_total_per_group_cnt")
	public Float getOtherSaltotalPergroupCnt() {
		return otherSalTotalPerGroupCnt;
	}

	/**
	 * @param otherSalTotalPerGroupCnt セットする otherSalTotalPerGroupCnt
	 */
	public void setOtherSalTotalPerGroupCnt(Float otherSalTotalPerGroupCnt) {
		this.otherSalTotalPerGroupCnt = otherSalTotalPerGroupCnt;
	}

	/**
	 * @return otherSadAmountPerGroupCnt
	 */
	@Column("other_sad_amount_per_group_cnt")
	public Float getOtherSadAmountPerGroupCnt() {
		return otherSadAmountPerGroupCnt;
	}

	/**
	 * @param otherSadAmountPerGroupCnt セットする otherSadAmountPerGroupCnt
	 */
	public void setOtherSadAmountPerGroupCnt(
			Float otherSadAmountPerGroupCnt) {
		this.otherSadAmountPerGroupCnt = otherSadAmountPerGroupCnt;
	}

	/**
	 * @return otherSumSalHeadCount
	 */
	@Column("other_sum_sal_head_count")
	public Float getOtherSumSalHeadCount() {
		return otherSumSalHeadCount;
	}

	/**
	 * @param otherSumSalHeadCount セットする otherSumSalHeadCount
	 */
	public void setOtherSumSalHeadCount(Float otherSumSalHeadCount) {
		this.otherSumSalHeadCount = otherSumSalHeadCount;
	}

	/**
	 * @return otherSumSalTotal
	 */
	@Column("other_sum_sal_total")
	public Float getOtherSumSalTotal() {
		return otherSumSalTotal;
	}

	/**
	 * @param otherSumSalTotal セットする otherSumSalTotal
	 */
	public void setOtherSumSalTotal(Float otherSumSalTotal) {
		this.otherSumSalTotal = otherSumSalTotal;
	}

	/**
	 * @return otherSrFirstHeadCount
	 */
	@Column("other_sr_first_head_count")
	public Float getOtherSrFirstHeadCount() {
		return otherSrFirstHeadCount;
	}

	/**
	 * @param otherSrFirstHeadCount セットする otherSrFirstHeadCount
	 */
	public void setOtherSrFirstHeadCount(Float otherSrFirstHeadCount) {
		this.otherSrFirstHeadCount = otherSrFirstHeadCount;
	}

	/**
	 * @return otherSrFirstTotal
	 */
	@Column("other_sr_first_total")
	public Float getOtherSrFirstTotal() {
		return otherSrFirstTotal;
	}

	/**
	 * @param otherSrFirstTotal セットする otherSrFirstTotal
	 */
	public void setOtherSrFirstTotal(Float otherSrFirstTotal) {
		this.otherSrFirstTotal = otherSrFirstTotal;
	}

	/**
	 * @return otherSrFirstUnitTotal
	 */
	@Column("other_sr_first_unit_total")
	public Float getOtherSrFirstUnitTotal() {
		return otherSrFirstUnitTotal;
	}

	/**
	 * @param otherSrFirstUnitTotal セットする otherSrFirstUnitTotal
	 */
	public void setOtherSrfirstUnitTotal(Float otherSrFirstUnitTotal) {
		this.otherSrFirstUnitTotal = otherSrFirstUnitTotal;
	}

	/**
	 * @return otherSrFirstAmount
	 */
	@Column("other_sr_first_amount")
	public Float getOtherSrFirstAmount() {
		return otherSrFirstAmount;
	}

	/**
	 * @param otherSrFirstAmount セットする otherSrFirstAmount
	 */
	public void setOtherSrFirstAmount(Float otherSrFirstAmount) {
		this.otherSrFirstAmount = otherSrFirstAmount;
	}

	/**
	 * @return otherSrRepeaterHeadCount
	 */
	@Column("other_sr_repeater_head_count")
	public Float getOtherSrRepeaterHeadCount() {
		return otherSrRepeaterHeadCount;
	}

	/**
	 * @param otherSrRepeaterHeadCount セットする otherSrRepeaterHeadCount
	 */
	public void setOtherSrRepeaterHeadCount(Float otherSrRepeaterHeadCount) {
		this.otherSrRepeaterHeadCount = otherSrRepeaterHeadCount;
	}

	/**
	 * @return otherSrRepeaterTotal
	 */
	@Column("other_sr_repeater_total")
	public Float getOtherSrRepeaterTotal() {
		return otherSrRepeaterTotal;
	}

	/**
	 * @param otherSrRepeaterTotal セットする otherSrRepeaterTotal
	 */
	public void setOtherSrRepeaterTotal(Float otherSrRepeaterTotal) {
		this.otherSrRepeaterTotal = otherSrRepeaterTotal;
	}

	/**
	 * @return otherSrRepeaterUnitTotal
	 */
	@Column("other_sr_repeater_unit_total")
	public Float getOtherSrRepeaterUnitTotal() {
		return otherSrRepeaterUnitTotal;
	}

	/**
	 * @param otherSrRepeaterUnitTotal セットする otherSrRepeaterUnitTotal
	 */
	public void setOtherSrRepeaterUnitTotal(Float otherSrRepeaterUnitTotal) {
		this.otherSrRepeaterUnitTotal = otherSrRepeaterUnitTotal;
	}

	/**
	 * @return otherSrrepeaterAmount
	 */
	@Column("other_sr_repeater_amount")
	public Float getOtherSrRepeaterAmount() {
		return otherSrRepeaterAmount;
	}

	/**
	 * @param otherSrRepeaterAmount セットする otherSrRepeaterAmount
	 */
	public void setOtherSrRepeaterAmount(Float otherSrRepeaterAmount) {
		this.otherSrRepeaterAmount = otherSrRepeaterAmount;
	}

	/**
	 * @return allsHeadCntPerSeatCnt
	 */
	@Column("alls_head_cnt_per_seat_cnt")
	public Float getAllsHeadCntPerSeatCnt() {
		return allsHeadCntPerSeatCnt;
	}

	/**
	 * @param allsHeadCntPerSeatCnt セットする allsHeadCntPerSeatCnt
	 */
	public void setAllsHeadCntPerSeatCnt(Float allsHeadCntPerSeatCnt) {
		this.allsHeadCntPerSeatCnt = allsHeadCntPerSeatCnt;
	}

	/**
	 * @return allsSalTotalPerHeadCnt
	 */
	@Column("alls_sal_total_per_head_cnt")
	public Float getAllsSalTotalPerHeadCnt() {
		return allsSalTotalPerHeadCnt;
	}

	/**
	 * @param allsSalTotalPerHeadCnt セットする allsSalTotalPerHeadCnt
	 */
	public void setAllsSalTotalPerHeadCnt(Float allsSalTotalPerHeadCnt) {
		this.allsSalTotalPerHeadCnt = allsSalTotalPerHeadCnt;
	}

	/**
	 * @return allsSadAmountPerHeadCnt
	 */
	@Column("alls_sad_amount_per_head_cnt")
	public Float getAllsSadAmountPerHeadCnt() {
		return allsSadAmountPerHeadCnt;
	}

	/**
	 * @param allsSadAmountPerHeadCnt セットする allsSadAmountPerHeadCnt
	 */
	public void setAllsSadAmountPerHeadCnt(Float allsSadAmountPerHeadCnt) {
		this.allsSadAmountPerHeadCnt = allsSadAmountPerHeadCnt;
	}

	/**
	 * @return allsSalTotalPerGroupCnt
	 */
	@Column("alls_sal_total_per_group_cnt")
	public Float getAllsSalTotalPerGroupCnt() {
		return allsSalTotalPerGroupCnt;
	}

	/**
	 * @param allsSalTotalPerGroupCnt セットする allsSalTotalPerGroupCnt
	 */
	public void setAllsSaltotalPergroupCnt(Float allsSalTotalPerGroupCnt) {
		this.allsSalTotalPerGroupCnt = allsSalTotalPerGroupCnt;
	}

	/**
	 * @return allsSadAmountPerGroupCnt
	 */
	@Column("alls_sad_amount_per_group_cnt")
	public Float getAllsSadAmountPerGroupCnt() {
		return allsSadAmountPerGroupCnt;
	}

	/**
	 * @param allsSadAmountPerGroupCnt セットする allsSadAmountPerGroupCnt
	 */
	public void setAllsSadAmountPerGroupCnt(Float allsSadAmountPerGroupCnt) {
		this.allsSadAmountPerGroupCnt = allsSadAmountPerGroupCnt;
	}

	/**
	 * @return allsSumSalHeadCount
	 */
	@Column("alls_sum_sal_head_count")
	public Float getAllsSumSalHeadCount() {
		return allsSumSalHeadCount;
	}

	/**
	 * @param allsSumSalHeadCount セットする allsSumSalHeadCount
	 */
	public void setAllsSumSalHeadCount(Float allsSumSalHeadCount) {
		this.allsSumSalHeadCount = allsSumSalHeadCount;
	}

	/**
	 * @return allsSumsalTotal
	 */
	@Column("alls_sum_sal_total")
	public Float getAllsSumSalTotal() {
		return allsSumSalTotal;
	}

	/**
	 * @param allsSumSalTotal セットする allsSumSalTotal
	 */
	public void setAllsSumSalTotal(Float allsSumSalTotal) {
		this.allsSumSalTotal = allsSumSalTotal;
	}

	/**
	 * @return allsSrFirstHeadCount
	 */
	@Column("alls_sr_first_head_count")
	public Float getAllsSrFirstHeadCount() {
		return allsSrFirstHeadCount;
	}

	/**
	 * @param allsSrFirstHeadCount セットする allsSrFirstHeadCount
	 */
	public void setAllsSrFirstHeadCount(Float allsSrFirstHeadCount) {
		this.allsSrFirstHeadCount = allsSrFirstHeadCount;
	}

	/**
	 * @return allsSrFirstTotal
	 */
	@Column("alls_sr_first_total")
	public Float getAllsSrFirstTotal() {
		return allsSrFirstTotal;
	}

	/**
	 * @param allsSrFirstTotal セットする allsSrFirstTotal
	 */
	public void setAllsSrFirstTotal(Float allsSrFirstTotal) {
		this.allsSrFirstTotal = allsSrFirstTotal;
	}

	/**
	 * @return allsSrFirstUnitTotal
	 */
	@Column("alls_sr_first_unit_total")
	public Float getAllsSrFirstUnitTotal() {
		return allsSrFirstUnitTotal;
	}

	/**
	 * @param allsSrFirstUnitTotal セットする allsSrFirstUnitTotal
	 */
	public void setAllsSrFirstUnitTotal(Float allsSrFirstUnitTotal) {
		this.allsSrFirstUnitTotal = allsSrFirstUnitTotal;
	}

	/**
	 * @return allsSrFirstAmount
	 */
	@Column("alls_sr_first_amount")
	public Float getAllsSrFirstAmount() {
		return allsSrFirstAmount;
	}

	/**
	 * @param allsSrFirstAmount セットする allsSrFirstAmount
	 */
	public void setAllsSrFirstAmount(Float allsSrFirstAmount) {
		this.allsSrFirstAmount = allsSrFirstAmount;
	}

	/**
	 * @return allsSrRepeaterHeadCount
	 */
	@Column("alls_sr_repeater_head_count")
	public Float getAllsSrRepeaterHeadCount() {
		return allsSrRepeaterHeadCount;
	}

	/**
	 * @param allsSrRepeaterHeadCount セットする allsSrRepeaterHeadCount
	 */
	public void setAllsSrRepeaterHeadCount(Float allsSrRepeaterHeadCount) {
		this.allsSrRepeaterHeadCount = allsSrRepeaterHeadCount;
	}

	/**
	 * @return allsSrRepeaterTotal
	 */
	@Column("alls_sr_repeater_total")
	public Float getAllsSrRepeaterTotal() {
		return allsSrRepeaterTotal;
	}

	/**
	 * @param allsSrRepeaterTotal セットする allsSrRepeaterTotal
	 */
	public void setAllsSrRepeaterTotal(Float allsSrRepeaterTotal) {
		this.allsSrRepeaterTotal = allsSrRepeaterTotal;
	}

	/**
	 * @return allsSrRepeaterUnitTotal
	 */
	@Column("alls_sr_repeater_unit_total")
	public Float getAllsSrRepeaterUnitTotal() {
		return allsSrRepeaterUnitTotal;
	}

	/**
	 * @param allsSrRepeaterUnitTotal セットする allsSrRepeaterUnitTotal
	 */
	public void setAllsSrRepeaterUnitTotal(Float allsSrRepeaterUnitTotal) {
		this.allsSrRepeaterUnitTotal = allsSrRepeaterUnitTotal;
	}

	/**
	 * @return allsSrRepeaterAmount
	 */
	@Column("alls_sr_repeater_amount")
	public Float getAllsSrRepeaterAmount() {
		return allsSrRepeaterAmount;
	}

	/**
	 * @param allsSrRepeaterAmount セットする allsSrRepeaterAmount
	 */
	public void setAllsSrRepeaterAmount(Float allsSrRepeaterAmount) {
		this.allsSrRepeaterAmount = allsSrRepeaterAmount;
	}

	/**
	 * @author shimajiri;2010/12/24
	 * @return mensSalTotalPerHeadCnt
	 */
	public String getMensSalTotalPerHeadCntText() {
		return mensSalTotalPerHeadCnt != null ? GrStr.fractionSpace(mensSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) :  GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSalTotalPerGroupCnt
	 */
	public String getMensSalTotalPerGroupCntText() {
		return mensSalTotalPerGroupCnt != null ? GrStr.fractionSpace(mensSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) :  GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSumSalHeadCount
	 */
	public String getMensSumSalHeadCountText() {
		return mensSumSalHeadCount != null ? GrStr.fractionSpace(mensSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSalTotalPerHeadCnt
	 */
	public String getWemensSalTotalPerHeadCntText() {
		return wemensSalTotalPerHeadCnt != null ? GrStr.fractionSpace(wemensSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSalTotalPerGroupCnt
	 */
	public String getWemensSalTotalPerGroupCntText() {
		return wemensSalTotalPerGroupCnt != null ? GrStr.fractionSpace(wemensSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSumSalHeadCount
	 */
	public String getWemensSumSalHeadCountText() {
		return wemensSumSalHeadCount != null ? GrStr.fractionSpace(wemensSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSalTotalPerHeadCnt
	 */
	public String getOtherSalTotalPerHeadCntText() {
		return otherSalTotalPerHeadCnt != null ? GrStr.fractionSpace(otherSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSalTotalPerGroupCnt
	 */
	public String getOtherSalTotalPerGroupCntText() {
		return otherSalTotalPerGroupCnt != null ? GrStr.fractionSpace(otherSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSumSalHeadCount
	 */
	public String getOtherSumSalHeadCountText() {
		return otherSumSalHeadCount != null ? GrStr.fractionSpace(otherSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allSalTotalPerHeadCnt
	 */
	public String getAllsSalTotalPerHeadCntText() {
		return allsSalTotalPerHeadCnt != null ? GrStr.fractionSpace(allsSalTotalPerHeadCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allSalTotalPerGroupCnt
	 */
	public String getAllsSalTotalPerGroupCntText() {
		return allsSalTotalPerGroupCnt != null ? GrStr.fractionSpace(allsSalTotalPerGroupCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allSumSalHeadCount
	 */
	public String getAllsSumSalHeadCountText() {
		return allsSumSalHeadCount != null ? GrStr.fractionSpace(allsSumSalHeadCount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}


	/**
	 * @author shimajiri;2010/12/24
	 * @return allSumSalTotal
	 */
	public String getAllsSumSalTotalText() {
		return allsSumSalTotal != null ? GrStr.fractionSpace(allsSumSalTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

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
	 * @return wemensHeadCntPerSeatCnt
	 */
	public String getWemensHeadCntPerSeatCntText() {
		return wemensHeadCntPerSeatCnt != null ? GrStr.fractionSpace(wemensHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allHeadCntPerSeatCnt
	 */
	public String getAllsHeadCntPerSeatCntText() {
		return allsHeadCntPerSeatCnt != null ? GrStr.fractionSpace(allsHeadCntPerSeatCnt.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSrFirstTotal
	 */
	public String getMensSrFirstTotalText() {
		return mensSrFirstTotal != null ? GrStr.fractionSpace(mensSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSrFirstAmount
	 */
	public String getMensSrFirstAmountText() {
		//return mensSrFirstAmount != null ? GrStr.fractionSpace(mensSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return mensSrFirstUnitAmount != null ? GrStr.fractionSpace(mensSrFirstUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSrRepeaterTotal
	 */
	public String getMensSrRepeaterTotalText() {
		return mensSrRepeaterTotal != null ? GrStr.fractionSpace(mensSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return mensSrRepeaterAmount
	 */
	public String getMensSrRepeaterAmountText() {
		//return mensSrRepeaterAmount != null ? GrStr.fractionSpace(mensSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return mensSrRepeaterUnitAmount != null ? GrStr.fractionSpace(mensSrRepeaterUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSrFirstTotal
	 */
	public String getWemensSrFirstTotalText() {
		return wemensSrFirstTotal != null ? GrStr.fractionSpace(wemensSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSrFirstAmount
	 */
	public String getWemensSrFirstAmountText() {
		//return wemensSrFirstAmount != null ? GrStr.fractionSpace(wemensSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return wemensSrFirstUnitAmount != null ? GrStr.fractionSpace(wemensSrFirstUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSrRepeaterTotal
	 */
	public String getWemensSrRepeaterTotalText() {
		return wemensSrRepeaterTotal != null ? GrStr.fractionSpace(wemensSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return wemensSrRepeaterAmount
	 */
	public String getWemensSrRepeaterAmountText() {
		//return wemensSrRepeaterAmount != null ? GrStr.fractionSpace(wemensSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return wemensSrRepeaterUnitAmount != null ? GrStr.fractionSpace(wemensSrRepeaterUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSrFirstTotal
	 */
	public String getOtherSrFirstTotalText() {
		return otherSrFirstTotal != null ? GrStr.fractionSpace(otherSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSrFirstAmount
	 */
	public String getOtherSrFirstAmountText() {
		//return otherSrFirstAmount != null ? GrStr.fractionSpace(otherSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return otherSrFirstUnitAmount != null ? GrStr.fractionSpace(otherSrFirstUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSrRepeaterTotal
	 */
	public String getOtherSrRepeaterTotalText() {
		return otherSrRepeaterTotal != null ? GrStr.fractionSpace(otherSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return otherSrRepeaterAmount
	 */
	public String getOtherSrRepeaterAmountText() {
		//return otherSrRepeaterAmount != null ? GrStr.fractionSpace(otherSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return otherSrRepeaterUnitAmount != null ? GrStr.fractionSpace(otherSrRepeaterUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allsSrFirstTotal
	 */
	public String getAllsSrFirstTotalText() {
		return allsSrFirstTotal != null ? GrStr.fractionSpace(allsSrFirstTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allsSrFirstAmount
	 */
	public String getAllsSrFirstAmountText() {
		//return allsSrFirstAmount != null ? GrStr.fractionSpace(allsSrFirstAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return allsSrFirstUnitAmount != null ? GrStr.fractionSpace(allsSrFirstUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allsSrRepeaterTotal
	 */
	public String getAllsSrRepeaterTotalText() {
		return allsSrRepeaterTotal != null ? GrStr.fractionSpace(allsSrRepeaterTotal.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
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
	 * @return allsSrRepeaterAmount
	 */
	public String getAllsSrRepeaterAmountText() {
		//return allsSrRepeaterAmount != null ? GrStr.fractionSpace(allsSrRepeaterAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
		return allsSrRepeaterUnitAmount != null ? GrStr.fractionSpace(allsSrRepeaterUnitAmount.toString(),1,"&nbsp;",true) : GrStr.fractionSpace("0.0", 1, "&nbsp;", true) ;
	}

	/**
	 * @return weekText
	 */
	public String getWeekText() {
		return weekText;
	}

	/**
	 * @param weekText セットする weekText
	 */
	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	//以下pdfで使用する

	public Float getSumSalHeadCount() {
		return sumSalHeadCount;
	}

	public void setSumSalHeadCount(Float sumSalHeadCount) {
		this.sumSalHeadCount = sumSalHeadCount;
	}

	public Float getSalTotalPerHeadCnt() {
		return salTotalPerHeadCnt;
	}

	public void setSalTotalPerHeadCnt(Float salTotalPerHeadCnt) {
		this.salTotalPerHeadCnt = salTotalPerHeadCnt;
	}

	public Float getSadAmountPerHeadCnt() {
		return sadAmountPerHeadCnt;
	}

	public void setSadAmountPerHeadCnt(Float sadAmountPerHeadCnt) {
		this.sadAmountPerHeadCnt = sadAmountPerHeadCnt;
	}

	public Float getHeadCntPerSeatCnt() {
		return headCntPerSeatCnt;
	}

	public void setHeadCntPerSeatCnt(Float headCntPerSeatCnt) {
		this.headCntPerSeatCnt = headCntPerSeatCnt;
	}

	public Float getSumSalTotal() {
		return sumSalTotal;
	}

	public void setSumSalTotal(Float sumSalTotal) {
		this.sumSalTotal = sumSalTotal;
	}

	public Float getSalTotalPerGroupCnt() {
		return salTotalPerGroupCnt;
	}

	public void setSalTotalPerGroupCnt(Float salTotalPerGroupCnt) {
		this.salTotalPerGroupCnt = salTotalPerGroupCnt;
	}

	public Float getSadAmountPerGroupCnt() {
		return sadAmountPerGroupCnt;
	}

	public void setSadAmountPerGroupCnt(Float sadAmountPerGroupCnt) {
		this.sadAmountPerGroupCnt = sadAmountPerGroupCnt;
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

}