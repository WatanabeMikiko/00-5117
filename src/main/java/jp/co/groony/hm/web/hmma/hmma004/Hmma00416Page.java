/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;



/**
 * テンプレート参照
 * @author ikemoto
 *
 */
public class Hmma00416Page extends Hmma004Page {

    /**
     * クーポン適応
     */
	@SubapplicationScope
    public boolean mgCouponUse;

    /**
     * 既存顧客クーポン送信なし
     */
	@SubapplicationScope
    public boolean mgCostmCouponSend;

    /**
     * クーポン利用無期限
     */
	@SubapplicationScope
    public boolean mgCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String mgCouponHtml;

	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	public String mgctNameCond;

	/**
	 * 配信日時区分
	 */
	@SubapplicationScope
	public String smgSendKbn;
	/**
	 * メルマガ番号
	 */
	@SubapplicationScope
	public Integer mgNoPd;
	/**
	 * メルマガテンプレート番号
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp smgSendTime;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;

	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String mgTargetGene;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smgTxtFormat;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smgTempDir;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;

	/**
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String mgTextMethod;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00416Logic hmma00416Logic;

	/**
	 * テンプレが選択されたことを示すフラグ
	 */
	@PageScope
	public boolean selectedFlg;

/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレ一覧リストインデックス
	 */
	public int ctRefIndex;

	/**
	 * テンプレ一覧リスト
	 */
	@PageScope
	public List<CouponTemplateDto> ctRefItems;

	/**
	 * テンプレート名
	 */
	@PageScope
	public String ctName;

	/**
	 * テンプレート名(文字数制限)
	 */
	@PageScope
	public String ctNameCut;

	/**
	 * テンプレートDTO
	 * ※親画面に返す
	 */
	@SubapplicationScope
	public CouponTemplateDto refCtDto;

/*----------------------------------------------*/
/* 保持項目				*/
/*----------------------------------------------*/

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;

	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * CCで自分にメールを送信するかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean selfSendFlg;

	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;

	/**
	 * テンプレート番号
	 */
	@SubapplicationScope
	public Integer refCtNo;

/*----------------------------------------------*/
/* 保持項目(その他)								*/
/*----------------------------------------------*/
	/**
	 * テンプレ番号
	 * ※詳細画面へ渡す
	 */
	@SubapplicationScope
	public Integer ctNo;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定顧客ウインドウに渡すアンケート番号
	 */
	@SubapplicationScope
	public Integer mgNo4Winp;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00416;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00416;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00416;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00416;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00416;

	/**
	 * メールテンプレート参照画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00416;
	/**
	 * メールテンプレート参照画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00416;
	/**
	 * メールテンプレート参照画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00416;

	/**
	 * テンプレート挿入時に
	 * 既に入力されている本文を残すかどうかの判断フラグ
	 */
	@SubapplicationScope
	public boolean saveAlreadyInputBody;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma00527.html" ) ) {
			this.saveAlreadyInputBody = true;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
//		super.prerender();
		this.clearMessages();

		// クーポンテンプレートデータ検索
		this.searchCouponTemplate( false );

		return null;
	}

	/**
	 * クーポンテンプレートデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchCouponTemplate( final boolean initPageFlg ) {

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType00416 ) ) {
			// デフォルトソートはテンプレ名称の昇順
			this.sortType00416 = HmConst.SORT_MGTNAME_ASC;
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.hmma00416Logic.selectCtCnt( this.hansokuUserDto.getCompanyCd(), this.mgctNameCond );

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// クーポンデータ一覧の取得（ページ単位）
		this.ctRefItems =
			this.hmma00416Logic.selectCt( this, this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00416 == null ? 0 : this.page00416;
		this.clkPrevFlg = this.clkPrevFlg00416 == null ? false : this.clkPrevFlg00416;
		this.clkNextFlg = this.clkNextFlg00416 == null ? false : this.clkNextFlg00416;
		this.clkLastFlg = this.clkLastFlg00416 == null ? false : this.clkLastFlg00416;
		this.lastPageNum = this.lastPageNum00416 == null ? 0 : this.lastPageNum00416;

		this.page00416 = null;
		this.clkPrevFlg00416 = null;
		this.clkNextFlg00416 = null;
		this.clkLastFlg00416 = null;
		this.lastPageNum00416 = null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchCouponTemplate(true);

		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 親画面に渡すメンバを設定する
	 * @author Administrator
	 *
	 */
	public Class doSelCt() {

		if( null == this.ctRefItems
				|| 1 > this.ctRefItems.size() ) {
			return null;
		}

		CouponTemplateDto ctDto =
			this.ctRefItems.get( this.ctRefIndex );

		this.refCtDto = ctDto;

		this.selectedFlg = true;

		return null;
	}

	/**
	 * キャンセル
	 * @return
	 */
	public Class doCancel() {

		this.refCtDto = null;

		this.selectedFlg = true;

		return null;
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 */
	public Class doHmma00417() {

		CouponTemplateDto ctDto = this.ctRefItems.get( this.ctRefIndex );

		this.ctNo = ctDto.getCtNo();

		return Hmma00417Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00416Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCtRefrowStyleClass() {

		return (this.ctRefIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * テンプレート名クリック時 オンクリックイベント
	 */
	public String getCtNameLinksOnclick() {

		return "linkSubmit('hmma00416Form:ctRefItems:" + this.ctRefIndex + ":doHmma00417')";
	}

	/**
	 * 選択ボタンクリック時 オンクリックイベント
	 */
	public String getdoSelCtLinkOnclick() {

		return "linkSubmit('hmma00416Form:ctRefItems:" + this.ctRefIndex + ":doSelCt')";
	}

	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00416','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00416','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {

		return "movePage004('00416','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 選択ボタン オンクリックイベント
	 * @return
	 */
	public String getdecideOnclick() {
		return "returnSelTemplate(" + this.ctRefIndex + ")";
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00416 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00416;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00416;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00416 = pageLimit;
    }

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam =
			this.hmCommonLogic.getIntegerParam(
					null,
					null,
					"mt.ref.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用するので、
	 * スーパークラス（HmPage）のメソッドをオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam =
			this.hmCommonLogic.getIntegerParam(
					null,
					null,
					"mt.ref.page.limit");
		return integerParam.intValue();
	}
}
