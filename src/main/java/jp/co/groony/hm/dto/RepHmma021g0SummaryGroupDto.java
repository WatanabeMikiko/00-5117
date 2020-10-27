/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店舗来店集計表－集計グループDTO
 * @author h.takahashi
 *
 */
@Bean(table="rep_hmma021g0_summary_group")
public class RepHmma021g0SummaryGroupDto implements Serializable {

	/**
	 * シリアルID
	 */
	private static final long serialVersionUID = -6003368747772110855L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * グループコード
	 */
	private Integer groupCd;
	/**
	 * グループ名
	 */
	private String groupName;
	/**
	 * 詳細区分(1:診療詳細、2:商品グループ)
	 */
	private String detailKbn;
	/**
	 * 並び順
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
	private Timestamp updDate;
	
	/**
	 * 集計グループマッピングリスト
	 */
	private List<RepHmma021g0SummaryGroupMappingDto> summaryGroupMappingItems;

	/**
	 * カラム数
	 */
	private Integer colSpan;

	/**
	 * 詳細区分名
	 */
	private String detailKbnName;

	/**
	 * 診療詳細区分
	 */
	private String medicalDetailKbn;

	/**
	 * 商品グループコード
	 */
	private String goodsGroup;
	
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
	 * @return groupName
	 */
	@Column("group_name")
	public String getGroupName() {
		return groupName;
	}

	/**
	 * @param groupName セットする groupName
	 */
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	/**
	 * @return detailKbn
	 */
	@Column("detail_kbn")
	public String getDetailKbn() {
		return detailKbn;
	}

	/**
	 * @param detailKbn セットする detailKbn
	 */
	public void setDetailKbn(String detailKbn) {
		this.detailKbn = detailKbn;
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
	 * @return summaryGroupMappingItems
	 */
	public List<RepHmma021g0SummaryGroupMappingDto> getSummaryGroupMappingItems() {
		return summaryGroupMappingItems;
	}

	/**
	 * @param summaryGroupMappingItems セットする summaryGroupMappingItems
	 */
	public void setSummaryGroupMappingItems(List<RepHmma021g0SummaryGroupMappingDto> summaryGroupMappingItems) {
		this.summaryGroupMappingItems = summaryGroupMappingItems;
	}

	/**
	 * @return colSpan
	 */
	public Integer getColSpan() {
		return colSpan;
	}

	/**
	 * @param colSpan セットする colSpan
	 */
	public void setColSpan(Integer colSpan) {
		this.colSpan = colSpan;
	}

	/**
	 * @return detailKbnName
	 */
	public String getDetailKbnName() {
		return detailKbnName;
	}

	/**
	 * @param detailKbnName セットする detailKbnName
	 */
	public void setDetailKbnName(String detailKbnName) {
		this.detailKbnName = detailKbnName;
	}

	/**
	 * @return medicalDetailKbn
	 */
	public String getMedicalDetailKbn() {
		return medicalDetailKbn;
	}

	/**
	 * @param medicalDetailKbn セットする medicalDetailKbn
	 */
	public void setMedicalDetailKbn(String medicalDetailKbn) {
		this.medicalDetailKbn = medicalDetailKbn;
	}

	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

}
