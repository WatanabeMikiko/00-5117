package jp.co.groony.hm.web.hmme.hmme001;

import java.io.Serializable;

public class BuyGoodsOptionDto implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2333279606911537431L;
	public String title;
	public String element;
	/**
	 * @return title
	 */
	public String getTitle() {
		return title;
	}
	/**
	 * @param title セットする title
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * @return element
	 */
	public String getElement() {
		return element;
	}
	/**
	 * @param element セットする element
	 */
	public void setElement(String element) {
		this.element = element;
	}
}
