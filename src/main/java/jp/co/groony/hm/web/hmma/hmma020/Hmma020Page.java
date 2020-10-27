/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;



import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.logic.HmSendMailSignatureLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 各種設定-ジョイントメールの設定機能　スーパークラス
 * @author ootsubo
 *
 */
public abstract class Hmma020Page extends HmmaPage{
	
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;
	
	/**
	 * 署名共通ロジック
	 */
	public transient HmSendMailSignatureLogic hmSendMailSignatureLogic;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 署名一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02004;
	/**
	 * 署名一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02004;
	/**
	 * 署名一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02004;
}
