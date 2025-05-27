/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.util.List;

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
 * 解約済チャージチケット一覧
 * @author kyoya
 *
 */
public class Hmma02486Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02486;

	/**
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02486;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02486;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02486;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02486;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02486;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCd02486Items;

	/**
	 * 検索条件（契約日開始）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schRegDateFr02486;

	/**
	 * 検索条件（契約日終了）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schRegDateTo02486;

	/**
	 * 検索条件（解約日開始）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schCancelDateFr02486;

	/**
	 * 検索条件（解約日終了）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schCancelDateTo02486;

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
	 * 解約済チャージチケット一覧のIndex
	 */
	@PageScope
	public int cancelChargeTicketsIndex;

	/**
	 * 解約済チャージチケット一覧
	 */
	@PageScope
	public List<SalesChargeTicketsDto> cancelChargeTicketsItems;

	/**
	 * 一覧項目（解約日)
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp cancelDateDisp;

	/**
	 * 一覧項目（購入店名）
	 */
	@PageScope
	public String ofName;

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
	 * 一覧項目（契約日)
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp minChargeDate;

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
	 * 一覧項目（利用可能金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer useablePrice;

	/**
	 * 一覧項目（購入金額残高）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalPurchaseRestPrice;

	/**
	 * 一覧項目（売掛残）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer receivable;

	/**
	 * 一覧項目（解約金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cancelPrice;

	/**
	 * 一覧項目（解約料）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer cancelPriceSum;

	/**
	 * 一覧項目（返金金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer returnPrice;

	/**
	 * 一覧項目（返金時売掛相殺分）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer returnOffset;

	/**
	 * 削除日時
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp deleteDate;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02486Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02486Index;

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
	 * 解約済チャージチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer cancelChargeTicketsNo4Param;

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
	public Integer page02486;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02486;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02486;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02486;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02486;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02486;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02486;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02486;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02486;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02486;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02486Logic hmma02486Logic;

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
    	schOfficeCd02486Items = hmma02486Logic.getSchOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
    	this.singleOffice = (schOfficeCd02486Items.size() == 1);
    	if (this.singleOffice) {
    		this.schOfficeCd02486 = Integer.parseInt(schOfficeCd02486Items.get(0).getValue());
    		this.schOfficeName = schOfficeCd02486Items.get(0).getLabel();
    	}

		// 支払金種リストの作成
		this.paymentTypeItems = this.hmma02486Logic.createPaymentTypeList();

		// クレジット種類リストの作成
		this.cardTypeCdItems = this.hmma02486Logic.createCardTypeList(this.hansokuUserDto.getCompanyCd());

		//tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" +  File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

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
			if(null == this.pageLimit02486Items){
				this.pageLimit02486Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//				//詳細検索条件を隠す
//				this.searchOpendFlg = true;
			}

			if(GrStr.isBlank(this.sortType02486)){
				//デフォルトソートは契約日の降順
				this.sortType02486 = HmConst.SORT_REGDATE_DESC;
			}

//			if(null == this.cancelChargeTicketsItems){
//				//検索
//				this.search(false);
//			}
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02486 == null ? 0 : this.page02486;
		this.clkPrevFlg = this.clkPrevFlg02486 == null ? false : this.clkPrevFlg02486;
		this.clkNextFlg = this.clkNextFlg02486 == null ? false : this.clkNextFlg02486;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02486 == null ? false : this.clkPrevBlockFlg02486;
		this.clkNextBlockFlg = this.clkNextBlockFlg02486 == null ? false : this.clkNextBlockFlg02486;
		this.clkLastFlg = this.clkLastFlg02486 == null ? false : this.clkLastFlg02486;
		this.lastPageNum = this.lastPageNum02486 == null ? 0 : this.lastPageNum02486;

		this.page02486 = null;
		this.clkPrevFlg02486 = null;
		this.clkNextFlg02486 = null;
		this.clkPrevBlockFlg02486 = null;
		this.clkNextBlockFlg02486 = null;
		this.clkLastFlg02486 = null;
		this.lastPageNum02486 = null;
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
	 * 解約日ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doCancelDateSort() {

		// データ検索
		this.sortType02486 = true == HmConst.SORT_CANCELDATE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_CANCELDATE_DESC : HmConst.SORT_CANCELDATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 購入店ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doOfNameSort() {

		// データ検索
		this.sortType02486 = true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02486 ) ? HmConst.SORT_OFNAME_DESC : HmConst.SORT_OFNAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 商品販売担当者ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSalesGoodsTantouNameSort() {

		// データ検索
		this.sortType02486 = true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02486 ) ? HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC : HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 契約日(購入日)ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doRegDateSort() {

		// データ検索
		this.sortType02486 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.search( true );

		return null;
	}

//	/**
//	 * チケットIDソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTicketsNoRemarksSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02486 ) ? HmConst.SORT_TICKETSNOREMARKS_DESC : HmConst.SORT_TICKETSNOREMARKS_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * チケット名ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doGoodsNameSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02486 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 顧客名ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doKyaNameSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02486 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 購入金額累計ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTotalPurchasePriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_TOTAL_PURCHASE_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_TOTAL_PURCHASE_PRICE_DESC : HmConst.SORT_TOTAL_PURCHASE_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 利用可能金額累計ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTotalAvailablePriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_TOTAL_AVAILABLE_PRICE_DESC : HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 利用可能金額ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doUseablePriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_USEABLE_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_USEABLE_PRICE_DESC : HmConst.SORT_USEABLE_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 購入金額残高（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTotalPurchaseRestPriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_TOTAL_PURCHASE_REST_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_TOTAL_PURCHASE_REST_PRICE_DESC : HmConst.SORT_TOTAL_PURCHASE_REST_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 売掛残ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doReceivableSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_RECEIVABLE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_RECEIVABLE_DESC : HmConst.SORT_RECEIVABLE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 解約金額（昇順・降順）ボタン処理
//	 */
//	public Class<?> doCancelPriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_CANCEL_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_CANCEL_PRICE_DESC : HmConst.SORT_CANCEL_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 解約料（昇順・降順）ボタン処理
//	 */
//	public Class<?> doCancelPriceSumSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_CANCEL_PRICE_SUM_ASC.equals( this.sortType02486 ) ? HmConst.SORT_CANCEL_PRICE_SUM_DESC : HmConst.SORT_CANCEL_PRICE_SUM_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 返金金額（昇順・降順）ボタン処理
//	 */
//	public Class<?> doReturnPriceSort() {
//
//		// データ検索
//		this.sortType02486 = true == HmConst.SORT_RETURN_PRICE_ASC.equals( this.sortType02486 ) ? HmConst.SORT_RETURN_PRICE_DESC : HmConst.SORT_RETURN_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void search( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02486Logic.getChargeTicketsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.cancelChargeTicketsItems = this.hmma02486Logic.getChargeTicketsDtoList(this);

	}

	/**
	 * エクスポート
	 * @author m.kayahara
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		//vacuum実行中チェック
		this.hmma02486Logic.checkVacuum();

		// ファイルの生成
		hmma02486Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = hmma02486Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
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
	 * 自画面遷移
	 * @return
	 */
	public Class<?> doHmma02486() {

		return Hmma02486Page.class;
	}

	/**
	 * 解約日ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getCancelDateSortAscStyle(){

		return true == HmConst.SORT_CANCELDATE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 解約日ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getCancelDateSortDescStyle(){

		return true == HmConst.SORT_CANCELDATE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortAscStyle(){

		return true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortDescStyle(){

		return true == HmConst.SORT_OFNAME_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortAscStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortDescStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 契約日(購入日)ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 契約日(購入日)ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
	}

//	/**
//	 * チケットIDソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTicketsNoRemarksSortAscStyle(){
//
//		return true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケットIDソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTicketsNoRemarksSortDescStyle(){
//
//		return true == HmConst.SORT_TICKETSNOREMARKS_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケット名ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getGoodsNameSortAscStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケット名ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getGoodsNameSortDescStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 顧客名ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortAscStyle(){
//
//		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 顧客名ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortDescStyle(){
//
//		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額累計ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalPurchasePriceSortAscStyle(){
//
//		return true == HmConst.SORT_TOTAL_PURCHASE_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額累計ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalPurchasePriceSortDescStyle(){
//
//		return true == HmConst.SORT_TOTAL_PURCHASE_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 利用可能金額累計ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalAvailablePriceSortAscStyle(){
//
//		return true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 利用可能金額累計ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalAvailablePriceSortDescStyle(){
//
//		return true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 利用可能金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUseablePriceSortAscStyle(){
//
//		return true == HmConst.SORT_USEABLE_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 利用可能金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUseablePriceSortDescStyle(){
//
//		return true == HmConst.SORT_USEABLE_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額残高ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalPurchaseRestPriceSortAscStyle(){
//
//		return true == HmConst.SORT_TOTAL_PURCHASE_REST_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額残高ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalPurchaseRestPriceSortDescStyle(){
//
//		return true == HmConst.SORT_TOTAL_PURCHASE_REST_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 売掛残ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReceivableSortAscStyle(){
//
//		return true == HmConst.SORT_RECEIVABLE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 売掛残ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReceivableSortDescStyle(){
//
//		return true == HmConst.SORT_RECEIVABLE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSortAscStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSortDescStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約料ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSumSortAscStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_SUM_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約料ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSumSortDescStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_SUM_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 返金金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReturnPriceSortAscStyle(){
//
//		return true == HmConst.SORT_RETURN_PRICE_ASC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 返金金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReturnPriceSortDescStyle(){
//
//		return true == HmConst.SORT_RETURN_PRICE_DESC.equals( this.sortType02486 ) ? "display:inline;" : "display:none;";
//	}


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
		return (cancelChargeTicketsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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
		this.pageNum02486 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02486;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02486;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02486 = pageLimit;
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
			return "movePage024('02486','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02486','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02486','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02486','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02486','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02486','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02486Form:pageLimit02486Items:" + this.pageLimit02486Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02486Items.get( this.pageLimit02486Index );

		this.pageLimit02486 = formListDto.getValue();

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
			this.pageLimit02486Items.get( this.pageLimit02486Index );

		if( null == this.pageLimit02486 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02486 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 購入店の有無
	 * @return
	 */
	public boolean isExistsOfName() {

		if (GrStr.isBlank(this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getOfName())) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 担当者の有無
	 * @return
	 */
	public boolean isExistsSalesGoodsTantouName() {

		if (GrStr.isBlank(this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getSalesGoodsTantouName())) {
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

		if (GrStr.isBlank(this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getKyaName())) {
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

		if (this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getTermId() != null &&
				!"0".equals(this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getTermId())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケットIDの有無
	 * @return
	 */
	public boolean isExistsTicketsNoRemarks() {

		if (this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getTicketsNoRemarks() != null) {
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
		if (this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getMinChargeDate() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 解約日の有無
	 * @return
	 */
	public boolean isExistsCancelDate() {
		if (this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getCancelDateDisp() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelChargeTicketsNo4Param," +
			"schKyaName02486,schKaiinNo02486,schGoodsId02486,schTicketsName02486,schOfficeCd02486,schSalesGoodsTantouName02486" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class<?> doHmma02488() {

		//パラメータの設定
    	officeCd4Param = this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getOfficeCd();
    	termId4Param = this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getTermId();
    	cancelChargeTicketsNo4Param = this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getSalesChargeTicketsNo();
    	paramTantoName = this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getSalesGoodsTantouName();
    	paramMinChargeDate = this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getMinChargeDate();
    	paramGoodsId = this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getGoodsId());

		return Hmma02488Page.class;
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02488LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02486Form:cancelChargeTicketsItems:" + this.cancelChargeTicketsIndex + ":doHmma02488');";

	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.cancelChargeTicketsItems == null || this.cancelChargeTicketsItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getKaiinNo());
	}

	/**
	 * 公開商品コード
	 * @return
	 */
	public String getPublicGoodsCd(){
		return this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.cancelChargeTicketsItems.get(this.cancelChargeTicketsIndex).getGoodsId());
	}

}

