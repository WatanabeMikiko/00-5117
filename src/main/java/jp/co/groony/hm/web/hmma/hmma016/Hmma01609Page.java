/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.logic.HmMailProUpdMailBoxUsedSizeLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;



/**
 * メールテンプレート一覧
 * @author ootsubo
 *
 */
public class Hmma01609Page extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01609";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01609Logic hmma01609Logic;

	/**
	 * ディスク使用容量更新ロジック
	 */
	public transient HmMailProUpdMailBoxUsedSizeLogic hmMailProUpdMailBoxUsedSizeLogic;

/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01609Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01609Index;

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ一覧リストインデックス
	 */
	public int mptIndex;

	/**
	 * メールテンプレ一覧リスト
	 */
	@PageScope
	public List<MailProTemplateDto> mptItems;

	/**
	 * 選択フラグ
	 */
	@PageScope
	public boolean selectFlg;

	/**
	 * メールテンプレート名
	 */
	@PageScope
	public String mptName;

	/**
	 * メールカテゴリ名称(メールアプリ名)
	 */
	@PageScope
	public String mptCategoryName;


/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ番号
	 * ※詳細画面へ渡す
	 */
	@SubapplicationScope
	public Integer mptNo;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01609;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01609;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01609;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01609;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01609;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01609_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01610_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01611_VIEWID )
				&& false == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01612_VIEWID ) ) {
			this.prevMtPageId = GrFile.getFnameFromUrl( this.previousViewId );
		}

		// １ページのデータ件数リストの設定
		this.pageLimit01609Items =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );

		// メールカテゴリリスト
		this.mptCatNoCondItems =
			this.hmMailProAppLogic.getMpaFormList( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );

		// メールテンプレートデータ検索
		this.searchMailTemplate( false );

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		super.prerender();

		return null;
	}

	/**
	 * メールテンプレートデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailTemplate( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01609 ) ) {
			// デフォルトソートはテンプレ名称の昇順
			this.sortType01609 = HmConst.SORT_MPT_NAME_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma01609Logic.selectMptCnt( this.hansokuUserDto.getCompanyCd(), this.mptNameCond, this.mptCatNoCond );

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.mptItems =
			this.hmma01609Logic.selectMpt( this, this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01609 == null ? 0 : this.page01609;
		this.clkPrevFlg = this.clkPrevFlg01609 == null ? false : this.clkPrevFlg01609;
		this.clkNextFlg = this.clkNextFlg01609 == null ? false : this.clkNextFlg01609;
		this.clkLastFlg = this.clkLastFlg01609 == null ? false : this.clkLastFlg01609;
		this.lastPageNum = this.lastPageNum01609 == null ? 0 : this.lastPageNum01609;

		this.page01609 = null;
		this.clkPrevFlg01609 = null;
		this.clkNextFlg01609 = null;
		this.clkLastFlg01609 = null;
		this.lastPageNum01609 = null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailTemplate(true);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01609Items.get( this.pageLimit01609Index );

		this.pageLimit01609 = formListDto.getValue();

		this.doSearch();

		return null;
	}

	/**
	 * 削除処理
	 * @return
	 */
	public Class doDelete() throws IOException {

		// データ削除
		int cnt = this.hmma01609Logic.deleteMpt( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );

		//ディスク使用容量更新
		hmMailProUpdMailBoxUsedSizeLogic.setCompanyCd(this.hansokuUserDto.getCompanyCd());
		//バッチ（Hmma01698STask）では５分前だったけど画面では現在にした
		Timestamp timestamp = GrDate.getSysTimestamp();
		hmMailProUpdMailBoxUsedSizeLogic.updMailBoxUsedSize(timestamp);

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.doSearch();

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * テンプレ新規登録画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01610() {

		return Hmma01610Page.class;
	}

	/**
	 * 戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevAddPageId,prevMailGrpPageId,prevSendPageId," +				// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevSendPageId," +				// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevPage() throws IOException {

		if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01600_VIEWID ) ) {
			return Hmma01600Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01602_VIEWID ) ) {
			return Hmma01602Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01603_VIEWID ) ) {
			return Hmma01603Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01604_VIEWID ) ) {
			return Hmma01604Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01605_VIEWID ) ) {
			return Hmma01605Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01606_VIEWID ) ) {
			if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01600_VIEWID ) ) {
				return Hmma01600Page.class;
			} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01602_VIEWID ) ) {
				return Hmma01602Page.class;
			} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01607_VIEWID ) ) {
				return Hmma01607Page.class;
			} else if( true == GrFile.getFnameFromUrl( this.prevSendPageId ).equals( HMMA01608_VIEWID ) ) {
				return Hmma01608Page.class;
			} else {
				return Hmma01600Page.class;
			}
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01607_VIEWID ) ) {
			return Hmma01607Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01608_VIEWID ) ) {
			return Hmma01608Page.class;
		} else if( true == GrFile.getFnameFromUrl( this.prevMtPageId ).equals( HMMA01615_VIEWID ) ) {
				return Hmma01615Page.class;
		} else {
			return Hmma01600Page.class;
		}
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 */
	public Class doHmma01611() {

		MailProTemplateDto mptDto = this.mptItems.get( mptIndex );

		this.mptNo = mptDto.getMptNo();

		return Hmma01611Page.class;
	}

	/**
	 * テンプレインポート画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01634() {

		return Hmma01634Page.class;
	}

	/**
	 * テンプレエクスポート画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// 一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01609,pageLimit01609,sortType01609," +					// テンプレ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevAddPageId,prevMtPageId,prevMailGrpPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"prevAddPageId,prevMtPageId,prevSendPageId," +	// 遷移前の画面のさらに一つ前の画面ID
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"mptNameCond,mptCatNoCond,mptCatNoCondItems")
	public Class doHmma01635() {

		return Hmma01635Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01609Page.class;
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ名称ソートボタン処理
	 * @return
	 */
	public Class doMptNameSort() {

		// データ検索
		this.sortType01609 =
			true == HmConst.SORT_MPT_NAME_ASC.equals( this.sortType01609 ) ? HmConst.SORT_MPT_NAME_DESC : HmConst.SORT_MPT_NAME_ASC;
		this.searchMailTemplate( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * メールテンプレカテゴリNoソートボタン処理
	 * @return
	 */
	public Class doMptCategoryNoSort() {

		// データ検索
		this.sortType01609 =
			true == HmConst.SORT_MPT_CAT_NO_ASC.equals( this.sortType01609 ) ? HmConst.SORT_MPT_CAT_NO_DESC : HmConst.SORT_MPT_CAT_NO_ASC;
		this.searchMailTemplate( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ名称ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMptNameSortAscStyle() {

		return true == HmConst.SORT_MPT_NAME_ASC.equals( this.sortType01609 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メールテンプレ名称ソート（降順）表示・非表示
	 * @return
	 */
	public String getMptNameSortDescStyle() {

		return true == HmConst.SORT_MPT_NAME_DESC.equals( this.sortType01609 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メールテンプレカテゴリNoソート（昇順）表示・非表示
	 * @return
	 */
	public String getMptCategoryNoSortAscStyle() {

		return true == HmConst.SORT_MPT_CAT_NO_ASC.equals( this.sortType01609 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メールテンプレカテゴリNoソート（降順）表示・非表示
	 * @return
	 */
	public String getMptCategoryNoSortDescStyle() {

		return true == HmConst.SORT_MPT_CAT_NO_DESC.equals( this.sortType01609 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMptrowStyleClass() {
		return (this.mptIndex + 1) % 2 == 0 ? "" : "table_alt";
	}

	/**
	 * 件名クリック時 オンクリックイベント
	 */
	public String getmptNameLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma01609Form:mptItems:" + this.mptIndex + ":doHmma01611')";
	}

	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {

		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {

			MailProFolderRowDto mpfRowDto =
				this.mpfRowItems.get( this.mpfRowIndex );

			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {

				MailProFolderDto mpfColDto =
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );

				if( null != mpfColDto ) {

					if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfColDto.getMpfName() ) ) {
						return 	"selectYetSendFolder();";
					} else {
						return 	"selectMpf('hmma01609Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}

				} else {
					return 	"selectMpf('hmma01609Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}

		return 	"selectMpf('hmma01609Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01609','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage016('01609','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01609Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01609Items.get( this.pageLimit01609Index );

		if( Integer.parseInt( this.pageLimit01609 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return 	"linkSubmit('includeChildBody:hmma01609Form:pageLimit01609Items:" + this.pageLimit01609Index + ":doSelectPageLimit');";
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01609 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01609;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01609;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01609 = pageLimit;
	}

    /**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma016.mail.default.page.limit");
		return integerParam.intValue();
	}
}
