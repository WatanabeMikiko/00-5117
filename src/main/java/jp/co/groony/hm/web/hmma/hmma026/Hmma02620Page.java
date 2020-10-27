/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレターテンプレート一覧
 * @author shirokawa
 *
 */
public class Hmma02620Page extends Hmma026Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート一覧のIndex
	 */
	@PageScope
	public int nlTemplateIndex;
	/**
	 * ニュースレターテンプレート一覧
	 */
	@PageScope
	public List<NewsLetterTemplateDto> nlTemplateItems;
	/**
	 * ニュースレターテンプレート一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * ニュースレターテンプレート一覧項目（ニュースレター名）
	 */
	@PageScope
	public String nltNlName;
	/**
	 * ニュースレターテンプレート一覧項目（ニュースレターテンプレート名）
	 */
	@PageScope
	public String nltName;
	/**
	 * ニュースレターテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit02620Items;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;
	
	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp timestamp;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレター一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer nltNo;
	
	
/*----------------------------------------------*/
/* 画面保持項目	Hmma02620						*/
/*----------------------------------------------*/		
	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schNltName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02620;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02620;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02620;
	
	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit02620Index;	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer nltNoSelected;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02620;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02620;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02620;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02620;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02620;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma02620Logic hmma02620Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02620";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02620Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		//初期検索
		if(GrStr.isBlank(this.sortType02620)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType02620 = HmConst.SORT_NLT_NAME_ASC;
		}
		this.nltSerch(false);
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		return null;
	}

	/**
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schNltName,pageNum02620,sortType02620,pageLimit02620")
	public Class doHmma02621() {
		
		return Hmma02621Page.class;
	}
	
	/**
	 * 自動マーケティングメニュー画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schTenpoGroup")
	public Class doHmma02640() {
		
		return Hmma02640Page.class;
	}
	
	
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02620Items.get( this.pageLimit02620Index );
		
		this.pageLimit02620 = formListDto.getValue();
		
		//再検索
		this.nltSerch(false);
		
		return null;
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02620Form:pageLimit02620Items:" + this.pageLimit02620Index + ":doSelectPageLimit');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02620Items.get( this.pageLimit02620Index );
		
		if( null == this.pageLimit02620 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02620 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}	
	
	
	
	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {
		
		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.nltSerch(true);
		
		return null;
	}

	/**
	 * テンプレート内容表示
	 * @author shimajiri;2010/12/17
	 * @return
	 */
	public Class doHmma02622(){
		this.nltNoSelected = this.nlTemplateItems.get(this.nlTemplateIndex).getNltNo();
		return Hmma02622Page.class;
	}
	
	
/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/

	/**
	 * 登録日時ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort() {

		//データ検索
		this.sortType02620 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02620 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * テンプレート名ソートボタン処理
	 * @return
	 */
	public Class doNltNameSort() {

		//データ検索
		this.sortType02620 = true == HmConst.SORT_NLT_NAME_ASC.equals( this.sortType02620 ) ? HmConst.SORT_NLT_NAME_DESC : HmConst.SORT_NLT_NAME_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}	
	
	/**
	 * ニュースレターテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void nltSerch(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		//全件数取得
		this.allDataCnt = this.hmma02620Logic.selectNltDataCnt(this.hansokuUserDto.getCompanyCd(), this.schNltName);
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//ニュースレターテンプレート名一覧の取得（ページ単位）
		this.nlTemplateItems = this.hmma02620Logic.selectNltPage(this);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02620 == null ? 0 : this.page02620;
		this.clkPrevFlg = this.clkPrevFlg02620 == null ? false : this.clkPrevFlg02620;
		this.clkNextFlg = this.clkNextFlg02620 == null ? false : this.clkNextFlg02620;
		this.clkLastFlg = this.clkLastFlg02620 == null ? false : this.clkLastFlg02620;
		this.lastPageNum = this.lastPageNum02620 == null ? 0 : this.lastPageNum02620;
		
		this.page02620 = null;
		this.clkPrevFlg02620 = null;
		this.clkNextFlg02620 = null;
		this.clkLastFlg02620 = null;
		this.lastPageNum02620 = null;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 * @throws Exception 
	 */
	public Class doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma02620Logic.deleteNlt(this.nlTemplateItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.nltSerch(true);
		
		return null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02620Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02620 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02620;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02620;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02620 = pageLimit;
	}
    
	/**
	 * 登録日時ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType02620 ) ? "display:inline;" : "display:none;";
	}    
    
	/**
	 * 登録日時ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType02620 ) ? "display:inline;" : "display:none;";
	}    

	/**
	 * テンプレート名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoNltNameSortAscStyle(){

		return true == HmConst.SORT_NLT_NAME_ASC.equals( this.sortType02620 ) ? "display:inline;" : "display:none;";
	}  	
	
	/**
	 * テンプレート名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDoNltNameSortDescStyle(){

		return true == HmConst.SORT_NLT_NAME_DESC.equals( this.sortType02620 ) ? "display:inline;" : "display:none;";
	}  	

	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getNltrowStyleClass() {
		return (nlTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02620','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02620','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02620','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02620','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage026('02620','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage026('02620','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 
	 * @author shimajiri;2010/12/17
	 * @return
	 */
	public String gethmma02622Onclick(){
		return "linkSubmit('includeChildBody:hmma02620Form:nlTemplateItems:" + this.nlTemplateIndex + ":doHmma02622')";
	}
	
	
}
