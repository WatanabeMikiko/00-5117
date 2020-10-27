/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgGroupCustomerCondDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgGroupCustomerCondDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;




/**
 * メルマガ管理－メルマガ詳細　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00409Logic extends Hmma004Logic {

	/**
	 * 配信除外顧客TBL DAO
	 */
	public MgExceptionDao mgExceptionDao;
	/**
	 * 個別指定配信顧客TBL DAO
	 */
	public MgIndividualDao mgIndividualDao;
	/**
	 * メルマガ配信顧客条件TBL DAO
	 */
	public MgGroupCustomerCondDao mgGroupCustomerCondDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 登録メルマガ番号
	 */
	public Integer currentMgNo;

	/**
	 * メルマガ新規登録
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public int doInsert(final Hmma00409Page page)
	throws SRuntimeException{

		int cnt = 0;	//登録結果件数

		//画面のメルマガ情報をテーブルDTOにセット
		final MailMagazineDto dto = setTableDto(page);

		//メルマガ情報登録
		cnt = this.mailMagazineDao.insert(dto);
		//メルマガ番号取得
		this.currentMgNo = this.mailMagazineDao.getCurrvalMgNoSeq();

		//個別指定配信顧客の登録
		this.mgIndividualDao.insertMgIndividualByTmp(currentMgNo, page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());

		//配信顧客条件を登録
		MgGroupCustomerCondDto mgcDto;
    	//顧客区分（個人）
		if (page.smgPersonal) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_KOKYAKU_KBN);
			mgcDto.setMgcItemCd(HmConst.KYA_KBN_KOJIN);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);
		}
    	//顧客区分（企業）
    	if (page.smgCompany) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_KOKYAKU_KBN);
			mgcDto.setMgcItemCd(HmConst.KYA_KBN_KIGYO);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);
    	}
    	//性別（男）
    	if (page.smgMan) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_SEX_CD);
			mgcDto.setMgcItemCd(HmConst.SEX_MAN);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);
    	}
    	//性別（女）
    	if (page.smgWoman) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_SEX_CD);
			mgcDto.setMgcItemCd(HmConst.SEX_WOMAN);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);
    	}
		//年代
    	if (page.mgTargetGene != null) {
    		for (int i = 0; i < page.mgTargetGene.length; i++) {
    			mgcDto = new MgGroupCustomerCondDto();
    			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    			mgcDto.setMgNo(this.currentMgNo);
				mgcDto.setMgcCondKbn(HmConst.HCD_GENERATION_KBN);
				mgcDto.setMgcItemCd(page.mgTargetGene[i]);
				mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				mgcDto.setRegDate(GrDate.getSysTimestamp());
				mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    			this.mgGroupCustomerCondDao.insert(mgcDto);
    		}
    	}
		//都道府県
    	if (page.mgTargetArea != null) {
    		for (int i = 0; i < page.mgTargetArea.length; i++) {
    			mgcDto = new MgGroupCustomerCondDto();
    			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    			mgcDto.setMgNo(this.currentMgNo);
				mgcDto.setMgcCondKbn(HmConst.HCD_AREA_CD);
				mgcDto.setMgcItemCd(page.mgTargetArea[i]);
				mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				mgcDto.setRegDate(GrDate.getSysTimestamp());
				mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    			this.mgGroupCustomerCondDao.insert(mgcDto);
    		}
    	}
		//職業
    	if (page.mgTargetJob != null) {
    		for (int i = 0; i < page.mgTargetJob.length; i++) {
    			mgcDto = new MgGroupCustomerCondDto();
    			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    			mgcDto.setMgNo(this.currentMgNo);
				mgcDto.setMgcCondKbn(HmConst.HCD_JOB_CD);
				mgcDto.setMgcItemCd(page.mgTargetJob[i]);
				mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				mgcDto.setRegDate(GrDate.getSysTimestamp());
				mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    			this.mgGroupCustomerCondDao.insert(mgcDto);
    		}
    	}
		//顧客グループ
    	if (page.kyaKanriGrpCd != null) {
    		for (int i = 0; i < page.kyaKanriGrpCd.length; i++) {
    			mgcDto = new MgGroupCustomerCondDto();
    			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    			mgcDto.setMgNo(this.currentMgNo);
				mgcDto.setMgcCondKbn(HmConst.MG_CUSTOMER_KOKYAKU_GROUP);
				mgcDto.setMgcItemCd(page.kyaKanriGrpCd[i].toString());
				mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				mgcDto.setRegDate(GrDate.getSysTimestamp());
				mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    			this.mgGroupCustomerCondDao.insert(mgcDto);
    		}
    	}
    	//メール種別（PC）
    	if (page.smgPc) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_MG_TARGET_ADDRESS_KBN);
			mgcDto.setMgcItemCd(HmConst.MAK_KBN_PC);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);
    	}
    	//メール種別（携帯）
    	if (page.smgMobile) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(this.currentMgNo);
			mgcDto.setMgcCondKbn(HmConst.HCD_MG_TARGET_ADDRESS_KBN);
			mgcDto.setMgcItemCd(HmConst.MAK_KBN_MB);
			mgcDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			mgcDto.setRegDate(GrDate.getSysTimestamp());
			mgcDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			this.mgGroupCustomerCondDao.insert(mgcDto);

    	}

		return cnt;
	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private MailMagazineDto setTableDto(final Hmma00409Page page){

		MailMagazineDto mailMagazineDto = new MailMagazineDto();

		mailMagazineDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		mailMagazineDto.setMgName(page.mgName);
		//mailMagazineDto.setMgFromMadd(page.mgFromMadd);
		//mailMagazineDto.setMgFromName(page.mgFromName);
		mailMagazineDto.setMgPcwebUrl(page.mgPcwebUrl);
		mailMagazineDto.setMgMbwebUrl(page.mgMbwebUrl);
		mailMagazineDto.setMgTargetKbn(page.mgTargetKbn);

		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)){
			//2010/11/04 ikemoto 顧客絞り込み配信は無くなったので削除
			/*
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			mailMagazineDto.setMgTargetKokbn(page.mgTargetKokbn);
			mailMagazineDto.setMgTargetSex(page.mgTargetSex);
			mailMagazineDto.setMgTargetArea(page.mgTargetArea);
			mailMagazineDto.setMgTargetJob(page.mgTargetJob);
			mailMagazineDto.setMgTargetGene(page.mgTargetGene);
			mailMagazineDto.setMgKyaKanriGrpCd(page.kyaKanriGrpCd);

			mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
			mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);
			*/
		}else if(HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			if(page.readerSetupFlg){
				mailMagazineDto.setMgRdSetupSts(HmConst.MG_SETUP_STATUS_INIT);
			}
		}
		mailMagazineDto.setMgNote(page.mgNote);
		mailMagazineDto.setMgAllSendCnt(new Integer(0));
		mailMagazineDto.setMgDelflg(false);
		mailMagazineDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		/*2009/04/07 ikemoto 構成変更で追加*/
		//mailMagazineDto.setMgSubscribeFlg(page.mgSubscribeFlg);
		//2010/01/25 ikemoto 常に購読登録者にも送信するように変更
		mailMagazineDto.setMgSubscribeFlg(true);
		mailMagazineDto.setMgSendGrp(true);

		//キーワードandor
		mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
		//キーワード
		mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);

		return mailMagazineDto;
	}

	/**
	 * @return currentMgNo
	 */
	public Integer getCurrentMgNo() {
		return currentMgNo;
	}


}
