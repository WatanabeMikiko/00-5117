/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SupplierDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 仕入先一覧
 * @author shirokawa
 */
public class Hmma09090Page extends Hmma090Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先リスト
	 */
	@PageScope
	public List<SupplierDto> supplierItems;
	
	/**
	 * 仕入先リストのインデックス
	 */
	@PageScope
	public Integer supplierIndex;
	
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;
	
	/**
	 * 仕入先コード
	 */
	@PageScope
	public Integer supplierCd;
	
	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;
	
	/**
	 * 商品で使用されているフラグ
	 */
	@PageScope
	public boolean goodsUseFlg;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09090;
	/**
	 * 商品一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit09090;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09090Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit09090Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page09090;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg09090;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum09090;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg09090;
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg09090;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09090Logic hmma09090Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09090";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		serch(true);
		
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
//		this.setAuthority();
		
		//１ページのデータ件数リストの設定
		if(null == this.pageLimit09090Items){
			this.pageLimit09090Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}
		
		return null;
	}
	
	/**
	 * 仕入先一覧取得
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 全件数取得
		this.allDataCnt = this.hmma09090Logic.selectCountByCompanyCd(this.getHansokuUserDto().getCompanyCd());
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		
		// 商品一覧の取得（ページ単位）
		this.supplierItems = this.hmma09090Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
		
	}
	
	/**
	 * 仕入先追加へ遷移
	 * @return
	 */
	public Class doHmma09091(){
		return Hmma09091Page.class;
	}
	
	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete(){
		
		//データ削除
		int cnt = this.hmma09090Logic.delete(this.getHansokuUserDto(), this.supplierItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		
		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);
		
		return null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage(){
		//検索
		this.serch(false);
		return null;
	}
	
	/**
	 * 表示件数選択時処理
	 *@return
	 */
	public Class doSelectPageLimit(){
		FormListDto formListDto =
			this.pageLimit09090Items.get( this.pageLimit09090Index );
		
		this.pageLimit09090 = formListDto.getValue();
		
		//再検索
		this.serch(true);
		
		return null;
	}
	
	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {
		this.page = this.page09090 == null ? 0 : this.page09090;
		this.clkPrevFlg = this.clkPrevFlg09090 == null ? false : this.clkPrevFlg09090;
		this.clkNextFlg = this.clkNextFlg09090 == null ? false : this.clkNextFlg09090;
		this.clkLastFlg = this.clkLastFlg09090 == null ? false : this.clkLastFlg09090;
		this.lastPageNum = this.lastPageNum09090 == null ? 0 : this.lastPageNum09090;
		
		this.page09090 = null;
		this.clkPrevFlg09090 = null;
		this.clkNextFlg09090 = null;
		this.clkLastFlg09090 = null;
		this.lastPageNum09090 = null;
	}
	
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum09090 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum09090;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimit09090;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09090 = pageLimit;
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSupplierrowStyleClass() {
		return (this.supplierIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('09090','doMoveSelfPage',0,false,false,false,0);";
		}
		
		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );
		
		return "movePage090('09090','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma09090Form:pageLimit09090Items:" + this.pageLimit09090Index + ":doSelectPageLimit');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto =
			this.pageLimit09090Items.get( this.pageLimit09090Index );
		
		if( null == this.pageLimit09090 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit09090 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

}
