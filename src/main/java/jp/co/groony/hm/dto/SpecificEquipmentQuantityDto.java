/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 * 特定機材数量テーブル
 *
 */
@Bean(table="specific_equipment_quantity")
public class SpecificEquipmentQuantityDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8986532752230443092L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 機材ID
	 */
	private Integer equipmentId;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 店舗ごと機材数量
	 */
	private Integer seqEquipmentQuantity;
	/**
	 * 表示順序
	 */
	private Integer dspOrder;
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

//以下DB以外の項目

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 表示用店舗名
	 */
	private String ofNameDisp;

	/**
	 * 機材名
	 */
	private String seEquipmentName;

	/**
	 * 未使用し
	 */
	private boolean noUseFlg;

	/**
	 * クローン
	 */
	public SpecificEquipmentQuantityDto clone() {

		SpecificEquipmentQuantityDto cloneDto = new SpecificEquipmentQuantityDto();

    	//会社コード
    	cloneDto.companyCd = this.companyCd;
    	//機材ID
    	cloneDto.equipmentId = this.equipmentId;
    	//店舗コード
    	cloneDto.officeCd = this.officeCd;
    	//店舗ごと機材数量
    	cloneDto.seqEquipmentQuantity = this.seqEquipmentQuantity;
    	//表示順序
    	cloneDto.dspOrder = this.dspOrder;
    	//登録ユーザ
    	cloneDto.regUser = this.regUser;
    	//登録日付
    	cloneDto.regDate = this.regDate;
    	//更新ユーザ
    	cloneDto.updUser = this.updUser;
    	//更新日付
    	cloneDto.timestamp = this.timestamp;
    	//店舗名
    	cloneDto.ofName = this.ofName;
    	//表示用店舗名
    	cloneDto.ofNameDisp = this.ofNameDisp;

    	cloneDto.noUseFlg = this.noUseFlg;

    	return cloneDto;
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
	 * @return seqEquipmentQuantity
	 */
	@Column("seq_equipment_quantity")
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
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return seEquipmentName
	 */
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
	 * @return noUseFlg
	 */
	public boolean isNoUseFlg() {
		return noUseFlg;
	}

	/**
	 * @param noUseFlg セットする noUseFlg
	 */
	public void setNoUseFlg(boolean noUseFlg) {
		this.noUseFlg = noUseFlg;
	}

}
