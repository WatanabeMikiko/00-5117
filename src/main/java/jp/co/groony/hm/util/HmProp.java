package jp.co.groony.hm.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import jp.co.groony.hm.HmConst;

/**
 * プロパティファイルクラス
 * ※本クラスはS2コンポーネントとしては扱いません。自前でNEWして使ってください。
 * @author T.Anzawa
 *
 */
public class HmProp {

	/**
	 * プロパティファイルのパス
	 */
	private String propPath;

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String FQDN_NAME = "FQDN_NAME";

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String MAIL_NAME = "MAIL_NAME";

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String MAIL_DOMAIN = "MAIL_DOMAIN";

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String ENV_PASSWD = "ENV_PASSWD";

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String SSH_PORT = "SSH_PORT";

	/**
	 * 環境依存プロパティ記述除去対応キーワード
	 */
	private final String DB_VERSION = "DB_VERSION";

	/******** メソッド ********/

	/**
	 * デフォルトコンストラクタ
	 */
	public HmProp() {
		super();
		this.propPath = HmConst.HM_PROP_PATH;
	}

	/**
	 * コンストラクタ
	 * @param propPath : プロパティファイルを指定
	 */
	public HmProp(String propPath) {
		super();
		this.propPath = propPath;
	}

	/**
	 * プロパティファイルの設定値取得（int型）
	 * @param key	   プロパティのキー名
	 * @throws IOException
	 */
	public int rPropInt( String key ) throws IOException
	{
		int result;

   		InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream( this.propPath );

   		// プロパティのオブジェクト
   		Properties pro = new Properties();

   		// プロパティファイルからキーと値のリストを読み込む
   		pro.load( inputStream );

   		// 設定されている値を取得
   		result = Integer.parseInt(pro.getProperty( key ));

   		// 一応閉じる
   		inputStream.close();

    	return result;
	}

	/**
	 * プロパティファイルの設定値取得（String型）
	 * @param key	   プロパティのキー名
	 * @throws IOException
	 */
	public String rPropStr( String key ) throws IOException
	{
		String result = null;

		InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream( this.propPath );

		// プロパティのオブジェクト
		Properties pro = new Properties();

		// プロパティファイルからキーと値のリストを読み込む
		pro.load( inputStream );

		// 設定されている値を取得
		result = String.valueOf(pro.getProperty( key ));

		// 一応閉じる
		inputStream.close();

		// 環境依存プロパティ記述除去対応 1 : FQDN_NAME
		String replace_word1 = System.getenv(FQDN_NAME);
		if (replace_word1 != null && !replace_word1.isEmpty()) {
			result = result.replace(FQDN_NAME.toUpperCase(), replace_word1);
			result = result.replace(FQDN_NAME.toLowerCase(), replace_word1);
		}

		// 環境依存プロパティ記述除去対応 2 : MAIL_NAME
		String replace_word2 = System.getenv(MAIL_NAME);
		if (replace_word2 != null && !replace_word2.isEmpty()) {
			result = result.replace(MAIL_NAME.toUpperCase(), replace_word2);
			result = result.replace(MAIL_NAME.toLowerCase(), replace_word2);
		}

		// 環境依存プロパティ記述除去対応 3 : MAIL_DOMAIN ※hmtlのみで使用
		String replace_word3 = System.getenv(MAIL_DOMAIN);
		if (replace_word3 != null && !replace_word3.isEmpty()) {
			result = result.replace(MAIL_DOMAIN.toUpperCase(), replace_word3);
			result = result.replace(MAIL_DOMAIN.toLowerCase(), replace_word3);
		}

		// 環境依存プロパティ記述除去対応 4 : ENV_PASSWD ※hmmaのみで使用
		String replace_word4 = System.getenv(ENV_PASSWD);
		if (replace_word4 != null && !replace_word4.isEmpty()) {
			result = result.replace(ENV_PASSWD.toUpperCase(), replace_word4);
			result = result.replace(ENV_PASSWD.toLowerCase(), replace_word4);
		}

		// 環境依存プロパティ記述除去対応 5 : SSH_PORT ※hmmaのみで使用
		String replace_word5 = System.getenv(SSH_PORT);
		if (replace_word5 != null && !replace_word5.isEmpty()) {
			result = result.replace(SSH_PORT.toUpperCase(), replace_word5);
			result = result.replace(SSH_PORT.toLowerCase(), replace_word5);
		}

		// 環境依存プロパティ記述除去対応 6 : DB_VERSION
		String replace_word6 = System.getenv(DB_VERSION);
		if (replace_word6 != null && !replace_word6.isEmpty()) {
			result = result.replace(DB_VERSION.toUpperCase(), replace_word6);
			result = result.replace(DB_VERSION.toLowerCase(), replace_word6);
		}

		return result;
	}

	/**
	 * プロパティファイルの設定値取得（long型）
	 * @param key	   プロパティのキー名
	 * @throws IOException
	 */
	public long rPropLong( String key ) throws IOException
	{
		long result;

   		InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream( this.propPath );

   		// プロパティのオブジェクト
   		Properties pro = new Properties();

   		// プロパティファイルからキーと値のリストを読み込む
   		pro.load( inputStream );

   		// 設定されている値を取得
   		result = Long.parseLong(pro.getProperty( key ));

   		// 一応閉じる
   		inputStream.close();

    	return result;
	}


	/**
	 * @return propPath
	 */
	public String getPropPath() {
		return propPath;
	}

}
