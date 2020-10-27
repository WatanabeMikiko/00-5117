package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ProcessDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ProcessDto;
import jp.co.groony.util.GrDate;

/**
 * 商品工程設定 ロジック
 * @author shirokawa
 */
public class Hmma090A4Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 工程Dao
	 */
	public ProcessDao processDao;

	/**
	 * オフィスDao
	 */
	public OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗名取得
	 */
	public String selectOfficeName(Integer companyCd, Integer officeCd){

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
		if(officeDto == null) return null;
		return officeDto.getOfName();
	}

	/**
	 * 工程一覧の取得（店舗）
	 */
	public List<ProcessDto> selectOfficeProcess(Integer companyCd, Integer officeCd, boolean singleOfficeFlg){

		return this.processDao.selectByOfficeCd(companyCd, officeCd, HmConst.SORT_PROCESS_ASC, singleOfficeFlg);

	}

	/**
	 * 工程の追加（店舗）
	 * @param companyCd
	 * @param officeCd
	 * @param processName
	 * @param processNameKana
	 * @param haUserId
	 * @return
	 */
	public Integer insertOfficeProcess(Integer companyCd, Integer officeCd, String processName, String processNameKana, String haUserId){

		Integer processId = this.processDao.getMaxPid(companyCd);
		if(processId != null) processId++;
		else processId = 1;

		ProcessDto processDto = new ProcessDto();
		processDto.setCompanyCd(companyCd);
		processDto.setOfficeCd(officeCd);
		processDto.setProcessId(processId);
		processDto.setProcessName(processName);
		processDto.setProcessNameKana(processNameKana);
		processDto.setDeleteFlg(false);
		processDto.setRegUser(haUserId);
		processDto.setRegDate(GrDate.getSysTimestamp());
		processDto.setUpdUser(haUserId);
		processDto.setTimestamp(GrDate.getSysTimestamp());

		return this.processDao.insert(processDto);

	}

	/**
	 * 工程の更新（店舗）
	 * @param processList
	 * @return
	 */
	public Integer updateOfficeProcess(List<ProcessDto> processList, String haUserId){

		int cnt = 0;

		for(ProcessDto processDto : processList){

			//一括設定の場合は更新しない
			if(processDto.isAllTenpoProcessFlg())continue;

			processDto.setUpdUser(haUserId);

			cnt += this.processDao.update(processDto);
		}

		return cnt;

	}

	/**
	 * 工程の削除（店舗）
	 * @param processDto
	 * @return
	 */
	public Integer deleteOfficeProcess(ProcessDto processDto, String haUserId){

		//一括設定の場合は削除しない
		if(processDto.isAllTenpoProcessFlg())return null;

		processDto.setDeleteFlg(true);
		processDto.setUpdUser(haUserId);

		return this.processDao.update(processDto);

	}

	/**
	 * 工程一覧の取得（一括）
	 */
	public List<ProcessDto> selectAllTenpoProcess(Integer companyCd){

		return this.processDao.selectAllTenpoProcess(companyCd, null, null, HmConst.SORT_PROCESS_ASC, 0, 0);

	}

	/**
	 * 工程の追加（一括）
	 * @param companyCd
	 * @param officeCd
	 * @param processName
	 * @param processNameKana
	 * @param haUserId
	 * @return
	 */
	public Integer insertAllTenpoProcess(Integer companyCd, String processName, String processNameKana, String haUserId){

		Integer processId = this.processDao.getMaxPid(companyCd);
		if(processId != null) processId++;
		else processId = 1;

		List<ProcessDto> processList = new ArrayList<ProcessDto>();

		List<OfficeDto> officeList = this.officeDao.selectByCoCd(companyCd);
		for(OfficeDto officeDto : officeList){

			ProcessDto processDto = new ProcessDto();
			processDto.setCompanyCd(companyCd);
			processDto.setOfficeCd(officeDto.getOfficeCd());
			processDto.setProcessId(processId);
			processDto.setProcessName(processName);
			processDto.setProcessNameKana(processNameKana);
			processDto.setDeleteFlg(false);
			processDto.setRegUser(haUserId);
			processDto.setRegDate(GrDate.getSysTimestamp());
			processDto.setUpdUser(haUserId);
			processDto.setTimestamp(GrDate.getSysTimestamp());

			processList.add(processDto);
		}

		return this.processDao.insertList(processList);

	}

	/**
	 * 工程の更新（一括）
	 * @param processList
	 * @return
	 */
	public Integer updateAllTenpoProcess(Integer companyCd, List<ProcessDto> processList, String haUserId){

		int cnt = 0;

		for(ProcessDto processDto : processList){
			cnt += this.processDao.updateAllTenpo(companyCd, processDto.getProcessId(), processDto.getProcessName(), processDto.getProcessNameKana(), haUserId);
		}

		return cnt;

	}

	/**
	 * 工程の削除（店舗）
	 * @param processDto
	 * @return
	 */
	public Integer deleteAllTenpoProcess(Integer companyCd, ProcessDto processDto, String haUserId){

		return this.processDao.updateDelFlgAllTenpo(companyCd, processDto.getProcessId(), haUserId);

	}

}
