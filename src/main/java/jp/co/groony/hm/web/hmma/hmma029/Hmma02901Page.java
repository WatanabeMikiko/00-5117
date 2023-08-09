/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.dto.TodoListDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma028.Hmma02808Page;

/**
 * ToDoリストウィンドウ
 * @author kubota
 */
public class Hmma02901Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * ToDoのリストテーブル
	 */
	@PageScope
	public List<TodoListDto> todoListItems;

	/**
	 * ToDoのリストインデックス
	 */
	@PageScope
	public Integer todoListIndex;

	/**
	 * メッセージ
	 */
	@PageScope
	public String message;

	/**
	 * 登録日
	 */
	@PageScope
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02901Logic hmma02901Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// Show/hide HPB sync error notifications
		boolean dispHPBSyncErr = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, Hmma02808Page.PAGE_ID, Hmma02808Page.PAGE_ID);

		//ToDoリスト取得
		this.todoListItems = this.hmma02901Logic.selectToDoList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), dispHPBSyncErr);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * 対象リスト0件の場合true、それ以外false
	 * @return
	 */
	public boolean isTodoListItemsZero(){
		if(this.todoListItems == null || this.todoListItems.size() == 0)return true;
		return false;
	}
}
