/**
 *
 */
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

/**
 * 顧客詳細：顧客マイレージG表示
 * @author tamura
 *
 */
public class Hmma017B4Page extends Hmma017Page{

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017B4";

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * マイレージ一覧
	 */
	@SubapplicationScope
	public List<KokyakuMileageDto> kmMileageItems;

	/**
	 * マイレージ一覧のIndex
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
	 * 売上区分
	 */
	@PageScope
	public String kmSalesKbn;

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
	public List<FormListDto> pageLimit017B4Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit017B4Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit017B4;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page017B4;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg017B4;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum017B4;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg017B4;

	/**
	 * 次へクリックフラグ
	 */
	public Boolean clkNextFlg017B4;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum017B4;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧ソートタイプ
	 */
	@SubapplicationScope
	public String sortType017B4;

	/**
	 * 顧客マイレージ№
	 */
	@SubapplicationScope
	public Integer kyaMileageNo;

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
	public transient Hmma017B4Logic hmma017B4Logic;

	/*----------------------------------------------*/
	/* メソッド											*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws IOException,Exception{

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.kyaMileageNo) {
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		// デフォルトソートタイプ設定
		if (StringUtils.isBlank(this.sortType017B4)) {
			this.sortType017B4 = HmConst.SORT_STMG_OFFICE_NAME_ASC;
		}

		// 検索
		this.serch(false);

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
		this.setAuthority();

		return null;
	}

	/**
	 * 検索
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit017B4Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma017B4Logic.getKmMileageCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 表示データ取得
		this.kmMileageItems = this.hmma017B4Logic.getKmMileageItems(this, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page017B4 == null ? 0 : this.page017B4;
		this.clkPrevFlg = this.clkPrevFlg017B4 == null ? false : this.clkPrevFlg017B4;
		this.clkNextFlg = this.clkNextFlg017B4 == null ? false : this.clkNextFlg017B4;
		this.clkLastFlg = this.clkLastFlg017B4 == null ? false : this.clkLastFlg017B4;
		this.lastPageNum = this.lastPageNum017B4 == null ? 0 : this.lastPageNum017B4;

		this.page017B4 = null;
		this.clkPrevFlg017B4 = null;
		this.clkNextFlg017B4 = null;
		this.clkLastFlg017B4 = null;
		this.lastPageNum017B4 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma017B4Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('017B4','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('017B4','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit017B4Items.get( this.pageLimit017B4Index );

		if( null == this.pageLimit017B4 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit017B4 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
			this.pageLimit017B4Items.get( this.pageLimit017B4Index );

		this.pageLimit017B4 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma017B4Form:pageLimit017B4Items:" + this.pageLimit017B4Index + ":doSelectPageLimit');";
	}

	/**
	 * 店舗ソートボタン処理
	 * @return
	 */
	public Class doTenpoGroupNameSort() throws Exception {

		// ページ遷移情報を設定
		this.setPageMoveInfo(true);

		// ソートタイプ変更
		this.sortType017B4= true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType017B4 ) ? HmConst.SORT_STMG_OFFICE_NAME_DESC : HmConst.SORT_STMG_OFFICE_NAME_ASC;

		// 顧客マイレージ一覧設定
		this.kmMileageItems = this.hmma017B4Logic.getKmMileageItems(this, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		return null;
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
	 * 店舗グループ区分が単独店舗
	 * @return
	 */
	public boolean isTenpoGroupKbnOne(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.kmMileageItems.get(kmMileageIndex).getTenpoGroupKbn());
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

		return true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType017B4 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 店舗ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTenpoGroupNameSortDescStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType017B4 ) ? "display:inline;" : "display:none;";

	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum017B4 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum017B4;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit017B4;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit017B4 = pageLimit;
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

