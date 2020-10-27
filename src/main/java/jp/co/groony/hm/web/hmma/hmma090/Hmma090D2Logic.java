/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.WorkStanbyHourDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.WorkStanbyHourDto;
import jp.co.groony.util.GrDate;

/**
 * 施術時間調整Pageクラス
 * @author kakuta
 */
public class Hmma090D2Logic {

	/**
	 * 販促ユーザー施術目安時間調整DAO
	 */
	public transient WorkStanbyHourDao workStanbyHourDao;

	/**
	 * 施術時間調整更新
	 * @author kakuta
	 * 
	 * @param workStanbyHourItems
	 * @param hansokuUserDto
	 */
	public int update(List<WorkStanbyHourDto> workStanbyHourItems, HansokuUserDto hansokuUserDto) {
		List<WorkStanbyHourDto> insList = new ArrayList<WorkStanbyHourDto>();
		List<WorkStanbyHourDto> updList = new ArrayList<WorkStanbyHourDto>();
		
		for (WorkStanbyHourDto wshDto: workStanbyHourItems) {
			if (wshDto.getRegUser() == null) {
				wshDto.setRegUser(hansokuUserDto.getHaUserId());
				wshDto.setRegDate(GrDate.getSysTimestamp());
				wshDto.setUpdUser(hansokuUserDto.getHaUserId());
				wshDto.setTimestamp(GrDate.getSysTimestamp());
				insList.add(wshDto);
			} else if(!wshDto.getAdjustmentTime().equals(wshDto.getAdjustmentTimeCopy())) {
				wshDto.setUpdUser(hansokuUserDto.getHaUserId());
				updList.add(wshDto);
			}
		}
		if (insList.size() > 0) this.workStanbyHourDao.insertList(insList);
		if (updList.size() > 0) this.workStanbyHourDao.updateList(updList);
		return insList.size() + updList.size();
	}

	/**
	 * 商品グループ別施術時間調整一覧リスト取得
	 * @author kakuta
	 * 
	 * @param huDto 販売促進アプリユーザDTO
	 * @return 商品グループ別施術時間調整一覧リスト
	 */
	public List<WorkStanbyHourDto> getWorkStanbyHourItems(HansokuUserDto huDto) {
		return this.workStanbyHourDao.selectByHaUserId(huDto.getCompanyCd(), huDto.getHaUserId(), huDto.getTenpoGroupNo());
	}

}
