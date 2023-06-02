/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.util.GrNumeric;

/**
 * 顧客マイレージテーブルDTO
 * @author kyoya
 *
 */
@Bean(table="kokyaku_mileage")
public class KokyakuMileageDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -71041908657754900L;

	/**
	 * 顧客マイレージNo.
	 */
	private Integer kyaMileageNo;

	/**
	 * 顧客マイレージ名称
	 */
	private String kyaMileageName;

	/**
	 * 期間
	 */
	private Integer mileageTerm;

	/**
	 * 店舗グループNo.
	 */
	private Integer tenpoGroupNo;

	/**
	 * 優先度
	 */
	private Integer mileagePriority;

	/**
	 * 売上区分(1:施術 2:店販 3:両方)
	 */
	private String kmSalesKbn;

	/**
	 * 売上高開始
	 */
	private Integer kmSalesUriS;

	/**
	 * 売上高終了
	 */
	private Integer kmSalesUriE;

	/**
	 * 来店数開始
	 */
	private Integer kmComeCountS;

	/**
	 * 来店数終了
	 */
	private Integer kmComeCountE;

	/**
	 * 割引フラグ(true:割引する false:割引しない)
	 */
	private Boolean kmDiscountFlg;

	/**
	 * 円割引
	 */
	private Integer kmDiscountPrice;

	/**
	 * ％割引
	 */
	private Integer kmDiscountPercent;

	/**
	 * 付加ポイントフラグ(true:付与 false:付与しない)
	 */
	private Boolean kmPointFlg;

	/**
	 * 倍ポイント
	 */
	private Integer kmPointMulti;

	/**
	 * 固定ポイント
	 */
	private Integer kmPointFix;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

	/**
	 * 更新ユーザ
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
	 * 会社コード
	 */
	private Integer companyCd;

	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/

	/**
	 * 店舗名
	 */
	private String tenpoGroupName;

	/**
	 * 店舗グループ区分
	 */
	private String tenpoGroupKbn;

	/**
	 * マイレージ詳細リンク
	 */
	private String mileageLink;

	/**
	 * 顧客グループ
	 */
	private Integer[] kokyakuGroup;

	/**
	 * 顧客グループ名表示用
	 */
	private String kokyakuGroupNameDisp;

	/**
	 * 顧客グループが存在するか
	 */
	private boolean kokyakuGroupExists;


	/**
	 * 売上高開始（カンマ表示）
	 */
	public String getKmSalesUriSText() {
		return this.kmSalesUriS != null ? GrNumeric.convNumberFormat(this.kmSalesUriS.longValue()) : null;
	}

	/**
	 * 売上高終了（カンマ表示）
	 */
	public String getKmSalesUriEText() {
		return this.kmSalesUriE != null ? GrNumeric.convNumberFormat(this.kmSalesUriE.longValue()) : null;
	}

	/**
	 * 円割引（カンマ表示）
	 */
	public String getKmDiscountPriceText() {
		return this.kmDiscountPrice != null ? GrNumeric.convNumberFormat(this.kmDiscountPrice.longValue()) : null;
	}

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

	/**
	 * @return kyaMileageNo
	 */
	@Column("kya_mileage_no")
	public Integer getKyaMileageNo() {
		return kyaMileageNo;
	}

	/**
	 * @param kyaMileageNo セットする kyaMileageNo
	 */
	public void setKyaMileageNo(Integer kyaMileageNo) {
		this.kyaMileageNo = kyaMileageNo;
	}

	/**
	 * @return kyaMileageName
	 */
	@Column("kya_mileage_name")
	public String getKyaMileageName() {
		return kyaMileageName;
	}

	/**
	 * @param kyaMileageName セットする kyaMileageName
	 */
	public void setKyaMileageName(String kyaMileageName) {
		this.kyaMileageName = kyaMileageName;
	}

	/**
	 * @return mileageTerm
	 */
	@Column("mileage_term")
	public Integer getMileageTerm() {
		return mileageTerm;
	}

	/**
	 * @param mileageTerm セットする mileageTerm
	 */
	public void setMileageTerm(Integer mileageTerm) {
		this.mileageTerm = mileageTerm;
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
	 * @return mileagePriority
	 */
	@Column("mileage_priority")
	public Integer getMileagePriority() {
		return mileagePriority;
	}

	/**
	 * @param mileagePriority セットする mileagePriority
	 */
	public void setMileagePriority(Integer mileagePriority) {
		this.mileagePriority = mileagePriority;
	}

	/**
	 * @return kmSalesKbn
	 */
	@Column("km_sales_kbn")
	public String getKmSalesKbn() {
		return kmSalesKbn;
	}

	/**
	 * @param kmSalesKbn セットする kmSalesKbn
	 */
	public void setKmSalesKbn(String kmSalesKbn) {
		this.kmSalesKbn = kmSalesKbn;
	}

	/**
	 * @return kmSalesUriS
	 */
	@Column("km_sales_uri_s")
	public Integer getKmSalesUriS() {
		return kmSalesUriS;
	}

	/**
	 * @param kmSalesUriS セットする kmSalesUriS
	 */
	public void setKmSalesUriS(Integer kmSalesUriS) {
		this.kmSalesUriS = kmSalesUriS;
	}

	/**
	 * @return kmSalesUriE
	 */
	@Column("km_sales_uri_e")
	public Integer getKmSalesUriE() {
		return kmSalesUriE;
	}

	/**
	 * @param kmSalesUriE セットする kmSalesUriE
	 */
	public void setKmSalesUriE(Integer kmSalesUriE) {
		this.kmSalesUriE = kmSalesUriE;
	}

	/**
	 * @return kmComeCountS
	 */
	@Column("km_come_count_s")
	public Integer getKmComeCountS() {
		return kmComeCountS;
	}

	/**
	 * @param kmComeCountS セットする kmComeCountS
	 */
	public void setKmComeCountS(Integer kmComeCountS) {
		this.kmComeCountS = kmComeCountS;
	}

	/**
	 * @return kmComeCountE
	 */
	@Column("km_come_count_e")
	public Integer getKmComeCountE() {
		return kmComeCountE;
	}

	/**
	 * @param kmComeCountE セットする kmComeCountE
	 */
	public void setKmComeCountE(Integer kmComeCountE) {
		this.kmComeCountE = kmComeCountE;
	}

	/**
	 * @return kmDiscountFlg
	 */
	@Column("km_discount_flg")
	public Boolean getKmDiscountFlg() {
		return kmDiscountFlg;
	}

	/**
	 * @param kmDiscountFlg セットする kmDiscountFlg
	 */
	public void setKmDiscountFlg(Boolean kmDiscountFlg) {
		this.kmDiscountFlg = kmDiscountFlg;
	}

	/**
	 * @return kmDiscountPrice
	 */
	@Column("km_discount_price")
	public Integer getKmDiscountPrice() {
		return kmDiscountPrice;
	}

	/**
	 * @param kmDiscountPrice セットする kmDiscountPrice
	 */
	public void setKmDiscountPrice(Integer kmDiscountPrice) {
		this.kmDiscountPrice = kmDiscountPrice;
	}

	/**
	 * @return kmDiscountPercent
	 */
	@Column("km_discount_percent")
	public Integer getKmDiscountPercent() {
		return kmDiscountPercent;
	}

	/**
	 * @param kmDiscountPercent セットする kmDiscountPercent
	 */
	public void setKmDiscountPercent(Integer kmDiscountPercent) {
		this.kmDiscountPercent = kmDiscountPercent;
	}

	/**
	 * @return kmPointFlg
	 */
	@Column("km_point_flg")
	public Boolean getKmPointFlg() {
		return kmPointFlg;
	}

	/**
	 * @param kmPointFlg セットする kmPointFlg
	 */
	public void setKmPointFlg(Boolean kmPointFlg) {
		this.kmPointFlg = kmPointFlg;
	}

	/**
	 * @return kmPointMulti
	 */
	@Column("km_point_multi")
	public Integer getKmPointMulti() {
		return kmPointMulti;
	}

	/**
	 * @param kmPointMulti セットする kmPointMulti
	 */
	public void setKmPointMulti(Integer kmPointMulti) {
		this.kmPointMulti = kmPointMulti;
	}

	/**
	 * @return kmPointFix
	 */
	@Column("km_point_fix")
	public Integer getKmPointFix() {
		return kmPointFix;
	}

	/**
	 * @param kmPointFix セットする kmPointFix
	 */
	public void setKmPointFix(Integer kmPointFix) {
		this.kmPointFix = kmPointFix;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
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
	@Column("sync_kbn")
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
	 * @return tenpoGroupKbn
	 */
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}

	/**
	 * @param tenpoGroupKbn セットする tenpoGroupKbn
	 */
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
	}

	/**
	 * @return mileageLink
	 */
	public String getMileageLink() {
		return mileageLink;
	}

	/**
	 * @param mileageLink セットする mileageLink
	 */
	public void setMileageLink(String mileageLink) {
		this.mileageLink = mileageLink;
	}

	/**
	 * @return kokyakuGroup
	 */
	public Integer[] getKokyakuGroup() {
		return kokyakuGroup;
	}

	/**
	 * @param kokyakuGroup セットする kokyakuGroup
	 */
	public void setKokyakuGroup(Integer[] kokyakuGroup) {
		this.kokyakuGroup = kokyakuGroup;
	}

	/**
	 * @return kokyakuGroupNameDisp
	 */
	public String getKokyakuGroupNameDisp() {
		return kokyakuGroupNameDisp;
	}

	/**
	 * @param kokyakuGroupNameDisp セットする kokyakuGroupNameDisp
	 */
	public void setKokyakuGroupNameDisp(String kokyakuGroupNameDisp) {
		this.kokyakuGroupNameDisp = kokyakuGroupNameDisp;
	}

	/**
	 * @return kokyakuGroupExists
	 */
	public boolean isKokyakuGroupExists() {
		return kokyakuGroupExists;
	}

	/**
	 * @param kokyakuGroupExists セットする kokyakuGroupExists
	 */
	public void setKokyakuGroupExists(boolean kokyakuGroupExists) {
		this.kokyakuGroupExists = kokyakuGroupExists;
	}

}
