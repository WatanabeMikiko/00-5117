/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;






/**
 * アドレス帳登録
 * @author ootsubo
 *
 */
public class Hmma01603Logic extends Hmma016Logic {

	public MailMagazineLogic mailMagazineLogic;

	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int insertKya( final Hmma01603Page page, final HansokuUserDto haUserDto )
	throws SRuntimeException, IOException {

		// テーブルDTOに登録情報を設定
		KokyakuDto kyaDto =
			this.setKyaTableDto( page, haUserDto );

		int cnt = this.kokyakuDao.insert( kyaDto );


		// 顧客グループテーブル登録
		Integer currentKyaCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();
		for( KokyakuKanriGroupDto kokyakuKanriGroupDto : page.kyaMailGrpCdItems ) {

			if( false == kokyakuKanriGroupDto.isChekFlag() ) {
				continue;
			}
			KokyakuKanriGroupLinkDto kokyakuKanriGroupLinkDto = new KokyakuKanriGroupLinkDto();
			kokyakuKanriGroupLinkDto.setKokyakuGroupCode( kokyakuKanriGroupDto.getKokyakuGroupCode() );
			kokyakuKanriGroupLinkDto.setKokyakuCd( currentKyaCd );
			kokyakuKanriGroupLinkDto.setSysInfo( page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp() );
			this.kokyakuKanriGroupLinkDao.insert( kokyakuKanriGroupLinkDto );
		}

		Integer nowKokyakuCd = this.kokyakuDao.getCurrvalKokyakuCdSeq();

		kyaDto.setKokyakuCd( nowKokyakuCd );

		//this.mailMagazineLogic.makeLuceneData( kyaDto );

		return cnt;
	}

	/**
	 * 画面情報を顧客テーブルDTOに設定
	 * @param  ページクラス
	 * @return 顧客テーブルDTO
	 */
	private KokyakuDto setKyaTableDto( final Hmma01603Page page, final HansokuUserDto haUserDto ) {

		KokyakuDto kyaDto = new KokyakuDto();

		kyaDto.setCompanyCd(
				page.getHansokuUserDto().getCompanyCd());		// 会社コード（ログイン者会社コード）
		kyaDto.setKyaKbn( page.kyaKbnInput );					// 顧客区分
		kyaDto.setKyaFurigana(page.kyaFurigana);				// フリガナ
		kyaDto.setKyaPostNo1(page.kyaPostNo1);					// 郵便番号1
//		kyaDto.setKyaPostNo2(page.kyaPostNo2);					// 郵便番号2
		kyaDto.setKyaAddCd(page.kyaAddCd);						// 都道府県コード
		kyaDto.setKyaAddress1(page.kyaAddress1);				// 住所1
		kyaDto.setKyaAddress2(page.kyaAddress2);				// 住所2
		kyaDto.setKyaAddress3(page.kyaAddress3);				// 住所3
		kyaDto.setKyaBirthday(page.kyaBirthday);				// 生年月日(企業の場合は設立日として登録)
		kyaDto.setKyaTel1(page.kyaTel1);						// 電話番号1
//		kyaDto.setKyaTel2(page.kyaTel2);						// 電話番号2
//		kyaDto.setKyaTel3(page.kyaTel3);						// 電話番号3
		kyaDto.setKyaMailAddress(page.kyaMailAddress);			// メールアドレス
		kyaDto.setMakKbn(page.makKbn);							// アドレス区分
		kyaDto.setMgFlg( page.mgFlg );							// メルマガ購読
		kyaDto.setEnqFlg( page.enqFlg );						// アンケート通知
//		if( null != page.kyaMailGrpCd ) {
//			kyaDto.setKyaMailGrpCd(Integer.valueOf(page.kyaMailGrpCd));			// メールグループコード
//		}
		kyaDto.setKyaBikou(page.kyaBikou);						// 備考
		// 登録日付が未入力の場合は、マシン日付で登録
		Timestamp regDate = page.regDate != null ? page.regDate : GrDate.getSysTimestamp();
		kyaDto.setSysInfo(
				page.getHansokuUserDto().getHaUserId(), regDate, page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

		// 個人の場合
		if( true == HmConst.KYA_KBN_KOJIN.equals( page.kyaKbnInput ) ) {
			kyaDto.setKyaNameSei(page.kyaNameSei);					// 顧客名（姓）
			kyaDto.setKyaNameMei(page.kyaNameMei);					// 顧客名（名）
			kyaDto.setKyaName(
				this.getName(page.kyaNameSei, page.kyaNameMei) );	// 顧客名
			kyaDto.setKyaSex(page.kyaSex);							// 性別
			kyaDto.setKyaNendai(page.kyaNendai);					// 年代
			kyaDto.setKyaMTel1(page.kyaMTel1);						// 携帯番号1
//			kyaDto.setKyaMTel2(page.kyaMTel2);						// 携帯番号2
//			kyaDto.setKyaMTel3(page.kyaMTel3);						// 携帯番号3
			kyaDto.setKyaSyokugyoCd(page.kyaSyokugyoCd);			// 職業コード

		// 企業の場合
		} else {
			kyaDto.setKyaName( page.kyaName );						// 顧客名
			kyaDto.setKyaGyosyuCd( page.kyaGyousyuCd );				// 業種コード
		}
//		// メルマガ購読フラグ・アンケート通知メールフラグは固定でonとする。
//		kyaDto.setMgFlg( true );
//		kyaDto.setEnqFlg( true );

		kyaDto.setKyaKaiinNo(page.kokyakuLogic.createKaiinNo());	// 会員番号

		return kyaDto;
	}

	/**
	 * 名前取得
	 * @param sei
	 * @param mei
	 * @return
	 */
	private String getName( String sei, String mei ){

		if( null == sei ){
			if( null == mei ) {
				return "";
			} else {
				return mei;
			}
		} else {
			if( null == mei ) {
				return sei;
			} else {
				return sei + "　" + mei;
			}
		}
	}

	/**
	 * 入力値チェック
	 * @param page
	 * @param haUserDto
	 */
	public void validateInputData( final Hmma01603Page page, final HansokuUserDto haUserDto ) {

		KokyakuDto kyaDto =
			this.kokyakuDao.selByMailAddress( haUserDto.getCompanyCd(), page.kyaMailAddress );

		// アドレス登録画面に遷移する前に、既に重複チェックは行っているが念のため
		if( null != kyaDto ) {
			Object[] args = { page.kyaMailAddress };
			page.alreadyInsFlg = true;
			throw new SRuntimeException( "Wapp1161", args );
		}

//		// 名前必須チェック(個人の場合)
//		if( true == HmConst.KYA_KBN_KOJIN.equals( page.kyaKbnInput ) ) {
//
//			if( null == page.kyaNameSei || null == page.kyaNameMei ) {
//				throw new SRuntimeException( "Wapp1162" );
//			}
//
//		// 名前必須チェック(企業の場合)
//		} else {
//
//			if( null == page.kyaName ) {
//				throw new SRuntimeException( "Wapp1163" );
//			}
//		}
	}
}
