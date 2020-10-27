/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dao.ReservationGoodsProcessChargeDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.util.GrDate;



/**
 * 予約管理-商品工程担当者 ロジック
 * @author ikemoto
 *
 */
public class Hmma02816Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品工程施術担当者（予約時）Dao
	 */
	public ReservationGoodsProcessChargeDao reservationGoodsProcessChargeDao;

	/**
	 * 商品明細Dao
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 工程詳細DAO
	 */
	public ProcessDetailsDao processDetailsDao;

	/**
	 * 店舗グループマッピングTBL DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品コードリストから商品工程担当者を含めた予約詳細リストを返す
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdItems
	 * @return
	 */
	public List<ReservationDetailsDto> goodsToReservationDetail(Integer companyCd, Integer officeCd, List<String> goodsIdItems){

		if (goodsIdItems == null) {
			return null;
		}
		List<ReservationDetailsDto> reservationDetailsDtoList = null;
		List<ProcessDetailsDto> processDetailsDtoList = null;
		ReservationDetailsDto reservationDetailsDto = null;
		GoodsDetailsDto goodsDetailsDto = null;
		ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto = null;
		//商品から工程を取得
		if (goodsIdItems != null && goodsIdItems.size() > 0) {
			reservationDetailsDtoList = new ArrayList<ReservationDetailsDto>();
			for (String goodsId : goodsIdItems) {
				reservationDetailsDto = new ReservationDetailsDto();
				//商品情報
				goodsDetailsDto = goodsDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
				reservationDetailsDto.setGoodsId(goodsId);
				reservationDetailsDto.setGoodsName(goodsDetailsDto.getGdsGoodsName());
            	//予約時商品金額(税込)
            	reservationDetailsDto.setReservationGoodsPrice(goodsDetailsDto.getGddGoodsPrice());
            	//価格入力フラグ（ture：価格を入力する。false：価格固定）
            	reservationDetailsDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());
            	//その他商品番号（会計時に同じ商品IDが追加されるため必要）
            	if (goodsDetailsDto.isGddPriceInputFlg()) {
            		reservationDetailsDto.setReservationOtherGoodsNo(1);
            	} else {
            		reservationDetailsDto.setReservationOtherGoodsNo(0);
            	}
				//商品工程
            	processDetailsDtoList = this.processDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
            	for (ProcessDetailsDto processDetailsDto : processDetailsDtoList) {
            		reservationGoodsProcessChargeDto = new ReservationGoodsProcessChargeDto();
                    reservationGoodsProcessChargeDto.setCompanyCd(processDetailsDto.getCompanyCd());
                    reservationGoodsProcessChargeDto.setOfficeCd(processDetailsDto.getOfficeCd());
                    reservationGoodsProcessChargeDto.setGoodsId(goodsId);
                    reservationGoodsProcessChargeDto.setProcessId(processDetailsDto.getProcessId());
                    reservationGoodsProcessChargeDto.setRpcMasterDispOrder(processDetailsDto.getDispOrder());
                    reservationGoodsProcessChargeDto.setRpcSaleProceeds(processDetailsDto.getMoneyDivision());
                    reservationGoodsProcessChargeDto.setRpcMasterMoneyDivision(processDetailsDto.getMoneyDivision());
                    if (processDetailsDto.getWorkPoint() != null) {
                    	reservationGoodsProcessChargeDto.setRpcWorkPoint(processDetailsDto.getWorkPoint().floatValue());
                    }
                    reservationGoodsProcessChargeDto.setRpcMasterWorkPoint(processDetailsDto.getWorkPoint());
                    reservationGoodsProcessChargeDto.setRpcMasterMoneyDivisionKbn(processDetailsDto.getMoneyDivisionKbn());
                    reservationGoodsProcessChargeDto.setProcessName(processDetailsDto.getProcessName());
                    reservationGoodsProcessChargeDto.setRpcPowerFlg(true);
            		reservationGoodsProcessChargeDto.setProcessHaUserId(null);
            		reservationGoodsProcessChargeDto.setProcessHaUserName(null);
            		reservationGoodsProcessChargeDto.setReservationGoodsProcessChargeNo(0);
            		processDetailsDto.setReservationGoodsProcessChargeDtoItems(new ArrayList<ReservationGoodsProcessChargeDto>());
            		processDetailsDto.getReservationGoodsProcessChargeDtoItems().add(reservationGoodsProcessChargeDto);

            	}
				reservationDetailsDto.setProcessDetailsDtoItems(processDetailsDtoList);
				reservationDetailsDtoList.add(reservationDetailsDto);
			}
		}

		return reservationDetailsDtoList;
	}

	/**
     * 指定店舗にユーザーが所属しているか判定する
     * @param companyCd
     * @param officeCd
     * @param tantouId
     * @return
     */
	public int existByHaUserIdOfficeCd(Integer companyCd, Integer officeCd, String tantouId){
		return tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, tantouId);
	}

	/**
     * 指定店舗のヘルプユーザーのリストを取得する
     * @param companyCd
     * @param officeCd
     * @param tantouId
     * @param reservationDate
     * @return
     */
	public List<HaUserHelpDto> selectListByHelpUser(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate){
		return this.haUserHelpDao.selectListByHelpUser(
				companyCd, officeCd, tantouId, reservationDate);
	}

	/**
	 * ストップウォッチの初期表示時間を設定
	 * @param treatmentStartTime
	 * @param treatmentTime
	 * @param dispTreatmentTime
	 * @param zikkouFlag
	 * @return
	 */
	public String stopWatchSetDispTime(Timestamp treatmentStartTime, Timestamp treatmentTime, String dispTreatmentTime, boolean zikkouFlag){
		//表示時間(返り値)
		String dispTime = "00:00";
		//ストップウォッチの表示用施術時間に初期値付与
		if (treatmentStartTime == null && dispTreatmentTime == null){
			return dispTime;
		//スタートした時間から現在時間とを比較して経過時間を表示(スタート⇒ストップ時)
		} else if (treatmentStartTime != null && zikkouFlag == true) {
			//スタート時刻を取得
			Timestamp startTime = treatmentStartTime;
			//現在時間の設定(ミリ秒以下切り捨て)
			Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
			//差の計算のためにミリ秒へ変換
			long startTimeMs = startTime.getTime();
			long nowTimeMs = nowTime.getTime();
			long treatmentTimeMs = 0;
			if (treatmentTime != null) {
				treatmentTimeMs = treatmentTime.getTime();
			}
			int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
			//表示時間に変換
			dispTime = dispTimeConversion(GrDate.addSecondTimestamp(new Timestamp(0),timeDiff));
		//経過時間を表示(ストップ⇒スタート時)
		} else if (treatmentStartTime != null && zikkouFlag == false) {
			long treatmentTimeMs = 0;
			if (treatmentTime != null) {
				treatmentTimeMs = treatmentTime.getTime();
			}
			int timeDiff = (int) ((treatmentTimeMs) / (1000));
			//表示時間に変換
			dispTime = dispTimeConversion(GrDate.addSecondTimestamp(new Timestamp(0),timeDiff));
		}
		return dispTime;
	}

    /**
     * 表示時間を制限するために変換
     * @param date
     * @return
     */
    public String dispTimeConversion(Timestamp time) {
    	long baseTime = time.getTime() / 1000;
    	int min = (int)(baseTime / (60));
    	int sec = (int)(baseTime % (60));
		if (99 < min){
			min = 99; //表示スペースの都合で表示上の最大値を設定
		}
		String mm = String.format("%02d", min);
		String ss = String.format("%02d", sec);
		String convDispTime = (mm + ":" + ss);

		return convDispTime;
    }

}
