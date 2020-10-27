/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.Serializable;


/**
 * メールログ一覧Dto（表示用）
 * @author shimajiri;2010/06/21
 *
 */
public class MailLogDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7788230975915389163L;

	/**
	 * 日付
	 * @author shimajiri;2010/06/21
	 */
	private String date;

	/**
	 * 件名
	 * @author shimajiri;2010/06/21
	 */
	private String subject;

	/**
	 * 投稿者
	 * @author shimajiri;2010/06/21
	 */
	private String contributor;
	
	/**
	 * mailmanに保存されているhtmlページ名
	 * @author shimajiri;2010/06/22
 	 */
	private String pageName;

	/**
	 * @author shimajiri;2010/06/21
	 * @return contributor
	 */
	public String getContributor() {
		return contributor;
	}

	/**
	 * @author shimajiri;2010/06/21
	 * @param contributor 設定する contributor
	 */
	public void setContributor(String contributor) {
		this.contributor = contributor;
	}

	/**
	 * @author shimajiri;2010/06/21
	 * @return date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * @author shimajiri;2010/06/21
	 * @param date 設定する date
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * @author shimajiri;2010/06/21
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @author shimajiri;2010/06/21
	 * @param subject 設定する subject
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @author shimajiri;2010/06/22
	 * @return pageName
	 */
	public String getPageName() {
		return pageName;
	}

	/**
	 * @author shimajiri;2010/06/22
	 * @param pageName 設定する pageName
	 */
	public void setPageName(String pageName) {
		this.pageName = pageName;
	}

}
