/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailRejectionKokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 読者グループ解除顧客一覧ウインドウ
 * @author ikemoto
 *
 */
public class Hmma00475Page extends Hmma004Page {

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
	public List<MailRejectionKokyakuDto> mgKokyakuItems;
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
	 * 解除登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp mgRegDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00475;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00475;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00475;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00475;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00475;

	/**
	 * 配信メルマガ一覧のIndex
	 */
	@PageScope
	public int smgIndex;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00475Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00475Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00475;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00475;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00475;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00401";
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
		if(GrStr.isBlank(this.sortType00475)){
			//デフォルトソートはメルマガ解除登録日の降順
			this.sortType00475 = HmConst.SORT_KYANAME_ASC;
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00475Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		this.doSearch(false);


		return null;
	}

	/**
	 * 解除顧客一覧の取得
	 */
	private void doSearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00475Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.mailMagazineLogic.getRejectionKokyakuCnt(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.mgKokyakuItems = mailMagazineLogic.getRejectionKokyaku(this.getHansokuUserDto().getCompanyCd(), this.mgNo, this.sortType00475, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00475 == null ? 0 : this.page00475;
		this.clkPrevFlg = this.clkPrevFlg00475 == null ? false : this.clkPrevFlg00475;
		this.clkNextFlg = this.clkNextFlg00475 == null ? false : this.clkNextFlg00475;
		this.clkLastFlg = this.clkLastFlg00475 == null ? false : this.clkLastFlg00475;
		this.lastPageNum = this.lastPageNum00475 == null ? 0 : this.lastPageNum00475;

		this.page00475 = null;
		this.clkPrevFlg00475 = null;
		this.clkNextFlg00475 = null;
		this.clkLastFlg00475 = null;
		this.lastPageNum00475 = null;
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
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		MailRejectionKokyakuDto smceDto = this.mgKokyakuItems.get(this.mgKokyakuIndex);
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

		// データ検索
		this.sortType00475 = true == HmConst.SORT_MAIL_ADDRESS_ASC.equals( this.sortType00475 ) ? HmConst.SORT_MAIL_ADDRESS_DESC : HmConst.SORT_MAIL_ADDRESS_ASC;
		this.doSearch(true);

		return null;
	}

	/**
	 * メールアドレスソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgMailSortAscStyle(){

		return true == HmConst.SORT_MAIL_ADDRESS_ASC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メールアドレスソート（降順）表示・非表示
	 * @return
	 */
	public String getMgMailSortDescStyle(){

		return true == HmConst.SORT_MAIL_ADDRESS_DESC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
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

		// データ検索
		this.sortType00475 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00475 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.doSearch(true);

		return null;
	}

	/**
	 * 顧客名ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソートボタン処理
	 * @return
	 */
	public Class doMgKyaAddressSort() {

		// データ検索
		this.sortType00475 = true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00475 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;
		this.doSearch(true);

		return null;
	}

	/**
	 * 住所ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgKyaAddressSortAscStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 住所ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgKyaAddressSortDescStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 読者解除日ソートボタン処理
	 * @return
	 */
	public Class doMgRegDateSort() {

		// データ検索
		this.sortType00475 = true == HmConst.SORT_MG_REQ_DATE_ASC.equals( this.sortType00475 ) ? HmConst.SORT_MG_REQ_DATE_DESC : HmConst.SORT_MG_REQ_DATE_ASC;
		this.doSearch(true);

		return null;
	}

	/**
	 * 読者解除日ソート（昇順）表示・非表示
	 * @return
	 */
	public String getMgRegDateSortAscStyle(){

		return true == HmConst.SORT_MG_REQ_DATE_ASC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 読者解除日ソート（降順）表示・非表示
	 * @return
	 */
	public String getMgRegDateSortDescStyle(){

		return true == HmConst.SORT_MG_REQ_DATE_DESC.equals( this.sortType00475 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00475','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00475','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00475Items.get( this.pageLimit00475Index );

		if( null == this.pageLimit00475 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00475 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum00475 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00475;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00475;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00475 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00475Items.get( this.pageLimit00475Index );

		this.pageLimit00475 = formListDto.getValue();

		//再検索
		this.doSearch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00475Form:pageLimit00475Items:" + this.pageLimit00475Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00475Page.class;
	}
}
