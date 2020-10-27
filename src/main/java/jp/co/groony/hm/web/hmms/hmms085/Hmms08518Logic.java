package jp.co.groony.hm.web.hmms.hmms085;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.StepOshiraseDeliveryDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;
import jp.co.groony.hm.dto.StepOshiraseDeliveryDto;

/**
 * LiveMembersプッシュ通知の顧客チェック ロジック
 * @author shirokawa
 */
public class Hmms08518Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * LiveMembers お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * ステップメール LiveMembersお知らせ配信DAO
	 */
	public StepOshiraseDeliveryDao stepOshiraseDeliveryDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * カンマ区切りの顧客コードリストをIntegerのリスト化する
	 * @param kokyakuCdListString
	 * @param logger
	 * @return
	 */
	public List<Integer> splitKokyakuCd(String kokyakuCdListString, Logger logger){
		if(kokyakuCdListString == null) {
			return null;
		}
		String[] kokyakuCdStringArray = kokyakuCdListString.split(",");
		List<Integer> kokyakuCdList = new ArrayList<Integer>();
		Integer kokyakuCd;
		for(String kokyakuCdString : kokyakuCdStringArray) {
			try {
				kokyakuCd = Integer.parseInt(kokyakuCdString);
				kokyakuCdList.add(kokyakuCd);
			}catch(Exception e) {
				logger.error("顧客コードInteger変換失敗 kokyakuCdListString:" + kokyakuCdListString + " kokyakuCdString:" + kokyakuCdString , e);
			}
		}
		return kokyakuCdList;
	}

	/**
	 * プッシュ通知の顧客コードを取得
	 *  顧客コード候補リストから該当する顧客コードを返す
	 * @param companyCd
	 * @param officeCd
	 * @param openParam
	 * @param kokyakuCdList
	 * @return
	 * @throws Exception
	 */
	public Integer getPushKokyakuCd(Integer companyCd, Integer officeCd, String openParam, List<Integer> kokyakuCdList)throws Exception{
		String[] opemParamArray = openParam.split("-");
		if("reservation".equals(opemParamArray[0])){
			if(opemParamArray.length != 5){
				throw new Exception("openParamエラー openParam:" + openParam);
			}
			Integer opemParamCompanyCd = Integer.parseInt(opemParamArray[1]);
			Integer opemParamOfficeCd = Integer.parseInt(opemParamArray[2]);
			String opemParamTermId = opemParamArray[3];
			Long opemParamReservationCd = Long.parseLong(opemParamArray[4]);
			if(!companyCd.equals(opemParamCompanyCd)) {
				throw new Exception("パラメータの会社コードが違う companyCd:" + companyCd + " openParam:" + openParam);
			}
			if(!officeCd.equals(opemParamOfficeCd)) {
				throw new Exception("パラメータの店舗コードが違う officeCd:" + officeCd + " openParam:" + openParam);
			}
			ReservationDto reservation = this.reservationDao.selectById(opemParamCompanyCd, opemParamOfficeCd, opemParamTermId, opemParamReservationCd);
			if(reservation == null) {
				throw new Exception("該当予約なし openParam:" + openParam);
			}
			KokyakuDto kokyaku;
			for(Integer kokyakuCd : kokyakuCdList) {
				kokyaku = this.kokyakuDao.selectById(opemParamCompanyCd, kokyakuCd);
				if(kokyaku != null) {
					if(kokyaku.getKyaKaiinNo().equals(reservation.getKaiinNo())) {
						if(this.kokyakuLmappRegistrationDao.selectCheckKokyaku(opemParamCompanyCd, opemParamOfficeCd, kokyaku.getKokyakuCd())) {
							return kokyaku.getKokyakuCd();
						}
					}
				}
			}
		}else if("oshirase".equals(opemParamArray[0])){
			if(opemParamArray.length != 3){
				throw new Exception("openParamエラー openParam:" + openParam);
			}
			Integer opemParamCompanyCd = Integer.parseInt(opemParamArray[1]);
			Integer opemParamReservationOshiraseId = Integer.parseInt(opemParamArray[2]);
			if(!companyCd.equals(opemParamCompanyCd)) {
				throw new Exception("パラメータの会社コードが違う companyCd:" + companyCd + " openParam:" + openParam);
			}
			for(Integer kokyakuCd : kokyakuCdList) {
				//お知らせ公開顧客が存在すればOK
				ReservationOshiraseKokyakuDto ro = this.reservationOshiraseKokyakuDao.selectById(opemParamCompanyCd, opemParamReservationOshiraseId, kokyakuCd);
				if(ro != null){
					if(this.kokyakuLmappRegistrationDao.selectCheckKokyaku(opemParamCompanyCd, officeCd, ro.getKokyakuCd())) {
						return ro.getKokyakuCd();
					}
				}
			}
		}else if("steposhirase".equals(opemParamArray[0])){
			if(opemParamArray.length != 4){
				throw new Exception("openParamエラー openParam:" + openParam);
			}
			Integer opemParamCompanyCd = Integer.parseInt(opemParamArray[1]);
			Integer opemParamStmgNo = Integer.parseInt(opemParamArray[2]);
			Timestamp opemParamStmgSendDatetime = new Timestamp(Long.parseLong(opemParamArray[3]));
			if(!companyCd.equals(opemParamCompanyCd)) {
				throw new Exception("パラメータの会社コードが違う companyCd:" + companyCd + " openParam:" + openParam);
			}
			for(Integer kokyakuCd : kokyakuCdList) {
				//ステップメール LiveMembersお知らせ配信が存在すればOK
				StepOshiraseDeliveryDto sod = this.stepOshiraseDeliveryDao.selectById(opemParamCompanyCd, opemParamStmgNo, opemParamStmgSendDatetime, kokyakuCd);
				if(sod != null){
					if(this.kokyakuLmappRegistrationDao.selectCheckKokyaku(opemParamCompanyCd, officeCd, kokyakuCd)) {
						return sod.getKokyakuCd();
					}
				}
			}
		}else if("baner".equals(opemParamArray[0])){
			if(opemParamArray.length != 3){
				throw new Exception("openParamエラー openParam:" + openParam);
			}
			Integer opemParamCompanyCd = Integer.parseInt(opemParamArray[1]);
			Integer opemParamOfficeCd = Integer.parseInt(opemParamArray[2]);
			if(!companyCd.equals(opemParamCompanyCd)) {
				throw new Exception("パラメータの会社コードが違う companyCd:" + companyCd + " openParam:" + openParam);
			}
			if(!officeCd.equals(opemParamOfficeCd)) {
				throw new Exception("パラメータの店舗コードが違う officeCd:" + officeCd + " openParam:" + openParam);
			}
			for(Integer kokyakuCd : kokyakuCdList) {
				if(this.kokyakuLmappRegistrationDao.selectCheckKokyaku(opemParamCompanyCd, opemParamOfficeCd, kokyakuCd)) {
					return kokyakuCd;
				}
			}
		}
		return null;
	}

}
