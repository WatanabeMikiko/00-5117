/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * アンケート－個別指定配信顧客参照画面
 * @author T.Anzawa
 *
 */
public class Hmma01362Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 個別指定顧客リスト項目（送信STS）
	 */
	@PageScope
	public String kyaSecSendStatusName;

	/**
	 * アンケート名
	 */
	@SubapplicationScope
	public String enqName;

	/**
	 * 対象顧客リスト
	 */
	@PageScope
	public List<SendEnqTmpKokyakuDto> enqKokyakuItems;

	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer enqKokyakuIndex;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * アンケートページの埋め込みhtml
	 * またはURL
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String htmlCode;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01362;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01362;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01362;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01362;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01362;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01362Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01362Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01362;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01362;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01362Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.doSerch(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 配信リスト取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void doSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01362Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.enqueteLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.enqKokyakuItems = this.enqueteLogic.selTmpIndividualBySessionId(this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01362 == null ? 0 : this.page01362;
		this.clkPrevFlg = this.clkPrevFlg01362 == null ? false : this.clkPrevFlg01362;
		this.clkNextFlg = this.clkNextFlg01362 == null ? false : this.clkNextFlg01362;
		this.clkLastFlg = this.clkLastFlg01362 == null ? false : this.clkLastFlg01362;
		this.lastPageNum = this.lastPageNum01362 == null ? 0 : this.lastPageNum01362;

		this.page01362 = null;
		this.clkPrevFlg01362 = null;
		this.clkNextFlg01362 = null;
		this.clkLastFlg01362 = null;
		this.lastPageNum01362 = null;
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		SendEnqTmpKokyakuDto smceDto = this.enqKokyakuItems.get(this.enqKokyakuIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(smceDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + smceDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + smceDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
		}

		return ret;
	}

	/**
	 *  個別指定顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKorowStyleClass() {
		return (this.enqKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 戻る
	 * @return
	 */
	public String doBackPage() {

		return this.windowRetPage;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01362','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01362','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01362Items.get( this.pageLimit01362Index );

		if( null == this.pageLimit01362 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01362 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01362 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01362;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01362;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01362 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01362Items.get( this.pageLimit01362Index );

		this.pageLimit01362 = formListDto.getValue();

		//再検索
		this.doSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01362Form:pageLimit01362Items:" + this.pageLimit01362Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01362Page.class;
	}

}
