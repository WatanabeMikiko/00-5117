/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

/**
 * 担当者表示順 店舗選択 画面
 * @author abe
 *
 */
public class Hmma09083Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09083";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09083Logic hmma09083Logic;

	/**
	 * 店舗一覧のIndex
	 */
	@PageScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 */
	@PageScope
	public List<OfficeDto> officeItems;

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
	 * スタッフ数
	 */
	@PageScope
	public Integer ptCnt;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09083Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09083Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09083;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09083;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09083;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09083;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09083;

	/**
	 * スタッフ表示順 店舗一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09083;
	/**
	 * スタッフ表示順 店舗一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType09083;
	/**
	 * スタッフ表示順 店舗一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit09083;
	/**
	 * 年
	 */
	@SubapplicationScope
	public String year;
	/**
	 * 月
	 */
	@Required
	@SubapplicationScope
	public String month;
	/**
	 * 担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma09083Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//c_paramからパラメータ参照
    	this.customizeShiftFlg = this.isCustomizeShift();

    	this.prevHmma09083Flg = false;

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			// 検索
			this.searchOfficeItems(false);

		}

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param 初期ページフラグ
	 */
	private void searchOfficeItems(boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09083Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		if(GrStr.isBlank(this.sortType09083)){
			// デフォルトソートは表示順（昇順）
			this.sortType09083 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt = this.hmma09083Logic.selectCntByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 店舗一覧の取得（ページ単位）
		this.officeItems = this.hmma09083Logic.selectOfficeByTenpoGroupNo(this.hansokuUserDto.getTenpoGroupNo(), this.sortType09083, this.dispCntFrom, this.dispCntTo);

	}

	/*----------------------------------------------*/
	/* 店舗名ソート									*/
	/*----------------------------------------------*/
	/**
	 * 店舗名ソート（昇順・降順）ボタン処理
	 * @return Class
	 */
	public Class<?> doOfficeNameSort() {

		// データ検索
		this.sortType09083 = true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType09083 ) ? HmConst.SORT_OF_SORT_NO_DESC : HmConst.SORT_OF_SORT_NO_ASC;
		this.searchOfficeItems( true );

		return null;
	}

	/**
	 * 店舗名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortAscStyle(){

		return true == HmConst.SORT_OF_SORT_NO_ASC.equals( this.sortType09083 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 店舗名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * @return スタイル文字列
	 */
	public String getOfficeNameSortDescStyle(){

		return true == HmConst.SORT_OF_SORT_NO_DESC.equals( this.sortType09083 ) ? "display:inline;" : "display:none;";
	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/
	/**
	 * スタッフ管理
	 * @return Class
	 */
	public Class<?> doHmma09081() {
		return Hmma09081Page.class;
	}

	/**
	 * スタッフ表示順 店舗一覧
	 * @return Class
	 */
	public Class<?> doHmma09083() {
		return Hmma09083Page.class;
	}

	/**
	 * スタッフ表示順 登録
	 * @return Class
	 */
	public Class<?> doHmma09084() {
		// オフィスコード
		this.officeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		// 店舗名
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

		return Hmma09084Page.class;
	}

	/**
	 * スタッフの休日設定
	 * @return Class
	 */
	public Class<?> doHmma09086() {
		// オフィスコード
		this.officeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		// 店舗名
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

		//c_paramからパラメータ参照
    	this.customizeShiftFlg = this.isCustomizeShift();
    	// true:シフト設定 新パターンを利用
    	if(this.customizeShiftFlg) {
    		return Hmma09087Page.class;
    	// false:シフト設定 旧パターンを利用
    	} else {
    		return Hmma09086Page.class;
    	}
	}

	/**
	 * シフトパターン設定
	 * @return
	 */
	@Override
	public Class<?> doHmma090B4() {
		this.prevHmma09083Flg = true;
		return Hmma090B4Page.class;
	}

	/**
	 * シフトパターンのインポート
	 * @return Class
	 */
	@Override
	public Class<?> doHmma090C4() {
		// 店舗コード
		this.officeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		// 店舗名
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

    	this.prevHmma09083Flg = true;

		Calendar calendar = Calendar.getInstance();
		this.year = String.valueOf(calendar.get(Calendar.YEAR));
		this.month = String.valueOf(calendar.get(Calendar.MONTH)+1);

		this.targetStaffNames = new ArrayList<FormListDto>();

		// 担当者名の取得
		List<HansokuUserDto> staffInfoList = hmma09083Logic.selectStaffNames(this.hansokuUserDto.getCompanyCd(), officeCd);

		if (staffInfoList != null
				&& staffInfoList.size() > 0) {
			for (int i = 0; i < staffInfoList.size(); i++){
				// ダイアログへ引き継ぐ担当者リスト
				targetStaffNames.add(
						new FormListDto(
								staffInfoList.get(i).getHaUserName(),
								staffInfoList.get(i).getHaUserId()));
			}
		}

		return Hmma090C4Page.class;
	}

	/**
	 * シフト表のエクスポート
	 * @return Class
	 */
	@Override
	public Class<?> doHmma090C8() {
		// 店舗コード
		this.officeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		// 店舗名
		this.ofName = this.officeItems.get(this.officeIndex).getOfName();

    	this.prevHmma09083Flg = true;

		Calendar calendar = Calendar.getInstance();
		this.year = String.valueOf(calendar.get(Calendar.YEAR));
		this.month = String.valueOf(calendar.get(Calendar.MONTH)+1);

		return Hmma090C8Page.class;
	}

	/**
	 * 全店スタッフ表示順 スタッフ一覧
	 * @return Class
	 */
	public Class<?> doHmma090N0() {
		return Hmma090N0Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * スタッフの並び替えボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma09084LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09083Form:officeItems:" + this.officeIndex + ":doHmma09084');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getofficeRowColorStyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * スタッフの休日設定ボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma09086LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09083Form:officeItems:" + this.officeIndex + ":doHmma09086');";
	}

	/**
	 * シフトパターンのインポートボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma090C4LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09083Form:officeItems:" + this.officeIndex + ":doHmma090C4');";
	}

	/**
	 * シフト表のエクスポートボタン オンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getdoHmma090C8LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09083Form:officeItems:" + this.officeIndex + ":doHmma090C8');";
	}

	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/
	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page09083 == null ? 0 : this.page09083;
		this.clkPrevFlg = this.clkPrevFlg09083 == null ? false : this.clkPrevFlg09083;
		this.clkNextFlg = this.clkNextFlg09083 == null ? false : this.clkNextFlg09083;
		this.clkLastFlg = this.clkLastFlg09083 == null ? false : this.clkLastFlg09083;
		this.lastPageNum = this.lastPageNum09083 == null ? 0 : this.lastPageNum09083;

		this.page09083 = null;
		this.clkPrevFlg09083 = null;
		this.clkNextFlg09083 = null;
		this.clkLastFlg09083 = null;
		this.lastPageNum09083 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma09083Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum09083 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum09083;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit09083;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09083 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return JavaScript文字列
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09083','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get( this.pageIndex );

		return "movePage090('09083','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit09083Items.get( this.pageLimit09083Index );

		if( null == this.pageLimit09083 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit09083 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return  "linkSubmit('includeChildBody:hmma09083Form:pageLimit09083Items:" + this.pageLimit09083Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @return Class
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit09083Items.get( this.pageLimit09083Index );

		this.pageLimit09083 = formListDto.getValue();

		// 再検索
		this.searchOfficeItems(true);

		return null;
	}

	/**
	 * シフトカスタマイズ判定を設定
	 * @return
	 */
	public boolean isCustomizeShift() {
		String hmmaCustomizeShift =
			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_SHIFT);

		if (HmConst.HM_CUSTOMIZE_SHIFT_OFF.equals(hmmaCustomizeShift)) {
			return false;
		}
		return true;
	}

	/**
	 * スタッフ表示順カスタマイズ
	 * @return
	 */
	public boolean isSpredUserDispOrder() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.SPREAD_USER_DISP_ORDER));
	}

	/*----------------------------------------------*/
	/* レイアウト									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return HMMAレイアウトHTML 文字列
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
