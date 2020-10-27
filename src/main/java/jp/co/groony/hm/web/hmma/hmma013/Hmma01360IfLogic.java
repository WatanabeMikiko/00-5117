/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.SendEnqBakKokyakuDao;
import jp.co.groony.hm.dao.SendEnqControlDao;
import jp.co.groony.hm.dao.SendEnqTmpKokyakuDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SendEnqControlDto;
import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * メルマガ管理－メルマガ個別指定顧客設定ウインドウ（インライン） ロジック
 * @author T.Anzawa
 *
 */
public class Hmma01360IfLogic extends Hmma013Logic {

	/**
	 *
	 */
	public SendEnqControlDao sendEnqControlDao;

	/**
	 * テンポラリ配信リストのDAO
	 */
	public SendEnqTmpKokyakuDao sendEnqTmpKokyakuDao;

	/**
	 * テンポラリ配信リストバックアップのDAO
	 */
	public SendEnqBakKokyakuDao sendEnqBakKokyakuDao;

	/**
	 * 通知メール送信管理TBLに登録済みかチェック
	 */
	public boolean isAlreadySeqReg(final Integer companyCd, final Integer enqNo, final Integer kokyakuCd){

		SendEnqControlDto seqDto = this.sendEnqControlDao.selectById(companyCd, enqNo, kokyakuCd);
		if(null != seqDto){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 顧客検索
	 * @return
	 */
	public KokyakuDto selKokyaku(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * 顧客検索件数
	 * @return
	 */
	public int selCountKokyakuPage(final Integer companyCd, final Hmma01360IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectCountByEnqTmpIndividual(skey, page.request.getRequestedSessionId());

	}

	/**
	 * 検索条件のセット
	 *
	 * @param companyCd
	 * @param page
	 * @return
	 */
	private KokyakuSKey setSKeyParam(final Integer companyCd, final Hmma01360IfPage page) {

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
		if (page.senqTargetArea != null && page.senqTargetArea.length > 0 && !"0".equals(page.senqTargetArea[0])) {
			skey.setSchKyaAddCdMultiple( page.senqTargetArea );
		}
		//職業
		if (page.senqTargetJob != null && page.senqTargetJob.length > 0 && !"0".equals(page.senqTargetJob[0])) {
			skey.setSchKyaSyokugyoCdMultiple( page.senqTargetJob );
		}
		//年代
		if (page.senqTargetGene != null && page.senqTargetGene.length > 0 && !"0".equals(page.senqTargetGene[0])) {
			skey.setSchKyaNendaiMultiple( page.senqTargetGene );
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
		if (page.senqTargetKyaKanriGrp != null && page.senqTargetKyaKanriGrp.length > 0 && page.senqTargetKyaKanriGrp[0] != 0) {
			skey.setSchKyaGrpCdMultiple(page.senqTargetKyaKanriGrp);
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

		return skey;
	}

	/**
	 * 顧客検索
	 * @return
	 */
	public List<KokyakuDto> selKokyakuPage(final Integer companyCd, final Hmma01360IfPage page, int dispCntFrom, int dispCnt ) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		return this.kokyakuDao.selectByEnqTmpIndividual(skey, page.request.getRequestedSessionId(), dispCntFrom, dispCnt );

	}

	/**
	 * テンポラリ配信リストにいるかチェック
	 * @return true : いる
	 */
	public boolean isExistTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd){

		if (null != this.sendEnqTmpKokyakuDao.selectBySessionIdKokyakuNo(sessionId, kokyakuCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * テンポラリ配信リストに登録
	 */
	public void regTmpIndividualKokyaku(final String sessionId, final Integer kokyakuCd, final String userId){

		SendEnqTmpKokyakuDto dto = new SendEnqTmpKokyakuDto();
		dto.setSessionId(sessionId);
		dto.setKokyakuCd(kokyakuCd);
		dto.setSysInfo(userId, GrDate.getSysTimestamp(), userId, GrDate.getSysTimestamp());
		this.sendEnqTmpKokyakuDao.insert(dto);
	}

	/**
	 * 顧客一覧を全て配信リストに追加
	 * @return
	 */
	public void addAllTmpIndividual(final Integer companyCd, final Hmma01360IfPage page) throws IOException {

		KokyakuSKey skey = this.setSKeyParam(companyCd, page);

		this.kokyakuDao.insertTmpEnqIndividualByKokyaku(skey, page.request.getRequestedSessionId(), page.getHansokuUserDto().getHaUserId() );

	}

	/**
	 * バックアップ配信リストの削除
	 * @param sessionId
	 */
	public void delBakIndividual(String sessionId) {

		this.sendEnqBakKokyakuDao.deleteBySessionId(sessionId);

	}

	/**
	 * テンポラリ配信リストのバックアップ
	 * @param sessionId
	 */
	public void regBakIndividual(String sessionId) {

		this.sendEnqBakKokyakuDao.deleteBySessionId(sessionId);
		this.sendEnqBakKokyakuDao.insertEnqBakIndividualByTmp(sessionId);

	}

	/**
	 * バックアップからテンポラリ配信リストへ戻す
	 * @param sessionId
	 */
	public void restrTmpIndividual(String sessionId) {

		this.sendEnqTmpKokyakuDao.deleteBySessionId(sessionId);
		this.sendEnqTmpKokyakuDao.insertSenqEnqTmpIndividualByBak(sessionId);
		this.sendEnqBakKokyakuDao.deleteBySessionId(sessionId);

	}

}
