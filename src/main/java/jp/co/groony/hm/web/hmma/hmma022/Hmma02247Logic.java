/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * 署名選択画面
 * @author kakuta
 *
 */
public class Hmma02247Logic extends Hmma022Logic {

	/**
	 * 共通メール署名 DAO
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
