package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.util.GrStr;


/**
 * 会計データ移行
 * @author shirokawa
 */
public class Hmma09002Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客検索の顧客名
	 */
	@PageScope
	public String searchKyaName;
	/**
	 * 顧客検索の 会員番号
	 */
	@PageScope
	public String searchKaiinNo;
	/**
	 * 顧客検索の電話番号
	 */
	@PageScope
	public String searchKaiinNoKyaTel;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客がnullの売上数
	 */
	@PageScope
	public Integer salesCount;

	/**
	 * 売上一覧
	 */
	@PageScope
	public List<SalesDto> salesItems;
	/**
	 * 売上一覧インデックス
	 */
	@PageScope
	public int salesIndex;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 端末ID
	 */
	@PageScope
	public String salTermId;
	/**
	 * 売上No
	 */
	@PageScope
	public Integer salesNo;
	/**
	 * 売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date salOpenDate;
	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp salSalesDate;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer salSaleProceeds;
	/**
	 * 顧客名
	 */
	@PageScope
	public String salKyaName;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * レジ担当者名
	 */
	@PageScope
	public String salRegUserName;
	/**
	 * 担当名（販促ユーザー名）
	 */
	@PageScope
	public String salHaUserName;
	/**
	 * 指名フラグ
	 */
	@PageScope
	public boolean salNominateFlg;
	/**
	 * 施術時間
	 */
	@PageScope
	public Integer workingMins;

	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	/**
	 * 顧客一覧インデックス
	 */
	@PageScope
	public int kokyakuIndex;
	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 最終購入日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp kyaLastPurchaseDate;
	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;
	/**
	 * 個人フラグ 個人：true　個人以外(企業)：false
	 */
	@PageScope
	public boolean kojinFlg;
	/**
	 * 顧客名null排除（表示用）
	 */
	@PageScope
	public String kyaNameDsp;
	/**
	 * 電話番号（表示用）
	 */
	@PageScope
	public String kyaTelDsp;
	/**
	 * 文字カットしたメルアド（表示用）
	 */
	@PageScope
	public String kyaCutMailAddressDsp;
	/**
	 * 文字カットした住所（表示用）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 所属店舗
	 */
	@PageScope
	public String kokyakuOfficeStr;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 売上一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09002Sales;
	/**
	 * 売上一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit09002Sales;
	/**
	 * 売上一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09002Sales;

	/**
	 * 顧客一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09002Kokyaku;
	/**
	 * 顧客一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit09002Kokyaku;
	/**
	 * 顧客一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09002Kokyaku;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * タブ区分 未登録施術履歴の統合
	 */
	private static final Integer SELECT_TAB_KBN_SALES = 1;
	/**
	 * タブ区分 重複顧客の統合
	 */
	private static final Integer SELECT_TAB_KBN_KOKYAKU = 2;

	/**
	 * 顧客検索したフラグ
	 */
	@PageScope
	public boolean kokyakuSearchFlag;

	/**
	 * 選択中のタブ区分
	 */
	@PageScope
	public Integer selectTabKbn;

	/**
	 * 選択中の移行元売上
	 */
	@PageScope
	public SalesDto selectFromSales;

	/**
	 * 選択中の移行元顧客
	 */
	@PageScope
	public KokyakuDto selectFromKokyaku;

	/**
	 * 選択中の移行先顧客
	 */
	@PageScope
	public KokyakuDto selectToKokyaku;

	/**
	 * 会計データ移行タスク待ち中フラグ
	 */
	@PageScope
	public boolean salesDataMigrationDTaskWait = false;
	/**
	 * 会計データ移行タスク終了フラグ
	 */
	@PageScope
	public boolean salesDataMigrationDtaskEnd = false;

	/**
	 * 会計データ移行タスクのタスクID
	 */
	@PageScope
	public Integer salesDataMigrationDtaskId;

	/**
	 * ajax 会計データ移行タスクのタスクID
	 */
	@PageScope
	public Integer ajaxSalesDataMigrationDtaskId;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09002Logic hmma09002Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09002";

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09002Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09002Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page09002;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg09002;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum09002;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg09002;
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg09002;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit09002Items){
			this.pageLimit09002Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		this.kokyakuSearchFlag = false;

		if(this.selectTabKbn == null){

			this.salesCount = this.hmma09002Logic.selectSalesCount(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

			if(this.salesCount > 0){
				this.selectTabKbn = SELECT_TAB_KBN_SALES;
			}else{
				this.selectTabKbn = SELECT_TAB_KBN_KOKYAKU;
			}

		}

		if(this.sortType09002Sales == null){
			this.sortType09002Sales = HmConst.SORT_OPEN_DATE_ASC;
		}

		if(this.sortType09002Kokyaku == null){
			this.sortType09002Kokyaku = HmConst.SORT_REGDATE_ASC;
		}

		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			this.serchKokyaku(true);
			this.serchSales(true);
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			this.serchSales(true);
			this.serchKokyaku(true);
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		this.salesCount = this.hmma09002Logic.selectSalesCount(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		return null;
	}

	/**
	 * 未登録施術履歴の統合タブ選択
	 * @return
	 */
	public Class<?> doTabSales(){
		this.selectTabKbn = SELECT_TAB_KBN_SALES;
		this.serchSales(false);
		return null;
	}

	/**
	 * 重複顧客の統合タブ選択
	 * @return
	 */
	public Class<?> doTabKokyaku(){
		this.selectTabKbn = SELECT_TAB_KBN_KOKYAKU;
		this.serchKokyaku(false);
		return null;
	}

	/**
	 * 移行元の解除ボタン
	 * @return
	 */
	public Class<?> doSelectFromCancel(){

		this.selectFromKokyaku = null;
		this.selectFromSales = null;
		return null;
	}

	/**
	 * 移行先の解除ボタン
	 * @return
	 */
	public Class<?> doSelectToCancel(){

		this.selectToKokyaku = null;
		return null;
	}

	/**
	 * 会計データを移行するボタン
	 * @return
	 */
	public Class<?> doSalesMigration(){

		this.salesDataMigrationDtaskId =
				this.hmma09002Logic.registSalesDataMigrationDTask(this.getHansokuUserDto().getCompanyCd(),
						this.selectFromSales, this.selectFromKokyaku, this.selectToKokyaku, this.getHansokuUserDto().getHaUserId());

		this.salesDataMigrationDTaskWait = true;
		this.salesDataMigrationDtaskEnd = false;

		return null;
	}

	/**
	 * 会計データ移行タスク終了後
	 * @return
	 */
	public Class<?> doEndSalesDataMigrationDTask(){

		this.salesDataMigrationDTaskWait = false;
		this.salesDataMigrationDtaskEnd = true;

		this.salesCount = this.hmma09002Logic.selectSalesCount(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			this.serchSales(false);
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			this.serchKokyaku(false);
		}

		if(this.hmma09002Logic.isSalesDataMigrationProcessed(this.salesDataMigrationDtaskId)){
			FacesMessageUtil.addInfoMessage("Iapp1985");
			//初回来店日の更新
			this.hmma09002Logic.firstVisitDateUpd(this.getHansokuUserDto().getCompanyCd(),this.selectFromSales, this.selectFromKokyaku, this.selectToKokyaku);
		}else{
			FacesMessageUtil.addInfoMessage("Iapp1986");
		}

		return null;
	}

	/**
	 * 売上の移行元ボタン
	 * @return
	 */
	public Class<?> doSelectFromSales(){

		if(this.salesDataMigrationDtaskEnd){
			this.salesDataMigrationDtaskEnd = false;
			this.selectFromKokyaku = null;
			this.selectFromSales = null;
			this.selectToKokyaku = null;
		}

		this.selectFromKokyaku = null;
		this.selectFromSales = this.salesItems.get(this.salesIndex);

		//移行先が選択されていないときはタブを切り替える
		if(this.isToSelectNone()){
			return this.doTabKokyaku();
		}

		return null;
	}

	/**
	 * 顧客の移行元ボタン
	 * @return
	 */
	public Class<?> doSelectFromKokyaku(){

		if(this.salesDataMigrationDtaskEnd){
			this.salesDataMigrationDtaskEnd = false;
			this.selectFromKokyaku = null;
			this.selectFromSales = null;
			this.selectToKokyaku = null;
		}

		this.selectFromKokyaku = this.kokyakuItems.get(this.kokyakuIndex);
		this.selectFromSales = null;
		return null;
	}

	/**
	 * 顧客の移行元ボタン
	 * @return
	 */
	public Class<?> doSelectToKokyaku(){

		if(this.salesDataMigrationDtaskEnd){
			this.salesDataMigrationDtaskEnd = false;
			this.selectFromKokyaku = null;
			this.selectFromSales = null;
			this.selectToKokyaku = null;
		}

		this.selectToKokyaku = this.kokyakuItems.get(this.kokyakuIndex);
		return null;
	}

	/**
	 * 顧客検索ボタン
	 * @return
	 */
	public Class<?> doKokyakuSerch(){

		this.kokyakuSearchFlag = true;
		this.serchKokyaku(true);
		return null;
	}

	/**
	 * 売上一覧取得
	 * @param initPageFlg
	 */
	private void serchSales(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma09002Logic.selectSalesCount(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 売上一覧の取得（ページ単位）
		this.salesItems = this.hmma09002Logic.selectSales(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(),
				this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType09002Sales);

	}

	/**
	 * 顧客一覧取得
	 * @param initPageFlg
	 */
	private void serchKokyaku(final boolean initPageFlg){

		String kyaName = this.searchKyaName;
		if (kyaName != null) {
			kyaName = kyaName.toLowerCase();
			kyaName = kyaName.replace("　", "");
			kyaName = kyaName.replace(" ", "");
			kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		String kyaTel = this.searchKaiinNoKyaTel;
		if (kyaTel != null) {
			kyaTel = kyaTel.replaceAll("-", "");
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		if(this.kokyakuSearchFlag){
			this.allDataCnt = this.hmma09002Logic.selectKokyakuCount(this.getHansokuUserDto().getCompanyCd(), kyaName, this.searchKaiinNo, kyaTel);
		}else{
			this.allDataCnt = 0;
		}

		//1000件以上ヒットした場合は終了
		if (this.allDataCnt >= 1000) {
			String args[] = {String.valueOf(this.allDataCnt)};
			this.allDataCnt = 0;
			this.kokyakuItems = null;
			this.setPageMoveInfo(true);
			FacesMessageUtil.addInfoMessage("Wapp117b", args);
			return;
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 顧客一覧の取得（ページ単位）
		if(this.kokyakuSearchFlag){
			this.kokyakuItems = this.hmma09002Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(),
					kyaName, this.searchKaiinNo, kyaTel,
					this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType09002Kokyaku);
		}else{
			this.kokyakuItems = null;
		}

		if(this.kokyakuItems != null){
			this.hmma09002Logic.setKokyakuOfficeStr(this.getHansokuUserDto().getCompanyCd(), this.kokyakuItems);
		}

	}

	/**
	 * 売上一覧の営業日ソートボタン処理
	 * @return
	 */
	public Class<?> doSalOpenDateSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Sales = true == HmConst.SORT_OPEN_DATE_ASC.equals( this.sortType09002Sales ) ? HmConst.SORT_OPEN_DATE_DESC : HmConst.SORT_OPEN_DATE_ASC;
		//検索
		this.serchSales(true);
		return null;
	}

	/**
	 * 売上一覧の会計日時ソートボタン処理
	 * @return
	 */
	public Class<?> doSalSalesDateSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Sales = true == HmConst.SORT_SALES_DATE_ASC.equals( this.sortType09002Sales ) ? HmConst.SORT_SALES_DATE_DESC : HmConst.SORT_SALES_DATE_ASC;
		//検索
		this.serchSales(true);
		return null;
	}

	/**
	 * 売上一覧のレシート番号ソートボタン処理
	 * @return
	 */
	public Class<?> doSalesNoSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Sales = true == HmConst.SORT_SALES_NO_ASC.equals( this.sortType09002Sales ) ? HmConst.SORT_SALES_NO_DESC : HmConst.SORT_SALES_NO_ASC;
		//検索
		this.serchSales(true);
		return null;
	}

	/**
	 * 売上一覧の顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doSalKyaNameSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Sales = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType09002Sales ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		//検索
		this.serchSales(true);
		return null;
	}

	/**
	 * 顧客一覧の登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doKokyakuRegDateSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Kokyaku = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType09002Kokyaku ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		//検索
		this.serchKokyaku(true);
		return null;
	}

	/**
	 * 顧客一覧の最新来店日・購入日ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaLastPurchaseDateSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Kokyaku = true == HmConst.SORT_LAST_PURCHASE_DATE_ASC.equals( this.sortType09002Kokyaku ) ? HmConst.SORT_LAST_PURCHASE_DATE_DESC : HmConst.SORT_LAST_PURCHASE_DATE_ASC;
		//検索
		this.serchKokyaku(true);
		return null;
	}

	/**
	 * 顧客一覧の顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {
		//ソートタイプ指定
		this.sortType09002Kokyaku = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType09002Kokyaku ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		//検索
		this.serchKokyaku(true);
		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage(){

		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			//検索
			this.serchSales(false);
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			//検索
			this.serchKokyaku(false);
		}

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *@return
	 */
	public Class<?> doSelectPageLimit(){
		FormListDto formListDto =
			this.pageLimit09002Items.get( this.pageLimit09002Index );

		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){

			this.pageLimit09002Sales = formListDto.getValue();

			//再検索
			this.serchSales(true);
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){

			this.pageLimit09002Kokyaku = formListDto.getValue();

			//再検索
			this.serchKokyaku(true);
		}

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {
		this.page = this.page09002 == null ? 0 : this.page09002;
		this.clkPrevFlg = this.clkPrevFlg09002 == null ? false : this.clkPrevFlg09002;
		this.clkNextFlg = this.clkNextFlg09002 == null ? false : this.clkNextFlg09002;
		this.clkLastFlg = this.clkLastFlg09002 == null ? false : this.clkLastFlg09002;
		this.lastPageNum = this.lastPageNum09002 == null ? 0 : this.lastPageNum09002;

		this.page09002 = null;
		this.clkPrevFlg09002 = null;
		this.clkNextFlg09002 = null;
		this.clkLastFlg09002 = null;
		this.lastPageNum09002 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public int getPageNum(){
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			return this.pageNum09002Sales;
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			return this.pageNum09002Kokyaku;
		}
		return 0;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public void setPageNum(int pageNum){
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			this.pageNum09002Sales = pageNum;
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			this.pageNum09002Kokyaku = pageNum;
		}
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			return this.pageLimit09002Sales;
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			return this.pageLimit09002Kokyaku;
		}
		return null;
	}
	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			this.pageLimit09002Sales = pageLimit;
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			this.pageLimit09002Kokyaku = pageLimit;
		}
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 移行元が未選択
	 * @return
	 */
	public boolean isFromSelectNone(){
		return this.selectFromSales == null && this.selectFromKokyaku == null;
	}

	/**
	 * 移行元が売上選択中
	 * @return
	 */
	public boolean isFromSelectSales(){
		return this.selectFromSales != null;
	}

	/**
	 * 移行元が顧客選択中
	 * @return
	 */
	public boolean isFromSelectKokyaku(){
		return this.selectFromKokyaku != null;
	}

	/**
	 * 移行先が未選択
	 * @return
	 */
	public boolean isToSelectNone(){
		return this.selectToKokyaku == null;
	}

	/**
	 * 移行先が顧客選択中
	 * @return
	 */
	public boolean isToSelectKokyaku(){
		return this.selectToKokyaku != null;
	}

	/**
	 * 会計データを移行するボタンの有効
	 * @return
	 */
	public boolean isSalesMigration(){
		return !this.isFromSelectNone() && !this.isToSelectNone() && !this.salesDataMigrationDTaskWait && !this.salesDataMigrationDtaskEnd;
	}

	//移行元情報の表示（売上）
	/**
	 * 移行元売上の顧客名
	 * @return
	 */
	public String getSelectFromSalesSalKyaName(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getSalKyaName();
	}
	/**
	 * 移行元売上の会計日時
	 * @return
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp getSelectFromSalesSalSalesDate(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getSalSalesDate();
	}
	/**
	 * 移行元売上のレシート番号
	 * @return
	 */
	public String getSelectFromSalesResheetNo(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getOfficeCd().toString() + "-" + this.selectFromSales.getSalTermId() + "-" + this.selectFromSales.getSalesNo().toString();
	}
	/**
	 * 移行元売上の売上合計
	 * @return
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer getSelectFromSalesSalSaleProceeds(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getSalSaleProceeds();
	}
	/**
	 * 移行元売上のレジ担当
	 * @return
	 */
	public String getSelectFromSalesSalRegUserName(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getSalRegUserName();
	}
	/**
	 * 移行元売上の施術担当
	 * @return
	 */
	public String getSelectFromSalesSalHaUserName(){
		if(this.selectFromSales == null)return null;
		return this.selectFromSales.getSalHaUserName();
	}

	//移行元情報の表示（顧客）
	/**
	 * 移行元顧客の顧客名
	 * @return
	 */
	public String getSelectFromKokyakuKyaName(){
		if(this.selectFromKokyaku == null)return null;
		if(GrStr.isBlank(this.selectFromKokyaku.getKyaNameDsp()))return "[未登録]";
		return this.selectFromKokyaku.getKyaName();
	}
	/**
	 * 移行元顧客の登録日付
	 * @return
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp getSelectFromKokyakuRegDate(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getRegDate();
	}
	/**
	 * 移行元顧客の最終購入日
	 * @return
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp getSelectFromKyaLastPurchaseDate(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getKyaLastPurchaseDate();
	}
	/**
	 * 移行元顧客のメールアドレス
	 * @return
	 */
	public String getSelectFromKokyakuKyaMailAddress(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getKyaMailAddress();
	}
	/**
	 * 移行元顧客の電話番号
	 * @return
	 */
	public String getSelectFromKokyakuKyaTel(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getKyaTelDsp();
	}
	/**
	 * 移行元顧客の担当
	 * @return
	 */
	public String getSelectFromKokyakuHaUserName(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getHaUserName();
	}
	/**
	 * 移行元顧客の会員番号
	 * @return
	 */
	public String getSelectFromKokyakuKyaPublicKaiinNo(){
		if(this.selectFromKokyaku == null)return null;
		return this.selectFromKokyaku.getKyaPublicKaiinNo();
	}

	//移行先情報の表示（顧客）
	/**
	 * 移行先顧客の顧客名
	 * @return
	 */
	public String getSelectToKokyakuKyaName(){
		if(this.selectToKokyaku == null)return null;
		if(GrStr.isBlank(this.selectToKokyaku.getKyaNameDsp()))return "[未登録]";
		return this.selectToKokyaku.getKyaName();
	}
	/**
	 * 移行先顧客の登録日付
	 * @return
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp getSelectToKokyakuRegDate(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getRegDate();
	}
	/**
	 * 移行先顧客の最終購入日
	 * @return
	 */
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp getSelectToKyaLastPurchaseDate(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getKyaLastPurchaseDate();
	}
	/**
	 * 移行先顧客のメールアドレス
	 * @return
	 */
	public String getSelectToKokyakuKyaMailAddress(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getKyaMailAddress();
	}
	/**
	 * 移行先顧客の電話番号
	 * @return
	 */
	public String getSelectToKokyakuKyaTel(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getKyaTelDsp();
	}
	/**
	 * 移行先顧客の担当
	 * @return
	 */
	public String getSelectToKokyakuHaUserName(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getHaUserName();
	}
	/**
	 * 移行先顧客の会員番号
	 * @return
	 */
	public String getSelectToKokyakuKyaPublicKaiinNo(){
		if(this.selectToKokyaku == null)return null;
		return this.selectToKokyaku.getKyaPublicKaiinNo();
	}

	/**
	 * 未登録施術履歴の統合タブ選択中
	 * @return
	 */
	public boolean isTabSales(){
		return SELECT_TAB_KBN_SALES.equals(this.selectTabKbn);
	}

	/**
	 * 重複顧客の統合タブ選択中
	 * @return
	 */
	public boolean isTabKokyaku(){
		return SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn);
	}

	//売上一覧
	/**
	 * 売上一覧の移行元ボタンが押せるかどうか
	 * @return
	 */
	public boolean isSelectFromSalesButtonEnable(){
		//会計データ移行タスク終了後は押せる
		if(this.salesDataMigrationDtaskEnd)return true;
		//移行元が未選択は押せる
		if(this.isFromSelectNone())return true;
		//それ以外は押せない
		return false;
	}

	/**
	 * 選択中の移行元売上
	 * @return
	 */
	public boolean isSelectedSelectFromSales(){
		if(this.selectFromSales == null || this.salesItems == null || this.salesItems.size() <= this.salesIndex)return false;
		SalesDto sales = this.salesItems.get(this.salesIndex);
		return this.selectFromSales.getCompanyCd().equals(sales.getCompanyCd())
				&& this.selectFromSales.getOfficeCd().equals(sales.getOfficeCd())
				&& this.selectFromSales.getSalTermId().equals(sales.getSalTermId())
				&& this.selectFromSales.getSalesNo().equals(sales.getSalesNo());
	}

	/**
	 * フリー／指名
	 * @return
	 */
	public String getSalNominateFlgName(){
		return this.salNominateFlg ? SalesReportTotalUpDataDto.SAL_NOMINATE : SalesReportTotalUpDataDto.SAL_NOMINATE_FREE;
	}

	//顧客一覧
	/**
	 * 顧客一覧の移行元ボタンが押せるかどうか
	 * @return
	 */
	public boolean isSelectFromKokyakuButtonEnable(){
		//会計データ移行タスク終了後は押せる
		if(this.salesDataMigrationDtaskEnd)return true;
		//この行が移行先に選択されている場合は押せない
		if(this.isSelectedSelectToKokyaku())return false;
		//移行元が未選択は押せる
		if(this.isFromSelectNone())return true;
		//それ以外は押せない
		return false;
	}

	/**
	 * 選択中の移行元顧客
	 * @return
	 */
	public boolean isSelectedSelectFromKokyaku(){
		if(this.selectFromKokyaku == null || this.kokyakuItems == null || this.kokyakuItems.size() <= this.kokyakuIndex)return false;
		KokyakuDto kokyaku = this.kokyakuItems.get(this.kokyakuIndex);
		return this.selectFromKokyaku.getCompanyCd().equals(kokyaku.getCompanyCd())
				&& this.selectFromKokyaku.getKokyakuCd().equals(kokyaku.getKokyakuCd());
	}

	/**
	 * 顧客一覧の移行先ボタンが押せるかどうか
	 * @return
	 */
	public boolean isSelectToKokyakuButtonEnable(){
		//会計データ移行タスク終了後は押せる
		if(this.salesDataMigrationDtaskEnd)return true;
		//この行が移行元に選択されている場合は押せない
		if(this.isSelectedSelectFromKokyaku())return false;
		//移行先が未選択は押せる
		if(this.isToSelectNone())return true;
		//それ以外は押せない
		return false;
	}

	/**
	 * 選択中の移行先顧客
	 * @return
	 */
	public boolean isSelectedSelectToKokyaku(){
		if(this.selectToKokyaku == null || this.kokyakuItems == null || this.kokyakuItems.size() <= this.kokyakuIndex)return false;
		KokyakuDto kokyaku = this.kokyakuItems.get(this.kokyakuIndex);
		return this.selectToKokyaku.getCompanyCd().equals(kokyaku.getCompanyCd())
				&& this.selectToKokyaku.getKokyakuCd().equals(kokyaku.getKokyakuCd());
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像表示のダイナミックプロパティ
	 * @return
	 */
	public boolean iskyaMailKbnImg() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();
		if (GrStr.isBlank(makKbn)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 所属店舗
	 * @return
	 */
	public String getKokyakuOfficeStrDispCut() {
		if (this.kokyakuOfficeStr != null && this.kokyakuOfficeStr.length() > 25) {
			return this.kokyakuOfficeStr.substring(0, 25) + "...";
		}
		return this.kokyakuOfficeStr;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 未登録施術履歴の統合タブのクラス指定
	 * @return
	 */
	public String getTabSalesStyleClass(){
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)) return "stay";
		else return "";
	}

	/**
	 * 重複顧客の統合タブのクラス指定
	 * @return
	 */
	public String getTabKokyakuStyleClass(){
		if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)) return "stay";
		else return "";
	}

	//売上一覧
	/**
	 * 売上一覧の行の色
	 * @return
	 */
	public String getSalesRowStyleClass(){

		return (this.salesIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * 売上一覧の移行元ボタンオンクリック
	 * @return
	 */
	public String getSelectFromSalesButtonOnclick(){
		return "linkSubmit('includeChildBody:hmma09002Form:salesItems:" + Integer.valueOf(this.salesIndex).toString() + ":doSelectFromSales');";
	}

	/**
	 * 売上一覧の営業日ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSalOpenDateSortLinkStyleClass(){
		if(HmConst.SORT_OPEN_DATE_ASC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_OPEN_DATE_DESC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 売上一覧の会計日時ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSalSalesDateSortLinkStyleClass(){
		if(HmConst.SORT_SALES_DATE_ASC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALES_DATE_DESC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 売上一覧のレシート番号ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSalesNoSortLinkStyleClass(){
		if(HmConst.SORT_SALES_NO_ASC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SALES_NO_DESC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 売上一覧の顧客名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoSalKyaNameSortLinkStyleClass(){
		if(HmConst.SORT_KYANAME_ASC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KYANAME_DESC.equals( this.sortType09002Sales )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	//顧客一覧
	/**
	 * 顧客一覧の行の色
	 * @return
	 */
	public String getKokyakuRowStyleClass(){

		return (this.kokyakuIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;
	}

	/**
	 * 顧客一覧の移行元ボタンオンクリック
	 * @return
	 */
	public String getSelectFromKokyakuButtonOnclick(){
		return "linkSubmit('includeChildBody:hmma09002Form:kokyakuItems:" + Integer.valueOf(this.kokyakuIndex).toString() + ":doSelectFromKokyaku');";
	}

	/**
	 * 顧客一覧の移行元ボタンオンクリック
	 * @return
	 */
	public String getSelectToKokyakuButtonOnclick(){
		return "linkSubmit('includeChildBody:hmma09002Form:kokyakuItems:" + Integer.valueOf(this.kokyakuIndex).toString() + ":doSelectToKokyaku');";
	}

	/**
	 *  顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaAddressDsp();
	}

	/**
	 *  顧客リストのメールアドレスツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMailTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaMailAddress();
	}

	/**
	 *  顧客リストのメールアドレス区分画像のダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgSrc() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();

		//顧客メールアドレス区分のアイコン画像（PC）
		if (HmConst.MAK_KBN_PC.equals(makKbn)) {
			return HmConst.MAIL_ADDRESS_KBN_IMG_PC;
		} else {
			//顧客メールアドレス区分のアイコン画像（携帯）
			return HmConst.MAIL_ADDRESS_KBN_IMG_MOBILE;
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgAlt() {
		return this.kokyakuItems.get(this.kokyakuIndex).getMakKbnDsp();
	}

	/**
	 *  顧客リストの当社担当者名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getHaUserName();
	}

	/**
	 * 所属店舗ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKokyakuOfficeStrDispCutTitle() {
		return this.kokyakuOfficeStr;
	}

	/**
	 * 顧客一覧の登録日付ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoKokyakuRegDateSortLinkStyleClass(){
		if(HmConst.SORT_REGDATE_ASC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_REGDATE_DESC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 顧客一覧の最新来店日・購入日ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoKyaLastPurchaseDateSortLinkStyleClass(){
		if(HmConst.SORT_LAST_PURCHASE_DATE_ASC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_LAST_PURCHASE_DATE_DESC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 顧客一覧の顧客名ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoKyaNameSortLinkStyleClass(){
		if(HmConst.SORT_KYANAME_ASC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_KYANAME_DESC.equals( this.sortType09002Kokyaku )){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	//ページ遷移
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09002','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09002','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma09002Form:pageLimit09002Items:" + this.pageLimit09002Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListStyleClass() {

		FormListDto formListDto =
			this.pageLimit09002Items.get( this.pageLimit09002Index );

		String pageLimit09002 = null;
		if(SELECT_TAB_KBN_SALES.equals(this.selectTabKbn)){
			pageLimit09002 = this.pageLimit09002Sales;
		}
		else if(SELECT_TAB_KBN_KOKYAKU.equals(this.selectTabKbn)){
			pageLimit09002 = this.pageLimit09002Kokyaku;
		}

		if( null == pageLimit09002 ) {
			return "";
		}

		if( Integer.parseInt( pageLimit09002 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

/*----------------------------------------------*/
/* ajax											*/
/*----------------------------------------------*/
	/**
	 * ajax会計データ移行タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDataMigrationDTaskStatus() {

		return this.hmma09002Logic.isEndSalesDataMigrationDTaskStatus(this.ajaxSalesDataMigrationDtaskId);
	}

}
