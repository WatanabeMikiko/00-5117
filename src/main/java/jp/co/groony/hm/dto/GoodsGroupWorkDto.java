/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 業務商品グループDTO
 * @author shirokawa
 */
@Bean(table="goods_group_work")
public class GoodsGroupWorkDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6691849283189671860L;
	
	//DB項目
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 業務商品グループ
	 */
	private String goodsGroupWork;
	/**
	 * 店舗グループ
	 */
	private Integer tenpoGroupNo;
	/**
	 * 業務商品グループ名
	 */
	private String goodsGroupWorkName;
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
	
	//表示・制御用項目
	/**
	 * 編集可否フラグ
	 */
	private boolean editFlg;
	/**
	 * 店舗グループ名
	 */
	private String tenpoGroupName;
	/**
	 * 表示用店舗グループ名
	 */
	private String tenpoGroupNameDisp;
	/**
	 * 店舗グループ(比較用)
	 */
	private Integer tenpoGroupNoTemp;
	
	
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
	 * @return goodsGroupWork
	 */
	@Column("goods_group_work")
	public String getGoodsGroupWork() {
		return goodsGroupWork;
	}

	/**
	 * @param goodsGroupWork セットする goodsGroupWork
	 */
	public void setGoodsGroupWork(String goodsGroupWork) {
		this.goodsGroupWork = goodsGroupWork;
	}

	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return goodsGroupWorkName
	 */
	@Column("goods_group_work_name")
	public String getGoodsGroupWorkName() {
		return goodsGroupWorkName;
	}

	/**
	 * @param goodsGroupWorkName セットする goodsGroupWorkName
	 */
	public void setGoodsGroupWorkName(String goodsGroupWorkName) {
		this.goodsGroupWorkName = goodsGroupWorkName;
	}

	/**
	 * @return dspOrder
	 */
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
	 * @return editFlg
	 */
	public boolean isEditFlg() {
		return editFlg;
	}

	/**
	 * @param editFlg セットする editFlg
	 */
	public void setEditFlg(boolean editFlg) {
		this.editFlg = editFlg;
	}

	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName セットする tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp セットする tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return tenpoGroupNoTemp
	 */
	public Integer getTenpoGroupNoTemp() {
		return tenpoGroupNoTemp;
	}

	/**
	 * @param tenpoGroupNoTemp セットする tenpoGroupNoTemp
	 */
	public void setTenpoGroupNoTemp(Integer tenpoGroupNoTemp) {
		this.tenpoGroupNoTemp = tenpoGroupNoTemp;
	}

}
