package jp.co.groony.hm.web.hmms.hmms080;

import java.io.File;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.hm.dto.PosSyncTableDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.logic.PosSyncDownLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;


/**
 * POS同期（上り）の1回あたりの上限件数取得 ロジッククラス
 * 下りの同期日時（終了）も同時に取得する(2014-07-17追加)
 * @author shirokawa
 */
public class Hmms08007Logic extends Hmms080Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;

	/**
	 * POS端末Dao
	 */
	public PosTermDao posTermDao;

	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	public PosSyncDownManagementDao posSyncDownManagementDao;
	/**
	 * 同期処理（下り）ロジック
	 */
	public PosSyncDownLogic posSyncDownLogic;

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08007Logic.class);

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * POS端末に送るJSONデータを生成する。
	 */
	public String createJsonData( final Integer companyCd, final Integer officeCd, final String termId, final Map<String, String> tableList ) throws Exception {

		LinkedHashMap<String, String> upLimitHashMap = new LinkedHashMap<String, String>();

		Integer upLimit = this.hmCommonLogic.getIntegerParam(companyCd, null, "pos.sync.up.limit");

		if(upLimit != null){
			upLimitHashMap.put("pos.sync.up.limit", upLimit.toString());
		}

		//同期日時（終了）（現在のDB時間）
		Timestamp syncKeyDateEnd = this.posSyncTableDao.selectCurrentTimestamp();

		if(syncKeyDateEnd != null){
			upLimitHashMap.put("syncKeyDateEndStr", syncKeyDateEnd.toString());
		}

		//テーブルリストが有る場合のみ下りスキップリストを作成する（バージョンアップ前のPOSとの互換性のため）
		if(tableList != null){
			//POS端末取得（下り件数を求めるために使用）
			PosTermDto posTermDto = this.posTermDao.selectById(companyCd, officeCd, termId);
			//下りスキップリストを作成する
			List<String> downSkipTableList = new ArrayList<String>();

			for(Map.Entry<String, String> entry : tableList.entrySet()){
				String tableName = entry.getKey();
				String syncKeyDateStr = entry.getValue();
				if(syncKeyDateStr == null){
					syncKeyDateStr = "1970-01-01 00:00:00";
				}
				Timestamp syncKeyDate = Timestamp.valueOf( syncKeyDateStr );

				//POS同期テーブル取得
				PosSyncTableDto pst = this.posSyncDownLogic.getPosSyncTable(tableName);
				//同期データ件数
				PosSyncDownManagementDto psdm = new PosSyncDownManagementDto();
				psdm.setCompanyCd(companyCd);
				psdm.setOfficeCd(officeCd);
				psdm.setTableName(tableName);
				psdm.setCompanyFlag(pst.getCompanyFlag());
				psdm.setOfficeFlag(pst.getOfficeFlag());
				psdm.setKokyakuOfficeSearchFlag(false);
				if (tableName.equals("kokyaku")
						|| tableName.equals("kokyaku_member_rank")
						|| tableName.equals("kokyaku_rezept")
						|| tableName.equals("medical_interval_manage")
						|| tableName.equals("sales_course_tickets")
						|| tableName.equals("sales_course_tickets_details")
						|| tableName.equals("sales_course_tickets_details_tmp")) {
					PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);
					if (psmcDto != null && psmcDto.isKokyakuOfficeSearchFlag() && posTermDto.getKokyakuMappingStatus() > 0) {
						psdm.setKokyakuOfficeSearchFlag(true);
					}
				}
				psdm.setSyncKeyDateStart(syncKeyDate);
				psdm.setSyncKeyDateEnd(syncKeyDateEnd);

				boolean exists = true;
				//所属店舗顧客検索 販売済コースチケット用
				if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_sales_course_tickets(psdm);

				//所属店舗顧客検索 販売済コースチケット明細用
				} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets_details")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_sales_course_tickets_details(psdm);

				//所属店舗顧客検索 販売済コースチケット明細(会計前保存用)用
				} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("sales_course_tickets_details_tmp")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_sales_course_tickets_details_tmp(psdm);

				//所属店舗顧客検索 施術間隔管理用
				} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("medical_interval_manage")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_by_kaiin_no(psdm);

				//所属店舗顧客検索 会員ランクと顧客の紐付け
				} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("kokyaku_member_rank")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_by_kokyaku_cd(psdm);

				//所属店舗顧客検索 顧客 他社レセコン連携 保険情報と顧客の紐付け
				} else if (psdm.isKokyakuOfficeSearchFlag() && tableName.equals("kokyaku_rezept")) {

					exists = this.posSyncDownManagementDao.selectExistsSyncData_by_kokyaku_cd(psdm);

				} else {
					exists = this.posSyncDownManagementDao.selectExistsSyncData(psdm);
				}

				if(!exists){
					downSkipTableList.add(tableName);
				}
			}

			upLimitHashMap.put("downSkipTableList", JSON.encode(downSkipTableList));
		}

		return JSON.encode(upLimitHashMap);

	}

	/**
	 * POS同期不可時間か？
	 * @return
	 */
	public boolean isPosSyncNotTime(String logTerm) {

		try {

			HmProp hmProp = new HmProp();
			String filePath = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.ANDROID_POS_FOLDER_NAME + File.separator + HmConst.POS_SYNC_NOT_TIME_FILE_NAME;

			String text = GrFile.readTextFile(filePath, "UTF-8", false, 100);

			//ファイルが読み込めなかったときは同期する。
			if(text == null) return false;

			String[] textArray = text.split("\r\n");

			for(String notTime : textArray) {

				if(GrStr.isBlank(notTime))continue;
				if(notTime.substring(0, 1).equals("#"))continue;

				if(!notTime.matches("[0-9]{4}-[0-9]{4}")) {
					logger.warn("フォーマットエラー " + logTerm + " notTime:" + notTime);
					continue;
				}

				Integer startHour = Integer.parseInt(notTime.substring(0, 2));
				Integer startMinute = Integer.parseInt(notTime.substring(2, 4));
				Integer endHour = Integer.parseInt(notTime.substring(5, 7));
				Integer endMinute = Integer.parseInt(notTime.substring(7, 9));

				if(startHour < 0 || startHour > 23
						|| startMinute < 0 || startMinute > 59
						|| endHour < 0 || endHour > 23
						|| endMinute < 0 || endMinute > 59) {
					logger.warn("時刻指定エラー " + logTerm + " notTime:" + notTime);
					continue;
				}

				Calendar nowCalendar = Calendar.getInstance();

				Calendar startCalendar = Calendar.getInstance();
				startCalendar.set(Calendar.HOUR_OF_DAY , startHour);
				startCalendar.set(Calendar.MINUTE, startMinute);
				startCalendar.set(Calendar.SECOND, 0);
				startCalendar.set(Calendar.MILLISECOND, 0);

				Calendar endCalendar = Calendar.getInstance();
				endCalendar.set(Calendar.HOUR_OF_DAY , endHour);
				endCalendar.set(Calendar.MINUTE, endMinute);
				endCalendar.set(Calendar.SECOND, 0);
				endCalendar.set(Calendar.MILLISECOND, 0);

				if(startCalendar.getTimeInMillis() >= endCalendar.getTimeInMillis()) {
					if(nowCalendar.getTimeInMillis() < startCalendar.getTimeInMillis()) {
						startCalendar.add(Calendar.DATE, -1);
					}else {
						endCalendar.add(Calendar.DATE, 1);
					}
				}

				//logger.debug("start:" + new Timestamp(startCalendar.getTimeInMillis()));
				//logger.debug("end  :" + new Timestamp(endCalendar.getTimeInMillis()));
				//logger.debug("now  :" + new Timestamp(nowCalendar.getTimeInMillis()));

				if(startCalendar.getTimeInMillis() < nowCalendar.getTimeInMillis()
						&& nowCalendar.getTimeInMillis() < endCalendar.getTimeInMillis()) {
					logger.info("POS同期不可時間につき同期停止 " + logTerm +" notTime:" + notTime);
					return true;
				}

				logger.debug("POS同期不可時間外 " + logTerm +" notTime:" + notTime);
			}

			return false;

		}catch(Exception e) {

			logger.warn("POS同期不可時間チェックでException発生 " + logTerm, e);
			//ファイルが読み込めなかったときは同期する。
			return false;
		}


	}

}
