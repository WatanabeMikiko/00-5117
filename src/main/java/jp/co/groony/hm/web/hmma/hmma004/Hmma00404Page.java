/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 読者グループ対象顧客一覧ウインドウ
 * @author T.Anzawa
 *
 */
public class Hmma00404Page extends Hmma004Page {

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoForUpdItems;

/*----------------------------------------------*/
/* 親画面からの入力項目							*/
/*----------------------------------------------*/
	/**
	 * 対象顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> mgKokyakuItems;
	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public int mgKokyakuIndex;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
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
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;
	/**
	 * 配信状態テキスト
	 */
	@SubapplicationScope
	public String mgStatusText;
	/**
	 * 配信済件数
	 */
	@SubapplicationScope
	public Integer mgAllSendCnt;
	/**
	 * メルマガ削除フラグ
	 */
	@SubapplicationScope
	public boolean mgDelflg;
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	public String mgName;
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	public String mgFromName;
	/**
	 * メルマガサイトURL(PC)
	 */
	@SubapplicationScope
	public String mgPcwebUrl;
	/**
	 * メルマガサイトURL(モバイル)
	 */
	@SubapplicationScope
	public String mgMbwebUrl;
	/**
	 * 配信先区分名称
	 */
	@SubapplicationScope
	public String mgTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	@SubapplicationScope
	public String mgTargetKokbnName;
	/**
	 * 配信先（アドレス）名称
	 */
	@SubapplicationScope
	public String mgTargetTaddName;
	/**
	 * 配信先（性別）名称
	 */
	@SubapplicationScope
	public String mgTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	@SubapplicationScope
	public String mgTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	@SubapplicationScope
	public String mgTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	@SubapplicationScope
	public String mgTargetGeneName;
	/**
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 配信顧客数
	 */
	@PageScope
	public Integer mgSendKokyakuCnt;

	/**
	 * 購読フォームからの登録者数
	 */
	@SubapplicationScope
	public Integer mgFormRegistCnt;
	/**
	 * メルマガ購読者セットアップステータス名称
	 */
	@SubapplicationScope
	public String mgRdSetupStsName;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String mgNote;

	/**
	 * 購読希望者に配信フラグ
	 */
	@SubapplicationScope
	public boolean mgSubscribeFlg;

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
	 * 購読顧客セットアップフラグ
	 */
	@SubapplicationScope
	public boolean readerSetupFlg;

	/**
	 * 個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;
	/**
	 * 個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;
	/**
	 * 読者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp mgRegDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00401";


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00404;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00404;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00404;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00404;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00404;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00404Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00404Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00404;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00404;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00404;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();


		//初期検索
		if(GrStr.isBlank(this.sortType00404)){
			//デフォルトソートはメルマガ購読登録日の降順
			this.sortType00404 = HmConst.SORT_KYANAME_ASC;
		}
		this.doSearch(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void doSearch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00404Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.mailMagazineLogic.selMgKokyakuCountWithMailAddressInvalid(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.mgKokyakuItems = mailMagazineLogic.selMgKokyakuListWithMailAddressInvalid(this.getHansokuUserDto().getCompanyCd(), this.mgNo, this.sortType00404, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00404 == null ? 0 : this.page00404;
		this.clkPrevFlg = this.clkPrevFlg00404 == null ? false : this.clkPrevFlg00404;
		this.clkNextFlg = this.clkNextFlg00404 == null ? false : this.clkNextFlg00404;
		this.clkLastFlg = this.clkLastFlg00404 == null ? false : this.clkLastFlg00404;
		this.lastPageNum = this.lastPageNum00404 == null ? 0 : this.lastPageNum00404;

		this.page00404 = null;
		this.clkPrevFlg00404 = null;
		this.clkNextFlg00404 = null;
		this.clkLastFlg00404 = null;
		this.lastPageNum00404 = null;
	}

	/**
	 * 戻るボタン処理
	 */
	public Class doBackPage() {

		return this.windowRetPage;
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
	 *  個別指定顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.mgKokyakuItems.get(this.mgKokyakuIndex).getKyaAddressDsp();
	}

	/**
	 *  個別指定顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.mgKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 個別指定顧客リストのメルマガ購読フラグがtrueかどうか判定
	 * @return　
	 */
	public boolean isMgFlg() {

		if(true == this.mgKokyakuItems.get(this.mgKokyakuIndex).isMgFlg()){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 個別指定顧客リストのメルマガ購読フラグがfalseかどうか判定
	 * @return　
	 */
	public boolean isNotMgFlg() {

		if(true == this.mgKokyakuItems.get(this.mgKokyakuIndex).isMgFlg()){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		KokyakuDto smceDto = this.mgKokyakuItems.get(this.mgKokyakuIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(smceDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + smceDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_MG + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + smceDto.getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_MG + ")";
		}

		return ret;
	}


	/**
	 * メールアドレスソートボタン処理
	 * @return
	 */
	public Class doMgMailSort() {

		//データ検索
		this.sortType00404 = true == HmConst.SORT_MAIL_ADDRESS_ASC.equals( this.sortType00404 ) ? HmConst.SORT_MAIL_ADDRESS_DESC : HmConst.SORT_MAIL_ADDRESS_ASC;
		this.doSearch(true);//ソートタイプが変更された場合は1ページ目表示
		return null;
	}

	/**
	 * メールアドレスソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgMailSortAscStyle(){

		return true == HmConst.SORT_MAIL_ADDRESS_ASC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メールアドレスソート（降順）表示・非表示
	 * @return
	 */
	public String getMgMailSortDescStyle(){

		return true == HmConst.SORT_MAIL_ADDRESS_DESC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}


	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class doMgKyaNameSort() {

		//データ検索
		this.sortType00404 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00404 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.doSearch(true);//ソートタイプが変更された場合は1ページ目表示
		return null;
	}

	/**
	 * 顧客名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソートボタン処理
	 * @return
	 */
	public Class doMgKyaAddressSort() {

		//データ検索
		this.sortType00404 = true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00404 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;
		this.doSearch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 住所ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgKyaAddressSortAscStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgKyaAddressSortDescStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 読者登録日ソートボタン処理
	 * @return
	 */
	public Class doMgRegDateSort() {

		//データ検索
		this.sortType00404 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00404 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.doSearch(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 読者登録日ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 読者登録日ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType00404 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00404','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00404','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00404Items.get( this.pageLimit00404Index );

		if( null == this.pageLimit00404 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00404 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00404 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00404;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00404;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00404 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00404Items.get( this.pageLimit00404Index );

		this.pageLimit00404 = formListDto.getValue();

		//再検索
		this.doSearch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00404Form:pageLimit00404Items:" + this.pageLimit00404Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00404Page.class;
	}

}
