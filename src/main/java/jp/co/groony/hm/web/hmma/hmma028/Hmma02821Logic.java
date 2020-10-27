/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentDto;
import jp.co.groony.util.GrDate;



/**
 * 特定機材時間変更 ロジック
 * @author ikemoto
 *
 */
public class Hmma02821Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 特定機材DAO
	 */
	public SpecificEquipmentDao specificEquipmentDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 特定機材一覧とその予約一覧を取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @return
	 * @throws Exception
	 */
	public List<SpecificEquipmentDto> selectTantouReservation( Integer companyCd,Integer officeCd,
			Timestamp reservationDate, Timestamp rseStartTime, Timestamp rseEndTime, List<Integer> equipmentIdList, Integer reservationCd, Timestamp startTime) throws Exception{

		//当予約で使用している特定機材のデータを取得
		List<SpecificEquipmentDto> trList = this.specificEquipmentDao.selectReservationSpecificEquipment(companyCd, officeCd,
				GrDate.timestampToStr(reservationDate, "yyyyMMdd"), GrDate.timestampToStr(rseEndTime, "yyyyMMdd HHmmss"), GrDate.timestampToStr(rseStartTime, "yyyyMMdd HHmmss"), equipmentIdList);

		//担当者の予約一覧初期化
		for(SpecificEquipmentDto trDto : trList){
			trDto.setReservationSpecificEquipmentDtoItems(new ArrayList<ReservationSpecificEquipmentDto>());
		}

		//予約特定機材
		List<ReservationSpecificEquipmentDto> rList = this.reservationSpecificEquipmentDao.selectReservation2AllEquipment(companyCd, officeCd,
				GrDate.timestampToStr(reservationDate, "yyyyMMdd"), GrDate.timestampToStr(rseEndTime, "yyyyMMdd HHmmss"), GrDate.timestampToStr(rseStartTime, "yyyyMMdd HHmmss"),
				equipmentIdList, reservationCd, startTime);

		//予約を担当者一覧に設定する
		for(ReservationSpecificEquipmentDto rDto : rList){

			//表示ラインにはnullを入れておく
			rDto.setDispLine(null);

			//担当一覧に予約を設定
			for(SpecificEquipmentDto trDto : trList){
				if(rDto.getEquipmentId().equals(trDto.getEquipmentId())){

					trDto.addReservationSpecificEquipmentDto(rDto);
					break;
				}
			}
		}

		//予約の表示ライン設定
		for(SpecificEquipmentDto trDto : trList){
			int viewSize = trDto.getSeqEquipmentQuantity();
			trDto.setReservationSpecificEquipmentDtoItems(this.setLineSpecificEquipment(trDto.getReservationSpecificEquipmentDtoItems(),rseStartTime,0));
			//行数設定
			int lines = 0;
			for (ReservationSpecificEquipmentDto reDto : trDto.getReservationSpecificEquipmentDtoItems()) {
				if (reDto.getDispLine() != null && lines < reDto.getDispLine() + 1) {
					lines = reDto.getDispLine() + 1;
				}
			}
			if (lines < viewSize) {
				lines = viewSize;
			}
			trDto.setRsvDspLines(lines);

		}

		return trList;
	}

	/**
	 * 特定機材ごとの予約の表示ライン設定
	 * @param reservationList
	 * @param startTime
	 * @param line 縦開始行
	 * @return
	 * @throws Exception
	 */
	protected List<ReservationSpecificEquipmentDto> setLineSpecificEquipment(List<ReservationSpecificEquipmentDto> reservationList,Timestamp startTime, Integer line) throws Exception{

		//1ラインごとに設定していく
		int rsvCnt = 0;

		if (reservationList == null) {
			return reservationList;
		}
		for(ReservationSpecificEquipmentDto rDto : reservationList){
			if(rDto.getRseStartTime().compareTo(rDto.getRseEndTime()) == 0) {
				rsvCnt++;
			}
		}
		while(reservationList != null && rsvCnt < reservationList.size()){


			//検索開始時間
			Timestamp sStartTime = startTime;

			//終了フラグ
			boolean endFlg = false;

			//1ライン完了するまで続ける
			while(!endFlg){

				//設定予定予約
				Timestamp rStartTime = null;
				Timestamp rEndTime = null;
				Integer rOfficeCd = null;
				String rTermId = null;
				Long rReservationCd = null;
				Integer rReservationSpecificEquipmentCd = null;

				//設定予定予約を設定する
				for(ReservationSpecificEquipmentDto rDto : reservationList){
					// 開始と終了が同じ場合表示しない
					if(rDto.getRseStartTime().compareTo(rDto.getRseEndTime()) == 0) {
						continue;
					}

					//ラインが設定されていない
					if(rDto.getDispLine() == null){
						//予約開始時間が検索開始時間より同じか後であること(rDto.getReservationStartTime() >= sStartTime)
						if(rDto.getRseStartTime().compareTo(sStartTime) >= 0){
							//設定予定予約がまだ無ければ比較対象に設定
							if(rStartTime == null){
								rStartTime = rDto.getRseStartTime();
								rEndTime = rDto.getRseEndTime();
								rOfficeCd = rDto.getOfficeCd();
								rTermId = rDto.getTermId();
								rReservationCd = rDto.getReservationCd();
								rReservationSpecificEquipmentCd = rDto.getReservationSpecificEquipmentCd();
							}
							//予約開始時間が設定予定予約と同じ場合
							else if(rDto.getRseStartTime().equals(rStartTime)){
								//予約終了時間が設定予定予約の終了より早ければ（短ければ）設定予定予約を更新する(rDto.getReservationEndTime() < rEndTime)
								if(rDto.getRseEndTime().compareTo(rEndTime) < 0){
									rStartTime = rDto.getRseStartTime();
									rEndTime = rDto.getRseEndTime();
									rOfficeCd = rDto.getOfficeCd();
									rTermId = rDto.getTermId();
									rReservationCd = rDto.getReservationCd();
									rReservationSpecificEquipmentCd = rDto.getReservationSpecificEquipmentCd();
								}
							}
							//予約開始時間が設定予定予約より早ければ設定予定予約を更新する(rDto.getReservationStartTime() < rStartTime)
							else if(rDto.getRseStartTime().compareTo(rStartTime) < 0){
								rStartTime = rDto.getRseStartTime();
								rEndTime = rDto.getRseEndTime();
								rOfficeCd = rDto.getOfficeCd();
								rTermId = rDto.getTermId();
								rReservationCd = rDto.getReservationCd();
								rReservationSpecificEquipmentCd = rDto.getReservationSpecificEquipmentCd();
							}
						}
					}
				}

				//設定予定予約が設定された場合
				if(rOfficeCd != null && rTermId != null && rReservationCd != null && rReservationSpecificEquipmentCd != null){
					//設定予定予約再検索
					for(ReservationSpecificEquipmentDto rDto : reservationList){
						if(rOfficeCd.equals(rDto.getOfficeCd()) && rTermId.equals(rDto.getTermId()) && rReservationCd.equals(rDto.getReservationCd())
								&& rReservationSpecificEquipmentCd.equals(rDto.getReservationSpecificEquipmentCd()) ){
							//現在のライン設定
							rDto.setDispLine(line);
							rsvCnt++;
							//次の同一ラインは予約終了時間以降とする
							sStartTime = rDto.getRseEndTime();
							break;
						}
					}
				}
				//設定予定予約が無ければ、このラインは終了
				else{
					endFlg = true;
				}
			}
			line++;
			if (line > 1000) {
				throw new Exception("無限ループしました。");
			}
		}

		return reservationList;
	}

	/**
	 * 予約管理アラート設定
	 */
	public PosSystemManageDto getPosSystemManageDto(Integer companyCd, Integer officeCd) {
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

}
