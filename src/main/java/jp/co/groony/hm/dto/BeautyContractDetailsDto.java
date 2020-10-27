/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * @author T.Ohuchi
 *
 */
@Bean(table="beauty_contract_details")
public class BeautyContractDetailsDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -3630116464291185931L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 店舗名
	 */
	private String ofName;


	/**
	 * 条項順序（追加）
	 *
	 */
	private Integer dispOrderForIns;

	/**
	 * 条項名（追加）
	 *
	 */
	private String detailsNameForIns;

	/**
	 * 条項出力区分 1:出力する/0:出力しない（追加）
	 */
	public String detailsDspKbnForIns;

	/**
	 * 条項出力有無 選択状態
	 */
	public boolean kobetuDetailsDspKbnForIns;


	// 一覧////////////////////////
	/**
	 * タイトル(大条項)コード
	 */
	private Integer titleCategoryCd;

	/**
	 * タイトル名称（大条項名称）
	 */
	private String titleCategoryName;

	/**
	 * 出力順
	 */
	private Integer titleDspOrder;

	/**
	 * 条項(小条項)コード
	 */
	private Integer detailsCategoryCd;

	/**
	 * 条項名称（小条項名称）
	 */
	private String detailsCategoryName;
	
	/**
	 * 条項項番
	 */
	private String detailsCategoryDspNo;
	

	/**
	 * 出力順
	 */
	private Integer detailsDspOrder;


	/**
	 * 条項出力区分 1:出力する/0:出力しない（一覧用）
	 */
	private String detailsDspKbn;

	/**
	 * 条項出力有無 選択状態
	 */
	private boolean detailsNameUseKbn;

	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp updDate;

	////////////////////////////////////////////////////  details_category_dsp_no
	// サムネイル画像

	/**
	 * カテゴリ１（追加）
	 */
	public String catalog1ForIns;



	/**
	 * カテゴリ１（一覧）
	 */
	public Integer catalog1;

	/**
	 * カテゴリ１　タイトル（一覧）
	 */
	public String catalog1Title;

	/**
	 * カテゴリ１　タイトルコード（一覧）
	 */
	public Integer catalog1TitleCd;

	/**
	 * カテゴリ２（一覧）
	 */
	public Integer catalog2;

	/**
	 * カテゴリ２　タイトル（一覧）
	 */
	public String catalog2Title;

	/**
	 * カテゴリ２　タイトルコード（一覧）
	 */
	public Integer catalog2TitleCd;

	/**
	 * カテゴリ３（一覧）
	 */
	public Integer catalog3;

	/**
	 * カテゴリ３　タイトル（一覧）
	 */
	public String catalog3Title;

	/**
	 * カテゴリ３　タイトルコード（一覧）
	 */
	public Integer catalog3TitleCd;

	/**
	 * カテゴリ４（一覧）
	 */
	public Integer catalog4;

	/**
	 * カテゴリ４　タイトル（一覧）
	 */
	public String catalog4Title;

	/**
	 * カテゴリ４　タイトルコード（一覧）
	 */
	public Integer catalog4TitleCd;


	///////////////////////////////////////////////////////////
	///////////////////////////////////////////////////////////
	///////////////////////////////////////////////////////////

	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	public String getOfName() {
		return ofName;
	}

	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	public Integer getDispOrderForIns() {
		return dispOrderForIns;
	}

	public void setDispOrderForIns(Integer dispOrderForIns) {
		this.dispOrderForIns = dispOrderForIns;
	}

	public String getDetailsNameForIns() {
		return detailsNameForIns;
	}

	public void setDetailsNameForIns(String detailsNameForIns) {
		this.detailsNameForIns = detailsNameForIns;
	}

	public Integer getTitleCategoryCd() {
		return titleCategoryCd;
	}

	public void setTitleCategoryCd(Integer titleCategoryCd) {
		this.titleCategoryCd = titleCategoryCd;
	}

	public String getTitleCategoryName() {
		return titleCategoryName;
	}

	public void setTitleCategoryName(String titleCategoryName) {
		this.titleCategoryName = titleCategoryName;
	}

	public Integer getTitleDspOrder() {
		return titleDspOrder;
	}

	public void setTitleDspOrder(Integer titleDspOrder) {
		this.titleDspOrder = titleDspOrder;
	}

	public Integer getDetailsCategoryCd() {
		return detailsCategoryCd;
	}

	public void setDetailsCategoryCd(Integer detailsCategoryCd) {
		this.detailsCategoryCd = detailsCategoryCd;
	}

	public String getDetailsCategoryName() {
		return detailsCategoryName;
	}

	public void setDetailsCategoryName(String detailsCategoryName) {
		this.detailsCategoryName = detailsCategoryName;
	}

	/**
	 * 条項項番を取得します。
	 * @return 条項項番
	 */
	public String getDetailsCategoryDspNo() {
	    return detailsCategoryDspNo;
	}

	/**
	 * 条項項番を設定します。
	 * @param detailsCategoryDspNo 条項項番
	 */
	public void setDetailsCategoryDspNo(String detailsCategoryDspNo) {
	    this.detailsCategoryDspNo = detailsCategoryDspNo;
	}

	public Integer getDetailsDspOrder() {
		return detailsDspOrder;
	}

	public void setDetailsDspOrder(Integer detailsDspOrder) {
		this.detailsDspOrder = detailsDspOrder;
	}

	public String getDetailsDspKbn() {
		return detailsDspKbn;
	}

	public void setDetailsDspKbn(String detailsDspKbn) {
		if(detailsDspKbn.equals("0")){
			this.detailsNameUseKbn = false;
		}else{
			this.detailsNameUseKbn = true;
		}
		this.detailsDspKbn = detailsDspKbn;
	}

	public boolean isDetailsNameUseKbn() {
		return detailsNameUseKbn;
	}

	public void setDetailsNameUseKbn(boolean detailsNameUseKbn) {
		this.detailsNameUseKbn = detailsNameUseKbn;
	}

	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * カテゴリ１（追加）を取得します。
	 * @return カテゴリ１（追加）
	 */
	public String getCatalog1ForIns() {
	    return catalog1ForIns;
	}

	/**
	 * カテゴリ１（追加）を設定します。
	 * @param catalog1ForIns カテゴリ１（追加）
	 */
	public void setCatalog1ForIns(String catalog1ForIns) {
	    this.catalog1ForIns = catalog1ForIns;
	}

	/**
	 * カテゴリ１（一覧）を取得します。
	 * @return カテゴリ１（一覧）
	 */
	public Integer getCatalog1() {
	    return catalog1;
	}

	/**
	 * カテゴリ１（一覧）を設定します。
	 * @param catalog1 カテゴリ１（一覧）
	 */
	public void setCatalog1(Integer catalog1) {
	    this.catalog1 = catalog1;
	}

	/**
	 * カテゴリ１　タイトル（一覧）を取得します。
	 * @return カテゴリ１　タイトル（一覧）
	 */
	public String getCatalog1Title() {
	    return catalog1Title;
	}

	/**
	 * カテゴリ１　タイトル（一覧）を設定します。
	 * @param catalog1Title カテゴリ１　タイトル（一覧）
	 */
	public void setCatalog1Title(String catalog1Title) {
	    this.catalog1Title = catalog1Title;
	}

	/**
	 * カテゴリ１　タイトルコード（一覧）を取得します。
	 * @return カテゴリ１　タイトルコード（一覧）
	 */
	public Integer getCatalog1TitleCd() {
	    return catalog1TitleCd;
	}

	/**
	 * カテゴリ１　タイトルコード（一覧）を設定します。
	 * @param catalog1TitleCd カテゴリ１　タイトルコード（一覧）
	 */
	public void setCatalog1TitleCd(Integer catalog1TitleCd) {
	    this.catalog1TitleCd = catalog1TitleCd;
	}

	/**
	 * カテゴリ２（一覧）を取得します。
	 * @return カテゴリ２（一覧）
	 */
	public Integer getCatalog2() {
	    return catalog2;
	}

	/**
	 * カテゴリ２（一覧）を設定します。
	 * @param catalog2 カテゴリ２（一覧）
	 */
	public void setCatalog2(Integer catalog2) {
	    this.catalog2 = catalog2;
	}

	/**
	 * カテゴリ２　タイトル（一覧）を取得します。
	 * @return カテゴリ２　タイトル（一覧）
	 */
	public String getCatalog2Title() {
	    return catalog2Title;
	}

	/**
	 * カテゴリ２　タイトル（一覧）を設定します。
	 * @param catalog2Title カテゴリ２　タイトル（一覧）
	 */
	public void setCatalog2Title(String catalog2Title) {
	    this.catalog2Title = catalog2Title;
	}

	/**
	 * カテゴリ２　タイトルコード（一覧）を取得します。
	 * @return カテゴリ２　タイトルコード（一覧）
	 */
	public Integer getCatalog2TitleCd() {
	    return catalog2TitleCd;
	}

	/**
	 * カテゴリ２　タイトルコード（一覧）を設定します。
	 * @param catalog2TitleCd カテゴリ２　タイトルコード（一覧）
	 */
	public void setCatalog2TitleCd(Integer catalog2TitleCd) {
	    this.catalog2TitleCd = catalog2TitleCd;
	}

	/**
	 * カテゴリ３（一覧）を取得します。
	 * @return カテゴリ３（一覧）
	 */
	public Integer getCatalog3() {
	    return catalog3;
	}

	/**
	 * カテゴリ３（一覧）を設定します。
	 * @param catalog3 カテゴリ３（一覧）
	 */
	public void setCatalog3(Integer catalog3) {
	    this.catalog3 = catalog3;
	}

	/**
	 * カテゴリ３　タイトル（一覧）を取得します。
	 * @return カテゴリ３　タイトル（一覧）
	 */
	public String getCatalog3Title() {
	    return catalog3Title;
	}

	/**
	 * カテゴリ３　タイトル（一覧）を設定します。
	 * @param catalog3Title カテゴリ３　タイトル（一覧）
	 */
	public void setCatalog3Title(String catalog3Title) {
	    this.catalog3Title = catalog3Title;
	}

	/**
	 * カテゴリ３　タイトルコード（一覧）を取得します。
	 * @return カテゴリ３　タイトルコード（一覧）
	 */
	public Integer getCatalog3TitleCd() {
	    return catalog3TitleCd;
	}

	/**
	 * カテゴリ３　タイトルコード（一覧）を設定します。
	 * @param catalog3TitleCd カテゴリ３　タイトルコード（一覧）
	 */
	public void setCatalog3TitleCd(Integer catalog3TitleCd) {
	    this.catalog3TitleCd = catalog3TitleCd;
	}

	/**
	 * カテゴリ４（一覧）を取得します。
	 * @return カテゴリ４（一覧）
	 */
	public Integer getCatalog4() {
	    return catalog4;
	}

	/**
	 * カテゴリ４（一覧）を設定します。
	 * @param catalog4 カテゴリ４（一覧）
	 */
	public void setCatalog4(Integer catalog4) {
	    this.catalog4 = catalog4;
	}

	/**
	 * カテゴリ４　タイトル（一覧）を取得します。
	 * @return カテゴリ４　タイトル（一覧）
	 */
	public String getCatalog4Title() {
	    return catalog4Title;
	}

	/**
	 * カテゴリ４　タイトル（一覧）を設定します。
	 * @param catalog4Title カテゴリ４　タイトル（一覧）
	 */
	public void setCatalog4Title(String catalog4Title) {
	    this.catalog4Title = catalog4Title;
	}

	/**
	 * カテゴリ４　タイトルコード（一覧）を取得します。
	 * @return カテゴリ４　タイトルコード（一覧）
	 */
	public Integer getCatalog4TitleCd() {
	    return catalog4TitleCd;
	}

	/**
	 * カテゴリ４　タイトルコード（一覧）を設定します。
	 * @param catalog4TitleCd カテゴリ４　タイトルコード（一覧）
	 */
	public void setCatalog4TitleCd(Integer catalog4TitleCd) {
	    this.catalog4TitleCd = catalog4TitleCd;
	}

}
