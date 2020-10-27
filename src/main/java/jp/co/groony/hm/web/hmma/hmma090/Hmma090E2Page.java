package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 予約管理アラート設定
 * @author ikemoto
 */
public class Hmma090E2Page extends Hmma090Page{
/*-----------------------------------------------*/
/*-画面入力項目									-*/
/*-----------------------------------------------*/

/*-----------------------------------------------*/
/*-画面表示項目									-*/
/*-----------------------------------------------*/
	/**
	 * ログイン者所属
	 */
	@SubapplicationScope
	public String attachName;

	/**
	 * 店舗インデックス
	 */
	@PageScope
	public int posSystemManageIndex;

	/**
	 * 予約管理アラート設定リスト
	 */
	@PageScope
	public List<PosSystemManageDto> posSystemManageItems;

	/**
	 * 予約管理満席アラート：true 有
	 */
	public boolean psmAlertSeatFull;
	/**
	 * 予約管理スタッフ休日アラート：true 有
	 */
	public boolean psmAlertStaffHoliday;
	/**
	 * 予約管理スタッフ予約可能時間外アラート：true 有
	 */
	public boolean psmAlertStaffTime;
	/**
	 * 予約管理スタッフ対応不可能商品アラート：true 有
	 */
	public boolean psmAlertStaffGoods;
	/**
	 * 予約管理特定機材最大数超過アラート：true 有
	 */
	public boolean psmAlertMaxEquipment;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用店舗名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 所属店舗グループ有無フラグ
	 */
	public boolean officeFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090E2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090E2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090E2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090E2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090E2;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090E2;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090E2Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090E2Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090E2;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;


/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090E1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090E2Logic hmma090E2Logic;

/*-----------------------------------------------*/
/*-メソッド										-*/
/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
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
			this.hmma090E2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.search(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 *
	 * @param initPageFlg
	 */
	public void search(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090E2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma090E2Logic.getPosSystemManageCnt(this.getHansokuUserDto());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if(this.getHansokuUserDto().getTenpoGroupNo() == null){
			this.officeFlg = false;
		}else{
			this.officeFlg = true;
			this.attachName = this.hmma090E2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());
			//予約管理アラート設定リストの取得
			this.posSystemManageItems = this.hmma090E2Logic.getPosSystemManage(this);
		}
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090E2Items.get( this.pageLimit090E2Index );

		this.pageLimit090E2 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090E2Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090E2 == null ? 0 : this.page090E2;
		this.clkPrevFlg = this.clkPrevFlg090E2 == null ? false : this.clkPrevFlg090E2;
		this.clkNextFlg = this.clkNextFlg090E2 == null ? false : this.clkNextFlg090E2;
		this.clkLastFlg = this.clkLastFlg090E2 == null ? false : this.clkLastFlg090E2;
		this.lastPageNum = this.lastPageNum090E2 == null ? 0 : this.lastPageNum090E2;

		this.page090E2 = null;
		this.clkPrevFlg090E2 = null;
		this.clkNextFlg090E2 = null;
		this.clkLastFlg090E2 = null;
		this.lastPageNum090E2 = null;
	}

	/**
	 * 設定するボタン
	 * @return
	 */
	public Class doSetCancelCountKbn() {
		this.hmma090E2Logic.update(this.posSystemManageItems,this.getHansokuUserDto().getHaUserId());
		FacesMessageUtil.addInfoMessage("Iapp1974");
		return null;
	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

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

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 色変え
	 */
	public String getPosSystemManageRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.posSystemManageIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090E2','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090E2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090E2Items.get( this.pageLimit090E2Index );

		if( null == this.pageLimit090E2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090E2 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return 	"linkSubmit('includeChildBody:hmma090E2Form:pageLimit090E2Items:" + this.pageLimit090E2Index + ":doSelectPageLimit');";
	}
	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090E2 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090E2;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090E2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090E2 = pageLimit;
	}

    /**
     * 一括設定の表示有無
     * @return
     */
    public boolean isIkkatuAble() {
    	if (this.allDataCnt > 1) {
    		return true;
    	} else {
    		return false;
    	}
    }
}
