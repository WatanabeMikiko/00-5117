/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dao.SendMgControlDao;
import jp.co.groony.hm.dao.SendMgControlExpDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;


/**
 * 配信メルマガ状況
 * @author T.Anzawa
 *
 */
public class Hmma00506Logic extends Hmma005Logic {

	/**
	 * 配信メルマガ送信管理TBLの拡張DAO
	 */
	public SendMgControlDao sendMgControlDao;
	/**
	 * 配信メルマガ送信管理TBLの拡張DAO
	 */
	public SendMgControlExpDao sendMgControlExpDao;
	/**
	 * 配信メルマガTBL DAO
	 */
	public SendMailMagazineDao sendMailMagazineDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;




	/**
	 * 配信顧客一覧全件数取得
	 * @return
	 */
	public int selectSmcKokyakuCnt(final Hmma00506Page page) {

		return this.sendMgControlExpDao.selCntBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.smgNo, page.schKyaMailAddress, page.schKyaName, page.schSmcSendStatus);
	}

	/**
	 * 配信顧客一覧取得
	 * ※ソートはメルアド（昇順）+ 顧客名（昇順）+ 登録日付（降順）
	 * @param
	 * @return
	 */
	public List<SendMgControlExpDto> selectSmcKokyakuPage(final Hmma00506Page page){

		return this.sendMgControlExpDao.selPageBySchKey(page.getHansokuUserDto().getCompanyCd(),
				page.smgNo,
				page.schKyaMailAddress, page.schKyaName, page.schSmcSendStatus,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 再送
	 * @throws IOException
	 */
	public void reSendForErr(final Hmma00506Page page){

		//メルマガ配信タスクを登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.smgNo.toString());	//配信メルマガ番号
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//会社コード
		Integer smgDTaskId = null;	//タスクID
		//即時起動
		smgDTaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
						DTASK_SMG_FID, page.getHansokuUserDto().getCompanyCd(),
						null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//配信メルマガTBLのダイナミックタスクID更新
		this.sendMailMagazineDao.updateSmgDTaskId(page.getHansokuUserDto().getCompanyCd(), page.smgNo, smgDTaskId, page.getHansokuUserDto().getHaUserId());

		return;
	}

	/**
	 * 配信エラー顧客削除
	 * @param
	 * @return 削除した件数
	 */
	public int delSmc(final Integer companyCd, final Integer smgNo, final Integer smgSendAllcnt, final Integer smgSendErrcnt,
			final List<SendMgControlExpDto> smcItems, final HansokuUserDto huDto) throws IOException {

		int delTrueCnt = 0;
		int delErrCnt = 0;
        for(SendMgControlExpDto smcDto : (List<SendMgControlExpDto>) smcItems){

       		//選択されたレコードを削除
        	if(smcDto.isSmcDelflg()
        			&& (HmConst.SMC_SEND_STATUS_ERROR.equals(smcDto.getSmcSendStatus())
        					|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(smcDto.getSmcSendStatus())
        					|| HmConst.SMC_SEND_STATUS_YET.equals(smcDto.getSmcSendStatus()))) {
            	this.sendMgControlDao.delete(smcDto);
            	delTrueCnt++;
            	if (HmConst.SMC_SEND_STATUS_ERROR.equals(smcDto.getSmcSendStatus())
            			|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(smcDto.getSmcSendStatus())) {
            		delErrCnt++;
            	}
        	}
        }

        if (delTrueCnt > 0) {

        	//配信予定数の更新
        	//2010/10/20 ikemoto 1件宛名不明を送信して削除すると配信済だけが残るのは変だから他のカウントも更新しない
        	//sendMailMagazineDao.updateSmgSendAllCnt(companyCd, smgNo, smgSendAllcnt-delTrueCnt);

            //メルマガ配信ステータスの更新
            int errCnt = 0;
            errCnt = this.sendMgControlExpDao.selCntBySchKey(companyCd, smgNo, null, null, HmConst.SMC_SEND_STATUS_YET);
            errCnt += this.sendMgControlExpDao.selCntBySchKey(companyCd, smgNo, null, null, HmConst.SMC_SEND_STATUS_ERROR);
            errCnt += this.sendMgControlExpDao.selCntBySchKey(companyCd, smgNo, null, null, HmConst.SMC_SEND_STATUS_UNKNOWN);
            if (errCnt == 0) {
            	//配信メルマガ-配信ステータスの更新
            	sendMailMagazineDao.updateSmgSendStatus(companyCd, smgNo, HmConst.SMG_SEND_STATUS_END);
            }

            //送信エラー件数の更新
        	//2010/10/20 ikemoto 1件宛名不明を送信して削除すると配信済だけが残るのは変だから他のカウントも更新しない
        	//sendMailMagazineDao.updateSmgSendAllCnt(companyCd, smgNo, smgSendAllcnt-delTrueCnt);
            /*
            if (delErrCnt > 0) {
            	sendMailMagazineDao.updateSmgSendErrCnt(companyCd, smgNo, smgSendErrcnt-delErrCnt);
            }
            */
        }

		return delTrueCnt;
	}

}
