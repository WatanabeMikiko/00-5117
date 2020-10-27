/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 客層別売上－日別
 * （商品別売上－日別・担当別売上－日別の詳細画面兼用）
 * @author matuda
 */
public class Hmma02133Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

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
	 * 継承元の区分コード（商品コード・販促ユーザーコード）
	 */
	@PageScope
	public String beforeKbnCd;

	/**
	 * 継承元区分名（商品名・担当名）
	 */
	@PageScope
	public String beforeKbnName;

	//-------save data--------
	//	/**
	//	 * 一覧絞込みキー（商品グループ）　商品別
	//	 */
	//	@SubapplicationScope
	//	public String schGoodsGroup;
	//
	//	/**
	//	 * 一覧絞込みキー（販促ユーザーグループ）担当別
	//	 */
	//	@SubapplicationScope
	//	public String schHaUserGrpCd;

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/
	//	/**
	//	 * サブウインドウの戻り先
	//	 */
	//	@SubapplicationScope
	//	public Class windowRetPage;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02133";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	// ↓↓↓↓↓↓↓↓比較表日付↓↓↓↓↓↓↓↓
	//------基準日-----
	/**
	 * 基準日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate1;
	/**
	 * 基準曜日
	 */
	@PageScope
	public String hikakuWeekText1;

	//------前日-----
	/**
	 * 前日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate2;
	/**
	 * 前日曜日
	 */
	@PageScope
	public String hikakuWeekText2;
	//------前週-----
	/**
	 * 前週
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate3;
	/**
	 * 前週曜日
	 */
	@PageScope
	public String hikakuWeekText3;
	//------前月-----
	/**
	 * 前月
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate4;
	/**
	 * 前月曜日
	 */
	@PageScope
	public String hikakuWeekText4;
	//------前年-----
	/**
	 * 前年
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date hikakuDate5;
	/**
	 * 前年曜日
	 */
	@PageScope
	public String hikakuWeekText5;
	// ↑↑↑↑↑↑↑↑比較表日付↑↑↑↑↑↑↑↑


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
	 *  基準１列目（来店組数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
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

	/**
	 * 基準１列目（新規）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstHeadCount1;

	/**
	 * 基準１列目（リピート）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long repeaterHeadCount1;

	/**
	 * 基準１列目（指名数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominateCount1;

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
	@NumberConverter(pattern="#,##0")
	public Long groupCount2;

	/**
	 * ２列目（来店数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long headCount2;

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
	@NumberConverter(pattern="#,##0")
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
	 * ２列目（新規）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstHeadCount2;

	/**
	 * ２列目（リピート）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long repeaterHeadCount2;

	/**
	 * ２列目（指名数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominateCount2;

	/**
	 *  基準３列目（来店組数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long groupCount3;

	/**
	 * ３列目（来店数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long headCount3;

	/**
	 * ３列目（新規）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstHeadCount3;

	/**
	 * ３列目（リピート）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long repeaterHeadCount3;

	/**
	 * ３列目（指名数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominateCount3;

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
	@NumberConverter(pattern="#,##0")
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
	@NumberConverter(pattern="#,##0")
	public Long groupCount4;

	/**
	 * ４列目（来店数））
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long headCount4;

	/**
	 * ４列目（販売数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long salCnt4;

	/**
	 * ４列目（売上合計）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long salTotal4;

	/**
	 * ４列目（比較割合）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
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
	 * ４列目（新規）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long firstHeadCount4;

	/**
	 * ４列目（リピート）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Long repeaterHeadCount4;

	/**
	 * ４列目（指名数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Long nominateCount4;

	/**
	 *  基準５列目（来店組数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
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
	@NumberConverter(pattern="#,##0")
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

	/**
	 * ５列目（新規）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long firstHeadCount5;

	/**
	 * ５列目（リピート）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long repeaterHeadCount5;

	/**
	 * ５列目（指名数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nominateCount5;

	//-----比較リスト内項目END------


	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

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
	 * 比較日１検索キー
	 */
	@PageScope
	public SalesSKey skey1;
	/**
	 * 比較日２検索キー
	 */
	@PageScope
	public SalesSKey skey2;
	/**
	 * 比較日３検索キー
	 */
	@PageScope
	public SalesSKey skey3;
	/**
	 * 比較日４検索キー
	 */
	@PageScope
	public SalesSKey skey4;
	/**
	 * 比較日５検索キー
	 */
	@PageScope
	public SalesSKey skey5;
	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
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

	//	/**
	//	 * メイン画面フラグ（メイン画面として呼び出された時true サブ画面として呼び出された時false）
	//	 */
	//	@PageScope
	//	public boolean mainFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02133Logic hmma02133Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック　権限未定の為コメント
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//戻り値セット
		//		this.windowRetPage = Hmma02133Page.class;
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

		//基準日初期値セット
		if( null == this.kijyunDate )this.kijyunDate = GrDate.getSysDate();
		//最大値初期化
		this.max1 = 0L;this.max2 = 0L;this.max3 = 0L;this.max4 = 0L;this.max5 = 0L;
		//比較日付セット
		this.hikakuSet();
		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();
		//商品別売上詳細の商品名取得
		if( this.goodsFlg )this.beforeKbnName = this.hmma02133Logic.getGoodsDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getGdsGoodsName();
		//担当別売上詳細の担当者名取得
		if( this.tantouFlg ){
			if( GrStr.isBlank(this.beforeKbnCd) ){
				this.beforeKbnName = this.hmCommonLogic.getStrParam(null, null, "hmma021.tantou.null");
			}else{
				this.beforeKbnName = this.hmma02133Logic.getHansokuUserDto( this.hansokuUserDto.getCompanyCd(), this.beforeKbnCd ).getHaUserName();
			}
		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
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
			//基準日の詳細表示に設定
			this.hikakuSet();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.hikakuSet();
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.hikakuSet();
			//PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}
		this.calendarSelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();


		//		//メイン画面フラグ設定
		//		if( !this.goodsFlg && !this.tantouFlg ){
		//			//メイン画面
		//			this.mainFlg = true;
		//		}else{
		//			//サブ画面
		//			this.mainFlg = false;
		//		}

		return null;
	}


	/**
	 * 比較日付をセット
	 */
	private void hikakuSet(){

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//---------基準日----------
		//日付取得
		this.hikakuDate1 = this.kijyunDate;
		//曜日取得
		this.hikakuWeekText1 = GrDate.getDayOfWeek( this.hikakuDate1 );
		//検索キー取得
		if (tantouFlg) {
			this.skey1 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate1, true, true, this.dispZeinuki);
		} else {
			this.skey1 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate1, false, false, this.dispZeinuki);
		}

		//---------前日-----------
		//日付取得
		this.hikakuDate2 = GrDate.addDate(this.hikakuDate1, -1 );
		//曜日取得
		this.hikakuWeekText2 = GrDate.getDayOfWeek( this.hikakuDate2 );
		//検索キー取得
		if (tantouFlg) {
			this.skey2 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate2, true, true, this.dispZeinuki);
		} else {
			this.skey2 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate2, false, false, this.dispZeinuki);
		}

		//---------前週-----------
		//日付取得
		this.hikakuDate3 = GrDate.addDate(this.hikakuDate1, -7 );
		//曜日取得
		this.hikakuWeekText3 = GrDate.getDayOfWeek( this.hikakuDate3 );
		//検索キー取得
		if (tantouFlg) {
			this.skey3 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate3, true, true, this.dispZeinuki);
		} else {
			this.skey3 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate3, false, false, this.dispZeinuki);
		}

		//---------前月-----------
		//日付取得
		this.hikakuDate4 = GrDate.addMonth(this.hikakuDate1, -1 );
		//曜日取得
		this.hikakuWeekText4 = GrDate.getDayOfWeek( this.hikakuDate4 );
		//検索キー取得
		if (tantouFlg) {
			this.skey4 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate4, true, true, this.dispZeinuki);
		} else {
			this.skey4 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate4, false, false, this.dispZeinuki);
		}

		//---------前年-----------
		//日付取得
		this.hikakuDate5 = GrDate.addMonth(this.hikakuDate1, -12 );
		//曜日取得
		this.hikakuWeekText5 = GrDate.getDayOfWeek( this.hikakuDate5 );
		//検索キー取得
		if (tantouFlg) {
			this.skey5 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate5, true, true, this.dispZeinuki);
		} else {
			this.skey5 = this.hmma02133Logic.getSKey(this.getHansokuUserDto().getCompanyCd(), officeCd, this.hikakuDate5, false, false, this.dispZeinuki);
		}

		//---------比較表データセット-----------
		/* Change start n.shinki 年代マスタの設定 */
//		this.hikakuItems =
//			this.hmma02133Logic.hikakuListDataSet(skey1, skey2, skey3, skey4, skey5, goodsFlg, tantouFlg, beforeKbnCd );
		this.hikakuItems =
			this.hmma02133Logic.hikakuListDataSet(skey1, skey2, skey3, skey4, skey5, goodsFlg, tantouFlg, beforeKbnCd,this.hansokuUserDto.getCompanyCd() );
		/* Change end n.shinki 年代マスタの設定 */

		//比較表変動単位セット
		if( this.goodsFlg ){
			this.taniMei = "個";
		}else{
			this.taniMei = "人";
		}
		//最大値セット
		this.max1 = this.hmma02133Logic.getMax1();
		this.max2 = this.hmma02133Logic.getMax2();
		this.max3 = this.hmma02133Logic.getMax3();
		this.max5 = this.hmma02133Logic.getMax5();
	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.hikakuItems != null && !this.hikakuItems.isEmpty()) {

			String date1 = GrDate.dateToStr(this.hikakuDate1, "yyyy/MM/dd")
			+ "(" + this.hikakuWeekText1 + ")";
			String date2 = GrDate.dateToStr(this.hikakuDate2, "yyyy/MM/dd")
			+ "(" + this.hikakuWeekText2 + ")";
			String date3 = GrDate.dateToStr(this.hikakuDate3, "yyyy/MM/dd")
			+ "(" + this.hikakuWeekText3 + ")";
			String date4 = GrDate.dateToStr(this.hikakuDate5, "yyyy/MM/dd")
			+ "(" + this.hikakuWeekText5 + ")";

			HmCsvInterface impl = new HmCsvByVariousSalesImpl(
					this.hikakuItems,
					this.goodsFlg ? HmCsvByVariousSalesImpl.SelectType.TYPE_DATE
							: HmCsvByVariousSalesImpl.SelectType.TYPE_DATE_CUSTOMER,
					date1, date2, date3, date4, this.dispZeinuki, this.selectTenpoGroupName, date1, GrDate.getSysDate(), this
							.isPosKbn(), false, this.goodsFlg);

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

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfに最大値セット
		this.hmma02133Logic.setMax1(this.max1);
		this.hmma02133Logic.setMax2(this.max2);
		this.hmma02133Logic.setMax3(this.max3);
		this.hmma02133Logic.setMax5(this.max5);
		//pdfデータ生成
		if(!this.tantouFlg){
			int table_width[] = null;
			if( goodsFlg ){
				table_width = new int[]{15,10,10,10,10,10,10,10,10,10,10,10};
			}else{
				if( this.isPosKbn() ){
					table_width = new int[]{15,5,5,10,10,5,5,10,10,10,5,5,10,10,10,5,5,10,10,10};
				} else {
					table_width = new int[]{15,5,10,10,5,10,10,10,5,10,10,10,5,10,10,10};
				}		}
			this.hmma02133Logic.createPdf(
					this.hansokuUserDto.getHaUserName(),
					this.selectTenpoGroupName,
					tmpFolder,
					(GrStr.isBlank(this.beforeKbnName)? "客層別売上集計 日別一覧" : "客層別売上集計 日別一覧（" + this.beforeKbnName + "）") +
					"（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
							hikakuItems,
							GrDate.dateToStr(this.hikakuDate1, "yyyy/MM/dd") + "(" + this.hikakuWeekText1 + ")",
							GrDate.dateToStr(this.hikakuDate2, "yyyy/MM/dd") + "(" + this.hikakuWeekText2 + ")",
							GrDate.dateToStr(this.hikakuDate3, "yyyy/MM/dd") + "(" + this.hikakuWeekText3 + ")",
							GrDate.dateToStr(this.hikakuDate5, "yyyy/MM/dd") + "(" + this.hikakuWeekText5 + ")",
							"比較日",
							"当日",
							"前日",
							"前週",
							"前年",
							"客層種別",
							"当日／比較日",
							5,
							this.goodsFlg ? 12 : (this.isPosKbn() ? 20 : 16),
							table_width,
							goodsFlg,
							this.isPosKbn());
			this.pdfPrintFlg = true;
		}else{
			//担当別
			this.hmma02133Logic.createPdf(
					this.hansokuUserDto.getHaUserName(),
					this.selectTenpoGroupName,
					tmpFolder,
					"客層別売上集計会計日別一覧（" + this.beforeKbnName + "）",
					hikakuItems,
					GrDate.dateToStr(this.hikakuDate1, "yyyy/MM/dd") + "(" + this.hikakuWeekText1 + ")",
					GrDate.dateToStr(this.hikakuDate2, "yyyy/MM/dd") + "(" + this.hikakuWeekText2 + ")",
					GrDate.dateToStr(this.hikakuDate3, "yyyy/MM/dd") + "(" + this.hikakuWeekText3 + ")",
					GrDate.dateToStr(this.hikakuDate5, "yyyy/MM/dd") + "(" + this.hikakuWeekText5 + ")",
					5,
					this.isPosKbn());
			this.pdfPrintFlg = true;
		}

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * メニュー画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100() {

		//メニュー画面に遷移
		return Hmma02100Page.class;
	}
	//	/**
	//	 * 会計集計（日別）遷移
	//	 * @return
	//	 */
	////	@TakeOver(type=TakeOverType.NEVER)
	//	public Class doHmma02103() {
	//
	//		return Hmma02103Page.class;
	//	}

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
	//	@TakeOver(type=TakeOverType.EXCLUDE, properties="kijyunDate" )
	//	public Class doHmma02133() {
	//
	//		return Hmma02133Page.class;
	//	}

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

	/*----------------------------------------------*/
	/* プロパティ */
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
	public String getDoHmma02134Onclick(){
		HikakuDto dto = this.hikakuItems.get(this.hikakuIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02134('" + dto.getKbnCd() + "',"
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
		+ dto.getGroupCount5() + ","
		+ dto.getHeadCount5() + ","
		+ dto.getFirstHeadCount5() + ","
		+ dto.getRepeaterHeadCount5() + ","
		+ dto.getNominateCount5() + ","
		+ dto.getSalTotal5() + ","
		+ dto.getSalCnt1() + ","
		+ dto.getSalCnt2() + ","
		+ dto.getSalCnt3() + ","
		+ dto.getSalCnt5() + ")";

	}


	/**
	 * 比較表の項目名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.hikakuItems.get(this.hikakuIndex).getKbnName();
	}

	/**
	 * リンク有り（比較グラフ）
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
	 * リンク有り（比較グラフ）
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
	 * リンク有り（比較グラフ）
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
	 * リンク有り（比較グラフ）
	 * @return 売上データある場合表示
	 */
	public boolean getHikakugraph5(){

		if( !new Long( 0 ).equals(this.max5) ){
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
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max4Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max5Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max6Style() {
		return !new Long( 0 ).equals(this.max1) && (this.max1.equals(this.salTotal1) || this.max1.equals(this.salCnt1)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で当日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku1Max7Style() {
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
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max6Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max7Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前日の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku2Max8Style() {
		return !new Long( 0 ).equals(this.max2) && (this.max2.equals(this.salTotal2) || this.max2.equals(this.salCnt2)) ? HmConst.STYLE_MAX : "";
	}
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
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max6Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max7Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku3Max8Style() {
		return !new Long( 0 ).equals(this.max3) && (this.max3.equals(this.salTotal3) || this.max3.equals(this.salCnt3)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で組数の色を最大値色に変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gethikaku5Max1Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で組数の色を最大値色に変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gethikaku5Max2Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で組数の色を最大値色に変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gethikaku5Max3Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で組数の色を最大値色に変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gethikaku5Max4Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max5Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max6Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max7Style() {
		return !new Long( 0 ).equals(this.max5) && (this.max5.equals(this.salTotal5) || this.max5.equals(this.salCnt5)) ? HmConst.STYLE_MAX : "";
	}
	/**
	 * 比較項目売上高で前週の色を最大値色に変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String gethikaku5Max8Style() {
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
	 * 比較項目1タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle1Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 1;
	}
	/**
	 * 比較項目2タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle2Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}
	/**
	 * 比較項目3タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle3Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}
	/**
	 * 比較項目4タイトルColspan設定
	 * @return
	 */
	public Integer getHikakuTitle4Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}

	/**
	 * 比較項目1期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan1Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 1;
	}
	/**
	 * 比較項目2期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan2Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}
	/**
	 * 比較項目3期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan3Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}
	/**
	 * 比較項目4期間Colspan設定
	 * @return
	 */
	public Integer getHikakuKikan4Colspan(){
		return ( this.goodsFlg ? 1 : ( (isPosKbn()?1:0) + (this.tantouFlg?3:0) + 2 ) ) + 2;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		if( !this.goodsFlg && !this.tantouFlg ){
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
		return !this.goodsFlg && !this.tantouFlg;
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

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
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

		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0){
			return false;
		}else{
			return true;
		}

	}
}
