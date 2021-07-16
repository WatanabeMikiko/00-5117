/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dao.GoodsInOutHistoryDao;
import jp.co.groony.hm.dto.GoodsInOutDto;
import jp.co.groony.hm.dto.GoodsInOutHistoryDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * 在庫管理（商品入庫管理） ロジック
 * @author kubota
 *
 */
public class Hmma0244ALogic extends Hmma024Logic {
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品入庫管理テーブルDAO
	 */
	public GoodsInOutHistoryDao goodsInOutHistoryDao;

	/**
	 * 商品入出庫DAO
	 */
	public GoodsInOutDao goodsInOutDao;

	private Map<Integer, String> operationNameMap ;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * コンストラクタ
	 * @return
	 */
	Hmma0244ALogic() {
		this.operationNameMap = new HashMap<Integer, String>();
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER,			"注文");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN,			"返品");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE,	"店舗間入庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES,		"区分間入庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES,			"販売");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL,		"調整");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE,	"店舗間出庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES,	"区分間出庫");
	}

	/**
	 * 商品入庫管理データの件数取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getCntGoodsInOutHistory(Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName,
			String productId,Timestamp workStartTime, Timestamp workEndTime,String[] shopName,Integer[] workCategory,String salesFlg,Integer[] goodsSalesAndReturnCategory
			,String supplierCd,String[] schGoodsNameMulti){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		Integer totalCount = 0;
		String isSameShop = null;
		if(shopName != null && shopName.length == 1){
			String shopname = shopName[0];
			isSameShop = officeCd.toString().equalsIgnoreCase(shopname) ? shopname: null;
			if(officeCd.toString().equalsIgnoreCase(shopname)){
				shopName = null;
			}else{
				shopName[0] = shopname;
			}
		}else if(shopName != null && shopName.length == 0){
			shopName = null;
		}

		Integer supplierCdInt = supplierCd != null ? Integer.parseInt(supplierCd) : null;

		List<GoodsInOutHistoryDto> countList = this.goodsInOutHistoryDao.selectItemsByOfficeCd(companyCd, officeCd, goodsSalesKbn, schGoodsName, 0, 0, productId,
				workStartTime,workEndTime,shopName,workCategory, HmConst.SORT_SALES_DATE_DESC, salesFlg,goodsSalesAndReturnCategory,String.valueOf(officeCd),isSameShop,supplierCdInt,schGoodsNameMulti);

		if(countList != null && countList.size() > 0) {
			totalCount = countList.size();
		}


		return totalCount;
	}


	/**
	 * 商品入庫管理データの金額取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Double getCntGoodsInOutHistorPrice(Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName,
			String productId,Timestamp workStartTime, Timestamp workEndTime,String[] shopName,Integer[] workCategory,String salesFlg,Integer[] goodsSalesAndReturnCategory,
			String supplierCd, String[] schGoodsNameMulti){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		BigDecimal totalPrice = new BigDecimal(0);
		String isSameShop = null;
		if(shopName != null && shopName.length == 1){
			String shopname = shopName[0];
			isSameShop = officeCd.toString().equalsIgnoreCase(shopname) ? shopname: null;
			if(officeCd.toString().equalsIgnoreCase(shopname)){
				shopName = null;
			}else{
				shopName[0] = shopname;
			}
		}else if(shopName != null && shopName.length == 0){
			shopName = null;
		}

		Integer supplierCdInt = supplierCd != null ? Integer.parseInt(supplierCd) : null;

		List<GoodsInOutHistoryDto> priceList = this.goodsInOutHistoryDao.selectItemsByOfficeCd(companyCd, officeCd, goodsSalesKbn, schGoodsName, 0, 0, productId,
				workStartTime,workEndTime,shopName,workCategory, HmConst.SORT_SALES_DATE_DESC, salesFlg,goodsSalesAndReturnCategory,String.valueOf(officeCd),isSameShop,supplierCdInt,schGoodsNameMulti);

		if(priceList != null && priceList.size() > 0) {

			for(GoodsInOutHistoryDto priceDto: priceList){
				if(priceDto != null && priceDto.getGoodsPrice() != null) {
					if(priceDto.getOrderGoodsCost() == null) {
						totalPrice = totalPrice.add(BigDecimal.valueOf(priceDto.getGoodsPrice()));
					}else {
						totalPrice = totalPrice.add(BigDecimal.valueOf(priceDto.getTotalOrderGoodsCost()));
					}
				}

			}
		}


		return totalPrice.doubleValue();

	}

	/**
	 * 商品入庫管理データのリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param productId
	 * @param workStartTime
	 * @param workEndTime
	 * @param shopName
	 * @param workCategory
	 * @return
	 */
	public List<GoodsInOutHistoryDto> getItemsGoodsInOutHistory(Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, int dispCntFrom, int dispCnt
			,String productId,Timestamp workStartTime, Timestamp workEndTime,String[] shopName,Integer[] workCategory,String sortType02440,String salesFlg,Integer[] goodsSalesAndReturnCategory
			,String supplierCd, String[] schGoodsNameMulti){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma0244APage.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		String isSameShop = null;
		if(shopName != null && shopName.length == 1){
			String shopname = shopName[0];
			isSameShop = officeCd.toString().equalsIgnoreCase(shopname) ? shopname: null;
			if(officeCd.toString().equalsIgnoreCase(shopname)){
				shopName = null;
			}else{
				shopName[0] = shopname;
			}
		}else if(shopName != null && shopName.length == 0){
			shopName = null;
		}

		Integer supplierCdInt = supplierCd != null ? Integer.parseInt(supplierCd) : null;
		//リスト取得
		List<GoodsInOutHistoryDto> gioitList = this.goodsInOutHistoryDao.selectItemsByOfficeCd(companyCd, officeCd, goodsSalesKbn, schGoodsName, dispCntFrom, dispCnt,productId,
				workStartTime,workEndTime,shopName,workCategory,sortType02440,salesFlg,goodsSalesAndReturnCategory,String.valueOf(officeCd),isSameShop,supplierCdInt,schGoodsNameMulti);

		//今回入庫、今回出庫の変更前の値を保持しておく
		for(GoodsInOutHistoryDto gioitDto : gioitList){
			Integer operationCode = gioitDto.getGoodsInOutOpe() ;
			// 作業内容の設定
			String operationName = "" ;
			if ( operationCode != HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES ) {
				operationName = this.operationNameMap.get(operationCode) ;
			} else {
				if ( HmConst.GOODS_SALES_KBN_SELL.equals(gioitDto.getGoodsSalesKbn()) ) {
					operationName = this.operationNameMap.get(operationCode) ;
				} else {
					operationName = "消費" ;
				}
			}
			gioitDto.setGoodsInOutOpeText(operationName) ;
			String operationNote = "" ;
			if (HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE == operationCode) {
				if ( null == gioitDto.getFromShopName() ) {
					gioitDto.setFromShopName("他店") ;
				}
				if ( null == gioitDto.getToShopName() ) {
					gioitDto.setToShopName("自店") ;
				}

				// 店舗間商品移動時の入庫の場合
				operationNote += "（" ;
				operationNote += "<img src=\"../../../img/hmma/icon/shop.png\" class=\"pb3\" />" ;
				operationNote += "<span class=\"pl2\">" + gioitDto.getFromShopName() + "</span>" ;
				operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
				operationNote += "<img src=\"../../../img/hmma/icon/shop.png\" class=\"pb3\" />" ;
				operationNote += "<span class=\"pl2\">" + gioitDto.getToShopName() + "</span>" ;
				operationNote += "）" ;
			} else if (HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES == operationCode) {
				// 商品区分間商品移動時の入庫の場合
				if (HmConst.GOODS_SALES_KBN_SELL == gioitDto.getGoodsSalesKbn()) {
					operationNote += "（" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_work.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">業務</span>" ;
					operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_goods.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">店販</span>" ;
					operationNote += "）" ;
				} else if (HmConst.GOODS_SALES_KBN_WORK == gioitDto.getGoodsSalesKbn()) {
					operationNote += "（" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_goods.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">店販</span>" ;
					operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_work.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">業務</span>" ;
					operationNote += "）" ;
				}
			} else if (HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE == operationCode) {
				// 店舗間商品移動時の出庫の場合
				if ( null == gioitDto.getFromShopName() ) {
					gioitDto.setFromShopName("自店") ;
				}
				if ( null == gioitDto.getToShopName() ) {
					gioitDto.setToShopName("他店") ;
				}

				operationNote += "（" ;
				operationNote += "<img src=\"../../../img/hmma/icon/shop.png\" class=\"pb3\" />" ;
				operationNote += "<span class=\"pl2\">" + gioitDto.getFromShopName() + "</span>" ;
				operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
				operationNote += "<img src=\"../../../img/hmma/icon/shop.png\" class=\"pb3\" />" ;
				operationNote += "<span class=\"pl2\">" + gioitDto.getToShopName() + "</span>" ;
				operationNote += "）" ;
			} else if (HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES == operationCode) {
				// 商品区分間商品移動時の出庫
				if (HmConst.GOODS_SALES_KBN_SELL == gioitDto.getGoodsSalesKbn()) {
					operationNote += "（" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_work.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">業務</span>" ;
					operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_goods.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">店販</span>" ;
					operationNote += "）" ;
				} else if (HmConst.GOODS_SALES_KBN_WORK == gioitDto.getGoodsSalesKbn()) {
					operationNote += "（" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_goods.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">店販</span>" ;
					operationNote += "<img src=\"../../../img/hmma/icon/arrow_right_green.png\" class=\"pb3\" />" ;
					operationNote += "<img src=\"../../../img/hmma/icon/item_work.png\" class=\"pb3\" />" ;
					operationNote += "<span class=\"pl2\">業務</span>" ;
					operationNote += "）" ;
				}
			}
			gioitDto.setGoodsInOutOpeNote(operationNote) ;
		}

		return gioitList;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する
	 * @param companyCd
	 * @param officeCd
	 * @param gioiList
	 * @param huDto
	 * @param addGoodsList	商品入出庫データ作成対象の商品情報
	 * @return
	 */
	public Integer insertGoodsInOut(HansokuUserDto huDto, Integer officeCd, Map<Integer,Map<String, String>> addGoodsList){
		Integer cnt = 0;

		// 登録用データ（全商品共通情報）の用意
		GoodsInOutDto gioDto = new GoodsInOutDto();
		gioDto.setCompanyCd(huDto.getCompanyCd());						//(1)会社コード
		gioDto.setOfficeCd(officeCd);									//(2)オフィスコード
		gioDto.setTermId(HmConst.POS_SERVER_TERM_ID);					//(3)端末ID
		/* 指定不要（自動採番） */										//(4)入出庫NO
		gioDto.setGoodsInOutKbn(HmConst.GOODS_IN_OUT_KBN_MANUAL);		//(5)入出庫区分（1:手動）
		gioDto.setGoodsInOutDate(GrDate.getSysTimestamp());				//(12)入出庫日時
		gioDto.setGoodsStocktakingNo(null);								//(15)棚卸NO
		gioDto.setRegUser(huDto.getHaUserId());							//(16)登録ユーザ
		gioDto.setRegDate(GrDate.getSysTimestamp());					//(17)登録日付
		gioDto.setUpdUser(huDto.getHaUserId());							//(18)更新ユーザ
		gioDto.setTimestamp(GrDate.getSysTimestamp());					//(19)更新日付
		/* 指定不要（POS同期処理時に設定） */							//(20)同期日時
		/* 指定不要（POS同期処理時に設定） */							//(21)同期区分

		for ( Integer key : addGoodsList.keySet() ) {
			Map<String, String> addGoods = addGoodsList.get( key );

			// 登録用データ（各商品個別j情報）の用意
			gioDto.setGoodsId((addGoods.get("goodsId")));				//(7)商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
			gioDto.setGoodsSalesKbn(addGoods.get("goodsSalesKbn"));		//(8)商品区分
			gioDto.setGoodsName(addGoods.get("goodsName"));				//(9)商品名
			gioDto.setGoodsGroup(addGoods.get("goodsGroup"));			//(10)商品グループ
			gioDto.setGoodsGroupName(addGoods.get("goodsGroupName"));	//(11)商品グループ名
			gioDto.setGoodsInCnt(0);									//(13)入庫数
			gioDto.setGoodsOutCnt(0);									//(14)出庫数

			int goods_cnt = 0 ;
			int goodsInOutOpe = Integer.parseInt(addGoods.get("goodsInOutOpe")) ;
			switch(goodsInOutOpe) {
				// 下記事象を対象にデータ登録を行う
				case HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER:		// 注文入庫
				case HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN:		// 返品入庫
				case HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE:	// 店舗間商品移動入庫
					goods_cnt = Integer.parseInt(addGoods.get("goodsInCnt"));
					gioDto.setGoodsInCnt(goods_cnt);					//(13)入庫数
					gioDto.setGoodsInOutOpe(goodsInOutOpe) ;			//(6)入出庫事象
					//入出庫1件追加
					cnt += this.goodsInOutDao.insert(gioDto);
					break ;
				// 下記事象は対象外として扱う
				case HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES:	// 商品区分間商品移動入庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL:	// 調整出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE:// 店舗間商品移動出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES:	// 商品区分間商品移動出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES:		// 販売出庫
					break ;
			}
		}

		return cnt;
	}

	public Timestamp combineDateTime(final Timestamp dateValue, final Timestamp timeValue){

		//配信日と配信時刻を結合する
		Calendar dateValueCal = Calendar.getInstance();
		dateValueCal.setTime(dateValue);
		Calendar timeValueCal = Calendar.getInstance();
		timeValueCal.setTime(timeValue);

		Calendar smgSendDateTimeCal = Calendar.getInstance();
		smgSendDateTimeCal.set(
				dateValueCal.get(Calendar.YEAR), dateValueCal.get(Calendar.MONTH), dateValueCal.get(Calendar.DATE),
				timeValueCal.get(Calendar.HOUR_OF_DAY), timeValueCal.get(Calendar.MINUTE), 0);

		Timestamp retTime =new Timestamp(smgSendDateTimeCal.getTimeInMillis());

		return retTime;
	}
}
