/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsGroupWorkDao;
import jp.co.groony.hm.dao.GoodsInManagementDetailsDao;
import jp.co.groony.hm.dao.GoodsInOutCostDao;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dao.GoodsInOutHistoryDao;
import jp.co.groony.hm.dao.GoodsInOutInputTempDao;
import jp.co.groony.hm.dao.GoodsOutListDataDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.GoodsStocktakingDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupWorkDto;
import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;
import jp.co.groony.hm.dto.GoodsInOutCostDto;
import jp.co.groony.hm.dto.GoodsInOutDto;
import jp.co.groony.hm.dto.GoodsInOutHistoryDto;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.GoodsOutListDataDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;


/**
 * 商品一覧
 * @author shirokawa
 *
 */
public class Hmma0244DLogic extends Hmma024Logic {


	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;


	/**
	 * 商品入出庫入力一時テーブルDAO
	 */
	public transient GoodsInOutInputTempDao goodsInOutInputTempDao;

	/**
	 * 商品入出庫DAO
	 */
	public transient GoodsInOutDao goodsInOutDao;

	/**
	 * 商品入出庫DAO
	 */
	public transient GoodsInOutHistoryDao goodsInOutHistoryDao;

	/**
	 * 商品（店販）詳細DAO
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 商品（業務）概要DAO
	 */
	public transient GoodsWorkDao goodsWorkDao;

	/**
	 * 商品（業務）詳細DAO
	 */
	public transient GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 商品（業務）グループ概要DAO
	 */
	public transient GoodsGroupWorkDao goodsGroupWorkDao;

	/**
	 * 入庫管理DAO
	 */
	public transient GoodsInManagementDetailsDao goodsInManagementDetailsDao;

	/**
	 * 商品棚卸DAO
	 */
	public transient GoodsStocktakingDao goodsStocktakingDao;

	/**
	 * 店舗グループ対応DAO
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao ;

	/* Add start n.shinki 日本ビューティ対応 */
	/*
	 * 税率マスタ DAO
	 */
	public transient ConsumptionTaxRateDao consumptionTaxRateDao;
	/* Add end n.shinki 日本ビューティ対応 */


	public transient OfficeDao officeDao;

	/**
	 * 商品出庫
	 */
	public transient GoodsOutListDataDao goodsOutListDataDao;

	/**
	 * 入出庫原価
	 */
	public transient GoodsInOutCostDao goodsInOutCostDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma0244DPage page) {

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selCntBySchKey(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma0244DPage page){

		GoodsSKey skey = this.setGoodsSKey(page);

		return this.goodsDao.selPageBySchKey(
				skey,
				page.sortType0244D,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 商品グループ一覧取得
	 * @param
	 * @return
	 */
	public List<FormListDto> selectGoodsGroup(final Hmma0244DPage page){


		GoodsSKey skey = this.setGoodsSKey(page);

		List<GoodsGroupDto> goodsGroupDtoList = new ArrayList<GoodsGroupDto>();
		if( skey.getParentTenpoGroup().size() > 0 ) {
			 goodsGroupDtoList = this.goodsGroupDao.selectByTenpoGroupList(page.getHansokuUserDto().getCompanyCd(), skey.getParentTenpoGroup());
		} else {
			 goodsGroupDtoList = this.goodsGroupDao.selectByCoNo(page.getHansokuUserDto().getCompanyCd());
		}

		List<FormListDto> schGoodsGroupItems = new ArrayList<FormListDto>();
		for (GoodsGroupDto ggDto : goodsGroupDtoList) {
			schGoodsGroupItems.add(new FormListDto(ggDto.getGoodsGroupName(), ggDto.getGoodsGroup()));
		}

		return schGoodsGroupItems;
	}


	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma0244DPage page){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//通常検索キー
		skey.setSchGoodsId(page.schGoodsId);		//商品ID
		skey.setSchGoodsName(page.schGoodsName);	//商品名
		//五十音検索キー
		skey.setSchKashira(page.schKashira);
		//絞込みキー
		skey.setSchGoodsGroup(page.schGoodsGroup);	//商品グループ
		skey.setSchMaterialGroup(page.schMaterialGroup);	//原材料コード

		//店舗グループ
//		List<Integer> schTenpoGroupNoList = new ArrayList<Integer>();
//		schTenpoGroupNoList.add(Integer.valueOf(page.schTenpoGroup));
//		skey.setSchTenpoGroupNoList(schTenpoGroupNoList);

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = new ArrayList<TenpoGroupDto>();
		if( page.schTenpoGroup != null ) {
			tgList = page.tenpoGroupLogic.getUpTenpoGroupList(Integer.valueOf(page.schTenpoGroup));
		}

		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
		List<Integer> schTenpoGroupNoList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgList){
			schTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
		}
		skey.setParentTenpoGroup(schTenpoGroupNoList);

		skey.setSchTechFlg(true);
		skey.setSchSellFlg(true);
		skey.setSchWorkFlg(false);

		return skey;
	}



	/**
	 * 一時データ存在チェック
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isTempData(String sessionId, Integer companyCd, Integer officeCd){
		//件数が1件でもあればtrueを返す
		if(0 < this.goodsInOutInputTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd, null, null, null))
			return true;
		else
			return false;
	}

	/**
	 * 商品入出庫入力用の一時データを作成する
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public int insertInputList(String sessionId, HansokuUserDto huDto, Integer officeCd, String fromDate, String toDate){
		int cnt = this.insertInputList2(sessionId, huDto.getCompanyCd(), officeCd, huDto.getHaUserId(), fromDate, toDate) ;

		return cnt ;
	}

	public int insertInputList2(String sessionId, Integer companyCd, Integer officeCd, String userId, String fromDate, String toDate){
		// 注文対象選択チェック反映のために現状値の取得
		GoodsInOutInputTempDto[] update_data = this.goodsInOutInputTempDao.selectBySessionId(sessionId);

		//同じセッションIDのデータが残っていた場合削除する
		try {
			this.goodsInOutInputTempDao.deleteAllSelect(sessionId);
		} catch(NullPointerException e) {	// テーブルが空の場合は例外発生対処
		} finally {
		}

		//商品入出庫入力用の一時データを作成する
		int cnt = this.goodsInOutInputTempDao.insertInputList(sessionId, companyCd, officeCd, userId, fromDate, toDate);

		// 注文対象選択チェックの反映
		for(GoodsInOutInputTempDto gioitDto : update_data) {
			// 注文対象選択チェックの更新
			Boolean	oldGoodsOrderTarget		= gioitDto.getGoodsOrderTarget() ;
			if (true == oldGoodsOrderTarget) {
				// 商品オブジェクトの識別情報
				String	oldSessionId			= gioitDto.getSessionId() ;
				Integer	oldCompanyCd			= gioitDto.getCompanyCd() ;
				Integer	oldOfficeCd				= gioitDto.getOfficeCd() ;
				String	oldGoodsId				= gioitDto.getGoodsId() ;
				String	oldGoodsSalesKbn		= gioitDto.getGoodsSalesKbn() ;
				this.goodsInOutInputTempDao.updateSetWhere(oldSessionId, oldCompanyCd, oldOfficeCd, oldGoodsId, oldGoodsSalesKbn, null, null, null, null, null, oldGoodsOrderTarget, null);
			}
		}

		return cnt ;
	}


	/**
	 * 商品入出庫入力用の一時データの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntInputList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, Integer schSupplierCd){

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

		return this.goodsInOutInputTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName, schSupplierCd);
	}

	/**
	 * 商品入出庫入力用の一時データのリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<GoodsInOutInputTempDto> selectInputList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, Integer schSupplierCd, String sortType, int dispCntFrom, int dispCnt, String goodsOrderTarget){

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

		//リスト取得
		List<GoodsInOutInputTempDto> gioitList = this.goodsInOutInputTempDao.selectBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName, schSupplierCd, sortType, dispCntFrom, dispCnt, goodsOrderTarget);

		//今回入庫、今回出庫の変更前の値を保持しておく
		for(GoodsInOutInputTempDto gioitDto : gioitList){
			// 商品コードの設定
			if ( gioitDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
				GoodsDto goods = this.goodsDao.selectById(gioitDto.getCompanyCd(), gioitDto.getGoodsId()) ;
				if (null != goods) {
					gioitDto.setGoodsCd(goods.getGdsPublicGoodsCd());
				} else {
					gioitDto.setGoodsCd("");
				}
			} else if ( gioitDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) ) {
				GoodsWorkDto goods = this.goodsWorkDao.selectById(gioitDto.getCompanyCd(), gioitDto.getGoodsId()) ;
				if (null != goods) {
					gioitDto.setGoodsCd(goods.getGwPublicGoodsCd());
				} else {
					gioitDto.setGoodsCd("");
				}
			} else {
				gioitDto.setGoodsCd("");
			}

			// 調整数（現状値）の設定
			gioitDto.setGoodsOutDisposalCntOld(gioitDto.getGoodsOutDisposalCnt());

			// 入出庫数の設定
			gioitDto.setGoodsInMoveCnt(gioitDto.getGoodsInMoveOfficeCnt(), gioitDto.getGoodsInMoveSalesCnt());
			gioitDto.setGoodsOutMoveCnt(gioitDto.getGoodsOutMoveOfficeCnt(), gioitDto.getGoodsOutMoveSalesCnt());
		}

		return gioitList;
	}

	/**
	 * 商品入出庫入力用の一時データを更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateInputList(List<GoodsInOutInputTempDto> gioitList, String haUserId){
		int cnt = 0;

		for(GoodsInOutInputTempDto gioitDto : gioitList){
//			if(gioitDto.isNowGoodsInOutEdit()){
				// 商品オブジェクトの識別情報
				String	sessionId				= gioitDto.getSessionId() ;
				Integer	companyCd				= gioitDto.getCompanyCd() ;
				Integer	officeCd				= gioitDto.getOfficeCd() ;
				String	goodsId					= gioitDto.getGoodsId() ;
				String	goodsSalesKbn			= gioitDto.getGoodsSalesKbn() ;
				// 商品オブジェクトの更新情報
				Integer goodsOutDisposalCnt		= gioitDto.getGoodsOutDisposalCnt() ;
				Integer goodsOutMoveOfficeCnt	= gioitDto.getGoodsOutMoveOfficeCnt() ;
				Integer goodsOutMoveSalesCnt	= gioitDto.getGoodsOutMoveSalesCnt() ;
				Integer goodsInMoveOfficeCnt	= gioitDto.getGoodsInMoveOfficeCnt() ;
				Integer goodsInMoveSalesCnt		= gioitDto.getGoodsInMoveSalesCnt() ;
				Boolean goodsOrderTarget		= gioitDto.getGoodsOrderTarget() ;
				String updUser					= haUserId ;
				cnt += this.goodsInOutInputTempDao.updateSetWhere(sessionId, companyCd, officeCd, goodsId, goodsSalesKbn, goodsOutDisposalCnt, goodsOutMoveOfficeCnt, goodsOutMoveSalesCnt, goodsInMoveOfficeCnt, goodsInMoveSalesCnt, goodsOrderTarget, updUser);
//			}
		}

		return cnt;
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
	public Integer insertGoodsInOut(Integer companyCd, Integer officeCd, String haUserId, Map<Integer,Map<String, String>> addGoodsList){
		Integer cnt = 0;

		for ( Integer key : addGoodsList.keySet() ) {
			// 登録用データ（全商品共通情報）の用意
			GoodsInOutDto gioDto = new GoodsInOutDto();
			gioDto.setCompanyCd(companyCd);									//(1)会社コード
			gioDto.setOfficeCd(officeCd);									//(2)オフィスコード
			gioDto.setTermId(HmConst.POS_SERVER_TERM_ID);					//(3)端末ID
			/* 指定不要（自動採番） */										//(4)入出庫NO
			gioDto.setGoodsInOutKbn(HmConst.GOODS_IN_OUT_KBN_MANUAL);		//(5)入出庫区分（1:手動）
			gioDto.setGoodsInOutDate(GrDate.getSysTimestamp());				//(12)入出庫日時
			gioDto.setGoodsStocktakingNo(null);								//(15)棚卸NO
			gioDto.setRegUser(haUserId);									//(16)登録ユーザ
			gioDto.setRegDate(GrDate.getSysTimestamp());					//(17)登録日付
			gioDto.setUpdUser(haUserId);									//(18)更新ユーザ
			gioDto.setTimestamp(GrDate.getSysTimestamp());					//(19)更新日付
			/* 指定不要（POS同期処理時に設定） */							//(20)同期日時
			/* 指定不要（POS同期処理時に設定） */							//(21)同期区分

			Map<String, String> addGoods = addGoodsList.get( key );

			// 登録用データ（各商品個別j情報）の用意
			gioDto.setGoodsId((addGoods.get("goodsId")));				//(7)商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
			gioDto.setGoodsSalesKbn(addGoods.get("goodsSalesKbn"));		//(8)商品区分
			gioDto.setGoodsName(addGoods.get("goodsName"));				//(9)商品名
			gioDto.setGoodsGroup(addGoods.get("goodsGroup"));			//(10)商品グループ
			gioDto.setGoodsGroupName(addGoods.get("goodsGroupName"));	//(11)商品グループ名
			gioDto.setGoodsInCnt(0);									//(13)入庫数（仮設定）
			gioDto.setGoodsOutCnt(0);									//(14)出庫数（仮設定）

			int goods_cnt = 0 ;
			Integer goodsInOutOpe = Integer.parseInt(addGoods.get("goodsInOutOpe")) ;
			GoodsInOutHistoryDto goodsInOutHistory =new GoodsInOutHistoryDto() ;
			switch(goodsInOutOpe) {
				// 下記事象を対象にデータ登録を行う
				case HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER:		// 注文入庫
				case HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN:		// 返品入庫
				case HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE:	// 店舗間商品移動入庫
				case HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES:	// 商品区分間商品移動入庫
					goods_cnt = Integer.parseInt(addGoods.get("goodsInCnt"));
					if(addGoods.containsKey("supplierCd")){
						String supplierCdSt = addGoods.get("supplierCd");
						Integer supplierCd = (supplierCdSt != null) ? Integer.parseInt(supplierCdSt) : null;
						gioDto.setSupplierCd(supplierCd);
					}
					gioDto.setGoodsInCnt(goods_cnt);					//(13)入庫数（正式設定）
					gioDto.setGoodsInOutOpe(goodsInOutOpe) ;			//(6)入出庫事象
					//入出庫1件追加
					cnt += this.goodsInOutDao.insert(gioDto);
					gioDto = this.goodsInOutDao.select(gioDto);
					goodsInOutHistory.copy(gioDto, this.getPublicGoodsCd(gioDto)) ;
					this.goodsInOutHistoryDao.insert(goodsInOutHistory) ;
					break ;
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES:		// 販売出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL:	// 調整出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE:// 店舗間商品移動出庫
				case HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES:	// 商品区分間商品移動出庫
					goods_cnt = Integer.parseInt(addGoods.get("goodsOutCnt"));
					gioDto.setGoodsOutCnt(goods_cnt);					//(14)出庫数（正式設定）
					gioDto.setGoodsInOutOpe(goodsInOutOpe) ;			//(6)入出庫事象
					//入出庫1件追加
					cnt += this.goodsInOutDao.insert(gioDto);
					gioDto = this.goodsInOutDao.select(gioDto);
					goodsInOutHistory.copy(gioDto, this.getPublicGoodsCd(gioDto)) ;
					if ( true == goodsInOutOpe.equals(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE) ) {
						String from	= addGoods.get("fromShopName").toString() ;
						String to	= addGoods.get("toShopName").toString() ;
						goodsInOutHistory.setFromShopName(from) ;
						goodsInOutHistory.setToShopName(to) ;
						goodsInOutHistory.setFromOfficeName(from) ;
						goodsInOutHistory.setToOfficeName(to) ;
					}
					this.goodsInOutHistoryDao.insert(goodsInOutHistory) ;
					break ;
			}
			gioDto				= null ;
			goodsInOutHistory	= null ;
		}

		return cnt;
	}

	/**
	 * 公開商品コード
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	private String getPublicGoodsCd(GoodsInOutDto goodsInOutDto) {
		//業務
		if (HmConst.GOODS_SALES_KBN_WORK.equals(goodsInOutDto.getGoodsSalesKbn())) {
			return goodsWorkDao.selectPublicGoodsCdByKey(goodsInOutDto.getCompanyCd(), goodsInOutDto.getGoodsId());
		} else {
			return goodsDao.selectPublicGoodsCdByKey(goodsInOutDto.getCompanyCd(), goodsInOutDto.getGoodsId());
		}
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param fromMoveGoodsCode
	 * @param moveGoodsCnt
	 * @return
	 */
	public Integer moveGoodsSell2WorkCheck(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsCode, Integer moveGoodsCnt, String haUserId) {
		Integer ret = 0 ;

		String fromMoveGoodsCode		= null ;
		String toMoveGoodsCode			= null ;
		Integer goodsStockCnt			= 0 ;

		fromMoveGoodsCode = moveGoodsCode ;

		// 移動元商品情報より移動先商品コードを求める
		GoodsDetailsDto fromGoodsDetails = this.goodsDetailsDao.selectById(companyCd, fromMoveGoodsCode, officeCd) ;
		if (null != fromGoodsDetails) {
			toMoveGoodsCode			= fromGoodsDetails.getGddSameGoodsWorkId() ;
		} else {
			ret = 1 ;
			return ret  ;
		}

		if ( null != toMoveGoodsCode && true != toMoveGoodsCode.equals("0")) {

			// 移動元商品の在庫数を求める
			GoodsInOutInputTempDto selectGoods = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, fromMoveGoodsCode, HmConst.GOODS_SALES_KBN_SELL) ;
			goodsStockCnt = selectGoods.getGoodsStockCnt() ;
		}


		if ( null == toMoveGoodsCode ) {
			// 移動先商品が定義されていない場合
			ret = 1 ;
		} else if ( null == fromMoveGoodsCode ) {
			// 移動元商品が定義されていない場合
			ret = 2 ;
		} else if ( goodsStockCnt <= 0 ) {
			// 移動元商品の在庫がない場合
			ret = 3 ;
		} else if ( goodsStockCnt < moveGoodsCnt ) {
			// 移動元商品の在庫数より移動数が多い場合
			ret = 4 ;
		} else {
			ret = 0 ;
		}

		return ret ;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する(商品区分間商品移動)
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param moveGoodsCode
	 * @param moveGoodsCnt
	 * @param movingDirection
	 * @param haUserId
	 * @return
	 */
	public Integer moveGoodsWork2SellCheck(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsCode, Integer moveGoodsCnt, String haUserId) {
		Integer ret = 0 ;

		String fromMoveGoodsCode		= null ;
		String toMoveGoodsCode			= null ;
		Integer goodsStockCnt			= 0 ;

		fromMoveGoodsCode = moveGoodsCode ;

		// 移動元商品情報より移動先商品コードを求める
		GoodsWorkDetailsDto fromGoodsDetails	= this.goodsWorkDetailsDao.selectById(companyCd, fromMoveGoodsCode, officeCd) ;
		if (null != fromGoodsDetails) {
			toMoveGoodsCode			= fromGoodsDetails.getGwdSameGoodsSellId() ;
		} else {
			ret = 1 ;
			return ret  ;
		}

		if ( null != toMoveGoodsCode && true != toMoveGoodsCode.equals("0") ) {

			// 移動元商品の在庫数を求める
			GoodsInOutInputTempDto selectGoods = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, fromMoveGoodsCode, HmConst.GOODS_SALES_KBN_WORK) ;
			goodsStockCnt = selectGoods.getGoodsStockCnt() ;
		}

		if ( null == toMoveGoodsCode ) {
			// 移動先商品が定義されていない場合
			ret = 1 ;
		} else if ( null == fromMoveGoodsCode ) {
			// 移動元商品が定義されていない場合
			ret = 2 ;
		} else if ( goodsStockCnt <= 0 ) {
			// 移動元商品の在庫がない場合
			ret = 3 ;
		} else if ( goodsStockCnt < moveGoodsCnt ) {
			// 移動元商品の在庫数より移動数が多い場合
			ret = 4 ;
		} else {
			ret = 0 ;
		}

		return ret  ;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する(店舗間商品移動)
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param moveGoodsKbn
	 * @param moveGoodsCode
	 * @param moveGoodsCnt
	 * @param moveFromPlace
	 * @param moveToPlace
	 * @param haUserId
	 * @return
	 */
	public Integer moveGoodsSelf2OtherCheck(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsKbn, String moveGoodsCode, Integer moveGoodsCnt, String moveFromPlace, List<TenpoGroupDto> selectedShopList, String haUserId) {
		Integer ret = 0 ;

		if (null == selectedShopList || selectedShopList.size() == 0) {
			ret = 1 ;
			return ret ;
		}

		// 移動対象商品の情報を取得する
		String tenpoGroupKbn			= null ;
		Integer goodsStockCnt			= 0 ;
		List<TenpoGroupDto> tenpoGroupList = new ArrayList<TenpoGroupDto>();

		if ( moveGoodsKbn.equals(HmConst.GOODS_SALES_KBN_SELL) ) {
			// 商品区分が店販の場合
			GoodsDto fromGoods				= this.goodsDao.selectById(companyCd, moveGoodsCode) ;
			Integer tenpoGroupNo			= fromGoods.getTenpoGroupNo() ;
			TenpoGroupDto tenpoGroupItem	= this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo) ;
			tenpoGroupKbn					= tenpoGroupItem.getTenpoGroupKbn() ;
			tenpoGroupList					= this.tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, tenpoGroupNo);

			// 移動元商品の在庫数を求める
			GoodsInOutInputTempDto selectGoods = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, moveGoodsCode, HmConst.GOODS_SALES_KBN_SELL) ;
			goodsStockCnt = selectGoods.getGoodsStockCnt() ;
		} else if ( moveGoodsKbn.equals(HmConst.GOODS_SALES_KBN_WORK) ) {
			// 商品区分が業務の場合
			GoodsWorkDto fromGoods			= this.goodsWorkDao.selectById(companyCd, moveGoodsCode) ;
			Integer tenpoGroupNo			= fromGoods.getTenpoGroupNo() ;
			TenpoGroupDto tenpoGroupItem	= this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo) ;
			tenpoGroupKbn					= tenpoGroupItem.getTenpoGroupKbn() ;
			tenpoGroupList					= this.tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, tenpoGroupNo);

			// 移動元商品の在庫数を求める
			GoodsInOutInputTempDto selectGoods = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, moveGoodsCode, HmConst.GOODS_SALES_KBN_WORK) ;
			goodsStockCnt = selectGoods.getGoodsStockCnt() ;
		}

		//商品の所属店舗グループに移動先として選択した店舗が含まれているか
		if (!(HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupKbn)) && !(HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupKbn))){
			for(TenpoGroupDto selectedShop : selectedShopList){
				Integer selectedTenpoGroupNo = selectedShop.getTenpoGroupNo();
				boolean existTenpoGroupFlag = false;

				for(TenpoGroupDto tenpoGroupDto : tenpoGroupList){
					if(selectedTenpoGroupNo.equals(tenpoGroupDto.getTenpoGroupNo())){
						existTenpoGroupFlag = true;
						break;
					}
				}
				if(existTenpoGroupFlag == false){
					return ret = 6;
				}
			}
		}

		if ( goodsStockCnt <= 0 ) {
			// 移動元商品の在庫がない場合
			ret = 3 ;
		} else if ( goodsStockCnt < ( moveGoodsCnt * selectedShopList.size() )) {
			// 移動元商品の在庫数より移動数が多い場合
			ret = 4 ;
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupKbn)) {
			// 商品所属が単独店舗の場合
			ret = 5 ;
		} else {
			ret = 0 ;
		}

		return ret ;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param fromMoveGoodsCode
	 * @param moveGoodsCnt
	 * @return
	 */
	public Integer moveGoodsSell2Work(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsCode, Integer moveGoodsCnt, String haUserId) {
		Integer ret = 0 ;

		String fromMoveGoodsCode		= null ;
		String fromMoveGoodsName		= null ;
		String fromMoveGoodsGroup		= null ;
		String fromMoveGoodsGroupName	= null ;
		String toMoveGoodsCode			= null ;
		String toMoveGoodsName			= null ;
		String toMoveGoodsGroup			= null ;
		String toMoveGoodsGroupName		= null ;

		fromMoveGoodsCode = moveGoodsCode ;

		// 入出庫管理テーブルへ移動元商品情報を追加するために商品情報を取得する
		GoodsDto fromGoods		= this.goodsDao.selectById(companyCd, fromMoveGoodsCode) ;
		fromMoveGoodsName		= fromGoods.getGdsGoodsName() ;
		fromMoveGoodsGroup		= fromGoods.getGdsGoodsGroup() ;
		fromMoveGoodsGroupName	= fromGoods.getGdsGoodsGroupName() ;
		// 移動元商品情報より移動先商品コードを求める
		GoodsDetailsDto fromGoodsDetails = this.goodsDetailsDao.selectById(companyCd, fromMoveGoodsCode, officeCd) ;
		if (null != fromGoodsDetails) {
			toMoveGoodsCode			= fromGoodsDetails.getGddSameGoodsWorkId() ;
		} else {
			ret = 1 ;
			return ret  ;
		}

		if ( null != toMoveGoodsCode && true != toMoveGoodsCode.equals("0")) {
			// 入出庫管理テーブルへ移動先商品情報を追加するために商品情報を取得する
			GoodsWorkDto toGoods	= this.goodsWorkDao.selectById(companyCd, toMoveGoodsCode) ;
			toMoveGoodsName			= toGoods.getGwGoodsWorkName() ;
			toMoveGoodsGroup		= toGoods.getGwGoodsGroupWork() ;
			toMoveGoodsGroupName	= toGoods.getGwGoodsGroupWorkName() ;
		}

		// 移動元商品より商品数を減算する
//			this.goodsInOutInputTempDao.updateGoodsOutMoveSalesCnt(sessionId, companyCd, officeCd, fromMoveGoodsCode, HmConst.GOODS_SALES_KBN_SELL, moveGoodsCnt) ;
		Map<Integer,Map<String, String>> addGoodsList = new HashMap<Integer,Map<String, String>>();
		Map<String, String> addGoods = new HashMap<String, String>();
		addGoods.put("goodsId",			fromMoveGoodsCode);
		addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_SELL);
		addGoods.put("goodsName",		fromMoveGoodsName);
		addGoods.put("goodsGroup",		fromMoveGoodsGroup);
		addGoods.put("goodsGroupName",	fromMoveGoodsGroupName);
		addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES));
		addGoods.put("goodsOutCnt",		Integer.toString(moveGoodsCnt));
		addGoodsList.put(0, addGoods) ;
		this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;

		//今回出庫の入出庫Noを取得
		Integer goodsInOutNo = goodsInOutDao.getCurrvalgoodsInOutNoSeq();
		//今回出庫の入出庫原価を取得
		List<GoodsInOutCostDto> goodsInOutCostList = goodsInOutCostDao.selectByGoodsInOutNo(companyCd, officeCd, HmConst.POS_SERVER_TERM_ID, goodsInOutNo);
		//出庫済み商品数
		Integer outCnt = 0;
		if(goodsInOutCostList.isEmpty() == false) {
			for(GoodsInOutCostDto goodsInOutCostDto : goodsInOutCostList) {
			//商品原価
			Double orderGoodsCost = goodsInOutCostDto.getGoodsCost();
			//商品出庫数
			Integer goodsOutCnt = goodsInOutCostDto.getGoodsOutCnt();
			// 移動元商品より商品数を加算する
	//			this.goodsInOutInputTempDao.updateGoodsInMoveSalesCnt( sessionId, companyCd, officeCd, toMoveGoodsCode,  HmConst.GOODS_SALES_KBN_WORK, moveGoodsCnt) ;
			addGoodsList	= new HashMap<Integer,Map<String, String>>();
			addGoods		= new HashMap<String, String>();
			addGoods.put("goodsId",			toMoveGoodsCode);
			addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_WORK);
			addGoods.put("goodsName",		toMoveGoodsName);
			addGoods.put("goodsGroup",		toMoveGoodsGroup);
			addGoods.put("goodsGroupName",	toMoveGoodsGroupName);
			addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES));
			addGoods.put("goodsInCnt",		Integer.toString(goodsOutCnt));
			addGoods.put("orderGoodsCost",	Double.toString(orderGoodsCost));
			addGoodsList.put(0, addGoods) ;
			this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;
			outCnt += goodsOutCnt;
			}
		}
		if(moveGoodsCnt > outCnt) {
			//残り出庫数
			Integer remainingCnt = moveGoodsCnt - outCnt;
			// 移動元商品より商品数を加算する
//			this.goodsInOutInputTempDao.updateGoodsInMoveSalesCnt( sessionId, companyCd, officeCd, toMoveGoodsCode,  HmConst.GOODS_SALES_KBN_WORK, moveGoodsCnt) ;
			addGoodsList	= new HashMap<Integer,Map<String, String>>();
			addGoods		= new HashMap<String, String>();
			addGoods.put("goodsId",			toMoveGoodsCode);
			addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_WORK);
			addGoods.put("goodsName",		toMoveGoodsName);
			addGoods.put("goodsGroup",		toMoveGoodsGroup);
			addGoods.put("goodsGroupName",	toMoveGoodsGroupName);
			addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES));
			addGoods.put("goodsInCnt",		Integer.toString(remainingCnt));
			addGoodsList.put(0, addGoods) ;
			this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;
		}

		ret = 0 ;

		return ret ;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する(商品区分間商品移動)
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param moveGoodsCode
	 * @param moveGoodsCnt
	 * @param movingDirection
	 * @param haUserId
	 * @return
	 */
	public Integer moveGoodsWork2Sell(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsCode, Integer moveGoodsCnt, String haUserId) {
		Integer ret = 0 ;

		String fromMoveGoodsCode		= null ;
		String fromMoveGoodsName		= null ;
		String fromMoveGoodsGroup		= null ;
		String fromMoveGoodsGroupName	= null ;
		String toMoveGoodsCode			= null ;
		String toMoveGoodsName			= null ;
		String toMoveGoodsGroup			= null ;
		String toMoveGoodsGroupName		= null ;

		fromMoveGoodsCode = moveGoodsCode ;

		// 入出庫管理テーブルへ移動元商品情報を追加するために商品情報を取得する
		GoodsWorkDto fromGoods	= this.goodsWorkDao.selectById(companyCd, fromMoveGoodsCode) ;
		fromMoveGoodsName		= fromGoods.getGwGoodsWorkName() ;
		fromMoveGoodsGroup		= fromGoods.getGwGoodsGroupWork() ;
		fromMoveGoodsGroupName	= fromGoods.getGwGoodsGroupWorkName() ;
		// 移動元商品情報より移動先商品コードを求める
		GoodsWorkDetailsDto fromGoodsDetails	= this.goodsWorkDetailsDao.selectById(companyCd, fromMoveGoodsCode, officeCd) ;
		if (null != fromGoodsDetails) {
			toMoveGoodsCode			= fromGoodsDetails.getGwdSameGoodsSellId() ;
		} else {
			ret = 1 ;
			return ret  ;
		}

		if ( null != toMoveGoodsCode && true != toMoveGoodsCode.equals("0") ) {
			// 入出庫管理テーブルへ移動先商品情報を追加するために商品情報を取得する
			GoodsDto toGoods		= this.goodsDao.selectById(companyCd, toMoveGoodsCode) ;
			toMoveGoodsName			= toGoods.getGdsGoodsName() ;
			toMoveGoodsGroup		= toGoods.getGdsGoodsGroup() ;
			toMoveGoodsGroupName	= toGoods.getGdsGoodsGroupName() ;
		}

		// 移動元商品より商品数を減算する
//			this.goodsInOutInputTempDao.updateGoodsOutMoveSalesCnt(sessionId, companyCd, officeCd, fromMoveGoodsCode, HmConst.GOODS_SALES_KBN_WORK, moveGoodsCnt) ;
		Map<Integer,Map<String, String>> addGoodsList = new HashMap<Integer,Map<String, String>>();
		Map<String, String> addGoods = new HashMap<String, String>();
		addGoods.put("goodsId",			fromMoveGoodsCode);
		addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_WORK);
		addGoods.put("goodsName",		fromMoveGoodsName);
		addGoods.put("goodsGroup",		fromMoveGoodsGroup);
		addGoods.put("goodsGroupName",	fromMoveGoodsGroupName);
		addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES));
		addGoods.put("goodsOutCnt",		Integer.toString(moveGoodsCnt));
		addGoodsList.put(0, addGoods) ;
		this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;

		//今回出庫の入出庫Noを取得
		Integer goodsInOutNo = goodsInOutDao.getCurrvalgoodsInOutNoSeq();
		//今回出庫の入出庫原価を取得
		List<GoodsInOutCostDto> goodsInOutCostList = goodsInOutCostDao.selectByGoodsInOutNo(companyCd, officeCd, HmConst.POS_SERVER_TERM_ID, goodsInOutNo);
		//出庫済み商品数
		Integer outCnt = 0;
		if(goodsInOutCostList.isEmpty() == false) {
			for(GoodsInOutCostDto goodsInOutCostDto : goodsInOutCostList) {
			//商品原価
			Double orderGoodsCost = goodsInOutCostDto.getGoodsCost();
			//商品出庫数
			Integer goodsOutCnt = goodsInOutCostDto.getGoodsOutCnt();
			// 移動元商品より商品数を加算する
//			this.goodsInOutInputTempDao.updateGoodsInMoveSalesCnt( sessionId, companyCd, officeCd, toMoveGoodsCode,  HmConst.GOODS_SALES_KBN_SELL, moveGoodsCnt) ;
			addGoodsList	= new HashMap<Integer,Map<String, String>>();
			addGoods		= new HashMap<String, String>();
			addGoods.put("goodsId",			toMoveGoodsCode);
			addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_SELL);
			addGoods.put("goodsName",		toMoveGoodsName);
			addGoods.put("goodsGroup",		toMoveGoodsGroup);
			addGoods.put("goodsGroupName",	toMoveGoodsGroupName);
			addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES));
			addGoods.put("goodsInCnt",		Integer.toString(goodsOutCnt));
			addGoods.put("orderGoodsCost",	Double.toString(orderGoodsCost));
			addGoodsList.put(0, addGoods) ;
			this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;
			outCnt += goodsOutCnt;
			}
		}
		if(moveGoodsCnt > outCnt) {
			//残り出庫数
			Integer remainingCnt = moveGoodsCnt - outCnt;
			// 移動元商品より商品数を加算する
//			this.goodsInOutInputTempDao.updateGoodsInMoveSalesCnt( sessionId, companyCd, officeCd, toMoveGoodsCode,  HmConst.GOODS_SALES_KBN_SELL, moveGoodsCnt) ;
			addGoodsList	= new HashMap<Integer,Map<String, String>>();
			addGoods		= new HashMap<String, String>();
			addGoods.put("goodsId",			toMoveGoodsCode);
			addGoods.put("goodsSalesKbn",	HmConst.GOODS_SALES_KBN_SELL);
			addGoods.put("goodsName",		toMoveGoodsName);
			addGoods.put("goodsGroup",		toMoveGoodsGroup);
			addGoods.put("goodsGroupName",	toMoveGoodsGroupName);
			addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES));
			addGoods.put("goodsInCnt",		Integer.toString(remainingCnt));
			addGoodsList.put(0, addGoods) ;
			this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;
		}

		ret = 0 ;


		return ret  ;
	}

	/**
	 * 商品入出庫入力用の一時データから商品入出庫データを作成する(店舗間商品移動)
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param moveGoodsKbn
	 * @param moveGoodsCode
	 * @param moveGoodsCnt
	 * @param moveFromPlace
	 * @param moveToPlace
	 * @param haUserId
	 * @return
	 */
	public Integer moveGoodsSelf2Other(String sessionId, Integer companyCd, Integer officeCd, String moveGoodsKbn, String moveGoodsCode, Integer moveGoodsCnt, String moveFromPlace, List<TenpoGroupDto> selectedShopList, String haUserId) {
		Integer ret = 0 ;

		// 移動対象商品の情報を取得する
		String fromMoveGoodsCode		= moveGoodsCode ;
		String fromMoveGoodsName		= null ;
		String fromMoveGoodsGroup		= null ;
		String fromMoveGoodsGroupName	= null ;

		if ( moveGoodsKbn.equals(HmConst.GOODS_SALES_KBN_SELL) ) {
			// 商品区分が店販の場合
			GoodsDto fromGoods				= this.goodsDao.selectById(companyCd, moveGoodsCode) ;
			fromMoveGoodsName				= fromGoods.getGdsGoodsName() ;
			fromMoveGoodsGroup				= fromGoods.getGdsGoodsGroup() ;
			GoodsGroupDto goodsGroupItem	= this.goodsGroupDao.selectById(companyCd, fromMoveGoodsGroup) ;
			fromMoveGoodsGroupName			= goodsGroupItem.getGoodsGroupName() ;
		} else if ( moveGoodsKbn.equals(HmConst.GOODS_SALES_KBN_WORK) ) {
			// 商品区分が業務の場合
			GoodsWorkDto fromGoods			= this.goodsWorkDao.selectById(companyCd, moveGoodsCode) ;
			fromMoveGoodsName				= fromGoods.getGwGoodsWorkName() ;
			fromMoveGoodsGroup				= fromGoods.getGwGoodsGroupWork() ;
			GoodsGroupWorkDto goodsGroupWorkItem = this.goodsGroupWorkDao.selectById(companyCd, fromMoveGoodsGroup) ;
			fromMoveGoodsGroupName			= goodsGroupWorkItem.getGoodsGroupWorkName() ;
		}

		for(TenpoGroupDto moveToPlace :selectedShopList){
			//移動先店舗CD
			Integer moveToOfficeCd = moveToPlace.getOfficeCd();

			// 自店舗の移動対象商品に対して商品数を減算する
//			this.goodsInOutInputTempDao.updateGoodsOutMoveOfficeCnt(sessionId, companyCd, officeCd, moveGoodsCode, moveGoodsKbn, -moveGoodsCnt) ;
			Map<Integer,Map<String, String>> addGoodsList = new HashMap<Integer,Map<String, String>>();
			Map<String, String> addGoods = new HashMap<String, String>();
			addGoods.put("goodsId",			fromMoveGoodsCode);
			addGoods.put("goodsSalesKbn",	moveGoodsKbn);
			addGoods.put("goodsName",		fromMoveGoodsName);
			addGoods.put("goodsGroup",		fromMoveGoodsGroup);
			addGoods.put("goodsGroupName",	fromMoveGoodsGroupName);
			addGoods.put("goodsInOutOpe",	Integer.toString(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE));
			addGoods.put("goodsOutCnt",		Integer.toString(moveGoodsCnt));
			// 移動元店舗名の設定
			TenpoGroupDto fromTenpo	= tenpoGroupDao.selectGroupMappingById(Integer.valueOf(moveFromPlace)) ;
			if (null != fromTenpo) {
				addGoods.put("fromShopName", 	String.valueOf(fromTenpo.getOfficeCd())) ;
			} else {
				addGoods.put("fromShopName", 	"") ;
			}
			// 移動先店舗名の設定
			OfficeDto toTenpo	= officeDao.selectByCompanyCdOfficeCd(companyCd, moveToOfficeCd) ;
			if (null != toTenpo) {
				addGoods.put("toShopName", 		String.valueOf(toTenpo.getOfficeCd())) ;
			} else {
				addGoods.put("fromShopName", 	"") ;
			}

			addGoodsList.put(0, addGoods) ;
			this.insertGoodsInOut(companyCd, officeCd, haUserId, addGoodsList) ;

			//今回出庫の入出庫Noを取得
			Integer goodsInOutNo = goodsInOutDao.getCurrvalgoodsInOutNoSeq();
			List<GoodsInOutCostDto> goodsInOutCostList = goodsInOutCostDao.selectByGoodsInOutNo(companyCd, officeCd, HmConst.POS_SERVER_TERM_ID, goodsInOutNo);
			//出庫済み商品数
			Integer outCnt = 0;
			if(goodsInOutCostList.isEmpty() == false) {
				for(GoodsInOutCostDto goodsInOutCostDto : goodsInOutCostList) {
					//商品原価
					Double orderGoodsCost = goodsInOutCostDto.getGoodsCost();
					//商品出庫数
					Integer goodsOutCnt = goodsInOutCostDto.getGoodsOutCnt();
					// 移動先店舗の入庫管理表へ移動商品情報を追加する
					Integer goodsInNo = this.goodsInManagementDetailsDao.getGoodsInNoByGoodsIndex(companyCd,
							moveToOfficeCd, moveGoodsKbn, moveGoodsCode, HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE, orderGoodsCost) ;
					if (null == goodsInNo) {
						// 入庫管理表に対象商品（識別子として入庫事象も含む）がない場合

						GoodsInManagementDetailsDto goodsData = new GoodsInManagementDetailsDto() ;
						// 商品識別情報
						goodsData.setCompanyCd(companyCd) ;
						goodsData.setOfficeCd(moveToOfficeCd) ;
						goodsData.setTermId(HmConst.POS_SERVER_TERM_ID) ;
						goodsData.setGoodsId(moveGoodsCode) ;
						goodsData.setGoodsSalesKbn(moveGoodsKbn) ;
						// 商品付加情報
						goodsData.setGoodsName(fromMoveGoodsName) ;
						goodsData.setGoodsGroup(fromMoveGoodsGroup) ;
						goodsData.setGoodsGroupName(fromMoveGoodsGroupName) ;
						// 商品入庫情報
						goodsData.setGoodsInOpe(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE) ;
						goodsData.setGoodsInDate(GrDate.getSysTimestamp()) ;
						goodsData.setGoodsInPlanCnt(goodsOutCnt) ;
						goodsData.setOrderGoodsCost(orderGoodsCost);
						// データ管理情報
						goodsData.setRegUser(haUserId) ;
						goodsData.setRegDate(GrDate.getSysTimestamp());
						goodsData.setUpdUser(haUserId) ;
						goodsData.setUpdDate(GrDate.getSysTimestamp());

						// 新規追加する
						this.goodsInManagementDetailsDao.insert(goodsData) ;
						outCnt += goodsOutCnt;
					} else {
						// 入庫管理表に対象商品（識別子として入庫事象も含む）がある場合

						// 既存管理商品に対して入庫数を加算する
						this.goodsInManagementDetailsDao.updateGoodsInPlanCnt(companyCd, moveToOfficeCd, moveGoodsKbn,
								moveGoodsCode, HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE, goodsOutCnt, orderGoodsCost) ;
						outCnt += goodsOutCnt;
					}
				}
			}
			if(moveGoodsCnt > outCnt) {
				//残り出庫数
				Integer remainingCnt = moveGoodsCnt - outCnt;
				// 移動先店舗の入庫管理表へ移動商品情報を追加する
				Integer goodsInNo = this.goodsInManagementDetailsDao.getGoodsInNoByGoodsIndex(companyCd, moveToOfficeCd,
						moveGoodsKbn, moveGoodsCode, HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE, null) ;
				if (null == goodsInNo) {
					// 入庫管理表に対象商品（識別子として入庫事象も含む）がない場合

					GoodsInManagementDetailsDto goodsData = new GoodsInManagementDetailsDto() ;
					// 商品識別情報
					goodsData.setCompanyCd(companyCd) ;
					goodsData.setOfficeCd(moveToOfficeCd) ;
					goodsData.setTermId(HmConst.POS_SERVER_TERM_ID) ;
					goodsData.setGoodsId(moveGoodsCode) ;
					goodsData.setGoodsSalesKbn(moveGoodsKbn) ;
					// 商品付加情報
					goodsData.setGoodsName(fromMoveGoodsName) ;
					goodsData.setGoodsGroup(fromMoveGoodsGroup) ;
					goodsData.setGoodsGroupName(fromMoveGoodsGroupName) ;
					// 商品入庫情報
					goodsData.setGoodsInOpe(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE) ;
					goodsData.setGoodsInDate(GrDate.getSysTimestamp()) ;
					goodsData.setGoodsInPlanCnt(remainingCnt) ;
					// データ管理情報
					goodsData.setRegUser(haUserId) ;
					goodsData.setRegDate(GrDate.getSysTimestamp());
					goodsData.setUpdUser(haUserId) ;
					goodsData.setUpdDate(GrDate.getSysTimestamp());

					// 新規追加する
					this.goodsInManagementDetailsDao.insert(goodsData) ;

				} else {
					// 入庫管理表に対象商品（識別子として入庫事象も含む）がある場合

					// 既存管理商品に対して入庫数を加算する
					this.goodsInManagementDetailsDao.updateGoodsInPlanCnt(companyCd, moveToOfficeCd, moveGoodsKbn,
							moveGoodsCode, HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE, remainingCnt, null) ;

				}
			}
			ret = 0 ;
		}

		return ret ;
	}

	/**
	 * 最後の終了した棚卸を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public GoodsStocktakingDto getLastGoodsStocktakingEnd(Integer companyCd, Integer officeCd){
		return this.goodsStocktakingDao.selectLastEndByOfficeCd(companyCd, officeCd);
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
	 * 在庫管理テーブルのカラム情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Map<String, String>> getColumnInfo(){
		return this.goodsInOutInputTempDao.getColumnInfo();
	}
	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 月次棚卸情報取得
	 * @param companyCd 会社コード
	 * @param outputDate 出力年月日
	 * @param startUniqNo 開始通し番号
	 * @return
	 */
	public List<GoodsStocktakingDetailsDto> selectMonthlyStoktakingCSVInfo(Integer companyCd, String outputDate){

		//日次明細取得
		List<GoodsStocktakingDetailsDto> srthItems = null;
		srthItems = this.goodsStocktakingDetailsDao.selectMonthlyCsvData(companyCd,outputDate.replaceAll("/",""));

		return srthItems;
	}
	/**
	 * 消費税率の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public Float getConsumptionTaxRate(Integer companyCd, Date date) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Float ctrRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(companyCd, tsDate);

		return ctrRate;
	}
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 入庫一覧CSV出力
	 *
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param schTenpoGroup	店舗ｸﾞﾙｰﾌﾟNo
	 * @return
	 */
	public List<Map<String, String>> getInCsv(Integer companyCd, String schTenpoGroup) {
		return this.goodsInManagementDetailsDao.selectInCsv(companyCd, schTenpoGroup);
	}

	/**
	 * 一括出庫対象の選択商品を抽出
	 */
	public List<GoodsInOutInputTempDto> selectedMoveOutGoods(List<GoodsInOutInputTempDto> goodsInOutInputTempList){
		List<GoodsInOutInputTempDto> selectedGdsOutInputList = new ArrayList<GoodsInOutInputTempDto>();
		for(GoodsInOutInputTempDto gioitDto : goodsInOutInputTempList){
			if(gioitDto.isMoveGoodsFlag()){
				selectedGdsOutInputList.add(gioitDto);
			}
		}

		return selectedGdsOutInputList;
	}


	/**
	 * 表示用選択店舗を取得
	 * @param companyCd
	 * @param officeCdList
	 * @return
	 */
	public List<TenpoGroupDto> getDispSelectedShop(Integer companyCd, List<String> tenpoGroupNoListStr) {
		List<Integer> tenpoGroupNoListInt = new ArrayList<Integer>();
		for(String tenpoGroupNoStr : tenpoGroupNoListStr){
			Integer tenpoGroupNoInt = Integer.parseInt(tenpoGroupNoStr);
			tenpoGroupNoListInt.add(tenpoGroupNoInt);
		}

		List<TenpoGroupDto> TenpoGroupList = this.tenpoGroupDao.selectTenpoGroupList(companyCd, tenpoGroupNoListInt);

		return TenpoGroupList;
	}


	/**
	 * 一括出庫選択商品を保存する
	 * @param companyCd
	 * @param officeCd
	 * @param selectedGdsInOutInputItems
	 * @return
	 */
	public int moveGoodsSave(Integer companyCd, Integer officeCd, String haUserId, List<GoodsInOutInputTempDto> selectedGdsInOutInputItems) {

		int cnt = 0;

		// 商品出庫保存データを全削除
		this.goodsOutListDataDao.deleteByOfficeCd(companyCd, officeCd);

		for(GoodsInOutInputTempDto goodsInOutInputTempDto : selectedGdsInOutInputItems) {
			GoodsOutListDataDto gdsOutListDataDto = new GoodsOutListDataDto();

			gdsOutListDataDto.setCompanyCd(companyCd);
			gdsOutListDataDto.setOfficeCd(officeCd);
			gdsOutListDataDto.setGoodsId(goodsInOutInputTempDto.getGoodsId());
			gdsOutListDataDto.setGoodsSalesKbn(goodsInOutInputTempDto.getGoodsSalesKbn());
			gdsOutListDataDto.setMoveGoodsCnt(goodsInOutInputTempDto.getMoveGoodsCnt());
			gdsOutListDataDto.setRegUser(haUserId);
			gdsOutListDataDto.setUpdUser(haUserId);
			Timestamp current = GrDate.getSysTimestamp();
			gdsOutListDataDto.setRegDate(current);
			gdsOutListDataDto.setTimestamp(current);
			this.goodsOutListDataDao.insert(gdsOutListDataDto);
			cnt++;
		}

		return cnt;
	}

	/**
	 * 保存した一括出庫選択商品を削除する
	 * @param companyCd
	 * @param officeCd
	 * @param selectedGdsInOutInputItems
	 * @return
	 */
	public int moveGoodsSaveDelete(Integer companyCd, Integer officeCd, String haUserId) {
		int cnt = 0;

		// 商品出庫保存データを全削除
		this.goodsOutListDataDao.deleteByOfficeCd(companyCd, officeCd);

		return cnt;
	}
	/**
	 * 保存した一括出庫選択商品の有無
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean moveGoodsSaveExsist(Integer companyCd, Integer officeCd) {
		Integer goodsOutCount = goodsOutListDataDao.selectCounByOfficeCd(companyCd, officeCd);
		if(goodsOutCount != 0) {
			return true;
		}else {
			return false;
		}

	}

}
