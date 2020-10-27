/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 新規予約フォーム
 * 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma09005Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 一覧
	 */
	@PageScope
	public List<NewReservationFormDto> newReservationFormDtoItems;
	@PageScope
	public int newReservationFormDtoIndex;

	/**
	 * フォーム番号
	 */
	@SubapplicationScope
	public Integer formNo;

	/**
	 * タイトル
	 */
	@PageScope
	public String formTitle;

	/**
	 * 商品
	 */
	@PageScope
	public String goodsNames;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit09005Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09005Index;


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
	 * 検索条件 タイトル
	 */
	@SubapplicationScope
	public String schTitle;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * httpサーバ
	 */
	@PageScope
	public String hmLoginRoot;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09005;
	/**
	 * 配信メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09005;
	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit09005;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09005;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09005;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09005;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09005;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09005;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09005Logic hmma09005Logic;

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

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09005Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType09005)){
			this.sortType09005 = HmConst.SORT_COMPANY_TIMESTAMP_DESC;
		}

		this.smgSerch(false);

    	//LM設定の権限
    	this.hmma09005Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09005Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "22");

		this.hmLoginRoot = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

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
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smgSerch(true);

		return null;
	}

	/**
	 * 新規作成
	 * @return
	 */
	public Class<?> doHmma09006() {

		this.formNo = null;

		return Hmma09006Page.class;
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
		return Hmma09005Page.class;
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

		this.page = this.page09005 == null ? 0 : this.page09005;
		this.clkPrevFlg = this.clkPrevFlg09005 == null ? false : this.clkPrevFlg09005;
		this.clkNextFlg = this.clkNextFlg09005 == null ? false : this.clkNextFlg09005;
		this.clkLastFlg = this.clkLastFlg09005 == null ? false : this.clkLastFlg09005;
		this.lastPageNum = this.lastPageNum09005 == null ? 0 : this.lastPageNum09005;

		this.page09005 = null;
		this.clkPrevFlg09005 = null;
		this.clkNextFlg09005 = null;
		this.clkLastFlg09005 = null;
		this.lastPageNum09005 = null;
	}

	/**
	 * 一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09005Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma09005Logic.getListCnt(this.hansokuUserDto.getCompanyCd(), this.schTitle);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.newReservationFormDtoItems = this.hmma09005Logic.getList(this.hansokuUserDto.getCompanyCd(), this.schTitle, this.dispCntFrom, this.dispCntTo);

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doUpdSmgDelflg() throws IOException {

		int delTrueCnt = this.hmma09005Logic.delete(this.newReservationFormDtoItems);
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
			this.pageLimit09005Items.get( this.pageLimit09005Index );

		this.pageLimit09005 = formListDto.getValue();

		//再検索
		this.smgSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09005Form:pageLimit09005Items:" + this.pageLimit09005Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09005','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09005','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09005','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09005','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('09005','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('09005','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}




	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09005Items.get( this.pageLimit09005Index );

		if( null == this.pageLimit09005 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09005 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum09005 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09005;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09005;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09005 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (this.newReservationFormDtoIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 新規予約フォームURL （ログイン者の所属が1店舗の場合のみ）
	 * @return
	 * @throws IOException
	 */
	public String getNewFormUrl() throws IOException {

		String path = "hm-hmml/view/hmml/hmml010/hmml01009.html?";
		if (hmLoginRoot.indexOf("localhost:8080") != -1) {
			path = "hm/view/hmml/hmml010/hmml01009.html?";
		}

		return hmLoginRoot + path +
				"sCompanyCd=" + this.newReservationFormDtoItems.get(this.newReservationFormDtoIndex).getCompanyCd() +
				"&sFormNo=" + this.newReservationFormDtoItems.get(this.newReservationFormDtoIndex).getFormNo() +
				"&resCmpFlg=false";

	}

	public String getGoLiveMemberTopHref() throws IOException {
		return this.getNewFormUrl();
	}

	/**
	 * フォーム登録済の店舗有無
	 * @return
	 */
	public boolean isExists() {
		int cnt = this.hmma09005Logic.getCntFormOffice(this.newReservationFormDtoItems.get(this.newReservationFormDtoIndex).getCompanyCd(),
				this.newReservationFormDtoItems.get(this.newReservationFormDtoIndex).getFormNo(), this.hansokuUserDto.getTenpoGroupNo());
		return cnt > 0;
	}
}
