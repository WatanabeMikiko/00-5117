/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 座席メンテナンス　ロジック
 * @author shimajiri
 *
 */
public class Hmma09032Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 座席数TBL Dao
	 */
	public SeatCountDao seatCountDao;
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;
	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;

	/**
	 * 座席・担当者切り替え時間をselect
	 */
	public List<SeatCountDto> selectByCompanyCd(Integer companyCd,Integer offiseCd){

		return this.seatCountDao.selectSeatCountList(companyCd,offiseCd);
	}
	/**
	 * 座席更新
	 */
	public Integer updSeat(SeatCountDto seatCountDto,Hmma09032Page page)throws Exception{

		/*------------*/
		/* データ設定 */
		/*------------*/
		seatCountDto.setSysInfo(
				seatCountDto.getRegUser(), seatCountDto.getRegDate(), page.getHansokuUserDto().getUpdUser(), seatCountDto.getTimestamp());
		try{
			this.seatCountDao.update(seatCountDto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}
		return null;
	}
	/**
	 * 座席挿入
	 */
	public Integer insSeat(final Hmma09032Page page)throws Exception{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup));

		SeatCountDto seatCountDto = new SeatCountDto();
		/**
		 * 座席
		 */
		/*------------*/
		/* データ設定 */
		/*------------*/
		List<SeatCountDto> seatCountList = this.seatCountDao.selectSeatCountList(page.getHansokuUserDto().getCompanyCd(), officeCd);
		boolean seatInsFlg = true;
		for(SeatCountDto seatCountDto2:seatCountList){
			if(seatCountDto2.getScOpenDate().equals( page.scOpenDateIns)){
				seatInsFlg = false;
				break;
			}
		}
		if(seatInsFlg){
			Integer itemCd = this.sequenceDao.getNextvalSeatCountScSeatCountCdSeq();
			seatCountDto.setScSeatCountCd(itemCd);
			seatCountDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			seatCountDto.setScOpenDate(GrDate.timestampToDate(page.scOpenDateIns));
			seatCountDto.setScSeatCount(page.scSeatCountIns);
			seatCountDto.setScNotNominateCapacity(page.scNotNominateCapacityIns);
			seatCountDto.setOfficeCd(officeCd);
			seatCountDto.setSysInfo(
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			try{
				this.seatCountDao.insert(seatCountDto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				throw new SRuntimeException("Wapp0001");
			}
		}else{
			throw new SRuntimeException("Eapp1908");
		}


		return null;
	}
	/**
	 * 座席更新
	 */
	public Integer delSeat(final Hmma09032Page page){

		SeatCountDto seatCountDto = page.seatCountItems.get(page.seatCountIndex);
		try{
			this.seatCountDao.delete(seatCountDto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			throw new SRuntimeException("Wapp0001");
		}

		return null;
	}


	/**
	 * 店舗リストをフォーム用リストで作成
	 * @author shima
	 * @param companyCd ：会社コード(必須）
	 * @param tenpoGroupNo ：店舗グループ番号(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getOfficeFormList(final Integer tenpoGroupNo) {

		if(tenpoGroupNo == null){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		List<TenpoGroupMappingDto> tenpoGroupMappingList = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		//初回売上データ取得
		//初回売上データの1日を取得
		for( TenpoGroupMappingDto dto:tenpoGroupMappingList ){
			OfficeDto officeDto = this.officeDao.selectById(dto.getOfficeCd());
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(officeDto.getOfName(), Integer.toString(officeDto.getOfficeCd()));
    		formList.add(fldto);

	     }

		return formList;
	}


}