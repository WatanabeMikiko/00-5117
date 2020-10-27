/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;





/**
 * メルマガ署名選択画面
 * @author ikemoto
 *
 */
public class Hmma00704Logic extends Hmma007Logic {

	/**
	 * メルマガ署名TBL DAO
	 */
	public MailSignatureDao mailMagazineSignatureDao;

	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<MailSignatureDto> selectSignature( final Integer companyCd ) {

		return this.mailMagazineSignatureDao.selectAllOnCompany( companyCd );
	}

	/**
	 * 署名削除
	 * @param
	 * @return
	 */
	public void deleteSignature( final Integer companyCd, Integer mmsNo) {

		MailSignatureDto dto = this.mailMagazineSignatureDao.selectById(companyCd, mmsNo);
		if (dto != null) {
    		this.mailMagazineSignatureDao.delete(dto);
		}
	}
}
