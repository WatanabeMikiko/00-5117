/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * 配信メルマガ作成画面
 * @author T.Anzawa
 *
 */
public class Hmma00501Logic extends Hmma005Logic {

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * メルマガ署名(DI対象)
	 */
	public MailSignatureDao mailSignatureDao;

	/**
	 * メルマガ署名の一覧を返す
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMgSignatureDtoList(Integer companyCd) {

		List<MailSignatureDto> list = this.mailSignatureDao.selectAllOnCompany( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();

       	for(MailSignatureDto dto : (List<MailSignatureDto>) list) {
       		retList.add(new FormListDto(dto.getSigName(), dto.getSigNo().toString()));
       	}

       	return retList;
	}

	/**
	 * メルマガ署名の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public MailSignatureDto getMgSignatureDto(Integer companyCd, Integer mmsNo) {

		return mailSignatureDao.selectById(companyCd, mmsNo);
	}
}
