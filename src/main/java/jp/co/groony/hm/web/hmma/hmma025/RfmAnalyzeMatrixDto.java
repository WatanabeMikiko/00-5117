/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.io.Serializable;

/**
 * RFM分析マトリクス図DTO
 * @author shirokawa
 *
 */
public class RfmAnalyzeMatrixDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2781270933560115769L;

	/**
	 * 消費者種別
	 */
	private String consumerKbn;
	
	/**
	 * 消費者種別名
	 */
	private String consumerKbnName;
	
	/**
	 * RFMグループ1人数
	 */
	private Integer rfg1Count;
	
	/**
	 * RFMグループ2人数
	 */
	private Integer rfg2Count;
	
	/**
	 * RFMグループ3人数
	 */
	private Integer rfg3Count;
	
	/**
	 * RFMグループ4人数
	 */
	private Integer rfg4Count;
	
	/**
	 * RFMグループ5人数
	 */
	private Integer rfg5Count;
	
	/**
	 * RFMグループ6人数
	 */
	private Integer rfg6Count;
	
	/**
	 * RFMグループ7人数
	 */
	private Integer rfg7Count;

	/**
	 * @return consumerKbn
	 */
	public String getConsumerKbn() {
		return consumerKbn;
	}

	/**
	 * @param consumerKbn 設定する consumerKbn
	 */
	public void setConsumerKbn(String consumerKbn) {
		this.consumerKbn = consumerKbn;
	}

	/**
	 * @return rfg1Count
	 */
	public Integer getRfg1Count() {
		return rfg1Count;
	}

	/**
	 * @param rfg1Count 設定する rfg1Count
	 */
	public void setRfg1Count(Integer rfg1Count) {
		this.rfg1Count = rfg1Count;
	}

	/**
	 * @return rfg2Count
	 */
	public Integer getRfg2Count() {
		return rfg2Count;
	}

	/**
	 * @param rfg2Count 設定する rfg2Count
	 */
	public void setRfg2Count(Integer rfg2Count) {
		this.rfg2Count = rfg2Count;
	}

	/**
	 * @return rfg3Count
	 */
	public Integer getRfg3Count() {
		return rfg3Count;
	}

	/**
	 * @param rfg3Count 設定する rfg3Count
	 */
	public void setRfg3Count(Integer rfg3Count) {
		this.rfg3Count = rfg3Count;
	}

	/**
	 * @return rfg4Count
	 */
	public Integer getRfg4Count() {
		return rfg4Count;
	}

	/**
	 * @param rfg4Count 設定する rfg4Count
	 */
	public void setRfg4Count(Integer rfg4Count) {
		this.rfg4Count = rfg4Count;
	}

	/**
	 * @return rfg5Count
	 */
	public Integer getRfg5Count() {
		return rfg5Count;
	}

	/**
	 * @param rfg5Count 設定する rfg5Count
	 */
	public void setRfg5Count(Integer rfg5Count) {
		this.rfg5Count = rfg5Count;
	}

	/**
	 * @return rfg6Count
	 */
	public Integer getRfg6Count() {
		return rfg6Count;
	}

	/**
	 * @param rfg6Count 設定する rfg6Count
	 */
	public void setRfg6Count(Integer rfg6Count) {
		this.rfg6Count = rfg6Count;
	}

	/**
	 * @return rfg7Count
	 */
	public Integer getRfg7Count() {
		return rfg7Count;
	}

	/**
	 * @param rfg7Count 設定する rfg7Count
	 */
	public void setRfg7Count(Integer rfg7Count) {
		this.rfg7Count = rfg7Count;
	}

	/**
	 * @return consumerKbnName
	 */
	public String getConsumerKbnName() {
		return consumerKbnName;
	}

	/**
	 * @param consumerKbnName 設定する consumerKbnName
	 */
	public void setConsumerKbnName(String consumerKbnName) {
		this.consumerKbnName = consumerKbnName;
	}
	
	/**
	 * RFMグループ1カウントアップ
	 */
	public void addRfg1Count() {
		this.rfg1Count++;
	}
	
	/**
	 * RFMグループ2カウントアップ
	 */
	public void addRfg2Count() {
		this.rfg2Count++;
	}
	
	/**
	 * RFMグループ3カウントアップ
	 */
	public void addRfg3Count() {
		this.rfg3Count++;
	}
	
	/**
	 * RFMグループ4カウントアップ
	 */
	public void addRfg4Count() {
		this.rfg4Count++;
	}
	
	/**
	 * RFMグループ5カウントアップ
	 */
	public void addRfg5Count() {
		this.rfg5Count++;
	}
	
	/**
	 * RFMグループ6カウントアップ
	 */
	public void addRfg6Count() {
		this.rfg6Count++;
	}
	
	/**
	 * RFMグループ7カウントアップ
	 */
	public void addRfg7Count() {
		this.rfg7Count++;
	}
	
}
