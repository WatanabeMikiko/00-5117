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
 * 特定機材利用商品テーブル
 *
 */
@Bean(table="goods_specific_equipment")
public class GoodsSpecificEquipmentDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 5033308577274678445L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 商品ID
	 */
	private String gdsGoodsId;
	/**
	 * 機材ID
	 */
	private Integer equipmentId;
	/**
	 * 機材連番
	 */
	private Integer gseSerialNumber;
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
	 * 表示順序
	 */
	private Integer dspOrder;

	/**
	 * コースチケット施術回数
	 */
	private Integer roundNo;
	
	/**
	 * 月間チケット取扱回数
	 */
	private Integer mmfgdRoundNo;

//以下DB以外の項目

	/**
	 * 機材名
	 */
	private String seEquipmentName;

	/**
	 * 機材名略称
	 */
	private String seEquipmentNameShort;

	/**
	 * コースチケット施術名
	 */
	private String ctdName;
	
	/**
	 * 毎月チケット施術名
	 */
	private String smmfgName;

	/**
	 * クローン
	 */
	public GoodsSpecificEquipmentDto clone() {

		GoodsSpecificEquipmentDto cloneDto = new GoodsSpecificEquipmentDto();

    	//会社コード
    	cloneDto.companyCd = this.companyCd;
    	//商品ID
    	cloneDto.gdsGoodsId = this.gdsGoodsId;
    	//機材ID
    	cloneDto.equipmentId = this.equipmentId;
    	//機材連番
    	cloneDto.gseSerialNumber = this.gseSerialNumber;
    	//登録ユーザ
    	cloneDto.regUser = this.regUser;
    	//登録日付
    	cloneDto.regDate = this.regDate;
    	//更新ユーザ
    	cloneDto.updUser = this.updUser;
    	//更新日付
    	cloneDto.timestamp = this.timestamp;
    	//機材名
    	cloneDto.seEquipmentName = this.seEquipmentName;
    	//機材名略称
    	cloneDto.seEquipmentNameShort = this.seEquipmentNameShort;
    	//表示順序
    	cloneDto.dspOrder = this.dspOrder;
    	//コースチケット施術回数
    	cloneDto.roundNo = this.roundNo;
    	//月会費回目
    	cloneDto.mmfgdRoundNo = this.mmfgdRoundNo;
    	//販売時施術名称
    	cloneDto.ctdName = this.ctdName;
    	//施術名称
    	cloneDto.smmfgName = this.smmfgName;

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
	 * @return gdsGoodsId
	 */
	@Column("gds_goods_id")
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	/**
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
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
	 * @return gseSerialNumber
	 */
	@Column("gse_serial_number")
	public Integer getGseSerialNumber() {
		return gseSerialNumber;
	}

	/**
	 * @param gseSerialNumber セットする gseSerialNumber
	 */
	public void setGseSerialNumber(Integer gseSerialNumber) {
		this.gseSerialNumber = gseSerialNumber;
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
	 * @return roundNo
	 */
	public Integer getRoundNo() {
		return roundNo;
	}


	/**
	 * @param roundNo セットする roundNo
	 */
	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}
	
	/**
	 * @return mmfgdRoundno
	 */
	public Integer getMmfgdRoundNo() {
		return mmfgdRoundNo;
	}


	/**
	 * @param mmfgdRoundno セットする mmfgdRoundno
	 */
	public void setMmfgdRoundNo(Integer mmfgdRoundNo) {
		this.mmfgdRoundNo = mmfgdRoundNo;
	}

	/**
	 * @return ctdName
	 */
	public String getCtdName() {
		return ctdName;
	}


	/**
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
	}
	
	/**
	 * @return SmmfgName
	 */
	public String getSmmfgName() {
		return smmfgName;
	}


	/**
	 * @param SmmfgName セットする SmmfgName
	 */
	public void setSmmfgName(String smmfgName) {
		this.smmfgName = smmfgName;
	}


	/**
	 * @return seEquipmentNameShort
	 */
	public String getSeEquipmentNameShort() {
		return seEquipmentNameShort;
	}


	/**
	 * @param seEquipmentNameShort セットする seEquipmentNameShort
	 */
	public void setSeEquipmentNameShort(String seEquipmentNameShort) {
		this.seEquipmentNameShort = seEquipmentNameShort;
	}

}
