/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmmh/logic/OrderFormLogic.java,v 1.1 2010/06/17 08:21:32 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:21:32 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmmh.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.OrderFormDao;
import jp.co.groony.hm.dao.OrderFormDetailsDao;
import jp.co.groony.hm.dao.OrderFormGroupDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.OrderFormDetailsDto;
import jp.co.groony.hm.dto.OrderFormDto;
import jp.co.groony.hm.dto.OrderFormGroupDto;
import jp.co.groony.hm.web.hmmh.HmmhLogic;
import jp.co.groony.util.GrDate;

/**
 * 注文共通ロジック
 * 
 * @author kakuta
 */
public class OrderFormLogic extends HmmhLogic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 商品詳細テーブルDAO
	 */
	public GoodsDetailsDao goodsDetailsDao;
	
	/**
	 * 注文テーブル
	 */
	public OrderFormDao orderFormDao;
	
	/**
	 * 注文テーブル
	 */
	public OrderFormGroupDao orderFormGroupDao;
	
	/**
	 * 注文テーブル
	 */
	public OrderFormDetailsDao orderFormDetailsDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 注文データの合計金額などを計算して必要な情報を設定する。
	 */
	public void calcOrderForm(OrderFormDto orderFormDto) {
		
		//注文グループマップ
		Map<String, OrderFormGroupDto> ofgMap = new HashMap<String, OrderFormGroupDto>();
		
		//売上小計
		Integer subtotal = 0;
		//売上小計（商品割引・商品クーポン割引・商品グループ割引後）
		Integer goodsDiscountSubtotal = 0;
		//売上合計
		Integer total = 0;
		
		//注文明細データ設定
		for (OrderFormDetailsDto ofdDto : orderFormDto.getOrderFormDetailsList()) {
			
			//会社コード
			ofdDto.setCompanyCd(this.getSessionCompanyCd());
			//オフィスコード
			ofdDto.setOfficeCd(this.getSessionOfficeCd());
			
			GoodsDetailsDto gdDto = 
				goodsDetailsDao.selectByGoodsId(
						ofdDto.getCompanyCd(), 
						ofdDto.getOfficeCd(), 
						ofdDto.getGoodsId());
			
			//担当コード(販促ユーザーID)
			ofdDto.setHaUserId(orderFormDto.getHaUserId());
			//担当名（販促ユーザー名）
			ofdDto.setHaUserName(orderFormDto.getHaUserName());	
			//商品グループ
			ofdDto.setGoodsGroup(gdDto.getGdsGoodsGroup());
			// TODO: その他対応する。
			//注文時商品価格
			ofdDto.setGoodsPrice(gdDto.getGddGoodsPrice());
			//注文時商品合計金額(セール・タイムセール適用後、商品割引適用後)
			ofdDto.setGoodsTotal(this.calcGoodsTotal(ofdDto));
			//注文時ポイント区分（無、自動、手動）
			ofdDto.setPointKbn(gdDto.getGddPointKbn());
			//注文時手動設定ポイント
			ofdDto.setManualPoint(gdDto.getGddManualPoint());
			
			//注文グループデータ作成
			OrderFormGroupDto ofg = new OrderFormGroupDto();			
			if (ofgMap.containsKey(ofdDto.getGoodsGroup())) {
				ofg = (OrderFormGroupDto)ofgMap.get(ofdDto.getGoodsGroup());
			} else {
				//会社コード
				ofg.setCompanyCd(orderFormDto.getCompanyCd());
				//オフィスコード
				ofg.setOfficeCd(orderFormDto.getOfficeCd());
				//商品グループ
				ofg.setGoodsGroup(ofdDto.getGoodsGroup());
				//商品グループ名
				ofg.setGoodsGroupName(gdDto.getGdsGoodsGroupName());				
				//商品グループ合計金額
				ofg.setGoodsGroupTotal(0);
				//数量
				ofg.setAmount(0);
				//商品グループ合計金額（商品グループ割引後）
				ofg.setGoodsGroupTotalDiscounted(0);
				
				ofgMap.put(ofg.getGoodsGroup(), ofg);
			}
			//商品グループ合計金額
			ofg.setGoodsGroupTotal(ofg.getGoodsGroupTotal() + ofdDto.getGoodsTotal());
			//数量
			ofg.setAmount(ofg.getAmount() + ofdDto.getAmount());
			//売上小計
			subtotal += (ofdDto.getGoodsPrice() * ofdDto.getAmount());

		}
		
		//注文グループデータ設定
		orderFormDto.setOrderFormGroupList(new ArrayList<OrderFormGroupDto>());
		for (OrderFormGroupDto ofgDto : ofgMap.values()) {
			//商品グループ合計金額（商品グループ割引後）
			ofgDto.setGoodsGroupTotalDiscounted(ofgDto.getGoodsGroupTotal());
			//注文グループデータ追加
			orderFormDto.getOrderFormGroupList().add(ofgDto);			
			//売上小計
			goodsDiscountSubtotal += ofgDto.getGoodsGroupTotalDiscounted();
			//売上合計
			total += goodsDiscountSubtotal;
		}
		//売上小計
		orderFormDto.setSubtotal(subtotal);
		//売上小計（商品割引・商品クーポン割引・商品グループ割引後）
		orderFormDto.setGoodsDiscountSubtotal(goodsDiscountSubtotal);
		//TODO: 売上合計
		orderFormDto.setTotal(total);
	}

	
	/**
	 * 注文時商品合計金額(セール・タイムセール適用後、商品割引適用後)の計算
	 */
	private Integer calcGoodsTotal(OrderFormDetailsDto ofdDto) {
		
		Integer goodsTotal = ofdDto.getGoodsPrice();
		
		//セール値引き
		if (ofdDto.getSalePrice() != null && ofdDto.getSalePrice() > 0) {
			goodsTotal = goodsTotal - ofdDto.getSalePrice();
		}
		if (ofdDto.getSalePercent() != null && ofdDto.getSalePercent() > 0) {
			goodsTotal = goodsTotal - (ofdDto.getGoodsPrice() * (ofdDto.getSalePercent() / 100));
		}
		
		//タイムセール値引き
		if (ofdDto.getTimeSalePrice() != null && ofdDto.getTimeSalePrice() > 0) {
			goodsTotal = goodsTotal - ofdDto.getTimeSalePrice();
		}
		if (ofdDto.getTimeSalePercent() != null && ofdDto.getTimeSalePercent() > 0) {
			goodsTotal = goodsTotal - (ofdDto.getGoodsPrice() * (ofdDto.getTimeSalePercent() / 100));
		}
		
		goodsTotal = goodsTotal * ofdDto.getAmount();
		
		return goodsTotal;
	}

	/**
	 * 商品の合計件数を返す
	 */
	public Integer getTotalAmount(OrderFormDto orderFormDto) {
		
		Integer totalAmount = 0;
		List<OrderFormGroupDto> ofgl = orderFormDto.getOrderFormGroupList();
		
		for (OrderFormGroupDto ofgDto : ofgl) {
			totalAmount += ofgDto.getAmount();
		}
		return totalAmount;
	}

	/**
	 * 注文情報を登録する。
	 */
	public void register(OrderFormDto orderFormDto) {
		
		if (!Boolean.TRUE.equals(orderFormDto.getPreOrderFlag())) { 
			//注文開始日時
			orderFormDto.setCheckInDate(GrDate.getSysTimestamp());
			//登録ユーザ
			orderFormDto.setRegUser(orderFormDto.getHaUserId());
			//登録日付
			orderFormDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			orderFormDto.setUpdUser(orderFormDto.getHaUserId());
			//更新日付
			orderFormDto.setUpdDate(GrDate.getSysTimestamp());
			
			//注文の登録
			orderFormDao.insert(orderFormDto);
			
			//注文番号取得
			orderFormDto.setOrderNo(orderFormDao.getCurrvalOrderNoSeq());
		}
		
		for (OrderFormGroupDto orderFormGroupDto : orderFormDto.getOrderFormGroupList()) {
			
			if (!Boolean.TRUE.equals(orderFormGroupDto.getPreOrderFlag())) {
				//注文番号
				orderFormGroupDto.setOrderNo(orderFormDto.getOrderNo());
				//登録ユーザ
				orderFormGroupDto.setRegUser(orderFormDto.getHaUserId());
				//登録日付
				orderFormGroupDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				orderFormGroupDto.setUpdUser(orderFormDto.getHaUserId());
				//更新日付
				orderFormGroupDto.setUpdDate(GrDate.getSysTimestamp());
				
				//注文グループの登録
				orderFormGroupDao.insert(orderFormGroupDto);
			}
		}
		
		for (OrderFormDetailsDto orderFormDetailsDto : orderFormDto.getOrderFormDetailsList()) {
			
			if (!Boolean.TRUE.equals(orderFormDetailsDto.getPreOrderFlag())) {
				//注文番号
				orderFormDetailsDto.setOrderNo(orderFormDto.getOrderNo());
				//注文日時
				orderFormDetailsDto.setOrderDate(GrDate.getSysTimestamp());
				//登録ユーザ
				orderFormDetailsDto.setRegUser(orderFormDto.getHaUserId());
				//登録日付
				orderFormDetailsDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				orderFormDetailsDto.setUpdUser(orderFormDto.getHaUserId());
				//更新日付
				orderFormDetailsDto.setUpdDate(GrDate.getSysTimestamp());
				
				//注文明細の登録
				orderFormDetailsDao.insert(orderFormDetailsDto);
			}
		}
	}

	/**
	 * 注文情報を取得する。存在しない場合はnullを返す。
	 */
	public OrderFormDto getOrderForm(
			Integer sessionCompanyCd, Integer sessionOfficeCd, String tableNo) {
			
		OrderFormDto ofDto = orderFormDao.selectByTableNo(sessionCompanyCd, sessionOfficeCd, tableNo);
		
		if (ofDto != null) {
			ofDto.setOrderFormGroupList(
					orderFormGroupDao.selectByOrderNo(sessionCompanyCd, sessionOfficeCd, ofDto.getOrderNo()));
			ofDto.setOrderFormDetailsList(
					orderFormDetailsDao.selectByOrderNo(sessionCompanyCd, sessionOfficeCd, ofDto.getOrderNo()));
		}
		
		return ofDto;
	}
}
