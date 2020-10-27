/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POSポータル表示コメントDTO
 * @author shirokawa
 */
@Bean(table="pos_portal_comment_display")
public class PosPortalCommentDisplayDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1766707743806432422L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;
	/**
	 * コメントグループ
	 */
	private Integer posPortalCommentGroup;
	/**
	 * コメントコード
	 */
	private Integer posPortalCommentCd;
	/**
	 * 表示コメントNO
	 */
	private Integer ppcdNo;
	/**
	 * 重み
	 */
	private Integer ppcdWeighted;
	/**
	 * 埋め込み文字1
	 */
	private String ppcdEmbedded1;
	/**
	 * 埋め込み文字2
	 */
	private String ppcdEmbedded2;
	/**
	 * 埋め込み文字3
	 */
	private String ppcdEmbedded3;
	/**
	 * 行動タイトル
	 */
	private String ppcdActionTitle;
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
	 * コメント本文
	 */
	private String posPortalCommentBody;
	/**
	 * CSSクラス
	 */
	private String ppcCssClass;
	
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
	 * @return ppcdNo
	 */
	@Column("ppcd_no")
	public Integer getPpcdNo() {
		return ppcdNo;
	}

	/**
	 * @param ppcdNo セットする ppcdNo
	 */
	public void setPpcdNo(Integer ppcdNo) {
		this.ppcdNo = ppcdNo;
	}

	/**
	 * @return ppcdWeighted
	 */
	@Column("ppcd_weighted")
	public Integer getPpcdWeighted() {
		return ppcdWeighted;
	}

	/**
	 * @param ppcdWeighted セットする ppcdWeighted
	 */
	public void setPpcdWeighted(Integer ppcdWeighted) {
		this.ppcdWeighted = ppcdWeighted;
	}

	/**
	 * @return ppcdEmbedded1
	 */
	@Column("ppcd_embedded1")
	public String getPpcdEmbedded1() {
		return ppcdEmbedded1;
	}

	/**
	 * @param ppcdEmbedded1 セットする ppcdEmbedded1
	 */
	public void setPpcdEmbedded1(String ppcdEmbedded1) {
		this.ppcdEmbedded1 = ppcdEmbedded1;
	}

	/**
	 * @return ppcdEmbedded2
	 */
	@Column("ppcd_embedded2")
	public String getPpcdEmbedded2() {
		return ppcdEmbedded2;
	}

	/**
	 * @param ppcdEmbedded2 セットする ppcdEmbedded2
	 */
	public void setPpcdEmbedded2(String ppcdEmbedded2) {
		this.ppcdEmbedded2 = ppcdEmbedded2;
	}

	/**
	 * @return ppcdEmbedded3
	 */
	@Column("ppcd_embedded3")
	public String getPpcdEmbedded3() {
		return ppcdEmbedded3;
	}

	/**
	 * @param ppcdEmbedded3 セットする ppcdEmbedded3
	 */
	public void setPpcdEmbedded3(String ppcdEmbedded3) {
		this.ppcdEmbedded3 = ppcdEmbedded3;
	}

	/**
	 * @return ppcdActionTitle
	 */
	@Column("ppcd_action_title")
	public String getPpcdActionTitle() {
		return ppcdActionTitle;
	}

	/**
	 * @param ppcdActionTitle セットする ppcdActionTitle
	 */
	public void setPpcdActionTitle(String ppcdActionTitle) {
		this.ppcdActionTitle = ppcdActionTitle;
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
	
}
