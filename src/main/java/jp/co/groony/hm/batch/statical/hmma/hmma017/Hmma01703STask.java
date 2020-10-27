package jp.co.groony.hm.batch.statical.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKarteImagesDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKarteImagesDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.logic.DBTablePKColumnValueDto;
import jp.co.groony.hm.logic.DBTablePKDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;
import org.seasar.extension.jdbc.JdbcManager;

/**
 * 顧客カルテ画像移行バッチ
 * @author yamada
 */
public class Hmma01703STask extends HmSTask{

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma01703STask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客カルテ画像テーブルDAO
	 */
	public KokyakuKarteImagesDao kokyakuKarteImagesDao;

	/**
	 * パラメタマスタテーブルDAO
	 */
	public ParamMastDao paramMastDao;

	/**
	 * S2JDBC JdbcManager
	 */
	public JdbcManager jdbcManager;

	/**
	 * 容量制限ロジック
	 */
	public StorageLimitLogic storageLimitLogic;


	/**
	 * バッチ処理の実行
	 */
	@Override
	public void executeTask() throws Exception{

		clog.info("[executeTask]タスクのメイン処理を開始します。");
		Timestamp sysDate = GrDate.getSysTimestamp();

		try {

			// 会社コード格納フォルダ
			StringBuffer sbCompanyPath = new StringBuffer();
			sbCompanyPath.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			sbCompanyPath.append(File.separator);
			sbCompanyPath.append(HmConst.COMPANY_FOLDER_NAME);

			ParamMastDto dtoParam = paramMastDao.selectById(HmConst.KARTE_IMAGE_BYTE_SIZE );

			Integer companyCd = null;
			String kaiinNo = null;
			List<String> lstFolderPath = null;
			File companyDir = new File(sbCompanyPath.toString());
			File[] companyDirChildren = companyDir.listFiles();
			for(File comChildDir : companyDirChildren) {
				if(!comChildDir.isDirectory()) continue;

				// 画像一括登録格納フォルダのパス
				StringBuffer sbTempPath = new StringBuffer();
				sbTempPath.append(sbCompanyPath.toString());
				sbTempPath.append(File.separator);
				sbTempPath.append(comChildDir.getName());
				sbTempPath.append(File.separator);
				sbTempPath.append(HmConst.KKANRI_FOLDER_NAME);
				sbTempPath.append(File.separator);
				sbTempPath.append(HmConst.KOKYAKU_KARTE_FOLDER_NAME);
				sbTempPath.append(File.separator);
				sbTempPath.append(HmConst.TEMP_FOLDER_NAME);

				try {
					// 会社コード
					companyCd = Integer.valueOf(comChildDir.getName());
				} catch (NumberFormatException e) {
					continue;
				}

				// テンポラリフォルダの存在チェック
				if(!GrFile.isExistDirectory(sbTempPath.toString())) {
					clog.info("[executeTask] テンポラリフォルダがありません。スキップします。ファイルパス：" + sbTempPath.toString());
					continue;
				}

				File tempDir = new File(sbTempPath.toString());
				File[] tempChildDirs = tempDir.listFiles();
				for(File tempChildDir : tempChildDirs) {
					if(!tempChildDir.isDirectory()) continue;

					// 会員番号フォルダ
					StringBuffer sbKaiinPath = new StringBuffer();
					sbKaiinPath.append(sbTempPath.toString());
					sbKaiinPath.append(File.separator);
					sbKaiinPath.append(tempChildDir.getName());
					clog.info("[executeTask] このフォルダの内容を登録します　フォルダパス：" + sbKaiinPath.toString());

					// 会員番号
					kaiinNo = tempChildDir.getName();
					lstFolderPath = new ArrayList<String>();

					File kaiinDir = new File(sbKaiinPath.toString());
					File[] imageFiles = kaiinDir.listFiles();
					for(File imageFile : imageFiles) {
						if (!imageFile.isFile()) continue;

						String filename = imageFile.getName();
						//アップロードファイル名チェック
						//if(GrFile.invalidName(filename)) continue;
						// 拡張子のチェック
						if(!GrFile.isImageFile(filename, false)) {
							clog.warn("[executeTask] この拡張子のファイルは登録できません。登録から除外されます。ファイルパス：" + imageFile.getPath());
							continue;
						}
						// ファイルのサイズをチェック
						if(Long.valueOf(dtoParam.getParamValue()) < imageFile.length()) {
							clog.warn("[executeTask] ファイルのサイズが" + dtoParam.getParamValue() +" バイトを超えています。登録から除外されます。ファイルパス：" + imageFile.getPath());
							continue;
						}

						// リストに追加
						lstFolderPath.add(imageFile.getPath());
					}

					if(HmConst.KARTE_IMAGE_MAX_SIZE < lstFolderPath.size()) {
						clog.warn("[executeTask] 登録するファイルの数が" + HmConst.KARTE_IMAGE_MAX_SIZE + "を超えています。" +
								(HmConst.KARTE_IMAGE_MAX_SIZE + 1) + "つ目以降のファイルを登録されません。会社コード：" + companyCd +" 会員番号：" + kaiinNo);
					}

					// 登録
					if (!registKarteImage(sysDate, companyCd, kaiinNo, lstFolderPath)) {
						clog.warn("[executeTask] カルテ画像の登録に失敗しました。会社コード：" + companyCd +" 会員番号：" + kaiinNo);
					}
				}
			}

		}catch(Exception e){
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。");

	}

	/**
	 * カルテ画像を登録する
	 * @param sysDate
	 * @param companyCd
	 * @param kaiinNo
	 * @param lstMoveFilePath
	 * @return
	 */
	private boolean registKarteImage(Timestamp sysDate, Integer companyCd, String kaiinNo, List<String> lstMoveFilePath) {

		if(0 == lstMoveFilePath.size()) {
			clog.info("[registKarteImage] 登録するファイルはありません。スキップします。");
			return true;
		}

		// 公開会員番号から顧客を取得する
		List<KokyakuDto> lstKokyaku = kokyakuDao.selectByKyaPublicKaiinNo(companyCd, kaiinNo);
		if(0 == lstKokyaku.size()) {
			clog.warn("[registKarteImage] 顧客の取得に失敗しました。会社コード：" + companyCd +" 会員番号：" + kaiinNo);
			return false;
		}

		for(KokyakuDto kokyakuDto : lstKokyaku) {
			Integer kokyakuCd = kokyakuDto.getKokyakuCd();

			// 移動先のフォルダを取得する
			StringBuffer sbFullKartePath = new StringBuffer();
			try {
				sbFullKartePath.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
				sbFullKartePath.append(File.separator);
				sbFullKartePath.append(HmConst.COMPANY_FOLDER_NAME);
				sbFullKartePath.append(File.separator);
				sbFullKartePath.append(companyCd);
				sbFullKartePath.append(File.separator);
				sbFullKartePath.append(HmConst.KKANRI_FOLDER_NAME);
				sbFullKartePath.append(File.separator);
				sbFullKartePath.append(HmConst.KOKYAKU_KARTE_FOLDER_NAME);
				sbFullKartePath.append(File.separator);
				String kokyakuFolder = String.format("%06d", kokyakuCd / HmConst.KOKYAKU_KARTE_SEPARATE_SIZE);
				sbFullKartePath.append(kokyakuFolder);
				sbFullKartePath.append(File.separator);
				sbFullKartePath.append(kokyakuCd);
				sbFullKartePath.append(File.separator);
			} catch (IOException e) {
				this.exceptionPrint(e);
				return false;
			}

			// 登録済みのカルテを取得する
			List<KokyakuKarteImagesDto> lstKarteImage = kokyakuKarteImagesDao.selectListByKokyakuCd(kokyakuCd);

			int i = 0;
			Integer karteNo = null;
			KokyakuKarteImagesDto dtoNewImage = null;
			KokyakuKarteImagesDto dtoDelImage = null;

			// 登録数分ループ
			for(String moveFilePath : lstMoveFilePath) {
				// カルテ画像がすでに最大数ある場合は一番古い画像を削除
				if(HmConst.KARTE_IMAGE_MAX_SIZE == lstKarteImage.size()) {
					dtoDelImage = lstKarteImage.get(0);
					kokyakuKarteImagesDao.delete(dtoDelImage);
					// ファイルを削除
					StringBuffer sbDelFile = new StringBuffer();
					sbDelFile.append(sbFullKartePath.toString());
					sbDelFile.append(dtoDelImage.getFileName());
					clog.info("[registKarteImage] 古いファイルを削除します　ファイルパス：" + sbDelFile.toString());
					try {
						GrFile.del(sbDelFile.toString());
					} catch(Exception e) {
						exceptionPrint(e);
					}
					lstKarteImage.remove(dtoDelImage);

					//容量制限ファイルを削除
					String fpath = sbDelFile.toString();
        			fpath = fpath.substring(fpath.indexOf("hm_data"), fpath.length());
					try {
						this.storageLimitLogic.delFile(companyCd, fpath, null);
					} catch (Exception e) {
    					exceptionPrint(e);
    					clog.warn("[registKarteImage] 容量制限ファイル削除に失敗しました。ファイルパス:" + sbDelFile.toString());
					}

				}

				try{
					// カルテ番号の最大値を取得する
					karteNo = kokyakuKarteImagesDao.selectMaxKrtImageNo(kokyakuCd) + 1;

					String filename = GrFile.getFileName(moveFilePath);
					filename = getSaveFileName(filename, i);
					dtoNewImage = new KokyakuKarteImagesDto();
					dtoNewImage.setKokyakuCd(kokyakuCd);
					dtoNewImage.setKrtImageNo(karteNo);
					dtoNewImage.setImageName(GrFile.getNoExtencionFileName(moveFilePath));
					dtoNewImage.setFileName(filename);
					dtoNewImage.setSortNo(0);
					dtoNewImage.setRegUser(HmConst.BATCH_SYSTEM_USERID);
					dtoNewImage.setRegDate(sysDate);
					dtoNewImage.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					dtoNewImage.setUpdDate(sysDate);
					dtoNewImage.setCompanyCd(companyCd);

					// ファイルをコピー
					StringBuffer sbKarteFilePath = new StringBuffer();
					sbKarteFilePath.append(sbFullKartePath.toString());
					sbKarteFilePath.append(filename);
					clog.info("[registKarteImage] ファイルを移動します。");
					clog.info("[registKarteImage] 移動元ファイルパス：" + moveFilePath.toString());
					clog.info("[registKarteImage] 移動先ファイルパス：" + sbKarteFilePath.toString());
					GrFile.copyFile(moveFilePath, sbKarteFilePath.toString());

					// 登録
					kokyakuKarteImagesDao.insert(dtoNewImage);

					// リストに追加
					lstKarteImage.add(dtoNewImage);

        			//ファイルサイズ
					String fpath = sbKarteFilePath.toString();
        			long fsize = GrFile.fileSize(fpath);
        			fpath = fpath.substring(fpath.indexOf("hm_data"), fpath.length());

        			//容量制限ファイルに追加
        			this.regStorageLimit(companyCd, kokyakuCd, karteNo, fsize, fpath);

					i++;
				} catch(Exception e) {
					exceptionPrint(e);
					clog.warn("[registKarteImage] カルテ画像の登録に失敗しました。ファイルパス:" + moveFilePath);
				}

				// 最大数より多い場合は処理しない
				if(HmConst.KARTE_IMAGE_MAX_SIZE == i) break;
			}

			int sortNo = 0;
			// 表示順を更新する
			for(KokyakuKarteImagesDto dtoKarteImage : lstKarteImage) {
				sortNo++;
				dtoKarteImage.setSortNo(sortNo);
				kokyakuKarteImagesDao.update(dtoKarteImage);
			}
		}

		// 移動元のファイルを削除
		for(String moveFilePath : lstMoveFilePath) {
			try {
				GrFile.del(moveFilePath.toString());
			} catch(Exception e) {
				exceptionPrint(e);
			}
		}

		return true;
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
	 * 保存するときのファイル名を取得する
	 * @param filename
	 * @param nIdx
	 * @return
	 */
	private String getSaveFileName(String filename, int nIdx) {
		StringBuffer sbFilename = new StringBuffer();
		Date dtNow = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSS");
		int point = filename.lastIndexOf(".");
		sbFilename.append(sdf.format(dtNow));
		sbFilename.append(String.format("%02d", nIdx));
		if (point != -1) {
			sbFilename.append(filename.substring(point));
		}

		return sbFilename.toString();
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
