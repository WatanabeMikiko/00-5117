/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;



/**
 * 日別店舗売上推計表 ロジック
 * @author nishiki
 *
 */
public class Hmma021H0Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 日別店舗売上推計表Dao
	 */
	public TenpoSuikeiDao tenpoSuikeiDao;
	public GoodsGroupDao goodsGroupDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 日別店舗売上推計表取得
	 * @author nishiki
	 *
	 * @param page
	 * @param huDto
	 * @param allFlg
	 * @return
	 */
	public List<TenpoSuikeiDto> selectJisseki(final Hmma021H0Page page, final HansokuUserDto huDto, boolean allFlg){

		Timestamp jissekiDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(GrDate.dateToTimestamp(page.kijyunDate)), "HOUR");


		//売上テンポラリ作成
		this.tenpoSuikeiDao.createSalesTemp(huDto.getCompanyCd(), jissekiDate, false, null, null);
		this.tenpoSuikeiDao.createSalesTempPkey();
		this.tenpoSuikeiDao.createIdxSalesTemp1();

		//商品テンポラリ作成
		this.tenpoSuikeiDao.createGoodsOfPeriodTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createGoodsOfPeriodTempPkey();

		//売上明細テンポラリ作成
		this.tenpoSuikeiDao.createSalesDetailsTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createSalesDetailsTempPkey();
		this.tenpoSuikeiDao.createIdxSalesDetailsTemp1();

		//店舗テンポラリ作成
		if(allFlg){
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), 0, 0, false, null, null);
		}else{
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), (page.dispCntFrom-1), (page.dispCntTo-page.dispCntFrom+1), false, null, null);
		}
		this.tenpoSuikeiDao.createTenpoTempPkey();


		//日別店舗実績集計表取得
//		List<TenpoJissekiDto> tsItems = this.tenpoSuikeiDao.selectTenpoSuikei();

		// 日別店舗売上推計表取得
		List<TenpoSuikeiDto> tsItems = this.tenpoSuikeiDao.selectTenpoSuikeiBase(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup),false);
//		List<GoodsGroupDto> ggItems = this.selectGoodsGroup(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
		List<GoodsGroupForKeizDto> ggfkItems = this.tenpoSuikeiDao.selectTenpoSuikeiTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));

		// テンポラリテーブル削除
		this.tenpoSuikeiDao.deleteSalesTemp();
		this.tenpoSuikeiDao.deleteGoodsOfPeriodTemp();
		this.tenpoSuikeiDao.deleteSalesDetailsTemp();
		this.tenpoSuikeiDao.deleteTenpoTemp();

		for (TenpoSuikeiDto ts : tsItems) {
			ts.setTotalLineFlg(false);

			// 商品グループ名, 商品グループID, グループ毎売上(推計)を初期化

			// 格納用データ
			List<GoodsGroupForKeizDto> tempGoodsGroupItems = new ArrayList<GoodsGroupForKeizDto>();

			// 初期化
			for(GoodsGroupDto gg :page.ggItems){
				GoodsGroupForKeizDto tempGoodsGroup = new GoodsGroupForKeizDto();
				tempGoodsGroup.setGoodsGroupNo(gg.getGoodsGroup());
				// 途中に物販を設定
				if(gg.getDspOrder().equals(-1)) {
					tempGoodsGroup.setSuikeiUriage(ts.getTenpanUriage());
				} else {
					tempGoodsGroup.setSuikeiUriage(0L);
				}
				tempGoodsGroup.setThOfficeCd(ts.getThOfficeCd());
				//tempGoodsGroup.setGoodsGroupName(gg.getGoodsGroupCutName());
				tempGoodsGroupItems.add(tempGoodsGroup);
			}

			ts.setGroupSuikeiUriageItems(tempGoodsGroupItems);
			// 売上実績計上日
			ts.setUriageStartDate(jissekiDate);
			ts.setUriageEndDate(jissekiDate);

			ts.setCumulativeSalesProceeds(ts.getThSalTotal());

			if(0 != ts.getThHeadCount()) {
				ts.setThSuikeiTanka(
						(long)Math.round(ts.getThSuikeiTotal().floatValue() / ts.getThHeadCount().floatValue()));
			} else {
				ts.setThSuikeiTanka(0L);
			}
		}

		//
		for (GoodsGroupForKeizDto ggfk : ggfkItems) {
			for (TenpoSuikeiDto ts : tsItems) {
				if(ggfk.getThOfficeCd().equals(ts.getThOfficeCd())){
					for(GoodsGroupForKeizDto dto : ts.getGroupSuikeiUriageItems()){
						if(null != dto.getThOfficeCd()
								&& dto.getGoodsGroupNo().equals(ggfk.getGoodsGroupNo()))
						{
							dto.setSuikeiUriage(ggfk.getSuikeiUriage());
							dto.setGoodsGroupName(ggfk.getGoodsGroupName()); // デバッグ用
							break;
						}
					}
				}
			}
		}

		//1店舗のみ選択の場合は、選択合計行を付加しない
		if (page.allDataCnt == 1) {
			return tsItems;
		}

		// 合計行を最初に追加
		TenpoSuikeiDto tsSum = new TenpoSuikeiDto();
		// 初期値
		tsSum.setRankingNo(null);
		tsSum.setThTenpoGroupName("合計");
		tsSum.setThSuikeiTotal(0L);
		tsSum.setThHeadCount(0L);
		tsSum.setThSuikeiTanka(0L);
		//tsSum.setTenpanUriage(0L);
		tsSum.setTotalLineFlg(true);
		tsSum.setCumulativeSalesProceeds(0L);
		List<GoodsGroupForKeizDto> lstSumGroupItems = new ArrayList<GoodsGroupForKeizDto>();
		List<GoodsGroupForKeizDto> lstTsGroupItems = tsItems.get(0).getGroupSuikeiUriageItems();
		for(GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
			GoodsGroupForKeizDto dtoAddItem = new GoodsGroupForKeizDto();
			dtoAddItem.setGoodsGroupName(dtoItems.getGoodsGroupName());
			dtoAddItem.setSuikeiUriage(0L);
			lstSumGroupItems.add(dtoAddItem);
		}
		tsSum.setGroupSuikeiUriageItems(lstSumGroupItems);

		// 加算
		for(TenpoSuikeiDto ts : tsItems) {
			tsSum.setThSuikeiTotal(tsSum.getThSuikeiTotal() + ts.getThSuikeiTotal());
			tsSum.setThHeadCount(tsSum.getThHeadCount() + ts.getThHeadCount());
			//tsSum.setTenpanUriage(tsSum.getTenpanUriage() + ts.getTenpanUriage());
			tsSum.setCumulativeSalesProceeds(tsSum.getCumulativeSalesProceeds() + ts.getThSalTotal());

			lstTsGroupItems = ts.getGroupSuikeiUriageItems();
			int pos = 0;
			for(GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
				GoodsGroupForKeizDto dtoSum = tsSum.getGroupSuikeiUriageItems().get(pos);
				dtoSum.setSuikeiUriage(dtoSum.getSuikeiUriage() + dtoItems.getSuikeiUriage());
				pos++;
			}
		}
		if(0 != tsSum.getThHeadCount()) {
			tsSum.setThSuikeiTanka(
					(long)Math.round(tsSum.getThSuikeiTotal().floatValue() / tsSum.getThHeadCount().floatValue()));
		}

		tsItems.add(0, tsSum);

		return tsItems;
	}

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer tenpoGroupNo){
		return this.goodsGroupDao.selectRelatedTenpoGroup(companyCd, tenpoGroupNo);
	}

	/***
	 * 店舗件数取得
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectTenpoCnt(final Hmma021H0Page page, final HansokuUserDto huDto) {

		int cnt = this.tenpoSuikeiDao.selectTenpoSuikeiCnt(huDto.getCompanyCd(),Integer.valueOf(page.schTenpoGroup));
		//if (cnt > 1) cnt++; //合計行分をプラス
		return cnt;
	}
}
