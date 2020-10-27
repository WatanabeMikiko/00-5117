/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * DTPデザイン一覧
 * @author ikemoto
 *
 */
public class Hmmn00700Page extends Hmmn007Page{

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 検索条件項目（DTPカテゴリリスト）
	 */
	@PageScope
	public List<FormListDto> popCategoryItems;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * DTPデザイン一覧のIndex
	 */
	public int dtpDesignIndex;
	/**
	 * DTPデザイン一覧
	 */
	@PageScope
	public List<PopDesignDto> dtpDesignItems;
	/**
	 * DTPデザイン一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * DTPデザイン一覧項目（カテゴリ名）
	 */
	@PageScope
	public String pcName;

	/**
	 * DTPデザイン一覧項目（デザイン名）
	 */
	@PageScope
	public String pdName;

	/**
	 * DTPデザイン一覧項目（ファイル名）
	 */
	@PageScope
	public String pdImage;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00700Items;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * DTPデザイン一覧項目（カテゴリ番号）
	 */
	@SubapplicationScope
	public String pcNo;
	/**
	 * DTPデザイン一覧項目（デザイン番号）
	 */
	@SubapplicationScope
	public String pdNo;
	/**
	 * 削除カウント
	 */
	@SubapplicationScope
	public Integer delCnt;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 削除項目表示フラグ
	 */
	@PageScope
	public boolean delDispFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmmn00700Logic hmmn00700Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//１ページのデータ件数リストの設定
		this.pageLimit00700Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType00700)){
			//デフォルトソートカテゴリ名の昇順
			this.sortType00700 = HmConst.SORT_DTP_CA_NAME_ASC;
		}
		this.deSerch(false);

		//削除再描画の為削除メッセージ作成
		if( null != this.delCnt ){
			if( 9999 == this.delCnt ){
    			List<Object> olist = new ArrayList<Object>();
    			FacesMessageUtil.addInfoMessage("Wapp0001");
			}else{
				List<Object> olist = new ArrayList<Object>();
				olist.add(this.delCnt);
				FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
			}
		}

		//カテゴリリストを取得
		this.popCategoryItems =
			this.hmmn00700Logic.selectCategory();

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
	 * 新規登録画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_007)
	public Class doHmmn00701() {

		//新規追加画面に遷移
		return Hmmn00701Page.class;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.deSerch(true);

		return null;
	}

	/**
	 * カテゴリ名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doCaNameSortAsc() {

		//データ検索
		this.sortType00700 = HmConst.SORT_DTP_CA_NAME_DESC;
		this.deSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * カテゴリ名ソートボタン▼処理
	 * @return
	 */
	public Class doCaNameSortDesc() {

		//データ検索
		this.sortType00700 = HmConst.SORT_DTP_CA_NAME_DESC;
		this.deSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 担当営業者一覧取得
	 * @param initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void deSerch( final boolean initPageFlg ){

		//全件取得
		this.allDataCnt = this.hmmn00700Logic.selectDeDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//DTPデザイン一覧の取得（ページ単位）
		this.dtpDesignItems = this.hmmn00700Logic.selectDePage(this);

		int i = 0;

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete()throws Exception {

		//データ削除
		this.delCnt = this.hmmn00700Logic.deleteDesign(this.dtpDesignItems);
//
		return Hmmn00700Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00700 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00700;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00700;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00700 = pageLimit;
	}

	/**
	 * カテゴリ名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCaNameSortAscDisabled(){

		if(HmConst.SORT_DTP_CA_NAME_ASC.equals(this.sortType00700)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 担当営業者名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoCaNameSortDescDisabled(){

		if(HmConst.SORT_DTP_CA_NAME_DESC.equals(this.sortType00700)){
			return true;
		}else{
			return false;
		}
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTarowStyleClass() {
		return (dtpDesignIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
     * ダイナミックプロパティdelflg
     * @return
     */
    public boolean getDelflgDisabled() {

    	if(this.delDispFlg){
    		 return false;
    	}else{
    		 return true;
    	}

    }


    /**
     * DTPデザインの編集画面
     * @return
     */
    public String getgoHmmn00702Href() {

    	return "hmmn00702.html?pcNo=" + this.dtpDesignItems.get(this.dtpDesignIndex).getPcNo() + "&pdNo=" + this.dtpDesignItems.get(this.dtpDesignIndex).getPdNo();
    }

    /**
     * DTPデザインの画像
     * @return
     */
    public String getpdImageUrlSrc() throws IOException {

    	return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.POP_IMG_FOLDER_NAME + "/" +
				this.dtpDesignItems.get(this.dtpDesignIndex).getPcNo() + "/" +
				this.dtpDesignItems.get(this.dtpDesignIndex).getPdImage();

    }
}
