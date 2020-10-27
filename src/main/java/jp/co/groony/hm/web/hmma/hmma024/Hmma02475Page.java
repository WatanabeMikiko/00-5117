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
 * 販売済コースチケット詳細
 * @author ikemoto
 *
 */
public class Hmma02475Page extends Hmma024Page{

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
	 * 販売済コースチケット明細
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsItems;
	@PageScope
	public int salesCourseTicketsDetailsIndex;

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
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 利用日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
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
	 * 販売済コースチケット番号（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer salesCourseTicketsNo4Param;

	/**
	 * 担当者名（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramTantoName;

	/**
	 * 契約日（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Timestamp paramRegDate;

	/**
	 * 商品コード（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String paramGoodsId;

	/**
	 * 検索条件（会員番号）
	 */
	@SubapplicationScope
	public String schKaiinNo02474;

	/**
	 * 検索条件（顧客名）
	 */
	@SubapplicationScope
	public String schKyaName02474;

	/**
	 * 検索条件（商品ID）
	 */
	@SubapplicationScope
	public String schGoodsId02474;

	/**
	 * 検索条件（チケット名）
	 */
	@SubapplicationScope
	public String schTicketsName02474;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd02474;

	/**
	 * 検索条件（担当者）
	 */
	@SubapplicationScope
	public String schSalesGoodsTantouName02474;

	/**
	 * 検索条件（有効期限年）
	 */
	@SubapplicationScope
	public Integer schLimitDateYear02474;

	/**
	 * 検索条件（有効期限月）
	 */
	@SubapplicationScope
	public Integer schLimitDateMonth02474;

	/**
	 * 検索条件（期限切・使用済）
	 */
	@SubapplicationScope
	public boolean schUsesLimitOverFlg02474;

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

	/**
	 * 検索条件（預かり残高 検索期間開始）
	 */
	@SubapplicationScope
	public Integer schUnUsedAvailablePriceSta02474;
	/**
	 * 検索条件（預かり残高 検索期間終了）
	 */
	@SubapplicationScope
	public Integer schUnUsedAvailablePriceEnd02474;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02475Logic hmma02475Logic;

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

		SalesCourseTicketsDto salesCourseTicketsDto = hmma02475Logic.getSalesCourseTicketsDto(getHansokuUserDto().getCompanyCd(),
				officeCd4Param, termId4Param, salesCourseTicketsNo4Param, year, month);

		// 支払金種（内訳）
		this.paymentDetailsItems = salesCourseTicketsDto.getPaymentDetailsItems();

    	//有効期限
    	limitDate = salesCourseTicketsDto.getLimitDate();
    	//購入店名
    	ofName = salesCourseTicketsDto.getOfName();
    	//担当者名
    	salesGoodsTantouName = this.paramTantoName;
    	//契約日
    	openDate = salesCourseTicketsDto.getOpenDate();
    	//商品コード
    	publicGoodsCd = this.paramGoodsId;
    	//チケットID
    	ticketsNoRemarks = salesCourseTicketsDto.getTicketsNoRemarks();
    	//チケット名
    	goodsName = salesCourseTicketsDto.getGoodsName();
    	//合計施術時間
    	totalWorkingMins = salesCourseTicketsDto.getTotalWorkingMins();
    	//合計金額
//    	totalAvailablePrice = salesCourseTicketsDto.getTotalAvailablePrice();
    	totalAvailablePrice = salesCourseTicketsDto.getSaleProceeds();
    	//顧客名
    	kyaName = salesCourseTicketsDto.getKyaName();
    	//会員番号
    	kaiinNo = salesCourseTicketsDto.getKaiinNo();
    	//公開会員番号
    	publicKaiinNo = this.kokyakuLogic.getPublicKaiinNo(this.hansokuUserDto.getCompanyCd(), kaiinNo);
    	//使用済
    	usedCnt = salesCourseTicketsDto.getUsedCnt();
    	//残
    	restCnt = salesCourseTicketsDto.getRestCnt();
    	//レシート番号
    	receiptNo = salesCourseTicketsDto.getReceiptNo();
    	//備考
    	remarks = salesCourseTicketsDto.getRemarks();

    	//明細
    	salesCourseTicketsDetailsItems = hmma02475Logic.getSalesCourseTicketsDetailsDtoList(getHansokuUserDto().getCompanyCd(),
				officeCd4Param, termId4Param, salesCourseTicketsNo4Param, year, month);

		//Hmma02476Pageで継承しているのでここで変更前の値を設定。Hmma02476Pageで使用する。
		for (SalesCourseTicketsDetailsDto sctdDto: salesCourseTicketsDetailsItems) {
			sctdDto.setUsedKbnBackup(sctdDto.getUsedKbn());
			sctdDto.setUsedDateBackup(sctdDto.getUsedDate());
		}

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
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesCourseTicketsNo4Param," +
			"schKaiinNo02474,schKyaName02474,schGoodsId02474,schTicketsName02474,schOfficeCd02474,schSalesGoodsTantouName02474,schLimitDateYear02474,schLimitDateMonth02474,schUsesLimitOverFlg02474" +
			",paramTantoName,paramRegDate,paramGoodsId,year,month,schUnUsedAvailablePriceSta02474,schUnUsedAvailablePriceEnd02474")
	public Class<?> doHmma02476() {

		return Hmma02476Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesCourseTicketsNo4Param," +
			"schKaiinNo02474,schKyaName02474,schGoodsId02474,schTicketsName02474,schOfficeCd02474,schSalesGoodsTantouName02474,schLimitDateYear02474,schLimitDateMonth02474,schUsesLimitOverFlg02474" +
			",paramTantoName,paramRegDate,paramGoodsId,year,month,schUnUsedAvailablePriceSta02474,schUnUsedAvailablePriceEnd02474")
	public Class doBack() {

		return Hmma02474Page.class;
	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoHmma02476Disabled() {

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
	public String getdoHmma02476LinkClass() {

		if (this.getdoHmma02476Disabled()) {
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

		return (salesCourseTicketsDetailsIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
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

		return GrDate.TimestampToMinute(this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getWorkingMins());
	}

	/**
	 * チケットが利用済みか否か
	 * @return
	 */
	public boolean isUsedTicket() {

		if ("1".equals(this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedKbn())) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedOfficeNameDisp() != null) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedTermId() != null) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedReceiptNo() != null) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getCtdName() != null) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getReservationStartTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約コードの有無
	 * @return
	 */
	public boolean isExistsReservationCd() {

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getReservationCd() != null) {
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

		if (this.salesCourseTicketsDetailsItems.get(this.salesCourseTicketsDetailsIndex).getUsedDate() != null) {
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

