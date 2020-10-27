/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * アンケート－通知メール配信（入力）
 * @author T.Anzawa
 *
 */
public class Hmma013CommonLogic extends Hmma013Logic {

	/**
	 * アンケートメール署名(DI対象)
	 */
	public MailSignatureDao mailSignatureDao;


	/**
	 * アンケートメール署名の一覧を返す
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
	 * アンケートメール署名の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public MailSignatureDto getMgSignatureDto(Integer companyCd, Integer sigNo) {

		return mailSignatureDao.selectById(companyCd, sigNo);
	}
}
