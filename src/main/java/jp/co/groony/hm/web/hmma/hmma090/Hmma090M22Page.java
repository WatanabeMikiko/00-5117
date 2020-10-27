/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RaitenDokiGroupMappingDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * バナー設定-店舗選択画面
 * @author a.satou
 *
 */
public class Hmma090M22Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * バナー画像有無
	 */
	@PageScope
	public boolean attachFileImgBanerImgFlg = false;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090M22Logic hmma090M22Logic;

	/**
	 * POS管理（会社単位）Dao
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090M22";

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
	 * バナー設定 オフィスグループリスト
	 */
	@SubapplicationScope
	public List<ReservationTextManagementDto> officeBanerItems;

	/**
	 * バナー設定 オフィスグループ一覧のインデックス
	 */
	public int officeBanerIndex;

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
	public List<FormListDto> pageLimit090M22Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090M22Index;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * ユーザグループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M22;
	/**
	 * ユーザグループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType090M22;
	/**
	 * ユーザグループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090M22;

	/**
     * テキストバナー
     */
	@SubapplicationScope
    public String textBanerText;

	/**
	 * バナー画像アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile imgBanerImgFile;

	/**
     * バナー画像リンクURL
     */
	@SubapplicationScope
    public String imgBanerLinkUrl;

    /**
     * バナー画像 絶対URL
     */
	@SubapplicationScope
    public String imgBanerImgUrl;

	/**
     * バナー更新日時
     */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
    public Timestamp banerUpdDate;

	/**
	 * 会員ページ予約受付フラグ
	 */
	@PageScope
	public Boolean reservationFlag;

	/**
	 * 店舗DTO
	 */
	@PageScope
	public OfficeDto officeDto;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/**
	 * 非表示スタイル
	 */
	private static final String BTN_NONE = "Btn_none_icon";

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M22;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M22;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M22;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M22;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M22;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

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

//		//画面権限のチェック
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090M22Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//１ページのデータ件数リストの設定
		this.pageLimit090M22Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

    	this.posUserGrpSerch(false);

    	//LM バナー設定店舗一覧
    	this.officeBanerItems = new ArrayList<ReservationTextManagementDto>();

    	// 店舗一覧の取得（ページ単位）
    	this.officeBanerItems = this.hmma090M22Logic.selectBanerList( this );

    	// LM バナー設定店舗一覧の取得（ページ単位）
//    	this.officeBanerItems = this.hmma090M22Logic.selectBanerImgText(this.getHansokuUserDto().getCompanyCd());

    	//LM設定の権限
    	this.hmma090M22Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M22Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "12");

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

		//バナー画像有無
		for(officeBanerIndex = 0; officeBanerIndex < this.officeBanerItems.size(); officeBanerIndex++) {
			if (!GrStr.isBlank(this.officeBanerItems.get(officeBanerIndex).getImgBanerImgUrl())) {
				this.attachFileImgBanerImgFlg = true;
			} else {
				this.attachFileImgBanerImgFlg = false;
			}
		}

		return null;
	}

	/**
	 * 削除
	 * @return
	 * @throws IOException
	 */
	public Class doBanerDelete() throws IOException {

		//削除
		this.hmma090M22Logic.delBaner(this.officeBanerItems, this.officeBanerIndex, this.hansokuUserDto.getCompanyCd(), officeCd, this.hansokuUserDto.getHaUserId());

		return Hmma090M22Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
		if(GrStr.isBlank(this.sortType090M22)){
			//デフォルトソートは表示順の昇順
			this.sortType090M22 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma090M22Logic.selectPosCoGrpAllCnt( this.hansokuUserDto.getTenpoGroupNo() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.officeBanerItems = this.hmma090M22Logic.selectBanerList( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M22 == null ? 0 : this.page090M22;
		this.clkPrevFlg = this.clkPrevFlg090M22 == null ? false : this.clkPrevFlg090M22;
		this.clkNextFlg = this.clkNextFlg090M22 == null ? false : this.clkNextFlg090M22;
		this.clkLastFlg = this.clkLastFlg090M22 == null ? false : this.clkLastFlg090M22;
		this.lastPageNum = this.lastPageNum090M22 == null ? 0 : this.lastPageNum090M22;

		this.page090M22 = null;
		this.clkPrevFlg090M22 = null;
		this.clkNextFlg090M22 = null;
		this.clkLastFlg090M22 = null;
		this.lastPageNum090M22 = null;
	}

	/*----------------------------------------------*/
	/* ソートメソッド								*/
	/*----------------------------------------------*/

	/**
	 * 店舗名ソートボタン
	 * @return
	 */
	public Class doBanerUpdDateSort() {

		//データ検索
		this.sortType090M22 = true == HmConst.SORT_BANER_UPDATE_ASC.equals( this.sortType090M22 ) ? HmConst.SORT_BANER_UPDATE_DESC : HmConst.SORT_BANER_UPDATE_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}


	/**
	 * 店舗名ソートボタン
	 * @return
	 */
	public Class doPosUserGrpNameSort() {

		//データ検索
		this.sortType090M22 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType090M22 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.posUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/**
	 * LM設定画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class doHmma090M4() {

		return Hmma090M4Page.class;
	}

	/**
	 * バナー作成画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class doHmma090M23() {

		if( null == this.officeBanerItems.get( officeBanerIndex ) ) {
			return null;
		}
		ReservationTextManagementDto reservationTextManagementDto =
			this.officeBanerItems.get( officeBanerIndex );

		this.officeCd = reservationTextManagementDto.getOfficeCd();
		this.ofName = reservationTextManagementDto.getOfName();

		return Hmma090M23Page.class;
	}

	/**
	 * バナー作成画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class doAllHmma090M23() {

		if( null == this.officeBanerItems.get( officeBanerIndex ) ) {
			return null;
		}
		this.allSetSW = true;

		return Hmma090M23Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * バナー画像
	 *
	 * @return
	 */
	public String getimgBanerImgSrc() {
		return this.officeBanerItems.get(officeBanerIndex).getImgBanerImgUrl();
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @author a.satou
	 * @return
	 */
	public String getdoBanerDeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090M22Form:officeBanerItems:" + this.officeBanerIndex + ":doBanerDelete');";
		       //linkSubmit('includeChildBody:hmma090M22Form:officeBanerItems:0:doBanerDelete');
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getofficeBanerStyleClass() {

		//奇数行
		return(officeBanerIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;

	}

	/**
	 * 更新日ソートボタン▲（昇順）活性・不活性
	 */
	public String getBanerUpdDateSortAscStyle() {

		// データ検索
		return true == HmConst.SORT_BANER_UPDATE_ASC.equals(this.sortType090M22) ? "display:inline;" : "display:none;";
	}


	/**
	 * 更新日ソートボタン▼（降順）活性・不活性
	 */
	public String getBanerUpdDateSortDescStyle() {

		// データ検索
		return true == HmConst.SORT_BANER_UPDATE_DESC.equals(this.sortType090M22) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals(this.sortType090M22) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getPosUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals(this.sortType090M22) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M22','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M22','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M22','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M22','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090M22','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090M22','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M22Form:pageLimit090M22Items:" + this.pageLimit090M22Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M22Items.get( this.pageLimit090M22Index );

		this.pageLimit090M22 = formListDto.getValue();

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
			this.pageLimit090M22Items.get( this.pageLimit090M22Index );

		if( null == this.pageLimit090M22 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M22 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090M23LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090M22Form:officeBanerItems:" + this.officeBanerIndex + ":doHmma090M23');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090M22Page.class;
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090M22 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M22;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090M22;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M22 = pageLimit;
	}

    /**
	 * 削除ボタン非表示VIEW
	 *
	 * @return
	 */
	public String getdelBtnNoneStyleClass() {
		if (lMServiceFuncEdit) {
			return null;
		} else {
			return BTN_NONE;
		}
	}

	/**
	 * 設定ボタン非表示VIEW
	 *
	 * @return
	 */
	public String getsetBtnNoneStyleClass() {
		if (lMServiceFuncEdit) {
			return null;
		} else {
			return BTN_NONE;
		}
	}

	/**
	 * 一括設定ボタン非表示VIEW
	 *
	 * @return
	 */
	public String getsetAllBtnNoneStyleClass() {
		if (lMServiceFuncEdit) {
			return null;
		} else {
			return BTN_NONE;
		}
	}

    /**
	 * バナー画像リストの有無
	 *
	 * @return
	 */
	public boolean isImgBanerNotFlag() {
		if (this.officeBanerItems.get(this.officeBanerIndex).getImgBanerImgUrl() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * バナー画像呼び出しオンクリック
	 *
	 * @return
	 */
	public String getbanerDivOnclick() {
		return "$('#bannerModal').attr({'src':'" + this.officeBanerItems.get(this.officeBanerIndex).getImgBanerImgUrl() + "'})";
	}
}
