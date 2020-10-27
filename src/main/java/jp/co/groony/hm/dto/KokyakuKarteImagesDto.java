/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客カルテ画像DTO
 * @author h.yamada
 *
 */
@Bean(table="kokyaku_karte_images")
public class KokyakuKarteImagesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6614474336191701838L;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * カルテ番号
	 */
	private Integer krtImageNo;

	/**
	 * 画像名称
	 */
	private String imageName;

	/**
	 * ファイル名
	 */
	private String fileName;

	/**
	 * 表示順
	 */
	private Integer sortNo;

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
	private Timestamp updDate;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	//以下、DB項目以外

	/**
	 * 当社担当コード
	 */
	private String kyaTantouCd;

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
	 * @return krtImageNo
	 */
	@Column("krt_image_no")
	public Integer getKrtImageNo() {
		return krtImageNo;
	}

	/**
	 * @param krtImageNo セットする krtImageNo
	 */
	public void setKrtImageNo(Integer krtImageNo) {
		this.krtImageNo = krtImageNo;
	}

	/**
	 * @return imageName
	 */
	@Column("image_name")
	public String getImageName() {
		return imageName;
	}

	/**
	 * @param imageName セットする imageName
	 */
	public void setImageName(String imageName) {
		this.imageName = imageName;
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
	 * @return sortNo
	 */
	@Column("sort_no")
	public Integer getSortNo() {
		return sortNo;
	}

	/**
	 * @param sortNo セットする sortNo
	 */
	public void setSortNo(Integer sortNo) {
		this.sortNo = sortNo;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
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
	 * @return kyaTantouCd
	 */
	public String getKyaTantouCd() {
		return kyaTantouCd;
	}

	/**
	 * @param kyaTantouCd セットする kyaTantouCd
	 */
	public void setKyaTantouCd(String kyaTantouCd) {
		this.kyaTantouCd = kyaTantouCd;
	}

}
