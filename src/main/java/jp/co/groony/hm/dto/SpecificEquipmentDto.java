/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 * 特定機材テーブル
 *
 */
@Bean(table="specific_equipment")
public class SpecificEquipmentDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5377288002689662723L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 機材ID
	 */
	private Integer equipmentId;
	/**
	 * 機材名
	 */
	private String seEquipmentName;
	/**
	 * 機材名フリガナ
	 */
	private String seEquipmentNameFurigana;
	/**
	 * 機材名略称
	 */
	private String seEquipmentNameShort;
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
	 * 頭文字
	 */
	private String seEquipmentNameKashira;



//以下DB以外の項目

	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 店舗ごと機材数量
	 */
	private Integer seqEquipmentQuantity;

	/**
	 * 予約特定機材
	 */
	private List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;

	/**
	 * 予約表示行数
	 */
	private Integer rsvDspLines;

	/**
	 * 予約特定機材を1件追加する
	 * @param reservationDto
	 */
	public void addReservationSpecificEquipmentDto(ReservationSpecificEquipmentDto reservationSpecificEquipmentDto){
		if(this.reservationSpecificEquipmentDtoItems == null)this.reservationSpecificEquipmentDtoItems = new ArrayList<ReservationSpecificEquipmentDto>();
		this.reservationSpecificEquipmentDtoItems.add(reservationSpecificEquipmentDto);
	}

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
	 * @return equipmentId
	 */
	@Column("equipment_id")
	public Integer getEquipmentId() {
		return equipmentId;
	}

	/**
	 * @param equipmentId セットする equipmentId
	 */
	public void setEquipmentId(Integer equipmentId) {
		this.equipmentId = equipmentId;
	}

	/**
	 * @return seEquipmentName
	 */
	@Column("se_equipment_name")
	public String getSeEquipmentName() {
		return seEquipmentName;
	}

	/**
	 * @param seEquipmentName セットする seEquipmentName
	 */
	public void setSeEquipmentName(String seEquipmentName) {
		this.seEquipmentName = seEquipmentName;
	}

	/**
	 * @return seEquipmentNameFurigana
	 */
	@Column("se_equipment_name_furigana")
	public String getSeEquipmentNameFurigana() {
		return seEquipmentNameFurigana;
	}

	/**
	 * @param seEquipmentNameFurigana セットする seEquipmentNameFurigana
	 */
	public void setSeEquipmentNameFurigana(String seEquipmentNameFurigana) {
		this.seEquipmentNameFurigana = seEquipmentNameFurigana;
	}

	/**
	 * @return seEquipmentNameShort
	 */
	@Column("se_equipment_name_short")
	public String getSeEquipmentNameShort() {
		return seEquipmentNameShort;
	}

	/**
	 * @param seEquipmentNameShort セットする seEquipmentNameShort
	 */
	public void setSeEquipmentNameShort(String seEquipmentNameShort) {
		this.seEquipmentNameShort = seEquipmentNameShort;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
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
	 * @return seEquipmentNameKashira
	 */
	@Column("se_equipment_name_kashira")
	public String getSeEquipmentNameKashira() {
		return seEquipmentNameKashira;
	}

	/**
	 * @param seEquipmentNameKashira セットする seEquipmentNameKashira
	 */
	public void setSeEquipmentNameKashira(String seEquipmentNameKashira) {
		this.seEquipmentNameKashira = seEquipmentNameKashira;
	}

	/**
	 * @return reservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoItems() {
		return reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param reservationSpecificEquipmentDtoItems セットする reservationSpecificEquipmentDtoItems
	 */
	public void setReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems) {
		this.reservationSpecificEquipmentDtoItems = reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @return seqEquipmentQuantity
	 */
	public Integer getSeqEquipmentQuantity() {
		return seqEquipmentQuantity;
	}

	/**
	 * @param seqEquipmentQuantity セットする seqEquipmentQuantity
	 */
	public void setSeqEquipmentQuantity(Integer seqEquipmentQuantity) {
		this.seqEquipmentQuantity = seqEquipmentQuantity;
	}

	/**
	 * @return rsvDspLines
	 */
	public Integer getRsvDspLines() {
		return rsvDspLines;
	}

	/**
	 * @param rsvDspLines セットする rsvDspLines
	 */
	public void setRsvDspLines(Integer rsvDspLines) {
		this.rsvDspLines = rsvDspLines;
	}

}
