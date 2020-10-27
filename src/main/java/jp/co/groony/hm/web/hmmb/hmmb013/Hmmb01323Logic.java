/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb013;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ReplyAnswerDao;
import jp.co.groony.hm.dao.ReplyEnqueteDao;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.ReplyAnswerDto;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * アンケート－回答フォーム（モバイルリンク用）
 * @author T.Anzawa
 *
 */
public class Hmmb01323Logic extends HmmbLogic {

	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * アンケート返答TBL DAO
	 */
	public ReplyEnqueteDao replyEnqueteDao;

	/**
	 * アンケート返答TBL DAO
	 */
	public ReplyAnswerDao replyAnswerDao;

	/**
	 * 回答登録処理
	 */
	public String replyRegist(final Hmmb01323Page page){

		String couponSerialNo = null;

		//アンケート返答TBLへの登録
		ReplyEnqueteDto replyEnqueteDto = new ReplyEnqueteDto();
		replyEnqueteDto.setCompanyCd(this.enqueteLogic.selEnqueteById(page.companyCd, page.enqNo).getCompanyCd());
		replyEnqueteDto.setEnqNo(page.enqNo);
		if(null != page.kokyakuDto) replyEnqueteDto.setKokyakuCd(page.kokyakuDto.getKokyakuCd());
		if(page.nameflg) replyEnqueteDto.setRepName(page.repName);
		if(page.nickflg) replyEnqueteDto.setRepNick(page.repNick);
		//if(page.telflg)  replyEnqueteDto.setRepTel(page.repTel1 + page.repTel2 + page.repTel3);
		if(page.telflg)  replyEnqueteDto.setRepTel(page.repTel1);
		if(page.geneflg) replyEnqueteDto.setRepAge(page.kyaNendai);
		if(page.sexflg) replyEnqueteDto.setRepSex(page.kyaSex);
		if(page.jobflg) replyEnqueteDto.setRepJob(page.kyaSyokugyoCd);
		if(page.maddflg) replyEnqueteDto.setRepMail(page.repMail);
		if(page.addcdflg) replyEnqueteDto.setRepAddCd(page.kyaAddCd);
		if(page.addflg) replyEnqueteDto.setRepAddress(page.repAddress);
		if(page.incomeflg) replyEnqueteDto.setRepNensyu(page.incomeCd);
		if(page.familyflg) replyEnqueteDto.setRepFamily(page.familyCd);
		replyEnqueteDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());

		this.replyEnqueteDao.insert(replyEnqueteDto);
		final Integer currentReplyNo = this.replyEnqueteDao.getCurrvalReplyNoSeq();

		//クーポン適応ANDメールアドレス登録でクーポン発行 //クーポン適応ANDメールアドレス登録でクーポン発行
		if( page.couponFlg && !GrStr.isBlank(page.repMail) ){
			//登録で作成されたアンケート番号（シリアル）取得
			//クーポン発行シリアルNoを生成 回答番号 + アンケートNo + ランダム文字列
			couponSerialNo = currentReplyNo.toString() + "-" + page.enqNo + "-" + GrStr.getRandomStr();
			//クーポン発行シリアルNoを登録
			this.replyEnqueteDao.updateAddCouponSerialNo(page.companyCd, currentReplyNo, couponSerialNo);
		}

		//アンケート返答内容TBLへの登録
        for(EnqQuestionExpDto enqqEDto : (List<EnqQuestionExpDto>) page.enqqItems){
        	//必須じゃないフリー回答で未入力の場合は登録しない
        	if(HmConst.ENQQ_QKBN_FREE.equals(enqqEDto.getEnqqKbn()) && GrStr.isBlank(enqqEDto.getFreeqAns())) continue;

        	ReplyAnswerDto replyAnswerDto = new ReplyAnswerDto();
        	replyAnswerDto.setReplyNo(currentReplyNo);
        	replyAnswerDto.setEnqqNo(enqqEDto.getEnqqNo());
        	replyAnswerDto.setEnqNo(enqqEDto.getEnqNo());
        	replyAnswerDto.setEnqqKbn(enqqEDto.getEnqqKbn());
        	replyAnswerDto.setCompanyCd(replyEnqueteDto.getCompanyCd());
        	if(HmConst.ENQQ_QKBN_ONE.equals(enqqEDto.getEnqqKbn())){
        		int maxRepkyAnswerNo = replyAnswerDao.selectMaxReplyAnswerNoOnReplyNo( replyEnqueteDto.getCompanyCd(), currentReplyNo, enqqEDto.getEnqqNo() );
        		replyAnswerDto.setReplyAnswerNo( maxRepkyAnswerNo + 1 );
        		replyAnswerDto.setRepOneqAitemNo(new Integer(enqqEDto.getEnqOneAnsResult()));
        		replyAnswerDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
            	this.replyAnswerDao.insert(replyAnswerDto);
        	}else if(HmConst.ENQQ_QKBN_FREE.equals(enqqEDto.getEnqqKbn())){
        		int maxRepkyAnswerNo = replyAnswerDao.selectMaxReplyAnswerNoOnReplyNo( replyEnqueteDto.getCompanyCd(), currentReplyNo, enqqEDto.getEnqqNo() );
        		replyAnswerDto.setReplyAnswerNo( maxRepkyAnswerNo + 1 );
        		replyAnswerDto.setRepFreeqAns(enqqEDto.getFreeqAns());
        		replyAnswerDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
            	this.replyAnswerDao.insert(replyAnswerDto);
        	}else if(HmConst.ENQQ_QKBN_MULTI.equals(enqqEDto.getEnqqKbn())){
        		replyAnswerDto.setSysInfo(HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.WEB_SYSTEM_USERID, GrDate.getSysTimestamp());
        		for( EnqOneqAnsitemDto eoqaDto : enqqEDto.getEnqOneAnsItems() ) {
        			if( true == eoqaDto.isSelFlg() ) {
        				int maxRepkyAnswerNo = replyAnswerDao.selectMaxReplyAnswerNoOnReplyNo( replyEnqueteDto.getCompanyCd(), currentReplyNo, enqqEDto.getEnqqNo() );
                		replyAnswerDto.setReplyAnswerNo( maxRepkyAnswerNo + 1 );
        				replyAnswerDto.setRepOneqAitemNo(new Integer(eoqaDto.getAitemNo()));
        				this.replyAnswerDao.insert(replyAnswerDto);
        			}
        		}
        	}
        }

        return couponSerialNo;
	}
}
