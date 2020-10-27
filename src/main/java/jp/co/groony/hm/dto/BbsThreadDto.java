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
@Bean(table="bbs_thread")
public class BbsThreadDto  implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8817414763218749925L;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 *
	 */
	private long bbsCategoryCd;

	/**
	 *
	 */
	private String bbsCategoryName;

	/**
	 *
	 */
	private Long bbsThreadCd;

	/**
	 *
	 */
	private String bbsThreadName;

	/**
	 * スレッド名（書き込み順表示用）
	 */
	private String lastedBbsThreadName;

	/**
	 *
	 */
	private Timestamp bbsLatestResDate;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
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
	 * 掲示板投稿件数 - モバイル
	 * @author shimajiri:2010/05/26
	 */
	private Integer bbsNewWriteNumber;

	/*---------------------------------------*/
	/*-ajax用								-*/
	/*---------------------------------------*/
	/**
	 * 投稿件数
	 * @author shimajiri:2010/08/21
	 */
	private long maxThread;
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
	public Long getBbsThreadCd() {
		return bbsThreadCd;
	}

	/**
	 * @param bbsThreadCd 設定する bbsThreadCd
	 */
	public void setBbsThreadCd(Long bbsThreadCd) {
		this.bbsThreadCd = bbsThreadCd;
	}

	/**
	 * @return bbsThreadName
	 */
	@Column("bbs_thread_name")
	public String getBbsThreadName() {
		return bbsThreadName;
	}

	/**
	 * @param bbsThreadName 設定する bbsThreadName
	 */
	public void setBbsThreadName(String bbsThreadName) {
		this.bbsThreadName = bbsThreadName;
	}

	/**
	 * @return lastedBbsThreadName
	 */
	@Column("lasted_bbs_threadName")
	public String getLastedBbsThreadName() {
		return lastedBbsThreadName;
	}

	/**
	 * @param lastedBbsThreadName 設定する lastedBbsThreadName
	 */
	public void setLastedBbsThreadName(String lastedBbsThreadName) {
		this.lastedBbsThreadName = lastedBbsThreadName;
	}


	/**
	 * @return bbsLatestResDate
	 */
	@Column("bbs_latest_res_date")
	public Timestamp getBbsLatestResDate() {
		return bbsLatestResDate;
	}

	/**
	 * @param bbsLatestResDate 設定する bbsLatestResDate
	 */
	public void setBbsLatestResDate(Timestamp bbsLatestResDate) {
		this.bbsLatestResDate = bbsLatestResDate;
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
	 * @author shimajiri:2010/05/26
	 * @return
	 */
	public Integer getBbsNewWriteNumber() {
		return bbsNewWriteNumber;
	}

	/**
	 *
	 * @author shimajiri:2010/05/26
	 * @param bbsNewWriteNumber 設定する bbsNewWriteNumber
	 */
	public void setBbsNewWriteNumber(Integer bbsNewWriteNumber) {
		this.bbsNewWriteNumber = bbsNewWriteNumber;
	}

	/**
	 * @author shimajiri;2010/08/21
	 * @return maxThread
	 */
	public long getMaxThread() {
		return maxThread;
	}

	/**
	 * @author shimajiri;2010/08/21
	 * @param maxThread 設定する maxThread
	 */
	public void setMaxThread(long maxThread) {
		this.maxThread = maxThread;
	}
}
