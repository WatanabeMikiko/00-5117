/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品部門DTO
 * @author hyamada
 *
 */
@Bean(table="goods_section")
public class GoodsSectionDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3096283083868311632L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 部門コード
	 */
	private Integer sectionCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 部門名
	 */
	private String sectionName;

	/**
	 * 略称名
	 */
	private String sectionNameShort;

	/**
	 * 表示順序
	 */
	private Integer dspOrder;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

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


	//DB以外

	/**
	 * 選択
	 */
	private boolean selectFlg;

	/**
	 * 追加
	 * スタッフと部門の紐付け
	 * DB登録、更新の判断で使用
	 */
	private boolean addFlg;

	/**
	 * 削除
	 * スタッフと部門の紐付け
	 * DB削除の判断で使用
	 */
	private boolean delFlg;


	public GoodsSectionDto clone() {

		GoodsSectionDto cloneDto = new GoodsSectionDto();

    	cloneDto.sectionCd = this.sectionCd;
    	cloneDto.companyCd = this.companyCd;
    	cloneDto.sectionName = this.sectionName;
    	cloneDto.sectionNameShort = this.sectionNameShort;
    	cloneDto.dspOrder = this.dspOrder;
    	cloneDto.syncKeyDate = this.syncKeyDate;
    	cloneDto.syncKbn = this.syncKbn;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.updDate = this.updDate;
    	cloneDto.selectFlg = this.selectFlg;
    	cloneDto.addFlg = this.addFlg;
    	cloneDto.delFlg = this.delFlg;

    	return cloneDto;
	}

	/**
	 * @return sectionCd
	 */
	@Column("section_cd")
	public Integer getSectionCd() {
		return sectionCd;
	}

	/**
	 * @param sectionCd セットする sectionCd
	 */
	public void setSectionCd(Integer sectionCd) {
		this.sectionCd = sectionCd;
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
	 * @return sectionName
	 */
	@Column("section_name")
	public String getSectionName() {
		return sectionName;
	}

	/**
	 * @param sectionName セットする sectionName
	 */
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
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
	 * @return syncKeyDate
	 */
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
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
	 * @return sectionNameShort
	 */
	public String getSectionNameShort() {
		return sectionNameShort;
	}

	/**
	 * @param sectionNameShort セットする sectionNameShort
	 */
	public void setSectionNameShort(String sectionNameShort) {
		this.sectionNameShort = sectionNameShort;
	}

	/**
	 * @return selectFlg
	 */
	public boolean isSelectFlg() {
		return selectFlg;
	}

	/**
	 * @param selectFlg セットする selectFlg
	 */
	public void setSelectFlg(boolean selectFlg) {
		this.selectFlg = selectFlg;
	}

	/**
	 * @return addFlg
	 */
	public boolean isAddFlg() {
		return addFlg;
	}

	/**
	 * @param addFlg セットする addFlg
	 */
	public void setAddFlg(boolean addFlg) {
		this.addFlg = addFlg;
	}

	/**
	 * @return delFlg
	 */
	public boolean isDelFlg() {
		return delFlg;
	}

	/**
	 * @param delFlg セットする delFlg
	 */
	public void setDelFlg(boolean delFlg) {
		this.delFlg = delFlg;
	}

}
