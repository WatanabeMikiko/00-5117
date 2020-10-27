/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.UserServiceDto;

/**
 * 店舗情報設定-店舗選択画面 ロジック
 * @author a.satou
 *
 */
public class Hmma090M20Logic extends Hmma090Logic {

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * ユーザ個別使用サービス
	 */
	public transient UserServiceDao userServiceDao;

	/**
	 * 予約ページ設定
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * ユーザ個別使用サービス取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param serviceCd
	 * @return
	 */
	public UserServiceDto getUserServiceDto(Integer companyCd, String haUserId, String serviceCd) {
		return this.userServiceDao.selectById(haUserId, companyCd, serviceCd);
	}

//	/**
//	 * 来店動機の削除
//	 */
//	public int delRaitenDoki(final RaitenDokiGroupMappingDto dtoRaitenDoki){
//
//		CHanyouMastDto chmDto = cHanyouMastDao.selectById(dtoRaitenDoki.getCompanyCd(), dtoRaitenDoki.getHanyouCd(), dtoRaitenDoki.getItemCd());
//		if(null == chmDto) return 0;
//
//		// 店舗来店動機を削除する
//		int delcnt = this.cHanyouMastDao.delete(chmDto);
//
//		return delcnt;
//	}

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<OfficeDto> selectCoGrp(final Hmma090M20Page page) {

		return this.officeDao.selectByDoukiSetting(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getTenpoGroupNo(),
				page.sortType090M20,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 *
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}

	/**
	 * 会員ページ予約受付フラグがtrueの件数を取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getCountByKaiinPageReservationFlag(Integer companyCd, Integer officeCd) {
		return reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyCd, officeCd);
	}

}
