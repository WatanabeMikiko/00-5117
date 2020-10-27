/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 客別売上－月別
 * @author matuda
 */
public class Hmma02135Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/
//	/**
//	 * サブウインドウの戻り先
//	 */
//	@SubapplicationScope
//	public Class windowRetPage2;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02135";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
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

//	/**
//	 * 年(基準年)
//	 */
//	@SubapplicationScope
//	@Required
//	public Integer year;
//
//	/**
//	 * 月リスト（1月～12月まで）
//	 */
//	@PageScope
//	public List<FormListDto> monthItems;
//
//	/**
//	 * 月(基準月)
//	 */
//	@SubapplicationScope
//	@Required
//	public Integer month;

	/**
	 * 内訳選択表示月('yyyy-MM')
	 */
	@PageScope
	public String selMonthlyDsp;

	// ↓↓↓↓↓↓↓↓比較表期間↓↓↓↓↓↓↓↓
	/**
	 * 基準期間
	 */
	@PageScope
	public String hikakuDate1;
	/**
	 * 比較期間2
	 */
	@PageScope
	public String hikakuDate2;
	/**
	 * 比較期間3
	 */
	@PageScope
	public String hikakuDate3;
	/**
	 * 比較期間4
	 */
	@PageScope
	public String hikakuDate4;
	/**
	 * 比較期間5
	 */
	@PageScope
	public String hikakuDate5;
	// ↑↑↑↑↑↑↑↑比較表期間↑↑↑↑↑↑↑↑


	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 比較表の変動単位
	 */
	@PageScope
	public String taniMei;
	/**
	 * 比較表のIndex
	 */
	@PageScope
	public int hikakuIndex;

	/**
	 * 比較表リスト
	 */
	@PageScope
	public List<HikakuDto> hikakuItems;
		//-----比較リスト内項目START------
		/**
		 * 売上データの有り無し（リンク判断に使用）
		 * true:データ有り false:データ無し
		 */
		@PageScope
		public boolean dataFlg;
		/**
		 * リスト区分コード（汎用マスターと商品コード共通）
		 */
		@PageScope
		public String kbnCd;

		/**
		 * リスト区分名
		 */
		@PageScope
		public String kbnName;

		/**
		 * リスト区分名（文字数カット）
		 */
		@PageScope
		public String kbnCutNameDsp;

		/**
		 *  基準１列目（来店組数）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Long groupCount1;

		/**
		 *  基準１列目（来店人数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long headCount1;

		/**
		 * 基準１列目（販売数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salCnt1;

		/**
		 * 基準１列目（売上合計）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salTotal1;

//		/**
//		 * 基準１列目（新規）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long firstHeadCount1;
//
//		/**
//		 * 基準１列目（リピート）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long repeaterHeadCount1;
//
//		/**
//		 * 基準１列目（指名数）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long nominateCount1;

		/**
		 * 基準１列目（客単価）
		 */
		@PageScope
		public BigDecimal salTotalPerHeadCnt1;

		/**
		 * 基準１列目（客単価表示用）
		 */
		@PageScope
		public String salTotalPerHeadCnt1Disp;

		/**
		 *  基準２列目（来店組数）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Long groupCount2;

		/**
		 * ２列目（来店数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long headCount2;

//		/**
//		 * ２列目（新規）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long firstHeadCount2;
//
//		/**
//		 * ２列目（リピート）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long repeaterHeadCount2;
//
//		/**
//		 * ２列目（指名数）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long nominateCount2;

		/**
		 * ２列目（販売数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salCnt2;

		/**
		 * ２列目（売上合計）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salTotal2;

		/**
		 * ２列目（比較割合）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Integer salPercent2;

		/**
		 * 基準２列目（客単価）
		 */
		@PageScope
		public BigDecimal salTotalPerHeadCnt2;

		/**
		 * 基準２列目（客単価表示用）
		 */
		@PageScope
		public String salTotalPerHeadCnt2Disp;

		/**
		 *  基準３列目（来店組数）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Long groupCount3;

		/**
		 * ３列目（来店数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long headCount3;

//		/**
//		 * ３列目（新規）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long firstHeadCount3;
//
//		/**
//		 * ３列目（リピート）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long repeaterHeadCount3;
//
//		/**
//		 * ３列目（指名数）
//		 */
//		@PageScope
//		@NumberConverter(pattern="#,##0;▲#,##0")
//		public Long nominateCount3;

		/**
		 * ３列目（販売数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salCnt3;

		/**
		 * ３列目（売上合計）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salTotal3;

		/**
		 * ３列目（比較割合）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Integer salPercent3;

		/**
		 * 基準３列目（客単価）
		 */
		@PageScope
		public BigDecimal salTotalPerHeadCnt3;

		/**
		 * 基準３列目（客単価表示用）
		 */
		@PageScope
		public String salTotalPerHeadCnt3Disp;

		/**
		 *  基準４列目（来店組数）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Long groupCount4;

		/**
		 * ４列目（来店数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long headCount4;

		/**
		 * ４列目（販売数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salCnt4;

		/**
		 * ４列目（売上合計）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salTotal4;

		/**
		 * ４列目（比較割合）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Integer salPercent4;

		/**
		 * 基準４列目（客単価）
		 */
		@PageScope
		public BigDecimal salTotalPerHeadCnt4;

		/**
		 * 基準４列目（客単価表示用）
		 */
		@PageScope
		public String salTotalPerHeadCnt4Disp;

		/**
		 *  基準５列目（来店組数）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Long groupCount5;

		/**
		 * ５列目（来店数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long headCount5;

		/**
		 * ５列目（販売数）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salCnt5;

		/**
		 * ５列目（売上合計）
		 */
		@PageScope
		@NumberConverter(pattern="#,##0;▲#,##0")
		public Long salTotal5;

		/**
		 * ５列目（比較割合）
		 */
		@PageScope
		@NumberConverter(pattern = "#,##0")
		public Integer salPercent5;

		/**
		 * 基準５列目（客単価）
		 */
		@PageScope
		public BigDecimal salTotalPerHeadCnt5;

		/**
		 * 基準５列目（客単価表示用）
		 */
		@PageScope
		public String salTotalPerHeadCnt5Disp;
		//-----比較リスト内項目END------

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑


	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

	/**
	 * 商品別フラグ
	 */
	@PageScope
	public boolean goodsFlg;

//	/**
//	 * 担当別フラグ
//	 */
//	@PageScope
//	public boolean tantouFlg;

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
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 比較月１検索キー
	 */
	@PageScope
	public SalesSKey skey1;
	/**
	 * 比較月２検索キー
	 */
	@PageScope
	public SalesSKey skey2;
	/**
	 * 比較月３検索キー
	 */
	@PageScope
	public SalesSKey skey3;
	/**
	 * 比較月４検索キー
	 */
	@PageScope
	public SalesSKey skey4;
	/**
	 * 比較月５検索キー
	 */
	@PageScope
	public SalesSKey skey5;
	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 比較最大値1
	 */
	@PageScope
	public Long max1;
	/**
	 * 比較最大値2
	 */
	@PageScope
	public Long max2;
	/**
	 * 比較最大値3
	 */
	@PageScope
	public Long max3;
	/**
	 * 比較最大値4
	 */
	@PageScope
	public Long max4;
	/**
	 * 比較最大値5
	 */
	@PageScope
	public Long max5;

	/**
	 * ソースに２回同じ記述がされるのを防止
	 */
	@PageScope
	public boolean cssFlg;

	/**
	 * 同時期フラグ
	 */
	@PageScope
	public boolean douzikiFlag;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02135Logic hmma02135Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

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
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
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

		//選択店舗グループ名取得
		this.selectTenpoGroupName =
			this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//年リスト取得
		this.yearItems = this.hmma02135Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
//		//月間リスト取得
//		this.monthItems = this.hmma02135Logic.getMonthFormList();
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));
		//最大値初期化
		this.max1 = 0L;this.max2 = 0L;this.max3 = 0L;
		//比較表項目セット
		this.hikakuSet();
		//商品別売上詳細の商品名取得
		if( this.goodsFlg )this.beforeKbnName = this.hmma02135Logic.getGoodsDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getGdsGoodsName();
//		//担当別売上詳細の担当者名取得
//		if( this.tantouFlg ){
//			if( GrStr.isBlank(this.beforeKbnCd) ){
//				this.beforeKbnName = this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null");
//			}else{
//				this.beforeKbnName = this.hmma02135Logic.getHansokuUserDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getHaUserName();
//			}
//		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			//比較表取得
			this.hikakuSet();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			//比較表取得
			this.hikakuSet();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.hikakuSet();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		this.monthlySelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();


		if( !this.goodsFlg /*&& !this.tantouFlg*/ ){
			//表示
			this.cssFlg = false;
		}else{
			//非表示
			this.cssFlg = true;
		}

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 比較一覧をセット
	 * @throws ParseException
	 */
	private void hikakuSet() throws ParseException{

		//今月選択時は同時期フラグtrue
		this.douzikiFlag = (this.year == GrDate.getNowYear() && this.month == GrDate.getNowMonth());

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//---------基準月----------
		//年リスト+月リストから基準月セット
		if( this.month <= 9 ){
			this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}

		//集計
//		if (tantouFlg) {
//			this.skey1 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate1, true, true, this.dispZeinuki);
//		} else {
			this.skey1 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate1, false, false, this.dispZeinuki);
//		}

		//---------前月-----------
		//日付取得
		this.hikakuDate2 = this.hmma02135Logic.addMonthly(this.hikakuDate1, -1 );
		//集計
//		if (tantouFlg) {
//			this.skey2 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate2, true, true, this.dispZeinuki);
//		} else {
			this.skey2 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate2, false, false, this.dispZeinuki);
//		}

		//---------前月同時期-----------
		if(this.douzikiFlag){
			//日付取得
			this.hikakuDate4 = this.hmma02135Logic.getMonthlyDouzikiDsp(this.hikakuDate2);
			//集計
			this.skey4 = this.hmma02135Logic.getMonthlyDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate2, false, false, this.dispZeinuki);
		}

		//---------前年-----------
		//日付取得
		this.hikakuDate3 = this.hmma02135Logic.addMonthly(this.hikakuDate1, -12 );
		//集計
//		if (tantouFlg) {
//			this.skey3 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate3, true, true, this.dispZeinuki);
//		} else {
			this.skey3 = this.hmma02135Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate3, false, false, this.dispZeinuki);
//		}

		//---------前年同時期-----------
		if(this.douzikiFlag){
			//日付取得
			this.hikakuDate5 = this.hmma02135Logic.getMonthlyDouzikiDsp(this.hikakuDate3);
			//集計
			this.skey5 = this.hmma02135Logic.getMonthlyDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate3, false, false, this.dispZeinuki);
		}
		//---------比較表データセット-----------
		/* Change start n.shinki 年代マスタの設定 */
//		this.hikakuItems = this.hmma02135Logic.hikakuListDataSet(skey1, skey2, skey3, null, null, goodsFlg, tantouFlg, beforeKbnCd);
		this.hikakuItems = this.hmma02135Logic.hikakuListDataSet(skey1, skey2, skey3, skey4, skey5, goodsFlg, false, beforeKbnCd, this.hansokuUserDto.getCompanyCd());
		/* Change end n.shinki 年代マスタの設定 */

		//比較表変動単位セット
		if( this.goodsFlg ){
			this.taniMei = "個";
		}else{
			this.taniMei = "人";
		}
		//最大値セット
		this.max1 = this.hmma02135Logic.getMax1();
		this.max2 = this.hmma02135Logic.getMax2();
		this.max3 = this.hmma02135Logic.getMax3();
		this.max4 = this.hmma02135Logic.getMax4();
		this.max5 = this.hmma02135Logic.getMax5();

	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.hikakuItems != null && !this.hikakuItems.isEmpty()) {

			String date1 = this.hikakuDate1;
			String date2 = this.hikakuDate2;
			String date3 = this.hikakuDate3;
			String date4 = null;
			String date5 = null;
			if(this.douzikiFlag){
				date4 = this.hikakuDate4;
				date5 = this.hikakuDate5;
			}

			HmCsvInterface impl = new HmCsvByVariousSalesImpl(
					this.hikakuItems,
					this.goodsFlg ? HmCsvByVariousSalesImpl.SelectType.TYPE_MONTH
							: HmCsvByVariousSalesImpl.SelectType.TYPE_MONTH_CUSTOMER,
					date1, date2, date3, date4, date5, this.dispZeinuki,  this.selectTenpoGroupName, date1, GrDate.getSysDate(), this
							.isPosKbn(), false, this.goodsFlg, this.douzikiFlag);

			// CSVファイル出力パスの作成
			StringBuilder builder = new StringBuilder(
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			builder.append(File.separator);
			builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			builder.append(File.separator);
			builder.append(this.tmpFolder);

			// ディレクトリパス
			String dir = builder.toString();

			builder.append(File.separator);
			builder.append(HmConst.EXPDATA_CSV_PATH);

			// ブラウザ用ファイル名
			String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

			// CSV出力ロジックのインスタンス
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext,
					this.response, impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		//ブラウザー戻るボタンでnullの場合再度検索
		if( null == this.max1)this.hikakuSet();

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfに最大値セット
		this.hmma02135Logic.setMax1(this.max1);
		this.hmma02135Logic.setMax2(this.max2);
		this.hmma02135Logic.setMax3(this.max3);
		if(this.douzikiFlag){
			this.hmma02135Logic.setMax4(this.max4);
			this.hmma02135Logic.setMax5(this.max5);
		}
		//pdfデータ生成
//		if(!this.tantouFlg){
			int table_width[] = null;
			if( goodsFlg ){
				table_width = this.douzikiFlag ? new int[]{15,10,12,10,12,12,10,12,12,10,12,12,10,12,12} : new int[]{15,10,12,10,12,12,10,12,12};
			}else{
				if( this.isPosKbn() ){
					table_width = this.douzikiFlag ? new int[]{15,5,5,10,10,5,5,10,10,10,5,5,10,10,10,5,5,10,10,10,5,5,10,10,10} : new int[]{15,5,5,10,10,5,5,10,10,10,5,5,10,10,10};
				} else {
					table_width = this.douzikiFlag ? new int[]{15,5,10,10,5,10,10,10,5,10,10,10,5,10,10,10,5,10,10,10} : new int[]{15,5,10,10,5,10,10,10,5,10,10,10};
				}		}
			this.hmma02135Logic.createPdf(
					this.hansokuUserDto.getHaUserName(),
					this.selectTenpoGroupName,
					tmpFolder,
					(GrStr.isBlank(this.beforeKbnName)? "客層別売上集計 月別一覧" : "客層別売上集計 月別一覧（" + this.beforeKbnName + "）") +
					"（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
					hikakuItems,
					hikakuDate1,
					hikakuDate2,
					hikakuDate3,
					hikakuDate4,
					hikakuDate5,
					"比較月",
					"当月",
					"前月",
					"前年",
					"前月同時期",
					"前年同時期",
					"客層種別",
					"当月／\n比較月",
					6,
					this.goodsFlg ? (this.douzikiFlag ? 15 : 9) : (this.isPosKbn() ? (this.douzikiFlag ? 25 : 15) : (this.douzikiFlag ? 20 : 12)),
					table_width,
					this.goodsFlg,
					this.isPosKbn(),
					this.douzikiFlag);
			this.pdfPrintFlg = true;
//		}else{
//			//担当別
//			this.hmma02135Logic.createPdf(
//					this.hansokuUserDto.getHaUserName(),
//					this.selectTenpoGroupName,
//					tmpFolder,
//					"客層別売上集計会計月別一覧（" + this.beforeKbnName + "）",
//					hikakuItems,
//					this.hikakuDate1,
//					this.hikakuDate2,
//					this.hikakuDate3,
//					5,
//					this.isPosKbn());
//
//			this.pdfPrintFlg = true;
//		}


		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}


//	/**
//	 * 商品別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02113() {
//
//		//商品別日付売上
//		return Hmma02113Page.class;
//	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
//	/**
//	 * 日別画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02133() {
//
//		return Hmma02133Page.class;
//	}

	/**
	 * 月別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.EXCLUDE, properties="year,month" )
	public Class<?> doHmma02135() {

		return Hmma02135Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02137() {

		return Hmma02137Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02131() {

		return Hmma02131Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02139() {

		return Hmma02139Page.class;
	}

//	/**
//	 * 売上実績画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
//	public Class doHmma02180() {
//		return Hmma02180Page.class;
//	}
//
//	/**
//	 * 店舗比較表画面遷移
//	 * @return
//	 */
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma021A0() {
//		return Hmma021A0Page.class;
//	}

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

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * リンク有り（グラフ）
	 * @return 売上データある場合表示
	 */
	public boolean getChart(){

		if( this.hikakuItems.get(this.hikakuIndex).isDataFlg() ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * グラフonclickのダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma02136Onclick(){
		HikakuDto dto = this.hikakuItems.get(this.hikakuIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02136('" + dto.getKbnCd() + "',"
							+ dto.getGroupCount1() + ","
							+ dto.getHeadCount1() + ","
							+ dto.getFirstHeadCount1() + ","
							+ dto.getRepeaterHeadCount1() + ","
							+ dto.getNominateCount1() + ","
							+ dto.getSalTotal1() + ","
							+ dto.getGroupCount2() + ","
							+ dto.getHeadCount2() + ","
							+ dto.getFirstHeadCount2() + ","
							+ dto.getRepeaterHeadCount2() + ","
							+ dto.getNominateCount2() + ","
							+ dto.getSalTotal2() + ","
							+ dto.getGroupCount3() + ","
							+ dto.getHeadCount3() + ","
							+ dto.getFirstHeadCount3() + ","
							+ dto.getRepeaterHeadCount3() + ","
							+ dto.getNominateCount3() + ","
							+ dto.getSalTotal3() + ","
							+ dto.getSalCnt1() + ","
							+ dto.getSalCnt2() + ","
							+ dto.getSalCnt3() + ");";

	}


	/**
	 * 比較表の項目名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.hikakuItems.get(this.hikakuIndex).getKbnName();
	}

	/**
	 * リンク有り（比較グラフ1）
	 * @return 売上データある場合表示
	 */
	public boolean getHikakugraph1(){

		if( !new Long( 0 ).equals(this.max1) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * リンク有り（比較グラフ2）
	 * @return 売上データある場合表示
	 */
	public boolean getHikakugraph2(){

		if( !new Long( 0 ).equals(this.max2) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * リンク有り（比較グラフ3）
	 * @return 売上データある場合表示
	 */
	public boolean getHikakugraph3(){

		if( !new Long( 0 ).equals(this.max3) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakurowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((hikakuIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max1Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max2Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max3Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
//	/**
//	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku1Max5Style() {
//		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
//	}
//
//	/**
//	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku1Max6Style() {
//		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
//	}
//
//	/**
//	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku1Max7Style() {
//		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
//	}

	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max4Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}

	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max1Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max2Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max3Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max4Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max5Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
//	/**
//	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku2Max6Style() {
//		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
//	}
//	/**
//	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku2Max7Style() {
//		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
//	}
//	/**
//	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku2Max8Style() {
//		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
//	}

	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max1Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max2Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max3Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max4Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max5Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
//	/**
//	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku3Max6Style() {
//		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
//	}
//	/**
//	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku3Max7Style() {
//		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
//	}
//	/**
//	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
//	 * @return cssのクラス名
//	 */
//	public String gethikaku3Max8Style() {
//		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
//	}

	/**
	 * 比較項目売上高で前月同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku4Max1Style() {
		return !new Long( 0 ).equals(this.max4) && (this.max4.equals(this.salTotal4) || this.max4.equals(this.salCnt4)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前月同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku4Max2Style() {
		return !new Long( 0 ).equals(this.max4) && (this.max4.equals(this.salTotal4) || this.max4.equals(this.salCnt4)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前月同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku4Max3Style() {
		return !new Long( 0 ).equals(this.max4) && (this.max4.equals(this.salTotal4) || this.max4.equals(this.salCnt4)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前月同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku4Max4Style() {
		return !new Long( 0 ).equals(this.max4) && (this.max4.equals(this.salTotal4) || this.max4.equals(this.salCnt4)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前月同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku4Max5Style() {
		return !new Long( 0 ).equals(this.max4) && (this.max4.equals(this.salTotal4) || this.max4.equals(this.salCnt4)) ? HmConst.STYLE_MAX : "";
	}

	/**
	 * 比較項目売上高で前年同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max1Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前年同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max2Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前年同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max3Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前年同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max4Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前年同時期の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max5Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}

	/**
	 * 項目「当日／比較日」の％表示
	 * @return 比較割合ある場合表示
	 */
	public boolean getPercentDsp2(){

		if( null != this.salPercent2 ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 項目「当日／比較日」の％表示
	 * @return 比較割合ある場合表示
	 */
	public boolean getPercentDsp3(){

		if( null != this.salPercent3 ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 項目「当日／比較日」の％表示
	 * @return 比較割合ある場合表示
	 */
	public boolean getPercentDsp4(){

		if( null != this.salPercent4 ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 項目「当日／比較日」の％表示
	 * @return 比較割合ある場合表示
	 */
	public boolean getPercentDsp5(){

		if( null != this.salPercent5 ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループリスト
	 * @return 単独店舗権限以外表示
	 */
	public String getTenpoGroupStyle(){

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((hikakuIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;

	}

	/**
	 * 比較項目1タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle1Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 1;
	}
	/**
	 * 比較項目2タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle2Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目3タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle3Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目4タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle4Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目5タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle5Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}

	/**
	 * 比較項目1期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan1Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 1;
	}
	/**
	 * 比較項目2期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan2Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目3期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan3Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目4期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan4Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}
	/**
	 * 比較項目5期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan5Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + /*(this.tantouFlg?3:0) +*/ 2 ) ) + 2;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		if( !this.goodsFlg /*&& !this.tantouFlg*/ ){
			return HmConst.HMMA_LAYOUT_HTML;
		}else{
			//別画面用
			return null;
		}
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
	 * メイン画面として表示する場合
	 * @return
	 */
	public boolean getmainFlg(){
		return !this.goodsFlg /*&& !this.tantouFlg*/;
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		if(calMonth > nowMonth) ret += "calendarDisabled";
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
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma02135Form'," + this.label + ",12)";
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

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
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

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0){
			return false;
		}else{
			return true;
		}

	}
}
