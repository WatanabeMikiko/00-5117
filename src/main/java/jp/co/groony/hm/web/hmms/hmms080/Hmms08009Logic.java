package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dao.PosSyncDownTempDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosSyncDataDto;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.hm.dto.PosSyncDownTempDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.logic.PosSyncDownLogic;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;


/**
 * android POS 同期処理（下り・伝送） ロジッククラス
 * @author shirokawa
 */
public class Hmms08009Logic extends Hmms080Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08009Logic.class);

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	public PosSyncDownManagementDao posSyncDownManagementDao;
	/**
	 * POS同期（下り）一時テーブルDAO
	 */
	public PosSyncDownTempDao posSyncDownTempDao;
	/**
	 * 同期処理（下り）ロジック
	 */
	public PosSyncDownLogic posSyncDownLogic;
	/**
	 * POS端末Dao
	 */
	public PosTermDao posTermDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * POS端末に反映する対象データのJSONデータを生成する。
	 */
	public String createJsonData(final Integer companyCd, final Integer officeCd, final String termId, final String tableName, final String syncModeKbn, final Integer syncCount) throws Exception {

		//POS同期（下り）制御のデータを取得する
		PosSyncDownManagementDto psdm = this.posSyncDownManagementDao.selectById(companyCd, officeCd, termId);

		//POS同期（下り）制御のデータが取得できない場合はエラーにする
		if(psdm == null){
			throw new Exception("POS同期（下り）制御のデータが存在しない。 要求テーブル名:" + tableName);
		}

		//POS同期（下り）制御のデータの同期終了フラグがtrueになっている場合エラーにする
		if(psdm.isSyncEndFlg()){
			throw new Exception("POS同期（下り）制御のデータの同期終了フラグがtrue。 要求テーブル名:" + tableName + " 制御データテーブル名:" + psdm.getTableName());
		}

		//POS同期（下り）制御のデータのテーブル名と要求されたテーブル名が違う場合エラーにする
		if(!tableName.equals(psdm.getTableName())){
			throw new Exception("POS同期（下り）制御のデータのテーブル名と要求されたテーブル名が違う。 要求テーブル名:" + tableName + " 制御データテーブル名:" + psdm.getTableName());
		}

		//POS同期（下り）制御のデータの同期モードと要求された同期モードが違う場合はエラーにする
		if(!syncModeKbn.equals(psdm.getSyncModeKbn())){
			throw new Exception("POS同期（下り）制御のデータの同期モードと要求された同期モードが違う。 要求同期モード:" + syncModeKbn + " 制御データ同期モード:" + psdm.getSyncModeKbn());
		}

		//POS同期（下り）制御のデータの同期回数を要求された回数が超えている場合エラーにする
		if(syncCount > psdm.getSyncCount()){
			throw new Exception("POS同期（下り）制御のデータの同期回数を要求された回数が超えている。 要求同期回数:" + syncCount.toString() + " 制御データ同期回数:" + psdm.getSyncCount().toString());
		}

		logger.debug("hmms08009(android POS 同期処理（下り・伝送）)  会社コード:" + companyCd.toString() + " オフィスコード:" + officeCd.toString() + " 端末ID" + termId + " テーブル名:" + psdm.getTableName() + " 同期回数:" + syncCount.toString() + "/" + psdm.getSyncCount());

		// POSに送信する同期対象データ格納リスト
		List<PosSyncDataDto> syncDataDtoList = new ArrayList<PosSyncDataDto>();

		// 顧客マスタを店舗に限定する対応
		psdm.setKokyakuOfficeSearchFlag(false);
		if (tableName.equals("kokyaku")
				|| tableName.equals("kokyaku_member_rank")
				|| tableName.equals("kokyaku_rezept")
				|| tableName.equals("medical_interval_manage")
				|| tableName.equals("sales_course_tickets")
				|| tableName.equals("sales_course_tickets_details")
				|| tableName.equals("sales_course_tickets_details_tmp")
				|| tableName.equals("point_add_add")) {
			PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);
			PosTermDto posTermDto = this.posTermDao.selectById(companyCd, officeCd, termId);
			if (psmcDto != null && psmcDto.isKokyakuOfficeSearchFlag() && posTermDto.getKokyakuMappingStatus() > 0) {
				psdm.setKokyakuOfficeSearchFlag(true);
			}
		}

		//同期データ
		PosSyncDownLogic.SyncData syncData;
		if(psdm.getSyncModeKbn().equals(PosSyncDownLogic.SYNC_MODE_KBN_ONCE)){
			//一括同期の同期データを取得する
			syncData = this.posSyncDownLogic.createSyncData(psdm);
		}else{
			//分割同期の同期データを取得する
			syncData = this.createDataMultiple(psdm, syncCount);
		}

		//【登録・更新】データ
		syncDataDtoList.add( syncData.syncDataDtoUpdate );
		//【削除】データ
		syncDataDtoList.add( syncData.syncDataDtoDelete );

		return JSON.encode( syncDataDtoList );

	}

	/**
	 * 分割同期の同期データを作成する
	 * @param psdm
	 * @param syncDataCount
	 * @return
	 */
	private PosSyncDownLogic.SyncData createDataMultiple(final PosSyncDownManagementDto psdm, final Integer syncCount){

		//一時テーブルから同期データを取得する
		List<PosSyncDownTempDto> tempDataList = this.posSyncDownTempDao.selectTempTable(psdm.getTempTableName(), syncCount);

		//【登録・更新】データの実データ部分
		List<List<String>> updateAllData = new ArrayList<List<String>>();
		//【削除】データの実データ部分
		List<List<String>> deleteAllData = new ArrayList<List<String>>();

		//一時テーブルから取得した同期データをSyncDataDtoのallDataListの形に復元する
		for(PosSyncDownTempDto tempData : tempDataList){
			if(!tempData.isSyncDataDeleteFlag()){
				List<String> data = JSON.decode(tempData.getSyncData());
				updateAllData.add(data);
			}else{
				List<String> data = JSON.decode(tempData.getSyncData());
				deleteAllData.add(data);
			}
		}

		//【登録・更新】データ
		PosSyncDataDto syncDataDtoUpdate = this.posSyncDownLogic.jsonDecodeSyncDataDto(psdm.getSyncDataUpdate());
		//【削除】データ
		PosSyncDataDto syncDataDtoDelete = this.posSyncDownLogic.jsonDecodeSyncDataDto(psdm.getSyncDataDelete());

		//復元した同期データを設定する
		syncDataDtoUpdate.setAllDataList(updateAllData);
		syncDataDtoDelete.setAllDataList(deleteAllData);

		return this.posSyncDownLogic.new SyncData(syncDataDtoUpdate, syncDataDtoDelete);
	}

}
