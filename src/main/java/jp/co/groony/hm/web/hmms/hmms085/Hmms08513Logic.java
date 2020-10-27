package jp.co.groony.hm.web.hmms.hmms085;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmms.hmms080.Hmms08000Page;
import jp.co.groony.util.GrDate;

/**
 * LiveMembers店舗情報取得 ロジック
 * @author shirokawa
 */
public class Hmms08513Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08000Page.class);

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 *  売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * 予約ページ設定Dao
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 店舗情報取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagement(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectLmappOffice(companyCd, officeCd);
	}

	/**
	 * 前回来店日時取得
	 * @param kokyakuCd
	 * @return
	 */
	public Long getLastVisit(Integer companyCd, Integer officeCd, String kaiinNo){
		SalesDto sales = this.salesDao.salesLastVisit( companyCd,officeCd, kaiinNo,isDbVerUnder9());
		if(sales != null && sales.getSalSalesDate() != null){
			return sales.getSalSalesDate().getTime();
		}else{
			return null;
		}
	}

	/**
	 * 予約件数取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public int getCntReservation(Integer companyCd, Integer officeCd, String kyaKaiinNo){
		return this.reservationDao.selectReservationByKaiinNoOfficeCnt(companyCd, officeCd, kyaKaiinNo);
	}

	/**
	 * 顧客LiveMembersアプリ登録情報更新
	 * @param kokyakuLmappRegistration
	 * @param userId
	 * @return
	 */
	public int updateKokyakuLmappRegistration(KokyakuLmappRegistrationDto kokyakuLmappRegistration, String userId) {

		//最終利用日
		kokyakuLmappRegistration.setLastUseDate(GrDate.getSysTimestamp());
		//更新ユーザ
		kokyakuLmappRegistration.setUpdUser(userId);

		return this.kokyakuLmappRegistrationDao.updateLastUse(
				kokyakuLmappRegistration.getCompanyCd(),
				kokyakuLmappRegistration.getOfficeCd(),
				kokyakuLmappRegistration.getKokyakuCd(),
				kokyakuLmappRegistration.getAppPassword(),
				kokyakuLmappRegistration.getUpdUser(),
				kokyakuLmappRegistration.getLastUseDate(),
				kokyakuLmappRegistration.getFcmToken()
				);
	}

	/**
	 * ポイントシステム有効
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isPointActive(Integer companyCd, Integer officeCd) {
		PosSystemManageDto psm = this.posSystemManageDao.selectById2(companyCd, officeCd);
		if(psm != null && psm.isPsmPointActive()) {
			return true;
		}
		return false;
	}

}
