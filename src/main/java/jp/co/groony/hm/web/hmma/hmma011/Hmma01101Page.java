/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PopDesignDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * POPデザイン一覧
 * @author ikemoto
 *
 */
public class Hmma01101Page extends Hmma011Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * POPデザイン一覧のIndex
	 */
	@PageScope
	public int popDesignRowIndex;
	/**
	 * POPデザイン一覧列リスト
	 */
	@PageScope
	public List<PopDesignRowDto> popDesignRowItems;
	/**
	 * POPデザイン一覧列
	 */
	@PageScope
	public PopDesignRowDto popDesignRow;
	/**
	 * POPデザイン一覧のIndex
	 */
	@PageScope
	public int popDesignColIndex;
	/**
	 * POPデザイン一覧行リスト
	 */
	@PageScope
	public List<PopDesignDto> popDesignColItems;
	/**
	 * POPデザイン一覧行
	 */
	@PageScope
	public PopDesignDto popDesignCol;

	/**
	 * POPカテゴリ名
	 */
	@SubapplicationScope
	public String pcName;

	/**
	 * POPカテゴリ番号
	 */
	@SubapplicationScope
	public Integer pcNo;

	/**
	 * POPデザイン表示列数
	 */
	@SubapplicationScope
	public Integer pcDesignCol;

	/**
	 * POPデザイン名
	 */
	@PageScope
	public String pdName;

	/**
	 * POPデザイン番号
	 */
	@SubapplicationScope
	public Integer pdNo;

	/**
	 * POPデータ表示列数
	 */
	@SubapplicationScope
	public Integer pcDataCol;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01101;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01101;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01101;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01101;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01101;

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
	public List<FormListDto> pageLimit01101Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01101Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01101;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01101;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01101;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01101Logic hmma01101Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma011_hmma01101";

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

		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit01101Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);


		//初期検索
		this.serch(false);

		this.pcDataCol = this.pcDesignCol;

		return null;
	}

	/**
	 * 検索
	 * @throws Exception
	 */
	public void serch(final boolean initPageFlg) throws Exception  {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01101Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// 全件数取得
		this.allDataCnt =
			this.hmma01101Logic.getDataCount(this.pcNo);


		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//初期検索
		this.popDesignRowItems = this.hmma01101Logic.selectPopDesign(this.pcNo
																	, this.pcDesignCol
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

		List<PopDesignDto> desList =
			this.popDesignRowItems.get(this.popDesignRowIndex).getPopDesignColItems();

		ret = desList.get(this.popDesignColIndex).getImageUrl();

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

		this.page = this.page01101 == null ? 0 : this.page01101;
		this.clkPrevFlg = this.clkPrevFlg01101 == null ? false : this.clkPrevFlg01101;
		this.clkNextFlg = this.clkNextFlg01101 == null ? false : this.clkNextFlg01101;
		this.clkLastFlg = this.clkLastFlg01101 == null ? false : this.clkLastFlg01101;
		this.lastPageNum = this.lastPageNum01101 == null ? 0 : this.lastPageNum01101;

		this.page01101 = null;
		this.clkPrevFlg01101 = null;
		this.clkNextFlg01101 = null;
		this.clkLastFlg01101 = null;
		this.lastPageNum01101 = null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01101 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01101;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01101;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01101 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws Exception {

		FormListDto formListDto =
			this.pageLimit01101Items.get( this.pageLimit01101Index );

		this.pageLimit01101 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01101Form:pageLimit01101Items:" + this.pageLimit01101Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01101Page.class;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01101Items.get( this.pageLimit01101Index );

		if( null == this.pageLimit01101 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01101 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
			return "movePage011('01101','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage011('01101','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

}
