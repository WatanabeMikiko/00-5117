/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 月別店舗売上推計表
 * @author nishiki
 */
public class Hmma021H1Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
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

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗売上推計表リスト
	 */
	@SubapplicationScope
	public List<TenpoSuikeiDto> tsItems;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public TenpoSuikeiDto tsRow;

	/**
	 * 売上推計リストインデックス
	 */
	@PageScope
	public Integer tsIndex;

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> ggItems;

	/**
	 * 商品グループインデックス
	 */
	@PageScope
	public Integer ggIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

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
	 * 営業日数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long operatingDays;

	/**
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSuikeiTotal;

	/**
	 * 売上推計平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSuikeiTotalAve;

	/**
	 * 仮売上客単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSuikeiTanka;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long cumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long averageSalesProceeds;

	/**
	 * 総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;

	/**
	 * 来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCountAve;

	/**
	 * 店販売上(社販込み）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanUriage;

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

//	/**
//	 * 社販売上
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0;▲#,##0")
//	public Long syahanUriage;

	/**
	 * 店舗CD
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 売上実績開始日
	 */
	@PageScope
	public Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	@PageScope
	public Timestamp uriageEndDate;

	/**
	 * 商品グループ
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public GoodsGroupDto goodsGroupDto;
	@PageScope
	public Integer goodsGroupDtoIndex;

	/**
	 *  商品グループ推計データ
	 */
	@PageScope
	public List<GoodsGroupForKeizDto> groupSuikeiUriageItems;

	@PageScope
	public GoodsGroupForKeizDto groupSuikeiUriage;

	@PageScope
	public Integer groupSuikeiUriageIndex;

	/**
	 * グループ毎推計売上げ
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long suikeiUriage;


	@PageScope
	public Long headCount;
	@PageScope
	public int goodsGroupCount;
	@PageScope
	public String goodsGroupCountColspan;
	@PageScope
	public boolean exitGoodsGroupFlg = false;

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

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/**
	 * 合計行フラグ
	 */
	@PageScope
	public boolean totalLineFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021H1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021H1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021H1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021H1;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021H1;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021H1;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021H1;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021H1Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021H1Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma021H1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021H1Logic hmma021H1Logic;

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

		//年リスト取得
		this.yearItems = this.hmma021H1Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

//    	//ECサイトの契約有無
//    	this.ecSiteAble = this.hmma021H1Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗グループセット
		this.initTenpoGroup(true);

		//店舗売上推計表作成
		this.createJisseki(false);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender()throws ParseException, IOException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021H1Items)
			this.pageLimit021H1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 店舗売上推計表作成
	 * @throws IOException
	 */
	public void createJisseki(final boolean initPageFlg)throws ParseException, IOException{

		// ページ遷移操作情報セット
		//this.settingPageNumInfo();

		//バッチで作成されたCSVからデータを読み込む
		if (this.isHmma02104CSV()) {

    		// 商品グループリスト取得
    		this.ggItems = this.hmma021H1Logic.getGoodsGroupByCsv(this.getBatchCsvFilePath());

    		// 月別店舗実績取得
    		this.tsItems = this.hmma021H1Logic.readCSVFile(this.hansokuUserDto.getCompanyCd(), this.getBatchCsvFilePath(), this.ggItems, this.schTenpoGroup, this.year, this.month);

		} else {

    		// 全件数取得
    		this.allDataCnt = this.hmma021H1Logic.selectTenpoCnt(this, this.hansokuUserDto);

    		// ページ遷移情報を設定
    		//this.setPageMoveInfo(initPageFlg);

    		// 商品グループリスト取得
    		this.ggItems = this.hmma021H1Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));

    		//　物販を途中に挟む
    		GoodsGroupDto dtoTenpan = new GoodsGroupDto();
    		dtoTenpan.setGoodsGroupName("物販合計");
    		dtoTenpan.setDspOrder(-1);
    		dtoTenpan.setGoodsGroup("");
    		if(this.isCustomizeNotKeizAndJyusei()){
    			this.ggItems.add(dtoTenpan);
    		}else{
    			this.ggItems.add(18, dtoTenpan);
    		}

    		// 月別店舗実績取得
    		//this.tsItems = this.hmma021H1Logic.selectJisseki(this, this.hansokuUserDto, false);
    		this.tsItems = this.hmma021H1Logic.selectJisseki(this, this.hansokuUserDto, true);
		}
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath() throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		//所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator + "Hmma021H1STask";
		String filename = dir + File.separator + "expdata_" + String.format("%1$04d", this.year) + String.format("%1$02d", this.month) + ".csv";

		return filename;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021H1 == null ? 0 : this.page021H1;
		this.clkPrevFlg = this.clkPrevFlg021H1 == null ? false : this.clkPrevFlg021H1;
		this.clkNextFlg = this.clkNextFlg021H1 == null ? false : this.clkNextFlg021H1;
		this.clkLastFlg = this.clkLastFlg021H1 == null ? false : this.clkLastFlg021H1;
		this.lastPageNum = this.lastPageNum021H1 == null ? 0 : this.lastPageNum021H1;

		this.page021H1 = null;
		this.clkPrevFlg021H1 = null;
		this.clkNextFlg021H1 = null;
		this.clkLastFlg021H1 = null;
		this.lastPageNum021H1 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException, ParseException {

		List<TenpoSuikeiDto> tsItem = null;

		//バッチで作成されたCSVをダウンロード
		if (this.isHmma02104CSV()) {

    		tsItem = this.hmma021H1Logic.readCSVFile(this.hansokuUserDto.getCompanyCd(), this.getBatchCsvFilePath(), this.ggItems, this.schTenpoGroup, this.year, this.month);
		} else {

        	tsItem = this.hmma021H1Logic.selectJisseki(this, this.hansokuUserDto, true);
		}

    	this.exportTenpoSuikeiCSV(this.tmpFolder,tsItem);
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doCreate()throws ParseException, IOException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗来店集計表作成
		this.createJisseki(true);

		return null;

	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){

		this.schTenpoGroup = this.tsItems.get(this.tsIndex).getThTenpoGroupNo().toString();

		return Hmma02180Page.class;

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
		this.pageNum021H1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021H1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021H1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021H1 = pageLimit;
	}

	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "hmma021H.default.page.limit");
		return integerParam.intValue();
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021H1Form','includeChildBody:hmma021H1Form:tsItems:" + this.tsIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
	public boolean getgroupFlgDisp(){

		//単独店舗表示の場合は表示する
		if(this.groupFlg == false){
			return true;
		}else{
			for(TenpoSuikeiDto thDto:this.tsItems){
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
		return Hmma021H1Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021H1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021H1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021H1','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021H1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021H1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021H1','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021H1Form:pageLimit021H1Items:" + this.pageLimit021H1Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021H1Items.get( this.pageLimit021H1Index );

		this.pageLimit021H1 = formListDto.getValue();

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
			this.pageLimit021H1Items.get( this.pageLimit021H1Index );

		if( null == this.pageLimit021H1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021H1 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
	public String gettsRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tsIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021H1Form'," + this.label + ",12)";
	}

	/**
	 * CSVエクスポート
	 * @author m.nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected void exportTenpoSuikeiCSV(String tmpFolder, List<TenpoSuikeiDto> tsItem) throws IOException {


		if (tsItem == null || tsItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tsItem);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder,  List<TenpoSuikeiDto> tsItem) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計開始日");
		ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_RANKINGNO);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_TENPO_GROUP_NAME);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_OPERATING_DAYS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_AVERAGE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TOTAL);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TANKA);
		ttmpLine.add(HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT_AVE);

		// 商品グループ毎 売上推計
		for(GoodsGroupDto gg : ggItems){
			ttmpLine.add(gg.getGoodsGroupName());
		}
		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		for(TenpoSuikeiDto ts : tsItem) {
			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			List<String> tmpLine = new ArrayList<String>();	//1行

			// 順位
			if(null == ts.getRankingNo() ) {
				tmpLine.add("");
			} else {
				tmpLine.add(String.valueOf(ts.getRankingNo()));
			}
			// 院名
			tmpLine.add(String.valueOf(ts.getThTenpoGroupName()));
			// 営業日数
			tmpLine.add(String.valueOf(ts.getOperatingDays()));
			// 累計窓口金額
			tmpLine.add(String.valueOf(ts.getCumulativeSalesProceeds()));
			// 累計窓口平均
			tmpLine.add(String.valueOf(ts.getAverageSalesProceeds()));
			// 売上合計
			tmpLine.add(String.valueOf(ts.getThSuikeiTotal()));
			// 来院数
			tmpLine.add(String.valueOf(ts.getThHeadCount()));
			// 仮売上客単価
			tmpLine.add(String.valueOf(ts.getThSuikeiTanka()));
			// 来院数Av
			tmpLine.add(String.valueOf(ts.getThHeadCountAve()));

			// 商品グループ毎 売上推計
			for( GoodsGroupForKeizDto gg : ts.getGroupSuikeiUriageItems() ) {
				tmpLine.add(String.valueOf(gg.getSuikeiUriage()));
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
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

//		Date workDate = GrDate.changeDate(this.year, this.month, 1);
//		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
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
}
