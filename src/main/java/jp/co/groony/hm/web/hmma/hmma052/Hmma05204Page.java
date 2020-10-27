/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author shimajiri
 *
 */
public class Hmma05204Page extends Hmma052Page{

	/*---------------------------------------*/
	/*-画面入力項目							-*/
	/*---------------------------------------*/
	/**
	 * カテゴリー名
	 */
	@Required(target="doInsert")
	@Length(maximum=100,target="doInsert")
	public String scheduleCategoryName;

	/**
	 * カテゴリーカラー
	 */
	@Required(target="doInsert")
	public String schCategoryColor;

	/**
	 * 公開区分
	 */
	@Required
	public String schCategoryOpenKbn;

	/**
	 * 公開区分リスト
	 */
	public List schCategoryOpenKbnItems;
	/*---------------------------------------*/
	/*-画面メンバ							-*/
	/*---------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma052_hmma05204";

	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05204Logic hmma05204Logic;
	/*----------------------------------------------*/
	/* 前のページパラメータ							*/
	/*----------------------------------------------*/

	/**
	 * 選択日付
	 */
	@SubapplicationScope
	public String today;
	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@SubapplicationScope
	public boolean listSelected;

	/**
	 * 基準日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDate;

	/**
	 * 今日から何日・何週・何カ月、前・先
	 * 前なら数値に符号(-)が付く
	 * 例：日→今日が4/1で表示が5/9なら38
	 * 　　月→今日が4/1で表示が3月なら-1
	 * 　　週→今日が4/1で表示が4/12～4/18なら2
	 */
	@SubapplicationScope
	public String daysCnt;
	/**
	 * スケジュール開始日付
	 */
	@SubapplicationScope
	public String eventStartDate;
	/**
	 * 基準日セレクト日付('M/d/yyyy')
	 * yuiカレンダーselect日付
	 */
	@SubapplicationScope
	public String selDate;
	/**
	 * 基準日セレクト月('M/yyyy')
	 * yuiカレンダー表示月
	 */
	@SubapplicationScope
	public String selMonth;

	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.format();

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
//		//権限設定
//		this.setAuthority();
		return null;
	}
	/**
	 * 初期化処理
	 */
	public void format(){
		// 公開区分
		this.schCategoryOpenKbnItems = this.hmma05204Logic.hmCommonLogic.getFormList(null, HmConst.HCD_OPEN_KBN);
		// カテゴリーカラー初期値
		this.schCategoryColor = "#ffffff";
	}

	/**
	 * 登録処理
	 * @return
	 */
	public Class doInsert() {
		// 登録メソッド呼び出し
		this.hmma05204Logic.insertCategory(this);
		// スケジュールトップに画面遷移
		return Hmma05200Page.class;
	}

	/*---------------------------------------*/
	/*-画面遷移								-*/
	/*---------------------------------------*/
	public Class doHmma05200() {
		return Hmma05200Page.class;
	}

	/*---------------------------------------*/
	/*-プロパティ							-*/
	/*---------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*---------------------------------------*/
	/*-ダイナミックプロパティ				-*/
	/*---------------------------------------*/

}
