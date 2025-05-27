/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.text.DecimalFormat;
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
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 解約済コースチケット一覧
 * @author kyoya
 *
 */
public class Hmma02485Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02485;

	/**
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02485;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02485;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02485;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02485;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02485;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCd02485Items;

	/**
	 * 検索条件（契約日開始）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schRegDateFr02485;

	/**
	 * 検索条件（契約日終了）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schRegDateTo02485;

	/**
	 * 検索条件（解約日開始）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schCancelDateFr02485;

	/**
	 * 検索条件（解約日終了）
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp schCancelDateTo02485;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 解約済コースチケット一覧のIndex
	 */
	@PageScope
	public int cancelCourseTicketsIndex;

	/**
	 * 解約済コースチケット一覧
	 */
	@PageScope
	public List<SalesCourseTicketsDto> cancelCourseTicketsItems;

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
	public Timestamp openDate;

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
	 * 一覧項目（回数）
	 */
	@PageScope
	public Integer totalRound;

	/**
	 * 一覧項目（購入金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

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
	 * 一覧項目（入金済み）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer paidTotal;

	/**
	 * 一覧項目（売掛残）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer receivable;

	/**
	 * 一覧項目（初回消化日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp firstDigestionDate;

	/**
	 * 一覧項目（最終消化日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp finalDigestionDate;

	/**
	 * 一覧項目（最終来店日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp lastVisitDate;

	/**
	 * 一覧項目（使用済枚数）
	 */
	@PageScope
	public Integer usedCnt;

	/**
	 * 一覧項目（消費金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer usedAvailablePrice;

	/**
	 * 一覧項目（残）
	 */
	@PageScope
	public Integer restCnt;

	/**
	 * 一覧項目（預かり残高）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer unUsedAvailablePrice;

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
	 * 一覧項目（最終入金日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp lastReceiptDate;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02485Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02485Index;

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
	 * 解約済コースチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer cancelCourseTicketsNo4Param;

	/**
	 * 担当者名（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramTantoName;

	/**
	 * 契約日（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Timestamp paramRegDate;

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
	public Integer page02485;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02485;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02485;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02485;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02485;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02485;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02485;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02485;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02485;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02485;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02485Logic hmma02485Logic;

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
    	schOfficeCd02485Items = hmma02485Logic.getSchOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
    	this.singleOffice = (schOfficeCd02485Items.size() == 1);
    	if (this.singleOffice) {
    		this.schOfficeCd02485 = Integer.parseInt(schOfficeCd02485Items.get(0).getValue());
    		this.schOfficeName = schOfficeCd02485Items.get(0).getLabel();
    	}

		// 支払金種リストの作成
		this.paymentTypeItems = this.hmma02485Logic.createPaymentTypeList();

		// クレジット種類リストの作成
		this.cardTypeCdItems = this.hmma02485Logic.createCardTypeList(this.hansokuUserDto.getCompanyCd());

		//tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" +  File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		// 年リスト取得
		this.yearItems = this.hmma02485Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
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
			if(null == this.pageLimit02485Items){
				this.pageLimit02485Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

//				//詳細検索条件を隠す
//				this.searchOpendFlg = true;
			}

			if(GrStr.isBlank(this.sortType02485)){
				//デフォルトソートは契約日の降順
				this.sortType02485 = HmConst.SORT_REGDATE_DESC;
			}

//			if(null == this.cancelCourseTicketsItems){
//				//検索
//				this.search(false);
//			} else {
//        		// カレンダー日付選択時処理
//        		if( true == this.monthlySelected ) {
//        			this.search(true);
//        		}
//			}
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

		this.page = this.page02485 == null ? 0 : this.page02485;
		this.clkPrevFlg = this.clkPrevFlg02485 == null ? false : this.clkPrevFlg02485;
		this.clkNextFlg = this.clkNextFlg02485 == null ? false : this.clkNextFlg02485;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02485 == null ? false : this.clkPrevBlockFlg02485;
		this.clkNextBlockFlg = this.clkNextBlockFlg02485 == null ? false : this.clkNextBlockFlg02485;
		this.clkLastFlg = this.clkLastFlg02485 == null ? false : this.clkLastFlg02485;
		this.lastPageNum = this.lastPageNum02485 == null ? 0 : this.lastPageNum02485;

		this.page02485 = null;
		this.clkPrevFlg02485 = null;
		this.clkNextFlg02485 = null;
		this.clkPrevBlockFlg02485 = null;
		this.clkNextBlockFlg02485 = null;
		this.clkLastFlg02485 = null;
		this.lastPageNum02485 = null;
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
		this.sortType02485 = true == HmConst.SORT_CANCELDATE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_CANCELDATE_DESC : HmConst.SORT_CANCELDATE_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 購入店ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doOfNameSort() {

		// データ検索
		this.sortType02485 = true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02485 ) ? HmConst.SORT_OFNAME_DESC : HmConst.SORT_OFNAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 商品販売担当者ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSalesGoodsTantouNameSort() {

		// データ検索
		this.sortType02485 = true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02485 ) ? HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC : HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC;
		this.search( true );

		return null;
	}

	/**
	 * 契約日(購入日)ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doRegDateSort() {

		// データ検索
		this.sortType02485 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.search( true );

		return null;
	}

//	/**
//	 * チケットIDソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTicketsNoRemarksSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02485 ) ? HmConst.SORT_TICKETSNOREMARKS_DESC : HmConst.SORT_TICKETSNOREMARKS_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02485 ) ? HmConst.SORT_GOODSNAME_DESC : HmConst.SORT_GOODSNAME_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02485 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 購入金額ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doTotalAvailablePriceSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_TOTAL_AVAILABLE_PRICE_DESC : HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 入金済みソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doPaidTotalSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_PAID_TOTAL_ASC.equals( this.sortType02485 ) ? HmConst.SORT_PAID_TOTAL_DESC : HmConst.SORT_PAID_TOTAL_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_RECEIVABLE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_RECEIVABLE_DESC : HmConst.SORT_RECEIVABLE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 使用済ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doUsedCntSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_USEDCNT_ASC.equals( this.sortType02485 ) ? HmConst.SORT_USEDCNT_DESC : HmConst.SORT_USEDCNT_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 消化金額（昇順・降順）ボタン処理
//	 */
//	public Class<?> doUsedAvailablePriceSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_USED_AVAILABLE_PRICE_DESC : HmConst.SORT_USED_AVAILABLE_PRICE_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 残ソート（昇順・降順）ボタン処理
//	 */
//	public Class<?> doRestCntSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_RESTCNT_ASC.equals( this.sortType02485 ) ? HmConst.SORT_RESTCNT_DESC : HmConst.SORT_RESTCNT_ASC;
//		this.search( true );
//
//		return null;
//	}
//
//	/**
//	 * 預かり残高（昇順・降順）ボタン処理
//	 */
//	public Class<?> doUnUsedAvailablePriceSort() {
//
//		// データ検索
//		this.sortType02485 = true == HmConst.SORT_UN_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_UN_USED_AVAILABLE_PRICE_DESC : HmConst.SORT_UN_USED_AVAILABLE_PRICE_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_CANCEL_PRICE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_CANCEL_PRICE_DESC : HmConst.SORT_CANCEL_PRICE_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_CANCEL_PRICE_SUM_ASC.equals( this.sortType02485 ) ? HmConst.SORT_CANCEL_PRICE_SUM_DESC : HmConst.SORT_CANCEL_PRICE_SUM_ASC;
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
//		this.sortType02485 = true == HmConst.SORT_RETURN_PRICE_ASC.equals( this.sortType02485 ) ? HmConst.SORT_RETURN_PRICE_DESC : HmConst.SORT_RETURN_PRICE_ASC;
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
		this.allDataCnt = this.hmma02485Logic.getCourseTicketsCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.cancelCourseTicketsItems = this.hmma02485Logic.getCourseTicketsDtoList(this);

	}

	/**
	 * エクスポート
	 * @author m.kayahara
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		//vacuum実行中チェック
		this.hmma02485Logic.checkVacuum();

		// ファイルの生成
		hmma02485Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = hmma02485Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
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
	public Class<?> doHmma02485() {

		return Hmma02485Page.class;
	}

	/**
	 * 商品詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelCourseTicketsNo4Param," +
			"schKaiinNo02485,schKyaName02485,schGoodsId02485,schTicketsName02485,schOfficeCd02485,schSalesGoodsTantouName02485" +
			",paramTantoName,paramRegDate,paramGoodsId,year,month")
	public Class<?> doHmma02487() {

		//パラメータの設定
    	officeCd4Param = this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getOfficeCd();
    	termId4Param = this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getTermId();
    	cancelCourseTicketsNo4Param = this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSalesCourseTicketsNo();
    	paramTantoName = this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSalesGoodsTantouName();
    	paramRegDate = this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getRegDate();
    	paramGoodsId = this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getGoodsId());

		return Hmma02487Page.class;
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02487LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02485Form:cancelCourseTicketsItems:" + this.cancelCourseTicketsIndex + ":doHmma02487');";

	}

	/**
	 * 解約日ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getCancelDateSortAscStyle(){

		return true == HmConst.SORT_CANCELDATE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 解約日ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getCancelDateSortDescStyle(){

		return true == HmConst.SORT_CANCELDATE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortAscStyle(){

		return true == HmConst.SORT_OFNAME_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 購入店ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getOfNameSortDescStyle(){

		return true == HmConst.SORT_OFNAME_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortAscStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 担当者ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesGoodsTantouNameSortDescStyle(){

		return true == HmConst.SORT_SALES_GOODS_TANTOU_NAME_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 契約日(購入日)ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 契約日(購入日)ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
	}

//	/**
//	 * チケットIDソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTicketsNoRemarksSortAscStyle(){
//
//		return true == HmConst.SORT_TICKETSNOREMARKS_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケットIDソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTicketsNoRemarksSortDescStyle(){
//
//		return true == HmConst.SORT_TICKETSNOREMARKS_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケット名ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getGoodsNameSortAscStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * チケット名ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getGoodsNameSortDescStyle(){
//
//		return true == HmConst.SORT_GOODSNAME_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 顧客名ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortAscStyle(){
//
//		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 顧客名ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getKyaNameSortDescStyle(){
//
//		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalAvailablePriceSortAscStyle(){
//
//		return true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 購入金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getTotalAvailablePriceSortDescStyle(){
//
//		return true == HmConst.SORT_TOTAL_AVAILABLE_PRICE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 入金済みソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getPaidTotalSortAscStyle(){
//
//		return true == HmConst.SORT_PAID_TOTAL_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 入金済みソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getPaidTotalSortDescStyle(){
//
//		return true == HmConst.SORT_PAID_TOTAL_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 売掛残ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReceivableSortAscStyle(){
//
//		return true == HmConst.SORT_RECEIVABLE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 売掛残ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReceivableSortDescStyle(){
//
//		return true == HmConst.SORT_RECEIVABLE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 使用済ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUsedCntSortAscStyle(){
//
//		return true == HmConst.SORT_USEDCNT_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 使用済ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUsedCntSortDescStyle(){
//
//		return true == HmConst.SORT_USEDCNT_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 消費金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUsedAvailablePriceSortAscStyle(){
//
//		return true == HmConst.SORT_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 消費金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUsedAvailablePriceSortDescStyle(){
//
//		return true == HmConst.SORT_USED_AVAILABLE_PRICE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 残ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getRestCntSortAscStyle(){
//
//		return true == HmConst.SORT_RESTCNT_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 残ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getRestCntSortDescStyle(){
//
//		return true == HmConst.SORT_RESTCNT_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 預かり残高ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUnUsedAvailablePriceSortAscStyle(){
//
//		return true == HmConst.SORT_UN_USED_AVAILABLE_PRICE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 預かり残高ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getUnUsedAvailablePriceSortDescStyle(){
//
//		return true == HmConst.SORT_UN_USED_AVAILABLE_PRICE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSortAscStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSortDescStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約料ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSumSortAscStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_SUM_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 解約料ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getCancelPriceSumSortDescStyle(){
//
//		return true == HmConst.SORT_CANCEL_PRICE_SUM_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 返金金額ソート（昇順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReturnPriceSortAscStyle(){
//
//		return true == HmConst.SORT_RETURN_PRICE_ASC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
//	}
//
//	/**
//	 * 返金金額ソート（降順）ボタンのdisabledダイナミックプロパティ
//	 * @return
//	 */
//	public String getReturnPriceSortDescStyle(){
//
//		return true == HmConst.SORT_RETURN_PRICE_DESC.equals( this.sortType02485 ) ? "display:inline;" : "display:none;";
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
		return (cancelCourseTicketsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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
		this.pageNum02485 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02485;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02485;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02485 = pageLimit;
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
			return "movePage024('02485','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02485','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02485','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02485','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02485','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02485','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02485Form:pageLimit02485Items:" + this.pageLimit02485Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02485Items.get( this.pageLimit02485Index );

		this.pageLimit02485 = formListDto.getValue();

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
			this.pageLimit02485Items.get( this.pageLimit02485Index );

		if( null == this.pageLimit02485 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02485 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		if (GrStr.isBlank(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getOfName())) {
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

		if (GrStr.isBlank(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSalesGoodsTantouName())) {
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

		if (GrStr.isBlank(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getKyaName())) {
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

		if (this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getTermId() != null &&
				!"0".equals(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getTermId())) {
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

		if (this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getTicketsNoRemarks() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 契約日の有無
	 * @return
	 */
	public boolean isExistsRegDate() {
		if (this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getRegDate() != null) {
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
		if (this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getCancelDateDisp() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 公開会員番号
	 * @return
	 */
	public String getPublicKaiinNo(){
		if(this.cancelCourseTicketsItems == null || this.cancelCourseTicketsItems.size() == 0)return null;
		return this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getKaiinNo());
	}

	/**
	 * 公開商品コード
	 * @return
	 */
	public String getPublicGoodsCd(){
		return this.goodsLogic.getPublicGoodsCd(this.hansokuUserDto.getCompanyCd(), this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getGoodsId());
	}

	/**
	 * 役務残金額
	 * @return
	 */
	public Integer getServicesRemainder() {
		return GrNumeric.n2z(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSaleProceeds()) - GrNumeric.n2z(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getUsedAvailablePrice());
	}

	/**
	 * 実質売掛金
	 * @return
	 */
	public Integer getEssenceAccountsReceivable() {
		return GrNumeric.n2z(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getPaidTotal()) - GrNumeric.n2z(this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getUsedAvailablePrice());
	}

	/**
	 * 売上との紐付け有り
	 * @return
	 */
	public boolean isRelationSales() {
		if (this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSalesNo() != 0 && this.cancelCourseTicketsItems.get(this.cancelCourseTicketsIndex).getSalesDetailsNo() != 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 入金済み
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getpaidTotalFrmClass() {

		if (isRelationSales()) {
			return "numberM tright";
		} else {
			return "numberM tright cancellation";
		}
	}

	/**
	 * 売掛残
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getreceivableFrmClass() {

		if (isRelationSales()) {
			return "numberM tright";
		} else {
			return "numberM tright cancellation";
		}
	}

	/**
	 * 実質売掛金
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getessenceAccountsReceivableFrmClass() {

		if (isRelationSales()) {
			return "numberM tright";
		} else {
			return "numberM tright cancellation";
		}
	}

	/**
	 * 返金時売掛相殺分
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getreturnOffsetFrmClass() {

		if (isRelationSales()) {
			return "numberM tright";
		} else {
			return "numberM tright cancellation";
		}
	}

	/**
	 * 購入金額
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getsaleProceedsFrmClass() {

		if (isRelationSales()) {
			return "numberM tright";
		} else {
			return "numberM tright cancellation";
		}
	}

	/**
	 * 最終入金日
	 * 売上との紐付けが無ければ取消し線表示
	 * @return
	 */
	public String getlastReceiptDateFrmClass() {

		if (isRelationSales()) {
			return "";
		} else {
			return "cancellation";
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
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma02485Form'," + this.label + ",12)";
	}

	public String gettargetMonth() {
		return String.format("%1$04d", year) + "/" + String.format("%1$02d", month);
	}
}

