/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-予約確認・編集ダイアログ
 * @author shirokawa
 */
public class Hmma02817Page extends AbsHmma028RegistReservationPage {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * メールテキスト
	 */
	@PageScope
	public String mailText;

	/**
	 * データ区分
	 */
	@SubapplicationScope
	public String dataKbn;

	/**
	 * キャンセルフラグ
	 */
	@PageScope
	public Boolean cancelFlag;

	/**
	 * 予約表の日時変更フラグ
	 */
	@PageScope
	public boolean rsvTblChgDateFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02817Logic hmma02817Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	@Override
	protected void initializeData() throws IOException, Exception {

		//顧客選択から来た場合、予約担当者を初期化
		if( this.reservationDate == null ){
			this.tantouIdItems = null;
			this.goodsIdItems = null;
			this.goodsIdItemsCnt = null;
			selectedSalesCourseTicketsDetailsDtoItems = null;
		}

		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);

		this.reservationDispFlg = true;

		// 予約コードが空の場合ダイアログを閉じる
		if(null == this.reservationCd) {
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			this.specificEquipmentUseFlg = false;
			return;
		}

		//顧客取得
		KokyakuDto kokyakuDto = this.hmma02817Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//顧客取得できなかった場合（基本的にありえないはず）
		if(kokyakuDto == null){
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			this.specificEquipmentUseFlg = false;
			return;
		}

		// 仮予約を取得する
		TentativeReservationDto tentativeReservationDto = hmma02817Logic.selectTentativeReservation(reservationCd);
		if(null == tentativeReservationDto) {
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			this.specificEquipmentUseFlg = false;
			return;
		}

		if( this.reservationDate == null ){
			//予約年月日
			this.reservationDate = tentativeReservationDto.getReservationDate();
			//開始時間
			this.reservationStartTime = tentativeReservationDto.getReservationStartTime();
			//終了時間
			this.reservationEndTime = tentativeReservationDto.getReservationEndTime();
			//指名フラグ
			this.nominateFlg = this.hmma02817Logic.getReservationNominateFlg(this.getHansokuUserDto().getCompanyCd());;
			if(null != tentativeReservationDto.getTantouId()) this.nominateFlg = true;

			//選択された担当者を設定
			this.haUserId = tentativeReservationDto.getTantouId();
		}
		//選択された担当者を設定
		this.tantouId = this.haUserId;

		// メール
		this.cancelFlag = tentativeReservationDto.getCancelFlag();
		if(tentativeReservationDto.getCancelFlag()) {
			this.mailText = tentativeReservationDto.getCancelMailText();
		} else {
			this.mailText = tentativeReservationDto.getMailText();
		}
		// データ区分
		this.dataKbn = tentativeReservationDto.getDataKbn();

		//携帯電話番号が設定されていれば携帯電話番号、設定されていなければ電話番号を設定
		String kyaTel = !GrStr.isBlank(kokyakuDto.getKyaMTel1()) ? kokyakuDto.getKyaMTel1() : kokyakuDto.getKyaTel1();
		//会員情報編集 /////////////////////////////////////////////////
		//会員番号
		this.kaiinNo = kokyakuDto.getKyaKaiinNo();
		//公開会員番号
		this.publicKaiinNo = kokyakuDto.getKyaPublicKaiinNo();
		//顧客名
		this.kyaName = kokyakuDto.getKyaName();
		//性別（表示用）
		this.kyaSexDisp = kokyakuDto.getKyaSexDsp();
		//電話番号
		this.kyaTel = kyaTel;
		//性別
		this.kyaSex = kokyakuDto.getKyaSex();

		//担当スタッフ 性別
		this.haUserSex = this.hmma02817Logic.getHaUserSex(this.getHansokuUserDto().getCompanyCd(), this.tantouId);

		//前回と前々回の売上取得
		List<SalesDto> lastSalList = this.hmma02817Logic.selectLastSales(this.getHansokuUserDto().getCompanyCd(), this.officeCd, kaiinNo);
		if(lastSalList != null && lastSalList.size() >= 1){
			//前回担当
			this.tantouNameLastTime = lastSalList.get(0).getSalHaUserName();
			//前回の注文内容
			this.salesGroupLastTimeItems = this.hmma02817Logic.selectLastOrder(this.getHansokuUserDto().getCompanyCd(), this.officeCd, lastSalList.get(0).getSalTermId(), lastSalList.get(0).getSalGroupNo(),lastSalList.get(0).getSalKaiinNo());
			//前回のコース利用
			lastSalesCourseTicketsDetailsDtoItems = hmma02817Logic.getUsedCourseTicketsList(this.getHansokuUserDto().getCompanyCd(), this.officeCd, lastSalList.get(0).getSalTermId(), lastSalList.get(0).getSalesNo());

			//過去の注文合計（前回の売上合計）
			this.salTotalLastTime = lastSalList.get(0).getSalTotal();
		}else{
			//前回担当
			this.tantouNameLastTime = null;
			//前回の注文内容
			this.salesGroupLastTimeItems = null;
			//過去の注文合計（前回の売上合計）
			this.salTotalLastTime = null;
		}
		if(lastSalList != null && lastSalList.size() >= 2){
			//前々回担当
			this.tantouNameLastButOne = lastSalList.get(1).getSalHaUserName();
		}else{
			//前々回担当
			this.tantouNameLastButOne = null;
		}

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//カルテ設定
		this.originalKyaKarte = kokyakuDto.getKyaKarte();
		this.kyaKarte = this.originalKyaKarte;

		//施術履歴設定
		this.salesItems = this.hmma02817Logic.selectSalesHistoryByKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, kokyakuDto.getKyaKaiinNo(), true);

		if (this.tantouIdItems == null) {
			this.tantouIdItems = this.hmma02817Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(), this.officeCd, null, null, this.reservationDate);
			//選択した担当者に予約時間を設定
			if (haUserId != null) {
				for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {
					if (haUserId.equals(hansokuUserExpReservationDto.getHaUserId())) {

						hansokuUserExpReservationDto.setReservationStartTimeStr(GrDate.timestampToStr(this.reservationStartTime, "HH:mm"));
						hansokuUserExpReservationDto.setReservationEndTimeStr(GrDate.timestampToStr(this.reservationEndTime, "HH:mm"));

						//顧客施術担当フラグ
						hansokuUserExpReservationDto.setSelectedPowerFlg(true);

						break;
					}
				}
			}
		}
		if (tantouId != null) {
			boolean mflg = false;
			for (HansokuUserExpReservationDto huerDto : this.tantouIdItems) {
				if (tantouId.equals(huerDto.getHaUserId())) {
					mflg = true;
					break;
				}
			}
			//対応可能人数「0」・過去の担当者の場合
			if (!mflg) {
				this.tantouId = null;
				this.tantouName = "未設定";
			}
		}

		// 予約不可フラグ初期化
		this.impossibleReserveConfirmedFlg = false;

		//ヘルプ時間外確認済みフラグ初期化
		this.confirmedHelpMessageFlg = false;
		this.confirmedHelpOutTimeMessageFlg = false;

		// 指名無し予約で空きスタッフ無しフラグ初期化
		this.noFreeStaffConfirmedFlg = false;
		// 全スタッフ予約対応数超過フラグ初期化
		this.ngOverLimitAllConfirmedFlg = false;
		// 満席フラグ初期化
		this.ngOverSeatConfirmedFlg = false;
		// 対応不可能商品フラグ初期化
		this.ngServiceGoodsConfirmedFlg = false;
		// 特定機材フラグ初期化
		this.equipmentConfirmedFlg = false;
		// 営業時間外フラグ初期化
		this.offHourConfirmedFlg = false;

		//確認メッセージ表示フラグ初期化
		this.displayConfirmFlg = false;

		//メイン担当者名
		if (!GrStr.isBlank(this.tantouId)) {
    		this.tantouName = hmma02817Logic.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(), this.tantouId, this.reservationDate);
    		if (!GrStr.isBlank(this.tantouName)) {
    			if (this.tantouName.length() > 8) {
    				this.tantouNameDsp = this.tantouName.substring(0, 8);
    			} else {
    				this.tantouNameDsp = this.tantouName;
    			}
    		}
		}

		//予約詳細があれば、商品担当設定ボタンを表示
		if (this.hmma02817Logic.getReservationDetailsCnt(this.reservationCd) > 0) {
			this.updateGoodsTantouLinkFlg = true;
			this.updateGoodsTantouBtnFlg = true;
		} else {
			this.updateGoodsTantouLinkFlg = false;
			this.updateGoodsTantouBtnFlg = false;
		}
	}

	/**
	 * 予約追加
	 * @return
	 * @throws Exception
	 */
	public Class<?> doInsert() throws Exception{

		// validate
		if(!validate()) {
			if (!GrStr.isBlank(this.alertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;
		}

		//顧客DTO取得
		KokyakuDto kDto = this.hmma02817Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//予約DTO作成
		ReservationDto rDto = this.createReservation(kDto);

		// 予約登録
		this.hmma02817Logic.insertReservation(
				rDto,
				this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime,
				this.selectedSalesCourseTicketsDetailsDtoItems,
				this.goodsTantouReservationDetailsDtoItems,
				this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, null, this.reservationAccompanyItems);

		// 仮予約を論理削除
		this.hmma02817Logic.deleteTentativeReservation(this.reservationCd, this.getHansokuUserDto());

		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;

		this.specificEquipmentUseFlg = false;

		if (this.hmma02817Logic.isGoodsUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, goodsIdItems)) {
			this.specificEquipmentUseFlg = true;
		}
		if (!this.specificEquipmentUseFlg) {
			if (this.hmma02817Logic.isSalesCourseTicketUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.selectedSalesCourseTicketsDetailsDtoItems)) {
				this.specificEquipmentUseFlg = true;
			}
		}

		//変更後の予約日時で予約表を表示する
		this.rsvTblChgDateFlg = true;

		return null;
	}

	/**
	 * 予約削除
	 * @return
	 */
	public Class<?> doDelete(){
		//予約削除
		this.hmma02817Logic.deleteTentativeReservation(this.reservationCd, this.getHansokuUserDto());
		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;
		this.specificEquipmentUseFlg = false;
		return null;
	}

	/**
	 * 画面内容から予約DTO作成
	 * @param kokyakuDto
	 * @return
	 */
	private ReservationDto createReservation(KokyakuDto kDto){

		ReservationDto rDto = new ReservationDto();

		//会社コード
		rDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		//オフィスコード
		rDto.setOfficeCd(this.officeCd);
		//端末ID
		rDto.setTermId(HmConst.POS_SERVER_TERM_ID);
		//予約コード
		rDto.setReservationCd(null);

		//予約年月日
		rDto.setReservationDate(this.reservationDate);
		//開始時間
		rDto.setReservationStartTime(this.reservationStartTime);
		//終了時間
		rDto.setReservationEndTime(this.reservationEndTime);
		//担当者ID
		rDto.setTantouId(this.tantouId);

		//会員番号
		rDto.setKaiinNo(kDto.getKyaKaiinNo());
		//顧客名
		rDto.setKyaName(kDto.getKyaName());
		//顧客名（姓）
		rDto.setKyaNameSei(kDto.getKyaNameSei());
		//顧客名（名）
		rDto.setKyaNameMei(kDto.getKyaNameMei());
		//性別
		rDto.setKyaSex(kDto.getKyaSex());
		//電話番号
		rDto.setKyaTel( !GrStr.isBlank(kDto.getKyaMTel1()) ? kDto.getKyaMTel1() : kDto.getKyaTel1() );

		//登録ユーザ
		rDto.setRegUser(this.getHansokuUserDto().getHaUserId());
		//登録日付
		rDto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		rDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
		//更新日付
		rDto.setTimestamp(GrDate.getSysTimestamp());

		//指名フラグ
		if (GrStr.isBlank(this.tantouId)) {
			rDto.setNominateFlg(false);
		} else {
			rDto.setNominateFlg(this.nominateFlg);
		}

    	//予約管理登録フラグ
    	rDto.setManagerRegFlg(true);

    	//予約管理 外部予約登録フラグ
    	rDto.setGaibuResFlg(false);
		rDto.setLivememResFlg(true);
    	rDto.setWebRegFlg(false);

    	// データ区分
    	rDto.setTentativeDataKbn(this.dataKbn);

    	// 仮予約コード
    	rDto.settReservationCd(this.reservationCd);

		return rDto;
	}

	/**
	 * ロジッククラスを取得する
	 * @return
	 */
	@Override
	protected Hmma028RegistReservationLogic getLogicClass() {
		return hmma02817Logic;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 商品グループ iFrame Src
	 * @return URL
	 */
	public String getgroupFrameSrc() {
		return "./hmma02819.html";

	}

	/**
	 * 商品 iFrame Src
	 * @return URL
	 */
	public String getgoodsFrameSrc() {
		return "./hmma02820.html";

	}
}
