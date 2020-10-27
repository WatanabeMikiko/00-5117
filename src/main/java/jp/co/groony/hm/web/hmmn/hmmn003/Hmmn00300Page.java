/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 担当営業一覧
 * @author matuda
 *
 */
public class Hmmn00300Page extends Hmmn003Page{

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
		
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 担当営業一覧のIndex
	 */
	public int taEigyouIndex;	
	/**
	 * 担当営業一覧
	 */
	@PageScope
	public List<TantouEigyouDto> taEigyouItems;
	/**
	 * 担当営業一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 担当営業一覧項目（営業者名）
	 */
	@PageScope
	public String taName;

	/**
	 * 担当営業一覧項目（メールアドレス）
	 */
	@PageScope
	public String taMail;

	/**
	 * 担当営業一覧項目（表示用）
	 */
	@PageScope
	public String taTel;

	/**
	 * 担当営業一覧項目（表示用）
	 */
	@PageScope
	public String taMTel;

	/**
	 * 担当営業一覧項目（住所）
	 */
	@PageScope
	public String taAddress;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00300Items;
	
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/	
	/**
	 * 担当営業一覧項目（担当営業コード）
	 */
	@SubapplicationScope
	public String taEigyoCd;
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
	public Hmmn00300Logic hmmn00300Logic;	

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//１ページのデータ件数リストの設定
		this.pageLimit00300Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		//初期検索
		if(GrStr.isBlank(this.sortType00300)){
			//デフォルトソート担当営業者名の昇順
			this.sortType00300 = HmConst.SORT_TA_NAME_ASC;
		}
		this.taSerch(false);
		
		//削除再描画の為削除メッセージ作成
		if( null != this.delCnt ){
			if( 9999 == this.delCnt ){
    			FacesMessageUtil.addInfoMessage("Wapp0001");
			}else{
				List<Object> olist = new ArrayList<Object>();
				olist.add(this.delCnt);
				FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
			}
		}
		
		
		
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
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_003)
	public Class doHmmn00301() {
		
		//新規追加画面に遷移
		return Hmmn00301Page.class;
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
	 * 担当営業者名ソートボタン▼処理
	 * @return
	 */
	public Class doTaNameSortDesc() {

		//データ検索
		this.sortType00300 = HmConst.SORT_TA_NAME_DESC;
		this.taSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 担当営業者住所ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doTaAddressSortAsc() {

		//データ検索
		this.sortType00300 = HmConst.SORT_TA_ADDRESS_ASC;
		this.taSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 担当営業者住所ソートボタン▼処理
	 * @return
	 */
	public Class doTaAddressSortDesc() {

		//データ検索
		this.sortType00300 = HmConst.SORT_TA_ADDRESS_DESC;
		this.taSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * 担当営業者名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doTaNameSortAsc() {

		//データ検索
		this.sortType00300 = HmConst.SORT_TA_NAME_ASC;
		this.taSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * 担当営業者一覧取得
	 * @param initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void taSerch( final boolean initPageFlg ){
		
		//全件取得
		this.allDataCnt = this.hmmn00300Logic.selectTaeDataCnt();
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//担当営業者一覧の取得（ページ単位）
		this.taEigyouItems = this.hmmn00300Logic.selectTaePage(this);
		
	}
	
	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete()throws Exception {

		//データ削除
		this.delCnt = this.hmmn00300Logic.deleteTaE(this.taEigyouItems);
//		List<Object> olist = new ArrayList<Object>();
//		olist.add(cnt);
//		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
//		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
//		this.taSerch(true);
//		
		return Hmmn00300Page.class;
	}
	
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00300 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00300;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit00300;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00300 = pageLimit;
	}
	
	/**
	 * 担当営業者名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTaNameSortAscDisabled(){

		if(HmConst.SORT_TA_NAME_ASC.equals(this.sortType00300)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 担当営業者名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTaNameSortDescDisabled(){

		if(HmConst.SORT_TA_NAME_DESC.equals(this.sortType00300)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 担当営業者住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTaAddressSortAscDisabled(){

		if(HmConst.SORT_TA_ADDRESS_ASC.equals(this.sortType00300)){
			return true;
		}else{
			return false;
		}
	}
    
	/**
	 * 担当営業者住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoTaAddressSortDescDisabled(){

		if(HmConst.SORT_TA_ADDRESS_DESC.equals(this.sortType00300)){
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
		return (taEigyouIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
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
}
