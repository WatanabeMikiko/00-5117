/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma009;



import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma008.Hmma00800Page;
import jp.co.groony.hm.web.hmma.hmma008.Hmma00803Page;
import jp.co.groony.hm.web.hmma.hmma012.Hmma01202Page;

/**
 * ページクラスの機能階層スーパークラス
 * [DM差出人機能]
 * @author ikemoto
 *
 */
public abstract class Hmma009Page extends HmmaPage{


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人一覧画面の差出人番号
	 */
	@SubapplicationScope
	public Integer dmsNo00900;
	/**
	 * DM差出人一覧画面の会社名【検索キー】
	 */
	@SubapplicationScope
	public String schDmsCoName;
	/**
	 * DM差出人一覧画面の差出人名【検索キー】
	 */
	@SubapplicationScope
	public String schDmsName;
	/**
	 * DM差出人一覧画面の部署名【検索キー】
	 */
	@SubapplicationScope
	public String schDmsBusyo;
	/**
	 * DM差出人一覧画面の部課名【検索キー】
	 */
	@SubapplicationScope
	public String schDmsBuka;
	/**
	 * DM差出人一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00900;
	/**
	 * DM差出人一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00900;
	/**
	 * DM差出人一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00900;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * サブメニューの表面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00800999AuthFlg;
	/**
	 * サブメニューの裏面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00803999AuthFlg;
	/**
	 * サブメニューの差出人の登録リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00900999AuthFlg;
	/**
	 * サブメニューのユーザ定義用紙の登録リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00820999AuthFlg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 権限設定
	 */
	protected void setAuthority(String pageId){
		this.goHmma00800999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00800-999");
		this.goHmma00803999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00803-999");
		this.goHmma00900999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00900-999");
		this.goHmma00820999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00820-999");
	}

	/**
	 * 表面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00800() {

		return Hmma00800Page.class;
	}

	/**
	 * 裏面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00803() {

		return Hmma00803Page.class;
	}

	/**
	 * 差出人の登録画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00900() {

		return Hmma00900Page.class;
	}

	/**
	 * 業者検索画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma01202() {

		return Hmma01202Page.class;
	}

}
