/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn002;



import jp.co.groony.hm.logic.HmServiceCategoryLogic;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ページクラスの機能階層スーパークラス
 * [契約作業進捗]
 * @author ootsubo
 *
 */
public abstract class Hmmn002Page extends HmmnPage{
	
	/**
	 * 詳細画面に表示する文言　[グループ企業登録 有無]
	 */
	public static final String GROUP_ARI = "有り";
	/**
	 * 詳細画面に表示する文言　[グループ企業登録 有無]
	 */
	public static final String GROUP_NASI = "無し";
	/**
	 * 詳細画面に表示する文言　[ジョイントメールアプリ人数]
	 */
	public static final String APP_ACCUNT_DISP_WORD = "人まで";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 契約作業進捗のページ番号
	 */
	@SubapplicationScope
	public int pageNum00201;
	/**
	 * 契約作業進捗の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00201;
	/**
	 * 契約作業進捗のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00201;
	/**
	 * 利用会社参照画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00211;
	/**
	 * 利用会社参照画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00211;
	
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/	
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic; 
	
	/**
	 * サービスカテゴリ共通ロジック
	 */
	public transient HmServiceCategoryLogic hmServiceCategoryLogic; 


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
}
