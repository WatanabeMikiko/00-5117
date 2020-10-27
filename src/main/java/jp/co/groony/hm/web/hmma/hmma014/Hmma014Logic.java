/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma014;


import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ユーザ要望機能　スーパークラス
 * @author kakuta
 *
 */
public class Hmma014Logic extends HmmaLogic {

	/**
	 * テンポラリフォルダを削除する
	 * @throws IOException 
	 */
	public void delUsrreqDir(final HansokuUserDto huDto) throws IOException{
	
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.USRREQ_FOLDER_NAME + File.separator +
			HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		
		GrFile.del(smgtmpDir);	
	}
	
	/**
	 * 添付画像テンポラリフォルダに画像をアップロードする
	 * ※添付画像テンポラリフォルダは再作成されます。
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2UsrreqDir(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{
		
		
		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.USRREQ_FOLDER_NAME + File.separator +
			HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
	}	
}
