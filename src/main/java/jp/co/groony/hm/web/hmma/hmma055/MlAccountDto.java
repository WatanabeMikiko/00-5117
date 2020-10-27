/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.Serializable;


/**
 * メーリングリストDto（表示用）
 * @author shimajiri;2010/06/06
 *
 */
public class MlAccountDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 492489516722135431L;

	/**
	 * メーリングリスト名
	 * @author shimajiri;2010/06/06
	 */
	private String mlName;

	/**
	 * 概要
	 * @author shimajiri;2010/06/09
	 */
	private String mlSummary;

	/**
	 * @author shimajiri;2010/06/09
	 * @return mlSummary
	 */
	public String getMlSummary() {
		return mlSummary;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @param mlSummary 設定する mlSummary
	 */
	public void setMlSummary(String mlSummary) {
		this.mlSummary = mlSummary;
	}

	/**
	 * @author shimajiri;2010/06/06
	 * @return mlName
	 */
	public String getMlName() {
		return mlName;
	}

	/**
	 * @author shimajiri;2010/06/06
	 * @param mlName 設定する mlName
	 */
	public void setMlName(String mlName) {
		this.mlName = mlName;
	}

}
