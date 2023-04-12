/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;

/**
 * 予約詳細
 *
 * @author kakuta
 *
 */
public class Hmmk01005Page extends Hmmk010Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 予約キャンセル締切期限
	 */
	@PageScope
	public Integer cancelLimitTimeHour;

	/**
	 * 予約キャンセル締切 予約年月日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp cancelLimitReservationDate;

	/**
	 * 予約キャンセル締切 曜日
	 */
	@PageScope
	public String cancelLimitReservationDateWeek;

	/**
	 * 予約キャンセル締切 時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp cancelLimitReservationTime;

	/**
	 * 予約キャンセル締切フラグ
	 */
	@PageScope
	public boolean cancelLimitOver;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	@PageScope
	public Boolean kaiinPageReservationFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01005Logic hmmk01005Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//livemembersの設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01005Logic.getReservationTextManagementDto(reservationDto.getCompanyCd(), reservationDto.getOfficeCd());

		//施術目安時間、料金の表示設定
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		this.JudgmentCustomizeCompany();

		//店舗名
		if (this.officeName == null) this.officeName = this.reservationDto.getOfName();
		//年月日
		if (this.reservationDate == null) this.reservationDate = this.reservationDto.getReservationDate();
		//担当ID
		if (this.tantouId == null) this.tantouId = this.reservationDto.getTantouId();
		//担当者
		if (this.tantouName == null) {
			if (this.tantouId == null || "".equals( this.tantouId )) {
				if (!this.customizeCompany) {
					this.tantouName = Hmmk010Logic.NONE_STAFF_NAME;
				} else {
					this.tantouName = Hmmk010Logic.NONE_STAFF_NAME_CUSTOMIZE;
				}
			} else {
				this.tantouName = this.reservationDto.getTantouName();
			}
		}
		//予約時間
		if (this.reservationStartTime == null) this.reservationStartTime = this.reservationDto.getReservationStartTime();
		if (this.reservationEndTime == null) this.reservationEndTime = this.reservationDto.getReservationEndTime();
		//サービス
		if (this.serviceItems == null) this.serviceItems = this.hmmk01005Logic.getReservationService(this.reservationDto);


		this.lmGoodsDispTaxKbn = this.hmmk01005Logic.getLmGoodsPriceTaxKbn(reservationDto.getOfficeCd());
		//合計金額
		this.serviceTotalPrice = this.hmmk01005Logic.getTotalPrice(this.serviceItems, reservationDto.getOfficeCd());
		//合計金額（総額表示）
		this.serviceTotalPriceIncludeTax = this.hmmk01005Logic.getTotalPriceIncludeTax(this.serviceItems, reservationDto.getOfficeCd(), this.lmGoodsDispTaxKbn);

		//会計時入力の商品を含む
		List<String> goodsIdList = new ArrayList<String>();
		if(null != this.serviceItems) {
			for(ReservationDetailsDto rsvDetailsDto : this.serviceItems) {
				if (rsvDetailsDto.getGoodsId() != null) {
					goodsIdList.add(rsvDetailsDto.getGoodsId());
				}
			}
		}
		
		this.priceInputFlg = false;
		if (goodsIdList.size() > 0) {
			this.priceInputFlg = this.hmmk01005Logic.isCountPriceInputFlg(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), goodsIdList);
		}

		//予約の取り消し締切期限
		if (reservationTextManagementDto != null && reservationTextManagementDto.getCancelLimitTimeHour() != null) {
			this.cancelLimitTimeHour = reservationTextManagementDto.getCancelLimitTimeHour();
			Timestamp cancelLimitTime = hmmk01005Logic.cancelLimitTime(reservationDto.getReservationStartTime(), this.cancelLimitTimeHour);
			if (cancelLimitTime != null) {

    			// 予約キャンセル締切
            	this.cancelLimitReservationDate = cancelLimitTime;
            	this.cancelLimitReservationDateWeek = GrDate.getDayOfWeek(cancelLimitTime);
            	this.cancelLimitReservationTime = cancelLimitTime;

    			//締切期限切れ
    			if (GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND").compareTo(GrDate.rdownTimestamp(cancelLimitTime, "SECOND")) > 0) {
    				this.cancelLimitOver = true;
    			}
			}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		this.kaiinPageReservationFlag = this.hmmk01005Logic.getkaiinPageReservationFlag(this.kokyakuLoginDto.getCompanyCd(), reservationDto.getOfficeCd());

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * キャンセル有効期限有無
	 * @return
	 */
	public boolean isCancelLimit() {

		if (this.cancelLimitTimeHour != null) {
			return true;
		} else {
			return false;
		}
	}
}
