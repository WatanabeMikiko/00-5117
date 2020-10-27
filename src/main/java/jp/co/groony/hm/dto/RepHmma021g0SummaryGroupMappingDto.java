/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店舗来店集計表－集計グループマッピングDTO
 * @author h.takahashi
 *
 */
@Bean(table="rep_hmma021g0_summary_group_mapping")
public class RepHmma021g0SummaryGroupMappingDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * グループコード
	 */
	private Integer groupCd;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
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
	private Timestamp updDate;
	/**
	 * マッピングフラグ
	 */
	private boolean mappingFlg;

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
	 * @return groupCd
	 */
	@Column("group_cd")
	public Integer getGroupCd() {
		return groupCd;
	}

	/**
	 * @param groupCd セットする groupCd
	 */
	public void setGroupCd(Integer groupCd) {
		this.groupCd = groupCd;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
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
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return mappingFlg
	 */
	public boolean getMappingFlg() {
		return mappingFlg;
	}

	/**
	 * @param mappingFlg セットする mappingFlg
	 */
	public void setMappingFlg(boolean mappingFlg) {
		this.mappingFlg = mappingFlg;
	}

}
