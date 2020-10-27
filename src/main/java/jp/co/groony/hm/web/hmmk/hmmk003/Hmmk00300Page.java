/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk003;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * モバイル－来店履歴表示
 *
 *
 * @author fukuie
 *
 */
public class Hmmk00300Page extends HmmkPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 売上リストインデックス
	 */
	@PageScope
	public int salesIndex;
	/**
	 * 売上リスト
	 */
	@PageScope
	public List<SalesDto> salesItems;

	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp salSalesDate;

	/**
	 * 担当名（販促ユーザー名）
	 */
	@PageScope
	public String salHaUserName;

	/**
	 * 今回発生ポイント
	 */
	@PageScope
	public Integer salAccrualPoint;

	/**
	 * 売上合計
	 */
	@PageScope
	public Integer salTotal;

	/**
	 * 電子カルテイメージフラグ（画像が登録されている場合true 登録されていない場合false）
	 */
	@PageScope
	public boolean karteImageFlag;

	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="￥###0;-￥###0")
	public Integer salSaleProceeds;

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00300;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00300;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00300;

	/**
	 * 一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00300;

	/**
	 * 一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00300;

//	/**
//	 * ページ番号の表示件数
//	 */
//	@SubapplicationScope
//	public Integer pageBlockLimit00300;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String salTermId;

	/**
	 * 売上No
	 */
	@SubapplicationScope
	public Integer salesNo;

	/**
	 * 一覧ソート順 true 売上日付の昇順
	 */
	@PageScope
	public boolean sort_sales_date_asc_flg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk00300Logic hmmk00300Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		this.pageLimit00300 = this.hmCommonLogic.getStrParam( null, null, "hmmk00300.page.limit" );

		// 全件数取得
		this.allDataCnt = this.hmmk00300Logic.selectSalesAllCnt(this.kokyakuLoginDto.getCompanyCd(),this.kokyakuLoginDto.getKyaKaiinNo());

		this.pointActiveFlg = this.hmmk00300Logic.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());

		// ページ遷移情報を設定
		this.posUserGrpSerch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		return null;
	}

	/**
	 * 売上一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void posUserGrpSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.salesItems = this.hmmk00300Logic.getKoSales(this.kokyakuLoginDto.getCompanyCd(),this.kokyakuLoginDto.getKyaKaiinNo(),this);

	}

	/**
	 * 詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="sessionCompanyCd,sessionKokyakuCd,pageNum00300,officeCd,salTermId,salesNo")
	public Class doHmmk00301() {

		this.officeCd = this.salesItems.get(this.salesIndex).getOfficeCd();

		this.salTermId = this.salesItems.get(this.salesIndex).getSalTermId();

		this.salesNo = this.salesItems.get(this.salesIndex).getSalesNo();

		return Hmmk00301Page.class;

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00300 == null ? 0 : this.page00300;
		this.clkPrevFlg = this.clkPrevFlg00300 == null ? false : this.clkPrevFlg00300;
		this.clkNextFlg = this.clkNextFlg00300 == null ? false : this.clkNextFlg00300;

		this.page00300 = null;
		this.clkPrevFlg00300 = null;
		this.clkNextFlg00300 = null;
	}

	/**
	 * 次ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getnextLinkHref()throws IOException{
		int nextPage = this.getPageNum() + 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk003/hmmk00300.html" + this.getUrlParam() + "&page00300=" + nextPage;
	}

	/**
	 * 前ページリンク先設定(ページ遷移)
	 *
	 * @author fukuie
	 * @return
	 * @throws IOException
	 */
	public String getprevLinkHref()throws IOException{
		int prevPage = this.getPageNum() - 1;
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk003/hmmk00300.html" + this.getUrlParam() + "&page00300=" + prevPage;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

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
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

}
