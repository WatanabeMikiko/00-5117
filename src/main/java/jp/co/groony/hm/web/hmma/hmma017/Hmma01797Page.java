/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客詳細：施術履歴
 * @author matuda
 *
 */
public class Hmma01797Page extends Hmma017Page{


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;
/*----------------------------------------------*/
/* 購入履歴										*/
/*----------------------------------------------*/
	/**
	 * 購入履歴のIndex
	 */
	@PageScope
	public int salesRirekiIndex;

	/**
	 * 購入履歴
	 */
	@PageScope
	public List<SalesHistoryDto> salesRirekiItems;

	/**
	 * 購入時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp salSalesDate;

	/**
	 * 営業日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date salOpenDate;

	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * サービス名
	 */
	@PageScope
	public String sadGoodsName;

	/**
	 * レシート番号
	 */
	@PageScope
	public String receiptNo;

	/**
	 * 金額
	 */
	@PageScope
	public String fmtSalPrice;

	/**
	 * 合計金額
	 */
	@PageScope
	public String salSaleProceeds;

	/**
	 * 利用チャージ金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer usedChargePrice;

	/**
	 * 割引額
	 */
	@PageScope
	public String fmtDiscountPrice;

	/**
	 * メモ
	 */
	@PageScope
	public String salMemo;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01703Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01703Index;

	/**
	 * 施術担当 サービスごとindex
	 */
	@PageScope
	public int staffListIndex;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01703;

	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType01703;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01703;

	/**
	 * 顧客情報（個人の場合はこの変数に値が渡される）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoForUpd;

	/**
	 * 顧客情報（企業の場合はこの変数に値が渡される）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoFor;

	/**
	 * 施術履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01797BackPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客管理編集権限
	 */
	@PageScope
	public Boolean authKokyakuEdit;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01703;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01703;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01703;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01703;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01703;

	@SubapplicationScope
	public boolean posUsed;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01703Logic hmma01703Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmma01705() {

		//変更画面に遷移
		return Hmma01705Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//権限設定
		this.setAuthority();

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//１ページのデータ件数リストの設定
		this.pageLimit01703Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		viewSales(false);

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}


	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}


	/**
	 * 施術履歴表示
	 * @return
	 */
	public Class doSales(){

		return this.viewSales(true);
	}

	/**
	 * 顧客グループ項目
	 * @return
	 */
	public Class doHmma01792() {
		return Hmma01793Page.class;
	}
	/**
	 * 施術履歴表示
	 * @return
	 */
	public Class viewSales(boolean initPageFlg){

		//購入初期ソート設定(購入時間降順)
		if(GrStr.isBlank(this.sortType01703))this.sortType01703 = HmConst.SORT_SALES_DATE_DESC;

		//購入履歴取得
		this.serch(initPageFlg);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01797Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class doBack() {

//		if (kyaDtoForUpd != null) {
//
//    		return Hmma01703Page.class;
//		} else {
//
//    		return Hmma01704Page.class;
//		}
		if(this.hmma01797BackPage != null){
			return this.hmma01797BackPage;
		}else{
			return Hmma01700Page.class;
		}

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01703 == null ? 0 : this.page01703;
		this.clkPrevFlg = this.clkPrevFlg01703 == null ? false : this.clkPrevFlg01703;
		this.clkNextFlg = this.clkNextFlg01703 == null ? false : this.clkNextFlg01703;
		this.clkLastFlg = this.clkLastFlg01703 == null ? false : this.clkLastFlg01703;
		this.lastPageNum = this.lastPageNum01703 == null ? 0 : this.lastPageNum01703;

		this.page01703 = null;
		this.clkPrevFlg01703 = null;
		this.clkNextFlg01703 = null;
		this.clkLastFlg01703 = null;
		this.lastPageNum01703 = null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		if (this.posUsed) {

			// 全件数取得
			this.allDataCnt =
				this.hmma01703Logic.getSalesAllCount(this.hansokuUserDto.getCompanyCd(), kyaKaiinNo);

			// ページ遷移情報を設定
			this.setPageMoveInfo(initPageFlg);

			//購入履歴取得
			this.salesRirekiItems = this.hmma01703Logic.getSalesHistoryList(
					  this.hansokuUserDto.getCompanyCd()
					, kyaKaiinNo
					, this.sortType01703
					, this.dispCntFrom - 1
					, this.dispCntTo - this.dispCntFrom + 1);
		} else {

			// 電子カルテ権限がある場合は予約をベースに施術履歴を出す
			this.allDataCnt = this.hmma01703Logic.getKarteCuount(this.hansokuUserDto.getCompanyCd(), kyaKaiinNo);

			// ページ遷移情報を設定
			this.setPageMoveInfo(initPageFlg);

			// 購入履歴取得
			this.salesRirekiItems = this.hmma01703Logic.getKarteHistory(
					  this.hansokuUserDto.getCompanyCd()
					, kyaKaiinNo
					, this.sortType01703
					, this.dispCntFrom - 1
					, this.dispCntTo - this.dispCntFrom + 1);
		}
	}

	/**
	 * 来店日時（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalSalesDateAscStyle(){

		return true == HmConst.SORT_SALES_DATE_ASC.equals( this.sortType01703 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 来店日時（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalSalesDateDescStyle(){

		return true == HmConst.SORT_SALES_DATE_DESC.equals( this.sortType01703 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 営業日（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalOpenDateAscStyle(){

		return true == HmConst.SORT_OPEN_DATE_ASC.equals( this.sortType01703 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 営業日（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalOpenDateDescStyle(){

		return true == HmConst.SORT_OPEN_DATE_DESC.equals( this.sortType01703 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 施術履歴 来店日時ソートボタン処理
	 * @return
	 */
	public Class doSalSalesDateSort(){

		// データ検索
		this.sortType01703 = true == HmConst.SORT_SALES_DATE_ASC.equals( this.sortType01703 ) ? HmConst.SORT_SALES_DATE_DESC : HmConst.SORT_SALES_DATE_ASC;

		//購入履歴取得
		this.serch(true);

		return null;
	}

	/**
	 * 施術履歴 営業日ソートボタン処理
	 * @return
	 */
	public Class doSalOpenDateSort(){

		// データ検索
		this.sortType01703 = true == HmConst.SORT_OPEN_DATE_ASC.equals( this.sortType01703 ) ? HmConst.SORT_OPEN_DATE_DESC : HmConst.SORT_OPEN_DATE_ASC;

		//購入履歴取得
		this.serch(true);

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return　cssのクラス名
	 */
	public String getSalesRirekirowStyleClass() {
		Integer serviceIdx = this.salesRirekiItems.get(this.salesRirekiIndex).getServiceIdx();
		return (serviceIdx + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 施術履歴（担当スタイリスト）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getSalHaUserNameTpTitle() {

		String ret = "";
		if (this.salesRirekiItems.get(this.salesRirekiIndex).getStaffList() != null) {

			int midx = this.salesRirekiItems.get(this.salesRirekiIndex).getStaffList().size()-1;
			int idx = 0;
			for (HashMap<String, String> staff : this.salesRirekiItems.get(this.salesRirekiIndex).getStaffList()) {
				ret += staff.get("tantouName");
				if (midx != idx) {
					ret += "/";
				}
				idx++;
			}
		}

		return ret;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		//顧客管理編集権限取得
		this.authKokyakuEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01703 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01703;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01703;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01703 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01703','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01703','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01703','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01703','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01703','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01703','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01797Form:pageLimit01703Items:" + this.pageLimit01703Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01703Items.get( this.pageLimit01703Index );

		this.pageLimit01703 = formListDto.getValue();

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
			this.pageLimit01703Items.get( this.pageLimit01703Index );

		if( null == this.pageLimit01703 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01703 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 利用チャージ金額の有無
	 * @return
	 */
	public boolean isExistsUsedChargePrice() {

		if (salesRirekiItems.get(salesRirekiIndex).getUsedChargePrice() != null && salesRirekiItems.get(salesRirekiIndex).getUsedChargePrice() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 割引額の有無
	 * @return
	 */
	public boolean isExistsDiscountPrice() {
		Integer price = GrNumeric.n2z(salesRirekiItems.get(salesRirekiIndex).getDiscountPrice()) * -1;
		if(price > 0) return true;
		return false;
	}

	/**
	 * 顧客名の有無
	 *
	 * @return
	 */
	public boolean isExistsKyaName() {

		if (GrStr.isBlank(kyaName)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 来店日時セル表示判定ダイナミックプロパティ
	 */
	public boolean isColSalSalesDate() {
		return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
	}

	/**
	 * 来店日時セル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColSalSalesDateRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * 営業日セル表示判定ダイナミックプロパティ
	 */
	public boolean isColSalOpenDate() {
		return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
	}

	/**
	 * 営業日セル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColSalOpenDateRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * 店舗名セル表示判定ダイナミックプロパティ
	 */
	public boolean isColOfName() {
		return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
	}

	/**
	 * 店舗名セル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColOfNameRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * 合計金額セル表示判定ダイナミックプロパティ
	 */
	public boolean isColSalSaleProceeds() {
		return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
	}

	/**
	 * 合計金額セル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColSalSaleProceedsRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * レシート番号時セル表示判定ダイナミックプロパティ
	 */
	public boolean isColReceiptNo() {
		if (this.posUsed) {
			return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
		} else {
			return false;
		}
	}

	/**
	 * レシート番号セル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColReceiptNoRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * メモセル表示判定ダイナミックプロパティ
	 */
	public boolean isColSalMemo() {
		if (this.posUsed) {
			return salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow();
		} else {
			return false;
		}
	}

	/**
	 * メモセル表示rowspanダイナミックプロパティ
	 * @return
	 */
	public String getColSalMemoRowspan() {
		if(!salesRirekiItems.get(salesRirekiIndex).isServiceFirstRow()) return null;
		return salesRirekiItems.get(salesRirekiIndex).getServiceCnt().toString();
	}

	/**
	 * メモボタンクリックダイナミックプロパティ
	 * @return
	 */
	public String getDoModMemoLinkOnclick() {
		SalesHistoryDto dto = salesRirekiItems.get(salesRirekiIndex);

		StringBuffer sbClick = new StringBuffer();
		if(this.authKokyakuEdit){
			sbClick.append("return openMemoDialog(");
			sbClick.append("'");
			sbClick.append(dto.getCompanyCd());
			sbClick.append("', ");
			sbClick.append("'");
			sbClick.append(dto.getOfficeCd());
			sbClick.append("', ");
			sbClick.append("'");
			sbClick.append(dto.getTermId());
			sbClick.append("', ");
			sbClick.append("'");
			sbClick.append(dto.getSalesNo());
			sbClick.append("'");
			sbClick.append(");");
		}
		return sbClick.toString();
	}

	/**
	 * メモボタン 表示設定
	 * @return
	 */
	public String getDoModMemoLinkClass() {

		if(this.authKokyakuEdit){
			return "btn btn_10c fleft mr2";
		}else{
			return "btn btn_10c_disabled fleft mr2";
		}
	}

	/**
	 * 施術履歴用 画面表示 施術スタッフリスト
	 * キー
	 * tantouName;
	 * tantouNameCut;
	 */
	public List<HashMap<String, String>> getStaffListItems() {

		return salesRirekiItems.get(salesRirekiIndex).getStaffList();
	}

	/**
	 * 画面遷移すると、エラー
	 * should have writeMethod for [staffListItems]
	 * が出たので付けた
	 *
	 * @param staffListItems
	 */
	public void setStaffListItems(List<HashMap<String, String>> staffListItems) {
	}

	/**
	 * 施術担当
	 *
	 * @return
	 */
	public String getTantouNameCut() {
		return salesRirekiItems.get(salesRirekiIndex).getStaffList().get(staffListIndex).get("tantouNameCut");
	}
}

