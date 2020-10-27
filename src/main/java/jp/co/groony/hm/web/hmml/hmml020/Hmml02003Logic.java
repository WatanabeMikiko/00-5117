package jp.co.groony.hm.web.hmml.hmml020;

import java.util.List;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

/**
 * LiveMembersアプリ ホーム ロジック
 * @author shirokawa
 */
public class Hmml02003Logic extends HmmlAppLogic {

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 *  売上DAO
	 */
	public transient SalesDao salesDao;

	/**
	 * 予約件数取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public int getCntReservation(Integer companyCd, String kyaKaiinNo){
		return this.reservationDao.selectReservationByKaiinNoAllCnt(companyCd, kyaKaiinNo);
	}

	/**
	 * LiveMembersアプリ登録店舗一覧取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<ReservationTextManagementDto> selectLmappOfficeList(Integer companyCd, Integer kokyakuCd){
		return this.reservationTextManagementDao.selectLmappOfficeList(companyCd, kokyakuCd);
	}

	/**
	 * 顧客取得
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuLoginDto getKokyakuByKokyakuCd(Integer kokyakuCd){

		return this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);
	}

	/**
	 * 前回来店日時取得
	 * @param kokyakuCd
	 * @return
	 */
	public SalesDto getLastVisit( Integer companyCd, Integer officeCd, String kaiinNo){
		return salesDao.salesLastVisit( companyCd,officeCd, kaiinNo,isDbVerUnder9());
	}

}
