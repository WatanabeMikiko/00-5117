/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 販促ユーザデータインポート ロジック
 * 
 * @author ikemoto
 * 
 */
public class Hmma00119Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;
				
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * インポートデータテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public String uploadUsrImpTmp( final UploadedFile uploadedFile, final Integer companyCd, final String loginUserId )
	throws IOException {
		
		// インポートデータファイルテンポラリフォルダ
		String usrImpTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			loginUserId + 
			File.separator +
			HmConst.HA_USER_IMPORT_DATA_TEMP_FOLDER_NAME;
		GrFile.del( usrImpTmpDir );
		GrFile.makeDirectory( usrImpTmpDir );

		// アップロード先パス（書き込み先）
		String wFilePath = usrImpTmpDir + File.separator + GrFile.getFileName( uploadedFile.getName() );
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		
		return wFilePath;
		
	}
	
	/**
	 * アップロードCSVの最初の一行目をリストに入れて返す
	 * @param filePath
	 * @param encode
	 * @return
	 * @throws IOException
	 */
	public List<FormListDto> getCsvData(final String filePath, final String encode) throws IOException {
		
		List<FormListDto> list = new ArrayList<FormListDto>();
		
		HanyouMastDto hDto = hanyouMastDao.selectById(HmConst.HCD_KOKYKU_IMPORT_ENCODE, encode);
		CSVReader csvReader = null;
		try {
    		csvReader = getCsvLine(filePath, hDto.getItemName());
    		String[] csvLines = csvReader.readNext();
    		
    		// インポートCSVファイルの行数を取得
    		if (csvLines != null) {
    			for (int i = 0; i < csvLines.length; i++) {
    				
    				String buf = csvLines[i];
    				if (buf == null) {
    					buf = "";
    				}
    				FormListDto fDto = new FormListDto(buf, new Integer(i+1).toString());
    				list.add(fDto);
    			}
    		}
		} finally {
			csvReader.close();
		}
		
		return list;
	}
	
	/**
	 * CSVReader作成
	 * @param 
	 * @throws IOException 
	 */
	private CSVReader getCsvLine(final String filePath, final String encode) throws IOException{

		CSVReader csvReader =
			new CSVReader(
					new InputStreamReader(
							new FileInputStream(filePath), encode ) );
		
		return csvReader;
	}

}
