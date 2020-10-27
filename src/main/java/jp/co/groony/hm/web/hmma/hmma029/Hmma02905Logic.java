/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * ToDoの画面 ロジック
 * @author kubota
 *
 */
public class Hmma02905Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品DAO
	 */
	public GoodsWorkDao goodsWorkDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 店販用商品DTO取得(過去の商品も対応)
	 * @param companyCd 	[必須]会社コード
	 * @param goodsId		[必須]商品コード
	 * @return　商品DTO
	 */
	public GoodsDto getGoodsSellDto( Integer companyCd, String goodsId ){
		//商品テーブル参照
		GoodsDto dto = this.goodsDao.selectById(companyCd, goodsId);

		if( null == dto ){
			//売上テーブルから取得
			dto = this.goodsDao.selectSalGdsById(companyCd, goodsId);
		}
		return dto;
	}

	/**
	 * 業務用商品DTO取得
	 * @param companyCd 	[必須]会社コード
	 * @param goodsId		[必須]商品コード
	 * @return　商品DTO
	 */
	public GoodsWorkDto getGoodsWorkDto( Integer companyCd, String goodsId ){
		//商品テーブル参照
		GoodsWorkDto dto = this.goodsWorkDao.selectById(companyCd, goodsId);

		return dto;
	}

}
