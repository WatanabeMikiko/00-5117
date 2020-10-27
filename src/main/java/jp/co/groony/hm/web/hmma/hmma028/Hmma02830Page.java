package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ContractIssueDto;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 概要書面・契約書一覧画面
 * @author shirokawa
 */
public class Hmma02830Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索項目 顧客名
	 */
	@SubapplicationScope
	public String schKyaName;

	/**
	 * 検索項目 会員番号
	 */
	@SubapplicationScope
	public String schKyaPublicKaiinNo;

	/**
	 * 検索項目 担当者
	 */
	@SubapplicationScope
	public String schTantouId;
	/**
	 * 検索項目 担当者一覧
	 */
	@PageScope
	public List<FormListDto> schTantouIdItems;

	/**
	 * 検索項目 予約日（開始）
	 */
	@SubapplicationScope
	public Timestamp schReservationDateStart;
	/**
	 * 検索項目 予約日（終了）
	 */
	@SubapplicationScope
	public Timestamp schReservationDateEnd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 契約書一覧
	 */
	@PageScope
	public List<ContractIssueDto> contractIssueItems;

	/**
	 * 契約書一覧インデックス
	 */
	@PageScope
	public int contractIssueIndex;

	/**
	 * 削除チェックボックスの入力値
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 受信日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp receiveDate;

	/**
	 * 予約開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 担当者名
	 */
	@PageScope
	public String tantouName;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 契約書発行設定フラグ （PDFボタンが押せるかどうかに使う）
	 */
	@PageScope
	public boolean contractIssueFlag;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 契約書一覧のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02830;

	/**
	 * 契約書一覧の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02830;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02830Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02830Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 契約書一覧のページ番号
	 */
	@SubapplicationScope
	public int pageNum02830;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02830;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02830;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02830;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02830;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02830;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02830";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02830Logic hmma02830Logic;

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
		this.initTenpoGroup(false);

		//契約書設定なしの時の対策
		if(!this.isContractSetting()){
			return null;
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02830Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//ソートタイプが設定されていない場合設定
		if(this.sortType02830 == null){
			//デフォルトは受信日時降順
			this.sortType02830 = HmConst.SORT_RECEIVE_DATE_DESC;
		}

		//日付が設定されていない場合設定
		if(this.openDate == null){
			this.openDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR");
		}

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//担当者一覧設定
		this.schTantouIdItems = this.hmma02830Logic.getTantouList(this.getHansokuUserDto().getCompanyCd(), officeCd);

		//予約日が入力されていない場合設定する
		if(this.schReservationDateStart == null || this.schReservationDateEnd == null){
			this.schReservationDateStart = this.openDate;
			this.schReservationDateEnd = this.openDate;
		}

		this.serch(false);

		return null;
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
		if(this.isTenpo()){

			//パラメータ初期化
			this.initParam();

			//店舗グループ名設定
			this.setTenpoGroupName();
		}

		//契約書設定なしの時の対策
		if(!this.isContractSetting()){
			FacesMessageUtil.addErrorMessage("Eapp128a");
		}

		return null;
	}

	/**
	 * 検索ボタン
	 */
	public Class<?> doSerch() {
		//契約書発行データ一覧取得
		this.serch( true );
		return null;
	}

	/**
	 * 削除ボタン
	 * @return
	 */
	public Class<?> doDelete(){

		int cnt = this.hmma02830Logic.deleteContractIssue(this.contractIssueItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02830Items.get( this.pageLimit02830Index );

		this.pageLimit02830 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 契約書発行データ一覧取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02830Logic.selectCntContractIssue(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.schReservationDateStart, this.schReservationDateEnd,
				this.schTantouId, this.schKyaName, this.schKyaPublicKaiinNo);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 契約書発行データ一覧（ページ単位）
		this.contractIssueItems = this.hmma02830Logic.selectContractIssueList(
				this.getHansokuUserDto().getCompanyCd(), officeCd, this.schReservationDateStart, this.schReservationDateEnd,
				this.schTantouId, this.schKyaName, this.schKyaPublicKaiinNo,
				this.sortType02830,
				(this.dispCntFrom-1),
				(this.dispCntTo-this.dispCntFrom+1));

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02830 == null ? 0 : this.page02830;
		this.clkPrevFlg = this.clkPrevFlg02830 == null ? false : this.clkPrevFlg02830;
		this.clkNextFlg = this.clkNextFlg02830 == null ? false : this.clkNextFlg02830;
		this.clkLastFlg = this.clkLastFlg02830 == null ? false : this.clkLastFlg02830;
		this.lastPageNum = this.lastPageNum02830 == null ? 0 : this.lastPageNum02830;

		this.page02830 = null;
		this.clkPrevFlg02830 = null;
		this.clkNextFlg02830 = null;
		this.clkLastFlg02830 = null;
		this.lastPageNum02830 = null;
	}

	/**
	 * 編集ボタン
	 * @return
	 * @throws Exception
	 */
	public Class<?> doHmma02831() throws Exception{

		ContractIssueDto ci = this.contractIssueItems.get(this.contractIssueIndex);

		this.officeCd = ci.getOfficeCd();
		this.termId = ci.getTermId();
		this.reservationCd = ci.getReservationCd();

		return Hmma02831Page.class;

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		//再検索
		this.serch(false);
		return null;
	}

	/**
	 * 店舗変更
	 * @return
	 */
	public Class<?> doTenpoChange(){
		return Hmma02830Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma02800(){
		return Hmma02800Page.class;
	}

	/**
	 * データ受信ソート
	 */
	public Class<?> doReceiveDateSort() {
		this.sortType02830 = HmConst.SORT_RECEIVE_DATE_ASC.equals(this.sortType02830) ? HmConst.SORT_RECEIVE_DATE_DESC : HmConst.SORT_RECEIVE_DATE_ASC;
		this.serch(true);
		return null;
	}
	/**
	 * 予約日時（開始）ソート
	 */
	public Class<?> doReservationStartTimeSort() {
		this.sortType02830 = HmConst.SORT_RESERVATION_START_TIME_ASC.equals(this.sortType02830) ? HmConst.SORT_RESERVATION_START_TIME_DESC : HmConst.SORT_RESERVATION_START_TIME_ASC;
		this.serch(true);
		return null;
	}
	/**
	 * 主担当ソート
	 */
	public Class<?> doTantouNameSort() {
		this.sortType02830 = HmConst.SORT_HA_USERNAME_ASC.equals(this.sortType02830) ? HmConst.SORT_HA_USERNAME_DESC : HmConst.SORT_HA_USERNAME_ASC;
		this.serch(true);
		return null;
	}
	/**
	 * 会員番号ソート
	 */
	public Class<?> doKyaPublicKaiinNoSort() {
		this.sortType02830 = HmConst.SORT_KYA_KAIIN_NO_ASC.equals(this.sortType02830) ? HmConst.SORT_KYA_KAIIN_NO_DESC : HmConst.SORT_KYA_KAIIN_NO_ASC;
		this.serch(true);
		return null;
	}
	/**
	 * 顧客名ソート
	 */
	public Class<?> doKyaNameSort() {
		this.sortType02830 = HmConst.SORT_KYANAME_ASC.equals(this.sortType02830) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.serch(true);
		return null;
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
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean isTenpoGroup(){
		return !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn);
	}

	/**
	 * 選択店舗の契約書設定があるか？
	 * @return
	 */
	public boolean isContractSetting(){
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		ContractSettingDto cs = this.hmma02830Logic.getContractSetting(this.getHansokuUserDto().getCompanyCd(), officeCd);
		if(cs == null){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum02830 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum02830;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02830;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02830 = pageLimit;
	}

	/**
	 * 契約書編集の権限フラグ
	 */
	public boolean isHmma02831AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma028_hmma02831", "hmma_hmma028_hmma02831");
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 編集ボタンのオンクリック
	 * @return
	 */
	public String getDoHmma02831LinkOnclick(){
		return "linkSubmit('includeChildBody:hmma02830Form:contractIssueItems:" + Integer.valueOf(this.contractIssueIndex).toString() + ":doHmma02831');";
	}

	/**
	 * 顧客リンクのリンク先
	 * @return
	 */
	public String getKokyakuLinkHref(){
		if(this.kokyakuCd != null){
			return "../hmma017/hmma01703.html?kokyakuCd=" + this.kokyakuCd.toString();
		}else{
			return null;
		}
	}

	/**
	 * 概要書面PDFのリンクのリンク先
	 * @return
	 * @throws IOException
	 */
	public String getOutlinePdfLinkHref() throws IOException{
		if(this.contractIssueFlag){
			return "./hmma02832.html?officeCd=" + this.officeCd.toString() + "&termId=" + this.termId + "&reservationCd=" + this.reservationCd.toString() + "&pdfKbn=" + Hmma02832Page.PDF_KBN_OUTLINE + "&newwindow=true";
		}else{
			return null;
		}

	}

	/**
	 * 契約書PDFのリンクのリンク先
	 * @return
	 * @throws IOException
	 */
	public String getClausePdfLinkHref() throws IOException{
		if(this.contractIssueFlag){
			return "./hmma02832.html?officeCd=" + this.officeCd.toString() + "&termId=" + this.termId + "&reservationCd=" + this.reservationCd.toString() + "&pdfKbn=" + Hmma02832Page.PDF_KBN_CLAUSE + "&newwindow=true";
		}else{
			return null;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getContractIssuerowStyleClass() {
		return (this.contractIssueIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage02830('02830','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage02830('02830','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02830Items.get( this.pageLimit02830Index );

		if( null == this.pageLimit02830 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02830 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02830Form:pageLimit02830Items:" + this.pageLimit02830Index + ":doSelectPageLimit');";
	}

	/**
	 * データ受信ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getReceiveDateAscStyle(){
		return HmConst.SORT_RECEIVE_DATE_ASC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * データ受信ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getReceiveDateDescStyle(){
		return HmConst.SORT_RECEIVE_DATE_DESC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 予約日時（開始）ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getReservationStartTimeAscStyle(){
		return HmConst.SORT_RESERVATION_START_TIME_ASC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 予約日時（開始）ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getReservationStartTimeDescStyle(){
		return HmConst.SORT_RESERVATION_START_TIME_DESC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 主担当ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTantouNameAscStyle(){
		return HmConst.SORT_HA_USERNAME_ASC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 主担当ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTantouNameDescStyle(){
		return HmConst.SORT_HA_USERNAME_DESC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 会員番号ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaPublicKaiinNoAscStyle(){
		return HmConst.SORT_KYA_KAIIN_NO_ASC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 会員番号ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaPublicKaiinNoDescStyle(){
		return HmConst.SORT_KYA_KAIIN_NO_DESC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameAscStyle(){
		return HmConst.SORT_KYANAME_ASC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}
	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameDescStyle(){
		return HmConst.SORT_KYANAME_DESC.equals(this.sortType02830) ? "display:inline;" : "display:none;";
	}

}
