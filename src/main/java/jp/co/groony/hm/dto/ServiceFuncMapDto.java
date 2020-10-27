/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * サービス権限テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="service_func_map")
public class ServiceFuncMapDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2021745668642568533L;

	/**
	 * サービスコード
	 */
	private String serviceCd;

	/**
	 * 権限コード
	 */
	private String funcCd;

	/**
	 * 権限名称
	 */
	private String funcName;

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
	 * 選択フラグ
	 */
	private boolean selected;
	
	/**
	 * サービス名称
	 */
	private String serviceName;
	
	/**
	 * ダミーのhidden値
	 */
	public int chkDumHide;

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
	 * @return funcName
	 */
	@Column("func_name")
	public String getFuncName() {
		return funcName;
	}

	/**
	 * @param funcName 設定する funcName
	 */
	public void setFuncName(String funcName) {
		this.funcName = funcName;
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

	/**
	 * @return selected
	 */
	public boolean isSelected() {
		return selected;
	}

	/**
	 * @param selected 設定する selected
	 */
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	/**
	 * @return serviceName
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @param serviceName 設定する serviceName
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

}
