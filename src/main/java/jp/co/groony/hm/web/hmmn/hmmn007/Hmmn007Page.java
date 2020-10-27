/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;



import jp.co.groony.hm.logic.PopDesignLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [DTPデザイン機能]
 * @author ikemoto
 *
 */
public abstract class Hmmn007Page extends HmmnPage{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_007 = "pageNum00700,sortType00700,pageLimit00700,popCategory";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用の名前（ajaxパラメータ）
	 */
	@PageScope
	public String chkDeName;
	/**
	 * 存在チェック用のDTPカテゴリ番号（ajaxパラメータ）
	 */
	@PageScope
	public Integer chkCaCd;

	/**
	 * 存在チェック用のDTPデザイン番号（ajaxパラメータ）
	 */
	@PageScope
	public Integer chkDeCd;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * DTPデザイン一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00700;
	/**
	 * DTPデザイン一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00700;
	/**
	 * DTPデザイン一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00700;

	/**
	 * 検索条件項目（DTPカテゴリ）
	 */
	@SubapplicationScope
	public Integer popCategory;
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * DTPデザイン共通ロジック
	 */
	public transient PopDesignLogic popDesignLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

}
