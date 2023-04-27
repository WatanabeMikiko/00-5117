/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 日付と時間帯の選択 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01016Page extends Hmmk010Page {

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
	 * 予約年月日リスト
	 */
	@PageScope
	public List<FormListDto> reservationDateItems;

	/**
	 * 予約可能時間インデックス
	 */
	@PageScope
	public Integer freeTimeIndex;

	/**
	 * 予約可能時間一覧
	 */
	@PageScope
	public List<ReservationDto> freeTimeItems;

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
	 * 予約状態
	 */
	@PageScope
	public String reservStatus;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

	/**
	 * 予約Tel表示区分
	 * 0:Tel,1:-
	 */
	@PageScope
	public String reserveTelDispKbn;

	/**
	 * 予約年月日(表示)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd(E)")
	public Timestamp reservationDateDisp;

	/**
	 * カレンダーページテキスト編集エリア
	 */
	@PageScope
	public String reservationCalenderPageText;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String ofTel1;

	/**
	 * マイ担当者の対応可能人数
	 */
	@PageScope
	public int reservationCapacity;

	/**
	 * マイ担当者の予約担当者表示可否
	 */
	@PageScope
	public boolean reservationDisp;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01016Logic hmmk01016Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期表示
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01016Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		//予約日リストを設定
		if (this.reservationDateItems == null)
			this.reservationDateItems =
				this.hmmk01016Logic.getReservationDateFormList(
						this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.reservationDateYM );

		//予約日にリストの一番上の日付を設定
		if(!(this.customizeOMGFlg)){
			this.reservationDate = this.hmmk01016Logic.getFrontDate( reservationDateYM );
		}
		this.reservationDto.setReservationDate(this.reservationDate);

		this.serch();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		if (this.kokyakuLoginDto.getCompanyCd() != null && this.kokyakuLoginDto.getKyaMyTenpo() != null) {

			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());

			this.ofTel1 = officeDto.getOfTel1();
		}

		// ログインしたお客様の会社と選択された店舗番号で文言を取得する。
		ReservationTextManagementDto reservationTextManagementDto = hmmk01016Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		reservationCalenderPageText = reservationTextManagementDto.getReservationCalenderPageText();

		return null;
	}

	/**
	 * 検索
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doSerch() throws ParseException {

		this.serch();

		return null;
	}

	/**
	 * 検索
	 * @throws ParseException
	 *
	 */
	public void serch() throws ParseException {

		Date dispDate = GrDate.timestampToDate(this.reservationDate);
		this.reservationDateDisp = this.reservationDate;

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		this.hmmk01016Logic.initOpenCloseTime(this, this.kokyakuLoginDto.getCompanyCd(), this.officeCd, dispDate, dispDate);

		// 予約日の営業開始時刻と営業終了時刻を設定
		hmmk01016Logic.setReservDayOpenCloseTime(this, this.reservationDate);

		// 予約マージン数を取得
		int reservMarginValue = this.hmmk01016Logic.getResrvMarginValue(this.kokyakuLoginDto.getCompanyCd());

		// 選択されたサービス(商品)
		List<String> goodsIdList = new ArrayList<String>();
		if(this.serviceItems != null) {
			for (ReservationDetailsDto rdDto : this.serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}

		this.freeTimeItems =
			this.hmmk01016Logic.getResrvTimeHourList(
					this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.tantouId, this.reservationDate,
					this.serviceTotalTime, reservMarginValue, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,
					this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);

		goodsIdList = null;
	}

	/**
	 * 「ご予約 時間の選択」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01017() {

		ReservationDto rDto = this.freeTimeItems.get(this.freeTimeIndex);

		this.reservationDate = this.reservationDateDisp;

		//for validation of reservation date, effective start date and expiration date
		Date effectiveStrtDate = null;
		Date expirationDate = null;
		boolean diff = false;

		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for(SalesMonthlyMembershipFeeTicketsDto ssmmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				effectiveStrtDate = ssmmft.getEffectiveStartDate();
				expirationDate = ssmmft.getExpirationDate();

				diff = isWithinRange(this.reservationDate, effectiveStrtDate, expirationDate);
				if(diff == false) {
					FacesMessageUtil.addWarnMessage("Wapp4103");
					return null;
				}
			}
		}
		this.calSerchStartTime = GrDate.cnvTimestamp2Calendar(rDto.getReservationStartTime());
		this.calSerchEndTime = GrDate.cnvTimestamp2Calendar(rDto.getReservationEndTime());

		this.reservationDto.setReservationDate(rDto.getReservationDate());
		this.reservationDto.setReservationStartTime(rDto.getReservationStartTime());
		this.reservationDto.setReservationEndTime(rDto.getReservationEndTime());

		return Hmmk01017Page.class;
	}

	/**
	 * Function to check whether the reservation date is within
	 * the monthly subscription
	 */
	public boolean isWithinRange(Timestamp rsvDate, Date startDate, Date endDate) {
		   return !(rsvDate.before(startDate) || rsvDate.after(endDate));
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
	 * 予約状態に応じた状態文字列 取得
	 * @return
	 */
	public String getDoHmmk01017Value(){

		return this.getStatusDsp();
	}

	/**
	 * 予約状態に応じた状態文字列 取得
	 * @return
	 */
	public String getStatusDsp(){

		String statusDsp = "-";

		if(HmConst.RESERV_STATUS_OK.equals(this.reservStatus)) {			// ご予約可能
			statusDsp = "○";
		} else if(HmConst.RESERV_STATUS_TEL.equals(this.reservStatus)) {	// 一部ご予約可能(お電話にてお問合わせください。)
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(Hmmk01016Logic.saveReserveTelDispKbn)) {
				statusDsp = "-";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_TEL.equals(Hmmk01016Logic.saveReserveTelDispKbn)) {
				statusDsp = "TEL";
			} else {
				statusDsp = "X";
			}
		} else if(HmConst.RESERV_STATUS_NG.equals(this.reservStatus)) {		// 予約状態 ご予約不可
			if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(Hmmk01016Logic.saveReserveTelDispKbn)) {
				statusDsp = "X";
			}else{
				statusDsp = "-";
			}
		}
		return statusDsp;
	}

	/**
	 * ご予約可能な場合は「true」、それ以外は「false」を戻す
	 * @return
	 */
	public boolean isReservation() {

		return (HmConst.RESERV_STATUS_OK.equals(this.reservStatus)) ? true : false;
	}

	/**
	 * 予約可能時間一覧が0件以上は「true」、それ以外は「false」を戻す
	 * @return
	 */
	public boolean isfreeTimeDisp() {

		return (this.freeTimeItems != null && this.freeTimeItems.size() > 0) ? true : false;
	}

	/**
	 * 電話で予約するリンク
	 * @return
	 */
	public String getSendTellHref()throws IOException {
		// リンク先ページID
		return "tel:" + ((this.ofTel1 != null) ? this.ofTel1.replace("-", "") : "");
	}

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinute() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTime != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTime);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}

	/**
	 * 予約 施術時間合計を分表示
	 */
	public int getServiceTotalTimeMinuteMonthlyMembership() {

		int h = 0;
		int m = 0;

		if (this.serviceTotalTime != null) {

			Timestamp ts = GrDate.calendarToTimestamp(this.serviceTotalTime);

			h = Integer.parseInt(GrDate.timestampToStr(ts, "H"));
			m = Integer.parseInt(GrDate.timestampToStr(ts, "m"));

		}

		return h*60 + m;
	}

	/**
	 * 予約カレンダー画面テキスト編集が空欄じゃない場合は「true」、それ以外は「false」を戻す
	 * @return
	 */
	public boolean isReservationCalenderPageTextDisp() {

		return (!GrStr.isBlank(this.reservationCalenderPageText)) ? true : false;
	}

	/*
	 * LiveMembers予約不可能の表示タイプ取得（TEL Or -）
	*/
	public boolean isTelDispKbn() {
		return  !(HmConst.RESERVE_TEL_DISP_KBN_NO.equals(Hmmk01016Logic.saveReserveTelDispKbn)) ? true:false;
	}

	/*
	 * LiveMembers予約不可能の表示タイプ取得
	*/
	public boolean isNotTelDispKbn() {
		return  (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(Hmmk01016Logic.saveReserveTelDispKbn)) ? true:false;

	}
}
