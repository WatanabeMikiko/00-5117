package jp.co.groony.hm.web.hmml.hmml020;

import java.sql.Timestamp;

import jp.co.groony.hm.dao.KokyakuLmappOfficeDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.StepOshiraseDeliveryDao;
import jp.co.groony.hm.dto.KokyakuLmappOfficeDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;
import jp.co.groony.hm.dto.StepOshiraseDeliveryDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

/**
 * LiveMembersアプリ スタートページ ロジック
 * @author shirokawa
 */
public class Hmml02012Logic extends HmmlAppLogic {

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * LiveMembers お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * 顧客LiveMembersアプリ登録店舗Dao
	 */
	public KokyakuLmappOfficeDao kokyakuLmappOfficeDao;

	/**
	 * ステップメール LiveMembersお知らせ配信DAO
	 */
	public StepOshiraseDeliveryDao stepOshiraseDeliveryDao;


	/**
	 * 顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuLoginDto getKokyakuByCompanyCdKokyakuCd(Integer companyCd, Integer kokyakuCd){
		return this.kokyakuLoginDao.selectByCoKyaNo(companyCd, kokyakuCd);
	}

	/**
	 * プッシュ通知 予約のパラメータチェック
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public boolean checkPushReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String kyaKaiinNo){
		//予約があり、会員番号が一致していればOK
		ReservationDto res = this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);
		if(res != null){
			if(res.getKaiinNo().equals(kyaKaiinNo)){
				return true;
			}else{
				return false;
			}
		}else{
			return false;
		}
	}


	/**
	 * プッシュ通知 お知らせのパラメータチェック
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param kokyakuCd
	 * @return
	 */
	public boolean checkPushOshirase(Integer companyCd, Integer reservationOshiraseId, Integer kokyakuCd){
		//お知らせ公開顧客が存在すればOK
		ReservationOshiraseKokyakuDto ro = this.reservationOshiraseKokyakuDao.selectById(companyCd, reservationOshiraseId, kokyakuCd);
		if(ro != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * プッシュ通知 ステップメールのパラメータチェック
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param kokyakuCd
	 * @return
	 */
	public boolean checkPushStepOshirase(Integer companyCd, Integer stmgNo, Timestamp stmgSendDatetime, Integer kokyakuCd){
		//ステップメール LiveMembersお知らせ配信が存在すればOK
		StepOshiraseDeliveryDto sod = this.stepOshiraseDeliveryDao.selectById(companyCd, stmgNo, stmgSendDatetime, kokyakuCd);
		if(sod != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * プッシュ通知 バナーのパラメータチェック
	 * @param companyCd
	 * @param kokyakuCd
	 * @param officeCd
	 * @return
	 */
	public boolean checkPushBaner(Integer companyCd, Integer officeCd, Integer kokyakuCd){
		//登録店舗が存在すればOK
		KokyakuLmappOfficeDto klo = this.kokyakuLmappOfficeDao.selectById(companyCd, kokyakuCd, officeCd);
		if(klo != null){
			return true;
		}else{
			return false;
		}
	}

}
