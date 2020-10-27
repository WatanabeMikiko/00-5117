/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメール振り分け条件テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_divide_condition")
public class MailProDivideConditionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2258328581968737720L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * メールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * メール振分番号
	 */
	private Integer mpdNo;

	/**
	 * メール振分条件番号
	 */
	private Integer mpdCondNo;

	/**
	 * 振分項目
	 */
	private String mpdItem;

	/**
	 * 振分条件文字列
	 */
	private String mpdText;
	
	/**
	 * メールグループ
	 */
	private Integer mailGrpCd;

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
	 * 新規で追加されたことを示すフラグ
	 */
	private boolean newFlg;
	
	/**
	 * クローン作成
	 */
	public MailProDivideConditionDto clone() {
	
		MailProDivideConditionDto cloneDto = new MailProDivideConditionDto();
		
		cloneDto.setCompanyCd( this.companyCd );
		cloneDto.setMpaNo( this.mpaNo );
		cloneDto.setMpdNo( this.mpdNo );
		cloneDto.setMpdCondNo( this.mpdCondNo );
		cloneDto.setMpdItem( this.mpdItem);
		cloneDto.setMpdText( this.mpdText );
		cloneDto.setMailGrpCd( this.mailGrpCd );
		cloneDto.setRegUser( this.regUser );
		cloneDto.setRegDate( this.regDate );
		cloneDto.setUpdUser( this.updUser );
		cloneDto.setTimestamp( this.timestamp );
		cloneDto.setNewFlg( this.newFlg );
		
		return cloneDto;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return mpaNo
	 */
	@Column("mpa_no")
	public Integer getMpaNo() {
		return mpaNo;
	}

	/**
	 * @param mpaNo 設定する mpaNo
	 */
	public void setMpaNo(Integer mpaNo) {
		this.mpaNo = mpaNo;
	}

	/**
	 * @return mpdCondNo
	 */
	@Column("mpd_cond_no")
	public Integer getMpdCondNo() {
		return mpdCondNo;
	}

	/**
	 * @param mpdCondNo 設定する mpdCondNo
	 */
	public void setMpdCondNo(Integer mpdCondNo) {
		this.mpdCondNo = mpdCondNo;
	}

	/**
	 * @return mpdItem
	 */
	@Column("mpd_item")
	public String getMpdItem() {
		return mpdItem;
	}

	/**
	 * @param mpdItem 設定する mpdItem
	 */
	public void setMpdItem(String mpdItem) {
		this.mpdItem = mpdItem;
	}

	/**
	 * @return mpdText
	 */
	@Column("mpd_text")
	public String getMpdText() {
		return mpdText;
	}

	/**
	 * @param mpdText 設定する mpdText
	 */
	public void setMpdText(String mpdText) {
		this.mpdText = mpdText;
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

	/**
	 * @return newFlg
	 */
	public boolean isNewFlg() {
		return newFlg;
	}

	/**
	 * @param newFlg 設定する newFlg
	 */
	public void setNewFlg(boolean newFlg) {
		this.newFlg = newFlg;
	}

	/**
	 * @return mailGrpCd
	 */
	@Column("mail_grp_cd")
	public Integer getMailGrpCd() {
		return mailGrpCd;
	}

	/**
	 * @param mailGrpCd 設定する mailGrpCd
	 */
	public void setMailGrpCd(Integer mailGrpCd) {
		this.mailGrpCd = mailGrpCd;
	}

	/**
	 * @return mpdNo
	 */
	@Column("mpd_no")
	public Integer getMpdNo() {
		return mpdNo;
	}

	/**
	 * @param mpdNo 設定する mpdNo
	 */
	public void setMpdNo(Integer mpdNo) {
		this.mpdNo = mpdNo;
	}

}
