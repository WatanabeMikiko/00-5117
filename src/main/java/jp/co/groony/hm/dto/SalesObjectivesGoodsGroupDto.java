/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上目標（商品グループ単位）
 * @author fukuie
 */
@Bean(table="sales_objectives_goods_group")
public class SalesObjectivesGoodsGroupDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1714526791886389142L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 日付
	 */
	private Timestamp objectivesDate;

	/**
	 * 目標金額
	 */
	private Integer objectivesProceeds;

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
	 * 同期No
	 */
	private Integer syncNo;
	
	/**
	 * 更新フラグ
	 */
	private boolean updateFlg;
	
	/**
	 * 目標売上リスト(表示のみ)
	 */
	private Integer totalObjectivesProceeds;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return objectivesDate
	 */
	@Column("objectives_date")
	public Timestamp getObjectivesDate() {
		return objectivesDate;
	}

	/**
	 * @param objectivesDate 設定する objectivesDate
	 */
	public void setObjectivesDate(Timestamp objectivesDate) {
		this.objectivesDate = objectivesDate;
	}

	/**
	 * @return objectivesProceeds
	 */
	@Column("objectives_proceeds")
	public Integer getObjectivesProceeds() {
		return objectivesProceeds;
	}

	/**
	 * @param objectivesProceeds 設定する objectivesProceeds
	 */
	public void setObjectivesProceeds(Integer objectivesProceeds) {
		this.objectivesProceeds = objectivesProceeds;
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

	/**
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo 設定する syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return updateFlg
	 */
	public boolean isUpdateFlg() {
		return updateFlg;
	}

	/**
	 * @param updateFlg 設定する updateFlg
	 */
	public void setUpdateFlg(boolean updateFlg) {
		this.updateFlg = updateFlg;
	}

	/**
	 * @return totalObjectivesProcceds
	 */
	public Integer getTotalObjectivesProceeds() {
		return totalObjectivesProceeds;
	}

	/**
	 * @param totalObjectivesProcceds 設定する totalObjectivesProcceds
	 */
	public void setTotalObjectivesProceeds(Integer totalObjectivesProceeds) {
		this.totalObjectivesProceeds = totalObjectivesProceeds;
	}
	
	
	
	

}
