package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.RinxEventDao;
import jp.co.groony.hm.dao.RinxEventOfficeGrantedPointDao;
import jp.co.groony.hm.dao.RinxEventTeamDao;
import jp.co.groony.hm.dao.RinxEventUserRoleDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.hm.dto.RinxEventTeamDto;
import jp.co.groony.util.GrDate;

/**
 * RINX イベント集計バッチ
 *
 * @author ikemoto
 */
public abstract class Hmma090D3STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma090D3STask.class);


	/**
	 * リンクスイベントDao
	 */
	public RinxEventDao rinxEventDao;

	/**
	 * イベントに参加するチームDao
	 */
	public RinxEventTeamDao rinxEventTeamDao;

	/**
	 * イベントの対象職種DAO
	 */
	public RinxEventUserRoleDao rinxEventUserRoleDao;

	/**
	 * 店舗獲得ポイントDao
	 */
	public RinxEventOfficeGrantedPointDao rinxEventOfficeGrantedPointDao;

	/**
	 * パラメータマスタ（会社単位）DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask() {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			this.result();
		}catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * ダミーメソッド
	 * DBのトランザクションをautocommitにさせるため
	 *
	 */
	public void dummyProc(){

	}

	/**
	 * メイン
	 *
	 */
	public void result() {

		clog.info("■■■■■RINX イベント集計バッチ START■■■■■");

		//過去集計
		List<CParamMastDto> cParamMastDtoList = this.cParamMastDao.selectByParamCd("rinx.event.sum.past_month_YYYYMM");
		if (cParamMastDtoList != null && cParamMastDtoList.size() > 0) {

			clog.info("■■■■■RINX イベント集計バッチ 過去集計 START■■■■■");

			for (CParamMastDto cParamMastDto : cParamMastDtoList) {
				this.ranking(cParamMastDto.getParamValue(), cParamMastDto.getCompanyCd());
			}

			clog.info("■■■■■RINX イベント集計バッチ 過去集計 END■■■■■");
		}

		clog.info("■■■■■RINX イベント集計バッチ 当月集計 START■■■■■");

		//当月集計（前日分）
		String targetYYYYMM = GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyyMM");
		this.ranking(targetYYYYMM, null);

		clog.info("■■■■■RINX イベント集計バッチ 当月集計 END■■■■■");

		clog.info("■■■■■RINX イベント集計バッチ END ■■■■■");
	}

	/**
	 * 集計
	 *
	 * @param targetYYYYMM
	 * @param companyCd
	 */
	public void ranking(String targetYYYYMM, Integer companyCd) {

		//対象イベント
		List<RinxEventDto> rinxEventDtoList = this.rinxEventDao.selectByYYYYMM(targetYYYYMM, companyCd, null);		
		if (rinxEventDtoList != null) {

			for (RinxEventDto rinxEventDto : rinxEventDtoList) {

				clog.info("■■■■■RINX イベント集計バッチ イベントタイトル：" + rinxEventDto.getEventTitle() + " ■■■■■");

				boolean rinxEventUserRoleFlag = this.rinxEventUserRoleDao.selectCountByEventId(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId()) > 0;

				//イベントチーム
				List<RinxEventTeamDto> rinxEventTeamDtoList = this.rinxEventTeamDao.selectByEventId(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId());
				if (rinxEventTeamDtoList != null) {
					for (RinxEventTeamDto rinxEventTeamDto : rinxEventTeamDtoList) {

						try {
							//チーム集計
							this.updateEventTeamSumVal(rinxEventTeamDto.getCompanyCd(), rinxEventTeamDto.getEventId(), rinxEventTeamDto.getEventTeamId(),
									rinxEventDto.getEventStartDate(), rinxEventDto.getEventEndDate(), rinxEventDto.getTargetDataKbn(), HmConst.BATCH_SYSTEM_USERID,
									rinxEventTeamDto.getEventTeamName(), rinxEventUserRoleFlag);

						} catch (Exception e) {
							exceptionPrint(e);
						}

						try{
							Thread.sleep(300);
						}catch(InterruptedException e){}
					}
				}

				//順位の更新
				try {
					this.updateRank(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId(), HmConst.BATCH_SYSTEM_USERID);
				} catch (Exception e) {
					exceptionPrint(e);
				}

				//現在日時 >= イベント終了日の場合、店舗獲得ポイントを設定する。
				if (GrDate.addDate(GrDate.getSysTimestamp(), -1).compareTo(rinxEventDto.getEventEndDate()) >= 0) {
					//店舗の獲得ポイントを削除
					try {
						this.deleteOfficeGrantedPoint(rinxEventDto.getCompanyCd(), rinxEventDto.getEventId());
					} catch (Exception e) {
						exceptionPrint(e);
					}
	
					//イベントチーム
					if (rinxEventTeamDtoList != null) {
						for (RinxEventTeamDto rinxEventTeamDto : rinxEventTeamDtoList) {
	
							try {
								//チームに所属する店舗に獲得ポイントを付与
								this.insertOfficeGrantedPoint(rinxEventTeamDto.getCompanyCd(), rinxEventTeamDto.getEventId(),
										rinxEventTeamDto.getEventTeamId(), HmConst.BATCH_SYSTEM_USERID);
	
							} catch (Exception e) {
								exceptionPrint(e);
							}
	
							try{
								Thread.sleep(300);
							}catch(InterruptedException e){}
						}
					}
				}

				try{
					Thread.sleep(500);
				}catch(InterruptedException e){}
			}
		}
	}

	/**
	 * チーム集計
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param targetYYYYMM
	 * @param targetDataKbn
	 * @param userId
	 * @param eventTeamName
	 * @param rinxEventUserRoleFlag
	 */
	public void updateEventTeamSumVal(Integer companyCd, Integer eventId, Integer eventTeamId, Timestamp eventStartDate, Timestamp eventEndDate, String targetDataKbn,
			String userId, String eventTeamName, boolean rinxEventUserRoleFlag) {

		//集計
		Float saleProceedsSum = this.rinxEventDao.selectSumByEventIdEventTeamId(companyCd, eventId, eventTeamId, targetDataKbn, eventStartDate, eventEndDate, rinxEventUserRoleFlag);
		if (!HmConst.RINX_EVENT_URIAGE.equals(targetDataKbn)) {
			//売掛金支払金額取得
			saleProceedsSum += this.rinxEventDao.getReceivablePayment(companyCd, eventId, eventTeamId, targetDataKbn, eventStartDate, eventEndDate, rinxEventUserRoleFlag);
		}
		if (HmConst.RINX_EVENT_ABILITY.equals(targetDataKbn) || HmConst.RINX_EVENT_TUIKA.equals(targetDataKbn)) {
			//インポート売掛金支払金額取得
			saleProceedsSum += this.rinxEventDao.getReceivableImportPayment(companyCd, eventId, eventTeamId, eventStartDate, eventEndDate, rinxEventUserRoleFlag);
		}
		if (HmConst.RINX_EVENT_ABILITY.equals(targetDataKbn)) {
			//チケット解約返金額取得
			saleProceedsSum += this.rinxEventDao.getCancelTicketAmount(companyCd, eventId, eventTeamId, eventStartDate, eventEndDate, rinxEventUserRoleFlag);
		}
		if (HmConst.RINX_EVENT_ABILITY.equals(targetDataKbn)) {
			int abilityCount = this.rinxEventDao.getAbilityCount(companyCd, eventId, eventTeamId, targetDataKbn, eventStartDate, eventEndDate, rinxEventUserRoleFlag);
			if (abilityCount != 0) {
				saleProceedsSum = saleProceedsSum / (float)abilityCount;
			} else {
				saleProceedsSum = 0f;
			}
		}
		this.rinxEventTeamDao.updateSumVal(companyCd, eventId, eventTeamId, saleProceedsSum, userId);

		clog.info("■■■■■RINX イベント集計バッチ チーム名：" + eventTeamName + " 集計値：" + saleProceedsSum + " ■■■■■");
	}

	/**
	 * 順位の更新
	 *
	 * @param companyCd
	 * @param eventId
	 * @param userId
	 */
	public void updateRank(Integer companyCd, Integer eventId, String userId) {

		//順位の更新
		this.rinxEventTeamDao.updateRank(companyCd, eventId, userId);
	}

	/**
	 * 店舗の獲得ポイントを削除
	 *
	 * @param companyCd
	 * @param eventId
	 */
	public void deleteOfficeGrantedPoint(Integer companyCd, Integer eventId) {
		this.rinxEventOfficeGrantedPointDao.deleteByEventId(companyCd, eventId);
	}

	/**
	 * チームに所属する店舗に獲得ポイントを付与
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param userId
	 */
	public void insertOfficeGrantedPoint(Integer companyCd, Integer eventId, Integer eventTeamId, String userId) {
		this.rinxEventOfficeGrantedPointDao.insertByEventTeamId(companyCd, eventId, eventTeamId, userId);
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
				elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}

}
