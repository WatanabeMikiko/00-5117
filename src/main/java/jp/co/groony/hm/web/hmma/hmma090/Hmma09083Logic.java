/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 担当者表示順 店舗選択 ロジック
 * @author abe
 *
 */
public class Hmma09083Logic extends Hmma090Logic {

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
	 * 販促ユーザ Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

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
	public List<OfficeDto> selectOfficeByTenpoGroupNo(Integer tenpoGroupNo, String sortType, int dispCntFrom, int dispCntTo) {

		// 店舗グループNoで取得
		List<OfficeDto> officeList = this.officeDao.selectOnCompany(tenpoGroupNo, sortType, dispCntFrom - 1, dispCntTo - dispCntFrom + 1);
		// オフィスコードによるスタッフ数取得
		for(OfficeDto officeDto : officeList) {
			Integer staffCount = this.hansokuUserDao.selectCountByOfficeCd(officeDto.getCompanyCd(), officeDto.getOfficeCd());
			officeDto.setPtCnt(staffCount);		// スタッフ数を ポス端末台数 に設定(ポス端末台数は使用しないので別の利用目的に流用)
		}

		return officeList;
	}

	/**
	 * 会社コード、店舗グループNoによる販促ユーザ取得
* 	 * @param companyCd 店舗グループNo
	 * @param officeCd 店舗グループNo
	 * @return 販促ユーザ
	 */
	public List<HansokuUserDto> selectStaffNames(Integer companyCd, Integer officeCd) {

		return this.hansokuUserDao.selectPosTermTantouOrderDsp(companyCd, officeCd, null);
	}
}
