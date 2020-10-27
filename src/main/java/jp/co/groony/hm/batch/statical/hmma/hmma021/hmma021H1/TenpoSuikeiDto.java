/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021H1;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.batch.statical.hmma.hmma021.GoodsGroupForKeizDto;


/**
 * 店舗売上推計表DTO (KEIZカスタマイズ)
 * @author nishiki
 *
 */
public class TenpoSuikeiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5551487456065664898L;

	/**
	 * 順位
	 */
	private Integer rankingNo;

	/**
	 * オフィスコード
	 */
	private Integer thOfficeCd;

	/**
	 * 店舗グループ番号
	 */
	private Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	private String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String thTenpoGroupKbn;

	/**
	 * 売上実績開始日
	 */
	private Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	private Timestamp uriageEndDate;

	/**
	 * 営業日数
	 */
	private Long operatingDays;

	/**
	 * 休日数(営業日計算用)
	 */
	private Long holidayCount;

	/**
	 * 売上合計
	 */
	private Long thSalTotal;

	/**
	 * 推計売上合計
	 */
	private Long thSuikeiTotal;

	/**
	 * 推計売上客単価
	 */
	private Long thSuikeiTanka;

	/**
	 * 売上平均
	 */
	private Long thSuikeiTotalAve;

	/**
	 * 総来院数 (※お試しを除く)
	 */
	private Long thHeadCount;

	/**
	 * 総来院数平均 (※お試しを除く)
	 */
	private Long thHeadCountAve;

	/**
	 * 物販
	 */
	private Long tenpanUriage;

	/**
	 * 店舗開始日
	 */
	private Timestamp thOfficeStartDate;

	/**
	 * グループ毎売上推計リスト
	 */
	private List<GoodsGroupForKeizDto> groupSuikeiUriageItems;

	/**
	 * 合計行判定
	 */
	private boolean totalLineFlg;

	/**
	 * 累計窓口金額
	 */
	private Long cumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	private Long averageSalesProceeds;

	/**
	 * @return rankingNo
	 */
	public Integer getRankingNo() {
		return rankingNo;
	}

	/**
	 * @param rankingNo セットする rankingNo
	 */
	public void setRankingNo(Integer rankingNo) {
		this.rankingNo = rankingNo;
	}

	/**
	 * @return thHeadCount
	 */
	public Long getThHeadCount() {
		return thHeadCount;
	}

	/**
	 * @param thHeadCount 設定する thHeadCount
	 */
	public void setThHeadCount(Long thHeadCount) {
		this.thHeadCount = thHeadCount;
	}

	/**
	 * @return thHeadCountAve
	 */
	public Long getThHeadCountAve() {
		return thHeadCountAve;
	}

	/**
	 * @param thHeadCountAve 設定する thHeadCountAve
	 */
	public void setThHeadCountAve(Long thHeadCountAve) {
		this.thHeadCountAve = thHeadCountAve;
	}

	/**
	 * @return thTenpoGroupKbn
	 */
	public String getThTenpoGroupKbn() {
		return thTenpoGroupKbn;
	}

	/**
	 * @param thTenpoGroupKbn 設定する thTenpoGroupKbn
	 */
	public void setThTenpoGroupKbn(String thTenpoGroupKbn) {
		this.thTenpoGroupKbn = thTenpoGroupKbn;
	}

	/**
	 * @return thTenpoGroupName
	 */
	public String getThTenpoGroupName() {
		return thTenpoGroupName;
	}

	/**
	 * @param thTenpoGroupName 設定する thTenpoGroupName
	 */
	public void setThTenpoGroupName(String thTenpoGroupName) {
		this.thTenpoGroupName = thTenpoGroupName;
	}

	/**
	 * @return thOfficeCd
	 */
	public Integer getThOfficeCd() {
		return thOfficeCd;
	}

	/**
	 * @param thOfficeCd セットする thOfficeCd
	 */
	public void setThOfficeCd(Integer thOfficeCd) {
		this.thOfficeCd = thOfficeCd;
	}

	/**
	 * @return thTenpoGroupNo
	 */
	public Integer getThTenpoGroupNo() {
		return thTenpoGroupNo;
	}

	/**
	 * @param thTenpoGroupNo セットする thTenpoGroupNo
	 */
	public void setThTenpoGroupNo(Integer thTenpoGroupNo) {
		this.thTenpoGroupNo = thTenpoGroupNo;
	}

	/**
	 * @return uriageStartDate
	 */
	public Timestamp getUriageStartDate() {
		return uriageStartDate;
	}

	/**
	 * @param uriageStartDate セットする uriageStartDate
	 */
	public void setUriageStartDate(Timestamp uriageStartDate) {
		this.uriageStartDate = uriageStartDate;
	}

	/**
	 * @return uriageEndDate
	 */
	public Timestamp getUriageEndDate() {
		return uriageEndDate;
	}

	/**
	 * @param uriageEndDate セットする uriageEndDate
	 */
	public void setUriageEndDate(Timestamp uriageEndDate) {
		this.uriageEndDate = uriageEndDate;
	}

	/**
	 * @return groupSuikeiUriageItems
	 */
	public List<GoodsGroupForKeizDto> getGroupSuikeiUriageItems() {
		return groupSuikeiUriageItems;
	}

	/**
	 * @param groupSuikeiUriageItems セットする groupSuikeiUriageItems
	 */
	public void setGroupSuikeiUriageItems(List<GoodsGroupForKeizDto> groupSuikeiUriageItems) {
		this.groupSuikeiUriageItems = groupSuikeiUriageItems;
	}

	/**
	 * @param operatingDays
	 */
	public Long getOperatingDays() {
		return this.operatingDays;
	}

	/**
	 * @param operatingDays セットする operatingDays
	 */
	public void setOperatingDays(Long operatingDays) {
		this.operatingDays = operatingDays;
	}

	/**
	 * @param holidayCount
	 */
	public Long getHolidayCount() {
		return this.holidayCount;
	}

	/**
	 * @param holidayCount セットする holidayCount
	 */
	public void setHolidayCount(Long holidayCount) {
		this.holidayCount = holidayCount;
	}

	/**
	 * @param thSalTotal
	 */
	public Long getThSalTotal() {
		return this.thSalTotal;
	}

	/**
	 * @param thSalTotal セットする thSalTotal
	 */
	public void setThSalTotal(Long thSalTotal) {
		this.thSalTotal = thSalTotal;
	}


	/**
	 * @param thSuikeiTotal
	 */
	public Long getThSuikeiTotal() {
		return this.thSuikeiTotal;
	}

	/**
	 * @param thSuikeiTotal セットする thSuikeiTotal
	 */
	public void setThSuikeiTotal(Long thSuikeiTotal) {
		this.thSuikeiTotal = thSuikeiTotal;
	}

	/**
	 * @param thSuikeiTotalAve
	 */
	public Long getThSuikeiTotalAve() {
		return this.thSuikeiTotalAve;
	}

	/**
	 * @param thSuikeiTotalAve セットする thSuikeiTotalAve
	 */
	public void setThSuikeiTotalAve(Long thSuikeiTotalAve) {
		this.thSuikeiTotalAve = thSuikeiTotalAve;
	}


	/**
	 * @param tenpanUriage
	 */
	public Long getTenpanUriage() {
		return this.tenpanUriage;
	}

	/**
	 * @param tenpanUriage セットする tenpanUriage
	 */
	public void setTenpanUriage(Long tenpanUriage) {
		this.tenpanUriage = tenpanUriage;
	}

	/**
	 * @param thOfficeStartDate セットする thOfficeStartDate
	 */
	public void setThOfficeStartDate(Timestamp thOfficeStartDate) {
		this.thOfficeStartDate = thOfficeStartDate;
	}

	/**
	 * @return thOfficeStartDate
	 */
	public Timestamp getThOfficeStartDate() {
		return thOfficeStartDate;
	}

	/**
	 * @return totalLineFlg
	 */
	public boolean isTotalLineFlg() {
		return totalLineFlg;
	}

	/**
	 * @param totalLineFlg セットする totalLineFlg
	 */
	public void setTotalLineFlg(boolean totalLineFlg) {
		this.totalLineFlg = totalLineFlg;
	}

	/**
	 * @return thSuikeiTanka
	 */
	public Long getThSuikeiTanka() {
		return thSuikeiTanka;
	}

	/**
	 * @param thSuikeiTanka セットする thSuikeiTanka
	 */
	public void setThSuikeiTanka(Long thSuikeiTanka) {
		this.thSuikeiTanka = thSuikeiTanka;
	}

	/**
	 * @return cumulativeSalesProceeds
	 */
	public Long getCumulativeSalesProceeds() {
		return cumulativeSalesProceeds;
	}

	/**
	 * @param cumulativeSalesProceeds セットする cumulativeSalesProceeds
	 */
	public void setCumulativeSalesProceeds(Long cumulativeSalesProceeds) {
		this.cumulativeSalesProceeds = cumulativeSalesProceeds;
	}

	/**
	 * @return averageSalesProceeds
	 */
	public Long getAverageSalesProceeds() {
		return averageSalesProceeds;
	}

	/**
	 * @param averageSalesProceeds セットする averageSalesProceeds
	 */
	public void setAverageSalesProceeds(Long averageSalesProceeds) {
		this.averageSalesProceeds = averageSalesProceeds;
	}
}