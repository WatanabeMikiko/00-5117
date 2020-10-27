/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopCategoryDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * POPカテゴリ一覧
 * @author ikemoto
 *
 */
public class Hmma01100Page extends Hmma011Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * POPカテゴリ一覧列リスト
	 */
	@PageScope
	public List<PopCategoryRowDto> popCategoryRowItems;
	/**
	 * POPカテゴリ一覧列リストインデックス
	 */
	@PageScope
	public Integer popCategoryRowIndex;
	/**
	 * POPカテゴリ一覧列
	 */
	@PageScope
	public PopCategoryRowDto popCategoryRow;
	/**
	 * POPカテゴリ一覧行リスト
	 */
	@PageScope
	public List<PopCategoryDto> popCategoryColItems;
	/**
	 * POPカテゴリ一覧行リストインデックス
	 */
	public Integer popCategoryColIndex;
	/**
	 * POPカテゴリ一覧行
	 */
	@PageScope
	public PopCategoryDto popCategoryCol;

	/**
	 * POPカテゴリ名
	 */
	@PageScope
	public String pcName;
	
	/**
	 * POPカテゴリ番号
	 */
	@PageScope
	public Integer pcNo;

	/**
	 * POPデザイン表示列数
	 */
	@PageScope
	public Integer pcDesignCol;
	
	@PageScope
	public Integer pdCount;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * POPデータ番号
	 */
	@SubapplicationScope
	public Integer pdtNo;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma01100Logic hmma01100Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma011_hmma01100";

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
		
		//初期検索
		this.popCategoryRowItems = this.hmma01100Logic.selectPopCategory(3);
		
		if(popDeleteFlag) {
			//削除メッセージ
			FacesMessageUtil.addInfoMessage("Iapp1113", this.olist.toArray());
			popDeleteFlag = false;
		}
		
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
		
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	public String getgoHmma01101StyleClass	() {
		return "dtpMenu dtpMenu0" + (this.popCategoryColIndex + ( this.popCategoryRowIndex * 3) + 1) ;
	}
	

}
