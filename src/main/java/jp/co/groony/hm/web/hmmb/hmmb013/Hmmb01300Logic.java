/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb013;

import jp.co.groony.hm.dao.ReplyEnqueteDao;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * アンケート管理－回答クーポン発行　ロジック
 * @author matuda
 *
 */
public class Hmmb01300Logic extends HmmbLogic {

	/**
	 * アンケート回答TBL DAO
	 */
	public ReplyEnqueteDao replyEnqueteDao;


	/**
	 * クーポンシリアルNoのチェック
	 * @param アンケートNo
	 * @param  シリアルNo
	 * @return 存在すればtrue
	 */
	public boolean couponSerialCheck( Integer companyCd, Integer enqNo,String enqCouponSerialNo )
	throws SRuntimeException{

		ReplyEnqueteDto reEnqDto = this.replyEnqueteDao.selectByEnqCouponSerialNo( companyCd, enqNo, enqCouponSerialNo );

		//シリアルNoがない
		if (reEnqDto == null || GrStr.isBlank(reEnqDto.getEnqCouponSerialNo())) {
			return false;
		}

		//シリアルが一致する
		if (reEnqDto.getEnqCouponSerialNo().equals(enqCouponSerialNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * クーポンシリアルNoのクリア
	 * @param  メルマガNo
	 * @param  シリアルNo
	 * @return 存在すればtrue
	 */
	public void crearCouponSerialNo( Integer companyCd, Integer replyNo )
	throws SRuntimeException{

		replyEnqueteDao.updateCrearCouponSerialNo( companyCd, replyNo );
	}
}
