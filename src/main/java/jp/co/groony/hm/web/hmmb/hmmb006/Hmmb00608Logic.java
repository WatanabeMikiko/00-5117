/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;

import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgReaderByformDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * メルマガ管理－購読登録完了クーポン登録　ロジック
 * @author ikemoto
 *
 */
public class Hmmb00608Logic extends HmmbLogic {

	/**
	 * メルマガTBL DAO
	 */
	public MailMagazineDao mailMagazineDao;

	/**
	 * メルマガ配信TBL DAO
	 */
	public MgReaderByformDao mgReaderByformDao;

	/**
	 * 購読フォーム情報の取得
	 * @param  会社コード
	 * @param  メルマガNo
	 * @return メルマガTBLの登録件数
	 */
	public MailMagazineDto getFormInfo(final Integer companyCd, final Integer mgNo)
	throws SRuntimeException{
		return this.mailMagazineDao.selectById(companyCd, mgNo);
	}

	/**
	 * クーポンシリアルNoのチェック
	 * @param  会社コード
	 * @param  メルマガNo
	 * @param  シリアルNo
	 * @return 存在すればtrue
	 */
	public boolean couponSerialCheck(Integer companyCd, Integer mgNo, Integer kokyakuNo, String mgrbCouponSerialNo)
	throws SRuntimeException{

		MgReaderByformDto mgrDto = mgReaderByformDao.selectById(companyCd, mgNo, kokyakuNo);

		//シリアルNoがない
		if (mgrDto == null || GrStr.isBlank(mgrDto.getMgrbCouponSerialNo())) {
			return false;
		}

		//シリアルが一致する
		if (mgrDto.getMgrbCouponSerialNo().equals(mgrbCouponSerialNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * クーポンシリアルNoのクリア
	 * @param  会社コード
	 * @param  メルマガNo
	 * @param  シリアルNo
	 * @return 存在すればtrue
	 */
	public void crearCouponSerialNo(Integer companyCd, Integer mgNo, Integer kokyakuNo)
	throws SRuntimeException{

		mgReaderByformDao.updateCrearCouponSerialNo(companyCd, mgNo, kokyakuNo);
	}
}
