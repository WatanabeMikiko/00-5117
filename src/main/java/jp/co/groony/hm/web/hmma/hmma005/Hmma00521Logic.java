/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * メルマガ署名選択画面
 * @author ikemoto
 *
 */
public class Hmma00521Logic extends Hmma005Logic {

	/**
	 * メルマガ署名TBL DAO
	 */
	public MailSignatureDao mailSignatureDao;

	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<MailSignatureDto> selectSignature( final Integer companyCd ) {

		return this.mailSignatureDao.selectAllOnCompany( companyCd );
	}

	/**
	 * 署名削除
	 * @param
	 * @return
	 */
	public void deleteSignature( final Integer companyCd, Integer mmsNo) {

		MailSignatureDto dto = this.mailSignatureDao.selectById(companyCd, mmsNo);
		if (dto != null) {
    		this.mailSignatureDao.delete(dto);
		}
	}
}
