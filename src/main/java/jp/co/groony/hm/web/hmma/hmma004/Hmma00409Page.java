/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MgTmpIndividualDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メルマガ管理－メルマガ詳細　ページ
 *
 * ※本画面ではモーダルウインドウの呼び出しを行うため、
 * メンバ変数の多くはサブアプリケーションスコープとなっている。
 *
 * @author T.Anzawa
 *
 */
public class Hmma00409Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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
	public String[] mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] mgTargetGene;
	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;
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
	@SubapplicationScope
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
	 * 配信先（顧客グループ名）
	 */
	@PageScope
	public String kyaKanriGrpName;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@PageScope
	public boolean schKyaKeyWordFlg;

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
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;


	/**
	 * 対象顧客リスト
	 */
	@PageScope
	public List<MgTmpIndividualDto> mgKokyakuItems;

	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer mgKokyakuIndex;

	/**
	 * 個別指定顧客リスト項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 個別指定顧客リスト項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;
	/**
	 * 個別指定顧客リスト項目（メルアド）
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 顧客区分（個人）
	 */
	@SubapplicationScope
	public boolean smgPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@SubapplicationScope
	public boolean smgCompany;

	/**
	 * 性別（男）
	 */
	@SubapplicationScope
	public boolean smgMan;

	/**
	 * 性別（女）
	 */
	@SubapplicationScope
	public boolean smgWoman;

	/**
	 * メール種別（PC）
	 */
	@SubapplicationScope
	public boolean smgPc;

	/**
	 * メール種別（携帯）
	 */
	@SubapplicationScope
	public boolean smgMobile;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分フラグ（顧客登録者に配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnKokyakuFlg;
	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;
	/**
	 * 配信先区分フラグ（購読登録フォームからの登録者のみに配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnFormregistFlg;

	/**
	 * 「2. 対象顧客の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00409Logic hmma00409Logic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00402";

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00409;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00409;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00409;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00409;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00409;

	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00409Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00409Index;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00409;

	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00409;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() {

		//一覧画面に遷移
		return Hmma00400Page.class;
	}

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00409Page.class;

		//画面情報の初期設定
		this.setInitPageInfo();

		this.mgIndividualKokyakuCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		this.doSerch(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 対象顧客の選択」のリンクを有効にするか否か
        if (this.mgName != null) {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
    	//「3. 登録内容の確認」のリンクを有効にするか否か
        if (this.pan2Flg && this.mgTargetKbn != null) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * 配信リスト取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void doSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00409Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//全件数取得
		this.allDataCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());
		this.mgIndividualKokyakuCnt = this.allDataCnt;

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.mgKokyakuItems = this.mailMagazineLogic.selTmpIndividualBySessionId(this.request.getRequestedSessionId(), this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00409 == null ? 0 : this.page00409;
		this.clkPrevFlg = this.clkPrevFlg00409 == null ? false : this.clkPrevFlg00409;
		this.clkNextFlg = this.clkNextFlg00409 == null ? false : this.clkNextFlg00409;
		this.clkLastFlg = this.clkLastFlg00409 == null ? false : this.clkLastFlg00409;
		this.lastPageNum = this.lastPageNum00409 == null ? 0 : this.lastPageNum00409;

		this.page00409 = null;
		this.clkPrevFlg00409 = null;
		this.clkNextFlg00409 = null;
		this.clkLastFlg00409 = null;
		this.lastPageNum00409 = null;
	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		this.mgTargetTaddName = this.hmCommonLogic.getItemName(HmConst.HCD_TARGET_KBN, this.mgTargetTadd);
		if (GrStr.isBlank(this.mgTargetTaddName)) this.mgTargetTaddName = HmConst.NO_CHOICE;

		//キーワード
		if ("AND".equals(this.schAndor)) {
			this.schAndorFlg = true;
		} else {
			this.schAndorFlg = false;
		}
		if (GrStr.isBlank(this.schKyaKeyWord)) {
			schKyaKeyWordFlg = false;
		} else {
			schKyaKeyWordFlg = true;
		}

		//画面制御情報の設定
		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(this.mgTargetKbn)){
			this.mgTargetKbnKokyakuFlg = true;
			this.mgTargetKbnIndividualFlg = false;
			this.mgTargetKbnFormregistFlg = false;
		}else if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(this.mgTargetKbn)){
			this.mgTargetKbnKokyakuFlg = false;
			this.mgTargetKbnIndividualFlg = true;
			this.mgTargetKbnFormregistFlg = false;
		}else if(HmConst.MG_TARGETKBN_FORMREGIST.equals(this.mgTargetKbn)){
			this.mgTargetKbnKokyakuFlg = false;
			this.mgTargetKbnIndividualFlg = false;
			this.mgTargetKbnFormregistFlg = true;
		}else{
			throw new SRuntimeException("Eapp0015");
		}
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
	 * 配信状態画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getMgStatusImgSrc() throws IOException{

		String ret = "";
		//ret = this.hmma00402Logic.getMgStatusSrc(this.mgNo, this.hansokuUserDto);
		return ret;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 登録フォーム作成へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgNo")
	public Class doHmma00410()
	throws SRuntimeException, IOException {

		//登録
		this.hmma00409Logic.doInsert(this);
		//登録したメルマガ番号の取得
		this.mgNo = this.hmma00409Logic.getCurrentMgNo();

		//登録フォーム作成へ
		return Hmma00410Page.class;
	}

	/**
	 * グループ名の入力へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "schAndor,schKyaKeyWord")
	public Class doHmma00405()
	throws SRuntimeException, IOException {

		//顧客の利用メール選択へ
		return Hmma00405Page.class;
	}

	/**
	 * 顧客選択方法選択へ
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "schAndor,schKyaKeyWord")
	public Class doHmma00454If()
	throws SRuntimeException, IOException {

		//顧客選択方法選択へ
		return Hmma00454IfPage.class;
	}

	/**
	 * 確認画面への遷移
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="mgTargetKbn,mgName,mgFromMadd,mgFromName,mgTargetTadd,mgPcwebUrl,mgMbwebUrl," +
					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgNote," +
					   "readerSetupFlg,mgSubscribeFlg," +
					   "mgExceptKokyakuCnt,mgIndividualKokyakuCnt," +
					   "windowRetPage,kyaKanriGrpCd," +
					   "schAndor,schKyaKeyWord")
	public Class doHmma00409()
	throws SRuntimeException, IOException {

		//顧客の一覧へ
		return Hmma00409Page.class;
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
		MgTmpIndividualDto smceDto = this.mgKokyakuItems.get(this.mgKokyakuIndex);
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
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00409','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00409','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00409Items.get( this.pageLimit00409Index );

		if( null == this.pageLimit00409 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00409 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum00409 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00409;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00409;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00409 = pageLimit;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00409Items.get( this.pageLimit00409Index );

		this.pageLimit00409 = formListDto.getValue();

		//再検索
		this.doSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00409Form:pageLimit00409Items:" + this.pageLimit00409Index + ":doSelectPageLimit');";
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00409Page.class;
	}
}
