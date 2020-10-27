package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.TodoListDto;


/**
 * ToDoから顧客詳細へのクッションページ ロジック
 * @author shirokawa
 */
public class Hmma01712Logic extends Hmma017Logic {

	/**
	 * ToDoリスト管理テーブルDAO
	 */
	public TodoListDao todoListDao;


	/**
	 * ToDoリスト取得
	 * @param companyCd
	 * @param id
	 * @return
	 */
	public TodoListDto getTodoListById(Integer companyCd, Integer id){
		return this.todoListDao.selectById(companyCd, id);
	}

	/**
	 * ToDoリストをクローズする
	 * @param todoListDto
	 */
	public int closedTodoList(TodoListDto todoListDto){
		return this.todoListDao.updateTodoListClose(todoListDto.getCompanyCd(), todoListDto.getId());
	}

}
