/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma030;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.PosPortalCommentDao;
import jp.co.groony.hm.dao.PosPortalCommentDisplayDao;
import jp.co.groony.hm.dao.PosPortalCommentEventDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosPortalCommentDisplayDto;
import jp.co.groony.hm.dto.PosPortalCommentDto;
import jp.co.groony.hm.dto.PosPortalCommentEventDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * POSポータルコメントロジック
 * @author shirokawa
 *
 */
public class PosPortalCommentLogic {

	/**
	 * POSポータルコメントDAO
	 */
	public PosPortalCommentDao posPortalCommentDao;
	/**
	 * POSポータル表示コメントDAO
	 */
	public PosPortalCommentDisplayDao posPortalCommentDisplayDao;
	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;
	/**
	 * POS端末DAO
	 */
	public PosTermDao posTermDao;
	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * 営業時間DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;
	/**
	 * 汎用マスタDAO
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;
	/**
	 * 売上目標（月単位）DAO
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;
	/**
	 * 予約DAO
	 */
	public ReservationDao reservationDao;
	/**
	 * 顧客マスタDAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 休日DAO
	 */
	public HolidayDao holidayDao;
	/**
	 * パラメータDAO
	 */
	public ParamMastDao	paramMastDao;

	/**
	 * POSポータルコメントイベントDAO
	 */
	public PosPortalCommentEventDao posPortalCommentEventDao;

	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 年代種別DAO
	 */
	public ConsumerKbnDao consumerKbnDao;

	/**
	 * 店舗グループロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

	/**
	 * コメントグループ（売上）
	 */
	public static final Integer COMMENT_GROUP_SALES = 1;
	/**
	 * コメントグループ（レコメンド）
	 */
	public static final Integer COMMENT_GROUP_RECOMMEND = 2;
	/**
	 * コメントグループ（目標1）
	 */
	public static final Integer COMMENT_GROUP_OBJECTIVES1 = 3;
	/**
	 * コメントグループ（目標2）
	 */
	public static final Integer COMMENT_GROUP_OBJECTIVES2 = 4;
	/**
	 * コメントグループ（予約）
	 */
	public static final Integer COMMENT_GROUP_RESERVATION = 5;
	/**
	 * コメントグループ（時間）
	 */
	public static final Integer COMMENT_GROUP_TIME = 6;
	/**
	 * コメントグループ（同期）
	 */
	public static final Integer COMMENT_GROUP_SYNC = 7;
	/**
	 * コメントグループ（意味無い系）
	 */
	public static final Integer COMMENT_GROUP_NONSENSE = 8;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;
	/**
	 * 販促ユーザID
	 */
	private String haUserId;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * POSポータルのマスコットのコメントの再設定
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param commentGroup
	 * @param haUserId
	 * @return
	 */
	public int resettingComment(Integer companyCd, Integer tenpoGroupNo, Integer commentGroup, String haUserId){
		this.companyCd = companyCd;
		this.tenpoGroupNo = tenpoGroupNo;
		this.haUserId = haUserId;
		//売上
		if(commentGroup.equals(COMMENT_GROUP_SALES))return this.resettingSalesComment();
		//レコメンド
		else if(commentGroup.equals(COMMENT_GROUP_RECOMMEND))return this.resettingRecommendComment();
		//目標1
		else if(commentGroup.equals(COMMENT_GROUP_OBJECTIVES1))return this.resettingObjectives1Comment();
		//目標2
		else if(commentGroup.equals(COMMENT_GROUP_OBJECTIVES2))return this.resettingObjectives2Comment();
		//予約
		else if(commentGroup.equals(COMMENT_GROUP_RESERVATION))return this.resettingReservationComment();
		//時間
		else if(commentGroup.equals(COMMENT_GROUP_TIME))return this.resettingTimeComment();
		//同期
		else if(commentGroup.equals(COMMENT_GROUP_SYNC))return this.resettingSyncComment();
		//意味無い系
		else if(commentGroup.equals(COMMENT_GROUP_NONSENSE))return this.resettingNonsenseComment();
		return 0;
	}

	/**
	 * 売上コメントの再設定
	 * @return
	 */
	private int resettingSalesComment(){

		//売上のコメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_SALES);

		//今月
		String thisMonth = GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM);
		//前月
		String previousMonth = GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),-1),HmConst.FORMAT_YYYYMM);

		//月初めフラグ設定
		Integer today = Integer.valueOf(GrDate.getSysDateTimeStr("dd"));
		boolean beginningMonth = 1 <= today && today <= 5;

		//今月同期フラグ設定
		Timestamp syncDate = this.posTermDao.selectPosSyncDateTenpoGroup(this.companyCd,this.tenpoGroupNo);
		boolean thisMonthSync = GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYYMM).equals(GrDate.timestampToStr(syncDate,HmConst.FORMAT_YYYYMM));

		//最高売上月
		String totalMonthMax = this.salesDao.selectMonthlyMaxMin(this.companyCd,this.tenpoGroupNo,true,null,null,isDbVerUnder9());
		if(totalMonthMax == null)totalMonthMax = "0001/01";
		//最低売上月
		String totalMonthMin = this.salesDao.selectMonthlyMaxMin(this.companyCd,this.tenpoGroupNo,false,null,null,isDbVerUnder9());
		if(totalMonthMin == null)totalMonthMin = "0001/01";

		//今期取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectByDateAndCompanyCd(companyCd, GrDate.getSysDate());
		//今期最高売上月
		String periodMonthMax = apDto != null ? this.salesDao.selectMonthlyMaxMin(this.companyCd,this.tenpoGroupNo,true,GrDate.dateToTimestamp(apDto.getBeginning()),GrDate.dateToTimestamp(apDto.getEnding()),isDbVerUnder9()) : "0001/01";
		if(periodMonthMax == null)periodMonthMax = "0001/01";
		//今期最低売上月
		String periodMonthMin = apDto != null ? this.salesDao.selectMonthlyMaxMin(this.companyCd,this.tenpoGroupNo,false,GrDate.dateToTimestamp(apDto.getBeginning()),GrDate.dateToTimestamp(apDto.getEnding()),isDbVerUnder9()) : "0001/01";
		if(periodMonthMin == null)totalMonthMin = "0001/01";
		//前月が今期フラグ設定
		boolean previousMonthPeriod =
			(apDto != null
			&& apDto.getBeginning().compareTo(GrDate.addMonth(GrDate.getSysDate(),-1)) <= 0
			&& apDto.getEnding().compareTo(GrDate.addMonth(GrDate.getSysDate(),-1)) >= 0);

		//昨日
		String yesterday = GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(),-1),HmConst.FORMAT_YYYYMMDD);

		//最高売上日
		String totalDayMax = this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,true,null,null,isDbVerUnder9());
		if(totalDayMax == null)totalDayMax = "0001/01/01";
		//最低売上日
		String totalDayMin = this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,false,null,null,isDbVerUnder9());
		if(totalDayMin == null)totalDayMin = "0001/01/01";

		//今期最高売上日
		String periodDayMax = apDto != null ? this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,true,GrDate.dateToTimestamp(apDto.getBeginning()),GrDate.dateToTimestamp(apDto.getEnding()),isDbVerUnder9()) : "0001/01/01";
		if(periodDayMax == null)periodDayMax = "0001/01/01";
		//今期最低売上日
		String periodDayMin = apDto != null ? this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,false,GrDate.dateToTimestamp(apDto.getBeginning()),GrDate.dateToTimestamp(apDto.getEnding()),isDbVerUnder9()) : "0001/01/01";
		if(periodDayMin == null)periodDayMin = "0001/01/01";
		//昨日が今期フラグ設定
		boolean yesterdayPeriod =
			(apDto != null
			&& apDto.getBeginning().compareTo(GrDate.addDate(GrDate.getSysDate(),-1)) <= 0
			&& apDto.getEnding().compareTo(GrDate.addDate(GrDate.getSysDate(),-1)) >= 0);

		//今月最高売上日
		String monthDayMax = this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,true,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp(),isDbVerUnder9());
		if(monthDayMax == null)monthDayMax = "0001/01/01";
		//今月最低売上日
		String monthDayMin = this.salesDao.selectDailyMaxMin(this.companyCd,this.tenpoGroupNo,false,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp(),isDbVerUnder9());
		if(monthDayMin == null)monthDayMin = "0001/01/01";
		//昨日が今月フラグ設定
		boolean yesterdayThisMonth =
			GrDate.dateToStr(GrDate.getSysDate(),"MM").equals(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(),-1),"MM"));

		//今月の売上取得
		Long thisMonthTotalSum = this.salesDao.selectMonthTotalSum(this.companyCd,this.tenpoGroupNo,GrDate.getSysTimestamp(),isDbVerUnder9());
		if(thisMonthTotalSum == null)thisMonthTotalSum = 0L;
		//前月の売上取得
		Long previousMonthTotalSum = this.salesDao.selectMonthTotalSum(this.companyCd,this.tenpoGroupNo,GrDate.addMonthTs(GrDate.getSysTimestamp(),-1),isDbVerUnder9());
		if(previousMonthTotalSum == null)previousMonthTotalSum = 0L;

		//単独店舗フラグ設定
		TenpoGroupDto tgDto = this.hmTenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		boolean tgKbnOneFlag = tgDto.getTenpoGroupKbn() != null && HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn());

		//今月 最高売上商品
		GoodsDto goodsMax = this.goodsDao.selectGoodsMaxMin(this.companyCd,this.tenpoGroupNo,true,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp());
		//今月 最低売上商品
		GoodsDto goodsMin = this.goodsDao.selectGoodsMaxMin(this.companyCd,this.tenpoGroupNo,false,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp());

		//今月 最高売上ユーザー
		HansokuUserDto userMax = this.hansokuUserDao.selectUserMaxMin(this.companyCd,this.tenpoGroupNo,true,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp());
		//今月 最低売上ユーザー
		HansokuUserDto userMin = this.hansokuUserDao.selectUserMaxMin(this.companyCd,this.tenpoGroupNo,false,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp());

		//件数
		int inscnt = 0;

		//今月が過去最高値(1)（最高≠最低 かつ 最高＝今月）
		if(!totalMonthMax.equals(totalMonthMin) && totalMonthMax.equals(thisMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,1);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//前月が過去最高値(2)（月初め かつ 最高≠最低 かつ 最高＝前月）
		if(beginningMonth && !totalMonthMax.equals(totalMonthMin) && totalMonthMax.equals(previousMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,2);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//前月が過去最低値(3)（月初め かつ 最高≠最低 かつ 今月同期 かつ 最低＝前月）
		if(beginningMonth && !totalMonthMax.equals(totalMonthMin) && thisMonthSync && totalMonthMin.equals(previousMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,3);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//今月が今期最高値(4)（今期最高≠今期最低 かつ 今期最高＝今月）
		if(!periodMonthMax.equals(periodMonthMin) && periodMonthMax.equals(thisMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,4);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//前月が今期最高値(5)（月初め かつ 今期最高≠今期最低 かつ 前月が今期 かつ 今期最高＝前月）
		if(beginningMonth && !periodMonthMax.equals(periodMonthMin) && previousMonthPeriod && periodMonthMax.equals(previousMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,5);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//前月が今期最低値(6)（月初め かつ 今期最高≠今期最低 かつ 前月が今期 かつ 今月同期 かつ 今期最低＝前月）
		if(beginningMonth && !periodMonthMax.equals(periodMonthMin) && previousMonthPeriod && thisMonthSync && periodMonthMin.equals(previousMonth)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,6);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//昨日が過去最高値(7)（最高≠最低 かつ 最高＝昨日）
		if(!totalDayMax.equals(totalDayMin) && totalDayMax.equals(yesterday)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,7);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//昨日が今期最高値(8)（最高≠最低 かつ 昨日が今期 かつ 今期最高＝昨日）
		if(!periodDayMax.equals(periodDayMin) && yesterdayPeriod && periodDayMax.equals(yesterday)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,8);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//昨日が今月最高値(9)（最高≠最低 かつ 昨日が今月 かつ 今月最高＝昨日）
		if(!monthDayMax.equals(monthDayMin) && yesterdayThisMonth && monthDayMax.equals(yesterday)){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,9);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//今月＞前月(10)（今月＞先月）
		if(thisMonthTotalSum > previousMonthTotalSum){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,10);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		//単独店舗の時
		if(tgKbnOneFlag){
			//オフィスコード取得
			Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupNo);
			//売上が最高の曜日
			String weekMax = this.changeDateTimeDao.selectWeekMaxMin(this.companyCd,officeCd,true,GrDate.beginMonth(GrDate.addMonthTs(GrDate.getSysTimestamp(),-1)),GrDate.getSysTimestamp());
			if(weekMax == null)weekMax = "0";
			//売上が最低の曜日
			String weekMin = this.changeDateTimeDao.selectWeekMaxMin(this.companyCd,officeCd,false,GrDate.beginMonth(GrDate.addMonthTs(GrDate.getSysTimestamp(),-1)),GrDate.getSysTimestamp());
			if(weekMin == null)weekMin = "0";
			//今日の曜日
			String todayWeek = GrDate.getDayOfWeekNumber(GrDate.getSysDate());

			//今日の曜日が最高曜日(11)（最高曜日≠最低曜日 かつ 最高曜日＝今日の曜日）
			if(!weekMax.equals(weekMin) && weekMax.equals(todayWeek)){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,11);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_SALES,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"曜日別売上を見る");
			}
			//今日の曜日が最低曜日(12)（最高曜日≠最低曜日 かつ 最低曜日＝今日の曜日）
			if(tgKbnOneFlag && !weekMax.equals(weekMin) && weekMin.equals(todayWeek)){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,12);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_SALES,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"曜日別売上を見る");
			}
		}
		//最高売上商品 ≠ 最低売上商品
		if(goodsMax != null && goodsMin != null && !goodsMax.getGdsGoodsId().equals(goodsMin.getGdsGoodsId())){
			//商品別最下位商品（今月）(13)
			PosPortalCommentDto ppcDto1 = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,13);

			//商品名が50文字以上の場合はカットする。
			String goodsNameMin = goodsMin.getGdsGoodsName();
			if (!GrStr.isBlank(goodsNameMin) && GrStr.isLengthOver(goodsNameMin, 50)) {
				goodsNameMin = goodsNameMin.substring(0, 49) + "…";
			}

			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto1.getPosPortalCommentCd(),
					1,
					ppcDto1.getPpcDefaultWeighted(),
					goodsNameMin,
					null,
					null,
					tgKbnOneFlag ? "商品別売上を見る" : null);
			//商品別最上位商品（今月）(14)
			PosPortalCommentDto ppcDto2 = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,14);

			//商品名が50文字以上の場合はカットする。
			String goodsNameMax = goodsMax.getGdsGoodsName();
			if (!GrStr.isBlank(goodsNameMax) && GrStr.isLengthOver(goodsNameMax, 50)) {
				goodsNameMax = goodsNameMax.substring(0, 49) + "…";
			}

			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto2.getPosPortalCommentCd(),
					1,
					ppcDto2.getPpcDefaultWeighted(),
					goodsNameMax,
					null,
					null,
					tgKbnOneFlag ? "商品別売上を見る" : null);
		}
		//担当者別最上位（今月）(15)（最高売上ユーザー ≠ 最低売上ユーザー）
		if(userMax != null && userMin != null && !userMax.getHaUserId().equals(userMin.getHaUserId())){
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SALES,15);
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_SALES,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					userMax.getHaUserName(),
					null,
					null,
					tgKbnOneFlag ? "担当別売上を見る" : null);
		}
		return inscnt;
	}

	/**
	 * レコメンドコメントの再設定
	 * @return
	 */
	private int resettingRecommendComment(){
		//レコメンドコメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_RECOMMEND);

		//営業分析を契約していない場合は終了
		if (null == kounyuServiceDao.selectNotExcludeById(this.companyCd, HmConst.SERVICE_CD_ANALYZE)) {
			return 0;
		}

		//レコメンドのコメントを取得
		PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_RECOMMEND,1);

		//件数
		int inscnt = 0;
		//コメントNO
		Integer ppcdNo = 1;

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = this.hmTenpoGroupLogic.getUpTenpoGroupList(this.tenpoGroupNo);
		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
		List<Integer> tenpoGroupList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgList){
			tenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		//消費者種別一覧を取得
		List<ConsumerKbnDto> lstConKbnDto = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		//消費者種別
		String consumerKbn;
		//商品名
		String goodsName;

		//全消費者種別分コメントを登録する
		for(ConsumerKbnDto dto : lstConKbnDto){
			//今月 最高売上商品(1)
			GoodsDto goodsMax = this.goodsDao.selectRecommendFirst(this.companyCd,this.tenpoGroupNo,tenpoGroupList,GrDate.beginMonth(GrDate.getSysTimestamp()),GrDate.getSysTimestamp(),dto.getConsumerKbnCd());
			if(goodsMax != null){

				//消費者種別が50文字以上の場合はカットする。
				consumerKbn = dto.getConsumerKbnName();
				if (!GrStr.isBlank(consumerKbn) && GrStr.isLengthOver(consumerKbn, 50)) {
					consumerKbn = consumerKbn.substring(0, 49) + "…";
				}

				//商品名が50文字以上の場合はカットする。
				goodsName = goodsMax.getGdsGoodsName();
				if (!GrStr.isBlank(goodsName) && GrStr.isLengthOver(goodsName, 50)) {
					goodsName = goodsName.substring(0, 49) + "…";
				}

				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_RECOMMEND,
						ppcDto.getPosPortalCommentCd(),
						ppcdNo,
						ppcDto.getPpcDefaultWeighted(),
						consumerKbn,
						goodsName,
						null,
						"レコメンド分析を見る");
				ppcdNo++;
			}
		}
		return inscnt;
	}

	/**
	 * 目標1コメントの再設定
	 * @return
	 */
	private int resettingObjectives1Comment(){
		//目標1コメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_OBJECTIVES1);

		//件数
		int inscnt = 0;

		//今月の目標取得
		Long objectives = this.salesObjectivesMonthlyDao.selectByTenpoGroupNoObjectivesDate(this.companyCd,this.tenpoGroupNo,GrDate.getSysTimestamp());
		if(objectives != null){
			//今月の売上取得
			Long sales = this.salesDao.selectMonthTotalSum(this.companyCd,this.tenpoGroupNo,GrDate.getSysTimestamp(),isDbVerUnder9());
			if(sales == null)sales = 0L;
			//今月100％以上(1)
			if(sales >= objectives){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES1,1);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_OBJECTIVES1,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"会計別予算実績を見る");
			}
			//今月95～99.9％(2)
			else if(sales.doubleValue()/objectives.doubleValue() >= 0.95D){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES1,2);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_OBJECTIVES1,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"会計別予算実績を見る");
			}
		}
		//単独店舗フラグ設定
		TenpoGroupDto tgDto = this.hmTenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		boolean tgKbnOneFlag = tgDto.getTenpoGroupKbn() != null && HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn());

		if(tgKbnOneFlag){
			//今月未設定(3)（単独店舗）
			if(objectives == null){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES1,3);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_OBJECTIVES1,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"目標を設定する");
			}
		}
		else{
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES1,4);
			//所属している店舗の一覧を取得する
			List<OfficeDto> ofList = this.officeDao.selectByTenpoGroupNo(this.companyCd,this.tenpoGroupNo);
			//コメントNO
			Integer ppcdNo = 1;
			//店舗毎にコメントを登録する
			for(OfficeDto ofDto : ofList){
				//今月の目標取得
				SalesObjectivesMonthlyDto somDto = this.salesObjectivesMonthlyDao.selectById(this.companyCd,ofDto.getOfficeCd(),GrDate.dateToTimestamp(GrDate.beginMonth(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR"))));
				//今月未設定(4)（店舗グループ）
				if(somDto == null){
					inscnt += this.insertPosPortalCommentDisplayDto(
							COMMENT_GROUP_OBJECTIVES1,
							ppcDto.getPosPortalCommentCd(),
							ppcdNo,
							ppcDto.getPpcDefaultWeighted(),
							ofDto.getOfName(),
							null,
							null,
							null);
					ppcdNo++;
				}
			}
		}
		return inscnt;
	}

	/**
	 * 目標2コメントの再設定
	 * @return
	 */
	private int resettingObjectives2Comment(){
		//目標2コメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_OBJECTIVES2);

		//件数
		int inscnt = 0;

		//前月の目標取得
		Long objectives = this.salesObjectivesMonthlyDao.selectByTenpoGroupNoObjectivesDate(this.companyCd,this.tenpoGroupNo,GrDate.dateToTimestamp(GrDate.addMonth(GrDate.getSysDate(),-1)));
		if(objectives != null){
			//前月の売上取得
			Long sales = this.salesDao.selectMonthTotalSum(this.companyCd,this.tenpoGroupNo,GrDate.addMonthTs(GrDate.getSysTimestamp(),-1),isDbVerUnder9());
			if(sales == null)sales = 0L;
			//前月100％以上(1)
			if(sales >= objectives){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES2,1);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_OBJECTIVES2,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"会計別予算実績を見る");
			}
			//前月95～99.9％(2)
			else if(sales.doubleValue()/objectives.doubleValue() >= 0.95D){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_OBJECTIVES1,2);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_OBJECTIVES2,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"会計別予算実績を見る");
			}
		}
		return inscnt;
	}

	/**
	 * 予約コメントの再設定
	 * @return
	 */
	private int resettingReservationComment(){
		//予約のコメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_RESERVATION);

		//件数
		int inscnt = 0;

		//単独店舗フラグ設定
		TenpoGroupDto tgDto = this.hmTenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		boolean tgKbnOneFlag = tgDto.getTenpoGroupKbn() != null && HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn());

		if(tgKbnOneFlag){
			//オフィスコード取得
			Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupNo);
			//予約時間取得
			Integer reservationMinute = this.reservationDao.selectReservationMinute(this.companyCd,officeCd,GrDate.getSysDate());
			if(reservationMinute == null)reservationMinute = 0;
			//営業時間取得
			Integer openMinute = this.changeDateTimeDao.selectOpenMinute(this.companyCd,officeCd,GrDate.getDayOfWeekNumber(GrDate.getSysTimestamp()));
			if(openMinute == null)openMinute = 0;
			//担当者人数取得
			Integer userCnt = this.hansokuUserDao.selectPosTermTantou(this.companyCd,officeCd,null).size();
			if(userCnt == null)userCnt = 0;
			//営業時間に担当者の人数をかける
			openMinute *= userCnt;
			//予約の埋まり率が70％以上(1)
			if(reservationMinute != null && openMinute != null && reservationMinute.doubleValue() / openMinute.doubleValue() >= 0.7D){
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_RESERVATION,1);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_RESERVATION,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						"予約を確認する");
			}
			//今日、予約していて誕生日の顧客を取得
			List<KokyakuDto> kyaList = this.kokyakuDao.selectReservationBirthday(this.companyCd,officeCd,GrDate.getSysDate());
			//コメントNO
			Integer ppcdNo = 1;
			for(KokyakuDto kyaDto : kyaList){
				//今日予約している顧客が誕生日(2)
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_RESERVATION,2);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_RESERVATION,
						ppcDto.getPosPortalCommentCd(),
						ppcdNo,
						ppcDto.getPpcDefaultWeighted(),
						kyaDto.getKyaName(),
						null,
						null,
						null);
				ppcdNo++;
			}

		}
		return inscnt;
	}

	/**
	 * 時間コメントの再設定
	 * @return
	 */
	private int resettingTimeComment(){
		//時間コメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_TIME);
		//件数
		int inscnt = 0;

		//単独店舗フラグ設定
		TenpoGroupDto tgDto = this.hmTenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		boolean tgKbnOneFlag = tgDto.getTenpoGroupKbn() != null && HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn());

		if(tgKbnOneFlag){
			//オフィスコード取得
			Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupNo);
			//明日の休日を取得
			HolidayDto holDto = this.holidayDao.selectById2(this.companyCd,officeCd,GrDate.dateToTimestamp(GrDate.addDate(GrDate.getSysDate(),1)));
			//休日の前日(1)
			if(holDto != null && !holDto.isCancelFlg()){
				//休日の前日のコメントを取得
				PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_TIME,1);
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_TIME,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						null);
			}
		}

		//来月のイベント一覧を取得
		List<PosPortalCommentEventDto> ppceList = this.posPortalCommentEventDao.selectByMonth(Integer.valueOf(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(),1),"MM")));
		//来月が何かの日のコメントを取得
		PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_TIME,2);
		//コメントNO
		Integer ppcdNo = 1;
		//何かの日の前月(2)
		for(PosPortalCommentEventDto ppceDto : ppceList){
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_TIME,
					ppcDto.getPosPortalCommentCd(),
					ppcdNo,
					ppcDto.getPpcDefaultWeighted(),
					ppceDto.getPpceName(),
					null,
					null,
					null);
			ppcdNo++;
		}

		return inscnt;
	}

	/**
	 * 同期コメントの再設定
	 * @return
	 */
	private int resettingSyncComment(){

		//同期コメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_SYNC);

		//件数
		int inscnt = 0;

		//単独店舗フラグ設定
		TenpoGroupDto tgDto = this.hmTenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		boolean tgKbnOneFlag = tgDto.getTenpoGroupKbn() != null && HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn());

		//単独とグループで処理を分ける
		if(tgKbnOneFlag){
			//単独店舗の同期のコメントを取得
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SYNC,1);

			//オフィスコード取得
			Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupNo);
			//最終同期日取得
			Timestamp syncTime = this.posTermDao.selectPosSyncDate(this.companyCd, officeCd);
			//最終同期からの日数を取得
			int days = 0;
			if(syncTime != null){
				days = GrDate.getBetweenDaysTS(syncTime, GrDate.getSysTimestamp());
			}else{
				days = 2;
			}
			//最終同期日から2日以上(1)
			if(days >= 2){
				inscnt += this.insertPosPortalCommentDisplayDto(
						COMMENT_GROUP_SYNC,
						ppcDto.getPosPortalCommentCd(),
						1,
						ppcDto.getPpcDefaultWeighted(),
						null,
						null,
						null,
						null);
			}
		}
		else{
			//店舗グループの同期のコメントを取得
			PosPortalCommentDto ppcDto = this.posPortalCommentDao.selectById(COMMENT_GROUP_SYNC,2);
			//所属している店舗の一覧を取得する
			List<OfficeDto> ofList = this.officeDao.selectByTenpoGroupNo(this.companyCd,this.tenpoGroupNo);
			//店舗毎にコメントを登録する
			for(OfficeDto ofDto : ofList){
				//最終同期日取得
				Timestamp syncTime = this.posTermDao.selectPosSyncDate(this.companyCd,ofDto.getOfficeCd());
				//最終同期からの日数を取得
				int days = 0;
				if(syncTime != null){
					days = GrDate.getBetweenDaysTS(syncTime, GrDate.getSysTimestamp());
				}else{
					days = 2;
				}
				//最終同期日から2日以上(2)
				if(days >= 2){
					inscnt += this.insertPosPortalCommentDisplayDto(
							COMMENT_GROUP_SYNC,
							ppcDto.getPosPortalCommentCd(),
							inscnt + 1,
							ppcDto.getPpcDefaultWeighted(),
							ofDto.getOfName(),
							null,
							null,
							null);
				}
			}
		}
		return inscnt;
	}

	/**
	 * 意味無い系コメントの再設定
	 * @return
	 */
	private int resettingNonsenseComment(){
		//意味無い系のコメントを表示コメントテーブルから削除する
		this.posPortalCommentDisplayDao.deleteByCommentGroup(this.companyCd,this.tenpoGroupNo,COMMENT_GROUP_NONSENSE);
		//意味無い系のコメントを取得する（無条件で全件登録する）
		List<PosPortalCommentDto> ppcList = this.posPortalCommentDao.selectByCommentGroup(COMMENT_GROUP_NONSENSE);
		//件数
		int inscnt = 0;
		//意味無い系のコメントを全て1件ずつ表示コメントテーブルに設定
		for(PosPortalCommentDto ppcDto : ppcList){
			inscnt += this.insertPosPortalCommentDisplayDto(
					COMMENT_GROUP_NONSENSE,
					ppcDto.getPosPortalCommentCd(),
					1,
					ppcDto.getPpcDefaultWeighted(),
					null,
					null,
					null,
					null);
		}
		return inscnt;
	}

	/**
	 * POSポータル表示コメントインサート
	 * @param posPortalCommentGroup
	 * @param posPortalCommentCd
	 * @param ppcdNo
	 * @param ppcdWeighted
	 * @param ppcdEmbedded1
	 * @param ppcdEmbedded2
	 * @param ppcdEmbedded3
	 * @param ppcdActionTitle
	 * @return
	 */
	private int insertPosPortalCommentDisplayDto(
			Integer posPortalCommentGroup,
			Integer posPortalCommentCd,
			Integer ppcdNo,
			Integer ppcdWeighted,
			String ppcdEmbedded1,
			String ppcdEmbedded2,
			String ppcdEmbedded3,
			String ppcdActionTitle){
		PosPortalCommentDisplayDto dto = new PosPortalCommentDisplayDto();
		dto.setCompanyCd(this.companyCd);
		dto.setTenpoGroupNo(this.tenpoGroupNo);
		dto.setPosPortalCommentGroup(posPortalCommentGroup);
		dto.setPosPortalCommentCd(posPortalCommentCd);
		dto.setPpcdNo(ppcdNo);
		dto.setPpcdWeighted(ppcdWeighted);
		dto.setPpcdEmbedded1(ppcdEmbedded1);
		dto.setPpcdEmbedded2(ppcdEmbedded2);
		dto.setPpcdEmbedded3(ppcdEmbedded3);
		dto.setPpcdActionTitle(ppcdActionTitle);
		dto.setRegUser(this.haUserId);
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(this.haUserId);
		dto.setTimestamp(GrDate.getSysTimestamp());
		return this.posPortalCommentDisplayDao.insert(dto);
	}

//	/**
//	 * 月初め（1日）の日付
//	 * @param date
//	 * @return
//	 */
//	private Date beginMonth(Date date){
//		Calendar cal = GrDate.cnvDate2Calendar(date);
//		return GrDate.changeDate(cal.get(Calendar.YEAR),cal.get(Calendar.MONTH) + 1,1);
//	}
//
//	/**
//	 * 月末の日付
//	 * @param date
//	 * @return
//	 */
//	private Date endMonth(Date date){
//		Calendar cal = GrDate.cnvDate2Calendar(date);
//		return GrDate.changeDate(cal.get(Calendar.YEAR),cal.get(Calendar.MONTH) + 1,cal.getActualMaximum(Calendar.DAY_OF_MONTH));
//	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(new HmProp());
		if (resultVar < 8) {
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}
}
