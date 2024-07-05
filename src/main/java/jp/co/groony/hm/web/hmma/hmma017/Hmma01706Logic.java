/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuGroupDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 顧客変種画面（企業）
 * @author matuda
 *
 */
public class Hmma01706Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループDAO（グループ企業）
	 */
	public KokyakuGroupDao kokyakuGroupDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao KokyakuLmappRegistrationDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 担当営業新規登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmma01706Page page)
	throws SRuntimeException{

		// 社名入力
		if (GrStr.isBlank(page.kyaName) && GrStr.isBlank(page.kyaMailAddress) )
			throw new SRuntimeException("Eapp1174");
		// メールアドレスチェック
		if (!GrStr.isBlank(page.kyaMailAddress)) {
			// メールアドレス変更したかチェック
			if (!page.kyaMailAddress.equals(page.kyaMailAddressOld)) {
				//メールアドレス重複チェック
				if (this.chkKyaMailAddress(page.getHansokuUserDto().getCompanyCd(), page.kyaMailAddress)) {
					List<Object> olist = new ArrayList<Object>();
					olist.add(page.kyaMailAddress);
					throw new SRuntimeException("Eapp1172", olist.toArray());
				}
			}
			// メール登録時アドレス区分選択必須
			if (GrStr.isBlank(page.makKbn))
				throw new SRuntimeException("Eapp1175");
		}
//		//会員番号チェック
//		if(!GrStr.isBlank(page.kyaKaiinNo)){
//			//会員番号変更したかチェック
//			if( !page.kyaKaiinNo.equals(page.kyaKaiinNoOld) ){
//				//会員番号重複チェック
//				if( this.chkKyaKaiinNo(page.getHansokuUserDto().getCompanyCd(), page.kyaKaiinNo) ){
//					List<Object> olist = new ArrayList<Object>();
//					olist.add(page.kyaKaiinNo);
//					throw new SRuntimeException("Eapp1173", olist.toArray());
//				}
//			}
//		}

		//会員ランク機能が有効、かつランク有、ランクに有効期限有
		if (page.customizeMemberRankFlg && page.memberRankCd != null && page.selectMemberRankLimitFlg) {

			//有効期間 開始があって終了が無い
			if (page.rankLimitStartDate != null && page.rankLimitEndDate == null) {
				throw new SRuntimeException("Eapp117t");

			//開始が無くて、終了がある
			} else if (page.rankLimitStartDate == null && page.rankLimitEndDate != null) {

				throw new SRuntimeException("Eapp117s");

			//両方入力有
			} else if (page.rankLimitStartDate != null && page.rankLimitEndDate != null) {

				if (GrDate.compareToTimestamp(page.rankLimitStartDate, page.rankLimitEndDate) == 1) {
					throw new SRuntimeException("Eapp117u");
				}
			}
		}

	}

	/**
	 * 顧客（企業）更新
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doUpdate(final Hmma01706Page page)
	throws SRuntimeException, IOException {

		int cnt = 0;	//登録結果件数

		// 画面情報をテーブルDTOにセット
		final KokyakuDto dto = setTableDto(page);

		//2010/01/26 ikemoto メルマガ読者登録、アンケート通知がfalseからtrueに変更された場合は
		//メール配信エラー回数を0も戻す
		//2024/07/02 アフターフォローメール登録、ニュースレター登録の変更時もメール配信エラー回数を0に戻すよう条件追加
		KokyakuDto preKDto = this.kokyakuDao.selectById(page.getHansokuUserDto().getCompanyCd(), dto.getKokyakuCd());
		if ((!preKDto.isEnqFlg() && dto.isEnqFlg()) || (!preKDto.isMgFlg() && dto.isMgFlg()) || (!preKDto.isAfmailFlg() && dto.isAfmailFlg()) || (!preKDto.isNlmailFlg() && dto.isNlmailFlg())) {
			dto.setKyaMailSendErrorCount(0);
		} else {
			dto.setKyaMailSendErrorCount(preKDto.getKyaMailSendErrorCount());
		}

		// 登録
		try {
			cnt = this.kokyakuDao.update(dto);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		// グループ企業削除
		this.kokyakuGroupDao.deleteByKokyakuCd(page.getHansokuUserDto().getCompanyCd(), dto.getKokyakuCd());
		// グループ企業登録
		if (page.kokyakuGroupItems.size() > 0) {
			this.insKokyakuGroup(
			// 顧客グループリスト（グループ企業）
					page.kokyakuGroupItems,
					// 新規登録顧客コード
					dto.getKokyakuCd(),
					// ログイン者ID
					page.getHansokuUserDto().getHaUserId());
		}
		// メルマガ購読顧客登録
		if (page.mgLisDspFlg) {
			// 以前のメルマガ購読顧客データ削除
			this.mgReaderByformDao.deleteByKokyakuCd(page.getHansokuUserDto().getCompanyCd(), dto.getKokyakuCd());
			// 再登録
			this.insMgReaderByform(
			// メルマガリスト
					page.mailMagazineItems,
					// 新規登録顧客コード
					dto.getKokyakuCd(),
					// ログイン者ID
					page.getHansokuUserDto().getHaUserId());
		}

		//顧客グループリンク登録
		try{
			//再登録
			this.insertKokyakuKanriGroup(
					page.kokyakuKanriGroupItems,
					page.kkglDtoForUpd,
					dto.getKokyakuCd(),
					page.getHansokuUserDto());
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//顧客所属店舗マッピング登録
		try{
			//再登録
			this.insertKokyakuOfficeMapping(
					page.kokyakuOfficeItems,
					dto.getKokyakuCd(),
					page.kyaKaiinNo,
					page.getHansokuUserDto());
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//会員ランク機能が有効
		if (page.customizeMemberRankFlg) {

			KokyakuMemberRankDto kokyakuMemberRankDto = kokyakuMemberRankDao.selectByKey(page.getHansokuUserDto().getCompanyCd(), page.kokyakuCd);
			//未登録
			if (kokyakuMemberRankDto == null) {
				//登録
				if (page.memberRankCd != null) {

					kokyakuMemberRankDto = new KokyakuMemberRankDto();
					kokyakuMemberRankDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					kokyakuMemberRankDto.setKokyakuCd(page.kokyakuCd);
					kokyakuMemberRankDto.setMemberRankCd(page.memberRankCd);
					if (page.selectMemberRankLimitFlg) {
						kokyakuMemberRankDto.setRankLimitStartDate(page.rankLimitStartDate);
						kokyakuMemberRankDto.setRankLimitEndDate(page.rankLimitEndDate);
					} else {
						kokyakuMemberRankDto.setRankLimitStartDate(null);
						kokyakuMemberRankDto.setRankLimitEndDate(null);
					}
					kokyakuMemberRankDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					kokyakuMemberRankDto.setRegDate(GrDate.getSysTimestamp());
					kokyakuMemberRankDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					kokyakuMemberRankDto.setTimestamp(GrDate.getSysTimestamp());
					kokyakuMemberRankDao.insert(kokyakuMemberRankDto);
				}

			//登録有
			} else {

				//更新
				if (page.memberRankCd != null) {
					kokyakuMemberRankDto.setDeleteFlag(false);

					kokyakuMemberRankDto.setMemberRankCd(page.memberRankCd);
					if (page.selectMemberRankLimitFlg) {
						kokyakuMemberRankDto.setRankLimitStartDate(page.rankLimitStartDate);
						kokyakuMemberRankDto.setRankLimitEndDate(page.rankLimitEndDate);
					} else {
						kokyakuMemberRankDto.setRankLimitStartDate(null);
						kokyakuMemberRankDto.setRankLimitEndDate(null);
					}
				//削除
				} else {
					kokyakuMemberRankDto.setDeleteFlag(true);
					kokyakuMemberRankDto.setRankLimitStartDate(null);
					kokyakuMemberRankDto.setRankLimitEndDate(null);
				}

				kokyakuMemberRankDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				kokyakuMemberRankDao.update(kokyakuMemberRankDto);
			}
		}

		//パスワードが消去された場合、アプリの登録を全て制限中に更新する。
		if(GrStr.isBlank(page.kyaPass)) {
			this.KokyakuLmappRegistrationDao.updateAppStatusKbnRestrictByKokyakuCd(page.getHansokuUserDto().getCompanyCd(), page.kokyakuCd, page.getHansokuUserDto().getHaUserId());
		}

		return cnt;
	}

	/**
	 * 顧客グループ登録（グループ企業）
	 *
	 * @param kokyakuGroupItems
	 *            ：顧客グループリスト（グループ企業）
	 * @param kokyakuCd
	 *            ：新規登録顧客コード
	 * @param haUserId
	 *            ：ログイン者ID
	 */
	private void insKokyakuGroup(List<KokyakuDto> kokyakuGroupItems,Integer kokyakuCd, String haUserId ){

		for (KokyakuDto dto : (List<KokyakuDto>) kokyakuGroupItems) {

			KokyakuGroupDto kgDto = new KokyakuGroupDto();
			kgDto.setCompanyCd(dto.getCompanyCd());		//会社コード
			kgDto.setKokyakuCd(kokyakuCd);				//顧客コード
			kgDto.setGrpKokyakuCd(dto.getKokyakuCd());	//グループ顧客コード
			kgDto.setSysInfo(
					haUserId, GrDate.getSysTimestamp(), haUserId, GrDate.getSysTimestamp());

			//顧客グループDB登録（グループ企業）
			this.kokyakuGroupDao.insert(kgDto);
		}

	}

	/**
	 * 画面情報をテーブルDTOに設定
	 * @param  ページクラス
	 * @return 登録件数
	 */
	private KokyakuDto setTableDto(final Hmma01706Page page){


		page.kyaDtoFor.setKokyakuCd(page.kokyakuCd);					//顧客コード
		page.kyaDtoFor.setCompanyCd(page.getHansokuUserDto().getCompanyCd());					//会社コード
		page.kyaDtoFor.setKyaKbn(HmConst.KYA_KBN_KIGYO);				//顧客区分(企業)
		page.kyaDtoFor.setKyaTantouCd(page.kyaTantouCd);				//担当者コード（当社担当者）
		page.kyaDtoFor.setKyaName(page.kyaName);						//社名
		//姓（POSで姓が必須なので登録）
		if (page.kyaName != null && page.kyaName.length() > 50) {
			page.kyaDtoFor.setKyaNameSei(page.kyaName.substring(0, 50));
		} else {
			page.kyaDtoFor.setKyaNameSei(page.kyaName);
		}
		page.kyaDtoFor.setKyaFurigana(page.kyaFurigana);				//フリガナ
		page.kyaDtoFor.setKyaKeisyo(page.kyaKeisyo);					//敬称（会社名に追加する宛名）
		page.kyaDtoFor.setKyaPostNo1(page.kyaPostNo1);					//郵便番号1
//		page.kyaDtoForUpd.setKyaPostNo2(page.kyaPostNo2);					//郵便番号2
		page.kyaDtoFor.setKyaAddCd(page.kyaAddCd);						//都道府県コード
		page.kyaDtoFor.setKyaAddress1(page.kyaAddress1);				//住所1
		page.kyaDtoFor.setKyaAddress2(page.kyaAddress2);				//住所2
		page.kyaDtoFor.setKyaAddress3(page.kyaAddress3);				//住所3
		page.kyaDtoFor.setKyaTel1(page.kyaTel1);						//電話番号1
//		page.kyaDtoForUpd.setKyaTel2(page.kyaTel2);						//電話番号2
//		page.kyaDtoForUpd.setKyaTel3(page.kyaTel3);						//電話番号3
		page.kyaDtoFor.setKyaFax1(page.kyaFax1);						//FAX番号1
//		page.kyaDtoForUpd.setKyaFax2(page.kyaFax2);						//FAX番号2
//		page.kyaDtoForUpd.setKyaFax3(page.kyaFax3);						//FAX番号3
		page.kyaDtoFor.setKyaHpUrl(page.kyaHpUrl);						//ホームページアドレス
		page.kyaDtoFor.setKyaMailAddress(page.kyaMailAddress);			//メールアドレス
		page.kyaDtoFor.setMakKbn(page.makKbn);							//アドレス区分
		page.kyaDtoFor.setMgFlg(page.mgFlg);							//メルマガ購入フラグ
		page.kyaDtoFor.setAfmailFlg(page.afmailFlg);					//アフターフォローメール購読フラグ
		page.kyaDtoFor.setNlmailFlg(page.nlmailFlg);					//ニュースレター購読フラグ
		page.kyaDtoFor.setLmappPushFlg(page.lmappPushFlg);				//LMアプリプッシュ通知対象フラグ
		page.kyaDtoFor.setEnqFlg(page.enqFlg);							//アンケート通知フラグ
		page.kyaDtoFor.setKyaBirthday(page.kyaBirthday);				//生年月日（設立日）
		page.kyaDtoFor.setKyaGyosyuCd(page.kyaGyosyuCd);				//職業コード
//		if (GrStr.isBlank(page.kyaKaiinNo)
//				&& this.kounyuServiceDao.selectCntByServiceCatCd(
//						page.getHansokuUserDto().getCompanyCd(),
//						HmConst.SERVICE_CAT_CD_POS) > 0) {
//			try {
//				//会員番号
//				page.kyaKaiinNo =
//					this.kokyakuLogic.createKaiinNoByHaUser(
//							page.getHansokuUserDto().getCompanyCd(),
//							page.getHansokuUserDto().getHaUserId());
//			} catch (Exception e) {
//				throw new SRuntimeException("Wapp1178");
//			}
//		}
//		page.kyaDtoFor.setKyaKaiinNo(page.kyaKaiinNo);					//会員番号
		page.kyaDtoFor.setKyaPublicKaiinNo(page.kyaPublicKaiinNo);		//公開会員番号
		if(!GrStr.isBlank(page.kyaShohon)){
		 page.kyaDtoFor.setKyaShohon(page.kyaShohon.replace(",", ""));	//資本金(カンマ削除)
		}
		if(!GrStr.isBlank(page.kyaEmp)){
		 page.kyaDtoFor.setKyaEmp(page.kyaEmp.replace(",", ""));		//従業員(カンマ削除)
		}
		if(!GrStr.isBlank(page.kyaNensyou)){
		 page.kyaDtoFor.setKyaNensyou(page.kyaNensyou.replace(",", ""));//年商(カンマ削除)
		}
		page.kyaDtoFor.setKyaVisitCount(page.kyaVisitCount);			//購入回数
		page.kyaDtoFor.setKyaPoint(page.kyaPoint);			//累計ポイント
		if( null != page.kyaLastPurchaseTime ){
			if( null == page.kyaLastPurchaseDay ){
				//最新購入・来店日
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(
						GrDate.getSysTimestamp(),
						page.kyaLastPurchaseTime);
			}else{
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(
						page.kyaLastPurchaseDay,
						page.kyaLastPurchaseTime);
			}
		}
		page.kyaDtoFor.setKyaLastPurchaseDate(page.kyaLastPurchaseDay);	    //最新購入・来店日日時
		page.kyaDtoFor.setKyaBikou(page.kyaBikou);						//備考

		page.kyaDtoFor.setSysInfo(
				page.kyaDtoFor.getRegUser(),
				page.kyaDtoFor.getRegDate(),
				page.getHansokuUserDto().getHaUserId(),
				page.kyaDtoFor.getTimestamp());


		page.kyaDtoFor.setKyaTanName(page.kyaTanName);					//担当者ユーザー名
		//担当者登録日付
		if( null == page.kyaDtoFor.getKyaTanRegDate()
				&& !GrStr.isBlank(page.kyaTanName) ){
			page.kyaDtoFor.setKyaTanRegDate(GrDate.getSysDate());
		}

		page.kyaDtoFor.setKyaKetName(page.kyaKetName);					//決裁者ユーザー名
		//決裁者登録日付
		if( null == page.kyaDtoFor.getKyaKetRegDate()
				&& !GrStr.isBlank(page.kyaKetName) ){
			page.kyaDtoFor.setKyaKetRegDate(GrDate.getSysDate());
		}

		page.kyaDtoFor.setKyaDaiName(page.kyaDaiName);					//代表者ユーザー名
		//代表者登録日付
		if( null == page.kyaDtoFor.getKyaDaiRegDate()
				&& !GrStr.isBlank(page.kyaDaiName) ){
			page.kyaDtoFor.setKyaDaiRegDate(GrDate.getSysDate());
		}


		//FEJのためパスワード追加
//		if (this.isEcSiteAble(page.getHansokuUserDto().getCompanyCd())) {
			page.kyaDtoFor.setKyaPass(page.kyaPass);
//		}

		page.kyaDtoFor.setKyaDummyFlag(page.kyaDummyFlag);

		page.kyaDtoFor.setPatientRegistrationCardNumber(page.patientRegistrationCardNumber);

		return page.kyaDtoFor;
	}
	/**
	 * 顧客(企業)情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmma01706Page page)
	throws Exception{

		KokyakuDto dto = new KokyakuDto();
		dto.setPkey(page.kokyakuCd);				//キー情報の設定
		dto.setSysInfo(
				null,
				null,
				page.kyaDtoFor.getUpdUser(),
				page.kyaDtoFor.getTimestamp());	//排他情報の設定

		//削除
		int cnt = 0;
		try{
			cnt = this.kokyakuDao.delete(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
    	}

		return cnt;
	}

	/**
	 * 会員ランクの取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuMemberRankDto getKokyakuMemberRankDto(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuMemberRankDao.selectByKeyNoDelete(companyCd, kokyakuCd);
	}

	/**
	 * LMアプリの登録があるか？（利用中、要認証のみ）
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public boolean getLmappRegistrationFlag(Integer companyCd, Integer kokyakuCd) {
		return this.KokyakuLmappRegistrationDao.selectExistsAppStatusKbnUseAuthByKokyaku(companyCd, kokyakuCd);
	}
}
