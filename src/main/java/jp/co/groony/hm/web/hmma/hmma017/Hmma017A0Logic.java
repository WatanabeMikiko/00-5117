package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

public class Hmma017A0Logic extends Hmma017Logic {

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;


	/**
	 * 未収顧客の数を取得
	 *
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta			売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @param haUserId						販促ユーザー
	 * @param isLimitedDisplayKokyaku1		限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
	 * @return 件数
	 */
	public int getHirePurchaseCnt(Integer companyCd, String kashiramoji, String kyaNameCond, String kyaKaiinNoCond, boolean zandakaZeroFlg
			,Integer schTotalSta,Integer schTotalEnd
			,Integer schPaidTotalSta,Integer schPaidTotalEnd
			,Integer schReceivableSta,Integer schReceivableEnd
			,Date schSadOpenDateSta,Date schSadOpenDateEnd
			,Date schHandselDateSta,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
			,Timestamp schEndMonth
			,String haUserId, Integer officeCd, boolean isLimitedDisplayKokyaku1
		){

		Integer cnt = 0;
		cnt = hirePurchaseDao.selectAcountsReceivableKokyakuCount(
				companyCd,kashiramoji,kyaNameCond, kyaKaiinNoCond, zandakaZeroFlg
				,schTotalSta,schTotalEnd
				,schPaidTotalSta,schPaidTotalEnd
				,schReceivableSta,schReceivableEnd
				,schSadOpenDateSta,schSadOpenDateEnd
				,schHandselDateSta,schHandselDateEnd
				,schReceivableLastUpdateSta,schReceivableLastUpdateEnd
				,schLastReceivableDateSta,schLastReceivableDateEnd
				,schEndMonth
				,haUserId, officeCd, isLimitedDisplayKokyaku1
				);
		return cnt;
	}

	/**
	 * 未収顧客の数を取得
	 * @param companyCd								会社コード
	 * @param kashiramoji							頭文字
	 * @param kyaNameCond							顧客名
	 * @param kyaKaiinNoCond						会員番号
	 * @param dcf									offset
	 * @param dct									limit
	 * @param zandakaZeroFlg						売掛金残高なし
	 * @param schTotalSta017A0						売掛金合計 開始
	 * @param schTotalEnd017A0						売掛金合計 終了
	 * @param schPaidTotalSta017A0					入金額合計 開始
	 * @param schPaidTotalEnd017A0					入金額合計 終了
	 * @param schReceivableSta017A0					売掛金総残高 開始
	 * @param schReceivableEnd017A0					売掛金総残高 終了
	 * @param schSadOpenDateSta017A0				初回掛発生日 開始
	 * @param schSadOpenDateEnd017A0				初回掛発生日 終了
	 * @param schHandselDateSta017A0				初回入金日 開始
	 * @param schHandselDateEnd017A0				初回入金日 終了
	 * @param schReceivableLastUpdateSta017A0		最終入金日 開始
	 * @param schReceivableLastUpdateEnd017A0		最終入金日 終了
	 * @param schLastReceivableDateSta017A0			最終掛発生日 開始
	 * @param schLastReceivableDateEnd017A0			最終掛発生日 終了
	 * @param schEndMonth							n月時点
	 * @param haUserId								販促ユーザー
	 * @param isLimitedDisplayKokyaku1				限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
	 * @return 未収顧客リスト
	 */
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuList(
			Integer companyCd,
			String kashiraMoji,
			String kyaNameCond,
			String kyaKaiinNoCond,
			String sortType017A0,
			int dcf,
			int dct
			,boolean zandakaZeroFlg
			,Integer schTotalSta,Integer schTotalEnd
			,Integer schPaidTotalSta,Integer schPaidTotalEnd
			,Integer schReceivableSta,Integer schReceivableEnd
			,Date schSadOpenDateSta,Date schSadOpenDateEnd
			,Date schHandselDateSta,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
			,Timestamp schEndMonth
			,String haUserId, Integer officeCd, boolean isLimitedDisplayKokyaku1
		) {

			int from = 0;
			int to = 0;

			if(dcf > 0) {
				from = (dcf-1);
				to = (dct-dcf+1);
			}

			List<HirePurchaseDto> hpDto ;
			hpDto = hirePurchaseDao.selectAcountsReceivableKokyakuListForDisp(
					companyCd,
					kashiraMoji,
					kyaNameCond,
					kyaKaiinNoCond,
					sortType017A0,
					from,
					to
					,zandakaZeroFlg
					,schTotalSta,schTotalEnd
					,schPaidTotalSta,schPaidTotalEnd
					,schReceivableSta,schReceivableEnd
					,schSadOpenDateSta,schSadOpenDateEnd
					,schHandselDateSta,schHandselDateEnd
					,schReceivableLastUpdateSta,schReceivableLastUpdateEnd
					,schLastReceivableDateSta,schLastReceivableDateEnd
					,schEndMonth
					,haUserId, officeCd, isLimitedDisplayKokyaku1
			);

			return hpDto;

	}

	/**
	 * 顧客CDを会員NOから取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public Integer getKokyakuCdByKyaNo(Integer companyCd, String kaiinNo){

		Integer ret = 0;
		ret = this.hirePurchaseDao.getKokyakuCdByKaiinNo(companyCd, kaiinNo);
		return ret;
	}

	/**
	 * 顧客情報を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public Integer getKyaNameByKyaNo(Integer companyCd, String kaiinNo){

		Integer ret = 0;
		ret = this.hirePurchaseDao.getKokyakuCdByKaiinNo(companyCd, kaiinNo);
		return ret;
	}

	/**
	 * クレジットカード消込使用状態取得
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}

	/**
	 * 全売掛商品リストを取得する
	 *
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta				売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @param haUserId						販促ユーザー
	 * @param isLimitedDisplayKokyaku1		限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
	 * @return 全売掛商品リスト
	 */
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuGoodsList(
			Integer companyCd,
			String kashiraMoji,
			String kyaNameCond,
			String kyaKaiinNoCond,
			String sortType017A0,
			boolean zandakaZeroFlg
			,Integer schTotalSta,Integer schTotalEnd
			,Integer schPaidTotalSta,Integer schPaidTotalEnd
			,Integer schReceivableSta,Integer schReceivableEnd
			,Date schSadOpenDateSta,Date schSadOpenDateEnd
			,Date schHandselDateSta,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
			,Timestamp schEndMonth,String haUserId, boolean isLimitedDisplayKokyaku1
		) {

		List<HirePurchaseDto> hpDto ;
		hpDto = hirePurchaseDao.selectAcountsReceivableKokyakuGoodsList(
				companyCd, kashiraMoji, kyaNameCond, kyaKaiinNoCond, sortType017A0, zandakaZeroFlg
				,schTotalSta,schTotalEnd
				,schPaidTotalSta,schPaidTotalEnd
				,schReceivableSta,schReceivableEnd
				,schSadOpenDateSta,schSadOpenDateEnd
				,schHandselDateSta,schHandselDateEnd
				,schReceivableLastUpdateSta,schReceivableLastUpdateEnd
				,schLastReceivableDateSta,schLastReceivableDateEnd
				,schEndMonth
				,haUserId,isLimitedDisplayKokyaku1
				);
		return hpDto;
	}

	/**
	 * 全売掛商品件数を取得する
	 *
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta				売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @param haUserId								販促ユーザー
	 * @param isLimitedDisplayKokyaku1				限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
	 * @return 件数
	 */
	public int selectAcountsReceivableKokyakuGoodsCnt(
			Integer companyCd
			,String kashiraMoji
			,String kyaNameCond
			,String kyaKaiinNoCond
			,boolean zandakaZeroFlg
			,Integer schTotalSta
			,Integer schTotalEnd
			,Integer schPaidTotalSta
			,Integer schPaidTotalEnd
			,Integer schReceivableSta
			,Integer schReceivableEnd
			,Date schSadOpenDateSta
			,Date schSadOpenDateEnd
			,Date schHandselDateSta
			,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta
			,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta
			,Date schLastReceivableDateEnd
			,Timestamp schEndMonth
			,String haUserId, boolean isLimitedDisplayKokyaku1
		) {

		return hirePurchaseDao.selectAcountsReceivableKokyakuGoodsCnt(
				companyCd
				,kashiraMoji
				,kyaNameCond
				,kyaKaiinNoCond
				,zandakaZeroFlg
				,schTotalSta
				,schTotalEnd
				,schPaidTotalSta
				,schPaidTotalEnd
				,schReceivableSta
				,schReceivableEnd
				,schSadOpenDateSta
				,schSadOpenDateEnd
				,schHandselDateSta
				,schHandselDateEnd
				,schReceivableLastUpdateSta
				,schReceivableLastUpdateEnd
				,schLastReceivableDateSta
				,schLastReceivableDateEnd
				,schEndMonth
				,haUserId,isLimitedDisplayKokyaku1
				);
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd) throws ParseException {

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		Timestamp minContractDate = this.hirePurchaseDao.selectMinHandselDate(companyCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == minContractDate ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( minContractDate, HmConst.FORMAT_YYYY));
		}
		//現月の1日を取得
		int thisYear = Integer.valueOf(GrDate.dateToStr( GrDate.addDate(GrDate.getSysDate(), -1), HmConst.FORMAT_YYYY));//Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));

		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }

		return formList;
	}
}
