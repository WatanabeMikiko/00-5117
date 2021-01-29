package jp.co.groony.hm.web.hmma.hmma060;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AttendanceRoundoffDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.AttendanceRoundoffDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

public class Hmma06003Logic extends Hmma060Logic{

	/**
	 * AttendanceRoundoffDao to get round off values
	 */
	public AttendanceRoundoffDao attendanceRoundoffDao;

	/**
	 * OfficeDao to get office list
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 権限店舗グループ
	 */
	public TenpoGroupDto kengenTnpoGroupDto;


	/**
	 * Select list for login logout round off
	 * @return
	 */
	public List<FormListDto> getRoundOffValuesList(){
		List<FormListDto> minutesList = new ArrayList<FormListDto>(6);

		minutesList.add(new FormListDto("なし","00"));
		minutesList.add(new FormListDto("05分","5"));
		minutesList.add(new FormListDto("10分","10"));
		minutesList.add(new FormListDto("15分","15"));
		minutesList.add(new FormListDto("30分","30"));
		return minutesList;
	}

	/**
	 * Get attendance round off values of all office
	 * @param companyCd
	 * @param ofName
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<AttendanceRoundoffDto> getAttendanceOfAllStores(Integer companyCd,Integer searchOfficeCd,Integer dispCntFrom,Integer dispCntTo){
		return attendanceRoundoffDao.selectAttendanceOfAllStores(companyCd,searchOfficeCd,dispCntFrom,dispCntTo);
	}

	/**
	 * Insert new round off row to attendance round off
	 * @param attendanceRoundoffDto
	 * @return
	 */
	public int addNewAttendanceRoundoff(AttendanceRoundoffDto attendanceRoundoffDto) {
		return attendanceRoundoffDao.insert(attendanceRoundoffDto);

	}

	/**
	 * Update existing round off values
	 * @param attendanceRoundoffDto
	 * @return
	 */
	public int updateAttendanceRoundoff(AttendanceRoundoffDto attendanceRoundoffDto) {
		return attendanceRoundoffDao.update(attendanceRoundoffDto);

	}


	public List<OfficeDto> getAllOfficeName(Integer companyCd)
    {
		return officeDao.readOfficeByCompanyCode(companyCd );

    }



	/**
	 * グループ店舗の取得（再帰で呼び出す）
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<TenpoGroupDto> getGroupTenpoByTenpoGroup( Integer tenpoGroupNo ){

		List<TenpoGroupDto> tgList1 = new ArrayList<TenpoGroupDto>();

		List<TenpoGroupDto> tgList2 = this.tenpoGroupDao.selectGroupTenpoByTenpoGroup(tenpoGroupNo);

		for (TenpoGroupDto tgDto : tgList2) {

			tgList1.add(tgDto);
			tgList1.addAll(getGroupTenpoByTenpoGroup(tgDto.getTenpoGroupNo()));
		}

		return tgList1;
	}

}
