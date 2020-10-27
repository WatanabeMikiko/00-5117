/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrFile;



/**
 * android POS 同期処理（レシートロゴダウンロード） ページクラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08002Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * ロゴファイル更新日時取得
	 */
	public long getLastModifyTime( final Integer companyCd, final Integer officeCd ) throws Exception {
		
		PosSystemManageDto posSystemManageDto = new PosSystemManageDto();
		
		posSystemManageDto = this.posSystemManageDao.selectByCoOfId( companyCd, officeCd );
		
		// ロゴファイルパス取得
		String filePath = this.getFilePath( companyCd, officeCd, posSystemManageDto.getPsmReceiptImage() );
		
		//画像の存在チェック
		if( GrFile.isExistFile( filePath ) == false ){
			return 0;
		}
		
		File file = new File( filePath );
		return file.lastModified();
	}
	
	/**
	 * ロゴファイルパス取得
	 */
	public String getReceiptImagePath( final Integer companyCd, final Integer officeCd ) throws Exception {
		
		PosSystemManageDto posSystemManageDto = new PosSystemManageDto();
		
		posSystemManageDto = this.posSystemManageDao.selectByCoOfId( companyCd, officeCd );
		
		// ロゴファイルパス取得
		String filePath = this.getFilePath( companyCd, officeCd, posSystemManageDto.getPsmReceiptImage() );
		
		//画像の存在チェック
		if( GrFile.isExistFile( filePath ) == false ){
			return "";
		}
		
		// ダウンロードパスを設定
		String imageUrlPath = 
			HmConst.COMPANY_FOLDER_NAME + 
			"/" +
			companyCd + 
			"/" +
			HmConst.OFFICE_FOLDER_NAME + 
			"/" +
			officeCd + 
			"/" +
			HmConst.POS_FOLDER_NAME + 
			"/" +
			HmConst.POS_RECEIPT_FOLDER_NAME +
			"/" +
			HmConst.MODEL_KBN_ANDROID +
			"/" +
			posSystemManageDto.getPsmReceiptImage();
		
		return imageUrlPath;
	}
	
	/**
	 * ロゴファイルパス取得
	 * @param companyCd
	 * @param officeCd
	 * @param fileName
	 * @return
	 * @throws IOException
	 */
	private String getFilePath( final Integer companyCd, final Integer officeCd, final String fileName ) throws IOException {
		
		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME + 
				File.separator +
				officeCd + 
				File.separator +
				HmConst.POS_FOLDER_NAME + 
				File.separator +
				HmConst.POS_RECEIPT_FOLDER_NAME +
				File.separator +
				HmConst.MODEL_KBN_ANDROID +
				File.separator +
				fileName;
	}
}
