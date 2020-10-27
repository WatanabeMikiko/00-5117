/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;




/**
 * クロス集計結果表
 *
 * @author hamada
 *
 */
public class CrossListDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7299605737145325491L;

	/**
	 * グラフ画像
	 */
	public String enqCrossChartImg;

	/**
	 *  マップタグ
	 */
	public String enqCrossChartmap;

	/**
	 * タイトル
	 */
	public String enqqText;


	/**
	 * @return getEnqCrossChartImg
	 */
	public String getEnqCrossChartImg() {
		return enqCrossChartImg;
	}

	/**
	 * @return getEnqCrossChartmap
	 */
	public String getEnqCrossChartmap() {
		return enqCrossChartmap;
	}

	/**
	 * @return getEnqqText
	 */
	public String getEnqqText() {
		return enqqText;
	}


	/**
	 * @param enqCrossChartImg 設定する
	 */
	public void setenqCrossChartImg(String enqCrossChartImg) {
		this.enqCrossChartImg = enqCrossChartImg;
	}

	/**
	 *
	 * @param enqCrossChartmap 設定する
	 */
	public void setEnqCrossChartmap(String enqCrossChartmap) {
		this.enqCrossChartmap = enqCrossChartmap;
	}

	/**
	 *
	 * @param enqqText 設定する
	 */
	public void setEnqqText(String enqqText) {
		this.enqqText = enqqText;
	}

}
