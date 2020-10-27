package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 施術間隔管理DTO
 * @author t.kitagawa
 */
@Bean(table="medical_interval_manage")
public class MedicalIntervalManageDto implements Serializable {
	/** serialVersionUID */
	private static final long serialVersionUID = -5618982880402075886L;

	/** 会社コード */
	private Integer companyCd;
	/** 会員番号 */
	private String kaiinNo;
	/** 商品ID */
	private String goodsId;
	/** 直近の施術日付 */
	private Date immediateMedicalDate;
	/** 最低施術間隔（日数） */
	private Integer medicalIntervalDays;
	/** 予約可能日付 */
	private Date reservatebleDate;
	/** 登録ユーザ */
	private String regUser;
	/** 登録日付 */
	private Timestamp regDate;
	/** 更新ユーザ */
	private String updUser;
	/** 更新日付 */
	private Timestamp updDate;
	/** 同期日時 */
	private Timestamp syncKeyDate;
	/** 同期区分 */
	private String syncKbn;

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
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}
	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}
	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}
	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}
	/**
	 * @return immediateMedicalDate
	 */
	@Column("immediate_medical_date")
	public Date getImmediateMedicalDate() {
		return immediateMedicalDate;
	}
	/**
	 * @param immediateMedicalDate セットする immediateMedicalDate
	 */
	public void setImmediateMedicalDate(Date immediateMedicalDate) {
		this.immediateMedicalDate = immediateMedicalDate;
	}
	/**
	 * @return medicalIntervalDays
	 */
	@Column("medical_interval_days")
	public Integer getMedicalIntervalDays() {
		return medicalIntervalDays;
	}
	/**
	 * @param medicalIntervalDays セットする medicalIntervalDays
	 */
	public void setMedicalIntervalDays(Integer medicalIntervalDays) {
		this.medicalIntervalDays = medicalIntervalDays;
	}
	/**
	 * @return reservatebleDate
	 */
	@Column("reservateble_date")
	public Date getReservatebleDate() {
		return reservatebleDate;
	}
	/**
	 * @param reservatebleDate セットする reservatebleDate
	 */
	public void setReservatebleDate(Date reservatebleDate) {
		this.reservatebleDate = reservatebleDate;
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
}
