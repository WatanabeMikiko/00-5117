/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeDto;
import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理ダイアログ ご予約 サービス 選択した商品表示フレーム
 * @author abe
 *
 */
public class Hmma02812Page extends Hmma028Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02812Logic hmma02812Logic;
	
	/**
	 * 商品管理共通ロジック
	 */
	public GoodsLogic goodsLogic;

	/**
	 * 予約詳細 Dto リスト
	 */
	@PageScope
	public List<ReservationDetailsDto> reservationDetailsItems;

	/**
	 * 予約詳細 Index
	 */
	@PageScope
	public Integer reservationDetailsIndex;

	/**
	 * 予約詳細 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * 予約詳細 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * 予約詳細 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 予約詳細 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;

	/**
	 * 予約詳細 施術目安時間調整
	 */
	@PageScope
	public Integer adjustmentTime;

	/**
	 * 画面で選択された商品ID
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
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;
	@PageScope
	public int selectedSalesCourseTicketsDetailsDtoIndex;
	
	/**
	 * 選択したチケット詳細
	 */
	@SubapplicationScope
	public List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems;
	@PageScope
	public int selectedSalesMonthlyMembershipFeeTicketsDtoIndex;

	/**
	 * コースチケット名
	 */
	@PageScope
	public String ticketName;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;
	@PageScope
	public int goodsTantouReservationDetailsDtoIndex;

	/**
	 * 予約時商品担当者名
	 */
	@PageScope
	public String reservationGoodsTantouName;

	/**
	 * 予約時商品数量
	 */
	@PageScope
	public Integer reservationGoodsAmount;

	/**
	 * 商品工程リスト
	 */
	@PageScope
	public List<ProcessDetailsDto> processDetailsDtoItems;
	@PageScope
	public int processDetailsDtoIndex;

	/**
	 * 予約時コースチケット商品担当者名
	 */
	@PageScope
	public String salesGoodsTantouName;

	/**
	 * コースチケット商品工程リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundDtoItems;
	@PageScope
	public int processRoundDtoIndex;

	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;

	/**
	 * 商品工程担当リスト
	 */
	@PageScope
	public List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoItems;
	@PageScope
	public int reservationGoodsProcessChargeDtoIndex;

	/**
	 * 商品工程担当リスト
	 */
	@PageScope
	public List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoItems;
	@PageScope
	public int reservationCourseTicketProcessChargeDtoIndex;

	/**
	 * 商品工程担当者名
	 */
	@PageScope
	public String processHaUserName;

	/**
	 * 予約特定機材リスト
	 */
	@PageScope
	public List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;
	@PageScope
	public int reservationSpecificEquipmentDtoIndex;

	/**
	 * 特定機材名
	 */
	@PageScope
	public String rseEquipmentName;

	/**
	 * 特定機材予約開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rseStartTime;

	/**
	 *特定機材予約終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rseEndTime;

	/**
	 * 特定機材 今回は使用しない
	 */
	@PageScope
	public boolean rseDeleteFlag;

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
    /* 画面保持項目									*/
    /*----------------------------------------------*/

	/**
	 * メイン担当者ID
	 * 商品の選択時にhmma02811から呼ばれるjavascript「doAddGoodsSelectGoodsProcessSubmit()」でセットされる
	 */
	@PageScope
	public String tantouId;

	/**
	 * メイン担当者名
	 * 商品の選択時にhmma02811から呼ばれるjavascript「doAddGoodsSelectGoodsProcessSubmit()」でセットされる
	 */
	@PageScope
	public String tantouName;

	/**
	 * 特定機材を使う商品が選択されていればtrue
	 */
	@SubapplicationScope
	public boolean specificEquipmentUseFlg;

	// 2018/9/24 追加
	/*
	 * 同一グループの商品を予約画面で不可設定
	 * 'on' = 不可、設定なし = 可能
	 */
	public String reservationGoodsGroupNotDouble;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.defaultMinute = this.getResevationDefaultMinute();

		// 2018/9/24 追加 (start)
		// on または OfficeCDをコンマ区切り = 同一グループの商品選択不可
		if(hmma02812Logic.getReservationGoodsDoubleFlg(this.getHansokuUserDto().getCompanyCd(), this.officeCd)){
			this.reservationGoodsGroupNotDouble = "on";
		} else {
			this.reservationGoodsGroupNotDouble = "off";
		}
		// 2018/9/24 追加 (end)

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//goodsIdItemsCntはhmma02804.htmlのsetRegistData()でhmma02812.htmlの商品件数を入れてる
		if (goodsIdItemsCnt == null) {

			ReservationDto reservationDto  = null;
			TentativeReservationDto tentativeReservationDto = null;
			List<HansokuUserExpReservationDto> huerList = null;
			boolean mflg = false;

			if(this.tentativeFlg) {
				// 仮予約
				tentativeReservationDto = this.hmma02812Logic.selectTentativeReservation(this.reservationCd);
				this.reservationDetailsItems = this.hmma02812Logic.selectTentativeReservationDetails(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
				if (tentativeReservationDto != null) {
					huerList = this.hmma02812Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(), this.officeCd, null, null, tentativeReservationDto.getReservationDate());
					if (tentativeReservationDto.getTantouId() != null) {
						for (HansokuUserExpReservationDto huerDto : huerList) {
							if (tentativeReservationDto.getTantouId().equals(huerDto.getHaUserId())) {
								mflg = true;
								break;
							}
						}
						//対応可能人数「0」・過去の担当者の場合
						if (!mflg) {
							tentativeReservationDto.setTantouId(null);
						}
						for (ReservationDetailsDto rdDto : this.reservationDetailsItems) {
							mflg = false;
							if (GrStr.isBlank(rdDto.getReservationGoodsTantouId())) continue;
							for (HansokuUserExpReservationDto huerDto : huerList) {
								if (rdDto.getReservationGoodsTantouId().equals(huerDto.getHaUserId())) {
									mflg = true;
									break;
								}
							}
							//対応可能人数「0」・過去の担当者の場合
							if (!mflg) {
								rdDto.setReservationGoodsTantouId(null);
								rdDto.setReservationGoodsTantouName(null);
							}
						}
					}
				}
			} else {
				//予約
				reservationDto = this.hmma02812Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
				//予約から商品を取得
	    		this.reservationDetailsItems = this.hmma02812Logic.selectReservationDetails(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
				if (reservationDto != null) {
					huerList = this.hmma02812Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(), this.officeCd, null, null, reservationDto.getReservationDate());
					if (reservationDto.getTantouId() != null) {
						for (HansokuUserExpReservationDto huerDto : huerList) {
							if (reservationDto.getTantouId().equals(huerDto.getHaUserId())) {
								mflg = true;
								break;
							}
						}
						//対応可能人数「0」・過去の担当者の場合
						if (!mflg) {
							reservationDto.setTantouId(null);
							reservationDto.setTantouName(null);
						}
					}
					for (ReservationDetailsDto rdDto : this.reservationDetailsItems) {
						mflg = false;
						if (GrStr.isBlank(rdDto.getReservationGoodsTantouId())) continue;
						for (HansokuUserExpReservationDto huerDto : huerList) {
							if (rdDto.getReservationGoodsTantouId().equals(huerDto.getHaUserId())) {
								mflg = true;
								break;
							}
						}
						//対応可能人数「0」・過去の担当者の場合
						if (!mflg) {
							rdDto.setReservationGoodsTantouId(null);
							rdDto.setReservationGoodsTantouName(null);
						}
					}
				}
			}

    		ReservationDetailsDto goodsTantouReservationDetailsDto = null;
    		List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeDtoList = null;
    		ProcessDetailsDto processDetailsDto = null;
    		this.goodsTantouReservationDetailsDtoItems = new ArrayList<ReservationDetailsDto>();
    		GoodsDetailsDto goodsDetailsDto = null;

    		for(ReservationDetailsDto rsvDetailsDto : reservationDetailsItems) {
    			if(true == GrStr.isBlank(rsvDetailsDto.getGoodsName())) {
    				// 商品グループによる古い予約は画面表示用に商品グループ名を商品名にコピーする。
    				rsvDetailsDto.setGoodsName(rsvDetailsDto.getGoodsGroupName());
    			}

    			//商品担当者がない場合はメイン担当者を設定
    			if(this.tentativeFlg) {
    				if(null != tentativeReservationDto
    						&&!GrStr.isBlank(tentativeReservationDto.getTantouId())) {
	    				if (GrStr.isBlank(rsvDetailsDto.getReservationGoodsTantouId())) {
	    					rsvDetailsDto.setReservationGoodsTantouId(tentativeReservationDto.getTantouId());
	    					rsvDetailsDto.setReservationGoodsTantouName(
	    							hmma02812Logic.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(), rsvDetailsDto.getReservationGoodsTantouId(), this.openDate));
	    				}
    				}
    			} else {
	    			if (reservationDto != null && !GrStr.isBlank(reservationDto.getTantouId())) {
	    				if (GrStr.isBlank(rsvDetailsDto.getReservationGoodsTantouId())) {
	    					rsvDetailsDto.setReservationGoodsTantouId(reservationDto.getTantouId());
	    					rsvDetailsDto.setReservationGoodsTantouName(reservationDto.getTantouName());
	    				}
	    			}
    			}

    			//商品担当者
    			goodsTantouReservationDetailsDto = new ReservationDetailsDto();
				goodsTantouReservationDetailsDto.setCompanyCd(rsvDetailsDto.getCompanyCd());
				goodsTantouReservationDetailsDto.setOfficeCd(rsvDetailsDto.getOfficeCd());
				goodsTantouReservationDetailsDto.setTermId(rsvDetailsDto.getTermId());
				goodsTantouReservationDetailsDto.setReservationCd(rsvDetailsDto.getReservationCd());
				goodsTantouReservationDetailsDto.setReservationDetailsCd(rsvDetailsDto.getReservationDetailsCd());
				goodsTantouReservationDetailsDto.setGoodsId(rsvDetailsDto.getGoodsId());
				goodsTantouReservationDetailsDto.setGoodsName(rsvDetailsDto.getGoodsName());
				//商品グループ
				goodsTantouReservationDetailsDto.setGoodsGroup(rsvDetailsDto.getGoodsGroup());
            	goodsTantouReservationDetailsDto.setReservationGoodsPrice(rsvDetailsDto.getReservationGoodsPrice());
            	goodsTantouReservationDetailsDto.setReservationPriceInputFlg(rsvDetailsDto.isReservationPriceInputFlg());
        		goodsTantouReservationDetailsDto.setReservationOtherGoodsNo(rsvDetailsDto.getReservationOtherGoodsNo());
        		goodsTantouReservationDetailsDto.setReservationGoodsTantouId(rsvDetailsDto.getReservationGoodsTantouId());
        		goodsTantouReservationDetailsDto.setReservationGoodsTantouName(rsvDetailsDto.getReservationGoodsTantouName());

        		//商品工程担当者の取得
				if(this.tentativeFlg) {
					//商品工程
					reservationGoodsProcessChargeDtoList = this.hmma02812Logic.getReservationGoodsProcessChargeList(
							rsvDetailsDto.getCompanyCd(), rsvDetailsDto.getOfficeCd(), rsvDetailsDto.getGoodsId());
				} else {
					reservationGoodsProcessChargeDtoList = this.hmma02812Logic.selectGoodsProcessCharge(rsvDetailsDto.getCompanyCd(),
							rsvDetailsDto.getOfficeCd(), rsvDetailsDto.getTermId(), rsvDetailsDto.getReservationCd().intValue(),
							rsvDetailsDto.getReservationDetailsCd().intValue());
				}

				//商品工程測定施術時間の取得
				if (reservationGoodsProcessChargeDtoList != null && reservationGoodsProcessChargeDtoList.size() > 0) {
					for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : reservationGoodsProcessChargeDtoList) {
						reservationGoodsProcessChargeDto.setTreatmentTimeGoodsProcessDto(this.hmma02812Logic.getTreatmentTimeGoodsProcess(reservationGoodsProcessChargeDto));
						if(reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto() == null) {
							reservationGoodsProcessChargeDto.setTreatmentTimeGoodsProcessDto(new TreatmentTimeGoodsProcessDto());
						}
					}
				}

                //商品工程担当者が未設定ならば商品金額を最新にする
                boolean existsFlg = false;
                for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : reservationGoodsProcessChargeDtoList) {
                	if (reservationGoodsProcessChargeDto.getProcessHaUserId() != null) {
                		existsFlg = true;
                		break;
                	}
				}
                if (!existsFlg) {
                	//商品金額の取得
                	goodsDetailsDto = this.hmma02812Logic.getGoodsDetailsDto(rsvDetailsDto.getCompanyCd(),
                			rsvDetailsDto.getOfficeCd(), rsvDetailsDto.getGoodsId());
                	if (goodsDetailsDto != null) {
	                    if (goodsDetailsDto.getGddGoodsPrice() == null) {
	                    	goodsTantouReservationDetailsDto.setReservationGoodsPrice(null);
	                    } else {
	                    	goodsTantouReservationDetailsDto.setReservationGoodsPrice(goodsLogic.getTaxInPrice(
	                    			rsvDetailsDto.getCompanyCd(), rsvDetailsDto.getGoodsId(), rsvDetailsDto.getOfficeCd()));
	                    }
	                    goodsTantouReservationDetailsDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());

	                	//その他商品番号（会計時に同じ商品IDが追加されるため必要）
	                	if (goodsTantouReservationDetailsDto.isReservationPriceInputFlg()) {
	                		goodsTantouReservationDetailsDto.setReservationOtherGoodsNo(1);
	                	} else {
	                		goodsTantouReservationDetailsDto.setReservationOtherGoodsNo(0);
	                	}
	            		//作業時間
	            		if (goodsDetailsDto.getWorkingHours() != null) {
	    					goodsTantouReservationDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
	            		} else {
	    					goodsTantouReservationDetailsDto.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
	            		}
	            	} else {
	            		rsvDetailsDto.setGoodsId(ReservationLogic.GOODS_CANCEL_STR);
	            		rsvDetailsDto.setDeleteFlag(true);
	            		break;
                	}
                	goodsDetailsDto = null;
                }
				if(0 < reservationGoodsProcessChargeDtoList.size()) {
					// 税区分が税抜のとき売上時商品価格に消費税を加算
					if(HmConst.TAX_KBN_ZEINUKI.equals(goodsLogic.getTaxKbn(rsvDetailsDto.getCompanyCd(), rsvDetailsDto.getGoodsId(),
							rsvDetailsDto.getOfficeCd()))) {

						Integer sumCharge = 0;
						Integer price = null;
						//金額分配率区分:円で外税の場合、金額分配率(金額)に消費税追加
						for(ReservationGoodsProcessChargeDto rgpcDto : reservationGoodsProcessChargeDtoList) {
							if(null == rgpcDto.getRpcSaleProceeds() ||
									!HmConst.MONEY_DIVISION_PRICE.equals(rgpcDto.getRpcMasterMoneyDivisionKbn())) continue;
							price = goodsLogic.getTaxIn(rgpcDto.getCompanyCd(), rgpcDto.getGoodsId(), rgpcDto.getOfficeCd(),
									rgpcDto.getRpcMasterMoneyDivision());
							rgpcDto.setRpcSaleProceeds(price);
							sumCharge += price;
						}

						// 按分する
						if(0 != sumCharge) {
							Integer diff = goodsTantouReservationDetailsDto.getReservationGoodsPrice() - sumCharge;
							int pos = 0;
							while(diff != 0) {
								int plus = 1;
								if(diff < 0) plus = -1;
								ReservationGoodsProcessChargeDto rgpcDto = reservationGoodsProcessChargeDtoList.get(pos);
								rgpcDto.setRpcSaleProceeds(rgpcDto.getRpcSaleProceeds() + plus);
								diff -= plus;
								pos++;
								if(reservationGoodsProcessChargeDtoList.size() <= pos) pos = 0;
							}
						}
					}
				}

                //予約終了時間を作業時間から算出してるので、作業時間が無い場合は再設定
                if (goodsTantouReservationDetailsDto.getWorkingHours() == null) {
                	goodsDetailsDto = this.hmma02812Logic.getGoodsDetailsDto(rsvDetailsDto.getCompanyCd(), rsvDetailsDto.getOfficeCd(), rsvDetailsDto.getGoodsId());
                	if (goodsDetailsDto != null) {
	            		//作業時間
	            		if (goodsDetailsDto.getWorkingHours() != null) {
	    					goodsTantouReservationDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
	            		} else {
	    					goodsTantouReservationDetailsDto.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
	            		}
                	}
                	goodsDetailsDto = null;
                }

                //数量
                goodsTantouReservationDetailsDto.setReservationGoodsAmount(rsvDetailsDto.getReservationGoodsAmount());

        		//工程
				goodsTantouReservationDetailsDto.setProcessDetailsDtoItems(new ArrayList<ProcessDetailsDto>());
        		if (reservationGoodsProcessChargeDtoList != null && reservationGoodsProcessChargeDtoList.size() > 0) {
            		Integer preProcessId = null;
            		for(ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : reservationGoodsProcessChargeDtoList) {
            			//工程を作成
            			if (!reservationGoodsProcessChargeDto.getProcessId().equals(preProcessId)) {
							if (reservationGoodsProcessChargeDto.getProcessHaUserId() != null) {
								mflg = false;
								for (HansokuUserExpReservationDto huerDto : huerList) {
									if (reservationGoodsProcessChargeDto.getProcessHaUserId().equals(huerDto.getHaUserId())) {
										mflg = true;
										break;
									}
								}
								//対応可能人数「0」・過去の担当者の場合
								if (!mflg) {
									reservationGoodsProcessChargeDto.setProcessHaUserId(null);
									reservationGoodsProcessChargeDto.setProcessHaUserName(null);
								}
							}

                			processDetailsDto = new ProcessDetailsDto();
                        	processDetailsDto.setCompanyCd(reservationGoodsProcessChargeDto.getCompanyCd());
                        	processDetailsDto.setOfficeCd(reservationGoodsProcessChargeDto.getOfficeCd());
                        	processDetailsDto.setPrcGoodsId(reservationGoodsProcessChargeDto.getGoodsId());
                        	processDetailsDto.setProcessId(reservationGoodsProcessChargeDto.getProcessId());
                        	processDetailsDto.setDispOrder(reservationGoodsProcessChargeDto.getRpcMasterDispOrder());
                        	processDetailsDto.setMoneyDivision(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivision());
                        	processDetailsDto.setWorkPoint(reservationGoodsProcessChargeDto.getRpcMasterWorkPoint());
                        	processDetailsDto.setMoneyDivisionKbn(reservationGoodsProcessChargeDto.getRpcMasterMoneyDivisionKbn());
                        	processDetailsDto.setProcessName(reservationGoodsProcessChargeDto.getProcessName());
                        	processDetailsDto.setReservationGoodsProcessChargeDtoItems(new ArrayList<ReservationGoodsProcessChargeDto>());
            				goodsTantouReservationDetailsDto.getProcessDetailsDtoItems().add(processDetailsDto);
            			}
            			//商品工程担当者を追加
            			processDetailsDto.getReservationGoodsProcessChargeDtoItems().add(reservationGoodsProcessChargeDto);
            			preProcessId = reservationGoodsProcessChargeDto.getProcessId();
            		}
        		}

        		//測定施術時間取得
        		goodsTantouReservationDetailsDto.setTreatmentTimeDto(hmma02812Logic.getTreatmentTime(goodsTantouReservationDetailsDto));
        		if(goodsTantouReservationDetailsDto.getTreatmentTimeDto() == null){
        			goodsTantouReservationDetailsDto.setTreatmentTimeDto(new TreatmentTimeDto());
        		}

        		this.goodsTantouReservationDetailsDtoItems.add(goodsTantouReservationDetailsDto);

    		}

        	//予約特定機材リスト
    		if (this.goodsTantouReservationDetailsDtoItems != null) {
    			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
    				reservationDetailsDto.setReservationSpecificEquipmentDtoItems(this.hmma02812Logic.getReservationEquipmentByReservationGoods(reservationDetailsDto));
    			}
    		}

			// 予約からコースチケットを取得
			if (this.selectedSalesCourseTicketsDetailsDtoItems == null) {
				List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoList = null;

				this.selectedSalesCourseTicketsDetailsDtoItems = this.hmma02812Logic
						.getReservatedSalesCourseTicketsDetails(this.getHansokuUserDto().getCompanyCd(), this.officeCd,
								this.termId, this.reservationCd);

				// 予約特定機材リスト
				if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
					for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {

						// 商品担当者がない場合はメイン担当者を設定
						if (this.tentativeFlg) {
							if (null != tentativeReservationDto
									&& !GrStr.isBlank(tentativeReservationDto.getTantouId())) {
								if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
									salesCourseTicketsDetailsDto
											.setSalesGoodsTantouId(tentativeReservationDto.getTantouId());
									salesCourseTicketsDetailsDto.setSalesGoodsTantouName(hmma02812Logic
											.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(),
													salesCourseTicketsDetailsDto.getSalesGoodsTantouId(),
													this.openDate));
								}
							}
						} else {
							if (reservationDto != null && !GrStr.isBlank(reservationDto.getTantouId())) {
								if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
									salesCourseTicketsDetailsDto.setSalesGoodsTantouId(reservationDto.getTantouId());
									salesCourseTicketsDetailsDto
											.setSalesGoodsTantouName(reservationDto.getTantouName());
								}
							}
						}
						salesCourseTicketsDetailsDto.setReservationSpecificEquipmentDtoItems(this.hmma02812Logic
								.getReservationEquipmentByReservationCourseTickets(salesCourseTicketsDetailsDto));

						// 商品工程担当者の取得
						if (this.tentativeFlg) {
							// 商品工程
							reservationCourseTicketProcessChargeDtoList = this.hmma02812Logic
									.getReservationCourseTicketProcessChargeList(
											salesCourseTicketsDetailsDto.getCompanyCd(),
											salesCourseTicketsDetailsDto.getReserveOfficeCd(),
											salesCourseTicketsDetailsDto.getGoodsId(),
											salesCourseTicketsDetailsDto.getSalesRoundNo());
						} else {
							reservationCourseTicketProcessChargeDtoList = this.hmma02812Logic
									.selectCourseTicketProcessCharge(salesCourseTicketsDetailsDto.getCompanyCd(),
											salesCourseTicketsDetailsDto.getReserveOfficeCd(),
											salesCourseTicketsDetailsDto.getReserveTermId(),
											salesCourseTicketsDetailsDto.getReservationCd(),
											salesCourseTicketsDetailsDto.getSalesCourseTicketsNo(),
											salesCourseTicketsDetailsDto.getSalesRoundNo());
						}

						// 商品工程測定施術時間の取得
						if (reservationCourseTicketProcessChargeDtoList != null
								&& !reservationCourseTicketProcessChargeDtoList.isEmpty()) {
							for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
								reservationCourseTicketProcessChargeDto.setTreatmentTimeCourseTicketProcessDto(
										this.hmma02812Logic.getTreatmentTimeCourseTicketProcess(
												reservationCourseTicketProcessChargeDto));
								if (reservationCourseTicketProcessChargeDto
										.getTreatmentTimeCourseTicketProcessDto() == null) {
									reservationCourseTicketProcessChargeDto.setTreatmentTimeCourseTicketProcessDto(
											new TreatmentTimeCourseTicketProcessDto());
								}
							}

							// 商品工程担当者が未設定ならば商品金額を最新にする
							boolean existsFlg = false;
							for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
								if (reservationCourseTicketProcessChargeDto.getProcessHaUserId() != null) {
									existsFlg = true;
									break;
								}
							}
							if (!existsFlg) {
								// 商品金額の取得
								goodsDetailsDto = this.hmma02812Logic.getGoodsDetailsDto(
										salesCourseTicketsDetailsDto.getCompanyCd(),
										salesCourseTicketsDetailsDto.getOfficeCd(),
										salesCourseTicketsDetailsDto.getGoodsId());
								if (goodsDetailsDto != null) {
									if (goodsDetailsDto.getGddGoodsPrice() == null) {
										salesCourseTicketsDetailsDto.setAvailablePrice(null);
									} else {
										salesCourseTicketsDetailsDto.setAvailablePrice(
												goodsLogic.getTaxInPrice(salesCourseTicketsDetailsDto.getCompanyCd(),
														salesCourseTicketsDetailsDto.getGoodsId(),
														salesCourseTicketsDetailsDto.getOfficeCd()));
									}
									// salesCourseTicketsDetailsDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());

									// その他商品番号（会計時に同じ商品IDが追加されるため必要）
									// if (salesCourseTicketsDetailsDto.isReservationPriceInputFlg()) {
									// salesCourseTicketsDetailsDto.setReservationOtherGoodsNo(1);
									// } else {
									// salesCourseTicketsDetailsDto.setReservationOtherGoodsNo(0);
									// }
									// 作業時間
									if (goodsDetailsDto.getWorkingHours() != null) {
										salesCourseTicketsDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
									} else {
										salesCourseTicketsDetailsDto
												.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
									}
								} else {
									salesCourseTicketsDetailsDto.setGoodsId(ReservationLogic.GOODS_CANCEL_STR);
									break;
								}
								goodsDetailsDto = null;
							}

							if (0 < reservationCourseTicketProcessChargeDtoList.size()) {
								// 税区分が税抜のとき売上時商品価格に消費税を加算
								if (HmConst.TAX_KBN_ZEINUKI
										.equals(goodsLogic.getTaxKbn(salesCourseTicketsDetailsDto.getCompanyCd(),
												salesCourseTicketsDetailsDto.getGoodsId(),
												salesCourseTicketsDetailsDto.getOfficeCd()))) {

									Integer sumCharge = 0;
									Integer price = null;
									// 金額分配率区分:円で外税の場合、金額分配率(金額)に消費税追加
									for (ReservationCourseTicketProcessChargeDto rctpcDto : reservationCourseTicketProcessChargeDtoList) {
										if (null == rctpcDto.getRpcSaleProceeds() || !HmConst.MONEY_DIVISION_PRICE
												.equals(rctpcDto.getRpcMasterMoneyDivisionKbn()))
											continue;
										price = goodsLogic.getTaxIn(rctpcDto.getCompanyCd(), rctpcDto.getGoodsId(),
												rctpcDto.getOfficeCd(), rctpcDto.getRpcMasterMoneyDivision());
										rctpcDto.setRpcSaleProceeds(price);
										sumCharge += price;
									}

									// 按分する
									if (0 != sumCharge) {
										Integer diff = salesCourseTicketsDetailsDto.getAvailablePrice() - sumCharge;
										int pos = 0;
										while (diff != 0) {
											int plus = 1;
											if (diff < 0)
												plus = -1;
											ReservationCourseTicketProcessChargeDto rgpcDto = reservationCourseTicketProcessChargeDtoList
													.get(pos);
											rgpcDto.setRpcSaleProceeds(rgpcDto.getRpcSaleProceeds() + plus);
											diff -= plus;
											pos++;
											if (reservationCourseTicketProcessChargeDtoList.size() <= pos)
												pos = 0;
										}
									}
								}
							}
						}
						// 予約終了時間を作業時間から算出してるので、作業時間が無い場合は再設定
						if (salesCourseTicketsDetailsDto.getWorkingHours() == null) {
							goodsDetailsDto = this.hmma02812Logic.getGoodsDetailsDto(
									salesCourseTicketsDetailsDto.getCompanyCd(),
									salesCourseTicketsDetailsDto.getOfficeCd(),
									salesCourseTicketsDetailsDto.getGoodsId());
							if (goodsDetailsDto != null) {
								// 作業時間
								if (goodsDetailsDto.getWorkingHours() != null) {
									salesCourseTicketsDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
								} else {
									salesCourseTicketsDetailsDto
											.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
								}
							}
							goodsDetailsDto = null;
						}

						// 工程
						ProcessRoundDto processRoundDto = new ProcessRoundDto();
						salesCourseTicketsDetailsDto.setProcessRoundDtoItems(new ArrayList<ProcessRoundDto>());
						if (reservationCourseTicketProcessChargeDtoList != null
								&& reservationCourseTicketProcessChargeDtoList.size() > 0) {
							Integer preProcessId = null;
							for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
								// 工程を作成

								if (!reservationCourseTicketProcessChargeDto.getProcessId().equals(preProcessId)) {
									if (reservationCourseTicketProcessChargeDto.getProcessHaUserId() != null) {
										mflg = false;
										for (HansokuUserExpReservationDto huerDto : huerList) {
											if (reservationCourseTicketProcessChargeDto.getProcessHaUserId()
													.equals(huerDto.getHaUserId())) {
												mflg = true;
												break;
											}
										}
										// 対応可能人数「0」・過去の担当者の場合
										if (!mflg) {
											reservationCourseTicketProcessChargeDto.setProcessHaUserId(null);
											reservationCourseTicketProcessChargeDto.setProcessHaUserName(null);
										}
									}

									processRoundDto = new ProcessRoundDto();
									processRoundDto
											.setCompanyCd(reservationCourseTicketProcessChargeDto.getCompanyCd());
									processRoundDto.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
									processRoundDto.setPrcGoodsId(reservationCourseTicketProcessChargeDto.getGoodsId());
									processRoundDto
											.setPrcRoundNo(reservationCourseTicketProcessChargeDto.getSalesRoundNo());
									processRoundDto
											.setProcessId(reservationCourseTicketProcessChargeDto.getProcessId());
									processRoundDto.setDispOrder(
											reservationCourseTicketProcessChargeDto.getRpcMasterDispOrder());
									processRoundDto.setMoneyDivision(
											reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivision());
									processRoundDto.setWorkPoint(
											reservationCourseTicketProcessChargeDto.getRpcMasterWorkPoint());
									processRoundDto.setMoneyDivisionKbn(
											reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivisionKbn());
									processRoundDto
											.setProcessName(reservationCourseTicketProcessChargeDto.getProcessName());
									processRoundDto.setReservationCourseTicketProcessChargeDtoItems(
											new ArrayList<ReservationCourseTicketProcessChargeDto>());
									salesCourseTicketsDetailsDto.getProcessRoundDtoItems().add(processRoundDto);
								}
								// 商品工程担当者を追加
								processRoundDto.getReservationCourseTicketProcessChargeDtoItems()
										.add(reservationCourseTicketProcessChargeDto);
								preProcessId = reservationCourseTicketProcessChargeDto.getProcessId();
							}
						}

						// 測定施術時間取得
						salesCourseTicketsDetailsDto.setTreatmentTimeSalesCourseTicketDto(
								hmma02812Logic.getTreatmentTimeSalesCourseTicket(salesCourseTicketsDetailsDto));
						if (salesCourseTicketsDetailsDto.getTreatmentTimeSalesCourseTicketDto() == null) {
							salesCourseTicketsDetailsDto
									.setTreatmentTimeSalesCourseTicketDto(new TreatmentTimeSalesCourseTicketDto());
						}
					}
				}
			} else {
				// 商品担当者がない場合はメイン担当者を設定
				if (this.tentativeFlg) {
					if (null != tentativeReservationDto && !GrStr.isBlank(tentativeReservationDto.getTantouId())) {
						for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
							if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
								salesCourseTicketsDetailsDto
										.setSalesGoodsTantouId(tentativeReservationDto.getTantouId());
								salesCourseTicketsDetailsDto.setSalesGoodsTantouName(
										hmma02812Logic.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(),
												salesCourseTicketsDetailsDto.getSalesGoodsTantouId(), this.openDate));
							}
						}
					}
				} else {
					if (reservationDto != null && !GrStr.isBlank(reservationDto.getTantouId())) {
						for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
							if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
								salesCourseTicketsDetailsDto.setSalesGoodsTantouId(reservationDto.getTantouId());
								salesCourseTicketsDetailsDto.setSalesGoodsTantouName(reservationDto.getTantouName());
							}
						}
					}
				}
			}

    		//予約から月会費を取得
    		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems == null) {
        		this.selectedSalesMonthlyMembershipFeeTicketsDtoItems = this.hmma02812Logic.getReservatedSalesMonthlyMembershipFeeGoodsDetails(
        				this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);

        		//予約特定機材リスト
        		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
        			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
        				salesMonthlyMembershipFeeTicketsDto.setReservationSpecificEquipmentDtoItems(this.hmma02812Logic.getReservationEquipmentByReservationMonthlyTickets(salesMonthlyMembershipFeeTicketsDto));
        			}
        		}
    		}
		} else {

			//選択したリストから作成
			this.reservationDetailsItems = new ArrayList<ReservationDetailsDto>();
			if (goodsIdItemsCnt > 0) {
    			for (int i = 0; i < goodsIdItems.size(); i++) {
    				if (ReservationLogic.GOODS_CANCEL_STR.equals(goodsIdItems.get(i))) {
    					continue;
    				}
    				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
    				reservationDetailsDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
    				reservationDetailsDto.setOfficeCd(this.officeCd);
    				reservationDetailsDto.setTermId(this.termId);
    				reservationDetailsDto.setReservationCd(this.reservationCd);
    				reservationDetailsDto.setGoodsGroup(groupIdItems.get(i));
    				reservationDetailsDto.setGoodsId(goodsIdItems.get(i));
    				reservationDetailsDto.setGoodsName(goodsNameItems.get(i));
    				this.reservationDetailsItems.add(reservationDetailsDto);
    			}
			} else {

			}

		}

		//施術時間にスタッフ毎の施術目安時間調整を追加
		this.hmma02812Logic.setAdjustmentTime(this.goodsTantouReservationDetailsDtoItems, this.getHansokuUserDto().getCompanyCd());

		//施術時間にスタッフ毎の施術目安時間調整を追加
		this.hmma02812Logic.setAdjustmentTimeTicket(this.selectedSalesCourseTicketsDetailsDtoItems, this.getHansokuUserDto().getCompanyCd());

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}

	/**
	 * 商品の選択時にhmma02811から呼ばれる
	 * 今選択された商品、すでに選択済みの商品はgoodsIdItemsに入ってくる
	 *
	 * @return Class
	 */
	public Class<?> doAddGoodsSelectGoodsProcess() {

		if (this.goodsIdItems != null && this.goodsIdItems.size() > 0) {
			if (this.goodsTantouReservationDetailsDtoItems == null) {
				this.goodsTantouReservationDetailsDtoItems = new ArrayList<ReservationDetailsDto>();
			}
    		//予約詳細リスト（商品工程担当者が入ってる）に選択商品が無ければ追加
			int ignoreIndex = 1;
   			for (String goodsId : goodsIdItems) {
   				//this.goodsIdItems.size()個めまでのgoodsIdはスルーする。あるに決まっているので。
   				if (ignoreIndex < this.goodsIdItems.size()) {
   					ignoreIndex++;
   					continue;
   				}
   				boolean existsFlg = false;
   				int modIndex = 0;

   				for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
   					if (goodsId.equals(reservationDetailsDto.getGoodsId())) {
   						existsFlg = true;
   						//リストに登録済みの商品なので、以下の条件を満たしたときに数量を1加算する
   						//・99個選択済みではない
   						//・チャージ商品ではない
   						Integer amount = reservationDetailsDto.getReservationGoodsAmount();
   						GoodsDto goodsDto = this.hmma02812Logic.getGoodsDto(this.getHansokuUserDto().getCompanyCd(), goodsId);
   						if (amount.intValue() < HmConst.GOODS_AMOUNT_MAX && !("2".equals(goodsDto.getGdsTicketKbn()))) {
   	   						reservationDetailsDto.setReservationGoodsAmount(amount+1);

   	   						//特定機材の使用終了時間を「施術時間×個数」で設定
   	   						if (reservationDetailsDto.getWorkingHours() != null &&
   	   								reservationDetailsDto.getReservationSpecificEquipmentDtoItems() != null && reservationDetailsDto.getReservationSpecificEquipmentDtoItems().size() > 0 ) {

                        		//サービスの施術時間合計を求める
                        		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(this.reservationStartTime, GrDate.timestampToTime(this.reservationStartTime));
                        		Calendar workingHours = GrDate.cnvTimestampTime2Calendar(reservationDetailsDto.getWorkingHours(), GrDate.timestampToTime(reservationDetailsDto.getWorkingHours()));
                        		//予約開始時間＋施術時間合計＝デフォルトの予約終了時間を求める
                        		for (int i = 0; i < reservationDetailsDto.getReservationGoodsAmount(); i++) {
                            		calEdTime.add(Calendar.HOUR_OF_DAY, workingHours.get(Calendar.HOUR_OF_DAY));
                            		calEdTime.add(Calendar.MINUTE, workingHours.get(Calendar.MINUTE));
                            		calEdTime.add(Calendar.SECOND, workingHours.get(Calendar.SECOND));
                        		}
                        		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {
                        			reservationSpecificEquipmentDto.setRseEndTime(GrDate.calendarToTimestamp(calEdTime));
                        		}
   	   						}

   	   						this.goodsTantouReservationDetailsDtoItems.set(modIndex, reservationDetailsDto);
   						}
   						break;
   					}
   					modIndex++;
       			}
   				if (!existsFlg) {
   					this.goodsTantouReservationDetailsDtoItems.add(
   							//商品コードから商品工程担当者を含めた予約詳細を返す
   							this.hmma02812Logic.goodsToReservationDetail(this.getHansokuUserDto().getCompanyCd(), this.officeCd, goodsId, this.tantouId, this.tantouName,
   									this.reservationStartTime, this.reservationEndTime));
   				}
       		}
   			//goodsIdItemsから重複を排除する
   			HashSet<String> hashGoodsIdItems = 	new HashSet<String>();
   			hashGoodsIdItems.addAll(goodsIdItems);
   			goodsIdItems = new ArrayList<String>(hashGoodsIdItems);
		}

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}

	/**
	 * 予約商品、予約コースチケット中に特定機材を使うものがあればtrueを返す
	 *
	 * @return
	 */
	private boolean useSpecificEquipment() {

		//週品
		if (this.goodsTantouReservationDetailsDtoItems != null) {
			for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
				if (reservationDetailsDto.getReservationSpecificEquipmentDtoItems() != null && reservationDetailsDto.getReservationSpecificEquipmentDtoItems().size() > 0) {
					return true;
				}
			}
		}

		//コースチケット
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				if (salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems() != null && salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems().size() > 0) {
					return true;
				}
			}
		}
		
		// 月会費
		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				if (salesMonthlyMembershipFeeTicketsDto.getReservationSpecificEquipmentDtoItems() != null
						&& salesMonthlyMembershipFeeTicketsDto.getReservationSpecificEquipmentDtoItems().size() > 0) {
					return true;
				}
			}
		}

		return false;
	}

	/**
	 * 商品の削除
	 *
	 * @return Class
	 */
	public Class<?> doDeleteGoods() {

		ReservationDetailsDto goodsTantouReservationDetailsDto = this.goodsTantouReservationDetailsDtoItems.get(this.goodsTantouReservationDetailsDtoIndex);

		//goodsIdItemsから対象商品を削除（goodsIdItemsでremoveが使えなかったので削除文字列GOODS_CANCEL_STRを入れて削除扱いにした）
		for (int i = 0; i < this.goodsIdItems.size(); i++) {
			if (this.goodsIdItems.get(i).equals(goodsTantouReservationDetailsDto.getGoodsId())) {
				this.goodsIdItems.set(i, ReservationLogic.GOODS_CANCEL_STR);
				break;
			}
		}
		//商品工程担当者リストからも対象商品を削除
		this.goodsTantouReservationDetailsDtoItems.remove(this.goodsTantouReservationDetailsDtoIndex);

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}


	/**
	 * コースチケット削除
	 *
	 * @return
	 */
	public Class<?> doDeleteTicketDetail() {

        selectedSalesCourseTicketsDetailsDtoItems.remove(selectedSalesCourseTicketsDetailsDtoIndex);

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}
	
	/**
	 * 月会費削除
	 *
	 * @return
	 */
	public Class<?> doDeleteMonthlyTicketDetail() {

		selectedSalesMonthlyMembershipFeeTicketsDtoItems.remove(selectedSalesMonthlyMembershipFeeTicketsDtoIndex);

		//特定機材の有無
		this.specificEquipmentUseFlg = this.useSpecificEquipment();

		return null;
	}

	/**
	 * コースチケット削除のオンクリック
	 *
	 * @return
	 */
	public String getdeleteTicketDetailLnkOnclick() {

		//return 	"setRegistData();linkSubmit('hmma02812Form:selectedSalesCourseTicketsDetailsDtoItems:" + selectedSalesCourseTicketsDetailsDtoIndex + ":doDeleteTicketDetail');";
		return 	"delCourseTiketsSubmit('hmma02812Form:selectedSalesCourseTicketsDetailsDtoItems:" + selectedSalesCourseTicketsDetailsDtoIndex + ":doDeleteTicketDetail');";
	}
	
	/**
	 * 月会費削除のオンクリック
	 *
	 * @return
	 */
	public String getdeleteMonthlyTicketDetailLnkOnclick() {

		return "delMonthlyTiketsSubmit('hmma02812Form:selectedSalesMonthlyMembershipFeeTicketsDtoItems:"
				+ selectedSalesMonthlyMembershipFeeTicketsDtoIndex + ":doDeleteMonthlyTicketDetail');";
	}

	/**
	 * 商品削除オンクリックイベント
	 *
	 * @return
	 */
	public String getdoDeleteGoodsLnkOnclick() {
		return 	"delGoodsSubmit('hmma02812Form:goodsTantouReservationDetailsDtoItems:" + this.goodsTantouReservationDetailsDtoIndex + ":doDeleteGoods');";
	}

	/**
	 * コースチケットの施術時間(分)を返す
	 * @return
	 */
	public int getCourseTicketWorkingMins() {

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.selectedSalesCourseTicketsDetailsDtoItems.get(this.selectedSalesCourseTicketsDetailsDtoIndex);
		if (salesCourseTicketsDetailsDto != null && salesCourseTicketsDetailsDto.getWorkingMins() != null) {

       		return GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
		}

		return 0;
	}
	
	/**
	 * 月会費の施術時間(分)を返す
	 * @return
	 */
	public int getMonthlyTicketWorkingMins() {
		
		SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto = this.selectedSalesMonthlyMembershipFeeTicketsDtoItems.get(this.selectedSalesMonthlyMembershipFeeTicketsDtoIndex);
		if (salesMonthlyMembershipFeeTicketsDto != null && salesMonthlyMembershipFeeTicketsDto.getWorkingMins() != null) {

       		return (salesMonthlyMembershipFeeTicketsDto.getWorkingMins());
		}

		return 0;
	}

	/**
	 * コースチケットの施術時間(分)
	 * （setter無いとエラーになるから作った）
	 *
	 * @return
	 */
	public void setCourseTicketWorkingMins(int min) {

	}
	
	/**
	 * 月会費の施術時間(分)
	 * （setter無いとエラーになるから作った）
	 *
	 * @return
	 */
	public void setMonthlyTicketWorkingMins(int min) {

	}

}
