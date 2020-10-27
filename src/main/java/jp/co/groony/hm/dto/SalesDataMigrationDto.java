package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会計データ移行DTO
 * @author shirokawa
 */
@Bean(table="sales_data_migration")
public class SalesDataMigrationDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 会計データ移行コード
	 */
	private Integer sdmCd;

	/**
	 * 処理区分（未処理：0、処理済：1）
	 */
	private String sdmProcessKbn;

	/**
	 * 移行元店舗コード
	 */
	private Integer sdmFromOfficeCd;

	/**
	 * 移行元端末ID
	 */
	private String sdmFromTermId;

	/**
	 * 移行元レシート番号
	 */
	private Integer sdmFromSalesNo;

	/**
	 * 移行元顧客コード
	 */
	private Integer sdmFromKokyakuCd;

	/**
	 * 移行元顧客名
	 */
	private String sdmFromKyaName;

	/**
	 * 移行先顧客コード
	 */
	private Integer sdmToKokyakuCd;

	/**
	 * 移行先顧客名
	 */
	private String sdmToKyaName;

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
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return sdmCd
	 */
	@Column("sdm_cd")
	public Integer getSdmCd() {
		return sdmCd;
	}

	/**
	 * @param sdmCd セットする sdmCd
	 */
	public void setSdmCd(Integer sdmCd) {
		this.sdmCd = sdmCd;
	}

	/**
	 * @return sdmProcessKbn
	 */
	@Column("sdm_process_kbn")
	public String getSdmProcessKbn() {
		return sdmProcessKbn;
	}

	/**
	 * @param sdmProcessKbn セットする sdmProcessKbn
	 */
	public void setSdmProcessKbn(String sdmProcessKbn) {
		this.sdmProcessKbn = sdmProcessKbn;
	}

	/**
	 * @return sdmFromOfficeCd
	 */
	@Column("sdm_from_office_cd")
	public Integer getSdmFromOfficeCd() {
		return sdmFromOfficeCd;
	}

	/**
	 * @param sdmFromOfficeCd セットする sdmFromOfficeCd
	 */
	public void setSdmFromOfficeCd(Integer sdmFromOfficeCd) {
		this.sdmFromOfficeCd = sdmFromOfficeCd;
	}

	/**
	 * @return sdmFromTermId
	 */
	@Column("sdm_from_term_id")
	public String getSdmFromTermId() {
		return sdmFromTermId;
	}

	/**
	 * @param sdmFromTermId セットする sdmFromTermId
	 */
	public void setSdmFromTermId(String sdmFromTermId) {
		this.sdmFromTermId = sdmFromTermId;
	}

	/**
	 * @return sdmFromSalesNo
	 */
	@Column("sdm_from_sales_no")
	public Integer getSdmFromSalesNo() {
		return sdmFromSalesNo;
	}

	/**
	 * @param sdmFromSalesNo セットする sdmFromSalesNo
	 */
	public void setSdmFromSalesNo(Integer sdmFromSalesNo) {
		this.sdmFromSalesNo = sdmFromSalesNo;
	}

	/**
	 * @return sdmFromKokyakuCd
	 */
	@Column("sdm_from_kokyaku_cd")
	public Integer getSdmFromKokyakuCd() {
		return sdmFromKokyakuCd;
	}

	/**
	 * @param sdmFromKokyakuCd セットする sdmFromKokyakuCd
	 */
	public void setSdmFromKokyakuCd(Integer sdmFromKokyakuCd) {
		this.sdmFromKokyakuCd = sdmFromKokyakuCd;
	}

	/**
	 * @return sdmFromKyaName
	 */
	@Column("sdm_from_kya_name")
	public String getSdmFromKyaName() {
		return sdmFromKyaName;
	}

	/**
	 * @param sdmFromKyaName セットする sdmFromKyaName
	 */
	public void setSdmFromKyaName(String sdmFromKyaName) {
		this.sdmFromKyaName = sdmFromKyaName;
	}

	/**
	 * @return sdmToKokyakuCd
	 */
	@Column("sdm_to_kokyaku_cd")
	public Integer getSdmToKokyakuCd() {
		return sdmToKokyakuCd;
	}

	/**
	 * @param sdmToKokyakuCd セットする sdmToKokyakuCd
	 */
	public void setSdmToKokyakuCd(Integer sdmToKokyakuCd) {
		this.sdmToKokyakuCd = sdmToKokyakuCd;
	}

	/**
	 * @return sdmToKyaName
	 */
	@Column("sdm_to_kya_name")
	public String getSdmToKyaName() {
		return sdmToKyaName;
	}

	/**
	 * @param sdmToKyaName セットする sdmToKyaName
	 */
	public void setSdmToKyaName(String sdmToKyaName) {
		this.sdmToKyaName = sdmToKyaName;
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

}
