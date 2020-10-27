/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 来店動機グループマッピングDTO
 * @author hyamada
 *
 */
@Bean(table="raiten_doki_group_mapping")
public class RaitenDokiGroupMappingDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 793424141444087181L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 汎用コード
	 */
	private String hanyouCd;

	/**
	 * アイテムコード
	 */
	private String itemCd;

	/**
	 * 来店動機グループコード
	 */
	private Integer raitenDokiGroupCd;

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
	private Timestamp updDate;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

	/**
	 * 来店動機名
	 */
	private String raitenDokiNm;

	/**
	 * 表示順
	 */
	private Integer dspOrder;

	/**
	 * 分類
	 */
	private String itemCategoryCd;

	/**
	 * 紹介元店舗コード
	 */
	private String introductionOfficeCd;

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
	 * @return hanyouCd
	 */
	@Column("hanyou_cd")
	public String getHanyouCd() {
		return hanyouCd;
	}

	/**
	 * @param hanyouCd セットする hanyouCd
	 */
	public void setHanyouCd(String hanyouCd) {
		this.hanyouCd = hanyouCd;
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
	 * @return raitenDokiGroupCd
	 */
	@Column("raiten_doki_group_cd")
	public Integer getRaitenDokiGroupCd() {
		return raitenDokiGroupCd;
	}

	/**
	 * @param raitenDokiGroupCd セットする raitenDokiGroupCd
	 */
	public void setRaitenDokiGroupCd(Integer raitenDokiGroupCd) {
		this.raitenDokiGroupCd = raitenDokiGroupCd;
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

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

	/**
	 * @return raitenDokiNm
	 */
	@Column("raiten_doki_nm")
	public String getRaitenDokiNm() {
		return raitenDokiNm;
	}

	/**
	 * @param raitenDokiNm セットする raitenDokiNm
	 */
	public void setRaitenDokiNm(String raitenDokiNm) {
		this.raitenDokiNm = raitenDokiNm;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return itemCategoryCd
	 */
	public String getItemCategoryCd() {
		return itemCategoryCd;
	}

	/**
	 * @param itemCategoryCd セットする itemCategoryCd
	 */
	public void setItemCategoryCd(String itemCategoryCd) {
		this.itemCategoryCd = itemCategoryCd;
	}

	/**
	 * @return introductionOfficeCd
	 */
	public String getIntroductionOfficeCd() {
		return introductionOfficeCd;
	}

	/**
	 * @param introductionOfficeCd セットする introductionOfficeCd
	 */
	public void setIntroductionOfficeCd(String introductionOfficeCd) {
		this.introductionOfficeCd = introductionOfficeCd;
	}
}
