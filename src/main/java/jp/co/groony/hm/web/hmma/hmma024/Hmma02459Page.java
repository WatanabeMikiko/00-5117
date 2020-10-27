/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 解約済チャージチケット更新
 * @author m.utaka
 *
 */
public class Hmma02459Page extends Hmma02488Page{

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
	public transient Hmma02459Logic hmma02459Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 保存
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelChargeTicketsNo4Param," +
			"schKyaName02486,schKaiinNo02486,schGoodsId02486,schTicketsName02486,schOfficeCd02486,schSalesGoodsTantouName02486" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class<?> doUpdate() {

		//解約済みコースチケットの更新
		hmma02459Logic.updateSalesChargeTickets(this);


		return Hmma02486Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelChargeTicketsNo4Param," +
			"schKyaName02486,schKaiinNo02486,schGoodsId02486,schTicketsName02486,schOfficeCd02486,schSalesGoodsTantouName02486" +
			",paramTantoName,paramMinChargeDate,paramGoodsId")
	public Class doBack() {

		return Hmma02488Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}

