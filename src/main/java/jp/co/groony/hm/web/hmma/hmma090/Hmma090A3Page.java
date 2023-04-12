package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02400Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02404Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02405Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02420Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02421Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02422Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02440Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02474Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02495Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma024E5Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品工程設定 店舗一覧
 * @author shirokawa
 */
public class Hmma090A3Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗一覧
	 */
	@PageScope
	public List<OfficeDto> officeItems;
	/**
	 * 店舗一覧インデックス
	 */
	@PageScope
	public int officeIndex;
	/**
	 * オフィスコード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 一括設定フラグ（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public boolean allTenpoFlg;

	/**
	 * 選択オフィスコード（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public Integer selectOfficeCd;

	/**
	 * 単独店舗フラグ（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public boolean singleOfficeFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090A3;
	/**
	 * 店舗一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit090A3;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090A3Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090A3Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page090A3;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg090A3;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum090A3;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg090A3;
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg090A3;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090A3Logic hmma090A3Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A3";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090A3Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		this.serch(false);

		this.isbackBtnFlg = false;
		// 店舗が1店舗しかないとき
		if(this.allDataCnt == 1 && this.officeItems != null && this.officeItems.size() == 1){

			this.isbackBtnFlg = true;

			//一括設定フラグfalse（店舗毎の設定）
			this.allTenpoFlg = false;

			//編集が押された行のオフィスコードを取得し選択オフィスコードに入れる
			this.selectOfficeCd = this.officeItems.get(0).getOfficeCd();

			this.singleOfficeFlg = true;

			//店舗別の商品工程設定に遷移
			return Hmma090A4Page.class;

		} else {
			this.singleOfficeFlg = false;
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090A3Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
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

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit090A3Items){
			this.pageLimit090A3Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		return null;
	}

	/**
	 * 店舗一覧
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma090A3Logic.selectOfficeCount(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 商品一覧の取得（ページ単位）
		this.officeItems = this.hmma090A3Logic.selectOffice(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * 一括の商品工程設定に遷移
	 * @return
	 */
	public Class doHmma090A4All(){

		//一括設定フラグfalse（店舗毎の設定）
		this.allTenpoFlg = true;

		//編集が押された行のオフィスコードを取得し選択オフィスコードに入れる
		this.selectOfficeCd = null;

		//店舗別の商品工程設定に遷移
		return Hmma090A4Page.class;
	}

	/**
	 * 店舗別の商品工程設定に遷移
	 * @return
	 */
	public Class doHmma090A4Tenpo(){

		//一括設定フラグfalse（店舗毎の設定）
		this.allTenpoFlg = false;

		//編集が押された行のオフィスコードを取得し選択オフィスコードに入れる
		this.selectOfficeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		//店舗別の商品工程設定に遷移
		return Hmma090A4Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage(){
		//検索
		this.serch(false);
		return null;
	}

	/**
	 * 表示件数選択時処理
	 *@return
	 */
	public Class doSelectPageLimit(){
		FormListDto formListDto =
			this.pageLimit090A3Items.get( this.pageLimit090A3Index );

		this.pageLimit090A3 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {
		this.page = this.page090A3 == null ? 0 : this.page090A3;
		this.clkPrevFlg = this.clkPrevFlg090A3 == null ? false : this.clkPrevFlg090A3;
		this.clkNextFlg = this.clkNextFlg090A3 == null ? false : this.clkNextFlg090A3;
		this.clkLastFlg = this.clkLastFlg090A3 == null ? false : this.clkLastFlg090A3;
		this.lastPageNum = this.lastPageNum090A3 == null ? 0 : this.lastPageNum090A3;

		this.page090A3 = null;
		this.clkPrevFlg090A3 = null;
		this.clkNextFlg090A3 = null;
		this.clkLastFlg090A3 = null;
		this.lastPageNum090A3 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum090A3 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum090A3;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit090A3;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090A3 = pageLimit;
	}

	/**
	 * 商品一覧
	 * @return
	 */
	public Class<?> doHmma02400(){
		return Hmma02400Page.class;
	}
	   /**
     *画面遷移
     * @return
     */
    public Class<?> doHmma024E5() {
        return Hmma024E5Page.class;
    }
	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}
	/**
	 * 原材料グループ
	 * @return
	 */
	public Class<?> doHmma02421(){
		return Hmma02421Page.class;
	}

	/**
	 * 原材料
	 * @return
	 */
	public Class<?> doHmma02422(){
		return Hmma02422Page.class;
	}

	/**
	 * 在庫管理
	 * @return
	 */
	public Class<?> doHmma02440(){
		return Hmma02440Page.class;
	}

	/**
	 * チケット管理
	 * @return
	 */
	public Class<?> doHmma02474(){
		return Hmma02474Page.class;
	}

	/**
	 * 特定機材管理
	 * @return
	 */
	public Class<?> doHmma02495(){
		return Hmma02495Page.class;
	}

	/**
	 * 商品工程設定画面 遷移
	 * @return
	 */
	public Class<?> doHmma090A3(){
		return Hmma090A3Page.class;
	}

	/**
	 * 商品インポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02404(){
		return Hmma02404Page.class;
	}

	/**
	 * 商品エクスポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02405() {
		return Hmma02405Page.class;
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

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOfficerowStyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 編集ボタンのオンクリック
	 * @return
	 */
	public String getDoHmma090A4LinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090A3Form:officeItems:" + this.officeIndex + ":doHmma090A4Tenpo')";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090A3','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get( this.pageIndex );

		return "movePage090('090A3','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090A3Form:pageLimit090A3Items:" + this.pageLimit090A3Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit090A3Items.get( this.pageLimit090A3Index );

		if( null == this.pageLimit090A3 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090A3 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 商品グループの権限フラグ
	 */
	public boolean isHmma02420AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02420", "hmma_hmma024_hmma02420");
	}

	/**
	 * 在庫管理の権限フラグ
	 */
	public boolean isHmma02440AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02440", "hmma_hmma024_hmma02440");
	}

	/**
	 * 商品のインポートの権限フラグ
	 */
	public boolean isHmma02404AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02404", "hmma_hmma024_hmma02404");
	}

	/**
	 * 商品のエクスポートの権限フラグ
	 */
	public boolean isHmma02405AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02405", "hmma_hmma024_hmma02405");
	}

}
