/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CustomerPerJobDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 必要人数の算出（設定）
 * @author shirokawa
 *
 */
public class Hmma02225Page extends Hmma022Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 順序(追加用)
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer cpjDispOrderIns;
	/**
	 * 職種名(追加用)
	 */
	@Required(target="doInsert")
	@Length(maximum=25, target="doInsert")
	@PageScope
	public String cpjJobNameIns;
	/**
	 * 対応客数(追加用)
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@LongRange(minimum = 1, target="doInsert")
	@PageScope
	public Integer cpjLimitIns;
	
	/**
	 * 職種リスト
	 */
	@PageScope
	public List<CustomerPerJobDto> cpjPerJobItems;
	/**
	 * 職種リストインデックス
	 */
	@PageScope
	public Integer cpjPerJobIndex;
	/**
	 * 職種番号（一覧）
	 */
	@PageScope
	public Integer cpjJobNo;
	/**
	 * 順序（一覧）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer cpjDispOrder;
	/**
	 * 職種名（一覧）
	 */
	@Required(target="doUpdate")
	@Length(maximum=25, target="doUpdate")
	@PageScope
	public String cpjJobName;
	/**
	 * 対応客数限度(表示用)
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@LongRange(minimum = 1, target="doUpdate")
	@PageScope
	public Integer cpjLimit;
	
	/**
	 * 分析開始年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;
	/**
	 * 分析終了年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;
	
	/**
	 * 戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;	

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02225Items;	
	
	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit02225Index;	
	
	/**
	 * アンケート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02225;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02225;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02225;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02225;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02225;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02225;	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02225";
	
	/**
	 * 画面ロジック
	 */
	public Hmma02225Logic hmma02225Logic;
	
/*----------------------------------------------*/
/* メソッド									　　*/
/*----------------------------------------------*/	

	/**
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//選択中の単独店舗グループコードから店舗名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//職種リスト取得
		this.cpjPerJobItems = this.hmma02225Logic.selectCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd);
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		this.pageLimit02225Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);		
		
		jobSerch(false);
		
		return null;
	}
	
	/**
	 * 画面遷移
	 * @return
	 */
	public Class doReturn() {
		
		return this.windowRetPage;
	}

	/**
	 * 挿入
	 * @return
	 */
	public Class doInsert() {
	
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//職種追加
		this.hmma02225Logic.insCustomerPerJob(this.getHansokuUserDto(),this.cpjDispOrderIns,this.cpjJobNameIns,this.cpjLimitIns,officeCd);
		
		//職種リスト再取得
//		this.cpjPerJobItems = this.hmma02225Logic.selectCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd);
		
		jobSerch(true);
		
		//入力項目クリア
		this.cpjDispOrderIns = null;
		this.cpjJobNameIns = null;
		this.cpjLimitIns = null;
		
		return null;
	}
	
	/**
	 * 消去
	 * @return
	 */
	public Class doDelete() {
		
		//職種削除
		this.hmma02225Logic.delCustomerPerJob(this.cpjPerJobItems.get(this.cpjPerJobIndex));
		
		//選択中の単独店舗グループコードから店舗コード取得
//		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//職種リスト再取得
//		this.cpjPerJobItems = this.hmma02225Logic.selectCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd);
		jobSerch(true);		
		
		return null;
	}
	
	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		//更新
		this.hmma02225Logic.updateCustomerPerJob(this.cpjPerJobItems.get(this.cpjPerJobIndex));
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		
		//職種リスト再取得
		this.cpjPerJobItems = this.hmma02225Logic.selectCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd);
		
		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02225Page.class;
	}	
	
	
	/**
	 * ジョブ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void jobSerch(final boolean initPageFlg){

		//初期検索
		if(GrStr.isBlank(this.sortType02225)){
			//デフォルトソートはアンケート公開開始日時（降順）
			this.sortType02225 = HmConst.SORT_DISPORDER_ASC;
		}	
		
		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));		
		
		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02225Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		//初期検索
		if(GrStr.isBlank(this.sortType02225)){
			//デフォルトソートはアンケート公開開始日時（降順）
			this.sortType02225 = HmConst.SORT_ENQOPENDT_DESC;
		}
		
		//全件数取得
		this.allDataCnt = this.hmma02225Logic.selectCountCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd);
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//アンケート一覧の取得（ページ単位）
		this.cpjPerJobItems =  this.hmma02225Logic.selectLimitCustomerPerJob(this.getHansokuUserDto().getCompanyCd(),officeCd,this);

		
	}	
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02225 == null ? 0 : this.page02225;
		this.clkPrevFlg = this.clkPrevFlg02225 == null ? false : this.clkPrevFlg02225;
		this.clkNextFlg = this.clkNextFlg02225 == null ? false : this.clkNextFlg02225;
		this.clkLastFlg = this.clkLastFlg02225 == null ? false : this.clkLastFlg02225;
		this.lastPageNum = this.lastPageNum02225 == null ? 0 : this.lastPageNum02225;
		
		this.page02225 = null;
		this.clkPrevFlg02225 = null;
		this.clkNextFlg02225 = null;
		this.clkLastFlg02225 = null;
		this.lastPageNum02225 = null;
	}	
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02225Items.get( this.pageLimit02225Index );
		
		if( null == this.pageLimit02225 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02225 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}	

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02225Items.get( this.pageLimit02225Index );
		
		this.pageLimit02225 = formListDto.getValue();
		
		//再検索
		this.jobSerch(false);
		
		return null;
	}	
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02225Form:pageLimit02225Items:" + this.pageLimit02225Index + ":doSelectPageLimit');";
	}	
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage022('02225','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage022('02225','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	
/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/

	/**
	 * 順序ソートボタン処理
	 * @return
	 */
	public Class doOrderSort() {

		//データ検索
		this.sortType02225 = true == HmConst.SORT_DISPORDER_ASC.equals( this.sortType02225 ) ? HmConst.SORT_DISPORDER_DESC : HmConst.SORT_DISPORDER_ASC;
		this.jobSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}	
	
	/**
	 * 必要職種名ソートボタン処理
	 * @return
	 */
	public Class doJobNameSort() {

		//データ検索
		this.sortType02225 = true == HmConst.SORT_JOBNAME_ASC.equals( this.sortType02225 ) ? HmConst.SORT_JOBNAME_DESC : HmConst.SORT_JOBNAME_ASC;
		this.jobSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}		
	
	/**
	 * 対応客数限度ソートボタン処理
	 * @return
	 */
	public Class doLimitSort() {

		//データ検索
		this.sortType02225 = true == HmConst.SORT_LIMIT_ASC.equals( this.sortType02225 ) ? HmConst.SORT_LIMIT_DESC : HmConst.SORT_LIMIT_ASC;
		this.jobSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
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
	
/*----------------------------------------------*/
/* ダイナミックプロパティ					　　*/
/*----------------------------------------------*/	

	/**
	 * 順序ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoOrderSortAscStyle(){

		return true == HmConst.SORT_DISPORDER_ASC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 順序ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoOrderSortDescStyle(){

		return true == HmConst.SORT_DISPORDER_DESC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}	
	
	/**
	 * 必要職種名ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoJobNameSortAscStyle(){

		return true == HmConst.SORT_JOBNAME_ASC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 必要職種名ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoJobNameSortDescStyle(){

		return true == HmConst.SORT_JOBNAME_DESC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}	
	
	/**
	 * 対応客数限度ソート（昇順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoLimitSortAscStyle(){

		return true == HmConst.SORT_LIMIT_ASC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 対応客数限度ソート（降順）ボタン 活性・不活性化
	 * @return
	 */
	public String getDoLimitSortDescStyle(){

		return true == HmConst.SORT_LIMIT_DESC.equals( this.sortType02225 ) ? "display:inline;" : "display:none;";
	}		
	
	
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	//職種リスト
	public String getCpjPerJobrowStyleClass() {
		return ( this.cpjPerJobIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN
				: HmConst.CLASS_ODD;
	}
	
	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoUpdateLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02225Form:cpjPerJobItems:" + this.cpjPerJobIndex + ":doUpdate');";
		
	}	
	
	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02225Form:cpjPerJobItems:" + this.cpjPerJobIndex + ":doDelete');";
		
	}	
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02225 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02225;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02225;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02225 = pageLimit;
	}	
}
