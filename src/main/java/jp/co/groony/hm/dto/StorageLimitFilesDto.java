/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="storage_limit_files")
public class StorageLimitFilesDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 5023873510564131385L;
	/**
	 * ファイルパス
	 */
	private String filePath;
	/**
	 * ファイルサイズ(byte)
	 */
	private Long fileSize;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * ファイルの種類
	 */
	private String itemCd;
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
	 * 移動フラグ。ファイル一覧、バッチで別領域へ移動するときtrue
	 */
	private boolean moveFlg;

	//以下、DB項目以外

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 顧客区分
	 */
	private String kyaKbn;

	/**
	 * 顧客性別
	 */
	private String kyaSex;

	/**
	 * 主担当者
	 */
	private String salHaUserName;

	/**
	 * 主担当者性別
	 */
	private String salHaUserSex;

	/**
	 * アップロード先
	 */
	private String itemName;

	private boolean checkFlag;

	/**
	 * @return filePath
	 */
	@Column("file_path")
	public String getFilePath() {
		return filePath;
	}

	/**
	 * @param filePath セットする filePath
	 */
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	/**
	 * @return fileSize
	 */
	@Column("file_size")
	public Long getFileSize() {
		return fileSize;
	}

	/**
	 * @param fileSize セットする fileSize
	 */
	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return itemCd
	 */
	@Column("item_cd")
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd セットする itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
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
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return salHaUserName
	 */
	public String getSalHaUserName() {
		return salHaUserName;
	}

	/**
	 * @param salHaUserName セットする salHaUserName
	 */
	public void setSalHaUserName(String salHaUserName) {
		this.salHaUserName = salHaUserName;
	}

	/**
	 * @return itemName
	 */
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName セットする itemName
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	/**
	 * @return kyaKbn
	 */
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return kyaSex
	 */
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return salHaUserSex
	 */
	public String getSalHaUserSex() {
		return salHaUserSex;
	}

	/**
	 * @param salHaUserSex セットする salHaUserSex
	 */
	public void setSalHaUserSex(String salHaUserSex) {
		this.salHaUserSex = salHaUserSex;
	}

	/**
	 * @return checkFlag
	 */
	public boolean isCheckFlag() {
		return checkFlag;
	}

	/**
	 * @param checkFlag セットする checkFlag
	 */
	public void setCheckFlag(boolean checkFlag) {
		this.checkFlag = checkFlag;
	}

	/**
	 * @return moveFlg
	 */
	public boolean isMoveFlg() {
		return moveFlg;
	}

	/**
	 * @param moveFlg セットする moveFlg
	 */
	public void setMoveFlg(boolean moveFlg) {
		this.moveFlg = moveFlg;
	}

}
