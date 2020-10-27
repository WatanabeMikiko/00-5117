/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterSignDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;



/**
 * ニュースレター署名選択画面
 * @author shirokawa
 *
 */
public class Hmma02617Page extends Hmma026Page {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02617Logic hmma02617Logic;
	
/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02617;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02617;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02617;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02617;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02617;		

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/

	
	/**
	 * アンケート署名一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02617;
	/**
	 * アンケート署名一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02617;
	/**
	 * アンケート署名一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02617;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02617Items;	
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit02617Index;		
	
	/**
	 * ニュースレター署名一覧のインデックス
	 */
	public int nlsIndex;

	/**
	 * ニュースレター署名一覧リスト
	 */
	@PageScope
	public List<NewsLetterSignDto> nlsItems;

	/**
	 * 署名名称
	 */
	@PageScope
	public String nlsName;
	
	/**
	 * 署名内容
	 */
	@PageScope
	public String nlsText;
	
	/**
	 * 署名内容（画面表示用）
	 */
	@PageScope
	public String nlsTextView;
	
	/**
	 * 選択された署名番号
	 */
	@SubapplicationScope
	public Integer selectedNlsNo;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02617";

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
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//初期検索
		if(GrStr.isBlank(this.sortType02617)){
			//デフォルトソートは署名名称（昇順）
			this.sortType02617 = HmConst.SORT_SMS_NAME_ASC;
		}		
		
		
		this.nltSerch(false);		
		
		
		
		// 署名データ検索
//		this.nlsItems = 
//			this.hmma02617Logic.selectNewsLetterSign( this.hansokuUserDto.getCompanyCd() );
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//１ページのデータ件数リストの設定
		this.pageLimit02617Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		if(GrStr.isBlank(this.sortType02617)){
			//デフォルトソートは署名名称の昇順
			this.sortType02617 = HmConst.SORT_SMS_NAME_ASC;
		}
		
	
		
		// レイアウト情報設定
		this.setInfoForLayout();		
		
		// レイアウト情報設定
//		super.prerender();
		this.clearMessages();
		
		return null;
	}
	
	/**
	 * 署名の新規追加
	 * @return
	 */
	public Class doAddSig() throws IOException {
		
		this.selectedNlsNo = null;
		
		return Hmma02618Page.class;
	}
	
	/**
	 * 署名の編集
	 * @return
	 */
	public Class doEditSig() {
		
		NewsLetterSignDto nlsDto = this.nlsItems.get(this.nlsIndex);
		this.selectedNlsNo = nlsDto.getNlsNo();
		
		return Hmma02618Page.class;
	}
	
	/**
	 * 署名の削除
	 * @return
	 */
	public Class doDelete() throws IOException {
		
		NewsLetterSignDto nlsDto = this.nlsItems.get(this.nlsIndex);
		
		this.hmma02617Logic.deleteNewsLetterSign(nlsDto);	
		
		// 署名データ検索
		this.nlsItems = 
			this.hmma02617Logic.selectNewsLetterSign( this.hansokuUserDto.getCompanyCd() );
		
		// 再検索
		this.nltSerch( false );		
		
		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02617 == null ? 0 : this.page02617;
		this.clkPrevFlg = this.clkPrevFlg02617 == null ? false : this.clkPrevFlg02617;
		this.clkNextFlg = this.clkNextFlg02617 == null ? false : this.clkNextFlg02617;
		this.clkLastFlg = this.clkLastFlg02617 == null ? false : this.clkLastFlg02617;
		this.lastPageNum = this.lastPageNum02617 == null ? 0 : this.lastPageNum02617;
		
		this.page02617 = null;
		this.clkPrevFlg02617 = null;
		this.clkNextFlg02617 = null;
		this.clkLastFlg02617 = null;
		this.lastPageNum02617 = null;
	}		
	
	/**
	 * 署名一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void nltSerch(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma02617Logic.selectSignatureAllCnt( this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
 
		// 署名一覧の取得（ページ単位）
		this.nlsItems = this.hmma02617Logic.selectSignature( this );
		
	}	
	
	
	/**
	 * 新規追加
	 * @return
	 */
	public Class doAddLine() {
		
		this.nlsItems.add( 0, new NewsLetterSignDto() );
		
		return null;
	}	
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {
		// 更新
		int cnt = this.hmma02617Logic.doUpdate( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());
		
		// 再検索
		this.nltSerch( false );
		
		return null;
	}	
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02617Page.class;
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02617Items.get( this.pageLimit02617Index );
		
		this.pageLimit02617 = formListDto.getValue();
		
		//再検索
		this.nltSerch(false);
		
		return null;
	}	
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02617Form:pageLimit02617Items:" + this.pageLimit02617Index + ":doSelectPageLimit');";
	}	
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02617','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02617','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}	
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02617Items.get( this.pageLimit02617Index );
		
		if( null == this.pageLimit02617 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02617 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}	
	
	/**
	 * 自動マーケティングメニュー画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02640() {
		
		return Hmma02640Page.class;
	}

	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 選択チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getchkFlgInputDisabled(){

		NewsLetterSignDto newsLetterSignDto = 
			this.nlsItems.get( this.nlsIndex );
		
		if( false == newsLetterSignDto.isOldDataFLg() ) {
			return true;
		} else {
			return false;
		}
	}	
	
	/**
	 * 署名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsNameLinkOnclick(){

		String ret = null;
		
		//署名取得
		NewsLetterSignDto nlsDto = this.nlsItems.get(this.nlsIndex);
		//署名ウインドウの呼び出しJavaScript関数を指定
		ret = "returnNls('" + nlsDto.getNlsText() + "')";
		
		ret = ret.replace( "\r\n", "\n" );
		ret = ret.replace( "\n", "#&#" );
		
		return ret;
	}
	
	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.nlsIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02617 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02617;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02617;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02617 = pageLimit;
	}	
	
}
