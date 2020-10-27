/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.RezeptLinkCsvErrDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 他社レセコン
 * 未連携顧客をレセコンから取込 エラー一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01773Page extends Hmma017Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 担当営業一覧のIndex
	 */
	@PageScope
	public int rezeptLinkCsvErrDtoIndex;
	/**
	 * 担当営業一覧
	 */
	@PageScope
	public List<RezeptLinkCsvErrDto> rezeptLinkCsvErrDtoItems;

	/**
	 * レセコン患者番号
	 */
	@PageScope
	public String outsideRezeptKokyakuCd;

	/**
	 * エラーメッセージ
	 */
	@PageScope
	public String errMsg;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01773Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01773Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 会社コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_companyCd;
	/**
	 * 会社名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_companyName;

	/**
	 * 店舗コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_officeCd;
	/**
	 * 店舗名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_officeName;

	/**
	 * ダイナミックタスクのID（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_dtaskId;

	/**
	 * エラーファイル名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_errorFileName;


	/**
	 * 営業担当一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01773;
	/**
	 * 営業担当一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01773;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01773;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma01773Logic hmma01773Logic;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01773;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01773;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01773;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01773;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01773;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		//１ページのデータ件数リストの設定
		this.pageLimit01773Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.taSerch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01773 == null ? 0 : this.page01773;
		this.clkPrevFlg = this.clkPrevFlg01773 == null ? false : this.clkPrevFlg01773;
		this.clkNextFlg = this.clkNextFlg01773 == null ? false : this.clkNextFlg01773;
		this.clkLastFlg = this.clkLastFlg01773 == null ? false : this.clkLastFlg01773;
		this.lastPageNum = this.lastPageNum01773 == null ? 0 : this.lastPageNum01773;

		this.page01773 = null;
		this.clkPrevFlg01773 = null;
		this.clkNextFlg01773 = null;
		this.clkLastFlg01773 = null;
		this.lastPageNum01773 = null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.taSerch(true);

		return null;
	}

	/**
	 * 担当営業者一覧取得
	 * @param initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void taSerch( final boolean initPageFlg ){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件取得
		this.allDataCnt = this.hmma01773Logic.selectTaeDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//担当営業者一覧の取得（ページ単位）
		this.rezeptLinkCsvErrDtoItems = this.hmma01773Logic.selectTaePage(this);

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		return Hmma01773Page.class;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doHmma01772() {

		return Hmma01772Page.class;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01773 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01773;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01773;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01773 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01773','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01773','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01773','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01773','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01773','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01773','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01773Form:pageLimit01773Items:" + this.pageLimit01773Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01773Items.get( this.pageLimit01773Index );

		this.pageLimit01773 = formListDto.getValue();

		//検索結果が無い場合は終了
		if (this.rezeptLinkCsvErrDtoItems == null || this.rezeptLinkCsvErrDtoItems.size() == 0) {
			return null;
		}

		//再検索
		this.taSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01773Items.get( this.pageLimit01773Index );

		if( null == this.pageLimit01773 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01773 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTarowStyleClass() {
		return (this.rezeptLinkCsvErrDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
