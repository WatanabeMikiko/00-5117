package jp.co.groony.hm.web.hmml.hmml020;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml030.Hmml03090Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ お知らせ一覧
 *
 * @author ikemoto
 */
public class Hmml02006Page extends HmmlPage{


	/*----------------------------------------------*/
	/* 画面入力パラメータ */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * お知らせ一覧
	 */
	@PageScope
	public List<ReservationOshiraseDto> oshiraseDtoItems;
	@PageScope
	public int oshiraseDtoIndex;

	/**
	 * タイトル
	 */
	@PageScope
    public String roTitle;

    /**
     * 本文（本文に含まれる画像リンクは絶対URL）
     */
	@PageScope
    public String roText;

    /**
     * 公開指定日時
     */
	@TimestampConverter(pattern = "yyyy年M月d日")
	@PageScope
    public Timestamp roKoukaiDate;

    /**
     * 投稿スタッフ名
     */
	@PageScope
    public String roToukouUserName;

    /**
     * アイキャッチ画像 絶対URL
     */
	@PageScope
    public String roEyeCatchingImgUrl;

    /**
     * カテゴリごとのお知らせ件数
     */
	@PageScope
	public List<ReservationOshiraseCategoryDto> categoryNameItems;
	@PageScope
    public int categoryNameIndex;

	/**
	 * 投稿者ごとのお知らせ件数
	 */
	@PageScope
	public List<ReservationOshiraseDto> toukouUserNameItems;
	@PageScope
    public int toukouUserNameIndex;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public String rocCategoryName;

	/**
	 * カテゴリごとのお知らせ件数
	 */
	@PageScope
	public int oshiraseCnt;

	/**
	 * お知らせ全件数（カテゴリ用）
	 */
	@PageScope
	public int allOshiraseCntCategory;

	/**
	 * お知らせ全件数（投稿者用）
	 */
	@PageScope
	public int allOshiraseCntToukouUser;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/

	/**
	 * 画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02006;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02006;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02006;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02006;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02006;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02006;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02006;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg02006;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg02006;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02006Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit02006Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * カテゴリコード（検索条件）
	 */
	@SubapplicationScope
	public Integer schCategoryCd;
	@SubapplicationScope
	public String schCategoryName;

	/**
	 * 投稿スタッフID（検索条件）
	 */
	@SubapplicationScope
	public String schToukouUserId;
	@SubapplicationScope
	public String schToukouUserName;

	/**
	 * 一覧ソート順 true 投稿日時の昇順
	 */
	@SubapplicationScope
	public boolean sort_date_asc_flg;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 選択お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * ステップメール番号
	 */
	@SubapplicationScope
	public Integer stmgNo;
	/**
	 * 配信日時
	 */
	@SubapplicationScope
	public Timestamp stmgSendDatetime;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmml02006Logic hmml02006Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<? extends HmmlPage> initialize() throws Exception {

		if(this.appPageRestoreData != null) {
			this.hmml02006Logic.restorePage(Hmml02006Page.class, this, this.appPageRestoreData);
			this.appPageRestoreData = null;
		}

		//50件表示
		this.pageLimit02006 = "50";

		// 全件数取得
		this.allDataCnt = this.hmml02006Logic.selectOshiraseAllCnt(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.schCategoryCd, this.schToukouUserId);

		// ページ遷移情報を設定
		this.posUserGrpSerch(false);

		// １ページのデータ件数リストの設定
		this.pageLimit02006Items = this.hmCommonLogic.getFormList(null,
				HmConst.HCD_LISTNUM_CD);

		return null;
	}

	/**
	 * @return
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit02006Items){
			this.pageLimit02006Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml02006Logic);

		//マルチログイン対応後はログアウト状態を許さない
		if(this.isLmappMultiLogin() && (this.logoutStatus == null || this.logoutStatus)){
			return Hmml02000Page.class;
		}

    	//カテゴリごとのお知らせ件数
    	this.categoryNameItems = this.hmml02006Logic.getOshiraseCntGroupByCategoryCd(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.schToukouUserId);

    	//投稿者ごとのお知らせ件数
    	this.toukouUserNameItems = this.hmml02006Logic.getOshiraseCntGroupByToukouUserId(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.schCategoryCd);


    	//お知らせ全件数（カテゴリ用）
    	this.allOshiraseCntCategory = this.hmml02006Logic.selectOshiraseAllCnt(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, null, this.schToukouUserId);

    	//お知らせ全件数（投稿者用）
    	this.allOshiraseCntToukouUser = this.hmml02006Logic.selectOshiraseAllCnt(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.schCategoryCd, null);


		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	protected void settingPageNumInfo() {
		this.page = this.page02006 == null ? 0 : this.page02006;
		this.clkPrevFlg = this.clkPrevFlg02006 == null ? false
				: this.clkPrevFlg02006;
		this.clkNextFlg = this.clkNextFlg02006 == null ? false
				: this.clkNextFlg02006;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg02006 == null ? false
				: this.clkPrevBlockFlg02006;
		this.clkNextBlockFlg = this.clkNextBlockFlg02006 == null ? false
				: this.clkNextBlockFlg02006;
		this.clkLastFlg = this.clkLastFlg02006 == null ? false
				: this.clkLastFlg02006;
		this.lastPageNum = this.lastPageNum02006 == null ? 0
				: this.lastPageNum02006;

		this.page02006 = null;
		this.clkPrevFlg02006 = null;
		this.clkNextFlg02006 = null;
		this.clkPrevBlockFlg02006 = null;
		this.clkNextBlockFlg02006 = null;
		this.clkLastFlg02006 = null;
		this.lastPageNum02006 = null;
	}

	/**
	 * 売上一覧取得処理
	 *
	 * @param initPageFlg
	 *            : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	protected void posUserGrpSerch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		this.oshiraseDtoItems = this.hmml02006Logic.getOshiraseDtoList(this.sCompanyCd, this.sOfficeCd, this.sKokyakuCd, this.schCategoryCd, this.schToukouUserId, this.sort_date_asc_flg, this.dispCntFrom, this.dispCntTo);

	}

	/**
	 * 詳細画面遷移
	 *
	 * @return
	 */

	public Class<? extends HmmlPage> doHmml02007() {

		this.reservationOshiraseId = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getReservationOshiraseId();
		this.stmgNo = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getStmgNo();
		if(this.stmgNo != null) {
			this.stmgSendDatetime = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate();
		}

		return Hmml02007Page.class;
	}

	/**
	 * ログイン
	 * @return
	 */
	public Class<? extends HmmlPage> doHmml03090() {
		this.appPageBackupData = this.hmml02006Logic.backupPage(Hmml02006Page.class, this);
		return Hmml03090Page.class;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getdoHmml02007LinkOnclick() {
		return "linkSubmit('includeChildBody:hmml02006Form:oshiraseDtoItems:" + this.oshiraseDtoIndex + ":doHmml02007');";
	}

	/**
	 * 次ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getnextLinkHref() throws IOException {
		int nextPage = this.getPageNum() + 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmml/hmml020/hmml02006.html"
				+ this.getUrlParam() + "&page02006=" + nextPage;
	}

	/**
	 * 前ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getprevLinkHref() throws IOException {
		int prevPage = this.getPageNum() - 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmml/hmml020/hmml02006.html"
				+ this.getUrlParam() + "&page02006=" + prevPage;
	}

	/*----------------------------------------------*/
	/* プロパティ 　　 */
	/*----------------------------------------------*/

	/**
	 * HMML用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmml02006Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doBackPage() {
		return Hmml02004Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum02006 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum02006;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit02006;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02006 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage020('02006','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage020('02006','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage020('02006','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage020('02006','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage020('02006','doMoveSelfPage',0,false,false,true,"
				+ this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 *
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage020('02006','doMoveSelfPage',0,false,false,true,"
				+ this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmml02006Form:pageLimit02006Items:"
				+ this.pageLimit02006Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit02006Items
				.get(this.pageLimit02006Index);

		this.pageLimit02006 = formListDto.getValue();

		// 再検索
		this.posUserGrpSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit02006Items
				.get(this.pageLimit02006Index);

		if (null == this.pageLimit02006) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit02006) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * アイキャッチ画像 有無
	 *
	 * @return
	 */
	public boolean isExistsRoEyeCatchingImgUrl() {
		return !GrStr.isBlank(this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl());
	}

	/**
	 * アイキャッチ画像
	 *
	 * @return
	 */
	public String getroEyeCatchingImgUrlSrc() {
		return this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoEyeCatchingImgUrl();
	}

	/**
	 * NEWアイコン
	 *
	 * @return
	 */
	public boolean isNewIcon() {

		if (this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate() == null) {
			return false;
		}

		//投稿日が1週間以内
		int def = GrDate.differenceDays(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND"), this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoKoukaiDate());
		if (def <= 7) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カテゴリ名
	 *
	 * @return
	 */
	public String getcategoryName() {

		ReservationOshiraseDto reservationOshiraseDto = this.oshiraseDtoItems.get(this.oshiraseDtoIndex);

		String ret = "";

		//売上明細取得
		if(reservationOshiraseDto.getReservationOshiraseId() != null) {
			List<ReservationOshiraseCategoryDto> dtoList = this.hmml02006Logic.getOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getReservationOshiraseId());
			if (dtoList != null) {
				int idx = 0;
				for (ReservationOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}else if(reservationOshiraseDto.getStmgNo() != null) {
			List<StepOshiraseCategoryDto> dtoList = this.hmml02006Logic.getStepOshiraseCategoryDtoList(
					reservationOshiraseDto.getCompanyCd(), reservationOshiraseDto.getStmgNo());
			if (dtoList != null) {
				int idx = 0;
				for (StepOshiraseCategoryDto dto : dtoList) {
					ret += dto.getRocCategoryName();

					if (dtoList.size()-1 != idx) {
						ret += "<span class='slash'>/</span>";
					}
					idx++;
				}
			}
		}

		return ret;
	}

	/**
	 * お知らせ有り
	 *
	 * @return
	 */
	public boolean isExistsOshirase() {
		if (this.oshiraseDtoItems != null && this.oshiraseDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * カテゴリ 絞込み選択
	 *
	 * @return
	 */
	public String getschCategoryNameLabelOnclick() {

		Integer categoryCd = HmConst.UNSET_CATEGORY_CD;
		String categoryName = "カテゴリ未設定";

		//設定有り
		if (!GrStr.isBlank(this.categoryNameItems.get(this.categoryNameIndex).getRocCategoryName())) {
    		categoryCd = this.categoryNameItems.get(this.categoryNameIndex).getReservationOshiraseCategoryCd();
    		categoryName = this.categoryNameItems.get(this.categoryNameIndex).getRocCategoryName();
		}

		return "selectCategoryCd('" + categoryCd + "', '" + categoryName + "');";
	}

	/**
	 * 投稿者 絞込み選択
	 * @return
	 */
	public String getschToukouUserNameLabelOnclick() {

		String toukouUserId = HmConst.UNSET_TOUKOU_USER_ID;
		String toukouUserName = "投稿者未設定";

		//設定有り
		if (!GrStr.isBlank(this.toukouUserNameItems.get(this.toukouUserNameIndex).getRoToukouUserName())) {
    		toukouUserId = this.toukouUserNameItems.get(this.toukouUserNameIndex).getRoToukouUserId();
    		toukouUserName = this.toukouUserNameItems.get(this.toukouUserNameIndex).getRoToukouUserName();
		}

		return "selectToukouUserId('" + toukouUserId + "', '" + toukouUserName + "');";
	}

	/**
	 * カテゴリ名未設定 絞込み条件
	 *
	 * @return
	 */
	public boolean isNullSchCategoryNameList() {
		return GrStr.isBlank(this.categoryNameItems.get(this.categoryNameIndex).getRocCategoryName());
	}

	/**
	 * 投稿者未設定 絞込み条件
	 *
	 * @return
	 */
	public boolean isNullSchToukouUserNameList() {
		return GrStr.isBlank(this.toukouUserNameItems.get(this.toukouUserNameIndex).getRoToukouUserName());
	}

	/**
	 * カテゴリ（検索条件）未設定
	 */
	public boolean isNullSchCategoryName() {
		return GrStr.isBlank(this.schCategoryName);
	}

	/**
	 * 投稿スタッフ（検索条件）未設定
	 */
	public boolean isNullSchToukouUserName() {
		return GrStr.isBlank(this.schToukouUserName);
	}

	/**
	 * 件数上限で表示
	 */
	public boolean isDspPrevNextFlg() {
		if(dspPrevFlg==true||dspNextFlg==true){
			return true;
		}else {
			return false;
		}
	}

	/**
	 * カテゴリ選択 チェックマーク有無
	 * @return
	 */
	public boolean isSelectCategolyNameFlg(){
		if(this.schCategoryCd != null){
			if(this.schCategoryCd.equals(this.categoryNameItems.get(this.categoryNameIndex).getReservationOshiraseCategoryCd())){
				return true;
			}else if(this.schCategoryCd.equals(HmConst.UNSET_CATEGORY_CD)){
				return true;
			}else{
				return false;
			}
		}
		return false;
	}

	/**
	 * 投稿スタッフ チェックマーク有無
	 * @return
	 */
	public boolean isSelectToukouUserFlg(){
		if(this.schToukouUserId != null){
			if(this.schToukouUserId.equals(this.toukouUserNameItems.get(this.toukouUserNameIndex).getRoToukouUserName())){
				return true;
			}else if(this.schToukouUserId.equals(HmConst.UNSET_TOUKOU_USER_ID)){
				return true;
			}else{
				return false;
			}
		}
		return false;
	}

	/**
	 * HTMLタグ除去
	 *
	 * @return
	 */
	public String getReplaceRoText() {
		String s = this.oshiraseDtoItems.get(this.oshiraseDtoIndex).getRoText();
		return s.replaceAll("<.+?>", "");
	}

}