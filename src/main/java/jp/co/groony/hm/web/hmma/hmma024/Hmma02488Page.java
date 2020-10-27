/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 解約済チャージチケット詳細
 * @author m.utaka
 *
 */
public class Hmma02488Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 有効期限
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doUpdate")
	public Timestamp limitDate;

	/**
	 * 購入店名
	 */
	@PageScope
	public String ofName;

	/**
	 * 担当者名
	 */
	@PageScope
	public String salesGoodsTantouName;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp minChargeDate;

	/**
	 * 解約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp cancelDate;

	/**
	 * 商品コード
	 */
	@PageScope
	public String publicGoodsCd;

	/**
	 * 端末ID
	 */
	@PageScope
	public String termId;

	/**
	 * 解約レシート番号
	 */
	@PageScope
	public String cancelSalesNo;

	/**
	 * 解約・返品レジ担当者
	 */
	@PageScope
	public String cancelHaUserName;

	/**
	 * チケットID
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String ticketsNoRemarks;

	/**
	 * チケット名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String publicKaiinNo;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 一覧項目（最新チャージ年月日）
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp lastestChargeDate;

	/**
	 * 一覧項目（購入金額累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalPurchasePrice;

	/**
	 * 一覧項目（支払金種のリスト）
	 */
	@PageScope
	public List<TicketPaymentDetailsDto> paymentDetailsItems;

	/**
	 * 支払金種の名称
	 */
	@PageScope
	public String paymentName;

	/**
	 * 支払金種ごとの支払金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer payment;

	/**
	 * 一覧項目（購入時の利用可能金額累計）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 一覧項目（現在の利用可能金額）
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer useablePrice;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=255, target="doUpdate")
	public String remarks;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗コード（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer officeCd4Param;

	/**
	 * 端末ID（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String termId4Param;

	/**
	 * 解約済チャージチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer cancelChargeTicketsNo4Param;

	/**
	 * 担当者名（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramTantoName;

	/**
	 * 契約日（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Timestamp paramMinChargeDate;

	/**
	 * 商品コード（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramGoodsId;

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02486;

	/**
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02486;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02486;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02486;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02486;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02486;

	/**
	 * 検索条件（有効期限年）
	 */
	@SubapplicationScope
	public Integer schLimitDateYear02486;

	/**
	 * 検索条件（有効期限月）
	 */
	@SubapplicationScope
	public Integer schLimitDateMonth02486;

	/**
	 * 検索条件（期限切・使用済）
	 */
	@SubapplicationScope
	public boolean schUsesLimitOverFlg02486;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02488Logic hmma02488Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

		SalesChargeTicketsDto cancelChargeTicketsDto = hmma02488Logic.getSalesChargeTicketsDto(getHansokuUserDto().getCompanyCd(), officeCd4Param, termId4Param, cancelChargeTicketsNo4Param);

    	//有効期限
    	limitDate = cancelChargeTicketsDto.getLimitDate();
    	//購入店名
    	ofName = cancelChargeTicketsDto.getOfName();
    	//担当者名
    	salesGoodsTantouName = this.paramTantoName;
    	//契約日
    	minChargeDate = this.paramMinChargeDate;
    	//解約日
    	cancelDate = cancelChargeTicketsDto.getCancelDateDisp();
    	//商品コード
    	publicGoodsCd = this.paramGoodsId;
    	//端末ID
    	termId = cancelChargeTicketsDto.getTermId();
    	//解約・返品レシート番号とレジ担当者
    	if (cancelChargeTicketsDto.getCancelOfficeCd() != null &&
    		cancelChargeTicketsDto.getCancelTermId() != null &&
    		cancelChargeTicketsDto.getCancelSalesNo() != null) {
    		cancelSalesNo = cancelChargeTicketsDto.getCancelOfficeCd() + "-" +
    						cancelChargeTicketsDto.getCancelTermId() + "-" +
    						cancelChargeTicketsDto.getCancelSalesNo();
    		cancelHaUserName = cancelChargeTicketsDto.getRetHaUserName();
		}
    	//チケットID
    	ticketsNoRemarks = cancelChargeTicketsDto.getTicketsNoRemarks();
    	//チケット名
    	goodsName = cancelChargeTicketsDto.getGoodsName();
    	//顧客名
    	kyaName = cancelChargeTicketsDto.getKyaName();
    	//会員番号
    	kaiinNo = cancelChargeTicketsDto.getKaiinNo();
    	//公開会員番号
    	publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), kaiinNo);

    	//最後にチャージした日付
    	lastestChargeDate = cancelChargeTicketsDto.getLastestChargeDate();
    	//購入金額累計
    	totalPurchasePrice = cancelChargeTicketsDto.getTotalPurchasePrice();
    	// 支払金種（内訳）
    	paymentDetailsItems = cancelChargeTicketsDto.getPaymentDetailsItems();
    	//購入時の利用可能金額累計
    	totalAvailablePrice = cancelChargeTicketsDto.getTotalAvailablePrice();
    	//現在の利用可能金額
    	useablePrice = cancelChargeTicketsDto.getTotalAvailablePrice() - cancelChargeTicketsDto.getTotalUsedPrice();
    	//備考
    	remarks = cancelChargeTicketsDto.getRemarks();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();


		if(this.isTenpo()){

		}

		return null;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02459Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 編集
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelChargeTicketsNo4Param," +
			"schKyaName02486,schKaiinNo02486,schGoodsId02486,schTicketsName02486,schOfficeCd02486,schSalesGoodsTantouName02486,schLimitDateYear02486,schLimitDateMonth02486,schUsesLimitOverFlg02486" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class<?> doHmma02459() {

		return Hmma02459Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelChargeTicketsNo4Param," +
			"schKyaName02486,schKaiinNo02486,schGoodsId02486,schTicketsName02486,schOfficeCd02486,schSalesGoodsTantouName02486,schLimitDateYear02486,schLimitDateMonth02486,schUsesLimitOverFlg02486" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class doBack() {

		return Hmma02486Page.class;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoHmma02459Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}
		return false;
	}

	/**
	 * 新規登録ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02459LinkClass() {

		if (this.getDoHmma02459Disabled()) {
			return "btn btn_4c_disabled centerAuto";
		} else {
			return "btn btn_4c centerAuto";
		}
	}

	/**
	 * 商品インポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02404Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02404")){
			return true;
		}
		return false;
	}

	/**
	 * 商品エクスポートのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02405Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02405")){
			return true;
		}
		return false;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
	/**
	 * インポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02404LinkClass() {

		if (this.getDoHmma02404Disabled()) {
			return "btn btn_10c_disabled mr2 fleft";
		} else {
			return "btn btn_10c mr2 fleft";
		}
	}

	/**
	 * エクスポートボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getDoHmma02405LinkClass() {

		if (this.getDoHmma02405Disabled()) {
			return "btn btn_10c_disabled fleft ie6hackFloat";
		} else {
			return "btn btn_10c fleft ie6hackFloat";
		}
	}

	/**
	 * 有効期限の有無
	 * @return
	 */
	public boolean isExistsLimitDate() {

		if (limitDate != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 購入店の有無
	 * @return
	 */
	public boolean isExistsOfName() {

		if (ofName != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 端末IDの有無
	 * @return
	 */
	public boolean isExistsTermId() {

		if (termId != null && !"0".equals(termId)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 解約レシート番号の有無
	 * @return
	 */
	public boolean isExistsCancelSalesNo() {

		if (cancelSalesNo != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 解約レジ担当者の有無
	 * @return
	 */
	public boolean isExistsCancelHaUserName() {

		if (cancelHaUserName != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * チケットIDの有無
	 * @return
	 */
	public boolean isExistsTicketsNoRemarks() {

		if (ticketsNoRemarks != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isExistsKyaName() {

		if (kyaName != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 担当者の有無
	 * @return
	 */
	public boolean isExistsSalesGoodsTantouName() {

		if (GrStr.isBlank(this.paramTantoName)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 契約日の有無
	 * @return
	 */
	public boolean isExistsMinChargeDate() {
		if (this.paramMinChargeDate != null) {
			return true;
		} else {
			return false;
		}
	}

}

