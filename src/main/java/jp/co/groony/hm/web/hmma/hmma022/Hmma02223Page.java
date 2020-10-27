/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * レコメンド分析（客層別詳細）
 * @author shimajiri
 *
 */
public class Hmma02223Page extends Hmma022Page{
	/*----------------------------------------*/
	/* 画面パラメータ                         */
	/*----------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02223";

	/*----------------------------------------*/
	/* 画面ロジック                           */
	/*----------------------------------------*/
	public Hmma02223Logic hmma02223Logic;
	/**
	 *
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	@SubapplicationScope
	public Timestamp analyzeStaPara;

	/**
	 *
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	@SubapplicationScope
	public Timestamp analyzeEndPara;

	/**
	 *
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 *
	 */
	@TimestampConverter(pattern="yyyy年MM月dd日")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 *
	 */
	@SubapplicationScope
	public String customerKbn;

	/**
	 *
	 */
	@PageScope
	public String customerKbnName;

	/**
	 *
	 */
	@PageScope
	public Integer sadGoodsIdIndex;

	/**
	 *
	 */
	@PageScope
	public List<RekomentDto> sadGoodsIdItems;

	/**
	 *
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 手動設定用クーポンの権限フラグ
	 */
	@PageScope
	public boolean goHmma02614Flg;

	/*----------------------------------------*/
	/* メソッド                               */
	/*----------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//権限設定
		this.setAuthority();

		//初期設定
		this.customerKbnName = this.hmma02223Logic.search(this);
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
		this.sadGoodsIdItems = this.hmma02223Logic.calculate(this);
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.goHmma02614Flg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02614");

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 順位を取得
	 * @return
	 */
	public String getRanking(){
		return Integer.toString(this.sadGoodsIdIndex + 1);
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * リンク先指定ダイナミックプロパティ
	 */
	public String getDoKuponHref(){

		if(null != this.customerKbn){
			return "../hmma026/hmma02614.html?schTenpoGroup=" + this.schTenpoGroup + "&customerKbn=" + this.customerKbn;
		}else{
			return "../hmma026/hmma02614.html?schTenpoGroup=" + this.schTenpoGroup;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSadAmountrowStyleClass() {

		String ret = "";

		//1位
		if(sadGoodsIdIndex==0)ret += HmConst.CLASS_CELL_RANK_1;
		//２位
		else if(sadGoodsIdIndex==1)ret += HmConst.CLASS_CELL_RANK_2;
		//３位
		else if(sadGoodsIdIndex==2)ret += HmConst.CLASS_CELL_RANK_3;
		//奇数行
		else if((sadGoodsIdIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * セルの結合ダイナミックプロパティ
	 * @return
	 */
	public String getRankMojiRowspan(){
		String row = Integer.toString(this.sadGoodsIdItems.size() + 1);

		return row;
	}

	/**
	 * 層別注文ランキング表示
	 */
	public boolean isRank(){

		return sadGoodsIdIndex == 0 ? true : false;

	}
}
