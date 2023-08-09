/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;
import jp.co.groony.util.GrFile;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10004Logic extends Hmms100Logic {

	// private static Logger logger = Logger.getLogger(Hmms10004Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public void appLogUpload(final String companyCd, final String officeCd, final String termId, final String dateStr,
			final String log) throws Exception {

		// 格納先ディレクトリパス
		String dirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.DIR_NAME_HPB_LOGS;

		// 格納先ディレクトリが存在しない場合 作成。
		GrFile.makeDirectory(dirPath);

		// ファイル名
		String fileName = "HPB-" + companyCd + "-" + officeCd + "-" + termId + "-" + dateStr + ".log";

		// 格納先ファイルパス
		String filePath = dirPath + File.separator + fileName;

		// ログ書き込み
		Writer fw = new OutputStreamWriter(new FileOutputStream(filePath, true), "utf-8");
		fw.write(log);
		fw.close();
	}

}
