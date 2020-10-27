/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;


/**
 * 担当別売上実績DTO
 * @author shirokawa
 *
 */
public class SalesResultsTantouDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5799125848584030361L;

	/**
	 * 日付
	 */
	private Timestamp srtOpenDate;
	
	/**
	 * 時間帯
	 */
	private Timestamp srtTimely;
	
	/**
	 * 曜日コード
	 */
	private String srtWeekCd;
	
	/**
	 * 曜日テキスト
	 */
	private String srtWeekText;
	
	/**
	 * 営業店舗数
	 */
	private Integer srtOpenTenpoCnt;
	
	/**
	 * 店舗数
	 */
	private Integer srtTenpoCnt;
	
	/**
	 * 担当別売上実績詳細リスト
	 */
	private List<SalesResultsTantouDetailDto> srtDetailItems;

	/**
	 * @return srtDetailItems
	 */
	public List<SalesResultsTantouDetailDto> getSrtDetailItems() {
		return srtDetailItems;
	}

	/**
	 * @param srtDetailItems 設定する srtDetailItems
	 */
	public void setSrtDetailItems(List<SalesResultsTantouDetailDto> srtDetailItems) {
		this.srtDetailItems = srtDetailItems;
	}

	/**
	 * @return srtOpenDate
	 */
	public Timestamp getSrtOpenDate() {
		return srtOpenDate;
	}

	/**
	 * @param srtOpenDate 設定する srtOpenDate
	 */
	public void setSrtOpenDate(Timestamp srtOpenDate) {
		this.srtOpenDate = srtOpenDate;
	}

	/**
	 * @return srtTimely
	 */
	public Timestamp getSrtTimely() {
		return srtTimely;
	}

	/**
	 * @param srtTimely 設定する srtTimely
	 */
	public void setSrtTimely(Timestamp srtTimely) {
		this.srtTimely = srtTimely;
	}

	/**
	 * @return srtWeekCd
	 */
	public String getSrtWeekCd() {
		return srtWeekCd;
	}

	/**
	 * @param srtWeekCd 設定する srtWeekCd
	 */
	public void setSrtWeekCd(String srtWeekCd) {
		this.srtWeekCd = srtWeekCd;
	}

	/**
	 * @return srtWeekText
	 */
	public String getSrtWeekText() {
		return srtWeekText;
	}

	/**
	 * @param srtWeekText 設定する srtWeekText
	 */
	public void setSrtWeekText(String srtWeekText) {
		this.srtWeekText = srtWeekText;
	}

	/**
	 * @return srtOpenTenpoCnt
	 */
	public Integer getSrtOpenTenpoCnt() {
		return srtOpenTenpoCnt;
	}

	/**
	 * @param srtOpenTenpoCnt 設定する srtOpenTenpoCnt
	 */
	public void setSrtOpenTenpoCnt(Integer srtOpenTenpoCnt) {
		this.srtOpenTenpoCnt = srtOpenTenpoCnt;
	}

	/**
	 * @return srtTenpoCnt
	 */
	public Integer getSrtTenpoCnt() {
		return srtTenpoCnt;
	}

	/**
	 * @param srtTenpoCnt 設定する srtTenpoCnt
	 */
	public void setSrtTenpoCnt(Integer srtTenpoCnt) {
		this.srtTenpoCnt = srtTenpoCnt;
	}
	
}