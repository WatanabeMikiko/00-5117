/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationStaffDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeDto;
import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 予約管理-新規顧客ダイアログ ロジック
 * @author shirokawa
 *
 */
public class Hmma02804Logic extends Hmma028RegistReservationLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/** #3235 ryu_noguchi add start	 */
	/**
	 * 顧客マイレージ情報　DAO
	 */
	public KokyakuMileageDao KokyakuMileageDao;
	/** #3235 ryu_noguchi add end	 */

	/**
	 * 電子カルテロジック
	 */
	public KarteLogic karteLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品グループ取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
		Integer cutGoodsGroupNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02804.ggName.cutsize");
		return this.goodsGroupDao.selectByOfficeCd2(companyCd, officeCd,cutGoodsGroupNameSize);
	}

	/**
	 * 商品グループ（予約詳細内容をチェック）取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupListByReservationDetails(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
		Integer cutGoodsGroupNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02804.ggName.cutsize");
		//商品グループ取得
		List<GoodsGroupDto> goodsGroupList = this.goodsGroupDao.selectByOfficeCd2(companyCd, officeCd, cutGoodsGroupNameSize);
		//予約詳細取得
		List<ReservationDetailsDto> reservationDetailsList = this.reservationDetailsDao.selectByReservation(companyCd, officeCd, termId, reservationCd);
		//商品グループにチェックを入れたリストを返す
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
			for (GoodsGroupDto goodsGroupDto : goodsGroupList) {
				if (reservationDetailsDto.getGoodsGroup().equals(goodsGroupDto.getGoodsGroup())) {
					goodsGroupDto.setGoodsGroupCheck(Boolean.TRUE);
					break;
				}
			}
		}
		return goodsGroupList;
	}

	/**
	 * 会員番号で顧客取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public KokyakuDto getKokyakuByKaiinNo(Integer companyCd, String kaiinNo){
		return this.selectKokyakuByKaiinNo(companyCd, kaiinNo);
	}

	/**
	 * 顧客コードで顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Override
	public KokyakuDto selectKokyaku(Integer companyCd, Integer kokyakuCd){
		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
	}

	/**
	 * 会員番号で顧客取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public KokyakuDto selectKokyakuByKaiinNo(Integer companyCd, String kaiinNo){
		return this.kokyakuDao.selectByKaiinNo(companyCd, kaiinNo);
	}

	/** #3235 ryu_noguchi add start	 */
	/**
	 * 顧客コードと店舗コードでマイレージ名を取得する
	 * @param kokyakuCd 顧客コード
	 * @param officeCd 店舗コード
	 * @return String マイレージ名
	 */
	public String selectKokyakuMileage(Integer kokyakuCd, Integer officeCd) {
		return this.KokyakuMileageDao.selectKokyaMileageName(kokyakuCd, officeCd);
	}
	/** #3235 ryu_noguchi add end	 */



//	/**
//	 * 予約取得
//	 * @param companyCd
//	 * @param officeCd
//	 * @param termId
//	 * @param reservationCd
//	 * @return
//	 */
//	@Override
//	public ReservationDto selectReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
//		return this.reservationDao.selectReservationByPrimaryKey(companyCd, officeCd, termId, reservationCd);
//	}

	/**
	 * 予約詳細取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationDetailsDto> selectReservationDetails(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.reservationDetailsDao.selectByReservation(companyCd, officeCd, termId, reservationCd);
	}

//	/**
//	 * 予約追加(商品グループ)
//	 * @param rDto
//	 * @return
//	 */
////	public void insertReservation(ReservationDto rDto,List<GoodsGroupDto> ggList, HansokuUserDto huDto){
//	public void insertGroupReservation(ReservationDto rDto,List<GoodsGroupDto> ggList, HansokuUserDto huDto){
//		//予約追加
//		this.reservationDao.insert(rDto);
//		//追加した予約の予約コードを取得してDTOに設定
//		rDto.setReservationCd(this.reservationDao.getCurrvalReservationCdSeq());
//
//		//予約詳細を作成するため、商品グループごとにループ
//		for(GoodsGroupDto ggDto : ggList){
//			//チェック済み商品グループに対して予約詳細を作成する
//			if(ggDto.getGoodsGroupCheck() != null && ggDto.getGoodsGroupCheck().booleanValue()){
//				//予約詳細作成（1件）
//				ReservationDetailsDto rdDto = new ReservationDetailsDto();
//				//会社コード
//				rdDto.setCompanyCd(rDto.getCompanyCd());
//				//オフィスコード
//				rdDto.setOfficeCd(rDto.getOfficeCd());
//				//端末ID
//				rdDto.setTermId(rDto.getTermId());
//				//予約コード
//				rdDto.setReservationCd(rDto.getReservationCd());
//				//商品グループ
//				rdDto.setGoodsGroup(ggDto.getGoodsGroup());
//				//登録ユーザ
//				rdDto.setRegUser(huDto.getHaUserId());
//				//登録日付
//				rdDto.setRegDate(GrDate.getSysTimestamp());
//				//更新ユーザ
//				rdDto.setUpdUser(huDto.getHaUserId());
//				//更新日付
//				rdDto.setTimestamp(GrDate.getSysTimestamp());
//				//予約詳細1件追加
//				this.reservationDetailsDao.insert(rdDto);
//			}
//		}
//	}

	/**
	 * 予約削除
	 * @param rDto
	 * @param huDto
	 * @return
	 */
	public Integer deleteReservation(ReservationDto rDto, HansokuUserDto huDto){

		//予約商品
		List<ReservationDetailsDto> preReservationDetailsDtoList =
			this.reservationDetailsDao.selectByReservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
		//予約コースチケット
		List<SalesCourseTicketsDetailsDto> preSalesCourseTicketsDetailsDtoList =
			this.salesCourseTicketsDetailsDao.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
		// 予約月会費
		List<SalesMonthlyMembershipFeeTicketsDto> preSalesMonthlyMembershipFeeTicketsDtoList =
				this.salesMonthlyMembershipFeeTicketsDao.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

		//予約スタッフの削除（外部キーが張られていないため）
		reservationStaffDao.deleteByReservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

		//販売済みコースチケットの予約取消し
		salesCourseTicketsDetailsDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

		//販売済み月会費の予約取消し
		salesMonthlyMembershipFeeTicketsDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

		int del_cnt = this.reservationDao.delete(rDto);

		//予約変更履歴
		this.insertReservationChangeLog(3, null, rDto, null, preReservationDetailsDtoList, null, preSalesCourseTicketsDetailsDtoList, null, preSalesMonthlyMembershipFeeTicketsDtoList, huDto);

		return del_cnt;
	}

	/**
	 * 文字列比較
	 * @param val1
	 * @param val2
	 * @return
	 */
	public boolean compareString (String val1, String val2){
		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * 担当者一覧を取得（更新用）
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param haUserName
	 * @param reservationUpdDate 予約レコードの更新日時
	 * @return
	 */
	public List<HansokuUserExpReservationDto> selectTantouForUpdate(Integer companyCd,Integer officeCd, String haUserId, String haUserName,
			Timestamp reservationUpdDate, String termId, Long reservationCd){


		//複数担当者の取得
		List<ReservationStaffDto> reservationStaffDtoList = reservationStaffDao.selectByReservationCd( companyCd,officeCd, termId, reservationCd);
		if (reservationStaffDtoList == null || reservationStaffDtoList.size() == 0) {
			//複数担当データが無い場合
			return selectTantouForInsert(companyCd, officeCd, haUserId, haUserName, reservationUpdDate);
		}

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
//					// 休日でない場合はループを抜ける
//					if(this.haUserHolidayLogic.isNotImpossibleReserveDate(
//							companyCd, helpDto.getHelpOfficeCd(), userId, helpDto.getHelpDate())) {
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

		//予約担当者
		for(ReservationStaffDto reservationStaffDto : reservationStaffDtoList){

//    		//引数の担当者が存在したフラグ
//    		boolean tantouFlg = false;

    		//担当者部分をフォームリストに再設定する
    		for(HansokuUserExpReservationDto trDto : trList){
    			//引数の担当者が存在したらフラグをオンにする
    			if(reservationStaffDto.getHaUserId().equals(trDto.getHaUserId())) {
//    				tantouFlg = true;

    				trDto.setHaUserName(reservationStaffDto.getHaUserName());
    				trDto.setHaUserSex(reservationStaffDto.getHaUserSex());
    				trDto.setReservationCapacity(reservationStaffDto.getReservationCapacity());
    				trDto.setUserRoleName(reservationStaffDto.getUserRoleName());
                	trDto.setReservationStartTimeStr(GrDate.timestampToStr(reservationStaffDto.getReservationStartTime(), "HH:mm"));
                	trDto.setReservationEndTimeStr(GrDate.timestampToStr(reservationStaffDto.getReservationEndTime(), "HH:mm"));
                	trDto.setNominateFlg(reservationStaffDto.getNominateFlg());

    				break;
    			}
    		}

//    		//引数の担当者が一覧に存在しなかった場合は過去の担当者なので、その担当者を追加する
//    		if(!tantouFlg){
//
//    			HansokuUserExpReservationDto hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
//    			hansokuUserExpReservationDto.setCompanyCd(companyCd);
//    			hansokuUserExpReservationDto.setHaUserId(reservationStaffDto.getHaUserId());
//    			hansokuUserExpReservationDto.setHaUserName(reservationStaffDto.getHaUserName());
//    			hansokuUserExpReservationDto.setKakoTantouFlg(true);
//				hansokuUserExpReservationDto.setHaUserSex(reservationStaffDto.getHaUserSex());
//				hansokuUserExpReservationDto.setReservationCapacity(reservationStaffDto.getReservationCapacity());
//				hansokuUserExpReservationDto.setUserRoleName(reservationStaffDto.getUserRoleName());
//            	hansokuUserExpReservationDto.setReservationStartTimeStr(GrDate.timestampToStr(reservationStaffDto.getReservationStartTime(), "HH:mm"));
//            	hansokuUserExpReservationDto.setReservationEndTimeStr(GrDate.timestampToStr(reservationStaffDto.getReservationEndTime(), "HH:mm"));
//
//    			trList.add(hansokuUserExpReservationDto);
//    		}
		}

		return trList;
	}

	/**
	 * 予約詳細数を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public int getReservationDetailsCnt(Integer companyCd,Integer officeCd, String termId, Long reservationCd) {

		return reservationDetailsDao.selectCntByReservation(companyCd,officeCd, termId, reservationCd);

	}


	/**
	 * 予約更新(商品)
	 * @param 予約 Dto
	 * @param 商品グループリスト
	 * @param 商品リスト
	 * @param 販売促進ユーザ Dto
	 * @param tantouIdItems 担当者リスト
	 */
	public void updateReservation(ReservationDto rDto, List<String> grpList, List<String> gdsList, HansokuUserDto huDto,
			List<HansokuUserExpReservationDto> tantouIdItems, Timestamp reservationDate, Timestamp startTime, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems, List<ReservationAccompanyDto> reservationAccompanyItems) {

		//変更前予約
		ReservationDto preReservationDto = null;
		//変更前予約商品
		List<ReservationDetailsDto> preReservationDetailsDtoList = null;
		//変更前予約コースチケット
		List<SalesCourseTicketsDetailsDto> preSalesCourseTicketsDetailsDtoList = null;
		//変更前予約月会費
		List<SalesMonthlyMembershipFeeTicketsDto> preSalesMonthlyMembershipFeeTicketsDtoList = null;

		//予約変更履歴カスタマイズ判定
		if (this.hmCommonLogic.isCustomizeReservationChangeLog(rDto.getCompanyCd())) {

    		//変更前予約
    		preReservationDto = this.reservationDao.selectById(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//変更前予約商品
    		preReservationDetailsDtoList =
    			this.reservationDetailsDao.selectByReservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//変更前予約コースチケット
    		preSalesCourseTicketsDetailsDtoList =
    			this.salesCourseTicketsDetailsDao.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

			// 変更前予約月会費
    		preSalesMonthlyMembershipFeeTicketsDtoList = this.salesMonthlyMembershipFeeTicketsDao.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//以前の履歴が登録されていない
    		int nextChangeLogNo = this.reservationChangeLogDao.selectNextChangeLogNo(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
    		if (nextChangeLogNo == 1) {
    			//比較のため変更前の予約を登録しておく
        		this.insertReservationChangeLog(9,
        				null, preReservationDto,
        				null, preReservationDetailsDtoList, null, preSalesCourseTicketsDetailsDtoList, null, preSalesMonthlyMembershipFeeTicketsDtoList,huDto);
    		}
		}

		// サービスの略称を設定する
		reservationLogic.setAbbreviateName(rDto, gdsList, selectedSalesCourseTicketsDetailsDtoItems, selectedSalesMonthlyMembershipFeeTicketsDtoItems);

		// 予約追加
		this.reservationDao.update(rDto);

		//スタッフの予約取り消し
		reservationStaffDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue());
		//複数担当者の登録
		ReservationStaffDto reservationStaffDto = null;
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {

			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {

    			reservationStaffDto = reservationStaffDao.selectById(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue(), hansokuUserExpReservationDto.getHaUserId());

				//登録済みなら更新
    			boolean existsFlg = false;
				if (reservationStaffDto != null) {

					existsFlg = true;
					reservationStaffDto.setDeleteFlg(false);
				} else {

					existsFlg = false;
    				reservationStaffDto = new ReservationStaffDto();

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

                    //登録ユーザ
                    reservationStaffDto.setRegUser(huDto.getHaUserId());
                    //登録日付
                    reservationStaffDto.setRegDate(GrDate.getSysTimestamp());
                    //更新日付
                    reservationStaffDto.setTimestamp(GrDate.getSysTimestamp());
				}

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
                //更新ユーザ
                reservationStaffDto.setUpdUser(huDto.getHaUserId());
                //指名フラグ
                reservationStaffDto.setNominateFlg(hansokuUserExpReservationDto.isNominateFlg());

				if (existsFlg) {

					reservationStaffDao.update(reservationStaffDto);
				} else {

					reservationStaffDao.insert(reservationStaffDto);
				}
			}
		}

		//販売済みコースチケットの予約取消し
		salesCourseTicketsDetailsDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
		//販売済みコースチケット
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

			//予約した店舗コード
			salesCourseTicketsDetailsDto.setReserveOfficeCd(rDto.getOfficeCd());
  			//予約した端末ID
            salesCourseTicketsDetailsDto.setReserveTermId(rDto.getTermId());
  			//予約コード
            salesCourseTicketsDetailsDto.setReservationCd(rDto.getReservationCd());

            salesCourseTicketsDetailsDao.update(salesCourseTicketsDetailsDto);
		}

		// 販売済みコースチケットの予約取消し
		salesMonthlyMembershipFeeTicketsDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(),
				rDto.getTermId(), rDto.getReservationCd());
		// 販売済みコースチケット
		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

			// 予約した店舗コード
			salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(rDto.getOfficeCd());
			// 予約した端末ID
			salesMonthlyMembershipFeeTicketsDto.setReserveTermId(rDto.getTermId());
			// 予約コード
			salesMonthlyMembershipFeeTicketsDto.setReservationCd(rDto.getReservationCd());

			salesMonthlyMembershipFeeTicketsDao.update(salesMonthlyMembershipFeeTicketsDto);
		}

		//予約特定機材に削除フラグを立てる。
		this.reservationSpecificEquipmentDao.updateReservationSpecificEquipmentDeleteFlag(rDto, huDto.getHaUserId());

		//予約商品
		//以下の条件以外ならば、予約商品関連のデータ登録
		// サービス未定
		// データ異常 サービス未定となる
		if(!(null == grpList || null == gdsList || 0 == gdsList.size()) && !(grpList.size() != gdsList.size())) {

    		//商品の予約取り消し
    		this.reservationDetailsDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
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
    			ReservationDetailsDto rdDto = null;

                //商品担当者での追加項目
    			ReservationDetailsDto goodsTantouReservationDetailsDtoTarget = null;
    			for (ReservationDetailsDto goodsTantouReservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
    				if (gdsId.equals(goodsTantouReservationDetailsDto.getGoodsId())) {
                        goodsTantouReservationDetailsDtoTarget = goodsTantouReservationDetailsDto;
    					break;
    				}
    			}

    			//予約明細コードがあれば更新
    			if (goodsTantouReservationDetailsDtoTarget.getReservationDetailsCd() != null) {

    				rdDto = this.reservationDetailsDao.selectById(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), goodsTantouReservationDetailsDtoTarget.getReservationDetailsCd());
    				rdDto.setDeleteFlag(false);

    			} else {

    				rdDto = new ReservationDetailsDto();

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
        			// 更新日付
        			rdDto.setTimestamp(GrDate.getSysTimestamp());
    			}

    			// 更新ユーザ
    			rdDto.setUpdUser(huDto.getHaUserId());


    			//予約時商品金額(税込)
                rdDto.setReservationGoodsPrice(goodsTantouReservationDetailsDtoTarget.getReservationGoodsPrice());
                //予約時商品担当者ID
                rdDto.setReservationGoodsTantouId(goodsTantouReservationDetailsDtoTarget.getReservationGoodsTantouId());
                //予約時商品担当者名
                rdDto.setReservationGoodsTantouName(goodsTantouReservationDetailsDtoTarget.getReservationGoodsTantouName());
                //価格入力フラグ（ture：価格を入力する。false：価格固定）
                rdDto.setReservationPriceInputFlg(goodsTantouReservationDetailsDtoTarget.isReservationPriceInputFlg());
                //その他商品番号
                rdDto.setReservationOtherGoodsNo(goodsTantouReservationDetailsDtoTarget.getReservationOtherGoodsNo());
                //数量
                rdDto.setReservationGoodsAmount(goodsTantouReservationDetailsDtoTarget.getReservationGoodsAmount());

    			if (goodsTantouReservationDetailsDtoTarget.getReservationDetailsCd() != null) {

        			this.reservationDetailsDao.update(rdDto);
    			} else {

           			// 予約詳細追加
            		/*
            		int execCnt = 0;
            		SQLRuntimeException sqlException = null;
            		//リトライしようと思ったけどシーケンスのnextvalでエラーになるからやめた
            		do {
        				try {
                			this.reservationDetailsDao.insert(rdDto);
        				} catch (SQLRuntimeException e) {

        					//一意制約違反
        					if (e.getMessage().indexOf("reservation_details_pkey") > 0) {

                    			sqlException = e;
                    			execCnt++;
                    			//予約明細コードを進める
                    			this.reservationDetailsDao.getNextReservationCdSeq();
                    			try {
                    				Thread.sleep(100);
                    			} catch (Exception ee) {
                				}
        					} else {
        						throw e;
        					}

                		}
            		} while (sqlException != null && execCnt < 100);
    				*/
           			this.reservationDetailsDao.insert(rdDto);
        			//予約明細コードの取得
        			reservationDetailsCd = this.reservationDetailsDao.getCurrvalReservationCdSeq();
        			goodsTantouReservationDetailsDtoTarget.setReservationDetailsCd(reservationDetailsCd);
    			}

    		}

    		//測定施術時間
			for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
				TreatmentTimeDto treatmentTimeDto = reservationDetailsDto.getTreatmentTimeDto();
				if(treatmentTimeDto.getReservationDetailsCd() != 0) {
					treatmentTimeDto.setHaUserId(reservationDetailsDto.getReservationGoodsTantouId());
					treatmentTimeDto.setUpdUser(huDto.getHaUserId());
					treatmentTimeDto.setUpdDate(GrDate.getSysTimestamp());
					treatmentTimeDto.setDeleteFlag(false);
					//更新
					this.treatmentTimeDao.update(treatmentTimeDto);
				} else {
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
					//登録
					this.treatmentTimeDao.insert(treatmentTimeDto);
				}
			}

    		//商品工程担当者の予約取り消し
    		this.reservationGoodsProcessChargeDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
    		//商品工程担当者の登録
    		Integer reservationGoodsProcessChargeNo = this.reservationGoodsProcessChargeDao.selectMaxReservationGoodsProcessChargeNo(rDto.getCompanyCd(),
    				rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue());
    		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
        		for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
            		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
            			if (!GrStr.isBlank(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
            				if (reservationGoodsProcessChargeDto.getReservationGoodsProcessChargeNo() != 0) {

            					reservationGoodsProcessChargeDto.setRpcDeleteFlg(false);
                    			// 更新ユーザ
                    			reservationGoodsProcessChargeDto.setUpdUser(huDto.getHaUserId());
            					this.reservationGoodsProcessChargeDao.update(reservationGoodsProcessChargeDto);
            				} else {
                    			reservationGoodsProcessChargeNo++;
                    			reservationGoodsProcessChargeDto.setTermId(rDto.getTermId());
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
    		}

    		//商品工程測定施術時間の予約取り消し
    		this.treatmentTimeGoodsProcessDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
    		//商品工程測定施術時間
			for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {
        		for (ProcessDetailsDto processDetailsDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
            		for (ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto : processDetailsDto.getReservationGoodsProcessChargeDtoItems()) {
            			TreatmentTimeGoodsProcessDto treatmentTimeGoodsProcessDto = reservationGoodsProcessChargeDto.getTreatmentTimeGoodsProcessDto();
            			if (!GrStr.isBlank(reservationGoodsProcessChargeDto.getProcessHaUserId())) {
            				if(treatmentTimeGoodsProcessDto.getReservationGoodsProcessChargeNo() != 0) {
            					treatmentTimeGoodsProcessDto.setHaUserId(reservationGoodsProcessChargeDto.getProcessHaUserId());
            					treatmentTimeGoodsProcessDto.setUpdUser(huDto.getHaUserId());
            					treatmentTimeGoodsProcessDto.setUpdDate(GrDate.getSysTimestamp());
            					treatmentTimeGoodsProcessDto.setDeleteFlag(false);
            					//更新
            					this.treatmentTimeGoodsProcessDao.update(treatmentTimeGoodsProcessDto);
            				} else {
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
								//登録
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

        		//通常技術の特定機材
        		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

            		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : reservationDetailsDto.getReservationSpecificEquipmentDtoItems()) {

            			//登録
                		if (reservationSpecificEquipmentDto.getReservationSpecificEquipmentCd() == null) {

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

                		//更新
                		} else {

                        	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                        	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                        	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
                        	this.reservationSpecificEquipmentDao.updateReservationSpecificEquipmentDateTime(reservationSpecificEquipmentDto, huDto.getHaUserId());
                		}
        			}
        		}
    		}
		}

		if (selectedSalesCourseTicketsDetailsDtoItems != null) {

			//施術時間販売済コースチケットの登録
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
				TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = salesCourseTicketsDetailsDto.getTreatmentTimeSalesCourseTicketDto();
				if (treatmentTimeSalesCourseTicketDto.getSalesCourseTicketsNo() != 0 && treatmentTimeSalesCourseTicketDto.getSalesRoundNo() != 0) {
					treatmentTimeSalesCourseTicketDto.setHaUserId(salesCourseTicketsDetailsDto.getSalesGoodsTantouId());
					treatmentTimeSalesCourseTicketDto.setUpdUser(huDto.getHaUserId());
					treatmentTimeSalesCourseTicketDto.setUpdDate(GrDate.getSysTimestamp());
					treatmentTimeSalesCourseTicketDto.setDeleteFlag(false);
					//更新
					this.treatmentTimeSalesCourseTicketDao.update(treatmentTimeSalesCourseTicketDto);
				} else {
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
					//登録
					this.treatmentTimeSalesCourseTicketDao.insert(treatmentTimeSalesCourseTicketDto);
				}
			}

    		//商品工程担当者の予約取り消し
    		this.reservationCourseTicketProcessChargeDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
    		//商品工程担当者の登録
    		Integer reservationCourseTicketProcessChargeNo = this.reservationCourseTicketProcessChargeDao.selectMaxReservationCourseTicketProcessChargeNo(rDto.getCompanyCd(),
    				rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd().intValue());
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
        		for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
            		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto.getReservationCourseTicketProcessChargeDtoItems()) {
            			if (!GrStr.isBlank(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
            				if (reservationCourseTicketProcessChargeDto.getReservationCourseTicketProcessChargeNo() != 0) {

            					reservationCourseTicketProcessChargeDto.setRpcDeleteFlg(false);
                    			// 更新ユーザ
                    			reservationCourseTicketProcessChargeDto.setUpdUser(huDto.getHaUserId());
            					this.reservationCourseTicketProcessChargeDao.update(reservationCourseTicketProcessChargeDto);
            				} else {
                    			reservationCourseTicketProcessChargeNo++;
                    			reservationCourseTicketProcessChargeDto.setOfficeCd(rDto.getOfficeCd());
                    			reservationCourseTicketProcessChargeDto.setTermId(rDto.getTermId());
                    			reservationCourseTicketProcessChargeDto.setReservationCd(rDto.getReservationCd().intValue());
                    			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                    			reservationCourseTicketProcessChargeDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
                    			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsOfficeCd(salesCourseTicketsDetailsDto.getOfficeCd());
                    			reservationCourseTicketProcessChargeDto.setSalesCourseTicketsTermId(salesCourseTicketsDetailsDto.getTermId());
                    			reservationCourseTicketProcessChargeDto.setReservationCourseTicketProcessChargeNo(reservationCourseTicketProcessChargeNo);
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
    		}

    		//商品工程測定施術時間の予約取り消し
    		this.treatmentTimeCourseTicketProcessDao.updateCancelReservation(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
    		//商品工程測定施術時間
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {
    			for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
            		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto.getReservationCourseTicketProcessChargeDtoItems()) {
            			TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = reservationCourseTicketProcessChargeDto.getTreatmentTimeCourseTicketProcessDto();
            			if (!GrStr.isBlank(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
            				if(treatmentTimeCourseTicketProcessDto.getReservationCourseTicketProcessChargeNo() != 0) {
            					treatmentTimeCourseTicketProcessDto.setHaUserId(reservationCourseTicketProcessChargeDto.getProcessHaUserId());
            					treatmentTimeCourseTicketProcessDto.setUpdUser(huDto.getHaUserId());
            					treatmentTimeCourseTicketProcessDto.setUpdDate(GrDate.getSysTimestamp());
            					treatmentTimeCourseTicketProcessDto.setDeleteFlag(false);
            					//更新
            					this.treatmentTimeCourseTicketProcessDao.update(treatmentTimeCourseTicketProcessDto);
            				} else {
	            				treatmentTimeCourseTicketProcessDto.setCompanyCd(rDto.getCompanyCd());
								treatmentTimeCourseTicketProcessDto.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
								treatmentTimeCourseTicketProcessDto.setTermId(reservationCourseTicketProcessChargeDto.getTermId());
								treatmentTimeCourseTicketProcessDto.setHaUserId(reservationCourseTicketProcessChargeDto.getProcessHaUserId());
								treatmentTimeCourseTicketProcessDto.setReservationCd(reservationCourseTicketProcessChargeDto.getReservationCd());
								treatmentTimeCourseTicketProcessDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
								treatmentTimeCourseTicketProcessDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
								treatmentTimeCourseTicketProcessDto.setReservationCourseTicketProcessChargeNo(reservationCourseTicketProcessChargeDto.getReservationCourseTicketProcessChargeNo());
								treatmentTimeCourseTicketProcessDto.setRegUser(huDto.getHaUserId());
								treatmentTimeCourseTicketProcessDto.setRegDate(GrDate.getSysTimestamp());
								treatmentTimeCourseTicketProcessDto.setUpdUser(huDto.getHaUserId());
								treatmentTimeCourseTicketProcessDto.setUpdDate(GrDate.getSysTimestamp());
								//登録
								this.treatmentTimeCourseTicketProcessDao.insert(treatmentTimeCourseTicketProcessDto);
            				}
            			}
            		}
        		}
			}

    		//最大予約特定機材コードを取得
    		int selectMaxReservationSpecificEquipmentCd =
    			this.reservationSpecificEquipmentDao.selectMaxReservationSpecificEquipmentCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//コースチケットの特定機材
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

        		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems()) {

        			//登録
            		if (reservationSpecificEquipmentDto.getReservationSpecificEquipmentCd() == null) {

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

            		//更新
            		} else {

                    	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                    	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                    	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
                    	this.reservationSpecificEquipmentDao.updateReservationSpecificEquipmentDateTime(reservationSpecificEquipmentDto, huDto.getHaUserId());
            		}
    			}
    		}
		}

		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {

    		//最大予約特定機材コードを取得
    		int selectMaxReservationSpecificEquipmentCd =
    			this.reservationSpecificEquipmentDao.selectMaxReservationSpecificEquipmentCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());

    		//コースチケットの特定機材
    		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

        		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesMonthlyMembershipFeeTicketsDto.getReservationSpecificEquipmentDtoItems()) {

        			//登録
            		if (reservationSpecificEquipmentDto.getReservationSpecificEquipmentCd() == null) {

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

            		//更新
            		} else {

                    	reservationSpecificEquipmentDto.setReservationDate(rDto.getReservationDate());
                    	reservationSpecificEquipmentDto.setRseStartTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseStartTime(), "SECOND"));
                    	reservationSpecificEquipmentDto.setRseEndTime(GrDate.combineDateTime(rDto.getReservationDate(), reservationSpecificEquipmentDto.getRseEndTime(), "SECOND"));
                    	this.reservationSpecificEquipmentDao.updateReservationSpecificEquipmentDateTime(reservationSpecificEquipmentDto, huDto.getHaUserId());
            		}
    			}
    		}
		}

		//同行者
		if(this.hmCommonLogic.isCustomizeReservationAccompanyInquiries(rDto.getCompanyCd())) {
			this.reservationAccompanyDao.deleteByReservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());
			if(reservationAccompanyItems != null) {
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
		}

		//予約変更履歴
		this.insertReservationChangeLog(2,
				preReservationDto, rDto,
				preReservationDetailsDtoList, goodsTantouReservationDetailsDtoItems, preSalesCourseTicketsDetailsDtoList, selectedSalesCourseTicketsDetailsDtoItems, preSalesMonthlyMembershipFeeTicketsDtoList, selectedSalesMonthlyMembershipFeeTicketsDtoItems, huDto);


	}

	/**
	 * スタッフの取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto(Integer companyCd, String haUserId) {

		return hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * 電子カルテの権限があるか
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isKarteAuth(Integer companyCd, Integer officeCd){

		if(this.karteLogic.getLimit(companyCd, officeCd) > 0){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 予約メモ（電子カルテメモ）取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public String getReservationKarteMemo(Integer companyCd,Integer officeCd, String termId, Long reservationCd){
		KarteDto karte = this.karteDao.selectKarte(companyCd, officeCd, termId, reservationCd);
		if(karte == null)return null;
		return this.replaceNewLineToBrTag(karte.getMemoText());
	}

	/**
	 * 施術メモ（売上メモ）取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public String getSalesSalMemo(Integer companyCd,Integer officeCd, String termId, Integer salesNo){
		SalesDto sales = this.salesDao.selectById(companyCd, officeCd, termId, salesNo);
		if(sales == null)return null;
		return this.replaceNewLineToBrTag(sales.getSalMemo());
	}

	/**
	 * レセコン連携顧客コード更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public int updateForKyaPrimaryKokyakuCd(Integer companyCd, Integer kokyakuCd){
		return this.kokyakuDao.updateForKyaPrimaryKokyakuCd(companyCd, kokyakuCd);
	}

	/**
	 * 同行者取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationAccompanyDto> getReservationAccompany(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.reservationAccompanyDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

}
