/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 一時フォルダDto
 * @author shirokawa
 *
 */
@Bean(table="temporary_folder")
public class TemporaryFolderDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7349573742459203301L;
	
	/**
	 * フォルダパス
	 */
	private String folderPath;
	
	/**
	 * 削除日数
	 */
	private Integer deleteDays;

	/**
	 * @return folderPath
	 */
	@Column("folder_path")
	public String getFolderPath() {
		return folderPath;
	}

	/**
	 * @param folderPath セットする folderPath
	 */
	public void setFolderPath(String folderPath) {
		this.folderPath = folderPath;
	}

	/**
	 * @return deleteDays
	 */
	@Column("delete_days")
	public Integer getDeleteDays() {
		return deleteDays;
	}

	/**
	 * @param deleteDays セットする deleteDays
	 */
	public void setDeleteDays(Integer deleteDays) {
		this.deleteDays = deleteDays;
	}

}
