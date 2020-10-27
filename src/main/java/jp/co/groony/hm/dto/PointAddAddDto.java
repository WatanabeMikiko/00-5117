package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ポイント付与２
 * @author kakuta
 */
@Bean(table="point_add_add")
public class PointAddAddDto implements Serializable {
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7157226771972197318L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * ポイント付与No
	 */
	private Integer paaNo;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 会員番号
	 */
	private String kyaKaiinNo;
	/**
	 * 発生ポイント
	 */
	private Integer accrualPoint;
	/**
	 * 利用ポイント
	 */
	private Integer usePoint;
	/**
	 * 付与済みフラグ（True：付与済み、False:未付与）
	 */
	private Boolean addFlag;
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
	 * 代替売上店舗コード
	 */
	private Integer subSalOfficeCd;
	/**
	 * 代替売上端末ID
	 */
	private String subSalTermId;
	/**
	 * 代替レシート番号
	 */
	private Integer subSalesNo;

	/**
	 *「会員登録空メールバッチ」で登録されたらレコードでtrue 「新ポイント加算バッチ」では、このフラグがtrueなら売上の今回発生ポイントを付与ポイントとする
	 */
	private boolean kaiinMailRegisterFlg;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return paaNo
	 */
	@Column("paa_no")
	public Integer getPaaNo() {
		return paaNo;
	}

	/**
	 * @param paaNo セットする paaNo
	 */
	public void setPaaNo(Integer paaNo) {
		this.paaNo = paaNo;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaKaiinNo
	 */
	@Column("kya_kaiin_no")
	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	/**
	 * @param kyaKaiinNo セットする kyaKaiinNo
	 */
	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}

	/**
	 * @return accrualPoint
	 */
	@Column("accrual_point")
	public Integer getAccrualPoint() {
		return accrualPoint;
	}

	/**
	 * @param accrualPoint セットする accrualPoint
	 */
	public void setAccrualPoint(Integer accrualPoint) {
		this.accrualPoint = accrualPoint;
	}

	/**
	 * @return usePoint
	 */
	@Column("use_point")
	public Integer getUsePoint() {
		return usePoint;
	}

	/**
	 * @param usePoint セットする usePoint
	 */
	public void setUsePoint(Integer usePoint) {
		this.usePoint = usePoint;
	}

	/**
	 * @return addFlag
	 */
	@Column("add_flag")
	public Boolean getAddFlag() {
		return addFlag;
	}

	/**
	 * @param addFlag セットする addFlag
	 */
	public void setAddFlag(Boolean addFlag) {
		this.addFlag = addFlag;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @return subSalOfficeCd
	 */
	@Column("sub_sal_office_cd")
	public Integer getSubSalOfficeCd() {
		return subSalOfficeCd;
	}

	/**
	 * @param subSalOfficeCd セットする subSalOfficeCd
	 */
	public void setSubSalOfficeCd(Integer subSalOfficeCd) {
		this.subSalOfficeCd = subSalOfficeCd;
	}

	/**
	 * @return subSalTermId
	 */
	@Column("sub_sal_term_id")
	public String getSubSalTermId() {
		return subSalTermId;
	}

	/**
	 * @param subSalTermId セットする subSalTermId
	 */
	public void setSubSalTermId(String subSalTermId) {
		this.subSalTermId = subSalTermId;
	}

	/**
	 * @return subSalesNo
	 */
	@Column("sub_sales_no")
	public Integer getSubSalesNo() {
		return subSalesNo;
	}

	/**
	 * @param subSalesNo セットする subSalesNo
	 */
	public void setSubSalesNo(Integer subSalesNo) {
		this.subSalesNo = subSalesNo;
	}

	/**
	 * @return kaiinMailRegisterFlg
	 */
	public boolean isKaiinMailRegisterFlg() {
		return kaiinMailRegisterFlg;
	}

	/**
	 * @param kaiinMailRegisterFlg セットする kaiinMailRegisterFlg
	 */
	public void setKaiinMailRegisterFlg(boolean kaiinMailRegisterFlg) {
		this.kaiinMailRegisterFlg = kaiinMailRegisterFlg;
	}

}
