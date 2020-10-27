/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SendMailSignatureDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;

/**
 * メール署名に関する共通ロジック
 * @author ootsubo
 *
 */
public class HmSendMailSignatureLogic {
	/**
	 * 署名テーブル共通DAO
	 */
	public SendMailSignatureDao sendMailSignatureDao;
	
	/**
	 * 署名一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getSmsList( final Integer companyCd ) {
	
		List<SendMailSignatureDto> smsDtoList = this.sendMailSignatureDao.selectAllOnCompany( companyCd );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( SendMailSignatureDto smsDto : (List<SendMailSignatureDto>) smsDtoList ) {
			
			 final FormListDto fldto = new FormListDto(smsDto.getSmsName(), smsDto.getSmsNo().toString());
			 formList.add(fldto);
		 }

	    return formList;
	}
}
