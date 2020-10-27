/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dao.SendEnqBakKokyakuDao;
import jp.co.groony.hm.dao.SendEnqTmpKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート－通知メール配信（編集）
 * @author T.Anzawa
 *
 */
public class Hmma01313Logic extends Hmma013Logic {

	/**
	 * アンケート通知メール配信TBL DAO
	 */
	public SendEnqueteDao sendEnqueteDao;

	/**
	 * アンケート署名DAO
	 */
	public MailSignatureDao mailSignatureDao;


	/**
	 * ダイナミックタスク共通ロジック
	 */
	public HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * テンポラリ配信リスト
	 */
	public SendEnqTmpKokyakuDao sendEnqTmpKokyakuDao;

	/**
	 * テンポラリ配信リストバックアップ
	 */
	public SendEnqBakKokyakuDao sendEnqBakKokyakuDao;

	/**
	 * 配信取消処理
	 */
	public int doCancel(final SendEnqueteDto dto){

		//ダイナミックタスク情報の取得
		DynamicTaskDto dtDto = this.hmDynamicTaskLogic.selectById(dto.getSenqDtaskId());
		if(null != dtDto && HmConst.TK_STS_INIT.equals(dtDto.getDtStatus())){
			//タスクが「初期状態」ならタスク削除
			this.hmDynamicTaskLogic.cancelDTask(dto.getSenqDtaskId());
		}

		SendEnqueteDto senqDto = new SendEnqueteDto();
		senqDto.setEnqNo(dto.getEnqNo());	//キー情報の設定
		senqDto.setTimestamp(dto.getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			//DB削除
			cnt = this.sendEnqueteDao.delete(senqDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * アンケート署名の一覧を返す
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSenqSignatureDtoList(Integer companyCd) {

		List<MailSignatureDto> list = this.mailSignatureDao.selectAllOnCompany( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();

       	for(MailSignatureDto dto : (List<MailSignatureDto>) list) {
       		retList.add(new FormListDto(dto.getSigName(), dto.getSigNo().toString()));
       	}

       	return retList;
	}
	/**
	 * アンケート署名の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public MailSignatureDto getSenqSignatureDto(Integer companyCd, Integer senqNo) {

		return mailSignatureDao.selectById(companyCd, senqNo);
	}

	/**
	 * 配信リストからテンポラリ配信リストを登録
	 * @param enqNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 */
	public void regMgTmpIndividual(int enqNo, int  companyCd, String userId, String sessionId) {
		this.sendEnqTmpKokyakuDao.deleteBySessionId(sessionId);
		this.sendEnqBakKokyakuDao.deleteBySessionId(sessionId);
		this.sendEnqTmpKokyakuDao.insertSendEnqTmpKokyakuByReal(enqNo, companyCd, userId, sessionId);
	}
}
