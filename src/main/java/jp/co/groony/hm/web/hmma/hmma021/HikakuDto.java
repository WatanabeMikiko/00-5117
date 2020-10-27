/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.util.GrStr;


/**
 * 比較表DTO
 * @author matuda
 */
public class HikakuDto implements Serializable {
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4065139569377898160L;

	/**
	 * 売上データの有り無し（リンク判断に使用）
	 * true:データ有り false:データ無し
	 */
	private boolean dataFlg;
	
	/**
	 * リスト区分コード（汎用マスターと商品コード共通）
	 */
	private String kbnCd;
	
	/**
	 * リスト区分名
	 */
	private String kbnName;
	
	/**
	 * リスト区分名（文字数カット）
	 */
	private String kbnCutNameDsp;
	
	/**
	 * 基準１列目（来店組数）
	 */
	private Long groupCount1;
	
	/**
	 * 基準１列目（来店人数）
	 */
	private Long headCount1;
	
	/**
	 * 基準１列目（販売数）
	 */
	private Long salCnt1;
	
	/**
	 * 基準１列目（売上合計）
	 */
	private Long salTotal1;
	
	/**
	 * 基準１列目（客単価）
	 */
	private BigDecimal salTotalPerHeadCnt1;
	
	/**
	 * 基準１列目（新規）
	 */
	private Long firstHeadCount1;

	/**
	 * 基準１列目（リピート）
	 */
	private Long repeaterHeadCount1;
	
	/**
	 * 基準１列目（指名数）
	 */
	private Long nominateCount1;
	
	/**
	 * ２列目（来店組数）
	 */
	private Long groupCount2;
	
	/**
	 * ２列目（来店人数）
	 */
	private Long headCount2;
	
	/**
	 * ２列目（販売数）
	 */
	private Long salCnt2;
	
	/**
	 * ２列目（売上合計）
	 */
	private Long salTotal2;
	
	/**
	 * ２列目（比較割合）
	 */
	private Integer salPercent2;
	
	/**
	 * 基準２列目（客単価）
	 */
	private BigDecimal salTotalPerHeadCnt2;
	
	/**
	 * ２列目（新規）
	 */
	private Long firstHeadCount2;

	/**
	 * ２列目（リピート）
	 */
	private Long repeaterHeadCount2;
	
	/**
	 * ２列目（指名数）
	 */
	private Long nominateCount2;
	
	/**
	 * ３列目（来店組数）
	 */
	private Long groupCount3;
	
	/**
	 * ３列目（来店人数）
	 */
	private Long headCount3;
	
	/**
	 * ３列目（販売数）
	 */
	private Long salCnt3;
	
	/**
	 * ３列目（売上合計）
	 */
	private Long salTotal3;
	
	/**
	 * ３列目（比較割合）
	 */
	private Integer salPercent3;
	
	/**
	 * 基準３列目（客単価）
	 */
	private BigDecimal salTotalPerHeadCnt3;
	
	/**
	 * ３列目（新規）
	 */
	private Long firstHeadCount3;

	/**
	 * ３列目（リピート）
	 */
	private Long repeaterHeadCount3;
	
	/**
	 * ３列目（指名数）
	 */
	private Long nominateCount3;
	
	/**
	 * ４列目（来店組数）
	 */
	private Long groupCount4;
	
	/**
	 * ４列目（来店人数）
	 */
	private Long headCount4;
	
	/**
	 * ４列目（販売数）
	 */
	private Long salCnt4;
	
	/**
	 * ４列目（売上合計）
	 */
	private Long salTotal4;
	
	/**
	 * ４列目（比較割合）
	 */
	private Integer salPercent4;
	
	/**
	 * 基準４列目（客単価）
	 */
	private BigDecimal salTotalPerHeadCnt4;
	
	/**
	 * ４列目（新規）
	 */
	private Long firstHeadCount4;

	/**
	 * ４列目（リピート）
	 */
	private Long repeaterHeadCount4;
	
	/**
	 * ４列目（指名数）
	 */
	private Long nominateCount4;
	
	/**
	 * ５列目（来店組数）
	 */
	private Long groupCount5;
	
	/**
	 * ５列目（来店人数）
	 */
	private Long headCount5;
	
	/**
	 * ５列目（販売数）
	 */
	private Long salCnt5;
	
	/**
	 * ５列目（売上合計）
	 */
	private Long salTotal5;
	
	/**
	 * ５列目（比較割合）
	 */
	private Integer salPercent5;

	/**
	 * 基準５列目（客単価）
	 */
	private BigDecimal salTotalPerHeadCnt5;

	/**
	 * ５列目（新規）
	 */
	private Long firstHeadCount5;

	/**
	 * ５列目（リピート）
	 */
	private Long repeaterHeadCount5;
	
	/**
	 * ５列目（指名数）
	 */
	private Long nominateCount5;
	
	
	public boolean isDataFlg() {
		return dataFlg;
	}

	public void setDataFlg(boolean dataFlg) {
		this.dataFlg = dataFlg;
	}

	public Long getHeadCount1() {
		return headCount1;
	}

	public void setHeadCount1(Long headCount1) {
		this.headCount1 = headCount1;
	}

	public Long getHeadCount2() {
		return headCount2;
	}

	public void setHeadCount2(Long headCount2) {
		this.headCount2 = headCount2;
	}

	public Long getHeadCount3() {
		return headCount3;
	}

	public void setHeadCount3(Long headCount3) {
		this.headCount3 = headCount3;
	}

	public Long getHeadCount4() {
		return headCount4;
	}

	public void setHeadCount4(Long headCount4) {
		this.headCount4 = headCount4;
	}

	public Long getHeadCount5() {
		return headCount5;
	}

	public void setHeadCount5(Long headCount5) {
		this.headCount5 = headCount5;
	}

	public String getKbnCd() {
		return kbnCd;
	}

	public void setKbnCd(String kbnCd) {
		this.kbnCd = kbnCd;
	}

	public String getKbnCutNameDsp() {
		return kbnCutNameDsp;
	}

	public void setKbnCutNameDsp(String kbnCutNameDsp) {
		this.kbnCutNameDsp = kbnCutNameDsp;
	}

	public String getKbnName() {
		return kbnName;
	}

	public void setKbnName(String kbnName) {
		this.kbnName = kbnName;
	}

	public Long getSalCnt1() {
		return salCnt1;
	}

	public void setSalCnt1(Long salCnt1) {
		this.salCnt1 = salCnt1;
	}

	public Long getSalCnt2() {
		return salCnt2;
	}

	public void setSalCnt2(Long salCnt2) {
		this.salCnt2 = salCnt2;
	}

	public Long getSalCnt3() {
		return salCnt3;
	}

	public void setSalCnt3(Long salCnt3) {
		this.salCnt3 = salCnt3;
	}

	public Long getSalCnt4() {
		return salCnt4;
	}

	public void setSalCnt4(Long salCnt4) {
		this.salCnt4 = salCnt4;
	}

	public Long getSalCnt5() {
		return salCnt5;
	}

	public void setSalCnt5(Long salCnt5) {
		this.salCnt5 = salCnt5;
	}

	public Integer getSalPercent2() {
		return salPercent2;
	}

	public void setSalPercent2(Integer salPercent2) {
		this.salPercent2 = salPercent2;
	}

	public Integer getSalPercent3() {
		return salPercent3;
	}

	public void setSalPercent3(Integer salPercent3) {
		this.salPercent3 = salPercent3;
	}

	public Integer getSalPercent4() {
		return salPercent4;
	}

	public void setSalPercent4(Integer salPercent4) {
		this.salPercent4 = salPercent4;
	}

	public Integer getSalPercent5() {
		return salPercent5;
	}

	public void setSalPercent5(Integer salPercent5) {
		this.salPercent5 = salPercent5;
	}

	public Long getSalTotal1() {
		return salTotal1;
	}

	public void setSalTotal1(Long salTotal1) {
		this.salTotal1 = salTotal1;
	}

	public Long getSalTotal2() {
		return salTotal2;
	}

	public void setSalTotal2(Long salTotal2) {
		this.salTotal2 = salTotal2;
	}

	public Long getSalTotal3() {
		return salTotal3;
	}

	public void setSalTotal3(Long salTotal3) {
		this.salTotal3 = salTotal3;
	}

	public Long getSalTotal4() {
		return salTotal4;
	}

	public void setSalTotal4(Long salTotal4) {
		this.salTotal4 = salTotal4;
	}

	public Long getSalTotal5() {
		return salTotal5;
	}

	public void setSalTotal5(Long salTotal5) {
		this.salTotal5 = salTotal5;
	}

	public Long getGroupCount1() {
		return groupCount1;
	}

	public void setGroupCount1(Long groupCount1) {
		this.groupCount1 = groupCount1;
	}

	public Long getGroupCount2() {
		return groupCount2;
	}

	public void setGroupCount2(Long groupCount2) {
		this.groupCount2 = groupCount2;
	}

	public Long getGroupCount3() {
		return groupCount3;
	}

	public void setGroupCount3(Long groupCount3) {
		this.groupCount3 = groupCount3;
	}

	public Long getGroupCount4() {
		return groupCount4;
	}

	public void setGroupCount4(Long groupCount4) {
		this.groupCount4 = groupCount4;
	}

	public Long getGroupCount5() {
		return groupCount5;
	}

	public void setGroupCount5(Long groupCount5) {
		this.groupCount5 = groupCount5;
	}

	/**
	 * @return salTotalPerHeadCnt1
	 */
	public BigDecimal getSalTotalPerHeadCnt1() {
		return salTotalPerHeadCnt1;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return salTotalPerHeadCnt1Disp
	 */
	public String getSalTotalPerHeadCnt1Disp(){
		if(this.salTotalPerHeadCnt1 != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt1.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @param salTotalPerHeadCnt1 セットする salTotalPerHeadCnt1
	 */
	public void setSalTotalPerHeadCnt1(BigDecimal salTotalPerHeadCnt1) {
		this.salTotalPerHeadCnt1 = salTotalPerHeadCnt1;
	}

	/**
	 * @return salTotalPerHeadCnt2
	 */
	public BigDecimal getSalTotalPerHeadCnt2() {
		return salTotalPerHeadCnt2;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return salTotalPerHeadCnt2Disp
	 */
	public String getSalTotalPerHeadCnt2Disp(){
		if(this.salTotalPerHeadCnt2 != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt2.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @param salTotalPerHeadCnt2 セットする salTotalPerHeadCnt2
	 */
	public void setSalTotalPerHeadCnt2(BigDecimal salTotalPerHeadCnt2) {
		this.salTotalPerHeadCnt2 = salTotalPerHeadCnt2;
	}

	/**
	 * @return salTotalPerHeadCnt3
	 */
	public BigDecimal getSalTotalPerHeadCnt3() {
		return salTotalPerHeadCnt3;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return salTota3PerHeadCnt3Disp
	 */
	public String getSalTotalPerHeadCnt3Disp(){
		if(this.salTotalPerHeadCnt3 != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt3.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @param salTotalPerHeadCnt3 セットする salTotalPerHeadCnt3
	 */
	public void setSalTotalPerHeadCnt3(BigDecimal salTotalPerHeadCnt3) {
		this.salTotalPerHeadCnt3 = salTotalPerHeadCnt3;
	}

	
	/**
	 * @return salTotalPerHeadCnt4
	 */
	public BigDecimal getSalTotalPerHeadCnt4() {
		return salTotalPerHeadCnt4;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return salTotalPerHeadCnt4Disp
	 */
	public String getSalTotalPerHeadCnt4Disp(){
		if(this.salTotalPerHeadCnt4 != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt4.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @param salTotalPerHeadCnt4 セットする salTotalPerHeadCnt4
	 */
	public void setSalTotalPerHeadCnt4(BigDecimal salTotalPerHeadCnt4) {
		this.salTotalPerHeadCnt4 = salTotalPerHeadCnt4;
	}

	/**
	 * @return salTotalPerHeadCnt5
	 */
	public BigDecimal getSalTotalPerHeadCnt5() {
		return salTotalPerHeadCnt5;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return salTotalPerHeadCnt5Disp
	 */
	public String getSalTotalPerHeadCnt5Disp(){
		if(this.salTotalPerHeadCnt5 != null){
			return GrStr.fractionSpace(this.salTotalPerHeadCnt5.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
	}

	/**
	 * @param salTotalPerHeadCnt5 セットする salTotalPerHeadCnt5
	 */
	public void setSalTotalPerHeadCnt5(BigDecimal salTotalPerHeadCnt5) {
		this.salTotalPerHeadCnt5 = salTotalPerHeadCnt5;
	}
	
	/**
	 * @return firstHeadCount1
	 */
	public Long getFirstHeadCount1() {
		return firstHeadCount1;
	}

	/**
	 * @param firstHeadCount1 セットする firstHeadCount1
	 */
	public void setFirstHeadCount1(Long firstHeadCount1) {
		this.firstHeadCount1 = firstHeadCount1;
	}

	/**
	 * @return repeaterHeadCount1
	 */
	public Long getRepeaterHeadCount1() {
		return repeaterHeadCount1;
	}

	/**
	 * @param repeaterHeadCount1 セットする repeaterHeadCount1
	 */
	public void setRepeaterHeadCount1(Long repeaterHeadCount1) {
		this.repeaterHeadCount1 = repeaterHeadCount1;
	}

	/**
	 * @return nominateCount1
	 */
	public Long getNominateCount1() {
		return nominateCount1;
	}

	/**
	 * @param nominateCount1 セットする nominateCount1
	 */
	public void setNominateCount1(Long nominateCount1) {
		this.nominateCount1 = nominateCount1;
	}

	/**
	 * @return firstHeadCount2
	 */
	public Long getFirstHeadCount2() {
		return firstHeadCount2;
	}

	/**
	 * @param firstHeadCount2 セットする firstHeadCount2
	 */
	public void setFirstHeadCount2(Long firstHeadCount2) {
		this.firstHeadCount2 = firstHeadCount2;
	}

	/**
	 * @return repeaterHeadCount2
	 */
	public Long getRepeaterHeadCount2() {
		return repeaterHeadCount2;
	}

	/**
	 * @param repeaterHeadCount2 セットする repeaterHeadCount2
	 */
	public void setRepeaterHeadCount2(Long repeaterHeadCount2) {
		this.repeaterHeadCount2 = repeaterHeadCount2;
	}

	/**
	 * @return nominateCount2
	 */
	public Long getNominateCount2() {
		return nominateCount2;
	}

	/**
	 * @param nominateCount2 セットする nominateCount2
	 */
	public void setNominateCount2(Long nominateCount2) {
		this.nominateCount2 = nominateCount2;
	}

	/**
	 * @return firstHeadCount3
	 */
	public Long getFirstHeadCount3() {
		return firstHeadCount3;
	}

	/**
	 * @param firstHeadCount3 セットする firstHeadCount3
	 */
	public void setFirstHeadCount3(Long firstHeadCount3) {
		this.firstHeadCount3 = firstHeadCount3;
	}

	/**
	 * @return repeaterHeadCount3
	 */
	public Long getRepeaterHeadCount3() {
		return repeaterHeadCount3;
	}

	/**
	 * @param repeaterHeadCount3 セットする repeaterHeadCount3
	 */
	public void setRepeaterHeadCount3(Long repeaterHeadCount3) {
		this.repeaterHeadCount3 = repeaterHeadCount3;
	}

	/**
	 * @return nominateCount3
	 */
	public Long getNominateCount3() {
		return nominateCount3;
	}

	/**
	 * @param nominateCount3 セットする nominateCount3
	 */
	public void setNominateCount3(Long nominateCount3) {
		this.nominateCount3 = nominateCount3;
	}

	/**
	 * @return firstHeadCount4
	 */
	public Long getFirstHeadCount4() {
		return firstHeadCount4;
	}

	/**
	 * @param firstHeadCount4 セットする firstHeadCount4
	 */
	public void setFirstHeadCount4(Long firstHeadCount4) {
		this.firstHeadCount4 = firstHeadCount4;
	}

	/**
	 * @return repeaterHeadCount4
	 */
	public Long getRepeaterHeadCount4() {
		return repeaterHeadCount4;
	}

	/**
	 * @param repeaterHeadCount4 セットする repeaterHeadCount4
	 */
	public void setRepeaterHeadCount4(Long repeaterHeadCount4) {
		this.repeaterHeadCount4 = repeaterHeadCount4;
	}

	/**
	 * @return nominateCount4
	 */
	public Long getNominateCount4() {
		return nominateCount4;
	}

	/**
	 * @param nominateCount4 セットする nominateCount4
	 */
	public void setNominateCount4(Long nominateCount4) {
		this.nominateCount4 = nominateCount4;
	}

	/**
	 * @return firstHeadCount5
	 */
	public Long getFirstHeadCount5() {
		return firstHeadCount5;
	}

	/**
	 * @param firstHeadCount5 セットする firstHeadCount5
	 */
	public void setFirstHeadCount5(Long firstHeadCount5) {
		this.firstHeadCount5 = firstHeadCount5;
	}

	/**
	 * @return repeaterHeadCount5
	 */
	public Long getRepeaterHeadCount5() {
		return repeaterHeadCount5;
	}

	/**
	 * @param repeaterHeadCount5 セットする repeaterHeadCount5
	 */
	public void setRepeaterHeadCount5(Long repeaterHeadCount5) {
		this.repeaterHeadCount5 = repeaterHeadCount5;
	}

	/**
	 * @return nominateCount5
	 */
	public Long getNominateCount5() {
		return nominateCount5;
	}

	/**
	 * @param nominateCount5 セットする nominateCount5
	 */
	public void setNominateCount5(Long nominateCount5) {
		this.nominateCount5 = nominateCount5;
	}

	private Long salCntDay1;
	private Long salTotalDay1;
	private Long salCntDay2;
	private Long salTotalDay2;
	private Long salCntDay3;
	private Long salTotalDay3;
	private Long salCntDay4;
	private Long salTotalDay4;
	private Long salCntDay5;
	private Long salTotalDay5;
	private Long salCntDay6;
	private Long salTotalDay6;
	private Long salCntDay7;
	private Long salTotalDay7;
	private Long salCntDay8;
	private Long salTotalDay8;
	private Long salCntDay9;
	private Long salTotalDay9;
	private Long salCntDay10;
	private Long salTotalDay10;
	private Long salCntDay11;
	private Long salTotalDay11;
	private Long salCntDay12;
	private Long salTotalDay12;
	private Long salCntDay13;
	private Long salTotalDay13;
	private Long salCntDay14;
	private Long salTotalDay14;
	private Long salCntDay15;
	private Long salTotalDay15;
	private Long salCntDay16;
	private Long salTotalDay16;
	private Long salCntDay17;
	private Long salTotalDay17;
	private Long salCntDay18;
	private Long salTotalDay18;
	private Long salCntDay19;
	private Long salTotalDay19;
	private Long salCntDay20;
	private Long salTotalDay20;
	private Long salCntDay21;
	private Long salTotalDay21;
	private Long salCntDay22;
	private Long salTotalDay22;
	private Long salCntDay23;
	private Long salTotalDay23;
	private Long salCntDay24;
	private Long salTotalDay24;
	private Long salCntDay25;
	private Long salTotalDay25;
	private Long salCntDay26;
	private Long salTotalDay26;
	private Long salCntDay27;
	private Long salTotalDay27;
	private Long salCntDay28;
	private Long salTotalDay28;
	private Long salCntDay29;
	private Long salTotalDay29;
	private Long salCntDay30;
	private Long salTotalDay30;
	private Long salCntDay31;
	private Long salTotalDay31;

	public Long getSalCntDay1() {
		return salCntDay1;
	}

	public void setSalCntDay1(Long salCntDay1) {
		this.salCntDay1 = salCntDay1;
	}

	public Long getSalTotalDay1() {
		return salTotalDay1;
	}

	public void setSalTotalDay1(Long salTotalDay1) {
		this.salTotalDay1 = salTotalDay1;
	}

	public Long getSalCntDay2() {
		return salCntDay2;
	}

	public void setSalCntDay2(Long salCntDay2) {
		this.salCntDay2 = salCntDay2;
	}

	public Long getSalTotalDay2() {
		return salTotalDay2;
	}

	public void setSalTotalDay2(Long salTotalDay2) {
		this.salTotalDay2 = salTotalDay2;
	}

	public Long getSalCntDay3() {
		return salCntDay3;
	}

	public void setSalCntDay3(Long salCntDay3) {
		this.salCntDay3 = salCntDay3;
	}

	public Long getSalTotalDay3() {
		return salTotalDay3;
	}

	public void setSalTotalDay3(Long salTotalDay3) {
		this.salTotalDay3 = salTotalDay3;
	}

	public Long getSalCntDay4() {
		return salCntDay4;
	}

	public void setSalCntDay4(Long salCntDay4) {
		this.salCntDay4 = salCntDay4;
	}

	public Long getSalTotalDay4() {
		return salTotalDay4;
	}

	public void setSalTotalDay4(Long salTotalDay4) {
		this.salTotalDay4 = salTotalDay4;
	}

	public Long getSalCntDay5() {
		return salCntDay5;
	}

	public void setSalCntDay5(Long salCntDay5) {
		this.salCntDay5 = salCntDay5;
	}

	public Long getSalTotalDay5() {
		return salTotalDay5;
	}

	public void setSalTotalDay5(Long salTotalDay5) {
		this.salTotalDay5 = salTotalDay5;
	}

	public Long getSalCntDay6() {
		return salCntDay6;
	}

	public void setSalCntDay6(Long salCntDay6) {
		this.salCntDay6 = salCntDay6;
	}

	public Long getSalTotalDay6() {
		return salTotalDay6;
	}

	public void setSalTotalDay6(Long salTotalDay6) {
		this.salTotalDay6 = salTotalDay6;
	}

	public Long getSalCntDay7() {
		return salCntDay7;
	}

	public void setSalCntDay7(Long salCntDay7) {
		this.salCntDay7 = salCntDay7;
	}

	public Long getSalTotalDay7() {
		return salTotalDay7;
	}

	public void setSalTotalDay7(Long salTotalDay7) {
		this.salTotalDay7 = salTotalDay7;
	}

	public Long getSalCntDay8() {
		return salCntDay8;
	}

	public void setSalCntDay8(Long salCntDay8) {
		this.salCntDay8 = salCntDay8;
	}

	public Long getSalTotalDay8() {
		return salTotalDay8;
	}

	public void setSalTotalDay8(Long salTotalDay8) {
		this.salTotalDay8 = salTotalDay8;
	}

	public Long getSalCntDay9() {
		return salCntDay9;
	}

	public void setSalCntDay9(Long salCntDay9) {
		this.salCntDay9 = salCntDay9;
	}

	public Long getSalTotalDay9() {
		return salTotalDay9;
	}

	public void setSalTotalDay9(Long salTotalDay9) {
		this.salTotalDay9 = salTotalDay9;
	}

	public Long getSalCntDay10() {
		return salCntDay10;
	}

	public void setSalCntDay10(Long salCntDay10) {
		this.salCntDay10 = salCntDay10;
	}

	public Long getSalTotalDay10() {
		return salTotalDay10;
	}

	public void setSalTotalDay10(Long salTotalDay10) {
		this.salTotalDay10 = salTotalDay10;
	}

	public Long getSalCntDay11() {
		return salCntDay11;
	}

	public void setSalCntDay11(Long salCntDay11) {
		this.salCntDay11 = salCntDay11;
	}

	public Long getSalTotalDay11() {
		return salTotalDay11;
	}

	public void setSalTotalDay11(Long salTotalDay11) {
		this.salTotalDay11 = salTotalDay11;
	}

	public Long getSalCntDay12() {
		return salCntDay12;
	}

	public void setSalCntDay12(Long salCntDay12) {
		this.salCntDay12 = salCntDay12;
	}

	public Long getSalTotalDay12() {
		return salTotalDay12;
	}

	public void setSalTotalDay12(Long salTotalDay12) {
		this.salTotalDay12 = salTotalDay12;
	}

	public Long getSalCntDay13() {
		return salCntDay13;
	}

	public void setSalCntDay13(Long salCntDay13) {
		this.salCntDay13 = salCntDay13;
	}

	public Long getSalTotalDay13() {
		return salTotalDay13;
	}

	public void setSalTotalDay13(Long salTotalDay13) {
		this.salTotalDay13 = salTotalDay13;
	}

	public Long getSalCntDay14() {
		return salCntDay14;
	}

	public void setSalCntDay14(Long salCntDay14) {
		this.salCntDay14 = salCntDay14;
	}

	public Long getSalTotalDay14() {
		return salTotalDay14;
	}

	public void setSalTotalDay14(Long salTotalDay14) {
		this.salTotalDay14 = salTotalDay14;
	}

	public Long getSalCntDay15() {
		return salCntDay15;
	}

	public void setSalCntDay15(Long salCntDay15) {
		this.salCntDay15 = salCntDay15;
	}

	public Long getSalTotalDay15() {
		return salTotalDay15;
	}

	public void setSalTotalDay15(Long salTotalDay15) {
		this.salTotalDay15 = salTotalDay15;
	}

	public Long getSalCntDay16() {
		return salCntDay16;
	}

	public void setSalCntDay16(Long salCntDay16) {
		this.salCntDay16 = salCntDay16;
	}

	public Long getSalTotalDay16() {
		return salTotalDay16;
	}

	public void setSalTotalDay16(Long salTotalDay16) {
		this.salTotalDay16 = salTotalDay16;
	}

	public Long getSalCntDay17() {
		return salCntDay17;
	}

	public void setSalCntDay17(Long salCntDay17) {
		this.salCntDay17 = salCntDay17;
	}

	public Long getSalTotalDay17() {
		return salTotalDay17;
	}

	public void setSalTotalDay17(Long salTotalDay17) {
		this.salTotalDay17 = salTotalDay17;
	}

	public Long getSalCntDay18() {
		return salCntDay18;
	}

	public void setSalCntDay18(Long salCntDay18) {
		this.salCntDay18 = salCntDay18;
	}

	public Long getSalTotalDay18() {
		return salTotalDay18;
	}

	public void setSalTotalDay18(Long salTotalDay18) {
		this.salTotalDay18 = salTotalDay18;
	}

	public Long getSalCntDay19() {
		return salCntDay19;
	}

	public void setSalCntDay19(Long salCntDay19) {
		this.salCntDay19 = salCntDay19;
	}

	public Long getSalTotalDay19() {
		return salTotalDay19;
	}

	public void setSalTotalDay19(Long salTotalDay19) {
		this.salTotalDay19 = salTotalDay19;
	}

	public Long getSalCntDay20() {
		return salCntDay20;
	}

	public void setSalCntDay20(Long salCntDay20) {
		this.salCntDay20 = salCntDay20;
	}

	public Long getSalTotalDay20() {
		return salTotalDay20;
	}

	public void setSalTotalDay20(Long salTotalDay20) {
		this.salTotalDay20 = salTotalDay20;
	}

	public Long getSalCntDay21() {
		return salCntDay21;
	}

	public void setSalCntDay21(Long salCntDay21) {
		this.salCntDay21 = salCntDay21;
	}

	public Long getSalTotalDay21() {
		return salTotalDay21;
	}

	public void setSalTotalDay21(Long salTotalDay21) {
		this.salTotalDay21 = salTotalDay21;
	}

	public Long getSalCntDay22() {
		return salCntDay22;
	}

	public void setSalCntDay22(Long salCntDay22) {
		this.salCntDay22 = salCntDay22;
	}

	public Long getSalTotalDay22() {
		return salTotalDay22;
	}

	public void setSalTotalDay22(Long salTotalDay22) {
		this.salTotalDay22 = salTotalDay22;
	}

	public Long getSalCntDay23() {
		return salCntDay23;
	}

	public void setSalCntDay23(Long salCntDay23) {
		this.salCntDay23 = salCntDay23;
	}

	public Long getSalTotalDay23() {
		return salTotalDay23;
	}

	public void setSalTotalDay23(Long salTotalDay23) {
		this.salTotalDay23 = salTotalDay23;
	}

	public Long getSalCntDay24() {
		return salCntDay24;
	}

	public void setSalCntDay24(Long salCntDay24) {
		this.salCntDay24 = salCntDay24;
	}

	public Long getSalTotalDay24() {
		return salTotalDay24;
	}

	public void setSalTotalDay24(Long salTotalDay24) {
		this.salTotalDay24 = salTotalDay24;
	}

	public Long getSalCntDay25() {
		return salCntDay25;
	}

	public void setSalCntDay25(Long salCntDay25) {
		this.salCntDay25 = salCntDay25;
	}

	public Long getSalTotalDay25() {
		return salTotalDay25;
	}

	public void setSalTotalDay25(Long salTotalDay25) {
		this.salTotalDay25 = salTotalDay25;
	}

	public Long getSalCntDay26() {
		return salCntDay26;
	}

	public void setSalCntDay26(Long salCntDay26) {
		this.salCntDay26 = salCntDay26;
	}

	public Long getSalTotalDay26() {
		return salTotalDay26;
	}

	public void setSalTotalDay26(Long salTotalDay26) {
		this.salTotalDay26 = salTotalDay26;
	}

	public Long getSalCntDay27() {
		return salCntDay27;
	}

	public void setSalCntDay27(Long salCntDay27) {
		this.salCntDay27 = salCntDay27;
	}

	public Long getSalTotalDay27() {
		return salTotalDay27;
	}

	public void setSalTotalDay27(Long salTotalDay27) {
		this.salTotalDay27 = salTotalDay27;
	}

	public Long getSalCntDay28() {
		return salCntDay28;
	}

	public void setSalCntDay28(Long salCntDay28) {
		this.salCntDay28 = salCntDay28;
	}

	public Long getSalTotalDay28() {
		return salTotalDay28;
	}

	public void setSalTotalDay28(Long salTotalDay28) {
		this.salTotalDay28 = salTotalDay28;
	}

	public Long getSalCntDay29() {
		return salCntDay29;
	}

	public void setSalCntDay29(Long salCntDay29) {
		this.salCntDay29 = salCntDay29;
	}

	public Long getSalTotalDay29() {
		return salTotalDay29;
	}

	public void setSalTotalDay29(Long salTotalDay29) {
		this.salTotalDay29 = salTotalDay29;
	}

	public Long getSalCntDay30() {
		return salCntDay30;
	}

	public void setSalCntDay30(Long salCntDay30) {
		this.salCntDay30 = salCntDay30;
	}

	public Long getSalTotalDay30() {
		return salTotalDay30;
	}

	public void setSalTotalDay30(Long salTotalDay30) {
		this.salTotalDay30 = salTotalDay30;
	}

	public Long getSalCntDay31() {
		return salCntDay31;
	}

	public void setSalCntDay31(Long salCntDay31) {
		this.salCntDay31 = salCntDay31;
	}

	public Long getSalTotalDay31() {
		return salTotalDay31;
	}

	public void setSalTotalDay31(Long salTotalDay31) {
		this.salTotalDay31 = salTotalDay31;
	}

	public class DayCntTotal {
		private String cnt;
		private String total;

		public String getCnt() {
			return cnt;
		}
		
		public void setCnt(String cnt) {
			this.cnt = cnt;
		}
		
		public String getTotal() {
			return total;
		}
		
		public void setTotal(String total) {
			this.total = total;
		}

		public DayCntTotal(String cnt, String total) {
			this.cnt = cnt;
			this.total = total;
		}
	}
	public List<DayCntTotal> getListFromDaysOfMonth() {
		List<DayCntTotal> result = new ArrayList<DayCntTotal>();
		result.add(new DayCntTotal(salCntDay1 == null? "":String.valueOf(salCntDay1), salTotalDay1 == null? "":String.valueOf(salTotalDay1)));
		result.add(new DayCntTotal(salCntDay2 == null? "":String.valueOf(salCntDay2), salTotalDay2 == null? "":String.valueOf(salTotalDay2)));
		result.add(new DayCntTotal(salCntDay3 == null? "":String.valueOf(salCntDay3), salTotalDay3 == null? "":String.valueOf(salTotalDay3)));
		result.add(new DayCntTotal(salCntDay4 == null? "":String.valueOf(salCntDay4), salTotalDay4 == null? "":String.valueOf(salTotalDay4)));
		result.add(new DayCntTotal(salCntDay5 == null? "":String.valueOf(salCntDay5), salTotalDay5 == null? "":String.valueOf(salTotalDay5)));
		result.add(new DayCntTotal(salCntDay6 == null? "":String.valueOf(salCntDay6), salTotalDay6 == null? "":String.valueOf(salTotalDay6)));
		result.add(new DayCntTotal(salCntDay7 == null? "":String.valueOf(salCntDay7), salTotalDay7 == null? "":String.valueOf(salTotalDay7)));
		result.add(new DayCntTotal(salCntDay8 == null? "":String.valueOf(salCntDay8), salTotalDay8 == null? "":String.valueOf(salTotalDay8)));
		result.add(new DayCntTotal(salCntDay9 == null? "":String.valueOf(salCntDay9), salTotalDay9 == null? "":String.valueOf(salTotalDay9)));
		result.add(new DayCntTotal(salCntDay10 == null? "":String.valueOf(salCntDay10), salTotalDay10 == null? "":String.valueOf(salTotalDay10)));
		result.add(new DayCntTotal(salCntDay11 == null? "":String.valueOf(salCntDay11), salTotalDay11 == null? "":String.valueOf(salTotalDay11)));
		result.add(new DayCntTotal(salCntDay12 == null? "":String.valueOf(salCntDay12), salTotalDay12 == null? "":String.valueOf(salTotalDay12)));
		result.add(new DayCntTotal(salCntDay13 == null? "":String.valueOf(salCntDay13), salTotalDay13 == null? "":String.valueOf(salTotalDay13)));
		result.add(new DayCntTotal(salCntDay14 == null? "":String.valueOf(salCntDay14), salTotalDay14 == null? "":String.valueOf(salTotalDay14)));
		result.add(new DayCntTotal(salCntDay15 == null? "":String.valueOf(salCntDay15), salTotalDay15 == null? "":String.valueOf(salTotalDay15)));
		result.add(new DayCntTotal(salCntDay16 == null? "":String.valueOf(salCntDay16), salTotalDay16 == null? "":String.valueOf(salTotalDay16)));
		result.add(new DayCntTotal(salCntDay17 == null? "":String.valueOf(salCntDay17), salTotalDay17 == null? "":String.valueOf(salTotalDay17)));
		result.add(new DayCntTotal(salCntDay18 == null? "":String.valueOf(salCntDay18), salTotalDay18 == null? "":String.valueOf(salTotalDay18)));
		result.add(new DayCntTotal(salCntDay19 == null? "":String.valueOf(salCntDay19), salTotalDay19 == null? "":String.valueOf(salTotalDay19)));
		result.add(new DayCntTotal(salCntDay20 == null? "":String.valueOf(salCntDay20), salTotalDay20 == null? "":String.valueOf(salTotalDay20)));
		result.add(new DayCntTotal(salCntDay21 == null? "":String.valueOf(salCntDay21), salTotalDay21 == null? "":String.valueOf(salTotalDay21)));
		result.add(new DayCntTotal(salCntDay22 == null? "":String.valueOf(salCntDay22), salTotalDay22 == null? "":String.valueOf(salTotalDay22)));
		result.add(new DayCntTotal(salCntDay23 == null? "":String.valueOf(salCntDay23), salTotalDay23 == null? "":String.valueOf(salTotalDay23)));
		result.add(new DayCntTotal(salCntDay24 == null? "":String.valueOf(salCntDay24), salTotalDay24 == null? "":String.valueOf(salTotalDay24)));
		result.add(new DayCntTotal(salCntDay25 == null? "":String.valueOf(salCntDay25), salTotalDay25 == null? "":String.valueOf(salTotalDay25)));
		result.add(new DayCntTotal(salCntDay26 == null? "":String.valueOf(salCntDay26), salTotalDay26 == null? "":String.valueOf(salTotalDay26)));
		result.add(new DayCntTotal(salCntDay27 == null? "":String.valueOf(salCntDay27), salTotalDay27 == null? "":String.valueOf(salTotalDay27)));
		result.add(new DayCntTotal(salCntDay28 == null? "":String.valueOf(salCntDay28), salTotalDay28 == null? "":String.valueOf(salTotalDay28)));
		result.add(new DayCntTotal(salCntDay29 == null? "":String.valueOf(salCntDay29), salTotalDay29 == null? "":String.valueOf(salTotalDay29)));
		result.add(new DayCntTotal(salCntDay30 == null? "":String.valueOf(salCntDay30), salTotalDay30 == null? "":String.valueOf(salTotalDay30)));
		result.add(new DayCntTotal(salCntDay31 == null? "":String.valueOf(salCntDay31), salTotalDay31 == null? "":String.valueOf(salTotalDay31)));
		
		return result;
	}
}
