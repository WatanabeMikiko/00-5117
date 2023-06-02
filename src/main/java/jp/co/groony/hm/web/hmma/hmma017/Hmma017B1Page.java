package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090Page;

/**
 * マイレージ登録
 *
 * @author kyoya
 */
public class Hmma017B1Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017B1";

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * マイレージ一覧
	 */
	@SubapplicationScope
	public List<KokyakuMileageDto> kmMileageItems;

	/**
	 * マイレージ一覧 インデックス
	 */
	@PageScope
	public Integer kmMileageIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 優先度
	 */
	@PageScope
	public Integer mileagePriority;

	/**
	 * 名称
	 */
	@PageScope
	public String kyaMileageName;

	/**
	 * 期間
	 */
	@PageScope
	public Integer mileageTerm;

	/**
	 * 売上高開始
	 */
	@PageScope
	public String kmSalesUriSText;

	/**
	 * 売上高終了
	 */
	@PageScope
	public String kmSalesUriEText;

	/**
	 * 来店数開始
	 */
	@PageScope
	public Integer kmComeCountS;

	/**
	 * 来店数終了
	 */
	@PageScope
	public Integer kmComeCountE;

	/**
	 * 顧客グループ名表示用
	 */
	@PageScope
	public String kokyakuGroupNameDisp;

	/**
	 * 割引フラグ(true:割引する false:割引しない)
	 */
	@PageScope
	public Boolean kmDiscountFlg;

	/**
	 * 円割引
	 */
	@PageScope
	public String kmDiscountPriceText;

	/**
	 * ％割引
	 */
	@PageScope
	public Integer kmDiscountPercent;

	/**
	 * 付加ポイントフラグ(true:付与 false:付与しない)
	 */
	@PageScope
	public Boolean kmPointFlg;

	/**
	 * 倍ポイント
	 */
	@PageScope
	public Integer kmPointMulti;

	/**
	 * 固定ポイント
	 */
	@PageScope
	public Integer kmPointFix;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit017B1Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit017B1Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit017B1;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017B1;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017B1;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017B1;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017B1;

	/**
	 * 次へクリックフラグ
	 */
	public Boolean clkNextFlg017B1;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum017B1;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧ソートタイプ
	 */
	@SubapplicationScope
	public String sortType017B1;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 顧客マイレージDTO
	 */
	@RedirectScope
	public KokyakuMileageDto targetKokyakuMileageDto;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma017B1Logic hmma017B1Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// デフォルトソートタイプ設定
		if (StringUtils.isBlank(this.sortType017B1)) {
			this.sortType017B1 = HmConst.SORT_STMG_OFFICE_NAME_ASC;
		}

		// 検索
		this.serch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		// 権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 検索
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit017B1Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma017B1Logic.getKmMileageCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 表示データ取得
		this.kmMileageItems = this.hmma017B1Logic.getKmMileageItems(this, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page017B1 == null ? 0 : this.page017B1;
		this.clkPrevFlg = this.clkPrevFlg017B1 == null ? false : this.clkPrevFlg017B1;
		this.clkNextFlg = this.clkNextFlg017B1 == null ? false : this.clkNextFlg017B1;
		this.clkLastFlg = this.clkLastFlg017B1 == null ? false : this.clkLastFlg017B1;
		this.lastPageNum = this.lastPageNum017B1 == null ? 0 : this.lastPageNum017B1;

		this.page017B1 = null;
		this.clkPrevFlg017B1 = null;
		this.clkNextFlg017B1 = null;
		this.clkLastFlg017B1 = null;
		this.lastPageNum017B1 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma017B1Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017B1('017B1','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017B1('017B1','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017B1Items.get( this.pageLimit017B1Index );

		if( null == this.pageLimit017B1 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017B1 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit017B1Items.get( this.pageLimit017B1Index );

		this.pageLimit017B1 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017B1Form:pageLimit017B1Items:" + this.pageLimit017B1Index + ":doSelectPageLimit');";
	}

	/**
	 * 店舗ソートボタン処理
	 * @return
	 */
	public Class doTenpoGroupNameSort() throws Exception {

		// ページ遷移情報を設定
		this.setPageMoveInfo(true);

		// ソートタイプ変更
		this.sortType017B1 = true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType017B1 ) ? HmConst.SORT_STMG_OFFICE_NAME_DESC : HmConst.SORT_STMG_OFFICE_NAME_ASC;

		// 顧客マイレージ一覧設定
		this.kmMileageItems = this.hmma017B1Logic.getKmMileageItems(this, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		return null;
	}

	/**
	 * 削除ボタンクリック
	 *
	 * @return
	 */
	public Class doDelete() {

		// ページ遷移情報を設定
		this.setPageMoveInfo(true);

		// 削除
		this.hmma017B1Logic.delKokyakuMileage(this.kmMileageItems
				.get(this.kmMileageIndex));

		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 削除ボタンオンクリックイベント
	 *
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma017B1Form:kmMileageItems:"
				+ this.kmMileageIndex + ":doDelete');";
	}

	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma017B3LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma017B1Form:kmMileageItems:"
				+ this.kmMileageIndex + ":doHmma017B3');";
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	public Class<?> doHmma017B2() {

		return Hmma017B2Page.class;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class<?> doHmma017B3() {

		this.targetKokyakuMileageDto = this.kmMileageItems.get(this.kmMileageIndex);
		return Hmma017B3Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 *
	 * @return　cssのクラス名
	 */
	public String getMileagerowsStyleClass() {
		return (this.kmMileageIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT
				: null;
	}

	/**
	 * 店舗グループ区分が単独店舗の判定
	 */
	public boolean isTenpoGroupKbnOne(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.kmMileageItems.get(this.kmMileageIndex).getTenpoGroupKbn());
	}

	/**
	 * 売上区分が施術の判定
	 */
	public boolean isSalesKbnSejyutu() {
		return HmConst.KM_SALES_KBN_SEJYUTU.equals(this.kmMileageItems.get(this.kmMileageIndex).getKmSalesKbn());
	}

	/**
	 * 売上区分が店販の判定
	 */
	public boolean isSalesKbnTenpan() {
		return HmConst.KM_SALES_KBN_TENPAN.equals(this.kmMileageItems.get(this.kmMileageIndex).getKmSalesKbn());
	}

	/**
	 * 売上区分が両方の判定
	 */
	public boolean isSalesKbnBoth() {
		return HmConst.KM_SALES_KBN_BOTH.equals(this.kmMileageItems.get(this.kmMileageIndex).getKmSalesKbn());
	}

	/**
	 * 売上高開始がNOT NULL
	 * @return
	 */
	public boolean isNullKmSalesUriS() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmSalesUriS() == null);
	}

	/**
	 * 売上高終了がNOT NULL
	 * @return
	 */
	public boolean isNullKmSalesUriE() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmSalesUriE() == null);
	}

	/**
	 * 来店数開始がNOT NULL
	 * @return
	 */
	public boolean isNullKmComeCountS() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmComeCountS() == null);
	}

	/**
	 * 来店数終了がNOT NULL
	 * @return
	 */
	public boolean isNullKmComeCountE() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmComeCountE() == null);
	}

	/**
	 * 円割引がNULL
	 * @return
	 */
	public boolean isNullKmDiscountPrice() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmDiscountPrice() == null);
	}

	/**
	 * ％割引がNOT NULL
	 * @return
	 */
	public boolean isNullKmDiscountPercent() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmDiscountPercent() == null);
	}

	/**
	 * 倍ポイントがNOT NULL
	 * @return
	 */
	public boolean isNullKmPointMulti() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmPointMulti() == null);
	}

	/**
	 * 固定ポイントがNOT NULL
	 * @return
	 */
	public boolean isNullKmPointFix() {

		return (this.kmMileageItems.get(this.kmMileageIndex).getKmPointFix() == null);
	}

	/**
	 * 割引フラグがTRUE
	 * @return
	 */
	public boolean isTrueKmDiscountFlg() {

		return Boolean.TRUE.equals(this.kmMileageItems.get(this.kmMileageIndex).getKmDiscountFlg());
	}

	/**
	 * 付加ポイントフラグがTRUE
	 * @return
	 */
	public boolean isTrueKmPointFlg() {

		return Boolean.TRUE.equals(this.kmMileageItems.get(this.kmMileageIndex).getKmPointFlg());
	}

	/**
	 * 店舗ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTenpoGroupNameSortAscStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType017B1 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 店舗ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTenpoGroupNameSortDescStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType017B1 ) ? "display:inline;" : "display:none;";

	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum017B1 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum017B1;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit017B1;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017B1 = pageLimit;
	}

	/**
	 * 顧客グループがNullまたは0件
	 * @return
	 */
	public boolean isNullKokyakuGroup() {
		Integer[] kokyakuGroup =this.kmMileageItems.get(this.kmMileageIndex).getKokyakuGroup();
		return kokyakuGroup == null || kokyakuGroup.length == 0;
	}

}
