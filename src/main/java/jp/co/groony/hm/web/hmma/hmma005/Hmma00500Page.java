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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 配信メルマガ一覧
 * @author T.Anzawa
 *
 */
public class Hmma00500Page extends Hmma005Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガコード（任意）
	 */
	@PageScope
	public Integer mgNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧のIndex
	 */
	@PageScope
	public int smgIndex;
	/**
	 * 配信メルマガ一覧
	 */
	@PageScope
	public List<SendMailMagazineDto> smgItems;
	/**
	 * 配信メルマガ一覧項目（配信ステータス名称）
	 */
	@PageScope
	public String smgSendStatusName;
	/**
	 * 配信メルマガ一覧項目（配信日）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp smgSendDatetime;
	/**
	 * 配信メルマガ一覧項目（配信メルマガタイトル）
	 */
	@PageScope
	public String smgTitle;
	/**
	 * 配信メルマガ一覧項目（メルマガ名）
	 */
	@PageScope
	public String smgMgName;

	/**
	 * 配信メルマガ一覧項目（配信元アドレス）
	 */
	@PageScope
	public String mgFromMadd;

	/**
	 * 配信メルマガ一覧項目（差出人）
	 */
	@PageScope
	public String mgFromName;

	/**
	 * メルマガ配信ステータスリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> schSmgSendStatusItems;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit00500Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00500Index;

	/**
	 * メルマガリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> mgNoPd00500Items;
	/**
	 * 配信予定フラグ
	 */
	@PageScope
	public boolean smgSendStatusPlan;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;

	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp timestamp;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧項目（削除チェック）
	 */
	@PageScope
	public boolean smgDelflg;
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧項目（配信メルマガ番号）
	 */
	@PageScope
	public Integer smgNo;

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
	public Integer page00500;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00500;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00500;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00500;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00500;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00500Logic hmma00500Logic;

	/**
	 * 画面ID
	 */
	protected static final String PAGE_ID = "hmma_hmma005_hmma00500";

	/**
	 * 限定検索設定
	 */
	@PageScope
	public boolean isLimitedDisplayKokyaku1;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 限定検索設定の取得
		this.isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId());

		//配信顧客のクリア
		this.session.removeAttribute(Hmma00500Page.SELECTED_KOKYAKU_LIST_KEY);

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00500Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

    	//配信ステータスリストの取得
    	this.getSmgSendStatusList();

		//メルマガリスト（プルダウン）の設定
		this.mgNoPd00500Items = this.mailMagazineLogic.getMgFormList(this.hansokuUserDto.getCompanyCd());
		if(null == this.mgNoPd00500){
			this.mgNoPd00500 = this.mgNo;	//入力パラメータの値を初期設定
		}
		//初期検索
		if(GrStr.isBlank(this.sortType00500)){
			//デフォルトソートは配信日（降順）
			this.sortType00500 = HmConst.SORT_SMG_SENDDATE_DESC;
		}

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		this.smgSerch(false);

		return null;
	}

	//配信ステータスリストの取得
	private void getSmgSendStatusList() {

		//メルマガ配信ステータスリスト（プルダウン）の設定
		this.schSmgSendStatusItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEND_STATUS);
		//ステップメールで追加したステータス「配信停止中」を削除
		if (this.schSmgSendStatusItems != null) {
    		for (FormListDto formListDto : this.schSmgSendStatusItems) {
    			if (HmConst.SMG_SEND_STATUS_STOP.equals(formListDto.getValue())) {
    				this.schSmgSendStatusItems.remove(formListDto);
    				break;
    			}
    		}
		}
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException {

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
	 * 検索ボタン処理
	 * @return
	 */
	public Class<?> doSerch() {

		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.smgSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00500Page.class;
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

		this.page = this.page00500 == null ? 0 : this.page00500;
		this.clkPrevFlg = this.clkPrevFlg00500 == null ? false : this.clkPrevFlg00500;
		this.clkNextFlg = this.clkNextFlg00500 == null ? false : this.clkNextFlg00500;
		this.clkLastFlg = this.clkLastFlg00500 == null ? false : this.clkLastFlg00500;
		this.lastPageNum = this.lastPageNum00500 == null ? 0 : this.lastPageNum00500;

		this.page00500 = null;
		this.clkPrevFlg00500 = null;
		this.clkNextFlg00500 = null;
		this.clkLastFlg00500 = null;
		this.lastPageNum00500 = null;
	}

	/**
	 * 配信日ソートボタン処理
	 * @return
	 */
	public Class<?> doSmgSendDatetimeSort() {

		// データ検索
		this.sortType00500 = true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType00500 ) ? HmConst.SORT_SMG_SENDDATE_DESC : HmConst.SORT_SMG_SENDDATE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 配信日ソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortAscStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_ASC.equals( this.sortType00500 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 配信日ソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgSendDatetimeSortDescStyle(){

		return true == HmConst.SORT_SMG_SENDDATE_DESC.equals( this.sortType00500 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソートボタン処理
	 * @return
	 */
	public Class<?> doSmgTitleSort() {

		// データ検索
		this.sortType00500 = true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType00500 ) ? HmConst.SORT_SMG_TITLE_DESC : HmConst.SORT_SMG_TITLE_ASC;
		this.smgSerch(true);	//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * メルマガタイトルソート（昇順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortAscStyle(){

		return true == HmConst.SORT_SMG_TITLE_ASC.equals( this.sortType00500 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガタイトルソート（降順）表示・非表示
	 * @return
	 */
	public String getSmgTitleSortDescStyle(){

		return true == HmConst.SORT_SMG_TITLE_DESC.equals( this.sortType00500 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * メルマガ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smgSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		this.mgNoPd00500 = null;

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit00500Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

    	//配信ステータスリストの取得
    	this.getSmgSendStatusList();

		//全件数取得
		this.allDataCnt = this.hmma00500Logic.selectSmgDataCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.smgItems = this.hmma00500Logic.selectSmgPage(this);

	}

	/**
	 * メルマガ削除フラグ更新ボタン処理
	 * @return
	 */
	public Class<?> doUpdSmgDelflg() throws IOException {

		//メルマガ削除フラグの更新
		int delTrueCnt = this.hmma00500Logic.updSmgDelFlg(this.getHansokuUserDto().getCompanyCd(), this.smgItems, this.isLimitedDisplayKokyaku1, this.hansokuUserDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(delTrueCnt);
		FacesMessageUtil.addInfoMessage("Iapp0010", olist.toArray());
		//再検索
		this.smgSerch(false);

		return null;
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00500Items.get( this.pageLimit00500Index );

		this.pageLimit00500 = formListDto.getValue();

		//再検索
		this.smgSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00500Form:pageLimit00500Items:" + this.pageLimit00500Index + ":doSelectPageLimit');";
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.smgItems.get(this.smgIndex).getSmgSendStatus() + ".gif";

		return ret;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00500','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00500','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00500Items.get( this.pageLimit00500Index );

		if( null == this.pageLimit00500 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00500 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
		this.pageNum00500 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00500;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00500;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00500 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSmgrowStyleClass() {
		return (smgIndex + 1) % 2 == 0 ? "table_alt" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
