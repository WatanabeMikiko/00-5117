/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.net.URL;


/**
 * @author shimajiri
 *
 */
public class RssDispDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3110608970762693583L;
	
	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * RSSの内容
	 */
	private String rssText;
	/**
	 * RSSのURL
	 */
	private URL rssUrl;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * @author shimajiri
	 * @return rssText
	 */
	public String getRssText() {
		return rssText;
	}
	/**
	 * @author shimajiri
	 * @param rssText 設定する rssText
	 */
	public void setRssText(String rssText) {
		this.rssText = rssText;
	}
	/**
	 * @author shimajiri
	 * @return rssUrl
	 */
	public URL getRssUrl() {
		return rssUrl;
	}
	/**
	 * @author shimajiri
	 * @param rssUrl 設定する rssUrl
	 */
	public void setRssUrl(URL rssUrl) {
		this.rssUrl = rssUrl;
	}

}
