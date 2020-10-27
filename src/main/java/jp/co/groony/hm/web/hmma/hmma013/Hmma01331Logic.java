/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;


/**
 * アンケート分析
 * @author T.Anzawa
 *
 */
public class Hmma01331Logic extends Hmma013Logic {

	/**
	 * アンケートTBLのDAO
	 */
	public EnqueteDao enqueteDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * アンケート通知メール配信タスク機能ID
	 */
	private static final String DTASK_ENQTOTALING_FID = "hmma01391";


	/**
	 * 集計指示
	 */
	public void totalingIndicate(final Hmma01331Page page){

		//アンケートTBLの集計ステータスを更新
		this.enqueteDao.updateEnqTotalingSts(page.getHansokuUserDto().getCompanyCd(), page.enqNo, HmConst.ENQ_TOTALING_STS_INDICATE, page.getHansokuUserDto().getHaUserId());

		//集計タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.enqNo.toString());	//アンケート番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		//即時起動
		this.hmDynamicTaskLogic.registNonDelayDTask(
					DTASK_ENQTOTALING_FID, page.getHansokuUserDto().getCompanyCd(),
					null, dtParamList, page.getHansokuUserDto().getHaUserId());

	}

}
