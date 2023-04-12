/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.annotation.Resource;
import javax.faces.internal.FacesMessageUtil;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * ご予約 確認 ページクラス
 *
 * @author kakuta
 *
 */
public class Hmmk01018Page extends Hmmk010Page {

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
	public String goodsName;					// Teedaが設定

	/**
	 * 予約内容確認画面テキスト
	 */
	@PageScope
	public String reservationConfirmationPageText;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 予約単位時間:60分フラグ
	 */
	@SubapplicationScope
	public boolean unitTimeHourFlag;

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@RedirectScope
	public boolean mailSendFailFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01018Logic hmmk01018Logic;

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmmk01018Page.class);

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
		//LiveMembers 予約確認画面 要望欄非表示
		this.rsvBikouDisabledFlg = this.isRsvBikouDisabled();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01018Logic.getReservationTextManagementDto(this.sessionCompanyCd, this.officeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();

			//予約内容確認画面テキスト
			if (reservationTextManagementDto.getReservationConfirmationPageText() != null) {
				this.reservationConfirmationPageText = reservationTextManagementDto.getReservationConfirmationPageText();
			}

		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if ("".equals(this.tantouId)) this.tantouId = null;

		//担当者
		if ((this.tantouName == null || "".equals(this.tantouName)) && this.reservationDto != null) {
			this.tantouName = this.reservationDto.getTantouName();
		}
		//開始時間
		this.reservationStartTime = this.reservationDto.getReservationStartTime();
		//終了時間
		this.reservationEndTime = this.reservationDto.getReservationEndTime();

		// 一番早い予約可能開始時刻と一番遅い予約可能終了時刻を取得
		this.fastOpenTime = this.changeDateTimeDao.selFastRsvTimeByCompanyCdOfficeCd(this.sessionCompanyCd, this.officeCd);
		this.lateCloseTime = this.changeDateTimeDao.selEndRsvTimeByCompanyCdOfficeCd(this.sessionCompanyCd, this.officeCd);

		// 予約可能終了時間が翌日となるデータを検索し、存在すれば一番遅い予約可能終了時間とする
		Time nextDayEdTime = this.changeDateTimeDao.selEndRsvTimeNextDayByCompanyCdOfficeCd(this.sessionCompanyCd, this.officeCd);
		if(null != nextDayEdTime)
			this.lateCloseTime = nextDayEdTime;

		 // 一番早い営業開始時刻
		this.calFastOpenTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.fastOpenTime);
		 // 一番遅い営業終了時刻 (翌日を考慮)
		this.calLateCloseTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.lateCloseTime);
		// 終了時刻が開始時刻より前の場合は翌日にする
		if (this.calFastOpenTime.after(this.calLateCloseTime))
			this.calLateCloseTime.add(Calendar.DATE, 1);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		return null;
	}

	/**
	 * 「ご予約 予約完了」画面遷移
	 * @return
	 * @throws Exception
	 */
	public Class<?> doHmmk01019() throws Exception {

		// 選択されたサービス(商品)
		List<String> goodsIdList = new ArrayList<String>();
		if(this.serviceItems != null) {
			for (ReservationDetailsDto rdDto : this.serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}
		
		boolean nomination = !GrStr.isBlank(this.tantouId);//指名
		boolean autoStaffAssignFlg = false;//担当者自動振り分けフラグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmmk01018Logic.getReservationTextManagementDto(this.sessionCompanyCd, this.officeCd);
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(this.sessionCompanyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		if(!nomination && autoStaffAssignFlg) {
			//指名なし 担当者自動振り分けあり

			//ヘルプを含む担当者を予約優先順で取得する
			List<HansokuUserDto> tantouList = this.hmmk01018Logic.getHansokuUserDtoList(this.sessionCompanyCd, this.officeCd, goodsIdList);

			//エラーメッセージ
			ErrorMessageDto errorMessage = null;
			//予約可能な担当者
			HansokuUserDto reservationTantou = null;

			for(HansokuUserDto tantou : tantouList) {

				ErrorMessageDto errorMessageTemp = new ErrorMessageDto();

				// 予約可能判定処理
				if(this.hmmk01018Logic.isReservationCheck(this.sessionCompanyCd, this.officeCd, tantou.getHaUserId(), this.reservationDate,
								this.reservationDto.getReservationStartTime(), this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime,
								this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kaiinNo, errorMessageTemp)) {
					// 予約可能
					reservationTantou = tantou;
					break;
				}else {
					// 予約不可能
					errorMessage = errorMessageTemp;
				}

			}

			//予約可能な担当者が存在しない場合エラーにする
			if(reservationTantou == null) {

				if(!nomination && autoStaffAssignFlg) {
					//指名なし 担当者自動振り分けありの場合担当者未設定状態でのエラーメッセージを取得する
					ErrorMessageDto errorMessageTemp = new ErrorMessageDto();
					if(!this.hmmk01018Logic.isReservationCheck(this.sessionCompanyCd, this.officeCd, null, this.reservationDate,
								this.reservationDto.getReservationStartTime(), this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime,
								this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kaiinNo, errorMessageTemp)) {
						errorMessage = errorMessageTemp;
					}

				}

				if(errorMessage != null) {
					FacesMessageUtil.addErrorMessage(errorMessage.getMessageId(), errorMessage.getArgs());
				}else {
					FacesMessageUtil.addErrorMessage("Eapp5010");
				}
				return null;
			}

			this.reservationDto.setTantouId(reservationTantou.getHaUserId());
			this.reservationDto.setTantouName(reservationTantou.getHaUserName());
			this.tantouId = reservationTantou.getHaUserId();
			this.tantouName = reservationTantou.getHaUserName();

		}else {
			//指名あり
			//指名なし 担当者自動振り分けなし

			//エラーメッセージ
			ErrorMessageDto errorMessage = new ErrorMessageDto();

			// 予約可能判定処理
			if(!this.hmmk01018Logic.isReservationCheck(this.sessionCompanyCd, this.officeCd, this.tantouId, this.reservationDate,
					this.reservationDto.getReservationStartTime(), this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime,
					this.rsvGoodsGroupDtoItems, goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kaiinNo, errorMessage)) {
				//予約不可
				FacesMessageUtil.addErrorMessage(errorMessage.getMessageId(), errorMessage.getArgs());
				return null;
			}

			if(!nomination) {
				//指名無しの場合は、予約開始から作業終了までの予約を一人のスタッフが対応できるか確認
				if(!this.hmmk01018Logic.isHansokuUserReservationCheck(this.sessionCompanyCd, this.officeCd, this.reservationDate,
						this.reservationDto.getReservationStartTime(), this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
						goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,
						this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kaiinNo,
						GrDate.cnvTimestampTime2Calendar(this.reservationDate, new Time(this.reservationStartTime.getTime())),
						GrDate.cnvTimestampTime2Calendar(this.reservationDate, new Time(this.reservationEndTime.getTime())) )) {
					//予約不可
					FacesMessageUtil.addErrorMessage("Eapp5010");
					return null;
				}
			}

		}

		//予約登録・メール送信
		try {
			this.hmmk01018Logic.registReservation(this, this.kokyakuLoginDto, this.selectedSalesCourseTicketsDetailsDtoItems,
					this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, nomination);
			this.mailSendFailFlg = false;
		} catch (Exception ex) {
			// 予約完了メール送信エラー時の処理をここに書く
			this.mailSendFailFlg = true;
		}

		return Hmmk01019Page.class;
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
}
