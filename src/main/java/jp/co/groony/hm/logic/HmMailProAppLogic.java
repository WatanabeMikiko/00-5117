/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProAppDto;

/**
 * ジョイントメールアプリに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailProAppLogic {
	/**
	 * ジョイントメールアプリ共通DAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * ジョイントメールアプリ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpaList( final Integer companyCd ) {
	
		List<MailProAppDto> mpaDtoList = this.mailProAppDao.selectByCompany( companyCd, false );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProAppDto mpaDto : (List<MailProAppDto>) mpaDtoList ) {
			
			 final FormListDto fldto = new FormListDto(mpaDto.getMpaName(), mpaDto.getMpaNo().toString());
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * ジョイントメールアプリ一覧取得処理
	 * FormListDto
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpaFormList( final Integer companyCd, final String haUserId ) {
	
		List<MailProAppDto> mpaDtoList = null;
		if( null == haUserId ) {
			mpaDtoList = this.mailProAppDao.selectByCompany( companyCd, false );
		} else {	
			mpaDtoList = this.mailProAppDao.selectByUserAuth( companyCd, haUserId, null, null );
		}
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProAppDto mpaDto : (List<MailProAppDto>) mpaDtoList ) {
			
			 final FormListDto fldto = new FormListDto(mpaDto.getMpaName() + " ［" + mpaDto.getMpaMailAddress() + "］", mpaDto.getMpaNo().toString());
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * ジョイントメールアプリ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<MailProAppDto> getMpaList( final Integer companyCd, final String haUserId, Integer targetLimitFrom, Integer targetLimitTo ) {
	
		if( null == haUserId ) {
			return this.mailProAppDao.selectByCompany( companyCd, false );
		} else {	
			return this.mailProAppDao.selectByUserAuth( companyCd, haUserId, targetLimitFrom, targetLimitTo );
		}
	}
}
