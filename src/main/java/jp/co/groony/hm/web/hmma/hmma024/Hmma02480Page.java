/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChargeTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 販売済チャージチケット登録
 * @author ikemoto
 *
 */
public class Hmma02480Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 選択したチケットの商品ID
	 */
	@PageScope
	@Required( messageId="Eapp1257", target="doInsert")
	public String ticketGoodsId;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * チケットID
	 */
	@PageScope
	@Length(maximum=100, target="doInsert")
	public String ticketsNoRemarks;

	/**
	 * チケット名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 顧客CD
	 */
	@PageScope
	@Required( messageId="Eapp1258", target="doInsert")
	public String kokyakuCd;

	/**
	 * 顧客
	 */
	@PageScope
	public String kyaName;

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
	 * 最新チャージ年月日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doInsert")
	@Required(target="doInsert")
	public Timestamp lastestChargeDate;

	/**
	 * 購入金額累計
	 */
	@PageScope
	@NumberConverter(pattern="#,###", target="doInsert")
	@NumberLength(integralMax=7, target="doInsert")
	@Required(target="doInsert")
	public Integer totalPurchasePrice;

	/**
	 * 購入時の利用可能金額累計
	 */
	@PageScope
	@NumberConverter(pattern="#,###", target="doInsert")
	@NumberLength(integralMax=7, target="doInsert")
	@Required(target="doInsert")
	public Integer totalAvailablePrice;

	/**
	 * 現在の利用可能金額
	 */
	@PageScope
	@NumberConverter(pattern="#,###", target="doInsert")
	@NumberLength(integralMax=7, target="doInsert")
	@Required(target="doInsert")
	public Integer totalUseablePrice;

	/**
	 * 利用可能日数
	 */
	@PageScope
	public Integer limitDays;

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;

	/**
	 * 購入店舗リスト
	 */
	@PageScope
	public List<FormListDto> officeCdItems;

	/**
	 * 購入店舗
	 */
	@SubapplicationScope
	@Required( messageId="Eapp1309", target="doInsert")
	public Integer officeCd;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> tantouIdItems;
	/**
	 * 担当者
	 */
	@SubapplicationScope
	public String tantouId;
	/**
	 * 担当者ラベル
	 */
	@PageScope
	public String tantouIdLabel;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd", target="doInsert")
	public Timestamp regDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02480Logic hmma02480Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";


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

    	//購入店舗リスト
    	officeCdItems = hmma02480Logic.getOfficeList(this.hansokuUserDto.getCompanyCd());

		//担当者リスト
    	tantouIdItems = hmma02480Logic.getTantouList(this.hansokuUserDto.getCompanyCd());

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
	 * 商品の選択後に実行
	 * @return
	 */
	public Class<?> doSelectGoods() {

		if (GrStr.isBlank(ticketGoodsId)) {

			return null;
		}

		//商品の取得
		GoodsDto goodsDto = hmma02480Logic.getGoodsIdDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

		//チャージチケットの取得
		ChargeTicketsDto chargeTicketsDto = hmma02480Logic.getChargeTicketsDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

    	//チケット名
    	goodsName = goodsDto.getGdsGoodsName();

    	//商品グループ
    	goodsGroup = goodsDto.getGdsGoodsGroup();

    	//利用可能日数
    	limitDays = chargeTicketsDto.getLimitDays();

		return null;
	}

	/**
	 * 登録
	 * @return
	 */
	public Class<?> doInsert() {

    	//現在の利用可能金額が購入時の利用可能金額累計を超えている
    	if (totalUseablePrice > totalAvailablePrice) {
			throw new SRuntimeException("Eapp1260");
    	}

		//チケットIDの重複チェック
    	hmma02480Logic.checkTicketId(getHansokuUserDto().getCompanyCd(), ticketsNoRemarks);

    	// 販売済チャージチケット番号を取得
    	Integer salesChargeTicketsNo = hmma02480Logic.getSalesChargeTicketsNo();

		//チャージチケットの登録
    	hmma02480Logic.insertSalesChargeTickets(this, salesChargeTicketsNo);

		//チャージチケット履歴の登録
    	hmma02480Logic.insertSalesChargeTicketsHistory(this, salesChargeTicketsNo);

		return Hmma02477Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doBack() {

		return Hmma02477Page.class;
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
	 * チケットの選択有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsId() {

		if (GrStr.isBlank(ticketGoodsId)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客の選択有無
	 *
	 * @return
	 */
	public boolean isExistsKokyaku() {

		if (GrStr.isBlank(kaiinNo)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客名の表示
	 * @return
	 */
	public String getkokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:block;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 顧客が無い場合の表示
	 * @return
	 */
	public String getnoKokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:none;";
		} else {
			return "display:block;";
		}
	}

	/**
	 * 無期限
	 *
	 * @return
	 */
	public boolean isNoLimit() {

		if (limitDays != null && limitDays == 0) {
			return true;
		} else {
			return false;
		}
	}
}

