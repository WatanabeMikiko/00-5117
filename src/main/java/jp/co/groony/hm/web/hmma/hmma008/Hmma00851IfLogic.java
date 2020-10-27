/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.MemberRankDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.LetterTmpIndividualDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * メルマガ個別指定顧客設定ウインドウ（インライン） ロジッククラス
 * @author T.Anzawa
 *
 */
public class Hmma00851IfLogic extends Hmma008Logic {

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
	 * 店舗グループDAO
	 */
	public transient TenpoGroupDao tenpoGroupDao;

	/**
	 * 会員ランクマスタDao
	 */
	public MemberRankDao memberRankDao;

	/**
	 * テンポラリ配信リストの件数取得
	 *
	 * @param sessionId
	 * @return
	 */
    public int selCntTmpIndividualBySessionId(String sessionId) {

		return this.letterTmpIndividualDao.selectCountBySessionId(sessionId);
    }

	/**
	 * 顧客検索
	 * @return
	 */
	public List<KokyakuDto> selKokyakuPage(final Integer companyCd, final Hmma00851IfPage page, int dispCntFrom, int dispCnt ) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectByLetterTmpIndividual(skey, page.request.getRequestedSessionId(), dispCntFrom, dispCnt );

	}

	/**
	 * 顧客検索件数
	 * @return
	 */
	public int selCountKokyakuPage(final Integer companyCd, final Hmma00851IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectCountByLetterTmpIndividual(skey, page.request.getRequestedSessionId());

	}

	/**
	 * 検索条件のセット
	 *
	 * @param companyCd
	 * @param page
	 * @return
	 */
	private KokyakuSKey setSKeyParam(final Integer companyCd, final Hmma00851IfPage page) {

		//検索キーの設定
		KokyakuSKey skey = new KokyakuSKey();
		skey.setSchCompanyCd(companyCd);
		skey.setMaddNullExceptFlg(true);

		//顧客区分
		List<String> list = new ArrayList<String>();
		if (page.senqPersonal) {
			list.add(HmConst.KYA_KBN_KOJIN);
		}
		if (page.senqCompany) {
			list.add(HmConst.KYA_KBN_KIGYO);
		}
		if (list.size() > 0) {
			skey.setSchKyaKbnMultiple((String[])list.toArray(new String[0]));
		}
		//性別
		list = new ArrayList<String>();
		if (page.senqMan) {
			list.add(HmConst.SEX_MAN);
		}
		if (page.senqWoman) {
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
		if (page.senqPc) {
			list.add(HmConst.MAK_KBN_PC);
		}
		if (page.senqMobile) {
			list.add(HmConst.MAK_KBN_MB);
		}
		if (list.size() > 0) {
			skey.setSchMakKbnMultiple((String[])list.toArray(new String[0]));
		}
		//顧客グループ
		if (page.kyaKanriGrpCd != null && page.kyaKanriGrpCd.length > 0 && page.kyaKanriGrpCd[0] != 0) {
			skey.setSchKyaGrpCdMultiple(page.kyaKanriGrpCd);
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

		// ログインユーザーＩＤ
		skey.setHansokuUserId(page.getHansokuUserDto().getHaUserId());
		// 限定検索設定
		skey.setLimitedDisplayKokyaku1(page.isLimitedDisplayKokyaku1() & page.affiliationNotAllOffice);

		skey.setSchMgFlg(null);

		skey.setKyaDmFlg(true);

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
	 * テンポラリ配信リストの取得
	 *
	 * @param sessionId
	 * @return
	 */
    public List<LetterTmpIndividualDto> selTmpIndividualBySessionId(String sessionId, int dispCntFrom, int dispCnt) {

		return this.letterTmpIndividualDao.selectBySessionId(sessionId, dispCntFrom, dispCnt);
    }

	/**
	 * テンポラリ配信リストから1件削除
	 *
	 * @param sessionId
	 * @return
	 */
    public LetterTmpIndividualDto delTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd, String userId) {
    	LetterTmpIndividualDto dto = this.selTmpIndividualByKokyakuCd(sessionId, kokyakuCd);
		this.letterTmpIndividualDao.delete(dto);
		this.letterTmpIndividualDao.updatePackSelectionOrder(sessionId, userId);
		return dto;
    }

	/**
	 * テンポラリ配信リストから1件取得
	 *
	 * @param sessionId
	 * @return
	 */
    public LetterTmpIndividualDto selTmpIndividualByKokyakuCd(String sessionId, Integer kokyakuCd) {

		return this.letterTmpIndividualDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd);
    }

	/**
	 * テンポラリ配信リストにいるかチェック
	 * @return true : いる
	 */
	public boolean isExistTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd){

		if (null != this.letterTmpIndividualDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * テンポラリ配信リストに登録
	 */
	public void regTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd, final String userId){

		LetterTmpIndividualDto dto = new LetterTmpIndividualDto();
		dto.setSessionId(sessionId);
		dto.setKokyakuCd(kokyakuCd);
		dto.setSysInfo(userId, GrDate.getSysTimestamp(), userId, GrDate.getSysTimestamp());
		dto.setSelectionOrder(this.letterTmpIndividualDao.selectMaxSelectionOrderBySessionId(sessionId) + 1);
		this.letterTmpIndividualDao.insert(dto);
	}

	/**
	 * 顧客一覧を全て配信リストに追加
	 * @return
	 */
	public void addAllTmpIndividual(final Integer companyCd, final Hmma00851IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		this.kokyakuDao.insertTmpLetterIndividualByKokyaku(skey, page.request.getRequestedSessionId(), page.getHansokuUserDto().getHaUserId() );

	}

	/**
	 * 顧客担当リスト取得
	 */
	public List<FormListDto> getTantouList( Integer companyCd, String roleKbn, String haUserId, boolean isLimitedDisplayKokyaku1){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//販促ユーザ取得
		List<HansokuUserDto> haUserList = null;

		//[RINX] 顧客の参照範囲を店舗グループに限定
		if (isLimitedDisplayKokyaku1) {
			haUserList = this.hansokuUserDao.selectByCompanyCd2(companyCd, roleKbn, haUserId);
		} else {
			haUserList = this.hansokuUserDao.selectByCompanyCd(companyCd, roleKbn);
		}

		for(HansokuUserDto haUdto : (List<HansokuUserDto>) haUserList) {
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
	public List<FormListDto> getOfficeList(final Integer companyCd, String haUserId, boolean isLimitedDisplayKokyaku1){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<OfficeDto> officeDtoList = null;

		//[RINX] 顧客の参照範囲を店舗グループに限定
		if (isLimitedDisplayKokyaku1) {
			officeDtoList = this.officeDao.selectByUserId2(companyCd, haUserId);
		} else {
			officeDtoList = this.officeDao.selectByCoCd(companyCd);
		}

		for(OfficeDto officeDto : (List<OfficeDto>) officeDtoList) {
	        if (!GrStr.isBlank(officeDto.getOfNameShort())){
	        	final FormListDto fldto = new FormListDto(officeDto.getOfNameShort(), officeDto.getOfficeCd().toString());
		    	formList.add(fldto);
	        } else {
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
	 * 指定された販促ユーザーの所属店舗グループを取得する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @return 店舗グループ情報
	 */
	public TenpoGroupDto getUserTenpoGroup(Integer companyCd, String haUserId) {return this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);}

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
