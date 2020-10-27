/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesTicketsImportDataTransitionDao;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

import org.seasar.framework.util.StringUtil;


/**
 * 販売済みチャージチケットインポート ロジック
 *
 * @author ikemoto
 *
 */
public class Hmma024C10Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数 									*/
/*----------------------------------------------*/

	/**
	 * データ移行管理DAO
	 */
	public transient SalesTicketsImportDataTransitionDao salesTicketsImportDataTransitionDao;


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * インポート情報移行管理情報取得
	 * @param companyCd
	 * @throws IOException
	 */
	public SalesTicketsImportDataTransitionDto selectSalesTicketsImportDataTransition(final Integer companyCd) throws IOException {

		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto = this.salesTicketsImportDataTransitionDao.selectById(companyCd, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		if(null == salesTicketsImportDataTransitionDto) salesTicketsImportDataTransitionDto = new SalesTicketsImportDataTransitionDto();

		// インポート処理結果ファイルの内容を設定
		String impRet = GrFile.readTextFile(this.getImportResultFilePath(companyCd, HmConst.RESULT_TXT_PATH), "UTF-8", true, 1000);
		salesTicketsImportDataTransitionDto.setTdtImportResult(impRet);

		return salesTicketsImportDataTransitionDto;
	}

	/**
	 * インポート処理結果ファイルパスの取得
	 * @param companyCd
	 * @param fileName
	 * @throws IOException
	 */
	private String getImportResultFilePath(final Integer companyCd, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SALES_CHARGE_TICKETS_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME;
		if (StringUtil.isNotEmpty(fileName)) ret += File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}
}