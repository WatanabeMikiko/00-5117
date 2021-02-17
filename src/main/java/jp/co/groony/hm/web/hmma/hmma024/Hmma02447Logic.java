/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.OrderListDao;
import jp.co.groony.hm.dao.OrderListDetailsDao;
import jp.co.groony.hm.dao.OrderListInputTempDao;
import jp.co.groony.hm.dao.OrderListInputTempSaveDataDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OrderListDetailsDto;
import jp.co.groony.hm.dto.OrderListDto;
import jp.co.groony.hm.dto.OrderListInputTempDto;
import jp.co.groony.util.GrDate;

/**
 * 注文リスト作成 ロジック
 * @author shirokawa
 *
 */
public class Hmma02447Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 注文リストDAO
	 */
	public OrderListDao orderListDao;

	/**
	 * 注文リスト明細DAO
	 */
	public OrderListDetailsDao orderListDetailsDao;

	/**
	 * 注文リスト入力一時DAO
	 */
	public OrderListInputTempDao orderListInputTempDao;

	/**
	 * 注文リスト入力一時保存データDAO
	 */
	public OrderListInputTempSaveDataDao orderListInputTempSaveDataDao;

	/**
	 * ＴｏＤｏリスト管理テーブルDAO
	 */
	public TodoListDao todoListDao;

	/**
	 * 商品（店販）概要DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品（業務）概要DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 商品明細 DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 業務商品明細
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 一時データ存在チェック
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isTempData(String sessionId, Integer companyCd, Integer officeCd){
		//件数が1件でもあればtrueを返す
		if(0 < this.orderListInputTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd))
			return true;
		else
			return false;
	}

	/**
	 * 注文リスト入力用の一時データを作成する
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public int insertInputList(String sessionId, HansokuUserDto huDto, Integer officeCd, String invokerObject, boolean loadInputListSaveDataFlag){
		if (null != invokerObject && invokerObject.equals("Hmma02440Page")) {
			//同じセッションIDのデータが残っていた場合削除する
			this.orderListInputTempDao.deleteAllSelect(sessionId);

			if(!loadInputListSaveDataFlag) {
				// 注文情報入力用一時データを作成する（在庫管理表上で注文選択された商品）
				return this.orderListInputTempDao.insertInputListFromGoodsInOutInputTemp(sessionId, true, huDto.getHaUserId());
			}else {
				// 注文情報入力用一時データを作成する（注文リスト入力一時保存データから）
				return this.orderListInputTempDao.insertInputListFromSaveData(huDto.getCompanyCd(), officeCd, huDto.getHaUserId(), sessionId, huDto.getHaUserId());
			}
		} else if (null != invokerObject && invokerObject.equals("Hmma0244BPage")) {
			// 注文情報入力用一時データへ商品を追加する（商品追加表上で追加選択された商品）
			return this.orderListInputTempDao.addInputListFromGoodsSelectTemp(sessionId, true, huDto.getHaUserId());
		} else {
			//同じセッションIDのデータが残っていた場合削除する
			this.orderListInputTempDao.deleteAllSelect(sessionId);

			// 注文情報入力用一時データを作成する（管理対象全商品）
			return this.orderListInputTempDao.insertInputList(sessionId, huDto.getCompanyCd(), officeCd, huDto.getHaUserId());
		}
	}

	/**
	 * 注文リスト入力用の一時データの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntInputList(String sessionId, Integer companyCd, Integer officeCd){
		return this.orderListInputTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd);
	}

	/**
	 * 注文リスト入力用の一時データを作成する
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public void deleteInputData(String sessionId, HansokuUserDto huDto, Integer officeCd, String goodsId, String goodsKbn){
		//注文リスト入力用の一時データを作成する
		this.orderListInputTempDao.deleteInputData(sessionId, huDto.getCompanyCd(), officeCd, huDto.getHaUserId(), goodsId, goodsKbn);
	}

	/**
	 * 注文リスト入力用の一時データのリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<OrderListInputTempDto> selectInputList(String sessionId, Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt){

		List<OrderListInputTempDto> orderListInputTempList = this.orderListInputTempDao.selectDefaultSupplierCdBySessionIdOfficeCd(sessionId, companyCd, officeCd, dispCntFrom, dispCnt);

		for(OrderListInputTempDto gioitDto : orderListInputTempList){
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
		}

		//商品原価の取得
		for(OrderListInputTempDto olitDto : orderListInputTempList) {
			//注文商品原価が無い場合に初期値として設定
			if(olitDto.getOrderGoodsCost() == null) {
				if ( olitDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
					GoodsDetailsDto goodsDetailsDto = this.goodsDetailsDao.selectById(olitDto.getCompanyCd(), olitDto.getGoodsId(), officeCd);
					if(goodsDetailsDto.getGddGoodsCost() != null) {
						//商品原価を設定
						olitDto.setOrderGoodsCost(goodsDetailsDto.getGddGoodsCost().doubleValue());
					}
				}else if(olitDto.getGoodsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK) ) {
					GoodsWorkDetailsDto goodsWorkDetailsDto = this.goodsWorkDetailsDao.selectById(olitDto.getCompanyCd(), olitDto.getGoodsId(),officeCd) ;
					if (goodsWorkDetailsDto.getGwdGoodsCost() != null) {
						olitDto.setOrderGoodsCost(goodsWorkDetailsDto.getGwdGoodsCost().doubleValue());
					}
				}
			}
		}

		return  orderListInputTempList ;
	}

	/**
	 * 仕入先・注文数・原価指定有無の確認
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean checkOrderInfo(String sessionId, Integer companyCd, Integer officeCd) {
		boolean ret = true ;

		List<OrderListInputTempDto> dataList = this.orderListInputTempDao.selectBySessionIdOfficeCd(sessionId, companyCd, officeCd, 0, 0);

		for(OrderListInputTempDto dataItem : dataList) {
			Integer supplierCd	= dataItem.getSupplierCd() ;
			Integer orderCnt	= dataItem.getOrderCnt() ;
			Double orderGoodsCost = dataItem.getOrderGoodsCost();
			if ( null == supplierCd || (null == orderCnt || 0 == orderCnt) || null == orderGoodsCost) {
				ret = false ;
				break ;
			}
		}

		return ret ;
	}

	/**
	 * 注文リスト入力用の一時データを更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateInputList(List<OrderListInputTempDto> olitList, String haUserId){
		int cnt = 0;
		for(OrderListInputTempDto olitDto : olitList){
			olitDto.setUpdUser(haUserId);
			cnt += this.orderListInputTempDao.update(olitDto);
		}
		return cnt;
	}

	/**
	 * 注文リスト入力用の一時データの注文数をリセットする
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public int updateOrderCntReset(String sessionId, HansokuUserDto huDto, Integer officeCd){
		return this.orderListInputTempDao.updateOrderCntReset(sessionId, huDto.getCompanyCd(), officeCd, huDto.getHaUserId());
	}

	/**
	 * 注文リスト入力一時保存データ削除
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 */
	public void deleteInputListSaveData(Integer companyCd, Integer officeCd, String haUserId) {
		//既にある保存データを削除する
		this.orderListInputTempSaveDataDao.deleteByHaUserId(companyCd, officeCd, haUserId);
	}

	/**
	 * 注文リスト入力一時テーブルから注文リスト入力一時保存データテーブルに保存する
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 */
	public void saveInputList(String sessionId, Integer companyCd, Integer officeCd, String haUserId) {

		//既にある保存データは削除する
		this.orderListInputTempSaveDataDao.deleteByHaUserId(companyCd, officeCd, haUserId);

		//注文リスト入力一時テーブルから注文リスト入力一時保存データテーブルにインサートする
		this.orderListInputTempSaveDataDao.insertFromOrderListInputTemp(sessionId, companyCd, officeCd, haUserId);
	}

	/**
	 * 一時データから注文リスト（明細含む）を作成してDBにインサートする
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public Map<String, Integer> insertOrderList(String sessionId, HansokuUserDto huDto, Integer officeCd){

		int insCnt = 0;

		//注文リストのオブジェクト作成
		OrderListDto olDto = new OrderListDto();

		//注文リストを作成しDBにインサートする
		olDto.setCompanyCd(huDto.getCompanyCd());
		olDto.setOfficeCd(officeCd);
		olDto.setRegUser(huDto.getHaUserId());
		olDto.setRegDate(GrDate.getSysTimestamp());
		olDto.setUpdUser(huDto.getHaUserId());
		olDto.setTimestamp(GrDate.getSysTimestamp());
		insCnt += this.orderListDao.insert(olDto);

		//追加した注文リストの注文リストNOを取得してDTOに設定
		Integer orderListNo = this.orderListDao.getCurrvalOrderListNoSeq() ;
		olDto.setOrderListNo(orderListNo);

		//注文リスト入力一時データを取得する
		List<OrderListInputTempDto> olitList = this.orderListInputTempDao.selectBySessionIdOfficeCd(sessionId, huDto.getCompanyCd(), officeCd, 0, 0);

		//注文リスト入力一時データから注文リスト明細データを作成する
		for(OrderListInputTempDto olitDto : olitList){
			//注文リスト明細データを作成する
			OrderListDetailsDto oldDto = new OrderListDetailsDto();
			oldDto.setCompanyCd(olDto.getCompanyCd());
			oldDto.setOfficeCd(olDto.getOfficeCd());
			oldDto.setOrderListNo(olDto.getOrderListNo());
			oldDto.setGoodsId(olitDto.getGoodsId());
			oldDto.setGoodsSalesKbn(olitDto.getGoodsSalesKbn());
			oldDto.setGoodsName(olitDto.getGoodsName());
			oldDto.setGoodsNameKana(olitDto.getGoodsNameKana());
			oldDto.setGoodsGroup(olitDto.getGoodsGroup());
			oldDto.setGoodsGroupName(olitDto.getGoodsGroupName());
			oldDto.setGoodsStockCnt(olitDto.getGoodsStockCnt());
			oldDto.setGoodsProperStockCnt(olitDto.getGoodsProperStockCnt());
			oldDto.setOrderCnt(olitDto.getOrderCnt());
			oldDto.setOrderCntInputFlg(olitDto.isOrderCntInputFlg());
			oldDto.setSupplierCd(olitDto.getSupplierCd());
			oldDto.setSupplierName(olitDto.getSupplierName());
			oldDto.setSupplierNameKana(olitDto.getSupplierNameKana());
			oldDto.setSupplierTel(olitDto.getSupplierTel());
			oldDto.setSupplierFax(olitDto.getSupplierFax());
			oldDto.setSupplierMailAddress(olitDto.getSupplierMailAddress());
			oldDto.setSupplierAddress(olitDto.getSupplierAddress());
			oldDto.setRegUser(huDto.getHaUserId());
			oldDto.setRegDate(GrDate.getSysTimestamp());
			oldDto.setUpdUser(huDto.getHaUserId());
			oldDto.setTimestamp(GrDate.getSysTimestamp());
			oldDto.setOrderGoodsCost(olitDto.getOrderGoodsCost());
			//注文リスト明細データをDBにインサートする
			insCnt += this.orderListDetailsDao.insert(oldDto);
		}

		Map<String, Integer> returnDataList =new HashMap<String, Integer>();
		returnDataList.put("insertDataCount",	insCnt) ;
		returnDataList.put("orderListNo",		orderListNo) ;

		return returnDataList ;
	}

	/**
	 * 注文リスト明細リストを取得（PDF印刷用）
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public List<OrderListDetailsDto> getOrderListDetailsList(String sessionId, HansokuUserDto huDto, Integer officeCd, boolean inputFlg){

		//注文リスト明細リストを作成
		List<OrderListDetailsDto> oldList = new ArrayList<OrderListDetailsDto>();

		//注文リスト入力一時データを取得する
		List<OrderListInputTempDto> olitList = this.orderListInputTempDao.selectSupplierOrderListBySessionIdOfficeCd(sessionId, huDto.getCompanyCd(), officeCd, 0, 0);

		//注文リスト入力一時データから注文リスト明細データを作成する
		for(OrderListInputTempDto olitDto : olitList){
			if(inputFlg && !(olitDto.getOrderCnt() > 0))continue;
			//注文リスト明細データを作成する
			OrderListDetailsDto oldDto = new OrderListDetailsDto();
			oldDto.setCompanyCd(huDto.getCompanyCd());
			oldDto.setOfficeCd(officeCd);
			oldDto.setGoodsId(olitDto.getGoodsId());
			oldDto.setGoodsSalesKbn(olitDto.getGoodsSalesKbn());
			oldDto.setGoodsName(olitDto.getGoodsName());
			oldDto.setGoodsNameKana(olitDto.getGoodsNameKana());
			oldDto.setGoodsGroup(olitDto.getGoodsGroup());
			oldDto.setGoodsGroupName(olitDto.getGoodsGroupName());
			oldDto.setGoodsStockCnt(olitDto.getGoodsStockCnt());
			oldDto.setGoodsProperStockCnt(olitDto.getGoodsProperStockCnt());
			oldDto.setOrderCnt(olitDto.getOrderCnt());
			oldDto.setOrderCntInputFlg(olitDto.isOrderCntInputFlg());
			oldDto.setSupplierCd(olitDto.getSupplierCd());
			oldDto.setSupplierName(olitDto.getSupplierName());
			oldDto.setSupplierNameKana(olitDto.getSupplierNameKana());
			oldDto.setSupplierTel(olitDto.getSupplierTel());
			oldDto.setSupplierFax(olitDto.getSupplierFax());
			oldDto.setSupplierMailAddress(olitDto.getSupplierMailAddress());
			oldDto.setSupplierAddress(olitDto.getSupplierAddress());
			oldDto.setRegUser(huDto.getHaUserId());
			oldDto.setRegDate(GrDate.getSysTimestamp());
			oldDto.setUpdUser(huDto.getHaUserId());
			oldDto.setTimestamp(GrDate.getSysTimestamp());
			oldDto.setOrderGoodsCost(olitDto.getOrderGoodsCost());
			//注文リスト明細リストに追加
			oldList.add(oldDto);
		}

		return oldList;
	}

	/**
	 * 商品削除
	 * @param
	 * @return
	 */
	public int deleteOrders(final List<OrderListInputTempDto> orderListInputTempItems){

		int delCnt = 0;
		for(OrderListInputTempDto gdDto : (List<OrderListInputTempDto>) orderListInputTempItems){
			//削除チェックありなら削除
			if(true == gdDto.isDelflg()){
				try{
					//DB削除
					this.orderListInputTempDao.delete(gdDto);
					delCnt++;
				} catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add(gdDto.getGoodsName() + "[商品ID=" + gdDto.getGoodsId() + "]");
					throw new SRuntimeException("Wapp0007", olist.toArray());
				}
			}
		}

		return delCnt;
	}

	/**
	 * 承認モードを設定する
	 * @param orderListNo
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	public Integer setAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo, String reqUserId, String authUserId, String schTenpoGroup){
		// 注文の承認ユーザーを設定する
		// 注文管理では注文リストで上記管理を行うため注文管理一覧側への変更処理は不要

		// Todoリスト追加
		Integer todoKbn		= HmConst.TODO_KBN_IN_AUTH  ;
		Integer todoId		= orderListNo ;
		String todoMessage	= "<a href=\"../hmma024/hmma02448.html?schTenpoGroup=" + schTenpoGroup + "&orderListNo=" + orderListNo + "\" target=\"_parent\">注文内容</a>を確認して下さい" ;
		this.todoListDao.insertTodoData(companyCd, officeCd, todoKbn, todoId, authUserId, todoMessage, reqUserId);

		// 注文リストへ承認者情報を記録する
		int cnt = this.orderListDao.updateSetAuthMode(companyCd, officeCd, orderListNo, reqUserId, authUserId);

		return cnt ;
	}

	/**
	 * 承認モードを解除する
	 * @param orderListNo
	 * @param reqUserId
	 * @return
	 */
	public Integer unsetAuthMode(Integer companyCd, Integer officeCd, Integer orderListNo, String reqUserId){
		// 注文の承認ユーザーを解除する
		// 注文管理では注文リストで上記管理を行うため注文管理一覧側への変更処理は不要

		// Todoリスト削除
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId	= orderListNo;
		this.todoListDao.deleteTodoData(companyCd, officeCd, todoKbn, todoId, reqUserId);

		// 注文リストより承認者情報を削除する
		int cnt = this.orderListDao.updateUnsetAuthMode(companyCd, officeCd, orderListNo, reqUserId);

		return cnt ;
	}

	/**
	 * 1商品の注文金額が1億円を超えていないかチェックする。
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return true：1億円以上あり、1億円以上なし
	 */
	public boolean checkOrderMillion(String sessionId, Integer companyCd, Integer officeCd) {

		List<OrderListInputTempDto> olitList = this.orderListInputTempDao.selectGoodsCostBySessionIdOfficeCd(sessionId, companyCd, officeCd);

		for(OrderListInputTempDto olitDto : olitList) {
			if (olitDto.getOrderCnt() != null) {
				if (olitDto.getGoodsPrice() != null
					&& (olitDto.getOrderCnt() * olitDto.getGoodsPrice() >= 100000000 || olitDto.getOrderCnt() * olitDto.getGoodsPrice() <= -100000000)) {
					return true;
				}
				if (olitDto.getGoodsCost() != null
					&& (olitDto.getOrderCnt() * olitDto.getGoodsCost() >= 100000000 || olitDto.getOrderCnt() * olitDto.getGoodsCost() <= -100000000)) {
					return true;
				}
			}
		}

		return false;
	}

}
