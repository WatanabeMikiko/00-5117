/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;


/**
 * 商品エクスポート（データ検索）
 * 
 * @author ootsubo
 *
 */
public class Hmma02405Logic extends Hmma024Logic {

	/**
	 * 商品詳細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma02405Page page, final HansokuUserDto haUserDto) {
		
		Integer tenpoGroupNo = null;
		if( null != page.schTenpoGroup ) {
			tenpoGroupNo = Integer.valueOf( page.schTenpoGroup );
		}

		return this.goodsDetailsDao.selectByTenpoGroupNoExportCnt( haUserDto.getCompanyCd(), tenpoGroupNo );
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDetailsDto> selectGoodsBySkey(final Hmma02405Page page, final HansokuUserDto haUserDto){

		Integer tenpoGroupNo = null;
		if( null != page.schTenpoGroup ) {
			tenpoGroupNo = Integer.valueOf( page.schTenpoGroup );
		}

		return this.goodsDetailsDao.selectByTenpoGroupNoExport(
				haUserDto.getCompanyCd(), 
				tenpoGroupNo,
				page.sortType02405,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}
}
