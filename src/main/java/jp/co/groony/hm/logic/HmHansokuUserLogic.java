/**
 * 
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

/**
 * 販促ユーザに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmHansokuUserLogic {
	/**
	 * 販促ユーザ共通DAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	public HaUserDataTransitionDao haUserDataTransitionDao;
	
	/**
	 * 販促ユーザ一覧取得処理
	 * @author ootsubo
	 * @return
	 */
	public List<FormListDto> getTaEigyouList( final Integer companyCd, final String roleKbn ) {
	
		List<HansokuUserDto> haUserList = 
			this.hansokuUserDao.selectByCompanyCd( companyCd, roleKbn );
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		
		 for( HansokuUserDto haUserDto : haUserList ) {
			
			 final FormListDto fldto = new FormListDto( haUserDto.getHaUserName(), haUserDto.getHaUserId() );
			 formList.add(fldto);
		 }

	    return formList;
	}
	
	/**
	 * 販促ユーザデータ移行管理情報取得
	 * @throws IOException 
	 */
	public HaUserDataTransitionDto selectHaUSerDataTransition( final Integer companyCd ) throws IOException {
		
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.haUserDataTransitionDao.selectById( companyCd );
		
		if( null == haUserDataTransitionDto ) {
			haUserDataTransitionDto = new HaUserDataTransitionDto();
		}
		
		// インポート・エクスポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true, 1000);
		haUserDataTransitionDto.setHaImportResult( impRet );
		String expRet = GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true, 1000);
		haUserDataTransitionDto.setHaExportResult( expRet );
	
		// エクスポートファイル有無の設定
		haUserDataTransitionDto.setHaExportExist(this.isExistHaUserExportFile(companyCd));
		
		return haUserDataTransitionDto;
	}
	
	/**
	 * 販促ユーザ情報エクスポートファイルの有無
	 * @throws IOException 
	 */
	public boolean isExistHaUserExportFile( final Integer companyCd ) throws IOException {
		
		return GrFile.isExistFile( this.getExportFilePath(companyCd) );
		
	}

	/**
	 * 販促ユーザ情報エクスポートファイルパスの取得
	 * @throws IOException 
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_FNAME;

		return ret;
	}
	
	/**
	 * 販促ユーザ情報エクスポート処理結果ファイルパスの取得
	 * @throws IOException 
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_RESULT_FNAME;

		return ret;
	}
	
	/**
	 * 販促ユーザ情報インポートファイルパスの取得
	 * @throws IOException 
	 */
	public String getImportFilePath(final Integer companyCd, final String haUserId, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			haUserId + 
			File.separator +
			HmConst.HA_USER_IMPORT_DATA_TEMP_FOLDER_NAME + 
			File.separator +
			fileName;

		return ret;
	}

	/**
	 * 販促ユーザ情報インポート処理結果ファイルパスの取得
	 * @throws IOException 
	 */
	public String getImportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_IMPORT_FOLDER_NAME;
		
		GrFile.makeDirectory( ret );

		return ret + File.separator + HmConst.HAUSER_IMPORT_RESULT_FNAME;
	}
	
	/**
	 * 主キーで検索
	 * @param companyCd
	 * @return
	 */
	public HansokuUserDto getByPkey( final Integer companyCd, final String haUserId ) {
		
		HansokuUserDto hansokuUserDto = 
			this.hansokuUserDao.selectById( companyCd, haUserId );
		
		return hansokuUserDto;
	}
}
