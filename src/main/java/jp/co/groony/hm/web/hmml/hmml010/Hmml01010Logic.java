/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dao.NewReservationFormGoodsDao;
import jp.co.groony.hm.dao.NewReservationFormTimeDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.NewReservationFormGoodsDto;
import jp.co.groony.hm.dto.NewReservationFormTimeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 新規予約フォーム 店舗、予約日時選択 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml01010Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormDao newReservationFormDao;

	/**
	 * 新規予約フォーム 商品Dao
	 */
	public transient NewReservationFormGoodsDao newReservationFormGoodsDao;

	/**
	 * 新規予約フォーム 予約受付時間Dao
	 */
	public transient NewReservationFormTimeDao newReservationFormTimeDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}

	/**
	 * 商品データの取得
	 *
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	public List<RsvGoodsGroupDto> getRsvGoodsGroupDtoList(Integer companyCd, Integer formNo, Integer officeCd) {

		//予約商品グループ
		Map<String, RsvGoodsGroupDto> rsvGoodsGroupMap = new HashMap<String, RsvGoodsGroupDto>();
		RsvGoodsGroupDto rsvGdsGrpDto = null;
		List<RsvGoodsDto> rsvGoodsDtoList = null;

		//フォーム商品取得
		List<NewReservationFormGoodsDto> newReservationFormGoodsDtoList = this.newReservationFormGoodsDao.selectByFormNo(companyCd, formNo);
		for (NewReservationFormGoodsDto newReservationFormGoodsDto : newReservationFormGoodsDtoList) {

			String goodsId = newReservationFormGoodsDto.getGoodsId();

			//商品
			GoodsDto gdsDto = this.goodsDao.selectByGoodsId(companyCd, goodsId);
			if (gdsDto == null || GrStr.isBlank(gdsDto.getGdsGoodsGroup())) {
				return null;
			}

			//予約商品グループ
			rsvGdsGrpDto = rsvGoodsGroupMap.get(gdsDto.getGdsGoodsGroup());
			if (rsvGdsGrpDto == null) {

				//予約商品グループ生成
				GoodsGroupDto gdsGrpDto = this.goodsGroupDao.selectById(companyCd, gdsDto.getGdsGoodsGroup());
				if (gdsGrpDto != null) {
					rsvGdsGrpDto = new RsvGoodsGroupDto();
					rsvGdsGrpDto.setCompanyCd(gdsGrpDto.getCompanyCd());
					rsvGdsGrpDto.setGoodsGroup(gdsGrpDto.getGoodsGroup());
					rsvGdsGrpDto.setGoodsGroupName(gdsGrpDto.getGoodsGroupName());
					rsvGdsGrpDto.setDspOrder(gdsGrpDto.getDspOrder());
					rsvGdsGrpDto.setWorkingHours(gdsGrpDto.getWorkingHours());
					rsvGdsGrpDto.setLmBackgroundColor(gdsGrpDto.getLmBackgroundColor());
					rsvGdsGrpDto.setLmFontColor(gdsGrpDto.getLmFontColor());
					rsvGdsGrpDto.setGoodsGroupDoubleNoFlg(gdsGrpDto.getGoodsGroupDoubleNoFlg());
					rsvGoodsGroupMap.put(gdsDto.getGdsGoodsGroup(), rsvGdsGrpDto);
				}
			}
			if (rsvGdsGrpDto == null) {
				return null;
			}

			//店舗商品
			GoodsDetailsDto gdsDetailsDto = this.goodsDetailsDao.selectById(companyCd, goodsId, officeCd);
			if (gdsDetailsDto == null) {
				return null;
			}

			//予約商品生成
			RsvGoodsDto rsvGdsDto = new RsvGoodsDto();

			//商品グループ内での商品複数選択不可フラグ
			rsvGdsDto.setGoodsGroupDoubleNoFlg(rsvGdsGrpDto.getGoodsGroupDoubleNoFlg());
			rsvGdsDto.setGoodsId(gdsDto.getGdsGoodsId());
			rsvGdsDto.setGoodsName(gdsDto.getGdsGoodsName());

			if(null != gdsDetailsDto && null != gdsDetailsDto.getWorkingHours()) {
				// 商品明細の作業時間が設定されている場合はそのまま設定する
				rsvGdsDto.setWorkingHours(gdsDetailsDto.getWorkingHours());
			} else {
				// 商品明細の作業時間が設定されていない場合は商品グループの作業時間を設定する
				rsvGdsDto.setWorkingHours(rsvGdsGrpDto.getWorkingHours());
			}

			rsvGdsDto.setGoodsCheck(true);

			//最終予約可能時間
			rsvGdsDto.setGddLastReservationTime(gdsDto.getGddLastReservationTime());

			//商品リスト
			if (rsvGdsGrpDto.getRsvGoodsDtoItems() == null) {
				rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();
				rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			} else {
				rsvGoodsDtoList = rsvGdsGrpDto.getRsvGoodsDtoItems();
			}

			//商品グループに商品追加
			rsvGoodsDtoList.add(rsvGdsDto);

		}

		if (rsvGoodsGroupMap.size() == 0) {
			return null;
		}

		return new ArrayList<RsvGoodsGroupDto>(rsvGoodsGroupMap.values());

	}

	/**
	 * 選択されたサービスの総作業時間（未定含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeIncludeMitei(List<RsvGoodsGroupDto> rsvMiteiItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if (rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}

	/**
	 * 新規予約フォーム
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public NewReservationFormDto getNewReservationFormDto(Integer companyCd, Integer formNo) {
		return this.newReservationFormDao.selectById(companyCd, formNo);
	}

	/**
	 * 新規予約フォーム  予約受付時間
	 *
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	public List<NewReservationFormTimeDto> getNewReservationFormTimeDtoList(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormTimeDao.selectByOfficeCd(companyCd, formNo, officeCd);
	}

	/**
	 * 予約時間単位を取得（受付時間の最小単位）
	 *
	 * @param newReservationFormTimeDtoList
	 * @param sv_total 作業時間
	 * @return 予約間隔(単位は分)
	 */
	public int getResrvMinuteValue(List<NewReservationFormTimeDto> newReservationFormTimeDtoList, Timestamp sv_total) {

		//対象数列
		List<Integer> numlist = new ArrayList<Integer>();

		//作業時間
		if (sv_total != null) {
			int s = Integer.parseInt(GrDate.timestampToStr(sv_total, "mm"));
			if (s == 0) {
				s = 60;
			}
			numlist.add(s);
		}

		for (NewReservationFormTimeDto newReservationFormTimeDto : newReservationFormTimeDtoList) {
			int s = Integer.parseInt(GrDate.timeToStr(newReservationFormTimeDto.getStartTime(), "mm"));
			if (s == 0) {
				s = 60;
			}
			if (!numlist.contains(s)) {
				numlist.add(s);
			}
			int e = Integer.parseInt(GrDate.timeToStr(newReservationFormTimeDto.getEndTime(), "mm"));
			if (e == 0) {
				e = 60;
			}
			if (!numlist.contains(e)) {
				numlist.add(e);
			}
		}

		//予約時間単位
		int rsvMinVal = 60;
		if (numlist.size() == 0) {
			return rsvMinVal;
		} else if (numlist.size() == 1) {
			return numlist.get(0);
		} else if (numlist.size() > 1) {
			//最大公約数
			rsvMinVal = this.gcd(numlist.get(0), numlist.get(1));
			if (numlist.size() == 3) {
				for (int i = 2; i< numlist.size(); i++) {
					rsvMinVal = this.gcd(rsvMinVal, numlist.get(i));
				}
			}
		}

		return rsvMinVal;
	}

	/**
	 * 2つの数字の最大公約数
	 * @param m
	 * @param n
	 * @return
	 */
	private int gcd(int m, int n) {
        if (m < n) {
        	return gcd(n, m);
        }
        if(n == 0) {
        	return m;
        }
        return gcd(n, m % n);
    }

	/**
	 * 営業時間が登録されている true
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isExistsChangeDateTime(Integer companyCd, Integer officeCd) {

		// 営業時間の取得
		int cnt = this.changeDateTimeDao.selectByCompanyCd(companyCd, officeCd);
		return cnt >= 1;
	}

}
