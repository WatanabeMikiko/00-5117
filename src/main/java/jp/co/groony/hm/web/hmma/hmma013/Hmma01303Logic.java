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
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アンケート－アンケート編集　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma01303Logic extends Hmma013Logic {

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
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	/**
	 * アンケート登録
	 * @param  ページクラス
	 */
	public int doInsert(final Hmma01303Page page)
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
	 * アンケート編集
	 * @param  ページクラス
	 */
	public int doUpdate(final Hmma01303Page page)
	{
		int cnt = 0;	//更新結果件数

		//アンケート情報更新
		final EnqueteDto enqDto4Upd = this.setEnqueteDto(page);
		try{
			cnt = this.enqueteDao.update(enqDto4Upd);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

    	//アンケート設問TBLの削除（※回答項目TBLはCASCADEで自動削除される）
    	this.enqQuestionDao.deleteByEnqNo(page.getHansokuUserDto().getCompanyCd(), enqDto4Upd.getEnqNo());

        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) page.enqQuestionItems){

        	//2010/07/10 ikemoto フリー以外ならば必須を外す。（最初フリー必須で種類を変えた場合に必須が残る）
        	if (!HmConst.ENQQ_QKBN_FREE.equals(enqqDto.getEnqqKbn())) {
        		enqqDto.setEnqqRequiredFlg(false);
        	}
    		//アンケート設問TBLの登録
        	final EnqQuestionDto enqqDto4Ins = this.setEnqQuestionDto(page, enqqDto, page.enqueteDto4Upd.getEnqNo());
        	this.enqQuestionDao.insert(enqqDto4Ins);
    		//アンケート設問番号取得
    		final Integer currentEnqqNo = this.enqQuestionDao.getCurrvalEnqqNoSeq();

    		if(null != enqqDto.getEnqOneAnsItems()){
	            for(EnqOneqAnsitemDto enqoaDto : (List<EnqOneqAnsitemDto>) enqqDto.getEnqOneAnsItems()){
	        		//回答項目TBLの登録
	            	final EnqOneqAnsitemDto enqoaDto4Ins = this.setEnqOneqAnsitemDto(page, enqoaDto, page.enqueteDto4Upd.getEnqNo(), currentEnqqNo);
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
	private EnqueteDto setEnqueteDto(final Hmma01303Page page){

		if( null == page.enqueteDto4Upd ) {
			page.enqueteDto4Upd = this.enqueteLogic.selEnqueteExpById(page.getHansokuUserDto().getCompanyCd(), page.enqNo);
		}

		EnqueteDto enqueteDto = page.enqueteDto4Upd;//詳細画面からのアンケートＤＴＯをセット（編集項目以外の維持）09-08-25matu

		enqueteDto.setEnqNo(page.enqueteDto4Upd.getEnqNo());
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
		enqueteDto.setEnqTotalingDatetime(page.enqueteDto4Upd.getEnqTotalingDatetime());
		enqueteDto.setEnqTotalingStatus(page.enqueteDto4Upd.getEnqTotalingStatus());
		enqueteDto.setEnqDelflg(page.enqueteDto4Upd.isEnqDelflg());
		enqueteDto.setEnqNote(page.enqNote);
		enqueteDto.setSysInfo(
				page.enqueteDto4Upd.getRegUser(), page.enqueteDto4Upd.getRegDate(), page.getHansokuUserDto().getHaUserId(), page.enqueteDto4Upd.getTimestamp());

		//2010/07/30 ikemoto 複製時クーポンはコピーしない
		if (page.copyFlg) {
			//クーポン適応
			enqueteDto.setEnqCouponUse(false);
			//クーポン利用無期限
            enqueteDto.setEnqCouponNoLimit(false);
            //クーポンHTML
            enqueteDto.setEnqCouponHtml(null);
            //クーポン利用期間(from))
            enqueteDto.setEnqCouponLimitDateFrom(null);
            //クーポン利用期間(TO)
            enqueteDto.setEnqCouponLimitDateTo(null);
            //アンケート最終集計日時
            enqueteDto.setEnqTotalingDatetime(null);
            //集計ステータス
            enqueteDto.setEnqTotalingStatus(HmConst.ENQ_TOTALING_STS_YET);
            //削除指示フラグ
            enqueteDto.setEnqDelflg(false);
		}

		return enqueteDto;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private EnqQuestionDto setEnqQuestionDto(final Hmma01303Page page, final EnqQuestionDto pDto, final Integer currentEnqNo){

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
	private EnqOneqAnsitemDto setEnqOneqAnsitemDto(final Hmma01303Page page, final EnqOneqAnsitemDto pDto, final Integer currentEnqNo, final Integer currentEnqqNo){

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
