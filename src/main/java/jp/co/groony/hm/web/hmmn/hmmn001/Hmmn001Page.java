/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;



import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [顧客(システム利用者)一覧機能]
 * @author matuda
 *
 */
public abstract class Hmmn001Page extends HmmnPage{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 存在チェック用の名前（ajaxパラメータ）
	 */
	@PageScope
	public String chkCoSyaMei;
	/**
	 * 存在チェック用ユーザーＩＤ（ajaxパラメータ）
	 */
	@PageScope
	public String chkHaUserId;
	/**
	 * 存在チェック用ログインＵＲＬ取得（ajaxパラメータ）
	 */
	@PageScope
	public String chkCoLoginUrl;
	
	/**
	 * 通知メール送信先アドレス 1
	 */
	@SubapplicationScope
	public String keiyakuAnnounceMailTo1;
	/**
	 * 通知メール送信先アドレス 2
	 */
	@SubapplicationScope
	public String keiyakuAnnounceMailTo2;
	/**
	 * 通知メール送信先アドレス 3
	 */
	@SubapplicationScope
	public String keiyakuAnnounceMailTo3;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 顧客(システム利用者)一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00100;
	/**
	 * 顧客(システム利用者)一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00100;
	/**
	 * 検索タイプ(ソート)
	 */
	@SubapplicationScope
	public int searchType;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00100;
//↓↓↓↓↓↓↓↓検索項目↓↓↓↓↓↓↓↓↓
	/**
	 * 検索条件項目（検索社名）
	 */
	@SubapplicationScope
	public String coSyaMeiCond;
	/**
	 * 検索条件項目（契約済み会社）
	 */
	@SubapplicationScope
	public boolean keiyakuCompany;
	/**
	 * 検索条件項目（試用期間会社）
	 */
	@SubapplicationScope
	public boolean trialCompany;
	/**
	 * 検索条件項目（解約済み会社）
	 */
	@SubapplicationScope
	public boolean kaiyakuCompany;
	/**
	 * 検索条件項目（Groony社内利用会社）
	 */
	@SubapplicationScope
	public boolean groonyCompany;
	/**
	 * 検索条件項目（デモ利用会社）
	 */
	@SubapplicationScope
	public boolean demoCompany;
	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String coAddCdCond;
	/**
	 * 検索条件項目（業種コード）
	 */
	@SubapplicationScope
	public String coGyousyuCdCond;
	/**
	 * 検索条件項目（担当営業コード）
	 */
	@SubapplicationScope
	public String coTaEigyouCdCond;
	/**
	 * 検索条件項目（頭文字）
	 */
	@SubapplicationScope
	public String kashiraMoji;
	/**
	 * 基本検索項目
	 */
	@SubapplicationScope
	public String kihonSerchName;
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_001 = "pageNum00100,sortType00100,pageLimit00100,searchType,coSyaMeiCond,keiyakuCompany,trialCompany,kaiyakuCompany,groonyCompany,coAddCdCond,coGyousyuCdCond,coTaEigyouCdCond,kashiraMoji,kihonSerchName";
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * アプリケーション購入会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 社名存在チェック
	 * @return 
	 * 		true  : 同一の名前あり
	 * 		false : 同一の名前なし
	 */
	public boolean ajaxChkCoSyaMei(){
		
		if(null == this.chkCoSyaMei) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.companyLogic.chkTaName(this.chkCoSyaMei);
		return ret;
	}
	
	/**
	 * ユーザーＩＤ存在チェック
	 * @return 
	 * 		true  : 同会社内に同一のユーザーＩＤあり
	 * 		false : 同会社内に同一のユーザーＩＤなし
	 */
	public boolean ajaxChkHaUserId(){
		
		if(null == this.chkHaUserId) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.companyLogic.chkHaUserId(this.tantouEigyouDto.getCompanyCd(), this.chkHaUserId);
		return ret;
	}
	
	/**
	 * ログインＵＲＬ存在チェック
	 * @return 
	 * 		true  : 同一のＵＲＬあり
	 * 		false : 同一のＵＲＬなし
	 */
	public boolean ajaxChkCoLoginUrl(){
		
		if(null == this.chkCoLoginUrl) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.companyLogic.chkCoLoginUrl(this.chkCoLoginUrl);
		return ret;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 新規契約時送信メール編集画面遷移
	 * @return
	 */
	public Class doFinishHmma00111() {

		return Hmmn00111Page.class;
	}
	
	/**
	 * 新規契約時送信メール編集画面遷移
	 * @return
	 */
	public Class doFinishHmma00113() {

		return Hmmn00113Page.class;
	}
	
	/**
	 * 新規契約時送信メール編集画面遷移
	 * @return
	 */
	public Class doFinishHmma00115() {

		return Hmmn00115Page.class;
	}
	
	/**
	 *Groony担当者への通知メール編集画面遷移
	 * @return
	 */
	public Class doFinishHmma00117() {

		return Hmmn00117Page.class;
	}
}
