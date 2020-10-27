/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.GoodsMonthlySalesTotaleDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;


/**
 * 商品別売上－年別
 * @author matuda
 *
 */
public class Hmma02117Logic extends Hmma021PdfLogic {



	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 商品別月別売上集計TBL DAO（画面用）
	 */
	public GoodsMonthlySalesTotaleExpDao goodsMonthlySalesTotaleExpDao;

	/**
	 * 商品別月別売上集計TBL DAO
	 */
	public GoodsMonthlySalesTotaleDao goodsMonthlySalesTotaleDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/**
//	 * 比較表取得
//	 * @param page
//	 * @return
//	 */
//	protected List<HikakuDto> goodsHikakuListDataSet(
//			Integer companyCd,
//			Integer officeCd,
//			String schGoodsGroup,
//			Integer cutGdsGoodsNameSize,
//			SalesSKey skey1,
//			SalesSKey skey2 ,
//			SalesSKey skey3 ,
//			SalesSKey skey4 ,
//			SalesSKey skey5 ){
//
//		return goodsHikakuListDataSet(companyCd,officeCd,schGoodsGroup,cutGdsGoodsNameSize,skey1,skey2,skey3,skey4,skey5,null,null);
//
//	}

	/**
	 * 比較表取得
	 * @param page
	 * @return
	 * @throws ParseException
	 */
	protected List<HikakuDto> goodsHikakuListDataSet(
			Integer companyCd,
			Integer officeCd,
			String schGoodsGroup,
			Integer cutGdsGoodsNameSize,
			SalesSKey skey1,
			SalesSKey skey2 ,
			SalesSKey skey3 ,
			SalesSKey skey4 ,
			SalesSKey skey5 ,
			String sortType02117,
			String selTabNo,
			boolean isZeinuki) throws ParseException{

		//商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String startOpenMonth1 = "190001";
		String endOpenMonth1 = "190001";
		if (skey1 != null) {
    		startOpenMonth1 = GrDate.dateToStr(skey1.getStartOpenDate(), "yyyyMM");
    		endOpenMonth1 = GrDate.dateToStr(skey1.getEndOpenDate(), "yyyyMM");
		}
		String startOpenMonth2 = "190001";
		String endOpenMonth2 = "190001";
		if (skey2 != null) {
    		startOpenMonth2 = GrDate.dateToStr(skey2.getStartOpenDate(), "yyyyMM");
    		endOpenMonth2 = GrDate.dateToStr(skey2.getEndOpenDate(), "yyyyMM");
		}

		String startOpenMonth3 = "190001";
		String endOpenMonth3 = "190001";
		if (skey3 != null) {
    		startOpenMonth3 = GrDate.dateToStr(skey3.getStartOpenDate(), "yyyyMM");
    		endOpenMonth3 = GrDate.dateToStr(skey3.getEndOpenDate(), "yyyyMM");
		}

		String startOpenMonth4 = null;
		String endOpenMonth4 = null;
		String startOpenDate4 = null;
		String endOpenDate4 = null;
		if (skey4 != null) {
			startOpenMonth4 = GrDate.dateToStr(skey4.getStartOpenDate(), "yyyyMM");
			Date dailyStartOpenDate = this.getAccountingPeriodDouzikiDailyStartOpenDate(companyCd, skey4.getEndOpenDate());
			if(dailyStartOpenDate != null){
				endOpenMonth4 = GrDate.dateToStr(GrDate.addDate(dailyStartOpenDate, -1), "yyyyMM");
				startOpenDate4 = GrDate.dateToStr(dailyStartOpenDate, "yyyyMMdd");
				endOpenDate4 = GrDate.dateToStr(skey4.getEndOpenDate(), "yyyyMMdd");
			}else{
				endOpenMonth4 = GrDate.dateToStr(skey4.getEndOpenDate(), "yyyyMM");
			}
		}

		String startOpenMonth5 = null;
		String endOpenMonth5 = null;
		String startOpenDate5 = null;
		String endOpenDate5 = null;
		if (skey5 != null) {
			startOpenMonth5 = GrDate.dateToStr(skey5.getStartOpenDate(), "yyyyMM");
			Date dailyStartOpenDate = this.getAccountingPeriodDouzikiDailyStartOpenDate(companyCd, skey5.getEndOpenDate());
			if(dailyStartOpenDate != null){
				endOpenMonth5 = GrDate.dateToStr(GrDate.addDate(dailyStartOpenDate, -1), "yyyyMM");
				startOpenDate5 = GrDate.dateToStr(dailyStartOpenDate, "yyyyMMdd");
				endOpenDate5 = GrDate.dateToStr(skey5.getEndOpenDate(), "yyyyMMdd");
			}else{
				endOpenMonth5 = GrDate.dateToStr(skey5.getEndOpenDate(), "yyyyMM");
			}
		}

		List<HikakuDto> hikakuLis = goodsMonthlySalesTotaleExpDao.selectTotalTerm(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				startOpenMonth1, endOpenMonth1, startOpenMonth2, endOpenMonth2, startOpenMonth3, endOpenMonth3,
				startOpenMonth4, endOpenMonth4, startOpenDate4, endOpenDate4,
				startOpenMonth5, endOpenMonth5, startOpenDate5, endOpenDate5
				,sortType02117, selTabNo, isZeinuki);

		//日付ごとの販売数合計
		this.totalCount1 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth1, endOpenMonth1);
		this.totalCount2 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth2, endOpenMonth2);
		this.totalCount3 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth3, endOpenMonth3);
		//日ごとの最大販売数
		this.max1 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth1, endOpenMonth1);
		this.max2 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth2, endOpenMonth2);
		this.max3 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDateTerm(companyCd, officeCd, schGoodsGroup, startOpenMonth3, endOpenMonth3);

		return hikakuLis;
	}

	/**
	 * 商品別月別のリアルタイム集計
	 * @param companyCd
	 */
	public void goodsMonthlySalesTotal(Integer companyCd) {

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsMonthlyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsMonthlySalesTotaleDao.updateTotal(targetUpdDateStr, companyCd);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsMonthlySalesTotaleDao.insertTotal(targetUpdDateStr, companyCd);

    		//購入客数更新
    		goodsMonthlySalesTotaleDao.updateHeadCount(targetUpdDateStr, companyCd);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsMonthlySalesTotaleFlg(targetUpdDateStr, companyCd);
		}
	}

	public String createPdf(
			String haUserName,
			String selectTenpoGroupName,
			String tmpFolder,
			String title,
			List<HikakuDto> hikakuItems,
			String hikakuDate1,
			String hikakuDate2,
			String hikakuDate3,
			String hikakuDate4,
			String hikakuDate5,
			String hikakuDateName,
			String hikakuDateName1,
			String hikakuDateName2,
			String hikakuDateName3,
			String hikakuDateName4,
			String hikakuDateName5,
			String kbnTitle,
			String hikakuName,
			int mFontSize,
			int columnCnt,
			int[] table_width,
			boolean goodsFlg,
			boolean posKbn, boolean douzikiFlag) throws Exception{

		return createPdf(haUserName, selectTenpoGroupName, tmpFolder, title,
				hikakuItems, hikakuDate1, hikakuDate2, hikakuDate3, hikakuDate4, hikakuDate5, hikakuDateName,
				hikakuDateName1, hikakuDateName2, hikakuDateName3, hikakuDateName4, hikakuDateName5, kbnTitle,
				hikakuName, mFontSize, columnCnt, table_width, goodsFlg, posKbn, false, douzikiFlag);
	}

}
