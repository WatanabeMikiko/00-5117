/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.MailSignatureDto;





/**
 * アンケート署名選択画面
 * @author ootsubo
 *
 */
public class Hmma01371Logic extends Hmma013Logic {

	/**
	 * アンケート署名テーブルDAO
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
}
