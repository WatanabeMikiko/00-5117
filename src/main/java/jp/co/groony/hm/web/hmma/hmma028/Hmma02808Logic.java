/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HPBReservationDto;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * Error Message Screen
 * 
 * @author Lalit
 *
 */
public class Hmma02808Logic extends Hmma028Logic {
	/**
	 * Reservation HPB List
	 */
	public List<HPBReservationDto> getReservationHPBDtoList;

	/**
	 * ReservationDAO
	 */
	public HPBReservationDao reservationHPBDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * ＴｏＤｏリスト管理テーブルDAO
	 */
	public TodoListDao todoListDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * AllDataCount
	 */
	public int getReservationHPBDtoCount(Hmma02808Page page) {

		return reservationHPBDao.selCountBySchKey(
				page.schCompanyCd == null ? page.getHansokuUserDto().getCompanyCd() : page.schCompanyCd, page.schOfficeCd,
				page.schOfName, page.schTermId, page.schReservationCd, page.schHpbSyncDateFrom, page.schHpbSyncDateTo,
				page.schErrormessage, page.schRetryCnt, page.schReservationDateFrom, page.schReservationDateTo,
				page.schReservationStartTime, page.schReservationEndTime,  page.schHpbErrorDateFrom,  page.schHpbErrorDateTo, page.schHaUserName, page.schKyaName,
				page.schKyaPublicKaiinNo, page.setErrorDeleteFlg, page.setHideLinkedDataFlg);
	}
	
	/**
	 * すべて同期予約数の合計
	 */
	public int getTotalSyncedReservationsCount(Hmma02808Page page) {

		return reservationHPBDao.selectTotalSyncedReservationsCount(page.getHansokuUserDto().getCompanyCd());
	}
	
	/**
	 * すべて合計非同期予約数
	 */
	public int getTotalUnsyncedReservationsCount(Hmma02808Page page) {

		return reservationHPBDao.selectTotalUnsyncedReservationsCount(page.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * Fetching Data
	 */
	public List<HPBReservationDto> getReservationHPBDtoList(Hmma02808Page page) {

		getReservationHPBDtoList = reservationHPBDao.selPageBySchKey(
				page.schCompanyCd == null ? page.getHansokuUserDto().getCompanyCd() : page.schCompanyCd, page.schOfficeCd,
				page.schOfName, page.schTermId, page.schReservationCd, page.schHpbSyncDateFrom, page.schHpbSyncDateTo,
				page.schErrormessage, page.schRetryCnt, page.schReservationDateFrom, page.schReservationDateTo,
				page.schReservationStartTime, page.schReservationEndTime, page.schHpbErrorDateFrom,  page.schHpbErrorDateTo, page.schHaUserName, page.schKyaName,
				page.schKyaPublicKaiinNo, page.setErrorDeleteFlg, page.setHideLinkedDataFlg, page.sortType02808, (page.dispCntFrom - 1),
				(page.dispCntTo - page.dispCntFrom + 1));

		return getReservationHPBDtoList;
	}

	/**
	 * Update error retry count
	 */
	public int updRetrycnt(HPBReservationDto reservationHPBDto) {
		int cnt = -1;
		HPBReservationDto hPBReservationDto = reservationHPBDao.selectByReservationCd(reservationHPBDto.getCompanyCd(),
				reservationHPBDto.getOfficeCd(), reservationHPBDto.getTermId(), reservationHPBDto.getReservationCd());
		if (null != hPBReservationDto) {
			hPBReservationDto.setRetryCnt(0);
			hPBReservationDto.setErrorDeleteFlg(false);
			cnt = reservationHPBDao.update(hPBReservationDto);
		}
		return cnt;
	}

	/**
	 * Update error del flag
	 */
	public int updateErrorMsgDelFlg(HPBReservationDto reservationHPBDto) {
		int cnt = -1;
		HPBReservationDto hPBReservationDto = reservationHPBDao.selectByReservationCd(reservationHPBDto.getCompanyCd(),
				reservationHPBDto.getOfficeCd(), reservationHPBDto.getTermId(), reservationHPBDto.getReservationCd());
		if (null != hPBReservationDto) {
			hPBReservationDto.setErrorDeleteFlg(true);
			cnt = reservationHPBDao.update(hPBReservationDto);
		}
		return cnt;
	}

	/**
	 * DropDown
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSchOfficeList(Integer companyCd) {

		List<OfficeDto> OfficeDtoList = officeDao.selectByCompanyCd(companyCd);

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfName().toString()));
		}

		return list;
	}

}
