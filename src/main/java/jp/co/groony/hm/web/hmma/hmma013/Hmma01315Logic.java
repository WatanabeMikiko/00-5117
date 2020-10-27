/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SendEnqControlExpDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dto.SendEnqControlExpDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;


/**
 * アンケートメール配信状況
 * @author T.Anzawa
 *
 */
public class Hmma01315Logic extends Hmma013Logic {

	/**
	 * アンケート通知メール送信管理TBLの拡張DAO
	 */
	public SendEnqControlExpDao sendEnqControlExpDao;
	/**
	 * アンケート通知メール配信TBL DAO
	 */
	public SendEnqueteDao sendEnqueteDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 配信顧客一覧全件数取得
	 * @return
	 */
	public int selectSecKokyakuCnt(final Hmma01315Page page) {

		return this.sendEnqControlExpDao.selCntBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.enqNo, page.schKyaMailAddress, page.schKyaName, page.schSecSendStatus);
	}

	/**
	 * 配信顧客一覧取得
	 * ※ソートはメルアド（昇順）+ 顧客名（昇順）+ 登録日付（降順）
	 * @param
	 * @return
	 */
	public List<SendEnqControlExpDto> selectSecKokyakuPage(final Hmma01315Page page){

		return this.sendEnqControlExpDao.selPageBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.enqNo,
				page.schKyaMailAddress, page.schKyaName, page.schSecSendStatus,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 再送
	 * @throws IOException
	 */
	public void reSendForErr(final Hmma01315Page page){

		//アンケート通知メール配信タスクを登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.enqNo.toString());	//アンケート番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		Integer senqDTaskId = null;	//タスクID
		//即時起動
		senqDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
						DTASK_SENQ_FID, page.getHansokuUserDto().getCompanyCd(),
						null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//アンケート通知メール配信TBLのダイナミックタスクID更新
		this.sendEnqueteDao.updateSenqDTaskId(page.getHansokuUserDto().getCompanyCd(), page.enqNo, senqDTaskId, page.getHansokuUserDto().getHaUserId());

		return;
	}


}
