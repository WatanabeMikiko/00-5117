/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;



import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00100Page;
import jp.co.groony.hm.web.hmma.hmma003.Hmma00300Page;

/**
 * ページクラスの機能階層スーパークラス
 * [DNユーザ用紙設定機能]
 * @author ikemoto
 *
 */
public abstract class Hmma002Page extends HmmaPage{


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * DMユーザ定義用紙一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00208;
	/**
	 * DMユーザ定義用紙一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00208;

	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00208;

	/**
	 * 会社ロゴファイル名
	 */
	@SubapplicationScope
	public String coLogoImageFileName;

	/**
	 * 会社ロゴ 元ファイル名
	 */
	@SubapplicationScope
	public String orgImageFileName;

	/**
	 * 会社ロゴ アップロードフラグ
	 */
	@SubapplicationScope
	public boolean uplImageFileFlg;

	/**
	 * 会社ロゴ 削除フラグ
	 */
	@SubapplicationScope
	public boolean delImageFileFlg;

	/**
	 * 表示の設定画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class doFinishHmma00300() {

		return Hmma00300Page.class;
	}

	/**
	 * ユーザ登録・編集画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class doFinishHmma00100() {

		return Hmma00100Page.class;
	}

	/**
	 * 各種設定画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class doFinishHmma00200() {

		return Hmma00200Page.class;
	}

	/**
	 * 自社情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class doFinishHmma00221() {

		return Hmma00221Page.class;
	}

}
