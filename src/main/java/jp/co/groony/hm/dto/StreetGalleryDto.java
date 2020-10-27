package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 街角ギャラリーDto
 * @author k.sekihara
 *
 */
@Bean(table = "street_gallery")
public class StreetGalleryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3830681032619933497L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 投稿ID
	 */
	private Integer galleryId;
	/**
	 * 街角ID
	 */
	private Integer streetId;
	/**
	 * インタビュイー
	 */
	private String interviewee;
	/**
	 * ギャラリータイトル
	 */
	private String galleryTitle;
	/**
	 * ギャラリー本文
	 */
	private String galleryBody;
	/**
	 * 公開開始日
	 */
	private Date releaseStart;
	/**
	 * 公開終了日
	 */
	private Date releaseEnd;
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
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return galleryId
	 */
	@Column("gallery_id")
	public Integer getGalleryId() {
		return galleryId;
	}

	/**
	 *galleryId セットする galleryId
	 */
	public void setGalleryId(Integer galleryId) {
		this.galleryId = galleryId;
	}

	/**
	 * @return streetId
	 */
	@Column("street_id")
	public Integer getStreetId() {
		return streetId;
	}

	/**
	 * @param streetId セットする streetId
	 */
	public void setStreetId(Integer streetId) {
		this.streetId = streetId;
	}

	/**
	 * @return interviewee
	 */
	@Column("interviewee")
	public String getInterviewee() {
		return interviewee;
	}

	/**
	 *interviewee セットする interviewee
	 */
	public void setInterviewee(String interviewee) {
		this.interviewee = interviewee;
	}

	/**
	 * @return galleryTitle
	 */
	@Column("gallery_title")
	public String getGalleryTitle() {
		return galleryTitle;
	}

	/**
	 *galleryTitle セットする galleryTitle
	 */
	public void setGalleryTitle(String galleryTitle) {
		this.galleryTitle = galleryTitle;
	}

	/**
	 * @return galleryBody
	 */
	@Column("gallery_body")
	public String getGalleryBody() {
		return galleryBody;
	}

	/**
	 *galleryBody セットする galleryBody
	 */
	public void setGalleryBody(String galleryBody) {
		this.galleryBody = galleryBody;
	}

	/**
	 * @return releaseStart
	 */
	@Column("release_start")
	public Date getReleaseStart() {
		return releaseStart;
	}

	/**
	 *releaseStart セットする releaseStart
	 */
	public void setReleaseStart(Date releaseStart) {
		this.releaseStart = releaseStart;
	}

	/**
	 * @return releaseEnd
	 */
	@Column("release_end")
	public Date getReleaseEnd() {
		return releaseEnd;
	}

	/**
	 *releaseEnd セットする releaseEnd
	 */
	public void setReleaseEnd(Date releaseEnd) {
		this.releaseEnd = releaseEnd;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDateセットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
