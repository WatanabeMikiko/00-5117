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
@Bean(table="beauty_contract_title")
public class BeautyContractTitleDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6080419092810016634L;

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
	 * タイトル出力区分 1:出力する/0:出力しない（追加）
	 */
	public String titleDspKbnForIns;

	/**
	 * タイトル出力有無 選択状態
	 */
	public boolean kobetuTitleDspKbnForIns;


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
	 * 出力順（一覧用）
	 */
	private Integer titleDspOrder;

	/**
	 * タイトル出力区分 1:出力する/0:出力しない（一覧用）
	 */
	public String titleDspKbn;

	/**
	 * タイトル使用有無 選択状態
	 */
	public boolean dspUseKbn;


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
	 * タイトル出力区分 1:出力する/0:出力しない（追加）を取得します。
	 * @return タイトル出力区分 1:出力する/0:出力しない（追加）
	 */
	public String getTitleDspKbnForIns() {
	    return titleDspKbnForIns;
	}
	/**
	 * タイトル出力区分 1:出力する/0:出力しない（追加）を設定します。
	 * @param titleDspKbnForIns タイトル出力区分 1:出力する/0:出力しない（追加）
	 */
	public void setTitleDspKbnForIns(String titleDspKbnForIns) {
	    this.titleDspKbnForIns = titleDspKbnForIns;
	}
	/**
	 * タイトル出力有無 選択状態を取得します。
	 * @return タイトル出力有無 選択状態
	 */
	public boolean isKobetuTitleDspKbnForIns() {
	    return kobetuTitleDspKbnForIns;
	}
	/**
	 * タイトル出力有無 選択状態を設定します。
	 * @param kobetuTitleDspKbnForIns タイトル出力有無 選択状態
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
	 * タイトル出力順（一覧用）を取得します。
	 * @return タイトル出力順（一覧用）
	 */
	public Integer getTitleDspOrder() {
	    return titleDspOrder;
	}
	/**
	 *タイトル 出力順（一覧用）を設定します。
	 * @param titleDspOrder タイトル出力順（一覧用）
	 */
	public void setTitleDspOrder(Integer titleDspOrder) {
	    this.titleDspOrder = titleDspOrder;
	}
	/**
	 * タイトル項目出力区分 1:出力する/0:出力しない（一覧用）を設定します。
	 * @param titleDspKbn タイトル項目出力区分 1:出力する/0:出力しない（一覧用）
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
	 * @param titleCatalogKbn タイトル出力区分 1:使用する/0:使用しない（一覧用）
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

}
