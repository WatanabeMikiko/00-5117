/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsFrequentlyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GoodsFrequentlyDto;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * よく使う商品 店舗一覧 ロジック
 *
 * @author abe
 *
 */
public class Hmma02460Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループマッピング Dao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 店舗 Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * よく使う商品 Dao
	 */
	public transient GoodsFrequentlyDao goodsFrequentlyDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループNoによる件数取得
	 * @param 店舗グループNo
	 * @return 件数
	 */
	public int selectCntByTenpoGroupNo(Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 * 店舗グループNoによる店舗一覧取得
	 * @param 店舗グループNo
	 * @param ソートタイプ
	 * @param 取得開始位置
	 * @param 取得終了位置
	 * @return 店舗一覧
	 */
	public List<OfficeDto> selectOfficeItemsByTenpoGroupNo(Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCntTo) {

		List<OfficeDto> officeList = this.officeDao.selectOnCompany(tenpoGroupNo, sortType, dispCntFrom - 1, dispCntTo - dispCntFrom + 1);

		// よく使う商品 取得
		for(OfficeDto officeDto : officeList) {
			StringBuilder goodsListStr = new StringBuilder();
			List<GoodsFrequentlyDto> goodsFrequentlyList = this.goodsFrequentlyDao.selectByOfficeCd(officeDto.getCompanyCd(), officeDto.getOfficeCd());
			for(GoodsFrequentlyDto goodsFrequentryDto : goodsFrequentlyList) {
				if(0 < goodsListStr.length())
					goodsListStr.append("／");

				goodsListStr.append(goodsFrequentryDto.getGoodsName());
			}
			officeDto.setOfficeLeft(goodsListStr.toString());		// よく使う商品名を OfficeLeft に設定(OfficeLeftは使用しないので別の利用目的に流用)
			officeDto.setPtCnt(goodsFrequentlyList.size());			// 登録数を ポス端末台数 に設定(ポス端末台数は使用しないので別の利用目的に流用)

		}

		return officeList;
	}

}
