/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 客層別売上－曜日別
 * @author matuda
 */
public class Hmma02139Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 子画面との連携項目								*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02139";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * ～
	 */
	@PageScope
	public String kara = "～";

	/**
	 * 曜日リスト
	 */
	@PageScope
	public List<FormListDto> weekItems;

	/**
	 * 曜日(内訳リスト表示順)
	 */
	@SubapplicationScope
	@Required
	public Integer week;


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 売上時間別のIndex
	 */
	@PageScope
	public Integer weeklyIndex;

	/**
	 * 売上時間別リスト
	 */
	@PageScope
	public List<AnalyzeDataDto> weeklyItems;

	/**
	 * 曜日コード(詳細画面へのパラメータ)
	 */
	@PageScope
	public String weekCd;

	/**
	 * 曜日テキスト
	 */
	@PageScope
	public String weekText;

	/**
	 * 対象曜日数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer weekCount;

	/**
	 * 販売数(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSadAmount;

	/**
	 * 来店組数(小計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long sumSalGroupCount;

	/**
	 * 来店人数(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalHeadCount;

	/**
	 * 購入金額(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sumSalTotal;

	/**
	 * 販売数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.00;▲#,##0.00")
	public float aveSadAmount;

	/**
	 * 来店組数(平均)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0.#")
	public float aveSalGroupCount;

	/**
	 * 来店人数(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSalHeadCount;

	/**
	 * 客単価(小計)
	 */
	@PageScope
	public String sumSalTotalPerHeadCntDisp;

	/**
	 * 購入金額(平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float aveSalTotal;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓内訳合計↓↓↓↓↓↓↓

	/**
	 * 販売数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float totalAveSadAmount;
	/**
	 * 来店組数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0.#")
	public float totalAveSalGroupCount;

	/**
	 * 来店人数(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float totalAveSalHeadCount;

	/**
	 * 客単価平均
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0.#")
	public float totalAveSalUnitPrice;

	/**
	 * 購入金額(合計平均)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.#;▲#,##0.#")
	public float totalAveSalTotal;
	/**
	 * 販売数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSadAmount;
	/**
	 * 来店組数(合計)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long totalSalGroupCount;

	/**
	 * 来店人数(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalHeadCount;

	/**
	 * 客単価(合計)
	 */
	@PageScope
	public BigDecimal totalSalTotalPerHeadCnt;

	/**
	 * 客単価(合計)表示用
	 */
	@PageScope
	public String totalSalTotalPerHeadCntDisp;


	/**
	 * 購入金額(合計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSalTotal;
	// ↑↑↑↑↑↑↑内訳合計↑↑↑↑↑↑↑
	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;


	/**
	 * 検索条件項目（販促ユーザグループリスト）
	 */
	@PageScope
	public List<FormListDto> schHaUserGrpCdItems;

	//---------------消費者種別リストSTERT-------------

	/**
	 * 消費者種別リストのIndex
	 */
	@PageScope
	public int salConsumerIndex;

	/**
	 * 消費者種別リストselectSalConsumerKbn
	 */
	@PageScope
	public List<ConsumerKbnDto> salConsumerItems;

	/**
	 * 消費者種別ＩＤ
	 */
	@PageScope
	public String itemCd;

	/**
	 * 消費者種別名文字数カット
	 */
	@PageScope
	public String cutItemNameDsp;

	/**
	 * 消費者種別名
	 */
	@PageScope
	public String itemName;

//	---------------消費者種別リストEND-------------


	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 内訳詳細リンク制御日数
	 */
	@PageScope
	public Integer daysLimit;

	/**
	 * 内訳詳細画面遷移制御
	 * true リンク許可
	 * false リンク制御
	 */
	@PageScope
	public boolean nextDataFlg;
	/**
	 * グラフリンク許可フラグ
	 */
	@PageScope
	public boolean graphLinkFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 売上TBL 検索キー
	 */
	@PageScope
	public SalesSKey skey;

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ（共通）
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 曜日条件をリスト内から選択した事を示すフラグ
	 */
	@PageScope
	public boolean weekSelected;

	/**
	 * 選択中消費者種別アイテムコード
	 */
	@SubapplicationScope
	public String selectSalConsumerKbn;
	/**
	 * 選択中消費者種別名
	 */
	@PageScope
	public String selectSalConsumerKbnName;

	//追加
	/**
	 * リスト区分コード（汎用マスターと商品コード共通）
	 */
	@PageScope
	public String kbnCd;
	/**
	 * 継承元の区分コード（商品コード・販促ユーザーコード）
	 */
	@PageScope
	public String beforeKbnCd;

	/**
	 * 継承元区分名（商品名・担当名）
	 */
	@PageScope
	public String beforeKbnName;
	/**
	 * 商品別フラグ
	 */
	@PageScope
	public boolean goodsFlg;
	/**
	 * 担当別フラグ
	 */
	@PageScope
	public boolean tantouFlg;

	/**
	 * ソースに２回同じ記述がされるのを防止
	 */
	@PageScope
	public boolean cssFlg;

	/*----------------------------------------------*/
	/*PDF印刷										*/
	/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02139Logic hmma02139Logic;

//	/**
//	 * 販促ユーザグループに関する共通ロジック
//	 */
//	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID )) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//商品別売上画面からのパラメータ入替
		if( !GrStr.isBlank(this.kbnCd) ){
			this.beforeKbnCd = this.kbnCd;
			this.kbnCd = null;
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//基準日(start)初期値セット
		if( null == this.kijyunDateStart )this.kijyunDateStart = GrDate.getSysDate();
		//基準日(end)初期値セット
		if( null == this.kijyunDateEnd )this.kijyunDateEnd = GrDate.getSysDate();
		//曜日リスト取得
		this.weekItems = this.hmma02139Logic.getWeekFormList();
		//初期曜日コードセット
		if( null == this.week )this.week = 1;
		//最大値初期化
		this.max1 = 0L;
		//消費者種別選択
		if( !GrStr.isBlank(this.itemCd) ){
			//消費者種別リストからのパラメータを受け取った場合に選択中消費者種別にセット
			this.selectSalConsumerKbn = this.itemCd;
			this.selectSalConsumerKbnName = this.itemName;
		}

		//消費者種別リスト取得
		this.consumerKnbLis();
		//検索
		this.serch();
		//カレンダーセット
		this.calendarSet();
		//商品別売上詳細の商品名取得
		if( this.goodsFlg )this.beforeKbnName = this.hmma02139Logic.getGoodsDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getGdsGoodsName();
		//担当別売上詳細の担当者名取得
		if( this.tantouFlg ){
			if( GrStr.isBlank(this.beforeKbnCd) ){
				this.beforeKbnName = this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null");
			}else{
				this.beforeKbnName = this.hmma02139Logic.getHansokuUserDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getHaUserName();
			}
		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * カレンダーセット
	 */
	private void calendarSet(){

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//選択期間曜日取得
		this.weekTextStart = GrDate.getDayOfWeek(this.kijyunDateStart);
		this.weekTextEnd = GrDate.getDayOfWeek(this.kijyunDateEnd);

	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			//時間帯売上取得
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//店舗グル―プ選択時処理
		if( true == this.listSelected ){
			//時間帯売上取得
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//曜日リスト選択処理
		if( true == this.weekSelected ){
			//曜日別売上取得
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			//曜日別売上取得
			this.doSerch();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		this.calendarSelected = false;
		this.listSelected = false;
		this.weekSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 再表示ボタン処理
	 */
	public Class<?> doSerch() {

		//購入履歴取得
		this.serch();
		//カレンダーセット
		this.calendarSet();

		return null;
	}

	/**
	 * 消費者種別リスト取得
	 */
	private void consumerKnbLis(){
		//消費者種別名カットサイズセット
		Integer cutItemNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02139.salConsumerKbn.cutsize");
		//消費者種別リスト取得
		/* Change start n.shinki 年代マスタの設定 */
//		this.salConsumerItems = this.hmma02139Logic.getCutItemNameLis(HmConst.HCD_CONSUMER_KBN, cutItemNameSize);
		this.salConsumerItems = this.hmma02139Logic.getCutItemNameLis(this.hansokuUserDto.getCompanyCd(), cutItemNameSize);
		/* Change end n.shinki 年代マスタの設定 */

	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch(){

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		if( !GrStr.isBlank( this.selectSalConsumerKbn ) ){//消費者種別選択時
			//選択消費者種別名取得
			/* Change start n.shinki 年代マスタの設定 */
//			this.selectSalConsumerKbnName = this.hmCommonLogic.getItemName( HmConst.HCD_CONSUMER_KBN, this.selectSalConsumerKbn);
			this.selectSalConsumerKbnName = this.hmma02139Logic.getConsumerKbnName( this.hansokuUserDto.getCompanyCd(), this.selectSalConsumerKbn );
			/* Change end n.shinki 年代マスタの設定 */
		}else{//消費者種別未選択（初期表示）
			//初期値選択中消費者コード取得
			this.selectSalConsumerKbn = this.salConsumerItems.get(0).getItemCd();
			//初期消費者名取得
			this.selectSalConsumerKbnName = this.salConsumerItems.get(0).getItemName();
		}
		//週リスト取得
		if( this.goodsFlg ){
			//商品対応（販売数 表示）
			this.weeklyItems =
				this.hmma02139Logic.getAnalyzeTermWeeklyByGoods(
						this.hansokuUserDto.getCompanyCd(),
						officeCd,
						this.kijyunDateStart,
						this.kijyunDateEnd,
						this.week,
						this.beforeKbnCd,
						this.selectSalConsumerKbn,
						this.dispZeinuki);
		}else{
			//商品非対応（組数・客数 表示）
			this.weeklyItems = this.hmma02139Logic.getAnalyzeTermWeekly(
					this.hansokuUserDto.getCompanyCd(),
					officeCd,
					this.kijyunDateStart,
					this.kijyunDateEnd,
					this.week,
					this.beforeKbnCd,
					this.selectSalConsumerKbn,
					false, false, this.dispZeinuki);
		}
		//集計データセット
		dataSet();
	}

	/**
	 * 集計データセット
	 */
	private void dataSet(){
		//売上データの有無
		if( new Long(0).compareTo(this.hmma02139Logic.getTotalSalHeadCount()) != 0 ||
				new Long(0).compareTo(this.hmma02139Logic.getTotalSadAmount()) != 0 ){
			this.totalSadAmount = this.hmma02139Logic.getTotalSadAmount();
			this.totalSalGroupCount = this.hmma02139Logic.getTotalSalGroupCount();
			this.totalSalHeadCount = this.hmma02139Logic.getTotalSalHeadCount();
			this.totalSalTotal = this.hmma02139Logic.getTotalSalTotal();
			this.totalSalTotalPerHeadCnt = this.hmma02139Logic.getTotalSalTotalPerHeadCnt();
			this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			this.totalAveSadAmount = this.hmma02139Logic.getTotalAveSadAmount();
			this.totalAveSalGroupCount = this.hmma02139Logic.getTotalAveSalGroupCount();
			this.totalAveSalHeadCount = this.hmma02139Logic.getTotalAveSalHeadCount();
			this.totalAveSalTotal = this.hmma02139Logic.getTotalAveSalTotal();
			this.max1 = this.hmma02139Logic.getMax1();

			// 返品(負数)対応
			if(0 > this.totalSalHeadCount || 0 > this.totalSalTotal) {
				// 客単価は算出しない
				this.totalSalTotalPerHeadCnt = BigDecimal.ZERO;
				this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
			}

			//内訳詳細リンクリミット取得
			daysLimit = this.hmCommonLogic.getIntegerParam(null, null,"hmma02139.dsys.limit");
			//参照期間を取得
			long days = ( (this.kijyunDateEnd.getTime() - this.kijyunDateStart.getTime()) / 86400000 ) + 1 ;

			if ( days > daysLimit) {
				//詳細リンク制御
				this.nextDataFlg = false;
			} else {
				//詳細リンク許可
				this.nextDataFlg = true;
			}
			//グラフリンク許可フラグtrueセット
			this.graphLinkFlg = true;

		}else{
			//集計データ初期化
			this.dataFormat();
		}
	}

	/**
	 * 集計データ初期化
	 */
	public void dataFormat(){

		this.totalSalGroupCount = 0L;
		this.totalSalHeadCount = 0L;
		this.totalSalTotal = 0L;
		this.totalSalTotalPerHeadCnt = new BigDecimal(0);
		this.totalSalTotalPerHeadCntDisp = GrStr.fractionSpace(this.totalSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		this.totalAveSalGroupCount = 0F;
		this.totalAveSalHeadCount = 0F;
		this.totalAveSalTotal = 0F;
		//グラフリンク許可フラグfalseセット
		this.graphLinkFlg = false;
	}


	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		//ブラウザー戻るボタンでnullの場合再度検索
		if( null == this.max1)this.serch();

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfに最大値セット
		this.hmma02139Logic.setMax1(this.max1);
		//pdfに合計値セット
		this.hmma02139Logic.setTotalSadAmount(this.totalSadAmount);
		this.hmma02139Logic.setTotalSalGroupCount(this.totalSalGroupCount);
		this.hmma02139Logic.setTotalSalHeadCount(this.totalSalHeadCount);
		this.hmma02139Logic.setTotalSalTotal(this.totalSalTotal);
		this.hmma02139Logic.setTotalAveSadAmount(this.totalAveSadAmount);
		this.hmma02139Logic.setTotalAveSalGroupCount(this.totalAveSalGroupCount);
		this.hmma02139Logic.setTotalAveSalHeadCount(this.totalAveSalHeadCount);
		this.hmma02139Logic.setTotalAveSalTotal(this.totalAveSalTotal);
		//pdfデータ生成
		int table_width[] = null;
		if( goodsFlg ){
			table_width = new int[]{30,30,40};
		}else{
			table_width = new int[]{25,25,25,25};
		}
		//タイトル用期間
		String kikan = GrDate.dateToStr(this.kijyunDateStart, "yyyy/MM/dd") + "～" + GrDate.dateToStr(this.kijyunDateEnd, "yyyy/MM/dd");
		this.hmma02139Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				(GrStr.isBlank(this.beforeKbnName)? this.selectSalConsumerKbnName + "会計曜日一覧"  + kikan :  this.selectSalConsumerKbnName + "会計曜日一覧（" + this.beforeKbnName + "）" + kikan) +
				"（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
				this.weeklyItems,
				8,
				this.goodsFlg ? 3 : ( this.isPosKbn() ? 5 : 4 ),
				table_width,
				this.goodsFlg,
				this.isPosKbn());
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 会計集計（日別）遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	@Override
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}

	/**
	 * 商品別売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	@Override
	public Class<?> doHmma02113() {

		//商品別日付売上
		return Hmma02113Page.class;
	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	@Override
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
	/**
	 * 日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	@Override
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 月別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02135() {

		return Hmma02135Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.EXCLUDE, properties="year" )
	public Class<?> doHmma02137() {

		return Hmma02137Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.EXCLUDE, properties="kijyunDateStart,kijyunDateEnd" )
	public Class<?> doHmma02131() {

		return Hmma02131Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE, properties="kijyunDateStart,kijyunDateEnd" )
	public Class<?> doHmma02139() {

		return Hmma02139Page.class;
	}

	/**
	 * 売上実績画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	public Class<?> doHmma02180() {
		return Hmma02180Page.class;
	}

	/**
	 * 店舗比較表画面遷移
	 * @return
	 */
	@Override
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
	}


	/**
	 * サブメニューの表示切替
	 * @return
	 */
	public String getSubMenuStyle(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}


	/**
	 * 客層別売上項目
	 * @return
	 */
	public String getCustomerStyle(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 売上高MAX表示
	 * @return　商品詳細以外表示
	 */
	public String getMaxTotalStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * 販売数MAX表示
	 * @return　商品詳細のみ表示
	 */
	public String getMaxAmontStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 商品別売上（日付）詳細項目
	 * @return
	 */
	public String getGoodsStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 担当別売上（日付）詳細項目
	 * @return
	 */
	public String getTantouStyle(){

		if( this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * サブ機能メニュー客層別表示
	 * @return
	 */
	public String getCustomer3Style(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * 商品別売上に戻るボタン
	 * @return
	 */
	public String getGoods3Style(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 担当別売上に戻るボタン
	 * @return
	 */
	public String getTantou2Style(){

		if( this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * サブ機能メニュー商品別売上表示
	 * @return
	 */
	public String getGoods4Style(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * サブ機能メニュー担当別売上表示
	 * @return
	 */
	public String getTantou3Style(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * サブ機能メニュー売上実績表示
	 * @return
	 */
	public String getSalesResultsStyle(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * サブ機能メニュー店舗比較表表示
	 * @return
	 */
	public String getTenpoHikakuStyle(){

		if( !this.goodsFlg && !this.tantouFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/


	/**
	 * 曜日集計onclickのダイナミックプロパティ
	 * @return
	 */

	public String getDoHmma02145Onclick(){
		AnalyzeDataDto weekDto = this.weeklyItems.get(this.weeklyIndex);
		//会計別＞曜日集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02145BySalConsumerKbn(" + weekDto.getWeekCd() + ")";

	}

	/**
	 * 消費者種別名ツールチップのダイナミックプロパティ
	 * @return　　cutItemNameDsp
	 */
	public String getSalConsumerKbnNameTpTitle() {
		return this.itemName;
	}

	/**
	 * リンク有り（販促ユーザリスト）
	 * @return 選択外の販促ユーザ
	 */
	public String getSalConsumerKbnLinkStyle(){

		if( !this.salConsumerItems.get(this.salConsumerIndex).getItemCd().equals(this.selectSalConsumerKbn) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * リンク無し（販促ユーザリスト）
	 * @return 選択中の販促ユーザ
	 */
	public String getSalConsumerKbnLinkoutStyle(){

		if( this.salConsumerItems.get(this.salConsumerIndex).getItemCd().equals(this.selectSalConsumerKbn) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * リンク有（グラフ）
	 * @return 売上データ存在する場合グラフへのリンク表示
	 */
	public String getGraphLinkStyle(){

		if( this.graphLinkFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * 詳細画面遷移
	 * @return 売上がある場合表示
	 */
	public String getDoHmma02145Style(){

		if( this.sumSalHeadCount.longValue() != 0L ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 *　組数項目表示
	 * @return 商品詳細のみ表示
	 */
	public String getAmountStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 *　組数項目表示
	 * @return 商品詳細以外表示
	 */
	public String getGroupStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 客数項目表示
	 * @return 商品詳細以外表示
	 */
	public String getHeadStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 販売数
	 * @return 商品詳細のみ表示
	 */
	public String getAmountTdStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 組数
	 * @return 商品詳細以外表示
	 */
	public String getGroupTdStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 客数
	 * @return 商品詳細以外表示
	 */
	public String getHeadTdStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 *　販売数用項目名表示
	 * @return 商品詳細のみ表示
	 */
	public String getTotalGoodsNameStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 組数・客数用項目名表示
	 * @return 商品詳細以外表示
	 */
	public String getTotalNotGoodsNameStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 販売数合計表示
	 * @return 商品詳細の場合表示
	 */
	public String getTotalAmountTdStyle(){

		if( this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 組数合計表示
	 * @return 商品詳細以外表示
	 */
	public String getTotalGroupTdStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}

	/**
	 * 客数合計表示
	 * @return 商品詳細以外表示
	 */
	public String getTotalHeadTdStyle(){

		if( !this.goodsFlg ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
//	public String getWeeklyrowStyleClass() {
//		//販売数最大値の場合
//		if( !new Long(0).equals(this.max1) && this.sumSalTotal.equals(this.max1) )return HmConst.CLASS_MAX;
//		return ( this.weeklyIndex + 1 ) % 2 == 0 ? HmConst.CLASS_EVEN
//				: HmConst.CLASS_ODD;
//	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getWeeklyrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//売上高最大値の場合
		if(  !new Long( 0 ).equals( this.max1 )
				&& this.weeklyItems.get(this.weeklyIndex).getSumSalTotal().equals(this.max1) )
			ret += HmConst.CLASS_TR_MAX;

		//奇数行
		else if((weeklyIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 店舗グループリスト
	 * @return 単独店舗権限以外表示
	 */
	public String getTenpoGroupStyle(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 消費者種別アイコン設定
	 * @return
	 */
	public String getconsumerKbnIconStyleClass(){
		for(ConsumerKbnDto dtoConsumerKbn : salConsumerItems) {
			if(dtoConsumerKbn.getConsumerKbnCd().equals(this.itemCd)) {
				String sex = dtoConsumerKbn.getSex();
				if(HmConst.SEX_MAN.equals(sex)) {
					return "icoMale";
				} else if(HmConst.SEX_WOMAN.equals(sex)) {
					return "icoFemale";
				}
				break;
			}
		}
		return "";
	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "3";
		return "2";
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDateStart = GrDate.addDate(this.kijyunDateStart, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
//			return true;
//		}else{
//			return false;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate2() throws Exception {

		this.kijyunDateEnd = GrDate.addDate(this.kijyunDateEnd, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate2(){

		if(this.kijyunDateStart == null || GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.kijyunDateStart, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate2(){

		if(GrDate.dateToStr(this.kijyunDateEnd, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}

}
