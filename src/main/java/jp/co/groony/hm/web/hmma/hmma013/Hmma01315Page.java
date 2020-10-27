/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendEnqControlExpDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケートメール配信状況
 * @author T.Anzawa
 *
 */
public class Hmma01315Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号（必須）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信顧客一覧のIndex
	 */
	@PageScope
	public int secKokyakuIndex;
	/**
	 * 配信顧客一覧
	 */
	@PageScope
	public List<SendEnqControlExpDto> secKokyakuItems;
	/**
	 * 配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String secSendStatusName;
	/**
	 * 配信顧客一覧項目（送信日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss")
	public Timestamp secSendDatetime;
	/**
	 * 配信顧客一覧項目（送信メールアドレス）
	 */
	@PageScope
	public String secMailAddress;
	/**
	 * 配信顧客一覧項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * アンケート名
	 */
	@PageScope
	public String enqName;
	/**
	 * タイトル（Subject）
	 */
	@PageScope
	public String senqSubject;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String senqSendStatusName;
	/**
	 * 配信日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp senqSendDatetime;
	/**
	 * 配信予定数
	 */
	@PageScope
	public Integer senqSendAllcnt;
	/**
	 * 配信済件数
	 */
	@PageScope
	public Integer senqSendCnt;
	/**
	 * 配信エラー件数
	 */
	@PageScope
	public Integer senqSendErrcnt;
	/**
	 * 送信ステータスリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> schSecSendStatusItems;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit01315Items;

	@PageScope
	public Integer pageLimit01315Index;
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
	public String schSecSendStatus;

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
	public String senqSendStatus;
	/**
	 * 削除フラグ
	 * ※エラー再配信ボタンのdisabled制御用
	 */
	@PageScope
	public boolean enqDelFlg;
	/**
	 * ダイナミックタスクID
	 * ※画面表示時は現タスクID。再送指示した場合、再送タスクのIDになります。
	 */
	@PageScope
	public Integer secDTaskId;
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01315;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01315;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01315Logic hmma01315Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01315";
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01315;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01315;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01315;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01315;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01315;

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
		this.schSecSendStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEC_SEND_STS);

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01315Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//配信顧客一覧の検索
		this.secKokyakuSerch(false);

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

		//アンケート通知メール配信情報の画面表示項目設定
		this.setPageSenqInfo();

		return null;
	}

	/**
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.secKokyakuSerch(true);

		return null;
	}

	/**
	 * 配信顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void secKokyakuSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma01315Logic.selectSecKokyakuCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.secKokyakuItems = this.hmma01315Logic.selectSecKokyakuPage(this);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01315 == null ? 0 : this.page01315;
		this.clkPrevFlg = this.clkPrevFlg01315 == null ? false : this.clkPrevFlg01315;
		this.clkNextFlg = this.clkNextFlg01315 == null ? false : this.clkNextFlg01315;
		this.clkLastFlg = this.clkLastFlg01315 == null ? false : this.clkLastFlg01315;
		this.lastPageNum = this.lastPageNum01315 == null ? 0 : this.lastPageNum01315;

		this.page01315 = null;
		this.clkPrevFlg01315 = null;
		this.clkNextFlg01315 = null;
		this.clkLastFlg01315 = null;
		this.lastPageNum01315 = null;
	}

	/**
	 * 送信エラー宛先に再送
	 * @return
	 */
	public Class doReSendForErr(){

		//再送
		this.hmma01315Logic.reSendForErr(this);

		//再検索
		this.secKokyakuSerch(true);

		return null;
	}

	/**
	 * 画面のアンケート通知メール配信情報設定
	 * @throws IOException
	 */
	private void setPageSenqInfo() throws IOException {

		//アンケート情報の取得
		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
		//アンケート通知メール配信情報の取得
		SendEnqueteDto senqDto = this.enqueteLogic.selSendEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		//画面表示項目に設定
		this.enqName = enqDto.getEnqName();
		this.senqSubject = senqDto.getSenqSubject();
		this.senqSendStatusName = senqDto.getSenqSendStatusName();
		this.senqSendDatetime = senqDto.getSenqSendDatetime();
		this.senqSendAllcnt = senqDto.getSenqSendAllcnt();
		this.senqSendCnt = senqDto.getSenqSendCnt();
		this.senqSendErrcnt = senqDto.getSenqSendErrcnt();
		this.secDTaskId = senqDto.getSenqDtaskId();

		//画面保持項目
		this.senqSendStatus = senqDto.getSenqSendStatus();
		this.enqDelFlg = enqDto.isEnqDelflg();

	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma01315Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 再送ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoReSendForErrDisabled() throws IOException{

		if(false == this.enqDelFlg && HmConst.SENQ_SEND_STS_ERREND.equals(this.senqSendStatus)){	//削除フラグが立っていない　かつ　メルマガ配信ステータスが「配信済み（エラーあり）」
			//アンケート通知メール配信タスク状態もチェック
			DynamicTaskDto dtDto = this.hmDynamicTaskLogic.selectById(secDTaskId);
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
	 * 編集ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoReSendForErrLinkClass() throws IOException {

		if (this.getDoReSendForErrDisabled()) {
			return "btn btn_15c_disabled centerAuto mb10ie6";
		} else {
			return "btn btn_15c centerAuto bold fleft";
		}
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		SendEnqControlExpDto seceDto = this.secKokyakuItems.get(this.secKokyakuIndex);
		if(HmConst.KYA_KBN_KOJIN.equals(seceDto.getKyaKbn())){
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + seceDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + seceDto.getKokyakuCd() + "," + HmConst.OKYAKU_VIEWKBN_ENQ + ")";
		}

		return ret;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSecKokyakuRowStyleClass() {
		return (this.secKokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01315','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01315','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage013('01315','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage013('01315','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01315Items.get( this.pageLimit01315Index );

		if( null == this.pageLimit01315 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01315 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01315Form:pageLimit01315Items:" + this.pageLimit01315Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01315Items.get( this.pageLimit01315Index );

		this.pageLimit01315 = formListDto.getValue();

		//再検索
		this.secKokyakuSerch(true);

		return null;
	}


	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage013('01315','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage013('01315','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum01315 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum01315;
	}

	/**
	 * １ページのデータ表示件数ゲッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit01315;
	}

	/**
	 * １ページのデータ表示件数セッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01315 = pageLimit;
	}


}
