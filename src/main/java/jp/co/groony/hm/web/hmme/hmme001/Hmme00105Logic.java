package jp.co.groony.hm.web.hmme.hmme001;

import jp.co.groony.hm.dto.EcSessionCartGoodsAmountDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrDate;

/**
 *  ECサイト － 商品カゴ ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00105Logic extends HmmeLogic {

	/**
	 * 購入商品をDBから削除（商品単位）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param amount
	 * @param sessionId
	 */
	public void delGooodsFromSessionDBCart(Integer companyCd, Integer officeCd, String goodsId, Integer amount, String sessionId) {

		EcSessionCartGoodsAmountDto ecSessionCartGoodsAmountDto = ecSessionCartGoodsAmountDao.selectByKey(companyCd, officeCd, goodsId, sessionId);

		if (ecSessionCartGoodsAmountDto != null && ecSessionCartGoodsAmountDto.getEcgaAmount() != null && ecSessionCartGoodsAmountDto.getEcgaAmount() > 0) {

        	ecSessionCartGoodsAmountDto.setEcgaAmount(ecSessionCartGoodsAmountDto.getEcgaAmount() - amount);
        	if (ecSessionCartGoodsAmountDto.getEcgaAmount() < 0) {
        		ecSessionCartGoodsAmountDto.setEcgaAmount(0);
        	}

        	if (ecSessionCartGoodsAmountDto.getEcgaAmount() == 0) {
            	ecSessionCartGoodsAmountDao.delete(ecSessionCartGoodsAmountDto);
        	} else {
            	ecSessionCartGoodsAmountDto.setRegDate(GrDate.getSysTimestamp());
            	ecSessionCartGoodsAmountDao.update(ecSessionCartGoodsAmountDto);
        	}
		}
	}

}
