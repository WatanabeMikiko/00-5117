package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * リンクスイベントDto
 * @author k.sekihara
 *
 */
@Bean(table="rinx_event")
public class RinxEventDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2251110617426919263L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * イベントID
	 */
	private Integer eventId;
	/**
	 * イベントタイトル
	 */
	private String eventTitle;
	/**
	 * イベントバナー
	 */
	private String eventBanner;
	/**
	 * イベント開始日
	 */
	private Timestamp eventStartDate;
	/**
	 * イベント終了日
	 */
	private Timestamp eventEndDate;
	/**
	 * イベント概要
	 */
	private String eventOverview;
	/**
	 * コメント枠
	 */
	private String listComment;
	/**
	 * 一覧用バナー
	 */
	private String listBanner;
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
	private Timestamp timestamp;

	/**
	 * 対象データ（1:売上、2:アビリティ、3:新規売上、4:追加売上）
	 */
	private String targetDataKbn;

	/**
	 * 削除フラグ
	 */
	private boolean delflg;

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
	 * @return eventId
	 */
	@Column("event_id")
	public Integer getEventId() {
		return eventId;
	}

	/**
	 * @param eventId セットする eventId
	 */
	public void setEventId(Integer eventId) {
		this.eventId = eventId;
	}

	/**
	 * @return eventTitle
	 */
	@Column("event_title")
	public String getEventTitle() {
		return eventTitle;
	}

	/**
	 * @param eventTitle セットする eventTitle
	 */
	public void setEventTitle(String eventTitle) {
		this.eventTitle = eventTitle;
	}

	/**
	 * @return eventBanner
	 */
	@Column("event_banner")
	public String getEventBanner() {
		return eventBanner;
	}

	/**
	 * @param eventBanner セットする eventBanner
	 */
	public void setEventBanner(String eventBanner) {
		this.eventBanner = eventBanner;
	}

	/**
	 * @return eventStartDate
	 */
	@Column("event_start_date")
	public Timestamp getEventStartDate() {
		return eventStartDate;
	}

	/**
	 * @param eventStartDate セットする eventStartDate
	 */
	public void setEventStartDate(Timestamp eventStartDate) {
		this.eventStartDate = eventStartDate;
	}

	/**
	 * @return eventEndDate
	 */
	@Column("event_end_date")
	public Timestamp getEventEndDate() {
		return eventEndDate;
	}

	/**
	 * @param eventEndDate セットする eventEndDate
	 */
	public void setEventEndDate(Timestamp eventEndDate) {
		this.eventEndDate = eventEndDate;
	}

	/**
	 * @return eventOverview
	 */
	@Column("event_overview")
	public String getEventOverview() {
		return eventOverview;
	}

	/**
	 * @param eventOverview セットする eventOverview
	 */
	public void setEventOverview(String eventOverview) {
		this.eventOverview = eventOverview;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUserセットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDateセットする regDate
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
	 * @param updUserセットする updUser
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
	 * @param timestampセットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getTargetDataKbn() {
		return targetDataKbn;
	}

	public void setTargetDataKbn(String targetDataKbn) {
		this.targetDataKbn = targetDataKbn;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return listComment
	 */
	public String getListComment() {
		return listComment;
	}

	/**
	 * @param listComment セットする listComment
	 */
	public void setListComment(String listComment) {
		this.listComment = listComment;
	}

	/**
	 * @return listBanner
	 */
	public String getListBanner() {
		return listBanner;
	}

	/**
	 * @param listBanner セットする listBanner
	 */
	public void setListBanner(String listBanner) {
		this.listBanner = listBanner;
	}

}
