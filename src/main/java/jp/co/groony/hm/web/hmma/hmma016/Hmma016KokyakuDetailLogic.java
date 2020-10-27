/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import jp.co.groony.hm.dto.KokyakuDto;



/**
 * 顧客詳細
 * @author ootsubo
 *
 */
public class Hmma016KokyakuDetailLogic extends Hmma016Logic {

	/**
	 * 顧客情報取得
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto selectKoyakuInfo( final Integer companyCd, final Integer kokyakuCd ) {

		return this.kokyakuDao.selectByIdDsp( companyCd, kokyakuCd );
	}
}
