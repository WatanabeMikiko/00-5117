
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.CHanyouMastDto;


/**
 * 来店動機分析 DTO
 * @author ootsubo
 *
 */
public class RaitenDoukiAnalyzeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2289148589295461227L;


	/**
	 * 曜日コード
	 */
	private int weekCd;

	/**
	 * 曜日コード getter
	 * @return
	 */
	public int getWeekCd() {
		return weekCd;
	}

	/**
	 * 曜日コード setter
	 * @param weekCd
	 */
	public void setWeekCd(int weekCd) {
		this.weekCd = weekCd;
	}


	/**
	 * 曜日 文字列
	 */
	private String weekText;

	/**
	 * 曜日 文字列 getter
	 * @return
	 */
	public String getWeekText() {
		return weekText;
	}

	/**
	 * 曜日 文字列 setter
	 * @param weekText
	 */
	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}


	/**
	 * 日付
	 */
	private String salesDate;

	/**
	 * 日付 getter
	 * @return
	 */
	public String getSalesDate() {
		return salesDate;
	}

	/**
	 * 日付 setter
	 * @param salesDate
	 */
	public void setSalesDate(String salesDate) {
		this.salesDate = salesDate;
	}


	/**
	 * 来店動機コード
	 */
	private String salDouki;

	/**
	 * 来店動機コード getter
	 * @return
	 */
	public String getSalDouki() {
		return salDouki;
	}

	/**
	 * 来店動機コード setter
	 * @param salDouki
	 */
	public void setSalDouki( String salDouki) {
		this.salDouki = salDouki;
	}


	/**
	 * 来店動機名称
	 */
	private String doukiName;

	/**
	 * 来店動機名称 getter
	 * @return
	 */
	public String getDoukiName() {
		return doukiName;
	}

	/**
	 * 来店動機名称 setter
	 * @param doukiName
	 */
	public void setDoukiName(String doukiName) {
		this.doukiName = doukiName;
	}


	/**
	 * 売上件数
	 */
	private int count;

	/**
	 * 売上件数 getter
	 * @return
	 */
	public int getCount() {
		return count;
	}

	/**
	 * 売上件数 setter
	 * @param count
	 */
	public void setCount(int count) {
		this.count = count;
	}


	/**
	 * 休日フラグ
	 */
	private boolean holidayFlg;

	/**
	 * 休日フラグ getter
	 * @return
	 */
	public boolean isHolidayFlg() {
		return holidayFlg;
	}

	/**
	 * 休日フラグ setter
	 * @param holidayFlg
	 */
	public void setHolidayFlg(boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}


	/**
	 * 該当日に売上がある事を示すフラグ
	 */
	private boolean salFlg;

	/**
	 * 該当日に売上がある事を示すフラグ getter
	 * @return
	 */
	public boolean isSalFlg() {
		return salFlg;
	}

	/**
	 * 該当日に売上がある事を示すフラグ setter
	 * @param salFlg
	 */
	public void setSalFlg(boolean salFlg) {
		this.salFlg = salFlg;
	}


	/**
	 * 来店動機ごとの件数リスト 男性
	 */
	private List<CHanyouMastDto> mensDataItems;

	/**
	 * 来店動機ごとの件数リスト 男性 getter
	 * @return
	 */
	public List<CHanyouMastDto> getMensDataItems() {
		return mensDataItems;
	}

	/**
	 * 来店動機ごとの件数リスト 男性 setter
	 * @param mensDataItems
	 */
	public void setMensDataItems(List<CHanyouMastDto> mensDataItems) {
		this.mensDataItems = mensDataItems;
	}


	/**
	 * 来店動機ごとの件数リスト 女性
	 */
	private List<CHanyouMastDto> womensDataItems;

	/**
	 * 来店動機ごとの件数リスト 女性 getter
	 * @return
	 */
	public List<CHanyouMastDto> getWomensDataItems() {
		return womensDataItems;
	}

	/**
	 * 来店動機ごとの件数リスト 女性 setter
	 * @param womensDataItems
	 */
	public void setWomensDataItems(List<CHanyouMastDto> womensDataItems) {
		this.womensDataItems = womensDataItems;
	}


	/**
	 * 来店動機ごとの件数リスト その他
	 */
	private List<CHanyouMastDto> othersDataItems;

	/**
	 * 来店動機ごとの件数リスト その他 getter
	 * @return
	 */
	public List<CHanyouMastDto> getOthersDataItems() {
		return othersDataItems;
	}

	/**
	 * 来店動機ごとの件数リスト その他 setter
	 * @param othersDataItems
	 */
	public void setOthersDataItems(List<CHanyouMastDto> othersDataItems) {
		this.othersDataItems = othersDataItems;
	}


	/**
	 * 来店動機ごとの件数リスト 全体
	 */
	private List<CHanyouMastDto> allDataItems;

	/**
	 * 来店動機ごとの件数リスト 全体 getter
	 * @return
	 */
	public List<CHanyouMastDto> getAllDataItems() {
		return allDataItems;
	}

	/**
	 * 来店動機ごとの件数リスト 全体 setter
	 * @param allDataItems
	 */
	public void setAllDataItems(List<CHanyouMastDto> allDataItems) {
		this.allDataItems = allDataItems;
	}

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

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

}
