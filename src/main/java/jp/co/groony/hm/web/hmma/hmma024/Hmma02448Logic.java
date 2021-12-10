/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsInManagementDetailsDao;
import jp.co.groony.hm.dao.GoodsInOutInputTempDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OrderListDao;
import jp.co.groony.hm.dao.OrderListDetailsDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;
import jp.co.groony.hm.dto.SupplierDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;

/**
 * 注文リスト作成 ロジック
 * @author shirokawa
 *
 */
public class Hmma02448Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 会社情報格納DAOクラス
	 */
	public CompanyDao companyDao;

	/**
	 * 注文リストDAO
	 */
	public OrderListDao orderListDao;

	/**
	 * 注文リスト明細DAO
	 */
	public OrderListDetailsDao orderListDetailsDao;

	/**
	 * 店舗情報格納DAOクラス
	 */
	public OfficeDao officeDao;

	/**
	 * 入庫管理DAO
	 */
	public GoodsInManagementDetailsDao goodsInManagementDetailsDao;

	/**
	 * 商品（店販）概要DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品（業務）概要DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * ＴｏＤｏリスト管理テーブルDAO
	 */
	public TodoListDao todoListDao;

	/**
	 * 店舗グループと店舗の対応関係テーブルDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao ;

	/**
	 * Logger
	 */
	private static Logger clog = Logger.getLogger(Hmma02448Logic.class);

	/**
	 * 商品明細 DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 業務商品明細
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 商品入出庫入力一時テーブルDAO
	 */
	public transient GoodsInOutInputTempDao goodsInOutInputTempDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 会社情報の取得
	 *
	 */
	public CompanyDto getCompanyInfo( Integer companyCd ) {
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * 仕入先情報の取得
	 *
	 */
	public SupplierDto getSupplierInfo( Integer companyCd, Integer supplierCd ) {
		return this.supplierDao.selectById(companyCd, supplierCd);

	}
	/**
	 * 店舗情報の取得
	 *
	 */
	public OfficeDto getOfficeInfo( Integer companyCd, Integer officeCd ) {
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * 注文リスト明細の件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntOrderListDetails(Integer companyCd, Integer officeCd, Integer orderListNo, boolean inputFlg){
		return this.orderListDetailsDao.selectCntByOrderListNo(companyCd, officeCd, orderListNo, inputFlg);
	}

	/**
	 * 注文リスト情報の取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OrderListDto getOrderListDto(Integer companyCd, Integer officeCd, Integer orderListNo){
		return this.orderListDao.selectById(companyCd, officeCd, orderListNo);
	}

	/**
	 * 注文リスト明細のリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<OrderListDetailsDto> selectOrderListDetails(Integer companyCd, Integer officeCd, Integer orderListNo, boolean inputFlg, int dispCntFrom, int dispCnt){
		String errorGoodsList = "" ;	// エラー発生商品名のリスト
		List<OrderListDetailsDto> dataList = this.orderListDetailsDao.selectByOrderListNo(companyCd, officeCd, orderListNo, inputFlg, dispCntFrom, dispCnt);

		for(OrderListDetailsDto dataItem : dataList) {
			// 商品コードの設定
			if ( dataItem.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
				GoodsDto goods = this.goodsDao.selectById(dataItem.getCompanyCd(), dataItem.getGoodsId()) ;
				if (null != goods) {
					dataItem.setGoodsCd(goods.getGdsPublicGoodsCd());
					TenpoGroupMappingDto tgm = this.tenpoGroupMappingDao.selectById(goods.getTenpoGroupNo(), officeCd) ;
					if ( null == tgm ) {
						if ( false == goods.getTenpoGroupName().equals("全店") && null != goods.getTenpoGroupNo() ) {
							errorGoodsList += goods.getGdsGoodsName() + "," ;
						}
					}
				} else {
					dataItem.setGoodsCd("");
					errorGoodsList += dataItem.getGoodsName() + "," ;
				}
			} else if ( dataItem.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) ) {
				GoodsWorkDto goods = this.goodsWorkDao.selectById(dataItem.getCompanyCd(), dataItem.getGoodsId()) ;
				if (null != goods) {
					dataItem.setGoodsCd(goods.getGwPublicGoodsCd());
					TenpoGroupMappingDto tgm = this.tenpoGroupMappingDao.selectById(goods.getTenpoGroupNo(), officeCd) ;
					if ( null == tgm ) {
						if ( false == goods.getTenpoGroupName().equals("全店") && null != goods.getTenpoGroupNo())  {
							errorGoodsList += goods.getGwGoodsWorkName() + "," ;
						}
					}
				} else {
					dataItem.setGoodsCd("");
					errorGoodsList += dataItem.getGoodsName() + "," ;
				}
			} else {
				dataItem.setGoodsCd("");
			}

			// 仕入先リストの設定
			Integer supplierCd = dataItem.getSupplierCd() ;
			if ( null != supplierCd ) {
				SupplierDto supplierInfo = this.getSupplierInfo(companyCd, supplierCd) ;
				if ( null != supplierInfo ) {
					dataItem.setSupplierName(supplierInfo.getSupplierName()) ;
					dataItem.setSupplierNameKana(supplierInfo.getSupplierNameKana()) ;
					dataItem.setSupplierTel(supplierInfo.getSupplierTel()) ;
					dataItem.setSupplierFax(supplierInfo.getSupplierFax()) ;
					dataItem.setSupplierMailAddress(supplierInfo.getSupplierMailAddress()) ;
				}
			}
		}

		//商品原価の取得
		for(OrderListDetailsDto oldDto : dataList) {
			//注文商品原価が無い場合に初期値として設定
			if(oldDto.getOrderGoodsCost() == null) {
				if ( oldDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
					GoodsDetailsDto goodsDetailsDto = this.goodsDetailsDao.selectById(oldDto.getCompanyCd(), oldDto.getGoodsId(), officeCd);
					if(goodsDetailsDto.getGddGoodsCost() != null) {
						//商品原価を設定
						oldDto.setOrderGoodsCost(goodsDetailsDto.getGddGoodsCost().doubleValue());
					}
				}else if(oldDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) ) {
					GoodsWorkDetailsDto goodsWorkDetailsDto = this.goodsWorkDetailsDao.selectById(oldDto.getCompanyCd(), oldDto.getGoodsId(),officeCd) ;
					if (goodsWorkDetailsDto.getGwdGoodsCost() != null) {
						oldDto.setOrderGoodsCost(goodsWorkDetailsDto.getGwdGoodsCost().doubleValue());
					}
				}
			}
		}

		if ("" != errorGoodsList) {
			Object[] args = { errorGoodsList.substring(0, errorGoodsList.length()-1) };
			FacesMessageUtil.addInfoMessage( "Eapp1303", args );
		}

		return  dataList;
	}

	/**
	 * 承認内容を確認する
	 * @param companyCd
	 * @param officeCd
	 * @param authUserId
	 * @return
	 */
	public Integer confAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo, String authUserId){
		// 注文内容を確認する
		// 注文管理では注文リストで上記管理を行うため注文管理一覧側への変更処理は不要

		// Todoリスト完了
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId	= orderListNo;
		this.todoListDao.updateTodoDataForDelFlg(companyCd, officeCd, todoKbn, todoId, authUserId, true);

		// 注文リストへ承認者情報を記録する
		int cnt = this.orderListDao.updateConfAuthMode(companyCd, officeCd, orderListNo, authUserId);

		return cnt;
	}

	/**
	 * 入庫管理表へ注文商品情報を追加する
	 * @param companyCd
	 * @param officeCd
	 * @param authUserId
	 * @return
	 */
	public boolean setGooodsInManagementList(List<OrderListDetailsDto> orderListDetailsItems, String termId, String authUserId){

		// 注文対象選択チェックの反映
		for(OrderListDetailsDto orderListDetailsItem : orderListDetailsItems) {
			Integer companyCd		= orderListDetailsItem.getCompanyCd() ;
			Integer officeCd		= orderListDetailsItem.getOfficeCd() ;
			String goodsSalesKbn	= orderListDetailsItem.getGoodsSalesKbn() ;
			String goodsId			= orderListDetailsItem.getGoodsId() ;
			String goodsName		= orderListDetailsItem.getGoodsName() ;
			String goodsGroup		= orderListDetailsItem.getGoodsGroup() ;
			String goodsGroupName	= orderListDetailsItem.getGoodsGroupName() ;
			Integer goodsInOpe		= HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER ;
			Integer supplierCd = orderListDetailsItem.getSupplierCd();
			Double orderGoodsCost = orderListDetailsItem.getOrderGoodsCost();

			// 入庫管理対象商品有無の判定
//			int goodsCount = this.goodsInManagementDetailsDao.getCountByGoods(companyCd, officeCd, goodsSalesKbn, goodsId) ;
//			if (1 <= goodsCount) {
//				// 管理対象商品の場合
//				Integer goodsInPlanCntDelta	= orderListDetailsItem.getOrderCnt() ;
//				this.goodsInManagementDetailsDao.updateGoodsInPlanCnt(companyCd, officeCd, goodsSalesKbn, goodsId, goodsInOpe, goodsInPlanCntDelta) ;
//			} else {
				// 管理対象外商品の場合
				Integer goodsInPlanCnt		= orderListDetailsItem.getOrderCnt() ;
				this.goodsInManagementDetailsDao.insertGoodsInfo(companyCd, officeCd, termId, goodsId, goodsName, goodsGroup, goodsGroupName, goodsSalesKbn, goodsInOpe, goodsInPlanCnt, authUserId, supplierCd, orderGoodsCost);
//			}

			Integer goodsInNo = this.goodsInManagementDetailsDao.getCurrvalGoodsInNoSeq();
			orderListDetailsItem.setGimdOfficeCd(officeCd);
			orderListDetailsItem.setGimdTermId(termId);
			orderListDetailsItem.setGimdGoodsInNo(goodsInNo);

			Integer orderListNo = orderListDetailsItem.getOrderListNo();
			this.orderListDetailsDao.updateGimdGoodsInNo(companyCd, officeCd, goodsId, goodsSalesKbn, orderListNo, officeCd, termId, goodsInNo, authUserId);
		}

		return true;
	}

	/**
	 * 注文数更新
	 * @param orderListDetailsItems
	 * @param userId
	 */
	public void updateOrderCnt(List<OrderListDetailsDto> orderListDetailsItems, String userId, List<String> updateFailedGoodsNameList) {

		int cnt;

		for(OrderListDetailsDto orderListDetails : orderListDetailsItems) {
			if(orderListDetails.getBeforeOrderCnt() != null && !orderListDetails.getOrderCnt().equals(orderListDetails.getBeforeOrderCnt())) {

				//注文リスト明細 注文数更新
				cnt = this.orderListDetailsDao.updateOrderCnt(orderListDetails.getCompanyCd(), orderListDetails.getOfficeCd(),
						orderListDetails.getGoodsId(), orderListDetails.getGoodsSalesKbn(), orderListDetails.getOrderListNo(), orderListDetails.getOrderCnt(), userId);
				clog.info("[Hmma02448Logic]注文リスト明細 注文数更新 件数:" + cnt + " 注文数:" + orderListDetails.getBeforeOrderCnt() + "→" + orderListDetails.getOrderCnt() +
						" companyCd:" + orderListDetails.getCompanyCd() + " officeCd:" + orderListDetails.getOfficeCd() + " goodsId:" + orderListDetails.getGoodsId() +
						" goodsSalesKbn:" + orderListDetails.getGoodsSalesKbn() + " orderListNo:" + orderListDetails.getOrderListNo());

				//変更前の注文数に更新後の値を入れる
				orderListDetails.setBeforeOrderCnt(orderListDetails.getOrderCnt());

				//商品入庫管理テーブル 入庫数（予定）更新
				cnt = this.goodsInManagementDetailsDao.updateGoodsInPlanCntById(orderListDetails.getCompanyCd(),
						orderListDetails.getGimdOfficeCd(), orderListDetails.getGimdTermId(),
						orderListDetails.getGimdGoodsInNo(), orderListDetails.getOrderCnt(), userId);
				clog.info("[Hmma02448Logic]商品入庫管理テーブル 入庫数（予定）更新 件数:" + cnt + " 入庫数（予定）:" + orderListDetails.getOrderCnt() +
						" companyCd:" + orderListDetails.getCompanyCd() + " officeCd:" + orderListDetails.getGimdOfficeCd() +
						" termId:" + orderListDetails.getGimdTermId() + " goodsInNo:" + orderListDetails.getGimdGoodsInNo());

				if(cnt == 0) {
					updateFailedGoodsNameList.add(orderListDetails.getGoodsName());
				}
			}
		}

	}

	/**
	 * 入庫管理が未入力かチェックする
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param goodsInNo
	 * @return
	 */
	public boolean checkGoodsInManagementDetails(Integer companyCd, Integer officeCd, String termId, Integer goodsInNo) {

		GoodsInManagementDetailsDto gimd = this.goodsInManagementDetailsDao.selectById(companyCd, officeCd, termId, goodsInNo);

		if(gimd != null) {
			if(gimd.getGoodsInResultCnt() == 0
					&& gimd.getGoodsInResultSum() == 0
					&& gimd.getGoodsStockoutCnt() == 0
					&& gimd.getGoodsStockoutSum() == 0) {
				return true;
			}
		}

		return false;
	}

	/**
	 * updateResetGoodsOrderTarget
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 */
	public void updateResetGoodsOrderTarget(String sessionId, Integer companyCd, Integer officeCd) {
		this.goodsInOutInputTempDao.updateResetGoodsOrderTarget(sessionId, companyCd, officeCd);
	}

}
