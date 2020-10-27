/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ScheduleCategoryDto;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma05206Page extends Hmma052Page{

	/**
	 *
	 */
	public int categoryIndex;

	/**
	 * カテゴリーリスト
	 */
	public List<ScheduleCategoryDto> categoryItems;

	/**
	 * カテゴリーコード
	 */
	public BigDecimal schCategoryCd;

	/**
	 * カテゴリー名
	 */
	public String schCategoryName;

	/**
	 * ユーザID
	 */
	public String haUserId;

	/**
	 * ユーザ名
	 * @author shimajiri;2010/10/04
	 */
	public String haUserName;

	/**
	 * 追加フラグ
	 */
	public boolean insertFlg;
	/**
	 * 追加フラグ
	 */
	public boolean originFlg;
	/**
	 * 表示フラグ
	 */
	public boolean otherDispFlg;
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
	/*-画面メンバ							-*/
	/*---------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma052_hmma05206";

	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05206Logic hmma05206Logic;

	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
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
//		//権限設定
//		this.setAuthority();

		this.format();

		return null;
	}

	/**
	 * 初期化処理
	 */
	public void format(){
		this.categoryItems = this.hmma05206Logic.selectCategoryList(this);
		this.otherDispFlg = this.categoryItems.size() == 0 ? false : true;
	}

	public Class doUpdate() {
		this.hmma05206Logic.updateCategory(this);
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
