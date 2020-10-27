/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="schedule_category")
public class ScheduleCategoryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6681057409122988882L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * カテゴリーコード
	 */
	private BigDecimal schCategoryCd;

	/**
	 * カテゴリー名
	 */
	private String schCategoryName;

	/**
	 * カテゴリー公開区分
	 */
	private String schCategoryOpenKbn;

	/**
	 * カテゴリーカラー
	 */
	private String schCategoryColor;

	/**
	 * カテゴリー区分
	 */
	private String schCategoryKbn;

	/**
	 * カテゴリー表示フラグ
	 */
	private boolean schCategoryDispFlg;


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
	 * 他人フラグ
	 */
	private boolean otherUserFlg;

	/*-----------------------------------*/
	/*-画面表示項目						-*/
	/*-----------------------------------*/
	/**
	 * 画面表示用(15文字)カテゴリー
	 */
	private String schCategoryNameLimitCut;
	/**
	 * 登録フラグ
	 */
	private boolean insertFlg;
	/**
	 * 他人のカテゴリー名
	 */
	private String schOtherCategoryName;
	/**
	 * 他人のカテゴリーコード
	 */
	private BigDecimal schOtherCategoryCd;

	/**
	 * 登録してあるフラグ
	 */
	private boolean originFlg;

	/**
	 * ユーザ名
	 * @author shimajiri;2010/10/04
	 */
	private String haUserName;
	/*-----------------------------------*/
	/*-メソッド							-*/
	/*-----------------------------------*/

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return schCategoryCd
	 */
	@Column("sch_category_cd")
	public BigDecimal getSchCategoryCd() {
		return schCategoryCd;
	}

	/**
	 * @param schCategoryCd 設定する schCategoryCd
	 */
	public void setSchCategoryCd(BigDecimal schCategoryCd) {
		this.schCategoryCd = schCategoryCd;
	}

	/**
	 * @return schCategoryName
	 */
	@Column("sch_category_name")
	public String getSchCategoryName() {
		return schCategoryName;
	}

	/**
	 * @param schCategoryName 設定する schCategoryName
	 */
	public void setSchCategoryName(String schCategoryName) {
		this.schCategoryName = schCategoryName;
	}

	/**
	 * @return schCategoryOpenKbn
	 */
	@Column("sch_category_open_kbn")
	public String getSchCategoryOpenKbn() {
		return schCategoryOpenKbn;
	}

	/**
	 * @param schCategoryOpenKbn 設定する schCategoryOpenKbn
	 */
	public void setSchCategoryOpenKbn(String schCategoryOpenKbn) {
		this.schCategoryOpenKbn = schCategoryOpenKbn;
	}

	/**
	 * @return schCategoryColor
	 */
	@Column("sch_category_color")
	public String getSchCategoryColor() {
		return schCategoryColor;
	}

	/**
	 * @param schCategoryColor 設定する schCategoryColor
	 */
	public void setSchCategoryColor(String schCategoryColor) {
		this.schCategoryColor = schCategoryColor;
	}

	/**
	 * @return schCategoryKbn
	 */
	@Column("sch_category_kbn")
	public String getSchCategoryKbn() {
		return schCategoryKbn;
	}

	/**
	 * @param schCategoryKbn 設定する schCategoryKbn
	 */
	public void setSchCategoryKbn(String schCategoryKbn) {
		this.schCategoryKbn = schCategoryKbn;
	}

	/**
	 * @return schCategoryDispFlg
	 */
	@Column("sch_category_disp_flg")
	public boolean isSchCategoryDispFlg() {
		return schCategoryDispFlg;
	}

	/**
	 * @param schCategoryDispFlg 設定する schCategoryDispFlg
	 */
	public void setSchCategoryDispFlg(boolean schCategoryDispFlg) {
		this.schCategoryDispFlg = schCategoryDispFlg;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @return otherUserFlg
	 */
	@Column("other_user_flg")
	public boolean isOtherUserFlg() {
		return otherUserFlg;
	}

	/**
	 * @param otherUserFlg 設定する otherUserFlg
	 */
	public void setOtherUserFlg(boolean otherUserFlg) {
		this.otherUserFlg = otherUserFlg;
	}
	/**
	 * @return otherFlg
	 */
	public boolean isInsertFlg() {
		return insertFlg;
	}

	/**
	 * @param otherFlg 設定する otherFlg
	 */
	public void setInsertFlg(boolean otherFlg) {
		this.insertFlg = otherFlg;
	}

	/**
	 * @return originFlg
	 */
	public boolean isOriginFlg() {
		return originFlg;
	}

	/**
	 * @param originFlg 設定する originFlg
	 */
	public void setOriginFlg(boolean originFlg) {
		this.originFlg = originFlg;
	}

	/**
	 * @return schCategoryNameLimitCut
	 */
	public String getSchCategoryNameLimitCut() {
		return schCategoryNameLimitCut;
	}

	/**
	 * @param schCategoryNameLimitCut 設定する schCategoryNameLimitCut
	 */
	public void setSchCategoryNameLimitCut(String schCategoryNameLimitCut) {
		this.schCategoryNameLimitCut = schCategoryNameLimitCut;
	}
	/**
	 * @return schOtherCategoryCd
	 */
	public BigDecimal getSchOtherCategoryCd() {
		return schOtherCategoryCd;
	}

	/**
	 * @param schOtherCategoryCd 設定する schOtherCategoryCd
	 */
	public void setSchOtherCategoryCd(BigDecimal schOtherCategoryCd) {
		this.schOtherCategoryCd = schOtherCategoryCd;
	}

	/**
	 * @return schOtherCategoryName
	 */
	public String getSchOtherCategoryName() {
		return schOtherCategoryName;
	}

	/**
	 * @param schOtherCategoryName 設定する schOtherCategoryName
	 */
	public void setSchOtherCategoryName(String schOtherCategoryName) {
		this.schOtherCategoryName = schOtherCategoryName;
	}

	/**
	 * @author shimajiri;2010/10/04
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @author shimajiri;2010/10/04
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}


}
