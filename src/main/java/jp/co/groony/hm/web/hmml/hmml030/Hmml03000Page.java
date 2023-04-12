package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrDate;

/**
 * LMアプリ用会員ページ － 予約サービス選択画面
 * @author shirokawa
 */
public class Hmml03000Page extends Hmml01000Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * チケット使用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MMM月d日")
	public Timestamp usedDate;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml03000Logic hmml03000Logic;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	@Override
	public Class<? extends HmmlPage> initialize() {

		if(this.appPageRestoreData != null) {
			this.hmml03000Logic.restorePage(Hmml03000Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		if(this.sCompanyCd != null && this.sOfficeCd != null){
			// 予約機能使用可能判定
			this.availableReservation = this.hmml03000Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
			if(!this.availableReservation) {
				if(this.isLmappMultiLogin()) {
					return Hmml02004Page.class;
				}else {
					return Hmml02003Page.class;
				}
			}
		}

		return webClassToLmappClass(super.initialize());
	}

	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {
		super.LMAppChangeFlag = true;
		Class<? extends HmmlPage> ret = webClassToLmappClass(super.prerender());

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03000Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03000Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		return ret;
	}

	/**
	 * メニューデフォルトクローズカスタマイズ
	 * @return
	 */
	@Override
	protected boolean isCustomizeDefaultMenuClose(){
		String customizeDefaultMenuClose =
				this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML03000_CUSTOMIZE_DEFAULT_MENU_CLOSE);
		return HmConst.PARAM_ON.equals(customizeDefaultMenuClose);
	}

	@Override
	public Class<? extends HmmlPage> doMoveSelfPage() {
		return webClassToLmappClass(super.doMoveSelfPage());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01001() {
		return webClassToLmappClass(super.doHmml01001());
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml03000Logic.backupPage(Hmml03000Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		return Hmml02004Page.class;
	}

	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 予約有無
	 * @return
	 */
	public boolean isReservationFlg() {
		RsvGoodsDto rsvGoodsDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );

		if(rsvGoodsDto.getReservationCd() != null){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 予約有無
	 * @return
	 */
	public boolean isMmReservationFlg() {
		RsvGoodsDto rsvGoodsDto = this.rsvMonthlyMembershipFeePaymentItems.get( this.rsvMonthlyMembershipFeePaymentIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );

		if(rsvGoodsDto.getReservationCd() != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * チケット使用有無
	 * @return
	 */
	public boolean isUsed() {

		RsvGoodsDto rsvGoodsDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );

		if( HmConst.USED_KBN_USED.equals( rsvGoodsDto.getUsedKbn() ) == true ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * チケット使用有無
	 * @return
	 */
	public boolean isUsedMm() {

		RsvGoodsDto rsvGoodsDto = this.rsvMonthlyMembershipFeePaymentItems.get( this.rsvMonthlyMembershipFeePaymentIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );

		if( HmConst.USED_KBN_USED.equals( rsvGoodsDto.getUsedKbn() ) == true ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コースチケットの予約日取得
	 *
	 */
	public String getRsvStartDate() {
		RsvGoodsDto rsvGoodsDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );
		//予約リスト取得
		this.reservationItems = this.hmml03000Logic.getReservationList(this.sCompanyCd, this.kokyakuLoginDto.getKyaKaiinNo(),null);
		if(reservationItems != null){

			//予約コードを比較して予約店舗の店舗コード取得
			for(ReservationDto reservationData:reservationItems){
				if(rsvGoodsDto.getReservationCd().equals(reservationData.getReservationCd())){
					rsvGoodsDto.setOfficeCd(reservationData.getOfficeCd());
					rsvGoodsDto.setTermId(reservationData.getTermId());
					break;
				}
			}
			//コースチケットの予約開始日を取得
			ReservationDto reservationDto = hmml03000Logic.reservationDao.selectById(this.sCompanyCd,rsvGoodsDto.getOfficeCd(),rsvGoodsDto.getTermId(),
					rsvGoodsDto.getReservationCd());

			if(reservationDto != null && reservationDto.getReservationStartTime() != null){
				Timestamp rsvStartTime = reservationDto.getReservationStartTime();
				return GrDate.timestampToStr(rsvStartTime, "yyyy年MMM月d日");
			}else{
				return "取得できませんでした";
			}

		}else{
			return "取得できませんでした";
		}
	}

	/**
	 * 毎月のチケット予約日の取得
	 *
	 */
	public String getRsvMMStartDate() {
		RsvGoodsDto rsvGoodsDto = this.rsvMonthlyMembershipFeePaymentItems.get(this.rsvMonthlyMembershipFeePaymentIndex)
				.getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);
		// 予約リスト取得
		this.reservationItems = this.hmml03000Logic.getReservationList(this.sCompanyCd,
				this.kokyakuLoginDto.getKyaKaiinNo(), null);
		if (reservationItems != null) {

			// 予約コードを比較して予約店舗の店舗コード取得
			for (ReservationDto reservationData : reservationItems) {
				if (rsvGoodsDto.getReservationCd().equals(reservationData.getReservationCd())) {
					rsvGoodsDto.setOfficeCd(reservationData.getOfficeCd());
					rsvGoodsDto.setTermId(reservationData.getTermId());
					break;
				}
			}
			// 月額チケットの予約開始日を取得する
			ReservationDto reservationDto = hmml03000Logic.reservationDao.selectById(this.sCompanyCd,
					rsvGoodsDto.getOfficeCd(), rsvGoodsDto.getTermId(), rsvGoodsDto.getReservationCd());

			if (reservationDto != null && reservationDto.getReservationStartTime() != null) {
				Timestamp rsvStartTime = reservationDto.getReservationStartTime();
				return GrDate.timestampToStr(rsvStartTime, "yyyy年MMM月d日");
			} else {
				return "取得できませんでした";
			}

		} else {
			return "取得できませんでした";
		}
	}
}
