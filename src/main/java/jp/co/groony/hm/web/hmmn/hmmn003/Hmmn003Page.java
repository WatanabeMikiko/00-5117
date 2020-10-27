/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;



import jp.co.groony.hm.logic.TaEigyouLogic;
import jp.co.groony.hm.web.hmmn.HmmnPage;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [担当営業機能]
 * @author matuda
 *
 */
public abstract class Hmmn003Page extends HmmnPage{
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES_003 = "pageNum00300,sortType00300,pageLimit00300";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 存在チェック用の名前（ajaxパラメータ）
	 */
	@PageScope
	public String chkTaName;
	/**
	 * 存在チェック用のログインＩＤ（ajaxパラメータ）
	 */
	@PageScope
	public String chkTaEigyoCd;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 営業担当一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00300;
	/**
	 * 営業担当一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00300;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00300;
	
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/	
	/**
	 * 担当営業共通ロジック
	 */
	public transient TaEigyouLogic taEigyouLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 営業担当名存在チェック
	 * @return 
	 * 		true  : 同一の名前あり
	 * 		false : 同一の名前なし
	 */
	public boolean ajaxChkTaName(){
		
		if(null == this.chkTaName) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.taEigyouLogic.chkTaName(this.chkTaName);
		return ret;
	}
	/**
	 * 担当営業コード存在チェック
	 * @return 
	 * 		true  : 同一の担当営業コードあり
	 * 		false : 同一の担当営業コードなし
	 */
	public boolean ajaxChkTaEigyoCd(){
		
		if(null == this.chkTaEigyoCd) throw new SRuntimeException("Eapp0001");
		
		//存在チェック
		boolean ret = this.taEigyouLogic.chkTaEigyoCd(this.chkTaEigyoCd);
		return ret;
	}
	
}
