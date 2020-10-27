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
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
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
 * 日別店舗売上推計表
 * @author nishiki
 */
public class Hmma021H0Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;

	/**
	 * 店舗売上推計表リスト
	 */
	@PageScope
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
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSuikeiTotal;

	/**
	 * 総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thHeadCount;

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
	 * 分rr品ン売上(社販込み）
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
	 * 店販売上(社販抜き）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanSyahannukiUriage;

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
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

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
	public Integer page021H0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021H0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021H0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021H0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021H0;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021H0;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021H0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021H0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021H0Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma021H0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021H0Logic hmma021H0Logic;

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

		//店舗グループセット
		this.initTenpoGroup(true);


		//日付が設定されていない場合設定
		if(this.kijyunDate == null){
			this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
		}

//    	//ECサイトの契約有無
//    	this.ecSiteAble = this.hmma021H0Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗売上推計表作成
		this.createJisseki(false);

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021H0Items)
			this.pageLimit021H0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.calendarSelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.calendarSelected = false;
		this.listSelected = false;

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021H0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		//曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		return null;
	}

	/**
	 * 店舗来店集計表作成
	 */
	public void createJisseki(final boolean initPageFlg){

		// ページ遷移操作情報セット
		//this.settingPageNumInfo();

		// 全件数取得
		//this.allDataCnt = this.hmma021H0Logic.selectTenpoCnt(this, this.hansokuUserDto);


//		this.goodsGroupDtoItems = this.goodsGroupDao.selectByCoNo(this.hansokuUserDto.getCompanyCd());

		// ページ遷移情報を設定
		//this.setPageMoveInfo(initPageFlg);

		this.ggItems = this.hmma021H0Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup));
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
		// 日別店舗実績取得
		this.tsItems = this.hmma021H0Logic.selectJisseki(this, this.hansokuUserDto, true);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021H0 == null ? 0 : this.page021H0;
		this.clkPrevFlg = this.clkPrevFlg021H0 == null ? false : this.clkPrevFlg021H0;
		this.clkNextFlg = this.clkNextFlg021H0 == null ? false : this.clkNextFlg021H0;
		this.clkLastFlg = this.clkLastFlg021H0 == null ? false : this.clkLastFlg021H0;
		this.lastPageNum = this.lastPageNum021H0 == null ? 0 : this.lastPageNum021H0;

		this.page021H0 = null;
		this.clkPrevFlg021H0 = null;
		this.clkNextFlg021H0 = null;
		this.clkLastFlg021H0 = null;
		this.lastPageNum021H0 = null;
	}

	/**
	 * CSVエクスポート TODO
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		List<TenpoSuikeiDto> tsItem = this.hmma021H0Logic.selectJisseki(this, this.hansokuUserDto, true);
		this.exportTenpoSuikeiCSV(this.tmpFolder,tsItem, this.ecSiteAble);
	}

	/**
	 * 表作成ボタン（非表示、日付変更時押される）
	 * @return
	 */
	public Class<?> doCreate(){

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
	@TakeOver(type=TakeOverType.INCLUDE,properties="year,month,schTenpoGroup,kijyunDate")
	public Class<?> doSelectTenpoGroup() {
		// 店舗実績集計表作成
		this.createJisseki(true);

		this.schTenpoGroup = this.tsItems.get(this.tsIndex).getThTenpoGroupNo().toString();

		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"yyyy"));

		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"MM"));

		return Hmma02181Page.class;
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
		this.pageNum021H0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021H0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021H0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021H0 = pageLimit;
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

		return "linkSubmitNewWindow('hmma021H0Form','includeChildBody:hmma021H0Form:tsItems:" + this.tsIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示 切替表示可否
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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021H0Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021H0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021H0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021H0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021H0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021H0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021H0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021H0Form:pageLimit021H0Items:" + this.pageLimit021H0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit021H0Items.get( this.pageLimit021H0Index );

		this.pageLimit021H0 = formListDto.getValue();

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
			this.pageLimit021H0Items.get( this.pageLimit021H0Index );

		if( null == this.pageLimit021H0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021H0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * CSVエクスポート
	 * @author nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected void exportTenpoSuikeiCSV(String tmpFolder, List<TenpoSuikeiDto> tsItem, boolean ecSiteAble) throws IOException {


		if (tsItem == null || tsItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tsItem, ecSiteAble);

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
	private void createExportFile(String tmpFolder,  List<TenpoSuikeiDto> tsItem, boolean ecSiteAble) throws IOException {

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
		ttmpLine.add("順位");
		ttmpLine.add("院名");
		ttmpLine.add("累計窓口金額");
		ttmpLine.add("仮売上合計");
		ttmpLine.add("来院数");
		ttmpLine.add("仮売上客単価");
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
			// 累計窓口金額
			tmpLine.add(String.valueOf(ts.getCumulativeSalesProceeds()));
			// 総売上
			tmpLine.add(String.valueOf(ts.getThSuikeiTotal()));
			// 総来院数
			tmpLine.add(String.valueOf(ts.getThHeadCount()));
			// 仮売上客単価
			tmpLine.add(String.valueOf(ts.getThSuikeiTanka()));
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

		if(this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0){
			return false;
		}else{
			return true;
		}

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
