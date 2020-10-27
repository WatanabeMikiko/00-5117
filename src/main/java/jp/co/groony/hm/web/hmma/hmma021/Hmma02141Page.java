/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDetailsExpDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrNumeric;

/**
 * 購入明細（レシートデータ）
 * @author matuda
 */
public class Hmma02141Page extends HmmaPage {

	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ） 			*/
	/*----------------------------------------------*/
//	/**
//	 * サブウインドウの戻り先２
//	 */
//	@SubapplicationScope
//	public Class windowRetPage2;
//	/**
//	 * サブウインドウの戻り先
//	 */
//	@PageScope
//	public Class windowRetPage;
//	/**
//	 * レシートＮｏ（購入商品詳細画面・ポイント詳細画面）
//	 */
//	@SubapplicationScope
//	public Integer salesNo;
//	/**
//	 * 購入日時
//	 */
//	@PageScope
//	@TimestampConverter(pattern = "yyyy年MM月dd日 HH時mm分ss秒")
//	public Timestamp salSalesDate;
//	/**
//	 * グループ親顧客名
//	 */
//	@PageScope
//	public String kyaName;
//	/**
//	 * 顧客名
//	 */
//	@PageScope
//	public String salKyaName;
//	/**
//	 * 当社担当者名
//	 */
//	@PageScope
//	public String salHaUserName;
//
//	/**
//	 * 売上小計（商品別割引後）
//	 */
//	@PageScope
//	@NumberConverter(pattern = "#,##0")
//	public Integer salGoodsDiscountSubtotal;
//
	/**
	 * 利用ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salUsePoint;
	/**
	 * 利用チャージ
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salUseCharge;
	/**
	 * 割引金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salDiscountPrice;
	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDiscount;
	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salTotal;
	/**
	 * ポイント発生分
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salAccrualPoint;
	/**
	 * 累計ポイント
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salTotalPoint;

	/**
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salSettlementFee;

	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salPostage;

//
//	//-----戻る対応02152専用START------
//	/**
//	 * 選択日 02142と共有
//	 */
//	@SubapplicationScope
//	public Timestamp upSalesDate;
//	/**
//	 * テンプレート一覧画面のページ番号
//	 */
//	@SubapplicationScope
//	public int pageNum02152;
//	/**
//	 * テンプレート一覧画面の１ページのデータ表示件数
//	 */
//	@SubapplicationScope
//	public String pageLimit02152;
//	//-----戻る対応02152専用END------
//	//-----戻る対応02103専用START----
//	/**
//	 * 内訳選択区分
//	 */
//	@SubapplicationScope
//	public String selDateKbn;
//	/**
//	 * テンプレート一覧画面のページ番号
//	 */
//	@SubapplicationScope
//	public int pageNum02103;
//	/**
//	 * テンプレート一覧画面の１ページのデータ表示件数
//	 */
//	@SubapplicationScope
//	public String pageLimit02103;
//	//-----戻る対応02103専用END------
//	//-----戻る対応02142専用START----
//	/**
//	 * 年(基準年)
//	 */
//	@SubapplicationScope
//	public Integer year;
//	/**
//	 * 月(基準月)
//	 */
//	@SubapplicationScope
//	public Integer month;
//	/**
//	 * 内訳選択区分[1:基準月 2:前月 3:前年月 ]
//	 */
//	@SubapplicationScope
//	public String selMonthlyKbn;
//	/**
//	 * テンプレート一覧画面のページ番号
//	 */
//	@SubapplicationScope
//	public int pageNum02142;
//	/**
//	 * 内訳選択区分[1:基準年 2:前年 ]
//	 */
//	@SubapplicationScope
//	public String selYearKbn;
//	/**
//	 * テンプレート一覧画面の１ページのデータ表示件数
//	 */
//	@SubapplicationScope
//	public String pageLimit02142;
//	//-----戻る対応02142専用END------
//
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02141";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	// ↓↓↓↓↓↓↓↓購入明細↓↓↓↓↓↓↓↓
	/**
	 * 購入明細のIndex
	 */
	@PageScope
	public int salesDetailsIndex;

	/**
	 * 購入明細のリスト
	 */
	@PageScope
	public List<SalesDetailsExpDto> salesDetailsItems;
	/**
	 * 商品名(商品テーブル)
	 */
	@PageScope
	public String sadCutGoodsNameDsp;
	/**
	 * 売上時商品価格(セール・タイムセール適用後)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDataPrice;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sadAmount;
	/**
	 * 売上明細売上小計(売上時商品価格×数量)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salDataSubtotal;
	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sadDiscount;
	/**
	 * 売上時商品合計金額(セール・タイムセール適用後、商品割引適用後)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sadGoodsTotal;
	// ↑↑↑↑↑↑↑↑購入明細↑↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓↓会計項目↓↓↓↓↓↓↓↓↓
	/**
	 * 会計日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp salSalesDate;
	/**
	 * 会計曜日
	 */
	@PageScope
	public String salSalesWeek;
	/**
	 * 顧客名
	 */
	@PageScope
	public String salKyaName;
	/**
	 * メイン担当者名
	 */
	@PageScope
	public String salKyaTantouName;
	/**
	 * 当日担当者名
	 */
	@PageScope
	public String salHaUserName;
	/**
	 * レジ担当者名
	 */
	@PageScope
	public String salRegUserName;
	/**
	 * 売上小計（商品別割引後）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salGoodsDiscountSubtotal;
	/**
	 * 売上時消費者税率
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Float salConsumptionTaxRate;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salSaleProceeds;
	/**
	 * 消費税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salConsumptionTax;
	/**
	 * 内税対象額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salInConsumptionPrice;
	/**
	 * 内税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salInConsumptionTax;
	/**
	 * 外税対象額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salExConsumptionPrice;
	/**
	 * 外税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salExConsumptionTax;
	// ↑↑↑↑↑↑↑↑会計項目↑↑↑↑↑↑↑↑




	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 端末番号
	 */
	@PageScope
	public String salTermId;
	/**
	 * レシートＮｏ（購入商品詳細画面・ポイント詳細画面）
	 */
	@PageScope
	public Integer salesNo;
	/**
	 *  売上テーブル拡張DTO（更新用）
	 */
	@PageScope
	public SalesExpDto salDto;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02141Logic hmma02141Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//画面入力パラメータチェック
		if ( null == this.salesNo )
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//売上データ取得 リンクのTimestamp時間継承不可の為再度検索仕様に変更2009-06-10
		this.salDto = this.hmma02141Logic.getSelectById(
				this.hansokuUserDto.getCompanyCd(),
				this.officeCd,
				this.salTermId,
				this.salesNo,
				this.hmCommonLogic.getIntegerParam( null, null, "hmma02141.kyaName.cutsize"),
				this.hmCommonLogic.getIntegerParam( null, null, "hmma02141.huName.cutsize"));

		//ページにセット
		this.setPageInfo();

		//購入明細情報リスト取得
		this.salesDetailsItems =
			this.hmma02141Logic.getSalesDetailsExpLis(
				this.hansokuUserDto.getCompanyCd(),
				this.officeCd,
				this.salTermId,
				this.salesNo,
				this.hmCommonLogic.getIntegerParam( null, null, "hmma02141.gdsName.cutsize"));

		return null;
	}


	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(){

		this.salSalesDate = this.salDto.getSalSalesDate();
		this.salKyaName = this.salDto.getSalKyaName();
		this.salKyaTantouName = this.salDto.getSalKyaTantouName();
		this.salHaUserName = this.salDto.getSalHaUserName();
		this.salRegUserName = this.salDto.getSalRegUserName();
		this.salUsePoint = this.salDto.getSalUsePoint();
		this.salDiscountPrice = this.salDto.getSalDiscountPrice();
		if (this.salDiscountPrice == null) {
			this.salDiscountPrice = 0;
		}
		// this.salDiscount = this.salDto.getSalDiscount();<BR>
		// 特定クーポンなどは「sal_discount」に値が入らないので<BR>
		// sal_discount_all(負数) + sal_use_point(正数) で求める。<BR>
		this.salDiscount = this.salDto.getSalDiscountAll() + this.salDto.getSalUsePoint();
		if (this.salDiscount == null) {
			this.salDiscount = 0;
		}
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//		this.salTotal = this.salDto.getSalTotal();
		this.salTotal = this.salDto.getSalSaleProceeds();
		this.salAccrualPoint = this.salDto.getSalAccrualPoint();
		this.salTotalPoint = this.salDto.getSalTotalPoint();
		this.salGoodsDiscountSubtotal = this.salDto.getSalGoodsDiscountSubtotal();
//		this.taxation = GrCalc.calcTaxOutPrice(this.salDto.getSalTotal(),this.salConsumptionTaxRate);
//		this.tax = GrCalc.calcTax(this.salDto.getSalTotal(),this.salConsumptionTaxRate);
		this.salSaleProceeds = GrNumeric.n2z(this.salDto.getSalSaleProceeds()) - GrNumeric.n2z(this.salDto.getSalConsumptionTax());
		this.salConsumptionTax = this.salDto.getSalConsumptionTax();
		this.salConsumptionTaxRate = this.salDto.getSalConsumptionTaxRate();
		if (this.salDto.getSalInConsumptionPrice() == null) {
			this.salInConsumptionPrice = GrNumeric.n2z(this.salDto.getSalSaleProceeds()) - GrNumeric.n2z(this.salDto.getSalConsumptionTax());
		}
		else {
			this.salInConsumptionPrice = this.salDto.getSalInConsumptionPrice();
		}
		if (this.salDto.getSalInConsumptionTax() == null) {
			this.salInConsumptionTax = this.salDto.getSalConsumptionTax();
		}
		else {
			this.salInConsumptionTax = this.salDto.getSalInConsumptionTax();
		}
		this.salExConsumptionPrice = GrNumeric.n2z(this.salDto.getSalExConsumptionPrice());
		this.salExConsumptionTax = GrNumeric.n2z(this.salDto.getSalExConsumptionTax());

		this.salUseCharge = this.salDto.getSalUseCharge();

		this.salSettlementFee = this.salDto.getSalSettlementFee();
		this.salPostage = this.salDto.getSalPostage();

	}


	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}
//	/**
//	 * 戻る
//	 * @return
//	 */
//	public Class doBackPage() {
//
//		return this.windowRetPage;
//
//	}
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSalesDetailsrowStyleClass() {

		String ret = "";

		//奇数行
		if(( this.salesDetailsIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;


//		//最大値取得
//		if( null != this.max1 && this.salesAddItems.get(this.salesAddIndex).getSumSadAmount().equals(this.max1) )return HmConst.CLASS_MAX;
//		if(this.holidayFlg){
//			return HmConst.CLASS_HOLIDAY;
//		}
//		return (salesAddIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
//				: HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(メルマガ配信履歴）
	 * @return　cssのクラス名
	 */
	public String getSalesDetailsrow_1StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	public String getSalesDetailsrow_2StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	public String getSalesDetailsrow_3StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	public String getSalesDetailsrow_4StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	public String getSalesDetailsrow_5StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}
	public String getSalesDetailsrow_6StyleClass() {
		return (this.salesDetailsIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}

	/**
	 *  購入商品名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getSadGoodsNameTpTitle() {
		return this.salesDetailsItems.get(this.salesDetailsIndex).getSadGoodsName();
	}

	/**
	 * ECサイトでの売上
	 * @return
	 */
	public boolean isEcSiteAble() {

		if (this.salDto != null && salDto.isEcSiteFlg()) {
			return true;
		} else {
			return false;
		}
	}

//	/**
//	 * HMMN用のレイアウトHTML指定　09-10-10別画面表示の為削除
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

}
