/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;



/**
 * 年別売上実績集計表 ロジック
 * @author t.yasojima
 *
 */
public class Hmma021A2Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗別売上実績Dao
	 */
	public TenpoJissekiDao tenpoJissekiDao;

	/**
	 * 店舗実績集計表グループDao
	 */
	public TenpoJissekiGroupDao tenpoJissekiGroupDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 年別売上実績取得
	 */
	public List<TenpoJissekiDto> selecJisseki(
			final Hmma021A2Page page, final HansokuUserDto huDto, boolean allFlg, boolean isZeinuki, List<GoodsSectionDto> gsItems) throws ParseException{

		//会計期間を取得
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(huDto.getCompanyCd(),page.accountingPeriod);

		Timestamp startDate = GrDate.dateToTimestamp(apDto.getBeginning());
		Timestamp endDate;
		int nowDateInt = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMMdd"));
		int apEndingInt = Integer.valueOf(GrDate.dateToStr(apDto.getEnding(), "yyyyMMdd"));
		if(apEndingInt < nowDateInt){
			endDate = GrDate.dateToTimestamp(apDto.getEnding());
		}else{
			endDate = GrDate.dateToTimestamp(GrDate.addDate(GrDate.getSysDate(), -1));
		}

		//page.realTimeSummaryFlg = this.isRealTimeSummary(huDto.getCompanyCd(), GrDate.timestampToStr(startDate, "yyyyMMdd"));

		List<TenpoJissekiDto> tjItems;
		List<TenpoJissekiGroupDto> lstJissekiGroupDto;
/*
		if(page.realTimeSummaryFlg){

			//売上テンポラリ作成
			this.tenpoJissekiDao.createSalesTemp(huDto.getCompanyCd(), null, true, startDate, endDate);
			this.tenpoJissekiDao.createSalesTempPkey();
			this.tenpoJissekiDao.createIdxSalesTemp1();

			//商品テンポラリ作成
			this.tenpoJissekiDao.createGoodsOfPeriodTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createGoodsOfPeriodTempPkey();

			//売上明細テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createSalesDetailsTempPkey();
			this.tenpoJissekiDao.createIdxSalesDetailsTemp1();

			//スタッフ予約テンポラリ作成
			this.tenpoJissekiDao.createReservationStaffTemp();
			this.tenpoJissekiDao.createReservationStaffTempPkey();
			this.tenpoJissekiDao.createIdxReservationStaffTemp1();

			//スタッフ売上テンポラリ作成（スタッフ売上予約テンポラリ作成でインデックスを使ってくれなくなるので主キー作成を下にずらしてます）
			this.tenpoJissekiDao.createSalesStaffTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createIdxSalesStaffTemp1();

			//スタッフ売上予約テンポラリ作成
			this.tenpoJissekiDao.createSalesStaffReservationTemp();
			this.tenpoJissekiDao.createSalesStaffReservationTempPkey();
			this.tenpoJissekiDao.createIdxSalesStaffReservationTemp1();

			//スタッフ売上テンポラリ主キー作成
			this.tenpoJissekiDao.createSalesStaffTempPkey();

			//売上明細-スタッフ売上予約結合テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsSalesStaffReservationTemp();
			this.tenpoJissekiDao.createSalesDetailsSalesStaffReservationTempPkey();

			//売上明細-スタッフ予約結合テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsReservationStaffTemp();
			this.tenpoJissekiDao.createSalesDetailsReservationStaffTempPkey();

			//店舗テンポラリ作成
			if(allFlg){
				this.tenpoJissekiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), 0, 0);
			}else{
				this.tenpoJissekiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1));
			}
			this.tenpoJissekiDao.createTenpoTempPkey();

			//年別売上実績取得
			tjItems = this.tenpoJissekiDao.selectTenpoJisseki();

			//テンポラリテーブル削除
			this.tenpoJissekiDao.deleteSalesTemp();
			this.tenpoJissekiDao.deleteGoodsOfPeriodTemp();
			this.tenpoJissekiDao.deleteSalesDetailsTemp();
			this.tenpoJissekiDao.deleteReservationStaffTemp();
			this.tenpoJissekiDao.deleteSalesStaffTemp();
			this.tenpoJissekiDao.deleteSalesStaffReservationTemp();
			this.tenpoJissekiDao.deleteSalesDetailsSalesStaffReservationTemp();
			this.tenpoJissekiDao.deleteSalesDetailsReservationStaffTemp();
			this.tenpoJissekiDao.deleteTenpoTemp();

			// 部門ごとの売上を取得する
			lstJissekiGroupDto = tenpoJissekiGroupDao.selectSectionJisseki(
					huDto.getCompanyCd()
					, Integer.valueOf(page.schTenpoGroup)
					, GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd")
					, isZeinuki);
		}else{
*/
			//売上集計作成
			//this.createSalesDailySummary(huDto.getCompanyCd(), null, GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), huDto.getHaUserId());

			//月別売上実績取得 Hmma021A2PageにticketUsedがないためdispTicketUsedはfalse固定にする
			tjItems = this.tenpoJissekiDao.selectTenpoJisseki2(
					huDto.getCompanyCd()
					, Integer.valueOf(page.schTenpoGroup)
					, GrDate.timestampToStr(startDate, "yyyyMMdd")
					, GrDate.timestampToStr(endDate, "yyyyMMdd")
					, isZeinuki, false);

			// 部門ごとの売上を取得する
			lstJissekiGroupDto = tenpoJissekiGroupDao.selectSectionJissekiSummary(
					huDto.getCompanyCd()
					, Integer.valueOf(page.schTenpoGroup)
					, GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd")
					, isZeinuki);

//		}

		for (TenpoJissekiDto dto : tjItems) {

			// 部門毎の売上を設定する
			// 値を初期化
			List<Integer> lstSectionSales = new ArrayList<Integer>();
			for(int i = 0; i < gsItems.size(); i++) lstSectionSales.add(0);

			int index = 0;
			for(GoodsSectionDto dtoSec : gsItems) {

				for(TenpoJissekiGroupDto dtoJissekiGrp : lstJissekiGroupDto) {
					if(dto.getThOfficeCd().equals(dtoJissekiGrp.getOfficeCd())
							&& dtoSec.getSectionCd().equals(dtoJissekiGrp.getSectionCd())) {
						lstSectionSales.set(index, dtoJissekiGrp.getSellGroupSales());
						break;
					}
				}
				index++;
			}

			dto.setGoodsSectionSalesItems(lstSectionSales);

			// 技術単価
			if (dto.getGijutsuUriage() > 0
					&& dto.getGijutsuKyakusu() > 0) {
				dto.setGijutsuTanka(
						new BigDecimal(dto.getGijutsuUriage()
								/ dto.getGijutsuKyakusu()));
			} else {
				dto.setGijutsuTanka(BigDecimal.ZERO);
			}
			// 店販単価
			if (dto.getTenpanUriage() > 0
					&& dto.getTenpanKyakusu() > 0) {
				dto.setTenpanTanka(
						new BigDecimal(dto.getTenpanUriage()
								/ dto.getTenpanKyakusu()));
			} else {
				dto.setTenpanTanka(BigDecimal.ZERO);
			}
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
			dto.setUriageStartDate(startDate);
			dto.setUriageEndDate(endDate);

		}
		return tjItems;
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectJissekiCnt(Hmma021A2Page page, HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}
	public AccountingPeriodDto selectById(final Integer companyCd, Integer apNo) {
		return accountingPeriodDao.selectById(companyCd, apNo);
	}
}
