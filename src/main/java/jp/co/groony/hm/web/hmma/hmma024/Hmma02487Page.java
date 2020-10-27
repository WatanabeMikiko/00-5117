/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.TicketPaymentDetailsDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 解約済コースチケット詳細
 * @author m.utaka
 *
 */
public class Hmma02487Page extends Hmma024Page{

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
	public Timestamp openDate;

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
	 * 合計施術時間
	 */
	@PageScope
	public Timestamp totalWorkingMins;

	/**
	 * 合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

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
	 * 使用済
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer usedCnt;

	/**
	 * 残
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer restCnt;

	/**
	 * 購入レシート番号
	 */
	@PageScope
	public String receiptNo;

	/**
	 * 解約・返品レシート番号
	 */
	@PageScope
	public String cancelSalesNo;

	/**
	 * 解約・返品レジ担当者
	 */
	@PageScope
	public String cancelHaUserName;

	/**
	 * 解約済コースチケット明細
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> cancelCourseTicketsDetailsItems;
	@PageScope
	public int cancelCourseTicketsDetailsIndex;

	/**
	 * 回数
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer salesRoundNo;

	/**
	 * 利用店舗名
	 */
	@PageScope
	public String usedOfficeName;

	/**
	 * 表示用利用店舗名
	 */
	@PageScope
	public String usedOfficeNameDisp;

	/**
	 * 利用端末ID
	 */
	@PageScope
	public String usedTermId;

	/**
	 * 利用レシート番号
	 */
	@PageScope
	public Integer usedSalesNo;

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 施術時間
	 */
	@PageScope
	public Timestamp workingMins;

	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###")
	public Integer saleProceeds;

	/**
	 * 利用済み区分
	 */
	@PageScope
	public String usedKbn;

	/**
	 * 利用レシート番号
	 */
	@PageScope
	public String usedReceiptNo;

	/**
	 * 予約日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp reservationStartTime;

	/**
	 * 利用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp usedDate;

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
	 * 解約済コースチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer cancelCourseTicketsNo4Param;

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
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02485;

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02485;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02485;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02485;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02485;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02485;

	/**
	 * 検索条件（有効期限年）
	 */
	@SubapplicationScope
	public Integer schLimitDateYear02485;

	/**
	 * 検索条件（有効期限月）
	 */
	@SubapplicationScope
	public Integer schLimitDateMonth02485;

	/**
	 * 検索条件（期限切・使用済）
	 */
	@SubapplicationScope
	public boolean schUsesLimitOverFlg02485;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02487Logic hmma02487Logic;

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

		SalesCourseTicketsDto cancelCourseTicketsDto = hmma02487Logic.getSalesCourseTicketsDto(getHansokuUserDto().getCompanyCd(),
				officeCd4Param, termId4Param, cancelCourseTicketsNo4Param, year, month);

		// 支払金種（内訳）
		this.paymentDetailsItems = cancelCourseTicketsDto.getPaymentDetailsItems();

    	//購入店名
    	ofName = cancelCourseTicketsDto.getOfName();
    	//担当者名
    	salesGoodsTantouName = this.paramTantoName;
    	//契約日
    	openDate = cancelCourseTicketsDto.getOpenDate();
    	//解約日
    	cancelDate = cancelCourseTicketsDto.getCancelDateDisp();
    	//商品コード
    	publicGoodsCd = this.paramGoodsId;
    	//チケットID
    	ticketsNoRemarks = cancelCourseTicketsDto.getTicketsNoRemarks();
    	//チケット名
    	goodsName = cancelCourseTicketsDto.getGoodsName();
    	//合計施術時間
    	totalWorkingMins = cancelCourseTicketsDto.getTotalWorkingMins();
    	//合計金額
    	totalAvailablePrice = cancelCourseTicketsDto.getSaleProceeds();
    	//顧客名
    	kyaName = cancelCourseTicketsDto.getKyaName();
    	//会員番号
    	kaiinNo = cancelCourseTicketsDto.getKaiinNo();
    	//公開会員番号
    	publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), kaiinNo);
    	//使用済
    	usedCnt = cancelCourseTicketsDto.getUsedCnt();
    	//残
    	restCnt = cancelCourseTicketsDto.getRestCnt();
    	//レシート番号
    	receiptNo = cancelCourseTicketsDto.getReceiptNo();
    	//解約・返品レシート番号とレジ担当者
    	if (cancelCourseTicketsDto.getCancelOfficeCd() != null &&
    		cancelCourseTicketsDto.getCancelTermId() != null &&
    		cancelCourseTicketsDto.getCancelSalesNo() != null) {
    		cancelSalesNo = cancelCourseTicketsDto.getCancelOfficeCd() + "-" +
    						cancelCourseTicketsDto.getCancelTermId() + "-" +
    						cancelCourseTicketsDto.getCancelSalesNo() + " (解約)";
    		cancelHaUserName = cancelCourseTicketsDto.getCanHaUserName();
		} else if (cancelCourseTicketsDto.getRetOfficeCd() != null &&
				   cancelCourseTicketsDto.getRetTermId() != null &&
				   cancelCourseTicketsDto.getRetSalesNo() != null) {
			cancelSalesNo = cancelCourseTicketsDto.getRetOfficeCd() + "-" +
							cancelCourseTicketsDto.getRetTermId() + "-" +
							cancelCourseTicketsDto.getRetSalesNo() + " (返品)";
    		cancelHaUserName = cancelCourseTicketsDto.getRetHaUserName();
		}
    	//備考
    	remarks = cancelCourseTicketsDto.getRemarks();

    	//明細
    	cancelCourseTicketsDetailsItems = hmma02487Logic.getSalesCourseTicketsDetailsDtoList(getHansokuUserDto().getCompanyCd(),
				officeCd4Param, termId4Param, cancelCourseTicketsNo4Param, year, month);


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
	 * 編集
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelCourseTicketsNo4Param," +
			"schKaiinNo02485,schKyaName02485,schGoodsId02485,schTicketsName02485,schOfficeCd02485,schSalesGoodsTantouName02485,schLimitDateYear02485,schLimitDateMonth02485,schUsesLimitOverFlg02485" +
			",paramTantoName,paramMinChargeDate,paramGoodsId,year,month")
	public Class<?> doHmma02489() {

		return Hmma02489Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelCourseTicketsNo4Param," +
			"schKaiinNo02485,schKyaName02485,schGoodsId02485,schTicketsName02485,schOfficeCd02485,schSalesGoodsTantouName02485,schLimitDateYear02485,schLimitDateMonth02485,schUsesLimitOverFlg02485" +
			",paramTantoName,paramMinChargeDate,paramGoodsId,year,month")
	public Class doBack() {

		return Hmma02485Page.class;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoHmma02489Disabled() {

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02401")){
			return true;
		}

		//指定月が過去ならば無効
		if (isPastDate()) {
			return true;
		}

		return false;
	}

	/**
	 * 過去月
	 *
	 * @return
	 */
	public boolean isPastDate() {

		//指定月が過去ならば無効
		if (!GrDate.getSysDateTimeStr("yyyyMM").equals(String.format("%1$04d", this.year)+String.format("%1$02d", this.month))) {
			return true;
		}
		return false;
	}

	/**
	 * 新規登録ボタン 活性・不活性化によるクラス指定
	 * @return
	 */
	public String getdoHmma02489LinkClass() {

		if (this.getdoHmma02489Disabled()) {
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getdetailsrowStyleClass() {

		//チケット利用済み
		if (isUsedTicket()) {

			return "";
		} else {

			return (cancelCourseTicketsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
		}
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
	 * 施術時間の表示
	 *
	 * @return
	 */
	public int gettotalWorkingMinsDsp() {

		return GrDate.TimestampToMinute(totalWorkingMins);
	}

	/**
	 * 施術時間の表示
	 *
	 * @return
	 */
	public int getworkingMinsDsp() {

		return GrDate.TimestampToMinute(this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getWorkingMins());
	}

	/**
	 * チケットが利用済みか否か
	 * @return
	 */
	public boolean isUsedTicket() {

		if ("1".equals(this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getUsedKbn())) {
			return true;
		} else {
			return false;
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
	 * 購入レシート番号の有無
	 * @return
	 */
	public boolean isExistsReceiptNo() {

		if (receiptNo != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 解約・返品レシート番号の有無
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
	 * 解約・返品レジ担当者の有無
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
	 * 利用店舗名
	 * @return
	 */
	public boolean isExistsUsedOfficeNameDisp() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getUsedOfficeNameDisp() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用端末ID
	 * @return
	 */
	public boolean isExistsUsedTermId() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getUsedTermId() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用レシート番号
	 * @return
	 */
	public boolean isExistsUsedReceiptNo() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getUsedReceiptNo() != null) {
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
	 * 施術名称の有無
	 * @return
	 */
	public boolean isExistsCtdName() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getCtdName() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約日時の有無
	 * @return
	 */
	public boolean isExistsReservationStartTime() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getReservationStartTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 利用日の有無
	 * @return
	 */
	public boolean isExistsUsedDate() {

		if (this.cancelCourseTicketsDetailsItems.get(this.cancelCourseTicketsDetailsIndex).getUsedDate() != null) {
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
	 * 指定月
	 *
	 * @return
	 */
	public String gettargetMonth() {
		return String.format("%1$04d", year) + "/" + String.format("%1$02d", month);
	}
}

