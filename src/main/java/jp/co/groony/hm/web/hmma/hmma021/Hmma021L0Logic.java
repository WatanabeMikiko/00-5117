/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 売上管理－担当別売上集計表－日別[モック用]ロジック
 * @author kakuta
 */
public class Hmma021L0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

//	/**
//	 * 担当別売上実績Dao
//	 */
//	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

//	/**
//	 * 店舗グループDAO
//	 */
//	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 日別担当別売上集計表件数取得
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループコード
	 * @param openDate 売上計上日
	 * @param haUserGrpCd 販促ユーザグループコード
	 * @param capacity0NonDisplayFlg 対応可能人数0非表示フラグ
	 * @return
	 */
	public int selectDailyHikakuCnt(Integer companyCd,Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String haUserGrpCd, boolean capacity0NonDisplayFlg){

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		int cnt =
			this.salesResultsTantouHikakuDao.selectSalesResultsTantouCnt(
					companyCd, tenpoGroupNo, null, true, startDate, endDate, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn() );

		return cnt;

	}

	/**
	 * 日別担当別売上集計表取得
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループコード
	 * @param analyzeSta 売上計上日
	 * @param analyzeEnd 売上計上日
	 * @param cutHaUserNameSize 販促ユーザ名サイズ
	 * @param haUserGrpCd 販促ユーザグループコード
	 * @param capacity0NonDisplayFlg 対応可能人数0非表示フラグ
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<SalesResultsTantouHikakuDto> selectDailyHikaku(Integer companyCd,Integer tenpoGroupNo, Timestamp analyzeSta, Timestamp analyzeEnd, Integer cutHaUserNameSize, String haUserGrpCd, boolean capacity0NonDisplayFlg, String haUserId,
			Integer dispCntFrom, Integer dispCntTo, boolean isZeinuki){

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		// 売上集計表取得
		List<SalesResultsTantouHikakuDto> srthItems = null;

		//売上集計作成
		//this.createSalesDailySummary(companyCd, null, GrDate.timestampToStr(analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(analyzeEnd, "yyyyMMdd"), haUserId);

		//dispCntFromがnullのとき全件
		if(dispCntFrom != null){
			srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
					companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(analyzeEnd, "yyyyMMdd"),
					(dispCntFrom-1), (dispCntTo-dispCntFrom+1), isZeinuki);
		}else{
			srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
					companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(analyzeSta, "yyyyMMdd"), GrDate.timestampToStr(analyzeEnd, "yyyyMMdd"),
					0, 0, isZeinuki);
		}

		for (SalesResultsTantouHikakuDto dto : srthItems) {

			// 全体単価
			if (dto.getThSalTotal() > 0
					&& dto.getThHeadCount() > 0) {
				dto.setThSalTotalPerHeadCnt(
						new BigDecimal(dto.getThSalTotal()
								/ dto.getThHeadCount()));
			} else {
				dto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			dto.setUriageStartDate(analyzeSta);
			dto.setUriageEndDate(analyzeEnd);

		}
		return srthItems;

	}

	/**
	 * 店舗数を取得
	 */
	public Integer selectTenpoCnt(Integer tenpoGroupNo){
		return this.tenpoGroupDao.selectOneTenpoByTenpoGroup(tenpoGroupNo).size();
	}

	/**
	 * 休業店舗数を取得
	 */
	public Integer selectHolidayTenpoCnt(Integer companyCd,Integer tenpoGroupNo,Timestamp jissekiDate){
		return this.holidayDao.selectHolidayTenpoCnt(companyCd, tenpoGroupNo, jissekiDate);

	}

//    /**
//     * 売上実績のソート
//     * @author t.yasojima
//     *
//     */
//    private static class SalesResultsComparator implements Comparator<Object>{
//
//		/**
//		 * コンストラクタ
//		 */
//		public SalesResultsComparator() {
//			super();
//		}
//
//		public boolean equals(Object obj) {
//			return (super.equals(obj));
//		}
//
//		@Override
//		public int compare(Object obj1, Object obj2) {
//
//			SalesResultsTantouHikakuDto dto1 = (SalesResultsTantouHikakuDto)obj1;
//			SalesResultsTantouHikakuDto dto2 = (SalesResultsTantouHikakuDto)obj2;
//
//			//総売上を取得(キー1)DESC
//			Long sal1 = dto1.getThSalTotal();
//			Long sal2 = dto2.getThSalTotal();
//
//			//技術売上を取得(キー2)DESC
//			Long gijutsu1 = dto1.getGijutsuUriage();
//			Long gijutsu2 = dto2.getGijutsuUriage();
//
//			//店販売上を取得(キー3)DESC
//			Long tenpan1 = dto1.getTenpanUriage();
//			Long tenpan2 = dto2.getTenpanUriage();
//
//			//ユーザIDを取得(キー4)ASC
//			String user1 = dto1.getSrthHaUserId();
//			String user2 = dto2.getSrthHaUserId();
//
//			if(sal2 != sal1){
//				return sal2.compareTo(sal1);
//			} else if (gijutsu2 != gijutsu1){
//				return gijutsu2.compareTo(gijutsu1);
//			} else if (tenpan2 != tenpan1){
//				return tenpan2.compareTo(tenpan1);
//			} else {
//				return user1.compareTo(user2);
//			}
//		}
//	}

}
