/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 他社レセコン連携 CSV連携エラー
 * @author h.ikemoto
 *
 */
@Bean(table="rezept_link_csv_err")
public class RezeptLinkCsvErrDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1688087192754522371L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * エラーファイル名
	 */
	private String errorFileName;
	/**
	 * ファイル区分（1:レセコン→PK 初回連携、2:OCR（POSで起動）、3:OCR（レセコンで起動））
	 */
	private Integer fileKbn;
	/**
	 * 連携ID（CSVファイルの行で一意に振られる）
	 */
	private String linkId;
	/**
	 * エラー内容
	 */
	private String errMsg;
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
	 * link_idの枝番
	 */
	private Integer branchNumber;

	/**
	 * ファイル内の行番号
	 */
	private Integer rowNum;

	/**
	 * レセコン側患者識別コード（顧客取込時のみ使用）
	 */
	private String outsideRezeptKokyakuCd;

	/**
	 * 備考（顧客名、顧客コードなど）
	 */
	private String errMemo;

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
	 * @return fileKbn
	 */
	@Column("file_kbn")
	public Integer getFileKbn() {
		return fileKbn;
	}

	/**
	 * @param fileKbn セットする fileKbn
	 */
	public void setFileKbn(Integer fileKbn) {
		this.fileKbn = fileKbn;
	}

	/**
	 * @return linkId
	 */
	@Column("link_id")
	public String getLinkId() {
		return linkId;
	}

	/**
	 * @param linkId セットする linkId
	 */
	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}

	/**
	 * @return errMsg
	 */
	@Column("err_msg")
	public String getErrMsg() {
		return errMsg;
	}

	/**
	 * @param errMsg セットする errMsg
	 */
	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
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

	public Integer getBranchNumber() {
		return branchNumber;
	}

	public void setBranchNumber(Integer branchNumber) {
		this.branchNumber = branchNumber;
	}

	public Integer getRowNum() {
		return rowNum;
	}

	public void setRowNum(Integer rowNum) {
		this.rowNum = rowNum;
	}

	public String getOutsideRezeptKokyakuCd() {
		return outsideRezeptKokyakuCd;
	}

	public void setOutsideRezeptKokyakuCd(String outsideRezeptKokyakuCd) {
		this.outsideRezeptKokyakuCd = outsideRezeptKokyakuCd;
	}

	public String getErrMemo() {
		return errMemo;
	}

	public void setErrMemo(String errMemo) {
		this.errMemo = errMemo;
	}

}
