/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * コースチケット商品管理-工程一覧
 * 
 * @author shrinidhi
 *
 */
public class Hmma02406dPage extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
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
	 * 工程回目リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundItems;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02406dItems;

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
	/* 画面保持項目 */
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
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 商品一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02406d;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/

	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@PageScope
	@Required
	public String pageLimit02406d;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02406dIndex;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02406d;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02406d;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02406d;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02406d;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02406d;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02406d;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02406d;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02406d;

	@PageScope
	public Boolean hmma02406dWarningFlg;

	@PageScope
	public Boolean hmma02406dWarning1Flg;

	@PageScope
	public Boolean hmma02406dWarning2Flg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma02406dLogic hmma02406dLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02406d";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * 
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (!this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (0 == this.processRoundEditKbn || 2 == this.processRoundEditKbn || 3 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.processRoundItems = this.courseTicketsDetailsDto.getProcessRoundItems();
			}
		} else {
			if (null != this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)) {
				this.processRoundItems = this.courseTicketsDetailsDtoDispItems
						.get(this.courseTicketsDetailsDtoDispIndex).getProcessRoundItems();
			}
		}
		// 登録、編集の画面項目を初期化
		this.processName = null;

		// 検索条件の初期化
		if (GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02406c.html")) {
			this.schProcessName = null;
			this.schProcessNameKashira = null;
		}

		if (this.hmma02406dWarning1Flg == null) {
			this.hmma02406dWarning1Flg = false;
		}
		if (this.hmma02406dWarning2Flg == null) {
			this.hmma02406dWarning2Flg = false;
		}
		if (this.allchk == null) {
			this.allchk = false;
		}
		if (this.selFlg == null) {
			this.selFlg = false;
		}
		if (!this.isTenpo()) {

			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 描画前処理
	 * 
	 * @return
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if (this.isTenpo()) {

			// １ページのデータ件数リストの設定
			if (null == this.pageLimit02406dItems) {
				this.pageLimit02406dItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			}

			if (GrStr.isBlank(this.sortType02406d)) {
				// デフォルトソートは工程名の昇順
				this.sortType02406d = HmConst.SORT_PROCESS_ASC;
			}

			if (null == this.goodsProcessItems) {
				// 工程検索
				this.goodsProcessSearch(false);
			}
		}

		return null;
	}

	/**
	 * 通常検索ボタン処理
	 */
	public Class<?> doSerchNormal() {
		this.hmma02406dWarning1Flg = false;
		this.hmma02406dWarning2Flg = false;
		this.hmma02406dWarningFlg = false;
		// 検索キー、絞込みキーの解除
		this.schProcessNameKashira = null; // 検索キー（頭文字）

		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ア行)
	 */
	public Class<?> doSerchByKashiraMojiA() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "あ", "い", "う", "え", "お", "ア", "イ", "ウ", "エ", "オ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(カ行)
	 */
	public Class<?> doSerchByKashiraMojiKa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "か", "き", "く", "け", "こ", "が", "ぎ", "ぐ", "げ", "ご", "カ", "キ", "ク",
				"ケ", "コ", "ガ", "ギ", "グ", "ゲ", "ゴ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(サ行)
	 */
	public Class<?> doSerchByKashiraMojiSa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "さ", "し", "す", "せ", "そ", "ざ", "じ", "ず", "ぜ", "ぞ", "サ", "シ", "ス",
				"セ", "ソ", "ザ", "ジ", "ズ", "ゼ", "ゾ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(タ行)
	 */
	public Class<?> doSerchByKashiraMojiTa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "た", "ち", "つ", "て", "と", "だ", "ぢ", "づ", "で", "ど", "タ", "チ", "ツ",
				"テ", "ト", "ダ", "ヂ", "ズ", "デ", "ド" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ナ行)
	 */
	public Class<?> doSerchByKashiraMojiNa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "な", "に", "ぬ", "ね", "の", "ナ", "ニ", "ヌ", "ネ", "ノ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ハ行)
	 */
	public Class<?> doSerchByKashiraMojiHa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "は", "ひ", "ふ", "へ", "ほ", "ば", "び", "ぶ", "べ", "ぼ", "ぱ", "ぴ", "ぷ",
				"ぺ", "ぽ", "ハ", "ヒ", "フ", "ヘ", "ホ", "バ", "ビ", "ブ", "ベ", "ボ", "パ", "ピ", "プ", "ペ", "ポ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(マ行)
	 */
	public Class<?> doSerchByKashiraMojiMa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "ま", "み", "む", "め", "も", "マ", "ミ", "ム", "メ", "モ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ヤ行)
	 */
	public Class<?> doSerchByKashiraMojiYa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "や", "ゆ", "よ", "ヤ", "ユ", "ヨ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ラ行)
	 */
	public Class<?> doSerchByKashiraMojiRa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "ら", "り", "る", "れ", "ろ", "ラ", "リ", "ル", "レ", "ロ" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索ボタン処理(ワ行)
	 */
	public Class<?> doSerchByKashiraMojiWa() {

		// 頭文字検索の共通設定処理
		this.settingSerchByKashira();
		// 検索キー（頭文字）セット
		this.schProcessNameKashira = new String[] { "わ", "を", "ん", "ワ", "ヲ", "ン" };
		// データ検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 頭文字検索の共通設定処理
	 */
	private void settingSerchByKashira() {
		this.hmma02406dWarning1Flg = false;
		this.hmma02406dWarning2Flg = false;
		this.hmma02406dWarningFlg = false;
		// 検索キー、絞込みキーの解除
		this.processName = null;
	}

	/**
	 * 検索一覧取得処理
	 * 
	 * @param initPageFlg
	 * @param skey
	 */
	private void goodsProcessSearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma02406dLogic.selectGoodsProcessCnt(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 工程一覧の取得（ページ単位）
		this.goodsProcessItems = this.hmma02406dLogic.selectGoodsProcess(this);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02406d == null ? 0 : this.page02406d;
		this.clkPrevFlg = this.clkPrevFlg02406d == null ? false : this.clkPrevFlg02406d;
		this.clkNextFlg = this.clkNextFlg02406d == null ? false : this.clkNextFlg02406d;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02406d == null ? false : this.clkPrevBlockFlg02406d;
		this.clkNextBlockFlg = this.clkNextBlockFlg02406d == null ? false : this.clkNextBlockFlg02406d;
		this.clkLastFlg = this.clkLastFlg02406d == null ? false : this.clkLastFlg02406d;
		this.lastPageNum = this.lastPageNum02406d == null ? 0 : this.lastPageNum02406d;

		this.page02406d = null;
		this.clkPrevFlg02406d = null;
		this.clkNextFlg02406d = null;
		this.clkPrevBlockFlg02406d = null;
		this.clkNextBlockFlg02406d = null;
		this.clkLastFlg02406d = null;
		this.lastPageNum02406d = null;
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.hmma02406dWarning1Flg = false;
		this.hmma02406dWarning2Flg = false;
		this.hmma02406dWarningFlg = false;
		return Hmma02406dPage.class;
	}

	/**
	 * 工程名ソート（昇順・降順）ボタン処理
	 */
	public Class<?> doGoodsProcessNameSort() {
		this.hmma02406dWarning1Flg = false;
		this.hmma02406dWarning2Flg = false;
		this.hmma02406dWarningFlg = false;
		// データ検索
		this.sortType02406d = HmConst.SORT_PROCESS_ASC.equals(this.sortType02406d) ? HmConst.SORT_PROCESS_DESC
				: HmConst.SORT_PROCESS_ASC;
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 工程名ソート（昇順）ボタンのdisabledダイナミックプロパティ
	 * 
	 * @return
	 */
	public String getGoodsProcessNameSortAscStyle() {

		return HmConst.SORT_PROCESS_ASC.equals(this.sortType02406d) ? "display:inline;" : "display:none;";
	}

	/**
	 * 工程名ソート（降順）ボタンのdisabledダイナミックプロパティ
	 * 
	 * @return
	 */
	public String getGoodsProcessNameSortDescStyle() {

		return HmConst.SORT_PROCESS_DESC.equals(this.sortType02406d) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getGoodsProcessStyleClass() {
		return (this.goodsProcessIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum02406d = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02406d;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit02406d;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02406d = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || this.pageItems.isEmpty()) {
			return "movePage024('02406d','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('02406d','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || this.pageItems.isEmpty()) {
			return "movePage024('02406d','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('02406d','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('02406d','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('02406d','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma02406dForm:pageLimit02406dItems:" + this.pageLimit02406dIndex
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() {

		FormListDto formListDto = this.pageLimit02406dItems.get(this.pageLimit02406dIndex);

		this.pageLimit02406d = formListDto.getValue();

		// 再検索
		this.goodsProcessSearch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit02406dItems.get(this.pageLimit02406dIndex);

		if (null == this.pageLimit02406d) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02406d) == Integer.parseInt(formListDto.getValue())) {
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
	 * 
	 * @return
	 */
	public Class<?> doSetValue() {
		if (this.goodsProcessItems != null) {
			int kouteiCnt = this.processRoundItems.size();
			for (GoodsProcessRowDto row : this.goodsProcessItems) {
				if (row.getSelFlg()) {
					for (ProcessRoundDto kizonRow : this.processRoundItems) {
						if (kizonRow.isDeleteFlg()) {
							continue;
						}
						if (kizonRow.getProcessId().equals(row.getProcessId())) {
							this.hmma02406dWarning1Flg = true;
							this.hmma02406dWarning2Flg = false;
							this.hmma02406dWarningFlg = true;
							return Hmma02406dPage.class;
						}
					}
					kouteiCnt++;
					if (kouteiCnt > 99) {
						this.hmma02406dWarning2Flg = true;
						this.hmma02406dWarning1Flg = false;
						this.hmma02406dWarningFlg = true;
						return Hmma02406dPage.class;
					}
					GoodsProcessRoundSortDto selectRow = new GoodsProcessRoundSortDto();
					selectRow.setProcessId(row.getProcessId());
					selectRow.setProcessName(row.getProcessName());
					selectRow.setDispOrder(kouteiCnt);
					selectRow.setMoneyDivisionKbn(1);
					selectRow.setMoneyFlg(true);
					selectRow.setMoney(null);
					selectRow.setWorkPoint(null);
					selectRow.setDeleteFlg(false);
					this.processRoundItems.add(selectRow);
				}
			}
		}

		if (0 == this.processRoundEditKbn || 2 == this.processRoundEditKbn || 3 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
			}
		} else {
			if (null != this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)) {
				this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)
						.setProcessRoundItems(this.processRoundItems);
			}
		}

		return Hmma02406cPage.class;
	}

	/**
	 * 遷移元画面に遷移
	 * 
	 * @return
	 */
	public Class<?> doBack() {
		return Hmma02406cPage.class;
	}
}
