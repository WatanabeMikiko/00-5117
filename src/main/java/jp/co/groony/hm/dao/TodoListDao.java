/**
 * ToDoリスト管理テーブル
 * @author y.kubota
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TodoListDto;

@S2Dao(bean=TodoListDto.class)
public interface TodoListDao {

	public TodoListDto[] selectAll();

	public int insert(TodoListDto todoList);

	public int update(TodoListDto todoList);

	public int delete(TodoListDto todoList);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param id
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"todo_list " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND id = /*id*/ ")
	@Arguments({"companyCd", "id"})
	public TodoListDto selectById(Integer companyCd, Integer id);

	/**
	 * ToDoリストの取得
	 * @param companyCd
	 * @param todoUser
	 * @param todoClosedFlg
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"todo_list " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND (todo_user = /*todoUser*/" +
				"/*IF dispHPBSyncErr == true*/ OR (todo_kbn = 5 AND todo_user IS NULL) /*END*/" +
				") " +
				"/*IF todoClosedFlg!=null*/AND todo_closed_flg = /*todoClosedFlg*/ /*END*/")
	@Arguments({ "companyCd", "todoUser", "todoClosedFlg", "dispHPBSyncErr"})
	public List<TodoListDto> selectToDoList(Integer companyCd, String todoUser, Boolean todoClosedFlg, Boolean dispHPBSyncErr);

	/**
	 * ToDoリストの取得
	 * @param companyCd
	 * @param todoUser
	 * @param todoClosedFlg
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"todo_list " +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND (todo_user = /*todoUser*/" +
				"/*IF dispHPBSyncErr == true*/ OR (todo_kbn = 5 AND todo_user IS NULL) /*END*/" +
				") " +
				"/*IF todoClosedFlg!=null*/AND todo_closed_flg = /*todoClosedFlg*/ /*END*/")
	@Arguments({ "companyCd", "todoUser", "todoClosedFlg", "dispHPBSyncErr"})
	public Integer getToDoListCount(Integer companyCd, String todoUser, Boolean todoClosedFlg, Boolean dispHPBSyncErr);

	/**
	 * ToDoリストへの削除フラグ設定
	 * @param companyCd
	 * @param todoUser
	 * @param todoClosedFlg
	 * @return
	 */
	@Sql(	"UPDATE " +
				"todo_list " +
			"SET " +
				"todo_closed_f= /*todoClosedFlg*/" +
			"WHERE " +
				"company_cd		= /*companyCd*/ " +
				"AND todo_user	= /*todoUser*/ ")
	@Arguments({ "companyCd", "todoUser", "todoClosedFlg"})
	public void updateSetDelFlgWithKeys(Integer companyCd, Integer officeCd, String todoUser, Boolean todoClosedFlg);

	/**
	 * ToDoリストへの削除フラグ設定
	 * @param id
	 * @param todoClosedFlg
	 * @return
	 */
	@Sql(	"UPDATE " +
				"todo_list " +
			"SET " +
				"todo_closed_flg= /*todoClosedFlg*/" +
			"WHERE " +
				"id = /*Id*/ ")
	@Arguments({ "id", "todoClosedFlg"})
	public void updateSetDelFlgWithId(Integer id, Boolean todoClosedFlg);

	/**
	 * ToDoリストデータの登録
	 * @param id
	 * @param todoClosedFlg
	 * @return
	 */
	@Sql(	"INSERT INTO todo_list (" +
				"company_cd, office_cd, " +
				"todo_message, todo_kbn, todo_id, todo_user, " +
				"reg_user, reg_date, upd_user, upd_date) " +
			"VALUES (" +
				"/*companyCd*/, /*officeCd*/, " +
				"/*todoMessage*/, /*todoKbn*/, /*todoId*/, /*todoUser*/, " +
				"/*regUser*/, CURRENT_TIMESTAMP, /*regUser*/, CURRENT_TIMESTAMP)")
	@Arguments({ "companyCd", "officeCd", "todoKbn", "todoId", "todoUser", "todoMessage", "regUser"})
	public void insertTodoData(Integer companyCd, Integer officeCd, Integer todoKbn, Integer todoId, String todoUser, String todoMessage, String regUser);

	/**
	 * ToDoリストデータの削除
	 * @param companyCd
	 * @param officeCd
	 * @param todoKbn
	 * @param todoId
	 * @param regUser
	 * @return
	 */
	@Sql(	"DELETE FROM " +
				"todo_list " +
			"WHERE " +
				"company_cd	= /*companyCd*/ " +
				"AND office_cd			= /*officeCd*/ " +
				"AND todo_kbn			= /*todoKbn*/ " +
				"AND todo_id			= /*todoId*/ " +
				"AND todo_closed_flg	= FALSE " +
				"/*IF regUser!=null*/AND reg_user			= /*regUser*/ /*END*/")
	@Arguments({ "companyCd", "officeCd", "todoKbn", "todoId", "regUser"})
	public void deleteTodoData(Integer companyCd, Integer officeCd, Integer todoKbn, Integer todoId, String regUser);

	/**
	 * ToDoリストデータの確認
	 * @param companyCd
	 * @param officeCd
	 * @param todoKbn
	 * @param todoId
	 * @param regUser
	 * @return
	 */
	@Sql(	"UPDATE " +
				"todo_list " +
			"SET " +
				"todo_closed_flg	= /*todoClosedFlg*/, " +
				"todo_date			= CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd	= /*companyCd*/ " +
				"AND office_cd	= /*officeCd*/ " +
				"AND todo_kbn	= /*todoKbn*/ " +
				"AND todo_id	= /*todoId*/ " +
				"/*IF todoUser!=null*/AND todo_user	= /*todoUser*/ /*END*/")
	@Arguments({ "companyCd", "officeCd", "todoKbn", "todoId", "todoUser", "todoClosedFlg"})
	public void updateTodoDataForDelFlg(Integer companyCd, Integer officeCd, Integer todoKbn, Integer todoId, String todoUser, Boolean todoClosedFlg);

	/**
	 * ToDoリストを時間を記録してクローズする
	 * @param companyCd
	 * @param id
	 * @return
	 */
	@Sql(	"UPDATE " +
				"todo_list " +
			"SET " +
				"todo_closed_flg = true, " +
				"todo_date = CURRENT_TIMESTAMP " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND id = /*id*/ ")
	@Arguments({"companyCd", "id"})
	public int updateTodoListClose(Integer companyCd, Integer id);

}
