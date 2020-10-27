/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="material")
public class MaterialDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -846462285716227878L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private Integer matMaterialCd;

	/**
	 * 
	 */
	private String matMaterialGroup;

	/**
	 * 
	 */
	private String matMaterialName;

	/**
	 * 
	 */
	private Integer matDispOrder;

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

	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	
	/**
	 * 原材料グループ名称
	 */
	private String matMaterialGroupName;

	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){
			
		//登録者
		if(null != regUser){
			this.regUser = regUser;	
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;	
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;	
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;	
		}
	}
	
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return matMaterialCd
	 */
	@Column("mat_material_cd")
	public Integer getMatMaterialCd() {
		return matMaterialCd;
	}

	/**
	 * @param matMaterialCd 設定する matMaterialCd
	 */
	public void setMatMaterialCd(Integer matMaterialCd) {
		this.matMaterialCd = matMaterialCd;
	}

	/**
	 * @return matMaterialGroup
	 */
	@Column("mat_material_group")
	public String getMatMaterialGroup() {
		return matMaterialGroup;
	}

	/**
	 * @param matMaterialGroup 設定する matMaterialGroup
	 */
	public void setMatMaterialGroup(String matMaterialGroup) {
		this.matMaterialGroup = matMaterialGroup;
	}

	/**
	 * @return matMaterialName
	 */
	@Column("mat_material_name")
	public String getMatMaterialName() {
		return matMaterialName;
	}

	/**
	 * @param matMaterialName 設定する matMaterialName
	 */
	public void setMatMaterialName(String matMaterialName) {
		this.matMaterialName = matMaterialName;
	}

	/**
	 * @return matDispOrder
	 */
	@Column("mat_disp_order")
	public Integer getMatDispOrder() {
		return matDispOrder;
	}

	/**
	 * @param matDispOrder 設定する matDispOrder
	 */
	public void setMatDispOrder(Integer matDispOrder) {
		this.matDispOrder = matDispOrder;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getMatMaterialGroupName() {
		return matMaterialGroupName;
	}

	public void setMatMaterialGroupName(String matMaterialGroupName) {
		this.matMaterialGroupName = matMaterialGroupName;
	}

}
