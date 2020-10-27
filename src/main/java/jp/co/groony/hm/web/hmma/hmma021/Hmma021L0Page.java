/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 売上管理－担当別売上集計表－日別[モック用]ページ
 * @author kakuta
 */
public class Hmma021L0Page extends Hmma021Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 検索条件										*/
/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 検索条件項目（販促ユーザーグループリスト）
	 */
	@PageScope
	public List<FormListDto> schHaUserGrpCdItems;

	/**
	 * 一覧絞込みキー（販促ユーザーグループ）
	 */
	@SubapplicationScope
	public String schHaUserGrpCd;

	/**
	 * 対応可能人数0のスタッフは非表示
	 */
	@SubapplicationScope
	public Boolean capacity0NonDisplayFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象開始日の曜日
	 */
	@PageScope
	public String outputWeekDspStart;

	/**
	 * 出力対象終了日
	 */
	@PageScope
	public Date outputDateEnd;

	/**
	 * 出力対象終了日の曜日
	 */
	@PageScope
	public String outputWeekDspEnd;

//	/**
//	 * 基準日曜日
//	 */
//	@PageScope
//	public String kijyunWeekDsp;

	/**
	 * 時間帯
	 */
	@PageScope
	@TimestampConverter(pattern="H")
	public Timestamp srtTimely;

	/**
	 * 担当別売上実績集計表リスト
	 */
	@PageScope
	public List<SalesResultsTantouHikakuDto> srthItems;

	/**
	 * 担当別売上実績比較表リストインデックス
	 */
	@PageScope
	public Integer srthIndex;

	/**
	 * 担当コード
	 */
	@PageScope
	public String srthHaUserId;

	/**
	 * 担当名
	 */
	@PageScope
	public String srthHaUserName;

	/**
	 * 担当名
	 */
	@PageScope
	public String srthHaUserCutNameDsp;

	/**
	 * 販促ユーザグループ名
	 */
	@SubapplicationScope
	public String schHaUserGrpName;

	/**
	 * 営業店舗数
	 */
	@PageScope
	public Integer openTenpoCnt;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer tenpoCnt;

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
	 * 技術売上(チケット込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long gijutsuUriage;
	/**
	 * 店販売上(社販込み)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long tenpanUriage;
	/**
	 * 総売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thSalTotal;

	/**
	 * 主担当者数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer mainTantouCount;

	/**
	 * 指名客数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer nominateCount;

	/**
	 * 客単価
	 */
	@PageScope
	public String thSalTotalPerHeadCntDisp;

	/**
	 * 店舗名表示用
	 */
	@PageScope
	public String tenpoGroupNameDisp;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
	 * 担当者名カットサイズ
	 */
	@PageScope
	public Integer cutHaUserNameSize;

	/**
	 * 表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

	/**
	 * 担当別売上実績テーブル表示フラグ
	 */
	@PageScope
	public boolean salesResultsTantouTableDispFlg;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021L0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021L0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021L0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021L0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021L0;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021L0;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021L0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021L0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021L0Index;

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
	private static final String PAGE_ID = "hmma_hmma021_hmma021L0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021L0Logic hmma021L0Logic;

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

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

		//対応可能人数0のスタッフは非表示
		if (this.capacity0NonDisplayFlg == null) {
			this.capacity0NonDisplayFlg = true;
		}

		//店舗グループセット
		this.initTenpoGroup(true);

		//販促ユーザグループリストを取得
		this.schHaUserGrpCdItems = this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		//無所属の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_MUSYOZOKU_LABEL,HmConst.TANGROUP_MUSYOZOKU_VALUE));
		//過去の販促ユーザーグループを追加
		this.schHaUserGrpCdItems.add(new FormListDto(HmConst.TANGROUP_OB_LABEL,HmConst.TANGROUP_OB_VALUE));

		//販促ユーザー名カットサイズセット
		this.cutHaUserNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma021L0.huName.cutsize");

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021L0Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021L0Items)
			this.pageLimit021L0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		if(null == this.analyzeSta || null == this.analyzeEnd) {
			Timestamp defaultDate = this.isCustomizeDefaultToday() ? GrDate.getSysTimestamp() : GrDate.addDate(GrDate.getSysTimestamp(), -1);
			this.analyzeSta = GrDate.rdownTimestamp(defaultDate, "HOUR");
			this.analyzeEnd = GrDate.rdownTimestamp(defaultDate, "HOUR");
		}

		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();

		} else {

			//売上実績集計表作成
			this.createHikaku(false);
		}

		this.listSelected = false;


		return null;
	}

	/**
	 * 売上実績集計表作成
	 * @throws ParseException
	 */
	public void createHikaku(final boolean initPageFlg) throws ParseException{

		// 出力対象開始日
		this.outputDateStart = GrDate.timestampToDate( this.analyzeSta );
		// 出力対象開始日の曜日
		this.outputWeekDspStart = GrDate.getDayOfWeek( this.outputDateStart );
		// 出力対象終了日
		this.outputDateEnd = GrDate.timestampToDate( this.analyzeEnd );
		// 出力対象終了日の曜日
		this.outputWeekDspEnd = GrDate.getDayOfWeek( this.outputDateEnd );

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma021L0Logic.selectDailyHikakuCnt(
				this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta,
				this.analyzeEnd,
				this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//売上実績集計表取得
		this.srthItems = this.hmma021L0Logic.selectDailyHikaku(
				this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta,
				this.analyzeEnd,
				this.cutHaUserNameSize,
				this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg,
				this.getHansokuUserDto().getHaUserId(),
				this.dispCntFrom,
				this.dispCntTo
				, this.dispZeinuki);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021L0 == null ? 0 : this.page021L0;
		this.clkPrevFlg = this.clkPrevFlg021L0 == null ? false : this.clkPrevFlg021L0;
		this.clkNextFlg = this.clkNextFlg021L0 == null ? false : this.clkNextFlg021L0;
		this.clkLastFlg = this.clkLastFlg021L0 == null ? false : this.clkLastFlg021L0;
		this.lastPageNum = this.lastPageNum021L0 == null ? 0 : this.lastPageNum021L0;

		this.page021L0 = null;
		this.clkPrevFlg021L0 = null;
		this.clkNextFlg021L0 = null;
		this.clkLastFlg021L0 = null;
		this.lastPageNum021L0 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		//全件取得
		List<SalesResultsTantouHikakuDto> exList = this.hmma021L0Logic.selectDailyHikaku(
				this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup),
				this.analyzeSta,
				this.analyzeEnd,
				this.cutHaUserNameSize,
				this.schHaUserGrpCd,
				this.capacity0NonDisplayFlg,
				this.getHansokuUserDto().getHaUserId(),
				null,
				null
				, this.dispZeinuki);

		this.exportTantouSalesCSVMock(
				this.tmpFolder,
				exList,
				false);
	}

	/**
	 * 店舗数・営業店舗数設定
	 */
	public void setTenpoCnt(){
		this.tenpoCnt = this.hmma021L0Logic.selectTenpoCnt(Integer.valueOf(this.schTenpoGroup));
		this.openTenpoCnt = this.tenpoCnt - this.hmma021L0Logic.selectHolidayTenpoCnt(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate));
		return;
	}

	/**
	 * 表作成（店舗変更時）
	 * @return
	 * @throws ParseException
	 */
	private void doCreate() throws ParseException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//売上実績集計表作成
		this.createHikaku(true);

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	/**
	 * フラグにより対応可能人数0のスタッフは非表示
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doCapacity0NonDisplay() throws ParseException{

		//売上実績集計表作成
		this.createHikaku(true);

		//店舗数・営業店舗数設定
		this.setTenpoCnt();

		return null;
	}

	/**
	 * 売上実績担当別－月別 画面遷移
	 * @return
	 */
	public Class<?> doHmma021L1(){
		//売上実績担当別－月別 画面に遷移
		return Hmma021L1Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum021L0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum021L0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit021L0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021L0 = pageLimit;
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

//	/**
//	 * 担当者名タイトル設定
//	 * @return
//	 */
//	public String getsrthHaUserCutNameDspPTitle(){
//		return this.srthItems.get(this.srthIndex).getSrthHaUserName();
//	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrthRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.srthIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
		return Hmma021L0Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021L0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021L0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021L0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021L0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021L0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021L0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021L0Form:pageLimit021L0Items:" + this.pageLimit021L0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021L0Items.get( this.pageLimit021L0Index );

		this.pageLimit021L0 = formListDto.getValue();

		//再検索
		this.createHikaku(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021L0Items.get( this.pageLimit021L0Index );

		if( null == this.pageLimit021L0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021L0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * タブ列結合数
	 * @return
	 */
	public String getChangeTabColspan() {
		if(getTenpoGroup()) return "5";
		return "4";
	}

	/**
	 * 開始日と終了日が同じ場合はtrue、それ以外はfalse
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isEqualsOutputDate() {

		if (this.outputDateStart == null || this.outputDateEnd == null) return false;

		if (this.outputDateStart.equals(this.outputDateEnd)) {
			return true;
		}
		return false;
	}
}
