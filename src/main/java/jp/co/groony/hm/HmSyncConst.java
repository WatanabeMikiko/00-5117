package jp.co.groony.hm;

import java.util.HashMap;

/**
 * android POS 同期処理に関する定数保持クラス
 *
 * @author t.ootsubo
 *
 */
public class HmSyncConst {

// 上り処理 サーバ側処理結果 ステータス ################################################################
	/**
	 * 上り処理 サーバ側コミットステータス（成功）
	 */
	public static final String SRV_COMMIT_STATUS_COMP = "1";

	/**
	 * 上り処理 サーバ側コミットステータス（失敗）
	 */
	public static final String SRV_COMMIT_STATUS_ERROR = "2";


// 同期区分 ############################################################################################
	/**
	 * 同期区分（同期済み）
	 */
	public static final String SYNC_KBN_COMP = "0";

	/**
	 * 同期区分（要インサート）
	 */
	public static final String SYNC_KBN_INSERT = "1";

	/**
	 * 同期区分（要アップデート）
	 */
	public static final String SYNC_KBN_UPDATE = "2";

// SQLite データ型 #####################################################################################
	/**
	 * POS側 [SQlite] DB 数値データ型名格納 HashMap
	 */
	public static final HashMap<String, String> NUMERIC_TYPE_MAP = new HashMap<String, String>() {
    	{
    	  put("integer", "integer");
    	  put("real", "real");
    	  put("double", "double");
    	  put("float", "float");
    	  put("numeric", "numeric");
    	}
    };

// アプリケーションログ アップロード処理関連 ###########################################################
    /**
	 * アップロード処理ステータス（成功）
	 */
	public static final String LOG_UPLOAD_STATUS_COMP = "1";

	/**
	 * アップロード処理ステータス（失敗）
	 */
	public static final String LOG_UPLOAD_STATUS_ERROR = "2";

	/**
	 * ログ格納ディレクトリ名
	 */
	public static final String DIR_NAME_LOG_ANDROID_POS = "log_android_pos";

// レシートロゴ ダウンロード処理関連 ###################################################################
    /**
	 * ダウンロード処理ステータス（成功）
	 */
	public static final String LOGO_DOWNLOAD_STATUS_COMP = "1";

	/**
	 * ダウンロード処理ステータス（失敗）
	 */
	public static final String LOGO_DOWNLOAD_STATUS_ERROR = "2";

	/**
	 * ダウンロード処理ステータス（画像が存在しない）
	 */
	public static final String LOGO_DOWNLOAD_STATUS_NOT_FOUND = "3";

// 下り終了処理 サーバ側処理結果 ステータス ############################################################
	/**
	 * 下り終了処理 サーバ側ステータス（成功）
	 */
	public static final String SYNC_DOWN_END_STATUS_COMP = "1";

	/**
	 * 上り終了処理 サーバ側ステータス（失敗）
	 */
	public static final String SYNC_DOWN_END_STATUS_ERROR = "2";

// SQLite ダウンロード処理関連 ###################################################################
	    /**
		 * ダウンロード処理ステータス（成功）
		 */
		public static final String SQLITE_DOWNLOAD_STATUS_COMP = "1";

		/**
		 * ダウンロード処理ステータス（失敗）
		 */
		public static final String SQLITE_DOWNLOAD_STATUS_ERROR = "2";

		/**
		 * ダウンロード処理ステータス（圧縮に失敗）
		 */
		public static final String SQLITE_DOWNLOAD_STATUS_NOT_FOUND = "3";

		/**
		 * ダウンロード処理ステータス（他端末が同期中）
		 */
		public static final String SQLITE_DOWNLOAD_STATUS_SYNC = "4";

}