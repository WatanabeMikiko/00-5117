/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.util.GrStr;

/**
 * 再来店分析データ情報DTO
 * @author shirokawa
 *
 */
public class RevisitAnalyzeDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7923613085796669169L;

	/**
	 * 当月初来店人数
	 */
	private Integer firstVisit;
	
	/**
	 * 当月初来店区分
	 */
	private String firstVisitKbn;
	
	/**
	 * 当月又は1ヵ月後再来店人数
	 */
	private Integer revisit01Count;
	/**
	 * 当月又は1ヵ月後累計再来店率
	 */
	private BigDecimal revisit01Percent;
	/**
	 * 当月又は1ヵ月後表示フラグ
	 */
	private boolean revisit01DispFlg;
	
	/**
	 * 2ヵ月後再来店人数
	 */
	private Integer revisit02Count;
	/**
	 * 2ヵ月後累計再来店率
	 */
	private BigDecimal revisit02Percent;
	/**
	 * 2ヵ月後表示フラグ
	 */
	private boolean revisit02DispFlg;
	
	/**
	 * 3ヵ月後再来店人数
	 */
	private Integer revisit03Count;
	/**
	 * 3ヵ月後累計再来店率
	 */
	private BigDecimal revisit03Percent;
	/**
	 * 3ヵ月後表示フラグ
	 */
	private boolean revisit03DispFlg;
	
	/**
	 * 4ヵ月後再来店人数
	 */
	private Integer revisit04Count;
	/**
	 * 4ヵ月後累計再来店率
	 */
	private BigDecimal revisit04Percent;
	/**
	 * 4ヵ月後表示フラグ
	 */
	private boolean revisit04DispFlg;
	
	/**
	 * 5ヵ月後再来店人数
	 */
	private Integer revisit05Count;
	/**
	 * 5ヵ月後累計再来店率
	 */
	private BigDecimal revisit05Percent;
	/**
	 * 5ヵ月後表示フラグ
	 */
	private boolean revisit05DispFlg;
	
	/**
	 * 6ヵ月後再来店人数
	 */
	private Integer revisit06Count;
	/**
	 * 6ヵ月後累計再来店率
	 */
	private BigDecimal revisit06Percent;
	/**
	 * 6ヵ月後表示フラグ
	 */
	private boolean revisit06DispFlg;
	
	/**
	 * 7ヵ月後再来店人数
	 */
	private Integer revisit07Count;
	/**
	 * 7ヵ月後累計再来店率
	 */
	private BigDecimal revisit07Percent;
	/**
	 * 7ヵ月後表示フラグ
	 */
	private boolean revisit07DispFlg;
	
	/**
	 * 8ヵ月後再来店人数
	 */
	private Integer revisit08Count;
	/**
	 * 8ヵ月後累計再来店率
	 */
	private BigDecimal revisit08Percent;
	/**
	 * 8ヵ月後表示フラグ
	 */
	private boolean revisit08DispFlg;
	
	/**
	 * 9ヵ月後再来店人数
	 */
	private Integer revisit09Count;
	/**
	 * 9ヵ月後累計再来店率
	 */
	private BigDecimal revisit09Percent;
	/**
	 * 9ヵ月後表示フラグ
	 */
	private boolean revisit09DispFlg;
	
	/**
	 * 10ヵ月後再来店人数
	 */
	private Integer revisit10Count;
	/**
	 * 10ヵ月後累計再来店率
	 */
	private BigDecimal revisit10Percent;
	/**
	 * 10ヵ月後表示フラグ
	 */
	private boolean revisit10DispFlg;
	
	/**
	 * 11ヵ月後再来店人数
	 */
	private Integer revisit11Count;
	/**
	 * 11ヵ月後累計再来店率
	 */
	private BigDecimal revisit11Percent;
	/**
	 * 11ヵ月後表示フラグ
	 */
	private boolean revisit11DispFlg;
	
	/**
	 * 累計再来店人数
	 */
	private Integer revisitTotalCount;
	/**
	 * 累計再来店率
	 */
	private BigDecimal revisitTotalPercent;
	
	/**
	 * 失客数
	 */
	private Integer notRevisitCount;
	/**
	 * 失客率
	 */
	private BigDecimal notRevisitPercent;
	/**
	 * 失客顧客No一覧
	 */
	private String notRevisitKaiinNo;
	
	/**
	 * 前埋め用文字リスト（値の先頭を左にずらすために挿入する文字リスト）
	 */
	private List<String> fillItems;
	/**
	 * 前埋め用文字（値の先頭を左にずらすために挿入する文字）
	 */
	private String fill;
	
	/**
	 * @return fill
	 */
	public String getFill() {
		return fill;
	}
	/**
	 * @param fill 設定する fill
	 */
	public void setFill(String fill) {
		this.fill = fill;
	}
	/**
	 * @return fillItems
	 */
	public List<String> getFillItems() {
		return fillItems;
	}
	/**
	 * @param fillItems 設定する fillItems
	 */
	public void setFillItems(List<String> fillItems) {
		this.fillItems = fillItems;
	}
	/**
	 * @return firstVisit
	 */
	public Integer getFirstVisit() {
		return firstVisit;
	}
	/**
	 * @param firstVisit 設定する firstVisit
	 */
	public void setFirstVisit(Integer firstVisit) {
		this.firstVisit = firstVisit;
	}
	/**
	 * @return notRevisitCount
	 */
	public Integer getNotRevisitCount() {
		return notRevisitCount;
	}
	/**
	 * @param notRevisitCount 設定する notRevisitCount
	 */
	public void setNotRevisitCount(Integer notRevisitCount) {
		this.notRevisitCount = notRevisitCount;
	}
	/**
	 * @return notRevisitKaiinNo
	 */
	public String getNotRevisitKaiinNo() {
		return notRevisitKaiinNo;
	}
	/**
	 * @param notRevisitKaiinNo 設定する notRevisitKaiinNo
	 */
	public void setNotRevisitKaiinNo(String notRevisitKaiinNo) {
		this.notRevisitKaiinNo = notRevisitKaiinNo;
	}
	/**
	 * @return notRevisitPercent
	 */
	public BigDecimal getNotRevisitPercent() {
		return notRevisitPercent;
	}
	/**
	 * @param notRevisitPercent 設定する notRevisitPercent
	 */
	public void setNotRevisitPercent(BigDecimal notRevisitPercent) {
		this.notRevisitPercent = notRevisitPercent;
	}
	/**
	 * @return revisit01Count
	 */
	public Integer getRevisit01Count() {
		return revisit01Count;
	}
	/**
	 * @param revisit01Count 設定する revisit01Count
	 */
	public void setRevisit01Count(Integer revisit01Count) {
		this.revisit01Count = revisit01Count;
	}
	/**
	 * @return revisit01DispFlg
	 */
	public boolean isRevisit01DispFlg() {
		return revisit01DispFlg;
	}
	/**
	 * @param revisit01DispFlg 設定する revisit01DispFlg
	 */
	public void setRevisit01DispFlg(boolean revisit01DispFlg) {
		this.revisit01DispFlg = revisit01DispFlg;
	}
	/**
	 * @return revisit01Percent
	 */
	public BigDecimal getRevisit01Percent() {
		return revisit01Percent;
	}
	/**
	 * @param revisit01Percent 設定する revisit01Percent
	 */
	public void setRevisit01Percent(BigDecimal revisit01Percent) {
		this.revisit01Percent = revisit01Percent;
	}
	/**
	 * @return revisit02Count
	 */
	public Integer getRevisit02Count() {
		return revisit02Count;
	}
	/**
	 * @param revisit02Count 設定する revisit02Count
	 */
	public void setRevisit02Count(Integer revisit02Count) {
		this.revisit02Count = revisit02Count;
	}
	/**
	 * @return revisit02DispFlg
	 */
	public boolean isRevisit02DispFlg() {
		return revisit02DispFlg;
	}
	/**
	 * @param revisit02DispFlg 設定する revisit02DispFlg
	 */
	public void setRevisit02DispFlg(boolean revisit02DispFlg) {
		this.revisit02DispFlg = revisit02DispFlg;
	}
	/**
	 * @return revisit02Percent
	 */
	public BigDecimal getRevisit02Percent() {
		return revisit02Percent;
	}
	/**
	 * @param revisit02Percent 設定する revisit02Percent
	 */
	public void setRevisit02Percent(BigDecimal revisit02Percent) {
		this.revisit02Percent = revisit02Percent;
	}
	/**
	 * @return revisit03Count
	 */
	public Integer getRevisit03Count() {
		return revisit03Count;
	}
	/**
	 * @param revisit03Count 設定する revisit03Count
	 */
	public void setRevisit03Count(Integer revisit03Count) {
		this.revisit03Count = revisit03Count;
	}
	/**
	 * @return revisit03DispFlg
	 */
	public boolean isRevisit03DispFlg() {
		return revisit03DispFlg;
	}
	/**
	 * @param revisit03DispFlg 設定する revisit03DispFlg
	 */
	public void setRevisit03DispFlg(boolean revisit03DispFlg) {
		this.revisit03DispFlg = revisit03DispFlg;
	}
	/**
	 * @return revisit03Percent
	 */
	public BigDecimal getRevisit03Percent() {
		return revisit03Percent;
	}
	/**
	 * @param revisit03Percent 設定する revisit03Percent
	 */
	public void setRevisit03Percent(BigDecimal revisit03Percent) {
		this.revisit03Percent = revisit03Percent;
	}
	/**
	 * @return revisit04Count
	 */
	public Integer getRevisit04Count() {
		return revisit04Count;
	}
	/**
	 * @param revisit04Count 設定する revisit04Count
	 */
	public void setRevisit04Count(Integer revisit04Count) {
		this.revisit04Count = revisit04Count;
	}
	/**
	 * @return revisit04DispFlg
	 */
	public boolean isRevisit04DispFlg() {
		return revisit04DispFlg;
	}
	/**
	 * @param revisit04DispFlg 設定する revisit04DispFlg
	 */
	public void setRevisit04DispFlg(boolean revisit04DispFlg) {
		this.revisit04DispFlg = revisit04DispFlg;
	}
	/**
	 * @return revisit04Percent
	 */
	public BigDecimal getRevisit04Percent() {
		return revisit04Percent;
	}
	/**
	 * @param revisit04Percent 設定する revisit04Percent
	 */
	public void setRevisit04Percent(BigDecimal revisit04Percent) {
		this.revisit04Percent = revisit04Percent;
	}
	/**
	 * @return revisit05Count
	 */
	public Integer getRevisit05Count() {
		return revisit05Count;
	}
	/**
	 * @param revisit05Count 設定する revisit05Count
	 */
	public void setRevisit05Count(Integer revisit05Count) {
		this.revisit05Count = revisit05Count;
	}
	/**
	 * @return revisit05DispFlg
	 */
	public boolean isRevisit05DispFlg() {
		return revisit05DispFlg;
	}
	/**
	 * @param revisit05DispFlg 設定する revisit05DispFlg
	 */
	public void setRevisit05DispFlg(boolean revisit05DispFlg) {
		this.revisit05DispFlg = revisit05DispFlg;
	}
	/**
	 * @return revisit05Percent
	 */
	public BigDecimal getRevisit05Percent() {
		return revisit05Percent;
	}
	/**
	 * @param revisit05Percent 設定する revisit05Percent
	 */
	public void setRevisit05Percent(BigDecimal revisit05Percent) {
		this.revisit05Percent = revisit05Percent;
	}
	/**
	 * @return revisit06Count
	 */
	public Integer getRevisit06Count() {
		return revisit06Count;
	}
	/**
	 * @param revisit06Count 設定する revisit06Count
	 */
	public void setRevisit06Count(Integer revisit06Count) {
		this.revisit06Count = revisit06Count;
	}
	/**
	 * @return revisit06DispFlg
	 */
	public boolean isRevisit06DispFlg() {
		return revisit06DispFlg;
	}
	/**
	 * @param revisit06DispFlg 設定する revisit06DispFlg
	 */
	public void setRevisit06DispFlg(boolean revisit06DispFlg) {
		this.revisit06DispFlg = revisit06DispFlg;
	}
	/**
	 * @return revisit06Percent
	 */
	public BigDecimal getRevisit06Percent() {
		return revisit06Percent;
	}
	/**
	 * @param revisit06Percent 設定する revisit06Percent
	 */
	public void setRevisit06Percent(BigDecimal revisit06Percent) {
		this.revisit06Percent = revisit06Percent;
	}
	/**
	 * @return revisit07Count
	 */
	public Integer getRevisit07Count() {
		return revisit07Count;
	}
	/**
	 * @param revisit07Count 設定する revisit07Count
	 */
	public void setRevisit07Count(Integer revisit07Count) {
		this.revisit07Count = revisit07Count;
	}
	/**
	 * @return revisit07DispFlg
	 */
	public boolean isRevisit07DispFlg() {
		return revisit07DispFlg;
	}
	/**
	 * @param revisit07DispFlg 設定する revisit07DispFlg
	 */
	public void setRevisit07DispFlg(boolean revisit07DispFlg) {
		this.revisit07DispFlg = revisit07DispFlg;
	}
	/**
	 * @return revisit07Percent
	 */
	public BigDecimal getRevisit07Percent() {
		return revisit07Percent;
	}
	/**
	 * @param revisit07Percent 設定する revisit07Percent
	 */
	public void setRevisit07Percent(BigDecimal revisit07Percent) {
		this.revisit07Percent = revisit07Percent;
	}
	/**
	 * @return revisit08Count
	 */
	public Integer getRevisit08Count() {
		return revisit08Count;
	}
	/**
	 * @param revisit08Count 設定する revisit08Count
	 */
	public void setRevisit08Count(Integer revisit08Count) {
		this.revisit08Count = revisit08Count;
	}
	/**
	 * @return revisit08DispFlg
	 */
	public boolean isRevisit08DispFlg() {
		return revisit08DispFlg;
	}
	/**
	 * @param revisit08DispFlg 設定する revisit08DispFlg
	 */
	public void setRevisit08DispFlg(boolean revisit08DispFlg) {
		this.revisit08DispFlg = revisit08DispFlg;
	}
	/**
	 * @return revisit08Percent
	 */
	public BigDecimal getRevisit08Percent() {
		return revisit08Percent;
	}
	/**
	 * @param revisit08Percent 設定する revisit08Percent
	 */
	public void setRevisit08Percent(BigDecimal revisit08Percent) {
		this.revisit08Percent = revisit08Percent;
	}
	/**
	 * @return revisit09Count
	 */
	public Integer getRevisit09Count() {
		return revisit09Count;
	}
	/**
	 * @param revisit09Count 設定する revisit09Count
	 */
	public void setRevisit09Count(Integer revisit09Count) {
		this.revisit09Count = revisit09Count;
	}
	/**
	 * @return revisit09DispFlg
	 */
	public boolean isRevisit09DispFlg() {
		return revisit09DispFlg;
	}
	/**
	 * @param revisit09DispFlg 設定する revisit09DispFlg
	 */
	public void setRevisit09DispFlg(boolean revisit09DispFlg) {
		this.revisit09DispFlg = revisit09DispFlg;
	}
	/**
	 * @return revisit09Percent
	 */
	public BigDecimal getRevisit09Percent() {
		return revisit09Percent;
	}
	/**
	 * @param revisit09Percent 設定する revisit09Percent
	 */
	public void setRevisit09Percent(BigDecimal revisit09Percent) {
		this.revisit09Percent = revisit09Percent;
	}
	/**
	 * @return revisit10Count
	 */
	public Integer getRevisit10Count() {
		return revisit10Count;
	}
	/**
	 * @param revisit10Count 設定する revisit10Count
	 */
	public void setRevisit10Count(Integer revisit10Count) {
		this.revisit10Count = revisit10Count;
	}
	/**
	 * @return revisit10DispFlg
	 */
	public boolean isRevisit10DispFlg() {
		return revisit10DispFlg;
	}
	/**
	 * @param revisit10DispFlg 設定する revisit10DispFlg
	 */
	public void setRevisit10DispFlg(boolean revisit10DispFlg) {
		this.revisit10DispFlg = revisit10DispFlg;
	}
	/**
	 * @return revisit10Percent
	 */
	public BigDecimal getRevisit10Percent() {
		return revisit10Percent;
	}
	/**
	 * @param revisit10Percent 設定する revisit10Percent
	 */
	public void setRevisit10Percent(BigDecimal revisit10Percent) {
		this.revisit10Percent = revisit10Percent;
	}
	/**
	 * @return revisit11Count
	 */
	public Integer getRevisit11Count() {
		return revisit11Count;
	}
	/**
	 * @param revisit11Count 設定する revisit11Count
	 */
	public void setRevisit11Count(Integer revisit11Count) {
		this.revisit11Count = revisit11Count;
	}
	/**
	 * @return revisit11DispFlg
	 */
	public boolean isRevisit11DispFlg() {
		return revisit11DispFlg;
	}
	/**
	 * @param revisit11DispFlg 設定する revisit11DispFlg
	 */
	public void setRevisit11DispFlg(boolean revisit11DispFlg) {
		this.revisit11DispFlg = revisit11DispFlg;
	}
	/**
	 * @return revisit11Percent
	 */
	public BigDecimal getRevisit11Percent() {
		return revisit11Percent;
	}
	/**
	 * @param revisit11Percent 設定する revisit11Percent
	 */
	public void setRevisit11Percent(BigDecimal revisit11Percent) {
		this.revisit11Percent = revisit11Percent;
	}
	/**
	 * @return revisitTotalCount
	 */
	public Integer getRevisitTotalCount() {
		return revisitTotalCount;
	}
	/**
	 * @param revisitTotalCount 設定する revisitTotalCount
	 */
	public void setRevisitTotalCount(Integer revisitTotalCount) {
		this.revisitTotalCount = revisitTotalCount;
	}
	/**
	 * @return revisitTotalPercent
	 */
	public BigDecimal getRevisitTotalPercent() {
		return revisitTotalPercent;
	}
	/**
	 * @param revisitTotalPercent 設定する revisitTotalPercent
	 */
	public void setRevisitTotalPercent(BigDecimal revisitTotalPercent) {
		this.revisitTotalPercent = revisitTotalPercent;
	}
	
	/**
	 * @return revisit01PercentDisp
	 */
	public String getRevisit01PercentDisp() {
		if(this.revisit01Percent != null){
			//return GrStr.fractionSpace(this.revisit01Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit01Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit02PercentDisp
	 */
	public String getRevisit02PercentDisp() {
		if(this.revisit02Percent != null){
			//return GrStr.fractionSpace(this.revisit02Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit02Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit03PercentDisp
	 */
	public String getRevisit03PercentDisp() {
		if(this.revisit03Percent != null){
			//return GrStr.fractionSpace(this.revisit03Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit03Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit04PercentDisp
	 */
	public String getRevisit04PercentDisp() {
		if(this.revisit04Percent != null){
			//return GrStr.fractionSpace(this.revisit04Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit04Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit05PercentDisp
	 */
	public String getRevisit05PercentDisp() {
		if(this.revisit05Percent != null){
			//return GrStr.fractionSpace(this.revisit05Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit05Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit06PercentDisp
	 */
	public String getRevisit06PercentDisp() {
		if(this.revisit06Percent != null){
			//return GrStr.fractionSpace(this.revisit06Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit06Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit07PercentDisp
	 */
	public String getRevisit07PercentDisp() {
		if(this.revisit07Percent != null){
			//return GrStr.fractionSpace(this.revisit07Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit07Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit08PercentDisp
	 */
	public String getRevisit08PercentDisp() {
		if(this.revisit08Percent != null){
			//return GrStr.fractionSpace(this.revisit08Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit08Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit09PercentDisp
	 */
	public String getRevisit09PercentDisp() {
		if(this.revisit09Percent != null){
			//return GrStr.fractionSpace(this.revisit09Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit09Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit10PercentDisp
	 */
	public String getRevisit10PercentDisp() {
		if(this.revisit10Percent != null){
			//return GrStr.fractionSpace(this.revisit10Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit10Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisit11PercentDisp
	 */
	public String getRevisit11PercentDisp() {
		if(this.revisit11Percent != null){
			//return GrStr.fractionSpace(this.revisit11Percent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisit11Percent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return revisitTotalPercentDisp
	 */
	public String getRevisitTotalPercentDisp() {
		if(this.revisitTotalPercent != null){
			//return GrStr.fractionSpace(this.revisitTotalPercent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.revisitTotalPercent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	/**
	 * @return notRevisitPercentDisp
	 */
	public String getNotRevisitPercentDisp() {
		if(this.notRevisitPercent != null){
			//return GrStr.fractionSpace(this.notRevisitPercent.multiply(new BigDecimal(100)).floatValue(), 1, "&nbsp;", false) + "%";
			return GrStr.fractionSpace(String.valueOf(this.notRevisitPercent.multiply(new BigDecimal(100)).floatValue()), 1, "", false);
		}else{
			return null;
		}
	}
	
	/**
	 * @return firstVisitKbn
	 */
	public String getFirstVisitKbn() {
		return firstVisitKbn;
	}
	/**
	 * @param firstVisitKbn セットする firstVisitKbn
	 */
	public void setFirstVisitKbn(String firstVisitKbn) {
		this.firstVisitKbn = firstVisitKbn;
	}
	
	/**
	 * @return notRevisitKaiinNoItems
	 */
	public List<String> getNotRevisitKaiinNoItems() {
		List<String> notRevisitKaiinNoItems = Arrays.asList(this.notRevisitKaiinNo.replace("{", "").replace("}", "").split(","));
		if(notRevisitKaiinNoItems.get(0).equals(""))notRevisitKaiinNoItems = new ArrayList<String>();
		return notRevisitKaiinNoItems;
	}
	
}
