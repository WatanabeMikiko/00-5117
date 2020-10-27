/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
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
import jp.co.groony.hm.dao.SendEnqTmpKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート共通ロジック
 * @author T.Anzawa
 *
 */
public class EnqueteLogic{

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
	 * テンポラリ配信リストのDAO
	 */
	public SendEnqTmpKokyakuDao sendEnqTmpKokyakuDao;


	/**
	 * アンケート情報取得（KEY）
	 */
	public EnqueteDto selEnqueteById(final Integer companyCd, final Integer enqNo) {

		//アンケート情報をDBより取得
		return this.enqueteDao.selectById(companyCd, enqNo);
	}

	/**
	 * アンケート拡張情報取得（KEY）
	 */
	public EnqueteExpDto selEnqueteExpById(final Integer companyCd, final Integer enqNo) {

		//アンケート情報をDBより取得
		return this.enqueteExpDao.selectById(companyCd, enqNo);
	}

	/**
	 * アンケート通知メール配信情報取得（KEY）
	 */
	public SendEnqueteDto selSendEnqueteById(final Integer companyCd, final Integer enqNo) {

		//DBより取得
		return this.sendEnqueteDao.selectById(companyCd, enqNo);
	}

	/**
	 * 回答キーで顧客情報取得
	 */
	public KokyakuDto selKokyakuByRepKey(final Integer companyCd, final Integer enqNo, final String secRepKey) {

		List<KokyakuDto> koDtoList;

		//回答キーのタイプ判定（ランダム文字列かメールアドレスか）
//		if(-1 != secRepKey.indexOf('@')){
//			//メルアド
//			koDtoList = this.kokyakuDao.selKokyakuByRepKey2(companyCd, enqNo, secRepKey);
//		}else{
			//ランダム文字列
			koDtoList = this.kokyakuDao.selKokyakuByRepKey1(companyCd, secRepKey);
//		}

		if(null == koDtoList || 1 != koDtoList.size()){
			return null;
		}else{
			return koDtoList.get(0);
		}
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
	 * アンケート設問情報（拡張）リストの取得
	 * ※設問情報に紐づく回答項目リストも設定されます
	 * @return
	 */
	public List<EnqQuestionExpDto> selEnqQuestionExpList(final Integer companyCd, final Integer enqNo){

		//返却用設問リスト
		List<EnqQuestionExpDto> retEnqqList = new ArrayList<EnqQuestionExpDto>();

		//設問リストの取得
		List<EnqQuestionExpDto> enqqList = this.enqQuestionExpDao.selByEnqNo(companyCd, enqNo);

        for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) enqqList){

        	List<EnqOneqAnsitemDto> enqoaDtoList = null;
        	if(HmConst.ENQQ_QKBN_ONE.equals(enqqDto.getEnqqKbn())
        			|| HmConst.ENQQ_QKBN_MULTI.equals(enqqDto.getEnqqKbn())){
            	//設問区分が「択一回答」または「複数選択回答」なら回答項目リストを取得
        		enqoaDtoList = this.enqOneqAnsitemDao.selByEnqqNo(enqqDto.getCompanyCd(), enqqDto.getEnqqNo());
        	}

        	//返却用設問リストに設定
        	EnqQuestionExpDto retEnqqDto = enqqDto.clone(enqoaDtoList);
        	retEnqqList.add(retEnqqDto);
        }

        return retEnqqList;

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
	public List<KokyakuDto> selSenqIndividualKokyaku(final Integer companyCd, final Integer enqNo, final boolean maddNullExceptFlg, final String schEnqFlg, final Integer addDspSize, int dispCntFrom, int dispCnt, final String sortType){

		return this.kokyakuDao.selSenqIndividualKokyaku(companyCd, enqNo, maddNullExceptFlg, schEnqFlg, addDspSize, false, sortType, dispCntFrom, dispCnt);

	}

	/**
	 * 設問情報を取得（キー）
	 */
	public EnqQuestionDto selEnqQuestionById(final Integer companyCd, final Integer enqqNo){

		return this.enqQuestionDao.selectById(companyCd, enqqNo);
	}

	/**
	 * アンケート回答を取得（キー）
	 */
	public ReplyEnqueteDto selReplyEnqueteById(final Integer companyCd, final Integer replyNo){

		return this.replyEnqueteDao.selectById(companyCd, replyNo);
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
	 * アンケート回答内容を取得
	 * ※本メソッドは、必須回答でないフリー回答設問で未回答の場合についてもListに含まれます。
	 */
	public List<EnqQuestionDto> selReplyAnswer( final Integer companyCd, final Integer enqNo, final Integer replyNo ) {

		List<EnqQuestionDto> enqqList =
			this.enqQuestionDao.selectWithRepNoteByEnqNoReplyNo( companyCd, enqNo, replyNo );

		for( EnqQuestionDto eqDto : enqqList ) {
			eqDto.setReplyAnswerItems( this.replyAnswerDao.selectByReplyNo( companyCd, enqNo, eqDto.getEnqqNo(), replyNo ) );
		}

		return enqqList;
	}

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
					enqDto.getCompanyCd(), couponSerialNo);

		//メルマガ登録完了fromメアド
		String compMailAdd = this.hmCommonLogic.getItemName(HmConst.HCD_ENQ_COUPON_MAILADD, "1");
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				title, text, sendToList, compMailAdd, title, null, null, null);
		//送信
		this.hmMailSender.send();

	}

	/**
	 * テンプレート適用時のファイルコピー
	 * @param companyCd
	 * @param enqNo
	 * @param enqtNo
	 * @param senqText
	 * @param senqFooter
	 * @throws IOException
	 */
	public void copyTenplateFile(final Integer companyCd, final Integer enqNo, final Integer enqtNo) throws IOException {

		HmProp hmProp = new HmProp();

		//画像ファイルのコピー
		String companyDirPath = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + companyCd;
		String enqtDirPath = companyDirPath + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + enqtNo + File.separator + HmConst.ENQ_HTML_IMG_FOLDER_NAME;
		String senqDirPath = companyDirPath + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + enqNo + File.separator + HmConst.ENQ_SENQ_FOLDER_NAME;

		try{
			GrFile.copyDirectory(enqtDirPath, senqDirPath);
		} catch (Exception e) {
			//20100221 ikemoto
			//java.io.FileNotFoundException: C:\apache-tomcat\webapps\hm_data\company\93\enq\260\senq\Thumbs.db (アクセスが拒否されました。)
			//が出たけどローカルの開発環境のみなので無視
		}
	}

	/**
	 * クーポンテンプレート適用時のファイルコピー
	 * @param companyCd
	 * @param enqNo
	 * @param enqtNo
	 * @param senqText
	 * @param senqFooter
	 * @throws IOException
	 */
	public void copyCouponTenplateFile(final Integer companyCd, final Integer enqNo, final Integer enqctNo) throws IOException {

		HmProp hmProp = new HmProp();

		//画像ファイルのコピー
		String companyDirPath = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + companyCd;
		String enqtDirPath = companyDirPath + File.separator + HmConst.CT_FOLDER_NAME + File.separator + enqctNo + File.separator + HmConst.IMAGE_FOLDER__NAME;
		String senqDirPath = companyDirPath + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + enqNo + File.separator + HmConst.ENQ_COUPON_FOLDER_NAME;

		try{
			GrFile.copyDirectory(enqtDirPath, senqDirPath);
		} catch (Exception e) {
			//20100221 ikemoto
			//java.io.FileNotFoundException: C:\apache-tomcat\webapps\hm_data\company\93\enq\260\senq\Thumbs.db (アクセスが拒否されました。)
			//が出たけどローカルの開発環境のみなので無視
		}
	}

	/**
	 * 本文中に含まれるURLを書き換える（通知メール用）
	 * @param enqNo
	 * @param str
	 * @return
	 */
	public String reWriteUrl(final Integer enqNo, String str) {

		//HTML本文のURL変更
		String mgtRegex = ".*company/[0-9]+/"+HmConst.CT_FOLDER_NAME+"/[0-9]+/"+HmConst.IMAGE_FOLDER__NAME+".*";
		if (str.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.CT_FOLDER_NAME + "/[0-9]+/" + HmConst.IMAGE_FOLDER__NAME;
    		String destStr = HmConst.ENQ_FOLDER_NAME + "/" + enqNo + "/" + HmConst.ENQ_SENQ_FOLDER_NAME;
    		return str.replaceAll(srcStr, destStr);
		} else {
			return str;
		}
	}

	/**
	 * 本文中に含まれるURLを書き換える（クーポン用）
	 * @param enqNo
	 * @param str
	 * @return
	 */
	public String reWriteUrlCoupon(final Integer enqNo, String str) {

		//HTML本文のURL変更
		String mgtRegex = ".*company/[0-9]+/enqct/[0-9]+/enqhtmlimg.*";
		if (str.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.CT_FOLDER_NAME + "/[0-9]+/" + HmConst.ENQ_HTML_IMG_FOLDER_NAME;
    		String destStr = HmConst.ENQ_FOLDER_NAME + "/" + enqNo + "/" + HmConst.ENQ_COUPON_FOLDER_NAME;
    		return str.replaceAll(srcStr, destStr);
		} else {
			return str;
		}
	}

	/**
	 * 回答の有無
	 *
	 * @param enqNo
	 * @return
	 */
	public boolean isReplyEnq(final Integer companyCd, final Integer enqNo) {

		if (replyEnqueteDao.getReplyCount(companyCd, enqNo) > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {

		return this.sendEnqTmpKokyakuDao.selectCountBySessionId(sessionId);
    }

	/**
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<SendEnqTmpKokyakuDto> selTmpIndividualBySessionId(String sessionId, int dispCntFrom, int dispCnt) {

		return this.sendEnqTmpKokyakuDao.selectBySessionId(sessionId, dispCntFrom, dispCnt);
    }

	/**
	 * テンポラリ配信リストから1件削除
	 *
	 * @param sessionId
	 * @return
	 */
    public SendEnqTmpKokyakuDto delTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd) {
    	SendEnqTmpKokyakuDto dto = this.selTmpIndividualByKokyakuCd(sessionId, kokyakuCd);
		this.sendEnqTmpKokyakuDao.delete(dto);
		return dto;
    }

	/**
	 * テンポラリ配信リストから1件取得
	 *
	 * @param sessionId
	 * @return
	 */
    public SendEnqTmpKokyakuDto selTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd) {

		return this.sendEnqTmpKokyakuDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd);
    }

	/**
	 * テンポラリ配信リストの削除
	 *
	 * @param sessionId
	 * @return
	 */
    public void delTmpIndividualBySessionId(String sessionId) {

		this.sendEnqTmpKokyakuDao.deleteBySessionId(sessionId);
    }

	/**
	 * メール個別指定配信顧客件数
	 * @return
	 */
	public int selSenqIndividualKokyakuCnt(final Integer companyCd, final Integer enqNo, final boolean maddNullExceptFlg, final String schEnqFlg){

		return this.kokyakuDao.selSenqIndividualKokyakuCnt(companyCd, enqNo, maddNullExceptFlg, schEnqFlg);
	}

}
