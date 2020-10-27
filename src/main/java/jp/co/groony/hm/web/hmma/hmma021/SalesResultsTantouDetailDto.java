/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.groony.util.GrStr;


/**
 * 担当別売上実績詳細DTO
 * @author shirokawa
 *
 */
public class SalesResultsTantouDetailDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6971659646438624943L;

	/**
	 * 日付
	 */
	private Timestamp srtdOpenDate;
	
	/**
	 * 時間帯
	 */
	private Timestamp srtdTimely;
	
	/**
	 * 曜日コード
	 */
	private String srtdWeekCd;
	
	/**
	 * 曜日テキスト
	 */
	private String srtdWeekText;
	
	/**
	 * 営業店舗数
	 */
	private Integer srtdOpenTenpoCnt;
	
	/**
	 * 店舗数
	 */
	private Integer srtdTenpoCnt;
	
	/**
	 * 担当コード
	 */
	private String srtdHaUserId;
	
	/**
	 * 担当名
	 */
	private String srtdHaUserName;
	
	/**
	 * 担当名文字数カット
	 */
	private String srtdHaUserCutNameDsp;
	
	/**
	 * 売上
	 */
	private Long srtdSalTotal;
	
	/**
	 * 客数
	 */
	private Integer srtdHeadCount;
	
	/**
	 * 新規
	 */
	private Integer srtdFirstHeadCount;
	
	/**
	 * リピート
	 */
	private Integer srtdRepeaterHeadCount;
	
	/**
	 * 客単価
	 */
	private BigDecimal srtdSalTotalPerHeadCnt;
	
	/**
	 * 指名数
	 */
	private Integer srtdNominateCount;
	
	/**
	 * 売上貢献
	 */
	private BigDecimal srtdSalesContribution;

	/**
	 * @return srtdHaUserCutNameDsp
	 */
	public String getSrtdHaUserCutNameDsp() {
		return srtdHaUserCutNameDsp;
	}

	/**
	 * @param srtdHaUserCutNameDsp 設定する srtdHaUserCutNameDsp
	 */
	public void setSrtdHaUserCutNameDsp(String srtdHaUserCutNameDsp) {
		this.srtdHaUserCutNameDsp = srtdHaUserCutNameDsp;
	}

	/**
	 * @return srtdHaUserId
	 */
	public String getSrtdHaUserId() {
		return srtdHaUserId;
	}

	/**
	 * @param srtdHaUserId 設定する srtdHaUserId
	 */
	public void setSrtdHaUserId(String srtdHaUserId) {
		this.srtdHaUserId = srtdHaUserId;
	}

	/**
	 * @return srtdHaUserName
	 */
	public String getSrtdHaUserName() {
		return srtdHaUserName;
	}

	/**
	 * @param srtdHaUserName 設定する srtdHaUserName
	 */
	public void setSrtdHaUserName(String srtdHaUserName) {
		this.srtdHaUserName = srtdHaUserName;
	}

	/**
	 * @return srtdHeadCount
	 */
	public Integer getSrtdHeadCount() {
		return srtdHeadCount;
	}

	/**
	 * @param srtdHeadCount 設定する srtdHeadCount
	 */
	public void setSrtdHeadCount(Integer srtdHeadCount) {
		this.srtdHeadCount = srtdHeadCount;
	}

	/**
	 * @return srtdOpenTenpoCnt
	 */
	public Integer getSrtdOpenTenpoCnt() {
		return srtdOpenTenpoCnt;
	}

	/**
	 * @param srtdOpenTenpoCnt 設定する srtdOpenTenpoCnt
	 */
	public void setSrtdOpenTenpoCnt(Integer srtdOpenTenpoCnt) {
		this.srtdOpenTenpoCnt = srtdOpenTenpoCnt;
	}

	/**
	 * @return srtdTenpoCnt
	 */
	public Integer getSrtdTenpoCnt() {
		return srtdTenpoCnt;
	}

	/**
	 * @param srtdTenpoCnt 設定する srtdTenpoCnt
	 */
	public void setSrtdTenpoCnt(Integer srtdTenpoCnt) {
		this.srtdTenpoCnt = srtdTenpoCnt;
	}

	/**
	 * @return srtdNominateCount
	 */
	public Integer getSrtdNominateCount() {
		return srtdNominateCount;
	}

	/**
	 * @param srtdNominateCount 設定する srtdNominateCount
	 */
	public void setSrtdNominateCount(Integer srtdNominateCount) {
		this.srtdNominateCount = srtdNominateCount;
	}

	/**
	 * @return srtdOpenDate
	 */
	public Timestamp getSrtdOpenDate() {
		return srtdOpenDate;
	}

	/**
	 * @param srtdOpenDate 設定する srtdOpenDate
	 */
	public void setSrtdOpenDate(Timestamp srtdOpenDate) {
		this.srtdOpenDate = srtdOpenDate;
	}

	/**
	 * @return srtdSalesContribution
	 */
	public BigDecimal getSrtdSalesContribution() {
		return srtdSalesContribution;
	}

	/**
	 * @param srtdSalesContribution 設定する srtdSalesContribution
	 */
	public void setSrtdSalesContribution(BigDecimal srtdSalesContribution) {
		this.srtdSalesContribution = srtdSalesContribution;
	}

	/**
	 * @return srtdSalTotal
	 */
	public Long getSrtdSalTotal() {
		return srtdSalTotal;
	}

	/**
	 * @param srtdSalTotal 設定する srtdSalTotal
	 */
	public void setSrtdSalTotal(Long srtdSalTotal) {
		this.srtdSalTotal = srtdSalTotal;
	}

	/**
	 * @return srtdTimely
	 */
	public Timestamp getSrtdTimely() {
		return srtdTimely;
	}

	/**
	 * @param srtdTimely 設定する srtdTimely
	 */
	public void setSrtdTimely(Timestamp srtdTimely) {
		this.srtdTimely = srtdTimely;
	}

	/**
	 * @return srtdWeekCd
	 */
	public String getSrtdWeekCd() {
		return srtdWeekCd;
	}

	/**
	 * @param srtdWeekCd 設定する srtdWeekCd
	 */
	public void setSrtdWeekCd(String srtdWeekCd) {
		this.srtdWeekCd = srtdWeekCd;
	}

	/**
	 * @return srtdWeekText
	 */
	public String getSrtdWeekText() {
		return srtdWeekText;
	}

	/**
	 * @param srtdWeekText 設定する srtdWeekText
	 */
	public void setSrtdWeekText(String srtdWeekText) {
		this.srtdWeekText = srtdWeekText;
	}
	
	/**
	 * @return srtdFirstHeadCount
	 */
	public Integer getSrtdFirstHeadCount() {
		return srtdFirstHeadCount;
	}

	/**
	 * @param srtdFirstHeadCount セットする srtdFirstHeadCount
	 */
	public void setSrtdFirstHeadCount(Integer srtdFirstHeadCount) {
		this.srtdFirstHeadCount = srtdFirstHeadCount;
	}

	/**
	 * @return srtdRepeaterHeadCount
	 */
	public Integer getSrtdRepeaterHeadCount() {
		return srtdRepeaterHeadCount;
	}

	/**
	 * @param srtdRepeaterHeadCount セットする srtdRepeaterHeadCount
	 */
	public void setSrtdRepeaterHeadCount(Integer srtdRepeaterHeadCount) {
		this.srtdRepeaterHeadCount = srtdRepeaterHeadCount;
	}
	
	/**
	 * @return srtdSalTotalPerHeadCnt
	 */
	public BigDecimal getSrtdSalTotalPerHeadCnt() {
		return srtdSalTotalPerHeadCnt;
	}

	/**
	 * @param srtdSalTotalPerHeadCnt セットする srtdSalTotalPerHeadCnt
	 */
	public void setSrtdSalTotalPerHeadCnt(BigDecimal srtdSalTotalPerHeadCnt) {
		this.srtdSalTotalPerHeadCnt = srtdSalTotalPerHeadCnt;
	}
	
	/**
	 * @return srtdSalesContribution
	 */
	public String getSrtdSalesContributionDisp() {
		return GrStr.fractionSpace(this.srtdSalesContribution.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
	}
	
	/**
	 * @return srtdSalTotalPerHeadCnt
	 */
	public String getSrtdSalTotalPerHeadCntDisp() {
		return GrStr.fractionSpace(this.srtdSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
	}
}