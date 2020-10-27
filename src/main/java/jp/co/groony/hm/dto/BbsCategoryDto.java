/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author hamada
 *
 */
@Bean(table="bbs_category")
public class BbsCategoryDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5721604603584570760L;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * カテゴリーNo
	 */
	private long bbsCategoryCd;

	/**
	 * カテゴリー名
	 */
	private String bbsCategoryName;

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
	 * 更新日付
	 */
	private Timestamp timestamp;


	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return bbsCategoryCd
	 */
	@Column("bbs_category_cd")
	public long getBbsCategoryCd() {
		return bbsCategoryCd;
	}

	/**
	 * @param bbsCategoryCd 設定する bbsCategoryCd
	 */
	public void setBbsCategoryCd(long bbsCategoryCd) {
		this.bbsCategoryCd = bbsCategoryCd;
	}

	/**
	 * @return bbsCategoryName
	 */
	@Column("bbs_category_name")
	public String getBbsCategoryName() {
		return bbsCategoryName;
	}

	/**
	 * @param bbsCategoryName 設定する bbsCategoryName
	 */
	public void setBbsCategoryName(String bbsCategoryName) {
		this.bbsCategoryName = bbsCategoryName;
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
}
