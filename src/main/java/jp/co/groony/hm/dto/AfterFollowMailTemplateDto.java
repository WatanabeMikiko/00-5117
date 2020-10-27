/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アフターフォローメールテンプレートDTO
 * @author kakuta
 *
 */
@Bean(table="after_follow_mail_template")
public class AfterFollowMailTemplateDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8834846446031947539L;
	/**
	 * アフターフォローメールテンプレート番号
	 */
	private Integer afmtNo;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * テンプレート名
	 */
	private String afmtName;
	/**
	 * タイトル
	 */
	private String afmtTitle;
	/**
	 * 本文
	 */
	private String afmtText;
	/**
	 * 添付ファイルフラグ
	 */
	private boolean afmtFileFlag;
	/**
	 * 書式区分
	 */
	private String afmtTextFormat;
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
	 * 削除フラグ
	 */
	private boolean delflg;

	/**
	 * @return afmtNo
	 */
	@Column("afmt_no")
	public Integer getAfmtNo() {
		return afmtNo;
	}

	/**
	 * @param afmtNo セットする afmtNo
	 */
	public void setAfmtNo(Integer afmtNo) {
		this.afmtNo = afmtNo;
	}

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
	 * @param afmtName セットする afmtName
	 */
	@Column("afmt_name")
	public String getAfmtName() {
		return afmtName;
	}

	/**
	 * @return afmtName
	 */
	public void setAfmtName(String afmtName) {
		this.afmtName = afmtName;
	}

	/**
	 * @return afmtTitle
	 */
	@Column("afmt_title")
	public String getAfmtTitle() {
		return afmtTitle;
	}

	/**
	 * @param afmtTitle セットする afmtTitle
	 */
	public void setAfmtTitle(String afmtTitle) {
		this.afmtTitle = afmtTitle;
	}

	/**
	 * @return afmtText
	 */
	@Column("afmt_text")
	public String getAfmtText() {
		return afmtText;
	}

	/**
	 * @param afmtText セットする afmtText
	 */
	public void setAfmtText(String afmtText) {
		this.afmtText = afmtText;
	}

	/**
	 * @return afmt_file_flag
	 */
	@Column("afmt_file_flag")
	public boolean isAfmtFileFlag() {
		return afmtFileFlag;
	}

	/**
	 * @param afmt_file_flag セットする afmt_file_flag
	 */
	public void setAfmtFileFlag(boolean afmtFileFlag) {
		this.afmtFileFlag = afmtFileFlag;
	}

	/**
	 * @return afmtTextFormat
	 */
	@Column("afmt_text_format")
	public String getAfmtTextFormat() {
		return afmtTextFormat;
	}

	/**
	 * @param afmtTextFormat セットする afmtTextFormat
	 */
	public void setAfmtTextFormat(String afmtTextFormat) {
		this.afmtTextFormat = afmtTextFormat;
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
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}
}
