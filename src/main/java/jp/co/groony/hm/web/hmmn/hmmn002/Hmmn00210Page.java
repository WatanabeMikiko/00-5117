/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * 利用会社参照画面
 * @author ootsubo
 *
 */
public class Hmmn00210Page {

/*----------------------------------------------*/
/* 呼出元画面入力項目							*/
/*----------------------------------------------*/	
	/**
	 * 入力担当者
	 */
	@SubapplicationScope
	public String coTaEigyouCd;
	
	/**
	 * アプリ選択フラグ
	 */
	@SubapplicationScope
	public boolean selected;
	
	/**
	 * 契約日
	 */
	@SubapplicationScope
	public Timestamp khKeiyakuDate;
	
	/**
	 * 利用開始日
	 */
	@SubapplicationScope
	public Timestamp khRiyouDate;
	
	/**
	 * 支払日
	 */
	@SubapplicationScope
	public Timestamp khShihaDate;
	
	/**
	 * 支払形態
	 */
	@SubapplicationScope
	public String khShiharaiKbn;
	
	/**
	 * 請求書の宛名
	 */
	@SubapplicationScope
	public String khSeikyuMei;
	
	/**
	 * 請求先住所
	 */
	@SubapplicationScope
	public String khSeikyuAddress;
	
	/**
	 * 日割金額
	 */
	@SubapplicationScope
	public Integer khHiwariKin;
	
	/**
	 * 合計金額
	 */
	@SubapplicationScope
	public Integer khGoukeiKin;

	/**
	 * 備考
	 */
	@SubapplicationScope
	public String khBikou;
	
	/**
	 * 利用会社参照フラグ
	 */
	@SubapplicationScope
	public boolean backFlg;
	
	/**
	 * 検索タイプ
	 */
	@SubapplicationScope
	public int searchType;
	
/*----------------------------------------------*/
/* 検索画面入力項目								*/
/*----------------------------------------------*/	
	/**
	 * 検索条件項目（状態）
	 */
	@SubapplicationScope
	public String coSyaMeiCond;

	/**
	 * 検索条件項目（契約済み店舗）
	 */
	@SubapplicationScope
	public boolean keiyakuCompany;

	/**
	 * 検索条件項目（試用期間店舗）
	 */
	@SubapplicationScope
	public boolean trialCompany;

	/**
	 * 検索条件項目（解約済み店舗）
	 */
	@SubapplicationScope
	public boolean kaiyakuCompany;

	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String coAddCdCond;

	/**
	 * 検索条件項目（都道府県リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> coAddCdCondItems;

	/**
	 * 検索条件項目（業種）
	 */
	@SubapplicationScope
	public String coGyousyuCdCond;

	/**
	 * 検索条件項目（担当営業コード）
	 */
	@SubapplicationScope
	public String coTaEigyouCdCond;
	
	/**
	 * 遷移先ページ
	 */
	@SubapplicationScope
	public Class nextPageClass;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		// 検索タイプ初期化
		this.searchType = 0;
		
		this.clearSearchCond();
		
		return null;
	}
	
	/**
	 * 検索条件初期化処理
	 *
	 */
	private void clearSearchCond() {
		
		this.coSyaMeiCond = null;
		this.keiyakuCompany = false;
		this.trialCompany = false;
		this.kaiyakuCompany = false;
		this.coAddCdCond = null;
		this.coGyousyuCdCond = null;
		this.coTaEigyouCdCond = null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		return null;
	}
	
	/**
	 * 決定ボタン処理
	 */
	public Class doDecide() {

		this.backFlg = true;
		
		return this.nextPageClass;
	}
	
}
