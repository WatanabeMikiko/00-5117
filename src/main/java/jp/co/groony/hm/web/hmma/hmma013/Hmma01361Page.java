/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * アンケート－配信除外顧客参照画面
 * @author T.Anzawa
 *
 */
public class Hmma01361Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 配信除外顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 配信除外顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 配信除外顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer senqExceptKokyakuCnt;
	/**
	 * 配信除外顧客リスト
	 */
	@SubapplicationScope
	public List<KokyakuDto> senqExceptKokyakuItems;
	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public int senqExceptKokyakuIndex;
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
/* メンバ変数									*/
/*----------------------------------------------*/	
	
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
	 *  配信除外顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.senqExceptKokyakuItems.get(this.senqExceptKokyakuIndex).getKyaAddressDsp();
	}
	
	/**
	 *  配信除外顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKorowStyleClass() {
		return (this.senqExceptKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 配信除外顧客リストのアンケートフラグがtrueかどうか判定
	 * @return　
	 */
	public boolean isEnqFlg() {
		
		if(true == this.senqExceptKokyakuItems.get(this.senqExceptKokyakuIndex).isEnqFlg()){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 配信除外顧客リストのアンケートフラグがfalseかどうか判定 
	 * @return　
	 */
	public boolean isNotEnqFlg() {
		
		if(true == this.senqExceptKokyakuItems.get(this.senqExceptKokyakuIndex).isEnqFlg()){
			return false;
		}else{
			return true;
		}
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
	
}
