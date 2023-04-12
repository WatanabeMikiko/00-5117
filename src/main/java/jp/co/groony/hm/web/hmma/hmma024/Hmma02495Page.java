/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 特定機材一覧
 * @author h.ikemoto
 *
 */
public class Hmma02495Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 特定機材一覧のIndex
	 */
	@PageScope
	public int specificEquipmentIndex;

	/**
	 * 特定機材一覧
	 */
	@PageScope
	public List<SpecificEquipmentDto> specificEquipmentItems;

	/**
	 * 削除チェックボックスの入力値
	 */
	@PageScope
	public boolean delflg;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02495Items;

	/**
	 * 機材名（検索条件）
	 */
	@PageScope
	public String schSeEquipmentName;

	/**
	 * 略称（検索条件）
	 */
	@PageScope
	public String schSeEquipmentNameShort;

	/**
	 * 頭文字（検索条件）
	 */
	@PageScope
	public String schSeEquipmentNameKashira;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 機材名
	 */
	@SubapplicationScope
	public String seEquipmentName;

	/**
	 * 機材名フリガナ
	 */
	@SubapplicationScope
	public String seEquipmentNameFurigana;

	/**
	 * 機材名略称
	 */
	@SubapplicationScope
	public String seEquipmentNameShort;

	/**
	 * 機材ID（パラメータ用）
	 */
	@SubapplicationScope
	public Integer equipmentId4Param;

	/**
	 * 店舗ごと数量一覧
	 */
	@SubapplicationScope
	public List<SpecificEquipmentQuantityDto> specificEquipmentQuantityItems;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02495;

	/**
	 * 商品管理編集権限フラグ
	 */
	@PageScope
	public boolean authGoodsEdit;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02495;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02495Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02495;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02495;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02495;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02495;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02495;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02495;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02495;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02495;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02495Logic hmma02495Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";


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

    	this.seEquipmentName = null;
    	this.seEquipmentNameFurigana = null;
    	this.seEquipmentNameShort = null;
		this.specificEquipmentQuantityItems = null;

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

		//商品管理編集権限取得
		this.authGoodsEdit = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_EDIT);

		if(this.isTenpo()){

			//１ページのデータ件数リストの設定
			if(null == this.pageLimit02495Items){
				this.pageLimit02495Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}

			if(GrStr.isBlank(this.sortType02495)){
				//デフォルトソートは特定機材名の昇順
				this.sortType02495 = HmConst.SORT_SPECIFIC_EQUIPMENT_ASC;
			}

			if(null == this.specificEquipmentItems){
				//特定機材検索
				this.specificEquipmentSerch(false);
			}
		}

		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {

		//検索キー、絞込みキーの解除
		this.schSeEquipmentNameKashira = null;	//検索キー（頭文字）

		//データ検索
		this.specificEquipmentSerch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ア行)
	 */
	public Class<?> doSerchByKashiraMojiA() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[あいうえおアイウエオ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(カ行)
	 */
	public Class<?> doSerchByKashiraMojiKa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[かきくけこがぎぐげごカキクケコガギグゲゴ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(サ行)
	 */
	public Class<?> doSerchByKashiraMojiSa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[さしすせそざじずぜぞサシスセソザジズゼゾ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(タ行)
	 */
	public Class<?> doSerchByKashiraMojiTa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[たちつてとだぢづでどタチツテトダヂズデド]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ナ行)
	 */
	public Class<?> doSerchByKashiraMojiNa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[なにぬねのナニヌネノ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ハ行)
	 */
	public Class<?> doSerchByKashiraMojiHa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[はひふへほばびぶべぼぱぴぷぺぽハヒフヘホバビブベボパピプペポ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(マ行)
	 */
	public Class<?> doSerchByKashiraMojiMa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[まみむめもマミムメモ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ヤ行)
	 */
	public Class<?> doSerchByKashiraMojiYa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[やゆよヤユヨ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ラ行)
	 */
	public Class<?> doSerchByKashiraMojiRa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[らりるれろラリルレロ]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ワ行)
	 */
	public Class<?> doSerchByKashiraMojiWa() {

		//頭文字検索の共通設定処理
		this.settingSerchByKashira();
		//検索キー（頭文字）セット
		this.schSeEquipmentNameKashira = "[わをんワヲン]";
		// データ検索
		this.specificEquipmentSerch( true );

		return null;
	}

	/**
	 * 頭文字検索の共通設定処理
	 */
	private void settingSerchByKashira(){

		//検索キー、絞込みキーの解除
		this.schSeEquipmentName = null;
		this.schSeEquipmentNameShort = null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void specificEquipmentSerch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02495Logic.selectSpecificEquipmentCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 特定機材一覧の取得（ページ単位）
		this.specificEquipmentItems = this.hmma02495Logic.selectSpecificEquipment(this);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02495 == null ? 0 : this.page02495;
		this.clkPrevFlg = this.clkPrevFlg02495 == null ? false : this.clkPrevFlg02495;
		this.clkNextFlg = this.clkNextFlg02495 == null ? false : this.clkNextFlg02495;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02495 == null ? false : this.clkPrevBlockFlg02495;
		this.clkNextBlockFlg = this.clkNextBlockFlg02495 == null ? false : this.clkNextBlockFlg02495;
		this.clkLastFlg = this.clkLastFlg02495 == null ? false : this.clkLastFlg02495;
		this.lastPageNum = this.lastPageNum02495 == null ? 0 : this.lastPageNum02495;

		this.page02495 = null;
		this.clkPrevFlg02495 = null;
		this.clkNextFlg02495 = null;
		this.clkPrevBlockFlg02495 = null;
		this.clkNextBlockFlg02495 = null;
		this.clkLastFlg02495 = null;
		this.lastPageNum02495 = null;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		int cnt = this.hmma02495Logic.deleteEquipment(this.specificEquipmentItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.specificEquipmentSerch(true);

		return null;
	}

	/**
	 * 特定機材追加
	 * @return
	 */
	public Class<?> doHmma02496(){
		return Hmma02496Page.class;
	}

	/**
	 * 特定機材並び替え
	 * @return
	 */
	public Class<?> doHmma024A3(){
		return Hmma024A3Page.class;
	}
	/**
     *月会費制-購入一覧画面遷移
     * @return
     */
    public Class<?> doHmma024E5() {
        return Hmma024E5Page.class;
    }
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma02495Page.class;
	}

	/**
	 * 特定機材詳細画面遷移
	 * @return
	 */
	public Class<?> doHmma02498() {

		//パラメータの設定
		this.equipmentId4Param = this.specificEquipmentItems.get(this.specificEquipmentIndex).getEquipmentId();

		return Hmma02498Page.class;
	}

	/**
	 * 特定機材名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doEquipmentNameSort() {

		// データ検索
		this.sortType02495 = true == HmConst.SORT_SPECIFIC_EQUIPMENT_ASC.equals( this.sortType02495 ) ? HmConst.SORT_SPECIFIC_EQUIPMENT_DESC : HmConst.SORT_SPECIFIC_EQUIPMENT_ASC;
		this.specificEquipmentSerch( true );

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
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma02498LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02495Form:specificEquipmentItems:" + this.specificEquipmentIndex + ":doHmma02498');";

	}

	/**
	 * 特定機材名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getEquipmentNameSortAscStyle(){

		return true == HmConst.SORT_SPECIFIC_EQUIPMENT_ASC.equals( this.sortType02495 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 特定機材名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getEquipmentNameSortDescStyle(){

		return true == HmConst.SORT_SPECIFIC_EQUIPMENT_DESC.equals( this.sortType02495 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEquipmentrowStyleClass() {
		return (specificEquipmentIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02495 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02495;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02495;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02495 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02495','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02495','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024('02495','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024('02495','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02495','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02495','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02495Form:pageLimit02495Items:" + this.pageLimit02495Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02495Items.get( this.pageLimit02495Index );

		this.pageLimit02495 = formListDto.getValue();

		//再検索
		this.specificEquipmentSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02495Items.get( this.pageLimit02495Index );

		if( null == this.pageLimit02495 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02495 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 特定機材名
	 *
	 * @return
	 */
	public String getcolSeEquipmentName() {

		return specificEquipmentItems.get(specificEquipmentIndex).getSeEquipmentName();
	}

	/**
	 * 特定機材追加ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02496LinkClass() {

		if (this.authGoodsEdit) {
			return "btn btn_10c fleft mr10 bold";
		} else {
			return "btn btn_10c_disabled fleft mr10 bold";
		}

	}

	/**
	 * 特定機材並び替えボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02401LinkClass() {

		if (this.authGoodsEdit) {
			return "btn btn_10c fleft mr10 bold";
		} else {
			return "btn btn_10c_disabled fleft mr10 bold";
		}

	}

	/**
	 * 特定機材追加のdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02496Disabled() {

		//権限チェック
		if(this.authGoodsEdit){
			return false;
		}
		return true;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma024A3Disabled() {

		//権限チェック
		if(this.authGoodsEdit){
			return false;
		}
		return true;
	}


}

