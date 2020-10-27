/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 配信メルマガ状況
 * @author T.Anzawa
 *
 */
public class Hmma00506Page extends Hmma005Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガコード（必須）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public Integer smgNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信顧客一覧のIndex
	 */
	@PageScope
	public int smcKokyakuIndex;
	/**
	 * 配信顧客一覧
	 */
	@PageScope
	public List<SendMgControlExpDto> smcKokyakuItems;
	/**
	 * 配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String smcSendStatusName;
	/**
	 * 配信顧客一覧項目（送信メールアドレス）
	 */
	@PageScope
	public String smcMailAddress;
	/**
	 * 配信顧客一覧項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 配信顧客一覧項目（送信日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp smcSendDatetime;
	/**
	 * 配信メルマガタイトル
	 */
	@PageScope
	public String smgTitle;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;
	/**
	 * 配信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp smgSendDatetime;
	/**
	 * 配信予定数
	 */
	@PageScope
	public Integer smgSendAllcnt;
	/**
	 * 配信済件数
	 */
	@PageScope
	public Integer smgSendCnt;
	/**
	 * 配信エラー件数
	 */
	@PageScope
	public Integer smgSendErrcnt;
	/**
	 * 送信ステータスリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> schSmcSendStatusItems;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00506Items;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルアド（検索キー）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public String schKyaMailAddress;
	/**
	 * 顧客名（検索キー）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public String schKyaName;
	/**
	 * 送信ステータス（検索キー）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public String schSmcSendStatus;

	/**
	 * 配信メルマガ一覧項目（削除チェック）
	 */
	@PageScope
	public boolean smcDelflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00506Index;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧項目（顧客コード）
	 * ※顧客詳細ウインドウ表示用
	 */
	@PageScope
	public Integer kokyakuCd;
	/**
	 * 配信ステータス
	 * ※エラー再配信ボタンのdisabled制御用
	 */
	@PageScope
	public String smgSendStatus;
	/**
	 * 削除フラグ
	 * ※エラー再配信ボタンのdisabled制御用
	 */
	@PageScope
	public boolean smgDelFlg;
	/**
	 * ダイナミックタスクID
	 * ※画面表示時は現タスクID。再送指示した場合、再送タスクのIDになります。
	 */
	@PageScope
	public Integer smgDTaskId;
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum00506;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00506;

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
	public Integer page00506;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00506;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00506;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00506;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00506;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00506If;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00506Logic hmma00506Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma005_hmma00506";
	private static final String PAGE_ID = "hmma_hmma005_hmma00500";
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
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

		//送信ステータスリスト（プルダウン）の設定
		this.schSmcSendStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SMC_SEND_STS);

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00506Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//ステップメール一覧から来た場合はページ番号を初期化
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma00500.html") ){
			this.pageNum00506 = 0;
		}

		//配信顧客一覧の検索
		this.smcKokyakuSerch(false);

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//配信メルマガ情報を取得し画面表示項目に設定
		this.setPageSmgInfo();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smcKokyakuSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00506Page.class;
	}

	/**
	 * メルマガ削除フラグ更新ボタン処理
	 * @return
	 */
	public Class doUpdSmcDelflg() throws Exception {

		//メルマガ削除フラグの更新
		int delTrueCnt = this.hmma00506Logic.delSmc(this.getHansokuUserDto().getCompanyCd(), this.smgNo, this.smgSendAllcnt, this.smgSendErrcnt, this.smcKokyakuItems, this.hansokuUserDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		//再検索
		this.initialize();


		return null;
	}

	/**
	 * 表示更新
	 * @return
	 */
/*
	public Class doReflesh() {

		this.smcKokyakuSerch(true);

		return null;
	}
*/
	/**
	 * 配信顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smcKokyakuSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00506Logic.selectSmcKokyakuCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.smcKokyakuItems = this.hmma00506Logic.selectSmcKokyakuPage(this);

	}

	/**
	 * 送信エラー宛先に再送
	 * @return
	 */
	public Class doReSendForErr(){

		//再送
		this.hmma00506Logic.reSendForErr(this);

		//再検索
		this.smcKokyakuSerch(true);

		return null;
	}

	/**
	 * 画面の配信メルマガ情報設定
	 * @throws IOException
	 */
	private void setPageSmgInfo() throws IOException {

		//配信メルマガ情報の取得
		SendMailMagazineDto smgDto = this.mailMagazineLogic.selSmgById(this.getHansokuUserDto().getCompanyCd(), this.smgNo);

		//配信メルマガ情報を画面表示項目に設定
		this.smgTitle = smgDto.getSmgTitle();
		this.smgSendStatusName = smgDto.getSmgSendStatusName();
		this.smgSendDatetime = smgDto.getSmgSendDatetime();
		this.smgSendAllcnt = smgDto.getSmgSendAllcnt();
		this.smgSendCnt = smgDto.getSmgSendCnt();
		this.smgSendErrcnt = smgDto.getSmgSendErrcnt();
		this.smgDTaskId = smgDto.getSmgDtaskId();

		//画面保持項目
		this.smgSendStatus = smgDto.getSmgSendStatus();
		this.smgDelFlg = smgDto.isSmgDelflg();

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00506 == null ? 0 : this.page00506;
		this.clkPrevFlg = this.clkPrevFlg00506 == null ? false : this.clkPrevFlg00506;
		this.clkNextFlg = this.clkNextFlg00506 == null ? false : this.clkNextFlg00506;
		this.clkLastFlg = this.clkLastFlg00506 == null ? false : this.clkLastFlg00506;
		this.lastPageNum = this.lastPageNum00506 == null ? 0 : this.lastPageNum00506;

		this.page00506 = null;
		this.clkPrevFlg00506 = null;
		this.clkNextFlg00506 = null;
		this.clkLastFlg00506 = null;
		this.lastPageNum00506 = null;
	}

	/**
	 * 再送ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoReSendForErrDisabled() throws IOException{

		if(false == this.smgDelFlg && HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgSendStatus)){	//削除フラグが立っていない　かつ　メルマガ配信ステータスが「配信済み（エラーあり）」
			//メルマガ配信タスク状態もチェック
			DynamicTaskDto dtDto = this.hmDynamicTaskLogic.selectById(smgDTaskId);
			if(null == dtDto){
				//バッチモニタで手動削除してしまったなど、なんらかの理由でタスク情報が無い場合は、とりあえずボタン有効とする。
				return false;
			}else if(HmConst.TK_STS_END.equals(dtDto.getDtStatus()) || HmConst.TK_STS_STOPEND.equals(dtDto.getDtStatus()) || HmConst.TK_STS_ERREND.equals(dtDto.getDtStatus())){
				//タスクが終了状態であればボタン有効
				return false;
			}else{
				//タスクが終了状態でなければボタン無効
				return true;
			}
		}else{
			return true;
		}
	}

	/**
	 * 再送ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getDoReSendForErrLinkClass() throws IOException{

		if (this.getDoReSendForErrDisabled()) {
			return "btn btn_15c_disabled fleft mr10";
		} else {
			return "btn btn_15c fleft mr10";
		}

	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00506Items.get( this.pageLimit00506Index );

		this.pageLimit00506 = formListDto.getValue();

		//再検索
		this.smcKokyakuSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00506Form:pageLimit00506Items:" + this.pageLimit00506Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00506Items.get( this.pageLimit00506Index );

		if( null == this.pageLimit00506 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00506 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.smgSendStatus + ".gif";

		return ret;
	}

	/**
	 * 送信ステータス画像のダイナミックプロパティ
	 * @return
	 */
	public String getSmcSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smcSendStatus_" + this.smcKokyakuItems.get(this.smcKokyakuIndex).getSmcSendStatus() + ".gif";

		return ret;
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		SendMgControlExpDto smceDto = this.smcKokyakuItems.get(this.smcKokyakuIndex);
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
	public String getSmcKokyakuRowStyleClass() {

		return (smcKokyakuIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00506','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00506','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00506 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00506;
	}

	/**
	 * １ページのデータ表示件数ゲッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00506;
	}

	/**
	 * １ページのデータ表示件数セッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00506 = pageLimit;
	}

	/**
	 * メール管理設定タブstyle
	 * @return
	 */
	public String getsmcDelflgStyle() {

		if( HmConst.SMC_SEND_STATUS_ERROR.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getSmcSendStatus())
				|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getSmcSendStatus())
				|| HmConst.SMC_SEND_STATUS_YET.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getSmcSendStatus()) ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}


}
