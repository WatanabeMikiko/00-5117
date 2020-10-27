/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート署名一覧
 * @author ootsubo
 *
 */
public class Hmma01370Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01370Logic hmma01370Logic;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01370Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01370Index;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01370;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01370;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01370;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01370;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01370;
/*----------------------------------------------*/
/* 一覧表示項目									*/
/*----------------------------------------------*/
	/**
	 * 署名一覧のインデックス
	 */
	public int signatureIndex;

	/**
	 * 署名一覧リスト
	 */
	@PageScope
	public List<MailSignatureDto> signatureItems;

	/**
	 * 署名名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String sigName;

	/**
	 * 署名内容
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=4000, target="doUpdate")
	public String sigText;

	/**
	 * 画面入力用削除フラグ
	 */
	@PageScope
	public boolean chkFlgInput;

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

		if(GrStr.isBlank(this.sortType01370)){
			//デフォルトソートは署名名称の昇順
			this.sortType01370 = HmConst.SORT_SMS_NAME_ASC;
		}

		this.smsSerch(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		this.pageLimit01370Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 署名一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smsSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma01370Logic.selectSignatureAllCnt( this.hansokuUserDto.getCompanyCd() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 署名一覧の取得（ページ単位）
		this.signatureItems = this.hmma01370Logic.selectSignature( this );

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01370 == null ? 0 : this.page01370;
		this.clkPrevFlg = this.clkPrevFlg01370 == null ? false : this.clkPrevFlg01370;
		this.clkNextFlg = this.clkNextFlg01370 == null ? false : this.clkNextFlg01370;
		this.clkLastFlg = this.clkLastFlg01370 == null ? false : this.clkLastFlg01370;
		this.lastPageNum = this.lastPageNum01370 == null ? 0 : this.lastPageNum01370;

		this.page01370 = null;
		this.clkPrevFlg01370 = null;
		this.clkNextFlg01370 = null;
		this.clkLastFlg01370 = null;
		this.lastPageNum01370 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01370Page.class;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01370Items.get( this.pageLimit01370Index );

		this.pageLimit01370 = formListDto.getValue();

		//再検索
		this.smsSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01370Form:pageLimit01370Items:" + this.pageLimit01370Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01370','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01370','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01370Items.get( this.pageLimit01370Index );

		if( null == this.pageLimit01370 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01370 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}



	/**
	 * 新規追加
	 * @return
	 */
	public Class doAdd() {

		this.signatureItems.add( 0, new MailSignatureDto() );

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		// 更新
		int cnt = this.hmma01370Logic.doUpdate( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());

		// 再検索
		this.smsSerch( false );

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		// 削除
		int cnt = this.hmma01370Logic.doDelete( this );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 再検索
		this.smsSerch( false );

		return null;
	}

	/**
	 * 戻る
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		return Hmma01300Page.class;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smsSerch(true);

		return null;
	}

/*----------------------------------------------*/
/* ソートメソッド								*/
/*----------------------------------------------*/
	/**
	 * メルマガタイトルソートボタン処理
	 * @return
	 */
	public Class doSmsNameSort() {

		// データ検索
		this.sortType01370 = true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType01370 ) ? HmConst.SORT_SMS_NAME_DESC : HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}




	/**
	 * 署名名称ソートボタン▲（昇順）処理
	 * @return
	 */
	/*
	public Class doSmsNameSortAsc() {

		//データ検索
		this.sortType01370 = HmConst.SORT_SMS_NAME_ASC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}
	*/

	/**
	 * 署名名称ソートボタン▼（降順）処理
	 * @return
	 */
	/*
	public Class doSmsNameSortDesc() {

		//データ検索
		this.sortType01370 = HmConst.SORT_SMS_NAME_DESC;
		this.smsSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}
	*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * メルマガタイトルソート（昇順）表示・非表示
	 * @return
	 */
	public String getdoSmsNameSortAscStyle(){

		return true == HmConst.SORT_SMS_NAME_ASC.equals( this.sortType01370 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソート（降順）表示・非表示
	 * @return
	 */
	public String getdoSmsNameSortDescStyle(){

		return true == HmConst.SORT_SMS_NAME_DESC.equals( this.sortType01370 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 署名名称ソートボタン▲（昇順）活性・不活性
	 * @return
	 */
	/*
	public boolean getdoSmsNameSortAscDisabled(){

		if(HmConst.SORT_SMS_NAME_ASC.equals(this.sortType01370)){
			return true;
		}else{
			return false;
		}
	}
	*/

	/**
	 * 署名名称ソートボタン▼（降順）活性・不活性
	 * @return
	 */
	/*
	public boolean getdoSmsNameSortDescDisabled(){

		if(HmConst.SORT_SMS_NAME_DESC.equals(this.sortType01370)){
			return true;
		}else{
			return false;
		}
	}
	*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {
//		return (this.signatureIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
		return HmConst.CLASS_ODD;
	}

	/**
	 * 選択チェックボックス 活性・不活性
	 * @return
	 */
	public boolean getchkFlgInputDisabled(){

		MailSignatureDto mailSignatureDto =
			this.signatureItems.get( this.signatureIndex );

		if( false == mailSignatureDto.isOldDataFLg() ) {
			return true;
		} else {
			return false;
		}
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
		this.pageNum01370 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01370;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01370;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01370 = pageLimit;
	}
}
