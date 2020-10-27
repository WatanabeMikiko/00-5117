/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * LiveMembers お知らせ
 *
 * @author h.ikemoto
 *
 */
@Bean(table="reservation_oshirase")
public class ReservationOshiraseDto implements Serializable, Cloneable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2336278160006218832L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer reservationOshiraseId;
	/**
	 *
	 */
	private String roTitle;
	/**
	 *
	 */
	private String roText;
	/**
	 *
	 */
	private String roKoukaiKbn;
	/**
	 *
	 */
	private Timestamp roKoukaiDate;
	/**
	 *
	 */
	private Integer roToukouOfficeCd;
	/**
	 *
	 */
	private String roToukouOfficeName;
	/**
	 *
	 */
	private String roToukouUserId;
	/**
	 *
	 */
	private String roToukouUserName;
	/**
	 *
	 */
	private String roEyeCatchingImgUrl;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 * push通知のダイナミックタスクID
	 */
	private Integer pushDtaskId;

	/**
	 * 公開範囲区分（店舗:1、顧客:2）
	 */
	private String roRangeKbn;

//DB以外

	/**
	 * 投稿スタッフ 性別
	 */
	private String haUserSex;

	/**
	 * 状況 1:公開予定、2:公開済、3:非公開
	 */
	private String stateKbn;

	/**
	 * 削除フラグ
	 */
	private boolean delflg;

	/**
	 * 投稿者ごとのお知らせ件数
	 */
	private int oshiraseCnt;

	/**
	 * ステップメール番号
	 */
	private Integer stmgNo;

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
	 * @return reservationOshiraseId
	 */
	@Column("reservation_oshirase_id")
	public Integer getReservationOshiraseId() {
		return reservationOshiraseId;
	}

	/**
	 * @param reservationOshiraseId セットする reservationOshiraseId
	 */
	public void setReservationOshiraseId(Integer reservationOshiraseId) {
		this.reservationOshiraseId = reservationOshiraseId;
	}

	/**
	 * @return roTitle
	 */
	@Column("ro_title")
	public String getRoTitle() {
		return roTitle;
	}

	/**
	 * @param roTitle セットする roTitle
	 */
	public void setRoTitle(String roTitle) {
		this.roTitle = roTitle;
	}

	/**
	 * @return roText
	 */
	@Column("ro_text")
	public String getRoText() {
		return roText;
	}

	/**
	 * @param roText セットする roText
	 */
	public void setRoText(String roText) {
		this.roText = roText;
	}

	/**
	 * @return roKoukaiKbn
	 */
	@Column("ro_koukai_kbn")
	public String getRoKoukaiKbn() {
		return roKoukaiKbn;
	}

	/**
	 * @param roKoukaiKbn セットする roKoukaiKbn
	 */
	public void setRoKoukaiKbn(String roKoukaiKbn) {
		this.roKoukaiKbn = roKoukaiKbn;
	}

	/**
	 * @return roKoukaiDate
	 */
	@Column("ro_koukai_date")
	public Timestamp getRoKoukaiDate() {
		return roKoukaiDate;
	}

	/**
	 * @param roKoukaiDate セットする roKoukaiDate
	 */
	public void setRoKoukaiDate(Timestamp roKoukaiDate) {
		this.roKoukaiDate = roKoukaiDate;
	}

	/**
	 * @return roToukouOfficeCd
	 */
	@Column("ro_toukou_office_cd")
	public Integer getRoToukouOfficeCd() {
		return roToukouOfficeCd;
	}

	/**
	 * @param roToukouOfficeCd セットする roToukouOfficeCd
	 */
	public void setRoToukouOfficeCd(Integer roToukouOfficeCd) {
		this.roToukouOfficeCd = roToukouOfficeCd;
	}

	/**
	 * @return roToukouOfficeName
	 */
	@Column("ro_toukou_office_name")
	public String getRoToukouOfficeName() {
		return roToukouOfficeName;
	}

	/**
	 * @param roToukouOfficeName セットする roToukouOfficeName
	 */
	public void setRoToukouOfficeName(String roToukouOfficeName) {
		this.roToukouOfficeName = roToukouOfficeName;
	}

	/**
	 * @return roToukouUserId
	 */
	@Column("ro_toukou_user_id")
	public String getRoToukouUserId() {
		return roToukouUserId;
	}

	/**
	 * @param roToukouUserId セットする roToukouUserId
	 */
	public void setRoToukouUserId(String roToukouUserId) {
		this.roToukouUserId = roToukouUserId;
	}

	/**
	 * @return roToukouUserName
	 */
	@Column("ro_toukou_user_name")
	public String getRoToukouUserName() {
		return roToukouUserName;
	}

	/**
	 * @param roToukouUserName セットする roToukouUserName
	 */
	public void setRoToukouUserName(String roToukouUserName) {
		this.roToukouUserName = roToukouUserName;
	}

	/**
	 * @return roEyeCatchingImgUrl
	 */
	@Column("ro_eye_catching_img_url")
	public String getRoEyeCatchingImgUrl() {
		return roEyeCatchingImgUrl;
	}

	/**
	 * @param roEyeCatchingImgUrl セットする roEyeCatchingImgUrl
	 */
	public void setRoEyeCatchingImgUrl(String roEyeCatchingImgUrl) {
		this.roEyeCatchingImgUrl = roEyeCatchingImgUrl;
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

	/**
	 * @return haUserSex
	 */
	public String getHaUserSex() {
		return haUserSex;
	}

	/**
	 * @param haUserSex セットする haUserSex
	 */
	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	/**
	 * @return stateKbn
	 */
	public String getStateKbn() {
		return stateKbn;
	}

	/**
	 * @param stateKbn セットする stateKbn
	 */
	public void setStateKbn(String stateKbn) {
		this.stateKbn = stateKbn;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return oshiraseCnt
	 */
	public int getOshiraseCnt() {
		return oshiraseCnt;
	}

	/**
	 * @param oshiraseCnt セットする oshiraseCnt
	 */
	public void setOshiraseCnt(int oshiraseCnt) {
		this.oshiraseCnt = oshiraseCnt;
	}

	/**
	 * @return pushDtaskId
	 */
	public Integer getPushDtaskId() {
		return pushDtaskId;
	}

	/**
	 * @param pushDtaskId セットする pushDtaskId
	 */
	public void setPushDtaskId(Integer pushDtaskId) {
		this.pushDtaskId = pushDtaskId;
	}

	/**
	 * @return roRangeKbn
	 */
	@Column("ro_range_kbn")
	public String getRoRangeKbn() {
		return roRangeKbn;
	}

	/**
	 * @param roRangeKbn セットする roRangeKbn
	 */
	public void setRoRangeKbn(String roRangeKbn) {
		this.roRangeKbn = roRangeKbn;
	}

	/**
	 * @return stmgNo
	 */
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
	}

}
