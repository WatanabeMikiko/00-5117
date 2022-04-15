/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;



/**
 * 日別店舗実績集計表 ロジック
 * @author t.yasojima
 *
 */
public class Hmma021A0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗実績集計表Dao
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
	 * 日別店舗実績集計表取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @param allFlg
	 * @param isZeinuki
	 * @param gsItems
	 * @return
	 */
	public List<TenpoJissekiDto> selectJisseki(
			final Hmma021A0Page page, final HansokuUserDto huDto, boolean allFlg, boolean isZeinuki
			,List<GoodsSectionDto> gsItems, boolean dispTicketUsed){

		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(GrDate.dateToTimestamp(page.kijyunDate)), "HOUR");

		//page.realTimeSummaryFlg = this.isRealTimeSummary(huDto.getCompanyCd(), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"));

		List<TenpoJissekiDto> tjItems;
		List<TenpoJissekiGroupDto> lstJissekiGroupDto;
/*
		if(page.realTimeSummaryFlg){

			//売上テンポラリ作成
			this.tenpoJissekiDao.createSalesTemp(huDto.getCompanyCd(), jissekiDate, false, null, null);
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

			//日別店舗実績集計表取得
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
					, GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd")
					, isZeinuki);
		}else{
*/
			//売上集計作成
			//this.createSalesDailySummary(huDto.getCompanyCd(), null, GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), huDto.getHaUserId());

			//月別売上実績取得
			tjItems = this.tenpoJissekiDao.selectTenpoJisseki2(
					huDto.getCompanyCd()
					, Integer.valueOf(page.schTenpoGroup)
					, GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd")
					, isZeinuki, dispTicketUsed);

			// 部門ごとの売上を取得する
			lstJissekiGroupDto = tenpoJissekiGroupDao.selectSectionJissekiSummary(
					huDto.getCompanyCd()
					, Integer.valueOf(page.schTenpoGroup)
					, GrDate.timestampToStr(jissekiDate, "yyyyMMdd"), GrDate.timestampToStr(jissekiDate, "yyyyMMdd")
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
			dto.setUriageStartDate(jissekiDate);
			dto.setUriageEndDate(jissekiDate);

			// 技術売上(チケット抜き）
			dto.setGijutsuTicketnukiUriage(dto.getGijutsuUriage() - dto.getTicketUriage());

			// 技術客数(チケット抜き）
			dto.setGijutsuTicketnukiKyakusu(dto.getGijutsuKyakusu() - dto.getTicketKyakusu());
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
	@Override
	public int selectJissekiCnt(final Hmma021A0Page page, final HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
	}
}
