package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
* 投稿スタンプdto
* @author sekihara
*/
@Bean(table="post_stamp")
public class PostStampDto implements Serializable{
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4126103107211388984L;
	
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
	 * スタンプタイプ
	 */
	private String stampType;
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
	 * スタンプ数
	 */
	private Integer stampcount;
	/**
	 * 投稿者が押したか
	 */
	private Integer postUserStamp;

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
	 * @return stampTyp
	 */
	@Column("stamp_type")
	public String getStampType() {
		return stampType;
	}


	/**
	 * @param stampType セットする stampType
	 */
	public void setStampType(String stampType) {
		this.stampType = stampType;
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
	 * @param stampcountセットするstampcount
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	/**
	 * @return timestamp
	 */
	@Column("stamp_count")
	public Integer getStampcount() {
		return stampcount;
	}

	/**
	 * @param stampcountセットする stampcount
	 */
	public void setStampcount(Integer stampcount) {
		this.stampcount = stampcount;
	}
	/**
	 * @return postUserStamp
	 */
	@Column("post_user_stamp")
	public Integer getPostUserStamp() {
		return postUserStamp;
	}

	/**
	 * @param postUserStampセットする postUserStamp
	 */
	public void setPostUserStamp(Integer postUserStamp) {
		this.postUserStamp = postUserStamp;
	}

}
