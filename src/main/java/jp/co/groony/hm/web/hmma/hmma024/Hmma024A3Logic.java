/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 特定機材並び替え 店舗一覧 画面
 *
 * @author ikemoto
 *
 */
public class Hmma024A3Logic extends Hmma024Logic {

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

		return officeList;
	}

}
