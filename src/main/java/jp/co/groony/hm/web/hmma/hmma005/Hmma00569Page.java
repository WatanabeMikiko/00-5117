/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMailMagazineHistoryDto;
import jp.co.groony.hm.dto.StepSendMgControlHistoryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrFile;

/**
 * 配信状況
 *
 * @author ikemoto
 *
 */
public class Hmma00569Page extends Hmma005Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガコード（必須）
	 * ※ページ遷移リンクによる自画面遷移時に保持しなければならないので@SubapplicationScopeで保持。
	 */
	@SubapplicationScope
	public Integer stmgNo;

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
	public List<StepSendMgControlHistoryDto> smcKokyakuItems;
	/**
	 * 配信顧客一覧項目（送信ステータス名称）
	 */
	@PageScope
	public String stmcSendStatusName;
	/**
	 * 配信顧客一覧項目（送信メールアドレス）
	 */
	@PageScope
	public String stmcMailAddress;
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
	public Timestamp stmcSendDatetime;
	/**
	 * 配信ステータス（配信完了：true）
	 */
	public Boolean stmcSendProc;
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
	public List<FormListDto> pageLimit00569Items;

	/**
	 * ステップ項目
	 */
	@PageScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@PageScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@PageScope
	public Integer stmgOfficeCd;

	/**
	 * 特定商品ID
	 */
	@PageScope
	public String goodsId4Param;


	/**
	 * 特定商品名
	 */
	@PageScope
	public String stepGoodsName;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * ステップメール LiveMembersお知らせ配信数
	 */
	@PageScope
	public Integer stepOshiraseDeliveryCnt;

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
	public boolean stmcDelflg;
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
	public int pageLimit00569Index;

	/**
	 * 配信日時リスト
	 */
	@PageScope
	public List<FormListDto> schStmgSendDatetimeItems;

	/**
	 * 配信日時
	 */
	@SubapplicationScope
	@Required
	public String schStmgSendDatetime;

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
	public int pageNum00569;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00569;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 送信済み以外のあて先件数
	 */
	@PageScope
	public Integer sendErrCnt;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00569;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00569;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00569;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00569;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00569;

	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00569If;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00569Logic hmma00569Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";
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
		this.pageLimit00569Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//ステップメール一覧から来た場合はページ番号、検索条件を初期化
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma00557.html") ){
			this.pageNum00569 = 0;
			this.schStmgSendDatetime = null;
			this.schKyaMailAddress = null;
			this.schKyaName = null;
			this.schSmcSendStatus = null;
		}

		//配信日時リスト
		this.schStmgSendDatetimeItems = this.hmma00569Logic.selectStmgSendDatetimeList(this.stmgNo);
		if (this.schStmgSendDatetimeItems != null && this.schStmgSendDatetimeItems.size() > 0) {
			if (this.schStmgSendDatetime == null) {
				this.schStmgSendDatetime = this.schStmgSendDatetimeItems.get(0).getValue();
			}
		} else {
			this.schStmgSendDatetime = "";
		}


		//配信顧客一覧の検索
		this.smcKokyakuSerch(false);

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//配信メルマガ情報を取得し画面表示項目に設定
		this.setPageSmgInfo();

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

		//配信メルマガ情報を取得し画面表示項目に設定
		this.setPageSmgInfo();

		return null;
	}

	/**
	 * ステップメール一覧画面遷移
	 * @return
	 */
	public Class doHmma00557() {

		return Hmma00557Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00569Page.class;
	}

	/**
	 * 配信顧客一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void smcKokyakuSerch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00569Logic.selectSmcKokyakuCnt(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//一覧の取得（ページ単位）
		this.smcKokyakuItems = this.hmma00569Logic.selectSmcKokyakuPage(this);

	}

	/**
	 * 送信エラー宛先に再送
	 * @return
	 */
	public Class doReSendForErr(){

		//再送
		this.hmma00569Logic.reSendForErr(this);

		//再検索
		this.smcKokyakuSerch(true);

		//配信メルマガ情報を取得し画面表示項目に設定
		this.setPageSmgInfo();

		return null;
	}

	/**
	 * 画面の配信メルマガ情報設定
	 * @throws IOException
	 */
	private void setPageSmgInfo() {

		if ("".equals(this.schStmgSendDatetime)) {

    		//配信メルマガ情報の取得
    		StepSendMailMagazineDto smgDto = this.hmma00569Logic.getStepSendMailMagazineDto(this.getHansokuUserDto().getCompanyCd(), this.stmgNo);

    		if (smgDto != null) {
        		//配信メルマガ情報を画面表示項目に設定
        		this.smgTitle = smgDto.getStmgTitle();
        		this.smgSendStatusName = smgDto.getStmgSendStatusName();
        		this.smgSendDatetime = smgDto.getStmgSendDatetime();
        		this.smgSendCnt = smgDto.getStmgSendCnt();
        		this.smgSendErrcnt = smgDto.getStmgSendErrcnt();

        		//this.smgDTaskId = smgDto.getStmgReSendingDtaskId();

        		//画面保持項目
        		this.smgSendStatus = smgDto.getStmgSendStatus();
        		this.smgDelFlg = smgDto.isStmgDelflg();
            	//ステップ項目
            	this.stmgStepItemCd = smgDto.getStmgStepItemCd();
            	//配信条件日数
            	this.stmgStepDay = smgDto.getStmgStepDay();
            	//ステップメールの登録店舗
            	this.stmgOfficeCd = smgDto.getOfficeCd();
            	//特定商品ID
            	this.goodsId4Param = smgDto.getStmgGoodsId();

            	smgDto = null;
    		}
		} else {

			StepSendMailMagazineHistoryDto smgDto = this.hmma00569Logic.selectByStmgNoStmgSendDatetime(this.stmgNo, this.schStmgSendDatetime);

			if (smgDto != null) {
        		//配信メルマガ情報を画面表示項目に設定
        		this.smgTitle = smgDto.getStmgTitle();
        		this.smgSendStatusName = smgDto.getStmgSendStatusName();
        		this.smgSendDatetime = smgDto.getStmgSendDatetime();
        		this.smgSendCnt = smgDto.getStmgSendCnt();
        		this.smgSendErrcnt = smgDto.getStmgSendErrcnt();

        		this.smgDTaskId = smgDto.getStmgReSendingDtaskId();

        		//画面保持項目
        		this.smgSendStatus = smgDto.getStmgSendStatus();
            	//ステップ項目
            	this.stmgStepItemCd = smgDto.getStmgStepItemCd();
            	//配信条件日数
            	this.stmgStepDay = smgDto.getStmgStepDay();
            	//ステップメールの登録店舗
            	this.stmgOfficeCd = smgDto.getOfficeCd();
            	//特定商品ID
            	this.goodsId4Param = smgDto.getStmgGoodsId();

            	smgDto = null;
			}

    		//配信メルマガ情報の取得
    		StepSendMailMagazineDto stmgDto = this.hmma00569Logic.getStepSendMailMagazineDto(this.getHansokuUserDto().getCompanyCd(), this.stmgNo);
    		this.smgDelFlg = stmgDto.isStmgDelflg();
        	stmgDto = null;
		}

		//特定商品名
		if (this.isStepMailGoods()) {
			GoodsDto goodsDto = this.hmma00569Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.goodsId4Param);
			if (goodsDto != null) {
				this.stepGoodsName = goodsDto.getGdsGoodsName();
				goodsDto = null;
			}
		}

		//店舗名取得
		OfficeDto officeDto = this.hmma00569Logic.getOfficeDto(this.stmgOfficeCd);
		this.ofName = officeDto.getOfName();
		officeDto = null;

		//LiveMembersお知らせ配信数の取得
		this.stepOshiraseDeliveryCnt = this.hmma00569Logic.getStepOshiraseDeliveryCnt(this.getHansokuUserDto().getCompanyCd(), this.stmgNo);

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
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

		this.page = this.page00569 == null ? 0 : this.page00569;
		this.clkPrevFlg = this.clkPrevFlg00569 == null ? false : this.clkPrevFlg00569;
		this.clkNextFlg = this.clkNextFlg00569 == null ? false : this.clkNextFlg00569;
		this.clkLastFlg = this.clkLastFlg00569 == null ? false : this.clkLastFlg00569;
		this.lastPageNum = this.lastPageNum00569 == null ? 0 : this.lastPageNum00569;

		this.page00569 = null;
		this.clkPrevFlg00569 = null;
		this.clkNextFlg00569 = null;
		this.clkLastFlg00569 = null;
		this.lastPageNum00569 = null;
	}

	/**
	 * 再送ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoReSendForErrDisabled() throws IOException{

		//宛先が無ければ無効
		if (this.smcKokyakuItems == null || this.smcKokyakuItems.size() == 0) {
			return true;
		}

		//停止中で配信エラー件数があれば有効
		if (HmConst.SMG_SEND_STATUS_STOP.equals(this.smgSendStatus) && this.smgSendErrcnt > 0) {
			return false;
		}

		if(false == this.smgDelFlg && HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgSendStatus)){	//削除フラグが立っていない　かつ　メルマガ配信ステータスが「配信済み（エラーあり）」

			if (smgDTaskId == null) {
				return false;
			}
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
		} else {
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
			this.pageLimit00569Items.get( this.pageLimit00569Index );

		this.pageLimit00569 = formListDto.getValue();

		//再検索
		this.smcKokyakuSerch(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00569Form:pageLimit00569Items:" + this.pageLimit00569Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00569Items.get( this.pageLimit00569Index );

		if( null == this.pageLimit00569 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00569 ) == Integer.parseInt( formListDto.getValue() ) ) {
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
				"/hmma005/smcSendStatus_" + this.smcKokyakuItems.get(this.smcKokyakuIndex).getStmcSendStatus() + ".gif";

		return ret;
	}

	/**
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMaddLinkOnclick(){

		String ret = null;

		//顧客情報取得
		StepSendMgControlHistoryDto smceDto = this.smcKokyakuItems.get(this.smcKokyakuIndex);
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
			return "movePage005('00569','doMoveSelfPage',0,false,false)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00569','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false)";
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00569 = pageNum;
	}
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00569;
	}

	/**
	 * １ページのデータ表示件数ゲッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00569;
	}

	/**
	 * １ページのデータ表示件数セッター
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00569 = pageLimit;
	}

	/**
	 * メール管理設定タブstyle
	 * @return
	 */
	public String getstmcDelflgStyle() {

		if( HmConst.SMC_SEND_STATUS_ERROR.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getStmcSendStatus())
				|| HmConst.SMC_SEND_STATUS_UNKNOWN.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getStmcSendStatus())
				|| HmConst.SMC_SEND_STATUS_YET.equals(this.smcKokyakuItems.get(this.smcKokyakuIndex).getStmcSendStatus()) ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 配信履歴日時がNULLか否か
	 *
	 * @return
	 */
	public boolean isNULLSchStmgSendDatetime() {

		if ("".equals(this.schStmgSendDatetime)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 配信日時がNULLか否か
	 *
	 * @return
	 */
	public boolean isNULLStmgSendDatetime() {

		if (this.smgSendDatetime == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（誕生月）否か
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（特定商品）否か
	 * @return
	 */
	public boolean isStepMailGoods() {

		if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（新規来店）否か
	 * @return
	 */
	public boolean isStepMailFirstSales() {

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（2回目来店）否か
	 * @return
	 */
	public boolean isStepMailSecondSales() {

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（3回目来店）否か
	 * @return
	 */
	public boolean isStepMailThirdSales() {

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（4回目来店）否か
	 * @return
	 */
	public boolean isStepMailFourthSales() {

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ログイン者の所属が単独店舗
	 */
	public boolean isUserBelongOffice() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00569Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return false;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return false;

		//単独店舗
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			return true;
		//店舗グループ
		} else {

			tenpoGroupDto = null;
			return false;
		}

	}

	/**
	 * メール配信中
	 *
	 * @return
	 * @throws IOException
	 */
	public boolean isExecMailSend() {

		//配信中ならば不可
		if (HmConst.SMG_SEND_STATUS_IN.equals(this.smgSendStatus)
				|| HmConst.SMG_SEND_STATUS_INRE.equals(this.smgSendStatus)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 履歴削除済み
	 *
	 * @return
	 */
	public boolean isDeletedHistory() {

		if (!HmConst.SMG_SEND_STATUS_EXPECTED.equals(this.smgSendStatus) &&
				"".equals(this.schStmgSendDatetime) && (this.smcKokyakuItems == null || this.smcKokyakuItems.size() == 0)) {

			return true;
		} else {
			return false;
		}
	}

	/**
	 * 履歴が1件のみ
	 *
	 * @return
	 */
	public boolean isHistory1Record() {

		if (this.schStmgSendDatetimeItems != null && this.schStmgSendDatetimeItems.size() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメールか？
	 *  ステップメールの場合true
	 *  LiveMembersお知らせの場合false
	 * @return
	 */
	public boolean isMail() {
		//stmcSendProcはstep_send_mg_control_historyでNOT NULL制約がかかっているのでNULLにならない。
		//UNION ALLでLiveMembersお知らせの場合NULLを設定している。
		return this.stmcSendProc != null;
	}


}
