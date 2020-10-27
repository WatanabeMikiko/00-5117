/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 店舗グループ一覧
 * @author fukuie
 *
 */
public class Hmma090G2Page extends Hmma090Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090G2Logic hmma090G2Logic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09044Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09044Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 *
	 * このページは090G2であるが、同じソート処理を09044で行っている為再利用している。(ソート関連)
	 */
	@SubapplicationScope
	public Integer page09044;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09044;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09044;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09044;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09044;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090G2";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit09044Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.posUserGrpSerch(false);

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

		return null;
	}

	/**
	 * 店舗グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void posUserGrpSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType09044)){
			//デフォルトソートは表示順の昇順
			this.sortType09044 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 表示データ取得
		this.allDataCnt = this.karteLogic.selectToOfficeCnt(this.getHansokuUserDto().getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.officeItems = this.karteLogic.selectToOffice(this.getHansokuUserDto().getTenpoGroupNo(), this.dispCntFrom, this.dispCntTo);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09044 == null ? 0 : this.page09044;
		this.clkPrevFlg = this.clkPrevFlg09044 == null ? false : this.clkPrevFlg09044;
		this.clkNextFlg = this.clkNextFlg09044 == null ? false : this.clkNextFlg09044;
		this.clkLastFlg = this.clkLastFlg09044 == null ? false : this.clkLastFlg09044;
		this.lastPageNum = this.lastPageNum09044 == null ? 0 : this.lastPageNum09044;

		this.page09044 = null;
		this.clkPrevFlg09044 = null;
		this.clkNextFlg09044 = null;
		this.clkLastFlg09044 = null;
		this.lastPageNum09044 = null;
	}


/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * 店舗名ソートボタン
	 * @return
	 */
	public Class<?> doPosUserGrpNameSort() {

		//データ検索
		this.sortType09044 = HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType09044) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * ユーザ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma09000() {

		return Hmma09000Page.class;
	}

	/**
	 * サムネイル画像設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma090G3() {

		if( null == this.officeItems.get( officeIndex ) ) {
			return null;
		}
		OfficeDto officeDto =
			this.officeItems.get( officeIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();


		return Hmma090G3Page.class;
	}

	/**
	 * カルテ画像設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma090G4() {

		if( null == this.officeItems.get( officeIndex ) ) {
			return null;
		}
		OfficeDto officeDto =
			this.officeItems.get( officeIndex );

		this.officeCd = officeDto.getOfficeCd();
		this.ofName = officeDto.getOfName();


		return Hmma090G4Page.class;
	}

	//一括設定を行いたいという事があれば、この処理を適宜変更して利用する。
//	/**
//	 * 一括設定用ポイント付与画面への遷移
//	 */
//	@TakeOver(type=TakeOverType.INCLUDE, properties="")
//	public Class doAllSelect() {
//
//		this.ofName = "一括設定";
//
//		//一括設定が呼ばれた時はTRUEになる。
//		this.allSetSW = true;
//
//		return Hmma09043Page.class;
//	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getposUserGrprowStyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 店舗名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType09044) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals(this.sortType09044) ? "display:inline;" : "display:none;";
	}


	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09044','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09044','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09044','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('09044','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('09044','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('09044','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090G2Form:pageLimit09044Items:" + this.pageLimit09044Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit09044Items.get( this.pageLimit09044Index );

		this.pageLimit09044 = formListDto.getValue();

		//再検索
		this.posUserGrpSerch(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09044Items.get( this.pageLimit09044Index );

		if( null == this.pageLimit09044 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09044 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * サムネイル編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090G3LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090G2Form:officeItems:" + this.officeIndex + ":doHmma090G3');";

	}

	/**
	 * カルテ編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090G4LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090G2Form:officeItems:" + this.officeIndex + ":doHmma090G4');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090G2Page.class;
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09044 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09044;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09044;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09044 = pageLimit;
	}
}

