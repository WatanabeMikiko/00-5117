/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.text.ParseException;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;

/**
 * 販売済コースチケット更新
 * @author ikemoto
 *
 */
public class Hmma02476Page extends Hmma02475Page{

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
	public transient Hmma02476Logic hmma02476Logic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 保存
	 * @return
	 * @throws ParseException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeCd4Param,termId4Param,salesCourseTicketsNo4Param," +
			"schKaiinNo02474,schKyaName02474,schGoodsId02474,schTicketsName02474,schOfficeCd02474,schSalesGoodsTantouName02474,schLimitDateYear02474,schLimitDateMonth02474,schUsesLimitOverFlg02474" +
			",paramTantoName,paramRegDate,paramGoodsId,year,month,schUnUsedAvailablePriceSta02474,schUnUsedAvailablePriceEnd02474")
	public Class<?> doUpdate() throws ParseException {

		//使用済みチケットの使用日が未入力
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.salesCourseTicketsDetailsItems) {
			if ("1".equals(salesCourseTicketsDetailsDto.getUsedKbn()) && salesCourseTicketsDetailsDto.getUsedDate() == null) {
				throw new SRuntimeException("Wapp1320");
			}
		}

		//チケットIDの重複チェック
		hmma02476Logic.checkTicketId(getHansokuUserDto().getCompanyCd(), this.officeCd4Param, termId4Param, salesCourseTicketsNo4Param, ticketsNoRemarks);

		//販売済みコースチケットの更新
		hmma02476Logic.updateSalesCourseTickets(this);

		return Hmma02475Page.class;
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

		return Hmma02475Page.class;
	}

	/**
	 * チケット利用のオンクリックイベント
	 * @return
	 */
	public String getusedKbnLnkOnclick() {

		return 	"changeUsedKbn(" + this.salesCourseTicketsDetailsIndex + ")";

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

		return "detailsrow:" + salesCourseTicketsDetailsIndex;

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/

}

