package jp.co.groony.hm.dto;
import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 測定施術時間
 *
 */
@Bean(table="treatment_time")
public class TreatmentTimeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8277055883278466669L;
	/**
	 * 会社コード
	 */
    private Integer companyCd;
    /**
     * オフィスコード
     */
    private Integer officeCd;
    /**
     * 端末ID
     */
    private String termId;
    /**
     * 担当ID
     */
    private String haUserId;
    /**
     * 予約コード
     */
    private Integer reservationCd;
    /**
     * 予約明細コード
     */
    private Integer reservationDetailsCd;
    /**
     * 施術時間
     */
    private Timestamp treatmentTime;
    /**
     * 施術開始時間
     */
    private Timestamp treatmentStartTime;
    /**
     * タイマー実行フラグ
     */
    private boolean zikkouFlag;

    /**
     * 削除フラグ
     */
    private boolean deleteFlag;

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
     * 表示用施術時間
     * 非DB項目
     */
    private String dispTreatmentTime;

	/**
     * クローン
     */
    public TreatmentTimeDto clone(){

    	TreatmentTimeDto treatmentTimeDto = new TreatmentTimeDto();

        treatmentTimeDto.companyCd = this.companyCd;
        treatmentTimeDto.officeCd = this.officeCd;
        treatmentTimeDto.termId = this.termId;
        treatmentTimeDto.reservationCd = this.reservationCd;
        treatmentTimeDto.reservationDetailsCd = this.reservationDetailsCd;
        treatmentTimeDto.treatmentTime = this.treatmentTime;
        treatmentTimeDto.treatmentStartTime = this.treatmentStartTime;
        treatmentTimeDto.zikkouFlag = this.zikkouFlag;
        treatmentTimeDto.deleteFlag = this.deleteFlag;
        treatmentTimeDto.dispTreatmentTime = this.dispTreatmentTime;

        return treatmentTimeDto;
    }

	/**
	 * コンストラクタ
	 */
	public TreatmentTimeDto(){

    	this.companyCd = 0;             //会社コード
        this.officeCd = 0;              //オフィスコード
        this.termId = null;                 //端末ID
        this.haUserId = null;			//担当スタッフID
        this.reservationCd = 0;            //予約コード
        this.reservationDetailsCd = 0;     //予約明細コード
        this.zikkouFlag = false;			//タイマー実行フラグ
        this.deleteFlag = false;              //削除フラグ

	}

	@Column("company_cd")
    public Integer getCompanyCd() {
		return companyCd;
	}


	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}


	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("term_id")
	public String getTermId() {
		return termId;
	}


	public void setTermId(String termId) {
		this.termId = termId;
	}

	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	@Column("reservation_cd")
	public Integer getReservationCd() {
		return reservationCd;
	}


	public void setReservationCd(Integer reservationCd) {
		this.reservationCd = reservationCd;
	}

	@Column("reservation_details_cd")
	public Integer getReservationDetailsCd() {
		return reservationDetailsCd;
	}


	public void setReservationDetailsCd(Integer reservationDetailsCd) {
		this.reservationDetailsCd = reservationDetailsCd;
	}

	@Column("treatment_time")
    public Timestamp getTreatmentTime() {
		return treatmentTime;
	}


	public void setTreatmentTime(Timestamp treatmentTime) {
		this.treatmentTime = treatmentTime;
	}

	@Column("treatment_start_time")
    public Timestamp getTreatmentStartTime() {
		return treatmentStartTime;
	}


	public void setTreatmentStartTime(Timestamp treatmentStartTime) {
		this.treatmentStartTime = treatmentStartTime;
	}

	@Column("zikkou_flag")
	public boolean isZikkouFlag() {
		return zikkouFlag;
	}


	public void setZikkouFlag(boolean zikkouFlag) {
		this.zikkouFlag = zikkouFlag;
	}

	@Column("delete_flag")
	public boolean isDeleteFlag() {
		return deleteFlag;
	}


	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}


	public String getDispTreatmentTime() {
		return dispTreatmentTime;
	}


	public void setDispTreatmentTime(String dispTreatmentTime) {
		this.dispTreatmentTime = dispTreatmentTime;
	}



}