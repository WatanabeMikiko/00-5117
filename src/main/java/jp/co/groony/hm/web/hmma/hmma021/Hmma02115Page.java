/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.hm.web.hmma.hmma021.DaysOfMonth.DaysOfMonthTitle;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品別売上－月別
 * @author matuda
 */
public class Hmma02115Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02115";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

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

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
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

	/**
	 * エクスポート用比較表のIndex
	 */
	@PageScope
	public int hikakuExpIndex;

	/**
	 * エクスポート用比較表リスト
	 */
	@PageScope
	public List<HikakuDto> hikakuExpItems;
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
	public Integer salPercent2;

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
	public Integer salPercent3;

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
	public Integer salPercent4;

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
	public Integer salPercent5;
	//-----比較リスト内項目END------

	@PageScope
	public Date[] daysOfMonthTermItems;
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Date daysOfMonthTerm;

	@PageScope
	public DaysOfMonthTitle[] daysOfMonthTitleItems;
	public String cntTitle;
	public String totalTitle;

	@PageScope
	public boolean day28DispOn;
	@PageScope
	public boolean day29DispOn;
	@PageScope
	public boolean day30DispOn;
	@PageScope
	public boolean day31DispOn;

	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salCntDay1;
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salTotalDay1;

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay2;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay2;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay3;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay3;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay4;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay4;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay5;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay5;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay6;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay6;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay7;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay7;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay8;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay8;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay9;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay9;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay10;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay10;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay11;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay11;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay12;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay12;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay13;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay13;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay14;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay14;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay15;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay15;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay16;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay16;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay17;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay17;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay18;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay18;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay19;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay19;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay20;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay20;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay21;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay21;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay22;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay22;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay23;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay23;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay24;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay24;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay25;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay25;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay26;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay26;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay27;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay27;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay28;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay28;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay29;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay29;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay30;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay30;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCntDay31;
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotalDay31;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑


	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 同時期フラグ
	 */
	@PageScope
	public boolean douzikiFlag;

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
	 * 比較月4検索キー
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
	 * 一覧絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	@Required
	public String schGoodsGroup;

	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;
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
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02115;
	/*----------------------------------------------*/
	/*検索条件　追加 20140404 T.Ohuchi  			*/
	/*----------------------------------------------*/
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02115;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02115;

	/**
	 * 商品グループに「全て」選択をselectBoxで使用
	 * この値をselectBoxの最初に追加した
	 */
	private static final String SELECT_GOODS_GROUP_LAVEL = "全て";

	/**
	 * 売上区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";

	/**
	 * 売上区分タブ名「技術」
	 */
	public static final String SALES_KBN_TAB_TECH = "salesKbnTabTech";

	/**
	 * 売上区分タブ名「店販」
	 */
	public static final String SALES_KBN_TAB_SELL = "salesKbnTabSell";

	/**
	 * 選択中売上区分タブ
	 */
	@SubapplicationScope
	public String selectSalesKbnTab02113;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02115;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02115;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02115;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02115;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02115;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02115Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02115Index;

	@SubapplicationScope
	public boolean posUsed;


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
	public transient Hmma02115Logic hmma02115Logic;

	/**
	 *　商品グループ共通ロジック
	 */
	public GoodsGroupLogic goodsGroupLogic;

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
//		//戻り値セット
//		this.windowRetPage2 = Hmma02115Page.class;
		//年リスト取得
		this.yearItems = this.hmma02115Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
//		//月間リスト取得
//		this.monthItems = this.hmma02115Logic.getMonthFormList();
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));
		if (this.isThisMonth() && GrDate.getNowDay() == 1) {
			if(this.month == 1) {
				this.month = 12;
				this.year -= 1;
			} else {
				this.month -= 1;
			}
		}

		//１ページのデータ件数リストの設定
		this.pageLimit02115Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//店舗グループセット
		this.initTenpoGroup(false);
		//商品グループリストの設定
		if(null == this.schGoodsGroupItems){

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			this.schGoodsGroupItems =
				this.goodsGroupLogic.getGoodsGroupList(
						this.getHansokuUserDto().getCompanyCd(),
						officeCd);

			// # 20140404 T.Ohuchi ADD START
    		//「全て」選択をselectの先頭に追加
    		if (null != this.schGoodsGroupItems) {
    			this.schGoodsGroupItems.add(0, new FormListDto(SELECT_GOODS_GROUP_LAVEL, "0"));
    		}
			// # 20140404 T.Ohuchi ADD END

		}

		if (schGoodsGroup == null && this.schGoodsGroupItems != null && this.schGoodsGroupItems.size() > 0) {
			schGoodsGroup = schGoodsGroupItems.get(0).getValue();
		}

		// # 20140404 T.Ohuchi ADD START
		if(GrStr.isBlank(this.sortType02115)){
			//デフォルトソートは商品名の昇順
			this.sortType02115 = HmConst.SORT_KBN_NAME_ASC;
		}
		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02113 == null)this.selectSalesKbnTab02113 = SALES_KBN_TAB_ALL;

		// # 20140404 T.Ohuchi ADD END

		//１ページのデータ件数を100件にセット
		this.pageLimit02115 = "100";
		//比較表項目セット
		this.hikakuSet(false);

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
		// 2010/10/05 hamada add
		setschGoodsGroupItems();

		// 2018/9/7 追加(start)
		Boolean flgSchGoodsGroup = false;
		for(Integer idxLoop = 0 ; idxLoop < schGoodsGroupItems.size(); idxLoop++){
			if(schGoodsGroupItems.get(idxLoop).getValue().compareTo(schGoodsGroup) == 0){
				// 既に指定済の商品グループが存在する場合のフラグ設定
				flgSchGoodsGroup = true;
				break;
			}
		}
		// 商品グループについて
		// 既に指定済の商品グループが存在しない場合は「全て」に変更
		if(flgSchGoodsGroup == false){
			schGoodsGroup = schGoodsGroupItems.get(0).getValue();
		}
		// 2018/9/7 追加(end)

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			//比較表取得
			this.hikakuSet(true);
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			//比較表取得
			this.hikakuSet(true);
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.hikakuSet(true);
		}
		this.monthlySelected = false;
		this.listSelected = false;

		// # 20140404 T.Ohuchi ADD
		if(GrStr.isBlank(this.sortType02115)){
			//デフォルトソートは商品名の昇順
			this.sortType02115 = HmConst.SORT_KBN_NAME_ASC;
		}

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}


	// 2010/10/05 hamada add
	private void setschGoodsGroupItems() {
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.schGoodsGroupItems =
			this.goodsGroupLogic.getGoodsGroupList(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd);
		// # 20140404 T.Ohuchi ADD START
		//「全て」選択をselectの先頭に追加
		if (null != this.schGoodsGroupItems) {
			this.schGoodsGroupItems.add(0, new FormListDto(SELECT_GOODS_GROUP_LAVEL, "0"));
		}
		// # 20140404 T.Ohuchi ADD END

		if (schGoodsGroup == null && this.schGoodsGroupItems != null && this.schGoodsGroupItems.size() > 0) {
			schGoodsGroup = schGoodsGroupItems.get(0).getValue();
		}

	}

	// # 20140404 T.Ohuchi ADD START
	/**
	 * 商品名ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsKbnNameSort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_KBN_NAME_ASC.equals( this.sortType02115 ) ? HmConst.SORT_KBN_NAME_DESC : HmConst.SORT_KBN_NAME_ASC;
		this.doSerchNormal();

		return null;
	}

	/**
	 * 当月販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt1Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALCNT1_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALCNT1_DESC : HmConst.SORT_SALCNT1_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 当月売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal1Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALTOTAL1_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALTOTAL1_DESC : HmConst.SORT_SALTOTAL1_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前月販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt2Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALCNT2_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALCNT2_DESC : HmConst.SORT_SALCNT2_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前月売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal2Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALTOTAL2_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALTOTAL2_DESC : HmConst.SORT_SALTOTAL2_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前年販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt3Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALCNT3_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALCNT3_DESC : HmConst.SORT_SALCNT3_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前年売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal3Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALTOTAL3_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALTOTAL3_DESC : HmConst.SORT_SALTOTAL3_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前年販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt4Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALCNT4_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALCNT4_DESC : HmConst.SORT_SALCNT4_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前年売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal4Sort() throws ParseException {

		// データ検索
		this.sortType02115 = true == HmConst.SORT_SALTOTAL4_ASC.equals( this.sortType02115 ) ? HmConst.SORT_SALTOTAL4_DESC : HmConst.SORT_SALTOTAL4_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsKbnNameSortAscStyle(){

		return true == HmConst.SORT_KBN_NAME_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsKbnNameSortDescStyle(){

		return true == HmConst.SORT_KBN_NAME_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当月販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt1SortAscStyle(){

		return true == HmConst.SORT_SALCNT1_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当月販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt1SortDescStyle(){

		return true == HmConst.SORT_SALCNT1_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当月売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal1SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL1_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当月売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal1SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL1_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前月販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt2SortAscStyle(){

		return true == HmConst.SORT_SALCNT2_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前月販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt2SortDescStyle(){

		return true == HmConst.SORT_SALCNT2_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前月売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal2SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL2_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前月売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal2SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL2_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt3SortAscStyle(){

		return true == HmConst.SORT_SALCNT3_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt3SortDescStyle(){

		return true == HmConst.SORT_SALCNT3_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal3SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL3_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal3SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL3_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 前年販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt4SortAscStyle(){

		return true == HmConst.SORT_SALCNT4_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt4SortDescStyle(){

		return true == HmConst.SORT_SALCNT4_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal4SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL4_ASC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前年売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal4SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL4_DESC.equals( this.sortType02115 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 売上区分タブ「すべて」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabAllFlg(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_ALL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「技術」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabTechFlg(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_TECH)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「店販」の場合true、それ以外false
	 * @return
	 */
	public boolean isSalesKbnTabSellFlg(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_SELL)) return true;
		else return false;
	}

	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechStyleClass(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_TECH)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab02113.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 選択中タブの設定
	 */
	private GoodsSKey setGoodsSKey(GoodsSKey skey ){

		//選択中タブにより売上区分のフラグを設定
		if(this.selectSalesKbnTab02113 == null || this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_ALL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(true);
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_TECH)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(false);
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_SELL)){
			skey.setSchTechFlg(false);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(false);
		}

		return skey;
	}

	/*----------------------------------------------*/
	/*検索条件　追加 20140404 T.Ohuchi  			*/
	/*----------------------------------------------*/
	/**
	 * 通常検索ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doSerchNormal() throws ParseException {

		// 20140404 T.Ohuchi ADD
		GoodsSKey skey = new GoodsSKey();
		skey = this.setGoodsSKey(skey);

		//データ検索
		this.hikakuSet(true);

		return null;
	}

	// # 20140404 T.Ohuchi ADD END


	/**
	 * 比較一覧をセット
	 * @throws ParseException
	 */
	private void hikakuSet(boolean initPageFlg) throws ParseException{

		//今月選択時は同時期フラグtrue
		this.douzikiFlag = (this.year == GrDate.getNowYear() && this.month == GrDate.getNowMonth());

		//商品別月別のリアルタイム集計
		hmma02115Logic.goodsMonthlySalesTotal(this.getHansokuUserDto().getCompanyCd());

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02115.KbnName.cutsize");

		//---------基準月----------
		//年リスト+月リストから基準月セット
		if( this.month <= 9 ){
			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}
		//集計
		this.skey1 = this.hmma02115Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate1, false, false, false);

		//---------前月-----------
		//日付取得
		this.hikakuDate2 = this.hmma02115Logic.addMonthly(this.hikakuDate1, -1 );
		//集計
		this.skey2 = this.hmma02115Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate2, false, false, false);

		//---------前月同時期-----------
		if(this.douzikiFlag){
			//日付取得
			this.hikakuDate4 = this.hmma02115Logic.getMonthlyDouzikiDsp(this.hikakuDate2);
			//集計
			this.skey4 = this.hmma02115Logic.getMonthlyDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate2, false, false, this.dispZeinuki);
		}else{
			this.hikakuDate4 = null;
			this.skey4 = null;
		}

		//---------前年-----------
		//日付取得
		this.hikakuDate3 = this.hmma02115Logic.addMonthly(this.hikakuDate1, -12 );
		//集計
		this.skey3 = this.hmma02115Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate3, false, false, false);

		//---------前年同時期-----------
		if(this.douzikiFlag){
			//日付取得
			this.hikakuDate5 = this.hmma02115Logic.getMonthlyDouzikiDsp(this.hikakuDate3);
			//集計
			this.skey5 = this.hmma02115Logic.getMonthlyDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate3, false, false, this.dispZeinuki);
		}else{
			this.hikakuDate5 = null;
			this.skey5 = null;
		}

		// 20140404 T.Ohuchi ADD
		//選択中タブにより売上区分のフラグを設定
		String tabSelNo = new String("0");
		if(this.selectSalesKbnTab02113 == null || this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_ALL)){
			tabSelNo = "0";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_TECH)){
			tabSelNo = "1";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_SELL)){
			tabSelNo = "2";
		}

		// # 20140404 T.Ohuchi ADD END

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//件数取得
		this.allDataCnt = this.hmma02115Logic.getSelectTotal2Count(
				this.getHansokuUserDto().getCompanyCd(),
				officeCd,
				schGoodsGroup,
				cutGdsGoodsNameSize,
				skey1, skey2, skey3, null, null
				, this.sortType02115, tabSelNo, this.dispZeinuki);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//---------比較表データセット-----------
		this.hikakuItems =
			this.hmma02115Logic.goodsHikakuListDataSet(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd,
					schGoodsGroup,
					cutGdsGoodsNameSize,
					skey1, skey2, skey3, skey4, skey5
					, this.sortType02115, tabSelNo, this.dispZeinuki
					, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		this.max1 = this.hmma02115Logic.getMax1();
		this.max2 = this.hmma02115Logic.getMax2();
		this.max3 = this.hmma02115Logic.getMax3();
		this.max4 = this.hmma02115Logic.getMax4();
		this.max5 = this.hmma02115Logic.getMax5();

		DaysOfMonth daysOfMonthVo = new DaysOfMonth();
		try {
			daysOfMonthVo.setDaysOfMonth(skey1.getSchOpenMonth().replaceAll("/", ""));
			daysOfMonthTermItems = daysOfMonthVo.getDateFromDaysOfMonth();
			daysOfMonthTitleItems = daysOfMonthVo.getDaysOfMonthTitle();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		this.day28DispOn = daysOfMonthVo.day28DispOn;
		this.day29DispOn = daysOfMonthVo.day29DispOn;
		this.day30DispOn = daysOfMonthVo.day30DispOn;
		this.day31DispOn = daysOfMonthVo.day31DispOn;


	}

	/**
	 * 比較日付をセット(エクスポート)
	 * @throws ParseException
	 */
	public void hikakuExpSet() throws ParseException{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 20140404 T.Ohuchi ADD
		//選択中タブにより売上区分のフラグを設定
		String tabSelNo = new String("0");
		if(this.selectSalesKbnTab02113 == null || this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_ALL)){
			tabSelNo = "0";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_TECH)){
			tabSelNo = "1";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02115Page.SALES_KBN_TAB_SELL)){
			tabSelNo = "2";
		}

		this.hikakuExpItems = new ArrayList<HikakuDto>();

		//---------エクスポート用比較表(リミットなし)データセット-----------
		this.hikakuExpItems =
		this.hmma02115Logic.goodsHikakuListExpDataSet(
				this.getHansokuUserDto().getCompanyCd(),
				officeCd,
				schGoodsGroup,
				cutGdsGoodsNameSize,
				skey1, skey2, skey3, skey4, skey5
				, this.sortType02115, tabSelNo, this.dispZeinuki);


	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		//エクスポート用比較表データセット
		this.hikakuExpSet();

		if (this.hikakuExpItems != null && !this.hikakuExpItems.isEmpty()) {

			String date1 = this.hikakuDate1;
			String date2 = this.hikakuDate2;
			String date3 = this.hikakuDate3;
			String date4 = this.hikakuDate4;
			String date5 = this.hikakuDate5;

			HmCsvInterface impl = new HmCsvByVariousSalesImpl(this.hikakuExpItems,
					HmCsvByVariousSalesImpl.SelectType.TYPE_MONTH_ADD_DAILY, date1,
					date2, date3, date4, date5, this.dispZeinuki, this.selectTenpoGroupName, date1,
					GrDate.getSysDate(), false, false, false, this.douzikiFlag);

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
		if( null == this.max1)this.hikakuSet(true);

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);
		String goodsGroup = null;
		if(this.schGoodsGroup != null){

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			for(FormListDto fldto:
				this.goodsGroupLogic.getGoodsGroupList(	this.getHansokuUserDto().getCompanyCd(), officeCd)){
				if(this.schGoodsGroup.equals(fldto.getValue())){
					goodsGroup = fldto.getLabel();
					break;
				}
			}
		}

		//pdfに最大値セット
		this.hmma02115Logic.setMax1(this.max1);
		this.hmma02115Logic.setMax2(this.max2);
		this.hmma02115Logic.setMax3(this.max3);
		this.hmma02115Logic.setMax4(this.max4);
		this.hmma02115Logic.setMax5(this.max5);
		//pdfデータ生成
		int table_width[] = this.douzikiFlag ? new int[]{15,5,10,5,10,7,5,10,7,5,10,7,5,10,7} : new int[]{15,10,10,10,10,10,10,10,10};
		this.hmma02115Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				(goodsGroup !=null ? "商品別売上集計 月別一覧\n(" + goodsGroup + ")" : "商品別売上集計 月別一覧") +
				"（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
						hikakuItems,
						this.hikakuDate1 ,
						this.hikakuDate2 ,
						this.hikakuDate3 ,
						this.hikakuDate4 ,
						this.hikakuDate5 ,
						"比較月",
						"当月",
						"前月",
						"前年",
						"前月同時期",
						"前年同時期",
						"商品名",
						"当月／\n比較月",
						5,
						this.douzikiFlag ? 15 : 9,
						table_width,
						true,
						this.isPosKbn(),
						this.douzikiFlag);
		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02115Page.class;
	}

//	/**
//	* メニュー画面遷移
//	* @return
//	*/
//	@TakeOver(type=TakeOverType.NEVER)
//	public Class doHmma02100() {

//	//メニュー画面に遷移
//	return Hmma02100Page.class;
//	}
	/**
	 * 会計売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}
//	/**
//	 * 担当別売上画面遷移
//	 * @return
//	 */
////	@TakeOver(type=TakeOverType.NEVER)
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}
	/**
	 * 客層別売上画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02113() {

		return Hmma02113Page.class;
	}

	/**
	 * 月別画面(自画面)初期表示
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02115() {

		return Hmma02115Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02117() {

		return Hmma02117Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02111() {

		return Hmma02111Page.class;
	}

	/**
	 * 曜日別画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02119() {

		return Hmma02119Page.class;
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
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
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
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02115 == null ? 0 : this.page02115;
		this.clkPrevFlg = this.clkPrevFlg02115 == null ? false : this.clkPrevFlg02115;
		this.clkNextFlg = this.clkNextFlg02115 == null ? false : this.clkNextFlg02115;
		this.clkLastFlg = this.clkLastFlg02115 == null ? false : this.clkLastFlg02115;
		this.lastPageNum = this.lastPageNum02115 == null ? 0 : this.lastPageNum02115;

		this.page02115 = null;
		this.clkPrevFlg02115 = null;
		this.clkNextFlg02115 = null;
		this.clkLastFlg02115 = null;
		this.lastPageNum02115 = null;
	}
	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 商品名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getGoHmma02135Onclick(){

		//客層別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_CUSTOMERTYPE_MONTH + "('" + this.hikakuItems.get(this.hikakuIndex).getKbnCd() + "', true, false )";

	}

	/**
	 * グラフonclickのダイナミックプロパティ
	 * @return
	 */
	public String getGoHmma02116Onclick(){
		HikakuDto dto = this.hikakuItems.get(this.hikakuIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02116('" + dto.getKbnCd() + "',"
		+ dto.getSalCnt1() + ","
		+ dto.getSalTotal1() + ","
		+ dto.getSalCnt2() + ","
		+ dto.getSalTotal2() + ","
		+ dto.getSalCnt3() + ","
		+ dto.getSalTotal3() + ")";

	}

	/**
	 * リンク有り（比較グラフ1）
	 * @return 売上データある場合表示
	 */
	public String getHikakugraph1Style(){

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02115Logic.getTotalCount1()) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}
	/**
	 * リンク有り（比較グラフ2）
	 * @return 売上データある場合表示
	 */
	public String getHikakugraph2Style(){

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02115Logic.getTotalCount2()) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}
	/**
	 * リンク有り（比較グラフ3）
	 * @return 売上データある場合表示
	 */
	public String getHikakugraph3Style(){

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02115Logic.getTotalCount3()) ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * リンク有り（グラフ）
	 * @return 売上データある場合表示
	 */
	public String getChartStyle(){

		if( this.hikakuItems.get(this.hikakuIndex).isDataFlg() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}


	/**
	 * リンク有り（詳細）
	 * @return 売上データある場合表示
	 */
	public String getLinkStyle(){

		if( this.hikakuItems.get(this.hikakuIndex).isDataFlg() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * リンク無し（詳細）
	 * @return 売上データない場合表示
	 */
	public String getLinkoutStyle(){

		if( this.hikakuItems.get(this.hikakuIndex).isDataFlg() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}

	/**
	 * 項目「当月／比較日」の％表示(前月)
	 * @return 比較割合ある場合表示
	 */
	public String getPercentDsp2Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent2() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}


	/**
	 * 項目「当月／比較日」の－表示(前月)
	 * @return 比較データない場合表示
	 */
	public String getHyphenDsp2Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent2() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 項目「当月／比較日」の％表示(前年)
	 * @return 売上データない場合表示
	 */
	public String getPercentDsp3Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent3() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}

	/**
	 * 項目「当月／比較日」の－表示(前年)
	 * @return 比較データない場合表示
	 */
	public String getHyphenDsp3Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent3() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 項目「当月／比較日」の％表示(前月同時期)
	 * @return 比較割合ある場合表示
	 */
	public String getPercentDsp4Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent4() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}


	/**
	 * 項目「当月／比較日」の－表示(前月同時期)
	 * @return 比較データない場合表示
	 */
	public String getHyphenDsp4Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent4() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 項目「当月／比較日」の％表示(前年同時期)
	 * @return 売上データない場合表示
	 */
	public String getPercentDsp5Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent5() ){
			//非表示
			return "display:none;";
		}else{
			//表示
			return "";
		}

	}

	/**
	 * 項目「当月／比較日」の－表示(前年同時期)
	 * @return 比較データない場合表示
	 */
	public String getHyphenDsp5Style(){

		if( null == this.hikakuItems.get(this.hikakuIndex).getSalPercent5() ){
			//表示
			return "";
		}else{
			//非表示
			return "display:none;";
		}

	}

	/**
	 * 比較表の項目名ツールチップのダイナミックプロパティ(詳細リンク有)
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.hikakuItems.get(this.hikakuIndex).getKbnName();
	}

	/**
	 * 比較項目1販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt1Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma02115Logic.getMax1()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目1売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal1Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma02115Logic.getMax1()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}

	/**
	 * 比較項目2販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt2Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02115Logic.getMax2()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目2売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal2Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02115Logic.getMax2()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目2売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalPercent2Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02115Logic.getMax2()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}


	/**
	 * 比較項目3販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt3Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02115Logic.getMax3()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目3売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal3Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02115Logic.getMax3()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目3売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalPercent3Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02115Logic.getMax3()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}


	/**
	 * 比較項目4販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt4Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02115Logic.getMax4()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目4売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal4Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02115Logic.getMax4()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目4売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalPercent4Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02115Logic.getMax4()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}


	/**
	 * 比較項目5販売数の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalCnt5Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02115Logic.getMax5()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目5売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalTotal5Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02115Logic.getMax5()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}
	/**
	 * 比較項目5売上高の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakusalPercent5Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02115Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02115Logic.getMax5()) ){
			return HmConst.STYLE_MAX;
		}else{
			return null;
		}
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakurowStyleClass() {
		return (hikakuIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT
				: HmConst.CLASS_CELL_RIGHT ;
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
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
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
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma02115Form'," + this.label + ",12)";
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

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02115 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02115;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02115;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02115 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02115','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02115','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02115','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02115','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('02115','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('02115','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02115Form:pageLimit02115Items:" + this.pageLimit02115Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit02115Items.get( this.pageLimit02115Index );

		this.pageLimit02115 = formListDto.getValue();

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//データ検索
		this.hikakuSet(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02115Items.get( this.pageLimit02115Index );

		if( null == this.pageLimit02115 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02115 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
}
