/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客詳細：メルマガ配信履歴一覧（最新100件）
 * @author matuda
 *
 */
public class Hmma01796Page extends Hmma017Page{


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/



	/*----------------------------------------------*/
	/* メルマガ配信履歴								*/
	/*----------------------------------------------*/
	/**
	 * メルマガ配信履歴のIndex
	 */
	@PageScope
	public int sendMgRirekiIndex;
	/**
	 * メルマガ配信履歴
	 */
	@PageScope
	public List<SendMgControlExpDto> sendMgRirekiItems;
	/**
	 * 配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String smcSendStatusName;
	/**
	 * メルマガ配信ステータス
	 */
	@PageScope
	public String smcSendStatus;
	/**
	 * メルマガ番号
	 */
	@PageScope
	public Integer mgNo;
	/**
	 * 配信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp smgSendDatetime;
	/**
	 * 文字数カット配信メルマガタイトル(Subject)
	 */
	@PageScope
	public String smgCutTitleDsp;
	/**
	 * メルマガ配信履歴ソート
	 */
	@SubapplicationScope
	public String smgSort;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01703;

	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType01703;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01703;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/



/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01703;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01703;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01703;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01703;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01703;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01703Logic hmma01703Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		//一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	public Class doHmma01705() {

		//変更画面に遷移
		return Hmma01705Page.class;
	}

	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		doMg();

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

		//権限設定
		this.setAuthority();

		return null;
	}


	/**
	 * メルマガ表示
	 * @return
	 */
	public Class doMg(){

		//メルマガ配信初期ソート設定(配信日付降順)
		if(GrStr.isBlank(this.smgSort))this.smgSort = HmConst.SORT_SMG_SENDDATE_DESC;
		//メルマガタイトル表示文字数取得
		int smgTitleCutSize = this.hmCommonLogic.getIntegerParam( this.hansokuUserDto.getCompanyCd(), null, "hmma01703.smg.title.cutsize");
		//メルマガ配信最新履歴表示数取得
		int smgLimit = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "smg.rireki.limit");
		//メルマガ配信履歴取得
		this.sendMgRirekiItems = this.mailMagazineLogic.sendMgRireki(this.getHansokuUserDto().getCompanyCd(), smgTitleCutSize,kokyakuCd, smgSort, smgLimit);

		return null;
	}

	/**
	 * 顧客グループ項目
	 * @return
	 */
	public Class doHmma01792() {
		return Hmma01793Page.class;
	}
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01796Page.class;
	}


	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01703 == null ? 0 : this.page01703;
		this.clkPrevFlg = this.clkPrevFlg01703 == null ? false : this.clkPrevFlg01703;
		this.clkNextFlg = this.clkNextFlg01703 == null ? false : this.clkNextFlg01703;
		this.clkLastFlg = this.clkLastFlg01703 == null ? false : this.clkLastFlg01703;
		this.lastPageNum = this.lastPageNum01703 == null ? 0 : this.lastPageNum01703;

		this.page01703 = null;
		this.clkPrevFlg01703 = null;
		this.clkNextFlg01703 = null;
		this.clkLastFlg01703 = null;
		this.lastPageNum01703 = null;
	}

	/**
	 * 配信日時ソートボタン処理
	 * @return
	 */
	public Class doSmgSendDatetimeSort(){

		// データ検索
		this.smgSort = true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.smgSort ) ? HmConst.SORT_SMG_SENDDATE_DESC : HmConst.SORT_SMG_SENDDATE_ASC;
		//メルマガ情報取得
		this.doMg();

		return null;
	}

	/**
	 * 配信日時（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSmgSendDatetimeSortAscStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.smgSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 配信日時（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSmgSendDatetimeSortDescStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_DESC.equals( this.smgSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 配信メルマガタイトル(Subject)ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doSmgTitleSort(){

		// データ検索
		this.smgSort = true == HmConst.SORT_SMG_TITLE_ASC.equals( this.smgSort ) ? HmConst.SORT_SMG_TITLE_DESC : HmConst.SORT_SMG_TITLE_ASC;
		//メルマガ情報取得
		this.doMg();

		return null;
	}

	/**
	 * 配信メルマガタイトル(Subject)（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSmgTitleSortAscStyle(){

		return true == HmConst.SORT_SMG_TITLE_ASC.equals( this.smgSort ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 配信メルマガタイトル(Subject)（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSmgTitleSortDescStyle(){

		return true == HmConst.SORT_SMG_TITLE_DESC.equals( this.smgSort ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(メルマガ配信履歴）
	 * @return　cssのクラス名
	 */
	public String getSendMgRirekirowStyleClass() {
		return (this.sendMgRirekiIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  メルマガタイトルツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getSmgTitleTpTitle() {
		return this.sendMgRirekiItems.get(this.sendMgRirekiIndex).getSmgTitle();
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

	}

	/**
	 * 送信ステータス画像のダイナミックプロパティ
	 * @return
	 */
	public String getSmcSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma017/smcSendStatus_" + this.sendMgRirekiItems.get(this.sendMgRirekiIndex).getSmcSendStatus() + ".gif";

		return ret;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01703 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01703;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01703;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01703 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01703','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01703','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01703','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01703','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01703','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01703','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

}

