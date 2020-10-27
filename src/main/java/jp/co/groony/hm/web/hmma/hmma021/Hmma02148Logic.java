/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma021;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;


/**
 * 予約変更履歴　ロジック
 * @author ikemoto
 *
 */
public class Hmma02148Logic extends Hmma021Logic {

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 予約変更履歴 DAO
	 */
	public ReservationChangeLogDao reservationChangeLogDao;

	/**
	 * 予約変更履歴（明細） DAO
	 */
	public ReservationDetailsChangeLogDao reservationDetailsChangeLogDao;

	/**
	 * 予約変更履歴（販売済コースチケット明細） DAO
	 */
	public SalesCourseTicketsDetailsChangeLogDao salesCourseTicketsDetailsChangeLogDao;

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

	/**
	 * 店舗グループ名取得
	 *
	 * @param 店舗グループNO(tenpoGroupNo)
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo) {
		if (tenpoGroupNo == null)
			return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}


	/**
	 * 予約変更リスト件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param scTantou
	 * @return
	 */
	public int getgetReservationChangeLogCnt(Integer companyCd, Integer officeCd, Timestamp reservationDate, String scTantou) {

		if (companyCd == null || officeCd == null || reservationDate == null) {
			return 0;
		}
		return this.reservationChangeLogDao.selectCntByReservationDate(companyCd, officeCd, GrDate.timestampToStr(reservationDate, "yyyyMMdd"), scTantou);
	}

	/**
	 * 予約変更履歴リスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param scTantou
	 * @return
	 */
	public List<UpdHistoryDto> getReservationChangeLog(Integer companyCd, Integer officeCd, Timestamp reservationDate, String scTantou, int dispCntFrom, int dispCnt, String sortType) {

		List<UpdHistoryDto> updHistoryDtoList = new ArrayList<UpdHistoryDto>();
		UpdHistoryDto updHistoryDto = null;

		if (companyCd == null || officeCd == null || reservationDate == null) {
			return updHistoryDtoList;
		}

    	NumberFormat nfCur = NumberFormat.getNumberInstance();


    	//当日予約履歴
    	List<ReservationChangeLogDto> reservationChangeLogDtoList =
    			this.reservationChangeLogDao.selectByReservationDate(companyCd, officeCd, GrDate.timestampToStr(reservationDate, "yyyyMMdd"), scTantou, dispCntFrom, dispCnt, sortType);
    	if (reservationChangeLogDtoList != null && reservationChangeLogDtoList.size() > 0) {

			for (ReservationChangeLogDto reservationChangeLogDto : reservationChangeLogDtoList) {

				updHistoryDto = new UpdHistoryDto();
				//操作区分
				updHistoryDto.setOperationKbn(reservationChangeLogDto.getOperationKbn());
				//更新日時
				updHistoryDto.setUpdDate(reservationChangeLogDto.getRegDate());
				//更新ユーザ
        		if (reservationChangeLogDto.getRegUserName() != null) {
        			updHistoryDto.setUpdUserName(reservationChangeLogDto.getRegUserName());
        		} else {
        			updHistoryDto.setUpdUserName("お客様");
        		}
        		//更新ユーザ性別
        		updHistoryDto.setUpdUserGen(reservationChangeLogDto.getUpdUserGen());

				//商品
				List<ReservationDetailsChangeLogDto> detailsDtoList =
					this.reservationDetailsChangeLogDao.selectDetails(reservationChangeLogDto.getCompanyCd(), reservationChangeLogDto.getOfficeCd(), reservationChangeLogDto.getTermId(),
							reservationChangeLogDto.getReservationCd(), reservationChangeLogDto.getReservationChangeLogNo(), reservationChangeLogDto.getOperationTermId());
				//コース
				List<SalesCourseTicketsDetailsChangeLogDto> courseTicketsDtoList =
					this.salesCourseTicketsDetailsChangeLogDao.selectCourseTickets(reservationChangeLogDto.getCompanyCd(), reservationChangeLogDto.getOfficeCd(), reservationChangeLogDto.getTermId(),
							reservationChangeLogDto.getReservationCd(), reservationChangeLogDto.getReservationChangeLogNo(), reservationChangeLogDto.getOperationTermId());

				//変更なら一つ前の履歴と比較
				if (2 == reservationChangeLogDto.getOperationKbn()) {

					//前回の履歴番号
					Integer preReservationChangeLogNo = reservationChangeLogDto.getReservationChangeLogNo()-1;

					//前回予約履歴
					ReservationChangeLogDto preReservationChangeLogDto = this.reservationChangeLogDao.selectByKey(reservationChangeLogDto.getCompanyCd(), reservationChangeLogDto.getOfficeCd(),
							reservationChangeLogDto.getTermId(), reservationChangeLogDto.getReservationCd(), preReservationChangeLogNo);
					if (preReservationChangeLogDto == null) {
						continue;
					}

    				//前回商品履歴
    				List<ReservationDetailsChangeLogDto> preDetailsDtoList =
    					this.reservationDetailsChangeLogDao.selectDetails(preReservationChangeLogDto.getCompanyCd(), preReservationChangeLogDto.getOfficeCd(), preReservationChangeLogDto.getTermId(),
    							preReservationChangeLogDto.getReservationCd(), preReservationChangeLogDto.getReservationChangeLogNo(), preReservationChangeLogDto.getOperationTermId());
    				//前回コース履歴
    				List<SalesCourseTicketsDetailsChangeLogDto> preCourseTicketsDtoList =
    					this.salesCourseTicketsDetailsChangeLogDao.selectCourseTickets(preReservationChangeLogDto.getCompanyCd(), preReservationChangeLogDto.getOfficeCd(), preReservationChangeLogDto.getTermId(),
    							preReservationChangeLogDto.getReservationCd(), preReservationChangeLogDto.getReservationChangeLogNo(), preReservationChangeLogDto.getOperationTermId());

    				//予約内容
    				this.out_reservation(reservationChangeLogDto, detailsDtoList, courseTicketsDtoList, nfCur, updHistoryDto);

    				//変更内容
            		//予約日時の変更有り
            		boolean change_datetime_flg = false;
        			//予約日
        			if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationDate(), "yyyyMMdd").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationDate(), "yyyyMMdd"))) {
        				change_datetime_flg = true;

        			//開始時間
        			} else if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationStartTime(), "HHmm").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationStartTime(), "HHmm"))) {
        				change_datetime_flg = true;

        			//終了時間
        			} else if (!GrDate.timestampToStr(reservationChangeLogDto.getReservationEndTime(), "HHmm").equals(GrDate.timestampToStr(preReservationChangeLogDto.getReservationEndTime(), "HHmm"))) {
        				change_datetime_flg = true;
        			}
        			if (change_datetime_flg) {
        				//変更前 予約日時
						updHistoryDto.setReservationDatePre(preReservationChangeLogDto.getReservationDate());
						updHistoryDto.setReservationStartTimePre(preReservationChangeLogDto.getReservationStartTime());
						updHistoryDto.setReservationEndTimePre(preReservationChangeLogDto.getReservationEndTime());
        			}

        			//変更担当者
        			//予約担当者
        			boolean change_tantou_flg = false;
        			if(!GrStr.compareString(reservationChangeLogDto.getTantouId(), preReservationChangeLogDto.getTantouId())) {
        				change_tantou_flg = true;
        			}
        			if(change_tantou_flg) {
        				String ret = null;
        				ret = preReservationChangeLogDto.getTantouName();
        				if (GrStr.isBlank(ret)) {
							updHistoryDto.setTantouNamePre("指名無し");
        				} else {
							updHistoryDto.setTantouNamePre(ret);
	//        				updHistoryDto.setTantouNamePre(preReservationChangeLogDto.getTantouName());
        				}
        			}
        			updHistoryDto.setChange_tantou_flg(change_tantou_flg);

        			//変更サービス

    				//商品追加
        			List<HashMap<String, String>> addServiceMapList = new ArrayList<HashMap<String, String>>();
    				for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
    					//前回予約に存在しない
    					boolean exists_flg = false;
    					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
    						//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {
    							exists_flg = true;
    						}
    					}
    					if (!exists_flg) {
    						addServiceMapList.add(this.out_goods(detailsChangeLogDto, nfCur));
    					}
    				}
					updHistoryDto.setAddServiceMapItems(addServiceMapList);

    				//商品削除
        			List<HashMap<String, String>> delServiceMapList = new ArrayList<HashMap<String, String>>();
					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
						//今回予約に存在しない
    					boolean exists_flg = false;
						for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
							//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {
    							exists_flg = true;
    						}
						}
    					if (!exists_flg) {
    						delServiceMapList.add(this.out_goods(preDetailsChangeLogDto, nfCur));
    					}
					}
					updHistoryDto.setDelServiceMapItems(delServiceMapList);

    				//商品変更
					HashMap<String, String> tmpMap = null;
					HashMap<String, String> updServiceMap = null;
        			List<HashMap<String, String>> updServiceMapList = new ArrayList<HashMap<String, String>>();
					for (ReservationDetailsChangeLogDto preDetailsChangeLogDto : preDetailsDtoList) {
    					boolean change_goods_flg = false;
						for (ReservationDetailsChangeLogDto detailsChangeLogDto : detailsDtoList) {
							//同じ商品
                			if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId())) {
                			//if (detailsChangeLogDto.getGoodsId().equals(preDetailsChangeLogDto.getGoodsId()) && detailsChangeLogDto.getReservationOtherGoodsNo().equals(preDetailsChangeLogDto.getReservationOtherGoodsNo())) {

                            	//予約時商品金額(税込)
                				if (!GrNumeric.compareInteger(detailsChangeLogDto.getReservationGoodsPrice(), preDetailsChangeLogDto.getReservationGoodsPrice())) {
                    				change_goods_flg = true;

                				//価格入力フラグ
                				} else if (detailsChangeLogDto.getReservationPriceInputFlg() != preDetailsChangeLogDto.getReservationPriceInputFlg()) {
                    				change_goods_flg = true;

                            	//数量
                				} else if (!detailsChangeLogDto.getReservationGoodsAmount().equals(preDetailsChangeLogDto.getReservationGoodsAmount())) {
                    				change_goods_flg = true;

                            	//商品名
                				} else if (!detailsChangeLogDto.getGoodsName().equals(preDetailsChangeLogDto.getGoodsName())) {
                    				change_goods_flg = true;

                				}

        						//変更有り
        						if (change_goods_flg) {

									updServiceMap = new HashMap<String, String>();
									tmpMap = this.out_goods(preDetailsChangeLogDto, nfCur);
									updServiceMap.put(UpdHistoryDto.GOODS_PRE, tmpMap.get(UpdHistoryDto.GOODS));
									updServiceMap.put(UpdHistoryDto.PRICE_PRE, tmpMap.get(UpdHistoryDto.PRICE));
									updServiceMap.put(UpdHistoryDto.AMOUNT_PRE, tmpMap.get(UpdHistoryDto.AMOUNT));

									tmpMap = this.out_goods(detailsChangeLogDto, nfCur);
									updServiceMap.put(UpdHistoryDto.GOODS, tmpMap.get(UpdHistoryDto.GOODS));
									updServiceMap.put(UpdHistoryDto.PRICE, tmpMap.get(UpdHistoryDto.PRICE));
									updServiceMap.put(UpdHistoryDto.AMOUNT, tmpMap.get(UpdHistoryDto.AMOUNT));
									updServiceMapList.add(updServiceMap);

        						}
                				break;
                			}
						}
					}
					updHistoryDto.setUpdServiceMapItems(updServiceMapList);


        			//変更コースチケット

    				//コースチケット追加
        			List<HashMap<String, String>> addCourceMapList = new ArrayList<HashMap<String, String>>();
    				for (SalesCourseTicketsDetailsChangeLogDto courseTicketsDto : courseTicketsDtoList) {
    					//前回予約に存在しない
    					boolean exists_flg = false;
    					for (SalesCourseTicketsDetailsChangeLogDto preCourseTicketsDto : preCourseTicketsDtoList) {
            				//同じコースチケット
                			if (courseTicketsDto.getSalesCourseTicketsNo().equals(preCourseTicketsDto.getSalesCourseTicketsNo()) && courseTicketsDto.getSalesRoundNo().equals(preCourseTicketsDto.getSalesRoundNo())
                					&& courseTicketsDto.getGoodsId().equals(preCourseTicketsDto.getGoodsId())) {
                				exists_flg = true;
                				break;
                			}
    					}
    					if (!exists_flg) {
    						addCourceMapList.add(this.out_courseTickets(courseTicketsDto));
    					}
    				}
					updHistoryDto.setAddCourceMapItems(addCourceMapList);

    				//コースチケット削除
        			List<HashMap<String, String>> delCourceMapList = new ArrayList<HashMap<String, String>>();
					for (SalesCourseTicketsDetailsChangeLogDto preCourseTicketsDto : preCourseTicketsDtoList) {
						//今回予約に存在しない
    					boolean exists_flg = false;
    					for (SalesCourseTicketsDetailsChangeLogDto courseTicketsDto : courseTicketsDtoList) {
    						//同じ商品
                			if (courseTicketsDto.getSalesCourseTicketsNo().equals(preCourseTicketsDto.getSalesCourseTicketsNo()) && courseTicketsDto.getSalesRoundNo().equals(preCourseTicketsDto.getSalesRoundNo())
                					&& courseTicketsDto.getGoodsId().equals(preCourseTicketsDto.getGoodsId())) {
    							exists_flg = true;
    						}
						}
    					if (!exists_flg) {
    						delCourceMapList.add(this.out_courseTickets(preCourseTicketsDto));
    					}
					}
					updHistoryDto.setDelCourceMapItems(delCourceMapList);

    			//新規、削除
    			} else if (1 == reservationChangeLogDto.getOperationKbn() || 3 == reservationChangeLogDto.getOperationKbn()) {

    				//予約内容
    				this.out_reservation(reservationChangeLogDto, detailsDtoList, courseTicketsDtoList, nfCur, updHistoryDto);

    			}

				updHistoryDtoList.add(updHistoryDto);

			}

			return updHistoryDtoList;

    	} else {
    		return null;
    	}
	}

	/**
	 * 予約内容の出力
	 *
	 * @param reservationChangeLogDto
	 * @param detailsDtoList
	 * @param courseTicketsDtoList
	 * @param nfCur
	 * @return
	 */
	private void out_reservation(ReservationChangeLogDto reservationChangeLogDto,
			List<ReservationDetailsChangeLogDto> detailsDtoList, List<SalesCourseTicketsDetailsChangeLogDto> courseTicketsDtoList, NumberFormat nfCur, UpdHistoryDto updHistoryDto) {

		//予約番号
		updHistoryDto.setReservationCd(reservationChangeLogDto.getReservationCd());
		//操作端末
		updHistoryDto.setOperationTermId(out_operationTerm(reservationChangeLogDto.getOperationTermId()));
		//予約日時
		updHistoryDto.setReservationDate(reservationChangeLogDto.getReservationDate());
		updHistoryDto.setReservationStartTime(reservationChangeLogDto.getReservationStartTime());
		updHistoryDto.setReservationEndTime(reservationChangeLogDto.getReservationEndTime());
		//顧客名
		updHistoryDto.setKyaName(GrStr.convNull(reservationChangeLogDto.getKyaNameSei(), "") + " " + GrStr.convNull(reservationChangeLogDto.getKyaNameMei(), ""));
		//施術担当者
		if (!GrStr.isBlank(reservationChangeLogDto.getTantouId())) {
			updHistoryDto.setTantouName(GrStr.convNull(reservationChangeLogDto.getTantouName(), ""));
		} else {
			updHistoryDto.setTantouName("指名無し");
		}

		//予約サービス
		if (detailsDtoList != null && detailsDtoList.size() > 0) {
			List<HashMap<String, String>> serviceMapList = new ArrayList<HashMap<String, String>>();
			for (ReservationDetailsChangeLogDto reservationDetailsChangeLogDto : detailsDtoList) {

				//商品の出力
				serviceMapList.add(this.out_goods(reservationDetailsChangeLogDto, nfCur));
			}
			updHistoryDto.setServiceMapItems(serviceMapList);
		}

		//予約コースチケット利用
		if (courseTicketsDtoList != null && courseTicketsDtoList.size() > 0) {
			List<HashMap<String, String>> courceMapList = new ArrayList<HashMap<String, String>>();
			for (SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto : courseTicketsDtoList) {

				//コースチケットの出力
				courceMapList.add(this.out_courseTickets(salesCourseTicketsDetailsChangeLogDto));
			}
			updHistoryDto.setCourceMapItems(courceMapList);
		}

	}


	/**
	 * 商品の出力
	 *
	 * @param reservationDetailsChangeLogDto
	 * @param nfCur
	 * @return
	 */
	private HashMap<String, String> out_goods(ReservationDetailsChangeLogDto reservationDetailsChangeLogDto, NumberFormat nfCur) {

		//金額
		String price = "";
		if (reservationDetailsChangeLogDto.getReservationPriceInputFlg()) {
			price = "会計時に入力";
		} else {
			if (reservationDetailsChangeLogDto.getReservationGoodsPrice() != null) {
				price = nfCur.format(reservationDetailsChangeLogDto.getReservationGoodsPrice());
			} else {
				price = "0";
			}
		}
		//数量
		String amount = "";
		if (reservationDetailsChangeLogDto.getReservationGoodsAmount() != null) {
			amount = reservationDetailsChangeLogDto.getReservationGoodsAmount() + "";
		} else {
			amount = "1";
		}

		HashMap<String, String> map = new HashMap<String, String>();
		map.put(UpdHistoryDto.GOODS, reservationDetailsChangeLogDto.getGoodsName());
		map.put(UpdHistoryDto.PRICE, price);
		map.put(UpdHistoryDto.AMOUNT, amount);

		return map;
	}

	/**
	 * コースチケットの出力
	 *
	 * @param salesCourseTicketsDetailsChangeLogDto
	 * @return
	 */
	private HashMap<String, String> out_courseTickets(SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto) {

		HashMap<String, String> map = new HashMap<String, String>();
		map.put(UpdHistoryDto.GOODS, salesCourseTicketsDetailsChangeLogDto.getGoodsName());
		map.put(UpdHistoryDto.OPE, salesCourseTicketsDetailsChangeLogDto.getSalesRoundNo() + "." + GrStr.convNull(salesCourseTicketsDetailsChangeLogDto.getCtdName(), ""));

		return map;
	}

	/**
	 * 操作端末
	 *
	 * @param operationTermId
	 * @return
	 */
	private String out_operationTerm(String operationTermId) {

		if ("0".equals(operationTermId)) {
			return "バックエンド";
		} else {
			return "POS";
		}
	}

	/**
	 * 店舗、当時の担当者リストを取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate YYYYMMDD
	 * @return
	 */
	public List<FormListDto> getTantouList(Integer companyCd, Integer officeCd, String reservationDate) {

		List<FormListDto> retList = new ArrayList<FormListDto>();

		if (companyCd == null || officeCd == null ||  GrStr.isBlank(reservationDate)) {
			return retList;
		}

		List<ReservationChangeLogDto> list = this.reservationChangeLogDao.selectTantouList(companyCd, officeCd, reservationDate.replaceAll("/", ""));
		if (list != null) {
			for (ReservationChangeLogDto dto : list) {
				if (!GrStr.isBlank(dto.getTantouName())) {
					retList.add(new FormListDto(dto.getTantouName(), dto.getTantouId()));
				} else {
					retList.add(new FormListDto("指名無し", "指名無し"));
				}
			}
		}

		return retList;
	}

}