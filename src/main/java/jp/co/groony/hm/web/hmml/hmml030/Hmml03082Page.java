package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01082Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrDate;

/**
 * LMアプリ用会員ページ － 未使用月会費・回数券
 * 
 * @author Sumukha
 */
public class Hmml03082Page extends Hmml01082Page{

	/**
	 * 画面ロジック
	 */
	public transient Hmml03082Logic hmml03082Logic;

	/**
	 * チケット使用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MMM月d日")
	public Date usedDate;

	/**
	 * 施術時間
	 */
	@PageScope
	public String workingMins;

	/**
	 * SD物販商品説明文
	 */
	@PageScope
	public String gdsSdGoodsText;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;
	
	/**
	 * 有効期限
	 */
	@PageScope
	public Date effectiveStartDate;
	
	/**
	 * 有効期限
	 */
	@PageScope
	public Date expirationDate;

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@Override
	public Class<Hmml01082Page> initialize() {

		super.initialize();

		return null;
	}


	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<Hmml01082Page> prerender() throws IOException {

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03082Logic);
		if(sortType==null){
		this.sortType = HmConst.SORT_GOJYUUON_ASC;
		}
		super.prerender();
		//月会費件数
		this.allDataCnt = salesMonthlyMembershipFeePaymentDtoItems.size();



		return null;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03082Page() {
		return Hmml03082Page.class;
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {
		return Hmml02004Page.class;
	}

	/**
	 * ソート切り替え(五十音）
	 * @return
	 */
	public boolean isGojyuuon() {
		if(HmConst.SORT_GOJYUUON_ASC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * ソート切り替え(購入順）
	 * @return
	 */
	public boolean isSalesDate() {
		if(HmConst.SORT_SALES_DATE_DESC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 予約有無
	 * @return
	 */
	public boolean isReservationFlg() {
		SalesMonthlyMembershipFeeTicketsDto salesCourseTicketsDetailsDto = this.salesMonthlyMembershipFeePaymentDtoItems.get( this.salesMonthlyMembershipFeePaymentDtoIndex ).getSalesMonthlyMembershipFeeTicketsDtoItems().get( this.salesMonthlyMembershipFeeTicketsDtoIndex );

		if(salesCourseTicketsDetailsDto.getReservationCd() != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 作業時間を分単位で取得（月会費明細）
	 * @return
	 * @return 分
	 */
	public String getWorkingMinsMonthlyTickets() {
		SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto = this.salesMonthlyMembershipFeePaymentDtoItems.get( this.salesMonthlyMembershipFeePaymentDtoIndex ).getSalesMonthlyMembershipFeeTicketsDtoItems().get( this.salesMonthlyMembershipFeeTicketsDtoIndex );
		Integer minutes = salesMonthlyMembershipFeeTicketsDto.getWorkingMins();
		return minutes.toString();
	}
	/**
	 * 月会費の予約日取得
	 *
	 */
	public String getReservationStartTime() {
		SalesMonthlyMembershipFeeTicketsDto salesCourseTicketsDetailsDto = this.salesMonthlyMembershipFeePaymentDtoItems.get( this.salesMonthlyMembershipFeePaymentDtoIndex ).getSalesMonthlyMembershipFeeTicketsDtoItems().get( this.salesMonthlyMembershipFeeTicketsDtoIndex );
		//予約リスト取得
		this.reservationItems = this.hmml01082Logic.getReservationList(this.sCompanyCd, this.kokyakuLoginDto.getKyaKaiinNo(),null);
		if(reservationItems != null){

			//予約コードを比較して予約店舗の店舗コード取得
			for(ReservationDto reservationData:reservationItems){
				if(salesCourseTicketsDetailsDto.getReservationCd().equals(reservationData.getReservationCd())){
					salesCourseTicketsDetailsDto.setOfficeCd(reservationData.getOfficeCd());
					salesCourseTicketsDetailsDto.setTermId(reservationData.getTermId());
					break;
				}
			}
			//月会費の予約開始日を取得
			ReservationDto reservationDto = hmml03082Logic.reservationDao.selectById(salesCourseTicketsDetailsDto.getCompanyCd(),salesCourseTicketsDetailsDto.getOfficeCd(),salesCourseTicketsDetailsDto.getTermId(),
					salesCourseTicketsDetailsDto.getReservationCd());

			if(reservationDto != null){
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
	 * LMアプリ用のレイアウトHTML指定
	 * @return String
	 */
	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

}
