package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ShiftPatternDto;

/**
 * シフトパターン登録
 *
 * @author ube
 */
public class Hmma090B4Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090B4";

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * シフトパターン一覧
	 */
	@SubapplicationScope
	public List<ShiftPatternDto> shiftPatternItems;

	/**
	 * シフトパターン一覧 インデックス
	 */
	@PageScope
	public Integer shiftPatternIndex;

	/**
	 * シフトパターンコード
	 */
	@PageScope
	public Integer shift_pattern_cd;

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer company_cd;

	/**
	 * シフトパターン名
	 */
	@PageScope
	public String shift_pattern_nm;

	/**
	 * パターン色マップコード
	 */
	@PageScope
	public Integer color_map_cd;

	/**
	 * パターン色名
	 */
	@PageScope
	public String shift_color_nm;

	/**
	 * 並び順
	 */
	@PageScope
	public Integer disp_order;

	/**
	 * 出勤時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp work_start_time;

	/**
	 * 出勤時刻（表示用）
	 */
	@PageScope
	public String work_start_timeText;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp work_end_time;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp impossible_first_start_time;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp impossible_first_end_time;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp impossible_second_start_time;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp impossible_second_end_time;

	/**
	 * 休憩開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_start_time;

	/**
	 * 休憩終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_end_time;

	/**
	 * 休憩開始時間2
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_start_time2;

	/**
	 * 休憩終了時間2
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_end_time2;

	/**
	 * 休憩開始時間3
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_start_time3;

	/**
	 * 休憩終了時間3
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp rest_end_time3;

	/**
	 * 折衝・その他開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp other_start_time;

	/**
	 * 折衝・その他終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp other_end_time;

	/**
	 * 休憩時間
	 */
	@PageScope
	public Integer break_minutes;

	/**
	 * 休憩時間2
	 */
	@PageScope
	public Integer break_minutes2;

	/**
	 * 休憩時間3
	 */
	@PageScope
	public Integer break_minutes3;

	/**
	 * 出勤前残業
	 */
	@PageScope
	public boolean morning_overtime;

	/**
	 * 退勤後残業
	 */
	@PageScope
	public boolean evening_overtime;


	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090B4Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090B4Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090B4;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090B4;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090B4;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090B4;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090B4;

	/**
	 * 次へクリックフラグ
	 */
	public Boolean clkNextFlg090B4;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum090B4;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧ソートタイプ
	 */
	@SubapplicationScope
	public String sortType090B4;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * シフトパターンDTO
	 */
	@RedirectScope
	public ShiftPatternDto targetShiftPatternDto;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B4Logic hmma090B4Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// デフォルトソートタイプ設定
		if (StringUtils.isBlank(this.sortType090B4)) {
			this.sortType090B4 = HmConst.SORT_STMG_OFFICE_NAME_ASC;
		}

		// 検索
		this.serch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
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
		this.pageLimit090B4Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma090B4Logic.getShiftPatternCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 表示データ取得
		this.shiftPatternItems = this.hmma090B4Logic.getShiftPatternItems(this, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {

		this.page = this.page090B4 == null ? 0 : this.page090B4;
		this.clkPrevFlg = this.clkPrevFlg090B4 == null ? false : this.clkPrevFlg090B4;
		this.clkNextFlg = this.clkNextFlg090B4 == null ? false : this.clkNextFlg090B4;
		this.clkLastFlg = this.clkLastFlg090B4 == null ? false : this.clkLastFlg090B4;
		this.lastPageNum = this.lastPageNum090B4 == null ? 0 : this.lastPageNum090B4;

		this.page090B4 = null;
		this.clkPrevFlg090B4 = null;
		this.clkNextFlg090B4 = null;
		this.clkLastFlg090B4 = null;
		this.lastPageNum090B4 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090B4Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090B4','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090B4','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090B4Items.get( this.pageLimit090B4Index );

		if( null == this.pageLimit090B4 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090B4 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
			this.pageLimit090B4Items.get( this.pageLimit090B4Index );

		this.pageLimit090B4 = formListDto.getValue();

		//再検索
		this.serch(false);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090B4Form:pageLimit090B4Items:" + this.pageLimit090B4Index + ":doSelectPageLimit');";
	}



	/**
	 * 削除ボタンクリック
	 *
	 * @return
	 */
	public Class<?> doDelete() {

		// ページ遷移情報を設定
		this.setPageMoveInfo(true);

		// 削除
		this.hmma090B4Logic.delShiftPattern(this.shiftPatternItems
				.get(this.shiftPatternIndex));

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
		return "if(confirm('登録済みシフトも削除されますが、よろしいですか？')) { linkSubmit('includeChildBody:hmma090B4Form:shiftPatternItems:"
				+ this.shiftPatternIndex + ":doDelete'); }";
	}

	/**
	 * 編集ボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma090B6LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090B4Form:shiftPatternItems:"
				+ this.shiftPatternIndex + ":doHmma090B6');";
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	public Class<?> doHmma090B5() {

		return Hmma090B5Page.class;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class<?> doHmma090B6() {

		this.targetShiftPatternDto = this.shiftPatternItems.get(this.shiftPatternIndex);
		return Hmma090B6Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ（対応不可能商品）
	 *
	 * @return　cssのクラス名
	 */
	public String getShiftpatternrowsStyleClass() {
		return (this.shiftPatternIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT
				: null;
	}

	/**
	 * 休憩開始・終了時間がNOT NULL
	 * @return
	 */
	public boolean isRest_time() {
		return (this.rest_start_time != null || this.rest_end_time != null );
	}

	/**
	 * 休憩開始2・終了時間2がNOT NULL
	 * @return
	 */
	public boolean isRest_time2() {
		return (this.rest_start_time2 != null || this.rest_end_time2 != null );
	}

	/**
	 * 休憩開始3・終了時間3がNOT NULL
	 * @return
	 */
	public boolean isRest_time3() {
		return (this.rest_start_time3 != null || this.rest_end_time3 != null );
	}

	/**
	 * 折衝・その他開始・終了時間がNOT NULL
	 * @return
	 */
	public boolean isOther_time() {
		return (this.other_start_time != null || this.other_end_time != null );
	}

	/**
	 * 予約不可開始・終了時間1がNOT NULL
	 * @return
	 */
	public boolean isImpossible_first_time() {
		return (this.impossible_first_start_time != null || this.impossible_first_end_time != null );
	}

	/**
	 * 予約不可開始・終了時間2がNOT NULL
	 * @return
	 */
	public boolean isImpossible_second_time() {
		return (this.impossible_second_start_time != null || this.impossible_second_end_time != null );
	}

	/**
	 * 休憩開始時間1がNOT NULL
	 * @return
	 */
//	public boolean isImpossible_first_start_time() {
//
//		return (this.impossible_first_start_time == null);
//	}

	/**
	 * 休憩終了時間1がNOT NULL
	 * @return
	 */
//	public boolean isImpossible_first_end_time() {
//
//		return (this.impossible_first_end_time == null);
//	}

	/**
	 * 休憩開始時間2がNOT NULL
	 * @return
	 */
//	public boolean isImpossible_second_start_time() {
//
//		return (this.impossible_second_start_time == null);
//	}

	/**
	 * 休憩終了時間2がNOT NULL
	 * @return
	 */
//	public boolean isImpossible_second_end_time() {
//
//		return (this.impossible_second_end_time == null);
//	}

	/**
	 * 休憩時間がNOT NULL
	 * @return
	 */
	public boolean isBreakMinutesDisp() {
		return (this.break_minutes != null);
	}

	/**
	 * 休憩時間2がNOT NULL
	 * @return
	 */
	public boolean isBreakMinutesDisp2() {
		return (this.break_minutes2 != null);
	}

	/**
	 * 休憩時間3がNOT NULL
	 * @return
	 */
	public boolean isBreakMinutesDisp3() {
		return (this.break_minutes3 != null);
	}

	/**
	 * 店舗ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTenpoGroupNameSortAscStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_ASC.equals( this.sortType090B4 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 店舗ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTenpoGroupNameSortDescStyle(){

		return true == HmConst.SORT_STMG_OFFICE_NAME_DESC.equals( this.sortType090B4 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * シフトカラースタイルダイナミックプロパティ
	 * @return
	 */
	public String getShiftColorPatternStyle() {
		ShiftPatternDto shiftPatternDto = this.shiftPatternItems.get(this.shiftPatternIndex);

		StringBuffer sbStyle = new StringBuffer("width:20px; height:16px; ");
		sbStyle.append("background-color:");
		sbStyle.append(shiftPatternDto.getBackground_color_cd());
		sbStyle.append(";");
		sbStyle.append(" float:left; border: solid 1px #A9A9A9");
		return sbStyle.toString();
	}

	/**
	 * スタッフの休日設定
	 * @return Class
	 */
	public Class<?> doHmma09086() {
		return Hmma09087Page.class;
	}

//	/**
//	 * シフトカスタマイズ判定を設定
//	 * @return
//	 */
//	public boolean isCustomizeShift() {
//		String hmmaCustomizeShift =
//			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_SHIFT);
//
//		if (HmConst.HM_CUSTOMIZE_SHIFT_ON.equals(hmmaCustomizeShift)) {
//			return true;
//		}
//		return false;
//	}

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
		this.pageNum090B4 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090B4;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit090B4;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090B4 = pageLimit;
	}

}
