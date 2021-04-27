/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Column;

/**
 * カルテ画像DTO
 */
public class KarteImgDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1028006949823311680L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	/**
	 * 画像
	 */
	private String imagePath;
	/**
	 * 画像 Live Members表示フラグ
	 */
	private boolean imageLiveMembersDispFlag;
	/**
	 * 画像No
	 */
	private int imageNo;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return imagePath
	 */
	public String getImagePath() {
		return imagePath;
	}

	/**
	 * @param imagePath セットする imagePath1
	 */
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	/**
	 * @return imageLiveMembersDispFlag
	 */
	public boolean isImageLiveMembersDispFlag() {
		return imageLiveMembersDispFlag;
	}

	/**
	 * @param imageLiveMembersDispFlag セットする imageLiveMembersDispFlag
	 */
	public void setImageLiveMembersDispFlag(boolean imageLiveMembersDispFlag) {
		this.imageLiveMembersDispFlag = imageLiveMembersDispFlag;
	}

	/**
	 * @return imageNo
	 */
	public int getImageNo() {
		return imageNo;
	}

	/**
	 * @param imageNo セットする imageNo
	 */
	public void setImageNo(int imageNo) {
		this.imageNo = imageNo;
	}
}
