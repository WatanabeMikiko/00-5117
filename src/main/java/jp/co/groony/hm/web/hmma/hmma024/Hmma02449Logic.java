/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsInManagementDetailsDao;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dao.GoodsInOutInputTempDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsInManagementDetailsDto;
import jp.co.groony.hm.dto.GoodsInOutDto;
import jp.co.groony.hm.dto.GoodsInOutInputTempDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 在庫管理（商品入庫管理） ロジック
 * @author kubota
 *
 */
public class Hmma02449Logic extends Hmma024Logic {
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品入庫管理テーブルDAO
	 */
	public transient GoodsInManagementDetailsDao goodsInManagementDetailsDao;

	/**
	 * ＴｏＤｏリスト管理テーブルDAO
	 */
	public transient TodoListDao todoListDao;

	/**
	 * 商品入出庫DAO
	 */
	public transient GoodsInOutDao goodsInOutDao;

	/**
	 * 商品（店販）概要DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 商品（業務）概要DAO
	 */
	public transient GoodsWorkDao goodsWorkDao;

	/**
	 * 商品入出庫入力一時テーブルDAO
	 */
	public transient GoodsInOutInputTempDao goodsInOutInputTempDao;

	private Map<Integer, String> operationNameMap ;

	public transient Hmma02440Logic hmma02440Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * コンストラクタ
	 * @return
	 */
	Hmma02449Logic() {
		this.operationNameMap = new HashMap<Integer, String>();
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_ORDER,		"注文");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN,		"返品");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_OFFICE,	"店舗間入庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_IN_MOVE_SALES,	"区分間入庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_SALES,		"販売");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_DISPOSAL,	"調整");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_OFFICE,	"店舗間出庫");
		this.operationNameMap.put(HmConst.GOODS_IN_OUT_OPERATION_OUT_MOVE_SALES,	"区分間出庫");
	}

	/**
	 * 商品入庫管理データの件数取得
	 * @param companyCd
	 * @param officeCd
	 * @param selectSalesKbnTab
	 * @param schGoodsName
	 * @param authTarget
	 * @return
	 */
	public int getCntGoodsManagement(Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, String authTarget){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		return this.goodsInManagementDetailsDao.selectCountByOfficeCd(companyCd, officeCd, goodsSalesKbn, schGoodsName, authTarget);
	}

	/**
	 * 商品入庫管理データのリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param selectSalesKbnTab
	 * @param schGoodsName
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param authTarget
	 * @return
	 */
	public List<GoodsInManagementDetailsDto> getItemsGoodsManagement(
			String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, String updUserId,
			int dispCntFrom, int dispCnt, String authTarget){

		String goodsSalesKbn = "";
		String errorGoodsList = "" ;	// エラー発生商品名のリスト

		if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma02449Page.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		//リスト取得
		List<GoodsInManagementDetailsDto> gioitList =
				this.goodsInManagementDetailsDao.selectItemsByOfficeCd(
						companyCd, officeCd, goodsSalesKbn, schGoodsName, dispCntFrom, dispCnt, authTarget);

		//今回入庫、今回出庫の変更前の値を保持しておく
		for(GoodsInManagementDetailsDto gioitDto : gioitList){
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

			// 在庫数(実在)
			//リスト取得
			boolean myGoods_flg = true ;
			GoodsInOutInputTempDto goodsInOutInputTemp = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, gioitDto.getGoodsId(), goodsSalesKbn);
			if (null != goodsInOutInputTemp) {
				gioitDto.setGoodsStockBeforeCnt(goodsInOutInputTemp.getGoodsStockCnt());
				if (null == gioitDto.getGoodsStockBeforeCnt()) {
					gioitDto.setGoodsStockBeforeCnt(0);
				}
			} else {
				//商品入出庫入力用の一時データを作成する
				this.hmma02440Logic.insertInputList2(sessionId, companyCd, officeCd, updUserId, null, null);
				goodsInOutInputTemp = this.goodsInOutInputTempDao.selectById(sessionId, companyCd, officeCd, gioitDto.getGoodsId(), goodsSalesKbn);
				if (null != goodsInOutInputTemp) {
					gioitDto.setGoodsStockBeforeCnt(goodsInOutInputTemp.getGoodsStockCnt());
					if (null == gioitDto.getGoodsStockBeforeCnt()) {
						gioitDto.setGoodsStockBeforeCnt(0);
					}
				} else {
					gioitDto.setGoodsStockBeforeCnt(0);
					myGoods_flg = false ;
				}
			}

			// 入庫残数
			if (myGoods_flg) {
				gioitDto.setGoodsInBackorderCnt(gioitDto.getGoodsInPlanCnt()-(gioitDto.getGoodsInResultSum()+gioitDto.getGoodsStockoutSum()));
				if (null == gioitDto.getGoodsInBackorderCnt()) {
					gioitDto.setGoodsInBackorderCnt(0);
				}
			} else {
				// 自店舗管理対象外商品のため削除対象にする
				gioitDto.setGoodsInPlanCnt(0);
				gioitDto.setGoodsInBackorderCnt(0);
				errorGoodsList += gioitDto.getGoodsName() + "," ;
			}
			// 在庫数(入庫後)
			gioitDto.setGoodsStockAfterCnt(gioitDto.getGoodsStockBeforeCnt()+gioitDto.getGoodsInResultCnt() + gioitDto.getGoodsInResultSum());
			if (null == gioitDto.getGoodsStockAfterCnt()) {
				gioitDto.setGoodsStockAfterCnt(0);
			}
			// 入庫種別
			gioitDto.setGoodsInOpeName(this.operationNameMap.get(gioitDto.getGoodsInOpe())) ;
		}

		if ("" != errorGoodsList) {
			Object[] args = { errorGoodsList.substring(0, errorGoodsList.length()-1) };
			FacesMessageUtil.addInfoMessage( "Eapp1302", args );
		}

		return gioitList;
	}

	/**
	 * 商品入出庫入力用の一時データを更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateInputList(List<GoodsInManagementDetailsDto> gioitList, String updUserId){
		int cnt = 0;

		for(GoodsInManagementDetailsDto gioitDto : gioitList){
			if(gioitDto.isEdit()){
				cnt += this.goodsInManagementDetailsDao.updateData(gioitDto.getGoodsInNo(), gioitDto.getGoodsInResultCnt(), gioitDto.getGoodsStockoutCnt(), gioitDto.getGoodsAuthTarget(), updUserId);
			}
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

	/**
	 * 商品削除
	 * @param
	 * @return
	 */
	public int deleteGoods(final List<GoodsInManagementDetailsDto> goodsInManagementDetailsItems){

		int delCnt = 0;
		for(GoodsInManagementDetailsDto gdDto : (List<GoodsInManagementDetailsDto>) goodsInManagementDetailsItems){
			//削除チェックありなら削除
			if(true == gdDto.isDelflg()){
				try{
					//DB削除
					this.goodsInManagementDetailsDao.delete(gdDto);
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
	 * 入庫管理テーブルへ商品を追加する
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public int addGoodsInManagementDetailsFromGoodsSelectTemp(String sessionId, String termId, HansokuUserDto huDto){
		Integer goodsInOpe = HmConst.GOODS_IN_OUT_OPERATION_IN_RETRUN ;
		return this.goodsInManagementDetailsDao.insertGoodsFromGoodsSelectTemp(sessionId, termId, goodsInOpe, true, huDto.getHaUserId());
	}

	/**
	 * 入庫完了商品（入庫残数ゼロ）の管理リストからの削除
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int deleteGoodsInBackorderCntZeroItems(Integer companyCd, Integer officeCd){
		return this.goodsInManagementDetailsDao.deleteGoodsInBackorderCntZeroItems(companyCd, officeCd);
	}

	/**
	 * 承認ユーザを設定する
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	public boolean setAuthMode(Integer companyCd, Integer officeCd, String reqUserId, String authUserId, String schTenpoGroup){
		// 入庫の承認ユーザーを設定する
		// 入庫管理では入庫管理表で上記管理は不要

		// Todoリスト追加
		Integer todoKbn		= HmConst.TODO_KBN_IN_AUTH  ;
		Integer todoId		= 0 ;	// 入庫の場合は承認対象が複数存在しないためゼロ固定
		String todoMessage	= "<a href=\"../hmma024/hmma02449.html?schTenpoGroup=" + schTenpoGroup + "\" target=\"_parent\">入庫内容</a>を確認して下さい" ;
		this.todoListDao.insertTodoData(companyCd, officeCd, todoKbn, todoId, authUserId, todoMessage, reqUserId);

		// 入庫管理表へ承認者情報を記録する
		this.goodsInManagementDetailsDao.updateSetAuthMode(companyCd, officeCd, reqUserId, authUserId);

		return true;
	}

	/**
	 * 承認ユーザを解除する
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @return
	 */
	public boolean unsetAuthMode(Integer companyCd, Integer officeCd, String reqUserId){
		// 入庫の承認ユーザーを解除する
		// 入庫管理では入庫管理表で上記管理は不要

		// TodoリストからTodo情報削除
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId		= 0 ;	// 入庫の場合は承認対象が複数存在しないためゼロ固定
		this.todoListDao.deleteTodoData(companyCd, officeCd, todoKbn, todoId, reqUserId);

		// 入庫管理表より承認者情報を削除する
		this.goodsInManagementDetailsDao.updateUnsetAuthMode(companyCd, officeCd, reqUserId);

		return true;
	}

	/**
	 * 承認内容を確認する
	 * @param companyCd
	 * @param officeCd
	 * @param goodsInManagementNo
	 * @param authUserId
	 * @return
	 */
	public boolean confAuthMode(Integer companyCd, Integer officeCd, String authUserId){
		// 入庫内容を確認する
		// 入庫管理では入庫管理表で上記管理は不要

		// 承認対象入庫管理データを取得する
		List<GoodsInManagementDetailsDto> goodsInManagementDetailsAuthDataList = this.goodsInManagementDetailsDao.selectAuthDataList(companyCd, officeCd, authUserId);

		// TodoリストへTodo完了更新
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId		= 0 ;	// 入庫の場合は承認対象が複数存在しないためゼロ固定
		this.todoListDao.updateTodoDataForDelFlg(companyCd, officeCd, todoKbn, todoId, authUserId, true);

		// 入庫数および欠品数を更新する
		this.goodsInManagementDetailsDao.updateAuthData(companyCd, officeCd, authUserId);

		// 入庫内容へ承認する
		this.goodsInManagementDetailsDao.updateConfAuthMode(companyCd, officeCd, authUserId);

		// 承認対象入庫管理データを商品入出庫データへ反映する
		// 商品入出庫データ作成対象を抽出する
		Integer cnt = 0;	// addGoodsListの添え字用
		Map<Integer,Map<String, String>> addGoodsList =new HashMap<Integer,Map<String, String>>();
		for(GoodsInManagementDetailsDto gioitDto : goodsInManagementDetailsAuthDataList){
			// 登録時の商品情報を用意する
			Map<String, String> addGoods = new HashMap<String, String>();
			String goodsId			= gioitDto.getGoodsId() ;
			String goodsSalesKbn	= gioitDto.getGoodsSalesKbn() ;
			String goodsName		= gioitDto.getGoodsName() ;
			addGoods.put("goodsId",			goodsId);
			addGoods.put("goodsSalesKbn",	goodsSalesKbn);
			addGoods.put("goodsName",		goodsName);
			addGoods.put("goodsGroup",		gioitDto.getGoodsGroup());
			addGoods.put("goodsGroupName",	gioitDto.getGoodsGroupName());

			// 入出庫管理テーブルへ追加する入庫用データを作成する
			if( 0 < gioitDto.getGoodsInResultCnt() ) {
				Integer supplierCd = gioitDto.getSupplierCd();
				String supplierCdSt = (supplierCd != null) ? Integer.toString(supplierCd): null;
				Double orderGoodsCost = gioitDto.getOrderGoodsCost();
				String orderGoodsCostSt = (orderGoodsCost != null) ? String.valueOf(orderGoodsCost): null;
				addGoods.put("goodsInOutOpe",	Integer.toString(gioitDto.getGoodsInOpe()));
				addGoods.put("goodsInCnt",		Integer.toString(gioitDto.getGoodsInResultCnt()));
				addGoods.put("supplierCd", 	supplierCdSt);
				addGoods.put("orderGoodsCost", orderGoodsCostSt);
				addGoodsList.put(cnt, addGoods) ;
				cnt++ ;
			}

			addGoods = null ;
		}

		this.hmma02440Logic.insertGoodsInOut(companyCd, officeCd, authUserId, addGoodsList);

		return true;
	}

	/**
	 * 入庫管理テーブルのカラム情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Map<String, String>> getColumnInfo(){
		return this.goodsInManagementDetailsDao.getColumnInfo();
	}

	public GoodsInManagementDetailsDto getItemsGoodsManagementOne(Integer companyCd, Integer officeCd) {
		return this.goodsInManagementDetailsDao.selectItem(companyCd, officeCd);
	}


}
