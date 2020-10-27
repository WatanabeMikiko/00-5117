package jp.co.groony.hm.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.groony.util.GrStr;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;

/**
 * ファイル操作の汎用クラス
 */
public class FileUtil {

	/**
	 * パスワード
	 */
	public static final String PASS_WORD = "gro0ny!jp!karTe";

	/**
	 * ファイルをコピーする
	 *
	 * @param fromPath
	 * @param toPath
	 * @param mkdirFlg
	 * @throws IOException
	 */
	public static void copyFile(String fromPath, String toPath, boolean mkdirFlg) throws IOException {

		File fromFile = new File(fromPath);
		File toFile = new File(toPath);

		if (mkdirFlg)
			toFile.getParentFile().mkdir();

		FileInputStream fromInputStream = new FileInputStream(fromFile);
		FileOutputStream toOutputStream = new FileOutputStream(toFile);
		try {
			FileChannel fromChannel = fromInputStream.getChannel();
			FileChannel toChannel = toOutputStream.getChannel();
			try {
				fromChannel.transferTo(0, fromChannel.size(), toChannel);
			} finally {
				fromChannel.close();
				toChannel.close();
			}
		} finally {
			fromInputStream.close();
			toOutputStream.close();
		}

	}

	/**
	 * ファイルを削除する
	 *
	 * @param deletePath
	 * @throws IOException
	 */
	public static void deleteFile(String deletePath) {
		File deleteFile = new File(deletePath);
		deleteFile(deleteFile);
	}

	/**
	 * ファイルを削除する
	 *
	 * @param deleteFile
	 * @throws IOException
	 */
	public static void deleteFile(File deleteFile) {
		if (deleteFile.isDirectory()) {
			for (File f : deleteFile.listFiles()) {
				deleteFile(f);
			}
		}
		deleteFile.delete();
	}

	/**
	 * テキストファイル内容の取得
	 *
	 * @param filePath
	 * @param encode
	 * @return
	 */
	public static String getTextFile(final String filePath) {

		byte[] bytes = new byte[1];

		try {
			FileInputStream fis = new FileInputStream(filePath);
			ByteArrayOutputStream bos = new ByteArrayOutputStream();

			try {

				while (fis.read(bytes) > 0) {
					bos.write(bytes);
				}

				bytes = bos.toByteArray();

				return new String(bytes, 0, bytes.length, "utf-8");

			} catch (Exception e) {
				return "";
			} finally {
				bos.close();
				fis.close();
			}
		} catch (FileNotFoundException e) {
			return "";
		} catch (IOException e) {
			return "";
		}
	}

	/**
	 * テキストファイル内容の取得
	 *
	 * @param filePath
	 * @return
	 * @throws IOException
	 */
	public static String readTextFile(final String filePath) throws IOException {

		BufferedReader reader = null;
		StringBuilder sb = new StringBuilder();

		try {
			reader = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), "utf-8"));
			String line;
			while ((line = reader.readLine()) != null) {
				sb.append(line + "\r\n");
			}
		} catch (FileNotFoundException e) {
			// なにもしない
		} finally {
			if (null != reader) {
				reader.close();
			}
		}

		return sb.toString();
	}

	/**
	 * 指定ディレクトリ配下のファイル削除
	 *
	 * @param path
	 *            削除対象ディレクトリ
	 * @param exFileName
	 *            削除対象から除外するファイル名
	 */
	public static void deleteUnderDirectory(String path, String exFileName) throws IOException {

		if (GrStr.isBlank(path)) {
			return;
		}

		String[] list = new File(path).list();

		if (list == null) {
			return;
		}

		for (int i = 0; i < list.length; i++) {

			File file = new File(path + File.separator + list[i]);

			if (null != exFileName && exFileName.equals(file.getName())) {
				continue;
			}

			if (file.isDirectory() == true) {
				// ディレクトリの場合、再帰する
				deleteUnderDirectory(path + File.separator + list[i], null);
			}

			file.delete();
		}
	}

	/**
	 * ディレクトリ内のファイル名昇順ソート
	 *
	 * @param : dirPath : ディレクトリパス
	 * @param : desc ： ソート順フラグ　[TRUE]降順、[false]昇順
	 * @return
	 */
	public static List<File> getFileListSortByName(String dirPath, boolean descFlg) {

		File dir = new File(dirPath);

		File[] files = dir.listFiles();

		List<File> li = new ArrayList<File>();

		if (files == null) {
			return li;
		}

		for (int i = 0; i < files.length; i++) {
			li.add(files[i]);
		}

		if (descFlg == true) {
			Collections.sort(li, fileNameDescComparator);
		} else {
			Collections.sort(li, fileNameAscComparator);
		}

		return li;
	}

	/**
	 * ディレクトリ内のファイル名ソート[昇順]用　Comparator
	 */
	static Comparator<Object> fileNameAscComparator = new Comparator<Object>() {
		public int compare(Object o1, Object o2) {

			File f1 = (File) o1;
			File f2 = (File) o2;

			if (f1.getName().compareTo(f2.getName()) > 0) {
				return 1; // 大きい場合
			} else if (f1.getName().compareTo(f2.getName()) < 0) {
				return -1; // 小さい場合
			} else {
				return 0; // 等しい場合
			}
		}
	};

	/**
	 * ディレクトリ内のファイル名ソート[降順]用　Comparator
	 */
	static Comparator<Object> fileNameDescComparator = new Comparator<Object>() {
		public int compare(Object o1, Object o2) {

			File f1 = (File) o1;
			File f2 = (File) o2;

			if (f1.getName().compareTo(f2.getName()) > 0) {
				return -1; // 大きい場合
			} else if (f1.getName().compareTo(f2.getName()) < 0) {
				return 1; // 小さい場合
			} else {
				return 0; // 等しい場合
			}
		}
	};

	/**
	 * ディレクトリ内の更新日付によるファイルソート
	 *
	 * @param : dirPath : ディレクトリパス
	 * @param : desc ： ソート順フラグ　[TRUE]降順、[false]昇順
	 * @return
	 */
	public static List<File> getFileListSortByTime(String dirPath, boolean desc) {

		File dir = new File(dirPath);

		File[] files = dir.listFiles();

		List<File> li = new ArrayList<File>();

		if (files == null) {
			return li;
		}

		for (int i = 0; i < files.length; i++) {
			li.add(files[i]);
		}

		if (desc) {
			Collections.sort(li, fileTimeDescComparator);
		} else {
			Collections.sort(li, fileTimeAscComparator);
		}

		return li;
	}

	/**
	 * ディレクトリ内の更新日付によるファイルソート[降順]用　Comparator
	 */
	static Comparator<Object> fileTimeDescComparator = new Comparator<Object>() {
		public int compare(Object o1, Object o2) {

			File f1 = (File) o1;
			File f2 = (File) o2;

			long diff = (f2.lastModified() - f1.lastModified());

			if (0 == diff) {
				return 0;
			} else if (0 < diff) {
				return 1;
			} else {
				return -1;
			}
		}
	};

	/**
	 * ディレクトリ内の更新日付によるファイルソート[昇順]用　Comparator
	 */
	static Comparator<Object> fileTimeAscComparator = new Comparator<Object>() {
		public int compare(Object o1, Object o2) {

			File f1 = (File) o1;
			File f2 = (File) o2;

			long diff = (f1.lastModified() - f2.lastModified());

			if (0 == diff) {
				return 0;
			} else if (0 < diff) {
				return 1;
			} else {
				return -1;
			}
		}
	};

	/**
	 * zipファイルを展開する
	 *
	 * @param zipfilePath
	 * @param unzipDirPath
	 * @param password
	 * @throws ZipException
	 */
	public static void unzip(String zipfilePath, String unzipDirPath, String password) throws ZipException {
		ZipFile zipFile = new ZipFile(zipfilePath);
		if (zipFile.isEncrypted()) {
			zipFile.setPassword(password);
		}
		zipFile.extractAll(unzipDirPath);
	}

	/**
	 * zipファイルを展開する
	 *
	 * @param zipfilePath
	 * @param unzipDirPath
	 * @param password
	 * @throws ZipException
	 */
	public static void unzipDir(String zipfilePath, String unzipDirPath, String password) throws ZipException {

		ZipFile zipFile = new ZipFile(zipfilePath);
		if (zipFile.isEncrypted()) {
			zipFile.setPassword(password);
		}

		@SuppressWarnings("unchecked")
		List<FileHeader> fileHeaderList = zipFile.getFileHeaders();

		// Windows環境でファイルをzipすると区切り文字が「\\」になっているので置換する
		for (FileHeader fileHeader : fileHeaderList) {
			String fileName = fileHeader.getFileName();
			fileName = fileName.replace("\\", File.separator);
			fileHeader.setFileName(fileName);
			zipFile.extractFile(fileHeader, unzipDirPath);
		}
	}

	/**
	 * ファイルの存在チェック
	 *
	 * @param String
	 *            filepath : ファイル名を含むフルパス
	 */
	public static boolean isExistFile(String filepath) {

		File file = new File(filepath);

		if (file.exists() && file.isFile()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ファイル圧縮（選択した複数ファイル化）
	 *
	 * @param zipList
	 *            圧縮対象のファイルオブジェクトが格納されたリスト
	 * @param outputPath
	 *            出力対象の圧縮ファイルパス
	 * @return 成否
	 */
	public static boolean compressFileList(ArrayList<File> zipList, String zip, String enc, boolean isCompress) {
		try {
			ZipFile zipFile = new ZipFile(zip);
			ZipParameters param = new ZipParameters();
			if (!GrStr.isBlank(enc)) {
				param.setEncryptFiles(true);
				param.setEncryptionMethod(Zip4jConstants.ENC_METHOD_STANDARD);
				param.setPassword(enc);
			}
			if (isCompress) {
				param.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
				param.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_NORMAL);
			}
			zipFile.addFiles(zipList, param);
		} catch (ZipException e) {
			return false;
		}
		return true;
	}

	/**
	 * ディレクトリ圧縮
	 *
	 * @param filePath
	 *            ZIPファイルパス
	 * @param directorires
	 *            圧縮したいディレクトリ
	 * @param enc
	 *            パスワード
	 * @return 成否
	 */
	public static boolean compressDirectory(String filePath, List<String> directorires, String enc) {

		try {
			ZipFile zipFile = new ZipFile(filePath);
			ZipParameters param = new ZipParameters();
			if (!GrStr.isBlank(enc)) {
				param.setEncryptFiles(true);
				param.setEncryptionMethod(Zip4jConstants.ENC_METHOD_STANDARD);
				param.setPassword(enc);
			}
			for (String dir : directorires) {
				zipFile.addFolder(dir, param);
			}
		} catch (ZipException e) {
			return false;
		}
		return true;
	}

	/**
	 * ファイル複写処理
	 *
	 * @param srcPath
	 *            コピー元
	 * @param destPath
	 *            出力先
	 * @return 成功（FALSE）／失敗（TRUE）
	 */
	public static boolean copyTransfer(String srcPath, String destPath) {

		FileInputStream srcStream = null;
		FileOutputStream destStream = null;
		FileChannel srcChannel = null;
		FileChannel destChannel = null;

		try {
			srcStream = new FileInputStream(srcPath);
			destStream = new FileOutputStream(destPath);
			srcChannel = srcStream.getChannel();
			destChannel = destStream.getChannel();
			srcChannel.transferTo(0, srcChannel.size(), destChannel);
		} catch (Exception ex) {
			return true;
		} finally {

			try {
				if (srcStream != null) {
					srcStream.close();
				}
				if (destStream != null) {
					destStream.close();
				}
				if (srcChannel != null) {
					srcChannel.close();
				}
				if (destChannel != null) {
					destChannel.close();
				}
			} catch (IOException ie) {
				return true;
			}
		}

		return false;
	}

}
