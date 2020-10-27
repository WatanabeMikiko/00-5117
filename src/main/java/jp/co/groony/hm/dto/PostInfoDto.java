package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
* 投稿情報dto
* @author sekihara
*/
@Bean(table="post_info")
public class PostInfoDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1703914855465169263L;
	
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 投稿ID
	 */
	private Integer postId;
	/**
	 * 投稿タイプ
	 */
	private String postType;
	/**
	 * 投稿先ID
	 */
	private Integer postOwnerId;
	/**
	 * 投稿タイトル
	 */
	private String postTitle;
	/**
	 * 投稿本文
	 */
	private String postBody;
	/**
	 * 投稿タグID
	 */
	private String postTagId;
	/**
	 * 投稿ユーザの所属店舗グループNo
	 */
	private Integer tenpoGroupNo;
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
	
	/*----------------------------------------------*/
	/* 表示項目等										*/
	/*----------------------------------------------*/
	/**
	 * 投稿店舗グループ名
	 */
	private String tenpoGroupName;

	/**
	 * ユーザ名
	 */
	private String haUserName;
	/**
	 * 画像ファイル
	 */
	private String haUserImage;
	/**
	 * 販促ユーザデータ格納ディレクトリ名
	 */
	private String haUserDataDir;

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
	 * @return postId
	 */
	@Column("post_id")
	public Integer getPostId() {
		return postId;
	}

	/**
	 * @param postId セットする postId
	 */
	public void setPostId(Integer postId) {
		this.postId = postId;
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
	 * @return postOwnerId
	 */
	@Column("post_owner_id")
	public Integer getPostOwnerId() {
		return postOwnerId;
	}

	/**
	 * @param postOwnerId セットする postOwnerId
	 */
	public void setPostOwnerId(Integer postOwnerId) {
		this.postOwnerId = postOwnerId;
	}

	/**
	 * @return postTitle
	 */
	@Column("post_title")
	public String getPostTitle() {
		return postTitle;
	}

	/**
	 * @param postTitle セットする postTitle
	 */
	public void setPostTitle(String postTitle) {
		this.postTitle = postTitle;
	}

	/**
	 * @return postBody
	 */
	@Column("post_body")
	public String getPostBody() {
		return postBody;
	}

	/**
	 * @param postBody セットする postBody
	 */
	public void setPostBody(String postBody) {
		this.postBody = postBody;
	}

	/**
	 * @return postTagId
	 */
	@Column("post_tag_id")
	public String getPostTagId() {
		return postTagId;
	}

	/**
	 * @param postBody セットする postBody
	 */
	public void setPostTagId(String postTagId) {
		this.postTagId = postTagId;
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
	
	/**
	 * @return tenpoGroupName
	 */
	@Column("tenpo_group_name")
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName セットする tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}
	
	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return haUserImage
	 */
	public String getHaUserImage() {
		return haUserImage;
	}

	/**
	 * @param haUserImage セットする haUserImage
	 */
	public void setHaUserImage(String haUserImage) {
		this.haUserImage = haUserImage;
	}

	/**
	 * @return haUserDataDir
	 */
	public String getHaUserDataDir() {
		return haUserDataDir;
	}

	/**
	 * @param haUserDataDir セットする haUserDataDir
	 */
	public void setHaUserDataDir(String haUserDataDir) {
		this.haUserDataDir = haUserDataDir;
	}

}
