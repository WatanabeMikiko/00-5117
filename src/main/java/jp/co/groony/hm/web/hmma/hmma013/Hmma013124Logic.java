/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.EnqOneqAnsitemDao;
import jp.co.groony.hm.dao.EnqQuestionDao;
import jp.co.groony.hm.dao.EnqQuestionExpDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.EnqueteExpDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.ReplyAnswerDao;
import jp.co.groony.hm.dao.ReplyEnqueteDao;
import jp.co.groony.hm.dao.SendEnqControlDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * アンケート管理－回答クーポン登録　ロジック
 * @author matuda
 *
 */
public class Hmma013124Logic {


	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;
	/**
	 * アンケートTBL 拡張DAO
	 */
	public EnqueteExpDao enqueteExpDao;
	/**
	 * アンケート設問TBL DAO
	 */
	public EnqQuestionDao enqQuestionDao;
	/**
	 * アンケート設問TBL 拡張DAO
	 */
	public EnqQuestionExpDao enqQuestionExpDao;
	/**
	 * 回答項目TBL DAO
	 */
	public EnqOneqAnsitemDao enqOneqAnsitemDao;
	/**
	 * アンケート通知メール配信TBL DAO
	 */
	public SendEnqueteDao sendEnqueteDao;
	/**
	 * アンケート通知メール送信管理TBL DAO
	 */
	public SendEnqControlDao sendEnqControlDao;
	/**
	 * アンケート返答TBL DAO
	 */
	public ReplyEnqueteDao replyEnqueteDao;
	/**
	 * アンケート返答内容TBL DAO
	 */
	public ReplyAnswerDao replyAnswerDao;
	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;


	/**
	 * アンケート情報取得（KEY）
	 */
	public EnqueteDto selEnqueteById(final Integer companyCd, final Integer enqNo) {

		//アンケート情報をDBより取得
		return this.enqueteDao.selectById(companyCd, enqNo);
	}

	/**
	 * アンケート通知メール配信情報取得（KEY）
	 */
	public SendEnqueteDto selSendEnqueteById(final Integer companyCd, final Integer enqNo) {

		//DBより取得
		return this.sendEnqueteDao.selectById(companyCd, enqNo);
	}

	/**
	 * 顧客コードで返答情報取得（アンケート単位）
	 */
	public ReplyEnqueteDto selReplyByKokyakucd(final Integer companyCd, final Integer enqNo, final Integer kokyakuCd) {

		//DBより取得
		List<ReplyEnqueteDto> repDtoList = this.replyEnqueteDao.selectByKokyakuCd(companyCd, enqNo, kokyakuCd);

		if(null == repDtoList || 1 != repDtoList.size()){
			return null;
		}else{
			return repDtoList.get(0);
		}
	}

	/**
	 * アンケート名存在チェック
	 * @return
	 */
	public boolean chkEnqName(final Integer companyCd, final String chkEnqName){

		//引数チェック
		if(null == companyCd || GrStr.isBlank(chkEnqName)){
			throw new SRuntimeException("Eapp0003");
		}

		//アンケート名で検索
		final int ret = this.enqueteDao.selCntByEnqName(companyCd, chkEnqName);

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}


	/**
	 * アンケートメール配信除外顧客検索
	 * @param boolean maddNullExceptFlg[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schEnqFlg[任意] : アンケートメールフラグ（NULL or "true" or "false"）
	 * @param addDspSize[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	public List<KokyakuDto> selSenqExceptKokyaku(final Integer companyCd, final Integer enqNo, final boolean maddNullExceptFlg, final String schEnqFlg, final Integer addDspSize){

		Integer dispCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "senq.individual.kokyaku.limit");

		return this.kokyakuDao.selSenqExceptKokyaku(companyCd, enqNo, maddNullExceptFlg, schEnqFlg, addDspSize, HmConst.SORT_MAIL_ADDRESS_ASC, 0, dispCnt);

	}

	/**
	 * アンケートメール個別指定配信顧客検索
	 * @param boolean maddNullExceptFlg[任意] : メルアドNULL除外フラグ（trueの場合、メルアドがNULLのデータは取得しない）
	 * @param String schEnqFlg[任意] : アンケートメールフラグ（NULL or "true" or "false"）
	 * @param addDspSize[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	public List<KokyakuDto> selSenqIndividualKokyaku(final Integer companyCd, final Integer enqNo, final boolean maddNullExceptFlg, final String schEnqFlg, final Integer addDspSize){

		Integer dispCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "senq.individual.kokyaku.limit");

		return this.kokyakuDao.selSenqIndividualKokyaku(companyCd, enqNo, maddNullExceptFlg, schEnqFlg, addDspSize, false, HmConst.SORT_MAIL_ADDRESS_ASC, 0, dispCnt);

	}

//	/**
//	 * アンケート回答内容を取得
//	 * ※本メソッドは、必須回答でないフリー回答設問で未回答の場合についてもListに含まれます。
//	 */
//	public List<ReplyAnswerDto> selReplyAnswer(final Integer enqNo, final Integer replyNo){
//
//		return this.replyAnswerDao.selectByReplyNo(enqNo, replyNo);
//	}

	/**
	 * アンケート回答メール送信
	 * @param
	 */
	public void enqCouponMail(final Integer companyCd, final Integer enqNo, final String repName, final String repNick, final String repMail, final String couponSerialNo){

		//アンケート情報取得
		EnqueteDto enqDto = this.selEnqueteById(companyCd, enqNo);

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(repMail);

		//タイトル設定
		String title = "【" + enqDto.getEnqName() + "】の回答クーポン";

		//クーポンテキスト(お客様名の優先順位：ニックネーム→名前→メールアドレス)
		String text = String.format(
					this.hmCommonLogic.getStrParam(enqDto.getCompanyCd(), null, "enq.coupon.mail.text"),
					!GrStr.isBlank(repNick) ? repNick : GrStr.isBlank(repName) ? repMail : repName );

			//クーポンURL追加
			text += "\n\n";
			text += String.format(this.hmCommonLogic.getStrParam(enqDto.getCompanyCd(), null, "enq.coupon.link.text"),
					couponSerialNo);

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_ENQ_COUPON_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);
		//送信
		this.hmMailSender.send();

	}

	/**
	 * アンケートクーポン更新
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public int doUpdate(final Hmma013124Page page)
	throws SRuntimeException{

		int cnt = 0;	//更新結果件数

		if( null == page.enqDto ) {
			page.enqDto = page.enqueteLogic.selEnqueteById( page.getHansokuUserDto().getCompanyCd(), page.enqNo4Param );
		}

        //クーポン適応
		page.enqDto.setEnqCouponUse(page.enqCouponUse);
        //クーポン利用無期限
		page.enqDto.setEnqCouponNoLimit(page.enqCouponNoLimit);
        //クーポン利用期間（from)
		page.enqDto.setEnqCouponLimitDateFrom(page.enqCouponLimitDateFrom);
        //クーポン利用期間（to)
		page.enqDto.setEnqCouponLimitDateTo(page.enqCouponLimitDateTo);
        //クーポンHTML
		page.enqDto.setEnqCouponHtml(page.enqCouponHtml);

		//アンケート情報更新
		try{
			cnt = this.enqueteDao.update(page.enqDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}


}
