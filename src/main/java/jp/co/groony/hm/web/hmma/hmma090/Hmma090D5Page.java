package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import jp.co.groony.util.GrStr;

/**
 * 店舗グループ一覧（管理者）
 * 
 * @author kakuta
 *
 */
public class Hmma090D5Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090D5Logic hmma090D5Logic;

	/**
	 * イベントグループリスト
	 */
	@SubapplicationScope
	public List<RinxEventGroupDto> rinxEventGroupItems;
	/**
	 * イベントグループリストインデックス
	 */
	@PageScope
	public int rinxEventGroupIndex;
	/**
	 * イベントグループコード
	 */
	@SubapplicationScope
	public Integer rinxEventGroupCd;
	/**
	 * イベントグループ名
	 */
	@PageScope
	public String rinxEventGroupName;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090D5Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090D5Index;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090D5;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090D5;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090D5;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090D5;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090D5;

	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType090D5;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum090D5;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090D5;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * 
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 初期検索
		if (GrStr.isBlank(this.sortType090D5)) {
			this.sortType090D5 = HmConst.SORT_RINX_EVENT_GROUP_NAME_ASC;
		}

		// １ページのデータ件数リストの設定
		this.pageLimit090D5Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.serch(false);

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

		return null;
	}

	/**
	 * 店舗グループ一覧取得処理
	 * 
	 * @param initPageFlg
	 *            : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void serch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma090D5Logic.getrinxEventGroupCount(this.hansokuUserDto.getCompanyCd());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// RINXイベントグループリストの取得（ページ単位）
		this.rinxEventGroupItems = this.hmma090D5Logic.getrinxEventGroupList(this.hansokuUserDto.getCompanyCd(),
				this.sortType090D5, this.dispCntFrom - 1, this.dispCntTo - this.dispCntFrom + 1);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090D5 == null ? 0 : this.page090D5;
		this.clkPrevFlg = this.clkPrevFlg090D5 == null ? false : this.clkPrevFlg090D5;
		this.clkNextFlg = this.clkNextFlg090D5 == null ? false : this.clkNextFlg090D5;
		this.clkLastFlg = this.clkLastFlg090D5 == null ? false : this.clkLastFlg090D5;
		this.lastPageNum = this.lastPageNum090D5 == null ? 0 : this.lastPageNum090D5;

		this.page090D5 = null;
		this.clkPrevFlg090D5 = null;
		this.clkNextFlg090D5 = null;
		this.clkLastFlg090D5 = null;
		this.lastPageNum090D5 = null;
	}

	/**
	 * 店舗グループ削除処理
	 * 
	 * @return
	 */
	public Class doDelete() throws IOException {

		if (null == this.rinxEventGroupItems.get(rinxEventGroupIndex)) {
			return null;
		}

		// 削除するグループ取得
		RinxEventGroupDto regDto = this.rinxEventGroupItems.get(rinxEventGroupIndex);

		// グループ削除
		this.hmma090D5Logic.deleteRinxEventGroup(regDto);

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド */
	/*----------------------------------------------*/
	/**
	 * 登録画面への遷移
	 * 
	 * @return
	 */
	public Class doHmma090D6() {

		this.rinxEventGroupCd = null;

		return Hmma090D6Page.class;
	}

	/**
	 * 編集画面への遷移
	 * 
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "rinxEventGroupCd")
	public Class doHmma090D6Edit() {

		RinxEventGroupDto regDto = this.rinxEventGroupItems.get(this.rinxEventGroupIndex);

		if (null == regDto)
			return null;

		this.rinxEventGroupCd = regDto.getRinxEventGroupCd();

		// 既に存在しないグループ場合はエラーを表示する。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		if (!this.hmma090D5Logic.isRinxEventGroup(this.hansokuUserDto.getCompanyCd(), this.rinxEventGroupCd)) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(regDto.getRinxEventGroupName());
			throw new SRuntimeException("Eapp1983", olist.toArray());
		}

		return Hmma090D6Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090D5Page.class;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class doSerch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit090D5Items.get(this.pageLimit090D5Index);

		if (null == this.pageLimit090D5) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit090D5) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma090D5Form:pageLimit090D5Items:" + this.pageLimit090D5Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit090D5Items.get(this.pageLimit090D5Index);

		this.pageLimit090D5 = formListDto.getValue();

		// 再検索
		this.serch(true);

		return null;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getRinxEventGroupRowStyleClass() {
		return (this.rinxEventGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 編集リンクボタンのオンクリックイベント
	 * 
	 * @return
	 */
	public String getDoHmma090D6EditLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090D5Form:rinxEventGroupItems:" + this.rinxEventGroupIndex
				+ ":doHmma090D6Edit');";
	}

	/**
	 * 削除リンクボタンのオンクリックイベント
	 * 
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090D5Form:rinxEventGroupItems:" + this.rinxEventGroupIndex
				+ ":doDelete');";
	}

	/**
	 * /** ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage090('090D5','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage090('090D5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage090('090D5','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage090('090D5','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage090('090D5','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage090('090D5','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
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
	public void setPageNum(int pageNum) {
		this.pageNum090D5 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum090D5;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit090D5;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090D5 = pageLimit;
	}

	/**
	 * イベントグループ名ソートボタン処理
	 * 
	 * @return
	 */
	public Class<?> doRinxEventGroupNameSort() {

		// データ検索
		this.sortType090D5 = true == HmConst.SORT_RINX_EVENT_GROUP_NAME_ASC.equals(this.sortType090D5)
				? HmConst.SORT_RINX_EVENT_GROUP_NAME_DESC
				: HmConst.SORT_RINX_EVENT_GROUP_NAME_ASC;
		this.serch(true); // ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * イベントグループ名ソートボタンのダイナミックプロパティ
	 * 
	 * @return
	 */
	public String getDoRinxEventGroupNameSortLinkStyleClass() {
		if (HmConst.SORT_RINX_EVENT_GROUP_NAME_ASC.equals(this.sortType090D5)) {
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_UPPER;
		} else if (HmConst.SORT_RINX_EVENT_GROUP_NAME_DESC.equals(this.sortType090D5)) {
			return HmConst.CLASS_SORT_SORT01 + HmConst.CLASS_SORT_LOWER;
		} else {
			return HmConst.CLASS_SORT_SORT01;
		}
	}

	/**
	 * 対象店舗
	 */
	public String getOfficeNameStr() {

		String officeNameStr = "";

		if (this.rinxEventGroupItems == null)
			return "";
		RinxEventGroupDto regDto = this.rinxEventGroupItems.get(this.rinxEventGroupIndex);

		if (regDto.getOfficeDtoItems() == null)
			return "";
		for (OfficeDto oDto : regDto.getOfficeDtoItems()) {
			if (!GrStr.isBlank(officeNameStr))
				officeNameStr += "/";
			officeNameStr += oDto.getOfName();
		}

		return officeNameStr;
	}
}
