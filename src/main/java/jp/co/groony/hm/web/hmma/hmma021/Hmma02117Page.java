/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品別売上－年別
 * @author matuda
 */
public class Hmma02117Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） */
	/*----------------------------------------------*/
	/**
	 * 商品ＩＤ
	 */
	@PageScope
	public String goodsId;

	/*----------------------------------------------*/
	/* 子画面との連携項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02117";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 会計期間リストのリスト
	 */
	@PageScope
	public List<List<AccountingPeriodDto>> accountingPeriodItemsItems;

	/**
	 * 会計期間リスト
	 */
	@PageScope
	public List<AccountingPeriodDto> accountingPeriodItems;

	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer accountingPeriodItemIndex;
	
	/**
	 * List #
	 */
	@PageScope
	public Integer listNo;

	/**
	 * 会計期間(基準会計期間)
	 */
	@PageScope
	public Integer periodNo;

	/**
	 * 会計期間NO
	 */
	@PageScope
	public Integer apNo;

	/**
	 * 期
	 */
	@PageScope
	public Integer period;
	
	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer apItemIndex;

	/**
	 * Accounting Period List #
	 */
	@PageScope
	public Integer apListNo;

	/**
	 * 期首
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date beginning;

	/**
	 * 期末
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date ending;

	/**
	 * 会計期間リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 会計期間(基準会計期間)
	 */
	@SubapplicationScope
	@Required
	public Integer accountingPeriod;

	/**
	 * 表示会計期間
	 */
	@PageScope
	public String accountingPeriodDsp;

	// ↓↓↓↓↓↓↓↓比較表期間↓↓↓↓↓↓↓↓
	/**
	 * 基準期間
	 */
	@PageScope
	public Integer hikakuDate1;
	/**
	 * 表示基準期間
	 */
	@PageScope
	public String hikakuDate1Dsp;
	/**
	 * 比較期間2
	 */
	@PageScope
	public Integer hikakuDate2;
	/**
	 * 表示比較期間2
	 */
	@PageScope
	public String hikakuDate2Dsp;
	/**
	 * 比較期間3
	 */
	@PageScope
	public Integer hikakuDate3;
	/**
	 * 表示比較期間3
	 */
	@PageScope
	public String hikakuDate3Dsp;
	/**
	 * 表示比較期間4
	 */
	@PageScope
	public String hikakuDate4Dsp;
	/**
	 * 表示比較期間5
	 */
	@PageScope
	public String hikakuDate5Dsp;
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

	// -----比較リスト内項目START------
	/**
	 * 売上データの有り無し（リンク判断に使用） true:データ有り false:データ無し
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

	// -----比較リスト内項目END------

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 同時期フラグ
	 */
	@PageScope
	public boolean douzikiFlag;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 比較年１検索キー
	 */
	@PageScope
	public SalesSKey skey1;

	/**
	 * 比較年２検索キー
	 */
	@PageScope
	public SalesSKey skey2;

	/**
	 * 比較年３検索キー
	 */
	@PageScope
	public SalesSKey skey3;

	/**
	 * 比較年４検索キー
	 */
	@PageScope
	public SalesSKey skey4;

	/**
	 * 比較年５検索キー
	 */
	@PageScope
	public SalesSKey skey5;

	/**
	 * 年間リスト選択した事を示すフラグ（年リスト）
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


	/*----------------------------------------------*/
	/*検索条件　追加 20140404 T.Ohuchi  			*/
	/*----------------------------------------------*/
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02117;
	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String 今期;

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
	public transient Hmma02117Logic hmma02117Logic;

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

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		 // 画面権限のチェック
		 if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			 throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		 }
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		// 年リスト取得
		this.accountingPeriodItemsItems = this.hmma02117Logic.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		//初期会計期間取得(今期)
		if( null == this.accountingPeriod )this.accountingPeriod = this.hmma02117Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd());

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
		if(GrStr.isBlank(this.今期)){
			//デフォルトソートは商品名の昇順
			this.今期 = HmConst.SORT_KBN_NAME_ASC;
		}
		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02113 == null)this.selectSalesKbnTab02113 = SALES_KBN_TAB_ALL;

		// # 20140404 T.Ohuchi ADD END

		// 比較表項目セット
		this.hikakuSet();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		this.listNo = this.accountingPeriodItemsItems.size() - 1;
		this.accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		if (this.accountingPeriodItemIndex >= 0) {
			this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
					.getPeriod();
		}
		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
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

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doSerch();
		}
		// 表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.doSerch();
		}
		//消費税表示変更時処理
		if( true == this.dispZeinukiChanged ){
			this.doSerch();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		// # 20140404 T.Ohuchi ADD
		if(GrStr.isBlank(this.今期)){
			//デフォルトソートは商品名の昇順
			this.今期 = HmConst.SORT_KBN_NAME_ASC;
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
		this.今期 = true == HmConst.SORT_KBN_NAME_ASC.equals( this.今期 ) ? HmConst.SORT_KBN_NAME_DESC : HmConst.SORT_KBN_NAME_ASC;
		this.doSerchNormal();

		return null;
	}

	/**
	 * 今期販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt1Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALCNT1_ASC.equals( this.今期 ) ? HmConst.SORT_SALCNT1_DESC : HmConst.SORT_SALCNT1_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 今期売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal1Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALTOTAL1_ASC.equals( this.今期 ) ? HmConst.SORT_SALTOTAL1_DESC : HmConst.SORT_SALTOTAL1_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前期販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt2Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALCNT2_ASC.equals( this.今期 ) ? HmConst.SORT_SALCNT2_DESC : HmConst.SORT_SALCNT2_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前日売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal2Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALTOTAL2_ASC.equals( this.今期 ) ? HmConst.SORT_SALTOTAL2_DESC : HmConst.SORT_SALTOTAL2_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前々期販売数合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalCnt3Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALCNT3_ASC.equals( this.今期 ) ? HmConst.SORT_SALCNT3_DESC : HmConst.SORT_SALCNT3_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 前々期売上高合計ソート（昇順・降順）ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doGoodsSalTotal3Sort() throws ParseException {

		// データ検索
		this.今期 = true == HmConst.SORT_SALTOTAL3_ASC.equals( this.今期 ) ? HmConst.SORT_SALTOTAL3_DESC : HmConst.SORT_SALTOTAL3_ASC;

		this.doSerchNormal();

		return null;
	}

	/**
	 * 商品名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsKbnNameSortAscStyle(){

		return true == HmConst.SORT_KBN_NAME_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsKbnNameSortDescStyle(){

		return true == HmConst.SORT_KBN_NAME_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 今期販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt1SortAscStyle(){

		return true == HmConst.SORT_SALCNT1_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 今期販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt1SortDescStyle(){

		return true == HmConst.SORT_SALCNT1_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 今期売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal1SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL1_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 今期売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal1SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL1_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前期販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt2SortAscStyle(){

		return true == HmConst.SORT_SALCNT2_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前期販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt2SortDescStyle(){

		return true == HmConst.SORT_SALCNT2_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前期売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal2SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL2_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前期売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal2SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL2_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前々期販売数合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt3SortAscStyle(){

		return true == HmConst.SORT_SALCNT3_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前々期販売数合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalCnt3SortDescStyle(){

		return true == HmConst.SORT_SALCNT3_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前々期売上高合計ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal3SortAscStyle(){

		return true == HmConst.SORT_SALTOTAL3_ASC.equals( this.今期 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 前々期売上高合計ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsSalTotal3SortDescStyle(){

		return true == HmConst.SORT_SALTOTAL3_DESC.equals( this.今期 ) ? "display:inline;" : "display:none;";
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
		if(this.selectSalesKbnTab02113 == null || this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_ALL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(true);
		}else if(this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_TECH)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(false);
		}else if(this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_SELL)){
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
		this.hikakuSet();

		return null;
	}

	// # 20140404 T.Ohuchi ADD END


	/**
	 * 比較一覧をセット
	 * @throws ParseException
	 */
	private void hikakuSet() throws ParseException {

		//現在の会計期間選択時は同時期フラグtrue
		this.douzikiFlag = this.accountingPeriod.equals(this.hmma02117Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd()));

		//商品別月別のリアルタイム集計
		hmma02117Logic.goodsMonthlySalesTotal(this.getHansokuUserDto().getCompanyCd());

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam(null,null, "hmma02117.KbnName.cutsize");

		// ---------基準会計期間----------
		//会計期間設定
		this.hikakuDate1 = this.accountingPeriod;
		this.hikakuDate1Dsp = this.hmma02117Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.hikakuDate1);
		// 検索キー取得
		this.skey1 = this.hmma02117Logic.getAccountingPeriodSkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate1, false, false, false);
		// ---------前期-----------
		//会計期間設定
		this.hikakuDate2 = this.hmma02117Logic.getPrecedingPeriod(this.hansokuUserDto.getCompanyCd(), this.hikakuDate1);
		this.hikakuDate2Dsp = this.hmma02117Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.hikakuDate2);
		// 検索キー取得
		this.skey2 = this.hmma02117Logic.getAccountingPeriodSkey(this.hansokuUserDto.getCompanyCd(), officeCd,this.hikakuDate2, false, false, false);
		// ---------前期同時期-----------
		if(this.douzikiFlag){
			//会計期間設定
			this.hikakuDate4Dsp = this.hmma02117Logic.getAccountingPeriodDouzikiDsp(this.hansokuUserDto.getCompanyCd(),this.hikakuDate2);
			// 検索キー取得
			this.skey4 = this.hmma02117Logic.getAccountingPeriodDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd,this.hikakuDate2, false, false, false);
		}else{
			this.hikakuDate4Dsp = null;
			this.skey4 = null;
		}
		// ---------前々期-----------
		//会計期間設定
		this.hikakuDate3 = this.hmma02117Logic.getPrecedingPeriod(this.hansokuUserDto.getCompanyCd(),this.hikakuDate2);
		this.hikakuDate3Dsp = this.hmma02117Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.hikakuDate3);
		// 検索キー取得
		this.skey3 = this.hmma02117Logic.getAccountingPeriodSkey(this.hansokuUserDto.getCompanyCd(), officeCd,this.hikakuDate3, false, false, false);
		// ---------前々期同時期-----------
		if(this.douzikiFlag){
			//会計期間設定
			this.hikakuDate5Dsp = this.hmma02117Logic.getAccountingPeriodDouzikiDsp(this.hansokuUserDto.getCompanyCd(),this.hikakuDate3);
			// 検索キー取得
			this.skey5 = this.hmma02117Logic.getAccountingPeriodDouzikiSkey(this.hansokuUserDto.getCompanyCd(), officeCd,this.hikakuDate3, false, false, false);
		}else{
			this.hikakuDate5Dsp = null;
			this.skey5 = null;
		}

		// 20140404 T.Ohuchi ADD
		//選択中タブにより売上区分のフラグを設定
		String tabSelNo = new String("0");
		if(this.selectSalesKbnTab02113 == null || this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_ALL)){
			tabSelNo = "0";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_TECH)){
			tabSelNo = "1";
		}else if(this.selectSalesKbnTab02113.equals(Hmma02117Page.SALES_KBN_TAB_SELL)){
			tabSelNo = "2";
		}

		// # 20140404 T.Ohuchi ADD END

		//---------比較表データセット-----------
		this.hikakuItems =
			this.hmma02117Logic.goodsHikakuListDataSet(
					this.getHansokuUserDto().getCompanyCd(),
					officeCd,
					schGoodsGroup,
					cutGdsGoodsNameSize,
					skey1, skey2, skey3, skey4, skey5
					, this.今期, tabSelNo, this.dispZeinuki);

		this.max1 = this.hmma02117Logic.getMax1();
		this.max2 = this.hmma02117Logic.getMax2();
		this.max3 = this.hmma02117Logic.getMax3();
		this.max4 = this.hmma02117Logic.getMax4();
		this.max5 = this.hmma02117Logic.getMax5();

	}

	/**
	 * 再表示ボタン処理
	 * @throws ParseException
	 */
	public Class<?> doSerch() throws ParseException {

		// 比較表項目セット
		this.hikakuSet();

		return null;
	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.hikakuItems != null && !this.hikakuItems.isEmpty()) {

			String date1 = GrStr.isBlank(this.hikakuDate1Dsp) ? "未設定"
					: this.hikakuDate1Dsp;
			String date2 = GrStr.isBlank(this.hikakuDate2Dsp) ? "未設定"
					: this.hikakuDate2Dsp;
			String date3 = GrStr.isBlank(this.hikakuDate3Dsp) ? "未設定"
					: this.hikakuDate3Dsp;
			String date4 = this.hikakuDate4Dsp;
			String date5 = this.hikakuDate5Dsp;

			HmCsvInterface impl = new HmCsvByVariousSalesImpl(this.hikakuItems,
					HmCsvByVariousSalesImpl.SelectType.TYPE_TERM, date1, date2,
					date3, date4, date5, this.dispZeinuki, this.selectTenpoGroupName, date1,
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
		if( null == this.max1)this.hikakuSet();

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
		this.hmma02117Logic.setMax1(this.max1);
		this.hmma02117Logic.setMax2(this.max2);
		this.hmma02117Logic.setMax3(this.max3);
		this.hmma02117Logic.setMax4(this.max4);
		this.hmma02117Logic.setMax5(this.max5);

		//pdfデータ生成
		int table_width[] = this.douzikiFlag ? new int[]{15,10,10,10,10,10,10,10,10,10,10,10,10,10,10} : new int[]{15,10,10,10,10,10,10,10,10};
		this.hmma02117Logic.createPdf(
				this.hansokuUserDto.getHaUserName(),
				this.selectTenpoGroupName,
				tmpFolder,
				(goodsGroup !=null ? "商品別売上集計会計期間別一覧\n(" + goodsGroup + ")" : "商品別売上集計会計期間別一覧") +
				"（" +  (Boolean.TRUE.equals(this.dispZeinuki) ? "税抜" : "税込") + "）",
				hikakuItems,
				this.hikakuDate1Dsp ,
				this.hikakuDate2Dsp ,
				this.hikakuDate3Dsp ,
				this.hikakuDate4Dsp ,
				this.hikakuDate5Dsp ,
				"比較会計期間",
				"今期：",
				"前期：",
				"前々期：",
				"前期同時期：",
				"前々期同時期：",
				"商品名",
				"今期／\n比較期",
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
	 * メニュー画面遷移
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doHmma02100() {

		// メニュー画面に遷移
		return Hmma02100Page.class;
	}

	/**
	 * 会計売上画面遷移
	 *
	 * @return
	 */
//	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}
//
//	/**
//	 * 担当別売上画面遷移
//	 *
//	 * @return
//	 */
////	@TakeOver(type = TakeOverType.NEVER)
//	public Class<?> doHmma02123() {
//
//		return Hmma02123Page.class;
//	}

	/**
	 * 客層別売上画面遷移
	 *
	 * @return
	 */
//	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 日別画面遷移
	 *
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02113() {

		return Hmma02113Page.class;
	}

	/**
	 * 月別画面遷移
	 *
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02115() {

		return Hmma02115Page.class;
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02117() {

		return Hmma02117Page.class;
	}

	/**
	 * 時間帯別画面遷移
	 *
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma02111() {

		return Hmma02111Page.class;
	}

	/**
	 * 曜日別画面遷移
	 *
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
		if(this.accountingPeriodItemsItems.size() <= 3){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.accountingPeriodItemsItems.size() ; index++){
			if(isSelectAccountingPeriod(accountingPeriodItemsItems.get(index))){
				Integer retIndex = index -1;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.accountingPeriodItemsItems.size() - 3){
					this.calendarDispIndex = this.accountingPeriodItemsItems.size() - 3;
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
	 * 会計期間リストに選択中の会計期間が含まれているか判定
	 * @param apItems
	 * @return
	 */
	private boolean isSelectAccountingPeriod(List<AccountingPeriodDto> apItems){
		for(AccountingPeriodDto apDto : apItems){
			if(apDto.getApNo().equals(this.accountingPeriod))return true;
		}
		return false;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 商品名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getGoHmma02137Onclick(){

		//客層別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_CUSTOMERTYPE_YEAR + "('" + this.hikakuItems.get(this.hikakuIndex).getKbnCd() + "', true, false )";

	}

	/**
	 * グラフonclickのダイナミックプロパティ
	 * @return
	 */
	public String getGoHmma02118Onclick(){
		HikakuDto dto = this.hikakuItems.get(this.hikakuIndex);
		//会計別集計ウインドウの呼び出しJavaScript関数を指定
		return "callHmma02118('" + dto.getKbnCd() + "',"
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

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02117Logic.getTotalCount1()) ){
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

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02117Logic.getTotalCount2()) ){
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

		if( null != this.schGoodsGroup && !new Long( 0 ).equals(this.hmma02117Logic.getTotalCount3()) ){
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
	 * 項目「今期／比較日」の％表示(前期)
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
	 * 項目「今期／比較日」の－表示(前期)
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
	 * 項目「今期／比較日」の％表示(前期同時期)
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
	 * 項目「今期／比較日」の－表示(前期同時期)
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
	 * 項目「今期／比較日」の％表示(前々期)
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
	 * 項目「今期／比較日」の－表示(前々期)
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
	 * 項目「今期／比較日」の％表示(前々期同時期)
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
	 * 項目「今期／比較日」の－表示(前々期同時期)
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma02117Logic.getMax1()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax1()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma02117Logic.getMax1()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02117Logic.getMax2()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02117Logic.getMax2()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax2()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma02117Logic.getMax2()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02117Logic.getMax3()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02117Logic.getMax3()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax3()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt3().equals(this.hmma02117Logic.getMax3()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02117Logic.getMax4()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02117Logic.getMax4()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax4()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt4().equals(this.hmma02117Logic.getMax4()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02117Logic.getMax5()) ){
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
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02117Logic.getMax5()) ){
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
	public String getHikakusalPercent5Style() {

		//販売数が最大の場合
		if( !new Long( 0 ).equals(this.hmma02117Logic.getMax5()) &&
				this.hikakuItems.get(this.hikakuIndex).getSalCnt5().equals(this.hmma02117Logic.getMax5()) ){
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
		return (hikakuIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT
				: HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT;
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
	 * カレンダーのマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarLiStyleClass() {
		String ret = "";
		if(this.apNo.equals(this.accountingPeriod)) ret += "nowday";
		else if(GrDate.getSysDate().compareTo(this.beginning) >= 0 && GrDate.getSysDate().compareTo(this.ending) <= 0) ret += "today";
		return ret;
	}

	/**
	 * カレンダーのオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAOnclick() {
		return "selectAccountingPeriodCalendar1('hmma02117Form'," + this.apNo + "," + this.period + ","
				+ this.apItemIndex + "," + this.apListNo + ")";
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		this.accountingPeriodItemIndex -= 1;
		if (accountingPeriodItemIndex < 0) {
			this.listNo -= 1;
			accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		}

		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.accountingPeriodItemIndex += 1;
		if (accountingPeriodItemIndex >= 5) {
			this.listNo += 1;
			accountingPeriodItemIndex = 0;
		}
		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		if (this.periodNo == null || this.periodNo <= this.accountingPeriodItemsItems.get(0).get(0).getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if (this.periodNo == null
				|| this.periodNo >= this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1)
						.get(this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1).size() - 1)
						.getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

}
