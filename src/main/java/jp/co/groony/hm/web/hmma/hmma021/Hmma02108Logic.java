/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.util.GrDate;


/**
 * 会計別売上－年別－グラフ
 * @author matuda
 *
 */
public class Hmma02108Logic extends  Hmma021Logic {

//	/**
//	 * 検索キーによる　売上テーブル主キー返品フラグ仕様変更時未使用の為コメント09-12-16 matuda
//	 * @param SalesSKey
//	 */
//	public List<SalesExpDto> getSalesGrpByDay( SalesSKey skey ){
//
//		return this.salesExpDao.selGroupByDay(skey);
//	}

	/**
	 * 指定年の月をリストに格納
	 * @return
	 */
	protected List<AnalyzeDataDto> setAnalyzeTermMonth( final Integer companyCd, final Integer apNo ) {

		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();

		//会計期間から月一覧を取得
		List<Date> monthly = this.accountingPeriodDao.selectAccountingPeriodMonthly(companyCd,apNo);

		//月一覧を設定
		for(Date month : monthly){
			AnalyzeDataDto anaDto = new AnalyzeDataDto(GrDate.dateToTimestamp(month),null,null,false);
			anaDto.setOpenMonthly( GrDate.dateToStr(month, HmConst.FORMAT_YYYYMM) );
			unitPriceList.add(anaDto);
		}

		return unitPriceList;
	}


	/**
	 * 年間の売上リスト取得
	 *Hmma02207Logic
	 */
	public List<AnalyzeDataDto> getAnalyzeDataInfoYear( final Integer companyCd, final Integer officeCd, final Integer selApNo, boolean posKbn, boolean isZeinuki) {
//		this.totalSalGroupCount = 0L;
//		this.totalSalHeadCount = 0L;
//		this.totalSalTotal = 0L;
		// 指定期間分の月をリストに格納
		final List<AnalyzeDataDto> analyzeDataList =
			this.setAnalyzeTermMonth( companyCd, selApNo );

		calculateSalesByMonth(companyCd, officeCd, isZeinuki, analyzeDataList);

		return analyzeDataList;
	}

	/**
	 * 年間の売上リスト取得
	 *Hmma02207Logic
	 */
	public List<AnalyzeDataDto> getAnalyzeDataInfoYear2( final Integer companyCd, final Integer officeCd, final Date startDate, final Date endDate, boolean posKbn, boolean isZeinuki) {
		//指定期間分の月をリストに格納
		final List<AnalyzeDataDto> analyzeDataList = new ArrayList<AnalyzeDataDto>();

		Calendar targetCalYm = Calendar.getInstance();
		targetCalYm.setTime(startDate);
		Calendar calToYm = Calendar.getInstance();
		calToYm.setTime(endDate);
		int endYm = Integer.parseInt(GrDate.dateToStr(endDate, "yyyyMM"));

		int targetYm = 999999;
		do {
			AnalyzeDataDto anaDto = new AnalyzeDataDto(GrDate.calendarToTimestamp(targetCalYm), null, null, false);
			anaDto.setOpenMonthly( GrDate.dateToStr(GrDate.calendarToDate(targetCalYm), HmConst.FORMAT_YYYYMM) );

			// 年月リストに追加
			analyzeDataList.add(anaDto);

			// 次の対象年月へ
			targetCalYm.add(Calendar.MONTH, 1);
			targetYm = Integer.parseInt(GrDate.dateToStr(GrDate.calendarToDate(targetCalYm), "yyyyMM"));

		} while (targetYm < endYm || targetYm == endYm);

		calculateSalesByMonth(companyCd, officeCd, isZeinuki, analyzeDataList);

		return analyzeDataList;
	}


	private void calculateSalesByMonth(final Integer companyCd, final Integer officeCd, boolean isZeinuki,
			final List<AnalyzeDataDto> analyzeDataList) {
		SalesSKey ske = new SalesSKey();
		//会社コードセット
		ske.setSchCompanyCd(companyCd);
		//支店コード（店舗コード）
		ske.setSchOfficeCd(officeCd);
		//新規・リピート取得フラグ
		ske.setFirstAndRepeaterFlg(true);
		//税抜フラグ
		ske.setIsZeinuki(isZeinuki);

		//集計開始
		for( AnalyzeDataDto adDto : analyzeDataList ) {
			 try {
					//検索月セット
					ske.setSchOpenMonth(GrDate.dateToStr(adDto.getUpSalesDate(), HmConst.FORMAT_YYYYMM));
					//検索フォーマット
					ske.setFormat(HmConst.FORMAT_YYYYMM);

					//集計営業日セット
					SalesExpDto salDto = this.salesExpDao.selectSalesSum(ske, isDbVerUnder9());

					if(  null == salDto.getSalHeadCountSum() ) {
						//小計に0セット
						adDto.setSumSalGroupCount( 0L );
						adDto.setSumSalHeadCount( 0L );
						adDto.setSumSalTotal( 0L );
						adDto.setSumSalFirstHeadCount( 0L );
						adDto.setSumSalRepeaterHeadCount( 0L );
						adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
					} else {
						//小計にセット
						adDto.setSumSalGroupCount( salDto.getSalGroupCountSum() );
						adDto.setSumSalHeadCount( salDto.getSalHeadCountSum() );
						adDto.setSumSalTotal( salDto.getSalTotalSum() );
						adDto.setSumSalFirstHeadCount( salDto.getSalFirstHeadCountSum() );
						adDto.setSumSalRepeaterHeadCount( salDto.getSalRepeaterHeadCountSum() );
						adDto.setSumSalTotalPerHeadCnt( salDto.getSalTotalPerHeadCnt() );
						//合計に加算
//						this.totalSalGroupCount = this.totalSalGroupCount + salDto.getSalGroupCountSum();
//						this.totalSalHeadCount = this.totalSalHeadCount + salDto.getSalHeadCountSum();
//						this.totalSalTotal = this.totalSalTotal + salDto.getSalTotalSum();
					}
				} catch (Exception e) {
					//小計に0セット
					adDto.setSumSalGroupCount( 0L );
					adDto.setSumSalHeadCount( 0L );
					adDto.setSumSalTotal( 0L );
					adDto.setSumSalFirstHeadCount( 0L );
					adDto.setSumSalRepeaterHeadCount( 0L );
					adDto.setSumSalTotalPerHeadCnt( new BigDecimal(0) );
				}

		}
	}

}
