/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021F2;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsMonthlySalesJissekiTotaleExpDao;
import jp.co.groony.hm.dao.GoodsMonthlySalesjissekiTotaleDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.util.GrDate;

/**
 * 商品別売上集計表－月別
 * 
 * @author T.Ohuchi
 *
 */
public class Hmma021F2Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 商品別月別売上集計TBL DAO（画面用）
	 */
	public GoodsMonthlySalesJissekiTotaleExpDao goodsMonthlySalesJissekiTotaleExpDao;

	/**
	 * 商品別月別売上集計TBL DAO
	 */
	public GoodsMonthlySalesjissekiTotaleDao goodsMonthlySalesJissekiTotaleDao;

	// TODO:diconに追加
	/**
	 * 売上明細TBL DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗グループ取得処理
	 *
	 */
	public List<HikakuJissekiDto> getTenpoGroup021F2Items(Integer companyCd, Integer officeCd, String schGoodsGroup,
			Integer cutGdsGoodsNameSize, SalesSKey skey1, Integer tenpoGroupNo) {

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		// 店舗グループリスト取得

		List<HikakuJissekiDto> tenpoGrpNameLis = goodsMonthlySalesJissekiTotaleExpDao.selectJissekiTotalTenpoGroup(
				companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize, openMonth1, tenpoGroupNo);

		return tenpoGrpNameLis;

	}

	/**
	 * 比較表取得
	 * 
	 * @param page
	 * @return
	 */
	public List<HikakuJissekiDto> goodsHikakuListDataSet(Integer companyCd, Integer officeCd, String schGoodsGroup,
			Integer cutGdsGoodsNameSize, SalesSKey skey1, Integer tenpoGroupNo, String selGdsGoodsId,
			boolean isZeinuki) {

		// 商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		// TODO:確認
		// //比較表合計
		// this.totalCountClear();
		// //比較表最大値初期化
		// this.maxDataClear();

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		// 店舗グループリスト取得

		List<HikakuJissekiDto> hikakuLis = goodsMonthlySalesJissekiTotaleExpDao.selectJissekiTotal(companyCd, null,
				schGoodsGroup, cutGdsGoodsNameSize, openMonth1, tenpoGroupNo, selGdsGoodsId, isZeinuki);

		return hikakuLis;
	}

	/**
	 * 商品別月別のリアルタイム集計
	 * 
	 * @param companyCd
	 */
	public void goodsMonthlySalesTotal(Integer companyCd) {

		// 処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsMonthlyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
			String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

			// 集計データが存在する未集計売上(当日売上、返品)
			goodsMonthlySalesJissekiTotaleDao.updateTotal(targetUpdDateStr, companyCd);

			// 集計データが存在しない未集計売上（新規売上）
			goodsMonthlySalesJissekiTotaleDao.insertTotal(targetUpdDateStr, companyCd);

			// 購入客数更新
			goodsMonthlySalesJissekiTotaleDao.updateHeadCount(targetUpdDateStr, companyCd);

			// 処理した売上データの集計済みフラグを更新
			salesDetailsDao.updateGoodsMonthlySalesTotaleFlg(targetUpdDateStr, companyCd);
		}
	}

	// /**
	// * 比較表合計初期化
	// */
	// protected void totalCountClear(){
	//
	// this.totalCount1 = 0L;
	// this.totalCount2 = 0L;
	// this.totalCount3 = 0L;
	// this.totalCount4 = 0L;
	// this.totalCount5 = 0L;
	// }
	//
	// /**
	// * 比較表最大値初期化
	// */
	// protected void maxDataClear(){
	//
	// this.max1 = 0L;
	// this.max2 = 0L;
	// this.max3 = 0L;
	// this.max4 = 0L;
	// this.max5 = 0L;
	//
	// }

	/**
	 * 比較月毎の検索キー取得
	 * 
	 * @param companyCd
	 *            [必須]：会社コード schMonthly [必須]：yyyy/MM
	 * @return
	 */
	public SalesSKey getMonthlySkey(Integer companyCd, Integer officeCd, String schMonthly, boolean firstAndRepeaterFlg,
			boolean nominateFlg, boolean isZeinuki) {

		SalesSKey skey = new SalesSKey();
		// 検索キーにセット
		skey.setSchCompanyCd(companyCd); // 会社コード
		skey.setSchOfficeCd(officeCd); // 支店コード
		skey.setSchOpenMonth(schMonthly); // 検索営業月
		skey.setFormat(HmConst.FORMAT_YYYYMM); // 検索フォーマット
		skey.setFirstAndRepeaterFlg(firstAndRepeaterFlg); // 新規・リピート取得フラグ
		skey.setNominateFlg(nominateFlg); // 指名数取得フラグ
		skey.setIsZeinuki(isZeinuki); // 税抜フラグ

		return skey;
	}

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer tenpoGroupNo) {
		return this.goodsGroupDao.selectRelatedTenpoGroup(companyCd, tenpoGroupNo);
	}
}
