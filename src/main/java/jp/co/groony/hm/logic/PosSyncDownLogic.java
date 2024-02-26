package jp.co.groony.hm.logic;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.seasar.extension.jdbc.IterationCallback;
import org.seasar.extension.jdbc.IterationContext;
import org.seasar.extension.jdbc.JdbcManager;
import org.seasar.framework.util.CaseInsensitiveMap;

import jp.co.groony.hm.dao.PosNotSyncColumnDao;
import jp.co.groony.hm.dao.PosSyncDownTempDao;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.PosNotSyncColumnDto;
import jp.co.groony.hm.dto.PosSyncDataDto;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.hm.dto.PosSyncDownTempDto;
import jp.co.groony.hm.dto.PosSyncTableDto;
import net.arnx.jsonic.JSON;

/**
 * 同期処理（下り）ロジック
 * @author shirokawa
 */
public class PosSyncDownLogic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/

	/**
	 * 同期モード 一括同期
	 */
	public static final String SYNC_MODE_KBN_ONCE = "1";
	/**
	 * 同期モード 分割同期
	 */
	public static final String SYNC_MODE_KBN_MULTIPLE = "2";
	/**
	 * 同期モード 分割不可
	 */
	public static final String SYNC_MODE_KBN_NOT_MULTIPLE = "3";

	/**
	 * 一時テーブル名
	 */
	public static final String TEMP_TABLE_NAME = "pos_sync_down_temp_c{companyCd}_o{officeCd}_t{termId}";

	/**
	 * 同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_DATA_SQL =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"{tableName} tbl " +
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

	/**
	 * 顧客マスタ＋顧客所属店舗マッピング同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"{tableName} tbl " +
		"INNER JOIN kokyaku_office_mapping km USING(company_cd, kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

	/**
	 * 販売済コースチケット＋顧客所属店舗マッピング同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_SALES_COURSE_TICKETS_KOKYAKU_MAPPING_DATA_SQL =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"sales_course_tickets tbl " +
		"INNER JOIN kokyaku ON (kokyaku.company_cd = tbl.company_cd and kokyaku.kya_kaiin_no = tbl.kaiin_no) " +
		"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

	/**
	 * 販売済コースチケット明細＋顧客所属店舗マッピング同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_SALES_COURSE_TICKETS_DETAILS_KOKYAKU_MAPPING_DATA_SQL =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"sales_course_tickets_details tbl " +
		"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
		"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
		"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

	/**
	 * 販売済コースチケット明細(会計前保存用)＋顧客所属店舗マッピング同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_SALES_COURSE_TICKETS_DETAILS_TMP_KOKYAKU_MAPPING_DATA_SQL =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"sales_course_tickets_details_tmp tbl " +
		"INNER JOIN sales_course_tickets sct ON (sct.company_cd = tbl.company_cd and sct.office_cd = tbl.office_cd and sct.term_id = tbl.term_id and sct.sales_course_tickets_no = tbl.sales_course_tickets_no) " +
		"INNER JOIN kokyaku ON (kokyaku.company_cd = sct.company_cd and kokyaku.kya_kaiin_no = sct.kaiin_no) " +
		"INNER JOIN kokyaku_office_mapping km ON (km.company_cd = kokyaku.company_cd and km.kokyaku_cd = kokyaku.kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

	/**
	 * 施術間隔管理＋顧客所属店舗マッピング同期対象データ取得SQL
	 */
	private static final String SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL2 =
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"{tableName} tbl " +
		"INNER JOIN kokyaku_office_mapping km USING(company_cd, kaiin_no) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > ? " +
				"AND " +
				"tbl.sync_key_date <= ? " +
			") ";

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;

	/**
	 * POS同期対象外項目テーブル Dao
	 */
	public PosNotSyncColumnDao posNotSyncColumnDao;

	/**
	 * POS同期（下り）一時テーブルDAO
	 */
	public PosSyncDownTempDao posSyncDownTempDao;

	/**
	 * S2JDBC JdbcManager
	 */
	public JdbcManager jdbcManager;

	/**
	 * ユーザートランザクション
	 */
	private UserTransaction userTransaction = null;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * POS端末に反映する対象データの同期データを生成する。
	 *  一括同期用
	 * @param psdm
	 * @return
	 * @throws Exception
	 */
	public SyncData createSyncData( final PosSyncDownManagementDto psdm ) throws Exception {

		// 同期対象外カラムリスト取得
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap = this.getPosNotSyncColumnList();

		// 【登録・更新】同期データ作成ロジック（一括同期）
		CreateSyncDataLogic logicUpdate = new CreateSyncDataLogic(psdm.getTableName());
		// 【登録・更新】各テーブル単位 同期対象データ取得
		logicUpdate = (CreateSyncDataLogic)this.createData(psdm.getCompanyCd(), psdm.getOfficeCd(), psdm.getSyncKeyDateStart(), psdm.getSyncKeyDateEnd(), psdm.isCompanyFlag(), psdm.isOfficeFlag(), logicUpdate, posNotSyncColumnHashMap, psdm.isKokyakuOfficeSearchFlag(), psdm.isFirstSyncFlag());
		// 【登録・更新】JSONデータ生成
		PosSyncDataDto syncDataDtoUpdate = logicUpdate.getPosSyncDataDto();
		syncDataDtoUpdate.setSyncDate( this.formatTimestampStr( psdm.getSyncKeyDateEnd().toString() ) );

		// 【削除】同期データ作成ロジック（一括同期）
		CreateSyncDataLogic logicDelete = new CreateSyncDataLogic(psdm.getDelHistoryTableName());
		// 【削除】各テーブル単位 同期対象データ取得
		logicDelete = (CreateSyncDataLogic)this.createData(psdm.getCompanyCd(), psdm.getOfficeCd(), psdm.getSyncKeyDateStart(), psdm.getSyncKeyDateEnd(), psdm.isCompanyFlag(), psdm.isOfficeFlag(), logicDelete, posNotSyncColumnHashMap, psdm.isKokyakuOfficeSearchFlag(), psdm.isFirstSyncFlag());
		// 【削除】JSONデータ生成
		PosSyncDataDto syncDataDtoDelete = logicDelete.getPosSyncDataDto();
		syncDataDtoDelete.setSyncDate( this.formatTimestampStr( psdm.getSyncKeyDateEnd().toString() ) );

		return new SyncData(syncDataDtoUpdate, syncDataDtoDelete);

	}

	/**
	 * 一時テーブルを作成する
	 *  分割同期用
	 * @param psdm
	 * @return
	 * @throws Exception
	 */
	public PosSyncDownManagementDto createTempTable(PosSyncDownManagementDto psdm, UserTransaction userTransaction) throws Exception{

		this.userTransaction = userTransaction;

		if(this.userTransaction != null) {
			if(Status.STATUS_ACTIVE != this.userTransaction.getStatus()){
				this.userTransaction.begin();
			}
		}

		//一時テーブル名
		String tempTableName = this.createTempTableName(psdm.getCompanyCd(), psdm.getOfficeCd(), psdm.getTermId());

		//一時テーブルが存在する場合消す
		if(this.posSyncDownTempDao.selectExistTable(tempTableName)){
			this.posSyncDownTempDao.removeTempTable(tempTableName);
		}

		//一時テーブルを作成する
		this.posSyncDownTempDao.createTempTable(tempTableName);

		// 同期対象外カラムリスト取得
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap = this.getPosNotSyncColumnList();

		// 【登録・更新】同期データ作成ロジック（分割同期）
		CreateTempTableLogic logicUpdate = new CreateTempTableLogic(psdm.getTableName(), tempTableName, psdm.getSyncDownLimit(), 0, 0, 0, false);
		// 【登録・更新】各テーブル単位 同期対象データ取得 + 一時テーブルにインサート
		logicUpdate = (CreateTempTableLogic)this.createData(psdm.getCompanyCd(), psdm.getOfficeCd(), psdm.getSyncKeyDateStart(), psdm.getSyncKeyDateEnd(), psdm.isCompanyFlag(), psdm.isOfficeFlag(), logicUpdate, posNotSyncColumnHashMap, psdm.isKokyakuOfficeSearchFlag(), psdm.isFirstSyncFlag());
		// 【登録・更新】JSONデータ生成
		PosSyncDataDto syncDataDtoUpdate = logicUpdate.getPosSyncDataDto();
		syncDataDtoUpdate.setSyncDate( this.formatTimestampStr( psdm.getSyncKeyDateEnd().toString() ) );

		// 【削除】同期データ作成ロジック（一括同期） 各種カウンタ値は登録・更新のロジックから引き継ぐ
		CreateTempTableLogic logicDelete = new CreateTempTableLogic(psdm.getDelHistoryTableName(), tempTableName, psdm.getSyncDownLimit(), logicUpdate.getSyncDataOrder(), logicUpdate.getSyncCount(), logicUpdate.getLimitCount(), true);
		// 【削除】各テーブル単位 同期対象データ取得 + 一時テーブルにインサート
		logicDelete = (CreateTempTableLogic)this.createData(psdm.getCompanyCd(), psdm.getOfficeCd(), psdm.getSyncKeyDateStart(), psdm.getSyncKeyDateEnd(), psdm.isCompanyFlag(), psdm.isOfficeFlag(), logicDelete, posNotSyncColumnHashMap, psdm.isKokyakuOfficeSearchFlag(), psdm.isFirstSyncFlag());
		// 【削除】JSONデータ生成
		PosSyncDataDto syncDataDtoDelete = logicDelete.getPosSyncDataDto();
		syncDataDtoDelete.setSyncDate( this.formatTimestampStr( psdm.getSyncKeyDateEnd().toString() ) );

		//一時テーブル名を設定する
		psdm.setTempTableName(tempTableName);
		//同期回数に同期回数の最終値を設定
		psdm.setSyncCount(logicDelete.getSyncCount());
		//【登録・更新】データ（実データ抜き）のJSONエンコードして設定する
		psdm.setSyncDataUpdate(this.jsonEncodeSyncDataDto(syncDataDtoUpdate));
		//【削除】データ（実データ抜き）のJSONエンコードして設定する
		psdm.setSyncDataDelete(this.jsonEncodeSyncDataDto(syncDataDtoDelete));
		//一時テーブル準備完了フラグにtrueを設定
		psdm.setTempTableReadyFlag(true);

		if(this.userTransaction != null) {
			this.userTransaction.commit();
		}

		return psdm;

	}

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 同期対象データを作成
	 * @param tableName
	 * @param companyCd
	 * @param officeCd
	 * @param syncTermStart
	 * @param syncTermEnd
	 * @param companyFlag
	 * @param officeFlag
	 * @param logic
	 * @param posNotSyncColumnHashMap
	 * @return
	 */
	private CreateBaseLogic createData(
			final Integer companyCd, final Integer officeCd, final Timestamp syncTermStart, final Timestamp syncTermEnd, final boolean companyFlag, final boolean officeFlag,
			CreateBaseLogic logic, final LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap, boolean kokyakuOfficeSearchFlag, final boolean firstSyncFlag){

		String tableName = logic.getTableName();

		//初回同期の場合は削除データ（テーブル名が_del_historyで終わる）同期を行わない
		if(firstSyncFlag && tableName.endsWith("_del_history")) {
			return logic;
		}

		//テーブル情報（カラムの型情報）取得
		List<CaseInsensitiveMap> tableInfoMapList = this.getPosSyncTypeList(tableName);

		//同期対象データ取得SQL作成
		String sql = SELECT_POS_SYNC_DATA_SQL;

		// 顧客マスタを店舗に限定する対応
		if (kokyakuOfficeSearchFlag) {
			if (tableName.equals("kokyaku")) {
				sql = SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL;
			} else if (tableName.equals("kokyaku_member_rank")) {
				sql = SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL;
			} else if (tableName.equals("kokyaku_rezept")) {
				sql = SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL;
			} else if (tableName.equals("medical_interval_manage")) {
				sql = SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL2;
			} else if (tableName.equals("sales_course_tickets")) {
				sql = SELECT_POS_SYNC_SALES_COURSE_TICKETS_KOKYAKU_MAPPING_DATA_SQL;
			} else if (tableName.equals("sales_course_tickets_details")) {
				sql = SELECT_POS_SYNC_SALES_COURSE_TICKETS_DETAILS_KOKYAKU_MAPPING_DATA_SQL;
			} else if (tableName.equals("sales_course_tickets_details_tmp")) {
				sql = SELECT_POS_SYNC_SALES_COURSE_TICKETS_DETAILS_TMP_KOKYAKU_MAPPING_DATA_SQL;
			}

			// kokyaku_del_history は全部落とさないと、POSで予約登録＋サーバで顧客削除の場合に顧客が残る
//			if (tableName.equals("kokyaku_del_history")) {
//				sql = SELECT_POS_SYNC_KOKYAKU_MAPPING_DATA_SQL.replace("kokyaku_office_mapping", "kokyaku_office_mapping_del_history");
//			}
		}

		sql = sql.replace("{tableName}", tableName);
		if(companyFlag){
			sql += "AND tbl.company_cd = " + companyCd.toString() + " ";
		}
		if(officeFlag){
			sql += "AND tbl.office_cd = " + officeCd.toString() + " ";
		}
		if (kokyakuOfficeSearchFlag
				&& ( tableName.equals("kokyaku")
						|| tableName.equals("kokyaku_member_rank")
						|| tableName.equals("kokyaku_rezept")
						|| tableName.equals("medical_interval_manage")
						|| tableName.equals("sales_course_tickets")
						|| tableName.equals("sales_course_tickets_details")
						|| tableName.equals("sales_course_tickets_details_tmp"))) {
			sql += "AND km.office_cd = " + officeCd.toString() + " ";
		}

		CreateBaseLogic retlogic = this.jdbcManager
			.selectBySql(CaseInsensitiveMap.class, sql,syncTermStart, syncTermEnd)
			.iterate(new PosSyncDataIterationCallback(logic, tableName, posNotSyncColumnHashMap, tableInfoMapList));

		//件数が0件の場合nullが返るのでその場合は、引数のロジックを返すようにする
		if(retlogic != null){
			return retlogic;
		}else{
			return logic;
		}

	}

	/**
	 * 一時テーブル名を作成する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @return
	 */
	private String createTempTableName(Integer companyCd, Integer officeCd, String termId){

		String tempTableName = PosSyncDownLogic.TEMP_TABLE_NAME;

		tempTableName = tempTableName.replace("{companyCd}", Integer.valueOf(companyCd).toString());
		tempTableName = tempTableName.replace("{officeCd}", Integer.valueOf(officeCd).toString());
		tempTableName = tempTableName.replace("{termId}", termId);

		return tempTableName;
	}

	/**
	 * 日時の書式を変換（time zoneを除外）して文字列として返す
	 *
	 * @param String
	 * @return
	 */
	private String formatTimestampStr( String timestampStr ) {

		String[] strs  =timestampStr.split("\\+");

		// ミリ秒以下を3桁固定に整形する。
		String[] parts = strs[0].split( "\\." );
		if( parts.length == 1 ) {
			return strs[0] + ".000";
		} else if( parts[1].length() == 1 ) {
			return parts[0] + "." + parts[1] + "00";
		} else if( parts[1].length() == 2 ) {
			return parts[0] + "." + parts[1] + "0";
		} else {
			return parts[0] + "." + parts[1];
		}
	}

	/**
	 * android POS 同期データ格納 DTOをJSONエンコードする
	 * @param syncDataDto
	 * @return
	 */
	public String jsonEncodeSyncDataDto(PosSyncDataDto syncDataDto){

		HashMap<String,Object> encodeData = new HashMap<String,Object>();

		//テーブル名
		encodeData.put("tableName", syncDataDto.getTableName());

		//同期時刻
		encodeData.put("syncDate", syncDataDto.getSyncDate());

		//カラム名格納リスト
		encodeData.put("columnList", syncDataDto.getColumnList());

		//カラム型格納リスト
		encodeData.put("typeList", syncDataDto.getTypeList());

		//データ格納リスト
		encodeData.put("allDataList", syncDataDto.getAllDataList());

		return JSON.encode(encodeData);
	}

	/**
	 * android POS 同期データ格納 DTOをJSONデコードする
	 * @param jsonData
	 * @return
	 */
	public PosSyncDataDto jsonDecodeSyncDataDto(String jsonData){

		HashMap<String,Object> decodeData = JSON.decode(jsonData);

		//テーブル名
		String tableName = (String)decodeData.get("tableName");

		//同期時刻
		String syncDate = (String)decodeData.get("syncDate");

		//カラム名格納リスト
		@SuppressWarnings("unchecked")
		List<String> columnList = (List<String>)decodeData.get("columnList");

		//カラム型格納リスト
		@SuppressWarnings("unchecked")
		List<String> typeList = (List<String>)decodeData.get("typeList");

		//データ格納リスト
		@SuppressWarnings("unchecked")
		List<List<String>> allDataList = (List<List<String>>)decodeData.get("allDataList");

		PosSyncDataDto syncDataDto = new PosSyncDataDto(tableName, columnList, typeList, allDataList);
		syncDataDto.setSyncDate(syncDate);

		return syncDataDto;
	}

/*----------------------------------------------*/
/* DAO参照メソッド 								*/
/*----------------------------------------------*/

	/**
	 * POS同期対象テーブル情報取得
	 */
	public PosSyncTableDto getPosSyncTable(String tableName){
		return this.posSyncTableDao.selectById(tableName);
	}

	/**
	 * DB現在日時取得
	 */
	public Timestamp getDbCurrentTimestamp() {

		return this.posSyncTableDao.selectCurrentTimestamp();
	}

	/**
	 * 同期対象外カラムリスト取得
	 */
	private LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> getPosNotSyncColumnList() {

		// テーブル単位 HashMap
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> hashMapTable = new LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>>();

		// 同期対象外カラムリスト取得
		List<PosNotSyncColumnDto> posNotSyncColumnDtoList = this.posNotSyncColumnDao.selectAll();
		for( PosNotSyncColumnDto posNotSyncColumnDto : posNotSyncColumnDtoList ) {

			// カラム単位 HashMap
			LinkedHashMap<String, PosNotSyncColumnDto> hashMapColumn = new LinkedHashMap<String, PosNotSyncColumnDto>();
			hashMapColumn.put( posNotSyncColumnDto.getColumnName(), posNotSyncColumnDto );

			if( hashMapTable.containsKey( posNotSyncColumnDto.getTableName() ) == false ) {

				hashMapTable.put( posNotSyncColumnDto.getTableName(), hashMapColumn );

			} else {

				HashMap<String, PosNotSyncColumnDto> temp = hashMapTable.get( posNotSyncColumnDto.getTableName() );
				temp.putAll( hashMapColumn );

			}
		}

		return hashMapTable;
	}

	/**
	 * テーブル情報（カラムの型情報）取得
	 */
	private List<CaseInsensitiveMap> getPosSyncTypeList( final String tableName ) {

		return this.posSyncTableDao.selectTableInfo( tableName );
	}

/*----------------------------------------------*/
/* クラス										*/
/*----------------------------------------------*/

	/**
	 * 同期データをひとまとめにするためのクラス
	 */
	public class SyncData{
		//【登録・更新】データ
		public PosSyncDataDto syncDataDtoUpdate;
		//【削除】データ
		public PosSyncDataDto syncDataDtoDelete;
		//コンストラクタ
		public SyncData(PosSyncDataDto syncDataDtoUpdate, PosSyncDataDto syncDataDtoDelete){
			this.syncDataDtoUpdate = syncDataDtoUpdate;
			this.syncDataDtoDelete = syncDataDtoDelete;
		}
	}

	/**
	 * 同期データ作成ロジック（ベース）
	 * @author shirokawa
	 */
	private abstract class CreateBaseLogic{

		//テーブル名
		private String tableName;
		//カラム名格納リスト
		private List<String> columnList;
		//カラム型格納リスト
		private List<String> typeList;

		//コンストラクタ
		public CreateBaseLogic(String tableName){
			this.tableName = tableName;
			this.columnList = new ArrayList<String>();
			this.typeList = new ArrayList<String>();
		}

		//データ1レコード追加
		public abstract void addData(List<String> data);

		public String getTableName() {
			return tableName;
		}

		public List<String> getColumnList() {
			return columnList;
		}
		public void setColumnList(List<String> columnList) {
			this.columnList = columnList;
		}

		public List<String> getTypeList() {
			return typeList;
		}
		public void setTypeList(List<String> typeList) {
			this.typeList = typeList;
		}
	}

	/**
	 * 同期データ作成ロジック（一括同期）
	 *  PosSyncDataDtoで作成
	 * @author shirokawa
	 */
	private class CreateSyncDataLogic extends CreateBaseLogic{

		//全レコード格納リスト
		private List<List<String>> allDataList;

		//コンストラクタ
		public CreateSyncDataLogic(String tableName){
			super(tableName);
			// 全レコード格納リスト 初期化
			this.allDataList = new ArrayList<List<String>>();
		}

		//データ1レコード追加
		@Override
		public void addData(List<String> data) {
			this.allDataList.add(data);
		}

		//同期データ格納 DTOでデータを取得する
		public PosSyncDataDto getPosSyncDataDto(){
			return new PosSyncDataDto( this.getTableName(), this.getColumnList(), this.getTypeList(), this.allDataList );
		}

	}

	/**
	 * 同期データ作成ロジック（分割同期）
	 *  一時テーブルにインサート
	 * @author shirokawa
	 */
	private class CreateTempTableLogic extends CreateBaseLogic{

		//一時テーブル名
		private String tempTableName;

		//1回あたりの上限件数
		private int syncDownLimit;

		//同期順設定用の値
		private int syncDataOrder;
		//同期回数（何回目か）設定用の値
		private int syncCount;
		//同期回数インクリメントに使用する値
		private int limitCount;

		//同期データ区分
		private boolean syncDataDeleteFlag;

		//コンストラクタ
		public CreateTempTableLogic(String tableName, String tempTableName, int syncDownLimit, int syncDataOrder, int syncCount, int limitCount, boolean syncDataDeleteFlag){
			super(tableName);
			this.tempTableName = tempTableName;
			this.syncDownLimit = syncDownLimit;
			this.syncDataOrder = syncDataOrder;
			this.syncCount = syncCount;
			this.limitCount = limitCount;
			this.syncDataDeleteFlag = syncDataDeleteFlag;
		}

		//データ1レコード追加
		@Override
		public void addData(List<String> data) {

			this.syncDataOrder++;

			if(this.limitCount <= 0){
				this.syncCount++;
				this.limitCount = this.syncDownLimit;
				if(PosSyncDownLogic.this.userTransaction != null) {
					try {
						PosSyncDownLogic.this.userTransaction.commit();
					}catch(Exception e) {
						e.printStackTrace();
					}
					try {
						PosSyncDownLogic.this.userTransaction.begin();
					}catch(Exception e) {
						e.printStackTrace();
					}
				}
			}
			this.limitCount--;

			PosSyncDownTempDto psdt = new PosSyncDownTempDto();
			psdt.setSyncDataOrder(this.syncDataOrder);
			psdt.setSyncCount(this.syncCount);
			psdt.setSyncDataDeleteFlag(this.syncDataDeleteFlag);
			psdt.setSyncData(JSON.encode(data));

			PosSyncDownLogic.this.posSyncDownTempDao.insert(this.tempTableName, psdt);

		}

		public int getSyncDataOrder() {
			return syncDataOrder;
		}

		public int getSyncCount() {
			return syncCount;
		}

		public int getLimitCount() {
			return limitCount;
		}

		//同期データ格納 DTOでデータを取得する（実データ部分はnull）
		public PosSyncDataDto getPosSyncDataDto(){
			return new PosSyncDataDto( this.getTableName(), this.getColumnList(), this.getTypeList(), null );
		}
	}

	/**
	 * 同期対象データ取得処理（レコード単位処理）
	 * @author shirokawa
	 */
	private class PosSyncDataIterationCallback implements IterationCallback<CaseInsensitiveMap,CreateBaseLogic>{

		//データ作成ロジック
		private CreateBaseLogic createBaseLogic;
		//テーブル名
		private String tableName;
		//同期対象外カラムリスト
		private LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap;
		//テーブル情報（カラムの型情報）
		private List<CaseInsensitiveMap> tableInfoMapList;
		//初回フラグ
		private boolean firstFlag;

		//コンストラクタ
		public PosSyncDataIterationCallback(CreateBaseLogic createBaseLogic, final String tableName, final LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap, final List<CaseInsensitiveMap> tableInfoMapList){
			this.createBaseLogic = createBaseLogic;
			this.tableName = tableName;
			this.posNotSyncColumnHashMap = posNotSyncColumnHashMap;
			this.tableInfoMapList = tableInfoMapList;
			this.firstFlag = true;
		}

		/**
		 * 該当テーブルの同期対象レコード単位ループ
		 * @param entity
		 * @param context
		 * @return
		 */
		@SuppressWarnings("unchecked")
		@Override
		public CreateBaseLogic iterate(CaseInsensitiveMap entity, IterationContext context) {

			// カラム名格納リスト
			List<String> columnList = new ArrayList<String>();
			// カラム型格納リスト
			List<String> typeList = new ArrayList<String>();

			// 1レコードのデータ格納リスト
			List<String> dataList = new ArrayList<String>();

			Set<Map.Entry<String, Object>> set = entity.entrySet();

			// カラム単位（同期データ）ループ
			for(Iterator<Map.Entry<String, Object>> iterator = set.iterator(); iterator.hasNext();){
				Map.Entry<String, Object> entry = (Map.Entry<String, Object>)iterator.next();

				// カラム名
				String columnName = entry.getKey();
				// 値
				Object value = entry.getValue();
				// 型
				String type = null;

				// カラム単位（型情報） ループ
				for( Map<String, String> tableInfoMap : this.tableInfoMapList ) {

					// カラム名
					String columnNameTemp = tableInfoMap.get( "attname" );
					// カラム名（アンダースコアが除去された形式）
					String columnNameS2Dao = tableInfoMap.get( "s2daocolumnname" );
					// 型
					type = tableInfoMap.get( "typname" );

					// 除外対象チェック（テーブル名比較）
					if( this.posNotSyncColumnHashMap.containsKey( this.tableName ) == true ) {
						// 該当テーブルの除外カラム格納Mapを取得
						HashMap<String, PosNotSyncColumnDto> notSyncColumnMap = this.posNotSyncColumnHashMap.get( this.tableName );
						if( columnName.equals( columnNameS2Dao ) == true) {
							// 除外対象チェック（カラム名比較）
							if( notSyncColumnMap.containsKey( columnNameTemp ) == true ) {
								// 除外対象の場合、除外情報を取得
								PosNotSyncColumnDto posNotSyncColumnDto = notSyncColumnMap.get( columnNameTemp );
								if( posNotSyncColumnDto.getDownFlag() == true ) {
									// 除外対象の場合はSQLに含めず continue
									continue;
								}
							}
						}

					}

					// データ作成
					if( columnNameS2Dao.equals( columnName ) == true ) {

						if(this.firstFlag) {
							// カラム名と型は、データ単位ではなくテーブル単位で保持するので、初回のループ時のみ配列に格納する。
							columnList.add( columnNameTemp );
							typeList.add( type );
						}

						if( value == null ) {
							// null値の場合は、空文字に変換する。
							dataList.add( "" );
						} else {

							if( type.equals( "timestamp" ) || type.equals( "timestamptz" ) ) {
								dataList.add( PosSyncDownLogic.this.formatTimestampStr( String.valueOf( value ) ) );
							} else {
								dataList.add( String.valueOf( value ) );
							}
						}

						break;
					}
				}
			}

			//初回ループ完了後、データ作成ロジックに、カラム名格納リストとカラム型格納リストを設定する
			if(this.firstFlag) {
				this.createBaseLogic.setColumnList(columnList);
				this.createBaseLogic.setTypeList(typeList);
				this.firstFlag = false;
			}

			//1レコードのデータの追加を行う
			this.createBaseLogic.addData(dataList);

			return this.createBaseLogic;
		}
	}

}
