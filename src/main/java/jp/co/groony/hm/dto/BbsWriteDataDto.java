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
@Bean(table="bbs_write_data")
public class BbsWriteDataDto  implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -535534717273607255L;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * カテゴリーコード
	 */
	private long bbsCategoryCd;

	/**
	 * スレッドコード
	 */
	private long bbsThreadCd;

	/**
	 * 投稿コード
	 */
	private Long bbsWriteDataCd;

	/**
	 * 投稿者ID
	 */
	private String haUserId;

	/**
	 * 投稿者名
	 */
	private String haUserName;

	/**
	 *
	 */
	private String bbsWriteTitle;

	/**
	 * 本文
	 */
	private String bbsWriteText;

	/**
	 * 画像Path
	 */
	private String bbsUploadImgPath;

	/**
	 * 削除フラグ
	 */
	private Boolean bbsWriteDelFlg;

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

	/*---------------------------------------*/
	/*-画面表示用							-*/
	/*---------------------------------------*/
	/**
	 * 画像表示フラグ
	 * @author shimajiri;2010/05/28
	 */
	private boolean loodImgFlg;
	/**
	 * 編集ボタン表示フラグ
	 * @author shimajiri;2010/06/02
	 */
	private boolean compileFlg;
	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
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
	 * @return bbsThreadCd
	 */
	@Column("bbs_thread_cd")
	public long getBbsThreadCd() {
		return bbsThreadCd;
	}

	/**
	 * @param bbsThreadCd 設定する bbsThreadCd
	 */
	public void setBbsThreadCd(long bbsThreadCd) {
		this.bbsThreadCd = bbsThreadCd;
	}

	/**
	 * @return bbsWriteDataCd
	 */
	@Column("bbs_write_data_cd")
	public Long getBbsWriteDataCd() {
		return bbsWriteDataCd;
	}

	/**
	 * @param bbsWriteDataCd 設定する bbsWriteDataCd
	 */
	public void setBbsWriteDataCd(Long bbsWriteDataCd) {
		this.bbsWriteDataCd = bbsWriteDataCd;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return bbsWriteTitle
	 */
	@Column("bbs_write_title")
	public String getBbsWriteTitle() {
		return bbsWriteTitle;
	}

	/**
	 * @param bbsWriteTitle 設定する bbsWriteTitle
	 */
	public void setBbsWriteTitle(String bbsWriteTitle) {
		this.bbsWriteTitle = bbsWriteTitle;
	}

	/**
	 * @return bbsWriteText
	 */
	@Column("bbs_write_text")
	public String getBbsWriteText() {
		return bbsWriteText;
	}

	/**
	 * @param bbsWriteText 設定する bbsWriteText
	 */
	public void setBbsWriteText(String bbsWriteText) {
		this.bbsWriteText = bbsWriteText;
	}

	/**
	 * @return bbsUploadImgPath
	 */
	@Column("bbs_upload_img_path")
	public String getBbsUploadImgPath() {
		return bbsUploadImgPath;
	}

	/**
	 * @param bbsUploadImgPath 設定する bbsUploadImgPath
	 */
	public void setBbsUploadImgPath(String bbsUploadImgPath) {
		this.bbsUploadImgPath = bbsUploadImgPath;
	}

	/**
	 * @return bbsWriteDelFlg
	 */
	@Column("bbs_write_del_flg")
	public Boolean getBbsWriteDelFlg() {
		return bbsWriteDelFlg;
	}

	/**
	 * @param bbsWriteDelFlg 設定する bbsWriteDelFlg
	 */
	public void setBbsWriteDelFlg(Boolean bbsWriteDelFlg) {
		this.bbsWriteDelFlg = bbsWriteDelFlg;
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
	 * @author shimajiri;2010/05/28
	 * @return loodImgFlg
	 */
	public boolean isLoodImgFlg() {
		return loodImgFlg;
	}

	/**
	 * @author shimajiri;2010/05/28
	 * @param loodImgFlg 設定する loodImgFlg
	 */
	public void setLoodImgFlg(boolean loodImgFlg) {
		this.loodImgFlg = loodImgFlg;
	}

	/**
	 * @author shimajiri;2010/06/02
	 * @return compileFlg
	 */
	public boolean isCompileFlg() {
		return compileFlg;
	}

	/**
	 * @author shimajiri;2010/06/02
	 * @param compileFlg 設定する compileFlg
	 */
	public void setCompileFlg(boolean compileFlg) {
		this.compileFlg = compileFlg;
	}

}
