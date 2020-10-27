/**
 * ToDoリスト管理テーブル
 * @author y.kubota
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="todo_list")
public class TodoListDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5615121000090764098L;

	/**
	 * レコードID
	 */
	private Integer id;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * メッセージ
	 */
	private String todoMessage;
	/**
	 * 削除フラグ
	 */
	private Boolean todoClosedFlg;
	/**
	 * ToDo種別(1:棚卸承認, 2:注文承認, 3:入庫承認, 4:出庫承認)
	 */
	private Integer todoKbn;
	/**
	 * ToDo ID(棚卸承認時:棚卸番号, 注文承認時:注文番号, 入庫承認時:0固定)
	 */
	private Integer todoId;
	/**
	 * ＴｏＤｏユーザ
	 */
	private String todoUser;
	/**
	 * ＴｏＤｏ実施日付
	 */
	private Timestamp todoDate;
	/**
	 * 登録者
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新者
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp updDate;

	/**
	 * @return id
	 */
	@Column("id")
	public Integer getId() {
		return id;
	}

	/**
	 * @param id セットする id
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return todoMessage
	 */
	@Column("todo_message")
	public String getMessage() {	// ※todo付与するとHTML上で値が表示されなくなる
		return todoMessage;
	}

	/**
	 * @param todoMessage セットする todoMessage
	 */
	public void setMessage(String todoMessage) {
		this.todoMessage = todoMessage;
	}

	/**
	 * @return todoClosedFlg
	 */
	@Column("todo_closed_flg")
	public Boolean getTodoClosedFlg() {
		return todoClosedFlg;
	}

	/**
	 * @param todoClosedFlg セットする todoClosedFlg
	 */
	public void setTodoClosedFlg(Boolean todoClosedFlg) {
		this.todoClosedFlg = todoClosedFlg;
	}

	/**
	 * @return todoKbn
	 */
	@Column("todo_kbn")
	public Integer getTodoKbn() {
		return todoKbn;
	}

	/**
	 * @param todoKbn セットする todoKbn
	 */
	public void setTodoKbn(Integer todoKbn) {
		this.todoKbn = todoKbn;
	}

	/**
	 * @return todoId
	 */
	@Column("todo_id")
	public Integer getTodoId() {
		return todoId;
	}

	/**
	 * @param todoId セットする todoId
	 */
	public void setTodoId(Integer todoId) {
		this.todoId = todoId;
	}

	/**
	 * @return todoUser
	 */
	@Column("todo_user")
	public String getTodoUser() {
		return todoUser;
	}

	/**
	 * @param todoUser セットする todoUser
	 */
	public void setTodoUser(String todoUser) {
		this.todoUser = todoUser;
	}

	/**
	 * @return todoDate
	 */
	@Column("todo_date")
	public Timestamp getTodoDate() {
		return todoDate;
	}

	/**
	 * @param todoDate セットする todoDate
	 */
	public void setTodoDate(Timestamp todoDate) {
		this.todoDate = todoDate;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("reg_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
