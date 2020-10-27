/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.MemberRankDao;
import jp.co.groony.hm.dao.MgBakIndividualDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * LiveMembers設定
 * 顧客選択
 *
 * @author ikemoto
 *
 */
public class Hmma090M9Logic extends Hmma090Logic {

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * テンポラリ配信リストコピーのDAO
	 */
	public MgBakIndividualDao mgBakIndividualDao;

	/**
	 * 販売促進ユーザDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 店舗 DAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 商品 DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 会員ランクマスタDao
	 */
	public MemberRankDao memberRankDao;


	/**
	 * コピー登録
	 * @param sessionId
	 */
	public void insertCopy(String sessionId) {
		this.mgBakIndividualDao.deleteBySessionId(sessionId);
		this.mgBakIndividualDao.insertMgBakIndividualByTmp(sessionId);
	}

	/**
	 * コピー削除
	 * @param sessionId
	 */
	public void deleteCopy(String sessionId) {
		this.mgBakIndividualDao.deleteBySessionId(sessionId);
	}

	/**
	 * コピーから戻す
	 * @param sessionId
	 */
	public void undo(String sessionId) {
		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
		this.mgTmpIndividualDao.insertMgTmpIndividualByBak(sessionId);
	}

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {
    	return mgTmpIndividualDao.selectCountBySessionId(sessionId);
    }

	/**
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<MgTmpIndividualDto> selTmpIndividualBySessionId(String sessionId, int dispCntFrom, int dispCnt) {

		return this.mgTmpIndividualDao.selectBySessionId(sessionId, dispCntFrom, dispCnt);
    }

	/**
	 * 顧客検索
	 * @return
	 */
	public List<KokyakuDto> selKokyakuPage(final Integer companyCd, final Hmma090M9Page page, int dispCntFrom, int dispCnt ) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectLM_OshiraseByMgTmpIndividual(skey, page.request.getRequestedSessionId(), dispCntFrom, dispCnt );

	}

	/**
	 * 顧客検索件数
	 * @return
	 */
	public int selCountKokyakuPage(final Integer companyCd, final Hmma090M9Page page) throws IOException {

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
	private KokyakuSKey setSKeyParam(final Integer companyCd, final Hmma090M9Page page) {

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchCompanyCd(companyCd);
		//skey.setMaddNullExceptFlg(true);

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
		//読者グループ
		if (page.mgTargetNoPd != null && page.mgTargetNoPd.length > 0 && page.mgTargetNoPd[0] != 0) {
			skey.setMgNoSearchKeyMultiple(page.mgTargetNoPd);
		}

		// 誕生日月
		skey.setSchBirthdayMM(page.birthdayMMCond);
		// 新規客
		skey.setNewVisiterFlg( page.newVisiterFlg );
		// 売上期間
		skey.setSchSalesTermSta( page.schSalesTermSta );
		skey.setSchSalesTermEnd( page.schSalesTermEnd );
		// 売上合計
		skey.setSchSalesTotalSta( page.schSalesTotalSta );
		skey.setSchSalesTotalEnd( page.schSalesTotalEnd );
		// 最終来店日
		skey.setSchKyaLastPurchaseDateFrom( page.schKyaLastPurchaseDateFrom );
		skey.setSchKyaLastPurchaseDateTo( page.schKyaLastPurchaseDateTo );
		// 売上担当者
		skey.setSchSalesTantouCd( page.schSalesTantouCd );
		// 売上店舗
		skey.setSchOfficeCd( page.schOfficeCd );
		// 所属店舗(RAJA向け)
		String posCustomize = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.CUSTOMIZE_RAJA);
		if(posCustomize != null && posCustomize.equals(HmConst.HM_CUSTOMIZE_ON)){
			skey.setSchOfficeCd( null );
			skey.setSchOfficeMapCd( page.schOfficeCd );
		}
		// 購入商品
		skey.setSchGoodsId( page.schGoodsId );
		// 来店動機
		skey.setSchKyaDouki(page.schDoukiCd);
		// Live Members
		skey.setLiveMembersFlg(page.liveMembersFlg);

		// コースチケット検索
		if( GrStr.isBlank(page.schCourseTicketsLimit) && GrStr.isBlank(page.schCourseTicketsRemnantCount) ) {
			skey.setSchCourseTicketsFlg(false);
		} else {
			skey.setSchCourseTicketsFlg(true);
		}
		skey.setSchCourseTicketsMultiFlg(page.schCourseTicketsMultiFlg);
		if( !GrStr.isBlank( page.schCourseTicketsLimit ) ) {
			skey.setSchCourseTicketsLimit(Integer.valueOf(page.schCourseTicketsLimit) );
		} else {
			skey.setSchCourseTicketsLimit(null);
		}
		if( !GrStr.isBlank( page.schCourseTicketsRemnantCount ) ) {
			skey.setSchCourseTicketsRemnantCount(Integer.valueOf(page.schCourseTicketsRemnantCount) );
		} else {
			skey.setSchCourseTicketsRemnantCount(null);
		}

		// チャージチケット検索
		if( GrStr.isBlank( page.schChargeTicketsLimit ) ) {
			skey.setSchChargeTicketsFlg(false);
		} else {
			skey.setSchChargeTicketsFlg(true);
		}
		skey.setSchChargeTicketsMultiFlg(page.schChargeTicketsMultiFlg);
		if(!GrStr.isBlank( page.schChargeTicketsLimit ) ) {
			skey.setSchChargeTicketsLimit( Integer.valueOf(page.schChargeTicketsLimit) );
		} else {
			skey.setSchChargeTicketsLimit(null);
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
	public void addAllTmpIndividual(final Integer companyCd, final Hmma090M9Page page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		this.kokyakuDao.insertLM_OshiraseTmpMgIndividualByKokyaku(skey, page.request.getRequestedSessionId(), page.getHansokuUserDto().getHaUserId() );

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
	 */
	public void regTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd, final String userId){

		MgTmpIndividualDto dto = new MgTmpIndividualDto();
		dto.setSessionId(sessionId);
		dto.setKokyakuCd(kokyakuCd);
		dto.setSysInfo(userId, GrDate.getSysTimestamp(), userId, GrDate.getSysTimestamp());
		this.mgTmpIndividualDao.insert(dto);
	}

	/**
	 * 顧客担当リスト取得
	 */
	public List<FormListDto> getTantouList( Integer companyCd, String roleKbn){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//販促ユーザ取得
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByCompanyCd( companyCd, roleKbn);
		 for(HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis) {
				final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
	    		formList.add(fldto);
		 }

		return formList;

	}

	/**
	 * 店舗リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getOfficeList(final Integer companyCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//販促ユーザ取得
		List<OfficeDto> officeDtoList = this.officeDao.selectByCoCd( companyCd );
		 for(OfficeDto officeDto : (List<OfficeDto>) officeDtoList) {
	        	if (!GrStr.isBlank(officeDto.getOfNameShort())){
					final FormListDto fldto = new FormListDto(officeDto.getOfNameShort(), officeDto.getOfficeCd().toString());
		    		formList.add(fldto);
	        	}
	        	else{
					final FormListDto fldto = new FormListDto(officeDto.getOfName(), officeDto.getOfficeCd().toString());
		    		formList.add(fldto);
	        	}
		 }

		return formList;
	}

	/**
	 * 商品情報取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoods(final Integer companyCd, final String goodsId){

		return this.goodsDao.selectById2( companyCd, goodsId );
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
