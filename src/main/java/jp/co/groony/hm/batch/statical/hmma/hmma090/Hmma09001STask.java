package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuKarteImagesDao;
import jp.co.groony.hm.dto.KokyakuKarteImagesDto;
import jp.co.groony.hm.logic.DBTablePKColumnValueDto;
import jp.co.groony.hm.logic.DBTablePKDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;

/**
 * 容量制限
 *
 * 顧客カルテのデータを容量制限に登録する
 * リリース時一回実行
 *
 * @author ikemoto
 *
 */
public abstract class Hmma09001STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma09001STask.class);

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
    /**
	 * 顧客カルテ画像テーブルDAO
	 */
	public KokyakuKarteImagesDao kokyakuKarteImagesDao;

	/**
	 * 容量制限ロジック
	 */
	public StorageLimitLogic storageLimitLogic;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			//カルテ画像ファイルのパス（雛形）Hmma01703Page.getKarteImageFolderPath()からコピー
			StringBuffer sbFullPath = new StringBuffer();
			sbFullPath.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.COMPANY_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append("companyCd");
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KKANRI_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append(HmConst.KOKYAKU_KARTE_FOLDER_NAME);
			sbFullPath.append(File.separator);
			sbFullPath.append("kokyakuFolder");
			sbFullPath.append(File.separator);
			sbFullPath.append("kokyakuCd");
			sbFullPath.append(File.separator);

			String fSorcePath = sbFullPath.toString();
			sbFullPath = null;

			String fpath = "";
			long fsize = 0;

			List<KokyakuKarteImagesDto> kokyakuKarteImagesDtoList = this.kokyakuKarteImagesDao.selectAllNotExistsStorageLimitFiles();
    		for (KokyakuKarteImagesDto kokyakuKarteImagesDto : kokyakuKarteImagesDtoList) {

    			//カルテ画像ファイルのパス
    			fpath = fSorcePath.replaceFirst("companyCd", kokyakuKarteImagesDto.getCompanyCd().toString());
    			fpath = fpath.replaceFirst("kokyakuFolder", String.format("%06d", kokyakuKarteImagesDto.getKokyakuCd() / HmConst.KOKYAKU_KARTE_SEPARATE_SIZE));
    			fpath = fpath.replaceFirst("kokyakuCd", kokyakuKarteImagesDto.getKokyakuCd().toString());
    			fpath += kokyakuKarteImagesDto.getFileName();

    			//ファイルサイズ
    			fsize = GrFile.fileSize(fpath);
    			//存在しない
    			if (fsize <= 0) {
    				continue;
    			}

    			fpath = fpath.substring(fpath.indexOf("hm_data"), fpath.length());

    			//容量制限ファイルに追加
    			this.regStorageLimit(kokyakuKarteImagesDto.getCompanyCd(), kokyakuKarteImagesDto.getKokyakuCd(),
    					kokyakuKarteImagesDto.getKrtImageNo(), fsize, fpath);

    			//登録日付の更新
    			storageLimitLogic.storageLimitFilesDao.updateRegDateByKey(kokyakuKarteImagesDto.getCompanyCd(), fpath, kokyakuKarteImagesDto.getRegDate());
    		}

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

	/**
	 * 容量制限ファイルに追加
	 * @throws Exception
	 */
	public void regStorageLimit(Integer companyCd, Integer kokyakuCd, Integer krtImageNo, long fsize, String fpath) throws Exception {

		//ファイル関連データ
		DBTablePKDto dBTablePKDto = new DBTablePKDto();
		dBTablePKDto.setTableName("kokyaku_karte_images");
		List<DBTablePKColumnValueDto> dBTablePKColumnValueDtoList = new ArrayList<DBTablePKColumnValueDto>();

		DBTablePKColumnValueDto dBTablePKColumnValueDto = new DBTablePKColumnValueDto();
		dBTablePKColumnValueDto.setColumnName("kokyaku_cd");
		dBTablePKColumnValueDto.setColumnValue(kokyakuCd.toString());
		dBTablePKColumnValueDto.setColumnType(DBTablePKColumnValueDto.TypeOfColumn.Integer);
		dBTablePKColumnValueDtoList.add(dBTablePKColumnValueDto);

		dBTablePKColumnValueDto = new DBTablePKColumnValueDto();
		dBTablePKColumnValueDto.setColumnName("krt_image_no");
		dBTablePKColumnValueDto.setColumnValue(krtImageNo.toString());
		dBTablePKColumnValueDto.setColumnType(DBTablePKColumnValueDto.TypeOfColumn.Integer);
		dBTablePKColumnValueDtoList.add(dBTablePKColumnValueDto);

		dBTablePKDto.setdBTablePKColumnValueDtoList(dBTablePKColumnValueDtoList);

		List<DBTablePKDto> dBTablePKDtoList = new ArrayList<DBTablePKDto>();
		dBTablePKDtoList.add(dBTablePKDto);

		//容量制限ファイルに追加
		//（ファイルと店舗の紐付けが無いので店舗コードはnullにした）
		this.storageLimitLogic.regFile(companyCd, null, kokyakuCd, HmConst.HCD_FILE_TYPE_2, fpath, fsize, dBTablePKDtoList, HmConst.BATCH_SYSTEM_USERID, null);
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
