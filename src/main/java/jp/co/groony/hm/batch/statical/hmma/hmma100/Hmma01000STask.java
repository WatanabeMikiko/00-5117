package jp.co.groony.hm.batch.statical.hmma.hmma100;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.hm.batch.common.SqliteJdbcManager;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosNotSyncColumnDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosNotSyncColumnDto;
import jp.co.groony.hm.util.FileUtil;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import net.lingala.zip4j.core.ZipFile;

import org.apache.log4j.Logger;
import org.seasar.extension.jdbc.JdbcManager;
import org.seasar.framework.util.CaseInsensitiveMap;

/**
 * 端末用初期データ作成バッチ POSのアプリ格納パスに配備してある
 * <p/>
 * SQLiteファイルを各会社と店舗のディレクトリに配備し、DBサーバからデータを投入する。
 * <p/>
 * 同ディレクトリにinit.txtがある場合はSQLiteを最新に置換した上で全データ対象とし、無い場合は
 * <p/>
 * バッチ起動日の前日から起動日までに更新されたデータを投入対象とする。
 * <p/>
 *
 * 例：2014年9月1日にバッチ起動した場合
 * <p/>
 * 2014年8月31日0:00:00.000 ～ 2014年9月1日0:00:00.000が対象
 */
public class Hmma01000STask extends HmSTask {

	/**
	 * 子クラス用のロガー
	 */
	private static final Logger LOG = Logger.getLogger(Hmma01000STask.class);

	/**
	 * SQLite日付変換用フォーマット
	 */
	private static final DateFormat CONV_SQLITE_DATE = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

	/**
	 * 顧客SQLITEデータ注入テーブル（会社単位）
	 */
	private static final String[] SQLITE_FOR_COMPANY_KOKYAKU = { "kokyaku", "kokyaku_karte_images", "point_add", "point_add_add" };

	/**
	 * 予約SQLITEデータ注入テーブル（店舗単位）
	 */
	private static final String[] SQLITE_FOR__OFFICE_RESERVATION = { "reservation", "reservation_details",
			"reservation_staff" };

	/**
	 * 売上SQLITEデータ注入テーブル（店舗単位）
	 */
	private static final String[] SQLITE_FOR_OFFICE_SALES = { "sales", "sales_group", "sales_tmp", "sales_details",
			"sales_details_tmp" };

	/**
	 * マスターSQLITEデータ注入テーブル（会社単位）
	 */
	private static final String[] SQLITE_FOR_COMPANY_MASTER = { "company", "tenpo_group", "marketing_coupon",
			"coupon_target_consumer", "consumption_tax_rate", "generation", "consumer_kbn" };

	/**
	 * その他SQLITEデータ注入テーブル（会社単位）
	 */
	private static final String[] SQLITE_FOR_COMPANY_OTERS = { "hanyou_mast", "param_mast", "pos_messages",
			"c_hanyou_mast", "c_param_mast" };

	/**
	 * 一度にコミットする件数
	 */
	private static final int COMMIT_CNT = 1000;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 除外項目テーブルDAO
	 */
	public PosNotSyncColumnDao posNotSyncColumnDao;

	/**
	 * S2JDBC JdbcManager
	 */
	public JdbcManager jdbcManager;

	/**
	 * バッチ処理の実行
	 */
	@Override
	public void executeTask() throws Exception {

		LOG.info("[executeTask]タスクのメイン処理を開始します。");
		Timestamp sysDate = GrDate.getSysTimestamp();

		// 起動時間を0時0分に設定する
		Calendar calender = Calendar.getInstance();
		calender.setTime(sysDate);
		calender.set(Calendar.HOUR_OF_DAY, 0);
		calender.set(Calendar.MINUTE, 0);
		calender.set(Calendar.SECOND, 0);
		calender.set(Calendar.MILLISECOND, 0);
		Date baseDate = GrDate.cnvDate2SqlDate(calender.getTime());

		try {

			// コード格納フォルダ
			StringBuffer sbBaseFilePath = new StringBuffer();
			sbBaseFilePath.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			sbBaseFilePath.append(File.separator);
			sbBaseFilePath.append(HmConst.SQLITE_DIRECTORY);
			sbBaseFilePath.append(File.separator);
			sbBaseFilePath.append(HmConst.SQLITE_SUB_DIRECTORY);
			sbBaseFilePath.append(File.separator);

			// 初期化有無ファイルがあるかを判定する
			File init = new File(sbBaseFilePath.toString() + "init.txt");

			// 会社コード格納フォルダ
			StringBuffer sbCompanyPath = new StringBuffer();
			sbCompanyPath.append(hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			sbCompanyPath.append(File.separator);
			sbCompanyPath.append(HmConst.COMPANY_FOLDER_NAME);
			sbCompanyPath.append(File.separator);
			sbCompanyPath.append("%1$s");

			// 電子カルテを契約している会社コードのリストを作成する
			List<CompanyDto> companyList = companyDao.selectByKounyuService(HmConst.SERVICE_CD_TABLET);

			boolean isInit = init.exists();

			// ファイルを解凍
			ZipFile zip = new ZipFile(sbBaseFilePath.toString() + "sqlite.zip");
			zip.extractFile(HmConst.MASTER_SQLITE, sbBaseFilePath.toString());
			zip.extractFile(HmConst.OTHERS_SQLITE, sbBaseFilePath.toString());
			zip.extractFile(HmConst.CUSTOMER_SQLITE, sbBaseFilePath.toString());
			zip.extractFile(HmConst.RESERVATION_SQLITE, sbBaseFilePath.toString());
			zip.extractFile(HmConst.SALES_SQLITE, sbBaseFilePath.toString());

			// SQLiteを複写する
			putCompanySqlite(companyList, sbCompanyPath.toString(), sbBaseFilePath.toString(), isInit);

			// 除外カラム取得
			LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> exists = getPosNotSyncColumnList();

			// マスタSQLiteのデータ投入
			dataInjection(exists, companyList, SQLITE_FOR_COMPANY_MASTER, baseDate, sbBaseFilePath.toString()
					+ HmConst.MASTER_SQLITE, sbCompanyPath.toString(), HmConst.MASTER_SQLITE, false, isInit);

			// その他SQLiteのデータ投入
			dataInjection(exists, companyList, SQLITE_FOR_COMPANY_OTERS, baseDate, sbBaseFilePath.toString()
					+ HmConst.OTHERS_SQLITE, sbCompanyPath.toString(), HmConst.OTHERS_SQLITE, false, isInit);

			// 顧客SQLiteのデータ投入
			dataInjection(exists, companyList, SQLITE_FOR_COMPANY_KOKYAKU, baseDate, sbBaseFilePath.toString()
					+ HmConst.CUSTOMER_SQLITE, sbCompanyPath.toString(), HmConst.CUSTOMER_SQLITE, false, isInit);

			// 予約SQLiteのデータ投入
			dataInjection(exists, companyList, SQLITE_FOR__OFFICE_RESERVATION, baseDate, sbBaseFilePath.toString()
					+ HmConst.RESERVATION_SQLITE, sbCompanyPath.toString(), HmConst.RESERVATION_SQLITE, true, isInit);

			// 売上SQLiteのデータ投入
			dataInjection(exists, companyList, SQLITE_FOR_OFFICE_SALES, baseDate, sbBaseFilePath.toString()
					+ HmConst.SALES_SQLITE, sbCompanyPath.toString(), HmConst.SALES_SQLITE, true, isInit);

			// 同期テーブルを同期済みに更新
			syncEnd(companyList, baseDate, sbCompanyPath.toString());

			init.delete();

			// 解凍したSQLiteは消す
			FileUtil.deleteFile(sbBaseFilePath.toString() + HmConst.MASTER_SQLITE);
			FileUtil.deleteFile(sbBaseFilePath.toString() + HmConst.OTHERS_SQLITE);
			FileUtil.deleteFile(sbBaseFilePath.toString() + HmConst.CUSTOMER_SQLITE);
			FileUtil.deleteFile(sbBaseFilePath.toString() + HmConst.RESERVATION_SQLITE);
			FileUtil.deleteFile(sbBaseFilePath.toString() + HmConst.SALES_SQLITE);

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		LOG.info("[executeTask]タスクのメイン処理を終了します。");

	}

	/**
	 * SQLiteファイル作成
	 * @param companyList
	 * @param compPath
	 * @param basePath
	 * @param isInit
	 * @throws IOException
	 */
	private void putCompanySqlite(List<CompanyDto> companyList, String compPath, String basePath, boolean isInit)
			throws IOException {

		if (isInit) {
			LOG.info("init.txtが存在する為、SQLiteの空ファイルを配備します。");
		}

		LOG.info("SQLiteファイルの複写を始めます。");

		// 顧客用のSQLiteファイルを取得
		File customer = new File(basePath + HmConst.CUSTOMER_SQLITE);

		// マスタ用のSQLiteファイルを取得
		File master = new File(basePath + HmConst.MASTER_SQLITE);

		// その他用のSQLiteファイルを取得
		File others = new File(basePath + HmConst.OTHERS_SQLITE);

		// 会社分繰り返す
		for (CompanyDto companyDto : companyList) {

			// 処理件数格納
			ArrayList<Boolean> processCnt = new ArrayList<Boolean>();

			String formatCompany = String.format(compPath, companyDto.getCompanyCd());

			// 出力ディレクトリパスチェック
			StringBuilder dest = new StringBuilder(formatCompany);
			dest.append(File.separator);
			dest.append(HmConst.PUT_SQLITE_DIRECTORY);

			File destFile = new File(dest.toString());

			if (!destFile.exists()) {
				// 無かったら作成
				destFile.mkdirs();
			}

			dest.append(File.separator);

			if (isInit) {
				// SQLite削除
				FileUtil.deleteUnderDirectory(dest.toString(), null);
				// 顧客用SQLiteファイルの複写
				processCnt.add(FileUtil.copyTransfer(customer.getAbsolutePath(), dest.toString()
						+ HmConst.CUSTOMER_SQLITE));
				// マスタSQLiteファイルの複写
				processCnt
						.add(FileUtil.copyTransfer(master.getAbsolutePath(), dest.toString() + HmConst.MASTER_SQLITE));
				// その他SQLiteファイルの複写
				processCnt
						.add(FileUtil.copyTransfer(others.getAbsolutePath(), dest.toString() + HmConst.OTHERS_SQLITE));
			} else {
				// 顧客用SQLiteファイルの複写
				processCnt.add(copyExists(customer.getAbsolutePath(), dest.toString() + HmConst.CUSTOMER_SQLITE));
				// マスタSQLiteファイルの複写
				processCnt.add(copyExists(master.getAbsolutePath(), dest.toString() + HmConst.MASTER_SQLITE));
				// その他SQLiteファイルの複写
				processCnt.add(copyExists(others.getAbsolutePath(), dest.toString() + HmConst.OTHERS_SQLITE));
			}

			// エラーがある場合
			if (processCnt.contains(true)) {
				LOG.error(String.format("ファイルの複写に失敗しました。店舗単位のSQLite初期は行いません。\t会社コード：%1$s\t会社名：%2$s",
						companyDto.getCompanyCd(), companyDto.getCoSyaMei()));
				continue;
			}

			// 店舗単位のディレクトリ作成
			putOfficeSqlite(processCnt, companyDto, basePath, formatCompany, isInit);

			int seccess = 0;
			int failed = 0;

			// 処理結果取得
			for (boolean isError : processCnt) {
				if (isError) {
					failed++;
				} else {
					seccess++;
				}
			}

			if (failed > 0) {
				LOG.warn(String.format("ファイル複写処理結果\t会社コード：%1$s\t成功：%2$s\t失敗：%3$s", companyDto.getCompanyCd(), seccess,
						failed));
			} else {
				LOG.info(String.format("ファイル複写処理結果\t会社コード：%1$s\t成功：%2$s\t失敗：%3$s", companyDto.getCompanyCd(), seccess,
						failed));
			}
		}

		LOG.info("SQLiteファイルの複写が終了しました。");

	}

	/**
	 * 店舗単位のSQLiteファイル複写処理
	 *
	 * @param processCnt
	 *            処理結果
	 * @param companyDto
	 *            会社DTO
	 * @param basePath
	 *            複写元ファイル格納パス
	 * @param compPath
	 *            会社コードディレクトリパス
	 */
	private void putOfficeSqlite(ArrayList<Boolean> processCnt, CompanyDto companyDto, String basePath,
			String compPath, boolean isInit) {

		// 店舗コードのリストを作成する
		List<OfficeDto> officeList = officeDao.selectByCoCd(companyDto.getCompanyCd());

		// 売上用のSQLiteファイルを取得
		File sales = new File(basePath + HmConst.SALES_SQLITE);

		// 予約用のSQLiteファイルを取得
		File reserve = new File(basePath + HmConst.RESERVATION_SQLITE);

		boolean isError = false;

		for (OfficeDto office : officeList) {

			// 出力ディレクトリパスチェック
			StringBuffer output = new StringBuffer(compPath);
			output.append(File.separator);
			output.append(HmConst.OFFICE_FOLDER_NAME);
			output.append(File.separator);
			output.append(office.getOfficeCd());
			output.append(File.separator);
			output.append(HmConst.PUT_SQLITE_DIRECTORY);

			if (isInit) {
				// 初期化の場合は削除
				FileUtil.deleteFile(output.toString());
			}

			File outputFile = new File(output.toString());
			if (!outputFile.exists()) {
				// 無かったら作成
				outputFile.mkdirs();
			}

			output.append(File.separator);

			if (sales.exists()) {

				// 売上用SQLiteファイルの複写
				isError = copyExists(sales.getAbsolutePath(), output.toString() + HmConst.SALES_SQLITE);

				if (isError) {
					LOG.error(String.format("売上用SQLiteファイルの複写に失敗しました。\t会社コード：%1$s\t会社名：%2$s\t店舗コード：%3$s\t店舗名：%4$s",
							companyDto.getCompanyCd(), companyDto.getCoSyaMei(), office.getOfficeCd(), office
									.getOfName()));
				}

			} else {
				LOG.info("売上用SQLiteファイルが存在しないので複写しません。");
				isError = false;
			}

			// 処理結果を格納
			processCnt.add(isError);

			if (reserve.exists()) {

				// 予約用SQLiteファイルの複写
				isError = copyExists(reserve.getAbsolutePath(), output.toString() + HmConst.RESERVATION_SQLITE);

				if (isError) {
					LOG.error(String.format("予約用SQLiteファイルの複写に失敗しました。\t会社コード：%1$s\t会社名：%2$s\t店舗コード：%3$s\t店舗名：%4$s",
							companyDto.getCompanyCd(), companyDto.getCoSyaMei(), office.getOfficeCd(), office
									.getOfName()));
				}

			} else {
				LOG.info("予約用SQLiteファイルが存在しないので複写しません。");
				isError = false;
			}

			// 処理結果を格納
			processCnt.add(isError);
		}
	}

	/**
	 * ファイルが無い場合は複写する
	 *
	 * @param src
	 * @param dest
	 * @return
	 */
	private boolean copyExists(String src, String dest) {
		if (!FileUtil.isExistFile(dest)) {
			// 顧客用SQLiteファイルの複写
			return FileUtil.copyTransfer(src, dest);
		} else {
			return false;
		}
	}

	/**
	 * データ注入処理
	 *
	 * @param exists
	 *            除外項目リスト
	 * @param companies
	 *            会社リスト
	 * @param tables
	 *            注入対象テーブル
	 * @param baseDate
	 *            バッチ起動日
	 * @param basePath
	 *            空DBファイルパス
	 * @param compPath
	 *            会社ディレクトリパス
	 * @param sqlite
	 *            SQLiteファイル名
	 * @param isOffice
	 *            店舗有無
	 * @param isInit
	 *            初期化有無
	 */
	private void dataInjection(LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> exists,
			List<CompanyDto> companies, String[] tables, Date baseDate, String basePath, String compPath,
			String sqlite, boolean isOffice, boolean isInit) {

		LOG.info(String.format("SQLiteファイルのデータ注入を開始します。\tファイル名：%1$s", sqlite));

		// 該当テーブル分繰り返す
		for (String table : tables) {

			// テーブル定義情報取得
			LinkedHashMap<String, String> tableInfo = getIngectionSql(exists, basePath, table);

			if (!tableInfo.isEmpty()) {

				// 該当テーブルの登録／更新SQLを作成する
				String sbColums = Arrays.toString(tableInfo.keySet().toArray(new String[0]));

				// マップのキーセット配列から文字列のみを取り出す
				sbColums = sbColums.substring(1, sbColums.length() - 1);
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(String.format("insert or replace into %1$s (", table));
				queryBuilder.append(sbColums);
				queryBuilder.append(") values (");
				queryBuilder.append(sbColums.toString().replaceAll("([^,]+)", "?"));
				queryBuilder.append(")");

				for (CompanyDto company : companies) {

					// 基点となる会社ディレクトリのパスを作成
					StringBuilder dest = new StringBuilder(String.format(compPath, company.getCompanyCd()));

					// 前回同期日時取得
					Date beforeDate = getSyncDate(company, compPath, table);

					if (isOffice) {

						// 店舗単位のSQL
						List<OfficeDto> offices = this.officeDao.selectByCoCd(company.getCompanyCd());

						dest.append(File.separator);
						dest.append(HmConst.OFFICE_FOLDER_NAME);
						dest.append(File.separator);
						dest.append("%1$s");
						dest.append(File.separator);
						dest.append(HmConst.PUT_SQLITE_DIRECTORY);
						dest.append(File.separator);
						dest.append(sqlite);

						for (OfficeDto office : offices) {

							String destOffice = String.format(dest.toString(), office.getOfficeCd());

							File destFile = new File(destOffice);
							if (!destFile.exists()) {
								LOG.warn(String
										.format("対象のSQLiteファイルが存在しません。該当会社は飛ばして後続の処理を継続します。\t会社コード：%1$s\t会社名：%2$s\t店舗コード：%3$s\t店舗名：%4$s",
												company.getCompanyCd(), company.getCoSyaMei(), office.getOfficeCd(),
												office.getOfName()));
								continue;
							}

							// 店舗単位のデータを注入
							injection(tableInfo, office.getCompanyCd(), office.getOfficeCd(), baseDate, beforeDate,
									queryBuilder.toString(), destOffice, sbColums, table, isInit);
						}

					} else {

						// 会社単位のSQL
						dest.append(File.separator);
						dest.append(HmConst.PUT_SQLITE_DIRECTORY);
						dest.append(File.separator);
						dest.append(sqlite);

						File destFile = new File(dest.toString());
						if (!destFile.exists()) {
							LOG.warn(String.format("対象のSQLiteファイルが存在しません。該当会社は飛ばして後続の処理を継続します。\t会社コード：%1$s\t会社名：%2$s",
									company.getCompanyCd(), company.getCoSyaMei()));
							continue;
						}

						// 会社単位のデータを注入
						injection(tableInfo, company.getCompanyCd(), null, baseDate, beforeDate, queryBuilder
								.toString(),
								dest.toString(), sbColums, table, isInit);
					}

				}
			}
		}

		LOG.info("SQLiteファイルのデータ注入が終了しました。");

	}

	/**
	 * SQLiteデータ注入用SQL作成
	 *
	 * @param existsList
	 *            除外項目リスト
	 * @param basePath
	 *            空DBファイルパス
	 * @param table
	 *            対象テーブル
	 * @return テーブル定義マップ キー値：カラム名、バリュー値：型名
	 */
	private LinkedHashMap<String, String> getIngectionSql(
			LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> existsList, String basePath, String table) {

		Connection localConnection = null;
		Statement localStmt = null;
		ResultSet localRest = null;

		File destFile = new File(basePath);

		// テーブル定義マップ
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();

		if (destFile.exists()) {

			// コネクション取得
			localConnection = SqliteJdbcManager.getConnection(basePath);

			// 除外対象カラム
			HashMap<String, PosNotSyncColumnDto> notSyncColumnMap = existsList.get(table);

			// 名称
			String name = null;

			// 型名
			String type = null;

			boolean isException = false;

			try {

				// テーブル定義取得用のステートメント作成
				localStmt = localConnection.createStatement();
				localRest = localStmt.executeQuery(String.format("pragma table_info('%1$s')", table));

				while (localRest.next()) {

					name = localRest.getString("name");
					type = localRest.getString("type");

					// 除外対象チェック（カラム名比較）
					if (notSyncColumnMap != null && notSyncColumnMap.containsKey(name)) {
						// 除外対象の場合、除外情報を取得
						PosNotSyncColumnDto posNotSyncColumnDto = notSyncColumnMap.get(name);
						if (posNotSyncColumnDto.getDownFlag()) {
							// 除外対象の場合はSQLに含めず continue
							continue;
						}
					}

					map.put(name, type);
				}

			} catch (SQLException e) {
				exceptionPrint(e);
				isException = true;
				LOG.error(String.format("テーブル定義取得用のマスタファイルアクセスに失敗しました。ファイル名：%1$s", destFile.getAbsolutePath()));
			} finally {
				cleanUp(localConnection, null, localStmt, localRest, destFile.getAbsolutePath(), isException);
			}

		} else {
			LOG.warn(String.format("対象のSQLiteファイルが存在しません。該当会社は飛ばして後続の処理を継続します。ファイル名：%1$s", destFile.getAbsolutePath()));
		}
		return map;
	}

	/**
	 * データ注入実行
	 *
	 * @param map
	 *            テーブル定義
	 * @param company
	 *            会社コード
	 * @param office
	 *            店舗コード
	 * @param baseDate
	 *            基準日
	 * @param beforeDate
	 *            前回同期日時
	 * @param bindQuery
	 *            実行SQL
	 * @param filePath
	 *            SQLiteファイルパス
	 * @param colums
	 *            選択列名
	 * @param table
	 *            対象テーブル名
	 * @param isInit
	 *            初期化有無
	 */
	private void injection(LinkedHashMap<String, String> map, Integer company, Integer office, Date baseDate,
			Date beforeDate, String bindQuery, String filePath, String colums, String table, boolean isInit) {

		// コネクション取得
		Connection localConnection = SqliteJdbcManager.getConnection(filePath);
		PreparedStatement localPtst = null;
		Statement localStmt = null;
		ResultSet localRtst = null;
		boolean isExeption = false;

		try {

			// バインドSQLを発行する
			localPtst = localConnection.prepareStatement(bindQuery);

			// 注入対象のデータ取得
			StringBuilder query = new StringBuilder(String.format("SELECT %1$s FROM %2$s", colums, table));

			if (map.containsKey("company_cd")) {
				// 会社コードあれば追加
				query.append(" WHERE company_cd = ? ");
			}
			if (office != null) {
				// 店舗コードあれば追加
				if (query.indexOf("WHERE") > 0) {
					query.append(" AND office_cd = ? ");
				} else {
					query.append(" WHERE office_cd = ? ");
				}
			}
			if (!isInit) {
				if (beforeDate != null && map.containsKey("upd_date")) {
					// 更新の場合は差分だけ取得
					if (query.indexOf("WHERE") > 0) {
						query.append(" AND upd_date >= ? and upd_date <= ?");
					} else {
						query.append(" WHERE upd_date >= ? and upd_date <= ?");
					}
				}
			}
			if (map.containsKey("reg_date")) {
				// 登録日時有無
				query.append(" ORDER BY reg_date LIMIT ? OFFSET ? ");
			} else {
				// 登録日時有無
				query.append(" LIMIT ? OFFSET ? ");
			}

			// 取得対象の件数
			int offset = 0;

			while (true) {

				List<Object> targetQuery = new ArrayList<Object>();

				if (map.containsKey("company_cd")) {
					// 会社コードあれば追加
					targetQuery.add(company);
				}
				if (office != null) {
					targetQuery.add(office);
				}
				if (!isInit) {
					if (beforeDate != null && map.containsKey("upd_date")) {
						targetQuery.add(beforeDate);
						targetQuery.add(baseDate);
					}
				}
				targetQuery.add(COMMIT_CNT);
				targetQuery.add(offset);

				// データの抽出
				List<CaseInsensitiveMap> transList = this.jdbcManager.selectBySql(CaseInsensitiveMap.class,
						query.toString(), targetQuery.toArray()).getResultList();

				if (transList == null || transList.isEmpty()) {
					// 検索結果を取得できない場合はブレイク
					break;
				}

				for (CaseInsensitiveMap record : transList) {

					short idx = 1;

					// カラム単位（型情報） ループ
					for (String colum : map.keySet()) {

						// カラム名
						String columnName = colum;

						// 値
						Object value = record.get(columnName.replace("_", ""));

						// 型
						String type = map.get(colum);

						// バインド判定
						decisionColum(localPtst, value, baseDate, columnName, type, idx);

						idx++;
					}

					// SQL実行
					localPtst.executeUpdate();

					// パラメタのクリア
					localPtst.clearParameters();

				}

				if (transList.size() > 0 && transList.size() != COMMIT_CNT) {
					localConnection.commit();
					break;
				} else {
					offset += COMMIT_CNT;
				}
			}

		} catch (SQLException se) {
			exceptionPrint(se);
			LOG.error(String.format("SQLiteファイルアクセスに失敗しました。ファイル名：%1$s", filePath));
			isExeption = true;
		} finally {
			cleanUp(localConnection, localPtst, localStmt, localRtst, filePath, isExeption);
		}
	}

	/**
	 * 同期日時取得処理
	 *
	 * @param company 会社コード
	 * @param compPath 会社パス
	 * @param table テーブル名
	 * @return 同期日時
	 */
	private Date getSyncDate(CompanyDto company, String compPath, String table) {

		LOG.info(String.format("同期日時取得処理を開始します。\t会社コード：%1$s\t会社名：%2$s\tテーブル名：%3$s",
				company.getCompanyCd(), company.getCoSyaMei(), table));

		// 基点となる会社ディレクトリのパスを作成
		StringBuilder dest = new StringBuilder(String.format(compPath, company.getCompanyCd()));

		// 会社単位のSQL
		dest.append(File.separator);
		dest.append(HmConst.PUT_SQLITE_DIRECTORY);
		dest.append(File.separator);
		dest.append(HmConst.OTHERS_SQLITE);

		Date synKeyDate = null;

		File destFile = new File(dest.toString());
		if (!destFile.exists()) {
			LOG.warn(String.format("対象のSQLiteファイルが存在しません。該当会社は飛ばして後続の処理を継続します。\t会社コード：%1$s\t会社名：%2$s",
					company.getCompanyCd(), company.getCoSyaMei()));
		} else {

			// コネクション取得
			Connection localConnection = SqliteJdbcManager.getConnection(destFile.getAbsolutePath());
			PreparedStatement localPtst = null;
			Statement localStmt = null;
			ResultSet localRtst = null;
			boolean isExeption = false;

			try {

				// バインドSQLを発行する
				localPtst = localConnection.prepareStatement("SELECT sync_key_date from pos_sync_table where table_name = ?");

				// 同期対象テーブル
				localPtst.setString(1, table);

				// フェッチサイズを1にする
				localPtst.setFetchSize(1);

				// SQL発行
				localRtst = localPtst.executeQuery();

				if (localRtst.next()) {
					synKeyDate = GrDate.strToDate(localRtst.getString(1));
				}

			} catch (Exception se) {
				exceptionPrint(se);
				LOG.error(String.format("SQLiteファイルアクセスに失敗しました。ファイル名：%1$s", destFile.getAbsolutePath()));
				isExeption = true;
			} finally {
				cleanUp(localConnection, localPtst, localStmt, localRtst, destFile.getAbsolutePath(), isExeption);
			}
		}

		LOG.info(String.format("同期日時取得処理を終了します。\t会社コード：%1$s\t会社名：%2$s\tテーブル名：%3$s\t同期日時：%4$s",
				company.getCompanyCd(), company.getCoSyaMei(), table, synKeyDate));
		return synKeyDate;
	}

	/**
	 * 更新済み設定処理
	 *
	 * @param companies
	 *            会社リスト
	 * @param baseDate
	 *            バッチ起動日
	 * @param basePath
	 *            空DBファイルパス
	 * @param compPath
	 *            会社ディレクトリパス
	 */
	private void syncEnd(List<CompanyDto> companies, Date baseDate, String compPath) {

		LOG.info("同期済み状態設定を開始します。");

		for (CompanyDto company : companies) {

			// 基点となる会社ディレクトリのパスを作成
			StringBuilder dest = new StringBuilder(String.format(compPath, company.getCompanyCd()));

			// 会社単位のSQL
			dest.append(File.separator);
			dest.append(HmConst.PUT_SQLITE_DIRECTORY);
			dest.append(File.separator);
			dest.append(HmConst.OTHERS_SQLITE);

			File destFile = new File(dest.toString());
			if (!destFile.exists()) {
				LOG.warn(String.format("対象のSQLiteファイルが存在しません。該当会社は飛ばして後続の処理を継続します。\t会社コード：%1$s\t会社名：%2$s",
						company.getCompanyCd(), company.getCoSyaMei()));
				continue;
			}

			// コネクション取得
			Connection localConnection = SqliteJdbcManager.getConnection(destFile.getAbsolutePath());
			PreparedStatement localPtst = null;
			Statement localStmt = null;
			ResultSet localRtst = null;
			boolean isExeption = false;

			try {

				// バインドSQLを発行する
				localPtst = localConnection
						.prepareStatement("UPDATE pos_sync_table set upd_user = ?, upd_date = ?, sync_key_date = ? where table_name = ?");

				// マスタ
				for (String arg : SQLITE_FOR_COMPANY_MASTER) {
					syncEndUpdate(localPtst, baseDate, arg);
				}
				// その他
				for (String arg : SQLITE_FOR_COMPANY_OTERS) {
					syncEndUpdate(localPtst, baseDate, arg);
				}
				// 顧客
				for (String arg : SQLITE_FOR_COMPANY_KOKYAKU) {
					syncEndUpdate(localPtst, baseDate, arg);
				}
				// 予約
				for (String arg : SQLITE_FOR__OFFICE_RESERVATION) {
					syncEndUpdate(localPtst, baseDate, arg);
				}
				// 売上
				for (String arg : SQLITE_FOR_OFFICE_SALES) {
					syncEndUpdate(localPtst, baseDate, arg);
				}

				// コミット
				localConnection.commit();

			} catch (SQLException se) {
				exceptionPrint(se);
				LOG.error(String.format("SQLiteファイルアクセスに失敗しました。ファイル名：%1$s", destFile.getAbsolutePath()));
				isExeption = true;
			} finally {
				cleanUp(localConnection, localPtst, localStmt, localRtst, destFile.getAbsolutePath(), isExeption);
			}
		}

		LOG.info("同期済み状態設定が終了しました。");

	}

	/**
	 * 終了共通処理
	 *
	 * @param destFile
	 * @param localConnection
	 * @param localPtst
	 * @param localStmt
	 * @param localRtst
	 * @param isExeption
	 */
	private void cleanUp(Connection localConnection, PreparedStatement localPtst, Statement localStmt, ResultSet localRtst, String destFile, boolean isExeption) {
		try {
			if (isExeption && localConnection != null) {
				if (localPtst != null) {

					ParameterMetaData meta = localPtst.getParameterMetaData();

					StringBuffer sql = new StringBuffer();

					for (int idx = 0; idx < meta.getParameterCount(); idx++) {
						sql.append(meta.getParameterClassName(idx));
					}
					LOG.error(String.format("失敗した実行SQL\r\n%1$s", sql.toString()));
				}
				localConnection.rollback();
			}
			if (localRtst != null) {
				localRtst.close();
			}
			if (localStmt != null) {
				localStmt.close();
			}
			if (localPtst != null) {
				localPtst.close();
			}
			if (localConnection != null) {
				localConnection.close();
			}
		} catch (SQLException ex) {
			exceptionPrint(ex);
			LOG.error(String.format("SQLiteのクローズに失敗しました。ファイル名：%1$s", destFile));
		}
	}

	/**
	 * 同期テーブル更新処理
	 *
	 * @param localPtst ステートメント
	 * @param baseDate バッチ起動日
	 * @param table 対象テーブル
	 * @throws SQLException
	 */
	private void syncEndUpdate(PreparedStatement localPtst, Date baseDate, String table) throws SQLException {

		short idx = 1;

		// バッチユーザー
		localPtst.setString(idx, HmConst.BATCH_SYSTEM_USERID);
		idx++;

		// 更新日
		localPtst.setString(idx, CONV_SQLITE_DATE.format(baseDate));
		idx++;

		// 同期日時はバッチ起動日
		localPtst.setString(idx, CONV_SQLITE_DATE.format(baseDate));
		idx++;

		// 同期対象テーブル
		localPtst.setString(idx, table);
		idx++;

		// SQL実行
		localPtst.executeUpdate();

		// パラメタのクリア
		localPtst.clearParameters();

	}

	/**
	 * バインド
	 *
	 * @param prstmt
	 *            プリペアードステートメント
	 * @param value
	 *            バインド変数値
	 * @param baseDate
	 *            バッチ起動日
	 * @param idx
	 *            バインド変数インデックス
	 * @param type
	 *            バインド変数型
	 * @throws SQLException
	 */
	private void decisionColum(PreparedStatement prstmt, Object value, Date baseDate, String colum, String type, int idx)
			throws SQLException {

		if ("sync_key_date".equals(colum)) {
			// 同期日時はバッチ起動日を設定
			prstmt.setString(idx, CONV_SQLITE_DATE.format(baseDate));
		} else if ("sync_kbn".equals(colum)) {
			// 同期区分は同期済み
			prstmt.setString(idx, HmSyncConst.SYNC_KBN_COMP);
		} else if ("integer".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.INTEGER);
			} else if (value instanceof Long) {
				prstmt.setLong(idx, (Long) value);
			} else {
				prstmt.setInt(idx, (Integer) value);
			}
		} else if ("bigint".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.BIGINT);
			} else if (value instanceof Long) {
				prstmt.setLong(idx, (Long) value);
			} else {
				prstmt.setLong(idx, (Long) value);
			}
		} else if ("real".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.FLOAT);
			} else if (value instanceof Double) {
				prstmt.setDouble(idx, (Double) value);
			} else {
				prstmt.setFloat(idx, (Float) value);
			}
		} else if ("text".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.VARCHAR);
			} else {
				prstmt.setString(idx, String.valueOf(value));
			}
		} else if ("date".equals(type) || "datetime".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.DATE);
			} else {
				prstmt.setString(idx, CONV_SQLITE_DATE.format(value));
			}
		} else if ("bool".equals(type)) {
			if (value == null) {
				prstmt.setNull(idx, Types.BOOLEAN);
			} else {
				prstmt.setBoolean(idx, (Boolean) value);
			}
		} else {
			LOG.error(String.format("バインドできない型が指定されました。\tカラム名：%1$s\t値：%2$s\t型：%3$s\t", colum, value, type));
			throw new IllegalArgumentException("バインドできない型が指定されました");
		}
	}

	/**
	 * 同期対象外カラムリスト取得
	 */
	private LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> getPosNotSyncColumnList() {

		// テーブル単位 HashMap
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> hashMapTable = new LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>>();

		// 同期対象外カラムリスト取得
		List<PosNotSyncColumnDto> posNotSyncColumnDtoList = this.posNotSyncColumnDao.selectAll();
		for (PosNotSyncColumnDto posNotSyncColumnDto : posNotSyncColumnDtoList) {

			// カラム単位 HashMap
			LinkedHashMap<String, PosNotSyncColumnDto> hashMapColumn = new LinkedHashMap<String, PosNotSyncColumnDto>();
			hashMapColumn.put(posNotSyncColumnDto.getColumnName(), posNotSyncColumnDto);

			if (hashMapTable.containsKey(posNotSyncColumnDto.getTableName()) == false) {

				hashMapTable.put(posNotSyncColumnDto.getTableName(), hashMapColumn);

			} else {

				HashMap<String, PosNotSyncColumnDto> temp = hashMapTable.get(posNotSyncColumnDto.getTableName());
				temp.putAll(hashMapColumn);

			}
		}

		return hashMapTable;
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		LOG.error("############################################################");
		LOG.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			LOG.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		LOG.error("############################################################");
	}

}
