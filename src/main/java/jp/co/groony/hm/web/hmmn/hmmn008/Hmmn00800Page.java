/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn008;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品金額変更日設定
 * @author kakuta
 *
 */
public class Hmmn00800Page extends HmmnPage {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 検索項目（社名）
	 */
	@SubapplicationScope
	public String coSyaMeiCond;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 利用会社一覧のIndex
	 */
	public int companyIndex;
	/**
	 * 利用会社一覧
	 */
	@PageScope
	public List<CompanyDto> companyItems;
	/**
	 * 一覧項目（会社コード）
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * 一覧表示項目(社名)
	 */
	@PageScope
	public String coSyaMei;
	/**
	 * 一覧表示項目(適用年月日)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSave")
	@PageScope
	public Timestamp applyNewPriceDate;
	/**
	 * 一覧表示項目(適用済フラグ)
	 */
	@PageScope
	public boolean applyNewPriceFlag;
	/**
	 * 一覧非表示項目(適用年月日設定フラグ)
	 */
	@PageScope
	public boolean applyNewPriceDateSetFlag;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum00800;
	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType00800;
	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00800;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmmn00800Logic hmmn00800Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		if(GrStr.isBlank(this.sortType00800)){
			//デフォルトソート条件設定
			this.sortType00800 = HmConst.SORT_COMPANYCD_DESC;
		}

		if(null == this.companyItems){
			//検索
			this.search(false);
		}

		return null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class doSearch() {

		// データ検索
		this.search( true );

		return Hmmn00800Page.class;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void search( final boolean initPageFlg ){

		// 一覧の取得（ページ単位）
		this.companyItems = this.hmmn00800Logic.selectCompanyList(this.coSyaMeiCond, this.sortType00800);

	}

	/**
	 * 会社コードソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCompanyCdSortAsc() {

		//データ検索
		this.sortType00800 = HmConst.SORT_COMPANYCD_ASC;
		//検索タイプ分析
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return Hmmn00800Page.class;
	}

	/**
	 * 会社コードソートボタン▼処理
	 * @return
	 */
	public Class doCompanyCdSortDesc() {

		//データ検索
		this.sortType00800 = HmConst.SORT_COMPANYCD_DESC;
		//検索タイプ分析
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return Hmmn00800Page.class;
	}

	/**
	 * 社名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCoSyaMeiSortAsc() {

		//データ検索
		this.sortType00800 = HmConst.SORT_CO_SYAMEI_ASC;
		//検索タイプ分析
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return Hmmn00800Page.class;
	}

	/**
	 * 社名ソートボタン▼処理
	 * @return
	 */
	public Class doCoSyaMeiSortDesc() {

		//データ検索
		this.sortType00800 = HmConst.SORT_CO_SYAMEI_DESC;
		//検索タイプ分析
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return Hmmn00800Page.class;
	}

	/**
	 * 保存ボタン
	 * @return
	 */
	public Class doSave() {

		this.hmmn00800Logic.save(this);

		//検索
		this.search(false);

		return null;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * 会社コードソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCompanyCdSortAscDisabled(){

		if(HmConst.SORT_COMPANYCD_ASC.equals(this.sortType00800)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 会社コードソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCompanyCdSortDescDisabled(){

		if(HmConst.SORT_COMPANYCD_DESC.equals(this.sortType00800)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 社名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortAscDisabled(){

		if(HmConst.SORT_CO_SYAMEI_ASC.equals(this.sortType00800)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 社名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCoSyaMeiSortDescDisabled(){

		if(HmConst.SORT_CO_SYAMEI_DESC.equals(this.sortType00800)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCompanyrowStyleClass() {
		return (companyIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getApplyNewPriceFlagDisp() {
		return applyNewPriceFlag == true ? "適用済": "未適用";
	}
	
	/**
	 * 適用年月日 onchange
	 * @return
	 */
	public String getApplyNewPriceDateOnchange() {
		return "setApplyNewPriceDateSetFlag(" + companyIndex + ");";
	}
}
