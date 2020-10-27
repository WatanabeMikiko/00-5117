package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.HaUserHelpDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.hm.web.hmma.logic.OfficeLogic;
import jp.co.groony.util.GrDate;

/**
 * ヘルプ設定 ロジック
 * @author kyoya
 */
public class Hmma090A5Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ユーザ職種DAO
	 */
	public HaUserHelpDao haUserHelpDao;

	/**
	 * 予約DAO
	 */
	public ReservationDao reservationDao;

	/**
	 * オフィス共通ロジック
	 */
	public transient OfficeLogic officeLogic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient HmTenpoGroupLogic hmTenpoGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public List<FormListDto> getOfficeItems(Integer companyCd, Integer myTenpoGroupNo) {

		// オフィスCDリスト取得
		List<FormListDto> list = officeLogic.getOfficeCdLis(companyCd, true);

		// 所属店舗をリストから除く
		Integer myOfficeCd = hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(myTenpoGroupNo);
		if (myOfficeCd != null) {
			List<FormListDto> listTmp = new ArrayList<FormListDto>();

			String strMyOfficeCd = myOfficeCd.toString();
			for (FormListDto dto : list) {
				if (!strMyOfficeCd.equals(dto.getValue())) {
					listTmp.add(dto);
				}
			}
			list = listTmp;
		}

		list.add(0, new FormListDto("", ""));

		return list;

	}

	public List<HaUserHelpDto> getHaUserHelpItems(final Hmma090A5Page page) {

		return haUserHelpDao.selectAfter(
				page.targetHansokuUserDto.getCompanyCd(),
				page.targetHansokuUserDto.getHaUserId(),
				page.sortType090A5);
	}

	/**
	 * 販促ユーザヘルプの登録
	 */
	public int insHansokuUserHelp(final Hmma090A5Page page){

		HaUserHelpDto haUserHelpDto = new HaUserHelpDto();

		Timestamp helpStartTime = page.insHelpStart;
		Timestamp helpEndTime = page.insHelpEnd;

		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		Timestamp helpDate = page.insHelpDate;
		Integer helpOfficeCd = Integer.parseInt(page.insOfficeCd);
		String haUserId = page.targetHansokuUserDto.getHaUserId();
		Integer transitMinutes = page.insTransitMinutes;

		// ヘルプ日付チェック（今日より以前の日付が入力されていないか）
		if (helpDate.compareTo(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR")) < 0) {
			throw new SRuntimeException("Eapp1929");

		}
		// 出退勤時間大小チェック
		if (GrDate.checkTime(helpStartTime, helpEndTime)) {
			throw new SRuntimeException("Eapp1928");
		}
		// 日時重複チェック
		if (haUserHelpDao.selectCountOverlap(
				companyCd,
				helpDate,
				haUserId,
				GrDate.timestampToTime(page.insHelpStart),
				GrDate.timestampToTime(page.insHelpEnd),
				transitMinutes
				) > 0) {
			throw new SRuntimeException("Eapp1930");
		}

		// 予約存在チェック（ヘルプ先店舗以外の予約が入っていないか）
		int transitMinutesComplemented = 0;
		if (transitMinutes != null) {
			transitMinutesComplemented = transitMinutes;
		}
		List<ReservationDto> rsvList = reservationDao.selectReservationByTantouTime(
				companyCd,
				null,
				haUserId,
				helpDate,
				GrDate.addMinuteTimestamp(GrDate.combineDateTime(helpDate, helpStartTime, "SECOND"), transitMinutesComplemented * -1),
				GrDate.addMinuteTimestamp(GrDate.combineDateTime(helpDate, helpEndTime, "SECOND"), transitMinutesComplemented)
				);
		for (ReservationDto dto : rsvList) {
			if (!helpOfficeCd.equals(dto.getOfficeCd())) {
				throw new SRuntimeException("Eapp1927");
			}
		}

		// 同一キーのヘルプ番号の最大値を取得
		Integer maxHelpNo = haUserHelpDao.selectMaxHelpNo(
				companyCd,
				helpDate,
				helpOfficeCd,
				haUserId);

		// 登録
		haUserHelpDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		haUserHelpDto.setHelpDate(helpDate);
		haUserHelpDto.setHelpOfficeCd(helpOfficeCd);
		haUserHelpDto.setHaUserId(haUserId);
		haUserHelpDto.setHelpNo(maxHelpNo + 1);
		haUserHelpDto.setHelpStartTime(helpStartTime);
		haUserHelpDto.setHelpEndTime(helpEndTime);
		haUserHelpDto.setTransitMinutes(transitMinutes);
		haUserHelpDto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		haUserHelpDto.setSyncKbn("0");
		haUserHelpDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		haUserHelpDto.setRegDate(GrDate.getSysTimestamp());
		haUserHelpDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		haUserHelpDto.setTimestamp(GrDate.getSysTimestamp());

		int cnt;

		try{
			cnt = haUserHelpDao.insert(haUserHelpDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 販促ユーザヘルプの削除
	 */
	public int delHansokuUserHelp(final HaUserHelpDto dto){

		// 予約存在チェック
		if (reservationDao.selectReservationByTantouTime(
				dto.getCompanyCd(),
				dto.getHelpOfficeCd(),
				dto.getHaUserId(),
				dto.getHelpDate(),
				GrDate.combineDateTime(dto.getHelpDate(), dto.getHelpStartTime(), "SECOND"),
				GrDate.combineDateTime(dto.getHelpDate(), dto.getHelpEndTime(), "SECOND")
				).size() > 0) {
			throw new SRuntimeException("Eapp1931");
		}

		int cnt;

		try{
			cnt = haUserHelpDao.delete(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

}
