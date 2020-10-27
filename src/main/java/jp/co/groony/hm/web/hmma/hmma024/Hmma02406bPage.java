/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品管理-工程一覧
 * @author t.yasojima
 *
 */
public class Hmma02406bPage extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 工程一覧のIndex
	 */
	@PageScope
	public int goodsProcessIndex;

	/**
	 * 工程一覧
	 */
	@PageScope
	public List<GoodsProcessRowDto> goodsProcessItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02406bItems;

	/**
	 * 工程名（検索条件）
	 */
	@SubapplicationScope
	public String schProcessName;

	/**
	 * 頭文字（検索条件）
	 */
	@SubapplicationScope
	public String[] schProcessNameKashira;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer pdOfficeCd;
	/**
	 * 工程名
	 */
	@PageScope
	public String processName;

	/**
	 * 選択フラグ
	 */
	@PageScope
	public Boolean selFlg;

	@PageScope
	public Boolean allchk;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02406b;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit02406b;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02406bIndex;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02406b;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02406b;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02406b;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02406b;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02406b;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02406b;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02406b;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02406b;

	@PageScope
	public Boolean hmma02406bWarningFlg;

	@PageScope
	public Boolean hmma02406bWarning1Flg;

	@PageScope
	public Boolean hmma02406bWarning2Flg;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02406bLogic hmma02406bLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02406b";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//登録、編集の画面項目を初期化
    	this.processName = null;

    	//検索条件の初期化
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02406a.html")) {
        	this.schProcessName = null;
        	this.schProcessNameKashira = null;
    	}

    	if (this.hmma02406bWarning1Flg == null) {
    		this.hmma02406bWarning1Flg = false;
    	}
    	if (this.hmma02406bWarning2Flg == null) {
    		this.hmma02406bWarning2Flg = false;
    	}
    	if(this.allchk == null) {
    		this.allchk=false;
    	}
    	if(this.selFlg == null) {
    		this.selFlg=false;
    	}
		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02406bItems){
				this.pageLimit02406bItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}

			if(GrStr.isBlank(this.sortType02406b)){
				//デフォルトソートは工程名の昇順
				this.sortType02406b = HmConst.SORT_PROCESS_ASC;
			}

			if(null == this.goodsProcessItems){
				//工程検索
				this.goodsProcessSearch(false);
			}
		}

		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {
		this.hmma02406bWarning1Flg = false;
		this.hmma02406bWarning2Flg = false;
		this.hmma02406bWarningFlg = false;
		//検索キー、絞込みキーの解除
		this.schProcessNameKashira = null;	//検索キー（頭文字）

		//データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ア行)
	 */
	public Class<?> doSerchByKashiraMojiA() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"あ", "い", "う", "え", "お", "ア", "イ", "ウ", "エ", "オ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(カ行)
	 */
	public Class<?> doSerchByKashiraMojiKa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"か", "き", "く", "け", "こ", "が", "ぎ", "ぐ", "げ", "ご", "カ", "キ", "ク", "ケ", "コ", "ガ", "ギ", "グ", "ゲ", "ゴ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(サ行)
	 */
	public Class<?> doSerchByKashiraMojiSa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"さ","し","す","せ","そ","ざ","じ","ず","ぜ","ぞ","サ","シ","ス","セ","ソ","ザ","ジ","ズ","ゼ","ゾ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(タ行)
	 */
	public Class<?> doSerchByKashiraMojiTa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"た","ち","つ","て","と","だ","ぢ","づ","で","ど","タ","チ","ツ","テ","ト","ダ","ヂ","ズ","デ","ド"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ナ行)
	 */
	public Class<?> doSerchByKashiraMojiNa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"な","に","ぬ","ね","の","ナ","ニ","ヌ","ネ","ノ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ハ行)
	 */
	public Class<?> doSerchByKashiraMojiHa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"は","ひ","ふ","へ","ほ","ば","び","ぶ","べ","ぼ","ぱ","ぴ","ぷ","ぺ","ぽ","ハ","ヒ","フ","ヘ","ホ","バ","ビ","ブ","ベ","ボ","パ","ピ","プ","ペ","ポ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(マ行)
	 */
	public Class<?> doSerchByKashiraMojiMa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"ま","み","む","め","も","マ","ミ","ム","メ","モ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ヤ行)
	 */
	public Class<?> doSerchByKashiraMojiYa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"や","ゆ","よ","ヤ","ユ","ヨ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ラ行)
	 */
	public Class<?> doSerchByKashiraMojiRa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"ら","り","る","れ","ろ","ラ","リ","ル","レ","ロ"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ワ行)
	 */
	public Class<?> doSerchByKashiraMojiWa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schProcessNameKashira = new String[]{"わ","を","ん","ワ","ヲ","ン"};
		// データ検索
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * 頭文字検索の共通設定処理
	 */
	private void settingSerchByKashira(){
		this.hmma02406bWarning1Flg = false;
		this.hmma02406bWarning2Flg = false;
		this.hmma02406bWarningFlg = false;
		//検索キー、絞込みキーの解除
		this.processName = null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsProcessSearch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02406bLogic.selectGoodsProcessCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 工程一覧の取得（ページ単位）
		this.goodsProcessItems = this.hmma02406bLogic.selectGoodsProcess(this);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02406b == null ? 0 : this.page02406b;
		this.clkPrevFlg = this.clkPrevFlg02406b == null ? false : this.clkPrevFlg02406b;
		this.clkNextFlg = this.clkNextFlg02406b == null ? false : this.clkNextFlg02406b;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02406b == null ? false : this.clkPrevBlockFlg02406b;
		this.clkNextBlockFlg = this.clkNextBlockFlg02406b == null ? false : this.clkNextBlockFlg02406b;
		this.clkLastFlg = this.clkLastFlg02406b == null ? false : this.clkLastFlg02406b;
		this.lastPageNum = this.lastPageNum02406b == null ? 0 : this.lastPageNum02406b;

		this.page02406b = null;
		this.clkPrevFlg02406b = null;
		this.clkNextFlg02406b = null;
		this.clkPrevBlockFlg02406b = null;
		this.clkNextBlockFlg02406b = null;
		this.clkLastFlg02406b = null;
		this.lastPageNum02406b = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.hmma02406bWarning1Flg = false;
		this.hmma02406bWarning2Flg = false;
		this.hmma02406bWarningFlg = false;
		return Hmma02406bPage.class;
	}

	/**
	 * 工程名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsProcessNameSort() {
		this.hmma02406bWarning1Flg = false;
		this.hmma02406bWarning2Flg = false;
		this.hmma02406bWarningFlg = false;
		// データ検索
		this.sortType02406b = true == HmConst.SORT_PROCESS_ASC.equals( this.sortType02406b ) ? HmConst.SORT_PROCESS_DESC : HmConst.SORT_PROCESS_ASC;
		this.goodsProcessSearch( true );

		return null;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/


	/**
	 * 工程名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getGoodsProcessNameSortAscStyle(){

		return true == HmConst.SORT_PROCESS_ASC.equals( this.sortType02406b ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 工程名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String geGoodsProcessNameSortDescStyle(){

		return true == HmConst.SORT_PROCESS_DESC.equals( this.sortType02406b ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsProcessStyleClass() {
		return (this.goodsProcessIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02406b = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02406b;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02406b;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02406b = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02406b','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02406b','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02406b','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02406b','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02406b','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02406b','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02406bForm:pageLimit02406bItems:" + this.pageLimit02406bIndex + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02406bItems.get( this.pageLimit02406bIndex );

		this.pageLimit02406b = formListDto.getValue();

		//再検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02406bItems.get( this.pageLimit02406bIndex );

		if( null == this.pageLimit02406b ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02406b ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 工程名
	 *
	 * @return
	 */
	public String getColProcessName() {

		return goodsProcessItems.get(goodsProcessIndex).getProcessName();
	}

	/**
	 * 設定ボタン押下イベント
	 * @return
	 */
	public Class<?> doSetValue() {
		if (this.goodsProcessItems != null) {
			int kouteiCnt = this.processDetailsItems.size();
			for (GoodsProcessRowDto row : this.goodsProcessItems) {
				if (row.getSelFlg() == true) {
					for (ProcessDetailsDto kizonRow : this.processDetailsItems) {
						if (kizonRow.isDeleteFlg()) {
							continue;
						}
						if (kizonRow.getProcessId().equals(row.getProcessId())) {
							this.hmma02406bWarning1Flg = true;
							this.hmma02406bWarning2Flg = false;
							this.hmma02406bWarningFlg =true;
							return  Hmma02406bPage.class;
						}
					}
					kouteiCnt++;
					if (kouteiCnt > 99) {
						this.hmma02406bWarning2Flg = true;
						this.hmma02406bWarning1Flg = false;
						this.hmma02406bWarningFlg =true;
						return  Hmma02406bPage.class;
					}
					GoodsKouteiSortDto selectRow = new GoodsKouteiSortDto();
					selectRow.setProcessId(row.getProcessId());
					selectRow.setProcessName(row.getProcessName());
					selectRow.setDispOrder(kouteiCnt);
					selectRow.setMoneyDivisionKbn(1);
					selectRow.setMoneyFlg(true);
					selectRow.setMoney(null);
					selectRow.setWorkPoint(null);
					selectRow.setDeleteFlg(false);
					this.processDetailsItems.add(selectRow);
				}
			}
		}
		return Hmma02406aPage.class;
	}

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	public Class<?> doBack() {
			return Hmma02406aPage.class;
	}
}

