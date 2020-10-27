package jp.co.groony.hm.web.hmml.hmml020;

import java.util.List;

import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

/**
 * LiveMembersアプリ お知らせ一覧 ロジック
 *
 * @author ikemoto
 */
public class Hmml02006Logic extends HmmlAppLogic {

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
	 * お知らせ一覧件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param categoryCd
	 * @param toukouUserId
	 * @return
	 */
	public int selectOshiraseAllCnt(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd, String toukouUserId) {

		return this.reservationOshiraseDao.selectCntByKokyaku(companyCd, officeCd, kokyakuCd, categoryCd, toukouUserId, null);
	}

	/**
	 * お知らせ一覧
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param categoryCd
	 * @param toukouUserId
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<ReservationOshiraseDto> getOshiraseDtoList(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd, String toukouUserId, boolean sort_date_asc_flg,
			int dispCntFrom, int dispCntTo){

		return this.reservationOshiraseDao.selectByKokyaku(companyCd, officeCd, kokyakuCd, categoryCd, toukouUserId, null, sort_date_asc_flg,
											(dispCntFrom-1), (dispCntTo-dispCntFrom+1));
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
	 * カテゴリごとのお知らせ件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param toukouUserId
	 * @return
	 */
	public List<ReservationOshiraseCategoryDto> getOshiraseCntGroupByCategoryCd(Integer companyCd, Integer officeCd, Integer kokyakuCd, String toukouUserId) {
		return this.reservationOshiraseCategoryDao.selectOshiraseCntGroupByCategoryCd(companyCd, officeCd, kokyakuCd, toukouUserId);
	}

	/**
	 * 投稿者ごとのお知らせ件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param categoryCd
	 * @return
	 */
	public List<ReservationOshiraseDto> getOshiraseCntGroupByToukouUserId(Integer companyCd, Integer officeCd, Integer kokyakuCd, Integer categoryCd) {
		return this.reservationOshiraseDao.selectOshiraseCntGroupByToukouUserId(companyCd, officeCd, kokyakuCd, categoryCd);
	}

}
