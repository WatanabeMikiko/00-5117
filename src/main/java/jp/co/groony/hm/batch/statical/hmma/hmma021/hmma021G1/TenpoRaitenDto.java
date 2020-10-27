/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021G1;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.batch.statical.hmma.hmma021.GoodsGroupForKeizDto;


/**
 * 店舗来店集計表DTO (KEIZカスタマイズ)
 * @author m.nishiki
 *
 */
public class TenpoRaitenDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4998300530659580677L;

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
	 * 総客数
	 */
	private Long thHeadCount;
	
	/**
	 * 柔整保険(新患)客数
	 */
	private Long juseiSinkanKyakusu;

	/**
	 * 柔整保険(再診)客数
	 */
	private Long juseiSaisinKyakusu;

	/**
	 * 柔整保険(再来)客数
	 */
	private Long juseiSairaiKyakusu;

	/**
	 * 柔整保険(合計)客数
	 */
	private Long juseiGoukeiKyakusu;
	
	
	/**
	 * 鍼灸院内(新患)客数
	 */
	private Long sinkyuInnaiSinkanKyakusu;

	/**
	 * 鍼灸院内(再診)客数
	 */
	private Long sinkyuInnaiSaisinKyakusu;

	/**
	 * 鍼灸院内(再来)客数
	 */
	private Long sinkyuInnaiSairaiKyakusu;
	/**
	 * 鍼灸院内(合計)客数
	 */
	private Long sinkyuInnaiGoukeiKyakusu;
	
	
	/**
	 * 鍼灸訪問(新患)客数
	 */
	private Long sinkyuHoumonSinkanKyakusu;

	/**
	 * 鍼灸訪問(再診)客数
	 */
	private Long sinkyuHoumonSaisinKyakusu;

	/**
	 * 鍼灸訪問(再来)客数
	 */
	private Long sinkyuHoumonSairaiKyakusu;
	
	/**
	 * 鍼灸訪問(合計)客数
	 */
	private Long sinkyuHoumonGoukeiKyakusu;
	
	
	/**
	 * 交通事故(新患)客数
	 */
	private Long jikoSinkanKyakusu;

	/**
	 * 交通事故(再診)客数
	 */
	private Long jikoSaisinKyakusu;

	/**
	 * 交通事故(再来)客数
	 */
	private Long jikoSairaiKyakusu;
	
	/**
	 * 交通事故(中止)客数
	 */
	private Long jikoChuusiKyakusu;
	
	/**
	 * 交通事故(合計)客数
	 */
	private Long jikoGoukeiKyakusu;
	
	/**
	 * 助成・生保・労災DTO
	 */
	private List<GoodsGroupForKeizDto> subsidyEtcItems;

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
	 * @return juseiSinkanKyakusu
	 */
	public Long getJuseiSinkanKyakusu() {
		return juseiSinkanKyakusu;
	}

	/**
	 * @param juseiSinkanKyakusu 設定する juseiSinkanKyakusu
	 */
	public void setJuseiSinkanKyakusu(Long juseiSinkanKyakusu) {
		this.juseiSinkanKyakusu = juseiSinkanKyakusu;
	}
	
	/**
	 * @return juseiSaisinKyakusu
	 */
	public Long getJuseiSaisinKyakusu() {
		return juseiSaisinKyakusu;
	}

	/**
	 * @param juseiSaisinKyakusu 設定する juseiSaisinKyakusu
	 */
	public void setJuseiSaisinKyakusu(Long juseiSaisinKyakusu) {
		this.juseiSaisinKyakusu = juseiSaisinKyakusu;
	}
	
	/**
	 * @return juseiSairaiKyakusu
	 */
	public Long getJuseiSairaiKyakusu() {
		return juseiSairaiKyakusu;
	}

	/**
	 * @param juseiSairaiKyakusu 設定する juseiSairaiKyakusu
	 */
	public void setJuseiSairaiKyakusu(Long juseiSairaiKyakusu) {
		this.juseiSairaiKyakusu = juseiSairaiKyakusu;
	}

	/**
	 * @return juseiGoukeiKyakusu
	 */
	public Long getJuseiGoukeiKyakusu() {
		return juseiGoukeiKyakusu;
	}

	/**
	 * @param juseiGoukeiKyakusu 設定する juseiGoukeiKyakusu
	 */
	public void setJuseiGoukeiKyakusu(Long juseiGoukeiKyakusu) {
		this.juseiGoukeiKyakusu = juseiGoukeiKyakusu;
	}
	
	/**
	 * @return sinkyuInnaiSinkanKyakusu
	 */
	public Long getSinkyuInnaiSinkanKyakusu() {
		return sinkyuInnaiSinkanKyakusu;
	}

	/**
	 * @param sinkyuInnaiSinkanKyakusu 設定する sinkyuInnaiSinkanKyakusu
	 */
	public void setSinkyuInnaiSinkanKyakusu(Long sinkyuInnaiSinkanKyakusu) {
		this.sinkyuInnaiSinkanKyakusu = sinkyuInnaiSinkanKyakusu;
	}
	
	/**
	 * @return sinkyuInnaiSaisinKyakusu
	 */
	public Long getSinkyuInnaiSaisinKyakusu() {
		return sinkyuInnaiSaisinKyakusu;
	}

	/**
	 * @param sinkyuInnaiSaisinKyakusu 設定する sinkyuInnaiSaisinKyakusu
	 */
	public void setSinkyuInnaiSaisinKyakusu(Long sinkyuInnaiSaisinKyakusu) {
		this.sinkyuInnaiSaisinKyakusu = sinkyuInnaiSaisinKyakusu;
	}
	
	/**
	 * @return sinkyuInnaiSairaiKyakusu
	 */
	public Long getSinkyuInnaiSairaiKyakusu() {
		return sinkyuInnaiSairaiKyakusu;
	}

	/**
	 * @param sinkyuInnaiSairaiKyakusu 設定する sinkyuInnaiSairaiKyakusu
	 */
	public void setSinkyuInnaiSairaiKyakusu(Long sinkyuInnaiSairaiKyakusu) {
		this.sinkyuInnaiSairaiKyakusu = sinkyuInnaiSairaiKyakusu;
	}
	
	/**
	 * @return sinkyuInnaiGoukeiKyakusu
	 */
	public Long getSinkyuInnaiGoukeiKyakusu() {
		return sinkyuInnaiGoukeiKyakusu;
	}

	/**
	 * @param sinkyuInnaiGoukeiKyakusu 設定する sinkyuInnaiGoukeiKyakusu
	 */
	public void setSinkyuInnaiGoukeiKyakusu(Long sinkyuInnaiGoukeiKyakusu) {
		this.sinkyuInnaiGoukeiKyakusu = sinkyuInnaiGoukeiKyakusu;
	}
	
	/**
	 * @return sinkyuHoumonSinkanKyakusu
	 */
	public Long getSinkyuHoumonSinkanKyakusu() {
		return sinkyuHoumonSinkanKyakusu;
	}
	
	/**
	 * @param sinkyuHoumonSinkanKyakusu 設定する sinkyuHoumonSinkanKyakusu
	 */
	public void setSinkyuHoumonSinkanKyakusu(Long sinkyuHoumonSinkanKyakusu) {
		this.sinkyuHoumonSinkanKyakusu = sinkyuHoumonSinkanKyakusu;
	}
	
	/**
	 * @return sinkyuHoumonSaisinKyakusu
	 */
	public Long getSinkyuHoumonSaisinKyakusu() {
		return sinkyuHoumonSaisinKyakusu;
	}
	
	/**
	 * @param sinkyuHoumonSaisinKyakusu 設定する sinkyuHoumonSaisinKyakusu
	 */
	public void setSinkyuHoumonSaisinKyakusu(Long sinkyuHoumonSaisinKyakusu) {
		this.sinkyuHoumonSaisinKyakusu = sinkyuHoumonSaisinKyakusu;
	}
	
	/**
	 * @return sinkyuHoumonSairaiKyakusu
	 */
	public Long getSinkyuHoumonSairaiKyakusu() {
		return sinkyuHoumonSairaiKyakusu;
	}

	/**
	 * @param sinkyuHoumonSairaiKyakusu 設定する sinkyuHoumonSairaiKyakusu
	 */
	public void setSinkyuHoumonSairaiKyakusu(Long sinkyuHoumonSairaiKyakusu) {
		this.sinkyuHoumonSairaiKyakusu = sinkyuHoumonSairaiKyakusu;
	}	
	/**
	 * @return sinkyuHoumonGoukeiKyakusu
	 */
	public Long getSinkyuHoumonGoukeiKyakusu() {
		return sinkyuHoumonGoukeiKyakusu;
	}

	/**
	 * @param sinkyuHoumonGoukeiKyakusu 設定する sinkyuHoumonGoukeiKyakusu
	 */
	public void setSinkyuHoumonGoukeiKyakusu(Long sinkyuHoumonGoukeiKyakusu) {
		this.sinkyuHoumonGoukeiKyakusu = sinkyuHoumonGoukeiKyakusu;
	}
	
	
	/**
	 * @return jikoSinkanKyakusu
	 */
	public Long getJikoSinkanKyakusu() {
		return jikoSinkanKyakusu;
	}
	
	/**
	 * @param jikoSinkanKyakusu 設定する jikoSinkanKyakusu
	 */
	public void setJikoSinkanKyakusu(Long jikoSinkanKyakusu) {
		this.jikoSinkanKyakusu = jikoSinkanKyakusu;
	}
	
	/**
	 * @return jikoSaisinKyakusu
	 */
	public Long getJikoSaisinKyakusu() {
		return jikoSaisinKyakusu;
	}
	
	/**
	 * @param jikoSaisinKyakusu 設定する jikoSaisinKyakusu
	 */
	public void setJikoSaisinKyakusu(Long jikoSaisinKyakusu) {
		this.jikoSaisinKyakusu = jikoSaisinKyakusu;
	}
	
	/**
	 * @return jikoSairaiKyakusu
	 */
	public Long getJikoSairaiKyakusu() {
		return jikoSairaiKyakusu;
	}
	
	/**
	 * @param jikoSairaiKyakusu 設定する jikoSairaiKyakusu
	 */
	public void setJikoSairaiKyakusu(Long jikoSairaiKyakusu) {
		this.jikoSairaiKyakusu = jikoSairaiKyakusu;
	}
	
	/**
	 * @return jikoChuusiKyakusu
	 */
	public Long getJikoChuusiKyakusu() {
		return jikoChuusiKyakusu;
	}

	/**
	 * @param jikoChuushiKyakusu 設定する jikoChuushiKyakusu
	 */
	public void setJikoChuusiKyakusu(Long jikoChuusiKyakusu) {
		this.jikoChuusiKyakusu = jikoChuusiKyakusu;
	}	
	/**
	 * @return jikoGoukeiKyakusu
	 */
	public Long getJikoGoukeiKyakusu() {
		return jikoGoukeiKyakusu;
	}

	/**
	 * @param jikoGoukeiKyakusu 設定する jikoGoukeiKyakusu
	 */
	public void setJikoGoukeiKyakusu(Long jikoGoukeiKyakusu) {
		this.jikoGoukeiKyakusu = jikoGoukeiKyakusu;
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
	 * @return subsidyEtcItems
	 */
	public List<GoodsGroupForKeizDto> getSubsidyEtcItems() {
		return subsidyEtcItems;
	}

	/**
	 * @param subsidyEtc セットする subsidyEtc
	 */
	public void setSubsidyEtcItems(List<GoodsGroupForKeizDto> subsidyEtcItems) {
		this.subsidyEtcItems = subsidyEtcItems;
	}
}