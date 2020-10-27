/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.EnqOneqAnsitemDao;
import jp.co.groony.hm.dao.EnqQuestionDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.util.GrDate;

/**
 * アンケート－アンケート作成　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma01301Logic extends Hmma013Logic {
	
	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;
	/**
	 * アンケート設問TBL DAO
	 */
	public EnqQuestionDao enqQuestionDao;
	/**
	 * 回答項目TBL DAO
	 */
	public EnqOneqAnsitemDao enqOneqAnsitemDao;
	
	/**
	 * アンケート登録
	 * @param  ページクラス
	 */
	public int doInsert(final Hmma01301Page page)
	{
		//アンケート情報登録
		final EnqueteDto enqDto4Ins = this.setEnqueteDto(page);
		int cnt = this.enqueteDao.insert(enqDto4Ins);
		//アンケート番号取得
		final Integer currentEnqNo = this.enqueteDao.getCurrvalEnqNoSeq();
		
        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) page.enqQuestionItems){
    		//アンケート設問TBLの登録
        	final EnqQuestionDto enqqDto4Ins = this.setEnqQuestionDto(page, enqqDto, currentEnqNo);
        	this.enqQuestionDao.insert(enqqDto4Ins);
    		//アンケート設問番号取得
    		final Integer currentEnqqNo = this.enqQuestionDao.getCurrvalEnqqNoSeq();
		
    		if(null != enqqDto.getEnqOneAnsItems()){
	            for(EnqOneqAnsitemDto enqoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
	        		//回答項目TBLの登録
	            	final EnqOneqAnsitemDto enqoaDto4Ins = this.setEnqOneqAnsitemDto(page, enqoaDto, currentEnqNo, currentEnqqNo);
	            	this.enqOneqAnsitemDao.insert(enqoaDto4Ins);
	            }
    		}
        }
		
		return cnt;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqueteDto setEnqueteDto(final Hmma01301Page page){

		EnqueteDto enqueteDto = new EnqueteDto();

		enqueteDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqueteDto.setEnqName(page.enqName);
		enqueteDto.setEnqNoTermLimit( page.enqNoTermLimit );
		enqueteDto.setEnqOpenDatetime(GrDate.combineDateTime(page.enqOpenDate, page.enqOpenTime, "SECOND"));
		if( false == page.enqNoTermLimit ) {
			enqueteDto.setEnqCloseDatetime(GrDate.combineDateTime(page.enqCloseDate, page.enqCloseTime, "SECOND"));
		} else {
			enqueteDto.setEnqCloseDatetime( GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:sss" ) );
		}
		enqueteDto.setEnqQnameFlg(page.nameflg);
		enqueteDto.setEnqQnickFlg(page.nickflg);
		enqueteDto.setEnqQtelFlg(page.telflg);
		enqueteDto.setEnqQageFlg(page.ageflg);
		enqueteDto.setEnqQsexFlg(page.sexflg);
		enqueteDto.setEnqQjobFlg(page.jobflg);
		enqueteDto.setEnqQmailFlg(page.maddflg);
		enqueteDto.setEnqQaddFlg(page.addcdflg);
		enqueteDto.setEnqQaddressFlg(page.addflg);
		enqueteDto.setEnqQincomeFlg(page.incomeflg);
		enqueteDto.setEnqQfamilyFlg(page.familyflg);
		enqueteDto.setEnqTotalingDatetime(null);
		enqueteDto.setEnqTotalingStatus(HmConst.ENQ_TOTALING_STS_YET);
		enqueteDto.setEnqDelflg(false);
		enqueteDto.setEnqNote(page.enqNote);
		enqueteDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		
		return enqueteDto;
	}
	
	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqQuestionDto setEnqQuestionDto(final Hmma01301Page page, final EnqQuestionDto pDto, final Integer currentEnqNo){

		EnqQuestionDto enqQuestionDto = new EnqQuestionDto();
		
		enqQuestionDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqQuestionDto.setEnqNo(currentEnqNo);
		enqQuestionDto.setEnqqText(pDto.getEnqqText());
		enqQuestionDto.setEnqqKbn(pDto.getEnqqKbn());
		enqQuestionDto.setEnqqDispOrder(pDto.getEnqqDispOrder());
		enqQuestionDto.setEnqqRequiredFlg(pDto.isEnqqRequiredFlg());
		enqQuestionDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		
		return enqQuestionDto;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqOneqAnsitemDto setEnqOneqAnsitemDto(final Hmma01301Page page, final EnqOneqAnsitemDto pDto, final Integer currentEnqNo, final Integer currentEnqqNo){

		EnqOneqAnsitemDto enqOneqAnsitemDto = new EnqOneqAnsitemDto();
		
		enqOneqAnsitemDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		enqOneqAnsitemDto.setEnqNo(currentEnqNo);
		enqOneqAnsitemDto.setEnqqNo(currentEnqqNo);
		enqOneqAnsitemDto.setAitemText(pDto.getAitemText());
		enqOneqAnsitemDto.setAitemDispOrder(pDto.getAitemDispOrder());
		enqOneqAnsitemDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
		
		return enqOneqAnsitemDto;
	}

}
