/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma009;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * DM差出人一覧
 * @author ikemoto
 *
 */
public class Hmma00900Page extends Hmma009Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人一覧のIndex
	 */
	@PageScope
	public int dmSenderIndex;
	/**
	 * DM差出人一覧
	 */
	@PageScope
	public List<DmSenderDto> dmSenderItems;
	/**
	 * DM差出人一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * DM差出人一覧項目（会社名）
	 */
	@PageScope
	public String dmsCoName;
	/**
	 * DM差出人一覧項目（差出人名）
	 */
	@PageScope
	public String dmsName;
	/**
	 * DM差出人一覧項目（部署）
	 */
	@PageScope
	public String dmsBusyo;
	/**
	 * DM差出人一覧項目（部課）
	 */
	@PageScope
	public String dmsBuka;
	/**
	 * DM差出人一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yy-MM-dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00900Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00900Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * DM差出人一覧項目（DM差出人コード）
	 */
	@SubapplicationScope
	public Integer dmsNo;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00900;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00900;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00900;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00900;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00900;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00900Logic hmma00900Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma009_hmma00900";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00900Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType00900)){
			//デフォルトソートはDM差出人名の昇順
			this.sortType00900 = HmConst.SORT_DM_SENDER_NM_ASC;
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
		this.setAuthority(PAGE_ID);

		this.dmsSerch(false);

		return null;
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="dmsNo,schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00901() {

		return Hmma00901Page.class;
	}

	/**
	 * 詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="dmsNo,schDmsCoName,schDmsName,schDmsBusyo,schDmsBuka,pageNum00900,sortType00900,pageLimit00900")
	public Class doHmma00902() {
		if (dmSenderItems != null && dmSenderItems.size() > 0) {
			DmSenderDto dmsDto = (DmSenderDto)dmSenderItems.get(dmSenderIndex);
			this.dmsNo = dmsDto.getDmsNo();
		}
		return Hmma00902Page.class;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00900 == null ? 0 : this.page00900;
		this.clkPrevFlg = this.clkPrevFlg00900 == null ? false : this.clkPrevFlg00900;
		this.clkNextFlg = this.clkNextFlg00900 == null ? false : this.clkNextFlg00900;
		this.clkLastFlg = this.clkLastFlg00900 == null ? false : this.clkLastFlg00900;
		this.lastPageNum = this.lastPageNum00900 == null ? 0 : this.lastPageNum00900;

		this.page00900 = null;
		this.clkPrevFlg00900 = null;
		this.clkNextFlg00900 = null;
		this.clkLastFlg00900 = null;
		this.lastPageNum00900 = null;
	}




	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.dmsSerch(true);

		return null;
	}

	/**
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_REGDATE_ASC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソートボタン▼処理
	 * @return
	 */
	public Class doRegDateSortDesc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_REGDATE_DESC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doDmsNameSortAsc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_NM_ASC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人名ソートボタン▼処理
	 * @return
	 */
	public Class doDmsNameSortDesc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_NM_DESC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人会社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doDmsCoNameSortAsc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_CO_ASC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人会社名ソートボタン▲（降順）処理
	 * @return
	 */
	public Class doDmsCoNameSortDesc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_CO_DESC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人部署名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doDmsBusyoSortAsc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_BSYO_ASC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人部署名ソートボタン▲（降順）処理
	 * @return
	 */
	public Class doDmsBusyoSortDesc() {

		//データ検索
		this.sortType00900 = HmConst.SORT_DM_SENDER_BSYO_DESC;
		this.dmsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void dmsSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00900Logic.selectDmsDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//DM差出人名一覧の取得（ページ単位）
		this.dmSenderItems = this.hmma00900Logic.selectDmsPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma00900Logic.deleteDms(this.dmSenderItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.dmsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00900Items.get( this.pageLimit00900Index );

		if( null == this.pageLimit00900 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00900 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return 	"linkSubmit('includeChildBody:hmma00900Form:pageLimit00900Items:" + this.pageLimit00900Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00900Items.get( this.pageLimit00900Index );

		this.pageLimit00900 = formListDto.getValue();

		//再検索
		this.dmsSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00900Page.class;
	}


	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00900 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00900;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00900;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00900 = pageLimit;
	}


	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class doDmsCoNameSort() {

		// データ検索
		this.sortType00900 = true == HmConst.SORT_DM_SENDER_CO_ASC.equals( this.sortType00900 ) ? HmConst.SORT_DM_SENDER_CO_DESC : HmConst.SORT_DM_SENDER_CO_ASC;
		this.dmsSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class doDmsBusyoSort() {

		// データ検索
		this.sortType00900 = true == HmConst.SORT_DM_SENDER_BSYO_ASC.equals( this.sortType00900 ) ? HmConst.SORT_DM_SENDER_BSYO_DESC : HmConst.SORT_DM_SENDER_BSYO_ASC;
		this.dmsSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class doDmsNameSort() {

		// データ検索
		this.sortType00900 = true == HmConst.SORT_DM_SENDER_NM_ASC.equals( this.sortType00900 ) ? HmConst.SORT_DM_SENDER_NM_DESC : HmConst.SORT_DM_SENDER_NM_ASC;
		this.dmsSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort() {

		// データ検索
		this.sortType00900 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00900 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.dmsSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * DM差出人会社名ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsCoNameSortAscStyle(){

		return true == HmConst.SORT_DM_SENDER_CO_ASC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * DM差出人会社名ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsCoNameSortDescStyle(){

		return true == HmConst.SORT_DM_SENDER_CO_DESC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}


	/**
	 * DM差出人部署名ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsBusyoSortAscStyle(){

		return true == HmConst.SORT_DM_SENDER_BSYO_ASC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * DM差出人部署名ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsBusyoSortDescStyle(){

		return true == HmConst.SORT_DM_SENDER_BSYO_DESC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * DM差出人名ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsNameSortAscStyle(){

		return true == HmConst.SORT_DM_SENDER_NM_ASC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * DM差出人名ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoDmsNameSortDescStyle(){

		return true == HmConst.SORT_DM_SENDER_NM_DESC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 登録日付ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 登録日付ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType00900 ) ? "display:inline;" : "display:none;";

	}



	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortAscDisabled(){

		if(HmConst.SORT_REGDATE_ASC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortDescDisabled(){

		if(HmConst.SORT_REGDATE_DESC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsNameSortAscDisabled(){

		if(HmConst.SORT_DM_SENDER_NM_ASC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsNameSortDescDisabled(){

		if(HmConst.SORT_DM_SENDER_NM_DESC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人会社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsCoNameSortAscDisabled(){

		if(HmConst.SORT_DM_SENDER_CO_ASC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人会社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsCoNameSortDescDisabled(){

		if(HmConst.SORT_DM_SENDER_CO_DESC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人部署名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsBusyoSortAscDisabled(){

		if(HmConst.SORT_DM_SENDER_BSYO_ASC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * DM差出人部署名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoDmsBusyoSortDescDisabled(){

		if(HmConst.SORT_DM_SENDER_BSYO_DESC.equals(this.sortType00900)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDmsrowStyleClass() {
		return (dmSenderIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage009('00900','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage009('00900','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00902LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00900Form:dmSenderItems:" + this.dmSenderIndex + ":doHmma00902');";

	}
}
