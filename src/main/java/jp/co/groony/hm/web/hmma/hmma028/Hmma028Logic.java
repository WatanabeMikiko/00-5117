package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ChangeDateTimeOpenDateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsFrequentlyDao;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.HaUserHelpDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationAccompanyDao;
import jp.co.groony.hm.dao.ReservationAccompanyLmDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationCourseTicketProcessChargeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationGoodsProcessChargeDao;
import jp.co.groony.hm.dao.ReservationSpecificEquipmentDao;
import jp.co.groony.hm.dao.ReservationStaffDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.TentativeReservationDao;
import jp.co.groony.hm.dao.TreatmentTimeCourseTicketProcessDao;
import jp.co.groony.hm.dao.TreatmentTimeDao;
import jp.co.groony.hm.dao.TreatmentTimeGoodsProcessDao;
import jp.co.groony.hm.dao.TreatmentTimeSalesCourseTicketDao;
import jp.co.groony.hm.dao.WorkStanbyHourDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationStaffDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeDto;
import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.hm.dto.WorkStanbyHourDto;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 予約管理 ロジック
 * @author shirokawa
 */
public class Hmma028Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

    /**
     * 予約表の種類
     * 0:通常VIEW/ 1:商品部門別VIEW/ 2:スタッフ別VIEW
     */
	public static final String NORMAL_VIEW = "0";
	public static final String GOODS_SECTION_VIEW = "1";
	public static final String STAFF_VIEW = "2";

	/**
	 * スタッフ別VIEWで表示する日数
	 */
	public static final Integer STAFF_VIEW_DISP_DAYS = 10;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 時間Dao
	 */
	public TimelyDao timelyDao;

	/**
	 * 営業時間[日付指定]DAO
	 */
	public ChangeDateTimeOpenDateDao changeDateTimeOpenDateDao;

	/**
	 * 営業時間DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 予約開始・終了時間Dao
	 */
	public ReservationStartEndTimeDao reservationStartEndTimeDao;

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * 予約詳細拡張Dao
	 */
	public ReservationDetailsDao reservationDetailsDao;

	/**
	 * 予約担当者Dao
	 */
	public ReservationStaffDao reservationStaffDao;

	/**
	 * 販売促進ユーザ拡張Dao(予約管理用)
	 */
	public HansokuUserExpReservationDao hansokuUserExpReservationDao;

	/**
	 * 担当者Dao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 販売済みコースチケットDao
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みコースチケット明細Dao
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 販売済み月会費明細Dao
	 */
	public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 客席 Dao
	 */
	public transient SeatCountDao seatCountDao;

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 特定機材利用商品DAO
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * 店舗Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループマッピングTBL DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * ヘルプユーザDao
	 */
	public transient HaUserHelpDao haUserHelpDao;

	/**
	 * 商品工程施術担当者（予約時）DAO
	 */
	public ReservationGoodsProcessChargeDao reservationGoodsProcessChargeDao;

	/**
	 * 仮予約Dao
	 */
	public transient TentativeReservationDao tentativeReservationDao;

	/**
	 * 販促ユーザー施術目安時間調整DAO
	 */
	public transient WorkStanbyHourDao workStanbyHourDao;

	/**
	 * 休日チェックロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

	/**
	 * 予約ロジック
	 */
	public transient ReservationLogic reservationLogic;

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 予約特定機材DAO
	 */
	public transient ReservationSpecificEquipmentDao reservationSpecificEquipmentDao;

	/**
	 * POS管理Dao
	 */
	public transient PosSystemManageDao posSystemManageDao;

	/**
	 * 商品部門Dao
	 */
	public transient GoodsSectionDao goodsSectionDao;

	/**
	 * よく使う商品 Dao
	 */
	public transient GoodsFrequentlyDao goodsFrequentlyDao;

	/**
	 * 予約変更履歴 DAO
	 */
	public ReservationChangeLogDao reservationChangeLogDao;

	/**
	 * 予約変更履歴（明細） DAO
	 */
	public ReservationDetailsChangeLogDao reservationDetailsChangeLogDao;

	/**
	 * 予約変更履歴（販売済コースチケット明細） DAO
	 */
	public SalesCourseTicketsDetailsChangeLogDao salesCourseTicketsDetailsChangeLogDao;

	/**
	 * 測定施術時間Dao
	 */
	public TreatmentTimeDao treatmentTimeDao;

	/**
	 * 測定施術時間商品工程Dao
	 */
	public TreatmentTimeGoodsProcessDao treatmentTimeGoodsProcessDao;

	/**
	 * 施術時間販売済コースチケットDao
	 */
	public TreatmentTimeSalesCourseTicketDao treatmentTimeSalesCourseTicketDao;

	/**
	 * コースチケット商品工程施術時間Dao
	 */
	public TreatmentTimeCourseTicketProcessDao treatmentTimeCourseTicketProcessDao;

	/**
	 * コースチケット商品工程施術担当者（予約時）DAO
	 */
	public ReservationCourseTicketProcessChargeDao reservationCourseTicketProcessChargeDao;

	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;

	/**
	 * 電子カルテビューティー診断情報Dao
	 */
	public KarteFeatureBeautyDiagnosisDao karteFeatureBeautyDiagnosisDao;

	/**
	 * 予約同行者 Dao
	 */
	public ReservationAccompanyDao reservationAccompanyDao;

	/**
	 * 予約同行者LM DAO
	 */
	public ReservationAccompanyLmDao reservationAccompanyLmDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客コードで顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto selectKokyaku(Integer companyCd, Integer kokyakuCd){
		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
	}

	/**
	 * 対象商品が店販のみかを判定する.
	 * @param rDto
	 * @param officeCd
	 * @param grpList
	 * @param gdsList
	 * @return true:技術のみor技術・店販／false:店販のみ
	 */
	public boolean isSalesKbn(Integer companyCd, Integer officeCd, List<String> grpList, List<String> gdsList) {
		boolean salesKbnFlg = true;
		for (String schGoodsGroup : grpList) {
			List<GoodsDto> goodsList = this.goodsDao.selectByGoodsGroup(companyCd, officeCd, schGoodsGroup);
			for (GoodsDto goods : goodsList) {
				for (String gds : gdsList) {
					if (gds.equals(goods.getGdsGoodsId())) {
						if (HmConst.GOODS_SALES_KBN_TECH.equals(goods.getGdsSalesKbn())) {
							return true;
						} else if (HmConst.GOODS_SALES_KBN_SELL.equals(goods.getGdsSalesKbn())) {
							salesKbnFlg = false;
						}
					}
				}
			}
		}
		return salesKbnFlg;
	}

	/**
	 * 時間取得
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param weekCd
	 * @return
	 * @throws ParseException
	 */
	public List<TimelyDto> selectTimely(Integer companyCd, Integer officeCd, Timestamp date) throws ParseException{
		//予約開始終了時間取得
		ReservationStartEndTimeDto staEndTime = null;
		//営業時間[日付指定]がある場合はそちらを使用する
		if (this.changeDateTimeOpenDateDao.selectCntById(companyCd, officeCd, GrDate.timestampToDate(date)) > 0) {
			staEndTime = this.reservationStartEndTimeDao.selectStartEndTimeOpenDate(companyCd, officeCd, date);
		} else {
			staEndTime = this.reservationStartEndTimeDao.selectStartEndTime(companyCd, officeCd, date);
		}
		//表示（予約可能）範囲は+2時間分
		staEndTime.setEndTime(GrDate.addHourTimestamp(staEndTime.getEndTime(),2));
		//時間リスト取得（開始終了時間は必ず含まれる形で1時間単位で取得される）
		return this.timelyDao.selectTimely(staEndTime.getStartTime(), staEndTime.getEndTime());
	}

	/**
	 * 時間取得
	 * スタッフ別VIEW用
	 * 期間内の最小開始時間、最大終了時間
	 *
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param weekCd
	 * @return
	 * @throws ParseException
	 */
	public List<TimelyDto> selectStaffViewTimely(Integer companyCd, Integer officeCd, Timestamp date) throws ParseException{
		//予約開始終了時間取得
		ReservationStartEndTimeDto staEndTime = null;

    	//営業開始日時
    	Timestamp pStartDate = null;
    	//営業終了日時
    	Timestamp pEndDate = null;
    	Timestamp currentDate = null;
    	//予約表示期間内での最小営業開始日時、最大営業終了日時
    	for (int i = 0; i < STAFF_VIEW_DISP_DAYS; i++) {

    		currentDate = GrDate.addDate(date, i);
    		//営業時間[日付指定]がある場合はそちらを使用する
    		if (this.changeDateTimeOpenDateDao.selectCntById(companyCd, officeCd, GrDate.timestampToDate(currentDate)) > 0) {
    			staEndTime = this.reservationStartEndTimeDao.selectStartEndTimeOpenDate(companyCd, officeCd, currentDate);
    		} else {
    			staEndTime = this.reservationStartEndTimeDao.selectStartEndTime(companyCd, officeCd, currentDate);
    		}

        	//日付は変えずに保持する
        	staEndTime.setStartTime(GrDate.addDate(staEndTime.getStartTime(), -i));
        	staEndTime.setEndTime(GrDate.addDate(staEndTime.getEndTime(), -i));

        	if (pStartDate == null || GrDate.checkTime(pStartDate, staEndTime.getStartTime())) {
        		pStartDate = staEndTime.getStartTime();
        	}
        	if (pEndDate == null || GrDate.checkTime(staEndTime.getEndTime(), pEndDate)) {
        		pEndDate = staEndTime.getEndTime();
        	}
    	}

    	if (pStartDate == null || pEndDate == null) {
    		return new ArrayList<TimelyDto>();
    	}

		//表示（予約可能）範囲は+2時間分
		pEndDate = GrDate.addHourTimestamp(pEndDate,2);
		//時間リスト取得（開始終了時間は必ず含まれる形で1時間単位で取得される）
		return this.timelyDao.selectTimely(pStartDate, pEndDate);
	}

	/**
	 * 表示（予約可能）開始終了時間取得
	 * @param timelyList
	 * @return
	 */
	public ReservationStartEndTimeDto getStartEndTime(List<TimelyDto> timelyList){
		ReservationStartEndTimeDto rsetDto = new ReservationStartEndTimeDto();
		//開始時間は最初の時間を設定
		rsetDto.setStartTime(timelyList.get(0).getTimely());
		//終了時間は最後の時間+1時間を設定
		rsetDto.setEndTime(GrDate.addHourTimestamp(timelyList.get(timelyList.size() - 1).getTimely(), 1));
		return rsetDto;
	}

	/**
	 * DBのデータの対応可能人数から表示するための対応可能人数を取得する
	 * @param reservationCapacity
	 * @return
	 */
	public Integer getDispReservationCapacity(Integer reservationCapacity){
		if(reservationCapacity == null)return 5;
		else if(reservationCapacity == 0)return 5;
		else if(reservationCapacity > 5)return 5;
		else return reservationCapacity;
	}

	/**
	 * 担当者ごとの予約の表示ライン設定
	 * @param reservationList
	 * @param startTime
	 * @param line 縦開始行
	 * @return
	 * @throws Exception
	 */
	protected List<ReservationDto> setLine(List<ReservationDto> reservationList,Timestamp startTime, Integer reservationCapacity, Integer line) throws Exception{

		//1ラインごとに設定していく
		int rsvCnt = 0;

		if (reservationList == null) {
			return reservationList;
		}
		for(ReservationDto rDto : reservationList){
			if(rDto.getReservationStartTime().compareTo(rDto.getReservationEndTime()) == 0) {
				rsvCnt++;
			}
		}
		while(reservationList != null && rsvCnt < reservationList.size()){


			//検索開始時間
			Timestamp sStartTime = startTime;

			//終了フラグ
			boolean endFlg = false;

			//1ライン完了するまで続ける
			while(!endFlg){

				//設定予定予約
				Timestamp rStartTime = null;
				Timestamp rEndTime = null;
				Integer rOfficeCd = null;
				String rTermId = null;
				Long rReservationCd = null;

				//設定予定予約を設定する
				for(ReservationDto rDto : reservationList){
					// 開始と終了が同じ場合表示しない
					if(rDto.getReservationStartTime().compareTo(rDto.getReservationEndTime()) == 0) {
						continue;
					}

					//ラインが設定されていない
					if(rDto.getDispLine() == null){
						//予約開始時間が検索開始時間より同じか後であること(rDto.getReservationStartTime() >= sStartTime)
						if(rDto.getReservationStartTime().compareTo(sStartTime) >= 0){
							//設定予定予約がまだ無ければ比較対象に設定
							if(rStartTime == null){
								rStartTime = rDto.getReservationStartTime();
								rEndTime = rDto.getReservationEndTime();
								rOfficeCd = rDto.getOfficeCd();
								rTermId = rDto.getTermId();
								rReservationCd = rDto.getReservationCd();
							}
							//予約開始時間が設定予定予約と同じ場合
							else if(rDto.getReservationStartTime().equals(rStartTime)){
								//予約終了時間が設定予定予約の終了より早ければ（短ければ）設定予定予約を更新する(rDto.getReservationEndTime() < rEndTime)
								if(rDto.getReservationEndTime().compareTo(rEndTime) < 0){
									rStartTime = rDto.getReservationStartTime();
									rEndTime = rDto.getReservationEndTime();
									rOfficeCd = rDto.getOfficeCd();
									rTermId = rDto.getTermId();
									rReservationCd = rDto.getReservationCd();
								}
							}
							//予約開始時間が設定予定予約より早ければ設定予定予約を更新する(rDto.getReservationStartTime() < rStartTime)
							else if(rDto.getReservationStartTime().compareTo(rStartTime) < 0){
								rStartTime = rDto.getReservationStartTime();
								rEndTime = rDto.getReservationEndTime();
								rOfficeCd = rDto.getOfficeCd();
								rTermId = rDto.getTermId();
								rReservationCd = rDto.getReservationCd();
							}
						}
					}
				}

				//設定予定予約が設定された場合
				if(rOfficeCd != null && rTermId != null && rReservationCd != null){
					//設定予定予約再検索
					for(ReservationDto rDto : reservationList){
						if(rOfficeCd.equals(rDto.getOfficeCd()) && rTermId.equals(rDto.getTermId()) && rReservationCd.equals(rDto.getReservationCd()) ){
							//現在のライン設定
							rDto.setDispLine(line);
							rsvCnt++;
							//次の同一ラインは予約終了時間以降とする
							sStartTime = rDto.getReservationEndTime();
							break;
						}
					}
				}
				//設定予定予約が無ければ、このラインは終了
				else{
					endFlg = true;
				}
			}
			line++;
			if (line > 1000) {
//				throw new Exception("無限ループしました。");
				break;
			}
		}

		return reservationList;
	}

	/**
	 * 予約対応可能人数制限チェック
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDate
	 * @param startTime
	 * @param endTime
	 * @param rTermId(nullの時新規扱い)
	 * @param rReservationCd(nullの時新規扱い)
	 * @param reservationFrameKbn 予約枠区分（0:WEB予約、1:WEB予約以外(POS、予約管理で登録した予約)）
	 * @return
	 * @throws Exception
	 */
	public boolean checkReservationCapacity(Integer companyCd,Integer officeCd,String tantouId, Timestamp reservationDate,
			Timestamp startTime, Timestamp endTime, String rTermId, Long rReservationCd, String reservationFrameKbn,
			boolean frameMissMatch) throws Exception{
		Integer rCapa = 0;
		HansokuUserExpReservationDto trDto = null;
		//担当者未設定の場合、指名無し枠数を予約対応可能人数に設定
		if (GrStr.isBlank(tantouId)) {
			rCapa = this.getScNotNominateCapacity(companyCd, officeCd, reservationDate);
		} else {
			//担当者取得
			trDto = this.hansokuUserExpReservationDao.selectById(companyCd,tantouId);
			//予約対応可能人数設定（担当者が取得できていなければ5を設定）
			rCapa = trDto != null ? trDto.getReservationCapacity() : 5;
		}
		//予約一覧取得
		List<ReservationDto> rList = this.reservationDao.selectReservationByTantouTime(companyCd, officeCd, tantouId,
				reservationDate, startTime, endTime);
		//変更の場合、今までの予約が邪魔なのでリストから消す
		if(officeCd != null && rTermId != null && rReservationCd != null){
			Iterator<ReservationDto> itr = rList.iterator();
			ReservationDto rDto = null;
            while(itr.hasNext()){
                rDto = (ReservationDto)itr.next();
				if(officeCd.equals(rDto.getOfficeCd()) && rTermId.equals(rDto.getTermId()) &&
						rReservationCd.equals(rDto.getReservationCd())){
					itr.remove();
				}
            }
		}
		//今回の予約を想定したDTOを作成し一覧に追加する
		ReservationDto newRDto = new ReservationDto();
		newRDto.setOfficeCd(0);
		newRDto.setTermId("0");
		newRDto.setReservationCd(0L);
		newRDto.setReservationStartTime(startTime);
		newRDto.setReservationEndTime(endTime);
		rList.add(newRDto);

		//対応可能人数で全予約を対象にチェック
		List<ReservationDto> reservationDtoList = new ArrayList<ReservationDto>();
		for(ReservationDto rDto : rList){
			reservationDtoList.add(rDto.clone());
		}
		reservationDtoList = this.setLine(reservationDtoList, GrDate.rdownTimestamp(reservationDate,"HOUR"), rCapa, 0);
		for(ReservationDto rDto : reservationDtoList){
			if (rDto.getDispLine() == null) {
				continue;
			}
			//表示ラインが予約対応可能人数オーバー
			if(rDto.getDispLine() != null && rDto.getDispLine() + 1 > rCapa)return false;
		}

    	//登録時の枠とタイムチャートに表示されているボタンの枠が合っていない
		if (frameMissMatch) {
			return true;
		}

		if (Hmma028Page.RESERVATION_FRAME_KBN_WEB.equals(reservationFrameKbn)) {
   			newRDto.setWebRegFlg(true);
   		} else {
   			newRDto.setWebRegFlg(false);
   		}

		//指名でWEB予約可能人数の設定有りの場合のみ予約枠が指定されるので
		//予約枠ごとの対応可能人数で予約可否をチェック
		if (trDto != null && trDto.getReservationCapacityWeb() != null && trDto.getReservationCapacityWeb() > 0) {

			//WEB予約枠
    		if (Hmma028Page.RESERVATION_FRAME_KBN_WEB.equals(reservationFrameKbn)) {

    			//WEB予約可能人数が対応可能人数
    			rCapa = trDto.getReservationCapacityWeb();

    			//チェック対象の予約からWEB予約以外を外す
    			Iterator<ReservationDto> itr = rList.iterator();
                while(itr.hasNext()){
                    ReservationDto rDto = (ReservationDto)itr.next();
                    if (!rDto.isWebRegFlg()) {
                    	itr.remove();
                    }
                }
    		//WEB予約以外(POS、予約管理で登録した予約)
    		} else {

    			//対応可能人数からWEB予約可能人数を引いた値が対応可能人数
    			rCapa -= trDto.getReservationCapacityWeb();
    			//対応可能人数:1、LiveMembers予約可能人数:1の場合、1列ではなく2列表示になる。
    			//その為、白列を選ぶと対応可能人数が1-1で0になるので1を設定
				if (rCapa == 0) rCapa = 1;

    			//チェック対象の予約からWEB予約を外す
    			Iterator<ReservationDto> itr = rList.iterator();
                while(itr.hasNext()){
                    ReservationDto rDto = (ReservationDto)itr.next();
                    if (rDto.isWebRegFlg()) {
                    	itr.remove();
                    }
                }
    		}

    		rList = this.setLine(rList, GrDate.rdownTimestamp(reservationDate,"HOUR"), rCapa, 0);
    		for(ReservationDto rDto : rList){
    			if (rDto.getDispLine() == null) {
    				continue;
    			}
    			//表示ラインが予約対応可能人数オーバー
    			if(rDto.getDispLine() != null && rDto.getDispLine() + 1 > rCapa)return false;
    		}
		}

		return true;
	}

	/**
	 * 予約対応可能人数取得
	 * @param companyCd
	 * @param tantouId
	 * @param reservationFrameKbn 予約枠区分（0:WEB予約、1:WEB予約以外(POS、予約管理で登録した予約)）
	 * @param reservationDate
	 * @return
	 */
	public Integer getReservationCapacity(Integer companyCd, Integer  officeCd, String tantouId, String reservationFrameKbn, Timestamp reservationDate){

		Integer rCapa = 0;
		if (GrStr.isBlank(tantouId)) {
			rCapa = this.getScNotNominateCapacity(companyCd, officeCd, reservationDate);
		} else {
			//担当者取得
			HansokuUserExpReservationDto trDto = this.hansokuUserExpReservationDao.selectById(companyCd, tantouId);

    		//指名でWEB予約可能人数の設定有りの場合のみ予約枠が指定されるので
    		//予約枠ごとの対応可能人数返す
    		if (trDto != null && trDto.getReservationCapacityWeb() != null) {

    			//WEB予約枠
        		if (Hmma028Page.RESERVATION_FRAME_KBN_WEB.equals(reservationFrameKbn)) {

        			//WEB予約可能人数が対応可能人数
        			rCapa = trDto.getReservationCapacityWeb();

        		//WEB予約以外(POS、予約管理で登録した予約)
        		} else {

        			//対応可能人数からWEB予約可能人数を引いた値が対応可能人数
        			rCapa = trDto.getReservationCapacity() - trDto.getReservationCapacityWeb();
        		}
    		} else {

    			//予約対応可能人数設定（担当者が取得できていなければ5を設定）
    			rCapa = trDto != null ? trDto.getReservationCapacity() : 5;
    		}
		}
		return rCapa;
	}

	/**
	 * 予約日付と予約時間を結合し、開始時間により日付を調整する
	 * @param date
	 * @param time
	 * @param startTime
	 * @return
	 */
	public Timestamp combineReservationDateTime(Timestamp date,Timestamp time,Timestamp startTime){
		Timestamp dateTime = GrDate.combineDateTime(date, time, "SECOND");
		if(startTime.compareTo(dateTime) > 0)dateTime = GrDate.addDate(dateTime,1);
		return dateTime;
	}

	/**
	 * 予約時間チェック（売上区分）
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @param salesKbn
	 * @return
	 */
	public boolean checkReservationStartEnd(Timestamp reservationStartTime, Timestamp reservationEndTime, boolean isSalesKbn){
		// 売上区分が【技術のみor技術・店販】の場合
		if (isSalesKbn) {
			return checkReservationStartEnd(reservationStartTime, reservationEndTime);
		} else {
			// 売上区分が【店販のみ】の場合
			if((reservationStartTime.compareTo(reservationEndTime) > 0))return false;
		}
		return true;
	}

	/**
	 * 予約時間チェック
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @return
	 */
	public boolean checkReservationStartEnd(Timestamp reservationStartTime, Timestamp reservationEndTime){
		//予約開始時間＜予約終了時間でない
		if((reservationStartTime.compareTo(reservationEndTime) >= 0))return false;
		return true;
	}

	/**
	 * 指名無し枠数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 予約日
	 * @return 指名無し枠数
	 */
	public int getScNotNominateCapacity(Integer companyCd, Integer officeCd, Timestamp reservationDate) {
		// 指名無し枠数を取得
		SeatCountDto scDto = this.seatCountDao.selectSeat(companyCd, officeCd, timestamp2Date(reservationDate));
		if (scDto != null && scDto.getScNotNominateCapacity() != null) {
			return scDto.getScNotNominateCapacity();
		}
		return 0;
	}

	/**
	 * 工程の分配率を再計算
	 *
	 * @param reservationGoodsProcessChargeList
	 * @param processId
	 * @return
	 */
	public void setProcessDivision(List<ReservationGoodsProcessChargeDto> reservationGoodsProcessChargeList, Integer processId, Integer money, Integer workPoint) {

		Integer processTantouCnt = reservationGoodsProcessChargeList.size();

		//分配金額
		Float divMoney = 0.0F;
		//合計との差分金額
		Integer diffMoney = 0;
		if (money != null) {
			divMoney = money.floatValue() / processTantouCnt.floatValue();
			BigDecimal bd = new BigDecimal(divMoney);
			//小数点第1位切り捨て
			BigDecimal bd3 = bd.setScale(0, BigDecimal.ROUND_DOWN);
			divMoney = bd3.floatValue();
			diffMoney = money - divMoney.intValue()*processTantouCnt;
		}

		//分配スコア
		Float divWorkPoint = 0.0F;
		//合計との差分スコア
		Float diffWorkPoint = 0.0F;
		if (workPoint != null) {
			divWorkPoint = workPoint.floatValue() / processTantouCnt.floatValue();
			BigDecimal bd = new BigDecimal(divWorkPoint);
			//小数点第2位切り捨て
			BigDecimal bd4 = bd.setScale(1, BigDecimal.ROUND_DOWN);
			divWorkPoint = bd4.floatValue();
			//diffWorkPoint = workPoint - divWorkPoint*processTantouCnt;
			diffWorkPoint = workPoint*10 - divWorkPoint*processTantouCnt*10;
			diffWorkPoint = diffWorkPoint/10;
		}

		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : reservationGoodsProcessChargeList) {
			if (processId.equals(reservationGoodsProcessChargeDto.getProcessId())) {
				if (reservationGoodsProcessChargeDto.isRpcDeleteFlg()) {
					continue;
				}
				//余り付与
				if (reservationGoodsProcessChargeDto.isRpcPowerFlg()) {

					//分配金額
					if (money != null) {
						reservationGoodsProcessChargeDto.setRpcSaleProceeds(divMoney.intValue()+diffMoney);
					}
					//分配スコア
					if (workPoint != null) {
						reservationGoodsProcessChargeDto.setRpcWorkPoint(divWorkPoint+diffWorkPoint);
					}
				} else {

					//分配金額
					if (money != null) {
						reservationGoodsProcessChargeDto.setRpcSaleProceeds(divMoney.intValue());
					}
					//分配スコア
					if (workPoint != null) {
						reservationGoodsProcessChargeDto.setRpcWorkPoint(divWorkPoint);
					}
				}
			}
		}
	}

	/**
	 * 工程の分配率を再計算
	 *
	 * @param reservationCourseTicketProcessChargeList
	 * @param processId
	 * @return
	 */
	public void setProcessCourseTicketDivision(
			List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeList, Integer processId,
			Integer money, Integer workPoint) {

		Integer processTantouCnt = reservationCourseTicketProcessChargeList.size();

		// 分配金額
		Float divMoney = 0.0F;
		// 合計との差分金額
		Integer diffMoney = 0;
		if (money != null) {
			divMoney = money.floatValue() / processTantouCnt.floatValue();
			BigDecimal bd = new BigDecimal(divMoney);
			// 小数点第1位切り捨て
			BigDecimal bd3 = bd.setScale(0, BigDecimal.ROUND_DOWN);
			divMoney = bd3.floatValue();
			diffMoney = money - divMoney.intValue() * processTantouCnt;
		}

		// 分配スコア
		Float divWorkPoint = 0.0F;
		// 合計との差分スコア
		Float diffWorkPoint = 0.0F;
		if (workPoint != null) {
			divWorkPoint = workPoint.floatValue() / processTantouCnt.floatValue();
			BigDecimal bd = new BigDecimal(divWorkPoint);
			// 小数点第2位切り捨て
			BigDecimal bd4 = bd.setScale(1, BigDecimal.ROUND_DOWN);
			divWorkPoint = bd4.floatValue();
			// diffWorkPoint = workPoint - divWorkPoint*processTantouCnt;
			diffWorkPoint = workPoint * 10 - divWorkPoint * processTantouCnt * 10;
			diffWorkPoint = diffWorkPoint / 10;
		}

		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeList) {
			if (processId.equals(reservationCourseTicketProcessChargeDto.getProcessId())) {
				if (reservationCourseTicketProcessChargeDto.isRpcDeleteFlg()) {
					continue;
				}
				// 余り付与
				if (reservationCourseTicketProcessChargeDto.isRpcPowerFlg()) {

					// 分配金額
					if (money != null) {
						reservationCourseTicketProcessChargeDto.setRpcSaleProceeds(divMoney.intValue() + diffMoney);
					}
					// 分配スコア
					if (workPoint != null) {
						reservationCourseTicketProcessChargeDto.setRpcWorkPoint(divWorkPoint + diffWorkPoint);
					}
				} else {

					// 分配金額
					if (money != null) {
						reservationCourseTicketProcessChargeDto.setRpcSaleProceeds(divMoney.intValue());
					}
					// 分配スコア
					if (workPoint != null) {
						reservationCourseTicketProcessChargeDto.setRpcWorkPoint(divWorkPoint);
					}
				}
			}
		}
	}

	/**
	 * 商品工程担当者の入力チェック
	 *
	 * @param goodsTantouReservationDetailsDtoItems
	 * @return
	 */
	public String checkGoodsProcessTantou(List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems) {

		if (goodsTantouReservationDetailsDtoItems == null) {
			return null;
		}

    	//工程の担当者未設定チェック
    	boolean existsProcessTantouFlg = false;
    	for (ReservationDetailsDto goodsTantouReservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
    		existsProcessTantouFlg = false;
    		//一人でも担当者が設定されていればチェック対象としてフラグを立てとく

    		List<ProcessDetailsDto> processDetailsDtoList = goodsTantouReservationDetailsDto.getProcessDetailsDtoItems();
    		if (processDetailsDtoList != null) {
                for (ProcessDetailsDto processDetailsDto : processDetailsDtoList) {
                    for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
                    	if (!reservationGoodsProcessChargeDto.isRpcDeleteFlg() && reservationGoodsProcessChargeDto.getProcessHaUserId() != null) {
                    		existsProcessTantouFlg = true;
                    		break;
                    	}
                    }
                }
    		}

            goodsTantouReservationDetailsDto.setExistsProcessTantouFlg(existsProcessTantouFlg);
    	}
    	for (ReservationDetailsDto goodsTantouReservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
    		if (!goodsTantouReservationDetailsDto.isExistsProcessTantouFlg()) {
    			continue;
    		}

    		List<ProcessDetailsDto> processDetailsDtoList = goodsTantouReservationDetailsDto.getProcessDetailsDtoItems();
    		if (processDetailsDtoList != null) {
                for (ProcessDetailsDto processDetailsDto : processDetailsDtoList) {
                    for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
                    	if (reservationGoodsProcessChargeDto.isRpcDeleteFlg()) {
                    		continue;
                    	}

                    	if (reservationGoodsProcessChargeDto.getProcessHaUserId() == null) {

                			return "商品[" + goodsTantouReservationDetailsDto.getGoodsName() + "]：工程[" + processDetailsDto.getProcessName() + "]" +
                					"の担当者が未設定です。\n工程の担当者を設定した場合は、その商品全ての工程に担当者を設定してください。";
                    	}
                    }
                }
    		}
    	}

		//担当者選択されていればtrue
		boolean staffExistsFlg = true;
		for (ReservationDetailsDto goodsTantouReservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
			List<ProcessDetailsDto> processDetailsDtoList = goodsTantouReservationDetailsDto.getProcessDetailsDtoItems();
			if (processDetailsDtoList != null) {
				for (ProcessDetailsDto processDetailsDto : processDetailsDtoList) {
					for(ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()){
						TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
						//施術時間タイマー実行中かつ担当者選択がされていない場合はfalse
						if((treatmentTimeGoodsProcessDto.getTreatmentTime() != null || treatmentTimeGoodsProcessDto.isZikkouFlag() == true)
								&& reservationGoodsProcessChargeDto.getProcessHaUserId() == null) {
			    			staffExistsFlg = false;
			    			break;
						}
					}
					if(staffExistsFlg == false){
						break;
					}
				}
			}
		}
		if (!staffExistsFlg) {
			return "工程の担当者が未設定です。" +
					"\n工程にタイマーを設定した場合は、その商品全ての工程に担当者を設定してください。";
		}


    	return null;
	}

	/**
	 * コースチケット商品工程担当者の入力チェック
	 *
	 * @param ctTantouSalesCourseTicketsDetailsDtoItems
	 * @return
	 */
	public String checkCourseTicketProcessTantou(
			List<SalesCourseTicketsDetailsDto> ctTantouSalesCourseTicketsDetailsDtoItems) {

		if (ctTantouSalesCourseTicketsDetailsDtoItems == null) {
			return null;
		}

		// 工程の担当者未設定チェック
		boolean existsProcessTantouFlg = false;
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : ctTantouSalesCourseTicketsDetailsDtoItems) {
			existsProcessTantouFlg = false;
			// 一人でも担当者が設定されていればチェック対象としてフラグを立てとく

			List<ProcessRoundDto> processRoundDtoList = salesCourseTicketsDetailsDto
					.getProcessRoundDtoItems();
			if (processRoundDtoList != null) {
				for (ProcessRoundDto processRoundDto : processRoundDtoList) {
					for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
							.getReservationCourseTicketProcessChargeDtoItems()) {
						if (!reservationCourseTicketProcessChargeDto.isRpcDeleteFlg()
								&& reservationCourseTicketProcessChargeDto.getProcessHaUserId() != null) {
							existsProcessTantouFlg = true;
							break;
						}
					}
				}
			}

			salesCourseTicketsDetailsDto.setExistsProcessTantouFlg(existsProcessTantouFlg);
		}
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : ctTantouSalesCourseTicketsDetailsDtoItems) {
			if (!salesCourseTicketsDetailsDto.isExistsProcessTantouFlg()) {
				continue;
			}

			List<ProcessRoundDto> processRoundDtoList = salesCourseTicketsDetailsDto
					.getProcessRoundDtoItems();
			if (processRoundDtoList != null) {
				for (ProcessRoundDto processRoundDto : processRoundDtoList) {
					for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
							.getReservationCourseTicketProcessChargeDtoItems()) {
						if (reservationCourseTicketProcessChargeDto.isRpcDeleteFlg()) {
							continue;
						}

						if (reservationCourseTicketProcessChargeDto.getProcessHaUserId() == null) {

							return "商品[" + salesCourseTicketsDetailsDto.getGoodsName() + "]：工程["
									+ processRoundDto.getProcessName() + "]"
									+ "の担当者が未設定です。\n工程の担当者を設定した場合は、その商品全ての工程に担当者を設定してください。";
						}
					}
				}
			}
		}

		// 担当者選択されていればtrue
		boolean staffExistsFlg = true;
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : ctTantouSalesCourseTicketsDetailsDtoItems) {
			List<ProcessRoundDto> processRoundDtoList = salesCourseTicketsDetailsDto
					.getProcessRoundDtoItems();
			if (processRoundDtoList != null) {
				for (ProcessRoundDto processRoundDto : processRoundDtoList) {
					for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
							.getReservationCourseTicketProcessChargeDtoItems()) {
						TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = reservationCourseTicketProcessChargeDto
								.getTreatmentTimeCourseTicketProcessDto();
						// 施術時間タイマー実行中かつ担当者選択がされていない場合はfalse
						if ((treatmentTimeCourseTicketProcessDto.getTreatmentTime() != null
								|| treatmentTimeCourseTicketProcessDto.isZikkouFlag() == true)
								&& reservationCourseTicketProcessChargeDto.getProcessHaUserId() == null) {
							staffExistsFlg = false;
							break;
						}
					}
					if (staffExistsFlg == false) {
						break;
					}
				}
			}
		}
		if (!staffExistsFlg) {
			return "工程の担当者が未設定です。" + "\n工程にタイマーを設定した場合は、その商品全ての工程に担当者を設定してください。";
		}

		return null;
	}

	/**
	 * 担当者一覧を取得（登録用）
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param haUserName
	 * @param reservationUpdDate 予約レコードの更新日時
	 * @return
	 */
	public List<HansokuUserExpReservationDto> selectTantouForInsert(Integer companyCd,Integer officeCd, String haUserId, String haUserName, Timestamp reservationUpdDate){
		//担当者一覧取得
		List<HansokuUserExpReservationDto> trList = this.hansokuUserExpReservationDao.selectPosTermTantou(companyCd, officeCd, reservationUpdDate, true);

		//他店舗からのヘルプ一覧取得
		List<HansokuUserExpReservationDto> trHelpList = this.hansokuUserExpReservationDao.selectHelpTantou(companyCd, officeCd, reservationUpdDate, null);

		//他店舗からのヘルプ担当者を担当者一覧の末尾に追加
//		Date startDate;
//		try {
//			startDate = GrDate.timestampToDate(reservationUpdDate);

			for(HansokuUserExpReservationDto trhelpDto : trHelpList){

				String userId = trhelpDto.getHaUserId();

//				// ヘルプ日が休日の場合は追加しない
//				List<HaUserHelpDto> lstHelpUser = this.selectListByHelpDateTerm(
//						companyCd, officeCd, userId, startDate, startDate);
//				boolean blAllHoliday = true;
//				for(HaUserHelpDto helpDto : lstHelpUser) {
//					// 所属店舗を取得する
//					OfficeDto officeDto = officeDao.selectByUserId(companyCd, userId);
//					if(null == officeDto) break;
//
//					// 休日でない場合はループを抜ける
//					if(this.haUserHolidayLogic.isNotImpossibleReserveDate(
//							companyCd, officeDto.getOfficeCd(), userId, helpDto.getHelpDate())) {
//						blAllHoliday = false;
//						break;
//					}
//				}
//				if(blAllHoliday) continue;

				// 重複する場合は追加しない
				if (isSameStaff(userId, trList)) continue;

				trList.add(trhelpDto);
			}

//		} catch (ParseException e) {
//			//処理なし
//		}

//		//引数の担当者が存在したフラグ
//		boolean tantouFlg = false;
//
//		//担当者部分をフォームリストに再設定する
//		for(HansokuUserExpReservationDto trDto : trList){
//			//引数の担当者が存在したらフラグをオンにする
//			if(haUserId != null && haUserId.equals(trDto.getHaUserId())) {
//				tantouFlg = true;
//				break;
//			}
//		}
//
//		//引数の担当者が一覧に存在しなかった場合は過去の担当者なので、その担当者を追加する
//		if(!tantouFlg && haUserId != null && haUserName != null){
//
//			HansokuUserExpReservationDto hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
//			hansokuUserExpReservationDto.setCompanyCd(companyCd);
//			hansokuUserExpReservationDto.setHaUserId(haUserId);
//			hansokuUserExpReservationDto.setHaUserName(haUserName);
//   			hansokuUserExpReservationDto.setKakoTantouFlg(true);
//
//			//担当者期間化から予約レコードの更新日時で検索
//			if (reservationUpdDate != null) {
//
//				HansokuUserDto hansokuUserDto = hansokuUserDao.selectByPeriod(companyCd, haUserId, GrDate.timestampToStr(reservationUpdDate, "yyyyMMdd"));
//				if (hansokuUserDto != null) {
//    				hansokuUserExpReservationDto.setHaUserSex(hansokuUserDto.getHaUserSex());
//    				hansokuUserExpReservationDto.setReservationCapacity(hansokuUserDto.getReservationCapacity());
//    				hansokuUserExpReservationDto.setUserRoleName(hansokuUserDto.getUserRoleName());
//				}
//			}
//			trList.add(hansokuUserExpReservationDto);
//		}

		return trList;
	}

	/**
     * 指定期間のヘルプ情報を取得する
     * @param companyCd
     * @param officeCd
     * @param haUserId
     * @param startDate
     * @param endDate
     * @return
     */
	public List<HaUserHelpDto> selectListByHelpDateTerm(Integer companyCd, Integer officeCd, String haUserId, Date startDate, Date endDate) {
		return this.haUserHelpDao.selectListByHelpDateTerm(
				companyCd, officeCd, haUserId, startDate, startDate);
	}

	/**
     * リストの中に同じユーザIDのスタッフがいるか判断する
     * @param haUserId
     * @param lstCheckStaff
     * @return
     */
    protected boolean isSameStaff(String haUserId, List<HansokuUserExpReservationDto> lstCheckStaff) {
    	if(null == haUserId || "".equals(haUserId)) return true;
    	for(HansokuUserExpReservationDto dtoStaff : lstCheckStaff) {
    		if(dtoStaff.getHaUserId().equals(haUserId)) return true;
    	}
    	return false;
    }

    /**
	 * 担当スタッフ 性別 取得
	 * @param 会社コード
	 * @param ユーザID
	 * @return 性別
	 */
	public String getHaUserSex(Integer companyCd, String haUserId) {
		HansokuUserDto haUserDto = this.hansokuUserDao.selectById(companyCd, haUserId);
		if (haUserDto != null) {
			return haUserDto.getHaUserSex();
		} else {
			return "";
		}
	}

	/**
     * 他店舗に出ているヘルプユーザーのリストを取得する
     * @param companyCd
     * @param officeCd
     * @param tantouId
     * @param reservationDate
     * @return
     */
	public List<HaUserHelpDto> selectListByOtherOfficeHelp(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate){
		return this.haUserHelpDao.selectListByOtherOfficeHelp(
				companyCd, officeCd, tantouId, reservationDate);
	}

	/**
     * 指定店舗のヘルプユーザーのリストを取得する
     * @param companyCd
     * @param officeCd
     * @param tantouId
     * @param reservationDate
     * @return
     */
	public List<HaUserHelpDto> selectListByHelpUser(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate){
		return this.haUserHelpDao.selectListByHelpUser(
				companyCd, officeCd, tantouId, reservationDate);
	}

	/**
     * 指定店舗にユーザーが所属しているか判定する
     * @param companyCd
     * @param officeCd
     * @param tantouId
     * @return
     */
	public int existByHaUserIdOfficeCd(Integer companyCd, Integer officeCd, String tantouId){
		return tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, tantouId);
	}

	/**
	 * 商品で特定機材を使用しているか否か
	 * @return
	 */
	public boolean isGoodsUseEquipment(Integer companyCd, Integer officeCd, List<String> gdsGoodsIdList) {

		if (gdsGoodsIdList == null) {
			return false;
		}

		int cnt = this.goodsSpecificEquipmentDao.selectByGoodsIdList(companyCd, officeCd, gdsGoodsIdList);
		if (cnt > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用コースチケットで特定機材を使用しているか否か
	 * @return
	 */
	public boolean isSalesCourseTicketUseEquipment(Integer companyCd, Integer officeCd, List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList) {

		if (salesCourseTicketsDetailsDtoList == null) {
			return false;
		}

		int cnt = 0;
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {


			cnt = this.goodsSpecificEquipmentDao.selectBySalesCourseTicket(companyCd, officeCd, salesCourseTicketsDetailsDto.getGoodsId(), salesCourseTicketsDetailsDto.getSalesRoundNo());
    		if (cnt > 0) {
    			break;
    		}
		}

		if (cnt > 0) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 利用月会費で特定機材を使用しているか否か
	 * @return
	 */
	public boolean isSalesMonthlyTicketUseEquipment(Integer companyCd, Integer officeCd, List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList) {

		if (salesMonthlyMembershipFeeTicketsDtoList == null) {
			return false;
		}

		int cnt = 0;
		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : salesMonthlyMembershipFeeTicketsDtoList) {


			cnt = this.goodsSpecificEquipmentDao.selectBySalesMonthlyTicket(companyCd, officeCd, salesMonthlyMembershipFeeTicketsDto.getGoodsId(), salesMonthlyMembershipFeeTicketsDto.getRoundNo());
    		if (cnt > 0) {
    			break;
    		}
		}

		if (cnt > 0) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 予約追加(商品)（従来）
	 * @param 予約 Dto
	 * @param 商品グループリスト
	 * @param 商品リスト
	 * @param 販売促進ユーザ Dto
	 * @param memo カルテメモ
	 */
	public void insertReservation(ReservationDto rDto, List<String> grpList, List<String> gdsList, HansokuUserDto huDto,
			List<HansokuUserExpReservationDto> tantouIdItems, Timestamp reservationDate, Timestamp startTime, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems, List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems, String memo,
			List<ReservationAccompanyDto> reservationAccompanyItems) {

		insertReservation(rDto, grpList, gdsList, huDto,
				tantouIdItems, reservationDate, startTime, selectedSalesCourseTicketsDetailsDtoItems,
				goodsTantouReservationDetailsDtoItems, selectedSalesMonthlyMembershipFeeTicketsDtoItems, false, memo, reservationAccompanyItems);

	}

	/**
	 * 予約追加(商品)（2019/8/19 複数予約用にフラグ追加）
	 * @param 予約 Dto
	 * @param 商品グループリスト
	 * @param 商品リスト
	 * @param 販売促進ユーザ Dto
	 * @param tantouIdItems 担当者リスト
	 * @param multiReservationFlg 複数予約時のみtrue
	 * @param memo カルテメモ
	 */
	public void insertReservation(ReservationDto rDto, List<String> grpList, List<String> gdsList, HansokuUserDto huDto,
			List<HansokuUserExpReservationDto> tantouIdItems, Timestamp reservationDate, Timestamp startTime, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems, boolean multiReservationFlg, String memo,
			List<ReservationAccompanyDto> reservationAccompanyItems) {

		// サービスの略称を設定する
		reservationLogic.setAbbreviateName(rDto, gdsList, selectedSalesCourseTicketsDetailsDtoItems, selectedSalesMonthlyMembershipFeeTicketsDtoItems);

		// 予約追加
		this.reservationDao.insert(rDto);
		// 追加した予約の予約コードを取得
		rDto.setReservationCd(this.reservationDao.getCurrvalReservationCdSeq());

		//複数担当者の登録
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {

			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    			ReservationStaffDto reservationStaffDto = new ReservationStaffDto();

    			//会社コード
    			reservationStaffDto.setCompanyCd(rDto.getCompanyCd());
    			//オフィスコード
                reservationStaffDto.setOfficeCd(rDto.getOfficeCd());
                //端末ID
                reservationStaffDto.setTermId(rDto.getTermId());
                //予約コード
                reservationStaffDto.setReservationCd(rDto.getReservationCd());
                //施術担当者ID
                reservationStaffDto.setHaUserId(hansokuUserExpReservationDto.getHaUserId());

    			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
    			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + hansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

        		tantouStartTime = this.combineReservationDateTime(reservationDate, tantouStartTime, startTime);
        		tantouEndTime = this.combineReservationDateTime(reservationDate, tantouEndTime, startTime);

                //開始時間
                reservationStaffDto.setReservationStartTime(tantouStartTime);
                //終了時間
                reservationStaffDto.setReservationEndTime(tantouEndTime);
                //削除フラグ
                reservationStaffDto.setDeleteFlg(false);
                //登録ユーザ
                reservationStaffDto.setRegUser(huDto.getHaUserId());
                //登録日付
                reservationStaffDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                reservationStaffDto.setUpdUser(huDto.getHaUserId());
                //更新日付
                reservationStaffDto.setTimestamp(GrDate.getSysTimestamp());
                //指名フラグ
                reservationStaffDto.setNominateFlg(hansokuUserExpReservationDto.isNominateFlg());

    			reservationStaffDao.insert(reservationStaffDto);
			}
		}
		//販売済みコースチケット
		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

    			//予約した店舗コード
    			salesCourseTicketsDetailsDto.setReserveOfficeCd(rDto.getOfficeCd());
      			//予約した端末ID
                salesCourseTicketsDetailsDto.setReserveTermId(rDto.getTermId());
      			//予約コード
                salesCourseTicketsDetailsDto.setReservationCd(rDto.getReservationCd());

                salesCourseTicketsDetailsDao.update(salesCourseTicketsDetailsDto);
    		}
		}

		// 販売済み月会費
		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

				// 予約した店舗コード
				salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(rDto.getOfficeCd());
				// 予約した端末ID
				salesMonthlyMembershipFeeTicketsDto.setReserveTermId(rDto.getTermId());
				// 予約コード
				salesMonthlyMembershipFeeTicketsDto.setReservationCd(rDto.getReservationCd());

				salesMonthlyMembershipFeeTicketsDao.update(salesMonthlyMembershipFeeTicketsDto);
			}
		}

		//予約商品
		//以下の条件以外ならば、予約商品関連のデータ登録
		// サービス未定
		// データ異常 サービス未定となる
		if(!(null == grpList || null == gdsList || 0 == gdsList.size()) && !(grpList.size() != gdsList.size())) {

    		// 予約詳細追加
    		int maxCount = gdsList.size();
    		Long reservationDetailsCd = null;
    		GoodsDto goodsDto = null;
    		for(int i = 0; i < maxCount;i++) {
    			//String grpId = grpList.get(i);
    			String gdsId = gdsList.get(i);

    			//画面から削除された商品は対象外
    			if (ReservationLogic.GOODS_CANCEL_STR.equals(gdsId)){
    				continue;
    			}

    			//商品を削除して、再度同じ商品を追加すると商品グループと商品のリストにズレが出るので商品コードから商品グループを取得
    			goodsDto = this.goodsDao.selectById(rDto.getCompanyCd(), gdsId);
    			String grpId = goodsDto.getGdsGoodsGroup();
    			goodsDto = null;

    			// 予約詳細
    			ReservationDetailsDto rdDto = new ReservationDetailsDto();
    			// 会社コード
    			rdDto.setCompanyCd(rDto.getCompanyCd());
    			// オフィスコード
    			rdDto.setOfficeCd(rDto.getOfficeCd());
    			// 端末ID
    			rdDto.setTermId(rDto.getTermId());
    			// 予約コード
    			rdDto.setReservationCd(rDto.getReservationCd());
    			// 商品グループ
    			rdDto.setGoodsGroup(grpId);
    			// 商品ID
    			rdDto.setGoodsId(gdsId);
    			// 登録ユーザ
    			rdDto.setRegUser(huDto.getHaUserId());
    			// 登録日付
    			rdDto.setRegDate(GrDate.getSysTimestamp());
    			// 更新ユーザ
    			rdDto.setUpdUser(huDto.getHaUserId());
    			// 更新日付
    			rdDto.setTimestamp(GrDate.getSysTimestamp());

                //商品担当者での追加項目
    			ReservationDetailsDto goodsTantouReservationDetailsDtoTarget = null;
    			for (ReservationDetailsDto goodsTantouReservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
    				if (gdsId.equals(goodsTantouReservationDetailsDto.getGoodsId())) {
    					//予約時商品金額(税込)
                        rdDto.setReservationGoodsPrice(goodsTantouReservationDetailsDto.getReservationGoodsPrice());
                        //予約時商品担当者ID
                        rdDto.setReservationGoodsTantouId(goodsTantouReservationDetailsDto.getReservationGoodsTantouId());
                        //予約時商品担当者名
                        rdDto.setReservationGoodsTantouName(goodsTantouReservationDetailsDto.getReservationGoodsTantouName());
                        //価格入力フラグ（ture：価格を入力する。false：価格固定）
                        rdDto.setReservationPriceInputFlg(goodsTantouReservationDetailsDto.isReservationPriceInputFlg());
                        //その他商品番号
                        rdDto.setReservationOtherGoodsNo(goodsTantouReservationDetailsDto.getReservationOtherGoodsNo());
                        //数量
                        rdDto.setReservationGoodsAmount(goodsTantouReservationDetailsDto.getReservationGoodsAmount());
                        goodsTantouReservationDetailsDtoTarget = goodsTantouReservationDetailsDto;
    					break;
    				}
    			}

    			// 予約詳細追加
    			this.reservationDetailsDao.insert(rdDto);
    			//予約明細コードの取得
    			reservationDetailsCd = this.reservationDetailsDao.getCurrvalReservationCdSeq();
    			if (goodsTantouReservationDetailsDtoTarget != null) {
    				goodsTantouReservationDetailsDtoTarget.setReservationDetailsCd(reservationDetailsCd);
    			}

    		}

    		//測定施術時間の登録
			for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
				TreatmentTimeDto treatmentTimeDto = reservationDetailsDto.getTreatmentTimeDto();
				treatmentTimeDto.setCompanyCd(rDto.getCompanyCd());
				treatmentTimeDto.setOfficeCd(rDto.getOfficeCd());
				treatmentTimeDto.setTermId(rDto.getTermId());
				treatmentTimeDto.setHaUserId(reservationDetailsDto.getReservationGoodsTantouId());
				treatmentTimeDto.setReservationCd(rDto.getReservationCd().intValue());
				treatmentTimeDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd().intValue());
				treatmentTimeDto.setRegUser(huDto.getHaUserId());
				treatmentTimeDto.setRegDate(GrDate.getSysTimestamp());
				treatmentTimeDto.setUpdUser(huDto.getHaUserId());
				treatmentTimeDto.setUpdDate(GrDate.getSysTimestamp());

				this.treatmentTimeDao.insert(treatmentTimeDto);
			}

    		//商品工程担当者の登録
    		Integer reservationGoodsProcessChargeNo = this.reservationGoodsProcessChargeDao.selectMaxReservationGoodsProcessChargeNo(rDto.getCompanyCd(),
    				rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue());
    		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
        		for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
            		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
            			if (!GrStr.isBlank(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
                			reservationGoodsProcessChargeNo++;
                			reservationGoodsProcessChargeDto.setTermId("0");
                			reservationGoodsProcessChargeDto.setReservationCd(rDto.getReservationCd().intValue());
                			reservationGoodsProcessChargeDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd().intValue());
                			reservationGoodsProcessChargeDto.setReservationGoodsProcessChargeNo(reservationGoodsProcessChargeNo);
                			// 登録ユーザ
                			reservationGoodsProcessChargeDto.setRegUser(huDto.getHaUserId());
                			// 登録日付
                			reservationGoodsProcessChargeDto.setRegDate(GrDate.getSysTimestamp());
                			// 更新ユーザ
                			reservationGoodsProcessChargeDto.setUpdUser(huDto.getHaUserId());
                			// 更新日付
                			reservationGoodsProcessChargeDto.setTimestamp(GrDate.getSysTimestamp());
                			this.reservationGoodsProcessChargeDao.insert(reservationGoodsProcessChargeDto);
            			}
            		}
        		}
    		}

    		//商品工程測定施術時間の登録
    		if (goodsTantouReservationDetailsDtoItems != null) {
    			for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
            		for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
                		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
                			TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
                			if (!GrStr.isBlank(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
                				treatmentTimeGoodsProcessDto.setCompanyCd(rDto.getCompanyCd());
								treatmentTimeGoodsProcessDto.setOfficeCd(reservationGoodsProcessChargeDto.getOfficeCd());
								treatmentTimeGoodsProcessDto.setTermId(reservationGoodsProcessChargeDto.getTermId());
								treatmentTimeGoodsProcessDto.setHaUserId(reservationGoodsProcessChargeDto.getProcessHaUserId());
								treatmentTimeGoodsProcessDto.setReservationCd(reservationGoodsProcessChargeDto.getReservationCd());
								treatmentTimeGoodsProcessDto.setReservationDetailsCd(reservationGoodsProcessChargeDto.getReservationDetailsCd());
								treatmentTimeGoodsProcessDto.setReservationGoodsProcessChargeNo(reservationGoodsProcessChargeDto.getReservationGoodsProcessChargeNo());
								treatmentTimeGoodsProcessDto.setRegUser(huDto.getHaUserId());
								treatmentTimeGoodsProcessDto.setRegDate(GrDate.getSysTimestamp());
								treatmentTimeGoodsProcessDto.setUpdUser(huDto.getHaUserId());
								treatmentTimeGoodsProcessDto.setUpdDate(GrDate.getSysTimestamp());

								this.treatmentTimeGoodsProcessDao.insert(treatmentTimeGoodsProcessDto);
                			}
                		}
            		}
    			}
    		}

    		if (goodsTantouReservationDetailsDtoItems != null) {

        		//最大予約特定機材コードを取得
        		int selectMaxReservationSpecificEquipmentCd =
        			this.reservationSpecificEquipmentDao.selectMaxReservationSpecificEquipmentCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

        		//特定機材の登録（通常技術用）
        		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

            		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {

            			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
            				continue;
            			}

            			selectMaxReservationSpecificEquipmentCd++;
            			reservationSpecificEquipmentDto.setReservationSpecificEquipmentCd(selectMaxReservationSpecificEquipmentCd);
                    	reservationSpecificEquipmentDto.setCompanyCd(rDto.getCompanyCd());
                    	reservationSpecificEquipmentDto.setOfficeCd(rDto.getOfficeCd());
                    	reservationSpecificEquipmentDto.setTermId(rDto.getTermId());
                    	reservationSpecificEquipmentDto.setReservationCd(rDto.getReservationCd());
                    	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                    	reservationSpecificEquipmentDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd());
                    	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                    	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
            			// 登録ユーザ
            			reservationSpecificEquipmentDto.setRegUser(huDto.getHaUserId());
            			// 登録日付
            			reservationSpecificEquipmentDto.setRegDate(GrDate.getSysTimestamp());
            			// 更新ユーザ
            			reservationSpecificEquipmentDto.setUpdUser(huDto.getHaUserId());
            			// 更新日付
            			reservationSpecificEquipmentDto.setUpdDate(GrDate.getSysTimestamp());
            			this.reservationSpecificEquipmentDao.insert(reservationSpecificEquipmentDto);
            		}
        		}
    		}

		}

		if (selectedSalesCourseTicketsDetailsDtoItems != null) {

    		//施術時間販売済コースチケットの登録
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
				TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = salesCourseTicketsDetailsDto.getTreatmentTimeSalesCourseTicketDto();
				treatmentTimeSalesCourseTicketDto.setCompanyCd(rDto.getCompanyCd());
				treatmentTimeSalesCourseTicketDto.setOfficeCd(rDto.getOfficeCd());
				treatmentTimeSalesCourseTicketDto.setTermId(rDto.getTermId());
				treatmentTimeSalesCourseTicketDto.setHaUserId(salesCourseTicketsDetailsDto.getSalesGoodsTantouId());
				treatmentTimeSalesCourseTicketDto.setReservationCd(rDto.getReservationCd().intValue());
				treatmentTimeSalesCourseTicketDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
				treatmentTimeSalesCourseTicketDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
				treatmentTimeSalesCourseTicketDto.setRegUser(huDto.getHaUserId());
				treatmentTimeSalesCourseTicketDto.setRegDate(GrDate.getSysTimestamp());
				treatmentTimeSalesCourseTicketDto.setUpdUser(huDto.getHaUserId());
				treatmentTimeSalesCourseTicketDto.setUpdDate(GrDate.getSysTimestamp());

				this.treatmentTimeSalesCourseTicketDao.insert(treatmentTimeSalesCourseTicketDto);
			}

    		//商品工程担当者の登録
    		Integer reservationCourseTicketProcessChargeNo = this.reservationCourseTicketProcessChargeDao.selectMaxReservationCourseTicketProcessChargeNo(rDto.getCompanyCd(),
    				rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue());
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
        		for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
            		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto.getReservationCourseTicketProcessChargeDtoItems()) {
            			if (!GrStr.isBlank(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
                			reservationCourseTicketProcessChargeNo++;
                			reservationCourseTicketProcessChargeDto.setOfficeCd(rDto.getOfficeCd());
                			reservationCourseTicketProcessChargeDto.setTermId(rDto.getTermId());
                			reservationCourseTicketProcessChargeDto.setReservationCd(rDto.getReservationCd().intValue());
                			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                			reservationCourseTicketProcessChargeDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
                			reservationCourseTicketProcessChargeDto.setReservationCourseTicketProcessChargeNo(reservationCourseTicketProcessChargeNo);
                			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsOfficeCd(salesCourseTicketsDetailsDto.getOfficeCd());
                			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsTermId(salesCourseTicketsDetailsDto.getTermId());
                			// 登録ユーザ
                			reservationCourseTicketProcessChargeDto.setRegUser(huDto.getHaUserId());
                			// 登録日付
                			reservationCourseTicketProcessChargeDto.setRegDate(GrDate.getSysTimestamp());
                			// 更新ユーザ
                			reservationCourseTicketProcessChargeDto.setUpdUser(huDto.getHaUserId());
                			// 更新日付
                			reservationCourseTicketProcessChargeDto.setTimestamp(GrDate.getSysTimestamp());
                			this.reservationCourseTicketProcessChargeDao.insert(reservationCourseTicketProcessChargeDto);
            			}
            		}
        		}
    		}

    		//商品工程測定施術時間の登録
    		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
    			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
    				for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
                		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto.getReservationCourseTicketProcessChargeDtoItems()) {
                			TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcess = reservationCourseTicketProcessChargeDto.getTreatmentTimeCourseTicketProcessDto();
                			if (!GrStr.isBlank(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
                				treatmentTimeCourseTicketProcess.setCompanyCd(rDto.getCompanyCd());
								treatmentTimeCourseTicketProcess.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
								treatmentTimeCourseTicketProcess.setTermId(reservationCourseTicketProcessChargeDto.getTermId());
								treatmentTimeCourseTicketProcess.setHaUserId(reservationCourseTicketProcessChargeDto.getProcessHaUserId());
								treatmentTimeCourseTicketProcess.setReservationCd(reservationCourseTicketProcessChargeDto.getReservationCd());
								treatmentTimeCourseTicketProcess.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
								treatmentTimeCourseTicketProcess.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
								treatmentTimeCourseTicketProcess.setReservationCourseTicketProcessChargeNo(reservationCourseTicketProcessChargeDto.getReservationCourseTicketProcessChargeNo());
								treatmentTimeCourseTicketProcess.setRegUser(huDto.getHaUserId());
								treatmentTimeCourseTicketProcess.setRegDate(GrDate.getSysTimestamp());
								treatmentTimeCourseTicketProcess.setUpdUser(huDto.getHaUserId());
								treatmentTimeCourseTicketProcess.setUpdDate(GrDate.getSysTimestamp());

								this.treatmentTimeCourseTicketProcessDao.insert(treatmentTimeCourseTicketProcess);
                			}
                		}
            		}
    			}
    		}

    		//最大予約特定機材コードを取得
    		int selectMaxReservationSpecificEquipmentCd =
    			this.reservationSpecificEquipmentDao.selectMaxReservationSpecificEquipmentCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//特定機材の登録（コースチケット用）
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

        		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {

        			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
        				continue;
        			}

        			selectMaxReservationSpecificEquipmentCd++;
        			reservationSpecificEquipmentDto.setReservationSpecificEquipmentCd(selectMaxReservationSpecificEquipmentCd);
                	reservationSpecificEquipmentDto.setCompanyCd(rDto.getCompanyCd());
                	reservationSpecificEquipmentDto.setOfficeCd(rDto.getOfficeCd());
                	reservationSpecificEquipmentDto.setTermId(rDto.getTermId());
                	reservationSpecificEquipmentDto.setReservationCd(rDto.getReservationCd());
                	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                   	reservationSpecificEquipmentDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
        			// 登録ユーザ
        			reservationSpecificEquipmentDto.setRegUser(huDto.getHaUserId());
        			// 登録日付
        			reservationSpecificEquipmentDto.setRegDate(GrDate.getSysTimestamp());
        			// 更新ユーザ
        			reservationSpecificEquipmentDto.setUpdUser(huDto.getHaUserId());
        			// 更新日付
        			reservationSpecificEquipmentDto.setUpdDate(GrDate.getSysTimestamp());
        			this.reservationSpecificEquipmentDao.insert(reservationSpecificEquipmentDto);
        		}
    		}
		}

		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {

    		//最大予約特定機材コードを取得
    		int selectMaxReservationSpecificEquipmentCd =
    			this.reservationSpecificEquipmentDao.selectMaxReservationSpecificEquipmentCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//特定機材の登録（月会費用）
    		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

        		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesMonthlyMembershipFeeTicketsDto.getReservationSpecificEquipmentDtoItems()) {

        			if (reservationSpecificEquipmentDto.getRseDeleteFlag() != null && reservationSpecificEquipmentDto.getRseDeleteFlag()) {
        				continue;
        			}

        			selectMaxReservationSpecificEquipmentCd++;
        			reservationSpecificEquipmentDto.setReservationSpecificEquipmentCd(selectMaxReservationSpecificEquipmentCd);
                	reservationSpecificEquipmentDto.setCompanyCd(rDto.getCompanyCd());
                	reservationSpecificEquipmentDto.setOfficeCd(rDto.getOfficeCd());
                	reservationSpecificEquipmentDto.setTermId(rDto.getTermId());
                	reservationSpecificEquipmentDto.setReservationCd(rDto.getReservationCd());
                	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                	reservationSpecificEquipmentDto.setSmmftOfficeCd(salesMonthlyMembershipFeeTicketsDto.getOfficeCd());
                	reservationSpecificEquipmentDto.setSmmftTermId(salesMonthlyMembershipFeeTicketsDto.getTermId());
                	reservationSpecificEquipmentDto.setSmmftSmmfgNo(salesMonthlyMembershipFeeTicketsDto.getSmmfgNo());
                	reservationSpecificEquipmentDto.setSmmftSmmfpNo(salesMonthlyMembershipFeeTicketsDto.getSmmfpNo());
                	reservationSpecificEquipmentDto.setSmmftSmmftNo(salesMonthlyMembershipFeeTicketsDto.getSmmftNo());
                	reservationSpecificEquipmentDto.setSmmftRegistKbn(salesMonthlyMembershipFeeTicketsDto.getRegistKbn());
                	reservationSpecificEquipmentDto.setSmmftOrgRoundNo(salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo());
                	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
        			// 登録ユーザ
        			reservationSpecificEquipmentDto.setRegUser(huDto.getHaUserId());
        			// 登録日付
        			reservationSpecificEquipmentDto.setRegDate(GrDate.getSysTimestamp());
        			// 更新ユーザ
        			reservationSpecificEquipmentDto.setUpdUser(huDto.getHaUserId());
        			// 更新日付
        			reservationSpecificEquipmentDto.setUpdDate(GrDate.getSysTimestamp());
        			this.reservationSpecificEquipmentDao.insert(reservationSpecificEquipmentDto);
        		}
    		}
		}

		//Mリハ予約メモカスタマイズ
		if(this.hmCommonLogic.isMrihaRsvMemoCustomize(rDto.getCompanyCd())) {
			// カルテのメモ保存
			KarteDto karteDto = new KarteDto();
			karteDto.setCompanyCd(rDto.getCompanyCd());
			karteDto.setOfficeCd(rDto.getOfficeCd());
			karteDto.setTermId(rDto.getTermId());
			karteDto.setReservationCd(rDto.getReservationCd());
			karteDto.setImageServerSaveFlag(true);
			karteDto.setImagePath1(null);
			karteDto.setImagePath2(null);
			karteDto.setImagePath3(null);
			karteDto.setMemoText(memo);
			karteDto.setRegUser(huDto.getHaUserId());
			karteDto.setRegDate(GrDate.getSysTimestamp());
			karteDto.setUpdUser(huDto.getHaUserId());
			karteDto.setTimestamp(GrDate.getSysTimestamp());
			karteDao.insert(karteDto);

			//電子カルテデータがない場合は予約日が一番新しい電子カルテデータを取得する
			KarteDto lastKarte = this.karteDao.selectLastKarteByKaiinNo2(rDto.getCompanyCd(),
					rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(),
					rDto.getKaiinNo());
			List<KarteFeatureBeautyDiagnosisDto> featureList = null;
			if(lastKarte != null) {
				//予約日が一番新しい電子カルテデータからビューティー診断情報を取得する
				featureList = this.karteFeatureBeautyDiagnosisDao.selectByReservationCd(lastKarte.getCompanyCd(),
						lastKarte.getOfficeCd(), lastKarte.getTermId(), lastKarte.getReservationCd());
				for (KarteFeatureBeautyDiagnosisDto kfbdDto: featureList) {
					kfbdDto.setTermId(rDto.getTermId());
					kfbdDto.setReservationCd(rDto.getReservationCd());
					kfbdDto.setRegUser(huDto.getHaUserId());
					kfbdDto.setRegDate(GrDate.getSysTimestamp());
					kfbdDto.setUpdUser(huDto.getHaUserId());
					kfbdDto.setTimestamp(GrDate.getSysTimestamp());
					this.karteFeatureBeautyDiagnosisDao.insert(kfbdDto);
				}
			}
		}

		//同行者
		if(this.hmCommonLogic.isCustomizeReservationAccompanyInquiries(rDto.getCompanyCd()) && reservationAccompanyItems != null) {
			for(ReservationAccompanyDto reservationAccompany : reservationAccompanyItems) {
				if(reservationAccompany.getKokyakuCd() != null) {
					reservationAccompany.setCompanyCd(rDto.getCompanyCd());
					reservationAccompany.setOfficeCd(rDto.getOfficeCd());
					reservationAccompany.setTermId(rDto.getTermId());
					reservationAccompany.setReservationCd(rDto.getReservationCd());
					reservationAccompany.setRegUser(huDto.getHaUserId());
					reservationAccompany.setRegDate(GrDate.getSysTimestamp());
					reservationAccompany.setUpdUser(huDto.getHaUserId());
					reservationAccompany.setTimestamp(GrDate.getSysTimestamp());
					this.reservationAccompanyDao.insert(reservationAccompany);
				}
			}
		}

		//予約変更履歴
		// this.insertReservationChangeLog(1, null, rDto, null, goodsTantouReservationDetailsDtoItems, null, selectedSalesCourseTicketsDetailsDtoItems, huDto);

		// 2019/8/19 複数予約用パラメータ付与
		this.insertReservationChangeLog(1, null, rDto, null, goodsTantouReservationDetailsDtoItems, null, selectedSalesCourseTicketsDetailsDtoItems, null, selectedSalesMonthlyMembershipFeeTicketsDtoItems, huDto,
				multiReservationFlg);

	}

	/**
	 * 仮予約を取得する
	 * @param tReservationCd
	 * @return
	 */
	public TentativeReservationDto selectTentativeReservation(Long tReservationCd) {
		return this.tentativeReservationDao.selectById(tReservationCd);
	}

	/**
	 * 予約削除
	 * @param rDto
	 * @return
	 */
	public Integer deleteTentativeReservation(Long tReservationCd, HansokuUserDto huDto){
		// 仮予約を取得する
		TentativeReservationDto dto = selectTentativeReservation(tReservationCd);
		int nRet = 0;
		if(null != dto) {
			dto.setDeleteFlag(true);
			// 登録ユーザ
			dto.setRegUser(huDto.getHaUserId());
			// 登録日付
			dto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			dto.setUpdUser(huDto.getHaUserId());
			// 更新日付
			dto.setUpdDate(GrDate.getSysTimestamp());
			nRet = tentativeReservationDao.update(dto);
		}
		return nRet;
	}

	/**
	 * 予約担当名の取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param reservationDate
	 * @return
	 */
	public String getReservatedStuffName(Integer companyCd, String haUserId, Timestamp reservationDate) {

		String ret = "";
		HansokuUserDto hansokuUserDto = hansokuUserDao.selectByPeriod(companyCd, haUserId, GrDate.timestampToStr(reservationDate, "yyyyMMdd"));

		if (hansokuUserDto != null) {
			ret = hansokuUserDto.getHaUserName();
		}

		return ret;
	}

	/**
	 * 予約取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public ReservationDto selectReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		ReservationDto rDto = this.reservationDao.selectReservationByPrimaryKey(companyCd, officeCd, termId, reservationCd);

		if (rDto != null) {
			//顧客名
			if (!GrStr.isBlank(rDto.getKokyakuKyaName())) {
				rDto.setKyaName(rDto.getKyaName());
			}
			//顧客名(姓)
			if (!GrStr.isBlank(rDto.getKokyakuKyaNameSei())) {
				rDto.setKyaNameSei(rDto.getKokyakuKyaNameSei());
			}
			//顧客名(名)
			if (!GrStr.isBlank(rDto.getKokyakuKyaNameMei())) {
				rDto.setKyaNameMei(rDto.getKokyakuKyaNameMei());
			}
			//性別
			if (!GrStr.isBlank(rDto.getKokyakuKyaSex())) {
				rDto.setKyaSex(rDto.getKokyakuKyaSex());
			}
			//電話番号
			if (!GrStr.isBlank(rDto.getKokyakuKyaMTel1())) {
				rDto.setKyaTel(rDto.getKokyakuKyaMTel1());
			} else if (!GrStr.isBlank(rDto.getKokyakuKyaTel1())) {
				rDto.setKyaTel(rDto.getKokyakuKyaTel1());
			}
		}

		return rDto;
	}

	/**
	 * 施術担当者の指名設定取得
	 *
	 * @param companyCd 会社コード
	 * @return 施術担当者の指名設定
	 */
	public boolean getReservationNominateFlg(Integer companyCd) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null || posSystemManageCompanyDto.isReservationNominateFlg() == null) return true;

		return posSystemManageCompanyDto.isReservationNominateFlg();
	}

	/**
	 * スタッフ毎の施術目安時間調整(Map)取得
	 *
	 * @param companyCd 会社コード
	 * @return スタッフ毎の施術目安時間調整(Map)
	 */
	public Map<String, Map<String, Integer>> getWorkStanbyHourMap(Integer companyCd) {

		List<WorkStanbyHourDto> wshList = workStanbyHourDao.selectAllList(companyCd);
		Map<String, Map<String, Integer>> wshhMap = new HashMap<String, Map<String, Integer>>();

		for (WorkStanbyHourDto wsh : wshList) {
			// Check if the outer key exists in the outer map
			if (wshhMap.containsKey(wsh.getHaUserId())) {
				// Retrieve the corresponding inner map
				Map<String, Integer> wshgMap = wshhMap.get(wsh.getHaUserId());
				// Add the new key-value pair to the inner map
				wshgMap.put(wsh.getGoodsGroup(), wsh.getAdjustmentTime());
			} else {
				// Create a new inner map
				Map<String, Integer> wshgMap = new HashMap<String, Integer>();
				// Add the new key-value pair to the new inner map
				wshgMap.put(wsh.getGoodsGroup(), wsh.getAdjustmentTime());
				// Put the new inner map into the outer map
				wshhMap.put(wsh.getHaUserId(), wshgMap);
			}
		}

		return wshhMap;
	}

	/**
	 * 施術時間にスタッフ毎の施術目安時間調整を追加
	 * @author kakuta
	 *
	 * @param rdList 予約詳細リスト
	 * @param companyCd 会社コード
	 * @return 施術目安時間調整合計
	 */
	public Integer setAdjustmentTime(List<ReservationDetailsDto> rdList, Integer companyCd) {
		Map<String, Map<String, Integer>> wshhMap = this.getWorkStanbyHourMap(companyCd);
		Map<String, Integer> wshgMap = null;
		Integer adjustmentTime = 0;
        Integer adjustmentTimeTotal = 0;
		for (ReservationDetailsDto rdDto: rdList) {
			rdDto.setAdjustmentTime(0);
			wshgMap = wshhMap.get(rdDto.getReservationGoodsTantouId());
			if (wshgMap == null) continue;

			adjustmentTime = wshgMap.get(rdDto.getGoodsGroup());
			if (adjustmentTime == null) continue;

			rdDto.setAdjustmentTime(adjustmentTime);
			adjustmentTimeTotal += adjustmentTime;
		}
		return adjustmentTimeTotal;
	}

	/**
	 * チケットの施術時間にスタッフ毎の施術目安時間調整を追加
	 *
	 * @author shrinidhi
	 *
	 * @param sctdList 販売済コースチケット明細リスト
	 * @param companyCd 会社コード
	 * @return 施術目安時間調整合計
	 */
	public Integer setAdjustmentTimeTicket(List<SalesCourseTicketsDetailsDto> sctdList, Integer companyCd) {
		Map<String, Map<String, Integer>> wshhMap = this.getWorkStanbyHourMap(companyCd);
		Map<String, Integer> wshgMap = null;
		Integer adjustmentTime = 0;
		Integer adjustmentTimeTotal = 0;
		for (SalesCourseTicketsDetailsDto sctdDto : sctdList) {
			sctdDto.setAdjustmentTime(0);
			wshgMap = wshhMap.get(sctdDto.getSalesGoodsTantouId());
			if (wshgMap == null)
				continue;

			adjustmentTime = wshgMap.get(sctdDto.getGoodsGroup());
			if (adjustmentTime == null)
				continue;

			sctdDto.setAdjustmentTime(adjustmentTime);
			adjustmentTimeTotal += adjustmentTime;
		}
		return adjustmentTimeTotal;
	}

	/**
	 * 電子カルテアプリ起動用リンク取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param userId
	 * @return
	 * @throws IOException
	 */
	public String getKarteAppLinkUrl(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String userId) throws IOException{

		String sroot = this.hmProp.rPropStr( HmConst.HMMS_WEBAPP_ROOT_PROPKEY );

		String url;

		if(sroot.startsWith("https://")){
			url = sroot.replaceFirst("https://", "pkkarte://");
			url += "view/hmms/hmms082/hmms08200.html?v=5&s=true";
		}else{
			url = sroot.replaceFirst("http://", "pkkarte://");
			url += "view/hmms/hmms082/hmms08200.html?v=5&s=false";
		}

		url += "&c=" + companyCd.toString() + "&o=" + officeCd.toString() + "&t=" + termId + "&r=" + reservationCd.toString() + "&l=" + userId;

		return url;

	}

	/**
	 * 改行を<br/>に置換する
	 * @param val
	 * @return
	 */
	public String replaceNewLineToBrTag(String val){
		if(val == null)return null;
		return val.replace("\r\n", "\n").replace("\n", "<br/>");
	}

	/**
	 * 特定機材時間、予約重複チェック
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param reservationCd
	 * @param goodsSpecificEquipmentDtoList
	 * @param courseSpecificEquipmentDtoList
	 * @return
	 */
	public String checkReservationEquipmentQuantity(Integer companyCd, Integer officeCd, Timestamp reservationDate, Long reservationCd,
			List<ReservationSpecificEquipmentDto> useReservationSpecificEquipmentDtoList) {

    	HashMap<Integer, String> errEquipmentMap = new HashMap<Integer, String>();
    	String msg = null;

		try {

    		if (useReservationSpecificEquipmentDtoList == null || useReservationSpecificEquipmentDtoList.size() == 0) {
    			return null;
    		}

        	//担当者ごとの予約
        	ArrayList<ReservationSpecificEquipmentDto> rList = new ArrayList<ReservationSpecificEquipmentDto>();

    		//選択された特定機材
    		ArrayList<Integer> equipmentIdList = new ArrayList<Integer>();
    		for (ReservationSpecificEquipmentDto rseDto : useReservationSpecificEquipmentDtoList) {
        		if (!equipmentIdList.contains(rseDto.getEquipmentId())) {
        			equipmentIdList.add(rseDto.getEquipmentId());
        		}
        		//同時使用数を保存
        		int sameTime = 0;
        		for (ReservationSpecificEquipmentDto orseDto : useReservationSpecificEquipmentDtoList) {
        			if (rseDto.getEquipmentId().equals(orseDto.getEquipmentId())) {
    					if ((GrDate.checkTime(rseDto.getRseEndTime(), orseDto.getRseStartTime()) && GrDate.checkTime(orseDto.getRseEndTime(), rseDto.getRseStartTime())) ||
    							(rseDto.getRseStartTime().compareTo(orseDto.getRseStartTime()) == 0 && rseDto.getRseEndTime().compareTo(orseDto.getRseEndTime()) == 0)) {
            				sameTime++;
            			}
        			}
        		}
        		//自分も含めた同時使用数
        		rseDto.setSameTime(sameTime);
    		}
    		//予約の合計時間（予約するスタッフの施術時間から開始の最小と終了の最大を取得）
			Timestamp timeS = GrDate.maxValue();
			Timestamp timeE = GrDate.minValue();
			for (ReservationSpecificEquipmentDto rseDto : useReservationSpecificEquipmentDtoList) {
				if (GrDate.checkTime(timeS, rseDto.getRseStartTime())) {
					timeS = rseDto.getRseStartTime();
				}
				if (GrDate.checkTime(rseDto.getRseEndTime(), timeE)) {
					timeE = rseDto.getRseEndTime();
				}
			}

			//選択された特定機材、予約の合計時間により予約を取得
			Integer rCd = null;
			if (reservationCd != null) {
				rCd = reservationCd.intValue();
			}
        	List<ReservationSpecificEquipmentDto> allRList = this.reservationSpecificEquipmentDao.selectReservation2AllEquipment(
        			companyCd, officeCd, GrDate.timestampToStr(reservationDate, "yyyyMMdd"), GrDate.timestampToStr(timeE, "yyyyMMdd HHmmss"), GrDate.timestampToStr(timeS, "yyyyMMdd HHmmss"),
        			equipmentIdList, rCd, null);


    		if (allRList.size() > 0) {

           		Integer preEquipmentId = allRList.get(0).getEquipmentId();
        		for (ReservationSpecificEquipmentDto allR : allRList) {

        			//特定機材ごとにチェック
    				if (!GrNumeric.compareInteger(preEquipmentId, allR.getEquipmentId())) {

    					//対応可能数の確認
    					checkReservationEquipmentQuantity(preEquipmentId, rList, useReservationSpecificEquipmentDtoList, errEquipmentMap);
    					preEquipmentId = allR.getEquipmentId();
    					rList.clear();
    				}

    				rList.add(allR);

    			}

        		if (rList.size() > 0) {

					//対応可能人数の確認
					checkReservationEquipmentQuantity(preEquipmentId, rList, useReservationSpecificEquipmentDtoList, errEquipmentMap);
        		}
    		}

			//対象時間内で予約が登録されていなくても
			//今回の予約内で最大数を超えるものがあればエラー
    		//検索結果があったとしても同じ機材かつ時間が無ければチェックされないので、DBから取得したリストの有無にかかわらず実行する
    		int idx = 0;
			for (ReservationSpecificEquipmentDto rseDto : useReservationSpecificEquipmentDtoList) {
				if (rseDto.getSeqEquipmentQuantity() == null || rseDto.getSeqEquipmentQuantity() <= (rseDto.getSameTime()-1)) {

					errEquipmentMap.put(idx, rseDto.getRseEquipmentName() + " (" + GrDate.timestampToStr(rseDto.getRseStartTime(), "HH:mm") + "～" + GrDate.timestampToStr(rseDto.getRseEndTime(), "HH:mm") + ")");
           			//errCnt++;
				}
				idx++;
			}

        	if (errEquipmentMap.size() > 0) {

        		msg = "以下の機材は、\n設定された時間帯での予約最大数を超えます。\n\n";
        		for(Map.Entry<Integer, String> e : errEquipmentMap.entrySet()) {
        			msg += e.getValue() + "\n";
        		}
        		return msg;
        	}

		} finally {
			errEquipmentMap.clear();
			errEquipmentMap = null;
		}

		return msg;
	}

    /**
     * 最大数のチェック
     *
     * @param preEquipmentId
     * @param rList
     * @param useReservationSpecificEquipmentDtoList
     * @param errEquipmentMap
     */
    private void checkReservationEquipmentQuantity(Integer preEquipmentId, ArrayList<ReservationSpecificEquipmentDto> rList,
    		List<ReservationSpecificEquipmentDto> useReservationSpecificEquipmentDtoList, HashMap<Integer, String> errEquipmentMap) {

    	ArrayList<ReservationSpecificEquipmentDto> copyrList = null;

    	int idx = 0;
		for (ReservationSpecificEquipmentDto rseDto : useReservationSpecificEquipmentDtoList) {

			if (GrNumeric.compareInteger(preEquipmentId, rseDto.getEquipmentId())) {


            	copyrList = null;
            	copyrList = new ArrayList<ReservationSpecificEquipmentDto>();
            	for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : rList) {
    				copyrList.add(reservationSpecificEquipmentDto.clone());
    			}

    			//今回の予約にかぶっていないものは削除（合計時間で予約を取得しているので、担当者ごとの時間ではかぶっていないものも取得しているため）
                Iterator<ReservationSpecificEquipmentDto> itr = copyrList.iterator();
                ReservationSpecificEquipmentDto equipmentAllResDto = null;
                while(itr.hasNext()){
                	equipmentAllResDto = itr.next();
                	if (!(GrDate.checkTime(rseDto.getRseEndTime(), equipmentAllResDto.getRseStartTime())
                			&& GrDate.checkTime(equipmentAllResDto.getRseEndTime(), rseDto.getRseStartTime()))) {
                		itr.remove();
                	}
                }

    			if (!this.logicCheckReservationEquipmentQuantity(rseDto, copyrList)) {

    				errEquipmentMap.put(idx, rseDto.getRseEquipmentName() + " (" + GrDate.timestampToStr(rseDto.getRseStartTime(), "HH:mm") + "～" + GrDate.timestampToStr(rseDto.getRseEndTime(), "HH:mm") + ")");
        			//errCnt++;
    			}
			}
			idx++;
		}
    }

    /**
     * 予約重複チェック（特定機材）
     *
     * @param targetDto
     * @param reservationEquipmentDtoList1
     * @return
     */
    public boolean logicCheckReservationEquipmentQuantity(ReservationSpecificEquipmentDto targetDto, ArrayList<ReservationSpecificEquipmentDto> reservationEquipmentDtoList1) {

        //予約重複チェック
        int rsvCnt = 0;
        ArrayList<ReservationSpecificEquipmentDto> rAddList = new ArrayList<ReservationSpecificEquipmentDto>();
        Timestamp rEndTime = null;

        ArrayList<ReservationSpecificEquipmentDto> reservationDtoList2 = new ArrayList<ReservationSpecificEquipmentDto>();
        //新しい予約追加フラグ
        boolean addFlag = false;

        for (ReservationSpecificEquipmentDto r : reservationEquipmentDtoList1) {
            if (!addFlag && GrDate.checkTime(r.getRseStartTime(), targetDto.getRseStartTime())) {
                reservationDtoList2.add(targetDto);
                addFlag = true;
            }
            reservationDtoList2.add(r);
        }

        if (!addFlag) {
            reservationDtoList2.add(targetDto);
        }

        while (reservationDtoList2.size() > rAddList.size()) {

            rEndTime = GrDate.minValue();

            for (ReservationSpecificEquipmentDto r : reservationDtoList2) {

                if (rAddList.contains(r)) {
                    continue;
                }
                if (GrDate.checkTime(rEndTime, r.getRseStartTime())) {
                    continue;
                }

                rEndTime = r.getRseEndTime();
                rAddList.add(r);
            }
            rsvCnt++;
        }

        if (targetDto.getSeqEquipmentQuantity() == null || rsvCnt + (targetDto.getSameTime()-1) > targetDto.getSeqEquipmentQuantity()) {
            return false;
        }

        return true;
    }

	/***
	 * パラメータマスタ（会社単位）からレセコン連携モードを取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @return レセコン連携モード値
	 */
	public boolean getRezeptLinkMode(Integer companyCd, Integer officeCd) {
		String hmRezeptLinkMode = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_MODE);
		if(hmRezeptLinkMode != null && !hmRezeptLinkMode.trim().equals("")){
			String[] office_list = hmRezeptLinkMode.split("[, :;\\.]");
			for (String s : office_list) {
				if(s.equals(officeCd.toString())){
					return true;
				}
			}
		}

		return false;
	}

	/***
	 * パラメータマスタ（会社単位）からレセコン連携の予約登録時に保険区分のアラートを表示するか否かを取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @return レセコン連携モード値
	 */
	public boolean getRezeptLinkAlert(Integer companyCd, Integer officeCd) {
		String hmRezeptLinkAlert = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_ALERT);
		if(hmRezeptLinkAlert != null && !hmRezeptLinkAlert.trim().equals("")){
			String[] office_list = hmRezeptLinkAlert.split("[, :;\\.]");
			for (String s : office_list) {
				if(s.equals(officeCd.toString())){
					return true;
				}
			}
		}

		return false;
	}
	/** # 2825 ryu_noguchi add start	 */
	/***
	 * パラメータマスタ（会社単位）から予約履歴メール送信機能を使用するか否かを取得
	 *
	 */
	public boolean getReservationMailSend(Integer companyCd, Integer officeCd) {
		String hmReservationMailSend
			= this.hmCommonLogic.getStrParam(companyCd, null, HmConst.RESERVATION_CHANGE_LOG_SEND_MAIL);
		if(hmReservationMailSend != null && !hmReservationMailSend.trim().equals("")) {
			if(hmReservationMailSend.equals("on")) {
				return true;
			}
		}
		return false;
	}
	/** # 2825 ryu_noguchi add end  	 */

	/***
	 * レセコン連携用新規患者入力URLを生成して返す
	 * @param 会社コード
	 * @param 店舗コード
	 * @param レセコン連携用顧客コード
	 * @param 公開会員番号
	 * @param page
	 * @return レセコン連携用新規患者入力URL
	 * @throws UnsupportedEncodingException
	 */
	public String getRezeptLinkAddNewUrl(
			Integer companyCd, Integer officeCd, String kyaPrimaryKokyakuCd, String kyaPublicKaiinNo, final Hmma028RegistKokyakuPage page) throws UnsupportedEncodingException {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_ADDNEW_URL);

		if(pageUrl == null){
			return "";
		}

		String userNameValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_NAME);
		String userName = "";

		if(userNameValue != null && !userNameValue.trim().equals("")){
			String[] office_list = userNameValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userName = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String userPassValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_PASS);
		String userPass = "";

		if(userPassValue != null && !userPassValue.trim().equals("")){
			String[] office_list = userPassValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userPass = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String url = urlRoot + pageUrl + "?";

		List<String> lstParam = new ArrayList<String>();
		lstParam.add("loginid=" + userName);
		lstParam.add("&password=" + userPass);
		lstParam.add("&name_sei=" + URLEncoder.encode(GrStr.nullChanged(page.kyaNameSei, ""), "utf-8"));
		lstParam.add("&name_mei=" + URLEncoder.encode(GrStr.nullChanged(page.kyaNameMei, ""), "utf-8"));
		lstParam.add("&furigana=" + URLEncoder.encode(GrStr.nullChanged(page.kyaFurigana, ""), "utf-8"));
		lstParam.add("&sex=" + GrStr.nullChanged(page.kyaSex, ""));
		lstParam.add("&tel=" + GrStr.nullChanged(page.kyaTel, ""));
		lstParam.add("&birthday=" + GrStr.nullChanged(GrDate.dateToStr(page.kyaBirthday, "yyyyMMdd"), ""));
		lstParam.add("&patient_id=" + kyaPrimaryKokyakuCd);
		lstParam.add("&insurance_kbn=" + page.insuranceKbn);
		lstParam.add("&kyapublickai=" + URLEncoder.encode(GrStr.nullChanged(kyaPublicKaiinNo, ""), "utf-8"));
		lstParam.add("&zip=" + "");
		lstParam.add("&address1=" + "");
		lstParam.add("&address2=" + "");

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/***
	 * レセコン連携用新規患者入力URLを生成して返す
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 顧客DTO
	 * @param 保険区分
	 * @return レセコン連携用新規患者入力URL
	 * @throws UnsupportedEncodingException
	 */
	public String getRezeptLinkAddNewUrl(
			Integer companyCd, Integer officeCd, KokyakuDto kokyakuDto, String insuranceKbn) throws UnsupportedEncodingException {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_ADDNEW_URL);

		if(pageUrl == null){
			return "";
		}

		String userNameValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_NAME);
		String userName = "";

		if(userNameValue != null && !userNameValue.trim().equals("")){
			String[] office_list = userNameValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userName = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String userPassValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_PASS);
		String userPass = "";

		if(userPassValue != null && !userPassValue.trim().equals("")){
			String[] office_list = userPassValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userPass = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String url = urlRoot + pageUrl + "?";

		String kyaAddName = GrStr.nullChanged(kokyakuDto.getKyaAddName(), "");
		String kyaAddress1 = GrStr.nullChanged(kokyakuDto.getKyaAddress1(), "");
		String kyaAddress2 = GrStr.nullChanged(kokyakuDto.getKyaAddress2(), "");
		String kyaAddress3 = GrStr.nullChanged(kokyakuDto.getKyaAddress3(), "");

		List<String> lstParam = new ArrayList<String>();
		lstParam.add("loginid=" + userName);
		lstParam.add("&password=" + userPass);
		lstParam.add("&name_sei=" + URLEncoder.encode(GrStr.nullChanged(kokyakuDto.getKyaNameSei(), ""), "utf-8"));
		lstParam.add("&name_mei=" + URLEncoder.encode(GrStr.nullChanged(kokyakuDto.getKyaNameMei(), ""), "utf-8"));
		lstParam.add("&furigana=" + URLEncoder.encode(GrStr.nullChanged(kokyakuDto.getKyaFurigana(), ""), "utf-8"));
		lstParam.add("&sex=" + GrStr.nullChanged(kokyakuDto.getKyaSex(), ""));
		lstParam.add("&tel=" + GrStr.nullChanged(kokyakuDto.getKyaTel1(), ""));
		lstParam.add("&birthday=" + GrStr.nullChanged(GrDate.dateToStr(kokyakuDto.getKyaBirthday(), "yyyyMMdd"), ""));
		lstParam.add("&patient_id=" + kokyakuDto.getKyaPrimaryKokyakuCd());
		lstParam.add("&insurance_kbn=" + insuranceKbn);
		lstParam.add("&kyapublickai=" + URLEncoder.encode(GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""), "utf-8"));
		lstParam.add("&zip=" + GrStr.nullChanged(kokyakuDto.getKyaPostNo1(), ""));
		lstParam.add("&address1=" + URLEncoder.encode(kyaAddName + kyaAddress1 + kyaAddress2, "utf-8"));
		lstParam.add("&address2=" + URLEncoder.encode(kyaAddress3, "utf-8"));

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/***
	 * レセコン連携用来院入力URLを生成して返す
	 * @param 会社コード
	 * @param 店舗コード
	 * @param レセコン連携用顧客コード
	 * @param 保険区分
	 * @return レセコン連携用来院入力URL
	 */
	public String getRezeptLinkEcalLoginUrl(Integer companyCd, Integer officeCd, String kyaPrimaryKokyakuCd, String insuranceKbn) {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_ECALLOGIN_URL);

		if(pageUrl == null){
			return "";
		}

		String userNameValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_NAME);
		String userName = "";

		if(userNameValue != null && !userNameValue.trim().equals("")){
			String[] office_list = userNameValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userName = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String userPassValue = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_USER_PASS);
		String userPass = "";

		if(userPassValue != null && !userPassValue.trim().equals("")){
			String[] office_list = userPassValue.split("[, :;\\.]");
			for (String s : office_list) {
				String[] keyValue = s.split("[\\|]");
				if(keyValue[0].equals(officeCd.toString())){
					userPass = keyValue[1];
					break;
				}
			}
		}else{
			return "";
		}

		String url = urlRoot + pageUrl + "?a=";

		List<String> lstParam = new ArrayList<String>();
		lstParam.add("" + userName);
		lstParam.add(";" + userPass);
		if(kyaPrimaryKokyakuCd != null){
			lstParam.add(";" + kyaPrimaryKokyakuCd);
		}else{
			lstParam.add(";");
		}
		if(insuranceKbn != null){
			lstParam.add(";" + insuranceKbn);
		}

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/***
	 * レセコン連携支払額取得URLを生成して返す
	 * @param 会社コード
	 * @param レセコン連携用顧客コード
	 * @param 保険区分
	 * @return レセコン連携支払額取得URL
	 */
	public String getRezeptLinkCashReceiptUrl(Integer companyCd, String kyaPrimaryKokyakuCd, String insuranceKbn) {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_CASHRECEIPT_URL);

		if(pageUrl == null){
			return "";
		}

		String url = urlRoot + pageUrl + "?";

		List<String> lstParam = new ArrayList<String>();
		lstParam.add("date=" + GrDate.getSysDateTimeStr("yyyy-MM-dd"));
		if(kyaPrimaryKokyakuCd != null){
			lstParam.add("&sysid=" + kyaPrimaryKokyakuCd);
		}else{
			lstParam.add("&sysid=");
		}
		if(insuranceKbn != null){
			lstParam.add("&kbn=" + insuranceKbn);
		}else{
			lstParam.add("&kbn=");
		}

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/***
	 * レセコン連携患者ID存在チェックURLを生成して返す
	 * @param 会社コード
	 * @param レセコン連携用顧客コード
	 * @param 保険区分
	 * @return レセコン連携支払額取得URL
	 */
	public String getRezeptLinkEcalIdCheckUrl(Integer companyCd, String kyaPrimaryKokyakuCd, String insuranceKbn) {

		String urlRoot = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_URL_ROOT);

		if(urlRoot == null){
			return "";
		}

		String pageUrl = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_REZEPT_LINK_ECALIDCHECK_URL);

		if(pageUrl == null){
			return "";
		}

		String url = urlRoot + pageUrl + "?";

		List<String> lstParam = new ArrayList<String>();
		if(kyaPrimaryKokyakuCd != null){
			lstParam.add("sysid=" + kyaPrimaryKokyakuCd);
		}else{
			lstParam.add("sysid=");
		}
		if(insuranceKbn != null){
			lstParam.add("&kbn=" + insuranceKbn);
		}else{
			lstParam.add("&kbn=");
		}

		for(String param : lstParam){
			url += param;
		}

		return url;
	}

	/**
     * 営業時間を取得する。
     * バックエンドで登録されている営業時間
     * 予約チェックで使用する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param nowDt
	 * @return
	 */
	public ChangeDateTimeDto getChangeDateTime(Integer companyCd, Integer officeCd, Timestamp d) {
		return this.changeDateTimeDao.selectChangeDateStartEndTime(companyCd, officeCd, GrDate.timestampToStr(d, "yyyyMMdd"), GrDate.getDayOfWeekInt(d).toString());
	}

    /**
     * true 予約表 標準VIEW
     * @param viewKbn
     * @return
     */
    public boolean isNormalView(String viewKbn) {

    	if (viewKbn == null) {
    		return true;
    	}
    	return NORMAL_VIEW.equals(viewKbn);
    }

    /**
     * true 予約表 スタッフ別VIEW
     * @param viewKbn
     * @return
     */
    public boolean isStaffView(String viewKbn) {
    	return STAFF_VIEW.equals(viewKbn);
    }

    /**
     * true 予約表 商品部門別VIEW
     * @param viewKbn
     * @return
     */
    public boolean isGoodsSectionView(String viewKbn) {
    	return GOODS_SECTION_VIEW.equals(viewKbn);
    }

    /**
     * 最終表示日
     * スタッフ別VIEW用
     *
     * @param t
     * @return
     */
    public Timestamp staffViewDispDateTo(Timestamp t) {
    	//当日から数えるので-1
		return GrDate.addDate(t, STAFF_VIEW_DISP_DAYS-1);
    }

	/**
	 * 予約表の表示形式の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String selectReservationViewKbn(Integer companyCd,Integer officeCd) {

		PosSystemManageDto posSystemManageDto = this.posSystemManageDao.selectById2(companyCd, officeCd);

		if (posSystemManageDto == null) {
			return "0";
		} else if (posSystemManageDto.getReservationViewKbn() == null) {
			return "0";
		} else {
			return posSystemManageDto.getReservationViewKbn();
		}
	}

	/**
	 * スタッフ情報の取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto(Integer companyCd, String haUserId) {
		return this.hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * 売上区分(技術) 商品 Dto 一覧 (店販も含む) 取得
	 * @param 会社コード
	 * @param 商品グループ
	 * @return 商品 Dto リスト
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, Integer officeCd, String goodsGroup) {
		// 売上区分(技術)の商品一覧を取得
//		List<GoodsDto> goodsList = this.goodsDao.selectByGoodsGroupAndSalesKbn(companyCd, officeCd, goodsGroup, HmConst.GOODS_SALES_KBN_TECH);
		// 売上区分(技術/店販)の商品一覧を取得
		List<GoodsDto> goodsList = this.goodsDao.selectByGoodsGroup(companyCd, officeCd, goodsGroup);
		return goodsList;
	}

	/**
	 * よく使う商品（よく使う商品テーブルから検索） 商品 Dto 一覧（店販は除く）取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 商品 Dto リスト
	 */
	public List<GoodsDto> getFrequentlyList(Integer companyCd, Integer officeCd) {
		// よく使う商品テーブルに登録されている商品を検索
		List<GoodsDto> goodsList = this.goodsFrequentlyDao.selectByOfficeCdAndSalesKbn(companyCd, officeCd);
		return goodsList;
	}

//	/**
//	 * よく使う商品（売上から検索） 商品 Dto 一覧（店販は除く）取得
//	 * @param 会社コード
//	 * @param オフィスコード
//	 * @return 商品 Dto リスト
//	 */
//	public List<GoodsDto> getGoodsFrequentlyList(Integer companyCd, Integer officeCd) {
//		// 売上区分(技術)の商品一覧を売上から取得
//		List<GoodsDto> goodsList = this.goodsDao.selByOfficeCd(companyCd, officeCd);
//		return goodsList;
//	}

	/**
	 * 施術時間にスタッフ毎の施術目安時間調整を追加
	 * @author kakuta
	 *
	 * @param goodsItems サービス一覧
	 * @param companyCd 会社コード
	 * @param haUserId ユーザID
	 */
	public void addAdjustmentTime(List<GoodsDto> goodsItems, Integer companyCd, String haUserId) {

        Map<String, Map<String, Integer>> wshhMap = getWorkStanbyHourMap(companyCd);
		Map<String, Integer> wshgMap = wshhMap.get(haUserId);

        Integer adjustmentTime = 0;
		for (GoodsDto gDto: goodsItems) {
			gDto.setAdjustmentTime(0);
			if (wshgMap == null) continue; //0を設定する為、ループはする。

			adjustmentTime = wshgMap.get(gDto.getGdsGoodsGroup());
			if (adjustmentTime == null) continue;

			gDto.setAdjustmentTime(adjustmentTime);
		}
	}


	/**
	 * チケット判断
	 *
	 * @param companyCd 会社コード
	 * @param oneGoodsId 商品ID
	 *
	 **/
	public boolean chkGoodsIdTicket(Integer companyCd, String oneGoodsId){
		boolean retFlg = false;
		String kbna = "1";
		String kbnb = "2";
		GoodsDto goodsDto;

		goodsDto = this.goodsDao.selectByGoodsId(companyCd, oneGoodsId);

		if(goodsDto == null){
			return retFlg;
		}

		if( goodsDto.getGdsTicketKbn().equals(kbna) || goodsDto.getGdsTicketKbn().equals(kbnb) ){
			retFlg = true;
		}

		// 商品IDがチケット（コースチケット・チャージチケット）の場合はtrue
		return retFlg;
	}


	/**
	 * 予約変更履歴（従来版）
	 *
	 * @param operationKbn 1:新規、2：更新、3：削除
	 * @param preRDto 変更前予約
	 * @param rDto 変更後予約
	 * @param preReservationDetailsDtoItems 変更前サービス
	 * @param goodsTantouReservationDetailsDtoItems 変更後サービス
	 * @param preSalesCourseTicketsDetailsDtoItems 変更前コースチケット
	 * @param selectedSalesCourseTicketsDetailsDtoItems 変更後コースチケット
	 * @param selectedSalesMonthlyMembershipFeeTicketsDtoItems 変更後コースチケット
	 * @param huDto 登録ユーザ
	 */
	protected void insertReservationChangeLog(int operationKbn,
			ReservationDto preRDto, ReservationDto rDto,
			List<ReservationDetailsDto> preReservationDetailsDtoItems, List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,
			List<SalesCourseTicketsDetailsDto> preSalesCourseTicketsDetailsDtoItems, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> preSalesMonthlyMembershipFeeTicketsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,
			HansokuUserDto huDto) {

		// 従来版にフラグをつけたものを呼び出す
		insertReservationChangeLog(operationKbn,
				preRDto, rDto,
				preReservationDetailsDtoItems, goodsTantouReservationDetailsDtoItems,
				preSalesCourseTicketsDetailsDtoItems,preSalesCourseTicketsDetailsDtoItems,
				preSalesMonthlyMembershipFeeTicketsDtoItems,
				selectedSalesMonthlyMembershipFeeTicketsDtoItems,
				huDto, false);

	}


	/**
	 * 予約変更履歴（複数予約対応版）
	 *
	 * @param operationKbn 1:新規、2：更新、3：削除
	 * @param preRDto 変更前予約
	 * @param rDto 変更後予約
	 * @param preReservationDetailsDtoItems 変更前サービス
	 * @param goodsTantouReservationDetailsDtoItems 変更後サービス
	 * @param preSalesCourseTicketsDetailsDtoItems 変更前コースチケット
	 * @param selectedSalesCourseTicketsDetailsDtoItems 変更後コースチケット
	 * @param selectedSalesMonthlyMembershipFeeTicketsDtoItems 変更後月会費
	 * @param huDto 登録ユーザ
	 * @param multiReservationFlg 複数予約時のみtrue（通常はfalse）
	 */
	protected void insertReservationChangeLog(int operationKbn,
			ReservationDto preRDto, ReservationDto rDto,
			List<ReservationDetailsDto> preReservationDetailsDtoItems, List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,
			List<SalesCourseTicketsDetailsDto> preSalesCourseTicketsDetailsDtoItems, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> preSalesMonthlyMembershipFeeTicketsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,
			HansokuUserDto huDto, boolean multiReservationFlg) {

		//予約変更履歴カスタマイズ判定
		if (!this.hmCommonLogic.isCustomizeReservationChangeLog(rDto.getCompanyCd())) {
			return;
		}

		//予約日時の変更有り
		boolean change_datetime_flg = false;
		//変更
		if (operationKbn == 2) {

			//予約日
			if (!GrDate.timestampToStr(rDto.getReservationDate(), "yyyyMMdd").equals(GrDate.timestampToStr(preRDto.getReservationDate(), "yyyyMMdd"))) {
				change_datetime_flg = true;

			//開始時間
			} else if (!GrDate.timestampToStr(rDto.getReservationStartTime(), "HHmm").equals(GrDate.timestampToStr(preRDto.getReservationStartTime(), "HHmm"))) {
				change_datetime_flg = true;

			//終了時間
			} else if (!GrDate.timestampToStr(rDto.getReservationEndTime(), "HHmm").equals(GrDate.timestampToStr(preRDto.getReservationEndTime(), "HHmm"))) {
				change_datetime_flg = true;
			}

		//登録、削除
		} else {
			change_datetime_flg = true;
		}
		//担当者変更有り
		boolean change_tantou_flg = false;
		if(operationKbn == 2) {
			if(!GrStr.compareString(rDto.getTantouId(), preRDto.getTantouId())){
				change_tantou_flg = true;
			}
		//登録、削除
		}else {
			change_tantou_flg = true;
		}
		//サービスの変更有り
		boolean change_goods_flg = false;
		//変更
		if (operationKbn == 2) {
			int preSize = 0;
			if (preReservationDetailsDtoItems != null) {
				preSize = preReservationDetailsDtoItems.size();
			}
			int nowSize = 0;
			if (goodsTantouReservationDetailsDtoItems != null) {
				nowSize = goodsTantouReservationDetailsDtoItems.size();
			}

			//変更前、変更後の両方で商品が無い
			if (preSize == 0 && nowSize == 0) {
				change_goods_flg = false;

			//変更前、変更後の商品数が違う
			} else if (preSize != nowSize) {
				change_goods_flg = true;

			} else {

				//商品の比較
				if (goodsTantouReservationDetailsDtoItems != null) {
            		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
            			//商品の有無
            			boolean exists_flg = false;

            			if (preReservationDetailsDtoItems != null) {
                    		for (ReservationDetailsDto preDto : preReservationDetailsDtoItems) {

                				//同じ商品（ReservationOtherGoodsNoを条件に入れると、会計時入力の商品に変更が無くてもReservationOtherGoodsNoが変わるので、条件から外す。）
                    			if (reservationDetailsDto.getGoodsId().equals(preDto.getGoodsId())) {
                    			//if (reservationDetailsDto.getGoodsId().equals(preDto.getGoodsId()) && reservationDetailsDto.getReservationOtherGoodsNo().equals(preDto.getReservationOtherGoodsNo())) {
                    				exists_flg = true;

                                	//削除フラグ
                    				if (reservationDetailsDto.isDeleteFlag() != preDto.isDeleteFlag()) {
                        				change_goods_flg = true;
                        				break;

                                	//予約時商品金額(税込)
                    				} else if (!GrNumeric.compareInteger(reservationDetailsDto.getReservationGoodsPrice(), preDto.getReservationGoodsPrice())) {
                        				change_goods_flg = true;
                        				break;

                    				//価格入力フラグ
                    				} else if (reservationDetailsDto.isReservationPriceInputFlg() != preDto.isReservationPriceInputFlg()) {
                        				change_goods_flg = true;
                        				break;

                                	//数量
                    				} else if (!reservationDetailsDto.getReservationGoodsAmount().equals(preDto.getReservationGoodsAmount())) {
                        				change_goods_flg = true;
                        				break;

                                	//商品名（マスタから取ってるので意味無かった。ここは通らない）
                    				} else if (!reservationDetailsDto.getGoodsName().equals(preDto.getGoodsName())) {
                        				change_goods_flg = true;
                        				break;

                    				}
                    			}
        					}
            			}

                		//商品が無い、または違い有り
                		if (!exists_flg || change_goods_flg) {
            				change_goods_flg = true;
            				break;
                		}
    				}
				}

			}

		//登録、削除
		} else {
			change_goods_flg = true;
		}

		//コースチケットの変更有り
		boolean change_course_flg = false;
		//変更
		if (operationKbn == 2) {
			int preSize = 0;
			if (preSalesCourseTicketsDetailsDtoItems != null) {
				preSize = preSalesCourseTicketsDetailsDtoItems.size();
			}
			int nowSize = 0;
			if (selectedSalesCourseTicketsDetailsDtoItems != null) {
				nowSize = selectedSalesCourseTicketsDetailsDtoItems.size();
			}

			//変更前、変更後の両方で商品が無い
			if (preSize == 0 && nowSize == 0) {
				change_course_flg = false;

			//変更前、変更後の商品数が違う
			} else if (preSize != nowSize) {
				change_course_flg = true;

			} else {

				//コースチケットの比較
				if (selectedSalesCourseTicketsDetailsDtoItems != null) {
            		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
            			//商品の有無
            			boolean exists_flg = false;

            			if (preSalesCourseTicketsDetailsDtoItems != null) {
                    		for (SalesCourseTicketsDetailsDto preDto : preSalesCourseTicketsDetailsDtoItems) {

                				//同じコースチケット
                    			if (salesCourseTicketsDetailsDto.getSalesCourseTicketsNo().equals(preDto.getSalesCourseTicketsNo()) && salesCourseTicketsDetailsDto.getSalesRoundNo().equals(preDto.getSalesRoundNo())
                    					&& salesCourseTicketsDetailsDto.getGoodsId().equals(preDto.getGoodsId())) {
                    				exists_flg = true;
                    				break;
                    			}
        					}
            			}

                		//コースチケットが無い
                		if (!exists_flg) {
            				change_course_flg = true;
            				break;
                		}
            		}
				}
			}

		//登録、削除
		} else {
			change_course_flg = true;
		}

		// 予約日時、サービス、コースチケットに変更無しなら終了( 担当も)
		if (!change_datetime_flg && !change_goods_flg && !change_course_flg && !change_tantou_flg) {
			return;
		}

		//コースチケットの変更有り
		boolean change_monthly_flg = false;
		//変更
		if (operationKbn == 2) {
			int preSize = 0;
			if (preSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				preSize = preSalesMonthlyMembershipFeeTicketsDtoItems.size();
			}
			int nowSize = 0;
			if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				nowSize = selectedSalesCourseTicketsDetailsDtoItems.size();
			}

			//変更前、変更後の両方で商品が無い
			if (preSize == 0 && nowSize == 0) {
				change_monthly_flg = false;

			//変更前、変更後の商品数が違う
			} else if (preSize != nowSize) {
				change_monthly_flg = true;

			} else {

				//コースチケットの比較
				if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
            		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
            			//商品の有無
            			boolean exists_flg = false;

            			if (preSalesMonthlyMembershipFeeTicketsDtoItems != null) {
                    		for (SalesMonthlyMembershipFeeTicketsDto preDto : preSalesMonthlyMembershipFeeTicketsDtoItems) {

                				//同じコースチケット
                    			if (salesMonthlyMembershipFeeTicketsDto.getSmmfgNo().equals(preDto.getSmmfgNo()) && salesMonthlyMembershipFeeTicketsDto.getRoundNo().equals(preDto.getRoundNo())) {
                    				exists_flg = true;
                    				break;
                    			}
        					}
            			}

                		//コースチケットが無い
                		if (!exists_flg) {
                			change_monthly_flg = true;
            				break;
                		}
            		}
				}
			}

		//登録、削除
		} else {
			change_monthly_flg = true;
		}


		//予約日時、サービス、月会費に変更無しなら終了( 担当も)
		if (!change_datetime_flg && !change_monthly_flg && !change_monthly_flg && !change_tantou_flg) {
			return;
		}


		//次の履歴番号
		int changeLogNo = this.reservationChangeLogDao.selectNextChangeLogNo(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());


		// 予約変更履歴
		ReservationChangeLogDto reservationChangeLogDto = new ReservationChangeLogDto();
		//会社コード
        reservationChangeLogDto.setCompanyCd(rDto.getCompanyCd());
        //店舗コード
        reservationChangeLogDto.setOfficeCd(rDto.getOfficeCd());
        //端末ID
        reservationChangeLogDto.setTermId(rDto.getTermId());
        //予約コード
        reservationChangeLogDto.setReservationCd(rDto.getReservationCd());
        //履歴番号
        reservationChangeLogDto.setReservationChangeLogNo(changeLogNo);
        //予約年月日
        reservationChangeLogDto.setReservationDate(rDto.getReservationDate());
        //開始時間
        reservationChangeLogDto.setReservationStartTime(rDto.getReservationStartTime());
        //終了時間
        reservationChangeLogDto.setReservationEndTime(rDto.getReservationEndTime());
        //会員番号
        reservationChangeLogDto.setKaiinNo(rDto.getKaiinNo());
        //顧客名（姓）
        reservationChangeLogDto.setKyaNameSei(rDto.getKyaNameSei());
        //顧客名（名）
        reservationChangeLogDto.setKyaNameMei(rDto.getKyaNameMei());
        //担当者ID
        reservationChangeLogDto.setTantouId(rDto.getTantouId());
        //担当者名
        HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(rDto.getCompanyCd(), rDto.getTantouId());
        if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
        	reservationChangeLogDto.setTantouName(hansokuUserDto.getHaUserName());
        }
        //登録ユーザ
        reservationChangeLogDto.setRegUser(huDto.getHaUserId());
        //登録日付
        reservationChangeLogDto.setRegDate(GrDate.getSysTimestamp());
        //更新ユーザ
        reservationChangeLogDto.setUpdUser(huDto.getHaUserId());
        //更新日付
        reservationChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
        //登録ユーザ名
        hansokuUserDto = this.hansokuUserDao.selectById(rDto.getCompanyCd(), huDto.getHaUserId());
        if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
            reservationChangeLogDto.setRegUserName(hansokuUserDto.getHaUserName());
        }
        //操作区分
        reservationChangeLogDto.setOperationKbn(operationKbn);
        //操作端末
        reservationChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);
    	/** # 2825 ryu_noguchi add start	 */
        reservationChangeLogDto.setMailSendFlg(rDto.getMailSendFlg());
    	/** # 2825 ryu_noguchi add end		 */

		this.reservationChangeLogDao.insert(reservationChangeLogDto);


		//予約変更履歴（明細）
		if (goodsTantouReservationDetailsDtoItems != null) {

    		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

    			//削除なら登録しない
    			if (reservationDetailsDto.isDeleteFlag()) {
    				continue;
    			}

    			// 2019/8/19 added(start)
    			// チケット（コースチケット・チャージチケット）の場合は登録しない
    			if( multiReservationFlg && (chkGoodsIdTicket(rDto.getCompanyCd(), reservationDetailsDto.getGoodsId()) )){
    				continue;
    			}
    			// 2019/8/19 added(end)

    			ReservationDetailsChangeLogDto reservationDetailsChangeLogDto = new ReservationDetailsChangeLogDto();

    			//会社コード
                reservationDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //店舗コード
                reservationDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //端末ID
                reservationDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                reservationDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //予約明細コード
                reservationDetailsChangeLogDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd());
                //履歴番号
                reservationDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                reservationDetailsChangeLogDto.setGoodsId(reservationDetailsDto.getGoodsId());
                //商品名
                reservationDetailsChangeLogDto.setGoodsName(reservationDetailsDto.getGoodsName());
                //予約時商品金額(税込)
                reservationDetailsChangeLogDto.setReservationGoodsPrice(reservationDetailsDto.getReservationGoodsPrice());
                //価格入力フラグ
                reservationDetailsChangeLogDto.setReservationPriceInputFlg(reservationDetailsDto.isReservationPriceInputFlg());
                //その他商品番号
                reservationDetailsChangeLogDto.setReservationOtherGoodsNo(reservationDetailsDto.getReservationOtherGoodsNo());
                //数量
                reservationDetailsChangeLogDto.setReservationGoodsAmount(reservationDetailsDto.getReservationGoodsAmount());
                //登録ユーザ
                reservationDetailsChangeLogDto.setRegUser(huDto.getHaUserId());
                //登録日付
                reservationDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                reservationDetailsChangeLogDto.setUpdUser(huDto.getHaUserId());
                //更新日付
                reservationDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                reservationDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.reservationDetailsChangeLogDao.insert(reservationDetailsChangeLogDto);
    		}
		}

		//予約変更履歴（販売済コースチケット明細）
		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

    			SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto = new SalesCourseTicketsDetailsChangeLogDto();

    			//会社コード
                salesCourseTicketsDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //予約した店舗コード
                salesCourseTicketsDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //予約した端末ID
                salesCourseTicketsDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                salesCourseTicketsDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //販売チケット番号
                salesCourseTicketsDetailsChangeLogDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                //回目
                salesCourseTicketsDetailsChangeLogDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
                //履歴番号
                salesCourseTicketsDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                salesCourseTicketsDetailsChangeLogDto.setGoodsId(salesCourseTicketsDetailsDto.getGoodsId());
                //商品名
                salesCourseTicketsDetailsChangeLogDto.setGoodsName(salesCourseTicketsDetailsDto.getGoodsName());
                //販売時施術名称
                salesCourseTicketsDetailsChangeLogDto.setCtdName(salesCourseTicketsDetailsDto.getCtdName());
                //登録ユーザ
                salesCourseTicketsDetailsChangeLogDto.setRegUser(huDto.getHaUserId());
                //登録日付
                salesCourseTicketsDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                salesCourseTicketsDetailsChangeLogDto.setUpdUser(huDto.getHaUserId());
                //更新日付
                salesCourseTicketsDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                salesCourseTicketsDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.salesCourseTicketsDetailsChangeLogDao.insert(salesCourseTicketsDetailsChangeLogDto);

    		}
		}
	}

	/**
	 * 予約コードから予約同行者LMを取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationAccompanyLmDto> getReservationAccompanyLm(Integer companyCd, Integer officeCd, String termId, Long reservationCd){

		return this.reservationAccompanyLmDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

}
