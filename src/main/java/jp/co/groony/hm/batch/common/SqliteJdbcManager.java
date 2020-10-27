package jp.co.groony.hm.batch.common;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * SQLite用のJDBCマネージャクラス
 */
public class SqliteJdbcManager {

	/**
	 * JDBCドライバのライブラリ
	 */
	private static final String SQLITE_LIB = "org.sqlite.JDBC";

	/**
	 * SQLiteのコネクションを取得する。
	 * <p/>
	 * 速度が遅くなるのでオートコミットはしない。
	 *
	 * @param path
	 *            SQLiteのファイル名をフルパスで指定する
	 * @return コネクション
	 */
	public static Connection getConnection(String path) {
		Connection connection = null;
		try {
			Class.forName(SQLITE_LIB);
			connection = DriverManager.getConnection(String.format("jdbc:sqlite:%1$s", path));
			connection.setAutoCommit(false);
		} catch (Exception e) {
			connection = null;
		}
		return connection;
	}

}
