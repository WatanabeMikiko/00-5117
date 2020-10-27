/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailRejectionKokyakuDao;
import jp.co.groony.hm.dao.MgBakIndividualDao;
import jp.co.groony.hm.dao.MgExceptionDao;
import jp.co.groony.hm.dao.MgGroupCustomerCondDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgGroupCustomerCondDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * メルマガ管理－メルマガ編集　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00403Logic extends Hmma004Logic {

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
	 * テンポラリ配信リスト
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * テンポラリ配信リストバックアップ
	 */
	public MgBakIndividualDao mgBakIndividualDao;

	/**
	 * 解除済み
	 */
	public MailRejectionKokyakuDao mailRejectionKokyakuDao;


	/**
	 * メルマガ更新
	 * @param  ページクラス
	 * @return メルマガTBLの登録件数
	 */
	public int doUpdate(final Hmma00403Page page)
	throws SRuntimeException{

		int cnt = 0;	//更新結果件数

		//画面のメルマガ情報をテーブルDTOにセット
		final MailMagazineDto mgDto = setTableDto(page);

		//メルマガ情報更新
		try{
			cnt = this.mailMagazineDao.update(mgDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}


		if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(page.mgTargetKbn)){

			//個別指定配信顧客を削除
			this.mgIndividualDao.deleteByMgNo(page.getHansokuUserDto().getCompanyCd(), mgDto.getMgNo());

			//個別指定配信顧客の登録
			this.mgIndividualDao.insertMgIndividualByTmp(mgDto.getMgNo(), page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), page.request.getRequestedSessionId());

			//配信先リストに含まれている顧客を解除リストから削除する
			mailRejectionKokyakuDao.deleteByMgIndividual(page.getHansokuUserDto().getCompanyCd(), mgDto.getMgNo());

		}

		//配信顧客条件を削除
		mgGroupCustomerCondDao.deleteByMgNo(page.getHansokuUserDto().getCompanyCd(), page.mgDtoForUpdItems.get(0).getMgNo());
		//配信顧客条件を登録
		MgGroupCustomerCondDto mgcDto;
    	//顧客区分（個人）
		if (page.smgPersonal) {
			mgcDto = new MgGroupCustomerCondDto();
			mgcDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
    			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
    			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
    			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
    			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
			mgcDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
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
	private MailMagazineDto setTableDto(final Hmma00403Page page){

		MailMagazineDto mailMagazineDto = new MailMagazineDto();

		mailMagazineDto.setMgNo(page.mgDtoForUpdItems.get(0).getMgNo());
		mailMagazineDto.setCompanyCd(page.mgDtoForUpdItems.get(0).getCompanyCd());
		mailMagazineDto.setMgName(page.mgName);
		//mailMagazineDto.setMgFromMadd(page.mgFromMadd);
		//mailMagazineDto.setMgFromName(page.mgFromName);
		mailMagazineDto.setMgPcwebUrl(page.mgPcwebUrl);
		mailMagazineDto.setMgMbwebUrl(page.mgMbwebUrl);
		mailMagazineDto.setMgTargetKbn(page.mgTargetKbn);
		mailMagazineDto.setMgTargetKokbn(page.mgTargetKokbn);
		mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
		/*
		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
		}else if(HmConst.MG_TARGETKBN_FORMREGIST.equals(page.mgTargetKbn)){
			mailMagazineDto.setMgTargetTadd(page.mgTargetTadd);
			if(page.readerSetupFlg){
				mailMagazineDto.setMgRdSetupSts(HmConst.MG_SETUP_STATUS_INIT);
			}
		}
		*/
		mailMagazineDto.setMgTargetSex(page.mgTargetSex);
		//mailMagazineDto.setMgTargetArea(page.mgTargetArea);
		//mailMagazineDto.setMgTargetJob(page.mgTargetJob);
		//mailMagazineDto.setMgTargetGene(page.mgTargetGene);
		//mailMagazineDto.setMgKyaKanriGrpCd(page.kyaKanriGrpCd);

		mailMagazineDto.setMgTargetKeywordAndOr(page.schAndor);
		mailMagazineDto.setMgTargetKeyword(page.schKyaKeyWord);

		mailMagazineDto.setMgNote(page.mgNote);
		mailMagazineDto.setMgAllSendCnt(page.mgDtoForUpdItems.get(0).getMgAllSendCnt());
		mailMagazineDto.setMgDelflg(page.mgDelflg);
		mailMagazineDto.setSysInfo(
				page.mgDtoForUpdItems.get(0).getRegUser(), page.mgDtoForUpdItems.get(0).getRegDate(), page.getHansokuUserDto().getHaUserId(), page.mgDtoForUpdItems.get(0).getTimestamp());

		/*2009/04/07 ikemoto 構成変更で追加*/
		mailMagazineDto.setMgSubscribeFlg(page.mgSubscribeFlg);
		mailMagazineDto.setMgSendGrp(true);

		//購読フォームのデータも保持
		//MailMagazineDto mgFormDto = this.mailMagazineDao.selectById(page.mgDtoForUpd.getMgNo());

        //設置タイプ
		mailMagazineDto.setMgHtmltype(page.mgDtoForUpdItems.get(0).getMgHtmltype());
        //メールアドレス
        mailMagazineDto.setMgIMailaddress(page.mgDtoForUpdItems.get(0).isMgIMailaddress());
        //名前
        mailMagazineDto.setMgIName(page.mgDtoForUpdItems.get(0).isMgIName());
        //電話番号
        mailMagazineDto.setMgITel(page.mgDtoForUpdItems.get(0).isMgITel());
        //携帯電話
        mailMagazineDto.setMgICell_tel(page.mgDtoForUpdItems.get(0).isMgICell_tel());
        //生年月日
        mailMagazineDto.setMgIBirthday(page.mgDtoForUpdItems.get(0).isMgIBirthday());
        //性別
        mailMagazineDto.setMgISex(page.mgDtoForUpdItems.get(0).isMgISex());
        //都道府県
        mailMagazineDto.setMgIAddCd(page.mgDtoForUpdItems.get(0).isMgIAddCd());
        //住所１
        mailMagazineDto.setMgIAdd1(page.mgDtoForUpdItems.get(0).isMgIAdd1());
        //住所２
        mailMagazineDto.setMgIAdd2(page.mgDtoForUpdItems.get(0).isMgIAdd2());
        //住所３
        mailMagazineDto.setMgIAdd3(page.mgDtoForUpdItems.get(0).isMgIAdd3());
        //職業
        mailMagazineDto.setMgIJob(page.mgDtoForUpdItems.get(0).isMgIJob());
        //備考
        mailMagazineDto.setMgINote(page.mgDtoForUpdItems.get(0).isMgINote());
        //リンクテキスト
        mailMagazineDto.setMgLinkText(page.mgDtoForUpdItems.get(0).getMgLinkText());
        //背景色
        mailMagazineDto.setMgBackGroundColor(page.mgDtoForUpdItems.get(0).getMgBackGroundColor());
        //文字色
        mailMagazineDto.setMgCharColor(page.mgDtoForUpdItems.get(0).getMgCharColor());
        //ボーダー色
        mailMagazineDto.setMgBoderColor(page.mgDtoForUpdItems.get(0).getMgBoderColor());
        //空メール登録用リンクテキスト
        mailMagazineDto.setMgEmpRegLinkText(page.mgDtoForUpdItems.get(0).getMgEmpRegLinkText());
        //空メール解除用リンクテキスト
        mailMagazineDto.setMgEmpQuiLinkText(page.mgDtoForUpdItems.get(0).getMgEmpQuiLinkText());

        //クーポン
        //クーポン適応
        mailMagazineDto.setMgCouponUse(page.mgDtoForUpdItems.get(0).isMgCouponUse());
        //既存顧客クーポン送信なし
        mailMagazineDto.setMgCostmCouponSend(page.mgDtoForUpdItems.get(0).isMgCostmCouponSend());
        //クーポン利用無期限
        mailMagazineDto.setMgCouponNoLimit(page.mgDtoForUpdItems.get(0).isMgCouponNoLimit());
        //クーポン利用期間（from)
        mailMagazineDto.setMgCouponLimitDateFrom(page.mgDtoForUpdItems.get(0).getMgCouponLimitDateFrom());
        //クーポン利用期間（to)
        mailMagazineDto.setMgCouponLimitDateTo(page.mgDtoForUpdItems.get(0).getMgCouponLimitDateTo());
        //クーポンHTML
		mailMagazineDto.setMgCouponHtml(page.mgDtoForUpdItems.get(0).getMgCouponHtml());

		return mailMagazineDto;
	}

	/**
	 * メルマガ配信除外顧客検索
	 * @param Integer addDspSize[任意] : 住所カットサイズ（指定しない場合はNULL）
	 * @return
	 */
	public List<KokyakuDto> selMgExceptKokyaku(final Integer companyCd, final Integer mgNo, final String schKyaMailAddress, final String schKyaName, final Integer addDspSize){

		Integer dispCnt = this.hmCommonLogic.getIntegerParam(companyCd, null, "mg.except.kokyaku.limit");

		int paddDspSize = 0;
		if(null == addDspSize){
			paddDspSize = 10000;
		}else{
			paddDspSize = addDspSize.intValue();
		}
		//検索キーの設定
		return this.kokyakuDao.selPageMgExceptKokyaku(companyCd, mgNo, schKyaMailAddress, schKyaName, paddDspSize, HmConst.SORT_MAIL_ADDRESS_ASC, 0, dispCnt);
	}

	/**
	 * 配信リストからテンポラリ配信リストを登録
	 * @param mgNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 */
	public void regMgTmpIndividual(int mgNo, int  companyCd, String userId, String sessionId) {
		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
		this.mgBakIndividualDao.deleteBySessionId(sessionId);
		this.mgTmpIndividualDao.insertMgTmpIndividualByReal(mgNo, companyCd, userId, sessionId);
	}

}
