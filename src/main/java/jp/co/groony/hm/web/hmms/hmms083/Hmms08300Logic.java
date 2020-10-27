package jp.co.groony.hm.web.hmms.hmms083;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.FileUtil;

/**
 * 電子カルテ 同期処理 （SQLiteダウンロード） ページクラス
 */
public class Hmms08300Logic extends Hmms083Logic {

	/**
	 * 対象のSQLiteファイルをZIPに圧縮する
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @return ZIP圧縮したファイルパス
	 * @throws IOException
	 */
	public String zipSqlite(final Integer companyCd, final Integer officeCd, final Long serial) throws IOException {

		// 会社フォルダ
		StringBuffer sbCompanyPath = new StringBuffer();
		sbCompanyPath.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		sbCompanyPath.append(File.separator);
		sbCompanyPath.append(HmConst.COMPANY_FOLDER_NAME);
		sbCompanyPath.append(File.separator);
		sbCompanyPath.append(companyCd);

		// マスタSQLiteファイル
		StringBuffer sbMaster = new StringBuffer(sbCompanyPath.toString());
		sbMaster.append(File.separator);
		sbMaster.append(HmConst.PUT_SQLITE_DIRECTORY);
		sbMaster.append(File.separator);
		sbMaster.append(HmConst.MASTER_SQLITE);

		// その他SQLiteファイル
		StringBuffer sbOther = new StringBuffer(sbCompanyPath.toString());
		sbOther.append(File.separator);
		sbOther.append(HmConst.PUT_SQLITE_DIRECTORY);
		sbOther.append(File.separator);
		sbOther.append(HmConst.OTHERS_SQLITE);

		// 顧客SQLiteファイル
		StringBuffer sbCustomer = new StringBuffer(sbCompanyPath.toString());
		sbCustomer.append(File.separator);
		sbCustomer.append(HmConst.PUT_SQLITE_DIRECTORY);
		sbCustomer.append(File.separator);
		sbCustomer.append(HmConst.CUSTOMER_SQLITE);

		// 予約SQLiteファイル
		StringBuffer sbReserve = new StringBuffer(sbCompanyPath.toString());
		sbReserve.append(File.separator);
		sbReserve.append(HmConst.OFFICE_FOLDER_NAME);
		sbReserve.append(File.separator);
		sbReserve.append(officeCd);
		sbReserve.append(File.separator);
		sbReserve.append(HmConst.PUT_SQLITE_DIRECTORY);
		sbReserve.append(File.separator);
		sbReserve.append(HmConst.RESERVATION_SQLITE);

		// 売上SQLiteファイル
		StringBuffer sbSales = new StringBuffer(sbCompanyPath.toString());
		sbSales.append(File.separator);
		sbSales.append(HmConst.OFFICE_FOLDER_NAME);
		sbSales.append(File.separator);
		sbSales.append(officeCd);
		sbSales.append(File.separator);
		sbSales.append(HmConst.PUT_SQLITE_DIRECTORY);
		sbSales.append(File.separator);
		sbSales.append(HmConst.SALES_SQLITE);

		// ZIP出力フォルダ
		StringBuffer tempPath = new StringBuffer();
		tempPath.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		tempPath.append(File.separator);
		tempPath.append(HmConst.PUT_TABLET_DIRECTORY);
		tempPath.append(File.separator);
		tempPath.append(HmConst.TEMP_FOLDER_NAME);
		tempPath.append(File.separator);

		ArrayList<File> zipList = new ArrayList<File>(5);
		zipList.add(new File(sbMaster.toString()));
		zipList.add(new File(sbOther.toString()));
		zipList.add(new File(sbCustomer.toString()));
		zipList.add(new File(sbReserve.toString()));
		zipList.add(new File(sbSales.toString()));

		// ZIPファイルのパスを設定（会社コード_店舗コード_端末ID.zip）
		String zip = tempPath.toString() + String.format("%1$s_%2$s_%3$s.zip", companyCd, officeCd, serial);

		File file = new File(zip);

		if (file.exists()) {
			// 既にあったら消す
			file.delete();
		}

		// ファイル圧縮
		boolean isSuccess = FileUtil.compressFileList(zipList, zip, FileUtil.PASS_WORD, true);

		if (isSuccess) {
			return zip;
		} else {
			return null;
		}
	}

}
