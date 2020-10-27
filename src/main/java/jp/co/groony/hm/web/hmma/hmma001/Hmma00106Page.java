/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ユーザグループ一覧
 * @author ootsubo
 *
 */
public class Hmma00106Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00106Logic hmma00106Logic;
	
	/**
	 * ユーザグループ一覧のインデックス
	 */
	public int haUserGrpIndex;

	/**
	 * ユーザグループリスト
	 */
	@PageScope
	public List<HaUserGroupDto> haUserGrpItems;

	/**
	 * 販促ユーザグループ名
	 */
	@PageScope
	public String haUserGrpName;
	
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00106Items;
	
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	
	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit00106Index;
	
	/**
	 * ユーザグループコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00106;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00106;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00106;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00106;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00106;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//１ページのデータ件数リストの設定
		this.pageLimit00106Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		this.haUserGrpSerch(false);
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
	
	/**
	 * ユーザグループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void haUserGrpSerch(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		//初期検索
		if(GrStr.isBlank(this.sortType00106)){
			//デフォルトソートはユーザ名の昇順
			this.sortType00106 = HmConst.SORT_HA_USERGRP_ASC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmma00106Logic.selectHaUserGrpAllCnt( this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// ユーザ一覧の取得（ページ単位）
		this.haUserGrpItems = this.hmma00106Logic.selectHaUserGrp( this );
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00106 == null ? 0 : this.page00106;
		this.clkPrevFlg = this.clkPrevFlg00106 == null ? false : this.clkPrevFlg00106;
		this.clkNextFlg = this.clkNextFlg00106 == null ? false : this.clkNextFlg00106;
		this.clkLastFlg = this.clkLastFlg00106 == null ? false : this.clkLastFlg00106;
		this.lastPageNum = this.lastPageNum00106 == null ? 0 : this.lastPageNum00106;
		
		this.page00106 = null;
		this.clkPrevFlg00106 = null;
		this.clkNextFlg00106 = null;
		this.clkLastFlg00106 = null;
		this.lastPageNum00106 = null;
	}
	
	/**
	 * 検索ボタン処理
	 */
	public Class doSerch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.haUserGrpSerch(true);
		
		return null;
	}
	
	/**
	 * グループ削除処理
	 * @return
	 */
	public Class doDelete() throws IOException {
		
		if( null == this.haUserGrpItems.get( haUserGrpIndex ) ) {
			return null;
		}
		HaUserGroupDto haUserGroupDto =
			this.haUserGrpItems.get( haUserGrpIndex );
		
		// 削除
		int cnt = this.hmma00106Logic.doDelete( haUserGroupDto );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		
		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.haUserGrpSerch(true);
		
		return null;
	}

/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * ユーザグループ名ソートボタン処理
	 * @return
	 */
	public Class doHaUserGrpNameSort() {
		
		//データ検索
		this.sortType00106 = true == HmConst.SORT_HA_USERGRP_ASC.equals( this.sortType00106 ) ? HmConst.SORT_HA_USERGRP_DESC : HmConst.SORT_HA_USERGRP_ASC;
		this.haUserGrpSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ユーザ一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class doHmma00100() {
		
		return Hmma00100Page.class;
	}
	
	/**
	 * 登録画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100,pageNum00106,sortType00106,pageLimit00106")
	public Class doHmma00107() {
		return Hmma00107Page.class;
	}

	/**
	 * 編集画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserGrpCd,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100,pageNum00106,sortType00106,pageLimit00106")
	public Class doHmma00108() {
		
		if( null == this.haUserGrpItems.get( haUserGrpIndex ) ) {
			return null;
		}
		HaUserGroupDto haUserGroupDto =
			this.haUserGrpItems.get( haUserGrpIndex );
		
		this.haUserGrpCd = haUserGroupDto.getHaUserGrpCd();
		
		return Hmma00108Page.class;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00106Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ユーザグループ名ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	public String getHaUserGrpNameSortAscStyle(){

		return true == HmConst.SORT_HA_USERGRP_ASC.equals( this.sortType00106 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ユーザグループ名ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	public String getHaUserGrpNameSortDescStyle(){

		return true == HmConst.SORT_HA_USERGRP_DESC.equals( this.sortType00106 ) ? "display:inline;" : "display:none;";
	}
	
	
	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00108LinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma00106Form:haUserGrpItems:" + this.haUserGrpIndex + ":doHmma00108');";
		
	}
	
	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		
		return 	"deleteConfirm001('includeChildBody:hmma00106Form:haUserGrpItems:" + this.haUserGrpIndex + ":doDelete');";
		
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String gethaUserGrprowStyleClass() {
		return (this.haUserGrpIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00106','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage001('00106','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00106','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage001('00106','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit00106Items.get( this.pageLimit00106Index );
		
		this.pageLimit00106 = formListDto.getValue();
		
		//再検索
		this.haUserGrpSerch(true);
		
		return null;
	}
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma00106Form:pageLimit00106Items:" + this.pageLimit00106Index + ":doSelectPageLimit');";
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit00106Items.get( this.pageLimit00106Index );
		
		if( null == this.pageLimit00106 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit00106 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage001('00106','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage001('00106','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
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
		this.pageNum00106 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00106;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00106;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00106 = pageLimit;
	}
}
