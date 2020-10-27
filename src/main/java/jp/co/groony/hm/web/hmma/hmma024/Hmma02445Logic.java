/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsProperStockDao;
import jp.co.groony.hm.dao.GoodsProperStockTempDao;
import jp.co.groony.hm.dto.GoodsProperStockDto;
import jp.co.groony.hm.dto.GoodsProperStockTempDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;





/**
 * 在庫管理（棚卸-棚卸の入力） ロジック
 * @author shirokawa
 *
 */
public class Hmma02445Logic extends Hmma024Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 適正在庫DAO
	 */
	public GoodsProperStockDao goodsProperStockDao;
	
	/**
	 * 適正在庫一時テーブルDAO
	 */
	public GoodsProperStockTempDao goodsProperStockTempDao;
	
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
		if(0 < this.goodsProperStockTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd, null, null))
			return true;
		else
			return false;
	}
	
	/**
	 * 適正在庫一時データを作成する
	 * @param companyCd
	 * @param officeCd
	 * @param sessionId
	 * @param haUserId
	 * @return
	 */
	public int insertTempList(String sessionId, HansokuUserDto huDto, Integer officeCd){
		//同じセッションIDのデータが残っていた場合削除する
		this.goodsProperStockTempDao.deleteAllSelect(sessionId);
		//商品入出庫入力用の一時データを作成する
		return this.goodsProperStockTempDao.insertInputList(sessionId, huDto.getCompanyCd(), officeCd, huDto.getHaUserId());
	}
	
	/**
	 * 適正在庫一時データの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntTempList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName){
		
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
		
		return this.goodsProperStockTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName);
	}
	
	/**
	 * 適正在庫一時データのリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<GoodsProperStockTempDto> selectTempList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, String sortType, int dispCntFrom, int dispCnt){
		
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
		List<GoodsProperStockTempDto> gpstList = this.goodsProperStockTempDao.selectBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName, sortType, dispCntFrom, dispCnt);
		
		//適正在庫の変更前の値を保持しておく
		for(GoodsProperStockTempDto gpstDto : gpstList){
			gpstDto.setGoodsProperStockCntOld(gpstDto.getGoodsProperStockCnt());
		}
		
		return gpstList;
	}
	
	/**
	 * 適正在庫一時データを更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateTempList(List<GoodsProperStockTempDto> gpstList, String haUserId){
		int cnt = 0;
		
		for(GoodsProperStockTempDto gpstDto : gpstList){
			if(!gpstDto.getGoodsProperStockCntOld().equals(gpstDto.getGoodsProperStockCnt())){
				gpstDto.setUpdUser(haUserId);
				cnt += this.goodsProperStockTempDao.update(gpstDto);
			}
		}
		
		return cnt;
	}
	
	/**
	 * 適正在庫一時データから適正在庫を更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateList(List<GoodsProperStockTempDto> gpstList, String haUserId){
		int cnt = 0;
		
		for(GoodsProperStockTempDto gpstDto : gpstList){
			
			GoodsProperStockDto gpsDto = this.goodsProperStockDao.selectById(gpstDto.getCompanyCd(), gpstDto.getOfficeCd(), gpstDto.getGoodsId(), gpstDto.getGoodsSalesKbn());
			
			//データ無し
			if(gpsDto == null){
				//適正在庫が入力されている場合
				if(gpstDto.getGoodsProperStockCnt() > 0){
					//適正在庫データを作成
					gpsDto = new GoodsProperStockDto();
					gpsDto.setCompanyCd(gpstDto.getCompanyCd());					//会社コード
					gpsDto.setOfficeCd(gpstDto.getOfficeCd());						//オフィスコード
					gpsDto.setGoodsId(gpstDto.getGoodsId());						//商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
					gpsDto.setGoodsSalesKbn(gpstDto.getGoodsSalesKbn());			//売上区分
					gpsDto.setGoodsProperStockCnt(gpstDto.getGoodsProperStockCnt());//適正在庫
					gpsDto.setRegUser(haUserId);									//登録ユーザ
					gpsDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
					gpsDto.setUpdUser(haUserId);									//更新ユーザ
					gpsDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
					//適正在庫データを追加する
					this.goodsProperStockDao.insert(gpsDto);
				}
			}
			//データ有り
			else{
				//適正在庫が入力されている場合
				if(gpstDto.getGoodsProperStockCnt() > 0){
					//適正在庫が変更されている場合
					if(!gpsDto.getGoodsProperStockCnt().equals(gpstDto.getGoodsProperStockCnt())){
						//適正在庫数を更新する
						gpsDto.setGoodsProperStockCnt(gpstDto.getGoodsProperStockCnt());
						gpsDto.setUpdUser(haUserId);
						this.goodsProperStockDao.update(gpsDto);
					}
				}
				//適正在庫が入力されていない場合
				else{
					//適正在庫データを削除する
					this.goodsProperStockDao.delete(gpsDto);
				}
			}
		}
		
		return cnt;
	}
	
}
