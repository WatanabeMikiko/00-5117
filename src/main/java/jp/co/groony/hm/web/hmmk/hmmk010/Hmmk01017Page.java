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

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 時間の選択 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01017Page extends Hmmk010Page {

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
	 * 画面ロジック
	 */
	@PageScope
	public List<ReservationTimeDto> resvTimeItems;

	/**
	 * 予約可能時間インデックス
	 */
	@PageScope
	public Integer resvTimeIndex;

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp startTime;

	/**
	 * 終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp endTime;

	/**
	 * 予約状態
	 */
	@PageScope
	public String  statusDsp;

	/**
	 * 予約フラグ
	 */
	@PageScope
	public boolean reservation;

	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holiday;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;					// Teedaが設定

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

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 開始時間インデックス
	 */
	@PageScope
	public Integer reservationStartTimeIndex;

	/**
	 * 予約単位時間:60分フラグ
	 */
	@SubapplicationScope
	public boolean unitTimeHourFlag;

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
	public transient Hmmk01017Logic hmmk01017Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01017Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		Date dispDate = GrDate.timestampToDate(this.reservationDate);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		this.hmmk01017Logic.initOpenCloseTime(this, this.kokyakuLoginDto.getCompanyCd(), this.officeCd, dispDate, dispDate);

		// 予約日の営業開始時刻と営業終了時刻を設定
		this.hmmk01017Logic.setReservDayOpenCloseTime(this, this.reservationDate);

		// 選択されたサービス(商品)
		List<String> goodsIdList = new ArrayList<String>();
		if(this.serviceItems != null) {
			for (ReservationDetailsDto rdDto : this.serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}
		
		this.resvTimeItems =
			this.hmmk01017Logic.getResrvTimeList(
					this.kokyakuLoginDto.getCompanyCd(), this.officeCd, this.tantouId,
					this.reservationDate, this.calSerchStartTime, this.calSerchEndTime, this.serviceTotalTime, this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,
					this.selectedSalesMonthlyMembershipFeeTicketsDtoItems);

		goodsIdList = null;

		// 予約単位時間が60分の場合、1行しか表示されないで選択して次のページに遷移する。
		if (this.resvTimeItems != null && this.resvTimeItems.size() == 1) {
			this.unitTimeHourFlag = true;
			ReservationTimeDto reservationTimeDto = this.resvTimeItems.get(0);

			this.reservationDto.setReservationStartTime(reservationTimeDto.getStartTime());

			// 商品毎の予約終了時間
			this.reservationDto.setReservationEndTime(this.hmmk01017Logic.calculateReservationEndTime(this.reservationDto.getReservationStartTime(), this.serviceTotalTime));

			return Hmmk01018Page.class;
		} else {
			this.unitTimeHourFlag = false;
		}

		return null;
	}

	/**
	 * @return
	 * @throws ParseException
	 */
	public Class prerender() throws ParseException {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		if (this.kokyakuLoginDto.getCompanyCd() != null && this.kokyakuLoginDto.getKyaMyTenpo() != null) {

			OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());

			this.ofTel1 = officeDto.getOfTel1();
		}

		Date dispDate = GrDate.timestampToDate(this.reservationDate);

		// 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
		this.hmmk01017Logic.initOpenCloseTime(this, this.kokyakuLoginDto.getCompanyCd(), this.officeCd, dispDate, dispDate);

		// ログインしたお客様の会社と選択された店舗番号で文言を取得する。
		ReservationTextManagementDto reservationTextManagementDto = hmmk01017Logic.getReservationTextManagementDto(this.kokyakuLoginDto.getCompanyCd(), this.officeCd);
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		reservationCalenderPageText = reservationTextManagementDto.getReservationCalenderPageText();

		return null;
	}

	/**
	 * 「ご予約 確認」画面遷移
	 * @return
	 */
	public Class<?> doHmmk01018() {

		ReservationTimeDto reservationTimeDto = this.resvTimeItems.get(this.resvTimeIndex);

		this.reservationDto.setReservationStartTime(reservationTimeDto.getStartTime());
		// 商品毎の予約終了時間
		this.reservationDto.setReservationEndTime(this.hmmk01017Logic.calculateReservationEndTime(this.reservationDto.getReservationStartTime(), this.serviceTotalTime));

		return Hmmk01018Page.class;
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
	public String getDoHmmk01018Value(){

		return this.statusDsp;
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
		return  !(HmConst.RESERVE_TEL_DISP_KBN_NO.equals(hmmk01017Logic.saveReserveTelDispKbn)) ? true:false;
	}

	/*
	 * LiveMembers予約不可能の表示タイプ取得
	*/
	public boolean isNotTelDispKbn() {
		return  (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(hmmk01017Logic.saveReserveTelDispKbn)) ? true:false;

	}
}
