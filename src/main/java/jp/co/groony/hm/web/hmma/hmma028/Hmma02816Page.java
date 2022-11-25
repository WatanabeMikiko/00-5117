/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.TreatmentTimeDto;
import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-商品工程担当者
 *
 * @author ikemoto
 *
 */
public class Hmma02816Page extends Hmma028Page {

	/**
	 * 顧客 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_US_MAN = "icoManUS";
	/**
	 * 顧客 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_US_WOMAN = "icoWomanUS";
	/**
	 * 顧客 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_US_OTHER = "icoOthersexUS";

	/**
	 * スタッフ 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";
	/**
	 * 商品担当者未選択のselectBoxで使用
	 *
	 * メイン担当が未設定の場合に商品担当者を必須でなくしたいので
	 * この値をselectBoxの最初に追加した
	 */
	private static final String SELECT_GOODS_TANTOU_LAVEL = "選択してください";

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage;
	
	/**
	 * 顧客HPアドレス
	 */
	@PageScope
	public String kyaHpUrl;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;
	@PageScope
	public int goodsTantouReservationDetailsDtoIndex;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 予約時商品金額(税込)
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer reservationGoodsPrice;

	/**
	 * 予約時商品担当者ID
	 */
	@PageScope
	@Required
	public String reservationGoodsTantouId;

	/**
	 * 予約時商品担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> reservationGoodsTantouIdItems;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	@PageScope
	public boolean reservationPriceInputFlg;

	/**
	 * 商品工程リスト
	 */
	@PageScope
	public List<ProcessDetailsDto> processDetailsDtoItems;
	@PageScope
	public int processDetailsDtoIndex;

	/**
	 * 分配余り付与フラグを付けたスタッフのインデックス
	 */
	@PageScope
	public Integer rpcPowerFlgIndex;

	/**
	 * 商品工程担当リスト
	 */
	@PageScope
	public List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoItems;
	@PageScope
	public int reservationGoodsProcessChargeDtoIndex;

	/**
	 * 工程ID
	 */
	@PageScope
	public Integer processId;
	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;
	/**
	 * 施術担当者ID
	 */
	@PageScope
	public String processHaUserId;

	/**
	 * 施術担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> processHaUserIdItems;

	/**
	 * 分配余り付与フラグ
	 */
	@PageScope
	public boolean rpcPowerFlg;

	/**
	 * 売上分配
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer rpcSaleProceeds;
	/**
	 * 作業ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0")
	public Float rpcWorkPoint;
	/**
	 * 商品工程施術担当者連番
	 */
	@PageScope
	public Integer reservationGoodsProcessChargeNo;
	/**
	 * 予約登録時工程詳細の金額分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer rpcMasterMoneyDivision;
	/**
	 * 予約登録時工程詳細の作業ポイント
	 */
	@PageScope
	public Integer rpcMasterWorkPoint;
	/**
	 * 予約登録時工程詳細の金額分配率区分（1:円、2:%）
	 */
	@PageScope
	public Integer rpcMasterMoneyDivisionKbn;

	/**
	 * 測定施術時間
	 */
	@PageScope
	TreatmentTimeDto treatmentTimeDto;

	/**
	 * 測定施術時間商品工程
	 */
	@PageScope
	TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto;

	/**
	 * ストップウォッチ表示用施術時間
	 */
	@PageScope
	public String dispTreatmentTime;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

	/**
	 * ダイアログメッセージ表示フラグ
	 */
	@PageScope
	public boolean alertMessageFlg;

	/**
	 * submit後のスクロール位置
	 */
	@PageScope
	public Integer scrollYVal;



/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String publicKaiinNo;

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
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	/**
	 * 予約詳細リスト（バックアップ）
	 */
	@PageScope
	public List<ReservationDetailsDto> bkReservationDetailsDtoItems;


	/**
	 * メイン担当者ID
	 */
	@PageScope
	public String tantouId;

	/**
	 * メイン担当者名
	 */
	@PageScope
	public String tantouName;

	/**
	 * メイン担当者性別
	 */
	@PageScope
	public String tantouSex;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02816Logic hmma02816Logic;

	/**
	 * 担当休日判定ロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {

		if (this.goodsTantouReservationDetailsDtoItems != null) {

			//担当者リストをバックアップする
			this.bkReservationDetailsDtoItems = new ArrayList<ReservationDetailsDto>();
			ReservationDetailsDto bkReservationDetailsDto = null;
			ProcessDetailsDto kbProcessDetailsDto = null;
			ReservationGoodsProcessChargeDto bkReservationGoodsProcessChargeDto = null;
			TreatmentTimeDto bkTreatmentTimeDto = null;
			TreatmentTimeGoodsProcessDto bkTreatmentTimeGoodsProcessDto = null;
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {

				bkReservationDetailsDto = new ReservationDetailsDto();
				bkReservationDetailsDto.setCompanyCd(reservationDetailsDto.getCompanyCd());
				bkReservationDetailsDto.setOfficeCd(reservationDetailsDto.getOfficeCd());
				bkReservationDetailsDto.setTermId(reservationDetailsDto.getTermId());
				bkReservationDetailsDto.setReservationCd(reservationDetailsDto.getReservationCd());
				bkReservationDetailsDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd());
				bkReservationDetailsDto.setGoodsId(reservationDetailsDto.getGoodsId());
				bkReservationDetailsDto.setGoodsName(reservationDetailsDto.getGoodsName());
            	bkReservationDetailsDto.setReservationGoodsPrice(reservationDetailsDto.getReservationGoodsPrice());
            	bkReservationDetailsDto.setReservationPriceInputFlg(reservationDetailsDto.isReservationPriceInputFlg());
        		bkReservationDetailsDto.setReservationOtherGoodsNo(reservationDetailsDto.getReservationOtherGoodsNo());
        		bkReservationDetailsDto.setReservationGoodsTantouId(reservationDetailsDto.getReservationGoodsTantouId());
        		bkReservationDetailsDto.setReservationGoodsTantouName(reservationDetailsDto.getReservationGoodsTantouName());
        		bkReservationDetailsDto.setReservationGoodsAmount(reservationDetailsDto.getReservationGoodsAmount());
        		bkReservationDetailsDto.setWorkingHours(reservationDetailsDto.getWorkingHours());
        		if(reservationDetailsDto.getTreatmentTimeDto() != null) {
        			TreatmentTimeDto treatmentTimeDto = reservationDetailsDto.getTreatmentTimeDto();
        			bkTreatmentTimeDto = new TreatmentTimeDto();
        			bkTreatmentTimeDto.setCompanyCd(treatmentTimeDto.getCompanyCd());
        			bkTreatmentTimeDto.setOfficeCd(treatmentTimeDto.getOfficeCd());
        			bkTreatmentTimeDto.setTermId(treatmentTimeDto.getTermId());
        			bkTreatmentTimeDto.setReservationCd(treatmentTimeDto.getReservationCd());
        			bkTreatmentTimeDto.setReservationDetailsCd(treatmentTimeDto.getReservationDetailsCd());
        			bkTreatmentTimeDto.setZikkouFlag(treatmentTimeDto.isZikkouFlag());
        			bkTreatmentTimeDto.setTreatmentStartTime(treatmentTimeDto.getTreatmentStartTime());
        			bkTreatmentTimeDto.setTreatmentTime(treatmentTimeDto.getTreatmentTime());

        			bkReservationDetailsDto.setTreatmentTimeDto(bkTreatmentTimeDto);
        		}



        		if (reservationDetailsDto.getReservationSpecificEquipmentDtoItems() != null) {
        			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
        			for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {
        				reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
        			}
        			bkReservationDetailsDto.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
        		}

        		if (reservationDetailsDto.getProcessDetailsDtoItems() != null ) {
        			bkReservationDetailsDto.setProcessDetailsDtoItems(new ArrayList<ProcessDetailsDto>());

            		for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
            			kbProcessDetailsDto = new ProcessDetailsDto();
                    	kbProcessDetailsDto.setCompanyCd(processDetailsDto.getCompanyCd());
                    	kbProcessDetailsDto.setOfficeCd(processDetailsDto.getOfficeCd());
                    	kbProcessDetailsDto.setPrcGoodsId(processDetailsDto.getPrcGoodsId());
                    	kbProcessDetailsDto.setProcessId(processDetailsDto.getProcessId());
                    	kbProcessDetailsDto.setDispOrder(processDetailsDto.getDispOrder());
                    	kbProcessDetailsDto.setMoneyDivision(processDetailsDto.getMoneyDivision());
                    	kbProcessDetailsDto.setWorkPoint(processDetailsDto.getWorkPoint());
                    	kbProcessDetailsDto.setDeleteFlg(processDetailsDto.isDeleteFlg());
                    	kbProcessDetailsDto.setMoneyDivisionKbn(processDetailsDto.getMoneyDivisionKbn());
                    	kbProcessDetailsDto.setProcessName(processDetailsDto.getProcessName());
                    	bkReservationDetailsDto.getProcessDetailsDtoItems().add(kbProcessDetailsDto);
                    	if (processDetailsDto.getReservationGoodsProcessChargeDtoItems() != null) {
                    		kbProcessDetailsDto.setReservationGoodsProcessChargeDtoItems(new ArrayList<ReservationGoodsProcessChargeDto>());

                        	for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
                        		bkReservationGoodsProcessChargeDto = new ReservationGoodsProcessChargeDto();
                            	bkReservationGoodsProcessChargeDto.setCompanyCd(reservationGoodsProcessChargeDto.getCompanyCd());
                            	bkReservationGoodsProcessChargeDto.setOfficeCd(reservationGoodsProcessChargeDto.getOfficeCd());
                            	bkReservationGoodsProcessChargeDto.setTermId(reservationGoodsProcessChargeDto.getTermId());
                            	bkReservationGoodsProcessChargeDto.setReservationCd(reservationGoodsProcessChargeDto.getReservationCd());
                            	bkReservationGoodsProcessChargeDto.setGoodsId(reservationGoodsProcessChargeDto.getGoodsId());
                            	bkReservationGoodsProcessChargeDto.setProcessId(reservationGoodsProcessChargeDto.getProcessId());
                            	bkReservationGoodsProcessChargeDto.setProcessName(reservationGoodsProcessChargeDto.getProcessName());
                            	bkReservationGoodsProcessChargeDto.setProcessHaUserId(reservationGoodsProcessChargeDto.getProcessHaUserId());
                            	bkReservationGoodsProcessChargeDto.setProcessHaUserName(reservationGoodsProcessChargeDto.getProcessHaUserName());
                            	bkReservationGoodsProcessChargeDto.setRpcPowerFlg(reservationGoodsProcessChargeDto.isRpcPowerFlg());
                            	bkReservationGoodsProcessChargeDto.setRpcSaleProceeds(reservationGoodsProcessChargeDto.getRpcSaleProceeds());
                            	bkReservationGoodsProcessChargeDto.setRpcWorkPoint(reservationGoodsProcessChargeDto.getRpcWorkPoint());
                            	bkReservationGoodsProcessChargeDto.setRpcDeleteFlg(reservationGoodsProcessChargeDto.isRpcDeleteFlg());
                            	bkReservationGoodsProcessChargeDto.setReservationDetailsCd(reservationGoodsProcessChargeDto.getReservationDetailsCd());
                            	bkReservationGoodsProcessChargeDto.setReservationGoodsProcessChargeNo(reservationGoodsProcessChargeDto.getReservationGoodsProcessChargeNo());
                            	bkReservationGoodsProcessChargeDto.setRpcMasterDispOrder(reservationGoodsProcessChargeDto.getRpcMasterDispOrder());
                            	bkReservationGoodsProcessChargeDto.setRpcMasterMoneyDivision(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivision());
                            	bkReservationGoodsProcessChargeDto.setRpcMasterWorkPoint(reservationGoodsProcessChargeDto.getRpcMasterWorkPoint());
                            	bkReservationGoodsProcessChargeDto.setRpcMasterMoneyDivisionKbn(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivisionKbn());

                            	bkReservationGoodsProcessChargeDto.setRegUser(reservationGoodsProcessChargeDto.getRegUser());
                            	bkReservationGoodsProcessChargeDto.setRegDate(reservationGoodsProcessChargeDto.getRegDate());
                            	bkReservationGoodsProcessChargeDto.setUpdUser(reservationGoodsProcessChargeDto.getUpdUser());
                            	bkReservationGoodsProcessChargeDto.setTimestamp(reservationGoodsProcessChargeDto.getTimestamp());
                            	if(reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto() != null){
                            		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
                            		bkTreatmentTimeGoodsProcessDto = new TreatmentTimeGoodsProcessDto();
                            		bkTreatmentTimeGoodsProcessDto.setCompanyCd(treatmentTimeGoodsProcessDto.getCompanyCd());
                            		bkTreatmentTimeGoodsProcessDto.setOfficeCd(treatmentTimeGoodsProcessDto.getOfficeCd());
                            		bkTreatmentTimeGoodsProcessDto.setTermId(treatmentTimeGoodsProcessDto.getTermId());
                            		bkTreatmentTimeGoodsProcessDto.setReservationCd(treatmentTimeGoodsProcessDto.getReservationCd());
                        			bkTreatmentTimeGoodsProcessDto.setReservationDetailsCd(treatmentTimeGoodsProcessDto.getReservationDetailsCd());
                        			bkTreatmentTimeGoodsProcessDto.setReservationGoodsProcessChargeNo(treatmentTimeGoodsProcessDto.getReservationGoodsProcessChargeNo());
                        			bkTreatmentTimeGoodsProcessDto.setZikkouFlag(treatmentTimeGoodsProcessDto.isZikkouFlag());
                        			bkTreatmentTimeGoodsProcessDto.setTreatmentStartTime(treatmentTimeGoodsProcessDto.getTreatmentStartTime());
                        			bkTreatmentTimeGoodsProcessDto.setTreatmentTime(treatmentTimeGoodsProcessDto.getTreatmentTime());

                            		bkReservationGoodsProcessChargeDto.setTreatmentTimeGoodsProcessDto(bkTreatmentTimeGoodsProcessDto);
                            	}


                        		kbProcessDetailsDto.getReservationGoodsProcessChargeDtoItems().add(bkReservationGoodsProcessChargeDto);
                        	}
                    	}
            		}
        		}
				this.bkReservationDetailsDtoItems.add(bkReservationDetailsDto);
			}
		}
		
		// 顧客取得
		KokyakuDto kokyakuDto = this.hmma02816Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(),
				this.kokyakuCd);
		// 顧客取得できなかった場合（基本的にありえないはず）
		if (kokyakuDto == null) {
			// ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			return null;
		}
		// 顧客のHPアドレスを保持する
		this.kyaHpUrl = kokyakuDto.getKyaHpUrl();

		//スタッフのselect用リスト作成
		this.reservationGoodsTantouIdItems = new ArrayList<FormListDto>();
		this.processHaUserIdItems = new ArrayList<FormListDto>();
		if (this.tantouIdItems != null) {
			FormListDto formListDto = null;
			boolean mainTantouFlg = false;
    		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {
    			//予約可能時間外のヘルプスタッフはリストに入れない
				int nExistOffice = this.hmma02816Logic.existByHaUserIdOfficeCd(this.getHansokuUserDto().getCompanyCd(), officeCd, hansokuUserExpReservationDto.getHaUserId());
				boolean isHelpUser = nExistOffice == 0 ? true:false;
				boolean isAddUser = true;
				if (isHelpUser){
	    			// 自店舗ヘルプ担当者を取得する
	    			List<HaUserHelpDto> lstHelpUser = this.hmma02816Logic.selectListByHelpUser(
	    					this.getHansokuUserDto().getCompanyCd(), officeCd, hansokuUserExpReservationDto.getHaUserId(), reservationDate);

					for(HaUserHelpDto helpUserDto : lstHelpUser) {
						// ヘルプ担当者である場合、担当時間をチェックする
						if(!this.haUserHolidayLogic.isTimeScope(
								  helpUserDto.getHelpStartTime()
								, helpUserDto.getHelpEndTime()
								, this.reservationStartTime
								, this.reservationEndTime
								, reservationDate)) {
							isAddUser = false;
						}
					}
				}

				//自店舗スタッフ、および、ヘルプスタッフでヘルプ時間内の場合、スタッフのselect用リストに追加
				if (isAddUser){
	    			formListDto = new FormListDto(hansokuUserExpReservationDto.getHaUserName(), hansokuUserExpReservationDto.getHaUserId());
	    			this.reservationGoodsTantouIdItems.add(formListDto);
	    			this.processHaUserIdItems.add(formListDto);
				}
    			if (hansokuUserExpReservationDto.isSelectedPowerFlg()) {
    				mainTantouFlg = true;
    				//メイン担当を保持
    				this.tantouId = hansokuUserExpReservationDto.getHaUserId();
    				this.tantouName = hansokuUserExpReservationDto.getHaUserName();
    				this.tantouSex = hansokuUserExpReservationDto.getHaUserSex();
    			}
    		}
    		//メイン担当がいなければ商品担当は必須にしない（「選択してください」をselectの先頭に追加）
    		if (!mainTantouFlg) {
    			this.reservationGoodsTantouIdItems.add(0, new FormListDto(SELECT_GOODS_TANTOU_LAVEL, SELECT_GOODS_TANTOU_LAVEL));
    		}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//ストップウォッチの表示時間を設定
		if (this.goodsTantouReservationDetailsDtoItems != null) {
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
				TreatmentTimeDto ttDto = reservationDetailsDto.getTreatmentTimeDto();
				//商品のストップウォッチの表示時間取得
				String ttDispTime = this.hmma02816Logic.stopWatchSetDispTime(ttDto.getTreatmentStartTime(),ttDto.getTreatmentTime(),reservationDetailsDto.getDispTreatmentTime(),ttDto.isZikkouFlag());
				reservationDetailsDto.setDispTreatmentTime(ttDispTime);
				if (reservationDetailsDto.getProcessDetailsDtoItems() != null ) {
					for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
						if (processDetailsDto.getReservationGoodsProcessChargeDtoItems() != null) {
							for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
								if(reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto() != null) {
									TreatmentTimeGoodsProcessDto ttgpDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
									//商品工程のストップウォッチの表示時
									String ttgpDispTime = this.hmma02816Logic.stopWatchSetDispTime(ttgpDto.getTreatmentStartTime(),ttgpDto.getTreatmentTime(),reservationGoodsProcessChargeDto.getDispTreatmentTime(),ttgpDto.isZikkouFlag());
									reservationGoodsProcessChargeDto.setDispTreatmentTime(ttgpDispTime);
								}

							}

						}

					}
				}

			}
		}

		return null;
	}

	/**
	 * 商品工程の担当者行を追加
	 *
	 * @return
	 */
	public Class<?> doAddProcessTantou() {

		ProcessDetailsDto processDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex);

		ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto =
			processDetailsDto.getReservationGoodsProcessChargeDtoItems().get(this.reservationGoodsProcessChargeDtoIndex);

		ReservationGoodsProcessChargeDto addReservationGoodsProcessChargeDto = new ReservationGoodsProcessChargeDto();

        addReservationGoodsProcessChargeDto.setCompanyCd(reservationGoodsProcessChargeDto.getCompanyCd());
        addReservationGoodsProcessChargeDto.setOfficeCd(reservationGoodsProcessChargeDto.getOfficeCd());
        addReservationGoodsProcessChargeDto.setGoodsId(reservationGoodsProcessChargeDto.getGoodsId());
        addReservationGoodsProcessChargeDto.setProcessId(reservationGoodsProcessChargeDto.getProcessId());
        addReservationGoodsProcessChargeDto.setRpcMasterDispOrder(reservationGoodsProcessChargeDto.getRpcMasterDispOrder());
        addReservationGoodsProcessChargeDto.setRpcSaleProceeds(reservationGoodsProcessChargeDto.getRpcSaleProceeds());
        addReservationGoodsProcessChargeDto.setRpcMasterMoneyDivision(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivision());
        addReservationGoodsProcessChargeDto.setRpcWorkPoint(reservationGoodsProcessChargeDto.getRpcWorkPoint());
        addReservationGoodsProcessChargeDto.setRpcMasterWorkPoint(reservationGoodsProcessChargeDto.getRpcMasterWorkPoint());
        addReservationGoodsProcessChargeDto.setRpcMasterMoneyDivisionKbn(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivisionKbn());
        addReservationGoodsProcessChargeDto.setProcessName(reservationGoodsProcessChargeDto.getProcessName());
        addReservationGoodsProcessChargeDto.setRpcPowerFlg(reservationGoodsProcessChargeDto.isRpcPowerFlg());
		addReservationGoodsProcessChargeDto.setProcessHaUserId(null);
		addReservationGoodsProcessChargeDto.setProcessHaUserName(null);
		addReservationGoodsProcessChargeDto.setRpcPowerFlg(false);
		addReservationGoodsProcessChargeDto.setReservationGoodsProcessChargeNo(0);
		addReservationGoodsProcessChargeDto.setTreatmentTimeGoodsProcessDto(new TreatmentTimeGoodsProcessDto());

		this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().add(addReservationGoodsProcessChargeDto);


		//工程の分配率を再計算
		hmma02816Logic.setProcessDivision(
				processDetailsDto.getReservationGoodsProcessChargeDtoItems(),
				processDetailsDto.getProcessId(), processDetailsDto.getMoneyDivision(), processDetailsDto.getWorkPoint());

		return null;
	}

	/**
	 * 商品工程の担当者行を削除
	 *
	 * @return
	 */
	public Class<?> doSubProcessTantou() {

		ProcessDetailsDto processDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex);

		//分配余り付与スタッフならば最初の人に付ける
		if (processDetailsDto.getReservationGoodsProcessChargeDtoItems().get(this.reservationGoodsProcessChargeDtoIndex).isRpcPowerFlg()) {
			processDetailsDto.getReservationGoodsProcessChargeDtoItems().get(0).setRpcPowerFlg(true);
		}
		processDetailsDto.getReservationGoodsProcessChargeDtoItems().remove(this.reservationGoodsProcessChargeDtoIndex);

		//工程の分配率を再計算
		hmma02816Logic.setProcessDivision(
				processDetailsDto.getReservationGoodsProcessChargeDtoItems(),
				processDetailsDto.getProcessId(), processDetailsDto.getMoneyDivision(), processDetailsDto.getWorkPoint());

		return null;
	}

	/**
	 * 分配余り付与するスタッフの変更
	 *
	 * @return
	 */
	public Class<?> doChangePowerFlg() {

		ProcessDetailsDto processDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex);

		List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoList = processDetailsDto.getReservationGoodsProcessChargeDtoItems();
		//工程の担当者が一人しかいない場合は終了
		if (reservationGoodsProcessChargeDtoList.size() == 1) {
			reservationGoodsProcessChargeDtoList.get(this.reservationGoodsProcessChargeDtoIndex).setRpcPowerFlg(true);
			return null;
		}

		//工程内全員の分配余り付与をOFF
		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : reservationGoodsProcessChargeDtoList) {
			reservationGoodsProcessChargeDto.setRpcPowerFlg(false);

		}
		//チェックされたスタッフの分配余り付与をON
		reservationGoodsProcessChargeDtoList.get(this.reservationGoodsProcessChargeDtoIndex).setRpcPowerFlg(true);

		//工程の分配率を再計算
		hmma02816Logic.setProcessDivision(
				processDetailsDto.getReservationGoodsProcessChargeDtoItems(),
				processDetailsDto.getProcessId(), processDetailsDto.getMoneyDivision(), processDetailsDto.getWorkPoint());

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doUpdate02816() {

		//ユーザIDが無ければ未選択にする
		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
			//商品担当
			if (GrStr.isBlank(reservationDetailsDto.getReservationGoodsTantouId())) {
				reservationDetailsDto.setReservationGoodsTantouName(null);

			//メイン担当がいない場合にselectBoxの「選択してください」を選んだ
			} else if (SELECT_GOODS_TANTOU_LAVEL.equals(reservationDetailsDto.getReservationGoodsTantouId())) {
				reservationDetailsDto.setReservationGoodsTantouName(null);
				reservationDetailsDto.setReservationGoodsTantouId(null);
			}

			for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
				for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
					//商品工程担当
					if (GrStr.isBlank(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
    					reservationGoodsProcessChargeDto.setProcessHaUserName(null);
    					reservationGoodsProcessChargeDto.setRpcPowerFlg(false);
       					reservationGoodsProcessChargeDto.setReservationGoodsProcessChargeNo(0);
					}
				}
			}
		}

    	//商品工程の担当者未設定チェック
		this.alertMessage =  hmma02816Logic.checkGoodsProcessTantou(this.goodsTantouReservationDetailsDtoItems);
		if (!GrStr.isBlank(this.alertMessage)) {
			this.alertMessageFlg = true;
			return null;
		}

		// メイン担当者が抜ける場合があるので補完
		if (GrStr.isBlank(this.tantouId) && !GrStr.isBlank(this.haUserId) && this.tantouIdItems != null && this.tantouIdItems.size() > 0) {
			this.tantouId = this.haUserId;
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(this.tantouIdItems.get(0).getCompanyCd(), this.tantouId);
			if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
				this.tantouName = hansokuUserDto.getHaUserName();
			}
		}

    	//メイン担当者が商品担当者に設定されていない
    	if (!GrStr.isBlank(this.tantouId)) {
        	boolean mainExistsFlg = false;
        	for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
        		if (this.tantouId.equals(reservationDetailsDto.getReservationGoodsTantouId())) {
        			mainExistsFlg = true;
        			break;
        		}
        	}
        	if (this.goodsTantouReservationDetailsDtoItems.size() > 0 && !mainExistsFlg) {
        		this.alertMessage = "メイン担当者(" + this.tantouName + ")が商品担当者として設定されていません。\n\nメイン担当者が1つ以上の商品を担当するように変更してください。";
    			this.alertMessageFlg = true;
    			return null;
        	}
			// 商品の担当をメイン担当者に限定する対応
			if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "responsible.main.only"), HmConst.PARAM_ON)) {
				mainExistsFlg = false;
				for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
					if (!this.tantouId.equals(reservationDetailsDto.getReservationGoodsTantouId())) {
						mainExistsFlg = true;
						break;
					}
					for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
						for (ReservationGoodsProcessChargeDto reservationGoodsProcessChardeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
							if (reservationGoodsProcessChardeDto != null && reservationGoodsProcessChardeDto.getProcessHaUserId() != null) {
								if (!this.tantouId.equals(reservationGoodsProcessChardeDto.getProcessHaUserId())) {
									mainExistsFlg = true;
									break;
								}
							}
						}
					}
				}
				if (this.goodsTantouReservationDetailsDtoItems.size() > 0 && mainExistsFlg) {
					this.alertMessage = "メイン担当者(" + this.tantouName + ")以外の商品担当者が設定されています。\n\nメイン担当者のみが商品を担当するように変更してください。";
					this.alertMessageFlg = true;
					return null;
				}
			}
    	}

		//商品担当者の名前保存
		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
			if (reservationDetailsDto.getReservationGoodsTantouId() == null) {
				continue;
			}
			for (FormListDto formListDto : this.reservationGoodsTantouIdItems) {
    			if (formListDto.getValue() != null && formListDto.getValue().equals(reservationDetailsDto.getReservationGoodsTantouId())) {
    				reservationDetailsDto.setReservationGoodsTantouName(formListDto.getLabel());
    				break;
    			}
			}
		}

		//商品工程担当者の名前保存
		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
			for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
				for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
					if (reservationGoodsProcessChargeDto.getProcessHaUserId() == null) {
						continue;
					}
        			for (FormListDto formListDto : this.reservationGoodsTantouIdItems) {
            			if (formListDto.getValue().equals(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
            				reservationGoodsProcessChargeDto.setProcessHaUserName(formListDto.getLabel());
            				break;
            			}
        			}
				}
			}
		}

		//スタッフ毎の施術目安時間調整を設定
		this.hmma02816Logic.setAdjustmentTime(this.goodsTantouReservationDetailsDtoItems, this.getHansokuUserDto().getCompanyCd());

		//施術目安時間を取得
		Integer totalWorkingMinutes = 0;
		Calendar cal = null;
		Integer goodsWorkingHours;
		for (ReservationDetailsDto rdDto: this.goodsTantouReservationDetailsDtoItems) {
			cal = GrDate.cnvTimestamp2Calendar(rdDto.getWorkingHours());
			goodsWorkingHours = ((cal.get(Calendar.HOUR_OF_DAY) * 60) + cal.get(Calendar.MINUTE)) + rdDto.getAdjustmentTime();
			if(goodsWorkingHours < 0)goodsWorkingHours = 0;
			totalWorkingMinutes += goodsWorkingHours * rdDto.getReservationGoodsAmount();
		}

		//サービスの施術時間合計を求める（コースチケット）
		if(this.selectedSalesCourseTicketsDetailsDtoItems != null){
			for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems){
				if(salesCourseTicketsDetailsDto.getWorkingMins() != null){
					totalWorkingMinutes += GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
				}
			}
		}

        this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, totalWorkingMinutes);

//		//スタッフ毎の施術目安時間調整を設定、合計を取得
//		Integer adjustmentTimeTotal =
//			this.hmma02816Logic.setAdjustmentTime(this.goodsTantouReservationDetailsDtoItems, this.getHansokuUserDto().getCompanyCd());
//		this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationEndTime, adjustmentTimeTotal);
//
//		if(this.reservationStartTime.compareTo(this.reservationEndTime) >= 0){
//			this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, this.getResevationDefaultMinute());
//		}

		this.bkReservationDetailsDtoItems = null;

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
		//担当者リストをバックアップから戻す
		this.goodsTantouReservationDetailsDtoItems = null;
		this.goodsTantouReservationDetailsDtoItems = this.bkReservationDetailsDtoItems;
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
	 * スタッフ追加ボタンオンクリックイベント
	 * @return
	 */
	public String getdoAddProcessTantouLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doAddProcessTantou');";
	}

	/**
	 * スタッフ削除ボタンオンクリックイベント
	 * @return
	 */
	public String getdoSubProcessTantouLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doSubProcessTantou');";
	}

	/**
	 * 分配余り付与フラグオンクリックイベント
	 * @return
	 */
	public String getRpcPowerFlgOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doChangePowerFlg');";
	}

	/**
	 * 工程名の表示切替
	 *
	 * @return
	 */
	public boolean isProcess() {

		if (this.reservationGoodsProcessChargeDtoIndex == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 工程名のRowspan
	 * @return
	 */
	public String getProcessRowspan() {

		List<ProcessDetailsDto> processDetailsDtoList = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems();
		if (processDetailsDtoList == null || processDetailsDtoList.size() == 0) {
			return "1";
		}
		return String.valueOf(this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().size());
	}

	/**
	 * 売上分配未登録
	 *
	 * @return
	 */
	public boolean isNullRpcSaleProceeds() {

		List<ProcessDetailsDto> processDetailsDtoList = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems();
		if (processDetailsDtoList == null || processDetailsDtoList.size() == 0) {
			return true;
		}

		if (this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getRpcSaleProceeds() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業ポイント未登録
	 *
	 * @return
	 */
	public boolean isNullRpcWorkPoint() {

		List<ProcessDetailsDto> processDetailsDtoList = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems();
		if (processDetailsDtoList == null || processDetailsDtoList.size() == 0) {
			return true;
		}

		if (this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getRpcWorkPoint() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 分配単位が円
	 *
	 * @return
	 */
	public boolean isDivisionYen() {

		List<ProcessDetailsDto> processDetailsDtoList = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems();
		if (processDetailsDtoList == null || processDetailsDtoList.size() == 0) {
			return true;
		}

		if (this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getRpcMasterMoneyDivisionKbn() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 工程の最初
	 *
	 * @return
	 */
	public boolean isProcessIndex0() {

		if (this.reservationGoodsProcessChargeDtoIndex == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 分配余り付与フラグの表示切替
	 * スタッフが工程に一人なら非表示
	 *
	 * @return
	 */
	public boolean isDspPowerFlg() {

		ProcessDetailsDto processDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex);

		if (processDetailsDto.getReservationGoodsProcessChargeDtoItems().size() == 1) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客 Icon スタイルクラス
	 * @return クラス名
	 */
	public String geticoSexUSStyleClass(){
		// 性別判定
		if(GrStr.isBlank(this.kyaSex))
			return ICO_SEX_US_OTHER;
		else if (this.kyaSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_US_MAN;
		else if (this.kyaSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_US_WOMAN;

		return ICO_SEX_US_OTHER;
	}

	/**
	 * スタッフ Icon スタイルクラス
	 * @return クラス名
	 */
	public String geticoSexEPStyleClass(){
		// 性別判定
		if(GrStr.isBlank(this.haUserSex))
			return ICO_SEX_EP_OTHER;
		else if (this.haUserSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_EP_MAN;
		else if (this.haUserSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_EP_WOMAN;

		return ICO_SEX_EP_OTHER;
	}

	/**
	 * ストップウォッチ スタイル
	 */
	public String getGchargeWdtMTModeStyle(){
		if(isMeasureTimeMode() == true) {
			return "width:235px; text-align:right;";
		} else {
			return "";
		}
	}

	/**
	 * ストップウォッチ スタイル
	 */
	public String getGnameWdtMTModeStyle(){
		if(isMeasureTimeMode() == true) {
			return "width:230px;";
		} else {
			return "";
		}
	}

	/**
	 * ストップウォッチが実行中かどうか
	 * @return
	 */
	public boolean isTimerZikkou() {
		TreatmentTimeDto treatmentTimeDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getTreatmentTimeDto();
		if (treatmentTimeDto.isZikkouFlag()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ストップウォッチが実行中かどうか(商品工程)
	 * @return
	 */
	public boolean isGdsPrcTimerZikkou() {
		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getTreatmentTimeGoodsProcessDto();
		if (treatmentTimeGoodsProcessDto.isZikkouFlag()) {
			return true;
		} else {
			return false;
		}
	}


	/**
	 * ストップウォッチスタート時の処理
	 * @return
	 */
	public Class<?> doStopWatchStart() {
		TreatmentTimeDto treatmentTimeDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getTreatmentTimeDto();
		//タイマーの実行フラグを切替え(スタート)
		treatmentTimeDto.setZikkouFlag(true);
		//タイマーの開始時刻として現在時刻を設定(ミリ秒以下切り捨て)
		treatmentTimeDto.setTreatmentStartTime(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND"));

		return null;
	}

	/**
	 * ストップウォッチストップ時の処理
	 * @return
	 */
	public Class<?> doStopWatchStop() {
		TreatmentTimeDto treatmentTimeDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getTreatmentTimeDto();
		treatmentTimeDto.setZikkouFlag(false);

		//スタート時刻を取得
		Timestamp startTime = treatmentTimeDto.getTreatmentStartTime();
		//現在時間の設定(ミリ秒以下切り捨て)
		Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
		//差の計算のためにミリ秒へ変換
		long startTimeMs = startTime.getTime();
		long nowTimeMs = nowTime.getTime();
		long treatmentTimeMs = 0;
		//測定施術時間の登録があればミリ秒で取得する
		if (treatmentTimeDto.getTreatmentTime() != null) {
			treatmentTimeMs= treatmentTimeDto.getTreatmentTime().getTime();
		}
		//経過時間を秒数として設定
		int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
		//Timestamp(0)を起点として測定時間として設定
		treatmentTimeDto.setTreatmentTime(GrDate.addSecondTimestamp(new Timestamp(0),timeDiff));

		return null;
	}

	/**
	 * ストップウォッチリセット時の処理
	 * @return
	 */
	public Class<?> doStopWatchReset() {
		ReservationDetailsDto reservationDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex);
		TreatmentTimeDto treatmentTimeDto = reservationDetailsDto.getTreatmentTimeDto();
		//一部を初期化
		treatmentTimeDto.setTreatmentTime(null);
		treatmentTimeDto.setTreatmentStartTime(null);
		reservationDetailsDto.setDispTreatmentTime(null);
		treatmentTimeDto.setZikkouFlag(false);
		return null;
	}

	/**
	 * ストップウォッチスタート時の処理(商品工程)
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchStart() {
		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getTreatmentTimeGoodsProcessDto();
		//タイマーの実行フラグを切替え(スタート)
		treatmentTimeGoodsProcessDto.setZikkouFlag(true);
		//タイマーの開始時刻として現在時刻を設定(ミリ秒以下切り捨て)
		treatmentTimeGoodsProcessDto.setTreatmentStartTime(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND"));

		return null;
	}

	/**
	 * ストップウォッチストップ時の処理(商品工程)
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchStop() {
		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getTreatmentTimeGoodsProcessDto();
		treatmentTimeGoodsProcessDto.setZikkouFlag(false);

		//スタート時刻を取得
		Timestamp startTime = treatmentTimeGoodsProcessDto.getTreatmentStartTime();
		//現在時間の設定(ミリ秒以下切り捨て)
		Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
		//差の計算のためにミリ秒へ変換
		long startTimeMs = startTime.getTime();
		long nowTimeMs = nowTime.getTime();
		long treatmentTimeMs = 0;
		//測定施術時間の登録があればミリ秒で取得する
		if (treatmentTimeGoodsProcessDto.getTreatmentTime() != null) {
			treatmentTimeMs= treatmentTimeGoodsProcessDto.getTreatmentTime().getTime();
		}
		//経過時間を秒数として設定
		int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
		//Timestamp(0)を起点として測定時間として設定
		treatmentTimeGoodsProcessDto.setTreatmentTime(GrDate.addSecondTimestamp(new Timestamp(0),timeDiff));

		return null;
	}

	/**
	 * ストップウォッチリセット時の処理(商品工程)
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchReset() {
		ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex);
		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
		//一部を初期化
		treatmentTimeGoodsProcessDto.setTreatmentTime(null);
		treatmentTimeGoodsProcessDto.setTreatmentStartTime(null);
		reservationGoodsProcessChargeDto.setDispTreatmentTime(null);
		treatmentTimeGoodsProcessDto.setZikkouFlag(false);
		return null;
	}

	/**
	 * ストップウォッチスタートクリックイベント
	 * @return
	 */
	public String getdoStopWatchStartLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":doStopWatchStart');";
	}

	/**
	 * ストップウォッチストップクリックイベント
	 * @return
	 */
	public String getdoStopWatchStopLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":doStopWatchStop');";
	}

	/**
	 * ストップウォッチリセットクリックイベント
	 * @return
	 */
	public String getdoStopWatchResetLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":doStopWatchReset');";
	}

	/**
	 * ストップウォッチスタートクリックイベント(商品工程)
	 * @return
	 */
	public String getdoGdsPrcStopWatchStartLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doGdsPrcStopWatchStart');";
	}

	/**
	 * ストップウォッチストップクリックイベント(商品工程)
	 * @return
	 */
	public String getdoGdsPrcStopWatchStopLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doGdsPrcStopWatchStop');";
	}

	/**
	 * ストップウォッチリセットクリックイベント(商品工程)
	 * @return
	 */
	public String getdoGdsPrcStopWatchResetLinkOnclick() {
		return 	"scrollSaveSubmit('hmma02816Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":processDetailsDtoItems:" + this.processDetailsDtoIndex + ":reservationGoodsProcessChargeDtoItems:" + this.reservationGoodsProcessChargeDtoIndex + ":doGdsPrcStopWatchReset');";
	}

	/**
	 * リセットボタンの表示切替え
	 * @return
	 */
	public boolean isResetActivity() {
		TreatmentTimeDto treatmentTimeDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getTreatmentTimeDto();
		if(treatmentTimeDto.getTreatmentStartTime() != null || treatmentTimeDto.getTreatmentTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * リセットボタンの表示切替え
	 * @return
	 */
	public boolean isGdsPrcResetActivity() {
		TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex).getProcessDetailsDtoItems().get(this.processDetailsDtoIndex).getReservationGoodsProcessChargeDtoItems().get(reservationGoodsProcessChargeDtoIndex).getTreatmentTimeGoodsProcessDto();
		if(treatmentTimeGoodsProcessDto.getTreatmentStartTime() != null || treatmentTimeGoodsProcessDto.getTreatmentTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客HPアドレス取得(ダイナミックプロパティ)
	 * @return 顧客HPアドレス文字列
	 */
	public String getKyaHpUrlLinkHref() {
		return this.kyaHpUrl;
	}
	
	/**
	 * 顧客HPアドレスを表示するビューティーラッシュカスタマイズか否か
	 * @return カスタマイズ設定有無
	 */
	public boolean isDispCustomerHpLink() {
		String param_value = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA02813_CUSTOMIZE_DISP_CUSTOMERS_HP_LINK);
		if (null == param_value || ! HmConst.PARAM_ON.equals(param_value) ) {
			return false;
		}
		return true;
	}

}
