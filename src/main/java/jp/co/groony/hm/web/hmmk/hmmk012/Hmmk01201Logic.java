/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk012;

import java.util.List;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 *
 * PC用会員ページ － チャージ・プリペイド・金券残高 Logicクラス
 *
 * @author ootsubo
 *
 */
public class Hmmk01201Logic extends HmmkLogic {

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
	public List<SalesChargeTicketsDto> getSalesChargeTicketsList( final Integer companyCd, final String kaiinNo ) {

		// 残高のある販売済みチャージチケット 取得
		return this.salesChargeTicketsDao.selectAvailableByKaiinNo( companyCd, kaiinNo, null );
	}
}
