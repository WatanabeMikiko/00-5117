/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.Serializable;

/**
 * 容量制限でのファイル種類ごと利用サイズとパーセンテージ
 * ファイル種類は、汎用マスタ"0000000118"
 *
 * @author ikemoto
 *
 */
public class FileTypeSizeDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -1669273700615652822L;

	/**
	 * ファイル種類
	 */
	private String itemCd;

	/**
	 * ファイル種類名
	 */
	private String itemName;

	/**
	 * 利用サイズ(byte)
	 */
	private long useSize;

	/**
	 * パーセンテージ
	 */
	private int percentage;

	/**
	 * @return itemCd
	 */
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd セットする itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
	}

	/**
	 * @return useSize
	 */
	public long getUseSize() {
		return useSize;
	}

	/**
	 * @param useSize セットする useSize
	 */
	public void setUseSize(long useSize) {
		this.useSize = useSize;
	}

	/**
	 * @return percentage
	 */
	public int getPercentage() {
		return percentage;
	}

	/**
	 * @param percentage セットする percentage
	 */
	public void setPercentage(int percentage) {
		this.percentage = percentage;
	}

	/**
	 * @return itemName
	 */
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName セットする itemName
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

}
