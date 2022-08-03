package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;

import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.util.GrDate;


/**
 * 予約メモ編集、施術メモ編集
 * @author shirokawa
 */
public class Hmma02806Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;

	/**
	 * 商品グループDAO
	 */
	public SalesDao salesDao;

	/**
	 * 電子カルテビューティー診断情報Dao
	 */
	public KarteFeatureBeautyDiagnosisDao karteFeatureBeautyDiagnosisDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 予約取得
//	 * @param companyCd
//	 * @param officeCd
//	 * @param termId
//	 * @param reservationCd
//	 * @return
//	 */
//	public ReservationDto selectReservation(Integer companyCd,Integer officeCd, String termId, Long reservationCd){
//		return this.reservationDao.selectReservationByPrimaryKey(companyCd, officeCd, termId, reservationCd);
//	}

	/**
	 * カルテ情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public KarteDto getKarte(Integer companyCd,Integer officeCd, String termId, Long reservationCd){
		return this.karteDao.selectById(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 売上取得
	 * @param companyCd
	 * @param officeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	public SalesDto getSales(Integer companyCd,Integer officeCd, String salTermId, Integer salesNo){
		return this.salesDao.selectById(companyCd, officeCd, salTermId, salesNo);
	}

	/**
	 * カルテのメモ保存
	 * @param karteDto
	 * @param memo
	 * @param userId
	 */
	public void saveKarteMemo(ReservationDto reservationDto, KarteDto karteDto, String memo, String userId){
		if(karteDto == null || karteDto.getCompanyCd() == null){
			karteDto = new KarteDto();
			karteDto.setCompanyCd(reservationDto.getCompanyCd());
			karteDto.setOfficeCd(reservationDto.getOfficeCd());
			karteDto.setTermId(reservationDto.getTermId());
			karteDto.setReservationCd(reservationDto.getReservationCd());
			karteDto.setImageServerSaveFlag(true);
			karteDto.setImagePath1(null);
			karteDto.setImagePath2(null);
			karteDto.setImagePath3(null);
			karteDto.setMemoText(memo);
			karteDto.setRegUser(userId);
			karteDto.setRegDate(GrDate.getSysTimestamp());
			karteDto.setUpdUser(userId);
			karteDto.setTimestamp(GrDate.getSysTimestamp());
			this.karteDao.insert(karteDto);

			//電子カルテデータがない場合は予約日が一番新しい電子カルテデータを取得する
			KarteDto lastKarte = this.karteDao.selectLastKarteByKaiinNo2(reservationDto.getCompanyCd(),
					reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd(),
					reservationDto.getKaiinNo());
			List<KarteFeatureBeautyDiagnosisDto> featureList = null;
			if(lastKarte != null) {
				//予約日が一番新しい電子カルテデータからビューティー診断情報を取得する
				featureList = this.karteFeatureBeautyDiagnosisDao.selectByReservationCd(lastKarte.getCompanyCd(),
						lastKarte.getOfficeCd(), lastKarte.getTermId(), lastKarte.getReservationCd());
				for (KarteFeatureBeautyDiagnosisDto kfbdDto: featureList) {
					kfbdDto.setTermId(reservationDto.getTermId());
					kfbdDto.setReservationCd(reservationDto.getReservationCd());
					kfbdDto.setRegUser(userId);
					kfbdDto.setRegDate(GrDate.getSysTimestamp());
					kfbdDto.setUpdUser(userId);
					kfbdDto.setTimestamp(GrDate.getSysTimestamp());
					this.karteFeatureBeautyDiagnosisDao.insert(kfbdDto);
				}
			}

		}else{
			karteDto.setMemoText(memo);
			karteDto.setUpdUser(userId);
			this.karteDao.update(karteDto);
		}
	}

	/**
	 * 売上メモの保存
	 * @param salesDto
	 * @param memo
	 * @param userId
	 */
	public void saveSalesMemo(SalesDto salesDto, String memo, String userId){
		this.salesDao.updateSalesMemo(salesDto.getCompanyCd(), salesDto.getOfficeCd(), salesDto.getSalTermId(), salesDto.getSalesNo(), memo, userId);
	}

	/**
	 * カルテ更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @return
	 */
	public Integer updateKyaKarte(Integer companyCd, Integer kokyakuCd, String kyaKarte,HansokuUserDto huDto){
		return this.kokyakuDao.updateKyaKarte(companyCd, kokyakuCd, kyaKarte, huDto.getHaUserId());
	}

}
