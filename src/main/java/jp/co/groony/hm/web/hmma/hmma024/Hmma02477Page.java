/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 販売済チャージチケット一覧
 * @author ikemoto
 *
 */
public class Hmma02477Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02477;

	/**
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02477;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02477;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02477;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02477;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02477;

	/**
	 * 検索条件（購入店舗）
	 */
	@PageScope
	public List<FormListDto> schOfficeCd02477Items;

	/**
	 * 検索条件（有効期限年）
	 */
	@SubapplicationScope
	public Integer schLimitDateYear02477;

	/**
	 * 検索条件（有効期限年）
	 */
	@PageScope
	public List<FormListDto> schLimitDateYear02477Items;

	/**
	 * 検索条件（有効期限月）
	 */
	@SubapplicationScope
	public Integer schLimitDateMonth02477;

	/**
	 * 検索条件（有効期限月）
	 */
	@PageScope
	public List<FormListDto> schLimitDateMonth02477Items;

	/**
	 * 検索条件（期限切）
	 */
	@SubapplicationScope
	public boolean schLimitOverFlg02477;
	/**
	 * 検索条件（使用済）
	 */
	@SubapplicationScope
	public boolean schUsesFlg02477;
	/**
	 * 検索条件（契約日 検索期間開始）
	 */
	@SubapplicationScope
	public Date schContractDateSta02477;
	/**
	 * 検索条件（契約日 検索期間終了）
	 */
	@SubapplicationScope
	public Date schContractDateEnd02477;
	/**
	 * 検索条件（有効期限切れ 検索期間開始）
	 */
	@SubapplicationScope
	public Date schExpiredSta02477;
	/**
	 * 検索条件（有効期限切れ 検索期間終了）
	 */
	@SubapplicationScope
	public Date schExpiredEnd02477;
	/**
	 * 検索条件（最終来店日からの経過日数）
	 */
	@SubapplicationScope
	public Integer schNumberOfDaysElapsed02477;

	/**
	 * 検索条件（支払金種）
	 */
	@PageScope
	public Integer paymentType;

	/**
	 * 検索条件（支払金種）
	 */
	@PageScope
	public List<FormListDto> paymentTypeItems;

	/**
	 * 検索条件（クレジットカード種類）
	 */
	@PageScope
	public Integer cardTypeCd;

	/**
	 * 検索条件（クレジットカード種類）
	 */
	@PageScope
	public List<FormListDto> cardTypeCdItems;

	/**
	 * 詳細検索の表示
	 */
	@PageScope
	public boolean dropDownDetailsFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 販売済チャージチケット一覧のIndex
	 */
	@PageScope
	public int salesChargeTicketsIndex;
	/**
	 * 販売済チャージチケット一覧
	 */
	@PageScope
	public List<SalesChargeTicketsDto> salesChargeTicketsItems;
	/**
	 * 一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 一覧項目（契約日)
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp minChargeDate;

	/**
	 * 一覧項目（有効期限）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp limitDate;

//	/**
//	 * 一覧項目（購入店名）
//	 */
//	@PageScope
//	public String ofName;

	/**
	 * 一覧項目（表示用購入店名）
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 一覧項目（端末ID）
	 */
	@PageScope
	public String termId;

	/**
	 * 一覧項目（担当者）
	 */
	@PageScope
	public String salesGoodsTantouName;

	/**
	 * 一覧項目（商品ID）
	 */
	@PageScope
	public String goodsId;

	/**
	 * 一覧項目（チケットID）
	 */
	@PageScope
	public String ticketsNoRemarks;

	/**
	 * 一覧項目（チケット名）
	 */
	@PageScope
	public String goodsName;

	/**
	 * 一覧項目（会員番号）
	 */
	@PageScope
	public String kaiinNo;

	/**
	 * 一覧項目（顧客名）
	 */
	@PageScope
	public String kyaName;

	/**
	 * 一覧項目（最新チャージ年月日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp lastestChargeDate;

	/**
	 * 一覧項目（購入金額累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalPurchasePrice;

	/**
	 * 一覧項目（支払金種のリスト）
	 */
	@PageScope
	public List<TicketPaymentDetailsDto> paymentDetailsItems;

	/**
	 * 支払金種の名称
	 */
	@PageScope
	public String paymentName;

	/**
	 * 支払金種ごとの支払金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer payment;

	/**
	 * 一覧項目（利用可能金額累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 一覧項目（利用額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalUsedPrice;

	/**
	 * 一覧項目（利用可能金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer availableAmount;

	/**
	 * 一覧項目（購入金額利用分）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer purchaseAmountAvailableMinutes;

	/**
	 * 一覧項目（購入金額残高）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer purchasePriceBalance;

	/**
	 * 一覧項目（最終来店日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp lastVisitDate;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02477Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02477Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * テンポラリフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗コード（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer officeCd4Param;

	/**
	 * 端末ID（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String termId4Param;

	/**
	 * 販売済チャージチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer salesChargeTicketsNo4Param;

	/**
	 * 担当者名（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramTantoName;

	/**
	 * 契約日（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Timestamp paramMinChargeDate;

	/**
	 * 商品コード（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramGoodsId;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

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

	/**
	 * 月間リスト選択した事を示すフラグ
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 商品管理編集権限フラグ
	 */
	@PageScope
	public boolean authGoodsEdit;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02477;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02477;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02477;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02477;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02477;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02477;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02477;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02477;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02477;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02477;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02477Logic hmma02477Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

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

		this.blnInitFlg = true;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

    	//購入店舗リスト
    	schOfficeCd02477Items = hmma02477Logic.getSchOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
    	this.singleOffice = (schOfficeCd02477Items.size() == 1);
    	if (this.singleOffice) {
    		this.schOfficeCd02477 = Integer.parseInt(schOfficeCd02477Items.get(0).getValue());
    		this.schOfficeName = schOfficeCd02477Items.get(0).getLabel();
    	}
    	//有効期限年リスト
    	schLimitDateYear02477Items = hmma02477Logic.getSchLimitDateYearList();
    	//有効期限月リスト
    	schLimitDateMonth02477Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);

		// 支払金種リストの作成
		this.paymentTypeItems = this.hmma02477Logic.createPaymentTypeList();

		// クレジット種類リストの作成
		this.cardTypeCdItems = this.hmma02477Logic.createCardTypeList(this.hansokuUserDto.getCompanyCd());

		//tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" +  File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		if(this.previousViewId.indexOf("hmma02474") >= 0){
			this.pageNum02477 = 0;
		}

		// 年リスト取得
		this.yearItems = this.hmma02477Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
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


		if(this.isTenpo()){

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02477Items){
				this.pageLimit02477Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//				//詳細検索条件を隠す
//				this.searchOpendFlg = true;
			}

			if(GrStr.isBlank(this.sortType02477)){
				//デフォルトソートは商品名の昇順
				this.sortType02477 = HmConst.SORT_LIMITDATE_DESC;
			}

//			if(null == this.salesChargeTicketsItems){
//				//初期検索
//				this.search(false);
//			} else {
//	    		// カレンダー日付選択時処理
//	    		if( true == this.monthlySelected ) {
//	    			this.search(true);
//	    		}
//			}

			this.monthlySelected = false;

			// カレンダー初期位置設定
			this.setCalendarDispIndex();
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02477 == null ? 0 : this.page02477;
		this.clkPrevFlg = this.clkPrevFlg02477 == null ? false : this.clkPrevFlg02477;
		this.clkNextFlg = this.clkNextFlg02477 == null ? false : this.clkNextFlg02477;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02477 == null ? false : this.clkPrevBlockFlg02477;
		this.clkNextBlockFlg = this.clkNextBlockFlg02477 == null ? false : this.clkNextBlockFlg02477;
		this.clkLastFlg = this.clkLastFlg02477 == null ? false : this.clkLastFlg02477;
		this.lastPageNum = this.lastPageNum02477 == null ? 0 : this.lastPageNum02477;

		this.page02477 = null;
		this.clkPrevFlg02477 = null;
		this.clkNextFlg02477 = null;
		this.clkPrevBlockFlg02477 = null;
		this.clkNextBlockFlg02477 = null;
		this.clkLastFlg02477 = null;
		this.lastPageNum02477 = null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSearch() {

		//データ検索
		this.search(true);

		return null;
	}


	/**
	 * 有効期限ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doLimitDateSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_LIMITDATE_ASC.equals( this.sortType02477 ) ? HmConst.SORT_LIMITDATE_DESC : HmConst.SORT_LIMITDATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 購入店ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doOfNameSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02477 ) ? HmConst.SORT_OFNAME_DESC : HmConst.SORT_OFNAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 商品販売担当者ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSalesGoodsTantouNameSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02477 ) ? HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC : HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * チケットIDソート（昇順・降順）ボタン処理
	 */
	public Class<?> doTicketsNoRemarksSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02477 ) ? HmConst.SORT_TICKETSNOREMARKS_DESC : HmConst.SORT_TICKETSNOREMARKS_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 最終来店日（昇順・降順）ボタン処理
	 */
	public Class<?> doLastVisitDateSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_LAST_VISIT_DATE_ASC.equals( this.sortType02477 ) ? HmConst.SORT_LAST_VISIT_DATE_DESC : HmConst.SORT_LAST_VISIT_DATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * チケット名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsNameSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02477 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 顧客名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doKyaNameSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02477 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 最新チャージ年月日ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doLastestChargeDateSort() {

		// データ検索
		this.sortType02477 = true == HmConst.SORT_LASTESTCHARGEDATE_ASC.equals( this.sortType02477 ) ? HmConst.SORT_LASTESTCHARGEDATE_DESC : HmConst.SORT_LASTESTCHARGEDATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void search( final boolean initPageFlg){

		//有効期限月が入力され年が入力されていない
		if (schLimitDateYear02477 == null && schLimitDateMonth02477 != null) {
			throw new SRuntimeException( "Eapp1255" );
		}
		//有効期限年が入力され月が入力されていない
		if (schLimitDateYear02477 != null && schLimitDateMonth02477 == null) {
			throw new SRuntimeException( "Eapp1256" );
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02477Logic.getChargeTicketsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.salesChargeTicketsItems = this.hmma02477Logic.getChargeTicketsDtoList(this);

	}

	/**
	 * n月末を取得
	 * 当月の場合はnull、それ以外は+1ヶ月した1日を返す
	 *
	 * @return
	 */
	public Timestamp getSchEndMonth() {

		if (GrDate.getNowYear() == this.year && GrDate.getNowMonth() == this.month) {
			return null;
		} else {
			//+1ヶ月した1日を返す
			return GrDate.addMonthTs(GrDate.dateToTimestamp(GrDate.changeDate(this.year, this.month, 1)), 1);
		}
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		int cnt = this.hmma02477Logic.deleteSalesChargeTickets(this.salesChargeTicketsItems, this.hansokuUserDto.getHaUserId());
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0017", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.search(true);

		return null;
	}

	/**
	 * エクスポート
	 * @author m.kayahara
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		//vacuum実行中チェック
		this.hmma02477Logic.checkVacuum();

		// ファイルの生成
		hmma02477Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = hmma02477Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
		                  File.separator + this.tmpFolder +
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
	 * 販売済みチャージチケットインポート画面遷移
	 * @return
	 */
	public Class<?> doHmma024C6() {

		return Hmma024C6Page.class;
	}

	/**
	 * 自画面遷移
	 * @return
	 */
	public Class<?> doHmma02477() {

		return Hmma02477Page.class;
	}

	/**
	 * チャージチケット登録画面遷移
	 * @return
	 */
	public Class<?> doHmma02480() {

		return Hmma02480Page.class;
	}

	/**
	 * 新規登録ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02480Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 削除ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean isAllchkDisplay() throws IOException{

		//権限チェック
		//doDeleteの権限が無かったのでdoHmma02401で代用。権限は「追加、編集、削除」でまとめて渡される
		//if(true == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doDelete")){
		if(true == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * 商品エクスポートのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02405Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02405")){
			return true;
		}
		return false;
	}

	/**
	 * 有効期限ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getlimitDateSortAscStyle(){

		return true == HmConst.SORT_LIMITDATE_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 有効期限ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getlimitDateSortDescStyle(){

		return true == HmConst.SORT_LIMITDATE_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortAscStyle(){

		return true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortDescStyle(){

		return true == HmConst.SORT_OFNAME_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortAscStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortDescStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * チケットIDソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getTicketsNoRemarksSortAscStyle(){

		return true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * チケットIDソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getTicketsNoRemarksSortDescStyle(){

		return true == HmConst.SORT_TICKETSNOREMARKS_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * チケット名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortAscStyle(){

		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * チケット名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsNameSortDescStyle(){

		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 最新チャージ年月日ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastestChargeDateSortAscStyle(){

		return true == HmConst.SORT_LASTESTCHARGEDATE_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 最新チャージ年月日ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastestChargeDateSortDescStyle(){

		return true == HmConst.SORT_LASTESTCHARGEDATE_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 最終来店日ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastVisitDateSortAscStyle(){

		return true == HmConst.SORT_LAST_VISIT_DATE_ASC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 最終来店日ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getLastVisitDateSortDescStyle(){

		return true == HmConst.SORT_LAST_VISIT_DATE_DESC.equals( this.sortType02477 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		//商品管理編集権限取得
		this.authGoodsEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_EDIT);

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getticketsrowStyleClass() {
		return (salesChargeTicketsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.search(false);
		return null;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02477 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02477;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02477;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02477 = pageLimit;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02477','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02477','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02477','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02477','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02477','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02477','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02477Form:pageLimit02477Items:" + this.pageLimit02477Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02477Items.get( this.pageLimit02477Index );

		this.pageLimit02477 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02477Items.get( this.pageLimit02477Index );

		if( null == this.pageLimit02477 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02477 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 新規登録ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02480LinkClass() {

		if (this.getDoHmma02480Disabled()) {
			return "btn btn_14c_disabled fleft mr10 bold";
		} else {
			return "btn btn_14c fleft mr10 bold";
		}
	}

	/**
	 * インポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02404LinkClass() {

		if (this.getDoHmma02404Disabled()) {
			return "btn btn_14c_disabled mr2 fleft";
		} else {
			return "btn btn_14c mr2 fleft";
		}
	}

	/**
	 * エクスポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02405LinkClass() {

		if (this.getDoHmma02405Disabled()) {
			return "btn btn_10c_disabled fleft ie6hackFloat";
		} else {
			return "btn btn_10c fleft ie6hackFloat";
		}
	}


	/**
	 * 削除チェックボックスのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDelflgDisabled(){

		//履歴のみならば、登録管理で登録したものなので削除可能
		if (this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).isDeleteableFlg()) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 購入店の有無
	 * @return
	 */
	public boolean isExistsOfNameDisp() {

		if (GrStr.isBlank(this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getOfNameDisp())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isExistsKyaName() {

		if (GrStr.isBlank(this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getKyaName())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 購入端末IDの有無
	 * @return
	 */
	public boolean isExistsTermId() {

		if (this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getTermId() != null &&
				!"0".equals(this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getTermId())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 担当者の有無
	 * @return
	 */
	public boolean isExistsSalesGoodsTantouName() {

		if (GrStr.isBlank(this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getSalesGoodsTantouName())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * チケットIDの有無
	 * @return
	 */
	public boolean isExistsTicketsNoRemarks() {

		if (this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getTicketsNoRemarks() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 契約日の有無
	 * @return
	 */
	public boolean isExistsMinChargeDate() {
		if (this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getMinChargeDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 有効期限の有無
	 * @return
	 */
	public boolean isExistsLimitDate() {

		if (this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getLimitDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesChargeTicketsNo4Param," +
			"schKyaName02477,schKaiinNo02477,schGoodsId02477,schTicketsName02477,schOfficeCd02477,schSalesGoodsTantouName02477,schLimitDateYear02477,schLimitDateMonth02477, " +
			"schLimitOverFlg02477, schUsesFlg02477" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class<?> doHmma02482() {

		//パラメータの設定
    	officeCd4Param = this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getOfficeCd();
    	termId4Param = this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getTermId();
    	salesChargeTicketsNo4Param = this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getSalesChargeTicketsNo();
    	paramTantoName = this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getSalesGoodsTantouName();
    	paramMinChargeDate = this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getMinChargeDate();
    	paramGoodsId = this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getGoodsId());

		return Hmma02482Page.class;
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02482LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02477Form:salesChargeTicketsItems:" + this.salesChargeTicketsIndex + ":doHmma02482');";

	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.salesChargeTicketsItems == null || this.salesChargeTicketsItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getKaiinNo());
	}

	/**
	 * 公開商品コード
	 * @return
	 */
	public String getPublicGoodsCd(){
		return this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.salesChargeTicketsItems.get(this.salesChargeTicketsIndex).getGoodsId());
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
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02477Form'," + this.label + ",12)";
	}

	/**
	 * 指定月
	 *
	 * @return
	 */
	public String gettargetMonth() {
		return String.format("%1$04d", this.year) + "/" + String.format("%1$02d", this.month);
	}
}

