package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KounyuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StorageLimitFilesDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * 容量制限
 * 契約容量に収まるまで登録日付の古いファイルを別領域へ移動する
 * 別領域が1Gに収まるまで別領域にある登録日付の古いファイルを削除する
 *
 * @author ikemoto
 *
 */
public abstract class Hmma09000STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma09000STask.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
    /**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

    /**
	 * 店舗ファイル容量制限（購入）テーブルDAO
	 */
	public KounyuOfficeFileSizeLimitDao kounyuOfficeFileSizeLimitDao;

	/**
	 * 容量制限ロジック
	 */
	public StorageLimitLogic storageLimitLogic;

	/**
	 * ファイル削除の上限サイズ
	 * 1G(byte)
	 */
    private static long DELETE_LIMIT_SIZE = 1073741824L;
    //private static long DELETE_LIMIT_SIZE = 5641060000L;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			//契約容量に収まるまで登録日付の古いファイルを別領域へ移動する
			this.moveFile();

			//別領域が1Gに収まるまで別領域にある登録日付の古いファイルを削除する
			this.deleteFile();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    /**
     * 契約容量に収まるまで登録日付の古いファイルを別領域へ移動する
     *
     * @throws Exception
     */
    public void moveFile() throws Exception {

		KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto = null;
		//契約容量
		long sizeLimit = 0;

		//hm_dataより上のフォルダパス(hm_dataは含まない)
		String hmDataPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		hmDataPath = hmDataPath.substring(0, hmDataPath.indexOf("hm_data"));
		String docPath = hmDataPath.substring(0, hmDataPath.length()-1);

		//全店舗の取得
		List<OfficeDto> officeDtoList = this.officeDao.selectAll();
		for (OfficeDto officeDto : officeDtoList) {

			//店舗の契約容量を取得
			kounyuOfficeFileSizeLimitDto = this.kounyuOfficeFileSizeLimitDao.selectByKey(officeDto.getCompanyCd(), officeDto.getOfficeCd());
			if (kounyuOfficeFileSizeLimitDto != null) {
				sizeLimit = kounyuOfficeFileSizeLimitDto.getSizeLimit();
			}

			//契約容量以下になるまでファイルを別領域へ移動
			this.moveFileToStoreFolder(officeDto.getCompanyCd(), officeDto.getOfficeCd(), sizeLimit, docPath);

			kounyuOfficeFileSizeLimitDto = null;
		}
    }

    /**
     * 契約容量以下になるまでファイルを別領域へ移動
     *
     * @param companyCd
     * @param officeCd
     * @param sizeLimit
     * @param docPath
     * @throws Exception
     */
    public void moveFileToStoreFolder(int companyCd, int officeCd, long sizeLimit, String docPath) throws Exception {

		long useFileSize = 0;
		StorageLimitFilesDto storageLimitFilesDto = null;

		//利用ファイルサイズの取得(別領域へ移動していないファイル)
		useFileSize = this.storageLimitLogic.storageLimitFilesDao.selectFileSizeByOfficeCd(companyCd, officeCd, false);

		//契約容量以下になるまでファイルを別領域へ移動
		while (useFileSize > sizeLimit) {

			//登録日付が一番古いファイルを別領域へ移動
			storageLimitFilesDto = this.storageLimitLogic.storageLimitFilesDao.selectOldestFileByOfficeCd(companyCd, officeCd, false);
			if (storageLimitFilesDto != null) {
        		this.storageLimitLogic.moveFile(companyCd, docPath, storageLimitFilesDto.getFilePath());
			} else {
				return;
			}

			//利用ファイルサイズの取得(別領域へ移動していないファイル)
			useFileSize = this.storageLimitLogic.storageLimitFilesDao.selectFileSizeByOfficeCd(companyCd, officeCd, false);

			storageLimitFilesDto = null;
		}
    }

    /**
     * 別領域が1Gに収まるまで別領域にある登録日付の古いファイルを削除する
     * @throws Exception
     */
    public void deleteFile() throws Exception {

		//hm_dataより上のフォルダパス(hm_dataは含まない)
		String hmDataPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		hmDataPath = hmDataPath.substring(0, hmDataPath.indexOf("hm_data"));
		String docPath = hmDataPath.substring(0, hmDataPath.length()-1);

		//全店舗の取得
		List<OfficeDto> officeDtoList = this.officeDao.selectAll();
		for (OfficeDto officeDto : officeDtoList) {

			//1G以下になるまでファイルを削除
			this.deleteStoreFile(officeDto.getCompanyCd(), officeDto.getOfficeCd(), docPath);

		}
    }

    /**
     * 1G以下になるまでファイルを削除
     *
     * @param companyCd
     * @param officeCd
     * @param sizeLimit
     * @param docPath
     * @throws Exception
     */
    public void deleteStoreFile(int companyCd, int officeCd, String docPath) throws Exception {

		long useFileSize = 0;
		StorageLimitFilesDto storageLimitFilesDto = null;

		//利用ファイルサイズの取得(別領域へ移動したファイル)
		useFileSize = this.storageLimitLogic.storageLimitFilesDao.selectFileSizeByOfficeCd(companyCd, officeCd, true);

		//1G以下になるまでファイルを削除
		while (useFileSize > DELETE_LIMIT_SIZE) {

			//登録日付が一番古いファイルを削除
			storageLimitFilesDto = this.storageLimitLogic.storageLimitFilesDao.selectOldestFileByOfficeCd(companyCd, officeCd, true);
			if (storageLimitFilesDto != null) {
				GrFile.delFileWithEmptyDirectory(docPath + File.separator + "hm_data" + File.separator + HmConst.SIZE_LIMIT_STORE_FOLDER + File.separator + storageLimitFilesDto.getFilePath());
        		this.storageLimitLogic.delFile(companyCd, storageLimitFilesDto.getFilePath(), null);
			} else {
				return;
			}

			//利用ファイルサイズの取得(別領域へ移動したファイル)
			useFileSize = this.storageLimitLogic.storageLimitFilesDao.selectFileSizeByOfficeCd(companyCd, officeCd, true);

			storageLimitFilesDto = null;
		}
    }

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
