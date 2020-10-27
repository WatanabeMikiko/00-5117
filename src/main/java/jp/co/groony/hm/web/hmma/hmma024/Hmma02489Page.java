/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 解約済コースチケット更新
 * @author m.utaka
 *
 */
public class Hmma02489Page extends Hmma02487Page{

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
	public transient Hmma02489Logic hmma02489Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 保存
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,cancelCourseTicketsNo4Param," +
			"schKaiinNo02485,schKyaName02485,schGoodsId02485,schTicketsName02485,schOfficeCd02485,schSalesGoodsTantouName02485,schLimitDateYear02485,schLimitDateMonth02485,schUsesLimitOverFlg02485" +
			",paramTantoName,paramMinChargeDate,paramGoodsId,year,month")
	public Class<?> doUpdate() {

		//販売済みコースチケットの更新
		hmma02489Logic.updateSalesCourseTickets(this);

		return Hmma02487Page.class;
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

		return Hmma02487Page.class;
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
	 * チケット利用の画像
	 * @return
	 */
	public boolean isTickestUsed() {

		//チケット利用済み
		if (isUsedTicket()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 行単位の識別子
	 *
	 * @return
	 */
	public String getdetailsrowName() {

		return "detailsrow:" + cancelCourseTicketsDetailsIndex;

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}

