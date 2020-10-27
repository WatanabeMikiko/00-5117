/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDailySalesTotaleDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.util.GrDate;


/**
 * 商品別売上－日別
 * @author matuda
 *
 */
public class Hmma02113Logic extends Hmma021PdfLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*
	 * 商品別日別売上集計TBL DAO（画面用）
	 */
	public GoodsDailySalesTotaleExpDao goodsDailySalesTotaleExpDao;

	/*
	 * 商品別日別売上集計TBL DAO
	 */
	public GoodsDailySalesTotaleDao goodsDailySalesTotaleDao;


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
	 * 比較表取得 検索条件にソート順追加
	 * @param page
	 * @return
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
			SalesSKey skey5,
			String sortType02113,
			String selTabNo,
			boolean isZeinuki,
			int dispCntFrom, int dispCnt){

		//商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openDate1 = GrDate.dateToStr(skey1.getSchOpenDate(), "yyyyMMdd");
		String openDate2 = GrDate.dateToStr(skey2.getSchOpenDate(), "yyyyMMdd");
		String openDate3 = GrDate.dateToStr(skey3.getSchOpenDate(), "yyyyMMdd");
		String openDate5 = GrDate.dateToStr(skey5.getSchOpenDate(), "yyyyMMdd");

		List<HikakuDto> hikakuLis = goodsDailySalesTotaleExpDao.selectTotal(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openDate1,openDate2, openDate3,openDate5
				,sortType02113, selTabNo, isZeinuki, dispCntFrom, dispCnt);

		//日付ごとの販売数合計
		this.totalCount1 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
		this.totalCount2 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate2);
		this.totalCount3 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate3);
		this.totalCount5 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate5);
		//日ごとの最大販売数
		this.max1 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
		this.max2 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate2);
		this.max3 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate3);
		this.max5 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate5);

		return hikakuLis;
	}

	/**
	 * エクスポート用比較表取得 検索条件にソート順追加
	 * @param page
	 * @return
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
			SalesSKey skey5,
			String sortType02113,
			String selTabNo,
			boolean isZeinuki){

		//商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openDate1 = GrDate.dateToStr(skey1.getSchOpenDate(), "yyyyMMdd");
		String openDate2 = GrDate.dateToStr(skey2.getSchOpenDate(), "yyyyMMdd");
		String openDate3 = GrDate.dateToStr(skey3.getSchOpenDate(), "yyyyMMdd");
		String openDate5 = GrDate.dateToStr(skey5.getSchOpenDate(), "yyyyMMdd");

		List<HikakuDto> hikakuExpLis = goodsDailySalesTotaleExpDao.selectTotalExport(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openDate1,openDate2, openDate3,openDate5
				,sortType02113, selTabNo, isZeinuki);

		//日付ごとの販売数合計
		this.totalCount1 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
		this.totalCount2 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate2);
		this.totalCount3 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate3);
		this.totalCount5 = goodsDailySalesTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate5);
		//日ごとの最大販売数
		this.max1 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
		this.max2 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate2);
		this.max3 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate3);
		this.max5 = goodsDailySalesTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate5);

		return hikakuExpLis;
	}

	/**
	 * 商品別日別のリアルタイム集計
	 * @param companyCd
	 */
	public void goodsDailySalesTotal(Integer companyCd) {
		if (hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			return;
		}

		//処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsDailyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
    		String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

    		//集計データが存在する未集計売上(当日売上、返品)
    		goodsDailySalesTotaleDao.updateTotal(targetUpdDateStr, companyCd);

    		//集計データが存在しない未集計売上（新規売上）
    		goodsDailySalesTotaleDao.insertTotal(targetUpdDateStr, companyCd);

    		//処理した売上データの集計済みフラグを更新
    		salesDetailsDao.updateGoodsDailySalesTotaleFlg(targetUpdDateStr, companyCd);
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
			String hikakuDate5,
			String hikakuDateName,
			String hikakuDateName1,
			String hikakuDateName2,
			String hikakuDateName3,
			String hikakuDateName5,
			String kbnTitle,
			String hikakuName,
			int mFontSize,
			int columnCnt,
			int[] table_width,
			boolean goodsFlg,
			boolean posKbn) throws Exception{

		return createPdf(haUserName, selectTenpoGroupName, tmpFolder, title,
				hikakuItems, hikakuDate1, hikakuDate2, hikakuDate3, hikakuDate5, hikakuDateName,
				hikakuDateName1, hikakuDateName2, hikakuDateName3, hikakuDateName5, kbnTitle,
				hikakuName, mFontSize, columnCnt, table_width, goodsFlg, posKbn, false);
	}

	/**
	 * 売上集計件数の取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public int getSelectTotalCount(Integer companyCd,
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

		String openDate1 = GrDate.dateToStr(skey1.getSchOpenDate(), "yyyyMMdd");
		String openDate2 = GrDate.dateToStr(skey2.getSchOpenDate(), "yyyyMMdd");
		String openDate3 = GrDate.dateToStr(skey3.getSchOpenDate(), "yyyyMMdd");
		String openDate5 = GrDate.dateToStr(skey5.getSchOpenDate(), "yyyyMMdd");

		return goodsDailySalesTotaleExpDao.selectTotalCount(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				openDate1,openDate2, openDate3,openDate5
				,sortType02113, selTabNo, isZeinuki);
	}
}
