/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn005;



import jp.co.groony.hm.logic.GyousyaLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [業者機能]
 * @author matuda
 *
 */
public abstract class Hmmn005Page extends HmmnPage{
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_005 ="pageNum00500,sortType00500,pageLimit00500,searchType,gySyaMeiCond,gyAddCdCond,gyGyousyuCdCond,kashiraMoji,kihonSerchName";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 存在チェック用の名前（ajaxパラメータ）
	 */
	@PageScope
	public String chkGySyaMei;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 顧客(システム利用者)一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00500;
	/**
	 * 顧客(システム利用者)一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00500;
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
	public String pageLimit00500;
//↓↓↓↓↓↓↓↓検索項目↓↓↓↓↓↓↓↓↓
	/**
	 * 検索条件項目（検索社名）
	 */
	@SubapplicationScope
	public String gySyaMeiCond;
	/**
	 * 検索条件項目（都道府県コード）
	 */
	@SubapplicationScope
	public String gyAddCdCond;
	/**
	 * 検索条件項目（業種）
	 */
	@SubapplicationScope
	public String gyGyousyuCdCond;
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
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * アプリケーション購入会社共通ロジック
	 */
	public transient GyousyaLogic gyousyaLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 業者名存在チェック
	 * @return 
	 * 		true  : 同一の名前あり
	 * 		false : 同一の名前なし
	 */
	public boolean ajaxChkGySyaMei(){
		
		if(null == this.chkGySyaMei) throw new SRuntimeException("Eapp0005");
		
		//存在チェック
		boolean ret = this.gyousyaLogic.chkGyName(this.chkGySyaMei);
		return ret;
	}
	

	
	
}
