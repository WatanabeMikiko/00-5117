/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDailySalesJissekiTotaleDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.util.GrDate;


/**
 * 商品別売上集計表－日別
 * @author T.Ohuchi
 *
 */
public class Hmma021F1Logic extends Hmma021PdfLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*
	 * 商品別日別売上集計TBL DAO（画面用）
	 */
	public GoodsDailySalesJissekiTotaleExpDao goodsDailySalesJissekiTotaleExpDao;

	/*
	 * 商品別日別売上集計TBL DAO
	 */
	public GoodsDailySalesJissekiTotaleDao goodsDailySalesTotaleDao;

	/* Add start n.shinki 日本ビューティ対応 */
	/*
	 * 税率マスタ DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;
	/* Add end n.shinki 日本ビューティ対応 */
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 比較表取得
	 * @param page
	 * @return
	 */
	protected List<HikakuJissekiDto> goodsHikakuListDataSet(
			Integer companyCd,
			Integer officeCd,
			String schGoodsGroup,
			Integer cutGdsGoodsNameSize,
			SalesSKey skey1,
			Integer tenpoGroupNo,
			String selGdsGoodsId,
			boolean isZeinuki){

//		//商品グループは必須
//		if (schGoodsGroup == null) {
//			return null;
//		}

		//比較表合計
		this.totalCountClear();
		//比較表最大値初期化
		this.maxDataClear();

		String openDate1 = GrDate.dateToStr(skey1.getSchOpenDate(), "yyyyMMdd");

		List<HikakuJissekiDto> hikakuLis =
			goodsDailySalesJissekiTotaleExpDao.selectJissekiTotal(companyCd, null, schGoodsGroup, cutGdsGoodsNameSize, openDate1, tenpoGroupNo, selGdsGoodsId, isZeinuki);

//		//日付ごとの販売数合計
//		this.totalCount1 = goodsDailySalesJissekiTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
//		//日ごとの最大販売数
//		this.max1 = goodsDailySalesJissekiTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
//
//		this.totalCount2 = goodsDailySalesJissekiTotaleExpDao.getSumAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);
//
//		//日ごとの最大販売数
//		this.max2 = goodsDailySalesJissekiTotaleExpDao.getMaxAmountByOpenDate(companyCd, officeCd, schGoodsGroup, openDate1);


		return hikakuLis;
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

	/**
	 * 店舗グループ取得処理
	 *
	 */
	protected  List<HikakuJissekiDto> getTenpoGroup021F1Items(
			Integer companyCd,
			Integer officeCd,
			String schGoodsGroup,
			Integer cutGdsGoodsNameSize,
			SalesSKey skey1,
			Integer tenpoGroupNo){


		//店舗グループリスト取得
		String openDate1 = GrDate.dateToStr(skey1.getSchOpenDate(), "yyyyMMdd");

		List<HikakuJissekiDto> tenpoGrpNameLis =
			goodsDailySalesJissekiTotaleExpDao.selectJissekiTotalTenpoGroup(companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize, openDate1, tenpoGroupNo);

		return tenpoGrpNameLis;

	}

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 日次明細情報取得
	 * @param companyCd 会社コード
	 * @param outputDate 出力年月日
	 * @param startUniqNo 開始通し番号
	 * @return
	 */
	public List<HikakuJissekiDto> selectDailyDetailInfo(Integer companyCd, String outputDate){

		//日次明細取得
		List<HikakuJissekiDto> srthItems = null;
		srthItems = this.goodsDailySalesJissekiTotaleExpDao.selectJissekiTotalToNitijiCsv(companyCd,outputDate.replaceAll("/",""));

		return srthItems;
	}
	/* Add end n.shinki 日本ビューティ対応 */
}
