/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POSポータルコメントDTO
 * @author shirokawa
 */
@Bean(table="pos_portal_comment")
public class PosPortalCommentDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1230522075650467350L;
	
	/**
	 * コメントグループ
	 */
	private Integer posPortalCommentGroup;
	/**
	 * コメントコード
	 */
	private Integer posPortalCommentCd;
	/**
	 * コメント本文
	 */
	private String posPortalCommentBody;
	/**
	 * CSSクラス
	 */
	private String ppcCssClass;
	/**
	 * デフォルト重み
	 */
	private Integer ppcDefaultWeighted;
	/**
	 * 備考
	 */
	private String ppcNote;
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
	 * @return posPortalCommentGroup
	 */
	@Column("pos_portal_comment_group")
	public Integer getPosPortalCommentGroup() {
		return posPortalCommentGroup;
	}

	/**
	 * @param posPortalCommentGroup セットする posPortalCommentGroup
	 */
	public void setPosPortalCommentGroup(Integer posPortalCommentGroup) {
		this.posPortalCommentGroup = posPortalCommentGroup;
	}

	/**
	 * @return posPortalCommentCd
	 */
	@Column("pos_portal_comment_cd")
	public Integer getPosPortalCommentCd() {
		return posPortalCommentCd;
	}

	/**
	 * @param posPortalCommentCd セットする posPortalCommentCd
	 */
	public void setPosPortalCommentCd(Integer posPortalCommentCd) {
		this.posPortalCommentCd = posPortalCommentCd;
	}

	/**
	 * @return posPortalCommentBody
	 */
	@Column("pos_portal_comment_body")
	public String getPosPortalCommentBody() {
		return posPortalCommentBody;
	}

	/**
	 * @param posPortalCommentBody セットする posPortalCommentBody
	 */
	public void setPosPortalCommentBody(String posPortalCommentBody) {
		this.posPortalCommentBody = posPortalCommentBody;
	}

	/**
	 * @return ppcCssClass
	 */
	@Column("ppc_css_class")
	public String getPpcCssClass() {
		return ppcCssClass;
	}

	/**
	 * @param ppcCssClass セットする ppcCssClass
	 */
	public void setPpcCssClass(String ppcCssClass) {
		this.ppcCssClass = ppcCssClass;
	}

	/**
	 * @return ppcDefaultWeighted
	 */
	@Column("ppc_default_weighted")
	public Integer getPpcDefaultWeighted() {
		return ppcDefaultWeighted;
	}

	/**
	 * @param ppcDefaultWeighted セットする ppcDefaultWeighted
	 */
	public void setPpcDefaultWeighted(Integer ppcDefaultWeighted) {
		this.ppcDefaultWeighted = ppcDefaultWeighted;
	}

	/**
	 * @return ppcNote
	 */
	@Column("ppc_note")
	public String getPpcNote() {
		return ppcNote;
	}

	/**
	 * @param ppcNote セットする ppcNote
	 */
	public void setPpcNote(String ppcNote) {
		this.ppcNote = ppcNote;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
