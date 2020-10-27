package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HaUserNotGoodsDto;
import jp.co.groony.util.GrDate;

/**
 * スタッフ対応不可能商品選択
 * @author shirokawa
 */
public class Hmma09085Logic extends Hmma090Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * スタッフ対応不可能商品Dao
	 */
	public HaUserNotGoodsDao haUserNotGoodsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 対応不可能商品リストを取得する
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<GoodsDto> getHaUserNotGoodsList(Integer companyCd, String haUserId){
		return this.haUserNotGoodsDao.selectGoodsListByHaUserId(companyCd, haUserId);
	}
	
	/**
	 * 商品グループ取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer tenpoGroupNo){
		return this.goodsGroupDao.selectByTenpoGroupNoSalesKbn(companyCd, tenpoGroupNo, HmConst.GOODS_SALES_KBN_TECH);
	}
	
	/**
	 * 商品取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param goodsGroup
	 * @param selectedGoodsList
	 * @return
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, Integer tenpoGroupNo, String goodsGroup, List<GoodsDto> selectedGoodsList){
		
		List<GoodsDto> goodsList = this.goodsDao.selectByTenpoGroupNoGoodsGroupSalesKbn(companyCd, tenpoGroupNo, goodsGroup, HmConst.GOODS_SALES_KBN_TECH);
		
		//選択済み商品を探して選択済みにする
		for(GoodsDto goods : goodsList){
			//削除フラグを選択済みフラグとして代用する
			goods.setDelflg(false);
			//選択済みの商品があればdelflgをtrueにする
			for(GoodsDto selectedGoods : selectedGoodsList){
				if(goods.getGdsGoodsId().equals(selectedGoods.getGdsGoodsId())){
					goods.setDelflg(true);
					break;
				}
			}
		}
		
		return goodsList;
	}
	
	/**
	 * スタッフ対応不可能商品の更新
	 * @param companyCd
	 * @param haUserId
	 * @param selectedGoodsList
	 * @param insHaUserId
	 */
	public void updateHaUserNotGoods(Integer companyCd, String haUserId, List<GoodsDto> selectedGoodsList, String insHaUserId){
		
		//スタッフの対応不可能商品を削除する
		this.haUserNotGoodsDao.deleteByHaUserId(companyCd,haUserId);
		
		//新しいスタッフの対応不可能商品がない場合終了する
		if(selectedGoodsList == null || selectedGoodsList.size() == 0) return;
		
		//選択済み商品リストからスタッフ対応不可能商品リストを作成する
		List<HaUserNotGoodsDto> hungList = new ArrayList<HaUserNotGoodsDto>();
		for(GoodsDto goods : selectedGoodsList){
			
			HaUserNotGoodsDto hung = new HaUserNotGoodsDto();
			
			//会社コード
			hung.setCompanyCd(companyCd);
			//ユーザID
			hung.setHaUserId(haUserId);
			//対応不可能商品ID
			hung.setHungGoodsId(goods.getGdsGoodsId());
			//登録ユーザ
			hung.setRegUser(insHaUserId);
			//登録日付
			hung.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			hung.setUpdUser(insHaUserId);
			//更新日付
			hung.setTimestamp(GrDate.getSysTimestamp());
			
			hungList.add(hung);
			
		}
		
		//スタッフ対応不可能商品リストをDBにインサートする
		this.haUserNotGoodsDao.insertList(hungList);
		
	}
	
}
