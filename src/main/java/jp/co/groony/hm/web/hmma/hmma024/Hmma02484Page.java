/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.CourseTicketsAvailablePriceNewDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGoodsPriceNewDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ProcessDetailsMoneyDivisionNewDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 新商品金額登録画面
 * @author kakuta
 *
 */
public class Hmma02484Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品一覧のIndex
	 */
	@PageScope
	public int goodsGoodsPriceNewIndex;

	/**
	 * 商品一覧
	 */
	@PageScope
	public List<GoodsGoodsPriceNewDto> goodsGoodsPriceNewItems;

	/**
	 * 商品一覧項目：商品区分
	 */
	@PageScope
	public String salesKbnName;

	/**
	 * 商品一覧項目：商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 商品一覧項目：商品グループ
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 商品一覧項目：店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 商品一覧項目：旧商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsPriceOld;

	/**
	 * 商品一覧項目：新商品金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0", target="doSave")
	public Integer goodsPriceNew;

	/**
	 * 新商品金額DTO
	 */
	@PageScope
	public GoodsGoodsPriceNewDto goodsGoodsPriceNew;

	/**
	 * 新工程詳細金額分配率一覧
	 */
	@PageScope
	public List<ProcessDetailsMoneyDivisionNewDto> processDetailsMoneyDivisionNewItems;

	/**
	 * 新工程詳細金額分配率DTO
	 */
	@PageScope
	public ProcessDetailsMoneyDivisionNewDto processDetailsMoneyDivisionNew;

	/**
	 * 新工程詳細金額分配率：工程詳細表示順序
	 */
	@PageScope
	public Integer pdDispOrder;

	/**
	 * 新工程詳細金額分配率：工程名称
	 */
	@PageScope
	public String processName;

	/**
	 * 新工程詳細金額分配率：旧金額分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer moneyDivisionOld;

	/**
	 * 新工程詳細金額分配率：新金額分配率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0", target="doSave")
	public Integer moneyDivisionNew;

	/**
	 * 新コースチケット利用額一覧
	 */
	@PageScope
	public List<CourseTicketsAvailablePriceNewDto> courseTicketsAvailablePriceNewItems;

	/**
	 * 新コースチケット利用額DTO
	 */
	@PageScope
	public CourseTicketsAvailablePriceNewDto courseTicketsAvailablePriceNew;

	/**
	 * 新コースチケット利用額：回目
	 */
	@PageScope
	public Integer roundNo;

	/**
	 * 新コースチケット利用額：施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 新コースチケット利用額：旧利用金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer availablePriceOld;

	/**
	 * 新コースチケット利用額：新利用金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0", target="doSave")
	public Integer availablePriceNew;

	/**
	 * 旧商品個別消費税コード
	 */
	@PageScope
	public Integer goodsTaxCdOld;

	/**
	 * 旧商品個別消費税コード表示名
	 */
	@PageScope
	public String goodsTaxCdOldDispName;

	/**
	 * 新商品個別消費税コード
	 */
	@PageScope
	public Integer goodsTaxCdNew;
	/**
	 * 新商品個別消費税コードリスト
	 */
	@PageScope
	public List<FormListDto> goodsTaxCdNewItems;

	/**
	 * 旧商品原価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer goodsCostOld;

	/**
	 * 新商品原価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0", target="doSave")
	public Integer goodsCostNew;

	/**
	 * 商品テーブルフラグ
	 */
	@PageScope
	public boolean goodsTableFlag;

	/**
	 * 商品明細テーブルフラグ
	 */
	@PageScope
	public boolean goodsDetailsTableFlag;

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroup02484Items;

	/**
	 * 検索条件項目（店舗名リスト）
	 */
	@PageScope
	public List<FormListDto> schOfficeCd02484Items;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * ページ遷移アラートフラグ
	 */
	@PageScope
	public boolean moveAlertFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 新商品金額適用済フラグ
	 */
	@PageScope
	public boolean applyNewPriceFlag;

	/*----------------------------------------------*/
	/* PDF印刷										*/
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02484;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02484;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02484;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02484;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02484;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02484Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit02484Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02484Logic hmma02484Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02484";

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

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
	 * 売上区分タブ名「コースチケット」
	 */
	public static final String SALES_KBN_TAB_COURSE_TICKETS = "salesKbnCourseTickets";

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//選択中売上区分タブが設定されていないとき、すべてを設定
		if(this.selectSalesKbnTab02484 == null)this.selectSalesKbnTab02484 = SALES_KBN_TAB_ALL;

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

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

		//商品グループリストの設定
		if(null == this.schGoodsGroup02484Items){
			//商品グループの取得
			List<GoodsGroupDto> ggList = this.goodsGroupDao.selectByCoNo(this.getHansokuUserDto().getCompanyCd());

			this.schGoodsGroup02484Items = new ArrayList<FormListDto>();
			for (GoodsGroupDto ggDto : ggList) {
				this.schGoodsGroup02484Items.add(new FormListDto(ggDto.getGoodsGroupName(), ggDto.getGoodsGroup()));
			}
		}

		//店舗名リストの設定
		if(null == this.schOfficeCd02484Items){
			//店舗の取得
			List<OfficeDto> oList = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());

			this.schOfficeCd02484Items = new ArrayList<FormListDto>();
			for (OfficeDto oDto : oList) {
				this.schOfficeCd02484Items.add(new FormListDto(oDto.getOfName(), String.valueOf(oDto.getOfficeCd())));
			}
		}

		if(GrStr.isBlank(this.sortType02484)){
			//デフォルトソートは商品区分の昇順
			this.sortType02484 = HmConst.SORT_SALES_KBN_ASC;
		}

		if(this.goodsTaxCdNewItems == null) {
			this.goodsTaxCdNewItems = this.hmma02484Logic.getGoodsTaxItems(this.getHansokuUserDto().getCompanyCd());
		}

		if(null == this.goodsGoodsPriceNewItems){
			//商品検索
			this.goodsSerch(false);
		}

		FacesMessage[] fmArrayAll = FacesMessageUtil.getAllMessages();
		if( null != fmArrayAll && 0 < fmArrayAll.length ) {
			facesMessageHelper.addErrorMessage("Eapp1268");
		}

		this.applyNewPriceFlag = this.hmma02484Logic.isApplyNewPrice(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02484 == null ? 0 : this.page02484;
		this.clkPrevFlg = this.clkPrevFlg02484 == null ? false : this.clkPrevFlg02484;
		this.clkNextFlg = this.clkNextFlg02484 == null ? false : this.clkNextFlg02484;
		this.clkLastFlg = this.clkLastFlg02484 == null ? false : this.clkLastFlg02484;
		this.lastPageNum = this.lastPageNum02484 == null ? 0 : this.lastPageNum02484;

		this.page02484 = null;
		this.clkPrevFlg02484 = null;
		this.clkNextFlg02484 = null;
		this.clkLastFlg02484 = null;
		this.lastPageNum02484 = null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsSerch( final boolean initPageFlg){

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02484Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02484Logic.selectCount(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.goodsGoodsPriceNewItems = this.hmma02484Logic.selectList(this);

	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerch() {

		//データ検索
		this.goodsSerch(true);

		return Hmma02484Page.class;
	}


	/**
	 * 保存ボタン処理
	 */
	public Class<?> doSave() {

		if (this.hmma02484Logic.validate(this) > 0) {
			return null;
		}
		this.hmma02484Logic.savePriceNew(this);

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02484Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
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
		this.pageNum02484 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02484;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02484;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02484 = pageLimit;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		//pdfデータ生成
		this.hmma02484Logic.createPdf(this, this.hansokuUserDto.getHaUserName());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "if(saveAlert())movePage024('02484','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "if(saveAlert())movePage024('02484','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"if(saveAlert())linkSubmit('includeChildBody:hmma02484Form:pageLimit02484Items:" + this.pageLimit02484Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02484Items.get( this.pageLimit02484Index );

		this.pageLimit02484 = formListDto.getValue();

		//再検索
		this.goodsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02484Items.get( this.pageLimit02484Index );

		if( null == this.pageLimit02484 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02484 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 商品のアイコンのクラス指定
	 * @return
	 */
	public String getGoodsSalesKbnIconStyleClass(){
		if(HmConst.GOODS_SALES_KBN_TECH.equals(this.goodsGoodsPriceNew.getSalesKbn())){
			return "icoItemTeq";
		}
		else if(HmConst.GOODS_SALES_KBN_SELL.equals(this.goodsGoodsPriceNew.getSalesKbn())){
			return "icoItemGoods";
		}
		return "";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsGoodsPriceNewRowStyleClass() {
		return (goodsGoodsPriceNewIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getProcessDetailsMoneyDivisionNewRowStyleClass() {
		return (goodsGoodsPriceNewIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCourseTicketsAvailablePriceNewRowStyleClass() {
		return (goodsGoodsPriceNewIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 売上区分タブ「すべて」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabAllStyleClass(){
		if(this.selectSalesKbnTab02484.equals(SALES_KBN_TAB_ALL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「技術」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabTechStyleClass(){
		if(this.selectSalesKbnTab02484.equals(SALES_KBN_TAB_TECH)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnTabSellStyleClass(){
		if(this.selectSalesKbnTab02484.equals(SALES_KBN_TAB_SELL)) return "stay";
		else return "";
	}

	/**
	 * 売上区分タブ「店販」 選択中のクラス指定
	 * @return
	 */
	public String getSalesKbnCourseTicketsStyleClass(){
		if(this.selectSalesKbnTab02484.equals(SALES_KBN_TAB_COURSE_TICKETS)) return "stay";
		else return "";
	}

	/**
	 * 新コースチケット利用額：施術時間
	 *
	 * @return
	 */
	public int getWorkingMinsDsp() {

		return GrDate.TimestampToMinute(this.courseTicketsAvailablePriceNew.getWorkingMins());
	}

	/**
	 * 商品区分が「コースチケット」の場合はture、以外はfalse
	 *
	 * @return
	 */
	public boolean isGoodsCourseTickets() {
		if (HmConst.GOODS_SALES_KBN_TECH.equals(goodsGoodsPriceNew.getSalesKbn())) {
			if (HmConst.GDS_TICKET_KBN_NOT_TICKET.equals(goodsGoodsPriceNew.getTicketKbn())) {
				return false;
			} else if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsGoodsPriceNew.getTicketKbn())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 工程が存在する場合はtrue、以外はfalse
	 *
	 * @return
	 */
	public boolean isGoodsProcess() {
		if (goodsGoodsPriceNew.getProcessDetailsMoneyDivisionNewItems() != null
				&& goodsGoodsPriceNew.getProcessDetailsMoneyDivisionNewItems().size() > 0) {
			return true;
		}
		return false;
	}

	/**
	 * 新コースチケット利用額 onchange
	 * sumAvailablePriceNewを追加
	 * ※sumAvailablePriceNewは新コースチケット利用額合計を新商品金額に設定するスクリプト
	 * @author kakuta
	 *
	 * @return
	 */
	public String getAvailablePriceNewOnchange() {
		return "setMoveAlertFlg();sumAvailablePriceNew(" + goodsGoodsPriceNewIndex + ");";
	}

	/**
	 * 新金額分配率 onchange
	 * sumAvailablePriceNewを追加
	 * ※sumAvailablePriceNewは新金額分配率合計を新商品金額に設定するスクリプト
	 * @author kakuta
	 *
	 * @return
	 */
	public String getMoneyDivisionNewOnchange() {
		return "setMoveAlertFlg();sumMoneyDivisionNew(" + goodsGoodsPriceNewIndex + ");";
	}

	/**
	 * 商品区分ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doSalesKbnNameSort() {

		// データ検索
		this.sortType02484 = true == HmConst.SORT_SALES_KBN_ASC.equals( this.sortType02484 ) ? HmConst.SORT_SALES_KBN_DESC : HmConst.SORT_SALES_KBN_ASC;
		this.goodsSerch( true );

		return Hmma02484Page.class;
	}

	/**
	 * 商品区分ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesKbnNameSortAscStyle(){
		return true == HmConst.SORT_SALES_KBN_ASC.equals( this.sortType02484 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 商品区分ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getSalesKbnNameSortDescStyle(){
		return true == HmConst.SORT_SALES_KBN_DESC.equals( this.sortType02484 ) ? "display:inline;" : "display:none;";
	}
	/**
	 * 金額分配率区分が「円」の場合はtrue、以外はfalse
	 *
	 * @return
	 */
	public boolean isMoneyDivisionKbnPrice() {
		if (HmConst.MONEY_DIVISION_PRICE.equals(this.processDetailsMoneyDivisionNew.getMoneyDivisionKbn())) {
			return true;
		}
		return false;
	}
	public boolean isNullMoneyDivisionOld() {
		if (this.processDetailsMoneyDivisionNew.getMoneyDivisionOld() == null) {
			return true;
		}
		return false;
	}
}

