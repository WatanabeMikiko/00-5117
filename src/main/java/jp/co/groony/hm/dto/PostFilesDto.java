package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
* 投稿ファイルdto
* @author sekihara
*/
@Bean(table="post_files")
public class PostFilesDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2162191410482799439L;
	
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 投稿タイプ
	 */
	private String postType;
	/**
	 * 投稿ID
	 */
	private Integer postId;
	/**
	 * ファイルID
	 */
	private Integer fileId;
	/**
	 * 表示順
	 */
	private Integer dispOrder;
	/**
	 * ファイルタイプ
	 */
	private String fileType;
	/**
	 * ファイル名
	 */
	private String fileName;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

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
	 * @return postType
	 */
	@Column("post_type")
	public String getPostType() {
		return postType;
	}

	/**
	 * @param postType セットする postType
	 */
	public void setPostType(String postType) {
		this.postType = postType;
	}

	/**
	 * @return postId
	 */
	@Column("post_id")
	public Integer getPostId() {
		return postId;
	}

	/**
	 * @param postId  セットする postId 
	 */
	public void setPostId(Integer postId) {
		this.postId = postId;
	}

	/**
	 * @return fileId
	 */
	@Column("file_id")
	public Integer getFileId() {
		return fileId;
	}

	/**
	 * @param fileId  セットする fileId 
	 */
	public void setFileId(Integer fileId) {
		this.fileId = fileId;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder  セットする dispOrder 
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return fileType
	 */
	@Column("file_type")
	public String getFileType() {
		return fileType;
	}

	/**
	 * @param fileType  セットする fileType 
	 */
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	/**
	 * @return fileType
	 */
	@Column("file_name")
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName  セットする fileName 
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUserセットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDateセットする regDate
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
	 * @param updUserセットする updUser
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
	 * @param timestampセットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
