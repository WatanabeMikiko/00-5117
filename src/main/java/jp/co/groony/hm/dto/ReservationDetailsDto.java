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
 * 予約詳細Dto
 * @author shirokawa
 *
 */
@Bean(table="reservation_details")
public class ReservationDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2729902287568217190L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 予約コード
	 */
	private Long reservationCd;

	/**
	 * 予約明細コード
	 */
	private Long reservationDetailsCd;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品ID
	 */
	private String goodsId;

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
	 * 削除フラグ
	 */
	private boolean deleteFlag;

	/**
	 * 予約時商品金額(税込)
	 */
	private Integer reservationGoodsPrice;

	/**
	 * 予約時商品担当者ID
	 */
	private String reservationGoodsTantouId;

	/**
	 * 予約時商品担当者名
	 */
	private String reservationGoodsTantouName;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	private boolean reservationPriceInputFlg;

	/**
	 * その他商品番号
	 */
	private Integer reservationOtherGoodsNo;

	/**
	 * 数量
	 */
	private Integer reservationGoodsAmount;

	/**
	 * 商品工程リスト
	 */
	private List<ProcessDetailsDto> processDetailsDtoItems;


	//拡張項目
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 商品略称
	 */
	private String abbreviateGoodsName;

	/**
	 * 工程の担当者が一人でも設定されていればtrue
     * DBの項目ではない
	 */
	private boolean existsProcessTantouFlg;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 施術目安時間調整
	 */
	private Integer adjustmentTime;

/*----------------------------------------------*/
/* DB項目以外									*/
/*----------------------------------------------*/

	/**
	 * 予約特定機材リスト
	 */
	private List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;

	/**
	 * 予約特定機材リスト バックアップ（設定画面の戻る用）
	 */
	private List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems;

	/**
	 * 施術時間Dto
	 */
	private TreatmentTimeDto treatmentTimeDto;

    /**
     * 表示用施術時間
     * 非DB項目
     */
	private String dispTreatmentTime;

	/**
	 * 予約時商品金額(総額表示)
	 */
	private Integer reservationGoodsPriceIncludeTax;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId 設定する termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd 設定する reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return reservationDetailsCd
	 */
	@Column("reservation_details_cd")
	public Long getReservationDetailsCd() {
		return reservationDetailsCd;
	}

	/**
	 * @param reservationDetailsCd 設定する reservationDetailsCd
	 */
	public void setReservationDetailsCd(Long reservationDetailsCd) {
		this.reservationDetailsCd = reservationDetailsCd;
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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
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
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName 設定する goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return abbreviateGoodsName
	 */
	@Column("gds_abbreviate_goods_name")
	public String getAbbreviateGoodsName() {
		return abbreviateGoodsName;
	}

	/**
	 * @param abbreviateGoodsName セットする abbreviateGoodsName
	 */
	public void setAbbreviateGoodsName(String abbreviateGoodsName) {
		this.abbreviateGoodsName = abbreviateGoodsName;
	}

	/**
	 * @return reservationGoodsPrice
	 */
	public Integer getReservationGoodsPrice() {
		return reservationGoodsPrice;
	}

	/**
	 * @param reservationGoodsPrice セットする reservationGoodsPrice
	 */
	public void setReservationGoodsPrice(Integer reservationGoodsPrice) {
		this.reservationGoodsPrice = reservationGoodsPrice;
	}

	/**
	 * @return reservationGoodsTantouId
	 */
	public String getReservationGoodsTantouId() {
		return reservationGoodsTantouId;
	}

	/**
	 * @param reservationGoodsTantouId セットする reservationGoodsTantouId
	 */
	public void setReservationGoodsTantouId(String reservationGoodsTantouId) {
		this.reservationGoodsTantouId = reservationGoodsTantouId;
	}

	/**
	 * @return reservationGoodsTantouName
	 */
	public String getReservationGoodsTantouName() {
		return reservationGoodsTantouName;
	}

	/**
	 * @param reservationGoodsTantouName セットする reservationGoodsTantouName
	 */
	public void setReservationGoodsTantouName(String reservationGoodsTantouName) {
		this.reservationGoodsTantouName = reservationGoodsTantouName;
	}

	/**
	 * @return reservationPriceInputFlg
	 */
	public boolean isReservationPriceInputFlg() {
		return reservationPriceInputFlg;
	}

	/**
	 * @param reservationPriceInputFlg セットする reservationPriceInputFlg
	 */
	public void setReservationPriceInputFlg(boolean reservationPriceInputFlg) {
		this.reservationPriceInputFlg = reservationPriceInputFlg;
	}

	/**
	 * @return reservationOtherGoodsNo
	 */
	public Integer getReservationOtherGoodsNo() {
		return reservationOtherGoodsNo;
	}

	/**
	 * @param reservationOtherGoodsNo セットする reservationOtherGoodsNo
	 */
	public void setReservationOtherGoodsNo(Integer reservationOtherGoodsNo) {
		this.reservationOtherGoodsNo = reservationOtherGoodsNo;
	}

	/**
	 * @return reservationGoodsAmount
	 */
	public Integer getReservationGoodsAmount() {
		return reservationGoodsAmount;
	}

	/**
	 * @param reservationGoodsAmount セットする reservationGoodsAmount
	 */
	public void setReservationGoodsAmount(Integer reservationGoodsAmount) {
		this.reservationGoodsAmount = reservationGoodsAmount;
	}

	/**
	 * @return processDetailsDtoItems
	 */
	public List<ProcessDetailsDto> getProcessDetailsDtoItems() {
		return processDetailsDtoItems;
	}

	/**
	 * @param processDetailsDtoItems セットする processDetailsDtoItems
	 */
	public void setProcessDetailsDtoItems(
			List<ProcessDetailsDto> processDetailsDtoItems) {
		this.processDetailsDtoItems = processDetailsDtoItems;
	}

	/**
	 * @return existsProcessTantouFlg
	 */
	public boolean isExistsProcessTantouFlg() {
		return existsProcessTantouFlg;
	}

	/**
	 * @param existsProcessTantouFlg セットする existsProcessTantouFlg
	 */
	public void setExistsProcessTantouFlg(boolean existsProcessTantouFlg) {
		this.existsProcessTantouFlg = existsProcessTantouFlg;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public boolean isDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/**
	 * @return workingHours
	 */
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
	}

	/**
	 * @return adjustmentTime
	 */
	public Integer getAdjustmentTime() {
		return adjustmentTime;
	}

	/**
	 * @param adjustmentTime セットする adjustmentTime
	 */
	public void setAdjustmentTime(Integer adjustmentTime) {
		this.adjustmentTime = adjustmentTime;
	}

	/**
	 * @return reservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoItems() {
		return reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param reservationSpecificEquipmentDtoItems セットする reservationSpecificEquipmentDtoItems
	 */
	public void setReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems) {
		this.reservationSpecificEquipmentDtoItems = reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @return backReservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getBackReservationSpecificEquipmentDtoItems() {
		return backReservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param backReservationSpecificEquipmentDtoItems セットする backReservationSpecificEquipmentDtoItems
	 */
	public void setBackReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems) {
		this.backReservationSpecificEquipmentDtoItems = backReservationSpecificEquipmentDtoItems;
	}

	/**
	 *
	 * @return treatmentTimeDto
	 */
	public TreatmentTimeDto getTreatmentTimeDto() {
		return treatmentTimeDto;
	}

	/**
	 * treatmentTimeDto セットする treatmentTimeDto
	 * @param treatmentTimeDto
	 */
	public void setTreatmentTimeDto(TreatmentTimeDto treatmentTimeDto) {
		this.treatmentTimeDto = treatmentTimeDto;
	}
	/**
	 *
	 * @return dispTreatmentTime
	 */
	public String getDispTreatmentTime() {
		return dispTreatmentTime;
	}

	/**
	 * dispTreatmentTime セットする dispTreatmentTime
	 * @param dispTreatmentTime
	 */
	public void setDispTreatmentTime(String dispTreatmentTime) {
		this.dispTreatmentTime = dispTreatmentTime;
	}
	/**
	 * reservationGoodsPriceIncludeTax セットする reservationGoodsPriceIncludeTax
	 * @return
	 */
	public Integer getReservationGoodsPriceIncludeTax() {
		return reservationGoodsPriceIncludeTax;
	}
	/**
	 *
	 * @param reservationGoodsPriceIncludeTax
	 */
	public void setReservationGoodsPriceIncludeTax(Integer reservationGoodsPriceIncludeTax) {
		this.reservationGoodsPriceIncludeTax = reservationGoodsPriceIncludeTax;
	}


}
