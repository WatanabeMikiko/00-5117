/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;

/**
 * 他社レセコン
 * 未連携顧客をレセコンへ出力 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01771Logic extends Hmma017Logic {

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
	 * 顧客 他社レセコン連携 保険情報 DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 他社レセコン連携してる店舗リスト
	 *
	 * @return
	 * @throws IOException
	 */
	public List<OfficeDto> getRezeptOfficeDtoList() throws IOException {

		List<OfficeDto> officeDtoList = this.officeDao.selectRezeptOffice(null);
		if (officeDtoList != null) {

			for (OfficeDto officeDto : officeDtoList) {

				//未連携顧客数
				officeDto.setNoLinkKokyakuCnt(this.kokyakuRezeptDao.selectNoLinkKokyakuCnt(officeDto.getCompanyCd(), officeDto.getOfficeCd()));

				//実行中ダイナミックタスクのID
				officeDto.setDtaskId(this.getDynamicTaskId(officeDto.getCompanyCd(), officeDto.getOfficeCd()));
			}
		}
		return officeDtoList;
	}

	/**
	 * 実行中顧客出力ダイナミックタスクのID
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer getDynamicTaskId(Integer companyCd, Integer officeCd) {

		DynamicTaskDto dynamicTaskDto = dynamicTaskDao.selectExecDTask(companyCd, officeCd.toString(), "hmma01701");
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
	 * @param noLinkKokyakuCnt 対象件数
	 * @return
	 */
	public Integer registDTask(Integer companyCd, Integer officeCd, String haUserId, int noLinkKokyakuCnt) {

		//顧客タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(companyCd.toString());
		dtParamList.add(officeCd.toString());
		//対象件数
		dtParamList.add(String.valueOf(noLinkKokyakuCnt));
		//処理済件数
		dtParamList.add("0");

		//即時起動
		return this.hmDynamicTaskLogic.registNonDelayDTask("hmma01701", companyCd, null, dtParamList, haUserId);

	}
}
