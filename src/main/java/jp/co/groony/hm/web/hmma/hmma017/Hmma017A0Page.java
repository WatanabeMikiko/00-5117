/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 未払い顧客一覧
 * @author t.minamikawa
 *
 */
public class Hmma017A0Page extends Hmma017Page{
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma017_hmma017A0";

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;
	/**
	 * 売掛金支払履歴DAO
	 */
	public HirePurchaseDto hirePurchaseDto;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 基本検索名(頭文字)
	 */
	public final String SEARCH_NAME_KASHIRA_MOJI = "五十音";
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 検索項目（売掛金合計 開始）
	 */
	@SubapplicationScope
	public Integer schTotalSta017A0;
	/**
	 * 検索項目（売掛金合計 終了）
	 */
	@SubapplicationScope
	public Integer schTotalEnd017A0;
	/**
	 * 検索項目（入金額合計 開始）
	 */
	@SubapplicationScope
	public Integer schPaidTotalSta017A0;
	/**
	 * 検索項目（入金額合計 終了）
	 */
	@SubapplicationScope
	public Integer schPaidTotalEnd017A0;
	/**
	 * 検索項目（売掛金総残高 開始）
	 */
	@SubapplicationScope
	public Integer schReceivableSta017A0;
	/**
	 * 検索項目（売掛金総残高 終了）
	 */
	@SubapplicationScope
	public Integer schReceivableEnd017A0;
	/**
	 * 検索項目（初回掛発生日 開始）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schSadOpenDateSta017A0;
	/**
	 * 検索項目（初回掛発生日 終了）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schSadOpenDateEnd017A0;
	/**
	 * 検索項目（初回入金日 開始）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schHandselDateSta017A0;
	/**
	 * 検索項目（初回入金日 終了）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schHandselDateEnd017A0;
	/**
	 * 検索項目（最終入金日 開始）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schReceivableLastUpdateSta017A0;
	/**
	 * 検索項目（最終入金日 終了）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schReceivableLastUpdateEnd017A0;
	/**
	 * 検索項目（最終掛発生日 開始）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schLastReceivableDateSta017A0;
	/**
	 * 検索項目（最終掛発生日 終了）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date schLastReceivableDateEnd017A0;
	/**
	 * 所属店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKokyakuOfficeCdItems;
	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;
	/**
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧
	 */
	@PageScope
	public List<HirePurchaseDto> hirePurchaseItems;

	/**
	 * 顧客一覧のIndex
	 */
	public int hirePurchaseIndex;

	/**
	 * 一覧表示項目（会員番号）
	 */
	@SubapplicationScope
	public String kaiinNo;
	/**
	 * 一覧表示項目（公開会員番号）
	 */
	@SubapplicationScope
	public String publicKaiinNo;
	/**
	 * 一覧表示項目（顧客名) ※null排除、表示用
	 */
	@PageScope
	public String kyaName;

	/**
	 * 一覧表示項目（売掛金残高）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivable;

	/**
	 * 一覧表示項目（頭金支払日）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp handselDate;
	/**
	 * 一覧表示項目（前回入金日）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp receivableLastUpdate;
	/**
	 * 一覧表示項目（前回入金日）017A1への引渡し用
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp titleReceivableLastUpdate;
	/**
	 * 一覧表示項目(担当者)
	 */
	@PageScope
	public String regUser;

	/**
	 * 一覧表示項目(売掛金合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer total;

	/**
	 * 一覧表示項目(入金額合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer paidTotal;

	/**
	 * 一覧表示項目（初回掛発生日）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date sadOpenDate;

	/**
	 * 一覧表示項目（最終掛発生日）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp lastReceivableDate;

	/**
	 * 顧客一覧の顧客区分個人フラグ
	 */
	@SubapplicationScope
	public boolean kojinFlg;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit017A0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit017A0Index;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * テンプレート一覧画面のソートタイプ(集計ページパラメータ)
	 */
	@SubapplicationScope
	public String sortType017A0;

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;
	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;
	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;
	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;
	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 項目表示フラグ
	 */
	@SubapplicationScope
	public boolean delDispFlg;
	/**
	 * 詳細検索条件設定フラグ
	 */
	@SubapplicationScope
	public boolean syousaiFlg;

	/**
	 * 詳細画面戻りフラグ(true:詳細画面からのリンクの為検索しない。)
	 */
	@PageScope
	public boolean syousaiBackFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * 50音検索の表示
	 */
	@PageScope
	public boolean dropDownS50Flg;

	/**
	 * 売上に関する絞り込み検索の表示
	 */
	@PageScope
	public boolean dropDownSSalesFlg;

	/**
	 * その他絞り込み検索の表示
	 */
	@PageScope
	public boolean dropDownSOtherFlg;

	/**
	 * 顧客グループ検索の表示
	 */
	@PageScope
	public boolean dropDownSGroupFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

	/**
	 * 月間リスト選択した事を示すフラグ
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 売上管理編集権限フラグ
	 */
	@PageScope
	public boolean authUriageEdit;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017A0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017A0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017A0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017A0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg017A0;

	/**
	 * １ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit017A0;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma017A0Logic hmma017A0Logic;

	/**
	 * 商品共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

	@SubapplicationScope
	public int pageNum017A0;

	/**
	 * 売掛会計詳細画面 売掛商品一覧のページ番号
	 */
	@SubapplicationScope
	public int pageNum017A1;

	/**
	 * CSV tempフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpFolder = "";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//1ページのデータ件数リストの設定
		this.pageLimit017A0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma017A0Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

		//デフォルトソート
		if(GrStr.isBlank(this.sortType017A0)){
			this.sortType017A0= HmConst.SORT_KYANAME_ASC;
		}

		List<FormListDto> officeList = this.hmma017A0Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
		// 所属店舗リストの取得
		this.schKokyakuOfficeCdItems = new ArrayList<FormListDto>(officeList);
		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (officeList.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		if (this.singleOffice) this.schOfficeName = officeList.get(0).getLabel();

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma017A0Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		//売掛商品一覧のページ番号をクリア
		this.pageNum017A1 = 0;

		// 年リスト取得
		this.yearItems = this.hmma017A0Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		// 初期年取得(現年)
		if( null == this.year )
			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy"));
		// 初期月取得(現月)
		if( null == this.month )
			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "MM"));

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//クレジットカード消込 表示判定
		this.crDspFlg = this.hmma017A0Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		//売上管理－追加・編集・削除権限取得
		this.authUriageEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_URIAGE, HmConst.FUNC_CD_URIAGE_EDIT);

		//ブラウザで一覧表示完了前に別画面に遷移するとpageLimit017A0がnullになる
		//pageLimit017A0は必須なのでエラーになるからデフォルトで10入れとく
		if (GrStr.isBlank(this.pageLimit017A0)) {
			this.pageLimit017A0 = "10";
		}

		if(null == this.hirePurchaseItems){
			//初期検索
			this.serch(false);
		} else {
    		// カレンダー日付選択時処理
    		if( true == this.monthlySelected ) {
    			this.serch(true);
    		}
		}

		this.monthlySelected = false;

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page017A0 == null ? 0 : this.page017A0;
		this.clkPrevFlg = this.clkPrevFlg017A0 == null ? false : this.clkPrevFlg017A0;
		this.clkNextFlg = this.clkNextFlg017A0 == null ? false : this.clkNextFlg017A0;
		this.clkLastFlg = this.clkLastFlg017A0 == null ? false : this.clkLastFlg017A0;
		this.lastPageNum = this.lastPageNum017A0 == null ? 0 : this.lastPageNum017A0;

		this.page017A0 = null;
		this.clkPrevFlg017A0 = null;
		this.clkNextFlg017A0 = null;
		this.clkLastFlg017A0 = null;
		this.lastPageNum017A0 = null;
	}


	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {

		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}

		//基本検索項目
		if (!GrStr.isBlank(this.kashiraMoji)) {
			this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		}
		// データ検索
		this.serch( true );

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		Integer officeCd = null;
		if (this.schKokyakuOfficeCd != null) officeCd = Integer.parseInt(this.schKokyakuOfficeCd);

		// 全件数取得
		this.allDataCnt = this.hmma017A0Logic.getHirePurchaseCnt(
				hansokuUserDto.getCompanyCd()
				,this.kashiraMoji
				,this.kyaNameCond
				,this.schKyaKaiinNo
				,this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,officeCd																		//顧客所属店舗
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);


		// 顧客一覧の取得（ページ単位）
		this.hirePurchaseItems = this.hmma017A0Logic.selectAcountsReceivableKokyakuList(
				hansokuUserDto.getCompanyCd()
				,this.kashiraMoji
				,this.kyaNameCond
				,this.schKyaKaiinNo
				,this.sortType017A0
				,this.dispCntFrom
				,this.dispCntTo
				,this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,officeCd																		//顧客所属店舗
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);

		//顧客一覧リンク制御　09-06-22 個人フラグリスト取得時制御に変更
		if( !HmConst.KYA_KBN_KOJIN.equals(this.kyaKbn) ){
			this.kojinFlg = true;
		}else{
			this.kojinFlg = false;
		}

		//ページ維持項目セット
		this.pageBackUp();

	}

	/**
	 * n月末を取得
	 * 当月の場合はnull、それ以外は+1ヶ月した1日を返す
	 *
	 * @return
	 */
	private Timestamp getSchEndMonth() {

		if (GrDate.getNowYear() == this.year && GrDate.getNowMonth() == this.month) {
			return null;
		} else {
			//+1ヶ月した1日を返す
			return GrDate.addMonthTs(GrDate.dateToTimestamp(GrDate.changeDate(this.year, this.month, 1)), 1);
		}
	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp(){

		//ページ維持項目ＤＴＯnull対策
		if( null == this.pageBackUpDto )this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 売掛金残高ソートボタン処理
	 * @return
	 */
	public Class<?> doZandakaSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_ZANDAKA_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_ZANDAKA_DESC : HmConst.SORT_ZANDAKA_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 売掛金残高ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getZandakaSortAscStyle(){

		return true == HmConst.SORT_ZANDAKA_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 売掛金残高ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getZandakaSortDescStyle(){

		return true == HmConst.SORT_ZANDAKA_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 頭金支払日ソートボタン処理
	 * @return
	 */
	public Class<?> doHandselDateSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_HANDSEL_DATE_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_HANDSEL_DATE_DESC : HmConst.SORT_HANDSEL_DATE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 頭金支払日ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHandselDateSortAscStyle(){

		return true == HmConst.SORT_HANDSEL_DATE_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 頭金支払日ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHandselDateSortDescStyle(){

		return true == HmConst.SORT_HANDSEL_DATE_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 最終入金日ソートボタン処理
	 * @return
	 */
	public Class<?> doPaymentDaySort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_LAST_PAYMENT_DATE_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_LAST_PAYMENT_DATE_DESC : HmConst.SORT_LAST_PAYMENT_DATE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 最終入金日ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaymentDaySortAscStyle(){

		return true == HmConst.SORT_LAST_PAYMENT_DATE_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 最終入金日ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaymentDaySortDescStyle(){

		return true == HmConst.SORT_LAST_PAYMENT_DATE_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 売掛金合計ソートボタン処理
	 * @return
	 */
	public Class<?> doTotalSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_HIREPURCHASE_TOTAL_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_HIREPURCHASE_TOTAL_DESC : HmConst.SORT_HIREPURCHASE_TOTAL_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 売掛金合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortAscStyle(){

		return true == HmConst.SORT_HIREPURCHASE_TOTAL_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 売掛金合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortDescStyle(){

		return true == HmConst.SORT_HIREPURCHASE_TOTAL_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 入金額合計ソートボタン処理
	 * @return
	 */
	public Class<?> doPaidTotalSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_PAID_TOTAL_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_PAID_TOTAL_DESC : HmConst.SORT_PAID_TOTAL_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 入金額合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaidTotalSortAscStyle(){

		return true == HmConst.SORT_PAID_TOTAL_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 入金額合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPaidTotalSortDescStyle(){

		return true == HmConst.SORT_PAID_TOTAL_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 初回掛発生日合計ソートボタン処理
	 * @return
	 */
	public Class<?> doFirstReceivableDateSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_FIRST_RECEIVABLE_DATE_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_FIRST_RECEIVABLE_DATE_DESC : HmConst.SORT_FIRST_RECEIVABLE_DATE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 初回掛発生日合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getFirstReceivableDateSortAscStyle(){

		return true == HmConst.SORT_FIRST_RECEIVABLE_DATE_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 初回掛発生日合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getFirstReceivableDateSortDescStyle(){

		return true == HmConst.SORT_FIRST_RECEIVABLE_DATE_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 入金額合計ソートボタン処理
	 * @return
	 */
	public Class<?> doLastReceivableDateSort() throws Exception {

		// データ検索
		this.sortType017A0 = true == HmConst.SORT_LAST_RECEIVABLE_DATE_ASC.equals( this.sortType017A0 ) ? HmConst.SORT_LAST_RECEIVABLE_DATE_DESC : HmConst.SORT_LAST_RECEIVABLE_DATE_ASC;
		this.serch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 入金額合計ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLastReceivableDateSortAscStyle(){

		return true == HmConst.SORT_LAST_RECEIVABLE_DATE_ASC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 入金額合計ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLastReceivableDateSortDescStyle(){

		return true == HmConst.SORT_LAST_RECEIVABLE_DATE_DESC.equals( this.sortType017A0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);

		//初期表示100件にSET
//		this.setPageLimit("100");

		return Hmma017A0Page.class;
	}
	/**
	 * 未払い商品一覧ページ遷移
	 * @return
	 */
	public Class<?> doHmma017A1() {
		this.titleReceivableLastUpdate = this.hirePurchaseItems.get(this.hirePurchaseIndex).getReceivableLastUpdate();
		this.kaiinNo = this.hirePurchaseItems.get(this.hirePurchaseIndex).getKaiinNo();
		this.publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);
		this.kokyakuCd = this.reGetkokyakuCd(this.hansokuUserDto.getCompanyCd(), this.kaiinNo);

		//初期表示100件にSET
//		this.setPageLimit("100");

		return Hmma017A1Page.class;
	}

	/**
	 * 売上管理Top
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {
		return Hmma021E1Page.class;
	}

	/**
	 * 売掛入金画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma017A9() {
		return Hmma017A9Page.class;
	}


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum017A0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum017A0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit017A0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017A0 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String gethirePurchaserowStyleClass() {
		String ret = "";

		//偶数行
		if(( this.hirePurchaseIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A0','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017A0','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017A0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('017A0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('017A0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A0Form:pageLimit017A0Items:" + this.pageLimit017A0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017A0Items.get( this.pageLimit017A0Index );

		this.pageLimit017A0 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017A0Items.get( this.pageLimit017A0Index );

		if( null == this.pageLimit017A0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017A0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.hirePurchaseItems.get(this.hirePurchaseIndex).getKyaName())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * リンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma017A1LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017A0Form:hirePurchaseItems:" + this.hirePurchaseIndex + ":doHmma017A1');";
	}

	/**
	 * リンク項目オンクリックイベント
	 * @return
	 */
	public String getDoHmma01703LinkOnclick() {

		String ret = null;

		//顧客情報取得
		HirePurchaseDto hirePurchaseDto = this.hirePurchaseItems.get(this.hirePurchaseIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(hirePurchaseDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + hirePurchaseDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + hirePurchaseDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}

		return ret;
	}

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		if (schKokyakuGroupCode != null && tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
    			return "";
    		}
    		return 	"linkSubmit('includeChildBody:hmma017A0Form:schKokyakuKanriGroupDtoItems:" + this.schKokyakuKanriGroupDtoIndex + ":doKokyakuGrpOpenSearch');";
		}
		return "";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

	/*
	 * 顧客コード取得
	 */
	private Integer reGetkokyakuCd(Integer companyCd, String kaiinNo) {
		Integer kokyakuCd;
		kokyakuCd = this.hmma017A0Logic.getKyaNameByKyaNo(companyCd, kaiinNo);
		return kokyakuCd;

	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.hirePurchaseItems == null || this.hirePurchaseItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.hirePurchaseItems.get(this.hirePurchaseIndex).getKaiinNo());
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		int max = hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "hmma017A0.kokyaku.csv.limit");
		Integer officeCd = null;
		if (this.schKokyakuOfficeCd != null) officeCd = Integer.parseInt(this.schKokyakuOfficeCd);

		// 全件数取得
		int cnt = this.hmma017A0Logic.getHirePurchaseCnt(
				hansokuUserDto.getCompanyCd(), this.kashiraMoji, this.kyaNameCond, this.schKyaKaiinNo, this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,officeCd																		//顧客所属店舗
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);
		if (cnt > max) {
			String args[] = {String.valueOf(max)};
			throw new SRuntimeException("Eapp117p",args);
		}

		// 全件取得
		List<HirePurchaseDto> exList = this.hmma017A0Logic.selectAcountsReceivableKokyakuList(
				hansokuUserDto.getCompanyCd(),
				this.kashiraMoji,
				this.kyaNameCond,
				this.schKyaKaiinNo,
				this.sortType017A0,
				0,
				0
				,this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,officeCd																		//顧客所属店舗
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);

		this.exportCSV(
				this.tmpFolder,
				exList);
	}

	/**
	 * CSVを生成する
	 * @param tmpFolder
	 * @param srthItems
	 */
	private void exportCSV(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		// データ書き込み
		this.createCsvFile(tmpFolder, srthItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * CSVファイルにデータを書き込む
	 * @param tmpFolder
	 * @param srthItems
	 * @throws IOException
	 */
	private void createCsvFile(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("会員番号");
		ttmpLine.add("顧客名");
		ttmpLine.add("売上合計");
		ttmpLine.add("入金額合計");
		ttmpLine.add("売掛金総残高");
		ttmpLine.add("初回掛発生日");
		ttmpLine.add("初回入金日");
		ttmpLine.add("最終入金日");
		ttmpLine.add("最終掛発生日");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;
		for(HirePurchaseDto item : srthItems) {
			tmpLine = new ArrayList<String>();	//1行

			// 会員番号
			String publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), item.getKaiinNo());
			tmpLine.add(publicKaiinNo);
			// 顧客名
			tmpLine.add(item.getKyaName());
			// 売掛金合計
			tmpLine.add(String.valueOf(item.getTotal()));
			// 入金額合計
			tmpLine.add(String.valueOf(item.getPaidTotal()));
			// 売掛金残高
			tmpLine.add(String.valueOf(item.getReceivable()));
			// 初回掛発生日
			tmpLine.add(GrDate.dateToStr(item.getSadOpenDate(), "yyyy/MM/dd"));
			// 初回入金日
			tmpLine.add(GrDate.dateToStr(item.getHandselDate(), "yyyy/MM/dd"));
			// 最終入金日
			tmpLine.add(GrDate.timestampToStr(item.getReceivableLastUpdate(), "yyyy/MM/dd"));
			// 最終掛発生日
			tmpLine.add(GrDate.timestampToStr(item.getLastReceivableDate(), "yyyy/MM/dd"));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 全売掛商品エクスポート
	 * @throws IOException
	 */
	public void doGoodsExport() throws IOException {

		int max = hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "hmma017A0.goods.csv.limit");
		// 全件数取得
		int cnt = this.hmma017A0Logic.selectAcountsReceivableKokyakuGoodsCnt(
				hansokuUserDto.getCompanyCd()
				,this.kashiraMoji
				,this.kyaNameCond
				,this.schKyaKaiinNo
				,this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
				);
		if (cnt > max) {
			String args[] = {String.valueOf(max)};
			throw new SRuntimeException("Eapp117q",args);
		}

		// 全件取得
		List<HirePurchaseDto> exList =
		this.hmma017A0Logic.selectAcountsReceivableKokyakuGoodsList(
				hansokuUserDto.getCompanyCd()
				,this.kashiraMoji
				,this.kyaNameCond
				,this.schKyaKaiinNo
				,this.sortType017A0
				,this.schZandakaZeroFlg017A0
				,this.schTotalSta017A0,this.schTotalEnd017A0									//売掛金合計
				,this.schPaidTotalSta017A0,this.schPaidTotalEnd017A0							//入金額合計
				,this.schReceivableSta017A0,this.schReceivableEnd017A0							//売掛金総残高
				,this.schSadOpenDateSta017A0,this.schSadOpenDateEnd017A0						//初回掛発生日
				,this.schHandselDateSta017A0,this.schHandselDateEnd017A0						//初回入金日
				,this.schReceivableLastUpdateSta017A0,this.schReceivableLastUpdateEnd017A0		//最終入金日
				,this.schLastReceivableDateSta017A0,this.schLastReceivableDateEnd017A0			//最終掛発生日
				,this.getSchEndMonth()															//n月時点
				,this.hansokuUserDto.getHaUserId()												//販促ユーザーＩＤ
				,this.isLimitedDisplayKokyaku1() & this.affiliationNotAllOffice					//限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
			);

		this.exportGoodsCSV(
				this.tmpFolder,
				exList);
	}

	/**
	 * 全売掛商品CSVを生成する
	 * @param tmpFolder
	 * @param srthItems
	 */
	private void exportGoodsCSV(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		// データ書き込み
		this.createGoodsCsvFile(tmpFolder, srthItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * 全売掛商品CSVファイルにデータを書き込む
	 * @param tmpFolder
	 * @param srthItems
	 * @throws IOException
	 */
	private void createGoodsCsvFile(String tmpFolder, List<HirePurchaseDto> srthItems) throws IOException {
		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////
		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("会員番号");
		ttmpLine.add("顧客名");
		ttmpLine.add("売上合計");
		ttmpLine.add("入金額合計");
		ttmpLine.add("売掛金総残高");
		ttmpLine.add("初回掛発生日");
		ttmpLine.add("初回入金日");
		ttmpLine.add("最終入金日");
		ttmpLine.add("最終掛発生日");
		ttmpLine.add("購入店舗名");
		ttmpLine.add("商品コード");
		ttmpLine.add("商品名");
		ttmpLine.add("金額");
		ttmpLine.add("数量");
		ttmpLine.add("合計金額");
		ttmpLine.add("購入日");
		ttmpLine.add("頭金");
		ttmpLine.add("売掛金");
		ttmpLine.add("初回入金日");
		ttmpLine.add("売掛入金済回数");
		ttmpLine.add("入金合計");
		ttmpLine.add("最終入金日");
		ttmpLine.add("売掛金残高");
		ttmpLine.add("契約担当");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		Integer kokyakuCd = Integer.MIN_VALUE;
		List<String> tmpLine = null;
		for(HirePurchaseDto item : srthItems) {
			tmpLine = new ArrayList<String>();	//1行

			if (!kokyakuCd.equals(item.getKokyakuCd())) {
				// 会員番号
				String publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), item.getKaiinNo());
				tmpLine.add(publicKaiinNo);
				// 顧客名
				tmpLine.add(item.getKyaName());
				// 売掛金合計
				tmpLine.add(String.valueOf(item.getKokyakuTotal()));
				// 入金額合計
				tmpLine.add(String.valueOf(item.getKokyakuPaidTotal()));
				// 売掛金残高
				tmpLine.add(String.valueOf(item.getKokyakuReceivable()));
				// 初回掛発生日
				tmpLine.add(GrDate.dateToStr(item.getKokyakuSadOpenDate(), "yyyy/MM/dd"));
				// 初回入金日
				tmpLine.add(GrDate.dateToStr(item.getKokyakuHandselDate(), "yyyy/MM/dd"));
				// 最終入金日
				tmpLine.add(GrDate.timestampToStr(item.getKokyakuReceivableLastUpdate(), "yyyy/MM/dd"));
				// 最終掛発生日
				tmpLine.add(GrDate.timestampToStr(item.getKokyakuLastReceivableDate(), "yyyy/MM/dd"));

				kokyakuCd = item.getKokyakuCd();
			} else {
				// 会員番号
				tmpLine.add("");
				// 顧客名
				tmpLine.add("");
				// 売掛金合計
				tmpLine.add("");
				// 入金額合計
				tmpLine.add("");
				// 売掛金残高
				tmpLine.add("");
				// 初回掛発生日
				tmpLine.add("");
				// 初回入金日
				tmpLine.add("");
				// 最終入金日
				tmpLine.add("");
				// 最終掛発生日
				tmpLine.add("");
			}

			// 購入店舗名
			tmpLine.add(item.getOfName());
			// 商品コード
//			String publicGoodsCd = this.goodsLogic.getPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), item.getGoodsId());
//			tmpLine.add(publicGoodsCd);
			tmpLine.add(item.getGdsPublicGoodsCd());
			// 商品名
			tmpLine.add(item.getGoodsName());
			// 金額
			tmpLine.add(String.valueOf(item.getGoodsPrice()));
			// 数量
			tmpLine.add(String.valueOf(item.getAmount()));
			// 合計金額
			tmpLine.add(String.valueOf(item.getTotal()));
			// 購入日
			tmpLine.add(GrDate.dateToStr(item.getSadOpenDate(), "yyyy/MM/dd"));
			// 頭金
			tmpLine.add(String.valueOf(item.getHandsel()));
			// 売掛金
			tmpLine.add(String.valueOf(item.getAccountsReceivable()));
			// 初回入金日
			tmpLine.add(GrDate.timestampToStr(item.getHandselDate(), "yyyy/MM/dd"));
			// 売掛入金済回数
			tmpLine.add(String.valueOf(item.getPaidCount()));
			// 入金合計
			tmpLine.add(String.valueOf(item.getDspPaidTotal()));
			// 最終入金日
			tmpLine.add(GrDate.timestampToStr(item.getReceivableLastUpdate(), "yyyy/MM/dd"));
			// 売掛金残高
			tmpLine.add(String.valueOf(item.getReceivable()));
			// 契約担当
			tmpLine.add(item.getSalesGoodsTantouName());

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}

	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;

	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma017A0Form'," + this.label + ",12)";
	}

	/**
	 * 指定月
	 *
	 * @return
	 */
	public String gettargetMonth() {
		return String.format("%1$04d", this.year) + "/" + String.format("%1$02d", this.month);
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		Date workDate = GrDate.changeDate(this.year, this.month, 1);
//		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return false;
//		}else{
//			return true;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0){
			return false;
		}else{
			return true;
		}

	}
}
