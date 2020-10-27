package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.NewReservationFormOfficeDao;
import jp.co.groony.hm.dao.NewReservationFormTimeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewReservationFormOfficeDto;
import jp.co.groony.hm.dto.NewReservationFormTimeDto;
import jp.co.groony.util.GrDate;

/**
 * 新規予約フォーム
 * 予約受付時間の登録
 */
public class Hmma09008Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 新規予約フォーム 店舗DAO
	 */
	public NewReservationFormOfficeDao newReservationFormOfficeDao;

	/**
	 * 新規予約フォーム 予約受付時間DAO
	 */
	public NewReservationFormTimeDao newReservationFormTimeDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 時リスト取得
	 * @return 時リスト
	 */
	public List<FormListDto> getHourList() {
		List<FormListDto> hourList = new ArrayList<FormListDto>();
		for (int i =0; i < 24; i++) {
			String ho = String.format("%02d",i);
			hourList.add(new FormListDto(ho, ho));
		}
		return hourList;
	}

	/**
	 * 分リスト取得
	 * @return 分時リスト
	 */
	public List<FormListDto> getMinList() {
		List<FormListDto> minList = new ArrayList<FormListDto>();
		for (int i =0; i < 60; i++) {
			if (i % 5 == 0) {
				String min = String.format("%02d",i);
				minList.add(new FormListDto(min, min));
			}
		}
		return minList;
	}

	/**
	 * 受付時間の初期値
	 *
	 * @return
	 */
	public NewReservationFormTimeDto createNewReservationFormTimeDto() {
		NewReservationFormTimeDto dto = new NewReservationFormTimeDto();

		dto.setSunFlg(true);
		dto.setMonFlg(true);
		dto.setTueFlg(true);
		dto.setWedFlg(true);
		dto.setThursFlg(true);
		dto.setFriFlg(true);
		dto.setSatFlg(true);

		return dto;
	}


	/**
	 * 新規予約フォーム 店舗
	 */
	public NewReservationFormOfficeDto getNewReservationFormOfficeDto(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormOfficeDao.selectById(companyCd, formNo, officeCd);
	}

	/**
	 * 新規予約フォーム 予約受付時間
	 */
	public List<NewReservationFormTimeDto> getNewReservationFormTimeDtoList(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormTimeDao.selectByOfficeCd(companyCd, formNo, officeCd);
	}

	/**
	 * 登録、更新
	 * @param page
	 */
	public void update(Hmma09008Page page) {

		String userId = page.getHansokuUserDto().getHaUserId();
		Timestamp timestamp = GrDate.getSysTimestamp();

		NewReservationFormOfficeDto newReservationFormOfficeDto =
				this.newReservationFormOfficeDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.formNo, page.office.getOfficeCd());
		//新規
		if (newReservationFormOfficeDto == null) {

			newReservationFormOfficeDto = new NewReservationFormOfficeDto();
			newReservationFormOfficeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			newReservationFormOfficeDto.setFormNo(page.formNo);
			newReservationFormOfficeDto.setOfficeCd(page.office.getOfficeCd());
			newReservationFormOfficeDto.setCautionText(page.cautionText);
			newReservationFormOfficeDto.setCompleteMailText(page.completeMailText);
			newReservationFormOfficeDto.setRegUser(userId);
			newReservationFormOfficeDto.setRegDate(timestamp);
			newReservationFormOfficeDto.setUpdUser(userId);
			newReservationFormOfficeDto.setTimestamp(timestamp);
			this.newReservationFormOfficeDao.insert(newReservationFormOfficeDto);

		//更新
		} else {

			newReservationFormOfficeDto.setCautionText(page.cautionText);
			newReservationFormOfficeDto.setCompleteMailText(page.completeMailText);
			newReservationFormOfficeDto.setUpdUser(userId);
			//newReservationFormOfficeDto.setTimestamp(timestamp);
			this.newReservationFormOfficeDao.update(newReservationFormOfficeDto);
		}

		//削除、登録
		this.newReservationFormTimeDao.deleteByOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.formNo, page.office.getOfficeCd());
		for (NewReservationFormTimeDto newReservationFormTimeDto : page.newReservationFormTimeDtoItems) {

			newReservationFormTimeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			newReservationFormTimeDto.setFormNo(page.formNo);
			newReservationFormTimeDto.setOfficeCd(page.office.getOfficeCd());

			//受付時間
			String startTime = newReservationFormTimeDto.getStartHour()+":"+newReservationFormTimeDto.getStartMinute();
			String endTime = newReservationFormTimeDto.getEndHour()+":"+newReservationFormTimeDto.getEndMinute();
			newReservationFormTimeDto.setStartTime(GrDate.strToTime(startTime, "HH:mm"));
			newReservationFormTimeDto.setEndTime(GrDate.strToTime(endTime, "HH:mm"));

			newReservationFormTimeDto.setRegUser(userId);
			newReservationFormTimeDto.setRegDate(timestamp);
			newReservationFormTimeDto.setUpdUser(userId);
			newReservationFormTimeDto.setTimestamp(timestamp);
		}

		this.newReservationFormTimeDao.insertBatch(page.newReservationFormTimeDtoItems);

	}

	/**
	 * 所属店舗数
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public int getOfficeCnt(Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}
}
