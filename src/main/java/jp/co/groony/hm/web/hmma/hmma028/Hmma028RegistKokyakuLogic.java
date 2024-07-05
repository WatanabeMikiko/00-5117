/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 予約管理-新規会員ダイアログ ロジック
 * @author shirokawa
 *
 */
public class Hmma028RegistKokyakuLogic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客共通ロジック
	 */
	public KokyakuLogic kokyakuLogic;

	/**
	 * POS管理(会社単位)DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 顧客所属店舗マッピングDAO
	 */
	public KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 年リスト
	 */
	public List<FormListDto> getYearFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);
	}

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 月リスト
	 */
	public List<FormListDto> getMonthFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
	}

	/***
	 * 汎用マスタから日のリストを取得
	 * @return 日リスト
	 */
	public List<FormListDto> getDayFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
	}

	/**
	 * 顧客追加
	 * @param page
	 * @return
	 */
	public KokyakuDto insertKokyaku(final Hmma028RegistKokyakuPage page){
		//会員番号を作成
		String kaiinNo = this.kokyakuLogic.createKaiinNoByHaUser(page.getHansokuUserDto().getCompanyCd(),page.getHansokuUserDto().getHaUserId());

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		kokyakuDto.setKyaKaiinNo(kaiinNo);

		if(!GrStr.isBlank(page.kyaNameSei))kokyakuDto.setKyaNameSei(page.kyaNameSei);
		else kokyakuDto.setKyaNameSei(page.kyaNameSeiHint);
		if(!GrStr.isBlank(page.kyaNameMei))kokyakuDto.setKyaNameMei(page.kyaNameMei);
		String kyaName = kokyakuDto.getKyaNameSei();
		if(!GrStr.isBlank(page.kyaNameMei))kyaName += " " + page.kyaNameMei;
		kokyakuDto.setKyaName(kyaName);
		if(!GrStr.isBlank(page.kyaFurigana))kokyakuDto.setKyaFurigana(page.kyaFurigana);
		else kokyakuDto.setKyaFurigana(page.kyaFuriganaHint);
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);

		if(!GrStr.isBlank(page.kyaSex))kokyakuDto.setKyaSex(page.kyaSex);

		if(!GrStr.isBlank(page.kyaTel)){
			if(this.kokyakuLogic.isMobileTel(page.kyaTel)){
				kokyakuDto.setKyaMTel1(page.kyaTel);
			}else{
				kokyakuDto.setKyaTel1(page.kyaTel);
			}
		}

		if(!GrStr.isBlank(page.kyaNendai))kokyakuDto.setKyaNendai(page.kyaNendai);

		if(page.kyaBirthday != null)kokyakuDto.setKyaBirthday(page.kyaBirthday);

		if(!GrStr.isBlank(page.kyaMailAddress)){
			kokyakuDto.setKyaMailAddress(page.kyaMailAddress);
			kokyakuDto.setMakKbn(this.kokyakuLogic.getMakKbn(page.kyaMailAddress));
			kokyakuDto.setMgFlg(true);														//メルマガ購読フラグ
			kokyakuDto.setAfmailFlg(true);													//アフターフォローメール購読フラグ
			kokyakuDto.setNlmailFlg(true);													//ニュースレター購読フラグ
			kokyakuDto.setEnqFlg(true);														//アンケート対象フラグ
		}

		kokyakuDto.setKyaPublicKaiinNo(page.kyaPublicKaiinNo);

		kokyakuDto.setKyaDmFlg(page.kyaDmFlg);

		// 簡易登録ユーザか判断する(ふりがなと姓がブランクの時は簡易登録ユーザとして処理する)
		if( GrStr.isBlank(page.kyaNameSei) && GrStr.isBlank(page.kyaFurigana) ) {
			kokyakuDto.setKyaSimpleRegFlg(true);
		} else {
			kokyakuDto.setKyaSimpleRegFlg(false);
		}

		kokyakuDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
		this.kokyakuDao.insert(kokyakuDto);

		//追加した顧客テーブルを取得
		return this.kokyakuDao.selectByCoKyaNo(page.getHansokuUserDto().getCompanyCd(),kaiinNo);
	}

	/**
	 * 顧客所属店舗マッピングテーブルにレコード追加
	 * @param page
	 * @param kokyakuCd
	 */
	public void insertKokyakuOfficeMapping(Hmma028RegistKokyakuPage page, Integer kokyakuCd, String kaiinNo){

		PosSystemManageCompanyDto posSystemManageCompanyDto = posSystemManageCompanyDao.selectById(page.getHansokuUserDto().getCompanyCd());

		if(posSystemManageCompanyDto != null && posSystemManageCompanyDto.isKokyakuOfficeSearchFlag()){
			KokyakuOfficeMappingDto insertDto = new KokyakuOfficeMappingDto();
			insertDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			insertDto.setOfficeCd(page.officeCd);
			insertDto.setKokyakuCd(kokyakuCd);
			insertDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			insertDto.setRegDate(GrDate.getSysTimestamp());
			insertDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			insertDto.setTimestamp(GrDate.getSysTimestamp());
			insertDto.setKaiinNo(kaiinNo);
			kokyakuOfficeMappingDao.insert(insertDto);
		}
	}

	/**
	 * 簡易登録ユーザの取得
	 * @param page
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 */
	public void getSimpleRegKokyaku(Hmma028RegistKokyakuPage page){

		int simpleRegUserCount = this.kokyakuDao.selectCountReservationSimpleRegUserKokyaku(page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.openDate);

		// フリガナのヒントを設定する
		page.kyaFuriganaHint = "シンキフリー" + this.toIndexToKatakana(simpleRegUserCount + 1 );

		// 姓のヒントを設定する
		page.kyaNameSeiHint = "新規フリー" + this.toIntegerToZenkaku (simpleRegUserCount + 1 );

	}

	/**
	 *  数値をカタカナへ変換する
	 */
	private String toIndexToKatakana( final Integer aValue )
	{
		if( 0 == aValue ) {
			return "イチ";
		}

		String[] cardinal = {"ゼロ"  , "イチ", "ニ" , "サン" , "ヨン" , "ゴ" , "ロク" , "ナナ" , "ハチ" , "キュウ" };
		String[] baseUnit = { "ジュウ", "ヒャク" , "セン" };
		String[] unit = { "マン", "オク" , "チョウ", "ケイ" , "ガイ" , "ジョ" , "ジョウ" , "コウ" , "カン" , "セイ" , "サイ" , "ゴク" , "ゴウガシャ" , "アソウギ" , "ナユタ", "フカシギ", "ムリョウタイスウ" };

		HashMap< Integer , String> cardinalIrregularMap = new HashMap< Integer , String>();
		cardinalIrregularMap.put( 6 , "ロッ" );
		cardinalIrregularMap.put( 8 , "ハッ" );

		HashMap< Integer , String> baseUnitIrregularMap = new HashMap< Integer , String>();
		baseUnitIrregularMap.put( 1 , "ビャク" );
		baseUnitIrregularMap.put( 2 , "ゼン" );

		// 数値データを文字列の配列型へ変更する
		StringBuffer numString = new StringBuffer( String.valueOf(aValue) );
		int digit = numString.length();
		ArrayList<String> numStringArray = new ArrayList<String>();
		for( int atIndex = 0 ; atIndex < digit ; ++atIndex ) {
			numStringArray.add( String.valueOf( numString.charAt( atIndex ) ) );
		}

		// 対象文字列を日本語変換用unit用に桁分割を行う
		StringBuffer reverseSb = numString.reverse();
		final String SEPARATE_WORD = ",";
		final int BLOCK_SEPARATE_INDEX = 4;
		int insOffset = 0;
		for( int separateIndex = 1 ;  separateIndex <= digit; ++separateIndex )  {
			if( 0  == (separateIndex % BLOCK_SEPARATE_INDEX ) ) {
				reverseSb.insert( separateIndex +  insOffset,   SEPARATE_WORD );
				insOffset++;
			}
		}

		// 文字列変換処理
		ArrayList<String> blockStringArray = new ArrayList<String>( Arrays.asList( reverseSb.toString().split(SEPARATE_WORD) ) );
		String hiraganaString = new String();
		int unitCount = 0;
		int baseUnitCount = 0;
		for( String block : blockStringArray ) {
			StringBuilder sb = new StringBuilder(block);
			String unitWord = "";
			String tmpString = "";
			for( int stringCnt = 0 ; stringCnt < sb.length() ; ++stringCnt  ) {
				int wordNum = Integer.parseInt(String.valueOf(  sb.charAt( stringCnt ) ) );
				String baseUnitWord = "";
				String cardinalWord = "";
				if( 0 != wordNum ) {
					if(  0 != baseUnitCount ) {
						baseUnitWord = baseUnit[baseUnitCount - 1];
						// イレギュラーケース（桁によって呼び名が変わるもの )
						if( ( 3 == wordNum ) && ( ( 2 ==baseUnitCount )  || ( 3 ==baseUnitCount ) ) ) { // 3 の場合 千と百の位の時
							if (baseUnitIrregularMap.containsKey( baseUnitCount - 1 ) ) {
								baseUnitWord = baseUnitIrregularMap.get( baseUnitCount - 1 );
							}
						}
					}
					if( 1 == wordNum && 0 != baseUnitCount ) {
						cardinalWord = "";
					} else {
						cardinalWord = cardinal[wordNum];
						// イレギュラーケース（桁によって呼び名が変わるもの )
						if( ( ( 6 == wordNum ) && ( 2 ==baseUnitCount ) )  ||                             // 6 の場合 百の位の時
							  ( 8 == wordNum ) && ( ( 2 ==baseUnitCount )  || ( 3 ==baseUnitCount ) ) ) { // 8 の場合 千と百の位の時
							if (cardinalIrregularMap.containsKey(wordNum) ) {
								cardinalWord = cardinalIrregularMap.get(wordNum);
							}
						}
					}
					tmpString = cardinalWord + baseUnitWord + tmpString;
				}
				baseUnitCount++;
			}
			if(  0 != unitCount ) {
				unitWord = unit[unitCount - 1];
			}
			hiraganaString = tmpString + unitWord + hiraganaString;
			baseUnitCount = 0;
			tmpString = "";
			unitCount++;
		}
		return hiraganaString;
	}

	/**
	 *  数値を全角数値の文字列へ変換する
	 */
	private String toIntegerToZenkaku( final Integer aValue ) {
		String strValue = String.valueOf(aValue);
		StringBuilder sb = new StringBuilder( strValue) ;
		for (int strIndex = 0; strIndex < strValue.length(); strIndex++) {
			char strAt = strValue.charAt(strIndex);
			if (strAt >= '0' && strAt <= '9') {
				sb.setCharAt(strIndex, (char)(strAt - '0' + '０'));
			}
		}
		return sb.toString();
	}

}
