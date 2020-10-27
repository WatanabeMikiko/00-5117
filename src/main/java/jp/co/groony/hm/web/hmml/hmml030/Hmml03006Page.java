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
import jp.co.groony.hm.web.hmml.hmml010.Hmml01006Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02000Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrDate;

/**
 * LMアプリ用会員ページ － OMG用 予約希望条件選択
 * @author shirokawa
 */
public class Hmml03006Page extends Hmml01006Page {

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
	public transient Hmml03006Logic hmml03006Logic;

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
			this.hmml03006Logic.restorePage(Hmml03006Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		if(this.sCompanyCd != null && this.sOfficeCd != null){
			// 予約機能使用可能判定
			this.availableReservation = this.hmml03006Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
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
		this.lmappSetSessionStatus(true, this.hmml03006Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml03006Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(!this.availableReservation) {
			if(this.isLmappMultiLogin()) {
				return Hmml02004Page.class;
			}else {
				return Hmml02003Page.class;
			}
		}

		return ret;
	}

	@Override
	public Class<? extends HmmlPage> doMoveSelfPage() {
		return webClassToLmappClass(super.doMoveSelfPage());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01001() {
		super.LMAppChangeFlag = true;
		return webClassToLmappClass(super.doHmml01001());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01006() {
		super.LMAppChangeFlag = true;
		return webClassToLmappClass(super.doHmml01006());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01006o() {
		return webClassToLmappClass(super.doHmml01006o());
	}

	@Override
	public Class<? extends HmmlPage> doHmml01006Detail() {
		return webClassToLmappClass(super.doHmml01006Detail());
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml03006Logic.backupPage(Hmml03006Page.class, this);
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
	 * コースチケットの予約日取得
	 *
	 */
	public String getRsvStartDate() {
		RsvGoodsDto rsvGoodsDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );
		//予約リスト取得
		this.reservationItems = this.hmml03006Logic.getReservationList(this.sCompanyCd, this.kokyakuLoginDto.getKyaKaiinNo(),null);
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
			ReservationDto reservationDto = hmml03006Logic.reservationDao.selectById(this.sCompanyCd,rsvGoodsDto.getOfficeCd(),rsvGoodsDto.getTermId(),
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
	 * 通常商品選択時のリンク先
	 * @return linkSubmit
	 */
	@Override
	public String getDoHmml01006LinkOnclick(){
		return super.getDoHmml01006LinkOnclick().replaceAll("hmml01006Form", "hmml03006Form");
	}

	/**
	 * オプション商品選択時のリンク先
	 * @return linkSubmit
	 */
	@Override
	public String getDoHmml01006oLinkOnclick(){
		return super.getDoHmml01006oLinkOnclick().replaceAll("hmml01006Form", "hmml03006Form");
	}

	/**
	 * コースチケット明細選択時のリンク先
	 * @return linkSubmit
	 */
	@Override
	public String getDoHmml01006DetailLinkOnclick(){

		RsvGoodsDto rsvGoodsDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex).getRsvGoodsDtoItems().get( this.rsvGoodsDtoIndex );

		if(rsvGoodsDto.getReservationCd() == null && ! HmConst.USED_KBN_USED.equals(rsvGoodsDto.getUsedKbn())){
			return super.getDoHmml01006DetailLinkOnclick().replaceAll("hmml01006Form", "hmml03006Form");
		}else{
			return "";
		}

	}

}
