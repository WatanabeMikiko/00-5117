/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 画面項目-権限マッピングTBL DTO
 * @author ootsubo
 *
 */
@Bean(table="role_item_mapping")
public class RoleItemMappingDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3728557975100537648L;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 権限コード
	 */
	private String funcCd;

	/**
	 * 画面ID
	 */
	private String pageId;

	/**
	 * 呼び出し元項目ID（ボタンやリンクのID等）
	 */
	private String itemId;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * @return serviceCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd 設定する serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	/**
	 * @return funcCd
	 */
	@Column("func_cd")
	public String getFuncCd() {
		return funcCd;
	}

	/**
	 * @param funcCd 設定する funcCd
	 */
	public void setFuncCd(String funcCd) {
		this.funcCd = funcCd;
	}

	/**
	 * @return pageId
	 */
	@Column("page_id")
	public String getPageId() {
		return pageId;
	}

	/**
	 * @param pageId 設定する pageId
	 */
	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	/**
	 * @return itemId
	 */
	@Column("item_id")
	public String getItemId() {
		return itemId;
	}

	/**
	 * @param itemId 設定する itemId
	 */
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
