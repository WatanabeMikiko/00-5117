/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.StorageLimitFilesDao;
import jp.co.groony.hm.dao.StorageLimitFilesDelTableDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.StorageLimitFilesDelTableDto;
import jp.co.groony.hm.dto.StorageLimitFilesDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 容量制限のためファイル情報をテーブルに登録、更新、削除
 *
 *
 * @author ikemoto
 *
 */
public class StorageLimitLogic {

	/**
	 * 容量制限の対象ファイルDAO
	 */
	public StorageLimitFilesDao storageLimitFilesDao;

	/**
	 * 対象ファイルに紐付くデータの削除DAO
	 */
	public StorageLimitFilesDelTableDao storageLimitFilesDelTableDao;



	/**
	 * 容量制限のためファイル情報をテーブルに登録、更新
	 *
	 * 以下登録テーブル
	 * [storage_limit_files] 対象ファイルのパス
	 * [storage_limit_files_del_table] 容量オーバーになったときファイルと関連の有るデータを削除するためにテーブル名と削除条件を保持
	 *
	 * @param companyCd 【必須】
	 * @param officeCd 【任意】（店舗が一意に決まるなら入れて）
	 * @param kokyakuCd 【任意】（顧客関連のファイルなら入れて）
	 * @param itemCd 【必須】ファイルの種類 汎用マスタ'0000000118'のitem_cd （当てはまるのもが無ければ汎用マスタに追加して）
	 * @param filePath 【必須】ファイルのパス（hm_dataから開始してファイル名で終了するパス）
	 * @param fileSize 【必須】ファイルサイズ（バイト）
	 * @param dBTablePKDtoList【任意】容量オーバーでファイルが自動削除されるときファイルに関連のあるデータも削除するのに使う
	 * （kokyaku_karte_imagesテーブルみたいに、ファイルを削除したらデータも消す必要がある場合に入れて。無ければnull）
	 * @param regUser 【必須】何でも良い
	 * @param hansokuUserDto 【任意】バックエンドのログイン情報。バックエンドの画面操作でファイルを追加した場合は必須
	 * @throws Exception
	 */
	public void regFile(Integer companyCd, Integer officeCd, Integer kokyakuCd, String itemCd,
			String filePath, long fileSize, List<DBTablePKDto> dBTablePKDtoList, String regUser, HansokuUserDto hansokuUserDto) throws Exception {

		//引数チェック
		this.validate(companyCd, itemCd, filePath, dBTablePKDtoList);

		//対象ファイルのパスを登録
		boolean insFlg = false;
		StorageLimitFilesDto storageLimitFilesDto = this.storageLimitFilesDao.selectByKey(companyCd, filePath);
    	if (storageLimitFilesDto == null) {
    		insFlg = true;
    		storageLimitFilesDto = new StorageLimitFilesDto();
    	}
    	//ファイルパス
    	storageLimitFilesDto.setFilePath(filePath);
    	//ファイルサイズ
    	storageLimitFilesDto.setFileSize(fileSize);
    	//会社コード
    	storageLimitFilesDto.setCompanyCd(companyCd);
    	//店舗コード
    	storageLimitFilesDto.setOfficeCd(officeCd);
    	//顧客コード
    	storageLimitFilesDto.setKokyakuCd(kokyakuCd);
    	//ファイルの種類
    	storageLimitFilesDto.setItemCd(itemCd);
    	//更新ユーザ
    	storageLimitFilesDto.setUpdUser(regUser);
    	//移動フラグ
    	storageLimitFilesDto.setMoveFlg(false);

    	if (insFlg) {

        	//登録ユーザ
        	storageLimitFilesDto.setRegUser(regUser);
        	//登録日付
        	storageLimitFilesDto.setRegDate(GrDate.getSysTimestamp());

        	//更新日付
        	storageLimitFilesDto.setTimestamp(GrDate.getSysTimestamp());

    		this.storageLimitFilesDao.insert(storageLimitFilesDto);
    	} else {

    		this.storageLimitFilesDao.update(storageLimitFilesDto);
    	}

    	//対象ファイルに紐付くデータが有る場合に削除テーブルを登録
    	if (dBTablePKDtoList != null) {
    		//更新ならば一旦消す
    		if (!insFlg) {
    			this.storageLimitFilesDelTableDao.deleteByFilePath(companyCd, filePath);
    		}

    		StorageLimitFilesDelTableDto storageLimitFilesDelTableDto = new StorageLimitFilesDelTableDto();
        	//会社コード
        	storageLimitFilesDelTableDto.setCompanyCd(companyCd);
        	//ファイルのパス
        	storageLimitFilesDelTableDto.setFilePath(filePath);
        	//登録ユーザ
        	storageLimitFilesDelTableDto.setRegUser(regUser);
        	//登録日付
        	storageLimitFilesDelTableDto.setRegDate(GrDate.getSysTimestamp());
        	//更新ユーザ
        	storageLimitFilesDelTableDto.setUpdUser(regUser);
        	//更新日付
        	storageLimitFilesDelTableDto.setTimestamp(GrDate.getSysTimestamp());

    		for( DBTablePKDto dBTablePKDto : (List<DBTablePKDto>) dBTablePKDtoList ) {

            	//削除するテーブル名
            	storageLimitFilesDelTableDto.setDelTableName(dBTablePKDto.getTableName());

    			//カラム
            	String wherePkStr = "";
    			for( DBTablePKColumnValueDto dBTablePKColumnValueDto : (List<DBTablePKColumnValueDto>) dBTablePKDto.getdBTablePKColumnValueDtoList() ) {
    				//カラム名
    				wherePkStr += dBTablePKColumnValueDto.getColumnName() + " = ";
    				//カラムの値
    				switch (dBTablePKColumnValueDto.getColumnType()) {
    				case Integer:
    					wherePkStr += dBTablePKColumnValueDto.getColumnValue() + " and ";
    					break;
    				case Character:
    					wherePkStr += "'" + dBTablePKColumnValueDto.getColumnValue() + "' and ";
    					break;
    				}
    			}
    			if (!GrStr.isBlank(wherePkStr)) {
    				wherePkStr = wherePkStr.substring(0, wherePkStr.length()-5);
    			}
            	//削除の条件（カラム名=値 and カラム名=値）
            	storageLimitFilesDelTableDto.setWherePkStr(wherePkStr);

    			this.storageLimitFilesDelTableDao.insert(storageLimitFilesDelTableDto);
    		}
    	}

    	//ログインDTOの容量制限を超えている店舗を更新
    	if (hansokuUserDto != null) {
    		this.saveLimitSizeOverOfficeToLoginDto(hansokuUserDto);
    	}

	}

	/**
	 * 容量制限のためファイル情報をテーブルから削除
	 *
	 * @param companyCd
	 * @param filePath ファイルのパス（hm_dataから開始してファイル名で終了するパス）
	 * @param hansokuUserDto
	 * @throws Exception
	 */
	public void delFile(Integer companyCd, String filePath, HansokuUserDto hansokuUserDto) throws Exception {

		//ファイルパスチェック
		this.filePathValidate(filePath);

		this.storageLimitFilesDao.deleteByKey(companyCd, filePath);

    	//ログインDTOの容量制限を超えている店舗を更新
    	if (hansokuUserDto != null) {
    		this.saveLimitSizeOverOfficeToLoginDto(hansokuUserDto);
    	}
	}

	/**
	 * ファイルを別領域へ移動
	 *
	 * @param companyCd
	 * @param docPath hm_dataより上のフォルダパス(hm_dataは含まない)
	 * @param filePath ファイルのパス（hm_dataから開始してファイル名で終了するパス）
	 * @throws Exception
	 */
	public void moveFile(Integer companyCd, String docPath, String filePath) throws Exception {

		//ファイルパスチェック
		this.filePathValidate(filePath);

		//ファイルを別領域へ移動(”hm_data”フォルダごと別領域”hm_data/store/”へ移動する)
		String srcDirPath = docPath + File.separator + filePath;
		String destDirPath = docPath + File.separator + "hm_data" + File.separator + HmConst.SIZE_LIMIT_STORE_FOLDER + File.separator + filePath;
		GrFile.moveFile(srcDirPath, destDirPath);

		//別領域へ移動済みにする
		this.storageLimitFilesDao.updateMoveFlgByKey(companyCd, filePath, true);

		//紐付いてるデータを削除
		List<StorageLimitFilesDelTableDto> storageLimitFilesDelTableDtoList = this.storageLimitFilesDelTableDao.selectByFilePath(companyCd, filePath);
		for (StorageLimitFilesDelTableDto storageLimitFilesDelTableDto : storageLimitFilesDelTableDtoList) {
			this.storageLimitFilesDelTableDao.deleteRelationTable(storageLimitFilesDelTableDto.getDelTableName(), storageLimitFilesDelTableDto.getWherePkStr());
		}

	}

	/**
	 * ファイルパスチェック
	 *
	 * @param filePath
	 * @throws Exception
	 */
	private void filePathValidate(String filePath) throws Exception {

		//ファイルパス
		if (GrStr.isBlank(filePath)) {
			throw new Exception("ファイルパスは必須");
		}
		if (filePath.indexOf("hm_data") != 0) {
			throw new Exception("容量制限対象ファイルのパスが不正。（hm_dataから開始してファイル名で終了するパスで登録すること）");
		}
	}

	/**
	 * 引数チェック
	 *
	 * @param companyCd
	 * @param itemCd
	 * @param filePath
	 * @param dBTablePKDtoList
	 * @throws Exception
	 */
	private void validate(Integer companyCd, String itemCd, String filePath, List<DBTablePKDto> dBTablePKDtoList) throws Exception {

		//会社コード
		if (companyCd == null) {
			throw new Exception("会社コードは必須");
		}

		//ファイルパスチェック
		this.filePathValidate(filePath);

		//ファイルの種類
		if (GrStr.isBlank(itemCd)) {
			throw new Exception("ファイルの種類は必須");
		}

    	//削除テーブル
    	if (dBTablePKDtoList != null) {
    		for( DBTablePKDto dBTablePKDto : (List<DBTablePKDto>) dBTablePKDtoList ) {
    			//テーブル名
    			if (GrStr.isBlank(dBTablePKDto.getTableName())) {
    				throw new Exception("削除テーブル名は必須");
    			}
    			//カラム
    			for( DBTablePKColumnValueDto dBTablePKColumnValueDto : (List<DBTablePKColumnValueDto>) dBTablePKDto.getdBTablePKColumnValueDtoList() ) {
    				//カラム名
    				if (GrStr.isBlank(dBTablePKColumnValueDto.getColumnName())) {
    					throw new Exception("削除テーブルのカラム名は必須");
    				}
    				//カラムの型
    				if (dBTablePKColumnValueDto.getColumnType() == null) {
    					throw new Exception("削除テーブルのカラムの型は必須");
    				}
    				//カラムの値
    				if (GrStr.isBlank(dBTablePKColumnValueDto.getColumnValue())) {
    					throw new Exception("削除テーブルのカラムの値は必須");
    				}
    			}
    		}
    	}
	}

	/**
	 * 容量制限を超えている店舗をログインDTOに保持
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public void saveLimitSizeOverOfficeToLoginDto(HansokuUserDto hansokuUserDto) {

		hansokuUserDto.setLimitSizeOverOfficeCd(this.storageLimitFilesDao.selectLimitSizeOverOffice(hansokuUserDto.getCompanyCd(), hansokuUserDto.getTenpoGroupNo()));

	}
}
