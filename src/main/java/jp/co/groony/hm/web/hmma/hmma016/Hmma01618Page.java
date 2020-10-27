/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;



/**
 * メールアドレス一覧
 * @author ootsubo
 *
 */
public class Hmma01618Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma016_hmma01618";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01618Logic hmma01618Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01618Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01618Index;
		
/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * メールアドレス一覧リストインデックス
	 */
	public int kokyakuIndex;

	/**
	 * メールアドレス一覧リスト
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;
	
	/**
	 * 名前
	 */
	@PageScope
	public String kyaName;
	
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;
	
	/**
	 * メールアドレス 文字数制限
	 */
	@PageScope
	public String kyaCutMailAddressDsp;
	
	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTelDsp;
	
	/**
	 * 携帯番号
	 */
	@PageScope
	public String kyaMTelDsp;
	
	/**
	 * 住所
	 */
	@PageScope
	public String kyaAddressDsp;
	
	/**
	 * 勤務先住所
	 */
	@PageScope
	public String kyaKinmuSakiAddDsp;
	
	/**
	 * 住所　文字数制限
	 */
	@PageScope
	public String kyaCutAddressDsp;
	
	/**
	 * 勤務先住所　文字数制限
	 */
	@PageScope
	public String kyaCutKinmuSakiAddDsp;
	
	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;
	
	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;
	
	/**
	 * 個人・企業判断フラグ
	 * false:個人　true:企業
	 */
	@PageScope
	public boolean kigyouFlg;
	
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールグループコード
	 */
	@SubapplicationScope
	public Integer selMailGrpCd;
	
	/**
	 * 画面表示するグループ名
	 */
	@PageScope
	public String selMailGrpName;
	
	/**
	 * TO
	 * 送信画面(01606)へと引き継ぐ
	 */
	@SubapplicationScope
	public String mtToAddress;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01618;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01618;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01618;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01618;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01618;
		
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
		
		// １ページのデータ件数リストの設定
		this.pageLimit01618Items = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_LISTNUM_CD );
		
		// 顧客データ検索
		this.searchKokyaku( false );
		
		// メールグループ名取得
		this.selMailGrpName = 
			this.hmma01618Logic.selectMailGrpName( this.selMailGrpCd );
		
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
	 * 顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchKokyaku( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01618 ) ) {
			// デフォルトソートは顧客名の昇順
			this.sortType01618 = HmConst.SORT_KYANAME_ASC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma01618Logic.selectMailGrpCnt( this );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );
		
		//住所カットサイズの取得
		Integer addCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01700.add.cutsize");
		//メールアドレスカットサイズの取得
		Integer mailCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01700.mail.cutsize");

		// メールデータ一覧の取得（ページ単位）
		this.kokyakuItems = 
			this.hmma01618Logic.selectMailGrp( this, this.hansokuUserDto.getCompanyCd(), addCutSize, mailCutSize );
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01618 == null ? 0 : this.page01618;
		this.clkPrevFlg = this.clkPrevFlg01618 == null ? false : this.clkPrevFlg01618;
		this.clkNextFlg = this.clkNextFlg01618 == null ? false : this.clkNextFlg01618;
		this.clkLastFlg = this.clkLastFlg01618 == null ? false : this.clkLastFlg01618;
		this.lastPageNum = this.lastPageNum01618 == null ? 0 : this.lastPageNum01618;
		
		this.page01618 = null;
		this.clkPrevFlg01618 = null;
		this.clkNextFlg01618 = null;
		this.clkLastFlg01618 = null;
		this.lastPageNum01618 = null;
	}
	
	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {
		
		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchKokyaku(true);
		
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit01618Items.get( this.pageLimit01618Index );
		
		this.pageLimit01618 = formListDto.getValue();
		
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
				"pageNum01615,pageLimit01615,sortType01615," +					// メールグループ一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doPrevPage() throws IOException {
		
		return Hmma01615Page.class;
	}
	
	/**
	 * メール送信画面への遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties=
				"prevNoSideMenuFlg," +														// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +															// 一覧検索条件
				"mpfRowItems,mpfColItems," +												// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +				// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," + 				// 一覧のページ情報
				"pageNum01615,pageLimit01615,sortType01615," +								// グループ一覧のページ情報
				"pageNum01618,pageLimit01618,sortType01618," +								// アドレス一覧のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +								// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +								// 受信履歴のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +									// 内容表示メール情報
//				"mdNo,selMailDataIndex,mailDataAllCnt," +
//				"rmdNo,selRmdHistIndex,rmdHistAllCnt," +
//				"smdNo,selSmdHistIndex,smdHistAllCnt," +
//				"prevMailGrpPageId," +
				"mtToAddress," +
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText," +
				"kyaNameCond01618,kyaMailAddressCond01618")									// アドレス一覧検索条件
	public Class doHmma01606() throws IOException {
		
		if( null == this.kokyakuItems || 0 == this.kokyakuItems.size() 
				|| ( this.kokyakuItems.size() <= this.kokyakuIndex ) ) {
			return Hmma01606Page.class;
		}
		
		KokyakuDto kyaDto = 
			this.kokyakuItems.get( this.kokyakuIndex );
		
		String name = kyaDto.getKyaName();
		String address = "<" + kyaDto.getKyaMailAddress() + ">;";
		this.mtToAddress = name + address;
		
		return Hmma01606Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01618Page.class;
	}
	
/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class doKyaNameSort() {
		
		// データ検索
		this.sortType01618 = 
			true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01618 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.searchKokyaku( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 住所ソートボタン処理
	 * @return
	 */
	public Class doKyaAddressSort() {
		
		// データ検索
		this.sortType01618 = 
			true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01618 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;
		this.searchKokyaku( true );	// ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 顧客名ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getkyaNameSortAscStyle() {

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01618 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 顧客名ソート（降順）表示・非表示
	 * @return
	 */
	public String getkyaNameSortDescStyle() {

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType01618 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客住所ソート（昇順）表示・非表示 
	 * @return
	 */
	public String getkyaAddressSortAscStyle() {

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01618 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 顧客住所ソート（降順）表示・非表示
	 * @return
	 */
	public String getkyaAddressSortDescStyle() {

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType01618 ) ? "display:inline;" : "display:none;";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKokyakurowStyleClass() {
		return (this.kokyakuIndex + 1) % 2 == 0 ? "" : "table_alt";
	}
	
	/**
	 * 顧客詳細画面へのリンクを指定するダイナミックプロパティ
	 */
	public String getGoHmma01622Href() {
		
		if( null == this.kokyakuItems 
				|| 1 > this.kokyakuItems.size() ) {
			return null;
		}
		
		KokyakuDto kyaDto = 
			this.kokyakuItems.get( this.kokyakuIndex );
		
		if( true == HmConst.KYA_KBN_KOJIN.equals( kyaDto.getKyaKbn() ) ) {
			return "hmma01622.html?selKokyakuCd=" + kyaDto.getKokyakuCd();
		} else {
			return "hmma01623.html?selKokyakuCd=" + kyaDto.getKokyakuCd();
		}
	}
	
	/**
	 * グループに顧客追加ボタン 活性・不活性化
	 * @return
	 */
	public boolean getdoHmma01619Disabled() {
		
		if( null == this.selMailGrpCd ) {
			return true;
		} else {
			// 権限チェック
			if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, "doHmma01619" ) ) {
				return true;
			}
			
			return false;
		}
	}
	
	/**
	 * 顧客リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;
		
		// 顧客情報の取得
		KokyakuDto koDto = this.kokyakuItems.get( this.kokyakuIndex );
		
		if(null != koDto){
			if(HmConst.KYA_KBN_KOJIN.equals(koDto.getKyaKbn())){
				//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
				ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + koDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_PRO + ")";
			}else{
				//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
				ret = HmConst.JS_CALL_KIGYO + "(" + koDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_PRO + ")";
			}
		}
		
		return ret;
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
						return 	"selectMpf('hmma01618Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01618Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01618Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01618','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01618','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage016('01618','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage016('01618','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage016('01618','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage016('01618','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01618Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
	}
	
	/**
	 * メール作成ボタン オンクリックイベント
	 */
	public String getSelectBtnOnclick() {
		
		return "linkSubmit('includeChildBody:hmma01618Form:kokyakuItems:" + this.kokyakuIndex + ":doHmma01606')";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit01618Items.get( this.pageLimit01618Index );
		
		if( Integer.parseInt( this.pageLimit01618 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		
		return 	"linkSubmit('includeChildBody:hmma01618Form:pageLimit01618Items:" + this.pageLimit01618Index + ":doSelectPageLimit');";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01618 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01618;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit01618;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01618 = pageLimit;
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
