/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 各ページ ヘルプファイルパス DTO
 * @author ootsubo
 *
 */
@Bean(table="page_help_file_path")
public class PageHelpFilePathDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2228852454820034714L;

	/**
	 * ページファイル名
	 * example:hmma01600.html
	 */
	private String pageId;

	/**
	 * ヘルプファイルパス
	 */
	private String helpFilePath;
	
	/**
	 * 備考
	 */
	private String note;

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
	 * @return helpFilePath
	 */
	@Column("help_file_path")
	public String getHelpFilePath() {
		return helpFilePath;
	}

	/**
	 * @param helpFilePath 設定する helpFilePath
	 */
	public void setHelpFilePath(String helpFilePath) {
		this.helpFilePath = helpFilePath;
	}

	/**
	 * @return note
	 */
	@Column("note")
	public String getNote() {
		return note;
	}

	/**
	 * @param note 設定する note
	 */
	public void setNote(String note) {
		this.note = note;
	}

}
