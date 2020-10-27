/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;



/**
 * テンプレート参照
 * @author ikemoto
 *
 */
public class Hmma01394Page extends Hmma013Page {

	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	/**
	 * テンプレート名
	 */
	@SubapplicationScope
	public String enqtNameCond;

	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@SubapplicationScope
	public String senqFromName;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String senqTargetTadd;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String senqTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String senqTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String senqTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String senqTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String senqTargetGene;
	/**
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqSendKbn;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String senqSubject;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp senqSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;
	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * フッター
	 */
	@SubapplicationScope
	public String senqFooter;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;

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
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01394Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit01394Index;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01394Logic hmma01394Logic;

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
	public int enqtRefIndex;

	/**
	 * テンプレ一覧リスト
	 */
	@PageScope
	public List<EnqTemplateDto> enqtRefItems;

	/**
	 * テンプレート名
	 */
	@PageScope
	public String enqtName;

	/**
	 * テンプレート名(文字数制限)
	 */
	@PageScope
	public String enqtNameCut;

	/**
	 * テンプレートDTO
	 * ※親画面に返す
	 */
	@SubapplicationScope
	public EnqTemplateDto refEnqtDto;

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
	public Integer refEnqtNo;

/*----------------------------------------------*/
/* 保持項目(その他)								*/
/*----------------------------------------------*/
	/**
	 * テンプレ番号
	 * ※詳細画面へ渡す
	 */
	@SubapplicationScope
	public Integer enqtNo;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定顧客ウインドウに渡すアンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Winp;

	/**
	 * アンケート公開タイプ
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqOpenType;
	/**
	 * アンケート送信対象クライアント
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqSendClient;
	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;

	//アンケートフォームまで戻った時用の編集内容保存
	@SubapplicationScope
	public String backSenqFromMadd;
	@SubapplicationScope
	public String backSenqFromName;
	@SubapplicationScope
	public String backSenqSubject;
	@SubapplicationScope
	public Timestamp backSenqSendDate;
	@SubapplicationScope
	public Timestamp backSenqSendTime;
	@SubapplicationScope
	public String backSenqText;
	@SubapplicationScope
	public String backSenqFooter;
	@SubapplicationScope
	public String backSenqSendKbn ;
	@SubapplicationScope
	public String backSenqTargetKokbn;
	@SubapplicationScope
	public String backSenqTargetTadd;
	@SubapplicationScope
	public String backSenqTargetSex;
	@SubapplicationScope
	public String backSenqTargetArea;
	@SubapplicationScope
	public String backSenqTargetJob;
	@SubapplicationScope
	public String backSenqTargetGene;
	@SubapplicationScope
	public String backSenqTargetKyaKanriGrp;
	@SubapplicationScope
	public String backSchAndor;
	@SubapplicationScope
	public String backSchKyaKeyWord;
	@SubapplicationScope
	public String backEnqName;
	@SubapplicationScope
	public String backSenqTargetKbnName;
	@SubapplicationScope
	public String backSenqTextFormat;
	@SubapplicationScope
	public String backSenqTextText;
	@SubapplicationScope
	public String backSenqFooterText;
	@SubapplicationScope
	public String backSenqTextHtml;
	@SubapplicationScope
	public String backSenqFooterHtml;
	@SubapplicationScope
	public boolean backSenqTargetKbnKokyakuFlg;
	@SubapplicationScope
	public boolean backSenqTargetKbnIndividualFlg;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01394;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01394;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01394;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01394;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01394;

	/**
	 * メールテンプレート参照画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01394;
	/**
	 * メールテンプレート参照画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01394;
	/**
	 * メールテンプレート参照画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01394;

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

		if( false == GrFile.getFnameFromUrl( this.previousViewId ).equals( "hmma01395.html" ) ) {
			this.saveAlreadyInputBody = true;
		}

		sortType01394 = HmConst.SORT_ENQTNAME_ASC;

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

		// メールテンプレートデータ検索
		this.searchMailTemplate( false );

		return null;
	}

	/**
	 * メールテンプレートデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailTemplate( final boolean initPageFlg ) {

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01394 ) ) {
			// デフォルトソートはテンプレ名称の昇順
			this.sortType01394 = HmConst.SORT_ENQT_NAME_ASC;
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();


		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01394Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);


		// 全件数取得
		this.allDataCnt =
			this.hmma01394Logic.selectEnqtCnt( this.hansokuUserDto.getCompanyCd(), this.enqtNameCond );

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.enqtRefItems =
			this.hmma01394Logic.selectEnqt( this, this.hansokuUserDto.getCompanyCd() );
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01394 == null ? 0 : this.page01394;
		this.clkPrevFlg = this.clkPrevFlg01394 == null ? false : this.clkPrevFlg01394;
		this.clkNextFlg = this.clkNextFlg01394 == null ? false : this.clkNextFlg01394;
		this.clkLastFlg = this.clkLastFlg01394 == null ? false : this.clkLastFlg01394;
		this.lastPageNum = this.lastPageNum01394 == null ? 0 : this.lastPageNum01394;

		this.page01394 = null;
		this.clkPrevFlg01394 = null;
		this.clkNextFlg01394 = null;
		this.clkLastFlg01394 = null;
		this.lastPageNum01394 = null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSearch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.searchMailTemplate(true);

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
	public Class doSelEnqt() {

		if( null == this.enqtRefItems
				|| 1 > this.enqtRefItems.size() ) {
			return Hmma01313Page.class;
		}

		EnqTemplateDto enqtDto =
			this.enqtRefItems.get( this.enqtRefIndex );

		this.refEnqtDto = enqtDto;

		this.selectedFlg = true;

		return Hmma01313Page.class;
	}

	/**
	 * キャンセル
	 * @return
	 */
	public Class doCancel() {

		this.refEnqtDto = null;

		this.selectedFlg = true;

		return null;
	}

	/**
	 * テンプレート詳細画面への遷移
	 * @return
	 */
	public Class doHmma01395() {

		EnqTemplateDto enqtDto = this.enqtRefItems.get( enqtRefIndex );

		this.enqtNo = enqtDto.getEnqtNo();

		return Hmma01395Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01394Page.class;
	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class doHmma01313() {
		return Hmma01313Page.class;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqtRefrowStyleClass() {

		return (this.enqtRefIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * テンプレート名クリック時 オンクリックイベント
	 */
	public String getenqtNameLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma01394Form:enqtRefItems:" + this.enqtRefIndex + ":doHmma01395')";
	}

	/**
	 * ページ遷移リンク ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01394','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01394','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksOnclick() {

		return "movePage013('01394','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01394Form:pageLimit01394Items:" + this.pageLimit01394Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01394Items.get( this.pageLimit01394Index );

		this.pageLimit01394 = formListDto.getValue();

		//再検索
		this.searchMailTemplate(true);

		return null;
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01394Items.get( this.pageLimit01394Index );

		if( null == this.pageLimit01394 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01394 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01394','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01394','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 選択ボタン オンクリックイベント
	 * @return
	 */
	public String getdecideOnclick() {
		return "returnSelTemplate(" + this.enqtRefIndex + ")";
	}

	/**
	 * テンプレート名のオンクリックイベント
	 * @return
	 */
	public String getEnqtNameLinkOnclick() {

		return 	"gotoHmma01395('" + this.enqtRefItems.get(this.enqtRefIndex).getEnqtNo() + "');";
	}

	/**
	 * 選択ボタンのオンクリックイベント
	 * @return
	 */
	public String getEnqtNameButtonLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma01394Form:enqtRefItems:" + this.enqtRefIndex + ":doSelEnqt');";
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01394 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01394;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01394;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01394 = pageLimit;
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

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
