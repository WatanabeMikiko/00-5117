/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メルマガ管理－メルマガ詳細　ページ
 *
 * ※本画面ではモーダルウインドウの呼び出しを行うため、
 * メンバ変数の多くはサブアプリケーションスコープとなっている。
 *
 * @author T.Anzawa
 *
 */
public class Hmma00402Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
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
	 * 解除顧客数
	 */
	@SubapplicationScope
	public Integer mgRejectKokyakuCnt;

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
	@PageScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@PageScope
	public String schKyaKeyWord;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 個別指定顧客リストIndex（これは入力項目ではない）
	 */
	@SubapplicationScope
	public int mgIndividualKokyakuIndex;


	/**
	 * 個別指定顧客リストIndex
	 */
	@SubapplicationScope
	public int mgKokyakuIndex;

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
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00402;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00402;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00402;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00402;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00402;


	/**
	 * メルマガ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00402;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoForUpdItems;

	/**
	 * 個別指定顧客リスト（サブウインドウでの表示用）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgKokyakuItems;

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
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00402Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00402Index;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00402Logic hmma00402Logic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00402";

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
	 * 編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgNo,mgDtoForUpdItems,schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00403() {

		//配信メルマガの有無により編集可能かチェックする
		boolean ret = this.hmma00402Logic.isCanEditMg(this.getHansokuUserDto().getCompanyCd(), this.mgDtoForUpdItems.get(0).getMgNo());
		if(false == ret){
			throw new SRuntimeException("Wapp1043");
		}

		//編集画面に遷移
		return Hmma00403Page.class;
	}
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.mgNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00402Page.class;

		//１ページのデータ件数リストの設定
		this.pageLimit00402Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		doSerch();

		//顧客絞り込み件数（登録フォームからの顧客含む）
		this.mgSendKokyakuCnt = this.mailMagazineLogic.selMgKokyakuCountWithMailAddressInvalid(this.hansokuUserDto.getCompanyCd(), this.mgNo);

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

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		//配信状態テキスト
		this.mgStatusText = this.hmma00402Logic.getMgStatusText(this.mgNo, this.hansokuUserDto);

		return null;
	}


	public void doSerch() throws IOException {
		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00402Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//メルマガ情報の取得
		this.mgDtoForUpdItems = new ArrayList<MailMagazineDto>();
		this.mgDtoForUpdItems.add(this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.mgNo));
		//画面情報の初期設定
		this.setInitPageInfo();

		//解除顧客数
		this.mgRejectKokyakuCnt = mailMagazineLogic.getRejectionKokyakuCnt(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

		//登録フォームの顧客含まない
		this.allDataCnt = this.mailMagazineLogic.selMgIndividualKokyakuCnt(this.hansokuUserDto.getCompanyCd(), this.mgDtoForUpdItems.get(0).getMgNo(), false, null);
		//ページ遷移情報を設定
		this.setPageMoveInfo(false);

		Integer addDspSize2 = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma00453.add.cutsize");
		//※ユーザが登録したリストをそのまま表示したいため、アドレス=NULL、メルマガ購読フラグ="false"の顧客情報も取得する。
		this.mgKokyakuItems = this.mailMagazineLogic.selMgIndividualKokyaku(this.dispCntFrom,this.dispCntTo,this.hansokuUserDto.getCompanyCd(), this.mgDtoForUpdItems.get(0).getMgNo(), false, null, addDspSize2, HmConst.SORT_KYANAME_ASC);


	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{

		//画面情報の初期設定
		this.mgName = this.mgDtoForUpdItems.get(0).getMgName();
		//this.mgFromMadd = this.mgDtoForUpd.getMgFromMadd();
		//this.mgFromName = this.mgDtoForUpd.getMgFromName();
		this.mgPcwebUrl = this.mgDtoForUpdItems.get(0).getMgPcwebUrl();
		this.mgMbwebUrl = this.mgDtoForUpdItems.get(0).getMgMbwebUrl();
		this.mgTargetKbnName = this.mgDtoForUpdItems.get(0).getMgTargetKbnName();
		this.mgTargetKokbnName = this.mgDtoForUpdItems.get(0).getMgTargetKokbnName();
		this.mgTargetTaddName = this.mgDtoForUpdItems.get(0).getMgTargetTaddName();
		this.mgTargetSexName = this.mgDtoForUpdItems.get(0).getMgTargetSexName();
		this.mgTargetAreaName = this.mgDtoForUpdItems.get(0).getMgTargetAreaName();
		this.mgTargetJobName = this.mgDtoForUpdItems.get(0).getMgTargetJobName();
		this.mgTargetGeneName = this.mgDtoForUpdItems.get(0).getMgTargetGeneName();
		KokyakuKanriGroupDto kgDto = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrp(this.mgDtoForUpdItems.get(0).getMgKyaKanriGrpCd());
		this.kyaKanriGrpName = kgDto.getKokyakuGroupName();
		if (GrStr.isBlank(this.kyaKanriGrpName)) this.kyaKanriGrpName = HmConst.NO_CHOICE;

		//キーワード
		this.schAndor = this.mgDtoForUpdItems.get(0).getMgTargetKeywordAndOr();
		this.schKyaKeyWord = this.mgDtoForUpdItems.get(0).getMgTargetKeyword();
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


		this.mgNote = this.mgDtoForUpdItems.get(0).getMgNote();
		this.mgAllSendCnt = this.mgDtoForUpdItems.get(0).getMgAllSendCnt();
		this.mgDelflg = this.mgDtoForUpdItems.get(0).isMgDelflg();
		this.mgRdSetupStsName = this.mgDtoForUpdItems.get(0).getMgRdSetupStsName();
		this.regDate = this.mgDtoForUpdItems.get(0).getRegDate();

		/*2009/04/07 ikemoto 構成変更のため*/
		this.mgSubscribeFlg = this.mgDtoForUpdItems.get(0).isMgSubscribeFlg();

		//画面制御情報の設定
		this.mgTargetKbnKokyakuFlg = false;
		this.mgTargetKbnIndividualFlg = true;
		this.mgTargetKbnFormregistFlg = false;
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
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00402Page.class;
	}


	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage004('00402','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage004('00402','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00402Form:pageLimit00402Items:" + this.pageLimit00402Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00402Items.get( this.pageLimit00402Index );

		this.pageLimit00402 = formListDto.getValue();

		//再検索
		this.doSerch();

		return null;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00402;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00402 = pageLimit;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00402 == null ? 0 : this.page00402;
		this.clkPrevFlg = this.clkPrevFlg00402 == null ? false : this.clkPrevFlg00402;
		this.clkNextFlg = this.clkNextFlg00402 == null ? false : this.clkNextFlg00402;
		this.clkLastFlg = this.clkLastFlg00402 == null ? false : this.clkLastFlg00402;
		this.lastPageNum = this.lastPageNum00402 == null ? 0 : this.lastPageNum00402;

		this.page00402 = null;
		this.clkPrevFlg00402 = null;
		this.clkNextFlg00402 = null;
		this.clkLastFlg00402 = null;
		this.lastPageNum00402 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00402Items.get( this.pageLimit00402Index );

		if( null == this.pageLimit00402 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00402 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum00402 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00402;
	}

	/**
	 * 配信状態画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getMgStatusImgSrc() throws IOException{

		String ret = this.hmma00402Logic.getMgStatusSrc(this.mgNo, this.hansokuUserDto);
		return ret;
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma00403Disabled() throws IOException{

		//削除フラグ、配信メルマガの有無により編集可能かチェックする
		boolean ret = this.hmma00402Logic.isCanEditMg(this.getHansokuUserDto().getCompanyCd(), this.mgNo);
		if(true == ret){
			if(HmConst.MG_SETUP_STATUS_INIT.equals(this.mgDtoForUpdItems.get(0).getMgRdSetupSts()) || HmConst.MG_SETUP_STATUS_IN.equals(this.mgDtoForUpdItems.get(0).getMgRdSetupSts())){
				//メルマガ購読者セットアップステータスが「初期状態」または「処理中」の場合は編集不可。
				return true;
			}
			return false;
		}else{
			return true;
		}
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgNo,mgStatusText,mgAllSendCnt,mgDelflg,mgName,mgFromMadd,mgFromName,mgPcwebUrl,mgMbwebUrl,mgTargetKbnName,mgTargetKokbnName,mgTargetTaddName,mgTargetSexName,mgTargetAreaName,mgTargetJobName,mgTargetGeneName,mgExceptKokyakuCnt,mgIndividualKokyakuCnt,mgFormRegistCnt,mgRdSetupStsName,regDate,mgNote,mgSubscribeFlg,mgDtoForUpdItems,windowRetPage,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg")
	public Class doIndividualWindow() {

		return Hmma00453Page.class;
	}

	/**
	 * 対象顧客一覧ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgNo,mgStatusText,mgAllSendCnt,mgDelflg,mgName,mgFromMadd,mgFromName,mgPcwebUrl,mgMbwebUrl,mgTargetKbnName,mgTargetKokbnName,mgTargetTaddName,mgTargetSexName,mgTargetAreaName,mgTargetJobName,mgTargetGeneName,mgExceptKokyakuCnt,mgIndividualKokyakuCnt,mgFormRegistCnt,mgRdSetupStsName,regDate,mgNote,mgSubscribeFlg,mgDtoForUpdItems,windowRetPage,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,mgSendKokyakuCnt,mgRejectKokyakuCnt")
	public Class doHmma00404() {

		return Hmma00404Page.class;
	}

	/**
	 * 解除顧客一覧ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgNo,mgStatusText,mgAllSendCnt,mgDelflg,mgName,mgFromMadd,mgFromName,mgPcwebUrl,mgMbwebUrl,mgTargetKbnName,mgTargetKokbnName,mgTargetTaddName,mgTargetSexName,mgTargetAreaName,mgTargetJobName,mgTargetGeneName,mgExceptKokyakuCnt,mgIndividualKokyakuCnt,mgFormRegistCnt,mgRdSetupStsName,regDate,mgNote,mgSubscribeFlg,mgDtoForUpdItems,windowRetPage,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,mgSendKokyakuCnt,mgRejectKokyakuCnt")
	public Class doHmma00475() {

		return Hmma00475Page.class;
	}

	/**
	 *  個別指定顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		//return this.mgIndividualKokyakuItems.get(this.mgIndividualKokyakuIndex).getKyaAddressDsp();
		return this.mgKokyakuItems.get(this.mgKokyakuIndex).getKyaAddressDsp();

	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
//		KokyakuDto smceDto = this.mgIndividualKokyakuItems.get(this.mgIndividualKokyakuIndex);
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getmgKokyakurowStyleClass() {
		return (this.mgKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 配信顧客一覧へのリンク表示有無
	 * @return　style
	 */
	public String getdoHmma00404DispStyle() {
		if (this.mgSendKokyakuCnt > 0) {
			return "";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 解除顧客一覧へのリンク表示有無
	 * @return　style
	 */
	public String getdoHmma00475DispStyle() {
		if (this.mgRejectKokyakuCnt > 0) {
			return "";
		} else {
			return "display:none;";
		}
	}
}
