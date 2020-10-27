/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MemberRankDao;
import jp.co.groony.hm.dao.MgBakIndividualDao;
import jp.co.groony.hm.dao.MgGroupCustomerCondDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.MgGroupCustomerCondDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * メルマガ管理－メルマガ個別指定顧客設定ウインドウ（インライン） ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00451IfLogic extends Hmma004Logic {

	/**
	 * メルマガ配信顧客条件TBL DAO
	 */
	public MgGroupCustomerCondDao mgGroupCustomerCondDao;

	/**
	 * メルマガTBL DAO
	 */
	public MailMagazineDao mailMagazineDao;

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * テンポラリ配信リストバックアップのDAO
	 */
	public MgBakIndividualDao mgBakIndividualDao;

	/**
	 * 会員ランクマスタDao
	 */
	public MemberRankDao memberRankDao;

	/**
	 * 顧客検索
	 * @return
	 */
	public List<KokyakuDto> selKokyakuPage(final Integer companyCd, final Hmma00451IfPage page, int dispCntFrom, int dispCnt ) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectByMgTmpIndividual(skey, page.request.getRequestedSessionId(), dispCntFrom, dispCnt );

	}

	/**
	 * 顧客検索件数
	 * @return
	 */
	public int selCountKokyakuPage(final Integer companyCd, final Hmma00451IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectCountByMgTmpIndividual(skey, page.request.getRequestedSessionId());

	}

	/**
	 * 検索条件のセット
	 *
	 * @param companyCd
	 * @param page
	 * @return
	 */
	private KokyakuSKey setSKeyParam(final Integer companyCd, final Hmma00451IfPage page) {

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchCompanyCd(companyCd);
		skey.setMaddNullExceptFlg(true);

		//顧客区分
		List<String> list = new ArrayList<String>();
		if (page.smgPersonal) {
			list.add(HmConst.KYA_KBN_KOJIN);
		}
		if (page.smgCompany) {
			list.add(HmConst.KYA_KBN_KIGYO);
		}
		if (list.size() > 0) {
			skey.setSchKyaKbnMultiple((String[])list.toArray(new String[0]));
		}
		//性別
		list = new ArrayList<String>();
		if (page.smgMan) {
			list.add(HmConst.SEX_MAN);
		}
		if (page.smgWoman) {
			list.add(HmConst.SEX_WOMAN);
		}
		if (list.size() > 0) {
			skey.setSchKyaSexMultiple((String[])list.toArray(new String[0]));
		}
		//都道府県
		if (page.mgTargetArea != null && page.mgTargetArea.length > 0 && !"0".equals(page.mgTargetArea[0])) {
			skey.setSchKyaAddCdMultiple( page.mgTargetArea );
		}
		//職業
		if (page.mgTargetJob != null && page.mgTargetJob.length > 0 && !"0".equals(page.mgTargetJob[0])) {
			skey.setSchKyaSyokugyoCdMultiple( page.mgTargetJob );
		}
		//年代
		if (page.mgTargetGene != null && page.mgTargetGene.length > 0 && !"0".equals(page.mgTargetGene[0])) {
			skey.setSchKyaNendaiMultiple( page.mgTargetGene );
		}
		//メール種別
		list = new ArrayList<String>();
		if (page.smgPc) {
			list.add(HmConst.MAK_KBN_PC);
		}
		if (page.smgMobile) {
			list.add(HmConst.MAK_KBN_MB);
		}
		if (list.size() > 0) {
			skey.setSchMakKbnMultiple((String[])list.toArray(new String[0]));
		}
		//顧客グループ
		if (page.kyaKanriGrpCd != null && page.kyaKanriGrpCd.length > 0 && page.kyaKanriGrpCd[0] != 0) {
			skey.setSchKyaGrpCdMultiple(page.kyaKanriGrpCd);
		}

		skey.setSchMgFlg(null);

		//顧客名
		String kyaName = page.schKyaName;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		skey.setSchKyaName(kyaName);

		// 限定検索設定
		skey.setLimitedDisplayKokyaku1(page.isLimitedDisplayKokyaku1);

		// ログインユーザーＩＤ
		skey.setHansokuUserId(page.getHansokuUserDto().getHaUserId());


		//メールアドレス
		if (page.schKyaMailAddress != null) {
			skey.setSchKyaMailAddress(page.schKyaMailAddress);
		}

		//郵便番号
		if (page.schKyaPostNo1 != null) {
			skey.setSchKyaPostNo1(page.schKyaPostNo1);
		}

		//住所
		if (page.schKyaAddress != null) {
			skey.setSchKyaAddress(page.schKyaAddress);
		}

		//備考
		if (page.schKyaBikou != null) {
			skey.setSchKyaBikou(page.schKyaBikou);
		}

		//会員ランク
		if (page.customizeMemberRankFlg) {
			skey.setMemberRankEnableFlg(true);

			//会員ランク名
			if (page.schMemberRankCd != null) {
				//会員ランク未設定
				if (HmConst.MEMBER_RANK_UNSET_CODE.equals(page.schMemberRankCd.toString())) {

					skey.setMemberRankCd(null);
					skey.setMemberRankUnsetFlg(true);
				} else {
					skey.setMemberRankCd(page.schMemberRankCd);
					skey.setMemberRankUnsetFlg(false);
				}
			}

			//会員ランク 期限切れ間近
			if (page.schMemberRankLimitFlg) {

				//会員ランクごとに設定した日付で絞込み
				if ("1".equals(page.schMemberRankLimitNoticeKbn)) {

					skey.setMemberRankNoticeFlg(true);
					skey.setMemberRankLimitOverDay(null);

				//日後に期限切れ
				} else if ("2".equals(page.schMemberRankLimitNoticeKbn)) {

					if (page.schMemberRankLimitOverDay == null) {
						throw new SRuntimeException("Eapp117v");
					}

					skey.setMemberRankNoticeFlg(false);
					skey.setMemberRankLimitOverDay(page.schMemberRankLimitOverDay);
				}
			}

		} else {
			skey.setMemberRankEnableFlg(false);
		}

		return skey;
	}

	/**
	 * 顧客一覧を全て配信リストに追加
	 * @return
	 */
	public void addAllTmpIndividual(final Integer companyCd, final Hmma00451IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		this.kokyakuDao.insertTmpMgIndividualByKokyaku(skey, page.request.getRequestedSessionId(), page.getHansokuUserDto().getHaUserId() );

	}

	/**
	 * テンポラリ配信リストにいるかチェック
	 * @return true : いる
	 */
	public boolean isExistTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd){

		if (null != this.mgTmpIndividualDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * テンポラリ配信リストに登録
	 * @return true : いる
	 */
	public void regTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd, final String userId){

		MgTmpIndividualDto dto = new MgTmpIndividualDto();
		dto.setSessionId(sessionId);
		dto.setKokyakuCd(kokyakuCd);
		dto.setSysInfo(userId, GrDate.getSysTimestamp(), userId, GrDate.getSysTimestamp());
		this.mgTmpIndividualDao.insert(dto);
	}

	/**
	 * 配信顧客絞り込み条件の取得
	 * @return true : いる
	 */
	public void setmg_group_customer_cond(Hmma00451IfPage page){

		List<MgGroupCustomerCondDto> list = this.mgGroupCustomerCondDao.selectByMgNo(page.companyCd, page.mgNo);

		//年代
       	List<String> selectedMgTargetGene = new ArrayList<String>();
		//都道府県
       	List<String> selectedMgTargetArea = new ArrayList<String>();
		//職業
       	List<String> selectedMgTargetJob = new ArrayList<String>();
		//顧客グループ
       	List<String> selectedKyaKanriGrpCd = new ArrayList<String>();

        for(MgGroupCustomerCondDto cDto : (List<MgGroupCustomerCondDto>) list){

        	//顧客区分（個人）
            if (HmConst.HCD_KOKYAKU_KBN.equals(cDto.getMgcCondKbn()) && HmConst.KYA_KBN_KOJIN.equals(cDto.getMgcItemCd())) {
            	page.smgPersonal = true;
            	continue;
    		}
        	//顧客区分（企業）
            if (HmConst.HCD_KOKYAKU_KBN.equals(cDto.getMgcCondKbn()) && HmConst.KYA_KBN_KIGYO.equals(cDto.getMgcItemCd())) {
            	page.smgCompany = true;
            	continue;
    		}
        	//性別（男）
            if (HmConst.HCD_SEX_CD.equals(cDto.getMgcCondKbn()) && HmConst.SEX_MAN.equals(cDto.getMgcItemCd())) {
            	page.smgMan = true;
            	continue;
    		}
        	//性別（女）
            if (HmConst.HCD_SEX_CD.equals(cDto.getMgcCondKbn()) && HmConst.SEX_WOMAN.equals(cDto.getMgcItemCd())) {
            	page.smgWoman = true;
            	continue;
    		}
    		//年代
            if (HmConst.HCD_GENERATION_KBN.equals(cDto.getMgcCondKbn())) {
            	selectedMgTargetGene.add(cDto.getMgcItemCd());
            	continue;
    		}
    		//都道府県
            if (HmConst.HCD_AREA_CD.equals(cDto.getMgcCondKbn())) {
            	selectedMgTargetArea.add(cDto.getMgcItemCd());
            	continue;
    		}
    		//職業
            if (HmConst.HCD_JOB_CD.equals(cDto.getMgcCondKbn())) {
            	selectedMgTargetJob.add(cDto.getMgcItemCd());
            	continue;
    		}
    		//顧客グループ
            if (HmConst.MG_CUSTOMER_KOKYAKU_GROUP.equals(cDto.getMgcCondKbn())) {
            	selectedKyaKanriGrpCd.add(cDto.getMgcItemCd());
            	continue;
    		}
        	//メール種別（PC）
            if (HmConst.HCD_MG_TARGET_ADDRESS_KBN.equals(cDto.getMgcCondKbn()) && HmConst.MAK_KBN_PC.equals(cDto.getMgcItemCd())) {
            	page.smgPc = true;
            	continue;
    		}
        	//メール種別（携帯）
            if (HmConst.HCD_MG_TARGET_ADDRESS_KBN.equals(cDto.getMgcCondKbn()) && HmConst.MAK_KBN_MB.equals(cDto.getMgcItemCd())) {
            	page.smgMobile = true;
            	continue;
    		}
        }

		//年代
        if (selectedMgTargetGene.size() > 0) {
        	page.mgTargetGene = (String[])selectedMgTargetGene.toArray(new String[selectedMgTargetGene.size()]);
        }
		//都道府県
        if (selectedMgTargetArea.size() > 0) {
        	page.mgTargetArea = (String[])selectedMgTargetArea.toArray(new String[selectedMgTargetArea.size()]);
        }
		//職業
        if (selectedMgTargetJob.size() > 0) {
        	page.mgTargetJob = (String[])selectedMgTargetJob.toArray(new String[selectedMgTargetJob.size()]);
        }
		//顧客グループ
        if (selectedKyaKanriGrpCd.size() > 0) {
            page.kyaKanriGrpCd = new Integer[selectedKyaKanriGrpCd.size()];
        	for (int i = 0; i < selectedKyaKanriGrpCd.size(); i++) {
        		page.kyaKanriGrpCd[i] = new Integer((String)selectedKyaKanriGrpCd.get(i));
        	}
        }

        MailMagazineDto mailMagazineDto = this.mailMagazineDao.selectById(page.companyCd, page.mgNo);
	}

	/**
	 * テンポラリ配信リストのバックアップ
	 * @param sessionId
	 */
	public void regBakIndividual(String sessionId) {

		this.mgBakIndividualDao.deleteBySessionId(sessionId);
		this.mgBakIndividualDao.insertMgBakIndividualByTmp(sessionId);

	}

	/**
	 * バックアップ配信リストの削除
	 * @param sessionId
	 */
	public void delBakIndividual(String sessionId) {

		this.mgBakIndividualDao.deleteBySessionId(sessionId);

	}

	/**
	 * バックアップからテンポラリ配信リストへ戻す
	 * @param sessionId
	 */
	public void restrTmpIndividual(String sessionId) {

		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
		this.mgTmpIndividualDao.insertMgTmpIndividualByBak(sessionId);
		this.mgBakIndividualDao.deleteBySessionId(sessionId);

	}

	/**
	 * 会員ランクリスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMemberRankDtoList(final Integer companyCd) {

		List<MemberRankDto> memberRankDtoList = this.memberRankDao.selectByCompanyCd(companyCd);
		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();

		for (MemberRankDto memberRankDto : memberRankDtoList) {
			formListDtoList.add(new FormListDto(memberRankDto.getMemberRankName(), memberRankDto.getMemberRankCd().toString()));
		}

		return formListDtoList;
	}
}
