/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsInOutDao;
import jp.co.groony.hm.dao.GoodsStocktakingDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsInOutDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * 在庫管理（棚卸-棚卸の入力） ロジック
 * @author shirokawa
 *
 */
public class Hmma02442Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品棚卸DAO
	 */
	public GoodsStocktakingDao goodsStocktakingDao;

	/**
	 * 商品入出庫DAO
	 */
	public GoodsInOutDao goodsInOutDao;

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

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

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

	/**
	 * 備考欄記載有無の確認
	 * @param goodsStocktakingDto
	 * @param selectSalesKbnTab
	 * @return
	 */
	public boolean checkStockNote(GoodsStocktakingDto goodsStocktakingDto, String selectSalesKbnTab){
		boolean ret = true ;

		List<GoodsStocktakingDetailsDto> dataList = this.selectList(goodsStocktakingDto, selectSalesKbnTab, 0, 0) ;

		for(GoodsStocktakingDetailsDto dataItem : dataList) {
			boolean goodsDeleteFlg = dataItem.getGoodsDeleteFlg() ;
			if ( true != goodsDeleteFlg ) {
				Integer deltaGoodsStockCnt = dataItem.getDeltaGoodsStockCnt() ;
				if ( null != deltaGoodsStockCnt && 0 != deltaGoodsStockCnt ) {
					String goodsStockNote = dataItem.getGoodsStockNote() ;
					if ( null == goodsStockNote || true == goodsStockNote.equals("") ) {
						ret = false ;
						break ;
					}
				}
			}
		}

		return ret ;
	}

	/**
	 * 商品棚卸明細の件数取得
	 * @param goodsStocktakingDto
	 * @param selectSalesKbnTab
	 * @return
	 */
	public int selectCntList(GoodsStocktakingDto goodsStocktakingDto, String selectSalesKbnTab){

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

		return this.goodsStocktakingDetailsDao.selectCntByGoodsStocktakingNo(goodsStocktakingDto.getCompanyCd(),
				goodsStocktakingDto.getOfficeCd(), goodsStocktakingDto.getGoodsStocktakingNo(), goodsSalesKbn);
	}

	/**
	 * 商品棚卸明細を更新する
	 * @param gsdList
	 * @param haUserId
	 * @return
	 */
	public int updateList(List<GoodsStocktakingDetailsDto> gsdList, String haUserId){
		int cnt = 0;

		for(GoodsStocktakingDetailsDto gsdDto : gsdList){
			gsdDto.setUpdUser(haUserId);
			cnt += this.goodsStocktakingDetailsDao.update(gsdDto);
		}

		return cnt;
	}

	/**
	 * 棚卸を完了する
	 * @param hansokuUserDto
	 * @param goodsStocktakingDto
	 */
	public int completeGoodsStocktaking(HansokuUserDto huDto, GoodsStocktakingDto gsDto){

		//棚卸前のデータが同期処理で入ってきている場合の対策
		this.updateSync(gsDto,huDto.getHaUserId());

		//棚卸日時までの入出庫に対して今回の棚卸NOを設定する
		this.goodsInOutDao.updateGoodsStocktakingNo(huDto.getCompanyCd(), gsDto.getOfficeCd(),
				gsDto.getGoodsStocktakingNo(), gsDto.getGoodsStocktakingDate(), huDto.getHaUserId());

		List<GoodsStocktakingDetailsDto> gsdList =
			this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(gsDto.getCompanyCd(),
					gsDto.getOfficeCd(), gsDto.getGoodsStocktakingNo(),
				null, 0, 0);

		for(GoodsStocktakingDetailsDto gsdDto : gsdList){
			//棚卸時在庫数と現在在庫数（計算値）が違う場合、調整入出庫データを作成する
			if(!gsdDto.getGoodsStockCnt().equals(gsdDto.getGoodsStockCalcCnt())){

				//入庫数
				Integer inCnt = 0;
				//出庫数
				Integer outCnt = 0;
				//棚卸時在庫数と現在在庫数（計算値）により入庫数又は出庫数を設定
				if(gsdDto.getGoodsStockCnt() < gsdDto.getGoodsStockCalcCnt()){
					//計算値より少なかった場合、調整出庫
					outCnt = gsdDto.getGoodsStockCalcCnt() - gsdDto.getGoodsStockCnt();
				}else{
					//計算値より多かった場合、調整入庫
					inCnt = gsdDto.getGoodsStockCnt() - gsdDto.getGoodsStockCalcCnt();
				}

				//入出庫データ作成
				GoodsInOutDto gioDto = new GoodsInOutDto();

				gioDto.setCompanyCd(huDto.getCompanyCd());						//会社コード
				gioDto.setOfficeCd(gsDto.getOfficeCd());						//オフィスコード
				gioDto.setTermId(HmConst.POS_SERVER_TERM_ID);					//端末ID
				gioDto.setGoodsInOutKbn(HmConst.GOODS_IN_OUT_KBN_ADJUST);		//入出庫区分（3:棚卸調整）
				gioDto.setGoodsId(gsdDto.getGoodsId());							//商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
				gioDto.setGoodsSalesKbn(gsdDto.getGoodsSalesKbn());				//売上区分
				gioDto.setGoodsName(gsdDto.getGoodsName());						//商品名
				gioDto.setGoodsGroupName(gsdDto.getGoodsGroupName());			//商品グループ名
				gioDto.setGoodsInOutDate(gsDto.getGoodsStocktakingDate());		//入出庫日時
				gioDto.setGoodsInCnt(inCnt);									//入庫数
				gioDto.setGoodsOutCnt(outCnt);									//出庫数
				gioDto.setGoodsStocktakingNo(gsDto.getGoodsStocktakingNo());	//棚卸NO
				gioDto.setRegUser(huDto.getHaUserId());							//登録ユーザ
				gioDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
				gioDto.setUpdUser(huDto.getHaUserId());							//更新ユーザ
				gioDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付

				//入出庫1件追加
				this.goodsInOutDao.insert(gioDto);
			}
		}


		//棚卸担当者IDを設定
		//gsDto.setGoodsStocktakingTantouCd(huDto.getHaUserId());
		//棚卸担当者名を設定
		//gsDto.setGoodsStocktakingTantouName(gsDto.getGoodsStocktakingTantouName());
		//棚卸ステータス区分に完了を設定
		gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_END);
		gsDto.setUpdUser(huDto.getHaUserId());

		return this.goodsStocktakingDao.update(gsDto);
	}

	/**
	 * 棚卸を中止する
	 * @param hansokuUserDto
	 * @param goodsStocktakingDto
	 */
	public int cancelGoodsStocktaking(HansokuUserDto huDto, GoodsStocktakingDto gsDto){

		//棚卸担当者IDを設定
		gsDto.setGoodsStocktakingTantouCd(huDto.getHaUserId());
		//棚卸担当者名を設定
		gsDto.setGoodsStocktakingTantouName(huDto.getHaUserName());
		//棚卸ステータス区分に中止を設定
		gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_CANCEL);
		gsDto.setUpdUser(huDto.getHaUserId());

		return this.goodsStocktakingDao.update(gsDto);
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
	 * 同期処理で棚卸前のデータが入ってきたときの対策
	 * @param goodsStocktakingDto
	 * @param haUserId
	 */
	public void updateSync(GoodsStocktakingDto goodsStocktakingDto, String haUserId){

		//現在の棚卸明細リストを取得
		List<GoodsStocktakingDetailsDto> nowGsdList =
			this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(goodsStocktakingDto.getCompanyCd(),
				goodsStocktakingDto.getOfficeCd(), goodsStocktakingDto.getGoodsStocktakingNo(), null, 0, 0);

		//再作成した場合の棚卸明細リストを取得
		List<GoodsStocktakingDetailsDto> makeGsdList =
			this.goodsStocktakingDetailsDao.selectMakeDetailsList(goodsStocktakingDto.getCompanyCd(),
				goodsStocktakingDto.getOfficeCd(), goodsStocktakingDto.getGoodsStocktakingNo(),
				haUserId, goodsStocktakingDto.getGoodsStocktakingDate());

		//再作成した場合の棚卸明細ごとに現在の棚卸明細から商品を探す
		for(GoodsStocktakingDetailsDto makeDto : makeGsdList){
			boolean goodsFlg = false;
			for(GoodsStocktakingDetailsDto nowDto : nowGsdList){
				//再作成した場合の棚卸明細の商品が現在の棚卸明細に存在するか
				if(nowDto.getGoodsId().equals(makeDto.getGoodsId()) && nowDto.getGoodsSalesKbn().equals(makeDto.getGoodsSalesKbn())){
					goodsFlg = true;
					//システム在庫数が変わっているか？
					if(!nowDto.getGoodsStockCalcCnt().equals(makeDto.getGoodsStockCalcCnt())){
						//システム在庫数更新
						nowDto.setGoodsStockCalcCnt(makeDto.getGoodsStockCalcCnt());
						//未入力の場合
						if(!nowDto.getGoodsStockCntInputFlg()){
							//棚卸時在庫数も更新する
							nowDto.setGoodsStockCnt(makeDto.getGoodsStockCalcCnt());
						}
						//現在の棚卸明細更新
						this.goodsStocktakingDetailsDao.update(nowDto);
					}
					break;
				}
			}
			//商品が存在していなかったら
			if(!goodsFlg){
				//データを追加する
				this.goodsStocktakingDetailsDao.insert(makeDto);
			}
		}
	}

	/**
	 * 承認ユーザを設定する
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @param authUserId
	 * @return
	 */
	public Integer setAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId, String authUserId, String schTenpoGroup){
		// 棚卸の承認ユーザーを設定する
		this.goodsStocktakingDetailsDao.updateSetAuthMode(companyCd, officeCd, goodsStocktakingNo, reqUserId, authUserId);

		// Todoリスト追加
		Integer todoKbn		= HmConst.TODO_KBN_IN_AUTH  ;
		Integer todoId		= goodsStocktakingNo ;
		String todoMessage	= "<a href=\"../hmma024/hmma02442.html?schTenpoGroup=" + schTenpoGroup + "\" target=\"_parent\">棚卸内容</a>を確認して下さい" ;
		this.todoListDao.insertTodoData(companyCd, officeCd, todoKbn, todoId, authUserId, todoMessage, reqUserId);

		// 棚卸リストへ承認者情報を記録する
		int cnt = this.goodsStocktakingDao.updateSetAuthMode(companyCd, officeCd, goodsStocktakingNo, reqUserId, authUserId) ;

		return cnt;
	}

	/**
	 * 承認ユーザを設定解除する
	 * @param companyCd
	 * @param officeCd
	 * @param reqUserId
	 * @return
	 */
	public Integer unsetAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String reqUserId){
		// 棚卸の承認ユーザーを解除する
		this.goodsStocktakingDetailsDao.updateUnsetAuthMode(companyCd, officeCd, goodsStocktakingNo, reqUserId);

		// Todoリスト削除
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId	= goodsStocktakingNo;
		this.todoListDao.deleteTodoData(companyCd, officeCd, todoKbn, todoId, reqUserId);

		// 棚卸リストより承認者情報を削除する
		int cnt = this.goodsStocktakingDao.updateUnsetAuthMode(companyCd, officeCd, goodsStocktakingNo, reqUserId) ;

		return cnt;
	}

	/**
	 * 承認内容を確認する
	 * @param companyCd
	 * @param officeCd
	 * @param authUserId
	 * @return
	 */
	public Integer confAuthMode(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, String authUserId){
		// 棚卸内容を確認する
		this.goodsStocktakingDetailsDao.updateConfAuthMode(companyCd, officeCd, goodsStocktakingNo, authUserId);

		// Todoリスト完了
		Integer todoKbn	= HmConst.TODO_KBN_IN_AUTH ;
		Integer todoId	= goodsStocktakingNo;
		this.todoListDao.updateTodoDataForDelFlg(companyCd, officeCd, todoKbn, todoId, authUserId, true);

		// 棚卸リストへ確認結果記録
		int cnt = this.goodsStocktakingDao.updateConfAuthMode(companyCd, officeCd, goodsStocktakingNo, authUserId) ;

		return cnt;
	}

	/**
	 * 在庫管理テーブルのカラム情報を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Map<String, String>> getColumnInfo(){
		return this.goodsStocktakingDetailsDao.getColumnInfo();
	}

}
