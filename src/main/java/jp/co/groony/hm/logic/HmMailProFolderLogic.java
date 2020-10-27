/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;

/**
 * ジョイントメールフォルダに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmMailProFolderLogic {
	/**
	 * ジョイントメールフォルダ共通DAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * ジョイントメールフォルダ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpfList( final Integer companyCd, final Integer mpaNo, final Integer mpfNo ) {
	
		List<MailProFolderDto> mpfDtoList = 
			this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, mpfNo, true );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProFolderDto mpfDto : (List<MailProFolderDto>) mpfDtoList ) {
			
			 final FormListDto fldto = 
				 new FormListDto( mpfDto.getMpfName(), mpfDto.getMpfNo().toString() );
			 
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * ジョイントメールフォルダ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpfList( final Integer companyCd, final Integer mpaNo, final Integer mpfNo, final Integer mpfNo2 ) {
	
		List<MailProFolderDto> mpfDtoList = 
			this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, mpfNo, true );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProFolderDto mpfDto : (List<MailProFolderDto>) mpfDtoList ) {
			 
			 if( mpfNo2.intValue() == mpfDto.getMpfNo() ) {
				 continue;
			 }
			
			 final FormListDto fldto = 
				 new FormListDto( mpfDto.getMpfName(), mpfDto.getMpfNo().toString() );
			 
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * ジョイントメールフォルダ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getMpfList( final Integer companyCd, final Integer mpaNo, final String mpfName ) {
	
		List<MailProFolderDto> mpfDtoList = 
			this.mailProFolderDao.selectByNotMpfName( companyCd, mpaNo, mpfName, true );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( MailProFolderDto mpfDto : (List<MailProFolderDto>) mpfDtoList ) {
			
			 final FormListDto fldto = 
				 new FormListDto( mpfDto.getMpfName(), mpfDto.getMpfNo().toString() );
			 
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * 未送信フォルダ番号取得
	 * @return
	 */
	public Integer selectYetSendMpfNo( final Integer companyCd, final Integer mpaNo ) {
		
		return this.mailProFolderDao.selectByMpfName( companyCd, mpaNo, HmConst.MP_STD_FOLDER_YET_SEND );
	}
	
	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param mpaNo
	 * @param mpfNo
	 * @return
	 */
	public MailProFolderDto getMpfDto(  final Integer companyCd, final Integer mpaNo, final Integer mpfNo ) {
		return this.mailProFolderDao.selectById( companyCd, mpaNo, mpfNo );
	}
}
