/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店舗来店動機
 * @author hyamada
 *
 */
@Bean(table="office_raiten_doki")
public class OfficeRaitenDokiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1145701795737309273L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 汎用コード
	 */
	private String hanyouCd;

	/**
	 * アイテムコード
	 */
	private String itemCd;

	/**
	 * 表示順
	 */
	private Integer dspOrder;

	/**
	 * 表示フラグ
	 */
	private Boolean dspFlag;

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
	 * 表示フラグ（文字列）リスト用
	 */
	private String dspKbn;

	/**
	 * 紹介フラグ(true:紹介、false:紹介以外)
	 */
	private boolean introductionFlag;

	/**
	 * 新患数表示フラグ(true:表示、false:非表示)
	 */
	private boolean newPatientDispFlag;

	/**
	 * 自賠責新規表示フラグ(true:表示、false:非表示)
	 */
	private boolean carInsuranceNewDispFlag;

	/**
	 * 保険来院経路表示フラグ(true:表示、false:非表示)
	 */
	private boolean insuranceRouteDispFlag;

	/**
	 * 自賠責来院経路表示フラグ(true:表示、false:非表示)
	 */
	private boolean carInsuranceRouteDispFlag;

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
	 * @return dspFlag
	 */
	@Column("dsp_flag")
	public Boolean getDspFlag() {
		return dspFlag;
	}

	/**
	 * @param dspFlag セットする dspFlag
	 */
	public void setDspFlag(Boolean dspFlag) {
		this.dspFlag = dspFlag;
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
	 * @return dspKbn
	 */
	@Column("dsp_kbn")
	public String getDspKbn() {
		return dspKbn;
	}

	/**
	 * @param dspKbn セットする dspKbn
	 */
	public void setDspKbn(String dspKbn) {
		this.dspKbn = dspKbn;
	}

	/**
	 * @return introductionFlag
	 */
	@Column("introduction_flag")
	public boolean isIntroductionFlag() {
		return introductionFlag;
	}

	/**
	 * @param introductionFlag セットする introductionFlag
	 */
	public void setIntroductionFlag(boolean introductionFlag) {
		this.introductionFlag = introductionFlag;
	}

	/**
	 * @return newPatientDispFlag
	 */
	@Column("new_patient_disp_flag")
	public boolean isNewPatientDispFlag() {
		return newPatientDispFlag;
	}

	/**
	 * @param newPatientDispFlag セットする newPatientDispFlag
	 */
	public void setNewPatientDispFlag(boolean newPatientDispFlag) {
		this.newPatientDispFlag = newPatientDispFlag;
	}

	/**
	 * @return carInsuranceNewDispFlag
	 */
	@Column("car_insurance_new_disp_flag")
	public boolean isCarInsuranceNewDispFlag() {
		return carInsuranceNewDispFlag;
	}

	/**
	 * @param carInsuranceNewDispFlag セットする carInsuranceNewDispFlag
	 */
	public void
	setCarInsuranceNewDispFlag(boolean carInsuranceNewDispFlag) {
		this.carInsuranceNewDispFlag = carInsuranceNewDispFlag;
	}

	/**
	 * @return insuranceRouteDispFlag
	 */
	@Column("insurance_route_disp_flag")
	public boolean isInsuranceRouteDispFlag() {
		return insuranceRouteDispFlag;
	}

	/**
	 * @param insuranceRouteDispFlag セットする insuranceRouteDispFlag
	 */
	public void setInsuranceRouteDispFlag(boolean insuranceRouteDispFlag) {
		this.insuranceRouteDispFlag = insuranceRouteDispFlag;
	}

	/**
	 * @return carInsuranceRouteDispFlag
	 */
	@Column("car_insurance_route_disp_flag")
	public boolean isCarInsuranceRouteDispFlag() {
		return carInsuranceRouteDispFlag;
	}

	/**
	 * @param carInsuranceRouteDispFlag セットする carInsuranceRouteDispFlag
	 */
	public void setCarInsuranceRouteDispFlag(boolean carInsuranceRouteDispFlag) {
		this.carInsuranceRouteDispFlag = carInsuranceRouteDispFlag;
	}

}
