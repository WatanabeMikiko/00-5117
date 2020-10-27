/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.Serializable;


/**
 * 売上ランキングDTO
 * @author shirokawa
 *
 */
public class SalesRankingDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5156884558989000151L;

	/**
	 * 順位（今回）
	 */
	private Integer nowRank;

	/**
	 * 順位（前回）
	 */
	private Integer previousRank;

	/**
	 * 売上合計（今回）
	 */
	private Long nowSalSaleProceeds;

	/**
	 * 売上合計（前回）
	 */
	private Long previousSalSaleProceeds;

	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;

	/**
	 * ユーザ名
	 */
	private String haUserName;


	/**
	 * @return nowRank
	 */
	public Integer getNowRank() {
		return nowRank;
	}

	/**
	 * @param nowRank セットする nowRank
	 */
	public void setNowRank(Integer nowRank) {
		this.nowRank = nowRank;
	}

	/**
	 * @return previousRank
	 */
	public Integer getPreviousRank() {
		return previousRank;
	}

	/**
	 * @param previousRank セットする previousRank
	 */
	public void setPreviousRank(Integer previousRank) {
		this.previousRank = previousRank;
	}


	/**
	 * @return nowSalSaleProceeds
	 */
	public Long getNowSalSaleProceeds() {
		return nowSalSaleProceeds;
	}

	/**
	 * @param nowSalSaleProceeds セットする nowSalSaleProceeds
	 */
	public void setNowSalSaleProceeds(Long nowSalSaleProceeds) {
		this.nowSalSaleProceeds = nowSalSaleProceeds;
	}

	/**
	 * @return previousSalSaleProceeds
	 */
	public Long getPreviousSalSaleProceeds() {
		return previousSalSaleProceeds;
	}

	/**
	 * @param previousSalSaleProceeds セットする previousSalSaleProceeds
	 */
	public void setPreviousSalSaleProceeds(Long previousSalSaleProceeds) {
		this.previousSalSaleProceeds = previousSalSaleProceeds;
	}

	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName セットする tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * 順位変動
	 * 順位アップ:+　順位ダウン:-　変動なし:0
	 * @return
	 */
	public int getRankFluctuation(){
		return this.previousRank.compareTo(this.nowRank);
	}

}