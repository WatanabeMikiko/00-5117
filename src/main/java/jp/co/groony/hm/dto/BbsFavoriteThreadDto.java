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
@Bean(table="bbs_favorite_thread")
public class BbsFavoriteThreadDto  implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4338481195321587449L;

	/**
	 *  会社コード
	 */
	private int companyCd;

	/**
	 * 　ユーザーID
	 */
	private String haUserId;

	/**
	 * カテゴリーコード
	 */
	private long bbsCategoryCd;

	/**
	 * カテゴリー名
	 */
	private String bbsCategoryName;

	/**
	 * スレッドコード
	 */
	private long bbsThreadCd;

	/**
	 * お気に入りスレッド名
	 */
	private String favoriteName;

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
	 * 掲示板名
	 * @author shimajiri:2010/05/26
	 */
	private String bbsFavoriteThreadName;
	/**
	 * 投稿件数
	 * @author shimajiri:2010/05/26
	 */
	private Integer bbsThreadNumber;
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
	@Column("bbs_category_Name")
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
	 * @return favoriteName
	 */
	@Column("bbs_thread_name")
	public String getFavoriteName() {
		return favoriteName;
	}

	/**
	 * @param favoriteName 設定する favoriteName
	 */
	public void setFavoriteName(String favoriteName) {
		this.favoriteName = favoriteName;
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
	 *
	 * @author shimajiri;2010/05/26
	 * @return
	 */
	public String getBbsFavoriteThreadName() {
		return bbsFavoriteThreadName;
	}
	/**
	 *
	 * @author shimajiri;2010/05/26
	 * @param bbsFavoriteThreadName
	 */
	public void setBbsFavoriteThreadName(String bbsFavoriteThreadName) {
		this.bbsFavoriteThreadName = bbsFavoriteThreadName;
	}

	/**
	 * @author shimajiri;2010/05/26
	 * @return bbsThreadNumber
	 */
	public Integer getBbsThreadNumber() {
		return bbsThreadNumber;
	}

	/**
	 * @author shimajiri;2010/05/26
	 * @param bbsThreadNumber 設定する bbsThreadNumber
	 */
	public void setBbsThreadNumber(Integer bbsThreadNumber) {
		this.bbsThreadNumber = bbsThreadNumber;
	}


}
