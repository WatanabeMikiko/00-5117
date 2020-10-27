/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmHirePurchaseImportDataLogic;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 売掛金インポート（項目の関連付け）ロジック
 *
 * @author k.watabe
 *
 */
public class Hmma017C3Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/
	/**
	 * 売掛金インポート情報共通ロジック
	 */
	public transient HmHirePurchaseImportDataLogic hmHirePurchaseImportDataLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * インポートデータテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @param uploadedFile
	 * @param companyCd
	 * @param loginUserId
	 * @return アップロード先パス
	 * @throws IOException
	 */
	public String uploadSaleImpTmp(final UploadedFile uploadedFile, final Integer companyCd, final String loginUserId) throws IOException {

		// インポートデータファイルテンポラリフォルダ
		String hirePurchaseImpTmpDir =
			hmHirePurchaseImportDataLogic.getUploadHirePurchaseImpTmpDir(companyCd, loginUserId);
		GrFile.del( hirePurchaseImpTmpDir );
		GrFile.makeDirectory( hirePurchaseImpTmpDir );

		// アップロード先パス（書き込み先）
		String wFilePath = hirePurchaseImpTmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		return wFilePath;

	}

	/**
	 * アップロードCSVの最初の一行目をリストに入れて返す
	 * @param filePath
	 * @param encode
	 * @return CSVデータリスト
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
    				buf = buf.replaceAll("'", "’");
    				buf = buf.replaceAll("\"", "”");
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
	 * @param filePath
	 * @param encode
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