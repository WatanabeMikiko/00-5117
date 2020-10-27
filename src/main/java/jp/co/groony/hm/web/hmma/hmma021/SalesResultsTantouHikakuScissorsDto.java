/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;


/**
 * 担当別売上実績DTO(シザーズ)
 * @author h.yamada
 *
 */
public class SalesResultsTantouHikakuScissorsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7625979914914360306L;

	/**
	 * 担当コード
	 */
	private String srthHaUserId;

	/**
	 * 担当名
	 */
	private String srthHaUserName;

	/**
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
	 * 総売上
	 */
	private Long thSalTotal;

	/**
	 * 総客数
	 */
	private Long thHeadCount;

	/**
	 * 総客単価
	 */
	private Long thSalUnitPrice;

	/**
	 * 技術売上
	 */
	private Long gijutsuUriage;

	/**
	 * 技術客数
	 */
	private Long gijutsuKyakusu;

	/**
	 * 技術単価
	 */
	private Long gijutsuTanka;

	/**
	 * 店販売上
	 */
	private Long tenpanUriage;

	/**
	 * 店販客数
	 */
	private Long tenpanKyakusu;

	/**
	 * 店販単価
	 */
	private Long tenpanTanka;

	/**
	 * 指名技術売上
	 */
	private Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	private Long shimeiGijutsuKyakusu;

	/**
	 * 指名技術単価
	 */
	private Long shimeiGijutsuTanka;

	/**
	 * フリー技術売上
	 */
	private Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	private Long freeGijutsuKyakusu;

	/**
	 * フリー技術単価
	 */
	private Long freeGijutsuTanka;

	/**
	 * 男性客売上
	 */
	private Long manUriage;

	/**
	 * 男性客客数
	 */
	private Long manKyakusu;

	/**
	 * 男性客単価
	 */
	private Long manTanka;

	/**
	 * 女性客売上
	 */
	private Long womanUriage;

	/**
	 * 女性客客数
	 */
	private Long womanKyakusu;

	/**
	 * 女性客単価
	 */
	private Long womanTanka;

	/**
	 * 性別不明客売上
	 */
	private Long otherManUriage;

	/**
	 * 性別不明客客数
	 */
	private Long otherManKyakusu;

	/**
	 * 性別不明客単価
	 */
	private Long otherManTanka;

	/**
	 * チャージチケット利用
	 */
	private Long chargeTicketsUsed;

	/**
	 * コースチケット利用
	 */
	private Long courseTicketsUsed;

	/**
	 * 新規客売上
	 */
	private Long visitFirstUriage;

	/**
	 * 新規客客数
	 */
	private Long visitFirstKyakusu;

	/**
	 * 新規客単価
	 */
	private Long visitFirstTanka;

	/**
	 * 再来客売上
	 */
	private Long visitSecondUriage;

	/**
	 * 再来客客数
	 */
	private Long visitSecondKyakusu;

	/**
	 * 再来客単価
	 */
	private Long visitSecondTanka;

	/**
	 * 固定客売上
	 */
	private Long visitKoteiUriage;

	/**
	 * 固定客客数
	 */
	private Long visitKoteiKyakusu;

	/**
	 * 固定客単価
	 */
	private Long visitKoteiTanka;

	/**
	 * ごぶさた客売上
	 */
	private Long visitSilenceUriage;

	/**
	 * ごぶさた客客数
	 */
	private Long visitSilenceKyakusu;

	/**
	 * ごぶさた客単価
	 */
	private Long visitSilenceTanka;

	/**
	 * 店舗名称（表示用）
	 */
	private String tenpoGroupNameDisp;

	/**
	 * 売上実績開始日
	 */
	private Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	private Timestamp uriageEndDate;

	/**
	 * 商品グループリスト
	 */
	private List<SrthScissorsGoodsGroupDto> goodsGroupJissekiItems;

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
	 * @return thSalTotal
	 */
	public Long getThSalTotal() {
		return thSalTotal;
	}

	/**
	 * @param thSalTotal 設定する thSalTotal
	 */
	public void setThSalTotal(Long thSalTotal) {
		this.thSalTotal = thSalTotal;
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
	 * @return gijutsuUriage
	 */
	public Long getGijutsuUriage() {
		return gijutsuUriage;
	}

	/**
	 * @param gijutsuUriage セットする gijutsuUriage
	 */
	public void setGijutsuUriage(Long gijutsuUriage) {
		this.gijutsuUriage = gijutsuUriage;
	}

	/**
	 * @return gijutsuKyakusu
	 */
	public Long getGijutsuKyakusu() {
		return gijutsuKyakusu;
	}

	/**
	 * @param gijutsuKyakusu セットする gijutsuKyakusu
	 */
	public void setGijutsuKyakusu(Long gijutsuKyakusu) {
		this.gijutsuKyakusu = gijutsuKyakusu;
	}

	/**
	 * @return tenpanUriage
	 */
	public Long getTenpanUriage() {
		return tenpanUriage;
	}

	/**
	 * @param tenpanUriage セットする tenpanUriage
	 */
	public void setTenpanUriage(Long tenpanUriage) {
		this.tenpanUriage = tenpanUriage;
	}

	/**
	 * @return tenpanKyakusu
	 */
	public Long getTenpanKyakusu() {
		return tenpanKyakusu;
	}

	/**
	 * @param tenpanKyakusu セットする tenpanKyakusu
	 */
	public void setTenpanKyakusu(Long tenpanKyakusu) {
		this.tenpanKyakusu = tenpanKyakusu;
	}

	/**
	 * @return shimeiGijutsuUriage
	 */
	public Long getShimeiGijutsuUriage() {
		return shimeiGijutsuUriage;
	}

	/**
	 * @param shimeiGijutsuUriage セットする shimeiGijutsuUriage
	 */
	public void setShimeiGijutsuUriage(Long shimeiGijutsuUriage) {
		this.shimeiGijutsuUriage = shimeiGijutsuUriage;
	}

	/**
	 * @return shimeiGijutsuKyakusu
	 */
	public Long getShimeiGijutsuKyakusu() {
		return shimeiGijutsuKyakusu;
	}

	/**
	 * @param shimeiGijutsuKyakusu セットする shimeiGijutsuKyakusu
	 */
	public void setShimeiGijutsuKyakusu(Long shimeiGijutsuKyakusu) {
		this.shimeiGijutsuKyakusu = shimeiGijutsuKyakusu;
	}

	/**
	 * @return freeGijutsuUriage
	 */
	public Long getFreeGijutsuUriage() {
		return freeGijutsuUriage;
	}

	/**
	 * @param freeGijutsuUriage セットする freeGijutsuUriage
	 */
	public void setFreeGijutsuUriage(Long freeGijutsuUriage) {
		this.freeGijutsuUriage = freeGijutsuUriage;
	}

	/**
	 * @return freeGijutsuKyakusu
	 */
	public Long getFreeGijutsuKyakusu() {
		return freeGijutsuKyakusu;
	}

	/**
	 * @param freeGijutsuKyakusu セットする freeGijutsuKyakusu
	 */
	public void setFreeGijutsuKyakusu(Long freeGijutsuKyakusu) {
		this.freeGijutsuKyakusu = freeGijutsuKyakusu;
	}

	/**
	 * @return srthHaUserId
	 */
	public String getSrthHaUserId() {
		return srthHaUserId;
	}
	/**
	 * @param srthHaUserId 設定する srthHaUserId
	 */
	public void setSrthHaUserId(String srthHaUserId) {
		this.srthHaUserId = srthHaUserId;
	}
	/**
	 * @return srthHaUserName
	 */
	public String getSrthHaUserName() {
		return srthHaUserName;
	}
	/**
	 * @param srthHaUserName 設定する srthHaUserName
	 */
	public void setSrthHaUserName(String srthHaUserName) {
		this.srthHaUserName = srthHaUserName;
	}

	/**
	 * @return thSalUnitPrice
	 */
	public Long getThSalUnitPrice() {
		return thSalUnitPrice;
	}

	/**
	 * @param thSalUnitPrice セットする thSalUnitPrice
	 */
	public void setThSalUnitPrice(Long thSalUnitPrice) {
		this.thSalUnitPrice = thSalUnitPrice;
	}

	/**
	 * @return gijutsuTanka
	 */
	public Long getGijutsuTanka() {
		return gijutsuTanka;
	}

	/**
	 * @param gijutsuTanka セットする gijutsuTanka
	 */
	public void setGijutsuTanka(Long gijutsuTanka) {
		this.gijutsuTanka = gijutsuTanka;
	}

	/**
	 * @return tenpanTanka
	 */
	public Long getTenpanTanka() {
		return tenpanTanka;
	}

	/**
	 * @param tenpanTanka セットする tenpanTanka
	 */
	public void setTenpanTanka(Long tenpanTanka) {
		this.tenpanTanka = tenpanTanka;
	}

	/**
	 * @return shimeiGijutsuTanka
	 */
	public Long getShimeiGijutsuTanka() {
		return shimeiGijutsuTanka;
	}

	/**
	 * @param shimeiGijutsuTanka セットする shimeiGijutsuTanka
	 */
	public void setShimeiGijutsuTanka(Long shimeiGijutsuTanka) {
		this.shimeiGijutsuTanka = shimeiGijutsuTanka;
	}

	/**
	 * @return freeGijutsuTanka
	 */
	public Long getFreeGijutsuTanka() {
		return freeGijutsuTanka;
	}

	/**
	 * @param freeGijutsuTanka セットする freeGijutsuTanka
	 */
	public void setFreeGijutsuTanka(Long freeGijutsuTanka) {
		this.freeGijutsuTanka = freeGijutsuTanka;
	}

	/**
	 * @return manUriage
	 */
	public Long getManUriage() {
		return manUriage;
	}

	/**
	 * @param manUriage セットする manUriage
	 */
	public void setManUriage(Long manUriage) {
		this.manUriage = manUriage;
	}

	/**
	 * @return manKyakusu
	 */
	public Long getManKyakusu() {
		return manKyakusu;
	}

	/**
	 * @param manKyakusu セットする manKyakusu
	 */
	public void setManKyakusu(Long manKyakusu) {
		this.manKyakusu = manKyakusu;
	}

	/**
	 * @return manTanka
	 */
	public Long getManTanka() {
		return manTanka;
	}

	/**
	 * @param manTanka セットする manTanka
	 */
	public void setManTanka(Long manTanka) {
		this.manTanka = manTanka;
	}

	/**
	 * @return womanUriage
	 */
	public Long getWomanUriage() {
		return womanUriage;
	}

	/**
	 * @param womanUriage セットする womanUriage
	 */
	public void setWomanUriage(Long womanUriage) {
		this.womanUriage = womanUriage;
	}

	/**
	 * @return womanKyakusu
	 */
	public Long getWomanKyakusu() {
		return womanKyakusu;
	}

	/**
	 * @param womanKyakusu セットする womanKyakusu
	 */
	public void setWomanKyakusu(Long womanKyakusu) {
		this.womanKyakusu = womanKyakusu;
	}

	/**
	 * @return womanTanka
	 */
	public Long getWomanTanka() {
		return womanTanka;
	}

	/**
	 * @param womanTanka セットする womanTanka
	 */
	public void setWomanTanka(Long womanTanka) {
		this.womanTanka = womanTanka;
	}

	/**
	 * @return otherManUriage
	 */
	public Long getOtherManUriage() {
		return otherManUriage;
	}

	/**
	 * @param otherManUriage セットする otherManUriage
	 */
	public void setOtherManUriage(Long otherManUriage) {
		this.otherManUriage = otherManUriage;
	}

	/**
	 * @return otherManKyakusu
	 */
	public Long getOtherManKyakusu() {
		return otherManKyakusu;
	}

	/**
	 * @param otherManKyakusu セットする otherManKyakusu
	 */
	public void setOtherManKyakusu(Long otherManKyakusu) {
		this.otherManKyakusu = otherManKyakusu;
	}

	/**
	 * @return otherManTanka
	 */
	public Long getOtherManTanka() {
		return otherManTanka;
	}

	/**
	 * @param otherManTanka セットする otherManTanka
	 */
	public void setOtherManTanka(Long otherManTanka) {
		this.otherManTanka = otherManTanka;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp セットする tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return visitFirstUriage
	 */
	public Long getVisitFirstUriage() {
		return visitFirstUriage;
	}

	/**
	 * @param visitFirstUriage セットする visitFirstUriage
	 */
	public void setVisitFirstUriage(Long visitFirstUriage) {
		this.visitFirstUriage = visitFirstUriage;
	}

	/**
	 * @return visitFirstKyakusu
	 */
	public Long getVisitFirstKyakusu() {
		return visitFirstKyakusu;
	}

	/**
	 * @param visitFirstKyakusu セットする visitFirstKyakusu
	 */
	public void setVisitFirstKyakusu(Long visitFirstKyakusu) {
		this.visitFirstKyakusu = visitFirstKyakusu;
	}

	/**
	 * @return visitFirstTanka
	 */
	public Long getVisitFirstTanka() {
		return visitFirstTanka;
	}

	/**
	 * @param visitFirstTanka セットする visitFirstTanka
	 */
	public void setVisitFirstTanka(Long visitFirstTanka) {
		this.visitFirstTanka = visitFirstTanka;
	}

	/**
	 * @return visitSecondUriage
	 */
	public Long getVisitSecondUriage() {
		return visitSecondUriage;
	}

	/**
	 * @param visitSecondUriage セットする visitSecondUriage
	 */
	public void setVisitSecondUriage(Long visitSecondUriage) {
		this.visitSecondUriage = visitSecondUriage;
	}

	/**
	 * @return visitSecondKyakusu
	 */
	public Long getVisitSecondKyakusu() {
		return visitSecondKyakusu;
	}

	/**
	 * @param visitSecondKyakusu セットする visitSecondKyakusu
	 */
	public void setVisitSecondKyakusu(Long visitSecondKyakusu) {
		this.visitSecondKyakusu = visitSecondKyakusu;
	}

	/**
	 * @return visitSecondTanka
	 */
	public Long getVisitSecondTanka() {
		return visitSecondTanka;
	}

	/**
	 * @param visitSecondTanka セットする visitSecondTanka
	 */
	public void setVisitSecondTanka(Long visitSecondTanka) {
		this.visitSecondTanka = visitSecondTanka;
	}

	/**
	 * @return visitKoteiUriage
	 */
	public Long getVisitKoteiUriage() {
		return visitKoteiUriage;
	}

	/**
	 * @param visitKoteiUriage セットする visitKoteiUriage
	 */
	public void setVisitKoteiUriage(Long visitKoteiUriage) {
		this.visitKoteiUriage = visitKoteiUriage;
	}

	/**
	 * @return visitKoteiKyakusu
	 */
	public Long getVisitKoteiKyakusu() {
		return visitKoteiKyakusu;
	}

	/**
	 * @param visitKoteiKyakusu セットする visitKoteiKyakusu
	 */
	public void setVisitKoteiKyakusu(Long visitKoteiKyakusu) {
		this.visitKoteiKyakusu = visitKoteiKyakusu;
	}

	/**
	 * @return visitKoteiTanka
	 */
	public Long getVisitKoteiTanka() {
		return visitKoteiTanka;
	}

	/**
	 * @param visitKoteiTanka セットする visitKoteiTanka
	 */
	public void setVisitKoteiTanka(Long visitKoteiTanka) {
		this.visitKoteiTanka = visitKoteiTanka;
	}

	/**
	 * @return visitSilenceUriage
	 */
	public Long getVisitSilenceUriage() {
		return visitSilenceUriage;
	}

	/**
	 * @param visitSilenceUriage セットする visitSilenceUriage
	 */
	public void setVisitSilenceUriage(Long visitSilenceUriage) {
		this.visitSilenceUriage = visitSilenceUriage;
	}

	/**
	 * @return visitSilenceKyakusu
	 */
	public Long getVisitSilenceKyakusu() {
		return visitSilenceKyakusu;
	}

	/**
	 * @param visitSilenceKyakusu セットする visitSilenceKyakusu
	 */
	public void setVisitSilenceKyakusu(Long visitSilenceKyakusu) {
		this.visitSilenceKyakusu = visitSilenceKyakusu;
	}

	/**
	 * @return visitSilenceTanka
	 */
	public Long getVisitSilenceTanka() {
		return visitSilenceTanka;
	}

	/**
	 * @param visitSilenceTanka セットする visitSilenceTanka
	 */
	public void setVisitSilenceTanka(Long visitSilenceTanka) {
		this.visitSilenceTanka = visitSilenceTanka;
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
	 * @return goodsGroupJissekiItems
	 */
	public List<SrthScissorsGoodsGroupDto> getGoodsGroupJissekiItems() {
		return goodsGroupJissekiItems;
	}

	/**
	 * @param goodsGroupJissekiItems セットする goodsGroupJissekiItems
	 */
	public void setGoodsGroupJissekiItems(
			List<SrthScissorsGoodsGroupDto> goodsGroupJissekiItems) {
		this.goodsGroupJissekiItems = goodsGroupJissekiItems;
	}

	/**
	 * @return chargeTicketsUsed
	 */
	public Long getChargeTicketsUsed() {
		return chargeTicketsUsed;
	}

	/**
	 * @param chargeTicketsUsed セットする chargeTicketsUsed
	 */
	public void setChargeTicketsUsed(Long chargeTicketsUsed) {
		this.chargeTicketsUsed = chargeTicketsUsed;
	}

	/**
	 * @return courseTicketsUsed
	 */
	public Long getCourseTicketsUsed() {
		return courseTicketsUsed;
	}

	/**
	 * @param courseTicketsUsed セットする courseTicketsUsed
	 */
	public void setCourseTicketsUsed(Long courseTicketsUsed) {
		this.courseTicketsUsed = courseTicketsUsed;
	}
}