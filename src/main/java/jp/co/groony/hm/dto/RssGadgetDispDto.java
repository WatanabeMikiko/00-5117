/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ガジェット上で表示するRSS TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="rss_gadget_disp")
public class RssGadgetDispDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6334035791891791985L;

/*----------------------------------------------*/
/* DB項目	 									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 表示RSSNo.
	 */
	private Integer rgdCd;

	/**
	 * RSS名
	 */
	private String rgdName;

	/**
	 * リンク先RSSのURL
	 */
	private String rgdUrl;

	/**
	 * 表示順序
	 */
	private Integer pdgDispOrder;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/*--------------------------------------*/
	/* 画面表示項目							*/
	/*--------------------------------------*/
	/**
	 * RSS内容リスト
	 */
	private List<RssDispDto> rssMiniItems;
	
	/**
	 * RSSのタイトル
	 */
	private String rssTitle;
	/*--------------------------------------*/
	/* メソッド								*/
	/*--------------------------------------*/
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return rgdCd
	 */
	@Column("rgd_cd")
	public Integer getRgdCd() {
		return rgdCd;
	}

	/**
	 * @param rgdCd 設定する rgdCd
	 */
	public void setRgdCd(Integer rgdCd) {
		this.rgdCd = rgdCd;
	}

	/**
	 * @return rgdName
	 */
	@Column("rgd_name")
	public String getRgdName() {
		return rgdName;
	}

	/**
	 * @param rgdName 設定する rgdName
	 */
	public void setRgdName(String rgdName) {
		this.rgdName = rgdName;
	}

	/**
	 * @return rgdUrl
	 */
	@Column("rgd_url")
	public String getRgdUrl() {
		return rgdUrl;
	}

	/**
	 * @param rgdUrl 設定する rgdUrl
	 */
	public void setRgdUrl(String rgdUrl) {
		this.rgdUrl = rgdUrl;
	}

	/**
	 * @return pdgDispOrder
	 */
	@Column("pdg_disp_order")
	public Integer getPdgDispOrder() {
		return pdgDispOrder;
	}

	/**
	 * @param pdgDispOrder 設定する pdgDispOrder
	 */
	public void setPdgDispOrder(Integer pdgDispOrder) {
		this.pdgDispOrder = pdgDispOrder;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @author shimajiri
	 * @return rssMiniItems
	 */
	public List<RssDispDto> getRssMiniItems() {
		return rssMiniItems;
	}

	/**
	 * @author shimajiri
	 * @param rssMiniItems 設定する rssMiniItems
	 */
	public void setRssMiniItems(List<RssDispDto> rssMiniItems) {
		this.rssMiniItems = rssMiniItems;
	}

	/**
	 * @author shimajiri
	 * @return rssTitle
	 */
	public String getRssTitle() {
		return rssTitle;
	}

	/**
	 * @author shimajiri
	 * @param rssTitle 設定する rssTitle
	 */
	public void setRssTitle(String rssTitle) {
		this.rssTitle = rssTitle;
	}

}
