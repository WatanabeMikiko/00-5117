/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 特定機材時間変更
 *
 * @author ikemoto
 *
 */
public class Hmma02821Page extends Hmma028Page {


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;
	
	/**
	 * 選択した月額チケットの詳細
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems;
	

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * チケットID
	 */
	@SubapplicationScope
	public String schTicketsNoRemarks;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログメッセージ表示フラグ
	 */
	@PageScope
	public boolean alertMessageFlg;

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage;

/*----------------------------------------------*/
/* 予約表項目									*/
/*----------------------------------------------*/

	/**
	 * 時間一覧リスト
	 */
	@PageScope
	public List<TimelyDto> timelyItems;

	/**
	 * 時間一覧リストインデックス
	 */
	@PageScope
	public Integer timelyIndex;

	/**
	 * 表示開始時間
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp startTime;

	/**
	 * 表示終了時間
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp endTime;

	/**
	 * ウィンドウの縦スクロール値
	 */
	@PageScope
	public Integer scrollWindowTop;

	/**
	 * 予約の横スクロール値
	 */
	@PageScope
	public Integer scrollReserveNoteValue;

	/**
	 * スクロールリセットフラグ
	 */
	@PageScope
	public boolean scrollResetFlg;

	/**
	 * タイムラインの高さ
	 */
	private static final Integer TIME_LINE_HEIGHT = 40;

	/**
	 * 指名フラグ
	 */
	@PageScope
	public boolean rseNominateFlg;

	/**
	 * 予約管理登録フラグ
	 */
	@PageScope
	public boolean rseManagerRegFlg;

	/**
	 * 特定機材リスト
	 */
	@PageScope
	public List<SpecificEquipmentDto> specificEquipmentDtoItems;
	@PageScope
	public Integer specificEquipmentDtoIndex;

	/**
	 * 機材名略称
	 */
	@PageScope
	public String seEquipmentNameShort;

	/**
	 * 予約特定機材リスト
	 */
	@PageScope
	public List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;
	@PageScope
	public Integer reservationSpecificEquipmentDtoIndex;

	/**
	 * 予約顧客名
	 */
	@PageScope
	public String equipmentKyaName;


/*----------------------------------------------*/
/* 使用時間入力項目								*/
/*----------------------------------------------*/

	/**
	 * 予約可能時間数
	 */
	@PageScope
	public int timelytemsCnt;

	/**
	 * ウィンドウの縦スクロール値
	 */
	@PageScope
	public Integer scrollWindowTop_left;

	/**
	 * 予約の横スクロール値
	 */
	@PageScope
	public Integer scrollReserveNoteValue_left;

	/**
	 * スクロールリセットフラグ
	 */
	@PageScope
	public boolean scrollResetFlg_left;

	/**
	 * 予約可能時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp timely;

	/**
	 * 特定機材 使用開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rseStartTime;
	/**
	 * 特定機材 使用終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rseEndTime;

	/**
	 * 商品名
	 */
	public String goodsName;

	/**
	 * 特定機材名
	 */
	public String rseEquipmentName;

	/**
	 * 今回は使用しない
	 */
	public Boolean rseDeleteFlag;

	/**
	 * コースチケット施術回数
	 */
	@PageScope
	public Integer salesRoundNo;

	/**
	 * コースチケット施術名称
	 */
	@PageScope
	public String ctdName;
	
	/**
	 * 月間チケット取扱回数
	 */
	@PageScope
	public Integer smmftRoundNo;
	
	/**
	 * 月会費チケット 施術名
	 */
	@PageScope
	public String smmfgName;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02821Logic hmma02821Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//予約確認表作成
		this.createReservationTable();

		//予約表スクロールリセットフラグオン
		this.scrollResetFlg = true;
		//予約表ウィンドウの縦スクロール値初期化
		this.scrollWindowTop = 0;
		//予約表予約の横スクロール値初期化
		this.scrollReserveNoteValue = 0;

		//使用時間入力スクロールリセットフラグオン
		this.scrollResetFlg_left = true;
		//使用時間入力ウィンドウの縦スクロール値初期化
		this.scrollWindowTop_left = 0;
		//使用時間入力予約の横スクロール値初期化
		this.scrollReserveNoteValue_left = 0;

		//時間一覧取得
       	//スタッフ別VIEW
    	if (this.hmma02821Logic.isStaffView(this.viewKbn)) {
        	//期間内の最小開始時間、最大終了時間
        	this.timelyItems = this.hmma02821Logic.selectStaffViewTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	} else {
    		this.timelyItems = this.hmma02821Logic.selectTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	}

		ReservationStartEndTimeDto staEndTime = this.hmma02821Logic.getStartEndTime(this.timelyItems);
		this.startTime = staEndTime.getStartTime();
		this.endTime = staEndTime.getEndTime();

       	//スタッフ別VIEW
    	if (this.hmma02821Logic.isStaffView(this.viewKbn)) {
    		//startTime、endTimeの日付はカレンダーで選択日付なので、日付を対象日付に変更
    		int diff = GrDate.getBetweenDaysTS(this.startTime, this.reservationDate);
    		if (diff > 0) {
    			this.startTime = GrDate.addDate(this.startTime, diff);
    			this.endTime = GrDate.addDate(this.endTime, diff);
    		}
    	}

		//予約開始時間と予約終了時間に日付を付けを設定する
		this.reservationStartTime = this.hmma02821Logic.combineReservationDateTime(this.reservationDate, this.reservationStartTime, this.startTime);
		this.reservationEndTime = this.hmma02821Logic.combineReservationDateTime(this.reservationDate, this.reservationEndTime, this.endTime);

		if (this.timelyItems != null) {
			timelytemsCnt = this.timelyItems.size();
		} else {
			timelytemsCnt = 0;
		}

    	//予約商品の特定機材リスト バックアップ
    	if (this.goodsTantouReservationDetailsDtoItems != null) {
    		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			reservationDetailsDto.setBackReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    		}
    	}

    	//予約コースチケットの特定機材リスト バックアップ
    	if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			salesCourseTicketsDetailsDto.setBackReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    		}
    	}
    	
    	//予約済みの月額料金チケットの特定機器リストのバックアップ
    	if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
    		for (SalesMonthlyMembershipFeeTicketsDto smmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
    			smmft.setSmmftRoundNo(smmft.getRoundNo());
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : smmft.getReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			smmft.setBackReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    		}
    	}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doUpdate02804() {

		List<ReservationSpecificEquipmentDto> useReservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();

		//使用時間に予約日付を追加
		//特定機材の登録（通常技術用）
		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {

    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {

    			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
    				continue;
    			}
            	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
            	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));

       			useReservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
    		}
		}
		//特定機材の登録（コースチケット用）
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {

    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {

    			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
    				continue;
    			}
            	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
            	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));

       			useReservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
    		}
		}

		//特定機器の登録（月会費チケット）
		for (SalesMonthlyMembershipFeeTicketsDto smmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : smmft.getReservationSpecificEquipmentDtoItems()) {

    			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
    				continue;
    			}
            	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
            	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(this.reservationDate, reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));

       			useReservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto);
    		}
		}
		
		//予約管理アラート設定
		PosSystemManageDto posSystemManageDto = this.hmma02821Logic.getPosSystemManageDto(this.getHansokuUserDto().getCompanyCd(), this.officeCd);
		if (posSystemManageDto == null) {
			posSystemManageDto = new PosSystemManageDto();
        	posSystemManageDto.setPsmAlertSeatFull(false);
        	posSystemManageDto.setPsmAlertStaffHoliday(false);
            posSystemManageDto.setPsmAlertStaffTime(false);
            posSystemManageDto.setPsmAlertStaffGoods(false);
            posSystemManageDto.setPsmAlertMaxEquipment(false);
		}

   		//「特定機材最大数超過 」チェック
   		if (posSystemManageDto.isPsmAlertMaxEquipment()) {

    		//アラートでOKした場合はチェックしない
    		if (!this.alertMessageFlg) {

        		//予約重複チェック
        		String msg = this.hmma02821Logic.checkReservationEquipmentQuantity(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate, this.reservationCd,
        			useReservationSpecificEquipmentDtoList);

        		if (!GrStr.isBlank(msg)) {
            		this.alertMessageFlg = true;
            		this.alertMessage = msg;
            		return null;
        		}
    		}
   		}

		//特定機材のバックアップ削除
    	//予約商品
    	if (this.goodsTantouReservationDetailsDtoItems != null) {
    		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
    			reservationDetailsDto.getBackReservationSpecificEquipmentDtoItems().clear();
    			reservationDetailsDto.setBackReservationSpecificEquipmentDtoItems(null);
    			//アラートOK
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {
        			reservationSpecificEquipmentDto.setReserveAlertOKFlg(this.alertMessageFlg);
    			}
    		}
    	}
    	//予約コースチケット
    	if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
    			salesCourseTicketsDetailsDto.getBackReservationSpecificEquipmentDtoItems().clear();
    			salesCourseTicketsDetailsDto.setBackReservationSpecificEquipmentDtoItems(null);
    			//アラートOK
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {
        			reservationSpecificEquipmentDto.setReserveAlertOKFlg(this.alertMessageFlg);
    			}
    		}
    	}
    	
    	//予約月会費チケット
    	if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
    		for (SalesMonthlyMembershipFeeTicketsDto smmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
    			smmft.getBackReservationSpecificEquipmentDtoItems().clear();
    			smmft.setBackReservationSpecificEquipmentDtoItems(null);
    			//アラートOK
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : smmft.getReservationSpecificEquipmentDtoItems()) {
        			reservationSpecificEquipmentDto.setReserveAlertOKFlg(this.alertMessageFlg);
    			}
    		}
    	}

		if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {

		//バックアップから戻す
    	//予約商品
    	if (this.goodsTantouReservationDetailsDtoItems != null) {
    		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getBackReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			reservationDetailsDto.getReservationSpecificEquipmentDtoItems().clear();
    			reservationDetailsDto.setReservationSpecificEquipmentDtoItems(null);
    			reservationDetailsDto.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    			reservationDetailsDto.getBackReservationSpecificEquipmentDtoItems().clear();
    			reservationDetailsDto.setBackReservationSpecificEquipmentDtoItems(null);
    		}
    	}
    	//予約コースチケット
    	if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getBackReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems().clear();
    			salesCourseTicketsDetailsDto.setReservationSpecificEquipmentDtoItems(null);
    			salesCourseTicketsDetailsDto.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    			salesCourseTicketsDetailsDto.getBackReservationSpecificEquipmentDtoItems().clear();
    			salesCourseTicketsDetailsDto.setBackReservationSpecificEquipmentDtoItems(null);
    		}
    	}
    	
    	//予約月会費チケット
    	if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
    		for (SalesMonthlyMembershipFeeTicketsDto smmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
    			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : smmft.getBackReservationSpecificEquipmentDtoItems()) {
    				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    			}
    			smmft.getReservationSpecificEquipmentDtoItems().clear();
    			smmft.setReservationSpecificEquipmentDtoItems(null);
    			smmft.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    			smmft.getBackReservationSpecificEquipmentDtoItems().clear();
    			smmft.setBackReservationSpecificEquipmentDtoItems(null);
    		}
    	}

		if(this.tentativeFlg) {
    		// 仮予約
    		return Hmma02817Page.class;
    	} else {
    		return Hmma02804Page.class;
    	}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 予約表作成
	 * @throws Exception
	 */
	private void createReservationTable() throws Exception{

		//予約商品で使用する特定機材
		List<Integer> equipmentIdList = new ArrayList<Integer>();
		if (this.goodsTantouReservationDetailsDtoItems != null) {
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
				if (reservationDetailsDto.getReservationSpecificEquipmentDtoItems() != null) {
					for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {
						equipmentIdList.add(reservationSpecificEquipmentDto.getEquipmentId());
					}
				}
			}
		}
		//予約コースチケットで使用する特定機材
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				if (salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems() != null) {
					for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {
						equipmentIdList.add(reservationSpecificEquipmentDto.getEquipmentId());
					}
				}
			}
		}
		
		//予約月会費チケット専用機器
		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for (SalesMonthlyMembershipFeeTicketsDto smmft : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				if (smmft.getReservationSpecificEquipmentDtoItems() != null) {
					for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : smmft.getReservationSpecificEquipmentDtoItems()) {
						equipmentIdList.add(reservationSpecificEquipmentDto.getEquipmentId());
					}
				}
			}
		}
		if (equipmentIdList != null && equipmentIdList.size() == 0) {
			equipmentIdList = null;
		}

		//時間一覧取得
       	//スタッフ別VIEW
    	if (this.hmma02821Logic.isStaffView(this.viewKbn)) {
        	//期間内の最小開始時間、最大終了時間
        	this.timelyItems = this.hmma02821Logic.selectStaffViewTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	} else {
    		this.timelyItems = this.hmma02821Logic.selectTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);
    	}

		//表示開始終了時間設定
		ReservationStartEndTimeDto staEndTime = this.hmma02821Logic.getStartEndTime(this.timelyItems);
		this.startTime = staEndTime.getStartTime();
		this.endTime = staEndTime.getEndTime();

       	//スタッフ別VIEW
    	if (this.hmma02821Logic.isStaffView(this.viewKbn)) {
    		//startTime、endTimeの日付はカレンダーで選択日付なので、日付を対象日付に変更
    		int diff = GrDate.getBetweenDaysTS(this.startTime, this.reservationDate);
    		if (diff > 0) {
    			this.startTime = GrDate.addDate(this.startTime, diff);
    			this.endTime = GrDate.addDate(this.endTime, diff);
    		}
    	}

		//当予約で使用している特定機材のデータを取得
		this.specificEquipmentDtoItems = this.hmma02821Logic.selectTantouReservation(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
				this.reservationDate, this.startTime, this.endTime, equipmentIdList, null, this.timelyItems.get(0).getTimely());

	}

	/**
	 * 表の高さ
	 * @return
	 */
	public String getreserveContainerStyle(){
		//表上部の時刻とスクロールバー
		Integer height = 26;
		/*
		//担当者未設定行の高さ
		if (this.isScNotNominateCapacityFlg()) {
			height = height + (TIME_LINE_HEIGHT * this.notSetReservationLines);
		}
		*/
		//担当者ごとの高さ
		for(SpecificEquipmentDto hurDto : this.specificEquipmentDtoItems){
			Integer capacity = hurDto.getRsvDspLines();
			height = height + (TIME_LINE_HEIGHT * capacity);
		}
		return "height:" + height.toString() + "px;";
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String getreserveNoteStyle(){
		Integer width = this.timelyItems.size() * 104 + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String gettimeBarModStyle(){
		Integer width = this.timelyItems.size() * 104 + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * 時間の画像設定
	 * @return
	 */
	public String gettimelyImg1Src(){
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(),"HH");
		if(time.equals("00"))time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}

	/**
	 * 時間の画像設定
	 * @return
	 */
	public String gettimelyImg2Src(){
		String time = GrDate.timestampToStr(this.timelyItems.get(this.timelyIndex).getTimely(),"HH");
		if(time.equals("00"))time = "24";
		return "../../../img/hmma028/timeline/bg_timeline" + time + ".png";
	}

	/**
	 * 担当者の予約のStyle設定（表示場所、横サイズ設定）
	 * @return
	 */
	public String getreservationStyle(){
		//該当予約を取得
		ReservationSpecificEquipmentDto rDto = this.reservationSpecificEquipmentDtoItems.get(this.reservationSpecificEquipmentDtoIndex);
		//表示ライン未設定は表示しない
		if(rDto.getDispLine() == null)return "display:none;";
		//縦配置（表示ライン）
		Integer top = TIME_LINE_HEIGHT * rDto.getDispLine();
		//縦配置（予約開始時間）
		Integer left = Double.valueOf(rDto.getRelativeStartMinute().doubleValue() * (26d/15d)).intValue();
		//横サイズ（予約時間）
		Integer width = Double.valueOf(rDto.getReservationMinute().doubleValue() * (26d/15d)).intValue() - 8;

		return "top:" + top + "px;left:" + left + "px;width:" + width + "px;";
	}

	/**
	 * 担当者の予約のClass設定（予約部分の色）
	 * @return
	 */
	public String getreservationStyleClass(){
		String ret = "reserveBox ";
		//該当予約を取得
		ReservationSpecificEquipmentDto rDto = this.reservationSpecificEquipmentDtoItems.get(this.reservationSpecificEquipmentDtoIndex);

		//会計済みの場合
		if(rDto.getRseCompletedFlag()) {
			ret += "cuted";
			return ret;
		}
		/*
		// キャンセル
		if(rDto.isCancelFlag()) {
			ret += "cancel";
			return ret;
		}

		// 仮予約　または　LiveMembersの場合
		if(rDto.isTentativeFlg()
				|| !rDto.isManagerRegFlg()) {
			ret += "tentative";
			return ret;
		}
		*/

		// LiveMembersの場合
		if(!rDto.isRseManagerRegFlg()) {
			ret += "tentative";
			return ret;
		}

		//新規顧客の場合
		if(rDto.getRseKviVisitCount() == null || rDto.getRseKviVisitCount() == 0)ret += "newcustomer";
		//上記以外の場合
		else ret += "normal";
		return ret;
	}

	/**
	 * 担当者名のタイトル
	 * @return
	 */
	public String gettantouReservationTantouNameCellTitle(){
		return this.specificEquipmentDtoItems.get(this.specificEquipmentDtoIndex).getSeEquipmentNameShort();
	}

	/**
	 * 担当者行の担当者名部分の高さ設定
	 * @return
	 */
	public String gettantouReservationTantouColumnStyle(){
		//予約対応可能人数を設定
		Integer rc = this.specificEquipmentDtoItems.get(this.specificEquipmentDtoIndex).getRsvDspLines();
		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:00)高さ設定
	 * @return
	 */
	public String gettimelyJustSelectStyle(){
		//予約対応可能人数を設定
		Integer rc = this.specificEquipmentDtoItems.get(this.specificEquipmentDtoIndex).getRsvDspLines();

		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * 時間(xx:30)高さ設定
	 * @return
	 */
	public String gettimelyHalfSelectStyle(){
		//予約対応可能人数を設定 未設定は5
		Integer rc = this.specificEquipmentDtoItems.get(this.specificEquipmentDtoIndex).getRsvDspLines();

		Integer height = rc * TIME_LINE_HEIGHT - 1;
		return "height:" + height + "px;";
	}

	/**
	 * アイコン表示エリアのスタイル
	 * @return
	 */
	public String getWrapperStyle() {
		//該当予約を取得
		ReservationSpecificEquipmentDto rDto = this.reservationSpecificEquipmentDtoItems.get(this.reservationSpecificEquipmentDtoIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * アイコンセンタリングポジションのスタイル
	 * @return
	 */
	public String getWrapabsoluteStyle() {
		//該当予約を取得
		ReservationSpecificEquipmentDto rDto = this.reservationSpecificEquipmentDtoItems.get(this.reservationSpecificEquipmentDtoIndex);
		return getIconAreaWidth(rDto);
	}

	/**
	 * 予約アイコンの幅をスタイルを取得する
	 * @param rDto
	 * @return
	 */
	private String getIconAreaWidth(ReservationSpecificEquipmentDto rDto) {
		String width = "";
		Integer w = 15;
		Integer cnt = 0;
		/*
		if(rDto.isNominateFlg()) cnt++;
		if(rDto.isTentativeFlg()) {
			cnt++;
		} else {
			if(!rDto.isManagerRegFlg()) cnt++;
			if(null != rDto.getTentativeDataKbn()) cnt++;
		}
		*/

		if(rDto.isRseNominateFlg()) cnt++;
		if(!rDto.isRseManagerRegFlg()) cnt++;

		BigDecimal bdW = new BigDecimal(w);
		bdW = bdW.multiply(new BigDecimal(cnt));
		if(cnt > 0) {
			width = "width:" + String.valueOf(bdW.intValue()) + "px";
		}
		return width;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * LiveMembersアイコン表示判定
	 * @return
	 */
	public boolean isLiveMembers() {
		//該当予約を取得
		ReservationSpecificEquipmentDto rDto = this.reservationSpecificEquipmentDtoItems.get(this.reservationSpecificEquipmentDtoIndex);
		//if(!rDto.isTentativeFlg() && !rDto.isManagerRegFlg()) return true;
		if(!rDto.isRseManagerRegFlg()) return true;
		return false;
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String getreserveNote_leftStyle(){
		Integer width = this.timelyItems.size() * 104 + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

}
