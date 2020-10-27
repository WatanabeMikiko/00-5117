/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.util.List;


/**
 * 横方向テーブル情報DTO
 * @author shirokawa
 *
 */
public class WidthTableDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7612150803907332892L;

	/**
	 * タイトル
	 */
	private String wtTitle;
	
	/**
	 * 内容リスト
	 */
	private List<String> wtDataItems;
	
	/**
	 * 内容
	 */
	private String wtData;
	
	/**
	 * タイトル区分
	 */
	private String wtTitleKbn;
	
	/**
	 * データフラグ（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	private boolean wtDataFlg;
	
	/**
	 * コンストラクタ
	 * @param upSalesDate
	 */
	public WidthTableDto(){
	}

	
	public String getWtTitle() {
		return wtTitle;
	}

	public void setWtTitle(String wtTitle) {
		this.wtTitle = wtTitle;
	}

	public List<String> getWtDataItems() {
		return wtDataItems;
	}

	public void setWtDataItems(List<String> wtDataItems) {
		this.wtDataItems = wtDataItems;
	}

	public String getWtData() {
		return wtData;
	}

	public void setWtData(String wtData) {
		this.wtData = wtData;
	}

	public boolean isWtDataFlg() {
		return wtDataFlg;
	}


	public void setWtDataFlg(boolean wtDataFlg) {
		this.wtDataFlg = wtDataFlg;
	}


	public String getWtTitleKbn() {
		return wtTitleKbn;
	}


	public void setWtTitleKbn(String wtTitleKbn) {
		this.wtTitleKbn = wtTitleKbn;
	}

}