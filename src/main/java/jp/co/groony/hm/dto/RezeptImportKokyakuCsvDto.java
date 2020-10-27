/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 他社レセコン連携 顧客 CSVファイル取り込み
 *
 * @author h.ikemoto
 *
 */
@Bean(table="rezept_import_kokyaku_csv")
public class RezeptImportKokyakuCsvDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 15061141719725943L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * CSVファイル名
	 */
	private String fileName;
	/**
	 * データ処理済み件数
	 */
	private Integer finishedCount;
	/**
	 * データ件数
	 */
	private Integer recordCount;
	/**
	 * エラー件数
	 */
	private Integer errorCount;
	/**
	 * エラーファイル名
	 */
	private String errorFileName;
	/**
	 * 顧客連携キーCSVファイル名
	 */
	private String linkKeyFileName;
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
	 * 0：処理待ち、1：処理中、2:処理済み（データエラー有も含む）、3:ファイルオープンエラー終了
	 */
	private Integer status;

	/**
	 * ダイナミックタスクのID
	 */
	private Integer dtaskId;

	/**
	 * 処理開始日時
	 */
	private Timestamp startTimestamp;
	/**
	 * 処理終了日時
	 */
	private Timestamp endTimestamp;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return fileName
	 */
	@Column("file_name")
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName セットする fileName
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return finishedCount
	 */
	@Column("finished_count")
	public Integer getFinishedCount() {
		return finishedCount;
	}

	/**
	 * @param finishedCount セットする finishedCount
	 */
	public void setFinishedCount(Integer finishedCount) {
		this.finishedCount = finishedCount;
	}

	/**
	 * @return recordCount
	 */
	@Column("record_count")
	public Integer getRecordCount() {
		return recordCount;
	}

	/**
	 * @param recordCount セットする recordCount
	 */
	public void setRecordCount(Integer recordCount) {
		this.recordCount = recordCount;
	}

	/**
	 * @return errorCount
	 */
	@Column("error_count")
	public Integer getErrorCount() {
		return errorCount;
	}

	/**
	 * @param errorCount セットする errorCount
	 */
	public void setErrorCount(Integer errorCount) {
		this.errorCount = errorCount;
	}

	/**
	 * @return errorFileName
	 */
	@Column("error_file_name")
	public String getErrorFileName() {
		return errorFileName;
	}

	/**
	 * @param errorFileName セットする errorFileName
	 */
	public void setErrorFileName(String errorFileName) {
		this.errorFileName = errorFileName;
	}

	/**
	 * @return linkKeyFileName
	 */
	@Column("link_key_file_name")
	public String getLinkKeyFileName() {
		return linkKeyFileName;
	}

	/**
	 * @param linkKeyFileName セットする linkKeyFileName
	 */
	public void setLinkKeyFileName(String linkKeyFileName) {
		this.linkKeyFileName = linkKeyFileName;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getDtaskId() {
		return dtaskId;
	}

	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	public Timestamp getStartTimestamp() {
		return startTimestamp;
	}

	public void setStartTimestamp(Timestamp startTimestamp) {
		this.startTimestamp = startTimestamp;
	}

	public Timestamp getEndTimestamp() {
		return endTimestamp;
	}

	public void setEndTimestamp(Timestamp endTimestamp) {
		this.endTimestamp = endTimestamp;
	}

}
