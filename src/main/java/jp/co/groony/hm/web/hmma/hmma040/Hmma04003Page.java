/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcSalesTemporaryDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ECサイトポータル
 * @author ikemoto
 */
public class Hmma04003Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 購入日付from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSearch")
	public Timestamp schEcstSalesDateFrom;

	/**
	 * 購入日付to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSearch")
	public Timestamp schEcstSalesDateTo;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd;
	/**
	 * 検索条件（購入店舗）
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 仮売上一覧
	 */
	@PageScope
	public List<EcSalesTemporaryDto> ecSalesTemporaryDtoItems;
	@PageScope
	public int ecSalesTemporaryDtoIndex;

	/**
	 * 仮売上番号
	 */
	@PageScope
	public BigDecimal ecstNo;

	/**
	 * 売上日付
	 */
	@PageScope
	@TimestampConverter(pattern="yy/MM/dd HH:mm")
    public Timestamp ecstSalesDate;
	/**
	 * 顧客名
	 */
	@PageScope
    public String ecstKyaNameCut;
	/**
	 * 商品合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
    public Integer ecstSubtotal;
	/**
	 * 決済総額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
    public Integer ecstTotal;
	/**
	 * 決済手数料
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
    public Integer ecstFee;
	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
    public Integer ecstPostage;
	/**
	 * 決済方法名
	 */
	@PageScope
    public String ecstMethodName;
	/**
	 * 配送会社名
	 */
	@PageScope
    public String cspDeliveryCompanyNameCut;

	/**
	 * 販売店舗名
	 */
	@PageScope
    public String ofNameCut;

	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit04000Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit04000Index;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page04000;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg04000;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum04000;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg04000;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg04000;

	/**
	 *顧客グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum04000;
	/**
	 * 顧客グループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType04000;
	/**
	 * 顧客グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit04000;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 消費税率の有無
	 */
	public boolean ctrRateFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma04003Logic hmma04003Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == isHaveAuthority()) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// １ページのデータ件数リストの設定
		this.pageLimit04000Items =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_LISTNUM_CD );

		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType04000 ) ) {
			// デフォルトソートは購入日の昇順
			this.sortType04000 = HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC;
		}

   		salesTemporarySearch(false);

   		//消費税率の有無
   		if (hmma04003Logic.getCtrRate(getHansokuUserDto().getCompanyCd()) != null) {
   			ctrRateFlg = true;
   		} else {
   			ctrRateFlg = false;
   		}

		return null;
	}

	/**
	 * 画面権限のチェック
	 * @return
	 */
	private boolean isHaveAuthority() {
		return true;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender(){

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

    	//購入店舗リスト
    	schOfficeCdItems = hmma04003Logic.getSchOfficeList(this.hansokuUserDto.getCompanyCd());

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 仮売上検索
	 *
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 *
	 * @return Class
	 */
	public Class<?> salesTemporarySearch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//全件数取得
		this.allDataCnt = hmma04003Logic.getEcSalesTemporaryDtoCount(this);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

    	//購入者リストの取得
    	ecSalesTemporaryDtoItems = hmma04003Logic.getEcSalesTemporaryDtoList(this);

		return null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSearch() {
		// データ検索
		salesTemporarySearch(true);

		return null;
	}

	/**
	 * EC購入履歴画面遷移処理
	 * @return EC購入履歴画面ページクラス
	 */
	public Class<?> doHmma04000() {
		// 検索条件を初期設定
		schOfficeCd = null;
		schEcstSalesDateFrom = null;
		schEcstSalesDateTo = null;
		pageLimit04000 = null;
		return Hmma04000Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma04000Form:pageLimit04000Items:" + this.pageLimit04000Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit04000Items.get( this.pageLimit04000Index );

		this.pageLimit04000 = formListDto.getValue();

		//再検索
		salesTemporarySearch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma04003Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage040('04000','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage040('04000','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page04000 == null ? 0 : this.page04000;
		this.clkPrevFlg = this.clkPrevFlg04000 == null ? false : this.clkPrevFlg04000;
		this.clkNextFlg = this.clkNextFlg04000 == null ? false : this.clkNextFlg04000;
		this.clkLastFlg = this.clkLastFlg04000 == null ? false : this.clkLastFlg04000;
		this.lastPageNum = this.lastPageNum04000 == null ? 0 : this.lastPageNum04000;

		this.page04000 = null;
		this.clkPrevFlg04000 = null;
		this.clkNextFlg04000 = null;
		this.clkLastFlg04000 = null;
		this.lastPageNum04000 = null;
	}

    /**
     * 未決済
     * 未入金
     * @return
     */
    private boolean isCreditUnpaid() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

    		//クレジットカード
    		if (isSettlementCredit(ecSalesTemporaryDto.getEcstMethodCd())) {
    			if (HmConst.NOT_CREDIT_COMPLETE.equals(ecSalesTemporaryDto.getEcstStatus())) {
    				return true;
    			} else {
    				return false;
    			}
    		//クレジットカード以外
    		} else {

    			if (HmConst.NOT_MONEY_RECEIVED.equals(ecSalesTemporaryDto.getEcstStatus())) {
    				return true;
    			} else {
    				return false;
    			}
    		}

    	}
    	return true;

    }

    /**
     * 決済済み
     * 入金済み
     * @return
     */
    private boolean isCreditComplete() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

    		//クレジットカード
    		if (isSettlementCredit(ecSalesTemporaryDto.getEcstMethodCd())) {
    			if (HmConst.CREDIT_COMPLETE.equals(ecSalesTemporaryDto.getEcstStatus())) {
    				return true;
    			} else {
    				return false;
    			}
    		//クレジットカード以外
    		} else {

    			if (HmConst.MONEY_RECEIVED.equals(ecSalesTemporaryDto.getEcstStatus())) {
    				return true;
    			} else {
    				return false;
    			}
    		}

    	}
    	return false;
    }

    /**
     * 配送完了
     *
     * @return
     */
    private boolean isDeliveryComplete() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);
    		return ecSalesTemporaryDto.isDeliveryCompleteFlg();
    	}
    	return false;
    }

    /**
     * 売上計上済み
     *
     * @return
     */
    private boolean isSalesAccountComplete() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);
    		return ecSalesTemporaryDto.isSalesAccountCompleteFlg();

    	}
    	return false;
    }

	/**
	 * 状態変更ボタンOnclick
	 * @return
	 */
	private String statusOnclick(String ecstStatus) {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

    		return "updEcstStatus(this, " +
    			ecSalesTemporaryDto.getCompanyCd() + ", " +
    			ecSalesTemporaryDto.getOfficeCd() + ", '" +
    			ecSalesTemporaryDto.getEcstNo() + "', '" +
    			ecSalesTemporaryDto.getEcstMethodCd() + "', '" +
    			ecstStatus + "', " +
    			ecSalesTemporaryDtoIndex + ", '" +
    			getHansokuUserDto().getHaUserId() + "')";
    	}
    	return "";
	}

/*----------------------------------------------*/
/* ソートメソッド 								*/
/*----------------------------------------------*/
	/**
	 * 表示順序ソートボタン処理
	 * @return
	 */
	public Class<?> doDspOrderSort() {

		// データ検索
		this.sortType04000 = true == HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC.equals( this.sortType04000 ) ? HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC : HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC;
		this.salesTemporarySearch( true );	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 表示順序ソート（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDspOrderSortAscStyle(){

//		return true == HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_ASC.equals( this.sortType04000 ) ? "display:inline;" : "display:none;";
		return "display:none";
	}

	/**
	 * 表示順序ソート（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDspOrderSortDescStyle(){

		return true == HmConst.SORT_EC_SALES_TEMPORARY_SALES_DATE_DESC.equals( this.sortType04000 ) ? "display:inline;" : "display:none;";

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getecSalesTemporaryRowStyleClass() {

		//配送完了
		if (ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex).isSalesAccountCompleteFlg()) {
			return (this.ecSalesTemporaryDtoIndex + 1) % 2 == 0 ? "deliverRowOK" : "deliverRowOK_alt";
		} else {

			return (this.ecSalesTemporaryDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
		}
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit04000Items.get( this.pageLimit04000Index );

		if( null == this.pageLimit04000 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit04000 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getecstKyaNameLinkOnclick(){

		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

		return "callHmma04002(" + ecSalesTemporaryDto.getOfficeCd() + ", '" + ecSalesTemporaryDto.getEcstNo() + "');";

	}

	/**
	 * 商品詳細onclickイベントを設定
	 * @return
	 */
	public String getdoHmma04001Onclick() {

		EcSalesTemporaryDto ecSalesTemporaryDto = ecSalesTemporaryDtoItems.get(ecSalesTemporaryDtoIndex);

		return "callHmma04001(" + ecSalesTemporaryDto.getOfficeCd() + ", '" + ecSalesTemporaryDto.getEcstNo() + "');";
	}

	/**
	 * クレジットカード未決済ならば状態ボタンを無効
	 * クレジットカード以外未入金ならば状態ボタンを無効
	 * 配送完了ならばボタンを無効
	 * @return
	 */
	public String getStatusCreditUnpaidHref() {
		return "#disEnable";
//		if (isCreditUnpaid() || isDeliveryComplete()) {
//			return "#disEnable";
//		} else {
//			return "#enable";
//		}
	}

	/**
	 * クレジットカード未決済のスタイル
	 * クレジットカード以外未入金のスタイル
	 * @return
	 */
	public String getStatusCreditUnpaidClass() {

		if (isCreditUnpaid()) {
			return "btnSwitch_now";

		} else {
			return "btnSwitch";
		}
	}

	/**
	 * クレジットカード決済済ならば状態ボタンを無効
	 * クレジットカード以外入金済ならば状態ボタンを無効
	 * 配送完了ならばボタンを無効
	 * @return
	 */
	public String getStatusCreditCompleteHref() {
		return "#disEnable";
//		if (isCreditComplete() || isDeliveryComplete()) {
//			return "#disEnable";
//		} else {
//			return "#enable";
//		}
	}

	/**
	 * クレジットカード決済済のスタイル
	 * クレジットカード以外入金済のスタイル
	 * @return
	 */
	public String getStatusCreditCompleteClass() {

		if (isCreditComplete()) {
			return "btnSwitch_now";

		} else {
			return "btnSwitch";
		}
	}

	/**
	 * 配送完了ならば状態ボタンを無効
	 * @return
	 */
	public String getStatusDeliveryCompleteHref() {
		return "#disEnable";
//		if (isDeliveryComplete()) {
//			return "#disEnable";
//		} else {
//			return "#enable";
//		}
	}

	/**
	 * 配送完了のスタイル
	 * @return
	 */
	public String getStatusDeliveryCompleteClass() {

		if (isDeliveryComplete()) {
			return "btnSwitch_now";
		} else {
			return "btnSwitch";
		}
	}

	/**
	 * 売上計上済みならば状態ボタンを無効
	 * @return
	 */
	public String getStatusSalesAccountCompleteHref() {

		if (isSalesAccountComplete()) {
			return "#disEnable";
		} else {
			return "#enable";
		}
	}

	/**
	 * 売上計上のスタイル
	 * @return
	 */
	public String getStatusSalesAccountCompleteClass() {

		if (isSalesAccountComplete()) {
			return "btnSwitch_now";
		} else {
			return "btnSwitch";
		}
	}

	/**
	 * 送料：無料
	 * @return
	 */
	public boolean iscspPostageFreeFlg() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

            if (HmConst.FREE_POSTAGE.equals(ecSalesTemporaryDto.getEcstPostageKbn()) || ecSalesTemporaryDto.isEcstGdPostageFreeFlg()) {
    			return true;
    		}
    	}

    	return false;
	}

	/**
	 * 送料：別途連絡
	 * @return
	 */
	public boolean iscspPostageContactFlg() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

            if (HmConst.CONTACT_POSTAGE.equals(ecSalesTemporaryDto.getEcstPostageKbn()) && !ecSalesTemporaryDto.isEcstGdPostageFreeFlg()) {
    			return true;
    		}
    	}

    	return false;
	}

	/**
	 * 決済手数料：無料
	 * @return
	 */
	public boolean iscsfFeeFreeFlg() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

            if (HmConst.FREE_FEE.equals(ecSalesTemporaryDto.getEcstFeeKbn())) {
    			return true;
    		}
    	}

    	return false;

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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum04000 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum04000;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit04000;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit04000 = pageLimit;
	}

    /**
     * 決済方法がクレジット
     * @return
     */
    public boolean isCreditCard() {

    	if (ecSalesTemporaryDtoItems != null) {

    		EcSalesTemporaryDto ecSalesTemporaryDto = this.ecSalesTemporaryDtoItems.get(this.ecSalesTemporaryDtoIndex);

    		//クレジットカード
    		if (isSettlementCredit(ecSalesTemporaryDto.getEcstMethodCd())) {
    			return true;
    		}
    	}

    	return false;
    }

    /**
     * 取消の有効
     * @return
     */
    public boolean getdelflgDisabled() {

   		//売上計上済みならば取消不可
    	return isSalesAccountComplete();
    }

    /**
     * 決済種別がクレジットカードか否か
     */
    private boolean isSettlementCredit(String ecstMethodCd) {
		if (HmConst.SETTLEMENT_CREDIT.equals(ecstMethodCd) ||
				HmConst.SETTLEMENT_CREDIT_VERITRANS.equals(ecstMethodCd) ||
				HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT.equals(ecstMethodCd)) {
			return true;
		}
		return false;
    }
}
