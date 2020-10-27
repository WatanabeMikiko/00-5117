/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ステップメール店舗一覧
 *
 * @author ikemoto
 *
 */
public class Hmma00558Page extends Hmma005Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * ステップ項目別ステップメール登録数
	 */
	public Integer stemMailRegCount;

	/**
	 * 画面ロジック
	 */
	public transient Hmma00558Logic hmma00558Logic;

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00558Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00558Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00558;

	/**
	 * 一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00558;

	/**
	 * 一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00558;
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00558;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00558;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00558;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00558;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00558;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ステップ項目
	 */
	@SubapplicationScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@SubapplicationScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@SubapplicationScope
	public Integer stmgOfficeCd;

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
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

		//１ページのデータ件数リストの設定
		this.pageLimit00558Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//ステップメール一覧から来た場合はページ番号を初期化
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma00557.html") ){
			this.pageNum00558 = 0;
		}


		this.getOfficeDtoList(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 店舗一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void getOfficeDtoList(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//初期検索
		if(GrStr.isBlank(this.sortType00558)){
			//デフォルトソートはユーザ名の昇順
			this.sortType00558 = HmConst.SORT_OF_SORT_NO_ASC;
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma00558Logic.selectPosCoGrpAllCnt( this.hansokuUserDto.getTenpoGroupNo() );

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//ステップメール一覧の特定商品優先順設定から遷移した場合はstmgStepItemCdがNULL
		//店舗ごとの特定商品登録数を取得するため一時的にstmgStepItemCd = STEP_MAIL_GOODSを設定
		boolean goodsRankFlg = false;
		if (this.stmgStepItemCd == null) {
			this.stmgStepItemCd = HmConst.STEP_MAIL_GOODS;
			goodsRankFlg = true;
		}
		// 店舗一覧の取得（ページ単位）
		this.officeItems = this.hmma00558Logic.selectCoGrp( this );
		//店舗略称がある場合は略称に差替
		for(OfficeDto officeDto : this.officeItems) {
        	if (!GrStr.isBlank(officeDto.getOfNameShort())){
        		officeDto.setOfName(officeDto.getOfNameShort());
        	}
		}

		//stmgStepItemCdをNULLに戻す
		if (goodsRankFlg) {
			this.stmgStepItemCd = null;
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00558 == null ? 0 : this.page00558;
		this.clkPrevFlg = this.clkPrevFlg00558 == null ? false : this.clkPrevFlg00558;
		this.clkNextFlg = this.clkNextFlg00558 == null ? false : this.clkNextFlg00558;
		this.clkLastFlg = this.clkLastFlg00558 == null ? false : this.clkLastFlg00558;
		this.lastPageNum = this.lastPageNum00558 == null ? 0 : this.lastPageNum00558;

		this.page00558 = null;
		this.clkPrevFlg00558 = null;
		this.clkNextFlg00558 = null;
		this.clkLastFlg00558 = null;
		this.lastPageNum00558 = null;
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


/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

	/**
	 * 店舗の選択
	 *
	 * @return
	 */
	public Class doNextPage() {

		this.stmgOfficeCd = this.officeItems.get(this.officeIndex).getOfficeCd();

		//誕生月、来店ステップメール項目
		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd) || HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd) || HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)
				|| HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd) || HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {

    		//送信元情報
    		return Hmma00509Page.class;
		//特定商品ステップメール項目
		} else if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {

    		//商品選択
    		return Hmma00561Page.class;
		} else if (stmgStepItemCd == null) {

    		//特定商品優先順設定
    		return Hmma00563Page.class;
		}

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getposUserGrprowStyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00558','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00558','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage005('00558','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage005('00558','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage005('00558','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage005('00558','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00558Form:pageLimit00558Items:" + this.pageLimit00558Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00558Items.get( this.pageLimit00558Index );

		this.pageLimit00558 = formListDto.getValue();

		//再検索
		this.getOfficeDtoList(false);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00558Items.get( this.pageLimit00558Index );

		if( null == this.pageLimit00558 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00558 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoNextPageLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00558Form:officeItems:" + this.officeIndex + ":doNextPage');";

	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma00558Page.class;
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum00558 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00558;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00558;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00558 = pageLimit;
	}

    /**
     * 店舗ごとに登録できるステップメールの残数
     * @return
     */
    public String getLimitStepMailCnt() {

    	Integer stepMailCnt = officeItems.get(officeIndex).getStemMailRegCount();
    	if (stepMailCnt == null) {
    		stepMailCnt = 0;
    	}
    	//誕生月ステップメール項目
    	if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 1 - stepMailCnt);

    	//特定商品ステップメール項目
    	} else if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 10 - stepMailCnt);

    	//新規来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 1 - stepMailCnt);

    	//2回目来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 1 - stepMailCnt);

    	//3回目来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 1 - stepMailCnt);

    	//4回目以降来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {
    		return String.format("%1$2d", 1 - stepMailCnt);

    	}

    	return " 0";
    }

    /**
     * 店舗ごとに登録できるステップメールが最大数を超える
     * @return
     */
    public boolean isMaxLimitStepMailCnt() {

    	Integer stepMailCnt = officeItems.get(officeIndex).getStemMailRegCount();
    	if (stepMailCnt == null) {
    		stepMailCnt = 0;
    	}
    	//誕生月ステップメール項目
    	if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 1) {
    			return true;
    		} else {
    			return false;
    		}

    	//特定商品ステップメール項目
    	} else if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 10) {
    			return true;
    		} else {
    			return false;
    		}

    	//新規来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 1) {
    			return true;
    		} else {
    			return false;
    		}

    	//2回目来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 1) {
    			return true;
    		} else {
    			return false;
    		}

    	//3回目来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 1) {
    			return true;
    		} else {
    			return false;
    		}

    	//4回目以降来店ステップメール項目
    	} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {
    		if (stepMailCnt >= 1) {
    			return true;
    		} else {
    			return false;
    		}

    	}

    	return true;
    }

	/**
	 * ステップメール（誕生月）否か
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(this.stmgStepItemCd)) {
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

		if (HmConst.STEP_MAIL_GOODS.equals(this.stmgStepItemCd)) {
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

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(this.stmgStepItemCd)) {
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

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(this.stmgStepItemCd)) {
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

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(this.stmgStepItemCd)) {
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

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(this.stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップ項目がNULL
	 * (ステップメール一覧の特定商品配信の優先順設定から遷移）
	 *
	 * @return
	 */
	public boolean isNullStmgStepItemCd() {
		if (this.stmgStepItemCd == null) {
			return true;
		} else {
			return false;
		}
	}


    /**
     * 特定商品の登録有無
     * @return
     */
    public boolean isRegisteredGoodsRank() {

    	if (officeItems.get(officeIndex).getStemMailRegCount() != null && officeItems.get(officeIndex).getStemMailRegCount() > 0) {
    		return true;
    	} else {
    		return false;
    	}
    }
}

