/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dto.GoodsDto;

/**
 * 担当者休日設定ロジック
 * @author kakuta
 *
 */
public class Hmma09082Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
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
}
