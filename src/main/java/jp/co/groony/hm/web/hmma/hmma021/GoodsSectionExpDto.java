/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.GoodsSectionDto;


/**
 * 商品部門 拡張DTO
 * @author yamada
 *
 */
public class GoodsSectionExpDto extends GoodsSectionDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8860965909234583536L;

	/**
	 * 日付
	 */
	private Timestamp gseOpenDate;

	/**
	 * 時間帯
	 */
	private Timestamp gseTimely;

	/**
	 * 売上
	 */
	private Integer gseSalTotal;

	/**
	 * @return gseTimely
	 */
	public Timestamp getGseTimely() {
		return gseTimely;
	}

	/**
	 * @param gseTimely 設定する gseTimely
	 */
	public void setGseTimely(Timestamp gseTimely) {
		this.gseTimely = gseTimely;
	}

	/**
	 * @return gseOpenDate
	 */
	public Timestamp getGseOpenDate() {
		return gseOpenDate;
	}

	/**
	 * @param gseOpenDate 設定する gseOpenDate
	 */
	public void setGseOpenDate(Timestamp gseOpenDate) {
		this.gseOpenDate = gseOpenDate;
	}

	/**
	 * @return gseSalTotal
	 */
	public Integer getGseSalTotal() {
		return gseSalTotal;
	}

	/**
	 * @param gseSalTotal 設定する gseSalTotal
	 */
	public void setGseSalTotal(Integer gseSalTotal) {
		this.gseSalTotal = gseSalTotal;
	}

}