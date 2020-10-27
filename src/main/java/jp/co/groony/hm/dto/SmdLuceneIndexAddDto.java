/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 送信メールluceneインデックス作成予定データTBL DTO
 * @author ootsubo
 *
 */
@Bean(table="smd_lucene_index_add")
public class SmdLuceneIndexAddDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8314953000037400416L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * アプリ番号
	 */
	private Integer mpaNo;

	/**
	 * 送信メール番号
	 */
	private Integer smdNo;

	/**
	 * 更新区分
	 */
	private String updKbn;
	
	/**
	 * メールフォルダ番号
	 */
	private Integer mpfNo;
	
	/**
	 * 送信メール格納ディレクトリ名
	 */
	private String storageSendName;
	
	/**
	 * lucene関連ファイル格納パス
	 */
	private String lucenePath;
	
	/**
	 * 更新前lucene関連ファイル格納パス
	 */
	private String lucenePathOld;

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
	 * @return smdNo
	 */
	@Column("smd_no")
	public Integer getSmdNo() {
		return smdNo;
	}

	/**
	 * @param smdNo 設定する smdNo
	 */
	public void setSmdNo(Integer smdNo) {
		this.smdNo = smdNo;
	}

	/**
	 * @return updKbn
	 */
	@Column("upd_kbn")
	public String getUpdKbn() {
		return updKbn;
	}

	/**
	 * @param updKbn 設定する updKbn
	 */
	public void setUpdKbn(String updKbn) {
		this.updKbn = updKbn;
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
	 * @return lucenePath
	 */
	@Column("lucene_path")
	public String getLucenePath() {
		return lucenePath;
	}

	/**
	 * @param lucenePath 設定する lucenePath
	 */
	public void setLucenePath(String lucenePath) {
		this.lucenePath = lucenePath;
	}

	/**
	 * @return lucenePathOld
	 */
	@Column("lucene_path_old")
	public String getLucenePathOld() {
		return lucenePathOld;
	}

	/**
	 * @param lucenePathOld 設定する lucenePathOld
	 */
	public void setLucenePathOld(String lucenePathOld) {
		this.lucenePathOld = lucenePathOld;
	}

	/**
	 * @return mpfNo
	 */
	@Column("mpf_no")
	public Integer getMpfNo() {
		return mpfNo;
	}

	/**
	 * @param mpfNo 設定する mpfNo
	 */
	public void setMpfNo(Integer mpfNo) {
		this.mpfNo = mpfNo;
	}

	/**
	 * @return storageSendName
	 */
	@Column("storage_send_name")
	public String getStorageSendName() {
		return storageSendName;
	}

	/**
	 * @param storageSendName 設定する storageSendName
	 */
	public void setStorageSendName(String storageSendName) {
		this.storageSendName = storageSendName;
	}

}
