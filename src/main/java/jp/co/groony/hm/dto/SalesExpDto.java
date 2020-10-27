/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import jp.co.groony.util.GrStr;

/**
 * 売上テーブル拡張DTO
 * @author matuda
 *
 */
public class SalesExpDto extends SalesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4478225338327250252L;

	/**
	 * 当社担当者名 (販売促進アプリユーザTBL)
	 */
	private String salHaUserName;
	
	/**
	 * レジ担当者名
	 */
	private String salRegUserName;

	/**
	 * 文字数カット当日担当者名
	 */
	private String selCutHaUserNameDsp;

	/**
	 * 文字数カットレジ担当者名
	 */
	private String selCutRegUserNameDsp;

	/**
	 * 文字数カット顧客名
	 */
	private String selCutKyaNameDsp;

	/**
	 * 売上合計(sal_total)
	 */
	private Long salTotalSum;

	/**
	 * 入店組数合計(salesデータ数)
	 */
	private Long salGroupCountSum;

	/**
	 * 入店人数合計(sal_head_count)
	 */
	private Long salHeadCountSum;

	/**
	 * 新規
	 */
	private Long salFirstHeadCountSum;
	
	/**
	 * リピート
	 */
	private Long salRepeaterHeadCountSum;

	/**
	 * 指名
	 */
	private Long salNominateCountSum;

	/**
	 * 客単価(sal_total / sal_head_count)
	 */
	private BigDecimal salTotalPerHeadCnt;
	
	/**
	 * 売上数合計(売上詳細sad_amount)
	 */
	private Long sadAmountSum;

	/**
	 * 売上平均(sal_total)
	 */
	private float salTotalAve;

	/**
	 * 入店組数平均(salesデータ数)
	 */
	private float salGroupCountAve;

	/**
	 * 入店人数平均(sal_head_count)
	 */
	private float salHeadCountAve;

	/**
	 * 新規平均
	 */
	private float salFirstHeadCountAve;
	
	/**
	 * 新規顧客フラグ
	 */
	private boolean firstVisitFlg;

	/**
	 * リピート平均
	 */
	private float salRepeaterHeadCountAve;

	/**
	 * 指名平均
	 */
	private float salNominateCountAve;

	/**
	 * 指名フラグ
	 */
	private boolean salNominateFlg;

	/**
	 * 売上数合計平均(売上詳細sad_amount)
	 */
	private float sadAmountAve;

	/**
	 * 月間(yyyymm)
	 */
	private String monthly;

	/**
	 * 時(hour)
	 */
	private String hour;

	/**
	 * 日付(day)
	 */
	private String day;

	/**
	 * 曜日
	 */
	private String weekText;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 顧客区分　個人:1　企業:2
	 */
	private String kyaKbn;

	/**
	 * リスト区分コード（比較表区分一覧グラフ）
	 */
	private String kbnCd;

	/**
	 * リスト区分名（比較表区分一覧グラフ）
	 */
	private String kbnName;


	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getHour() {
		return hour;
	}

	public void setHour(String hour) {
		this.hour = hour;
	}

	public String getKbnCd() {
		return kbnCd;
	}

	public void setKbnCd(String kbnCd) {
		this.kbnCd = kbnCd;
	}

	public String getKbnName() {
		return kbnName;
	}

	public void setKbnName(String kbnName) {
		this.kbnName = kbnName;
	}

	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	public String getKyaKbn() {
		return kyaKbn;
	}

	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	public String getMonthly() {
		return monthly;
	}

	public void setMonthly(String monthly) {
		this.monthly = monthly;
	}

	public float getSadAmountAve() {
		return sadAmountAve;
	}

	public void setSadAmountAve(float sadAmountAve) {
		this.sadAmountAve = sadAmountAve;
	}

	public Long getSadAmountSum() {
		return sadAmountSum;
	}

	public void setSadAmountSum(Long sadAmountSum) {
		this.sadAmountSum = sadAmountSum;
	}

	public float getSalGroupCountAve() {
		return salGroupCountAve;
	}

	public void setSalGroupCountAve(float salGroupCountAve) {
		this.salGroupCountAve = salGroupCountAve;
	}

	public Long getSalGroupCountSum() {
		return salGroupCountSum;
	}

	public void setSalGroupCountSum(Long salGroupCountSum) {
		this.salGroupCountSum = salGroupCountSum;
	}

	public String getSalHaUserName() {
		return salHaUserName;
	}

	public void setSalHaUserName(String salHaUserName) {
		this.salHaUserName = salHaUserName;
	}

	public float getSalHeadCountAve() {
		return salHeadCountAve;
	}

	public void setSalHeadCountAve(float salHeadCountAve) {
		this.salHeadCountAve = salHeadCountAve;
	}

	public Long getSalHeadCountSum() {
		return salHeadCountSum;
	}

	public void setSalHeadCountSum(Long salHeadCountSum) {
		this.salHeadCountSum = salHeadCountSum;
	}

	public float getSalTotalAve() {
		return salTotalAve;
	}

	public void setSalTotalAve(float salTotalAve) {
		this.salTotalAve = salTotalAve;
	}

	public Long getSalTotalSum() {
		return salTotalSum;
	}

	public void setSalTotalSum(Long salTotalSum) {
		this.salTotalSum = salTotalSum;
	}

	public String getSelCutHaUserNameDsp() {
		return selCutHaUserNameDsp;
	}

	public void setSelCutHaUserNameDsp(String selCutHaUserNameDsp) {
		this.selCutHaUserNameDsp = selCutHaUserNameDsp;
	}

	public String getSelCutKyaNameDsp() {
		return selCutKyaNameDsp;
	}

	public void setSelCutKyaNameDsp(String selCutKyaNameDsp) {
		this.selCutKyaNameDsp = selCutKyaNameDsp;
	}

	public String getWeekText() {
		return weekText;
	}

	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}


	/**
	 * @return salFirstHeadCountSum
	 */
	public Long getSalFirstHeadCountSum() {
		return salFirstHeadCountSum;
	}

	/**
	 * @param salFirstHeadCountSum セットする salFirstHeadCountSum
	 */
	public void setSalFirstHeadCountSum(Long salFirstHeadCountSum) {
		this.salFirstHeadCountSum = salFirstHeadCountSum;
	}

	/**
	 * @return salRepeaterHeadCountSum
	 */
	public Long getSalRepeaterHeadCountSum() {
		return salRepeaterHeadCountSum;
	}

	/**
	 * @param salRepeaterHeadCountSum セットする salRepeaterHeadCountSum
	 */
	public void setSalRepeaterHeadCountSum(Long salRepeaterHeadCountSum) {
		this.salRepeaterHeadCountSum = salRepeaterHeadCountSum;
	}
	
	/**
	 * @return salTotalPerHeadCnt
	 */
	public BigDecimal getSalTotalPerHeadCnt() {
		return salTotalPerHeadCnt;
	}

	/**
	 * @param salTotalPerHeadCnt セットする salTotalPerHeadCnt
	 */
	public void setSalTotalPerHeadCnt(BigDecimal salTotalPerHeadCnt) {
		this.salTotalPerHeadCnt = salTotalPerHeadCnt;
	}

	/**
	 * @return salFirstHeadCountAve
	 */
	public float getSalFirstHeadCountAve() {
		return salFirstHeadCountAve;
	}

	/**
	 * @param salFirstHeadCountAve セットする salFirstHeadCountAve
	 */
	public void setSalFirstHeadCountAve(float salFirstHeadCountAve) {
		this.salFirstHeadCountAve = salFirstHeadCountAve;
	}

	/**
	 * @return salRepeaterHeadCountAve
	 */
	public float getSalRepeaterHeadCountAve() {
		return salRepeaterHeadCountAve;
	}

	/**
	 * @param salRepeaterHeadCountAve セットする salRepeaterHeadCountAve
	 */
	public void setSalRepeaterHeadCountAve(float salRepeaterHeadCountAve) {
		this.salRepeaterHeadCountAve = salRepeaterHeadCountAve;
	}
	
	/**
	 * @return salRegUserName
	 */
	public String getSalRegUserName() {
		return salRegUserName;
	}

	/**
	 * @param salRegUserName セットする salRegUserName
	 */
	public void setSalRegUserName(String salRegUserName) {
		this.salRegUserName = salRegUserName;
	}
	
	/**
	 * @return selCutRegUserNameDsp
	 */
	public String getSelCutRegUserNameDsp() {
		return selCutRegUserNameDsp;
	}

	/**
	 * @param selCutRegUserNameDsp セットする selCutRegUserNameDsp
	 */
	public void setSelCutRegUserNameDsp(String selCutRegUserNameDsp) {
		this.selCutRegUserNameDsp = selCutRegUserNameDsp;
	}
	
	/**
	 * @return firstVisitFlg
	 */
	public boolean isFirstVisitFlg() {
		return firstVisitFlg;
	}

	/**
	 * @param firstVisitFlg セットする firstVisitFlg
	 */
	public void setFirstVisitFlg(boolean firstVisitFlg) {
		this.firstVisitFlg = firstVisitFlg;
	}
	
	/**
	 * 客単価を桁合わせして返す
	 * @return salTotalPerHeadCntDisp
	 */
	public String getSumSalTotalPerHeadCntDisp(){
		if(this.salTotalPerHeadCnt != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @return salNominateCountSum
	 */
	public Long getSalNominateCountSum() {
		return salNominateCountSum;
	}

	/**
	 * @param salNominateCountSum セットする salNominateCountSum
	 */
	public void setSalNominateCountSum(Long salNominateCountSum) {
		this.salNominateCountSum = salNominateCountSum;
	}

	/**
	 * @return salNominateCountAve
	 */
	public float getSalNominateCountAve() {
		return salNominateCountAve;
	}

	/**
	 * @param salNominateCountAve セットする salNominateCountAve
	 */
	public void setSalNominateCountAve(float salNominateCountAve) {
		this.salNominateCountAve = salNominateCountAve;
	}

	/**
	 * @return salNominateFlg
	 */
	public boolean isSalNominateFlg() {
		return salNominateFlg;
	}

	/**
	 * @param salNominateFlg セットする salNominateFlg
	 */
	public void setSalNominateFlg(boolean salNominateFlg) {
		this.salNominateFlg = salNominateFlg;
	}

}
