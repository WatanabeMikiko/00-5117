/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;



/**
 * メールグループ一覧
 * @author ootsubo
 *
 */
public class Hmma01615Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01615";
	
	/**
	 * メールグループ未設定の呼称
	 */
	private static final String GRP_NO_SETTING = "未設定";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01615Logic hmma01615Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01615Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01615Index;
		
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * メールグループ一覧リストインデックス
	 */
	public int mailGroupIndex;

	/**
	 * メールグループ一覧リスト
	 */
	@PageScope
	public List<KokyakuKanriGroupDto> mailGroupItems;
	
	/**
	 * メールグループコード
	 */
	@PageScope
	public Integer kokyakuGroupCode;
	
	/**
	 * メールグループ名
	 */
	@PageScope
	public String kokyakuGroupName;
	
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * 一覧から選択されたグループ情報の番号
	 * (編集画面で使用)
	 */
	@SubapplicationScope
	public Integer selMailGrpCd;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01615;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01615;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01615;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01615;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01615;
	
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
		
//		if( true == GrStr.isBlank( this.prevMailGrpPageId ) ) {
//			this.prevMailGrpPageId = GrFile.getFnameFromUrl( this.previousViewId );
//		}
		
		// １ページのデータ件数リストの設定
		this.pageLimit01615Items = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );
		
		// メールテンプレートデータ検索
		this.searchMailGroup( false );
		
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
	 * メールグループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailGroup( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01615 ) ) {
			// デフォルトソートは表示順序の昇順
			this.sortType01615 = HmConst.SORT_MAIL_GRP_DISPORDER_ASC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01615Logic.selectMailGrpCnt( this.hansokuUserDto.getCompanyCd() );
		this.allDataCnt++;
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.mailGroupItems = 
			this.hmma01615Logic.selectMailGrp( this, this.hansokuUserDto.getCompanyCd() );
		
		if( 1 == this.pageNum01615 ) {
			KokyakuKanriGroupDto kokyakuKanriGroupDto = new KokyakuKanriGroupDto();
			kokyakuKanriGroupDto.setKokyakuGroupName( GRP_NO_SETTING );
			this.mailGroupItems.add( 0, kokyakuKanriGroupDto );
		}
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01615 == null ? 0 : this.page01615;
		this.clkPrevFlg = this.clkPrevFlg01615 == null ? false : this.clkPrevFlg01615;
		this.clkNextFlg = this.clkNextFlg01615 == null ? false : this.clkNextFlg01615;
		this.clkLastFlg = this.clkLastFlg01615 == null ? false : this.clkLastFlg01615;
		this.lastPageNum = this.lastPageNum01615 == null ? 0 : this.lastPageNum01615;
		
		this.page01615 = null;
		this.clkPrevFlg01615 = null;
		this.clkNextFlg01615 = null;
		this.clkLastFlg01615 = null;
		this.lastPageNum01615 = null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {
		
		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		// 並び順をデフォルトに戻す。
		this.sortType01615 = HmConst.SORT_MAIL_GRP_DISPORDER_ASC;
		this.searchMailGroup(true);
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit01615Items.get( this.pageLimit01615Index );
		
		this.pageLimit01615 = formListDto.getValue();
		
		this.doSearch();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevPage() throws IOException {
		
//		return this.getPrevPageClass( this.prevMailGrpPageId );
		return Hmma01600Page.class;
	}
	
	/**
	 * アドレス一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01615,pageLimit01615,sortType01615," +					// グループ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"selMailGrpCd")
	public Class doHmma01618() {
		
		if( null == this.mailGroupItems || this.mailGroupItems.size() < this.mailGroupIndex ) {
			return Hmma01618Page.class;
		}
		
		KokyakuKanriGroupDto kokyakuKanriGroupDto = this.mailGroupItems.get( this.mailGroupIndex );
		this.selMailGrpCd = kokyakuKanriGroupDto == null ? null : kokyakuKanriGroupDto.getKokyakuGroupCode();
		
		return Hmma01618Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01615Page.class;
	}
	
/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * メールグループコードソートボタン処理
	 * @return
	 */
	public Class doKyaGrpCdSort() {
		
		// データ検索
		this.sortType01615 = 
			true == HmConst.SORT_KOKYAKU_GROUP_CD_ASC.equals( this.sortType01615 ) ? HmConst.SORT_KOKYAKU_GROUP_CD_DESC : HmConst.SORT_KOKYAKU_GROUP_CD_ASC;
		this.searchMailGroup( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * メールグループ名称ソートボタン処理
	 * @return
	 */
	public Class dokyaGrpNameSort() {
		
		// データ検索
		this.sortType01615 = 
			true == HmConst.SORT_KOKYAKU_GROUP_NAME_ASC.equals( this.sortType01615 ) ? HmConst.SORT_KOKYAKU_GROUP_NAME_DESC : HmConst.SORT_KOKYAKU_GROUP_NAME_ASC;
		this.searchMailGroup( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * メールグループコードソート（昇順）表示・非表示 
	 * @return
	 */
	public String getkyaGrpCdSortAscStyle() {

		return true == HmConst.SORT_KOKYAKU_GROUP_CD_ASC.equals( this.sortType01615 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * メールグループコードソート（降順）表示・非表示
	 * @return
	 */
	public String getkyaGrpCdSortDescStyle() {

		return true == HmConst.SORT_KOKYAKU_GROUP_CD_DESC.equals( this.sortType01615 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * メールグループ名称ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getkyaGrpNameSortAscStyle() {

		return true == HmConst.SORT_KOKYAKU_GROUP_NAME_ASC.equals( this.sortType01615 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * メールグループ名称ソート（降順）表示・非表示
	 * @return
	 */
	public String getkyaGrpNameSortDescStyle() {

		return true == HmConst.SORT_KOKYAKU_GROUP_NAME_DESC.equals( this.sortType01615 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getMailGrouprowStyleClass() {
		return (this.mailGroupIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * 選択ボタン オンクリックイベント
	 */
	public String getSelectBtnOnclick() {
		
		return "linkSubmit('includeChildBody:hmma01615Form:mailGroupItems:" + this.mailGroupIndex + ":doHmma01618')";
	}
	
	/**
	 * 件名クリック時 オンクリックイベント
	 */
	public String getKokyakuGroupNameLinksOnclick() {
		
		return "linkSubmit('includeChildBody:hmma01615Form:mailGroupItems:" + this.mailGroupIndex + ":doHmma01618')";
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
						return 	"selectMpf('hmma01615Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01615Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01615Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01615','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01615','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01615','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01615','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage016('01615','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage016('01615','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01615Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit01615Items.get( this.pageLimit01615Index );
		
		if( Integer.parseInt( this.pageLimit01615 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		
		return 	"linkSubmit('includeChildBody:hmma01615Form:pageLimit01615Items:" + this.pageLimit01615Index + ":doSelectPageLimit');";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01615 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01615;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit01615;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01615 = pageLimit;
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
