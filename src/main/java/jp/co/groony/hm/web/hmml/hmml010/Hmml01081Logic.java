package jp.co.groony.hm.web.hmml.hmml010;

import java.util.List;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;


/**
 * PC用会員ページ － チャージ・プリペイド・金券残高 Logicクラス
 *
 * @author ootsubo
 *
 */
public class Hmml01081Logic extends Hmml010Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販売済みチャージチケット DAO
	 */
	public transient SalesChargeTicketsDao salesChargeTicketsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * チャージチケット情報取得
	 */
	public List<SalesChargeTicketsDto> getSalesChargeTicketsList( final Integer companyCd, final String kaiinNo, final String sortType) {

		// 残高のある販売済みチャージチケット 取得
		return this.salesChargeTicketsDao.selectAvailableByKaiinNo( companyCd, kaiinNo, sortType);
	}

}
