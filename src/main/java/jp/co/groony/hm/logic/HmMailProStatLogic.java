/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProStatDto;

/**
 * ジョイントメール状況に関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailProStatLogic {
	/**
	 * ジョイントメール状況共通DAO
	 */
	public MailProStatDao mailProStatDao;
	
	/**
	 * ジョイントメール状況一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpsList( final Integer companyCd, final Integer mpaNo, final String mpsName ) {
	
		List<MailProStatDto> mpsDtoList = 
			this.mailProStatDao.selectByCompanyCdMpaNo( companyCd, mpaNo, mpsName );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProStatDto mpsDto : (List<MailProStatDto>) mpsDtoList ) {
			
			 final FormListDto fldto = 
				 new FormListDto( mpsDto.getMpsName(), mpsDto.getMpsNo().toString() );
			 
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * 主キーで検索
	 * @param companyCd
	 * @param mpaNo
	 * @param mpsNo
	 * @return
	 */
	public MailProStatDto getMpsInfo( final Integer companyCd, final Integer mpaNo, final Integer mpsNo ) {
		
		MailProStatDto mpsDto = 
			this.mailProStatDao.selectById( companyCd, mpaNo, mpsNo );
		
		return mpsDto;
	}
	
	/**
	 * 状況名称で状況番号を取得
	 * @return
	 */
	public Integer getMpsNoByMpsName( final Integer companyCd, final Integer mpaNo, final String mpsName ) {
		
		return this.mailProStatDao.selectByMpsName(  companyCd, mpaNo, mpsName );
	}
}
