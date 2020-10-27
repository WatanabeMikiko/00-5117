/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailProDivideDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProDivideDto;

/**
 * ジョイントメール振り分けルールに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailProDivideLogic {
	/**
	 * ジョイントメール振り分けルール共通DAO
	 */
	public MailProDivideDao mailProDivideDao;
	
	/**
	 * ジョイントメール振り分けルール一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpdList( final Integer companyCd, final Integer mpaNo ) {
	
		List<MailProDivideDto> mpdDtoList = 
			this.mailProDivideDao.selectByCompanyCdMpaNo( companyCd, mpaNo );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProDivideDto mpdDto : (List<MailProDivideDto>) mpdDtoList ) {
			
			 final FormListDto fldto = 
				 new FormListDto( mpdDto.getMpdName(), mpdDto.getMpdNo().toString() );
			 
			 formList.add(fldto);
		 }

	    return formList;
	}
}
