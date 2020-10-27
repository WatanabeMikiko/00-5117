/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReceiptMailDataDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メール受信履歴
 * @author ootsubo
 *
 */
public class Hmma01605Page  extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01605";
		
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01605Logic hmma01605Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01605Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01605Index;

/*----------------------------------------------*/
/* メール一覧項目								*/
/*----------------------------------------------*/
	/**
	 * 受信メール履歴一覧インデックス
	 */
	public int rmdHistIndex;

	/**
	 * 受信メール履歴一覧リスト
	 */
	@PageScope
	public List<ReceiptMailDataDto> rmdHistItems;

	/**
	 * 日時
	 */
	@PageScope
	public String rmdReceptDateStr;

	/**
	 * 状態名称
	 */
	@PageScope
	public String mpsName;

	/**
	 * 添付ファイル有無フラグ
	 */
	@PageScope
	public boolean rmdAppendFlg;

	/**
	 * 件名有無フラグ
	 */
	@PageScope
	public boolean subjectFlg;

	/**
	 * 件名
	 */
	@PageScope
	public String rmdSubject;

	/**
	 * 差出人名
	 */
	@PageScope
	public String rmdFromName;

	/**
	 * 差出人アドレス
	 */
	@PageScope
	public String rmdFromAdd;

	/**
	 * 担当者名
	 */
	@PageScope
	public String haUserName;
	
	/**
	 * コメント(表示用)
	 */
	@PageScope
	public String rmdCommentDisp;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01605;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01605;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01605;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01605;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01605;
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * htmlメール表示許可フラグ
	 * 初期化してhmma01607に渡す
	 */
	@SubapplicationScope
	public boolean dispHtmlMail;
		
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		// １ページのデータ件数リストの設定
		this.pageLimit01605Items = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );
		
		// メールデータ検索
		this.searchMailData( false );
		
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
	 * メールデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailData( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01605 ) ) {
			// デフォルトソートは日時の降順
			this.sortType01605 = HmConst.SORT_MP_DATE_DESC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01605Logic.selectRmdCnt( this, this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.rmdHistItems = 
			this.hmma01605Logic.selectRmd( this, this.hansokuUserDto.getCompanyCd() );
		
		// 09/12/22 ootsubo 
		// 1.エスケープ文字に置換する。
		// ＃速度に影響があるならやめる（100件程度なので問題ないと思われるが）。
		for( ReceiptMailDataDto rmdDto : this.rmdHistItems ) {
			rmdDto.setRmdSubject( GrStr.sanitizing( rmdDto.getRmdSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) );
		}
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01605 == null ? 0 : this.page01605;
		this.clkPrevFlg = this.clkPrevFlg01605 == null ? false : this.clkPrevFlg01605;
		this.clkNextFlg = this.clkNextFlg01605 == null ? false : this.clkNextFlg01605;
		this.clkLastFlg = this.clkLastFlg01605 == null ? false : this.clkLastFlg01605;
		this.lastPageNum = this.lastPageNum01605 == null ? 0 : this.lastPageNum01605;
		
		this.page01605 = null;
		this.clkPrevFlg01605 = null;
		this.clkNextFlg01605 = null;
		this.clkLastFlg01605 = null;
		this.lastPageNum01605 = null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() throws IOException, MessagingException {
		
		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailData(true);
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException, MessagingException {
		
		FormListDto formListDto = 
			this.pageLimit01605Items.get( this.pageLimit01605Index );
		
		this.pageLimit01605 = formListDto.getValue();
		
		this.doSearch();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * [メール内容表示へ]ボタン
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
				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"prevMailGrpPageId," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevPage() {
		
		return Hmma01602Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01605Page.class;
	}
	
	/**
	 * メール内容表示画面への遷移
	 * @return
	 */
	public Class doHmma01607() {
		
		if( null == this.rmdHistItems ) {
			return null;
		}
		
		ReceiptMailDataDto rmdDto = 
			this.rmdHistItems.get( this.rmdHistIndex );
		
		// 選択されたメールのリスト内インデックス計算
		int i = 0;
		if( 1 >= this.pageNum01605 ) {
			i = 0;
		} else {
			int pageLimit = this.pageLimit01605 == null ? this.getIniPageLimit() : Integer.parseInt( this.pageLimit01605 );
			i = ( this.pageNum01605 - 1 ) * pageLimit;
		}
		this.rmdNo = rmdDto.getRmdNo();
		this.smdFlg = false;
		this.selRmdHistIndex = this.rmdHistIndex + i;
		
		try {
			int num = this.selRmdHistIndex / ( Integer.parseInt( this.pageLimit01605 ) );
			int ret = this.selRmdHistIndex - ( ( Integer.parseInt( this.pageLimit01605 ) * num ) );
			this.session.setAttribute( LIST_SELECT_IDX_01605, ret );
		} catch( Exception e ) {
			this.session.setAttribute( LIST_SELECT_IDX_01605, null );
		}
		
		// 一覧画面の全件数を渡す。
		this.rmdHistAllCnt = this.allDataCnt;
		// html表示フラグを初期化
		this.dispHtmlMail = false;
		
		return Hmma01607Page.class;
	}
	
	/**
	 * 参照していたメールの行番号を取得
	 * @return
	 */
	public String ajaxGetListSelectIdx() throws IOException {
		
		Integer idx = (Integer)this.session.getAttribute( LIST_SELECT_IDX_01605 );
		this.session.setAttribute( LIST_SELECT_IDX_01605, null );
		
		return String.valueOf( idx );
//		return JSONSerializer.serialize( idx );
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 日時ソートボタン処理
	 * @return
	 */
	public Class doMailDateSort() {
		
		// データ検索
		this.sortType01605 = 
			true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01605 ) ? HmConst.SORT_MP_DATE_DESC : HmConst.SORT_MP_DATE_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 状態ソートボタン処理
	 * @return
	 */
	public Class doMpsSort() {
		
		// データ検索
		this.sortType01605 = 
			true == HmConst.SORT_MP_STAT_ASC.equals( this.sortType01605 ) ? HmConst.SORT_MP_STAT_DESC : HmConst.SORT_MP_STAT_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 件名ソートボタン処理
	 * @return
	 */
	public Class doSubjectSort() {
		
		// データ検索
		this.sortType01605 = 
			true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01605 ) ? HmConst.SORT_MP_SUBJECT_DESC : HmConst.SORT_MP_SUBJECT_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 宛先名ソートボタン処理
	 * @return
	 */
	public Class doNameSort() {
		
		// データ検索
		this.sortType01605 = 
			true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01605 ) ? HmConst.SORT_MP_NAME_DESC : HmConst.SORT_MP_NAME_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 担当者名ソートボタン処理
	 * @return
	 */
	public Class doHaUserSort() {
		
		// データ検索
		this.sortType01605 = 
			true == HmConst.SORT_MP_HAUSER_ASC.equals( this.sortType01605 ) ? HmConst.SORT_MP_HAUSER_DESC : HmConst.SORT_MP_HAUSER_ASC;
		this.searchMailData( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ名称ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getMailDateSortAscStyle() {

		return true == HmConst.SORT_MP_DATE_ASC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * メールテンプレ名称ソート（降順）表示・非表示
	 * @return
	 */
	public String getMailDateSortDescStyle() {

		return true == HmConst.SORT_MP_DATE_DESC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 状態ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getMpsSortAscStyle() {

		return true == HmConst.SORT_MP_STAT_ASC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 状態ソート（降順）表示・非表示
	 * @return
	 */
	public String getMpsSortDescStyle() {

		return true == HmConst.SORT_MP_STAT_DESC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 件名ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getSubjectSortAscStyle() {

		return true == HmConst.SORT_MP_SUBJECT_ASC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 件名ソート（降順）表示・非表示
	 * @return
	 */
	public String getSubjectSortDescStyle() {

		return true == HmConst.SORT_MP_SUBJECT_DESC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 宛先名ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getNameSortAscStyle() {

		return true == HmConst.SORT_MP_NAME_ASC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 宛先名ソート（降順）表示・非表示
	 * @return
	 */
	public String getNameSortDescStyle() {

		return true == HmConst.SORT_MP_NAME_DESC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 担当者ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getHaUserSortAscStyle() {

		return true == HmConst.SORT_MP_HAUSER_ASC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 担当者ソート（降順）表示・非表示
	 * @return
	 */
	public String getHaUserSortDescStyle() {

		return true == HmConst.SORT_MP_HAUSER_DESC.equals( this.sortType01605 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getRmdHistrow_1StyleClass() {
		return (this.rmdHistIndex + 1) % 2 == 0 ? "listItemsSubject" + this.rmdHistIndex : "table_alt listItemsSubject" + this.rmdHistIndex;
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getRmdHistrow_2StyleClass() {
		return (this.rmdHistIndex + 1) % 2 == 0 ? "listItemsSubject" + this.rmdHistIndex : "table_alt listItemsSubject" + this.rmdHistIndex;
	}
	
	/**
	 * 『状態』表示カラー設定
	 * @return
	 */
	public String getMpsNameStyleClass() {
		
		if( null != this.rmdHistItems
				&& null != this.rmdHistItems.get( this.rmdHistIndex ) ) {
			
			ReceiptMailDataDto rmdDto = 
				this.rmdHistItems.get( this.rmdHistIndex );
			
			if( true == HmConst.MPS_COLOR_BLACK.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLACK;
			} else if( true == HmConst.MPS_COLOR_RED.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_RED;
			} else if( true == HmConst.MPS_COLOR_BLUE.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BLUE;
			} else if( true == HmConst.MPS_COLOR_GREEN.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GREEN;
			} else if( true == HmConst.MPS_COLOR_ORANGE.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_ORANGE;
			} else if( true == HmConst.MPS_COLOR_YELLOW.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_YELLOW;
			} else if( true == HmConst.MPS_COLOR_GRAY.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_GRAY;
			} else if( true == HmConst.MPS_COLOR_BROWN.equals( rmdDto.getMpsColor() ) ) {
				return HmConst.MPS_STYLE_BROWN;
			}
		}
		
		// デフォルトは黒
		return HmConst.MPS_STYLE_BLACK;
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
						return 	"selectMpf('hmma01605Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01605Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01605Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * 件名表示スタイル
	 * @return
	 */
	public String getRmdSubjectStyle() {
		
		if( null == this.rmdHistItems ) {
			return null;
		}
		
		ReceiptMailDataDto rmdDto = this.rmdHistItems.get( this.rmdHistIndex );
		
		if( true == rmdDto.isRmdReadedFlg() ) {
			return "";
		} else {
			return "font-weight:bold;";
		}
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01605','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01605','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01605','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01605','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage016('01605','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage016('01605','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * 件名クリック時 オンクリックイベント
	 */
	public String getsubjectLinksOnclick() {
		
		return "clickSubject01605('hmma01605Form'," + this.rmdHistIndex + ")";
	}
	
	/**
	 * コメント表示非表示
	 * @return
	 */
	public String getdispCommentStyle() {
		
		if( null != this.rmdHistItems
				&& this.rmdHistIndex < this.rmdHistItems.size() ) {
			
			ReceiptMailDataDto rmdDto = 
				this.rmdHistItems.get( this.rmdHistIndex );
			
			if( true == GrStr.isBlank( rmdDto.getRmdComment() ) ) {
				return "display:none;";
			} else {
				return "display:'';";
			}
		} else {
			return "display:'';";
		}
			
	}
	
	/**
	 * コメント表示行の空カラムcolspan
	 * @return
	 */
	public String getwhiteColColspan() {
		
		return "0";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getcommentColStyleClass() {
		return "memo";
	}
	
	/**
	 * コメント表示行のcolspan
	 * @return
	 */
	public String getcommentColColspan() {
		return "4";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01605Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit01605Items.get( this.pageLimit01605Index );
		
		if( Integer.parseInt( this.pageLimit01605 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		
		return 	"linkSubmit('includeChildBody:hmma01605Form:pageLimit01605Items:" + this.pageLimit01605Index + ":doSelectPageLimit');";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01605 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01605;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit01605;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01605 = pageLimit;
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
