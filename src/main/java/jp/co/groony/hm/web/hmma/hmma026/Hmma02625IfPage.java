/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレター登録（テンプレート選択）
 * @author shirokawa
 *
 */
public class Hmma02625IfPage extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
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
	public List<FormListDto> pageLimit02625Items;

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
	@SubapplicationScope
	public String value;	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer nltNo;
	
/*----------------------------------------------*/
/* 画面保持項目	Hmma02625						*/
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
	public int pageNum02625;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02625;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02625;
	
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit02625Index;	
	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02625;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02625;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02625;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02625;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02625;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02625IfLogic hmma02625IfLogic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02625";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02625Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		//初期検索
		if(GrStr.isBlank(this.sortType02625)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType02625 = HmConst.SORT_NLT_NAME_ASC;
		}
		this.nltSerch(false);
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		return null;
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
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc() {

		//データ検索
		this.sortType02625 = HmConst.SORT_REGDATE_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * 登録日付ソートボタン▼処理
	 * @return
	 */
	public Class doRegDateSortDesc() {

		//データ検索
		this.sortType02625 = HmConst.SORT_REGDATE_DESC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * テンプレート名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doNltNameSortAsc() {

		//データ検索
		this.sortType02625 = HmConst.SORT_NLT_NAME_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * テンプレート名ソートボタン▼処理
	 * @return
	 */
	public Class doNltNameSortDesc() {

		//データ検索
		this.sortType02625 = HmConst.SORT_NLT_NAME_DESC;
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
		this.allDataCnt = this.hmma02625IfLogic.selectNltDataCnt(this.hansokuUserDto.getCompanyCd(), this.schNltName);
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//ニュースレターテンプレート名一覧の取得（ページ単位）
		this.nlTemplateItems = this.hmma02625IfLogic.selectNltPage(this);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02625 == null ? 0 : this.page02625;
		this.clkPrevFlg = this.clkPrevFlg02625 == null ? false : this.clkPrevFlg02625;
		this.clkNextFlg = this.clkNextFlg02625 == null ? false : this.clkNextFlg02625;
		this.clkLastFlg = this.clkLastFlg02625 == null ? false : this.clkLastFlg02625;
		this.lastPageNum = this.lastPageNum02625 == null ? 0 : this.lastPageNum02625;
		
		this.page02625 = null;
		this.clkPrevFlg02625 = null;
		this.clkNextFlg02625 = null;
		this.clkLastFlg02625 = null;
		this.lastPageNum02625 = null;
	}
	
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02625Items.get( this.pageLimit02625Index );
		
		this.pageLimit02625 = formListDto.getValue();
		
		//再検索
		this.nltSerch(false);
		
		return null;
	}	
	
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02625IfForm:pageLimit02625Items:" + this.pageLimit02625Index + ":doSelectPageLimit');";
	}	
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02625Items.get( this.pageLimit02625Index );
		
		if( null == this.pageLimit02625 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02625 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}	
	
	
	
	
	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma02609() {
		return Hmma02609Page.class;
	}
	
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02625IfPage.class;
	}
	
	/**
	 * ニュースレターテンプレート詳細ページ遷移
	 * @return
	 */
	public Class doHmma02629() {
		return Hmma02629Page.class;
	}
	
	/**
	 * 権限設定
	 */
	private void setAuthority(){
		
	}
	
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
		this.pageNum02625 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02625;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02625;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02625 = pageLimit;
	}
    
	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortAscDisabled(){

		if(HmConst.SORT_REGDATE_ASC.equals(this.sortType02625)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortDescDisabled(){

		if(HmConst.SORT_REGDATE_DESC.equals(this.sortType02625)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * テンプレート名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoNltNameSortAscDisabled(){

		if(HmConst.SORT_NLT_NAME_ASC.equals(this.sortType02625)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * テンプレート名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoNltNameSortDescDisabled(){

		if(HmConst.SORT_NLT_NAME_DESC.equals(this.sortType02625)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getNltrowStyleClass() {
		return (nlTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02625','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02625','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02625','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02625','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage026('02625','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage026('02625','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	
	/**
	 * テンプレート選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getselectNltOnclick(){
		return "moveSelectedValue('" + this.nltNo + "','includeChildBody:hmma02625IfForm:doHmma02609');";
	}

	/**
	 * テンプレートonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoHmma02629LinkOnclick(){
		return "moveSelectedValue('" + this.nltNo + "','includeChildBody:hmma02625IfForm:nlTemplateItems:" + this.nlTemplateIndex + ":doHmma02629');";		

	}
	
	
}
