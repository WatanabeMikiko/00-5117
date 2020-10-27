/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.EnqSimpleTotalDto;

/**
 * アンケート設問TBL 
 * メンバに集計で使用するアンケート基本設問の有無を持つ
 * 
 * @author ikemoto
 *
 */
public class EnqQuestionTotalDto extends EnqQuestionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -571697805952130279L;

	/**
	 * 基本設問フラグ（年齢）
	 */
	private boolean enqQageFlg;

	/**
	 * 基本設問フラグ（性別）
	 */
	private boolean enqQsexFlg;

	/**
	 * 基本設問フラグ（職業）
	 */
	private boolean enqQjobFlg;

	/**
	 * 基本設問フラグ（都道府県コード）
	 */
	private boolean enqQaddFlg;

	/**
	 * 基本設問フラグ（年収）
	 */
	private boolean enqQincomeFlg;

	/**
	 * 基本設問フラグ（家族構成）
	 */
	private boolean enqQfamilyFlg;

	/**
	 * 選択
	 */
	private boolean checkFlg;

	/**
	 * グラフ画像のパス
	 */
	private String enqChartImg;

	/**
	 * ツールチップマップタグ
	 */
	private String enqChartMap;

	/**
	 * ツールチップマップ名
	 */
	private String enqChartName;
	
	/**
	 * 単純集計データ
	 */
	public List<EnqSimpleTotalDto> enqSimpleTotalItems;

	/**
	 * 回答件数
	 */
	private BigDecimal answerCnt;
	
	
	/**
	 * @return enqChartImg
	 */
	public String getEnqChartImg() {
		return enqChartImg;
	}

	/**
	 * @param enqChartImg 設定する enqChartImg
	 */
	public void setEnqChartImg(String enqChartImg) {
		this.enqChartImg = enqChartImg;
	}

	/**
	 * @return enqChartMap
	 */
	public String getEnqChartMap() {
		return enqChartMap;
	}

	/**
	 * @param enqChartMap 設定する enqChartMap
	 */
	public void setEnqChartMap(String enqChartMap) {
		this.enqChartMap = enqChartMap;
	}

	/**
	 * @return enqChartName
	 */
	public String getEnqChartName() {
		return enqChartName;
	}

	/**
	 * @param enqChartName 設定する enqChartName
	 */
	public void setEnqChartName(String enqChartName) {
		this.enqChartName = enqChartName;
	}

	/**
	 * @return enqQaddFlg
	 */
	public boolean isEnqQaddFlg() {
		return enqQaddFlg;
	}

	/**
	 * @param enqQaddFlg 設定する enqQaddFlg
	 */
	public void setEnqQaddFlg(boolean enqQaddFlg) {
		this.enqQaddFlg = enqQaddFlg;
	}

	/**
	 * @return enqQageFlg
	 */
	public boolean isEnqQageFlg() {
		return enqQageFlg;
	}

	/**
	 * @param enqQageFlg 設定する enqQageFlg
	 */
	public void setEnqQageFlg(boolean enqQageFlg) {
		this.enqQageFlg = enqQageFlg;
	}

	/**
	 * @return enqQfamilyFlg
	 */
	public boolean isEnqQfamilyFlg() {
		return enqQfamilyFlg;
	}

	/**
	 * @param enqQfamilyFlg 設定する enqQfamilyFlg
	 */
	public void setEnqQfamilyFlg(boolean enqQfamilyFlg) {
		this.enqQfamilyFlg = enqQfamilyFlg;
	}

	/**
	 * @return enqQincomeFlg
	 */
	public boolean isEnqQincomeFlg() {
		return enqQincomeFlg;
	}

	/**
	 * @param enqQincomeFlg 設定する enqQincomeFlg
	 */
	public void setEnqQincomeFlg(boolean enqQincomeFlg) {
		this.enqQincomeFlg = enqQincomeFlg;
	}

	/**
	 * @return enqQjobFlg
	 */
	public boolean isEnqQjobFlg() {
		return enqQjobFlg;
	}

	/**
	 * @param enqQjobFlg 設定する enqQjobFlg
	 */
	public void setEnqQjobFlg(boolean enqQjobFlg) {
		this.enqQjobFlg = enqQjobFlg;
	}

	/**
	 * @return enqQsexFlg
	 */
	public boolean isEnqQsexFlg() {
		return enqQsexFlg;
	}

	/**
	 * @param enqQsexFlg 設定する enqQsexFlg
	 */
	public void setEnqQsexFlg(boolean enqQsexFlg) {
		this.enqQsexFlg = enqQsexFlg;
	}

	/**
	 * @return checkFlg
	 */
	public boolean isCheckFlg() {
		return checkFlg;
	}

	/**
	 * @param checkFlg 設定する checkFlg
	 */
	public void setCheckFlg(boolean checkFlg) {
		this.checkFlg = checkFlg;
	}

	/**
	 * @return enqSimpleTotalItems
	 */
	public List<EnqSimpleTotalDto> getEnqSimpleTotalItems() {
		return enqSimpleTotalItems;
	}

	/**
	 * @param enqSimpleTotalItems 設定する enqSimpleTotalItems
	 */
	public void setEnqSimpleTotalItems(List<EnqSimpleTotalDto> enqSimpleTotalItems) {
		this.enqSimpleTotalItems = enqSimpleTotalItems;
	}

	/**
	 * @return answerCnt
	 */
	public BigDecimal getAnswerCnt() {
		return answerCnt;
	}

	/**
	 * @param answerCnt 設定する answerCnt
	 */
	public void setAnswerCnt(BigDecimal answerCnt) {
		this.answerCnt = answerCnt;
	}


}
