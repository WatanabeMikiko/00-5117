/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HPBReservationDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

/**
 * Error Message Screen
 *
 * @author Lalit
 * @author Sumukha
 * @param <HPBReservationDto>
 */

public class Hmma02808Page extends Hmma028Page {
	/**
	 * 事務所名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schOfNameItems;

	/**
	 * エラー予約リスト
	 */
	static List<HPBReservationDto> getReservationHPBDtoList;

	/*
	 * SchOfficeName
	 */
	@SubapplicationScope
	public String schOfName;

	/**
	 * 同期日from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schHpbSyncDateFrom;

	/**
	 * 同期日to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schHpbSyncDateTo;

	/*
	 * SchErrormessage
	 */
	@SubapplicationScope
	public String schErrormessage;

	/*
	 * SchKyaName
	 */
	@SubapplicationScope
	public String schKyaName;

	/**
	 * 予約日from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schReservationDateFrom;

	/**
	 * 予約日to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schReservationDateTo;
	
	/**
	 * 予約エラー日from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schHpbErrorDateFrom;

	/**
	 * 予約エラー日to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp schHpbErrorDateTo;

	/**
	 * ReservationsStartTime
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp schReservationStartTime;

	/**
	 * ReservationsEndTime
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp schReservationEndTime;

	/**
	 * SchHaUserName
	 */
	@SubapplicationScope
	public String schHaUserName;

	/**
	 * SchKyaPublicKaiinNo
	 */
	@SubapplicationScope
	public String schKyaPublicKaiinNo;

	/**
	 * SchRetryCnt
	 */
	@SubapplicationScope
	public Integer schRetryCnt;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 *エラーがある予約のリスト
	 */
	@PageScope
	public List<HPBReservationDto> reservationHPBDtoItems;

	@PageScope
	public int reservationHPBDtoIndex;

	/**
	 * OfficeName
	 */
	@SubapplicationScope
	public String ofName;
	
	/**
	 * cooperationId
	 */
	@SubapplicationScope
	public String cooperationId;

	/**
	 * Sync Date
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp hpbSyncDate;
	
	/**
	 * Sync Date
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp hpbErrorDate;

	/**
	 * 同期日from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp hpbSyncDateFrom;

	/**
	 * 同期日to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp hpbSyncDateTo;

	/**
	 * Error Message
	 */
	@SubapplicationScope
	public String errormessage;

	/**
	 * 予約日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 予約日時from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")
	public Timestamp reservationDateFrom;

	/**
	 * 予約日時to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doSearch")

	/**
	 * 予約日時
	 */
	public Timestamp reservationDateTo;
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp reservationStartTime;
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp reservationEndTime;
	
	/**
	 * エラー削除フラグ
	 */
	@SubapplicationScope
	public boolean setErrorDeleteFlg;
	
	/**
	 * 連携されたデータ隠す
	 */
	@SubapplicationScope
	public boolean setHideLinkedDataFlg;

	/**
	 * 担当者名
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * 顧客名（社名）
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

	/*
	 * Number of time attempt
	 */
	@SubapplicationScope
	public Integer retryCnt;

	/*
	 * BookingCd
	 */

	public Integer schReservationCd;

	/*
	 * TermId
	 */
	public Integer schTermId;

	/*
	 * Office code
	 */
	public Integer schOfficeCd;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit02808Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02808Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02808;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02808;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02808;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02808;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02808;

	/**
	 * 顧客グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02808;

	/**
	 * 顧客グループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02808;

	/**
	 * 顧客グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02808;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 注文リスト
	 */
	@SubapplicationScope
	public HPBReservationDto reservationHPBDto;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02808Logic hmma02808Logic;

	/**
	 * 受信処理対象会社
	 */
	public Integer schCompanyCd;
	
	/**
	 * 同期された予約の合計
	 */
	@PageScope
	public Integer totalSyncedReservations;
	
	/**
	 * 未同期の予約の合計数
	 */
	@PageScope
	public Integer totalUnsyncedReservations;

	/**
	 * 画面ID
	 */
	@PageScope
	public static final String PAGE_ID = "hmma_hmma028_hmma02808";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			// role_item_mapping に画面データ 登録必須
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 購入店舗リスト
		schOfNameItems = hmma02808Logic.getSchOfficeList(this.hansokuUserDto.getCompanyCd());

		// １ページのデータ件数リストの設定
		this.pageLimit02808Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 初期検索時のソート順
		if (GrStr.isBlank(this.sortType02808)) {
			// デフォルトソートは購入日の昇順
			this.sortType02808 = HmConst.SORT_HPB_ERROR_DATE_DESC;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * 
	 * @return
	 */
	public Class prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if (null == reservationHPBDtoItems) {
			errorSearch(false);
		} else {
			errorSearch(true);
		}

		return null;
	}

	/**
	 * 仮売上検索
	 *
	 * @param initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 *
	 * @return Class
	 */
	public Class errorSearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = hmma02808Logic.getReservationHPBDtoCount(this);
		// 合計同期予約数を取得するには
		this.totalSyncedReservations = hmma02808Logic.getTotalSyncedReservationsCount(this);
		// 合計非同期予約数を取得するには
		this.totalUnsyncedReservations = hmma02808Logic.getTotalUnsyncedReservationsCount(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 購入者リストの取得
		reservationHPBDtoItems = hmma02808Logic.getReservationHPBDtoList(this);

		return null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class doSearch() {
		// データ検索
		errorSearch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma02808Form:pageLimit02808Items:" + this.pageLimit02808Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit02808Items.get(this.pageLimit02808Index);

		this.pageLimit02808 = formListDto.getValue();

		// 再検索
		errorSearch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02808Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage02808('02808','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage02808('02808','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02808 == null ? 0 : this.page02808;
		this.clkPrevFlg = this.clkPrevFlg02808 == null ? false : this.clkPrevFlg02808;
		this.clkNextFlg = this.clkNextFlg02808 == null ? false : this.clkNextFlg02808;
		this.clkLastFlg = this.clkLastFlg02808 == null ? false : this.clkLastFlg02808;
		this.lastPageNum = this.lastPageNum02808 == null ? 0 : this.lastPageNum02808;
		this.page02808 = null;
		this.clkPrevFlg02808 = null;
		this.clkNextFlg02808 = null;
		this.clkLastFlg02808 = null;
		this.lastPageNum02808 = null;
	}

	/**
	 * 更新
	 * 
	 * @return
	 */
	public Class doUpdate() {
		if(this.hmma02808Logic.updRetrycnt(this.reservationHPBDtoItems.get(this.reservationHPBDtoIndex)) != -1)
			doSearch();
		return null;
	}

	/**
	 * リトライボタンオンクリックイベント
	 * 
	 * @return
	 */
	public String getupdateRetryCntLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02808Form:reservationHPBDtoItems:" + this.reservationHPBDtoIndex
				+ ":doUpdate');";
	}

	/**
	 * エラー メッセージ列が null に設定されました
	 * 
	 * @return
	 */
	public Class doDelete() {

		if(this.hmma02808Logic.updateErrorMsgDelFlg(this.reservationHPBDtoItems.get(this.reservationHPBDtoIndex)) != -1) 
			doSearch();
		return null;
	}

	/**
	 * 削除ボタンオンクリックイベント
	 * 
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02808Form:reservationHPBDtoItems:" + this.reservationHPBDtoIndex
				+ ":doDelete');";
	}

	/*----------------------------------------------*/
	/* ソートメソッド */
	/*----------------------------------------------*/

	/**
	 * 
	 * OfName DATE (ascending/descending) button processing
	 */
	public Class<?> doOfNameSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_OF_NAME_ASC.equals(this.sortType02808) ? HmConst.SORT_OF_NAME_DESC
				: HmConst.SORT_OF_NAME_ASC;
		this.errorSearch(true);

		return null;
	}

	public String getOfNameSortAscStyle() {

		return true == HmConst.SORT_OF_NAME_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getOfNameSortDescStyle() {

		return true == HmConst.SORT_OF_NAME_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}
	
	/**
	 * 
	 * cooperationId (ascending/descending) button processing
	 */
	public Class<?> doCooperationIdSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_COOPERATION_ID_ASC.equals(this.sortType02808) ? HmConst.SORT_COOPERATION_ID_DESC
				: HmConst.SORT_COOPERATION_ID_ASC;
		this.errorSearch(true);

		return null;
	}
	
	public String getCooperationIdSortAscStyle() {

		return true == HmConst.SORT_COOPERATION_ID_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getCooperationIdSortDescStyle() {

		return true == HmConst.SORT_COOPERATION_ID_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	/**
	 * 
	 * HpbSyncDate DATE (ascending/descending) button processing
	 */
	public Class<?> doHpbSyncDateSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_HPB_SYNC_DATE_ASC.equals(this.sortType02808) ? HmConst.SORT_HPB_SYNC_DATE_DESC
				: HmConst.SORT_HPB_SYNC_DATE_ASC;
		this.errorSearch(true);

		return null;
	}
	
	public String getHpbSyncDateSortAscStyle() {

		return true == HmConst.SORT_HPB_SYNC_DATE_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getHpbSyncDateSortDescStyle() {

		return true == HmConst.SORT_HPB_SYNC_DATE_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}
	

	/**
	 * 
	 * HpbErrorDate DATE (ascending/descending) button processing
	 */
	public Class<?> doHpbErrorDateSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_HPB_ERROR_DATE_ASC.equals(this.sortType02808) ? HmConst.SORT_HPB_ERROR_DATE_DESC
				: HmConst.SORT_HPB_ERROR_DATE_ASC;
		this.errorSearch(true);

		return null;
	}

	public String getHpbErrorDateSortAscStyle() {

		return true == HmConst.SORT_HPB_ERROR_DATE_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getHpbErrorDateSortDescStyle() {

		return true == HmConst.SORT_HPB_ERROR_DATE_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	/**
	 * 
	 * ReservationDate DATE (ascending/descending) button processing
	 */
	public Class<?> doReservationDateSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_RESERVATION_DATE_ASC.equals(this.sortType02808)
				? HmConst.SORT_RESERVATION_DATE_DESC
				: HmConst.SORT_RESERVATION_DATE_ASC;
		this.errorSearch(true);

		return null;
	}

	public String getReservationDateSortAscStyle() {

		return true == HmConst.SORT_RESERVATION_DATE_ASC.equals(this.sortType02808) ? "display:inline;"
				: "display:none;";

	}

	public String getReservationDateSortDescStyle() {

		return true == HmConst.SORT_RESERVATION_DATE_DESC.equals(this.sortType02808) ? "display:inline;"
				: "display:none;";

	}

	/**
	 * 
	 * HaUserName (ascending/descending) button processing
	 */
	public Class<?> doHaUserNameSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_HA_USER_NAME_ASC.equals(this.sortType02808) ? HmConst.SORT_HA_USER_NAME_DESC
				: HmConst.SORT_HA_USER_NAME_ASC;
		this.errorSearch(true);

		return null;
	}

	public String getHaUserNameSortAscStyle() {

		return true == HmConst.SORT_HA_USER_NAME_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getHaUserNameSortDescStyle() {

		return true == HmConst.SORT_HA_USER_NAME_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	/**
	 * 
	 * KyaName DATE (ascending/descending) button processing
	 */
	public Class<?> doKyaNameSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_KYA_NAME_ASC.equals(this.sortType02808) ? HmConst.SORT_KYA_NAME_DESC
				: HmConst.SORT_KYA_NAME_ASC;
		this.errorSearch(true);

		return null;
	}

	public String getKyaNameSortAscStyle() {

		return true == HmConst.SORT_KYA_NAME_ASC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	public String getKyaNameSortDescStyle() {

		return true == HmConst.SORT_KYA_NAME_DESC.equals(this.sortType02808) ? "display:inline;" : "display:none;";

	}

	/**
	 * 
	 * PublicKoiinNo (ascending/descending) button processing
	 */
	public Class<?> doPublicKoiinNoSort() {

		// データ検索
		this.sortType02808 = HmConst.SORT_PUBLIC_KOIIN_NO_ASC.equals(this.sortType02808)
				? HmConst.SORT_PUBLIC_KOIIN_NO_DESC
				: HmConst.SORT_PUBLIC_KOIIN_NO_ASC;
		this.errorSearch(true);

		return null;
	}
	
	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma02800(){
		return Hmma02800Page.class;
	}

	public String getPublicKoiinNoSortAscStyle() {

		return true == HmConst.SORT_PUBLIC_KOIIN_NO_ASC.equals(this.sortType02808) ? "display:inline;"
				: "display:none;";

	}

	public String getPublicKoiinNoSortDescStyle() {

		return true == HmConst.SORT_PUBLIC_KOIIN_NO_DESC.equals(this.sortType02808) ? "display:inline;"
				: "display:none;";

	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getreservationHpbRowStyleClass() {
		return (reservationHPBDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit02808Items.get(this.pageLimit02808Index);

		if (null == this.pageLimit02808) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02808) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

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
	public void setPageNum(int pageNum) {
		this.pageNum02808 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02808;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02808;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02808 = pageLimit;
	}
	/**
	 * To check ReservationHPBDtoItems
	 * @return
	 */
	public boolean isReservationHPBDtoItemsZero(){
		if(this.reservationHPBDtoItems == null || this.reservationHPBDtoItems.size() == 0) return true;
		return false;
	}
}