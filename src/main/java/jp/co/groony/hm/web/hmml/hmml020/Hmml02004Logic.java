package jp.co.groony.hm.web.hmml.hmml020;

import java.util.List;

import jp.co.groony.hm.dao.RankUpPatientRegistrationCardDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RankUpPatientRegistrationCardDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

/**
 * LiveMembersアプリ 店舗トップ ロジック
 * @author shirokawa
 */
public class Hmml02004Logic extends HmmlAppLogic {

	/**
	 * 売上グループDao
	 */
	public ReservationDao reservationDao;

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
	 * ランクアップ診察券DAO
	 */
	public RankUpPatientRegistrationCardDao rankUpPatientRegistrationCardDao;

	/**
	 * 店舗取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd){
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}

	/**
	 * 直近の予約取得
	 * @param kokyakuLoginDto
	 * @param officeCd
	 * @return
	 */
	public ReservationDto getFirstReservation(KokyakuLoginDto kokyakuLoginDto, Integer officeCd){
		return this.reservationDao.selectFirstReservation(	kokyakuLoginDto.getCompanyCd(), officeCd, kokyakuLoginDto.getKyaKaiinNo());
	}

	/**
	 * 顧客のパスワード取得
	 * @param kokyakuCd
	 * @return
	 */
	public String getKyaPass(Integer kokyakuCd){

		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);

		return kyaDto.getKyaPass();
	}

	/**
	 * お知らせ一覧（店舗トップ用）
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<ReservationOshiraseDto> getOshiraseDtoList(Integer companyCd, Integer officeCd, Integer kokyakuCd){
		return this.reservationOshiraseDao.selectByKokyaku(companyCd, officeCd, kokyakuCd, null, null, null, false, 0, 5);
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
	 * ランクアップ診察券のイメージ取得
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	public String getRankUpPatientRegistrationCardImgUrl(Integer companyCd, Integer officeCd, String kaiinNo) {

		RankUpPatientRegistrationCardDto ruprc = this.rankUpPatientRegistrationCardDao.selectRankUpPatientRegistrationCardByKaiinNo(companyCd, officeCd, kaiinNo);
		if(ruprc == null)return null;

		return ruprc.getRuprcImgUrl();
	}

}
