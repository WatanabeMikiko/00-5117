/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * お知らせ一覧
 *
 * @author ikemoto
 *
 */
public class Hmma090M6Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * お知らせ 一覧
	 */
	@PageScope
	public List<ReservationOshiraseDto> oshiraseItems;
	@PageScope
	public int oshiraseIndex;

	/**
	 * お知らせID
	 */
	@PageScope
	public Integer reservationOshiraseId;

	/**
	 * 公開日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp roKoukaiDate;

	/**
	 * タイトル
	 */
	@PageScope
	public String roTitle;

	/**
	 * 投稿者（店舗）
	 */
	@PageScope
	public String roToukouOfficeName;

	/**
	 * 投稿者（スタッフ）
	 */
	@PageScope
	public String roToukouUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp timestamp;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit090M6Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090M6Index;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * 検索条件 公開日from
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp schFromKoukaiDate;

	/**
	 * 検索条件 公開日to
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp schToKoukaiDate;

	/**
	 * 検索条件 状況
	 */
	@PageScope
	public List<FormListDto> schStateKbnItems;
	@Required
	@SubapplicationScope
	public String schStateKbn;

	/**
	 * 検索条件 投稿者（店舗）
	 */
	@PageScope
	public List<FormListDto> schToukouOfficeCdItems;
	@SubapplicationScope
	public Integer schToukouOfficeCd;

	/**
	 * 検索条件 投稿者（スタッフ）
	 */
	@PageScope
	public List<FormListDto> schToukouUserIdItems;
	@Required
	@SubapplicationScope
	public String schToukouUserId;

	/**
	 * 検索条件 公開範囲（店舗）
	 */
	@PageScope
	public List<FormListDto> schKoukaiOfficeCdItems;
	@SubapplicationScope
	public Integer schKoukaiOfficeCd;

	/**
	 * 検索条件 公開範囲（顧客）
	 */
	@SubapplicationScope
	public String schKoukaiKyaName;

	/**
	 * 検索条件 カテゴリ
	 */
	@PageScope
	public List<FormListDto> schCategoryCdItems;
	@SubapplicationScope
	public Integer schCategoryCd;

	/**
	 * 検索条件 タイトル
	 */
	@SubapplicationScope
	public String schTitle;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * カテゴリ作成の呼び出し画面
	 */
	@SubapplicationScope
	public String categorySourcePage;

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * ログインユーザ所属店舗コード
	 */
	@PageScope
	public List<Integer> memberOfficeCdItems;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M6;
	/**
	 * 配信メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType090M6;
	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit090M6;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M6;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M6;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M6;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M6;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M6;

	/**
	 * 検索オープンフラグ
	 */
	@SubapplicationScope
	public boolean searchOpenFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M6Logic hmma090M6Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	//テンポラリ配信リストの削除
        this.hmma090M6Logic.delTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//カテゴリが無ければ、デフォルトカテゴリを登録
		this.hmma090M6Logic.defo_insert_category(this.getHansokuUserDto().getCompanyCd());

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090M6Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType090M6)){
			this.sortType090M6 = HmConst.SORT_COMPANY_TIMESTAMP_DESC;
		}

    	//検索条件 状況
    	this.schStateKbnItems = new ArrayList<FormListDto>();
		this.schStateKbnItems.add(new FormListDto("すべて", "0"));
		this.schStateKbnItems.add(new FormListDto("公開予定", "1"));
		this.schStateKbnItems.add(new FormListDto("公開済", "2"));
		this.schStateKbnItems.add(new FormListDto("非公開", "3"));

		//所属店舗リスト
		List<OfficeDto> officeDtoList = this.hmma090M6Logic.getOfficeDtoList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		if (officeDtoList != null) {

    		//投稿店舗リスト
    		this.schToukouOfficeCdItems = new ArrayList<FormListDto>();
    		//公開店舗リスト
    		this.schKoukaiOfficeCdItems = new ArrayList<FormListDto>();
    		//所属店舗
    		this.memberOfficeCdItems = new ArrayList<Integer>();

			for (OfficeDto officeDto : officeDtoList) {
				this.schToukouOfficeCdItems.add(new FormListDto(officeDto.getOfName(),officeDto.getOfficeCd().toString()));
				this.schKoukaiOfficeCdItems.add(new FormListDto(officeDto.getOfName(),officeDto.getOfficeCd().toString()));
				this.memberOfficeCdItems.add(officeDto.getOfficeCd());
			}
		}

    	//投稿スタッフリスト
		if (this.schToukouUserIdItems == null) {
    		this.schToukouUserIdItems = new ArrayList<FormListDto>();
    		this.schToukouUserIdItems.add(new FormListDto("店舗を選択してください", "0"));
		}

		//カテゴリリストの取得
		this.schCategoryCdItems = this.hmma090M6Logic.getCategoryMstDtoList(this.hansokuUserDto.getCompanyCd());

		this.smgSerch(false);

    	//LM設定の権限
    	this.hmma090M6Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M6Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "10");

		return null;
	}


	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 投稿店舗に所属するスタッフのリスト
	 *
	 * @return
	 */
	public Class<?> doRoToukouUserIdList() {

		this.schToukouUserIdItems.clear();
		if (this.schToukouOfficeCd != null) {
            this.schToukouUserIdItems = this.hmma090M6Logic.getHansokuUserDtoList(this.hansokuUserDto.getCompanyCd(), this.schToukouOfficeCd);
		} else {
    		this.schToukouUserIdItems.add(new FormListDto("店舗を選択してください", "0"));
		}
		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smgSerch(true);

		return null;
	}

	/**
	 * お知らせ新規作成
	 * @return
	 */
	public Class<?> doHmma090M7() {

		return Hmma090M7Page.class;
	}

	/**
	 * カテゴリ新規作成
	 * @return
	 */
	public Class<?> doHmma090M11() {

		this.categorySourcePage = "Hmma090M6";
		return Hmma090M11Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doFinishHmma090M4() {

		return Hmma090M4Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090M6Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){


	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M6 == null ? 0 : this.page090M6;
		this.clkPrevFlg = this.clkPrevFlg090M6 == null ? false : this.clkPrevFlg090M6;
		this.clkNextFlg = this.clkNextFlg090M6 == null ? false : this.clkNextFlg090M6;
		this.clkLastFlg = this.clkLastFlg090M6 == null ? false : this.clkLastFlg090M6;
		this.lastPageNum = this.lastPageNum090M6 == null ? 0 : this.lastPageNum090M6;

		this.page090M6 = null;
		this.clkPrevFlg090M6 = null;
		this.clkNextFlg090M6 = null;
		this.clkLastFlg090M6 = null;
		this.lastPageNum090M6 = null;
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090M6Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//検索条件
		HashMap<String, Object> schMap = this.hmma090M6Logic.schParam(this);

		//全件数取得
		this.allDataCnt = this.hmma090M6Logic.selectOshiraseListCnt(this.hansokuUserDto.getCompanyCd(), this.getHansokuUserDto().getHaUserId(), schMap);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.oshiraseItems = this.hmma090M6Logic.selectOshiraseList(this.hansokuUserDto.getCompanyCd(), this.getHansokuUserDto().getHaUserId(),
				schMap, this.sortType090M6, this.dispCntFrom, this.dispCntTo);

	}

	/**
	 * メルマガ削除フラグ更新ボタン処理
	 * @return
	 */
	public Class<?> doUpdSmgDelflg() throws IOException {

		int delTrueCnt = this.hmma090M6Logic.delete(this.oshiraseItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0010", olist.toArray());
		//再検索
		this.smgSerch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M6Items.get( this.pageLimit090M6Index );

		this.pageLimit090M6 = formListDto.getValue();

		//再検索
		this.smgSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M6Form:pageLimit090M6Items:" + this.pageLimit090M6Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M6','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M6','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M6','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M6','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090M6','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090M6','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}




	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090M6Items.get( this.pageLimit090M6Index );

		if( null == this.pageLimit090M6 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M6 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090M6 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M6;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090M6;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M6 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (this.oshiraseIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getstatusImgSrc() throws IOException{

		String statusKbn = getstatusKbn();
		if (!GrStr.isBlank(statusKbn)) {
			return this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma005/smgSendStatus_" + statusKbn + ".gif";
		} else {
			return "";
		}
	}

	/**
	 * ステータスのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getstatusName() throws IOException{

		String statusKbn = getstatusKbn();
		if ("1".equals(statusKbn)) {
			return "公開予定";
		} else if ("7".equals(statusKbn)) {
			return "非公開";
		} else if ("3".equals(statusKbn)) {
			return "公開済";
		} else {
			return "";
		}
	}

	/**
	 * ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	private String getstatusKbn() throws IOException{

		String ret = "";

		//公開予定
		if ("1".equals(this.oshiraseItems.get(oshiraseIndex).getStateKbn())) {
    		ret = "1";

		//非公開
		} else if ("3".equals(this.oshiraseItems.get(oshiraseIndex).getStateKbn())) {
    		ret = "7";

		//公開済
		} else if ("2".equals(this.oshiraseItems.get(oshiraseIndex).getStateKbn())) {
    		ret = "3";
		}

		return ret;
	}

	/**
	 * カテゴリ名
	 *
	 * @return
	 */
	public String getcategoryName() {
		return this.hmma090M6Logic.getCategoryName(this.getHansokuUserDto().getCompanyCd(), this.oshiraseItems.get(oshiraseIndex).getReservationOshiraseId());
	}

	/**
	 * 公開店舗名
	 *
	 * @return
	 */
	public String getkoukaiOfficeName() {

		return this.hmma090M6Logic.getKoukaiOfficeName(this.getHansokuUserDto().getCompanyCd(), this.oshiraseItems.get(oshiraseIndex).getReservationOshiraseId());

	}

	/**
	 * 公開顧客名
	 *
	 * @return
	 */
	public String getkoukaiKyaName() {

		return this.hmma090M6Logic.getKoukaiKokyakuName(this.getHansokuUserDto().getCompanyCd(), this.oshiraseItems.get(oshiraseIndex).getReservationOshiraseId());
	}

	/**
	 * 状況ソートボタン処理
	 * @return
	 */
	public Class<?> doStatusSort() throws Exception {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_MP_STAT_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_MP_STAT_DESC : HmConst.SORT_MP_STAT_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 状況ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoStatusSortLinkStyleClass(){
		if(HmConst.SORT_MP_STAT_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_MP_STAT_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}


	/**
	 * 公開日ソートボタン処理
	 * @return
	 */
	public Class<?> doRoKoukaiDateSort() {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_SMG_SENDDATE_DESC : HmConst.SORT_SMG_SENDDATE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 公開日ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoRoKoukaiDateSortLinkStyleClass(){
		if(HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SMG_SENDDATE_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * タイトルソートボタン処理
	 * @return
	 */
	public Class<?> doRoTitleSort() {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_SMG_TITLE_DESC : HmConst.SORT_SMG_TITLE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * タイトルソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoRoTitleSortLinkStyleClass(){
		if(HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_SMG_TITLE_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 投稿者（店舗）ソートボタン処理
	 * @return
	 */
	public Class<?> doRoToukouOfficeNameSort() {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_STMG_OFFICE_NAME_DESC : HmConst.SORT_STMG_OFFICE_NAME_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 投稿者（店舗）ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoRoToukouOfficeNameSortLinkStyleClass(){
		if(HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 投稿者（スタッフ）ソートボタン処理
	 * @return
	 */
	public Class<?> doRoToukouUserNameSort() {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_TA_NAME_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_TA_NAME_DESC : HmConst.SORT_TA_NAME_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 投稿者（スタッフ）ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoRoToukouUserNameSortLinkStyleClass(){
		if(HmConst.SORT_TA_NAME_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_TA_NAME_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 編集日ソートボタン処理
	 * @return
	 */
	public Class<?> doTimestampSort() {

		// データ検索
		this.sortType090M6 = true == HmConst.SORT_COMPANY_TIMESTAMP_ASC.equals( this.sortType090M6 ) ? HmConst.SORT_COMPANY_TIMESTAMP_DESC : HmConst.SORT_COMPANY_TIMESTAMP_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 編集ソートボタンのダイナミックプロパティ
	 * @return
	 */
	public String getdoTimestampSortLinkStyleClass(){
		if(HmConst.SORT_COMPANY_TIMESTAMP_ASC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		}else if(HmConst.SORT_COMPANY_TIMESTAMP_DESC.equals( this.sortType090M6)){
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		}else{
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 削除チェックボックス表示・非表示
	 */
	public String getdelflgStyle() {

		if (this.hmma090M6Logic.isDeleteable(this.getHansokuUserDto().getCompanyCd(), this.oshiraseItems.get(oshiraseIndex).getReservationOshiraseId(),
				this.oshiraseItems.get(oshiraseIndex).getRoToukouOfficeCd(), this.memberOfficeCdItems)) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 削除チェックボックス有効
	 * @return　function名
	 */
	public boolean getdelflgDisabled() {

		if (this.hmma090M6Logic.isDeleteable(this.getHansokuUserDto().getCompanyCd(), this.oshiraseItems.get(oshiraseIndex).getReservationOshiraseId(),
				this.oshiraseItems.get(oshiraseIndex).getRoToukouOfficeCd(), this.memberOfficeCdItems)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 公開範囲区分が店舗
	 * @return
	 */
	public boolean isRoRangeKbnOffice() {
		return "1".equals(this.oshiraseItems.get(this.oshiraseIndex).getRoRangeKbn());
	}

}
