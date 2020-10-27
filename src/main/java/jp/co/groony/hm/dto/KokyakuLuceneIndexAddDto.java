/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客luceneインデックス作成予定データ
 *
 * @author kakuta
 *
 */
@Bean(table="kokyaku_lucene_index_add")
public class KokyakuLuceneIndexAddDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2727717109717189257L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * インデックス更新区分（1:登録、2:削除）
	 */
	private String updKbn;
	/**
	 * 顧客格納ディレクトリ名
	 */
	private String storageFolderName;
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
	 * @return updKbn
	 */
	@Column("upd_kbn")
	public String getUpdKbn() {
		return updKbn;
	}

	/**
	 * @param updKbn セットする updKbn
	 */
	public void setUpdKbn(String updKbn) {
		this.updKbn = updKbn;
	}

	/**
	 * @return storageFolderName
	 */
	@Column("storage_folder_name")
	public String getStorageFolderName() {
		return storageFolderName;
	}

	/**
	 * @param storageFolderName セットする storageFolderName
	 */
	public void setStorageFolderName(String storageFolderName) {
		this.storageFolderName = storageFolderName;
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
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
