/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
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
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 日別店舗来店集計表
 * @author m.nishiki
 */
public class Hmma021G0Page extends Hmma021Page {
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
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public List<TenpoRaitenDto> tjItems;

	/**
	 * 店舗実績集計表リスト
	 */
	@PageScope
	public TenpoRaitenDto tjRow;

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
	 * 解約料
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
	 * 店舗CD
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 柔整保険(新患)客数
	 */
	@PageScope
	public Long juseiSinkanKyakusu;

	/**
	 * 柔整保険(再診)客数
	 */
	@PageScope
	public Long juseiSaisinKyakusu;

	/**
	 * 柔整保険(再来)客数
	 */
	@PageScope
	public Long juseiSairaiKyakusu;

	/**
	 * 柔整保険(合計)客数
	 */
	@PageScope
	public Long juseiGoukeiKyakusu;

	/**
	 * 鍼灸院内(新患)客数
	 */
	@PageScope
	public Long sinkyuInnaiSinkanKyakusu;

	/**
	 * 鍼灸院内(再診)客数
	 */
	@PageScope
	public Long sinkyuInnaiSaisinKyakusu;

	/**
	 * 鍼灸院内(再来)客数
	 */
	@PageScope
	public Long sinkyuInnaiSairaiKyakusu;
	/**
	 * 鍼灸院内(合計)客数
	 */
	@PageScope
	public Long sinkyuInnaiGoukeiKyakusu;

	/**
	 * 鍼灸訪問(新患)客数
	 */
	@PageScope
	public Long sinkyuHoumonSinkanKyakusu;

	/**
	 * 鍼灸訪問(再診)客数
	 */
	@PageScope
	public Long sinkyuHoumonSaisinKyakusu;

	/**
	 * 鍼灸訪問(再来)客数
	 */
	@PageScope
	public Long sinkyuHoumonSairaiKyakusu;

	/**
	 * 鍼灸訪問(合計)客数
	 */
	@PageScope
	public Long sinkyuHoumonGoukeiKyakusu;


	/**
	 * 交通事故(新患)客数
	 */
	@PageScope
	public Long jikoSinkanKyakusu;

	/**
	 * 交通事故(再診)客数
	 */
	@PageScope
	public Long jikoSaisinKyakusu;

	/**
	 * 交通事故(再来)客数
	 */
	@PageScope
	public Long jikoSairaiKyakusu;

	/**
	 * 交通事故(中止)客数
	 */
	@PageScope
	public Long jikoChuusiKyakusu;

	/**
	 * 交通事故(合計)客数
	 */
	@PageScope
	public Long jikoGoukeiKyakusu;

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
	 * 助成・生保・労災
	 */
	@PageScope
	public List<GoodsGroupDto> goodsGroupDtoItems;
	@PageScope
	public GoodsGroupDto goodsGroupDto;
	@PageScope
	public Integer goodsGroupDtoIndex;

	/**
	 *
	 */
	@PageScope
	public List<GoodsGroupForKeizDto> subsidyEtcItems;
	@PageScope
	public Integer subsidyEtcIndex;
	@PageScope
	public GoodsGroupForKeizDto subsidyEtc;

	@PageScope
	public Long headCount;
	@PageScope
	public String goodsGroupName;
	@PageScope
	public int goodsGroupCount;
	@PageScope
	public String goodsGroupCountColspan;
	@PageScope
	public boolean exitGoodsGroupFlg = false;

	/**
	 * 集計グループ名リスト
	 */
	@PageScope
	public List<RepHmma021g0SummaryGroupDto> groupHeaderItems;

	/**
	 * 集計グループ名リストインデックス
	 */
	@PageScope
	public Integer groupHeaderIndex;

	/**
	 * 集計グループ名
	 */
	@PageScope
	public String groupName;

	/**
	 * 集計グループ詳細名リスト
	 */
	@PageScope
	public List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems;

	/**
	 * 集計グループ詳細名
	 */
	@PageScope
	public String detailKbnName;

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

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021G0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021G0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021G0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021G0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021G0;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021G0;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021G0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021G0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021G0Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma021G0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021G0Logic hmma021G0Logic;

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
//    	this.ecSiteAble = this.hmma021G0Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗実績集計表作成
		this.createJisseki(false);

		// 診療詳細区分設定
		this.hmCommonLogic.setMedicalDetailKbnList(this.hansokuUserDto.getCompanyCd());
		this.medicalDetailKbnLabel1 = this.hmCommonLogic.getMedicalDetailKbn1();
		this.medicalDetailKbnLabel2 = this.hmCommonLogic.getMedicalDetailKbn2();
		this.medicalDetailKbnLabel3 = this.hmCommonLogic.getMedicalDetailKbn3();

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
		if(null == this.pageLimit021G0Items)
			this.pageLimit021G0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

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

		this.selMinDate = this.hmma021G0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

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
		//this.allDataCnt = this.hmma021G0Logic.selectJissekiCnt(this, this.hansokuUserDto);

		if(this.isCustomizeKeiz()){

			// 助成・生保・労災商品グループリスト取得
			this.goodsGroupDtoItems = this.hmma021G0Logic.selectTenpoGroupInSubsidyEtc(this.hansokuUserDto);
			if(0 < goodsGroupDtoItems.size()){
				this.goodsGroupCountColspan = String.valueOf(this.goodsGroupDtoItems.size());
				this.exitGoodsGroupFlg = true;
			}

		}else{

			//集計グループ名の取得
			this.groupHeaderItems = this.hmma021G0Logic.selectGroupHeader(this.hansokuUserDto.getCompanyCd());

			//集計グループ詳細名の取得
			this.groupHeaderDetailItems = this.hmma021G0Logic.selectGroupHeaderDetail(this.hansokuUserDto.getCompanyCd());

		}

		// ページ遷移情報を設定
		//this.setPageMoveInfo(initPageFlg);

		//日別店舗実績取得
		//this.tjItems = this.hmma021G0Logic.selectJisseki(this, this.hansokuUserDto, false);
		this.tjItems = this.hmma021G0Logic.selectJisseki(this, this.hansokuUserDto, true);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021G0 == null ? 0 : this.page021G0;
		this.clkPrevFlg = this.clkPrevFlg021G0 == null ? false : this.clkPrevFlg021G0;
		this.clkNextFlg = this.clkNextFlg021G0 == null ? false : this.clkNextFlg021G0;
		this.clkLastFlg = this.clkLastFlg021G0 == null ? false : this.clkLastFlg021G0;
		this.lastPageNum = this.lastPageNum021G0 == null ? 0 : this.lastPageNum021G0;

		this.page021G0 = null;
		this.clkPrevFlg021G0 = null;
		this.clkNextFlg021G0 = null;
		this.clkLastFlg021G0 = null;
		this.lastPageNum021G0 = null;
	}

	/**
	 * CSVエクスポート TODO
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		List<TenpoRaitenDto> tjItem = this.hmma021G0Logic.selectJisseki(this, this.hansokuUserDto, true);
		this.exportTenpoRaitenCSV(this.tmpFolder,tjItem, this.ecSiteAble);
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

		this.schTenpoGroup = this.tjItems.get(this.tjIndex).getThTenpoGroupNo().toString();

		this.year = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"yyyy"));

		this.month = Integer.valueOf(GrDate.dateToStr(this.kijyunDate,"MM"));

		return Hmma02181Page.class;
	}

	/**
	 * 月別店舗来店集計表画面遷移
	 * @return
	 */
	public Class<?> doHmma021G1() {
		return Hmma021G1Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * 集計グループ名のcolspan
	 * @return
	 */
	public String getGroupHeaderTdColspan() {

		return this.groupHeaderItems.get(this.groupHeaderIndex).getColSpan().toString();
	}

	/**
	 * 集計グループ毎の区切り線
	 * @return
	 */
	public String getSubsidyEtcTdStyleClass(){
		if(this.groupHeaderDetailItems.size() < (this.subsidyEtcIndex + 1) + 1){
			return "";
		}else{
			if(!this.groupHeaderDetailItems.get(this.subsidyEtcIndex).getGroupCd().equals(
					this.groupHeaderDetailItems.get(this.subsidyEtcIndex + 1).getGroupCd())){
				return "rightBorder";
			}else{
				return "";
			}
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum021G0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021G0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021G0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021G0 = pageLimit;
	}

    /**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "hmma021G.default.page.limit");
		return integerParam.intValue();
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021G0Form','includeChildBody:hmma021G0Form:tjItems:" + this.tjIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
	public boolean getgroupFlgDisp(){

		//単独店舗表示の場合は表示する
		if(this.groupFlg == false){
			return true;
		}else{
			for(TenpoRaitenDto thDto:this.tjItems){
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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021G0Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021G0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021G0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021G0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021G0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021G0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021G0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021G0Form:pageLimit021G0Items:" + this.pageLimit021G0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit021G0Items.get( this.pageLimit021G0Index );

		this.pageLimit021G0 = formListDto.getValue();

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
			this.pageLimit021G0Items.get( this.pageLimit021G0Index );

		if( null == this.pageLimit021G0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021G0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * CSVエクスポート
	 * @author m.nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected void exportTenpoRaitenCSV(String tmpFolder, List<TenpoRaitenDto> tjItem, boolean ecSiteAble) throws IOException {


		if (tjItem == null || tjItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tjItem, ecSiteAble);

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
	 * @author t.yasojima
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tjItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder,  List<TenpoRaitenDto> tjItem, boolean ecSiteAble) throws IOException {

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
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		ttmpLine.add(GrDate.timestampToStr(tjItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		if(this.isCustomizeKeiz()){
			ttmpLine.add("柔整保険(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add("柔整保険(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add("柔整保険(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add("柔整保険(合計)");
			ttmpLine.add("鍼灸院内(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add("鍼灸院内(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add("鍼灸院内(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add("鍼灸院内(合計)");
			ttmpLine.add("鍼灸訪問(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add("鍼灸訪問(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add("鍼灸訪問(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add("鍼灸訪問(合計)");
			ttmpLine.add("交通事故(" + this.medicalDetailKbnLabel1 + ")");
			ttmpLine.add("交通事故(" + this.medicalDetailKbnLabel2 + ")");
			ttmpLine.add("交通事故(" + this.medicalDetailKbnLabel3 + ")");
			ttmpLine.add("交通事故(中止)");
			ttmpLine.add("交通事故(合計)");
			// 助成・生保・労災
			for(GoodsGroupDto gg : goodsGroupDtoItems){
				ttmpLine.add(gg.getGoodsGroupName());
			}
		}else{
			for(RepHmma021g0SummaryGroupDto subItems : this.groupHeaderDetailItems){
				ttmpLine.add(String.format("%s(%s)", subItems.getGroupName(), subItems.getDetailKbnName()));
			}
		}
		ttmpLine.add("総来店数");

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( TenpoRaitenDto dto : tjItem ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			if(this.isCustomizeKeiz()){
				// 柔整保険(新患)
				tmpLine.add(String.valueOf(dto.getJuseiSinkanKyakusu()));
				// 柔整保険(再診)
				tmpLine.add(String.valueOf(dto.getJuseiSaisinKyakusu()));
				// 柔整保険(再来)
				tmpLine.add(String.valueOf(dto.getJuseiSairaiKyakusu()));
				// 柔整保険(合計)
				tmpLine.add(String.valueOf(dto.getJuseiGoukeiKyakusu()));

				// 鍼灸院内(新患)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSinkanKyakusu()));
				// 鍼灸院内(再診)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSaisinKyakusu()));
				// 鍼灸院内(再来)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiSairaiKyakusu()));
				// 鍼灸院内(合計)
				tmpLine.add(String.valueOf(dto.getSinkyuInnaiGoukeiKyakusu()));

				// 鍼灸訪問(新患)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSinkanKyakusu()));
				// 鍼灸訪問(再診)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSaisinKyakusu()));
				// 鍼灸訪問(再来)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonSairaiKyakusu()));
				// 鍼灸訪問(合計)
				tmpLine.add(String.valueOf(dto.getSinkyuHoumonGoukeiKyakusu()));

				// 交通事故(新患)
				tmpLine.add(String.valueOf(dto.getJikoSinkanKyakusu()));
				// 交通事故(再診)
				tmpLine.add(String.valueOf(dto.getJikoSaisinKyakusu()));
				// 交通事故(再来)
				tmpLine.add(String.valueOf(dto.getJikoSairaiKyakusu()));
				// 交通事故(中止)
				tmpLine.add(String.valueOf(dto.getJikoChuusiKyakusu()));
				// 交通事故(合計)
				tmpLine.add(String.valueOf(dto.getJikoGoukeiKyakusu()));

				// 助成・生保・労災
				for(GoodsGroupForKeizDto gg : dto.getSubsidyEtcItems()){
					tmpLine.add(String.valueOf(gg.getHeadCount()));
				}
			}else{
				for(GoodsGroupForKeizDto subItems : dto.getSubsidyEtcItems()){
					tmpLine.add(String.valueOf(subItems.getHeadCount()));
				}
			}

			// 総来店数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));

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
