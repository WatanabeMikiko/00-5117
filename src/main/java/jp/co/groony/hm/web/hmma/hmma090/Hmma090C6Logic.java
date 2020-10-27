/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

import au.com.bytecode.opencsv.CSVReader;

/**
 * シフトパターンインポート（項目の関連付け）
 *
 * @author ube
 *
 */
public class Hmma090C6Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * インポートデータテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public String uploadGoodsImpTmp( final UploadedFile uploadedFile, final Integer companyCd, final String loginUserId )
	throws IOException {

		// インポートデータファイルテンポラリフォルダ
		String goodsImpTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SHIFT_FOLDER_NAME +
			File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME;

		GrFile.del( goodsImpTmpDir );
		GrFile.makeDirectory( goodsImpTmpDir );

		// アップロード先パス（書き込み先）
		String wFilePath = goodsImpTmpDir + File.separator + GrFile.getFileName( uploadedFile.getName() );
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		return wFilePath;

	}

	/**
	 * アップロードCSVの２行目以降のカラム１をリストに入れて返す
	 * @param filePath
	 * @param encode
	 * @return
	 * @throws IOException
	 */
	public List<FormListDto> getCsvData(final String filePath, final String encode) throws IOException {

		List<FormListDto> list = new ArrayList<FormListDto>();

		HanyouMastDto hDto = hanyouMastDao.selectById(HmConst.HCD_GOODS_IMPORT_CHARSET, encode);
		CSVReader csvReader = null;
		try {
    		csvReader = getCsvLine(filePath, hDto.getItemName());
    		String[] csvLines = csvReader.readNext();

    		// インポートCSVファイルの行数を取得
    		Integer i = 0;
    		while ((csvLines = csvReader.readNext()) != null) {
    			String buf = csvLines[0];
    			if (buf == null) {
    				buf = "";
    			}
    			buf = buf.replaceAll("'", "’");
    			buf = buf.replaceAll("\"", "”");
    			FormListDto fDto = new FormListDto(buf, new Integer(i+1).toString());
    			list.add(fDto);
    			i++;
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
