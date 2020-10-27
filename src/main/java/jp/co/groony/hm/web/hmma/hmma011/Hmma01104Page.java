/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PopDataDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 保存したテキスト一覧
 * @author kakuta
 *
 */
public class Hmma01104Page extends Hmma011Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * POPデータ一覧のIndex
	 */
	@PageScope
	public int popDataRowIndex;
	/**
	 * POPデータ一覧列リスト
	 */
	@PageScope
	public List<PopDataRowDto> popDataRowItems;
	/**
	 * POPデータ一覧列
	 */
	@PageScope
	public PopDataRowDto popDataRow;
	/**
	 * POPデータ一覧のIndex
	 */
	@PageScope
	public int popDataColIndex;
	/**
	 * POPデータ一覧行リスト
	 */
	@PageScope
	public List<PopDataDto> popDataColItems;
	/**
	 * POPデータ一覧行
	 */
	@PageScope
	public PopDataDto popDataCol;

	/**
	 * POPカテゴリ番号
	 */
	@SubapplicationScope
	public Integer pcNo;

	/**
	 * POPカテゴリ名
	 */
	@SubapplicationScope
	public String pcName;

	/**
	 * POPデザイン番号
	 */
	@SubapplicationScope
	public Integer pdNo;

	/**
	 * POPデータ番号
	 */
	@SubapplicationScope
	public Integer pdtNo;

	/**
	 * POPデータ名
	 */
	@SubapplicationScope
	public String pdtName;

	/**
	 * POPデータ表示列数
	 */
	@SubapplicationScope
	public Integer pcDataCol;

	/**
	 * POPデザイン表示列数
	 */
	@SubapplicationScope
	public Integer pcDesignCol;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01104;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01104;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01104;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01104;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01104;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01104Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01104Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01104;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01104;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01104;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01104Logic hmma01104Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma011_hmma01104";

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.serch(false);

		return null;
	}

	/**
	 * 検索
	 * @author hamada;2010/07/01
	 * @param initPageFlg
	 * @throws Exception
	 */
	public void serch(final boolean initPageFlg) throws Exception {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01104Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 全件数取得
		this.allDataCnt =
			this.hmma01104Logic.getDataCount(this.pcNo, this.hansokuUserDto.getCompanyCd());


		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);


		//初期検索
		this.popDataRowItems =
			this.hmma01104Logic.selectPopData(this.pcNo
											, this.pcDataCol
											, this.hansokuUserDto.getCompanyCd()
											, this.dispCntFrom-1
											, this.dispCntTo-this.dispCntFrom+1);
	}



	/**
	 * デザイン画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getImageUrlSrc() {

		String ret = null;

		List<PopDataDto> dataList =
			this.popDataRowItems.get(this.popDataRowIndex).getPopDataColItems();

		ret = dataList.get(this.popDataColIndex).getImageUrl() + "?" + GrStr.getRandomStr();

		return ret;
	}

	/**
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
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01104 == null ? 0 : this.page01104;
		this.clkPrevFlg = this.clkPrevFlg01104 == null ? false : this.clkPrevFlg01104;
		this.clkNextFlg = this.clkNextFlg01104 == null ? false : this.clkNextFlg01104;
		this.clkLastFlg = this.clkLastFlg01104 == null ? false : this.clkLastFlg01104;
		this.lastPageNum = this.lastPageNum01104 == null ? 0 : this.lastPageNum01104;

		this.page01104 = null;
		this.clkPrevFlg01104 = null;
		this.clkNextFlg01104 = null;
		this.clkLastFlg01104 = null;
		this.lastPageNum01104 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01104 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01104;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01104;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01104 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws Exception {

		FormListDto formListDto =
			this.pageLimit01104Items.get( this.pageLimit01104Index );

		this.pageLimit01104 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01104Form:pageLimit01104Items:" + this.pageLimit01104Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01104Page.class;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01104Items.get( this.pageLimit01104Index );

		if( null == this.pageLimit01104 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01104 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage011('01104','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage011('01104','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}
}
