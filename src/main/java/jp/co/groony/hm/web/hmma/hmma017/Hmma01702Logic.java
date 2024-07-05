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
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 顧客登録画面（企業）
 * @author matuda
 *
 */
public class Hmma01702Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループDAO（グループ企業）
	 */
	public KokyakuGroupDao kokyakuGroupDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


	/**
	 * 担当営業新規登録データチェック
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void validateData(final Hmma01702Page page)
	throws SRuntimeException{

		//必須チェック社名ＯＲメール
		if(GrStr.isBlank(page.kyaName) && GrStr.isBlank(page.kyaMailAddress) )throw new SRuntimeException("Eapp1174");
		//メールアドレスチェック
		if(!GrStr.isBlank(page.kyaMailAddress)){
			if( this.chkKyaMailAddress(page.getHansokuUserDto().getCompanyCd(), page.kyaMailAddress) ){
				List<Object> olist = new ArrayList<Object>();
				olist.add(page.kyaMailAddress);
				throw new SRuntimeException("Eapp1172", olist.toArray());
			}
			//メール登録時アドレス区分選択必須
			if( GrStr.isBlank(page.makKbn) )throw new SRuntimeException("Eapp1175");
		}
//		//会員番号チェック
//		if(!GrStr.isBlank(page.kyaKaiinNo)){
//			if( this.chkKyaKaiinNo(page.getHansokuUserDto().getCompanyCd(), page.kyaKaiinNo) ){
//				List<Object> olist = new ArrayList<Object>();
//				olist.add(page.kyaKaiinNo);
//				throw new SRuntimeException("Eapp1173", olist.toArray());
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
	 * 担当営業新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert(final Hmma01702Page page)
	throws SRuntimeException, IOException {

		int cnt = 0;	//登録結果件数

		//画面情報をテーブルDTOにセット
		final KokyakuDto dto = setTableDto(page);

		// 登録
		try {

			cnt = this.kokyakuDao.insert(dto);
			// 新規登録で自動登録した顧客コードを取得
			Integer kokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();

			// グループ企業登録
			if (page.kokyakuGroupItems.size() > 0) {
				this.insKokyakuGroup(
				// 顧客グループリスト（グループ企業）
						page.kokyakuGroupItems,
						// 新規登録顧客コード
						kokyakuCd,
						// ログイン者ID
						page.getHansokuUserDto().getHaUserId());
			}

			// メルマガ購読顧客登録
			if (page.mgLisDspFlg) {
				this.insMgReaderByform(
				// メルマガリスト
						page.mailMagazineItems,
						// 新規登録顧客コード
						kokyakuCd,
						// ログイン者ID
						page.getHansokuUserDto().getHaUserId());
			}

			//顧客グループリンク登録
			this.insertKokyakuKanriGroup(
					page.kokyakuKanriGroupItems,
					kokyakuCd,
					page.getHansokuUserDto());

			//顧客所属店舗マッピング登録
			this.insertKokyakuOfficeMapping(
					page.kokyakuOfficeItems,
					kokyakuCd,
					dto.getKyaKaiinNo(),
					page.getHansokuUserDto());


			//会員ランク機能が有効、かつランク有
			if (page.customizeMemberRankFlg && page.memberRankCd != null) {

				KokyakuMemberRankDto kokyakuMemberRankDto = new KokyakuMemberRankDto();

				kokyakuMemberRankDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				kokyakuMemberRankDto.setKokyakuCd(kokyakuCd);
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

			dto.setKokyakuCd(kokyakuCd);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}


		return cnt;
	}


	/**
	 * 顧客グループ登録（グループ企業）
	 * @param kokyakuGroupItems		：顧客グループリスト（グループ企業）
	 * @param kokyakuCd				：新規登録顧客コード
	 * @param haUserId				：ログイン者ID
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
	private KokyakuDto setTableDto(final Hmma01702Page page){

		KokyakuDto kyaDto = new KokyakuDto();

		if( null == page.kyaDtoFor)page.kyaDtoFor = new KokyakuDto();

//		kyaDto.setKokyakuCd(
//				this.kokyakuDao.getNextvalKokyakuCdSeq());		//顧客コード（シーケンス）
		kyaDto.setCompanyCd(
				page.getHansokuUserDto().getCompanyCd());		//会社コード（ログイン者会社コード）
		kyaDto.setKyaKbn(HmConst.KYA_KBN_KIGYO);				//顧客区分(企業)
		kyaDto.setKyaTantouCd(page.kyaTantouCd);				//担当者コード（当社担当者）
		kyaDto.setKyaName(page.kyaName);						//社名
		//姓（POSで姓が必須なので登録）
		if (page.kyaName != null && page.kyaName.length() > 50) {
			kyaDto.setKyaNameSei(page.kyaName.substring(0, 50));
		} else {
			kyaDto.setKyaNameSei(page.kyaName);
		}
		kyaDto.setKyaFurigana(page.kyaFurigana);				//フリガナ
		kyaDto.setKyaKeisyo(page.kyaKeisyo);					//敬称（会社名に追加する宛名）
		kyaDto.setKyaPostNo1(page.kyaPostNo1);					//郵便番号1
//		kyaDto.setKyaPostNo2(page.kyaPostNo2);					//郵便番号2
		kyaDto.setKyaAddCd(page.kyaAddCd);						//都道府県コード
		kyaDto.setKyaAddress1(page.kyaAddress1);				//住所1
		kyaDto.setKyaAddress2(page.kyaAddress2);				//住所2
		kyaDto.setKyaAddress3(page.kyaAddress3);				//住所3
		kyaDto.setKyaTel1(page.kyaTel1);						//電話番号1
//		kyaDto.setKyaTel2(page.kyaTel2);						//電話番号2
//		kyaDto.setKyaTel3(page.kyaTel3);						//電話番号3
		kyaDto.setKyaFax1(page.kyaFax1);						//FAX番号1
//		kyaDto.setKyaFax2(page.kyaFax2);						//FAX番号2
//		kyaDto.setKyaFax3(page.kyaFax3);						//FAX番号3
		kyaDto.setKyaHpUrl(page.kyaHpUrl);						//ホームページアドレス
		kyaDto.setKyaMailAddress(page.kyaMailAddress);			//メールアドレス
		kyaDto.setMakKbn(page.makKbn);							//アドレス区分
		kyaDto.setMgFlg(page.mgFlg);							//メルマガ購入フラグ
		kyaDto.setAfmailFlg(page.afmailFlg);					//アフターフォローメール購読フラグ
		kyaDto.setNlmailFlg(page.nlmailFlg);					//ニュースレター購読フラグ
		kyaDto.setLmappPushFlg(page.lmappPushFlg);				//LMアプリプッシュ通知対象フラグ
		kyaDto.setEnqFlg(page.enqFlg);							//アンケート通知フラグ
		kyaDto.setKyaBirthday(page.kyaBirthday);				//生年月日（設立日）
		kyaDto.setKyaGyosyuCd(page.kyaGyosyuCd);				//職業コード
		if(!GrStr.isBlank(page.kyaShohon)){
		 kyaDto.setKyaShohon(page.kyaShohon.replace(",", ""));	//資本金(カンマ削除)
		}
		if(!GrStr.isBlank(page.kyaEmp)){
		 kyaDto.setKyaEmp(page.kyaEmp.replace(",", ""));		//従業員
		}
		if(!GrStr.isBlank(page.kyaNensyou)){
		 kyaDto.setKyaNensyou(page.kyaNensyou.replace(",", ""));//年商
		}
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
//		kyaDto.setKyaKaiinNo(page.kyaKaiinNo);					//会員番号
		kyaDto.setKyaKaiinNo(this.kokyakuLogic.createKaiinNo());//会員番号
		kyaDto.setKyaPublicKaiinNo(page.kyaPublicKaiinNo);		//公開会員番号
		kyaDto.setKyaVisitCount(page.kyaVisitCount);			//購入回数
		kyaDto.setKyaPoint(page.kyaPoint);			//累計ポイント
		if( null != page.kyaLastPurchaseTime ){
			if( null == page.kyaLastPurchaseDay ){
				//最新購入・来店日
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(GrDate.getSysTimestamp(), page.kyaLastPurchaseTime);
			}else{
				page.kyaLastPurchaseDay = this.combineKyaLastPurchaseDateTime(page.kyaLastPurchaseDay, page.kyaLastPurchaseTime);
			}
		}
		kyaDto.setKyaLastPurchaseDate(page.kyaLastPurchaseDay);//最新来店日
		kyaDto.setKyaBikou(page.kyaBikou);						//備考

		kyaDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		//↓↓↓↓↓↓担当者↓↓↓↓↓↓↓↓↓

		kyaDto.setKyaTanName(page.kyaTanName);					//担当者ユーザー名
		kyaDto.setKyaTanMail(page.kyaDtoFor.getKyaTanMail());	//担当者メールアドレス
		kyaDto.setKyaTanTel1(page.kyaDtoFor.getKyaTanTel1());	//担当者電話番号(市外局番)
		kyaDto.setKyaTanTel2(page.kyaDtoFor.getKyaTanTel2());	//担当者電話番号(市内局番)
		kyaDto.setKyaTanTel3(page.kyaDtoFor.getKyaTanTel3());	//担当者電話番号(加入者番号)
		kyaDto.setKyaTanMTel1(page.kyaDtoFor.getKyaTanMTel1());	//担当者携帯電話番号(0から3桁)
		kyaDto.setKyaTanMTel2(page.kyaDtoFor.getKyaTanMTel2());	//担当者携帯電話番号(4から7桁)
		kyaDto.setKyaTanMTel3(page.kyaDtoFor.getKyaTanMTel3());	//担当者携帯電話番号(8から11桁)
		kyaDto.setKyaTanAge(page.kyaDtoFor.getKyaTanAge());		//担当者年齢
		kyaDto.setKyaTanBsyo(page.kyaDtoFor.getKyaTanBsyo());	//担当者部署
		kyaDto.setKyaTanBuka(page.kyaDtoFor.getKyaTanBuka());	//担当者部課
		kyaDto.setKyaTanYaku(page.kyaDtoFor.getKyaTanYaku());	//担当者役職
		kyaDto.setKyaTanBikou(page.kyaDtoFor.getKyaTanBikou());	//担当者備考
		kyaDto.setKyaTanSex(page.kyaDtoFor.getKyaTanSex());		//担当者性別コード
		if(!GrStr.isBlank(page.kyaTanName)){
			kyaDto.setKyaTanRegDate(GrDate.getSysDate());		//担当者登録日付
		}

		//↑↑↑↑↑↑担当者↑↑↑↑↑↑↑↑↑


		//↓↓↓↓↓↓決裁者↓↓↓↓↓↓↓↓↓

		kyaDto.setKyaKetName(page.kyaKetName);					//決裁者ユーザー名
		kyaDto.setKyaKetMail(page.kyaDtoFor.getKyaKetMail());	//決裁者メールアドレス
		kyaDto.setKyaKetTel1(page.kyaDtoFor.getKyaKetTel1());	//決裁者電話番号(市外局番)
		kyaDto.setKyaKetTel2(page.kyaDtoFor.getKyaKetTel2());	//決裁者電話番号(市内局番)
		kyaDto.setKyaKetTel3(page.kyaDtoFor.getKyaKetTel3());	//決裁者電話番号(加入者番号)
		kyaDto.setKyaKetMTel1(page.kyaDtoFor.getKyaKetMTel1());	//決裁者携帯電話番号(0から3桁)
		kyaDto.setKyaKetMTel2(page.kyaDtoFor.getKyaKetMTel2());	//決裁者携帯電話番号(4から7桁)
		kyaDto.setKyaKetMTel3(page.kyaDtoFor.getKyaKetMTel3());	//決裁者携帯電話番号(8から11桁)
		kyaDto.setKyaKetAge(page.kyaDtoFor.getKyaKetAge());		//決裁者年齢
		kyaDto.setKyaKetBsyo(page.kyaDtoFor.getKyaKetBsyo());	//決裁者部署
		kyaDto.setKyaKetBuka(page.kyaDtoFor.getKyaKetBuka());	//決裁者部課
		kyaDto.setKyaKetYaku(page.kyaDtoFor.getKyaKetYaku());	//決裁者役職
		kyaDto.setKyaKetBikou(page.kyaDtoFor.getKyaKetBikou());	//決裁者備考
		kyaDto.setKyaKetSex(page.kyaDtoFor.getKyaKetSex());		//決裁者性別コード
		if(!GrStr.isBlank(page.kyaKetName)){
			kyaDto.setKyaKetRegDate(GrDate.getSysDate());		//決裁者登録日付
		}

		//↑↑↑↑↑↑決裁者↑↑↑↑↑↑↑↑↑


		//↓↓↓↓↓↓代表者↓↓↓↓↓↓↓↓↓

		kyaDto.setKyaDaiName(page.kyaDaiName);					//代表者ユーザー名
		kyaDto.setKyaDaiMail(page.kyaDtoFor.getKyaDaiMail());	//代表者メールアドレス
		kyaDto.setKyaDaiTel1(page.kyaDtoFor.getKyaDaiTel1());	//代表者電話番号(市外局番)
		kyaDto.setKyaDaiTel2(page.kyaDtoFor.getKyaDaiTel2());	//代表者電話番号(市内局番)
		kyaDto.setKyaDaiTel3(page.kyaDtoFor.getKyaDaiTel3());	//代表者電話番号(加入者番号)
		kyaDto.setKyaDaiMTel1(page.kyaDtoFor.getKyaDaiMTel1());	//代表者携帯電話番号(0から3桁)
		kyaDto.setKyaDaiMTel2(page.kyaDtoFor.getKyaDaiMTel2());	//代表者携帯電話番号(4から7桁)
		kyaDto.setKyaDaiMTel3(page.kyaDtoFor.getKyaDaiMTel3());	//代表者携帯電話番号(8から11桁)
		kyaDto.setKyaDaiAge(page.kyaDtoFor.getKyaDaiAge());		//代表者年齢
		kyaDto.setKyaDaiYaku(page.kyaDtoFor.getKyaDaiYaku());	//代表者役職
		kyaDto.setKyaDaiBikou(page.kyaDtoFor.getKyaDaiBikou());	//代表者備考
		kyaDto.setKyaDaiSex(page.kyaDtoFor.getKyaDaiSex());		//代表者性別コード
		if(!GrStr.isBlank(page.kyaDaiName)){
			kyaDto.setKyaDaiRegDate(GrDate.getSysDate());		//代表者登録日付
		}

		//↑↑↑↑↑↑代表者↑↑↑↑↑↑↑↑↑

		//FEJのためパスワード追加
		kyaDto.setKyaPass(page.kyaPass);

		kyaDto.setKyaDummyFlag(page.kyaDummyFlag);
		if(page.isCustomizePatientRegistrationCard()) {
			kyaDto.setPatientRegistrationCardNumber(page.patientRegistrationCardNumber);
		}

		return kyaDto;
	}

}
