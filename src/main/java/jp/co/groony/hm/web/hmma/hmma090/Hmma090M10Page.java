/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * LiveMembers設定
 * お知らせ 顧客一覧
 *
 */
public class Hmma090M10Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * 操作区分 1:編集、2:コピー
	 */
	@SubapplicationScope
	public String opeKbn;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 対象顧客リスト
	 */
	@PageScope
	public List<MgTmpIndividualDto> mgKokyakuItems;
	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer mgKokyakuIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;

	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTel1;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M10;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M10;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M10;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M10;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M10;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit090M10Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090M10Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M10;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit090M10;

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
	public transient Hmma090M10Logic hmma090M10Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.doSerch(false);

    	//LM設定の権限
    	this.hmma090M10Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

		return null;
	}

	/**
	 * 描画前処理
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
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void doSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090M10Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.hmma090M10Logic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.mgKokyakuItems = this.hmma090M10Logic.selTmpIndividualBySessionId(this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * 顧客削除
	 *
	 * @return
	 */
	public Class<?> doDelete() {

		this.hmma090M10Logic.deleteKokyaku(this.mgKokyakuItems);

		return Hmma090M10Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M10 == null ? 0 : this.page090M10;
		this.clkPrevFlg = this.clkPrevFlg090M10 == null ? false : this.clkPrevFlg090M10;
		this.clkNextFlg = this.clkNextFlg090M10 == null ? false : this.clkNextFlg090M10;
		this.clkLastFlg = this.clkLastFlg090M10 == null ? false : this.clkLastFlg090M10;
		this.lastPageNum = this.lastPageNum090M10 == null ? 0 : this.lastPageNum090M10;

		this.page090M10 = null;
		this.clkPrevFlg090M10 = null;
		this.clkNextFlg090M10 = null;
		this.clkLastFlg090M10 = null;
		this.lastPageNum090M10 = null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

    /*----------------------------------------------*/
    /* プロパティ								　　*/
    /*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 *  個別指定顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.mgKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M10','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M10','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M10','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M10','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090M10','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090M10','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090M10Items.get( this.pageLimit090M10Index );

		if( null == this.pageLimit090M10 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M10 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum090M10 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M10;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090M10;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M10 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M10Items.get( this.pageLimit090M10Index );

		this.pageLimit090M10 = formListDto.getValue();

		//再検索
		this.doSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M10Form:pageLimit090M10Items:" + this.pageLimit090M10Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090M10Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doHmma090M8() throws IOException {

    	this.page090M10 = null;
    	this.clkLastFlg090M10 = null;
    	this.lastPageNum090M10 = null;
    	this.clkPrevFlg090M10 = null;
    	this.clkNextFlg090M10 = null;
    	this.pageNum090M10 = 0;
    	this.pageLimit090M10 = null;

		return Hmma090M8Page.class;

	}

	/**
	 * 顧客アイコン
	 * @return
	 */
	public String getkyaIconSrc() {

		if (GrStr.isBlank(this.mgKokyakuItems.get(mgKokyakuIndex).getKyaSex())) {
			return "../../../img/hmma/icon/othersex.png";
		}

		if ("1".equals(this.mgKokyakuItems.get(mgKokyakuIndex).getKyaSex())) {
			return "../../../img/hmma/icon/personal.png";
		} else if ("2".equals(this.mgKokyakuItems.get(mgKokyakuIndex).getKyaSex())) {
			return "../../../img/hmma/icon/woman.png";
		} else {
			return "../../../img/hmma/icon/othersex.png";
		}
	}

	/**
	 * 編集
	 * @return
	 *
	 */
	public boolean isEdit() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "1".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * コピーして新規作成
	 *
	 * @return
	 */
	public boolean isCopy() {

		if (this.reservationOshiraseId != null && !GrStr.isBlank(this.opeKbn) && "2".equals(this.opeKbn)) {
			return true;
		} else {
			return false;
		}
	}
}
