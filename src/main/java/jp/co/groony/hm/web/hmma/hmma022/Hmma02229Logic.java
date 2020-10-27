/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.KokyakuDto;

/**
 * 商品別購買層分析 メルマガ送信顧客一覧 ロジック
 * @author shirokawa
 *
 */
public class Hmma02229Logic extends Hmma022Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 消費者種別から顧客一覧を取得
	 */
	public List<KokyakuDto> selectKokyaku(Integer companyCd,String consumerKbn){
		return this.kokyakuDao.selectByConsumerKbn(companyCd, consumerKbn, true);
	}
}
