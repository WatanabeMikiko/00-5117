/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;


/**
 * アフターフォロー分析
 * 本文作成方法の入力
 * 
 * @author kakuta
 */
public class Hmma02236Logic extends Hmma022Logic {

	/**
	 *  共通メール署名DAO
	 */
	public MailSignatureDao mailSignatureDao;

	/**
	 * 署名の一覧を返す
	 *
	 * @param companyCd	会社コード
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
	 * 署名の取得
	 *
	 * @param companyCd	会社コード
	 * @return
	 */
	public MailSignatureDto getMgSignatureDto(Integer companyCd, Integer mmsNo) {

		return mailSignatureDao.selectById(companyCd, mmsNo);
	}
}
