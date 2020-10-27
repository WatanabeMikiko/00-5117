/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="storage_limit_files_del_table")
public class StorageLimitFilesDelTableDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3356456247719807708L;
	/**
	 * ファイルのパス
	 */
	private String filePath;
	/**
	 * 削除するテーブル名
	 */
	private String delTableName;
	/**
	 * 削除の条件（カラム名=値 and カラム名=値）
	 */
	private String wherePkStr;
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
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * @return filePath
	 */
	@Column("file_path")
	public String getFilePath() {
		return filePath;
	}

	/**
	 * @param filePath セットする filePath
	 */
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	/**
	 * @return delTableName
	 */
	@Column("del_table_name")
	public String getDelTableName() {
		return delTableName;
	}

	/**
	 * @param delTableName セットする delTableName
	 */
	public void setDelTableName(String delTableName) {
		this.delTableName = delTableName;
	}

	/**
	 * @return wherePkStr
	 */
	@Column("where_pk_str")
	public String getWherePkStr() {
		return wherePkStr;
	}

	/**
	 * @param wherePkStr セットする wherePkStr
	 */
	public void setWherePkStr(String wherePkStr) {
		this.wherePkStr = wherePkStr;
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
	@Column("upd_user")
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

}
