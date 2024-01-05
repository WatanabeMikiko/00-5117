/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.util.GrDate;

/**
 * 予約管理-コースチケット商品工程担当者 ロジック
 * 
 * @author ikemoto
 *
 */
public class Hmma02816aLogic extends Hmma028Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 店舗グループマッピングTBL DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 指定店舗にユーザーが所属しているか判定する
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @return
	 */
	public int existByHaUserIdOfficeCd(Integer companyCd, Integer officeCd, String tantouId) {
		return tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, tantouId);
	}

	/**
	 * 指定店舗のヘルプユーザーのリストを取得する
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDate
	 * @return
	 */
	public List<HaUserHelpDto> selectListByHelpUser(Integer companyCd, Integer officeCd, String tantouId,
			Timestamp reservationDate) {
		return this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, tantouId, reservationDate);
	}

	/**
	 * ストップウォッチの初期表示時間を設定
	 * 
	 * @param treatmentStartTime
	 * @param treatmentTime
	 * @param dispTreatmentTime
	 * @param zikkouFlag
	 * @return
	 */
	public String stopWatchSetDispTime(Timestamp treatmentStartTime, Timestamp treatmentTime, String dispTreatmentTime,
			boolean zikkouFlag) {
		// 表示時間(返り値)
		String dispTime = "00:00";
		// ストップウォッチの表示用施術時間に初期値付与
		if (treatmentStartTime == null && dispTreatmentTime == null) {
			return dispTime;
			// スタートした時間から現在時間とを比較して経過時間を表示(スタート⇒ストップ時)
		} else if (treatmentStartTime != null && zikkouFlag == true) {
			// スタート時刻を取得
			Timestamp startTime = treatmentStartTime;
			// 現在時間の設定(ミリ秒以下切り捨て)
			Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
			// 差の計算のためにミリ秒へ変換
			long startTimeMs = startTime.getTime();
			long nowTimeMs = nowTime.getTime();
			long treatmentTimeMs = 0;
			if (treatmentTime != null) {
				treatmentTimeMs = treatmentTime.getTime();
			}
			int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
			// 表示時間に変換
			dispTime = dispTimeConversion(GrDate.addSecondTimestamp(new Timestamp(0), timeDiff));
			// 経過時間を表示(ストップ⇒スタート時)
		} else if (treatmentStartTime != null && zikkouFlag == false) {
			long treatmentTimeMs = 0;
			if (treatmentTime != null) {
				treatmentTimeMs = treatmentTime.getTime();
			}
			int timeDiff = (int) ((treatmentTimeMs) / (1000));
			// 表示時間に変換
			dispTime = dispTimeConversion(GrDate.addSecondTimestamp(new Timestamp(0), timeDiff));
		}
		return dispTime;
	}

	/**
	 * 表示時間を制限するために変換
	 * 
	 * @param date
	 * @return
	 */
	public String dispTimeConversion(Timestamp time) {
		long baseTime = time.getTime() / 1000;
		int min = (int) (baseTime / (60));
		int sec = (int) (baseTime % (60));
		if (99 < min) {
			min = 99; // 表示スペースの都合で表示上の最大値を設定
		}
		String mm = String.format("%02d", min);
		String ss = String.format("%02d", sec);
		String convDispTime = (mm + ":" + ss);

		return convDispTime;
	}
}
