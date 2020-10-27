package jp.co.groony.hm.web.hmml.hmml020;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

/**
 * LiveMembersアプリ お知らせ詳細 ロジック
 *
 * @author ikemoto
 */
public class Hmml02007Logic extends HmmlAppLogic {

	/**
	 * お知らせ
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * お知らせカテゴリ
	 */
	public ReservationOshiraseCategoryDao reservationOshiraseCategoryDao;

	/**
	 * ステップメール LiveMembersお知らせのカテゴリー DAO
	 */
	public StepOshiraseCategoryDao stepOshiraseCategoryDao;

	/**
	 * お知らせ取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public ReservationOshiraseDto getOshiraseDto(Integer companyCd, Integer reservationOshiraseId, Integer stmgNo, Timestamp stmgSendDatetime, Integer kokyakuCd) {

		if(reservationOshiraseId != null) {
			return this.reservationOshiraseDao.selectById(companyCd, reservationOshiraseId);
		}else if(stmgNo != null && stmgSendDatetime != null && kokyakuCd != null) {
			return this.reservationOshiraseDao.selectStmgById(companyCd, stmgNo, stmgSendDatetime, kokyakuCd);
		}else {
			return null;
		}

	}

	/**
	 * カテゴリの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseCategoryDto> getOshiraseCategoryDtoList(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseCategoryDao.selectByOshiraseId(companyCd, reservationOshiraseId);
	}

	/**
	 * カテゴリの取得(ステップメール)
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public List<StepOshiraseCategoryDto> getStepOshiraseCategoryDtoList(Integer companyCd, Integer stmgNo) {
		return this.stepOshiraseCategoryDao.selectByStmgNo(companyCd, stmgNo);
	}

	/**
	 * お知らせ 新着5件
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param exclusionReservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseDto> getOshiraseDtoList(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer exclusionReservationOshiraseId){

		return this.reservationOshiraseDao.selectByKokyaku(companyCd, officeCd, kokyakuCd, null, null, exclusionReservationOshiraseId, false, 0, 5);
	}
}
