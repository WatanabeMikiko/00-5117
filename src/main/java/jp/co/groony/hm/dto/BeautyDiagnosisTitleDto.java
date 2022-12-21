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
@Bean(table="beauty_diagnosis_title")
public class BeautyDiagnosisTitleDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7434418619797031388L;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	public String ofName;

	/**
	 * 項目表示区分 1:表示する/0:表示しない（追加）
	 */
	public String titleDspKbnForIns;

	/**
	 * 項目表示有無 選択状態
	 */
	public boolean kobetuTitleDspKbnForIns;

	/**
	 * タイトル利用区分 1:カタログで利用する/0:カタログで利用しない（追加）
	 */
	public String titleKbnForIns;



	// 一覧////////////////////////

	/**
	 * タイトル(大項目)コード（一覧用）
	 */
	private Integer titleCategoryCd;

	/**
	 * タイトル名称（大項目名称）（一覧用）
	 */
	private String titleCategoryName;

	/**
	 * 表示順（一覧用）
	 */
	private Integer titleDspOrder;

	/**
	 * 項目表示区分 1:表示する/0:表示しない（一覧用）
	 */
	public String titleDspKbn;

	/**
	 * 使用有無 選択状態
	 */
	public boolean dspUseKbn;

	/**
	 * カタログ使用区分 1:使用する/0:使用しない（一覧用）
	 */
	public String titleCatalogKbn;


	/**
	 * カタログ使用有無 選択状態
	 */
	public boolean catalogNameUseKbn;

	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	private String titleKbn;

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
	
	
	
	/**
	 * group choice cds
	 */
	public String choiceCds;
	
	/**
	 *  group choice texts
	 */
	public String choiceTexts;
	
	

	/**
	 * 会社コードを取得します。
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {
	    return companyCd;
	}
	/**
	 * 会社コードを設定します。
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
	    this.companyCd = companyCd;
	}
	/**
	 * 店舗コードを取得します。
	 * @return 店舗コード
	 */
	public Integer getOfficeCd() {
	    return officeCd;
	}
	/**
	 * 店舗コードを設定します。
	 * @param officeCd 店舗コード
	 */
	public void setOfficeCd(Integer officeCd) {
	    this.officeCd = officeCd;
	}
	/**
	 * 店舗名を取得します。
	 * @return 店舗名
	 */
	public String getOfName() {
	    return ofName;
	}
	/**
	 * 店舗名を設定します。
	 * @param ofName 店舗名
	 */
	public void setOfName(String ofName) {
	    this.ofName = ofName;
	}
	/**
	 * 項目表示区分 1:表示する/0:表示しない（追加）を取得します。
	 * @return 項目表示区分 1:表示する/0:表示しない（追加）
	 */
	public String getTitleDspKbnForIns() {
	    return titleDspKbnForIns;
	}
	/**
	 * 項目表示区分 1:表示する/0:表示しない（追加）を設定します。
	 * @param titleDspKbnForIns 項目表示区分 1:表示する/0:表示しない（追加）
	 */
	public void setTitleDspKbnForIns(String titleDspKbnForIns) {
	    this.titleDspKbnForIns = titleDspKbnForIns;
	}
	/**
	 * 項目表示有無 選択状態を取得します。
	 * @return 項目表示有無 選択状態
	 */
	public boolean isKobetuTitleDspKbnForIns() {
	    return kobetuTitleDspKbnForIns;
	}
	/**
	 * 項目表示有無 選択状態を設定します。
	 * @param kobetuTitleDspKbnForIns 項目表示有無 選択状態
	 */
	public void setKobetuTitleDspKbnForIns(boolean kobetuTitleDspKbnForIns) {
	    this.kobetuTitleDspKbnForIns = kobetuTitleDspKbnForIns;
	}
	/**
	 * タイトル(大項目)コード（一覧用）を取得します。
	 * @return タイトル(大項目)コード（一覧用）
	 */
	public Integer getTitleCategoryCd() {
	    return titleCategoryCd;
	}
	/**
	 * タイトル(大項目)コード（一覧用）を設定します。
	 * @param titleCategoryCd タイトル(大項目)コード（一覧用）
	 */
	public void setTitleCategoryCd(Integer titleCategoryCd) {
	    this.titleCategoryCd = titleCategoryCd;
	}
	/**
	 * タイトル名称（大項目名称）（一覧用）を取得します。
	 * @return タイトル名称（大項目名称）（一覧用）
	 */
	public String getTitleCategoryName() {
	    return titleCategoryName;
	}
	/**
	 * タイトル名称（大項目名称）（一覧用）を設定します。
	 * @param titleCategoryName タイトル名称（大項目名称）（一覧用）
	 */
	public void setTitleCategoryName(String titleCategoryName) {
	    this.titleCategoryName = titleCategoryName;
	}
	/**
	 * 表示順（一覧用）を取得します。
	 * @return 表示順（一覧用）
	 */
	public Integer getTitleDspOrder() {
	    return titleDspOrder;
	}
	/**
	 * 表示順（一覧用）を設定します。
	 * @param titleDspOrder 表示順（一覧用）
	 */
	public void setTitleDspOrder(Integer titleDspOrder) {
	    this.titleDspOrder = titleDspOrder;
	}
	/**
	 * 項目表示区分 1:表示する/0:表示しない（一覧用）を設定します。
	 * @param titleDspKbn 項目表示区分 1:表示する/0:表示しない（一覧用）
	 */
	public void setTitleDspKbn(String titleDspKbn) {
		if(titleDspKbn.equals("0")){
			this.dspUseKbn = false;
		}else{
			this.dspUseKbn = true;
		}
	    this.titleDspKbn = titleDspKbn;
	}

	/**
	 * タイトル使用区分 1:使用する/0:使用しない（一覧用）を設定します。
	 * @param titleCatalogKbn タイトル表示区分 1:使用する/0:使用しない（一覧用）
	 */
	public void setDspKbn(String dspKbn) {
		if(dspKbn.equals("0")){
			this.dspUseKbn = false;
		}else{
			this.dspUseKbn = true;
		}
	    this.titleDspKbn = dspKbn;
	}
	/**
	 * タイトル使用有無 選択状態を取得します。
	 * @return 使用有無 選択状態
	 */
	public boolean isDspUseKbn() {
	    return dspUseKbn;
	}
	/**
	 * タイトル使用有無 選択状態を設定します。
	 * @param catalogNameUseKbn 使用有無 選択状態
	 */
	public void setDspUseKbn(boolean dspUseKbn) {
	    this.dspUseKbn = dspUseKbn;
	}


	/**
	 * カタログ使用区分 1:使用する/0:使用しない（一覧用）を設定します。
	 * @param titleCatalogKbn カタログ表示区分 1:使用する/0:使用しない（一覧用）
	 */
	public void setTitleCatalogKbn(String titleCatalogKbn) {
		if(titleCatalogKbn.equals("0")){
			this.catalogNameUseKbn = false;
		}else{
			this.catalogNameUseKbn = true;
		}
	    this.titleCatalogKbn = titleCatalogKbn;
	}
	/**
	 * カタログ使用有無 選択状態を取得します。
	 * @return 使用有無 選択状態
	 */
	public boolean isCatalogNameUseKbn() {
	    return catalogNameUseKbn;
	}
	/**
	 * カタログ使用有無 選択状態を設定します。
	 * @param catalogNameUseKbn 使用有無 選択状態
	 */
	public void setCatalogNameUseKbn(boolean catalogNameUseKbn) {
	    this.catalogNameUseKbn = catalogNameUseKbn;
	}

	/**
	 * 登録ユーザを取得します。
	 * @return 登録ユーザ
	 */
	public String getRegUser() {
	    return regUser;
	}
	/**
	 * 登録ユーザを設定します。
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
	    this.regUser = regUser;
	}
	/**
	 * 登録日付を取得します。
	 * @return 登録日付
	 */
	public Timestamp getRegDate() {
	    return regDate;
	}
	/**
	 * 登録日付を設定します。
	 * @param regDate 登録日付
	 */
	public void setRegDate(Timestamp regDate) {
	    this.regDate = regDate;
	}
	/**
	 * 更新ユーザを取得します。
	 * @return 更新ユーザ
	 */
	public String getUpdUser() {
	    return updUser;
	}
	/**
	 * 更新ユーザを設定します。
	 * @param updUser 更新ユーザ
	 */
	public void setUpdUser(String updUser) {
	    this.updUser = updUser;
	}
	/**
	 * 更新日付を取得します。
	 * @return 更新日付
	 */
	public Timestamp getUpdDate() {
	    return updDate;
	}
	/**
	 * 更新日付を設定します。
	 * @param updDate 更新日付
	 */
	public void setUpdDate(Timestamp updDate) {
	    this.updDate = updDate;
	}

	/**
	 * @return titleKbn
	 */
	public String getTitleKbn() {
		return titleKbn;
	}
	/**
	 * @param titleKbn セットする titleKbn
	 */
	public void setTitleKbn(String titleKbn) {
		this.titleKbn = titleKbn;
	}

	
	
	//for interview answer sheet 
	/**
	 * @return group choice cds
	 */
	public String getChoiceCds() {
		return choiceCds;
	}

	/**
	 * @param group choice cds
	 */
	public void setChoiceCds(String choiceCds) {
		this.choiceCds = choiceCds;
	}
	
	/**
	 * @return group choice texts
	 */
	public String getChoiceTexts() {
		return choiceTexts;
	}

	/**
	 * @param group choice texts
	 */
	public void setChoiceTexts(String choiceTexts) {
		this.choiceTexts = choiceTexts;
	}
	//for interview answer sheet 
	
	
	
	
}
