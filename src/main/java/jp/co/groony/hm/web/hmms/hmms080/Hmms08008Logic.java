package jp.co.groony.hm.web.hmms.hmms080;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dao.PosSyncDownTempDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.hm.dto.PosSyncTableDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.PosSyncDownLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;


/**
 * android POS 同期処理（下り・開始処理） ロジッククラス
 * @author shirokawa
 */
public class Hmms08008Logic extends Hmms080Logic {

/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08008Logic.class);

	/**
	 * POS同期（下り）一時テーブル作成タスク機能ID
	 */
	public static final String DTASK_PSD_FID = "hmms08090";

	/**
	 * POS同期（下り）一時テーブル作成タスク
	 */
	public static final String DTASK_PSD_NOTE = "同期一時テーブル作成";

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	public PosSyncDownManagementDao posSyncDownManagementDao;
	/**
	 * 同期処理（下り）ロジック
	 */
	public PosSyncDownLogic posSyncDownLogic;
	/**
	 * POS同期（下り）一時テーブルDAO
	 */
	public PosSyncDownTempDao posSyncDownTempDao;
	/**
	 * POS端末Dao
	 */
	public PosTermDao posTermDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * POS同期（下り）開始処理
	 */
	public String startSyncDown(final Integer companyCd, final Integer officeCd, final String termId, final String tableName, final Timestamp syncKeyDate, final Timestamp syncKeyDateEnd, final boolean cancelableFlg, final boolean firstSyncFlag) throws Exception{

		//POS端末情報有無の確認
		PosTermDto posTermDto = this.posTermDao.selectById(companyCd, officeCd, termId);
		if (posTermDto == null) {
			logger.error("POS端末情報がないので処理を中断します。会社コード:" + companyCd.toString() + " オフィスコード:" + officeCd.toString() + " 端末ID:" + termId);
			return HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}

		//POS同期（下り）制御のデータをインサートフラグ
		boolean psdmInsertFlg = false;

		//POS同期（下り）制御のデータを取得する
		PosSyncDownManagementDto psdm = this.posSyncDownManagementDao.selectById(companyCd, officeCd, termId);
		if(psdm == null){
			//POS同期（下り）制御のデータが無い場合DTOを作成する
			psdm = new PosSyncDownManagementDto();
			psdm.setCompanyCd(companyCd);
			psdm.setOfficeCd(officeCd);
			psdm.setTermId(termId);
			psdmInsertFlg = true;
		}else{
			//前回終了していない場合
			if(!psdm.isSyncEndFlg()){
				//前回終了していないため、終了処理を行う
				logger.warn("前回のPOS同期（下り）が正常終了していないため終了処理を行います。会社コード:" + companyCd.toString() + " オフィスコード:" + officeCd.toString() + " 端末ID" + termId + " テーブル名:" + psdm.getTableName());

				//同期終了フラグ設定
				psdm.setSyncEndFlg(true);

				//一時テーブル名が設定されている場合、テーブルを削除する
				if(!GrStr.isBlank(psdm.getTempTableName())){
					logger.info("一時テーブル[" + psdm.getTempTableName() + "]を削除します。");
					this.posSyncDownTempDao.removeTempTable(psdm.getTempTableName());
					//一時テーブル名にnullを設定する
					psdm.setTempTableName(null);
				}

				//登録・更新同期データにnullを設定
				psdm.setSyncDataUpdate(null);
				//削除同期データにnullを設定
				psdm.setSyncDataDelete(null);

				psdm.setUpdUser(HmConst.WEB_SYSTEM_USERID);
				this.posSyncDownManagementDao.update(psdm);

			}
		}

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
			if (psmcDto != null && psmcDto.isKokyakuOfficeSearchFlag() && posTermDto.getKokyakuMappingStatus() > 0) {
				psdm.setKokyakuOfficeSearchFlag(true);
			}
		}


		//テーブル名設定
		psdm.setTableName(tableName);
		//同期日時（開始）設定（POS端末からの同期日時）
		psdm.setSyncKeyDateStart(syncKeyDate);
		//同期日時（終了）設定（現在のDB時間）
		if(syncKeyDateEnd == null){
			psdm.setSyncKeyDateEnd(this.posSyncDownLogic.getDbCurrentTimestamp());
		}else{
			psdm.setSyncKeyDateEnd(syncKeyDateEnd);
		}
		//同期終了フラグ設定
		psdm.setSyncEndFlg(false);
		//初回同期フラグ設定
		psdm.setFirstSyncFlag(firstSyncFlag);

		//POS同期テーブル取得
		PosSyncTableDto pst = this.posSyncDownLogic.getPosSyncTable(tableName);
		//会社単位フラグ設定
		psdm.setCompanyFlag(pst.getCompanyFlag());
		//店舗単位フラグ設定
		psdm.setOfficeFlag(pst.getOfficeFlag());

		//1回あたりの上限件数
		Integer syncDownLimit = this.hmCommonLogic.getIntegerParam(companyCd, null, "pos.sync.down.limit");
		psdm.setSyncDownLimit(syncDownLimit);

		//同期データ件数
		Integer syncDataCount = 0;

		//所属店舗顧客検索 販売済コースチケット用
		if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_sales_course_tickets(psdm);

		//所属店舗顧客検索 販売済コースチケット明細用
		} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets_details")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_sales_course_tickets_details(psdm);

		//所属店舗顧客検索 販売済コースチケット明細(会計前保存用)用
		} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets_details_tmp")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_sales_course_tickets_details_tmp(psdm);

		//所属店舗顧客検索 施術間隔管理用
		} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("medical_interval_manage")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_by_kaiin_no(psdm);

		//所属店舗顧客検索 会員ランクと顧客の紐付け
		} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("kokyaku_member_rank")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_by_kokyaku_cd(psdm);

		//所属店舗顧客検索 顧客 他社レセコン連携 保険情報と顧客の紐付け
		} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("kokyaku_rezept")) {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData_by_kokyaku_cd(psdm);

		} else {

			syncDataCount = this.posSyncDownManagementDao.selectCountSyncData(psdm);

		}
		if(syncDataCount == null) syncDataCount = 0;
		psdm.setSyncDataCount(syncDataCount);

		logger.debug("hmms08008(android POS 同期処理（下り・開始処理）) 会社コード:" + companyCd.toString() + " オフィスコード:" + officeCd.toString() + " 端末ID" + termId + " テーブル名:" + psdm.getTableName() + " 件数:" + psdm.getSyncDataCount().toString());

		//同期データ件数と1回あたりの上限件数から一括同期か分割同期かを決定しその処理を行う
		if(syncDataCount <= syncDownLimit){
			//一括
			//同期モードに一括同期を設定
			psdm.setSyncModeKbn(PosSyncDownLogic.SYNC_MODE_KBN_ONCE);
			if(syncDataCount == 0){
				//同期回数に0を設定
				psdm.setSyncCount(0);
			}else{
				//同期回数に1を設定
				psdm.setSyncCount(1);
			}
			//一時テーブル名にnullを設定（使用しない）
			psdm.setTempTableName(null);
			//登録・更新同期データにnullを設定（使用しない）
			psdm.setSyncDataUpdate(null);
			//削除同期データにnullを設定（使用しない）
			psdm.setSyncDataDelete(null);
			//一時テーブル準備完了フラグにfalseを設定（使用しない）
			psdm.setTempTableReadyFlag(true);
		}else{
			if(!cancelableFlg) {
				//分割
				//同期モードに分割同期を設定
				psdm.setSyncModeKbn(PosSyncDownLogic.SYNC_MODE_KBN_MULTIPLE);
				//即時応答する上限件数
				Integer reslimit = this.hmCommonLogic.getIntegerParam(companyCd, null, "pos.sync.down.res.limit");
				//即時応答する上限件数以内か
				if(syncDataCount <= reslimit){
					//即時応答する上限件数以内の場合、一時テーブルを作成する
					psdm = this.posSyncDownLogic.createTempTable(psdm, null);
					//即時応答する上限件数以内の場合、一時テーブル準備完了フラグにtrueを設定
					psdm.setTempTableReadyFlag(true);
				}else{
					//即時応答する上限件数以上の場合、一時テーブル準備完了フラグにfalseを設定
					psdm.setTempTableReadyFlag(false);
					//同期回数に0を入れておく（NOT NULL対策）
					psdm.setSyncCount(0);

					//POS同期（下り）一時テーブル作成タスクのパラメータ作成
					List<String> dtParamList = new ArrayList<String>();
					//会社コード
					dtParamList.add(companyCd.toString());
					//オフィスコード
					dtParamList.add(officeCd.toString());
					//端末ID
					dtParamList.add(termId);
					//即時起動
					this.hmDynamicTaskLogic.registNonDelayDTask( DTASK_PSD_FID, companyCd, DTASK_PSD_NOTE, dtParamList, HmConst.WEB_SYSTEM_USERID);

				}
			}else {
				//キャンセル可能な場合は分割同期を行わない
				//同期モードに分割不可を設定
				psdm.setSyncModeKbn(PosSyncDownLogic.SYNC_MODE_KBN_NOT_MULTIPLE);
				//同期回数に0を設定（使用しない）
				psdm.setSyncCount(0);
				//一時テーブル名にnullを設定（使用しない）
				psdm.setTempTableName(null);
				//登録・更新同期データにnullを設定（使用しない）
				psdm.setSyncDataUpdate(null);
				//削除同期データにnullを設定（使用しない）
				psdm.setSyncDataDelete(null);
				//一時テーブル準備完了フラグにfalseを設定（使用しない）
				psdm.setTempTableReadyFlag(false);
			}
		}

		//インサートかアップデートを行う
		if(psdmInsertFlg){
			psdm.setRegUser(HmConst.WEB_SYSTEM_USERID);
			psdm.setRegDate(GrDate.getSysTimestamp());
			psdm.setUpdUser(HmConst.WEB_SYSTEM_USERID);
			psdm.setTimestamp(GrDate.getSysTimestamp());
			this.posSyncDownManagementDao.insert(psdm);
		}else{
			psdm.setUpdUser(HmConst.WEB_SYSTEM_USERID);
			this.posSyncDownManagementDao.update(psdm);
		}

		HashMap<String,String> retData = new HashMap<String,String>();
		retData.put("syncModeKbn", psdm.getSyncModeKbn());
		retData.put("syncCount", psdm.getSyncCount().toString());
		retData.put("syncDataCount", psdm.getSyncDataCount().toString());
		retData.put("tempTableReadyFlag", Boolean.toString(psdm.isTempTableReadyFlag()));

		return JSON.encode(retData);
	}

}
