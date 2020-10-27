/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 年別店舗実績集計表
 * @author t.yasojima
 */
public class Hmma021A2Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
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

//	/**
//	 * 会計期間(基準会計期間)
//	 */
//	@SubapplicationScope
//	@Required
//	public Integer accountingPeriod;

	/**
	 * 表示会計期間
	 */
	@PageScope
	public String accountingPeriodDsp;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗実績集計表リスト
	 */
	@SubapplicationScope
	public List<TenpoJissekiDto> tjItems;

	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer tjIndex;
	/**
	 * 順位
	 */
	@PageScope
	public Integer rankingNo;
	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	@PageScope
	public String thTenpoGroupKbn;

	/**
	 * 売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSalTotal;

	/**
	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;


	/**
	 * 客単価
	 */
	@PageScope
	public String thSalTotalPerHeadCntDisp;

	/**
	 * 技術売上（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuUriage;

	/**
	 * 技術客数（チケット込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuKyakusu;

	/**
	 * 店販売上(社販込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanUriage;

	/**
	 * 店販客数（社内込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanKyakusu;

	/**
	 * 指名技術売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shimeiGijutsuKyakusu;

	/**
	 * フリー技術売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long freeGijutsuKyakusu;

	/**
	 * チケット販売売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long ticketUriage;

	/**
	 * チケット販売客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long ticketKyakusu;

	/**
	 * 店販売上(社販抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanSyahannukiUriage;

	/**
	 * 店販客数(社販抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanSyahannukiKyakusu;

	/**
	 * 社販売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long syahanUriage;

	/**
	 * 社販購入者数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long syahanKonyusyasu;

	/**
	 * 客単価（技術単価）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public BigDecimal gijutsuTanka;

	/**
	 * 客単価（店販単価）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public BigDecimal tenpanTanka;

	/**
	 * 客単価（技術単価）
	 */
	@PageScope
	public String gijutsuTankaDisp;

	/**
	 * 客単価（店販単価）
	 */
	@PageScope
	public String tenpanTankaDisp;

	/**
	 * 指名料金売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long shimeiryoukinUriage;

	/**
	 * 入会金売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long nyukaikinUriage;

	/**
	 * 解約料売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long cancellationFee;

	/**
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salSettlementFee;

	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long salPostage;

	/**
	 * 商品部門リスト
	 */
	@PageScope
	public List<GoodsSectionDto> gsItems;

	/**
	 * 商品部門インデックス
	 */
	@PageScope
	public Integer gsIndex;

	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;

	/**
	 * 部門売上リスト
	 */
	@PageScope
	public List<Integer> goodsSectionSalesItems;

	/**
	 * 部門売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsSectionSales;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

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
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021A2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021A2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021A2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021A2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021A2;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021A2;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021A2;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021A2Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021A2Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021A2";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021A2Logic hmma021A2Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//現在の会計期間NO設定
		this.nowAccountingPeriodNo = this.hmma021A2Logic.getAccountingPeriodByDate(this.hansokuUserDto.getCompanyCd(), GrDate.getSysDate());

		//年リスト取得
		this.accountingPeriodItemsItems = this.hmma021A2Logic.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		//初期会計期間取得(今期)
		if( null == this.accountingPeriod )this.accountingPeriod = this.hmma021A2Logic.getAccountingPeriodByDate(this.hansokuUserDto.getCompanyCd(), GrDate.addDate(GrDate.getSysDate(), -1));

		//ECサイトの契約有無
		this.ecSiteAble = this.hmma021A2Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		//店舗グループセット
		this.initTenpoGroup(true);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender()throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021A2Items)
			this.pageLimit021A2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		//比較表作成
		this.createJisseki(false);

		return null;
	}

	/**
	 * 店舗実績集計表作成
	 */
	private void createJisseki(final boolean initPageFlg)throws ParseException{

		//表示会計期間設定
		this.accountingPeriodDsp = this.hmma021A2Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.accountingPeriod);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma021A2Logic.selectJissekiCnt(this, this.hansokuUserDto);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 部門を取得する
		this.gsItems = this.hmma021A2Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

		//会計期間別店舗実績集計表取得
		this.tjItems = this.hmma021A2Logic.selecJisseki(
				this, this.hansokuUserDto, false, this.dispZeinuki, this.gsItems);

		//店舗略称が設定されている場合は店舗名称を上書
		for (TenpoJissekiDto dto: this.tjItems){
			if (!GrStr.isBlank(dto.getOfShortName())){
				dto.setThTenpoGroupName(dto.getOfShortName());
			}
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021A2 == null ? 0 : this.page021A2;
		this.clkPrevFlg = this.clkPrevFlg021A2 == null ? false : this.clkPrevFlg021A2;
		this.clkNextFlg = this.clkNextFlg021A2 == null ? false : this.clkNextFlg021A2;
		this.clkLastFlg = this.clkLastFlg021A2 == null ? false : this.clkLastFlg021A2;
		this.lastPageNum = this.lastPageNum021A2 == null ? 0 : this.lastPageNum021A2;

		this.page021A2 = null;
		this.clkPrevFlg021A2 = null;
		this.clkNextFlg021A2 = null;
		this.clkLastFlg021A2 = null;
		this.lastPageNum021A2 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException, ParseException {

		List<TenpoJissekiDto> tjItem = this.hmma021A2Logic.selecJisseki(
				this, this.hansokuUserDto, true, this.dispZeinuki, this.gsItems);
		this.exportCSV(this.tmpFolder,tjItem, this.ecSiteAble, this.gsItems);
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 */
	public Class<?> doCreate()throws ParseException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗実績集計表作成
		this.createJisseki(true);

		return null;

	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){

		this.schTenpoGroup = this.tjItems.get(this.tjIndex).getThTenpoGroupNo().toString();

		return Hmma02184Page.class;

	}

	/**
	 * 月別店舗実績集計表画面遷移
	 * @return
	 */
	public Class<?> doHmma021A1() {
		return Hmma021A1Page.class;
	}

	/**
	 * 年別店舗実績集計表画面遷移
	 * @return
	 */
	public Class<?> doHmma021A2() {
		return null;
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
	/* プロパティ									*/
	/*----------------------------------------------*/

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
		this.pageNum021A2 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021A2;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021A2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021A2 = pageLimit;
	}

    /**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){

		int pageLimit;
		if (isCustomizeKeizOrJyusei()) {
			//パラメータ取得
			Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "hmma021A.default.page.limit");
			pageLimit = integerParam.intValue();
		} else {
			pageLimit = super.getIniPageLimit();
		}

		return pageLimit;
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021A2Form','includeChildBody:hmma021A2Form:tjItems:" + this.tjIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
	public boolean getgroupFlgDisp(){

		//単独店舗表示の場合は表示する
		if(this.groupFlg == false){
			return true;
		}else{
			for(TenpoJissekiDto thDto:this.tjItems){
				if(!HmConst.TENPO_GROUP_KBN_ONE.equals(thDto.getThTenpoGroupKbn())){
					//グループ単位の店舗グループが１つでもある場合は表示
					return true;
				}
			}
			//全て単独店舗の場合表示しない
			return false;
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021A2Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021A2','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021A2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021A2','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021A2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021A2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021A2','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021A2Form:pageLimit021A2Items:" + this.pageLimit021A2Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021A2Items.get( this.pageLimit021A2Index );

		this.pageLimit021A2 = formListDto.getValue();

		//再検索
		this.createJisseki(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021A2Items.get( this.pageLimit021A2Index );

		if( null == this.pageLimit021A2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021A2 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gettjRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tjIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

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
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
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
		return "selectAccountingPeriodCalendar('hmma021A2Form'," + this.apNo + ")";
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
	 * 部門の有無
	 * @return
	 */
	public boolean isExistGoodsSection() {
		if(this.gsItems.size() > 0) return true;
		return false;
	}

	/**部門列結合数
	 *
	 * @return
	 */
	public String getgoodsSectionSalesColumnColspan() {
		return String.valueOf(this.gsItems.size());
	}
}
