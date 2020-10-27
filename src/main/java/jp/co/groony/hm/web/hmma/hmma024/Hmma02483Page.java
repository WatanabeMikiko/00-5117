/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 販売済チャージチケット更新
 * @author ikemoto
 *
 */
public class Hmma02483Page extends Hmma02482Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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
	public transient Hmma02483Logic hmma02483Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 保存
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesChargeTicketsNo4Param," +
			"schKyaName02477,schKaiinNo02477,schGoodsId02477,schTicketsName02477,schOfficeCd02477,schSalesGoodsTantouName02477,schLimitDateYear02477,schLimitDateMonth02477,schUsesLimitOverFlg02477" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class<?> doUpdate() {

		//チケットIDの重複チェック
		hmma02483Logic.checkTicketId(getHansokuUserDto().getCompanyCd(), officeCd4Param, termId4Param, salesChargeTicketsNo4Param, ticketsNoRemarks);

		//販売済みコースチケットの更新
		hmma02483Logic.updateSalesChargeTickets(this);


		return Hmma02477Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesChargeTicketsNo4Param," +
			"schKyaName02477,schKaiinNo02477,schGoodsId02477,schTicketsName02477,schOfficeCd02477,schSalesGoodsTantouName02477,schLimitDateYear02477,schLimitDateMonth02477,schUsesLimitOverFlg02477" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class doBack() {

		return Hmma02482Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

}

