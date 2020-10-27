/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル－会員メニュー　ロジック
 * @author fukuie
 *
 */
public class Hmmk00101Logic extends HmmkLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 売上グループDao
	 */
	public ReservationDao reservationDao;

//	/**
//	 * POS管理Dao
//	 */
//	public PosSystemManageDao posSystemManageDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 *
	 * 予約リスト取得
	 * @param kokyakuLoginDto 顧客DTO
	 * @param page            Hmmk00100Pageクラス
	 * @return 予約リスト
	 */
	public List<ReservationDto> getReservationList(
			KokyakuLoginDto kokyakuLoginDto, final Hmmk00101Page page) {

		List<ReservationDto> reservationList =
			this.reservationDao.selectReservationByKaiinNo(
					kokyakuLoginDto.getCompanyCd(), kokyakuLoginDto.getKyaKaiinNo(),
					(page.dispCntFrom-1),
					(page.dispCntTo-page.dispCntFrom+1),null);

		return reservationList != null ? reservationList : new ArrayList<ReservationDto>();
	}

	/**
	 *
	 * 予約リスト全件数取得
	 * @param kokyakuLoginDto 顧客DTO
	 * @return 予約リスト
	 */
	public int getReservationListAllCnt(KokyakuLoginDto kokyakuLoginDto) {

		return this.reservationDao.selectReservationByKaiinNoAllCnt(kokyakuLoginDto.getCompanyCd(), kokyakuLoginDto.getKyaKaiinNo());
	}

//	/**
//	 * ポイントシステム利用フラグ取得
//	 * @author kakuta
//	 *
//	 * @param kokyakuLoginDto
//	 * @return
//	 */
//	public boolean getPointActiveFlg(KokyakuLoginDto kokyakuLoginDto) {
//
//		int cnt = posSystemManageDao.selectPointActiveCount(kokyakuLoginDto.getCompanyCd());
//
//		if (cnt > 0) return true;
//
//		return false;
//	}

}
