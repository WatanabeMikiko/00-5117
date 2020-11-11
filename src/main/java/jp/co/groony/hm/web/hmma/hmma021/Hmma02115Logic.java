/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.GoodsMonthlySalesTotaleDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;


/**
 * 商品別売上－月別
 * @author matuda
 *
 */
public class Hmma02115Logic extends Hmma021PdfLogic {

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
			String sortType02115,
			String selTabNo,
			boolean isZeinuki,
			int dispCntFrom, int dispCnt) throws ParseException{

		//商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		String openMonth2 = skey2.getSchOpenMonth().replaceAll("/", "");
		String openMonth3 = skey3.getSchOpenMonth().replaceAll("/", "");

		String startOpenDate4 = null;
		String endOpenDate4 = null;
		if(skey4 != null){
			startOpenDate4 = GrDate.dateToStr(skey4.getStartOpenDate(), "yyyyMMdd");
			endOpenDate4 = GrDate.dateToStr(skey4.getEndOpenDate(), "yyyyMMdd");
		}
		String startOpenDate5 = null;
		String endOpenDate5 = null;
		if(skey5 != null){
			startOpenDate5 = GrDate.dateToStr(skey5.getStartOpenDate(), "yyyyMMdd");
			endOpenDate5 = GrDate.dateToStr(skey5.getEndOpenDate(), "yyyyMMdd");
		}

//		List<HikakuDto> hikakuLis = goodsMonthlySalesTotaleExpDao.selectTotal(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
//				openMonth1, openMonth2, openMonth3
//				,sortType02115, selTabNo);

		DaysOfMonth daysOfMonthVo = new DaysOfMonth();
		try {
			daysOfMonthVo.setDaysOfMonth(openMonth1);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		List<HikakuDto> hikakuLis = null;
		try {
		// 月初～月末のデータを取得する際のFUNCTIONの引数で日付にたいしては「YYYYMMDD」形式の為、ここで変換
		skey1.setOpenMonth2Day();
		goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp1(companyCd, officeCd, skey1.getStartOpenDate(), skey1.getEndOpenDate());
		goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp2();
			goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp2Pkey();
		daysOfMonthVo.convertDaysToyyyyMMdd();
			hikakuLis = goodsMonthlySalesTotaleExpDao.selectTotal2(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openMonth1, openMonth2, openMonth3,
				startOpenDate4, endOpenDate4, startOpenDate5, endOpenDate5
				,sortType02115, selTabNo, daysOfMonthVo, isZeinuki, dispCntFrom, dispCnt);
		} finally {
		goodsMonthlySalesTotaleExpDao.deleteGoodsDailySalesTotaleTemp1();
		goodsMonthlySalesTotaleExpDao.deleteGoodsDailySalesTotaleTemp2();
		}

		//日付ごとの販売数合計
		this.totalCount1 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth1);
		this.totalCount2 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth2);
		this.totalCount3 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth3);
		this.totalCount4 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate4, endOpenDate4);
		this.totalCount5 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate5, endOpenDate5);
		//日ごとの最大販売数
		this.max1 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth1);
		this.max2 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth2);
		this.max3 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth3);
		this.max4 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate4, endOpenDate4);
		this.max5 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate5, endOpenDate5);

		return hikakuLis;
	}

	/**
	 * 比較表取得
	 * @param page
	 * @return
	 * @throws ParseException
	 */
	protected List<HikakuDto> goodsHikakuListExpDataSet(
			Integer companyCd,
			Integer officeCd,
			String schGoodsGroup,
			Integer cutGdsGoodsNameSize,
			SalesSKey skey1,
			SalesSKey skey2 ,
			SalesSKey skey3 ,
			SalesSKey skey4 ,
			SalesSKey skey5 ,
			String sortType02115,
			String selTabNo,
			Boolean isZeinuki) throws ParseException{

		//商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		String openMonth2 = skey2.getSchOpenMonth().replaceAll("/", "");
		String openMonth3 = skey3.getSchOpenMonth().replaceAll("/", "");

		String startOpenDate4 = null;
		String endOpenDate4 = null;
		if(skey4 != null){
			startOpenDate4 = GrDate.dateToStr(skey4.getStartOpenDate(), "yyyyMMdd");
			endOpenDate4 = GrDate.dateToStr(skey4.getEndOpenDate(), "yyyyMMdd");
		}
		String startOpenDate5 = null;
		String endOpenDate5 = null;
		if(skey5 != null){
			startOpenDate5 = GrDate.dateToStr(skey5.getStartOpenDate(), "yyyyMMdd");
			endOpenDate5 = GrDate.dateToStr(skey5.getEndOpenDate(), "yyyyMMdd");
		}

//		List<HikakuDto> hikakuLis = goodsMonthlySalesTotaleExpDao.selectTotal(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
//				openMonth1, openMonth2, openMonth3
//				,sortType02115, selTabNo);

		DaysOfMonth daysOfMonthVo = new DaysOfMonth();
		try {
			daysOfMonthVo.setDaysOfMonth(openMonth1);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		List<HikakuDto> hikakuLis = null;
		try {
		// 月初～月末のデータを取得する際のFUNCTIONの引数で日付にたいしては「YYYYMMDD」形式の為、ここで変換
		skey1.setOpenMonth2Day();
		goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp1(companyCd, officeCd, skey1.getStartOpenDate(), skey1.getEndOpenDate());
		goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp2();
			goodsMonthlySalesTotaleExpDao.createGoodsDailySalesTotaleTemp2Pkey();
		daysOfMonthVo.convertDaysToyyyyMMdd();
			hikakuLis = goodsMonthlySalesTotaleExpDao.selectTotalExport2(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openMonth1, openMonth2, openMonth3,
				startOpenDate4, endOpenDate4, startOpenDate5, endOpenDate5
				,sortType02115, selTabNo, daysOfMonthVo, isZeinuki);
		} finally {
		goodsMonthlySalesTotaleExpDao.deleteGoodsDailySalesTotaleTemp1();
		goodsMonthlySalesTotaleExpDao.deleteGoodsDailySalesTotaleTemp2();
		}

		//日付ごとの販売数合計
		this.totalCount1 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth1);
		this.totalCount2 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth2);
		this.totalCount3 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth3);
		this.totalCount4 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate4, endOpenDate4);
		this.totalCount5 = goodsMonthlySalesTotaleExpDao.getSumAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate5, endOpenDate5);
		//日ごとの最大販売数
		this.max1 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth1);
		this.max2 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth2);
		this.max3 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openMonth3);
		this.max4 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate4, endOpenDate4);
		this.max5 = goodsMonthlySalesTotaleExpDao.getMaxAmountByOpenDatePeriod(companyCd, officeCd, schGoodsGroup, startOpenDate5, endOpenDate5);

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
			boolean posKbn,
			boolean douzikiFlag) throws Exception{

		return createPdf(haUserName, selectTenpoGroupName, tmpFolder, title,
				hikakuItems, hikakuDate1, hikakuDate2, hikakuDate3, hikakuDate4, hikakuDate5, hikakuDateName,
				hikakuDateName1, hikakuDateName2, hikakuDateName3, hikakuDateName4, hikakuDateName5, kbnTitle,
				hikakuName, mFontSize, columnCnt, table_width, goodsFlg, posKbn, true, douzikiFlag);
	}

	/**
	 * 売上集計件数の取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public int getSelectTotal2Count(Integer companyCd,
					Integer officeCd,
					String schGoodsGroup,
					Integer cutGdsGoodsNameSize,
					SalesSKey skey1,
					SalesSKey skey2 ,
					SalesSKey skey3 ,
					SalesSKey skey4 ,
					SalesSKey skey5,
					String sortType02113,
					String selTabNo,
					boolean isZeinuki){

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		String openMonth2 = skey2.getSchOpenMonth().replaceAll("/", "");
		String openMonth3 = skey3.getSchOpenMonth().replaceAll("/", "");

		return goodsMonthlySalesTotaleExpDao.selectTotal2Count(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openMonth1,openMonth2, openMonth3
				,sortType02113, selTabNo, isZeinuki);
	}
}
