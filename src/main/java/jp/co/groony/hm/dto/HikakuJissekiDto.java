/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.util.GrStr;


/**
 * 比較表DTO
 * @author T.Ohuchi
 */
public class HikakuJissekiDto implements Serializable {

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
	 * 商品グループ売上リスト(可変表示用）
	 */
	private List<HikakuJissekiSubDto> srSalesTotalCntsItems;


	/**
	 * 一覧タイトル（可変）販売数
	 */
	private String thUriCnt;

	/**
	 * 一覧タイトル（可変）売上高合計
	 */
	private String thUriTotal;

	/**
	 * 店舗グループ番号
	 */
	private Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名（可変）
	 */
	private String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String thTenpoGroupKbn;

	/**
	 * 店舗グループ オフィス番号
	 */
	private Integer thOfficeCd;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 売上区分
	 */
	private String gdsSalesKbn;

	/**
	 * 消費税額
	 */
	private Integer consumptionTax;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 売上時税区分
	 */
	private String consumptionTaxKbn;

	/**
	 * 売上時商品消費税率
	 */
	private Integer consumptionTaxRate;


	/**
	 * @return srSalesTotalCntsItems
	 */
	public List<HikakuJissekiSubDto> getSrSalesTotalCntsItems() {
		return srSalesTotalCntsItems;
	}

	/**
	 * @param srSalesTotalCntsItems 設定する srSalesTotalCntsItems
	 */
	public void setSrSalesTotalCntsItems(List<HikakuJissekiSubDto> srSalesTotalCntsItems) {
		this.srSalesTotalCntsItems = srSalesTotalCntsItems;
	}


	/**
	 *  一覧タイトル（可変）販売数
	 * @return thUriCnt
	 */
	public String getThUriCnt() {
		return thUriCnt;
	}

	/**
	 * @param thUriCnt 設定する thUriCnt
	 */
	public void setThUriCnt(String thUriCnt) {
		this.thUriCnt = thUriCnt;
	}

	/**
	 *  一覧タイトル（可変）売上高合計
	 * @return thUriTotal
	 */
	public String getThUriTotal() {
		return thUriTotal;
	}

	/**
	 * @param thUriTotal 設定する thUriTotal
	 */
	public void setThUriTotal(String thUriTotal) {
		this.thUriTotal = thUriTotal;
	}


	/**
	 * @return thTenpoGroupNo
	 */
	public Integer getThTenpoGroupNo() {
		return thTenpoGroupNo;
	}

	/**
	 * @param thTenpoGroupNo セットする thTenpoGroupNo
	 */
	public void setThTenpoGroupNo(Integer thTenpoGroupNo) {
		this.thTenpoGroupNo = thTenpoGroupNo;
	}

	/**
	 * @return thTenpoGroupName
	 */
	public String getThTenpoGroupName() {
		return thTenpoGroupName;
	}

	/**
	 * @param thTenpoGroupName 設定する thTenpoGroupName
	 */
	public void setThTenpoGroupName(String thTenpoGroupName) {
		this.thTenpoGroupName = thTenpoGroupName;
	}

	/**
	 * @return thTenpoGroupKbn
	 */
	public String getThTenpoGroupKbn() {
		return thTenpoGroupKbn;
	}

	/**
	 * @param thTenpoGroupKbn 設定する thTenpoGroupKbn
	 */
	public void setThTenpoGroupKbn(String thTenpoGroupKbn) {
		this.thTenpoGroupKbn = thTenpoGroupKbn;
	}

	/**
	 * @return thOfficeCd
	 */
	public Integer getThOfficeCd() {
		return thOfficeCd;
	}

	/**
	 * @param thOfficeCd 設定する thOfficeCd
	 */
	public void setthOfficeCd(Integer thOfficeCd) {
		this.thOfficeCd = thOfficeCd;
	}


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

	public Integer getSalPercent2() {
		return salPercent2;
	}

	public void setSalPercent2(Integer salPercent2) {
		this.salPercent2 = salPercent2;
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

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * @return gdsSalesKbn
	 */
	public String getGdsSalesKbn() {
		return gdsSalesKbn;
	}

	/**
	 * @param gdsSalesKbn セットする gdsSalesKbn
	 */
	public void setGdsSalesKbn(String gdsSalesKbn) {
		this.gdsSalesKbn = gdsSalesKbn;
	}

	/**
	 * @return consumptionTax
	 */
	public Integer getConsumptionTax() {
		return consumptionTax;
	}

	/**
	 * @param consumptionTax セットする consumptionTax
	 */
	public void setConsumptionTax(Integer consumptionTax) {
		this.consumptionTax = consumptionTax;
	}
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * @return consumptionTaxRate
	 */
	public Integer getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate セットする consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Integer consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return consumptionTaxKbn
	 */
	public String getConsumptionTaxKbn() {
		return consumptionTaxKbn;
	}

	/**
	 * @param consumptionTaxKbn セットする consumptionTaxKbn
	 */
	public void setConsumptionTaxKbn(String consumptionTaxKbn) {
		this.consumptionTaxKbn = consumptionTaxKbn;
	}

}
