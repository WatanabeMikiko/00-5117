/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 他社レセコン
 * 未連携顧客をレセコンから取込 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01770Logic extends Hmma017Logic {

	/**
	 * 会社マスタDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 店舗マスタDAO
	 */
	public OfficeDao officeDao;

	/**
	 * ダイナミックタスク情報DAO
	 */
	public DynamicTaskDao dynamicTaskDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 他社レセコン連携してる店舗リスト
	 *
	 * @return
	 * @throws IOException
	 */
	public List<OfficeDto> getRezeptOfficeDtoList(Integer companyCd) throws IOException {

		List<OfficeDto> officeDtoList = this.officeDao.selectRezeptOffice(companyCd);
		if (officeDtoList != null) {

			String dirName = "";
			DynamicTaskDto dynamicTaskDto = null;
			CompanyDto companyDto = null;
			for (OfficeDto officeDto : officeDtoList) {
				//顧客連携csvファイル数
				String OUTSIDE_REZEPT_DATA_ROOTDIR = null;
				companyDto = companyDao.selectById(officeDto.getCompanyCd());
				if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
					OUTSIDE_REZEPT_DATA_ROOTDIR = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(companyDto.getOutsideRezeptCd());
				}
				companyDto = null;

				dirName = OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + officeDto.getOutsideRezeptCsvDir() + File.separator + "rezept"+ File.separator + "customers";
				List<String> fileNameList = GrFile.getFileNameListInDir(dirName);
				if (fileNameList != null) {
					int cnt = 0;
					for (String  fileName: fileNameList) {
						if(GrFile.isParamExtensionFile(fileName, "[zZ][iI][pP]")) {
							cnt++;
						}
					}
					officeDto.setRezeptKokyakuFileCnt(cnt);
				} else {
					officeDto.setRezeptKokyakuFileCnt(0);
				}

				//実行中顧客取り込みダイナミックタスクのID
				officeDto.setDtaskId(this.getDynamicTaskId(officeDto.getCompanyCd(), officeDto.getOfficeCd()));
				//最後に実行した顧客取り込みダイナミックタスクのID
				officeDto.setDtaskId2(this.getLastDynamicTaskId(officeDto.getCompanyCd(), officeDto.getOfficeCd(), officeDto.getDtaskId()));
			}
		}
		return officeDtoList;
	}

	/**
	 * 実行中顧客取り込みダイナミックタスクのID
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer getDynamicTaskId(Integer companyCd, Integer officeCd) {

		DynamicTaskDto dynamicTaskDto = dynamicTaskDao.selectExecDTask(companyCd, officeCd.toString(), "hmma01700");
		if (dynamicTaskDto != null) {
			return dynamicTaskDto.getDtaskId();
		} else {
			return null;
		}
	}

	/**
	 * 最後に実行した顧客取り込みダイナミックタスクのID
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer getLastDynamicTaskId(Integer companyCd, Integer officeCd, Integer exTaskId) {

		DynamicTaskDto dynamicTaskDto = dynamicTaskDao.selectLastExecDTask(companyCd, officeCd.toString(), exTaskId, "hmma01700");
		if (dynamicTaskDto != null) {
			return dynamicTaskDto.getDtaskId();
		} else {
			return null;
		}
	}

	/**
	 * ダイナミックタスクの登録
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 */
	public Integer registDTask(Integer companyCd, Integer officeCd, String haUserId) {

		//顧客タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString());
		dtParamList.add(officeCd.toString());
		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask("hmma01700", companyCd, null, dtParamList, haUserId);

	}
}
