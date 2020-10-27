/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsStocktakingDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * 在庫管理（棚卸-棚卸リストの印刷） ロジック
 * @author shirokawa
 *
 */
public class Hmma02441Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品棚卸DAO
	 */
	public GoodsStocktakingDao goodsStocktakingDao;

	public transient Hmma02442Logic hmma02442Logic;

	public int cnt ;

	/**
	 * 商品（店販）概要DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品（業務）概要DAO
	 */
	public GoodsWorkDao goodsWorkDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 入力中の棚卸を取得する
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public GoodsStocktakingDto getInputData(HansokuUserDto huDto, Integer officeCd){
		//最後の棚卸を取得
		GoodsStocktakingDto gsDto = this.goodsStocktakingDao.selectLastByOfficeCd(huDto.getCompanyCd(), officeCd);
		//最後の棚卸が無い又は入力以外の場合入力データを作成する
		if( gsDto == null || !HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT.equals(gsDto.getGoodsStocktakingStatusKbn()) ){
			GoodsStocktakingDto goodsStocktakingLastItem = this.hmma02442Logic.getLastGoodsStocktaking(huDto.getCompanyCd(), officeCd);

			Integer prevGoodsStocktakingNo ;
			if (null != goodsStocktakingLastItem) {
				// ２回目以降棚卸を行った場合
				prevGoodsStocktakingNo = goodsStocktakingLastItem.getGoodsStocktakingNo() ;
			} else {
				// 初めて棚卸を行った場合
				prevGoodsStocktakingNo = 0 ;
			}

			// 棚卸リストにデータを登録する
			gsDto = new GoodsStocktakingDto();
			gsDto.setCompanyCd(huDto.getCompanyCd());
			gsDto.setOfficeCd(officeCd);
			gsDto.setGoodsStocktakingDate(GrDate.getSysTimestamp());
			gsDto.setGoodsStocktakingTantouCd(huDto.getHaUserId());
			gsDto.setGoodsStocktakingTantouName(huDto.getHaUserName());
			gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_INPUT);
			//登録ユーザ
			gsDto.setRegUser(huDto.getHaUserId());
			//登録日付
			gsDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			gsDto.setUpdUser(huDto.getHaUserId());
			//更新日付
			gsDto.setTimestamp(GrDate.getSysTimestamp());
			//集計フラグ（通常棚卸）
			gsDto.setGoodsStocktakingAggregateFlg(false);

			//棚卸追加
			this.goodsStocktakingDao.insert(gsDto);

			//追加した棚卸NOを取得
			Integer nowGoodsStocktakingNo = this.goodsStocktakingDao.getCurrvalGoodsStocktakingNoSeq();
			//追加した棚卸を取得
			gsDto = this.goodsStocktakingDao.selectById(huDto.getCompanyCd(), officeCd, nowGoodsStocktakingNo);

			//明細データ作成
			this.goodsStocktakingDetailsDao.insertMakeDetailsList(huDto.getCompanyCd(), officeCd, nowGoodsStocktakingNo, huDto.getHaUserId(), gsDto.getGoodsStocktakingDate());

			//明細データ作成（在庫管理改修時の追加情報項目）
			List<GoodsStocktakingDetailsDto> goodsStocktakingDetailsList	= this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(huDto.getCompanyCd(), officeCd, nowGoodsStocktakingNo, null, 0, 0) ;
			for(GoodsStocktakingDetailsDto goodsStocktakingDetailsItem : goodsStocktakingDetailsList) {
				Integer companyCd			= huDto.getCompanyCd() ;
				String goodsId				= goodsStocktakingDetailsItem.getGoodsId() ;
				String goodsSalesKbn		= goodsStocktakingDetailsItem.getGoodsSalesKbn() ;
				Integer prevGoodsStockCnt ;
				if (0 != prevGoodsStocktakingNo) {
					// ２回目以降棚卸を行った場合
					prevGoodsStockCnt	= this.getPrevGoodsStockCnt(companyCd, officeCd, goodsId, goodsSalesKbn, prevGoodsStocktakingNo) ;
				} else {
					// 初めて棚卸を行った場合
					prevGoodsStockCnt	= 0 ;
				}
				Integer deltaGoodsStockCnt	= goodsStocktakingDetailsItem.getGoodsStockCalcCnt() - goodsStocktakingDetailsItem.getGoodsStockCnt() ;
				String userId				= huDto.getHaUserId() ;

				GoodsStocktakingDetailsDto addColItem = this.goodsStocktakingDetailsDao.selectGoodsStockMoneyAndCost(companyCd, officeCd, goodsId, goodsSalesKbn, nowGoodsStocktakingNo, gsDto.getGoodsStocktakingDate());
				
				Integer goodsStockMoney = 0;
				Integer goodsStockCost = 0;
				Integer goodsPrice = 0;
				Integer goodsCost = 0;
				
				if(addColItem != null){
					goodsStockMoney = addColItem.getGoodsStockMoney();
					goodsStockCost = addColItem.getGoodsStockCost();
					goodsPrice = addColItem.getGoodsPrice();
					goodsCost = addColItem.getGoodsCost();
				}
				this.goodsStocktakingDetailsDao.updateGoodsAddInfo(
						companyCd, officeCd, goodsId, goodsSalesKbn, nowGoodsStocktakingNo, 
						prevGoodsStockCnt, deltaGoodsStockCnt, goodsStockMoney, goodsStockCost, goodsPrice, goodsCost, userId);
			}

			// goodsInCnt～goodsInMoveCntの設定
			List<GoodsStocktakingDetailsDto> goodsAddDataList				= this.goodsStocktakingDetailsDao.selectAddData(huDto.getCompanyCd(), officeCd, nowGoodsStocktakingNo) ;
			for(GoodsStocktakingDetailsDto goodsAddDataItem : goodsAddDataList) {
				Integer tempCompanyCd			= goodsAddDataItem.getCompanyCd() ;
//				Integer tempOfficeCd			= goodsAddDataItem.getOfficeCd() ;
				Integer tempGoodsStocktakingNo	= goodsAddDataItem.getGoodsStocktakingNo() ;
				String  tempGoodsId				= goodsAddDataItem.getGoodsId() ;
				String  tempGoodsSalesKbn		= goodsAddDataItem.getGoodsSalesKbn() ;
				Integer tempGoodsInCnt			= goodsAddDataItem.getGoodsInCnt() ;
				Integer tempGoodsOutSalesCnt	= goodsAddDataItem.getGoodsOutSalesCnt() ;
				Integer tempGoodsOutDisposalCnt	= goodsAddDataItem.getGoodsOutDisposalCnt() ;
				Integer tempGoodsOutMoveCnt		= goodsAddDataItem.getGoodsOutMoveCnt() ;
				Integer tempGoodsInMoveCnt		= goodsAddDataItem.getGoodsInMoveCnt() ;

				this.cnt = this.goodsStocktakingDetailsDao.updateAddData(tempCompanyCd, officeCd, tempGoodsStocktakingNo, tempGoodsId, tempGoodsSalesKbn, tempGoodsInCnt, tempGoodsOutSalesCnt, tempGoodsOutDisposalCnt, tempGoodsOutMoveCnt, tempGoodsInMoveCnt) ;
			}
		}

		//入力中のDTOを返す
		return gsDto;
	}

	public Integer getPrevGoodsStockCnt(Integer companyCd, Integer officeCd, String goodsId, String goodsSalesKbn, Integer goodsStocktakingLastNo) {
		GoodsStocktakingDetailsDto goodsStocktakingDetailsLastItem = this.goodsStocktakingDetailsDao.selectById(companyCd, officeCd, goodsStocktakingLastNo, goodsId, goodsSalesKbn) ;
		if (null != goodsStocktakingDetailsLastItem) {
			return goodsStocktakingDetailsLastItem.getGoodsStockCnt() ;
		} else {
			return 0 ;
		}
	}

	/**
	 * 最後の棚卸を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public GoodsStocktakingDto getLastGoodsStocktaking(Integer companyCd, Integer officeCd){
		return this.goodsStocktakingDao.selectLastByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 商品棚卸明細のリスト取得
	 * @param goodsStocktakingDto
	 * @param selectSalesKbnTab
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<GoodsStocktakingDetailsDto> selectList(GoodsStocktakingDto goodsStocktakingDto, String selectSalesKbnTab, int dispCntFrom, int dispCnt){

		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		List<GoodsStocktakingDetailsDto> dataList = this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(goodsStocktakingDto.getCompanyCd(),
				goodsStocktakingDto.getOfficeCd(), goodsStocktakingDto.getGoodsStocktakingNo(),
				goodsSalesKbn, dispCntFrom, dispCnt);

		for(GoodsStocktakingDetailsDto dataItem : dataList) {
			// 商品コードの設定
			if ( dataItem.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
				GoodsDto goods = this.goodsDao.selectById(dataItem.getCompanyCd(), dataItem.getGoodsId()) ;
				if (null != goods) {
					dataItem.setGoodsCd(goods.getGdsPublicGoodsCd());
				} else {
					dataItem.setGoodsCd("");
				}
			} else if ( dataItem.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) ) {
				GoodsWorkDto goods = this.goodsWorkDao.selectById(dataItem.getCompanyCd(), dataItem.getGoodsId()) ;
				if (null != goods) {
					dataItem.setGoodsCd(goods.getGwPublicGoodsCd());
				} else {
					dataItem.setGoodsCd("");
				}
			} else {
				dataItem.setGoodsCd("");
			}

			// 差分の設定
			dataItem.setDeltaGoodsStockCnt(dataItem.getGoodsStockCalcCnt() - dataItem.getGoodsStockCnt()) ;
		}

		return dataList;
	}
}
