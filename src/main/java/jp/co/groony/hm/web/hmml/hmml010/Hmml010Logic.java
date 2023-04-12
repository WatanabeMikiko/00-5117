/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約関連ロジック スーパークラス
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.HaUserHelpDao;
import jp.co.groony.hm.dao.HaUserHolidayDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationPossibleCountDao;
import jp.co.groony.hm.dao.ReservationSpecificEquipmentDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.TentativeReservationDao;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationPossibleCountDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.hm.web.hmml.hmml010.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約関連ロジック スーパークラス
 *
 * @author abe
 *
 */
public abstract class Hmml010Logic extends HmmlLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 一番早い営業開始時刻
	 */
	public Time fastOpenTime;
	/**
	 * 一番遅い営業終了時刻(終了時刻が翌日であることを考慮していない)
	 */
	public Time lateCloseTime;
	/**
	 * 一番早い営業開始時刻(Calendar)
	 */
	public Calendar calFastOpenTime;
	/**
	 * 一番遅い営業終了時刻(Calendar)(終了時刻が翌日であることを考慮済み)
	 */
	public Calendar calLateCloseTime;
	/**
	 * 翌日営業終了フラグ
	 */
	public boolean nextDayCloseFlag = false;

	/**
	 * 会社 Dao
	 */
	public transient CompanyDao companyDao;

	/**
	 * 顧客 Dao
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * 販促ユーザー Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

	/**
	 * 予約詳細 Dao
	 */
	public transient ReservationDetailsDao reservationDetailsDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 休日 Dao
	 */
	public transient HolidayDao holidayDao;

	/**
	 * 店員休日 Dao
	 */
	public transient HaUserHolidayDao haUserHolidayDao;

	/**
	 * 商品グループDAO
	 */
	public transient GoodsGroupDao goodsGroupDao;

	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 客席 Dao
	 */
	public transient SeatCountDao seatCountDao;

	/**
	 * 予約特定機材Dao
	 */
	public transient ReservationSpecificEquipmentDao reservationSpecificEquipmentDao;

	/**
	 * 特定機材利用商品Dao
	 */
	public transient GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * 特定機材数量Dao
	 */
	public transient SpecificEquipmentQuantityDao specificEquipmentQuantityDao;

	/**
	 * 店員休日 Dao
	 */
	public transient HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * 購入サービス Dao
	 */
	public transient KounyuServiceDao kounyuServiceDao;


	/**
	 * スタッフ対応不可能商品Dao
	 */
	public transient HaUserNotGoodsDao haUserNotGoodsDao;

	/**
	 * ヘルプユーザDao
	 */
	public transient HaUserHelpDao haUserHelpDao;

	/**
	 * 店舗グループマッピングDao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 販売済みコースチケット DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みコースチケット明細Dao
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;
	
	/**
	 * 購入済月会費商品チケット DAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;
	
	/**
	 * 購入済月会費商品支払 Dao
	 */
	public transient SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * コースチケット明細Dao
	 */
	public transient CourseTicketsDetailsDao courseTicketsDetailsDao;

	/**
	 * 予約可能数Dao
	 */
	public transient ReservationPossibleCountDao reservationPossibleCountDao;
	/**
	 * 休日チェックロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

//	/**
//	 * 時刻フォーマット文字列
//	 */
//	private static final String FORMAT_HHMM = "HHmm";
//
//	/**
//	 * 日付時刻フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

	/**
	 * 予約可能数
	 */
	private Integer rsvPossibleCount;

	/**
	 * 仮予約Dao
	 */
	public transient TentativeReservationDao tentativeReservationDao;

	/**
	 * カスタマイズ：電話問い合わせ誘導抑止有無
	 */
	protected boolean suppressAskByTel = false;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 商品グループリストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループリスト
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
		return this.goodsGroupDao.selectByOfficeCdServiceDisp(companyCd, officeCd);
	}

	/**
	 * 商品明細を取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループコード
	 * @return 商品リスト
	 */
	public GoodsDetailsDto getGoodsDetailsDto(Integer companyCd, String goodsId, Integer officeCd) {
		return this.goodsDetailsDao.selectById(companyCd, goodsId, officeCd);
	}


	/**
	 * 商品グループ単位の商品リストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループ単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getGoodsGroupIdList(Integer companyCd, Integer officeCd) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

//		// 「未定」グループデータ作成
//		RsvGoodsGroupDto undecidedGrpDto = new RsvGoodsGroupDto();
//		undecidedGrpDto.setCompanyCd(companyCd);
//		undecidedGrpDto.setGoodsGroup(null);
//		undecidedGrpDto.setGoodsGroupName(HmmlLogic.UNDECIDED_NAME);
//		undecidedGrpDto.setDspOrder(null);
//		// 「未定」作業時間
//		Calendar cal = Calendar.getInstance();
//		cal.clear();
//		cal.add(Calendar.HOUR_OF_DAY, HmmlLogic.UNDECIDED_TIME);	// 作業時間は1時間
//		Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
//		undecidedGrpDto.setWorkingHours(undecidedTimestamp);
//		// 「未定」商品データ作成
//		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
//		RsvGoodsDto undecidedGdsDto = new RsvGoodsDto();
//		undecidedGdsDto.setGoodsId(null);
//		undecidedGdsDto.setGoodsName(HmmlLogic.UNDECIDED_NAME);
//		undecidedGdsDto.setWorkingHours(undecidedTimestamp);
//		undecidedGdsDto.setGoodsCheck(false);
//		rsvGoodsDtoList.add(undecidedGdsDto);
//		undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
//		rsvGoodsGroupDtoList.add(undecidedGrpDto);

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);
		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(gdsGrpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(gdsGrpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(gdsGrpDto.getGoodsGroupName());
			rsvGdsGrpDto.setDspOrder(gdsGrpDto.getDspOrder());
			rsvGdsGrpDto.setWorkingHours(gdsGrpDto.getWorkingHours());
			rsvGdsGrpDto.setLmBackgroundColor(gdsGrpDto.getLmBackgroundColor());
			rsvGdsGrpDto.setLmFontColor(gdsGrpDto.getLmFontColor());

			// 2018/10/11 メソッド追加 商品グループ内での商品複数選択不可フラグ
			rsvGdsGrpDto.setGoodsGroupDoubleNoFlg(gdsGrpDto.getGoodsGroupDoubleNoFlg());

			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
			// 商品一覧取得
			List<GoodsDto> goodsItems = goodsLogic.getGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), officeCd);
			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			for(GoodsDto gdsDto : goodsItems) {
				RsvGoodsDto rsvGdsDto = new RsvGoodsDto();

				// 2018/10/11 追加
				//商品グループ内での商品複数選択不可フラグ
				rsvGdsDto.setGoodsGroupDoubleNoFlg(gdsGrpDto.getGoodsGroupDoubleNoFlg());

				rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
				rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());

				GoodsDetailsDto gdsDetailsDto = this.getGoodsDetailsDto(gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), officeCd);
				if(gdsDto.getGdsTicketKbn().equals(HmConst.GDS_TICKET_KBN_COURSE_TICKET)) {
					// 商品がコースチケットの場合、一番最初の作業時間を表示する
					CourseTicketsDetailsDto dtoCourseTicketDetail = courseTicketsDetailsDao.selectByGoodsIdMinNo(companyCd, gdsDto.getGdsGoodsId());
					if(null != dtoCourseTicketDetail) {
						rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(dtoCourseTicketDetail.getWorkingMins()));
					}
				}
				if(null == rsvGdsDto.getWorkingHours()) {
					if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
						// 商品明細の作業時間が設定されている場合はそのまま設定する
						rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
					} else {
						// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
						rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
					}
				}
//				// 料金の取得
//				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
//					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice() + gdsDto.getTax());
//				}else{
//					rsvGdsDto.setGoodsPrice(0);
//				}

				// 料金の取得
				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());

					// 内税
					if(gdsDto.getTaxKbn().equals("0")) {
							// 店舗.LiveMembers商品価格表示区分が税込のとき
							if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
								rsvGdsDto.setGoodsPrice(goodsLogic.getTaxInPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							}
							// 店舗.LiveMembers商品価格表示区分が税抜のとき
							else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
								rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOut(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
								//総額表示のため、税込み価格も取得
								rsvGdsDto.setGoodsPriceIncludeTaxDisp(goodsLogic.getTaxInPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							}
					// 外税
					} else if(gdsDto.getTaxKbn().equals("1")) {
						// 店舗.LiveMembers商品価格表示区分が税込のとき
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
							rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOutZikomi(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
						}
						// 店舗.LiveMembers商品価格表示区分が税抜のとき
						else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							rsvGdsDto.setGoodsPrice(goodsLogic.getTaxOutPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
							//総額表示のため、税込み価格も取得
							rsvGdsDto.setGoodsPriceIncludeTaxDisp(goodsLogic.getTaxOutZikomi(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd, rsvGdsDto.getGoodsPrice()));
						}
					}

				}else{
					rsvGdsDto.setGoodsPrice(0);
					rsvGdsDto.setGoodsPriceDisp(0);
				}
				//商品説明文
				rsvGdsDto.setGdsSdGoodsText(GrStr.newlineToBrtag(gdsDto.getGdsSdGoodsText()));
				//商品画像
				rsvGdsDto.setGoodsImage(gdsDto.getGdsGoodsImage());

				//チケット（回数券）区分
				rsvGdsDto.setGdsTicketKbn(gdsDto.getGdsTicketKbn());

				rsvGdsDto.setGoodsCheck(false);

				//金額を会計時に入力
				rsvGdsDto.setGddPriceInputFlg(gdsDto.isGddPriceInputFlg());

				//最終予約可能時間
				rsvGdsDto.setGddLastReservationTime(gdsDto.getGddLastReservationTime());

				rsvGoodsDtoList.add(rsvGdsDto);
			}

			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);

			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * 未定の商品リストを取得する
	 * @param companyCd 会社コード
	 * @return 未定の商品リスト
	 */
	public List<RsvGoodsGroupDto> getMiteiList(Integer companyCd) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();

		// 「未定」グループデータ作成
		RsvGoodsGroupDto undecidedGrpDto = new RsvGoodsGroupDto();
		undecidedGrpDto.setCompanyCd(companyCd);
		undecidedGrpDto.setGoodsGroup(null);
		undecidedGrpDto.setGoodsGroupName(HmmlLogic.UNDECIDED_NAME);
		undecidedGrpDto.setDspOrder(null);
		// 「未定」作業時間
		Calendar cal = Calendar.getInstance();
		cal.clear();
		cal.add(Calendar.HOUR_OF_DAY, HmmlLogic.UNDECIDED_TIME);	// 作業時間は1時間
		Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
		undecidedGrpDto.setWorkingHours(undecidedTimestamp);
		// 「未定」商品データ作成
		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
		RsvGoodsDto undecidedGdsDto = new RsvGoodsDto();
		undecidedGdsDto.setGoodsId(null);
		undecidedGdsDto.setGoodsName(HmmlLogic.UNDECIDED_NAME);
		undecidedGdsDto.setWorkingHours(undecidedTimestamp);
		undecidedGdsDto.setGoodsCheck(false);
		rsvGoodsDtoList.add(undecidedGdsDto);
		undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
		rsvGoodsGroupDtoList.add(undecidedGrpDto);

		return rsvGoodsGroupDtoList;
	}

	/**
	 * コースチケット単位の商品リストを取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループコード
	 * @param salesCourseTicketsDtoItems 販売済コースチケット
	 * @param salesCourseTicketsDetailsDtoItemsList  販売済コースチケット明細
	 * @return コースチケット単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getCourseTicketList(Integer companyCd, Integer officeCd,
			List<SalesCourseTicketsDto> salesCourseTicketsDtoItems,
			ArrayList<List<SalesCourseTicketsDetailsDto>> salesCourseTicketsDetailsDtoItemsList) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = null;

		Integer dspOrder = 0;
		for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(sctDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(sctDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(sctDto.getGoodsName());
			rsvGdsGrpDto.setGdsSdGoodsText(sctDto.getGdsSdGoodsText());
			rsvGdsGrpDto.setDspOrder(dspOrder);
			rsvGdsGrpDto.setGdsGoodsImage(sctDto.getGdsGoodsImage());
			rsvGdsGrpDto.setGdsGoodsId(sctDto.getGdsGoodsId());
			dspOrder = dspOrder + 1;
			//rsvGdsGrpDto.setWorkingHours(sctDto.getTotalWorkingMins());

			int calcMinute = 0;
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

//			for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size() - 1; i++) {
			for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size(); i++) {
				List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems =
					salesCourseTicketsDetailsDtoItemsList.get(i);
				if(0 >= salesCourseTicketsDetailsDtoItems.size())
					continue;

				for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
					if (sctDto.getCompanyCd().equals(sctdDto.getCompanyCd())
							&& sctDto.getOfficeCd().equals(sctdDto.getOfficeCd())
							&& sctDto.getTermId().equals(sctdDto.getTermId())
							&& sctDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())) {
						RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
						rsvGdsDto.setGoodsId(sctdDto.getGoodsId());
						rsvGdsDto.setSalesRoundId(sctdDto.getSalesRoundNo());
						rsvGdsDto.setGoodsName(sctdDto.getCtdName());
						rsvGdsDto.setSctTermId(sctDto.getTermId());
						rsvGdsDto.setSalesCourseTicketsNo(sctDto.getSalesCourseTicketsNo());
						if(sctdDto.getReservationCd() != null){
							rsvGdsDto.setReservationCd(sctdDto.getReservationCd());
						}
						if(sctdDto.getUsedKbn() != null){
							rsvGdsDto.setUsedKbn(sctdDto.getUsedKbn());
						}
						if(sctdDto.getUsedDate() != null){
							rsvGdsDto.setUsedDate(sctdDto.getUsedDate());
						}
						if (sctdDto.getWorkingMins() != null) {
							calcMinute = calcMinute + GrDate.TimestampToMinute(sctdDto.getWorkingMins());
							rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(sctdDto.getWorkingMins()));
						} else {
							rsvGdsDto.setWorkingHours(new Timestamp(0));
						}
						// 料金の取得
						if(sctdDto.getAvailablePrice() != null) {
							rsvGdsDto.setGoodsPrice(sctdDto.getAvailablePrice());
						}else{
							rsvGdsDto.setGoodsPrice(0);
						}

						rsvGdsDto.setGoodsCheck(false);
						rsvGoodsDtoList.add(rsvGdsDto);
					}
				}
			}

			// 時間合計
			rsvGdsGrpDto.setWorkingHours(GrDate.TimestampToUTC(GrDate.minuteToTimestamp(calcMinute)));
			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * 選択したチケット詳細を取得する
	 * @param rsvCourseTicketItems コースチケット単位の商品リスト
	 * @param salesCourseTicketsDtoItems  販売済コースチケット
	 * @param salesCourseTicketsDetailsDtoItemsList  販売済コースチケット明細
	 * @return サービス選択画面で選択した販売済コースチケット明細リスト
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(
			List<RsvGoodsGroupDto> rsvCourseTicketItems,
			List<SalesCourseTicketsDto> salesCourseTicketsDtoItems,
			ArrayList<List<SalesCourseTicketsDetailsDto>> salesCourseTicketsDetailsDtoItemsList) {

		List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems = null;

		Integer sctdCnt = 0;
		boolean selectCoursetickets = false;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					selectCoursetickets = false;
					for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
						if (rsvGdsGroupDto.getCompanyCd().equals(sctDto.getCompanyCd())
								&& rsvGdsGroupDto.getGoodsGroup().equals(sctDto.getGoodsGroup())) {
//							for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size() - 1; i++) {
							for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size(); i++) {
								List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems =
									salesCourseTicketsDetailsDtoItemsList.get(i);
								if(0 >= salesCourseTicketsDetailsDtoItems.size())
									continue;

								for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
									if (sctDto.getCompanyCd().equals(sctdDto.getCompanyCd())
											&& sctDto.getOfficeCd().equals(sctdDto.getOfficeCd())
											&& sctDto.getTermId().equals(sctdDto.getTermId())
											&& sctDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())
											&& sctDto.getGdsGoodsId().equals(rsvGdsDto.getGoodsId())
											&& sctdDto.getSalesRoundNo().equals(rsvGdsDto.getSalesRoundId())
											&& rsvGdsDto.getGoodsName() != null
											&& rsvGdsDto.getGoodsName().equals(sctdDto.getCtdName())
											&& rsvGdsDto.getSctTermId().equals(sctdDto.getTermId())
											&& rsvGdsDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())
											) {
										if (sctdCnt.equals(0)) {
											// インスタンス生成
											selectedSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
										}
										// セッションに格納
										selectedSalesCourseTicketsDetailsDtoItems.add(sctdDto);
										sctdCnt = sctdCnt + 1;
										selectCoursetickets = true;
									}
								}
								if (selectCoursetickets) {
									break;
								}
							}
						}
					}
				}
			}
		}
		return selectedSalesCourseTicketsDetailsDtoItems;
	}
//////////////////////////////////////OMGカスタマイズ版
	/**
	 * 商品グループ単位のオプション商品リストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @param goodsId   対応する商品ID ※nullの場合はオプション以外の商品を取得
	 * @return 商品グループ単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getOptionGoodsGroupIdList(Integer companyCd, Integer officeCd, List<String> goodsIdList) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

		// OMGカスタマイズでは「未定」は使用しない
//		if(goodsIdList == null){//通常商品の場合
//		// 「未定」グループデータ作成
//			RsvGoodsGroupDto undecidedGrpDto = new RsvGoodsGroupDto();
//			undecidedGrpDto.setCompanyCd(companyCd);
//			undecidedGrpDto.setGoodsGroup(null);
//			undecidedGrpDto.setGoodsGroupName(HmmlLogic.UNDECIDED_NAME);
//			undecidedGrpDto.setDspOrder(null);
//			// 「未定」作業時間
//			Calendar cal = Calendar.getInstance();
//			cal.clear();
//			cal.add(Calendar.HOUR_OF_DAY, HmmlLogic.UNDECIDED_TIME);	// 作業時間は1時間
//			Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
//			undecidedGrpDto.setWorkingHours(undecidedTimestamp);
//
//
//		// 「未定」商品データ作成
//			RsvGoodsDto undecidedGdsDto = new RsvGoodsDto();
//			undecidedGdsDto.setGoodsId(null);
//			undecidedGdsDto.setGoodsName(HmmlLogic.UNDECIDED_NAME);
//			undecidedGdsDto.setWorkingHours(undecidedTimestamp);
//			undecidedGdsDto.setGoodsCheck(false);
//			undecidedGdsDto.setGoodsPrice(0);
//			undecidedGdsDto.setGoodsDisplayFlag(true);
//			rsvGoodsDtoList.add(undecidedGdsDto);
//			undecidedGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
//			rsvGoodsGroupDtoList.add(undecidedGrpDto);
//		}

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();

		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
			List<GoodsDto> goodsItems;
			// 商品一覧取得
			goodsItems = goodsLogic.getOptionGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), goodsIdList, officeCd);

			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(gdsGrpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(gdsGrpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(gdsGrpDto.getGoodsGroupName());
			rsvGdsGrpDto.setDspOrder(gdsGrpDto.getDspOrder());
			rsvGdsGrpDto.setWorkingHours(gdsGrpDto.getWorkingHours());
			rsvGdsGrpDto.setLmBackgroundColor(gdsGrpDto.getLmBackgroundColor());
			rsvGdsGrpDto.setLmFontColor(gdsGrpDto.getLmFontColor());

			for(GoodsDto gdsDto : goodsItems) {
				RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
				rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
				rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());
				GoodsDetailsDto gdsDetailsDto = this.getGoodsDetailsDto(gdsDto.getCompanyCd(), gdsDto.getGdsGoodsId(), officeCd);
				if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
					// 商品明細の作業時間が設定されている場合はそのまま設定する
					rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
				} else {
					// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
					rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
				}

				// 料金の取得
				if(null != gdsDetailsDto && null != gdsDetailsDto.getGddGoodsPrice()) {
					rsvGdsDto.setGoodsPrice(gdsDetailsDto.getGddGoodsPrice());

					// 店舗.LiveMembers商品価格表示区分が税込のとき
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						rsvGdsDto.setGoodsPriceDisp(goodsLogic.getTaxInPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						rsvGdsDto.setGoodsPriceDisp(goodsLogic.getTaxOutPrice(companyCd, gdsDetailsDto.getGddGoodsId(), officeCd));
					}
				}else{
					rsvGdsDto.setGoodsPrice(0);
					rsvGdsDto.setGoodsPriceDisp(0);
				}

				//商品説明文
				rsvGdsDto.setGdsSdGoodsText(GrStr.newlineToBrtag(gdsDto.getGdsSdGoodsText()));
				//商品画像
				rsvGdsDto.setGoodsImage(gdsDto.getGdsGoodsImage());

				//チケット（回数券）区分
				rsvGdsDto.setGdsTicketKbn(gdsDto.getGdsTicketKbn());

				// 表示フラグの設定
				if(goodsIdList == null){//通常商品の場合
					rsvGdsDto.setGoodsDisplayFlag(true);
				}else{
					rsvGdsDto.setGoodsDisplayFlag(false);
				}

				rsvGdsDto.setGoodsCheck(false);

				//金額を会計時に入力
				rsvGdsDto.setGddPriceInputFlg(gdsDto.isGddPriceInputFlg());

				//最終予約可能時間
				rsvGdsDto.setGddLastReservationTime(gdsDto.getGddLastReservationTime());

				rsvGoodsDtoList.add(rsvGdsDto);
			}

			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}




////////////////////////////////////////////////

	/**
	 * 商品グループリストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 商品グループリスト
	 */
//	public List<GoodsGroupDto> getOldGoodsGroupList(Integer companyCd, Integer officeCd) {
//
//		// 先頭に未定データを設定する。
//
//		Calendar cal = Calendar.getInstance();
//		cal.clear();
//		cal.add(Calendar.HOUR_OF_DAY, UNDECIDED_TIME);	// 作業時間は1時間
//		Timestamp undecidedTimestamp = new Timestamp(cal.getTimeInMillis());
//
//		GoodsGroupDto undecidedGoods = new GoodsGroupDto();
//		undecidedGoods.setGoodsGroupName(UNDECIDED_NAME);
//		undecidedGoods.setWorkingHours(undecidedTimestamp);
//
//		List<GoodsGroupDto> goodsGroupDto = new ArrayList<GoodsGroupDto>();
//		goodsGroupDto.add(undecidedGoods);
//
//		// 会社コードとオフィスコードをキーに商品グループリストを取得し、追加する
//		goodsGroupDto.addAll(this.goodsGroupDao.selectByOfficeCd(companyCd, officeCd));
//
//		return goodsGroupDto;
//	}

//	/***
//	 * 予約キャンセル処理
//	 *
//	 * @param reservationDto 予約 Dto
//	 */
//	public void cancelReservation(ReservationDto reservationDto) {
//
//		this.reservationDao.delete(reservationDto);
//	}

	/**
	 * 休日判定
	 *
	 * @param companyCd				会社コード
	 * @param officeCd				オフィスコード
	 * @param checkDate				対象年月日
	 * @return boolean 判定結果(true:休日)
	 */
	protected boolean isHoliday(Integer companyCd, Integer officeCd, Timestamp checkDate) {

		String holiday = GrDate.timestampToStr(checkDate, "yyyy/MM/dd");
		HolidayDto holidayDto = this.holidayDao.selectByIdToOfficeCd(companyCd, holiday, officeCd);
		if(null == holidayDto)
			return false;
		if(holidayDto.isCancelFlg())
			return false;

		return true;
	}

	/**
	 * 指定された担当スタッフの休日か判定する
	 *
	 * @param companyCd				会社コード
	 * @param officeCd				オフィスコード
	 * @param tantouId				担当スタッフID
	 * @param rsvDate				予約年月日
	 * @return List 予約可否判定結果を含む予約Dto(ReservationDto)リスト
	 */
	protected boolean isStaffHoliday(Integer companyCd, Integer officeCd, String tantouId, Timestamp rsvDate) {
		// 時間以下を切り捨て
		Timestamp holiday = GrDate.rdownTimestamp(rsvDate, "HOUR");

		if (isNotImpossibleReserveDay(
				companyCd,
				officeCd,
				tantouId,
				holiday)) {
			// 担当者休日でない
			return false;
		}
		return true;
	}

	/**
	 * 予約間隔を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 予約間隔(単位は分)
	 */
	public int getResrvMinuteValue(Integer companyCd, Integer officeCd) {

		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);

		// 予約間隔を取得
		Integer reservMinuteValue = psmDto.getPsmReservationUnitTime();
		return reservMinuteValue;
	}

	/**
	 * オンタイムから予約不可時間を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return オンタイムから予約不可時間
	 */
	public int getPsmReservationImpossibleOnTime(Integer companyCd, Integer officeCd) {
		// オンタイムから予約不可時間を取得
		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);
		if (psmDto != null && psmDto.getPsmReservationImpossibleOnTime() != null) {
			return psmDto.getPsmReservationImpossibleOnTime();
		}
		return 0;
	}

	/**
	 * 店舗座席数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 店舗座席数
	 */
	public int getScSeatCount(Integer companyCd, Integer officeCd) {
		// 最新の座席数を取得
		SeatCountDto scDto = seatCountDao.selectSeat(companyCd, officeCd, GrDate.getSysDate());
		if(scDto != null && scDto.getScSeatCount() != null) {
			return scDto.getScSeatCount();
		}
		return 0;
	}

	/**
	 * 指名無し枠数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 指名無し枠数
	 */
	public int getScNotNominateCapacity(Integer companyCd, Integer officeCd) {
		// 指名無し枠数を取得
		SeatCountDto scDto = this.seatCountDao.selectSeat(companyCd, officeCd, GrDate.getSysDate());
		if (scDto != null && scDto.getScNotNominateCapacity() != null) {
			return scDto.getScNotNominateCapacity();
		}
		return 0;
	}

	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getPsmAvailableReserveTerm( Integer companyCd, Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

	}

	/**
	 * 店員休日時間レコードから休日を判定する
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param userId 販促ユーザID
	 * @param date 予約日付
	 * @return true:予約可能、false:予約不可能
	 */
	public boolean isNotImpossibleReserveDay(Integer companyCd, Integer officeCd, String userId, Timestamp date) {
		if (this.haUserHolidayTimeDao.selectHaUserHoliday(companyCd, officeCd, userId, date).length > 0) {
			// 予約日が担当者休日の場合
			return false;
		}
		Date dtDate = null;
		try {
			dtDate = GrDate.timestampToDate(date);
		} catch(ParseException e) {}

		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(date.getTime());
		// 休日レコードのチェック
		HaUserHolidayTimeDto[] holidayList = this.haUserHolidayTimeDao.selectHaUserHolidayList(
				companyCd, officeCd, userId, dtDate, dtDate);
		for (HaUserHolidayTimeDto dto : holidayList) {
			if (!dto.getHuhDayWeekFlg()) {
				// 特定曜日指定
				if (Integer.parseInt(dto.getHuhWeekCd()) == cal.get(Calendar.DAY_OF_WEEK)) {
					// 曜日コードが一致
					if (dto.getHuhEveryWeekFlg()) {
						// 毎週
						return false;
					} else {
						if (dto.getHuhFirstWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								// 第1曜日
								return false;
							}
						}
						if (dto.getHuhSecondWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								// 第2曜日
								return false;
							}
						}
						if (dto.getHuhThirdWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								// 第3曜日
								return false;
							}
						}
						if (dto.getHuhFourthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								// 第4曜日
								return false;
							}
						}
						if (dto.getHuhFifthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								// 第5曜日
								return false;
							}
						}
					}
				}
			}
		}
		return true;
	}

//	/**
//	 * 店員休日時間レコードから予約不可時間を判定する
//	 * @param companyCd 会社コード
//	 * @param officeCd オフィスコード
//	 * @param userId 販促ユーザID
//	 * @param date 予約日付
//	 * @param startTime 予約開始時刻
//	 * @param endTime 予約終了時刻
//	 * @param workdayList 当日分の予約終了時刻
//	 * @param beforeDateWorkdayList 前日分の予約終了時刻
//	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
//	 * @return true:予約可能、false:予約不可能
//	 */
//	public boolean isNotImpossibleReserveTimeSpan(Integer companyCd, Integer officeCd, String userId, Timestamp date, Timestamp startTime, Timestamp endTime,
//			HaUserHolidayTimeDto[] workdayList, HaUserHolidayTimeDto[] beforeDateWorkdayList, boolean haUserAttendanceEnable) {
//		Calendar cal = Calendar.getInstance();
//		cal.setTimeInMillis(date.getTime());
//
//		for (HaUserHolidayTimeDto dto : workdayList) {
//			if (dto.getHuhDayWeekFlg()) {
//				// 日付指定
//				if (GrDate.timestampToStr(date, HmConst.FORMAT_YYYYMMDD).equals(
//						GrDate.timestampToStr(dto.getHuhDay(), HmConst.FORMAT_YYYYMMDD))) {
//					if (isImpossibleTime(startTime, endTime, dto)) {
//						// 予約不可時間に重なる
//						return false;
//					}
//				}
//			} else {
//				// 特定曜日指定
//				if (Integer.parseInt(dto.getHuhWeekCd()) == cal.get(Calendar.DAY_OF_WEEK)) {
//					// 曜日コードが一致
//					if (dto.getHuhEveryWeekFlg()) {
//						// 毎週
//						if (isImpossibleTime(startTime, endTime, dto)) {
//							// 予約不可時間に重なる
//							return false;
//						}
//					} else {
//						if (dto.getHuhFirstWeekFlg()) {
//							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
//								// 第1曜日
//								if (isImpossibleTime(startTime, endTime, dto)) {
//									// 予約不可時間に重なる
//									return false;
//								}
//							}
//						}
//						if (dto.getHuhSecondWeekFlg()) {
//							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
//								// 第2曜日
//								if (isImpossibleTime(startTime, endTime, dto)) {
//									// 予約不可時間に重なる
//									return false;
//								}
//							}
//						}
//						if (dto.getHuhThirdWeekFlg()) {
//							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
//								// 第3曜日
//								if (isImpossibleTime(startTime, endTime, dto)) {
//									// 予約不可時間に重なる
//									return false;
//								}
//							}
//						}
//						if (dto.getHuhFourthWeekFlg()) {
//							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
//								// 第4曜日
//								if (isImpossibleTime(startTime, endTime, dto)) {
//									// 予約不可時間に重なる
//									return false;
//								}
//							}
//						}
//						if (dto.getHuhFifthWeekFlg()) {
//							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
//								// 第5曜日
//								if (isImpossibleTime(startTime, endTime, dto)) {
//									// 予約不可時間に重なる
//									return false;
//								}
//							}
//						}
//					}
//				}
//			}
//		}
//
//		if( !haUserAttendanceEnable ) {
//			return true;
//		}
//		// 休憩／折衝・その他時間のチェック
//		if( !isNotImpossibleReserveTimeSpanForAttendanceItem( companyCd,
//				                                              officeCd,
//				                                              userId,
//				                                              date,
//				                                              startTime,
//				                                              endTime, workdayList, beforeDateWorkdayList ) ) {
//			return false;
//		}
//		return true;
//	}

//	/**
//	 * 予約不可時間に重なるかチェックする
//	 * @param startTime 予約開始時間
//	 * @param endTime 予約終了時間
//	 * @param dto 店員休日時間Dto
//	 * @return true:重なる、false:重ならない
//	 */
//	private boolean isImpossibleTime(Timestamp startTime, Timestamp endTime,
//			HaUserHolidayTimeDto dto) {
//
//		if(!isWorkTime(dto, startTime, endTime)) {
//			// 出勤時間外
//			return true;
//		}
//		if (dto.getHuhReservationImpossibleFirstFlg()
//				&& this.isTimeScope(dto.getHuhReservationImpossibleFirstStartTime(), dto.getHuhReservationImpossibleFirstEndTime(), startTime, endTime)) {
//			// 予約不可1時間に重なる
//			return true;
//		}
//		if (dto.getHuhReservationImpossibleSecondFlg()
//				&& this.isTimeScope(dto.getHuhReservationImpossibleSecondStartTime(), dto.getHuhReservationImpossibleSecondEndTime(), startTime, endTime)) {
//			// 予約不可2時間に重なる
//			return true;
//		}
//		return false;
//	}

//	/**
//	 * 対象時間帯が範囲内であるか判定する
//	 * @param startTime 範囲開始時間
//	 * @param endTime 範囲終了時間
//	 * @param targetStartTime 対象開始時間
//	 * @param targetEndTime 対象終了時間
//	 * @return true:範囲内、false:範囲外
//	 */
//	private boolean isTimeScope(Timestamp startTime, Timestamp endTime, Timestamp targetStartTime, Timestamp targetEndTime) {
//		if (GrDate.timestampToStr(startTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetStartTime, FORMAT_HHMM)) <= 0
//				&& GrDate.timestampToStr(targetStartTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(endTime, FORMAT_HHMM)) < 0) {
//			// 開始～終了時間の範囲内にターゲット時間がかさなればtrue
//			return true;
//		}
//		if (GrDate.timestampToStr(startTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetEndTime, FORMAT_HHMM)) < 0
//				&& GrDate.timestampToStr(targetEndTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(endTime, FORMAT_HHMM)) < 0) {
//			// 開始～終了時間の範囲内にターゲット時間がかさなればtrue
//			return true;
//		}
//		if (GrDate.timestampToStr(targetStartTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(startTime, FORMAT_HHMM)) <= 0
//				&& GrDate.timestampToStr(endTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetEndTime, FORMAT_HHMM)) < 0) {
//			// 開始～終了時間の範囲内にターゲット時間がかさなればtrue
//			return true;
//		} else if (GrDate.timestampToStr(targetStartTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(startTime, FORMAT_HHMM)) < 0
//				&& GrDate.timestampToStr(endTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetEndTime, FORMAT_HHMM)) == 0) {
//			return true;
//		}
//		return false;
//	}

//	/**
//	 * 予約時間が出勤時間帯であるか判定する
//	 * @param dto 店員休日時間DTO
//	 * @param targetStartTime 対象開始時間
//	 * @param targetEndTime 対象終了時間
//	 * @return true:出勤時間、false:出勤時間外
//	 */
//	private boolean isWorkTime(HaUserHolidayTimeDto dto, Timestamp targetStartTime, Timestamp targetEndTime) {
//		if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).equals(
//				GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM))) {
//			// 出勤時間と退勤時間が同一ならOK
//			return true;
//		}
//		if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetStartTime, FORMAT_HHMM)) <= 0
//				&& GrDate.timestampToStr(targetStartTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM)) <= 0) {
//			// 開始～終了時間の範囲内にターゲット時間がかさなればOK
//			if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetEndTime, FORMAT_HHMM)) <= 0
//					&& GrDate.timestampToStr(targetEndTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM)) <= 0) {
//				// 開始～終了時間の範囲内にターゲット時間がかさなればOK
//				return true;
//			}
//		}
//		return false;
//	}



	/** OMGカスタマイズ
	 * チェックボックス表示用に商品グループを取得する
	 * @param targetEndTime 対象終了時間
	 * @return List 商品グループ名リスト
	 */
	public List<SelectBoxDto> getGoodsGroupNameList(Integer companyCd, Integer officeCd) {
		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.getGoodsGroupList(companyCd, officeCd);

		// 戻り値
		List<SelectBoxDto> retList = new ArrayList<SelectBoxDto>();
		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			SelectBoxDto selectBoxDto = new SelectBoxDto();
			List<GoodsDto> goodsItems;
			// 商品一覧取得
			goodsItems = goodsLogic.getOptionGoodsList(gdsGrpDto.getCompanyCd(), gdsGrpDto.getGoodsGroup(), null, officeCd);

			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			else{
				selectBoxDto.setChecked(true);
				selectBoxDto.setNeme(gdsGrpDto.getGoodsGroupName());
				retList.add(selectBoxDto);
			}
		}
		return retList;
	}

	/**
	 * 選択されたサービスの総料金を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPrice(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		int totalValue = 0;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						totalValue += goodsLogic.getTaxOutPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}

	/**
	 * 選択されたサービスの総料金（未定含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPriceIncledeMitei(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvMiteiItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
		int totalValue = 0;
		if (rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
							// 税込価格を取得
							totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
						}
						// 店舗.LiveMembers商品価格表示区分が税抜のとき
						else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							totalValue += goodsLogic.getTaxOutPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
						}
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
					// 店舗.LiveMembers商品価格表示区分が税抜のとき
					else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						totalValue += goodsLogic.getTaxOutPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}

	/***
	 * @return 選択中の商品IDを取得する
	 */
	public List<String> getSelectedGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		List<String> GoodsIdList = new ArrayList<String>();
		// 選択されている商品IDを取得する
		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rGdsDto : rGdsItems){
				// 商品選択でチェック済
				if(rGdsDto.getGoodsCheck())
					GoodsIdList.add(rGdsDto.getGoodsId());
			}
		}
		return GoodsIdList;
	}


	/***
	 * @return 全ての商品IDを取得する
	 */
	@SuppressWarnings("static-access")
	public List<String> getAllGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		List<String> GoodsIdList = new ArrayList<String>();
		// 全ての商品IDを取得する
		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rGdsDto : rGdsItems){
				if(this.UNDECIDED_NAME.equals(rGdsDto.getGoodsName())){
					;
				}
				else{
					GoodsIdList.add(rGdsDto.getGoodsId());
				}
			}
		}
		return GoodsIdList;
	}



	/***
	 * @return 表示中の商品IDを取得する
	 */
	public List<String> getTaiouGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		List<String> GoodsIdList = new ArrayList<String>();

		// 表示中の通常の商品IDを取得する
		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rGdsDto : rGdsItems){
				GoodsIdList.add(rGdsDto.getGoodsId());
			}
		}
		return GoodsIdList;
	}

	/***
	 * 未使用コースチケット・回数券 リンク 表示・非表示判定
	 * @return
	 */
	public boolean isDispCourseTickets(Integer companyCd, String kyaKaiinNo) {
		int cnt = this.salesCourseTicketsDao.selectCntAvailableByKaiinNo( companyCd, kyaKaiinNo );
		return cnt > 0 ? true : false;
	}

	/**
	 * Unused monthly membership fee ticket/ticket link Display/non-display judgment
	 * 
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public boolean isDispMonthlyMembershipTickets(Integer companyCd, String kaiinNo, int psmAvailableReserveTerm) {
		int cnt = this.salesMonthlyMembershipFeePaymentDao.selectCntAvailableByKaiinNo(companyCd, kaiinNo, psmAvailableReserveTerm);
		return cnt > 0 ? true : false;
	}

	/**
	 * 顧客が所有する未使用コースチケットの取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsDtoListByKaiinNo(Integer companyCd, String kaiinNo) {

		return salesCourseTicketsDao.selectByKaiinNoNotUse(companyCd, kaiinNo);
	}

	/**
	 * 未使用コースチケット明細の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo) {

		return salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNoNotUse(companyCd, officeCd, termId, salesCourseTicketsNo);
	}

	/**
	 * 未使用コースチケット明細の取得(LMアプリ用)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoListApp(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo) {

		return salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNoNotUseApp(companyCd, officeCd, termId, salesCourseTicketsNo);
	}

//	/**
//	 * 予約時間が休憩／折衝・その他時間にてチェックし予約不可か判断する<br>
//	 * 日跨ぎの場合もあるため予約日に該当する<br>
//	 * ・当日のシフト<br>
//	 * ・前日のシフト<br>
//	 * のチェックでの時間のチェックを行う
//	 * @param companyCd 会社コード
//	 * @param officeCd
//	 * @param userId
//	 * @param date
//	 * @param startTime
//	 * @param endTime
//	 * @param workdayList 当日分の予約終了時刻
//	 * @param beforeDateWorkdayList 前日分の予約終了時刻
//	 * @return
//	 */
//	private boolean isNotImpossibleReserveTimeSpanForAttendanceItem( Integer companyCd,
//														            Integer officeCd,
//														            String userId,
//														            Timestamp date,
//														            Timestamp startTime,
//												            Timestamp endTime, HaUserHolidayTimeDto[] workdayList, HaUserHolidayTimeDto[] beforeDateWorkdayList) {
//
//
//		// 予約日「当日」のシフトでをチェックする
//		if ( !isNotImpossibleReserveTimeSpanForAttendanceItemInternal( date , startTime , endTime , workdayList) ) {
//			return false;
//		}
//
//		// 予約日「前日」分のシフトでチェックする
//		// （時間が翌日（24時以降）になる予約のため）
//		Timestamp beforeDate = GrDate.addDate(date, -1);
//
//		if ( !isNotImpossibleReserveTimeSpanForAttendanceItemInternal( beforeDate , startTime , endTime , beforeDateWorkdayList) ) {
//			return false;
//		}
//		return true;
//	}

//	/**
//	 * Internal
//	 * 店員休日時間レコードの休憩／折衝・その他時間から予約可能か判断する
//	 * @param companyCd 会社コード
//	 * @param officeCd オフィスコード
//	 * @param userId 販促ユーザID
//	 * @param date ベース日付
//	 * @param startTime 予約開始時刻
//	 * @param endTime 予約終了時刻
//	 * @return true:予約可能、false:予約不可能
//	 */
//	private boolean isNotImpossibleReserveTimeSpanForAttendanceItemInternal( Timestamp date,
//			                                                                 Timestamp startTime,
//			                                                                 Timestamp endTime ,
//			                                                                 HaUserHolidayTimeDto[] workdayList ) {
//		Calendar cal  = Calendar.getInstance();
//		cal.setTimeInMillis(date.getTime());
//
//		// 出勤レコードのチェック
//		for (HaUserHolidayTimeDto dto : workdayList) {
//			// 日付指定
//			if (dto.getHuhDayWeekFlg()) {
//				if( isDayReservationImpossible( dto , date , startTime , endTime ) ) {
//					return false;
//				}
//			} else { // 曜日でチェック
//				// 曜日が異なる場合は予約可能とする
//				if ( Integer.parseInt(dto.getHuhWeekCd()) != cal.get(Calendar.DAY_OF_WEEK) ) {
//					continue;
//				}
//				// 毎週
//				if (dto.getHuhEveryWeekFlg()) {
//					if( isReservationImpossibleAttendanceItem( dto , date , startTime , endTime) ) {
//						return false;
//					}
//				} else {
//					// 曜日指定でのチェック
//					if( isWeekReservationImpossible( dto , date , startTime , endTime ) ) {
//						return false;
//					}
//				}
//			}
//		}
//		return true;
//	}

//	/**
//	 * 日付単位有効かチェックする
//	 * ※予約不可時間のチェックは別関数で行っているため実施しない
//	 * @param srcDate
//	 * @param destDate
//	 * @return
//	 *    false : 予約可能
//	 *    true  : 予約不可
//	 */
//	private boolean isDayReservationImpossible( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime  ) {
//		// 特定日付の日付チェック
//		if( !isSameDay( dto.getHuhDay() , resevationDate ) ) {
//			return false;
//		}
//
//		// 休憩／折衝・その他時間をチェックする
//		if( isReservationImpossibleAttendanceItem( dto , resevationDate , startTime , endTime) ) {
//			return true;
//		}
//		return false;
//	}
//
//	/**
//	 * 曜日指定(週指定)でのシフトでの予約の可否をチェックする
//	 * @param dto
//	 * @param resevationDate
//	 * @param startTime
//	 * @param endTime
//	 * @return
//	 *   true  : 予約不可
//	 *   false : 予約可能
//	 */
//	private boolean isWeekReservationImpossible( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime  ) {
//		Calendar cal = Calendar.getInstance();
//		cal.setTimeInMillis(resevationDate.getTime());
//		if( ( isChackDayOfWeekInMonth( dto.getHuhFirstWeekFlg()  , cal , 1) ) ||
//		    ( isChackDayOfWeekInMonth( dto.getHuhSecondWeekFlg() , cal , 2) ) ||
//		    ( isChackDayOfWeekInMonth( dto.getHuhThirdWeekFlg()  , cal , 3) ) ||
//		    ( isChackDayOfWeekInMonth( dto.getHuhFourthWeekFlg() , cal , 4) ) ||
//		    ( isChackDayOfWeekInMonth( dto.getHuhFifthWeekFlg()  , cal , 5) ) ) {
//			if( isReservationImpossibleAttendanceItem( dto , resevationDate , startTime , endTime) ) {
//				return true;
//			}
//		}
//		return false;
//	}

//	/**
//	 *  勤怠管理用追加項目
//	 *  (休憩時間／折衝・その他)の時間にて予約可否をチェックする
//	 *  @return
//	 *    true : 予約不可 false：予約可
//	 */
//	private boolean isReservationImpossibleAttendanceItem( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime ) {
//		// 休憩時間をチェックする
//		if( isRestTimeScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
//			return true;
//		}
//		// 折衝・その他時間をチェックする
//		if( isOtherTimeScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
//			return true;
//		}
//		return false;
//	}

//	/**
//	 * 予約時間が休憩時間にかぶっているかチェックする
//	 * @param dto
//	 * @param resevationDate
//	 * @param targetStartTime
//	 * @param targetEndTime
//	 * @return
//	 */
//	private boolean isRestTimeScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {
//
//		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
//													dto.getHuhRestStartTime() ,
//													dto.getHuhRestStartTimeNextDayFlg() ,
//													dto.getHuhRestEndTime() ,
//													dto.getHuhRestEndTimeNextDayFlg() ,
//													targetStartTime , targetEndTime );
//	}
//
//	/**
//	 * 折衝・その他時間をチェックする
//	 * @param dto
//	 * @param resevationDate
//	 * @param targetStartTime
//	 * @param targetEndTime
//	 * @return
//	 */
//	private boolean isOtherTimeScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {
//		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
//													dto.getHuhOtherStartTime() ,
//													dto.getHuhOtherStartTimeNextDayFlg() ,
//													dto.getHuhOtherEndTime() ,
//													dto.getHuhOtherEndTimeNextDayFlg() ,
//													targetStartTime , targetEndTime );
//	}
//
//	/**
//	 * 同一日付かチェックする
//	 * @param srcDate
//	 * @param destDate
//	 * @return
//	 */
//	private boolean isSameDay( Timestamp srcDate , Timestamp destDate ) {
//		String srcDateStr  = GrDate.timestampToStr(srcDate, HmConst.FORMAT_YYYYMMDD);
//		String destDateStr =GrDate.timestampToStr(destDate, HmConst.FORMAT_YYYYMMDD);
//		return srcDateStr.equals(destDateStr);
//	}
//
//	/**
//	 * 週単位でチェックを行うか判断する
//	 * @param checkFlg
//	 * @param cal
//	 * @return
//	 *    true  : チェックする
//	 *    false : チェックしない
//	 */
//	private boolean isChackDayOfWeekInMonth( boolean checkFlg , Calendar cal , int weekIndex ) {
//		if( !checkFlg ) {
//			return false;
//		}
//		return ( cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == weekIndex );
//	}

//	/**
//	 * 入力値有効であるかチェックする
//	 * @param targetStartTime
//	 * @param targetEndTime
//	 * @return
//	 */
//	private boolean isTimeEnable( Timestamp targetStartTime , Timestamp targetEndTime ) {
//		if( null == targetStartTime || null == targetEndTime )  {
//			return false;
//		}
//		return true;
//	}

//	/**
//	 * 対象時間帯が範囲内で（部分的にでも）被っているか判定する
//	 * ( 日付拡張(日跨ぎ) 日付指定用 )
//	 * @param startTime
//	 * @param endTime
//	 * @param targetStartTime
//	 * @param targetEndTime
//	 * @return
//	 *    true  : 指定時間対象時間内である
//	 *    false : 指定時間対象時間外である
//	 */
//	private boolean isTimeScopeOverlapForNextDayByDay( Timestamp day ,
//													   Timestamp startTime, boolean isStartTimeNextDay ,
//												  	   Timestamp endTime  ,  boolean isEndTimeNextDay  ,
//												  	   Timestamp targetStartTime, Timestamp targetEndTime) {
//
//		// 対象時刻が入力されているか？
//		if( !isTimeEnable( startTime , endTime ) ) {
//			return false;
//		}
//
//		Timestamp checkStartTime = combineNextDayTime( day , startTime , isStartTimeNextDay);
//		Timestamp checkEndTime   = combineNextDayTime( day , endTime   , isEndTimeNextDay );
//
//    	String sStartTime = GrDate.timestampToStr(checkStartTime, FORMAT_YYYYMMDDHHMM);
//    	String sEndTime = GrDate.timestampToStr(checkEndTime, FORMAT_YYYYMMDDHHMM);
//    	String sTargetStartTime = GrDate.timestampToStr(targetStartTime, FORMAT_YYYYMMDDHHMM);
//    	String sTargetEndTime = GrDate.timestampToStr(targetEndTime, FORMAT_YYYYMMDDHHMM);
//
//    	// 開始時間がターゲット開始時間内
//    	if (sStartTime.compareTo(sTargetEndTime) < 0) {
//    		// 終了時間がターゲット終了時間内
//    		if(sEndTime.compareTo(sTargetStartTime) > 0) {
//    			return true;
//    		}
//    	}
//		return false;
//	}

//	/**
//	 * 対象日付、指定時間、翌日フラグからTimestampを生成する
//	 * @param date
//	 * @param time
//	 * @param isNextDay
//	 * @return
//	 */
//	private Timestamp combineNextDayTime( Timestamp date , Timestamp time , boolean isNextDay ) {
//		Timestamp dateTime  = GrDate.combineDateTime(date, time, "SECOND");
//		if( isNextDay ) {
//			return GrDate.addDate(dateTime, 1); //1日追加日付を返す
//		} else {
//			return dateTime;
//		}
//	}

//	/**
//	 * 勤怠管理が有効か判断する
//	 * @param companyCd
//	 * @return
//	 */
//	protected boolean isHaUserAttendanceEnable( int companyCd ) {
//		KounyuServiceDto dto = this.kounyuServiceDao.selectById(companyCd, HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
//		return ( dto != null);
//	}

	/* Add start n.shinki 予約の排他制御の修正 */
	/**
	 * 予約可能数の取得
	 * @return
	 */
	public Integer getReservationPossibleCount(){

		return this.rsvPossibleCount;
	}
	/**
	 * 予約可能か否かの判定処理
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 *
	 */
	public boolean isReservationOK(Integer companyCd, Integer officeCd, String kaiinNo){

		//予約可能数設定テーブルから該当店舗の予約可能数を取得する
		ReservationPossibleCountDto dto = reservationPossibleCountDao.selectById(companyCd,officeCd);

		//レコードが存在しない場合は無制限。trueを返却
		if (dto==null){
			return true;
		}

		this.rsvPossibleCount = dto.getPossibleCount();
		if (this.rsvPossibleCount == 0){
			return true;
		}

		//予約テーブル(reservation)を対象ユーザー且つ会計済みフラグが未会計で
		//且つ検索日(検索日も含む)以降の予約の件数を取得する。
		Integer count = reservationDao.selectCountReservation(companyCd, officeCd, kaiinNo, GrDate.getSysDateTimeStr("yyyyMMdd HHmmss"));

		//予約可能数より小さい場合はtrue
		if (count < this.rsvPossibleCount){
			return true;
		} else {
		//そうでない場合はfalse
			return false;
		}
	}
	/* Add end n.shinki 予約の排他制御の修正 */


	/**
	 * 選択された商品のリスト（未定含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListIncludeMitei(List<RsvGoodsGroupDto> rsvMiteiItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		if (rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemList.add(reservationDetailsDto);					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);				}
			}
		}

		return serviceItemList;
	}

	/**
	 * 選択された商品のリスト（コースチケット含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListIncludeCourseTickets(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems, List<RsvGoodsGroupDto> rsvCourseTicketItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);				}
			}
		}

		return serviceItemList;
	}
	
	/**
	 * Get a list of selected products (including sales monthly membership fee payment).
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListIncludeMonthlyMembershipFeePayment(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems, List<RsvGoodsGroupDto> rsvMonthlyMembershipFeePaymentItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMonthlyMembershipFeePaymentItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}

	/**
	 * 指名無しでの予約で
	 * 作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
	 *
	 * @param companyCd						会社コード
	 * @param officeCd							店舗コード
	 * @param reservationDate					予約年月日
	 * @param calCdtStTime						営業開始時間
	 * @param calCdtEdTime						営業終了時間
	 * @param reservMarginValue				予約マージン数
	 * @param reservMinuteValue				予約時間単位(単位は分)
	 * @param totalWorkTime					サービス作業時間
	 * @param totalWorkTimeMonthlyMembership	サービス作業時間
	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
	 * @param seatCount						店舗座席数
	 * @param goodsIdList						選択商品リスト（利用コースチケットリストも含む）
	 * @param rsvDtoList						当日の全予約
	 * @param rsvTimeList						予約枠
	 * @param tmLastReserveTime
	 * @param notNominateCapacity				指名なしの対応可能人数
	 * @throws ParseException
	 *
	 */
	protected void hansokuUserReservationMap(Integer companyCd, Integer officeCd, Timestamp reservationDate
			,Calendar calCdtStTime, Calendar calCdtEdTime, int reservMarginValue, int reservMinuteValue
			,Calendar totalWorkTime, int psmReservationImpossibleOnTime, int seatCount, List<String> goodsIdList
			,List<ReservationDto> rsvDtoList, List<ReservationTimeDto> rsvTimeList,Timestamp tmLastReserveTime
			,int notNominateCapacity) throws ParseException {

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);

		//スタッフごとに予約枠のリストを作る
		HashMap<HansokuUserDto, List<ReservationTimeDto>> reservationMap = new HashMap<HansokuUserDto, List<ReservationTimeDto>>();
		List<ReservationTimeDto> reservationTimeDtoList = null;
		ReservationTimeDto reservationTimeDto = null;
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

			reservationTimeDtoList = getJudgeResrvTimeList(companyCd, officeCd, hansokuUserDto, reservationDate, calCdtStTime, calCdtEdTime,
														reservMarginValue, reservMinuteValue, totalWorkTime,
														psmReservationImpossibleOnTime, seatCount, rsvDtoList, tmLastReserveTime, notNominateCapacity, false, goodsIdList);

			reservationMap.put(hansokuUserDto, reservationTimeDtoList);
		}

		//スタッフの予約枠ごとにスタッフが担当する予約数を入れる
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
			for(ReservationDto rsvDto : rsvDtoList) {

				if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
					continue;
				}
				// 予約毎チェック処理
				Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
				Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());

				for (ReservationTimeDto rsvTimeTbl : reservationTimeDtoList) {
					// 予約タイムリストのチェック
					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
					Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
					if(
							(calStart.equals(calRsvStTime) ||
							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
							(calEnd.equals(calRsvEdTime)))) {
						rsvTimeTbl.addSameTimeStaffCnt();	// 担当スタッフ予約数加算

					}
				}
			}
		}

		//作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
		ReservationTimeDto rsvTimeTbl = null;
		Timestamp endTime = null;
		for(int i=0; i < rsvTimeList.size(); i++) {
			rsvTimeTbl = rsvTimeList.get(i);

			if (!rsvTimeTbl.isReservation()) {
				continue;
			}
			//対応できるスタッフがいないフラグ
			boolean ReserveNGFlg = true;
			//スタッフごとに予約枠の開始時間から作業終了までの時間帯で予約可否を確認
			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

				reservationTimeDtoList = reservationMap.get(hansokuUserDto);
				//スタッフが休日ならば対象外
				if (reservationTimeDtoList == null || reservationTimeDtoList.size() != rsvTimeList.size()) {
					continue;
				}
				//作業終了時間
				if(totalWorkTime != null) {
					endTime = reservationTimeDtoList.get(i).getStartTime();
					endTime = GrDate.addHourTimestamp(endTime, totalWorkTime.get(Calendar.HOUR_OF_DAY));
					endTime = GrDate.addMinuteTimestamp(endTime, totalWorkTime.get(Calendar.MINUTE));
				} 
				
				boolean userNGFlg = false;
				for (int n = i; n < reservationTimeDtoList.size(); n++) {
					reservationTimeDto = reservationTimeDtoList.get(n);
					//「予約可能」以外なら終了
					if (n == i && !ReservationTimeDto.ReservStatus.OK.equals(reservationTimeDto.getReservStatus())) {
						userNGFlg = true;
						break;
					}
					//作業時間終了まで
					if (GrDate.checkTime(reservationTimeDto.getEndTime(), endTime)) {
						break;
					}
					if (hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0) {
						//WEB予約可能人数分入っていれば終了
						if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacityWeb()) {
							userNGFlg = true;
							break;
						}
					} else {
						//予約が対応可能人数分入っていれば終了
						if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacity()) {
							userNGFlg = true;
							break;
						}
					}
				}
				//対応できるスタッフが入れば終了
				if (!userNGFlg) {
					ReserveNGFlg = false;
					break;
				}
			}
			//誰も対応できない
			if (ReserveNGFlg) {
				rsvTimeTbl.setReservStatusNgOverLimitAll();
			}
		}
	}

	/**
	 * 対応不可能商品のチェック
	 * チケット#2258の対応
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @param totalWorkTime
	 * @param totalWorkTimeMonthlyMembership
	 * @param goodsIdList
	 * @param rsvTimeList
	 * @throws ParseException
	 */
	public void checkNoHandleGoods(Integer companyCd, Integer officeCd, Timestamp reservationDate
			,Calendar calCdtStTime, Calendar calCdtEdTime
			,Calendar totalWorkTime, List<String> goodsIdList
			,List<ReservationTimeDto> rsvTimeList
			) throws ParseException {

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
		if (hansokuUserDtoList != null && hansokuUserDtoList.size() > 0) {

			//店舗内の全スタッフIDリスト
			List<String> userIdList = new ArrayList<String>();
			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
				userIdList.add(hansokuUserDto.getHaUserId());
			}

			//今回予約内の対応不可能商品IDリスト
			List<String> noHandleGoodsIdList = null;
			if (userIdList != null && goodsIdList != null && userIdList.size() > 0 && goodsIdList.size() > 0) {
				noHandleGoodsIdList = this.haUserNotGoodsDao.selectNoHandleGoodsIdList(companyCd, userIdList, goodsIdList);
			}
			if (noHandleGoodsIdList != null && noHandleGoodsIdList.size() > 0) {

				//今回予約内の対応不可能商品を予約している他の予約
				List<ReservationDto> noHandleReservationDtoList = this.reservationDao.selectReservationByGoodsId(companyCd, officeCd,
						GrDate.timestampToStr(reservationDate, "yyyyMMdd"), noHandleGoodsIdList);
				if (noHandleReservationDtoList != null && noHandleReservationDtoList.size() > 0) {

					//対応不可商品を対応できるスタッフの対応可能人数の合計
					Integer sumReservationCapacity = this.hansokuUserDao.selectSumReservationCapacity(companyCd, officeCd, noHandleGoodsIdList, userIdList);

					//全時間対象
					for (ReservationTimeDto rsvTime : rsvTimeList) {
						if(rsvTime.getReservStatus().equals(ReservStatus.OK)) {
							Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTime.getStartTime());
							//Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTime.getEndTime());
							Timestamp rsvTime_end = null;
							Calendar calEnd = null;
							if(totalWorkTime != null) {
								rsvTime_end = GrDate.addHourTimestamp(rsvTime.getStartTime(), totalWorkTime.get(Calendar.HOUR_OF_DAY));
								rsvTime_end = GrDate.addMinuteTimestamp(rsvTime_end, totalWorkTime.get(Calendar.MINUTE));
								calEnd = GrDate.cnvTimestamp2Calendar(rsvTime_end);
							}

							//他の予約数
							int noHandleReservationCnt = 0;
							for (ReservationDto reservationDto : noHandleReservationDtoList) {

								//予約時間
								Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(reservationDto.getReservationStartTime());
								Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(reservationDto.getReservationEndTime());

								//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
								//(判定開始時刻 = 予約開始時刻 OR
								//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
								//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
								//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
								//(判定終了時刻 = 予約終了時刻))
								//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
								if((rsvTime.isReservation() || rsvTime.isOverTime() || rsvTime.isTimeStaff()) &&
										(calStart.equals(calRsvStTime) ||
										(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
										(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
										(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
										(calEnd.equals(calRsvEdTime)))) {

									noHandleReservationCnt++;
								}
							}

							//登録済みの予約数 >= 対応可能人数合計ならば、予約不可
							if (noHandleReservationCnt >= sumReservationCapacity) {
								rsvTime.setReservStatusNgOverLimitAll();
							}
						}
					}
				}
			}
		}

	}

	/**
	 * 指定された日付の営業時間を5分間隔で予約可能判定し予約タイムリストを返す
	 *
	 * @param companyCd						会社コード
	 * @param officeCd							店舗コード
	 * @param hansokuUserDto					販売促進ユーザDto
	 * @param reservationDate					予約年月日
	 * @param calStTime						営業開始時間
	 * @param calEdTime						営業終了時間
	 * @param reservMarginValue				予約マージン数
	 * @param reservMinuteValue				予約時間単位(単位は分)
	 * @param totalWorkTime					サービス作業時間
	 * @param totalWorkTimeMonthlyMembership	サービス作業時間
	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
	 * @param seatCount						店舗座席数
	 * @param rsvDtoList						当日の全予約
	 * @param tmLastReserveTime				最終予約可能時間
	 * @param notNominateCapacity				指名なしの対応可能人数
	 * @param allStaffCapacityCheck			trueのとき、対象時間帯の予約数と全スタッフの対応可能人数の比較チェックをする(#3861)。
	 * 											hansokuUserReservationMap()から呼ばれた場合はfalse。
	 * @param goodsIdList						選択商品リスト（利用コースチケットリストも含む）
	 *
	 * @return List							予約可否判定結果を含む予約Dto(ReservationDto)リスト
	 * @throws ParseException
	 */
	protected List<ReservationTimeDto> getJudgeResrvTimeList(Integer companyCd, Integer officeCd, HansokuUserDto hansokuUserDto, Timestamp reservationDate,
			Calendar calCdtStTime, Calendar calCdtEdTime, int reservMarginValue, int reservMinuteValue,
			Calendar totalWorkTime, int psmReservationImpossibleOnTime, int seatCount, List<ReservationDto> rsvDtoList
			, Timestamp tmLastReserveTime, int notNominateCapacity, boolean allStaffCapacityCheck, List<String> goodsIdList) throws ParseException {

		// 休日判定 お店の休業日
		if(isHoliday(companyCd, officeCd, reservationDate)) {
			// 休業日 データ設定
			return getHolidayData(reservationDate, false, reservMinuteValue);
		}
		// 休日判定 担当スタッフの休み
		if(null != hansokuUserDto && isStaffHoliday(companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate)) {
			// 担当スタッフ 休日データ設定
			return getHolidayData(reservationDate, true, reservMinuteValue);
		}

		List<HaUserHelpDto> lstOtherHelpUser = new ArrayList<HaUserHelpDto>();
		List<HaUserHelpDto> lstHelpUser = new ArrayList<HaUserHelpDto>();
		int nExistOffice = 0;
		if (hansokuUserDto != null) {
			// 他店舗ヘルプ状況を取得する
			lstOtherHelpUser = this.haUserHelpDao.selectListByOtherOfficeHelp(
					companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
			// 自店舗ヘルプ担当者を取得する
			lstHelpUser = this.haUserHelpDao.selectListByHelpUser(
					companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
			// 他店舗所属はヘルプユーザとみなす
			nExistOffice = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, hansokuUserDto.getHaUserId());
		}
		boolean isHelpUser = nExistOffice == 0 ? true:false;

		Calendar workTime = (Calendar)calCdtEdTime.clone();				// 営業終了時刻までにサービスを完了させるための作業開始時刻
		if (totalWorkTime != null) {
			workTime.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
			workTime.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
			workTime.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
		}

		Timestamp currentTs = GrDate.getSysTimestamp();
		boolean todayFlag = reservationDate.equals(GrDate.rdownTimestamp(currentTs, "HOUR"));
		Calendar currentTime = GrDate.cnvTimestamp2Calendar(currentTs);
		Calendar rioTime = (Calendar)currentTime.clone();
		rioTime.add(Calendar.HOUR, psmReservationImpossibleOnTime);

		 // 一番早い営業開始時刻
		Calendar startTime = GrDate.cnvTimestampTime2Calendar(reservationDate, this.fastOpenTime);
		 // 一番遅い営業終了時刻 (翌日を考慮)
		Calendar endTime= GrDate.cnvTimestampTime2Calendar(reservationDate, this.lateCloseTime);
		// 終了時刻が開始時刻より前の場合は翌日にする
		if (true == this.nextDayCloseFlag)
			endTime.add(Calendar.DATE, 1);

		// 予約受付開始時間の調整(分を予約時間単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
		if(0 < (stMm % reservMinuteValue)) {
			diffMm += reservMinuteValue;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();

		// 当日分の出勤レコード
		HaUserHolidayTimeDto[] workdayList = null;
		// 前日分の出勤レコード
		HaUserHolidayTimeDto[] beforeDateWorkdayList = null;

		//勤怠管理が有効か判断
		boolean haUserAttendanceEnable = this.haUserHolidayLogic.isHaUserAttendanceEnable(companyCd);

		if (hansokuUserDto != null) {

			// 予約日「当日」分のシフト
			Date dtDate = null;
			try {
				dtDate = GrDate.timestampToDate(reservationDate);
			} catch(ParseException e) {}

			workdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);

			// 予約日「前日」分のシフト
			// （時間が翌日（24時以降）になる予約のため）
			Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
			try {
				dtDate = GrDate.timestampToDate(beforeDate);
			} catch(ParseException e) {}

			beforeDateWorkdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);
		}

		//担当者自動振り分けフラグ取得
		boolean autoStaffAssignFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(companyCd, officeCd);
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		//１営業日分の予約タイムリストを作成する
		while( startTime.before(endTime) ) {
			ReservationTimeDto timeTable = new ReservationTimeDto();

			timeTable.setDate(reservationDate);
			timeTable.setStartTime(new Timestamp(startTime.getTimeInMillis()));

			// 予約可能判定フラグ設定
			if(todayFlag && startTime.before(currentTime)) {
				timeTable.setReservStatusNgPassed();	// 過去の時刻は予約不可能
			}

			// 営業開始時間外
			else if(startTime.before(calCdtStTime)) {
				timeTable.setReservStatusNgBefore();
			}

			// 営業終了時間外
			else if(startTime.equals(calCdtEdTime) || startTime.after(calCdtEdTime)) {
				timeTable.setReservStatusNgAfter();
			}
			else if (hansokuUserDto != null) {

				// 予約終了時刻
				Calendar rsvEndTime = (Calendar)startTime.clone();
				if(totalWorkTime != null) {
					rsvEndTime.add(Calendar.HOUR_OF_DAY, totalWorkTime.get(Calendar.HOUR_OF_DAY));
					rsvEndTime.add(Calendar.MINUTE,  totalWorkTime.get(Calendar.MINUTE));
					rsvEndTime.add(Calendar.SECOND,  totalWorkTime.get(Calendar.SECOND));
				}
				
				Timestamp tmStart = new Timestamp(startTime.getTimeInMillis());
				Timestamp tmEnd = new Timestamp(rsvEndTime.getTimeInMillis());

				if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
						companyCd,
						officeCd,
						hansokuUserDto.getHaUserId(),
						reservationDate,
						tmStart,
						tmEnd, workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {
//					//	担当者の予約不可時間に該当する場合
//					//	timeTable.setReservStatusNotTimeStaff();
//					//	既に予約が入ってる場合に担当者の予約不可時間に該当すると予約がカウントされなくなる
//					//	※一番最後に作業時間を加味した勤務時間外を不可時間に戻す
//					if (rsvDtoList != null && getMatchTantouIdCount(hansokuUserDto.getHaUserId(), rsvDtoList) > 0) {
//						Calendar calStart = GrDate.cnvTimestamp2Calendar(timeTable.getStartTime());
//						Calendar calEnd = GrDate.cnvTimestamp2Calendar(timeTable.getStartTime());
//						calEnd.add(Calendar.MINUTE, 5);
//						for (ReservationDto rsvDto : rsvDtoList) {
//							if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
//								continue;
//							}
//							Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
//							calStaffStTime.add(Calendar.MINUTE, 5);
//							Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());
//							calStaffEdTime.add(Calendar.MINUTE, -5);
//							if (calEnd.before(calStaffStTime) || calStart.after(calStaffEdTime)) {
//								timeTable.setReservStatusNotTimeStaff();
//							}
//						}
//					} else {
						timeTable.setReservStatusNotTimeStaff();
//					}
				} else {

					//担当者が他店へヘルプ中、またはヘルプユーザで予約不可
					if (!this.haUserHolidayLogic.helpStaffCheck(lstOtherHelpUser, tmStart, tmEnd, isHelpUser, lstHelpUser, reservationDate)) {
						timeTable.setReservStatusNotTimeStaff();
					}
				}

			}

			if(timeTable.getReservStatus().equals(ReservStatus.OK)) {
				// 作業開始時刻チェック(営業時間内に作業が終了するか)
				if(timeTable.isReservation() && startTime.after(workTime)) {
					timeTable.setReservStatusNgOverTime();	//営業時間内に作業が終了しないため予約不可能
				}// オンタイムから予約不可時間
				else if(todayFlag && startTime.before(rioTime)) {
					timeTable.setReservStatusNgImpossibleOnTime();
				}
			}

//			startTime.add(Calendar.MINUTE, reservMinuteValue);	// 予約時間単位加算
			startTime.add(Calendar.MINUTE, 5);	// 5分加算

			// 営業終了時刻は超えるかチェック
			if(startTime.after(endTime)) {
				timeTable.setEndTime(new Timestamp(endTime.getTimeInMillis()));	// 営業終了時刻が終了時刻
			} else {
				timeTable.setEndTime(new Timestamp(startTime.getTimeInMillis()));
			}

			rsvTimeList.add(timeTable);
		}	// End of for

		// 値が0の場合は座席数指定なしと見なす(座席数による制限なし)
		if(reservMarginValue < seatCount) {
			seatCount -= reservMarginValue;	// マージン数を減算
		}

		// バグ・障害 #3861 対応
		// 全スタッフの対応可能人数を算出。ただし、当日お休みのスタッフは除外
		List<HansokuUserDto> hansokuUserList = null;
//		Integer attendanceStaff = 0;
		List<String> lmStaff = new ArrayList<String>();
		if (allStaffCapacityCheck) {

			//当日対応可能スタッフ
			//スタッフ取得の条件に対応可能商品を含めない（全予約と商品対応可能スタッフの対応可能人数を比較していたため、空きがあるのに予約が取れない）
			//doc\3.詳細設計\LiveMembers\スタッフ取得の条件に対応可能商品を含めない.xlsx
			//指名無しの場合は商品対応できるスタッフが居るか確認
			if (hansokuUserDto == null) {

				hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);
				if (hansokuUserList == null || hansokuUserList.size() == 0) {
					hansokuUserList = new ArrayList<HansokuUserDto>();
				} else {
					hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
				}
			} else {
				hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
			}

			if (hansokuUserList != null) {

				for(HansokuUserDto haUserDto : hansokuUserList) {

					// 店員の予約不可チェックフラグ
					haUserDto.setNotImpossibleReserveDay(this.haUserHolidayLogic.isNotImpossibleReserveDate(
							companyCd,
							officeCd,
							haUserDto.getHaUserId(),
							reservationDate));

					Date dtDate = null;
					try {
						dtDate = GrDate.timestampToDate(reservationDate);
					} catch(ParseException e) {}

					// 予約日「当日」分のシフト
					haUserDto.setWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

					// 予約日「前日」分のシフトでチェックする
					// （時間が翌日（24時以降）になる予約のため）
					Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
					try {
						dtDate = GrDate.timestampToDate(beforeDate);
					} catch(ParseException e) {}

					// 前日分の出勤レコード
					haUserDto.setBeforeDateWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

					// 他店舗ヘルプ状況を取得する
					haUserDto.setLstOtherHelpUser(this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

					// 自店舗ヘルプ担当者を取得する
					haUserDto.setLstHelpUser(this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

					// 他店舗所属はヘルプユーザとみなす
					int eo = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserDto.getHaUserId());
					haUserDto.setHelpUser(eo == 0 ? true:false);

//					// WEB予約可能な出勤スタッフを数える
//					Integer reservationCapacity = 0;
//					if(haUserDto.getReservationCapacityWeb() != null) {
//						reservationCapacity = haUserDto.getReservationCapacityWeb();
//					}else if(haUserDto.getReservationCapacity() != null) {
//						reservationCapacity = haUserDto.getReservationCapacity();
//					}
//					if (haUserDto.isNotImpossibleReserveDay() && reservationCapacity > 0) {
//						attendanceStaff++;
//					}
				}

				int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
				int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
				int attendanceStaff = 0;	// 出勤スタッフ数

				for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

					allStaffCapacity = 0;
					resrvCapacity = 0;
					attendanceStaff = 0;
					for(HansokuUserDto haUserDto : hansokuUserList) {
						// 店員の予約不可チェック
						if (haUserDto.isNotImpossibleReserveDay()) {

							if ((haUserDto.getReservationCapacity() > 0 && haUserDto.getReservationCapacityWeb() == null)
									|| haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
								lmStaff.add(haUserDto.getHaUserId());
							}

							if (this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
									companyCd, officeCd, haUserDto.getHaUserId(), reservationDate,
									rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
									haUserDto.getWorkdayList(), haUserDto.getBeforeDateWorkdayList(), haUserAttendanceEnable) &&
									this.haUserHolidayLogic.helpStaffCheck(haUserDto.getLstOtherHelpUser(),
											rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
											haUserDto.isHelpUser(), haUserDto.getLstHelpUser(), reservationDate)) {

								Integer tmpCapacity = 0;
								if (haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
									tmpCapacity = haUserDto.getReservationCapacityWeb();
								} else {
									tmpCapacity = haUserDto.getReservationCapacity();
								}
								if(null != tmpCapacity && 0 < tmpCapacity) {
									resrvCapacity += tmpCapacity;	// スタッフ 指名なし用
									//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
									if (!(haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0)) {
										tmpCapacity -= reservMarginValue;	// 予約マージン数を減算
									}
									if(1 > tmpCapacity) {
										tmpCapacity = 1;	// マージン減算で0以下の場合は1とする
									}
									allStaffCapacity += tmpCapacity;

									//出勤スタッフ数インクリメント
									attendanceStaff++;
								}
								// 担当者休日の場合は除外
							}
						}

					}

					rsvTimeTbl.setAllStaffCapacity(allStaffCapacity);
					rsvTimeTbl.setResrvCapacity(resrvCapacity);
					rsvTimeTbl.setAttendanceStaff(attendanceStaff);
				}
				hansokuUserList.clear();
				hansokuUserList = null;

			}
		}

		int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
		int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数

		// 予約数カウント および 予約可否判定処理
		for(ReservationDto rsvDto : rsvDtoList) {

			// 予約スタッフ毎チェック処理
			Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
			Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				allStaffCapacity = rsvTimeTbl.getAllStaffCapacity();
				resrvCapacity = rsvTimeTbl.getResrvCapacity();

				if(null != hansokuUserDto) {
					// 指名されたスタッフの対応可能人数
					//指名された場合は全体の予約に対して対応可能人数でチェックするので、ここではWEB予約可能人数をセットしない
					resrvCapacity = hansokuUserDto.getReservationCapacity();
				} else {
					// 指名なしの対応可能人数
					if(resrvCapacity > notNominateCapacity && !(notNominateCapacity == 0 && autoStaffAssignFlg))
						resrvCapacity = notNominateCapacity;	// 全スタッフの対応人数が指名無し枠数以上の場合（未設定枠数が0かつ担当者自動振分オンの場合は未設定枠数を使用しない）

					// 受付可能数の基準が席数でなく出勤スタッフ数に指定されてる場合
					if (hmCommonLogic.isStandardValueNotNominateCapcityStaffCached(companyCd)) {
						allStaffCapacity = rsvTimeTbl.getAttendanceStaff();
					}
				}
				if(1 > resrvCapacity) {
					// 対応可能人数が1未満の場合は予約不可
					allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
					resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
				} else {

					//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
					if (!(hansokuUserDto != null &&  hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
						resrvCapacity -= reservMarginValue;	// 予約マージン数を減算
					}

					if(1 > resrvCapacity) {
						resrvCapacity = 1;	// マージン減算で0以下の場合は1とする
					}
				}

				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				//予約数と座席数のチェック
				//予約のリスト(rsvDtoList)は複数担当分のリストなので
				//メイン担当の予約だけチェックする（指名無しも）
				if (rsvDto.isMainReservationFlg()) {

					//予約時間
					Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
					Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());

					//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
					//(判定開始時刻 = 予約開始時刻 OR
					//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
					//(判定終了時刻 = 予約終了時刻))
					//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
					if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) &&
							(calStart.equals(calRsvStTime) ||
							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
							(calEnd.equals(calRsvEdTime)))) {

						// 予約数加算
						rsvTimeTbl.addAllCount();

						//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
						if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {

							if(0 < seatCount && seatCount <= rsvTimeTbl.getAllCount()) {
								// 座席数オーバー
								rsvTimeTbl.setReservStatusNgOverSeat();	// 店舗 座席数超過
							}
						}
					}
				}

				//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
				//(判定開始時刻 = 予約開始時刻 OR
				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
				//(判定終了時刻 = 予約終了時刻))
				//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
				if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) &&
						(calStart.equals(calStaffStTime) ||
						(calStart.before(calStaffStTime) && calEnd.after(calStaffStTime)) ||
						(calStart.after(calStaffStTime) && calEnd.before(calStaffEdTime)) ||
						(calStart.after(calStaffStTime) && calStart.before(calStaffEdTime) && calEnd.after(calStaffEdTime)) ||
						(calEnd.equals(calStaffEdTime)))) {

					rsvTimeTbl.addAllStaffCount();	// 全スタッフ予約数加算

					if (rsvDto.getTantouId() == null || lmStaff.contains(rsvDto.getTantouId())) {
						rsvTimeTbl.addLmStaffCount();	// LiveMembers予約可能スタッフ予約数
					}

					if(null == hansokuUserDto) {
						if(null == rsvDto.getTantouId())
							rsvTimeTbl.addStaffCount();	// 担当スタッフ(指名なし)予約数加算
					} else if(hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
						rsvTimeTbl.addStaffCount();	// 担当スタッフ予約数加算

						//WEB予約もしくはイーサロンの場合（WEB予約に分別せず全予約数で可否判断）
						if (rsvDto.isWebRegFlg() || hmCommonLogic.isCustomizeESALONCached(companyCd)) {
							rsvTimeTbl.addStaffCountWeb();	// 担当スタッフ予約数（WEB予約件数の確認用）加算
						}
					}

					//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
					if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {
						if(resrvCapacity <= rsvTimeTbl.getStaffCount()) {
							// 対応可能人数制限オーバー
							if(null == hansokuUserDto)
								rsvTimeTbl.setReservStatusNgOverLimit();	// スタッフ未定 予約数超過
							else
								rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ 予約数超過

						} else if (hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0 && hansokuUserDto.getReservationCapacityWeb() <= rsvTimeTbl.getStaffCountWeb()) {
							//WEB予約可能人数を超えた
							rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ WEB予約数超過

						} else if(allStaffCapacityCheck && allStaffCapacity <= rsvTimeTbl.getLmStaffCount()) {

							//WEB予約可能人数が設定されていれば、全スタッフの対応可能人数（マージ引いた分）を超えていても予約可
							if (!(hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
								// 指名なしを含む全予約数が全スタッフ対応可能人数を越えた
								rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
							}
						}
					}
				}
				if(calStart.after(calStaffEdTime)) {
					break;	// 次の予約チェックへ
				}
			}	// End of for 予約タイムリスト
		}	// End of for 予約毎のチェック

		//指名あり 予約が埋まっているのに予約が入った(#2183)
		//時間ごとに予約スタッフ数合計と対応可能人数合計のチェック
		if (allStaffCapacityCheck && hansokuUserDto != null ) {
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				if (rsvTimeTbl.isReservation() && rsvTimeTbl.getAllStaffCapacity() <= rsvTimeTbl.getLmStaffCount()) {
					rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
				}
			}
		}

		// サービスに要する時間内の予約数チェック
		// 作業時間内に対応可能人数や座席数を超える時間帯が存在する場合は予約不可能とする
		Calendar workStart = null;
		for(int i=0; i < rsvTimeList.size(); i++) {
			ReservationTimeDto rsvTimeTbl = rsvTimeList.get(i);
			if(true != rsvTimeTbl.isReservation()) {
				// 予約不可能
				if(rsvTimeTbl.isReservationCheck()) {
					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
					// 予約NGとすべき開始時刻
					workStart = (Calendar)calStart.clone();
					if (totalWorkTime != null) {
						workStart.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
						workStart.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
						workStart.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
					}
					for(int j = 0; j < i; j++) {
						ReservationTimeDto tmpTimeTable = rsvTimeList.get(j);
						if(tmpTimeTable.isReservation()) {
							Calendar tmpStart = GrDate.cnvTimestamp2Calendar(tmpTimeTable.getStartTime());
							if(workStart.before(tmpStart)) {
								tmpTimeTable.setReservStatus(rsvTimeTbl.getReservStatus());	// 同じ予約状態を設定する
							}
						}
					}
				}
			}
		}	// End of for

		// 作業時間を加味した勤務時間外を不可時間に戻す
		Calendar staffworkStCal = null;
		Calendar staffworkEdCal = null;
		int workTimeGap = 0;
		if (totalWorkTime != null) {
    		workTimeGap = (totalWorkTime.get(Calendar.HOUR_OF_DAY) * 60 + totalWorkTime.get(Calendar.MINUTE)) * -1;
    		if (workdayList != null) {
    			for (HaUserHolidayTimeDto dto : workdayList) {
    				if (dto.getHuhDay().equals(reservationDate)) {
    					staffworkStCal = GrDate.cnvTimestamp2Calendar(GrDate.combineDateTime(reservationDate, dto.getHuhWorkStartTime(), "SECOND"));
    					staffworkEdCal = GrDate.cnvTimestamp2Calendar(GrDate.combineDateTime(reservationDate, dto.getHuhWorkEndTime(), "SECOND"));
    					break;
    				}
    			}
    		}
		}
		
		if (staffworkStCal != null && staffworkEdCal != null) {
			staffworkEdCal.add(Calendar.MINUTE, workTimeGap);
			for (ReservationTimeDto rsvTime : rsvTimeList) {
				if (GrDate.calendarToTimestamp(staffworkEdCal).before(rsvTime.getStartTime())) {
					rsvTime.setReservStatusNotTimeStaff();
				} else if (hansokuUserDto != null) {
				//予約不可時間に既存予約が入っていた場合に再度チェックが必要なため。
					if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
							companyCd,
							officeCd,
							hansokuUserDto.getHaUserId(),
							reservationDate,
							rsvTime.getStartTime(), rsvTime.getEndTime(), workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {

						rsvTime.setReservStatusNotTimeStaff();
					}
				}
			}
		}

		//最終予約可能時間を超えている場合は予約不可
		if (null != tmLastReserveTime) {
			//最終予約可能時間
			int lastHHmm = Integer.parseInt(GrDate.timestampToStr(tmLastReserveTime, "HHmm"));
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				//予約開始時間
				int startHHmm = Integer.parseInt(GrDate.timestampToStr(rsvTimeTbl.getStartTime(), "HHmm"));
				if (lastHHmm < startHHmm) {
					rsvTimeTbl.setReservStatusNgPassed();	// 予約不可
				}
			}
		}

		//5分単位で判定したのを単位時間にまとめる。
		List<ReservationTimeDto> rsvTimeList2 = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rsvTimeDto2 = null;
		for (ReservationTimeDto rsvTimeDto : rsvTimeList) {
			Calendar calSt = GrDate.cnvTimestamp2Calendar(rsvTimeDto.getStartTime());
			if (calSt.get(Calendar.MINUTE) % reservMinuteValue == 0) {
				rsvTimeDto2 = rsvTimeDto;
				rsvTimeDto2.setEndTime(GrDate.addMinuteTimestamp(rsvTimeDto2.getStartTime(), reservMinuteValue));
				rsvTimeList2.add(rsvTimeDto2);
			}
		}

		return rsvTimeList2;
	}

//	/**
//	 * 担当者がユーザIDに一致する予約をカウント
//	 * @author kakuta
//	 *
//	 * @param haUserId
//	 * @param rsvDtoList
//	 * @return
//	 */
//	private int getMatchTantouIdCount(String haUserId, List<ReservationDto> rsvDtoList) {
//		if (haUserId == null || rsvDtoList == null) return 0;
//		int cnt=0;
//		for (ReservationDto rsvDto : rsvDtoList) {
//			if (haUserId.equals(rsvDto.getTantouId())) cnt++;
//		}
//		return cnt;
//	}

	/**
	 * 休業日/担当スタッフ 休日データを作成し返す
	 *
	 * @param reservationDate	予約年月日
	 * @param staff				担当スタッフ 休日
	 * @param reservMinuteValue	予約時間単位(単位は分)
	 * @return List 予約タイムリスト
	 */
	protected List<ReservationTimeDto> getHolidayData(Timestamp reservationDate, boolean staff, int reservMinuteValue) {

		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
		Calendar startTime = (Calendar)this.calFastOpenTime.clone();
		// 営業開始時刻の調整(分を5分単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
		if(0 < (stMm % reservMinuteValue)) {
			diffMm += reservMinuteValue;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		Calendar endTime = (Calendar)this.calLateCloseTime.clone();
		startTime.set(Calendar.SECOND, 0);
		endTime.set(Calendar.SECOND, 0);
		long diff = endTime.getTimeInMillis() - startTime.getTimeInMillis();
		diff = diff / 60000;	// 秒以下切捨て
		int cnt = (int)(diff / reservMinuteValue);
		if(0 < (diff % reservMinuteValue))
			cnt++;

		ReservationTimeDto timeTable = new ReservationTimeDto();
		timeTable.setDate(reservationDate);
		timeTable.setStartTime(new Timestamp(this.fastOpenTime.getTime()));
		timeTable.setEndTime(new Timestamp(this.lateCloseTime.getTime()));
		if(staff) {
			if (false == this.suppressAskByTel) {
				timeTable.setReservStatusNgHolidayStaff();	// 担当スタッフ 休日
			} else {
				timeTable.setReservStatusNgHolidayStaffNoTel();	// 担当スタッフ 休日(電話問い合わせ誘導抑止)
			}
		}
		else
			timeTable.setReservStatusNgHoliday();		// 休業日
		timeTable.setRowHeight(cnt);
		rsvTimeList.add(timeTable);
		return rsvTimeList;
	}

	/**
	 * カスタマイズ：電話問い合わせ誘導抑止有無を設定する
	 *
	 * @param suppressAskByTel	抑止有無(true＝抑止あり)
	 */
	public void setSuppressAskByTel(boolean suppressAskByTel) {
		this.suppressAskByTel = suppressAskByTel;
	}

	/**
	 * 選択されたサービスの総料金を取得する。(総額表示)
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPriceIncludeTax(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems, String lmGoodsDispTaxKbn) {

		int totalValue = 0;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}

	/**
	 * 選択されたサービスの総料金（未定含む）を取得する。(総額表示)
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPriceMiteiIncludeTax(Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvMiteiItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems, String lmGoodsDispTaxKbn) {

		int totalValue = 0;
		if (rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							// 税込価格を取得
							totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
						}
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
						// 税込価格を取得
						totalValue += goodsLogic.getTaxInPrice(companyCd, rsvGdsDto.getGoodsId(), officeCd);
					}
				}
			}
		}
		return totalValue;
	}
	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
	}

	/**
	 * Retrieval of unused monthly membership fee goods Payment owned by a customer
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> getSalesMonthlyMembershipFeePaymentDtoListBy(Integer companyCd, String kaiinNo, int psmAvailableReserveTerm) {

		return salesMonthlyMembershipFeePaymentDao.selectByKaiinNoNotUse(companyCd, kaiinNo, psmAvailableReserveTerm);
	}

	/**
	 * Get Unused monthly membership fee goods Ticket Details
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param registKbn
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoList(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn) {

		return salesMonthlyMembershipFeeTicketsDao.selectBySalesMonthlyMembershipFeeTicketsNoNotUse(companyCd, officeCd, termId, smmfgNo, smmfpNo,registKbn);
	}
	
	/**
	 * Get unused sales monthly membership fee ticket details (for LM app)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * @param registKbn
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoListApp(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn) {

		return salesMonthlyMembershipFeeTicketsDao.selectBySalesMonthlyMembershipFeeTicketsNoNotUseApp(companyCd, officeCd, termId, smmfgNo, smmfpNo, registKbn);
	}

	/**
	 * Get a product list for each monthly membership ticket
	 * 
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param salesMonthlyMembershipFeePaymentDtoItems
	 * @param salesMonthlyMembershipFeeTicketsDtoItemsList
	 * @return Product list by monthly membership ticket
	 */
	public List<RsvGoodsGroupDto> getMonthlyMembershipFeeList(Integer companyCd, Integer officeCd,
			List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems,
			List<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = null;

		Integer dspOrder = 0;
		for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(smmfpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(smmfpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(smmfpDto.getGoodsName());
			rsvGdsGrpDto.setGdsGoodsId(smmfpDto.getGoodsId());
			rsvGdsGrpDto.setDspOrder(dspOrder);
			rsvGdsGrpDto.setEffectiveStartDate(smmfpDto.getEffectiveStartDate());
			rsvGdsGrpDto.setExpirationDate(smmfpDto.getExpirationDate());
			dspOrder = dspOrder + 1;

			int calcMinute = 0;
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

			for (int i = 0; i < salesMonthlyMembershipFeeTicketsDtoItemsList.size(); i++) {
				List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoItemsList
						.get(i);
				if (0 >= salesMonthlyMembershipFeeTicketsDtoItemsList.size())
					continue;

				for (SalesMonthlyMembershipFeeTicketsDto smmftDto : salesMonthlyMembershipFeeTicketsDtoItems) {
					if (smmfpDto.getCompanyCd().equals(smmftDto.getCompanyCd())
							&& smmfpDto.getOfficeCd().equals(smmftDto.getOfficeCd())
							&& smmfpDto.getTermId().equals(smmftDto.getTermId())
							&& smmfpDto.getSmmfgNo().equals(smmftDto.getSmmfgNo())
							&& smmfpDto.getSmmfpNo().equals(smmftDto.getSmmfpNo())
							&& smmfpDto.getRegistKbn().equals(smmftDto.getRegistKbn())) {

						RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
						rsvGdsDto.setGoodsId(smmftDto.getGoodsId());
						rsvGdsDto.setSalesRoundId(smmftDto.getRoundNo());
						rsvGdsDto.setSalesCourseTicketsNo(smmftDto.getSmmftNo());
						rsvGdsDto.setGoodsName(smmftDto.getSmmfgName());
						if (smmftDto.getReservationCd() != null) {
							rsvGdsDto.setReservationCd(smmftDto.getReservationCd());
						}
						if (smmftDto.getUsedKbn() != null) {
							rsvGdsDto.setUsedKbn(String.valueOf(smmftDto.getUsedKbn()));
						}
						if (smmftDto.getUsedDate() != null) {
							rsvGdsDto.setUsedDate(smmftDto.getUsedDate());
						}
						if (smmftDto.getWorkingMins() != null) {
							calcMinute = calcMinute + smmftDto.getWorkingMins();

							rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(
									new Timestamp(TimeUnit.MINUTES.toMillis(smmftDto.getWorkingMins()))));
						} else {
							rsvGdsDto.setWorkingHours(new Timestamp(0));
						}
						// 料金の取得
						if (smmftDto.getSaleProceeds() != null) {
							rsvGdsDto.setGoodsPrice(smmftDto.getSaleProceeds());
						} else {
							rsvGdsDto.setGoodsPrice(0);
						}

						rsvGdsDto.setGoodsCheck(false);
						rsvGoodsDtoList.add(rsvGdsDto);
					}
				}
			}

			// 時間合計
			rsvGdsGrpDto.setWorkingHours(GrDate.TimestampToUTC(GrDate.minuteToTimestamp(calcMinute)));
			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * Get Selected Ticket Details
	 * @param rsvMonthlyMembershipFeeTicketItems Product list by monthly membership ticket
	 * @param salesMonthlyMembershipFeePaymentDtoItems 
	 * @param salesMonthlyMembershipFeeTicketsDtoItemsList 
	 * @return Sold monthly membership ticket detail list selected on the service selection screen
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketList(
			List<RsvGoodsGroupDto> rsvMonthlyMembershipFeePaymentItems,
			List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems,
			ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList) {

		List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems = null;

		Integer sctdCnt = 0;
		boolean selectMonthlyMembershipFeePayment = false;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMonthlyMembershipFeePaymentItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					selectMonthlyMembershipFeePayment = false;
					for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
						if (rsvGdsGroupDto.getCompanyCd().equals(smmfpDto.getCompanyCd())
								&& rsvGdsGroupDto.getGoodsGroup().equals(smmfpDto.getGoodsGroup())) {
							for (int i = 0; i < salesMonthlyMembershipFeeTicketsDtoItemsList.size(); i++) {
								List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoItemsList
										.get(i);
								if (0 >= salesMonthlyMembershipFeeTicketsDtoItemsList.size())
									continue;

								for (SalesMonthlyMembershipFeeTicketsDto smmftDto : salesMonthlyMembershipFeeTicketsDtoItems) {
									if (smmfpDto.getCompanyCd().equals(smmftDto.getCompanyCd())
											&& smmfpDto.getOfficeCd().equals(smmftDto.getOfficeCd())
											&& smmfpDto.getTermId().equals(smmftDto.getTermId())
											&& smmfpDto.getSmmfgNo().equals(smmftDto.getSmmfgNo())
											&& smmfpDto.getSmmfpNo().equals(smmftDto.getSmmfpNo())
											&& smmfpDto.getGoodsId().equals(rsvGdsDto.getGoodsId())
											&& smmftDto.getSmmftNo().equals(rsvGdsDto.getSalesCourseTicketsNo())
											&& smmfpDto.getRegistKbn().equals(smmftDto.getRegistKbn())
											&& smmftDto.getRoundNo().equals(rsvGdsDto.getSalesRoundId())
											&& rsvGdsDto.getGoodsName() != null
											&& rsvGdsDto.getGoodsName().equals(smmftDto.getSmmfgName())) {
										if (sctdCnt.equals(0)) {
											// インスタンス生成
											selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
										}
										// セッションに格納
										selectedSalesMonthlyMembershipFeeTicketsDtoItems.add(smmftDto);
										sctdCnt = sctdCnt + 1;
										selectMonthlyMembershipFeePayment = true;
									}
								}
								if (selectMonthlyMembershipFeePayment) {
									break;
								}
							}
						}
					}
				}
			}
		}
		return selectedSalesMonthlyMembershipFeeTicketsDtoItems;
	}
}
