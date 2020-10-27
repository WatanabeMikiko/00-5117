
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author shimajiri
 *
 */
public class SalesCustomerDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5957437486508068869L;

	/**
	 * 営業日
	 */
	private Timestamp salSalesDate;

	/**
	 * 来店客数
	 */
	private Integer sumSalHeadCount;
	
	/**
	 * 職種名
	 */
	private String cpjJobNameExp;
	
	/**
	 *　リスト項目名 matu09-11-19追加
	 */
	private String kbnName;
	
	/**
	 *　リスト項目名文字数カット matu09-11-23追加
	 */
	private String kbnCutName;
	
	/**
	 * リスト項目内合計 matu09-11-23追加
	 */
	private Long kbnTotal;
	
	/**
	 * 合計単位 matu09-11-26追加
	 */
	private String kbnTotalTaniName;
	/**
	 * データ項目単位 matu09-11-26追加
	 */
	private String dataTaniName;
	
	/**
	 * 区分の内容が過去の物の時のフラグ（マスタから削除されたデータ）
	 */
	private boolean kbnOldFlag;
	
	/**
	 * 
	 */
	private BigDecimal zeroData;
	
	/**
	 * 
	 */
	private BigDecimal oneData;

	/**
	 * 
	 */
	private BigDecimal twoData;

	/**
	 * 
	 */
	private BigDecimal thrData;

	/**
	 * 
	 */
	private BigDecimal fouData;

	/**
	 * 
	 */
	private BigDecimal fivData;

	/**
	 * 
	 */
	private BigDecimal sixData;

	/**
	 * 
	 */
	private BigDecimal svnData;

	/**
	 * 
	 */
	private BigDecimal eitData;

	/**
	 * 
	 */
	private BigDecimal ninData;

	/**
	 * 
	 */
	private BigDecimal tenData;

	/**
	 * 
	 */
	private BigDecimal elvData;

	/**
	 * 
	 */
	private BigDecimal twlData;

	/**
	 * 
	 */
	private BigDecimal trtData;

	/**
	 * 
	 */
	private BigDecimal fotData;

	/**
	 * 
	 */
	private BigDecimal fitData;

	/**
	 * 
	 */
	private BigDecimal sitData;

	/**
	 * 
	 */
	private BigDecimal svtData;

	/**
	 * 
	 */
	private BigDecimal etnData;

	/**
	 * 
	 */
	private BigDecimal nitData;

	/**
	 * 
	 */
	private BigDecimal twtData;

	/**
	 * 
	 */
	private BigDecimal ttoData;

	/**
	 * 
	 */
	private BigDecimal tttData;

	/**
	 * 
	 */
	private BigDecimal ttsData;
	
	/**
	 * 
	 */
	private String zeroTime;
	
	/**
	 * 
	 */
	private String oneTime;

	/**
	 * 
	 */
	private String twoTime;

	/**
	 * 
	 */
	private String thrTime;

	/**
	 * 
	 */
	private String fouTime;

	/**
	 * 
	 */
	private String fivTime;

	/**
	 * 
	 */
	private String sixTime;

	/**
	 * 
	 */
	private String svnTime;

	/**
	 * 
	 */
	private String eitTime;

	/**
	 * 
	 */
	private String ninTime;

	/**
	 * 
	 */
	private String tenTime;

	/**
	 * 
	 */
	private String elvTime;

	/**
	 * 
	 */
	private String twlTime;

	/**
	 * 
	 */
	private String trtTime;

	/**
	 * 
	 */
	private String fotTime;

	/**
	 * 
	 */
	private String fitTime;

	/**
	 * 
	 */
	private String sitTime;

	/**
	 * 
	 */
	private String svtTime;

	/**
	 * 
	 */
	private String etnTime;

	/**
	 * 
	 */
	private String nitTime;

	/**
	 * 
	 */
	private String twtTime;

	/**
	 * 
	 */
	private String ttoTime;

	/**
	 * 
	 */
	private String tttTime;

	/**
	 * 
	 */
	private String ttsTime;
	
	/**
	 * @return kbnOldFlag
	 */
	public boolean isKbnOldFlag() {
		return kbnOldFlag;
	}

	/**
	 * @param kbnOldFlag セットする kbnOldFlag
	 */
	public void setKbnOldFlag(boolean kbnOldFlag) {
		this.kbnOldFlag = kbnOldFlag;
	}

	/**
	 * @return eitData
	 */
	public BigDecimal getEitData() {
		return eitData;
	}

	/**
	 * @param eitData 設定する eitData
	 */
	public void setEitData(BigDecimal eitData) {
		this.eitData = eitData;
	}

	/**
	 * @return elvData
	 */
	public BigDecimal getElvData() {
		return elvData;
	}

	/**
	 * @param elvData 設定する elvData
	 */
	public void setElvData(BigDecimal elvData) {
		this.elvData = elvData;
	}

	/**
	 * @return etnData
	 */
	public BigDecimal getEtnData() {
		return etnData;
	}

	/**
	 * @param etnData 設定する etnData
	 */
	public void setEtnData(BigDecimal etnData) {
		this.etnData = etnData;
	}

	/**
	 * @return fitData
	 */
	public BigDecimal getFitData() {
		return fitData;
	}

	/**
	 * @param fitData 設定する fitData
	 */
	public void setFitData(BigDecimal fitData) {
		this.fitData = fitData;
	}

	/**
	 * @return fivData
	 */
	public BigDecimal getFivData() {
		return fivData;
	}

	/**
	 * @param fivData 設定する fivData
	 */
	public void setFivData(BigDecimal fivData) {
		this.fivData = fivData;
	}

	/**
	 * @return fotData
	 */
	public BigDecimal getFotData() {
		return fotData;
	}

	/**
	 * @param fotData 設定する fotData
	 */
	public void setFotData(BigDecimal fotData) {
		this.fotData = fotData;
	}

	/**
	 * @return fouData
	 */
	public BigDecimal getFouData() {
		return fouData;
	}

	/**
	 * @param fouData 設定する fouData
	 */
	public void setFouData(BigDecimal fouData) {
		this.fouData = fouData;
	}

	/**
	 * @return ninData
	 */
	public BigDecimal getNinData() {
		return ninData;
	}

	/**
	 * @param ninData 設定する ninData
	 */
	public void setNinData(BigDecimal ninData) {
		this.ninData = ninData;
	}

	/**
	 * @return nitData
	 */
	public BigDecimal getNitData() {
		return nitData;
	}

	/**
	 * @param nitData 設定する nitData
	 */
	public void setNitData(BigDecimal nitData) {
		this.nitData = nitData;
	}

	/**
	 * @return oneData
	 */
	public BigDecimal getOneData() {
		return oneData;
	}

	/**
	 * @param oneData 設定する oneData
	 */
	public void setOneData(BigDecimal oneData) {
		this.oneData = oneData;
	}

	/**
	 * @return sitData
	 */
	public BigDecimal getSitData() {
		return sitData;
	}

	/**
	 * @param sitData 設定する sitData
	 */
	public void setSitData(BigDecimal sitData) {
		this.sitData = sitData;
	}

	/**
	 * @return sixData
	 */
	public BigDecimal getSixData() {
		return sixData;
	}

	/**
	 * @param sixData 設定する sixData
	 */
	public void setSixData(BigDecimal sixData) {
		this.sixData = sixData;
	}

	/**
	 * @return svnData
	 */
	public BigDecimal getSvnData() {
		return svnData;
	}

	/**
	 * @param svnData 設定する svnData
	 */
	public void setSvnData(BigDecimal svnData) {
		this.svnData = svnData;
	}

	/**
	 * @return svtData
	 */
	public BigDecimal getSvtData() {
		return svtData;
	}

	/**
	 * @param svtData 設定する svtData
	 */
	public void setSvtData(BigDecimal svtData) {
		this.svtData = svtData;
	}

	/**
	 * @return tenData
	 */
	public BigDecimal getTenData() {
		return tenData;
	}

	/**
	 * @param tenData 設定する tenData
	 */
	public void setTenData(BigDecimal tenData) {
		this.tenData = tenData;
	}

	/**
	 * @return thrData
	 */
	public BigDecimal getThrData() {
		return thrData;
	}

	/**
	 * @param thrData 設定する thrData
	 */
	public void setThrData(BigDecimal thrData) {
		this.thrData = thrData;
	}

	/**
	 * @return thtData
	 */
	public BigDecimal getTrtData() {
		return trtData;
	}

	/**
	 * @param thtData 設定する thtData
	 */
	public void setTrtData(BigDecimal trtData) {
		this.trtData = trtData;
	}

	/**
	 * @return ttoData
	 */
	public BigDecimal getTtoData() {
		return ttoData;
	}

	/**
	 * @param ttoData 設定する ttoData
	 */
	public void setTtoData(BigDecimal ttoData) {
		this.ttoData = ttoData;
	}

	/**
	 * @return ttsData
	 */
	public BigDecimal getTtsData() {
		return ttsData;
	}

	/**
	 * @param ttsData 設定する ttsData
	 */
	public void setTtsData(BigDecimal ttsData) {
		this.ttsData = ttsData;
	}

	/**
	 * @return tttData
	 */
	public BigDecimal getTttData() {
		return tttData;
	}

	/**
	 * @param tttData 設定する tttData
	 */
	public void setTttData(BigDecimal tttData) {
		this.tttData = tttData;
	}

	/**
	 * @return twlData
	 */
	public BigDecimal getTwlData() {
		return twlData;
	}

	/**
	 * @param twlData 設定する twlData
	 */
	public void setTwlData(BigDecimal twlData) {
		this.twlData = twlData;
	}

	/**
	 * @return twoData
	 */
	public BigDecimal getTwoData() {
		return twoData;
	}

	/**
	 * @param twoData 設定する twoData
	 */
	public void setTwoData(BigDecimal twoData) {
		this.twoData = twoData;
	}

	/**
	 * @return twtData
	 */
	public BigDecimal getTwtData() {
		return twtData;
	}

	/**
	 * @param twtData 設定する twtData
	 */
	public void setTwtData(BigDecimal twtData) {
		this.twtData = twtData;
	}

	/**
	 * @return zeroData
	 */
	public BigDecimal getZeroData() {
		return zeroData;
	}

	/**
	 * @param zeroData 設定する zeroData
	 */
	public void setZeroData(BigDecimal zeroData) {
		this.zeroData = zeroData;
	}

	/**
	 * @return cpjJobNameExp
	 */
	public String getCpjJobNameExp() {
		return cpjJobNameExp;
	}

	/**
	 * @param cpjJobNameExp 設定する cpjJobNameExp
	 */
	public void setCpjJobNameExp(String cpjJobNameExp) {
		this.cpjJobNameExp = cpjJobNameExp;
	}

	/**
	 * @return sumSalHeadCount
	 */
	public Integer getSumSalHeadCount() {
		return sumSalHeadCount;
	}

	/**
	 * @param sumSalHeadCount 設定する sumSalHeadCount
	 */
	public void setSumSalHeadCount(Integer sumSalHeadCount) {
		this.sumSalHeadCount = sumSalHeadCount;
	}

	/**
	 * @return salSalesDate
	 */
	public Timestamp getSalSalesDate() {
		return salSalesDate;
	}

	/**
	 * @param salSalesDate 設定する salSalesDate
	 */
	public void setSalSalesDate(Timestamp salSalesDate) {
		this.salSalesDate = salSalesDate;
	}

	/**
	 * @return eitTime
	 */
	public String getEitTime() {
		return eitTime;
	}

	/**
	 * @param eitTime 設定する eitTime
	 */
	public void setEitTime(String eitTime) {
		this.eitTime = eitTime;
	}

	/**
	 * @return elvTime
	 */
	public String getElvTime() {
		return elvTime;
	}

	/**
	 * @param elvTime 設定する elvTime
	 */
	public void setElvTime(String elvTime) {
		this.elvTime = elvTime;
	}

	/**
	 * @return etnTime
	 */
	public String getEtnTime() {
		return etnTime;
	}

	/**
	 * @param etnTime 設定する etnTime
	 */
	public void setEtnTime(String etnTime) {
		this.etnTime = etnTime;
	}

	/**
	 * @return fitTime
	 */
	public String getFitTime() {
		return fitTime;
	}

	/**
	 * @param fitTime 設定する fitTime
	 */
	public void setFitTime(String fitTime) {
		this.fitTime = fitTime;
	}

	/**
	 * @return fivTime
	 */
	public String getFivTime() {
		return fivTime;
	}

	/**
	 * @param fivTime 設定する fivTime
	 */
	public void setFivTime(String fivTime) {
		this.fivTime = fivTime;
	}

	/**
	 * @return fotTime
	 */
	public String getFotTime() {
		return fotTime;
	}

	/**
	 * @param fotTime 設定する fotTime
	 */
	public void setFotTime(String fotTime) {
		this.fotTime = fotTime;
	}

	/**
	 * @return fouTime
	 */
	public String getFouTime() {
		return fouTime;
	}

	/**
	 * @param fouTime 設定する fouTime
	 */
	public void setFouTime(String fouTime) {
		this.fouTime = fouTime;
	}

	/**
	 * @return ninTime
	 */
	public String getNinTime() {
		return ninTime;
	}

	/**
	 * @param ninTime 設定する ninTime
	 */
	public void setNinTime(String ninTime) {
		this.ninTime = ninTime;
	}

	/**
	 * @return nitTime
	 */
	public String getNitTime() {
		return nitTime;
	}

	/**
	 * @param nitTime 設定する nitTime
	 */
	public void setNitTime(String nitTime) {
		this.nitTime = nitTime;
	}

	/**
	 * @return oneTime
	 */
	public String getOneTime() {
		return oneTime;
	}

	/**
	 * @param oneTime 設定する oneTime
	 */
	public void setOneTime(String oneTime) {
		this.oneTime = oneTime;
	}

	/**
	 * @return sitTime
	 */
	public String getSitTime() {
		return sitTime;
	}

	/**
	 * @param sitTime 設定する sitTime
	 */
	public void setSitTime(String sitTime) {
		this.sitTime = sitTime;
	}

	/**
	 * @return sixTime
	 */
	public String getSixTime() {
		return sixTime;
	}

	/**
	 * @param sixTime 設定する sixTime
	 */
	public void setSixTime(String sixTime) {
		this.sixTime = sixTime;
	}

	/**
	 * @return svnTime
	 */
	public String getSvnTime() {
		return svnTime;
	}

	/**
	 * @param svnTime 設定する svnTime
	 */
	public void setSvnTime(String svnTime) {
		this.svnTime = svnTime;
	}

	/**
	 * @return svtTime
	 */
	public String getSvtTime() {
		return svtTime;
	}

	/**
	 * @param svtTime 設定する svtTime
	 */
	public void setSvtTime(String svtTime) {
		this.svtTime = svtTime;
	}

	/**
	 * @return tenTime
	 */
	public String getTenTime() {
		return tenTime;
	}

	/**
	 * @param tenTime 設定する tenTime
	 */
	public void setTenTime(String tenTime) {
		this.tenTime = tenTime;
	}

	/**
	 * @return thrTime
	 */
	public String getThrTime() {
		return thrTime;
	}

	/**
	 * @param thrTime 設定する thrTime
	 */
	public void setThrTime(String thrTime) {
		this.thrTime = thrTime;
	}

	/**
	 * @return trtTime
	 */
	public String getTrtTime() {
		return trtTime;
	}

	/**
	 * @param trtTime 設定する trtTime
	 */
	public void setTrtTime(String trtTime) {
		this.trtTime = trtTime;
	}

	/**
	 * @return ttoTime
	 */
	public String getTtoTime() {
		return ttoTime;
	}

	/**
	 * @param ttoTime 設定する ttoTime
	 */
	public void setTtoTime(String ttoTime) {
		this.ttoTime = ttoTime;
	}

	/**
	 * @return ttsTime
	 */
	public String getTtsTime() {
		return ttsTime;
	}

	/**
	 * @param ttsTime 設定する ttsTime
	 */
	public void setTtsTime(String ttsTime) {
		this.ttsTime = ttsTime;
	}

	/**
	 * @return tttTime
	 */
	public String getTttTime() {
		return tttTime;
	}

	/**
	 * @param tttTime 設定する tttTime
	 */
	public void setTttTime(String tttTime) {
		this.tttTime = tttTime;
	}

	/**
	 * @return twlTime
	 */
	public String getTwlTime() {
		return twlTime;
	}

	/**
	 * @param twlTime 設定する twlTime
	 */
	public void setTwlTime(String twlTime) {
		this.twlTime = twlTime;
	}

	/**
	 * @return twoTime
	 */
	public String getTwoTime() {
		return twoTime;
	}

	/**
	 * @param twoTime 設定する twoTime
	 */
	public void setTwoTime(String twoTime) {
		this.twoTime = twoTime;
	}

	/**
	 * @return twtTime
	 */
	public String getTwtTime() {
		return twtTime;
	}

	/**
	 * @param twtTime 設定する twtTime
	 */
	public void setTwtTime(String twtTime) {
		this.twtTime = twtTime;
	}

	/**
	 * @return zeroTime
	 */
	public String getZeroTime() {
		return zeroTime;
	}

	/**
	 * @param zeroTime 設定する zeroTime
	 */
	public void setZeroTime(String zeroTime) {
		this.zeroTime = zeroTime;
	}

	public String getKbnName() {
		return kbnName;
	}

	public void setKbnName(String kbnName) {
		this.kbnName = kbnName;
	}

	public Long getKbnTotal() {
		return kbnTotal;
	}

	public void setKbnTotal(Long kbnTotal) {
		this.kbnTotal = kbnTotal;
	}

	public String getKbnCutName() {
		return kbnCutName;
	}

	public void setKbnCutName(String kbnCutName) {
		this.kbnCutName = kbnCutName;
	}

	public String getDataTaniName() {
		return dataTaniName;
	}

	public void setDataTaniName(String dataTaniName) {
		this.dataTaniName = dataTaniName;
	}

	public String getKbnTotalTaniName() {
		return kbnTotalTaniName;
	}

	public void setKbnTotalTaniName(String kbnTotalTaniName) {
		this.kbnTotalTaniName = kbnTotalTaniName;
	}


}
