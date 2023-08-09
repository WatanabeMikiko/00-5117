/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.util.List;

import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.TodoListDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * ToDoの画面 ロジック
 * @author kubota
 *
 */
public class Hmma02901Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ToDoリストDAO
	 */
	public TodoListDao todoListDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * ログインユーザー用ToDoリストを取得する
	 *
	 */
	public List<TodoListDto> selectToDoList(Integer companyCd, String haUserId, boolean dispHPBSyncErr){

		// ToDoリスト取得
		return this.todoListDao.selectToDoList(companyCd, haUserId, false, dispHPBSyncErr);
	}

}
