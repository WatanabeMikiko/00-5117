package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KarteSettingDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 電子カルテ設定
 * @author shirokawa
 */
public class Hmma090F3Page extends Hmma090Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090F3Logic hmma090F3Logic;

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<KarteSettingDto> karteSettingItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int karteSettingIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * カルテ種別名
	 */
	@SubapplicationScope
	public String karteTypeDisp;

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
	public List<FormListDto> pageLimit090F3Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090F3Index;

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
	 */
	@SubapplicationScope
	public Integer page090F3;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090F3;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090F3;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090F3;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090F3;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090F3;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType090F3;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090F3;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090F3";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090F3Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit090F3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.posUserGrpSerch(false);

		// 店舗が1店舗しかないとき
		this.isbackBtnFlg = false;
		if(this.karteSettingItems != null && this.karteSettingItems.size() == 1){
			KarteSettingDto karteSettingDto =
				this.karteSettingItems.get(0);
			this.officeCd = karteSettingDto.getOfficeCd();
			this.ofName = karteSettingDto.getOfName();
			this.isbackBtnFlg = true;
			return Hmma090F4Page.class;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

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
		if(GrStr.isBlank(this.sortType090F3)){
			//デフォルトソートは表示順の昇順
			this.sortType090F3 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma090F3Logic.selectPosCoGrpAllCnt( this.hansokuUserDto.getTenpoGroupNo() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.karteSettingItems = this.hmma090F3Logic.selectCoGrp( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090F3 == null ? 0 : this.page090F3;
		this.clkPrevFlg = this.clkPrevFlg090F3 == null ? false : this.clkPrevFlg090F3;
		this.clkNextFlg = this.clkNextFlg090F3 == null ? false : this.clkNextFlg090F3;
		this.clkLastFlg = this.clkLastFlg090F3 == null ? false : this.clkLastFlg090F3;
		this.lastPageNum = this.lastPageNum090F3 == null ? 0 : this.lastPageNum090F3;

		this.page090F3 = null;
		this.clkPrevFlg090F3 = null;
		this.clkNextFlg090F3 = null;
		this.clkLastFlg090F3 = null;
		this.lastPageNum090F3 = null;
	}

/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * 店舗名ソートボタン
	 * @return
	 */
	public Class doPosUserGrpNameSort() {

		//データ検索
		this.sortType090F3 = HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType090F3) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * 電子カルテ設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class doHmma090F4() {

		if( null == this.karteSettingItems.get( karteSettingIndex ) ) {
			return null;
		}
		KarteSettingDto karteSettingDto =
			this.karteSettingItems.get( karteSettingIndex );

		this.officeCd = karteSettingDto.getOfficeCd();
		this.ofName = karteSettingDto.getOfName();

		return Hmma090F4Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getposUserGrprowStyleClass() {
		return (this.karteSettingIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 店舗名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType090F3) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals(this.sortType090F3) ? "display:inline;" : "display:none;";
	}


	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090F3','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090F3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090F3','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090F3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090F3','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090F3','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090F3Form:pageLimit090F3Items:" + this.pageLimit090F3Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090F3Items.get( this.pageLimit090F3Index );

		this.pageLimit090F3 = formListDto.getValue();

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
			this.pageLimit090F3Items.get( this.pageLimit090F3Index );

		if( null == this.pageLimit090F3 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090F3 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090F4LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090F3Form:karteSettingItems:" + this.karteSettingIndex + ":doHmma090F4');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090F3Page.class;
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
		this.pageNum090F3 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum090F3;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit090F3;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090F3 = pageLimit;
	}
}

