/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketProcessChargeDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGoodsProcessChargeDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsTaxDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGoodsProcessChargeDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.hm.dto.SalesStaffTaxDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 会計別売上－日別
 *
 * @author matuda
 *
 */
public class Hmma02191Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 売上TBL DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailTaxDao;

	/**
	 * 売上スタッフTBL DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 売上スタッフ消費税TBL DAO
	 */
	public SalesStaffTaxDao salesStaffTaxDao;

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 商品工程施術担当者TBL DAO
	 */
	public SalesGoodsProcessChargeDao salesGoodsProcessChargeDao;

	/**
	 * コースチケット商品工程施術担当者TBL DAO
	 */
	public SalesCourseTicketProcessChargeDao salesCourseTicketProcessChargeDao;

	// /**
	// * 店舗グループ用Dao
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 担当者リストの取得
	 */
	public List<FormListDto> getHansokuUserList(Integer companyCd, Integer officeCd) {

		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCd(companyCd, officeCd, 0, 99999999);

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
			if (tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				// ユーザーの所属店舗が店舗グループでない場合
				final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(), hansokuUserDto.getHaUserId());
				formList.add(fldto);
			}
		}
		return formList;
	}

	/**
	 * スタッフ売上リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 *            スタッフ
	 * @param openDate
	 *            売上日付
	 * @param allotmentFlg
	 *            分配済み true
	 */
	public List<SalesStaffDto> getSalesStaffDtoList(Integer companyCd, Integer officeCd, String haUserId,
			Timestamp openDate, boolean allotmentFlg, List<Integer> savedSalesNoList, int dispCntFrom, int dispCntTo) {

		List<SalesStaffDto> salesStaffDtoList = salesStaffDao.selectDivision(companyCd, officeCd, haUserId, openDate,
				allotmentFlg, savedSalesNoList, (dispCntFrom - 1), (dispCntTo - dispCntFrom + 1));

		// 商品工程担当者を取得
		// コースチケットは対象外
		Integer preSalesNo = null;
		Integer preSalesDetailsNo = null;
		Integer preSalesSourseTicketsNo = null;
		Integer preSalesRoundNo = null;
		ProcessDetailsDto processDetailsDto = null;
		List<SalesGoodsProcessChargeDto> salesGoodsProcessChargeDtoList = null;
		// 余りを付与する工程とその担当者
		SalesGoodsProcessChargeDto largeSalesGoodsProcessChargeDto = null;
		
		List<SalesCourseTicketProcessChargeDto> salesCourseTicketProcessChargeDtoList = null;
		// 余りを付与する工程とその担当者
		SalesCourseTicketProcessChargeDto largeSalesCourseTicketProcessChargeDto = null;

		for (SalesStaffDto salesStaffDto : salesStaffDtoList) {

			// 返品の場合
			if (salesStaffDto.getSadSaleProceeds() < 0) {
				salesStaffDto.setSadWorkingMins(
						GrDate.minuteToTimestamp(GrDate.TimestampToMinute(salesStaffDto.getSadWorkingMins()) * -1));
			}

			// 「売上明細の施術時間」が 0 以下の場合は、金額に基づいて分配が行われるように null に設定します。
			if (GrDate.timestampToMinute(salesStaffDto.getSadWorkingMins()) <= 0) {
				salesStaffDto.setSadWorkingMins(null);
			}

			if (salesStaffDto.getSadSalesDetailsNo() == null) {
				continue;
			}
			if (salesStaffDto.getSctSalesCourseTicketsNo() == null) {
				continue;
			}
			if (salesStaffDto.getSctSalesRoundNo() == null) {
				continue;
			}

			// 担当者の合計金額
			int saleProceedsSum = 0;

			if (!salesStaffDto.getSalSalesNo().equals(preSalesNo)
					|| !salesStaffDto.getSctSalesCourseTicketsNo().equals(preSalesSourseTicketsNo)
					|| !salesStaffDto.getSctSalesRoundNo().equals(preSalesRoundNo)
					|| !salesStaffDto.getSadSalesDetailsNo().equals(preSalesDetailsNo)) {

				salesStaffDto.setProcessDetailsDtoItems(new ArrayList<ProcessDetailsDto>());

				// 対象商品の工程を取得
				salesGoodsProcessChargeDtoList = this.salesGoodsProcessChargeDao.selectBySalesDetailsNo(
						salesStaffDto.getCompanyCd(), salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(),
						salesStaffDto.getSalSalesNo(), salesStaffDto.getSadSalesDetailsNo());

				// 余りを付与する工程とその担当者を取得
				// sales_staffで最大の分配率のスタッフで、そのスタッフが担当した工程の中での最大の分配率が設定されている工程
				largeSalesGoodsProcessChargeDto = this.salesGoodsProcessChargeDao.selectLargeSalesGoodsProcessChargeDto(
						salesStaffDto.getCompanyCd(), salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(),
						salesStaffDto.getSalSalesNo(), salesStaffDto.getSadSalesDetailsNo());

				// 対象コースチケット商品の工程を取得
				salesCourseTicketProcessChargeDtoList = this.salesCourseTicketProcessChargeDao
						.selectBySalesCourseTicketDetailsNo(salesStaffDto.getCompanyCd(), salesStaffDto.getOfficeCd(),
								salesStaffDto.getTermId(), salesStaffDto.getSalSalesNo(),
								salesStaffDto.getSctSalesCourseTicketsNo(), salesStaffDto.getSctSalesRoundNo());

				// 余りを付与する工程とその担当者を取得
				// sales_staffで最大の分配率のスタッフで、そのスタッフが担当した工程の中での最大の分配率が設定されている工程
				largeSalesCourseTicketProcessChargeDto = this.salesCourseTicketProcessChargeDao
						.selectLargeSalesCourseTicketProcessChargeDto(salesStaffDto.getCompanyCd(),
								salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(), salesStaffDto.getSalSalesNo(),
								salesStaffDto.getSctSalesCourseTicketsNo(), salesStaffDto.getSctSalesRoundNo());

				Integer preProcessId = null;
				for (SalesGoodsProcessChargeDto salesGoodsProcessChargeDto : salesGoodsProcessChargeDtoList) {

					if (salesGoodsProcessChargeDto.getRpcSaleProceeds() != null) {

						// 分配率
						double rate = 0.0d;
						// 円で分配
						if (salesGoodsProcessChargeDto.getRpcMasterMoneyDivisionKbn() == 1) {
							if (salesGoodsProcessChargeDto.getReservationSalesGoodsPrice() == 0) {
								rate = 0.0d;
							} else {
								rate = salesGoodsProcessChargeDto.getRpcSaleProceeds().doubleValue()
										/ salesGoodsProcessChargeDto.getReservationSalesGoodsPrice().doubleValue();
							}
							// %で分配
						} else {
							rate = salesGoodsProcessChargeDto.getRpcSaleProceeds().doubleValue() / 100;
						}

						salesGoodsProcessChargeDto.setGoodsProcessSadSaleProceeds(
								roundHalfUpDouble(salesStaffDto.getSadSaleProceeds() * rate));
						saleProceedsSum += salesGoodsProcessChargeDto.getGoodsProcessSadSaleProceeds();
					}

					if (!salesGoodsProcessChargeDto.getProcessId().equals(preProcessId)) {

						processDetailsDto = new ProcessDetailsDto();
						processDetailsDto.setProductType(Hmma02191Page.PRODUCT_TYPE_GOODS);
						processDetailsDto.setCompanyCd(salesGoodsProcessChargeDto.getCompanyCd());
						processDetailsDto.setOfficeCd(salesGoodsProcessChargeDto.getOfficeCd());
						processDetailsDto.setPrcGoodsId(salesGoodsProcessChargeDto.getGoodsId());
						processDetailsDto.setProcessId(salesGoodsProcessChargeDto.getProcessId());
						processDetailsDto.setProcessName(salesGoodsProcessChargeDto.getProcessName());
						processDetailsDto
								.setSalesGoodsProcessChargeDtoItems(new ArrayList<SalesGoodsProcessChargeDto>());
						salesStaffDto.getProcessDetailsDtoItems().add(processDetailsDto);

					}

					processDetailsDto.getSalesGoodsProcessChargeDtoItems().add(salesGoodsProcessChargeDto);

					preProcessId = salesGoodsProcessChargeDto.getProcessId();

				}

				if (largeSalesGoodsProcessChargeDto != null) {
					for (SalesGoodsProcessChargeDto salesGoodsProcessChargeDto : salesGoodsProcessChargeDtoList) {
						if (salesGoodsProcessChargeDto.getGoodsProcessSadSaleProceeds() == null) {
							continue;
						}
						// 差分の付与
						if (salesGoodsProcessChargeDto.getProcessId()
								.equals(largeSalesGoodsProcessChargeDto.getProcessId())
								&& salesGoodsProcessChargeDto.getHaUserId()
										.equals(largeSalesGoodsProcessChargeDto.getHaUserId())) {
							salesGoodsProcessChargeDto.setGoodsProcessSadSaleProceeds(
									salesGoodsProcessChargeDto.getGoodsProcessSadSaleProceeds()
											+ salesStaffDto.getSadSaleProceeds() - saleProceedsSum);
						}
					}
				}

				// Adding Course Tickets
				preProcessId = null;
				for (SalesCourseTicketProcessChargeDto salesCourseTicketProcessChargeDto : salesCourseTicketProcessChargeDtoList) {

					if (salesCourseTicketProcessChargeDto.getRpcSaleProceeds() != null) {

						// 分配率
						double rate = 0.0d;
						// 円で分配
						if (salesCourseTicketProcessChargeDto.getRpcMasterMoneyDivisionKbn() == 1) {
							if (salesCourseTicketProcessChargeDto.getAvailablePrice() == 0) {
								rate = 0.0d;
							} else {
								rate = salesCourseTicketProcessChargeDto.getRpcSaleProceeds().doubleValue()
										/ salesCourseTicketProcessChargeDto.getAvailablePrice().doubleValue();
							}
							// %で分配
						} else {
							rate = salesCourseTicketProcessChargeDto.getRpcSaleProceeds().doubleValue() / 100;
						}

						salesCourseTicketProcessChargeDto.setGoodsProcessSadSaleProceeds(
								roundHalfUpDouble(salesStaffDto.getSadSaleProceeds() * rate));
						saleProceedsSum += salesCourseTicketProcessChargeDto.getGoodsProcessSadSaleProceeds();
					}

					if (!salesCourseTicketProcessChargeDto.getProcessId().equals(preProcessId)) {

						processDetailsDto = new ProcessDetailsDto();
						processDetailsDto.setProductType(Hmma02191Page.PRODUCT_TYPE_COURSE_TICKET);
						processDetailsDto.setCompanyCd(salesCourseTicketProcessChargeDto.getCompanyCd());
						processDetailsDto.setOfficeCd(salesCourseTicketProcessChargeDto.getOfficeCd());
						processDetailsDto.setPrcGoodsId(salesCourseTicketProcessChargeDto.getGoodsId());
						processDetailsDto.setProcessId(salesCourseTicketProcessChargeDto.getProcessId());
						processDetailsDto.setProcessName(salesCourseTicketProcessChargeDto.getProcessName());
						processDetailsDto.setSalesCourseTicketProcessChargeDtoItems(
								new ArrayList<SalesCourseTicketProcessChargeDto>());
						salesStaffDto.getProcessDetailsDtoItems().add(processDetailsDto);

					}

					processDetailsDto.getSalesCourseTicketProcessChargeDtoItems()
							.add(salesCourseTicketProcessChargeDto);

					preProcessId = salesCourseTicketProcessChargeDto.getProcessId();

				}

				if (largeSalesCourseTicketProcessChargeDto != null) {
					for (SalesCourseTicketProcessChargeDto salesCourseTicketProcessChargeDto : salesCourseTicketProcessChargeDtoList) {
						if (salesCourseTicketProcessChargeDto.getGoodsProcessSadSaleProceeds() == null) {
							continue;
						}
						// 差分の付与
						if (salesCourseTicketProcessChargeDto.getProcessId()
								.equals(largeSalesCourseTicketProcessChargeDto.getProcessId())
								&& salesCourseTicketProcessChargeDto.getHaUserId()
										.equals(largeSalesCourseTicketProcessChargeDto.getHaUserId())) {
							salesCourseTicketProcessChargeDto.setGoodsProcessSadSaleProceeds(
									salesCourseTicketProcessChargeDto.getGoodsProcessSadSaleProceeds()
											+ salesStaffDto.getSadSaleProceeds() - saleProceedsSum);
						}
					}
				}
			}
			preSalesNo = salesStaffDto.getSalSalesNo();
			preSalesDetailsNo = salesStaffDto.getSadSalesDetailsNo();
			preSalesSourseTicketsNo = salesStaffDto.getSctSalesCourseTicketsNo();
			preSalesRoundNo = salesStaffDto.getSctSalesRoundNo();

		}

		return salesStaffDtoList;

	}

	/**
	 * 小数点第1位切り捨て
	 *
	 * @param divMoney
	 * @return
	 */
	private static int roundHalfUpDouble(double divMoney) {

		BigDecimal bd = new BigDecimal(divMoney);
		// 小数点第1位切り捨て
		BigDecimal bd3 = bd.setScale(0, BigDecimal.ROUND_DOWN);
		// BigDecimal bd3 = bd.setScale(0, BigDecimal.ROUND_HALF_UP);
		return bd3.intValue();
	}

	/**
	 * スタッフ売上リストの件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 *            スタッフ
	 * @param openDate
	 *            売上日付
	 * @param allotmentFlg
	 *            分配済み true
	 */
	public int getSalesStaffDtoCount(Integer companyCd, Integer officeCd, String haUserId, Timestamp openDate,
			boolean allotmentFlg, List<Integer> savedSalesNoList) {
		return salesStaffDao.selectDivisionCount(companyCd, officeCd, haUserId, openDate, allotmentFlg,
				savedSalesNoList);
	}

	/**
	 * カンマ区切り文字列からDTOリスト作成
	 *
	 * @param inputStandard
	 *            入力基準
	 * @param str
	 *            inputタグ名:売上No:売上明細NO:販売チケット番号:回目:ユーザID:会社コード:店舗コード:端末ID:合計施術時間:合計金額:売上金額:施術時間:スタッフ売上No:登録区分:inputVal=画面からの入力値:inputWorkPointVal=画面からのスコア入力値
	 * @return
	 */
	public List<SalesStaffDto> strToSalesStaffDtoList(String inputStandard, String str) {

		List<SalesStaffDto> salesStaffDtoList = new ArrayList<SalesStaffDto>();
		String salesStaffStrArray[] = str.split(",");
		for (int i = 0; i < salesStaffStrArray.length; i++) {
			if (GrStr.isBlank(salesStaffStrArray[i])) {
				continue;
			}
			String salesStaffArray[] = salesStaffStrArray[i].split(":");
			SalesStaffDto salesStaffDto = new SalesStaffDto();
			// 売上No
			salesStaffDto.setSalSalesNo(new Integer(salesStaffArray[1]));
			// 売上明細NO
			if (!GrStr.isBlank(salesStaffArray[2])) {
				salesStaffDto.setSadSalesDetailsNo(new Integer(salesStaffArray[2]));
			}
			// 販売チケット番号
			if (!GrStr.isBlank(salesStaffArray[3])) {
				salesStaffDto.setSctSalesCourseTicketsNo(new Integer(salesStaffArray[3]));
			}
			// 回目
			if (!GrStr.isBlank(salesStaffArray[4])) {
				salesStaffDto.setSctSalesRoundNo(new Integer(salesStaffArray[4]));
			}
			// ユーザID
			salesStaffDto.setHaUserId(salesStaffArray[5]);
			// 会社コード
			salesStaffDto.setCompanyCd(new Integer(salesStaffArray[6]));
			// 店舗コード
			salesStaffDto.setOfficeCd(new Integer(salesStaffArray[7]));
			// 端末ID
			if (!GrStr.isBlank(salesStaffArray[8])) {
				salesStaffDto.setSalTermId(salesStaffArray[8]);
			}
			// 合計施術時間
			if (!GrStr.isBlank(salesStaffArray[9])) {
				salesStaffDto.setSadWorkingMins(GrDate.minuteToTimestamp(new Integer(salesStaffArray[9])));
			}
			// 合計金額
			if (!GrStr.isBlank(salesStaffArray[10])) {
				salesStaffDto.setSadSaleProceeds(new Integer(salesStaffArray[10]));
			}
			// スタッフ売上No
			if (!GrStr.isBlank(salesStaffArray[13])) {
				salesStaffDto.setSalesStaffNo(new Integer(salesStaffArray[13]));
			}
			// 登録区分
			if (!GrStr.isBlank(salesStaffArray[14])) {
				salesStaffDto.setRegistKbn(salesStaffArray[14]);
			}
			// 販売済コースチケット店舗コード
			if (!GrStr.isBlank(salesStaffArray[16])) {
				salesStaffDto.setSctOfficeCd(new Integer(salesStaffArray[16]));
			}
			// 販売済コースチケット端末ID
			if (!GrStr.isBlank(salesStaffArray[17])) {
				salesStaffDto.setSctTermId(salesStaffArray[17]);
			}

			// 入力値
			String inputVal = salesStaffStrArray[i].substring(salesStaffStrArray[i].indexOf("inputVal=") + 9,
					salesStaffStrArray[i].indexOf("inputWorkPointVal=") - 1);
			if (GrStr.isBlank(inputVal)) {
				inputVal = "0";
			}
			// 入力基準が時間で合計施術時間がある
			if ("0".equals(inputStandard) && salesStaffDto.getSadWorkingMins() != null) {

				// 施術時間
				salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(new Integer(inputVal)));

				// 売上金額
				double rate = 0;
				if (GrDate.TimestampToMinute(salesStaffDto.getSadWorkingMins()) != 0) {
					rate = new Double(GrDate.TimestampToMinute(salesStaffDto.getWorkingMins()))
							/ new Double(GrDate.TimestampToMinute(salesStaffDto.getSadWorkingMins()));
				}
				long amount = Math.round(salesStaffDto.getSadSaleProceeds() * rate);
				salesStaffDto.setSaleProceeds(new Long(amount).intValue());

				// 入力基準が金額
			} else {

				// 売上金額
				salesStaffDto.setSaleProceeds(new Integer(inputVal));
			}

			// スコア入力値
			String inputWorkPointVal = salesStaffStrArray[i].substring(
					salesStaffStrArray[i].indexOf("inputWorkPointVal=") + 18, salesStaffStrArray[i].length());
			salesStaffDto.setWorkPoint(Float.valueOf(inputWorkPointVal));

			salesStaffDtoList.add(salesStaffDto);
		}

		return salesStaffDtoList;
	}

	/**
	 * スタッフ売上の登録更新
	 *
	 * @param salesStaffDtoList
	 * @param regUserId
	 * @return 編集したスタッフ売上Noのリスト
	 */
	public List<Integer> saveSalesStaff(Integer companyCd, Integer officeCd, String termId, Integer salesNo,
			List<SalesStaffDto> salesStaffDtoList, String regUserId) {

		// 対象スタッフ売上No
		List<Integer> salesStaffNoList = new ArrayList<Integer>();
		// 対象登録区分
		List<String> registKbnList = new ArrayList<String>();
		// 消費税按分対象リスト
		List<SalesDetailsDto> lstDivideTax = new ArrayList<SalesDetailsDto>();

		for (SalesStaffDto inputSalesStaffDto : salesStaffDtoList) {
			// スタッフ売上No
			Integer salesStaffNo = null;
			// 登録区分
			String registKbn = "";

			// 分配元の明細を取得
			// 通常の売上
			if (inputSalesStaffDto.getSctSalesCourseTicketsNo() == 0) {

				// 売上
				SalesDto salesDto = salesDao.selectById(inputSalesStaffDto.getCompanyCd(),
						inputSalesStaffDto.getOfficeCd(), inputSalesStaffDto.getSalTermId(),
						inputSalesStaffDto.getSalSalesNo());
				// 売上明細
				SalesDetailsDto salesDetailsDto = salesDetailsDao.selectById(inputSalesStaffDto.getCompanyCd(),
						inputSalesStaffDto.getOfficeCd(), inputSalesStaffDto.getSalTermId(),
						inputSalesStaffDto.getSalSalesNo(), inputSalesStaffDto.getSadSalesDetailsNo());

				// 売上明細消費税
				SalesDetailsTaxDto salesDetailsTaxDto = salesDetailTaxDao.selectById(salesDetailsDto.getCompanyCd(),
						salesDetailsDto.getOfficeCd(), salesDetailsDto.getSadTermId(), salesDetailsDto.getSalesNo(),
						salesDetailsDto.getSalesDetailsNo());

				// 按分用のリストを生成
				boolean blExists = false;
				for (SalesDetailsDto chkDetail : lstDivideTax) {
					if (chkDetail.getCompanyCd().equals(salesDetailsDto.getCompanyCd())
							&& chkDetail.getOfficeCd().equals(salesDetailsDto.getOfficeCd())
							&& chkDetail.getSadTermId().equals(salesDetailsDto.getSadTermId())
							&& chkDetail.getSalesNo().equals(salesDetailsDto.getSalesNo())
							&& chkDetail.getSalesDetailsNo().equals(salesDetailsDto.getSalesDetailsNo())) {
						blExists = true;
						break;
					}
				}
				if (!blExists)
					lstDivideTax.add(salesDetailsDto);

				SalesStaffDto salesStaffDto;
				SalesStaffTaxDto saleStaffTaxDto = null;

				// 更新
				if (inputSalesStaffDto.getSalesStaffNo() != null) {

					salesStaffDto = salesStaffDao.selectById(inputSalesStaffDto.getCompanyCd(),
							inputSalesStaffDto.getOfficeCd(), inputSalesStaffDto.getSalTermId(),
							inputSalesStaffDto.getSalesStaffNo(), inputSalesStaffDto.getRegistKbn());

					// 更新ユーザ
					salesStaffDto.setUpdUser(regUserId);
					salesStaffDto = setSalesStaffDtoBySalesDetails(salesStaffDto, salesDto, salesDetailsDto,
							inputSalesStaffDto);
					salesStaffDao.update(salesStaffDto);
					salesStaffNo = salesStaffDto.getSalesStaffNo();
					registKbn = salesStaffDto.getRegistKbn();

					// 消費税
					saleStaffTaxDto = salesStaffTaxDao.selectById(salesStaffDto.getCompanyCd(),
							salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(), salesStaffDto.getSalesStaffNo(),
							salesStaffDto.getRegistKbn());
					if (null != saleStaffTaxDto) {
						saleStaffTaxDto.setConsumptionTax(divideConsumptionTax(salesDetailsTaxDto.getConsumptionTax(),
								salesStaffDto.getAllotmentRate()));
						saleStaffTaxDto.setConsumptionTaxPrice(
								salesStaffDto.getSaleProceeds() - saleStaffTaxDto.getConsumptionTax());
						saleStaffTaxDto.setUpdUser(regUserId);
						saleStaffTaxDto.setUpdDate(GrDate.getSysTimestamp());
						salesStaffTaxDao.update(saleStaffTaxDto);
					}
					// 新規
				} else {

					salesStaffDto = new SalesStaffDto();

					// 会社コード
					salesStaffDto.setCompanyCd(salesDetailsDto.getCompanyCd());
					// オフィスコード
					salesStaffDto.setOfficeCd(salesDetailsDto.getOfficeCd());
					// 端末ID
					salesStaffDto.setTermId(salesDetailsDto.getSadTermId());
					// 登録区分
					salesStaffDto.setRegistKbn("0");
					// 登録ユーザ
					salesStaffDto.setRegUser(regUserId);
					// 登録日付
					salesStaffDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					salesStaffDto.setUpdUser(regUserId);
					// 更新日付
					salesStaffDto.setTimestamp(GrDate.getSysTimestamp());
					salesStaffDto = setSalesStaffDtoBySalesDetails(salesStaffDto, salesDto, salesDetailsDto,
							inputSalesStaffDto);
					salesStaffDao.insert(salesStaffDto);
					salesStaffNo = salesStaffDao.getCurrvalSalesStaffNoSeq();
					registKbn = salesStaffDto.getRegistKbn();

					// 消費税
					saleStaffTaxDto = new SalesStaffTaxDto();
					saleStaffTaxDto.setCompanyCd(companyCd);
					saleStaffTaxDto.setOfficeCd(officeCd);
					saleStaffTaxDto.setTermId(salesStaffDto.getTermId());
					saleStaffTaxDto.setSalesStaffNo(salesStaffNo);
					saleStaffTaxDto.setRegistKbn(registKbn);
					saleStaffTaxDto.setConsumptionTax(divideConsumptionTax(salesDetailsTaxDto.getConsumptionTax(),
							salesStaffDto.getAllotmentRate()));
					saleStaffTaxDto.setConsumptionTaxPrice(
							salesStaffDto.getSaleProceeds() - saleStaffTaxDto.getConsumptionTax());
					saleStaffTaxDto.setRegUser(regUserId);
					saleStaffTaxDto.setRegDate(GrDate.getSysTimestamp());
					saleStaffTaxDto.setUpdUser(regUserId);
					saleStaffTaxDto.setUpdDate(GrDate.getSysTimestamp());
					salesStaffTaxDao.insert(saleStaffTaxDto);

				}

				// コースの明細
			} else {

				SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = new SalesCourseTicketsDetailsDto();
				SalesCourseTicketsDto salesCourseTicketsDto = new SalesCourseTicketsDto();

				// 販売済コースチケット明細
				if (inputSalesStaffDto.getSadSaleProceeds() < 0) {
					// 返品の場合
					salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDao.selectReturn(
							inputSalesStaffDto.getCompanyCd(), inputSalesStaffDto.getSctOfficeCd(),
							inputSalesStaffDto.getSctTermId(), inputSalesStaffDto.getSctSalesCourseTicketsNo(),
							inputSalesStaffDto.getSctSalesRoundNo());
					salesCourseTicketsDto = salesCourseTicketsDao.selectById(
							salesCourseTicketsDetailsDto.getCompanyCd(), salesCourseTicketsDetailsDto.getOfficeCd(),
							salesCourseTicketsDetailsDto.getTermId(),
							salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
				} else {
					// 通常売上の場合
					salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDao.selectUsed(
							inputSalesStaffDto.getCompanyCd(), inputSalesStaffDto.getOfficeCd(),
							inputSalesStaffDto.getSalTermId(), inputSalesStaffDto.getSalSalesNo(),
							inputSalesStaffDto.getSctSalesCourseTicketsNo() ,inputSalesStaffDto.getSctSalesRoundNo());

					// 既に返品されている場合は、コースチケット明細の利用店舗コード、端末IDは消えているのでsalesCourseTicketsDetailsDao.selectUsedでは取得できない
					if (salesCourseTicketsDetailsDto == null) {
						// 販売時の店舗コード、端末IDからコースチケット明細を取得（salesCourseTicketsDetailsDao.selectUsed()は使わずに、最初からselectReturn()で取得しても同じだが、処理の流れ的にselectUsed()での取得は残しとく）
						salesCourseTicketsDetailsDto = salesCourseTicketsDetailsDao.selectReturn(
								inputSalesStaffDto.getCompanyCd(), inputSalesStaffDto.getSctOfficeCd(),
								inputSalesStaffDto.getSctTermId(), inputSalesStaffDto.getSctSalesCourseTicketsNo(),
								inputSalesStaffDto.getSctSalesRoundNo());
					}

					// 販売済コースチケット
					salesCourseTicketsDto = salesCourseTicketsDao.selectById(
							salesCourseTicketsDetailsDto.getCompanyCd(), salesCourseTicketsDetailsDto.getOfficeCd(),
							salesCourseTicketsDetailsDto.getTermId(),
							salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
				}

				SalesStaffDto salesStaffDto;
				SalesStaffTaxDto saleStaffTaxDto = null;
				// 更新
				if (inputSalesStaffDto.getSalesStaffNo() != null) {

					salesStaffDto = salesStaffDao.selectById(inputSalesStaffDto.getCompanyCd(),
							inputSalesStaffDto.getOfficeCd(), inputSalesStaffDto.getSalTermId(),
							inputSalesStaffDto.getSalesStaffNo(), inputSalesStaffDto.getRegistKbn());

					// 更新ユーザ
					salesStaffDto.setUpdUser(regUserId);
					salesStaffDto = setSalesStaffDtoBySalesCourseTicketsDetails(salesStaffDto, salesCourseTicketsDto,
							salesCourseTicketsDetailsDto, inputSalesStaffDto);
					salesStaffDao.update(salesStaffDto);
					salesStaffNo = salesStaffDto.getSalesStaffNo();
					registKbn = salesStaffDto.getRegistKbn();

					// 消費税
					saleStaffTaxDto = salesStaffTaxDao.selectById(salesStaffDto.getCompanyCd(),
							salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(), salesStaffDto.getSalesStaffNo(),
							salesStaffDto.getRegistKbn());
					if (null != saleStaffTaxDto) {
						saleStaffTaxDto.setConsumptionTax(0);
						saleStaffTaxDto.setConsumptionTaxPrice(
								salesStaffDto.getSaleProceeds() - saleStaffTaxDto.getConsumptionTax());
						saleStaffTaxDto.setUpdUser(regUserId);
						saleStaffTaxDto.setUpdDate(GrDate.getSysTimestamp());
						salesStaffTaxDao.update(saleStaffTaxDto);
					}
					// 新規
				} else {

					salesStaffDto = new SalesStaffDto();

					// 会社コード
					salesStaffDto.setCompanyCd(salesCourseTicketsDto.getCompanyCd());

					// オフィスコード
					Integer usedOfficeCd = salesCourseTicketsDetailsDto.getUsedOfficeCd();
					if (usedOfficeCd == null) {
						// 返品の場合、salesCourseTicketsDetailsDto.getUsedOfficeCd()がnullになる
						usedOfficeCd = inputSalesStaffDto.getOfficeCd();
					}
					// 端末ID
					String usedTermId = salesCourseTicketsDetailsDto.getUsedTermId();
					if (GrStr.isBlank(usedTermId)) {
						// 返品の場合、salesCourseTicketsDetailsDto.getUsedTermId()がnullになる
						usedTermId = inputSalesStaffDto.getSalTermId();
					}
					salesStaffDto.setOfficeCd(usedOfficeCd);
					salesStaffDto.setTermId(usedTermId);

					// 分配済みでの担当者変更でも店舗コード、端末IDが消えるので追加
					salesStaffDto.setSctOfficeCd(inputSalesStaffDto.getSctOfficeCd());
					salesStaffDto.setSctTermId(inputSalesStaffDto.getSctTermId());

					// 登録区分
					salesStaffDto.setRegistKbn("0");
					// 登録ユーザ
					salesStaffDto.setRegUser(regUserId);
					// 登録日付
					salesStaffDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					salesStaffDto.setUpdUser(regUserId);
					// 更新日付
					salesStaffDto.setTimestamp(GrDate.getSysTimestamp());
					salesStaffDto = setSalesStaffDtoBySalesCourseTicketsDetails(salesStaffDto, salesCourseTicketsDto,
							salesCourseTicketsDetailsDto, inputSalesStaffDto);
					salesStaffDao.insert(salesStaffDto);
					salesStaffNo = salesStaffDao.getCurrvalSalesStaffNoSeq();
					registKbn = salesStaffDto.getRegistKbn();

					// 消費税
					saleStaffTaxDto = new SalesStaffTaxDto();
					saleStaffTaxDto.setCompanyCd(companyCd);
					saleStaffTaxDto.setOfficeCd(officeCd);
					saleStaffTaxDto.setTermId(salesStaffDto.getTermId());
					saleStaffTaxDto.setSalesStaffNo(salesStaffNo);
					saleStaffTaxDto.setRegistKbn(registKbn);
					saleStaffTaxDto.setConsumptionTaxPrice(salesStaffDto.getSaleProceeds());
					saleStaffTaxDto.setConsumptionTax(0);
					saleStaffTaxDto.setRegUser(regUserId);
					saleStaffTaxDto.setRegDate(GrDate.getSysTimestamp());
					saleStaffTaxDto.setUpdUser(regUserId);
					saleStaffTaxDto.setUpdDate(GrDate.getSysTimestamp());
					salesStaffTaxDao.insert(saleStaffTaxDto);
				}
			}

			salesStaffNoList.add(salesStaffNo);
			registKbnList.add(registKbn);
		}

		// 不要なスタッフ売上を削除
		if (salesStaffNoList.size() > 0) {
			String keySql = "";
			for (int i = 0; i < salesStaffNoList.size(); i++) {
				keySql += "(sales_staff_no = " + salesStaffNoList.get(i) + " and regist_kbn = '" + registKbnList.get(i)
						+ "') ";
				if (i != salesStaffNoList.size() - 1) {
					keySql += "or ";
				}
			}

			salesStaffDao.deleteByNotInSalesStaffNoList(companyCd, officeCd, termId, salesNo, keySql);
		}

		// 売上スタッフのレコードがない消費税を削除
		salesStaffTaxDao.deleteNotExistSalesStaff();

		// 消費税の按分
		updateDivideStaffConsumptionTax(lstDivideTax);

		return salesStaffNoList;
	}

	/**
	 * 売上、売上明細からスタッフ売上を作る（主キー、登録更新日、ユーザは登録しない）
	 *
	 * @param salesStaffDto
	 * @param salesDto
	 * @param salesDetailsDto
	 * @param inputSalesStaffDto
	 *            画面からの入力値
	 * @return
	 */
	private SalesStaffDto setSalesStaffDtoBySalesDetails(SalesStaffDto salesStaffDto, SalesDto salesDto,
			SalesDetailsDto salesDetailsDto, SalesStaffDto inputSalesStaffDto) {

		// レシート番号
		salesStaffDto.setSalesNo(salesDto.getSalesNo());
		// 売上明細NO
		salesStaffDto.setSalesDetailsNo(salesDetailsDto.getSalesDetailsNo());
		// 施術担当者ID
		salesStaffDto.setHaUserId(inputSalesStaffDto.getHaUserId());
		// 商品ID
		salesStaffDto.setGoodsId(salesDetailsDto.getSadGoodsId());
		// コースチケット利用区分
		salesStaffDto.setUseKbn("0");
		// //配分率
		// if (salesDetailsDto.getSadSaleProceeds() != null) {
		// //売上金額＋利用チャージ
		// Integer saleProceeds = salesDetailsDto.getSadSaleProceeds();
		// if (salesDetailsDto.getSadUseCharge() != null) {
		// saleProceeds += salesDetailsDto.getSadUseCharge();
		// }
		// if (saleProceeds > 0) {
		// BigDecimal allotmentRate = new
		// BigDecimal(inputSalesStaffDto.getSaleProceeds()).divide(new
		// BigDecimal(saleProceeds), 10, BigDecimal.ROUND_HALF_UP);
		// salesStaffDto.setAllotmentRate(allotmentRate.doubleValue());
		// } else {
		// salesStaffDto.setAllotmentRate(0.0);
		// }
		// } else {
		//
		// salesStaffDto.setAllotmentRate(0.0);
		// }
		// 配分率(返品処理対応)
		if (salesDetailsDto.getSadSaleProceeds() != null) {
			// 売上金額＋利用チャージ
			Integer saleProceeds = salesDetailsDto.getSadSaleProceeds();
			if (salesDetailsDto.getSadUseCharge() != null) {
				saleProceeds += salesDetailsDto.getSadUseCharge();
			}
			if (saleProceeds != 0) {
				BigDecimal allotmentRate = new BigDecimal(inputSalesStaffDto.getSaleProceeds())
						.divide(new BigDecimal(saleProceeds), 10, BigDecimal.ROUND_HALF_UP);
				salesStaffDto.setAllotmentRate(allotmentRate.doubleValue());
			} else {
				salesStaffDto.setAllotmentRate(0.0);
			}
		} else {
			salesStaffDto.setAllotmentRate(0.0);
		}
		// 売上金額
		salesStaffDto.setSaleProceeds(inputSalesStaffDto.getSaleProceeds());
		// 売上金額[現金]
		if (salesDetailsDto.getSadSaleProceedsCash() == null) {
			salesDetailsDto.setSadSaleProceedsCash(0);
		}
		salesStaffDto.setSaleProceedsCash(
				new Long(Math.round(salesDetailsDto.getSadSaleProceedsCash() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[クレジット]
		if (salesDetailsDto.getSadSaleProceedsCredit() == null) {
			salesDetailsDto.setSadSaleProceedsCredit(0);
		}
		salesStaffDto.setSaleProceedsCredit(
				new Long(Math.round(salesDetailsDto.getSadSaleProceedsCredit() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[金券]
		if (salesDetailsDto.getSadSaleProceedsTicket() == null) {
			salesDetailsDto.setSadSaleProceedsTicket(0);
		}
		salesStaffDto.setSaleProceedsTicket(
				new Long(Math.round(salesDetailsDto.getSadSaleProceedsTicket() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[売掛金]
		if (salesDetailsDto.getSadSaleProceedsReceivable() == null) {
			salesDetailsDto.setSadSaleProceedsReceivable(0);
		}
		salesStaffDto.setSaleProceedsReceivable(
				new Long(Math.round(salesDetailsDto.getSadSaleProceedsReceivable() * salesStaffDto.getAllotmentRate()))
						.intValue());

		// 利用ポイント割合
		// double usePointRate = 0;
		// if (salesDto.getSalGoodsDiscountSubtotal() != null &&
		// salesDto.getSalGoodsDiscountSubtotal() > 0) {
		// usePointRate = salesDto.getSalUsePoint() /
		// salesDto.getSalGoodsDiscountSubtotal();
		// }
		// 利用ポイント
		// int usePoint = new Long(Math.round(salesDetailsDto.getSadGoodsTotal()
		// * usePointRate * salesStaffDto.getAllotmentRate())).intValue();
		// salesStaffDto.setUsePoint(usePoint);
		if (salesDetailsDto.getSadUsePoint() == null) {
			salesDetailsDto.setSadUsePoint(0);
		}
		int usePoint = new Long(Math.round(salesDetailsDto.getSadUsePoint() * salesStaffDto.getAllotmentRate()))
				.intValue();
		salesStaffDto.setUsePoint(usePoint);

		// 会計割引割合
		// double discountSalesRate = 0;
		// if (salesDto.getSalGoodsDiscountSubtotal() != null &&
		// salesDto.getSalGoodsDiscountSubtotal() > 0) {
		// discountSalesRate = salesDto.getSalDiscount() /
		// salesDto.getSalGoodsDiscountSubtotal();
		// }
		// 会計割引額
		// int discountSales = new
		// Long(Math.round(salesDetailsDto.getSadGoodsTotal() *
		// discountSalesRate * salesStaffDto.getAllotmentRate())).intValue();
		// salesStaffDto.setDiscountSales(discountSales * -1);
		if (salesDetailsDto.getSadDiscountSales() == null) {
			salesDetailsDto.setSadDiscountSales(0);
		}
		int discountSales = new Long(
				Math.round(salesDetailsDto.getSadDiscountSales() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setDiscountSales(discountSales);

		// 商品割引割合
		// double discountGoodsRate = 0;
		// if (salesDetailsDto.getSadGoodsPrice() != null &&
		// salesDetailsDto.getSadGoodsPrice() > 0 &&
		// salesDetailsDto.getSadAmount() != null &&
		// salesDetailsDto.getSadAmount() > 0) {
		// discountGoodsRate = salesDetailsDto.getSadDiscount() /
		// (salesDetailsDto.getSadGoodsPrice() *
		// salesDetailsDto.getSadAmount());
		// }
		// 商品割引額
		// int discountGoods = new
		// Long(Math.round(salesDetailsDto.getSadGoodsPrice() *
		// salesDetailsDto.getSadAmount() * discountGoodsRate *
		// salesStaffDto.getAllotmentRate())).intValue();
		// salesStaffDto.setDiscountGoods(discountGoods * -1);
		if (salesDetailsDto.getSadDiscount() == null) {
			salesDetailsDto.setSadDiscount(0);
		}
		int discountGoods = new Long(Math.round(salesDetailsDto.getSadDiscount() * salesStaffDto.getAllotmentRate()))
				.intValue();
		salesStaffDto.setDiscountGoods(discountGoods);

		// 会計クーポン割引割合
		// double discountCouponSalesRate = 0;
		// if (salesDto.getSalGoodsDiscountSubtotal() != null &&
		// salesDto.getSalGoodsDiscountSubtotal() > 0) {
		// discountCouponSalesRate = salesDto.getSalDiscountCoupon() /
		// salesDto.getSalGoodsDiscountSubtotal();
		// }
		// 会計クーポン割引額
		// int discountCouponSales = new
		// Long(Math.round(salesDetailsDto.getSadGoodsTotal() *
		// discountCouponSalesRate *
		// salesStaffDto.getAllotmentRate())).intValue();
		// salesStaffDto.setDiscountCouponSales(discountCouponSales * -1);
		if (salesDetailsDto.getSadDiscountCouponSales() == null) {
			salesDetailsDto.setSadDiscountCouponSales(0);
		}
		int discountCouponSales = new Long(
				Math.round(salesDetailsDto.getSadDiscountCouponSales() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setDiscountCouponSales(discountCouponSales);

		// 商品クーポン割引割合
		// double discountCouponGoodsRate = 0;
		// if (salesDetailsDto.getSadGoodsPrice() != null &&
		// salesDetailsDto.getSadGoodsPrice() > 0 &&
		// salesDetailsDto.getSadAmount() != null &&
		// salesDetailsDto.getSadAmount() > 0) {
		// discountCouponGoodsRate = salesDetailsDto.getSadDiscountCoupon() /
		// (salesDetailsDto.getSadGoodsPrice() *
		// salesDetailsDto.getSadAmount());
		// }
		// 商品クーポン割引額
		// int discountCouponGoods = new
		// Long(Math.round(salesDetailsDto.getSadGoodsPrice() *
		// salesDetailsDto.getSadAmount() * discountCouponGoodsRate *
		// salesStaffDto.getAllotmentRate())).intValue();
		// salesStaffDto.setDiscountCouponGoods(discountCouponGoods * -1);
		if (salesDetailsDto.getSadDiscountCoupon() == null) {
			salesDetailsDto.setSadDiscountCoupon(0);
		}
		int discountCouponGoods = new Long(
				Math.round(salesDetailsDto.getSadDiscountCoupon() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setDiscountCouponGoods(discountCouponGoods);

		// 特定名目会計割引金額
		if (salesDetailsDto.getSadSpecialDiscountSales() == null) {
			salesDetailsDto.setSadSpecialDiscountSales(0);
		}
		int specialDiscountSales = new Long(
				Math.round(salesDetailsDto.getSadSpecialDiscountSales() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setSpecialDiscountSales(specialDiscountSales);

		// 特定名目商品割引金額
		if (salesDetailsDto.getSadSpecialDiscountGoods() == null) {
			salesDetailsDto.setSadSpecialDiscountGoods(0);
		}
		int specialDiscountGoods = new Long(
				Math.round(salesDetailsDto.getSadSpecialDiscountGoods() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setSpecialDiscountGoods(specialDiscountGoods);

		// 割引券会計割引金額
		Integer sadDiscountTicketSales = salesDetailsDto.getSadDiscountTicketSales();
		if (sadDiscountTicketSales == null) {
			sadDiscountTicketSales = 0;
		}
		int discountTicketSales = new Long(Math.round(sadDiscountTicketSales * salesStaffDto.getAllotmentRate()))
				.intValue();
		salesStaffDto.setDiscountTicketSales(discountTicketSales);

		// 割引券商品割引金額
		Integer sadDiscountTicketGoods = salesDetailsDto.getSadDiscountTicketGoods();
		if (sadDiscountTicketGoods == null) {
			sadDiscountTicketGoods = 0;
		}
		int discountTicketGoods = new Long(Math.round(sadDiscountTicketGoods * salesStaffDto.getAllotmentRate()))
				.intValue();
		salesStaffDto.setDiscountTicketGoods(discountTicketGoods);

		// マイレージ割引額
		if (salesDetailsDto.getSadDiscountKm() == null) {
			salesDetailsDto.setSadDiscountKm(0);
		}
		int discountKm = new Long(Math.round(salesDetailsDto.getSadDiscountKm() * salesStaffDto.getAllotmentRate()))
				.intValue();
		salesStaffDto.setDiscountKm(discountKm);

		// 割引額
		int discount = discountSales + discountGoods + discountCouponSales + discountCouponGoods - usePoint
				+ specialDiscountSales + specialDiscountGoods + discountTicketSales + discountTicketGoods;
		salesStaffDto.setDiscount(discount);

		// 施術時間
		if (salesDetailsDto.getSadWorkingMins() != null) {
			// salesStaffDto.setWorkingMins(inputSalesStaffDto.getWorkingMins());

			// 返品の場合
			if (salesDetailsDto.getSadSaleProceeds() < 0) {
				salesDetailsDto.setSadWorkingMins(
						GrDate.minuteToTimestamp(GrDate.TimestampToMinute(salesDetailsDto.getSadWorkingMins()) * -1));
			}

			if (salesStaffDto.getAllotmentRate() > 0.0) {
				int sadWorkingMins = GrDate.TimestampToMinute(salesDetailsDto.getSadWorkingMins());
				sadWorkingMins = new Long(Math.round(sadWorkingMins * salesStaffDto.getAllotmentRate())).intValue();
				salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(sadWorkingMins));
			} else {
				salesStaffDto.setWorkingMins(inputSalesStaffDto.getWorkingMins());
			}
		}

		// 販売チケット番号
		salesStaffDto.setSalesCourseTicketsNo(null);
		// 回目
		salesStaffDto.setSalesRoundNo(null);
		// 分配済みフラグ
		salesStaffDto.setAllotmentFlg(true);
		// 売上金額[利用チャージ]
		salesStaffDto.setSaleProceedsCharge(
				new Long(Math.round(salesDetailsDto.getSadUseCharge() * salesStaffDto.getAllotmentRate())).intValue());
		// 作業ポイント
		salesStaffDto.setWorkPoint(inputSalesStaffDto.getWorkPoint());

		return salesStaffDto;
	}

	/**
	 * 販売済みコースチケット、販売済みコースチケット明細からスタッフ売上を作る（主キー、登録更新日、ユーザは登録しない）
	 *
	 * @param salesStaffDto
	 * @param salesCourseTicketsDto
	 * @param salesCourseTicketsDetailsDto
	 * @param inputSalesStaffDto
	 *            画面からの入力値
	 * @return
	 */
	private SalesStaffDto setSalesStaffDtoBySalesCourseTicketsDetails(SalesStaffDto salesStaffDto,
			SalesCourseTicketsDto salesCourseTicketsDto, SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto,
			SalesStaffDto inputSalesStaffDto) {

		// レシート番号
		salesStaffDto.setSalesNo(inputSalesStaffDto.getSalSalesNo());
		// 売上明細NO
		salesStaffDto.setSalesDetailsNo(null);
		// 施術担当者ID
		salesStaffDto.setHaUserId(inputSalesStaffDto.getHaUserId());
		// 商品ID
		salesStaffDto.setGoodsId(salesCourseTicketsDto.getGoodsId());
		// コースチケット利用区分
		salesStaffDto.setUseKbn("1");
		// 配分率
		if (salesCourseTicketsDetailsDto.getSaleProceeds() != null
				&& salesCourseTicketsDetailsDto.getSaleProceeds() > 0) {

			BigDecimal allotmentRate = new BigDecimal(inputSalesStaffDto.getSaleProceeds()).divide(
					new BigDecimal(salesCourseTicketsDetailsDto.getSaleProceeds()), 10, BigDecimal.ROUND_HALF_UP);
			salesStaffDto.setAllotmentRate(allotmentRate.doubleValue());
		} else {

			salesStaffDto.setAllotmentRate(0.0);
		}
		// 売上金額
		salesStaffDto.setSaleProceeds(inputSalesStaffDto.getSaleProceeds());
		// 売上金額[現金]
		if (salesCourseTicketsDetailsDto.getSaleProceedsCash() == null) {
			salesCourseTicketsDetailsDto.setSaleProceedsCash(0);
		}
		salesStaffDto.setSaleProceedsCash(new Long(
				Math.round(salesCourseTicketsDetailsDto.getSaleProceedsCash() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[クレジット]
		if (salesCourseTicketsDetailsDto.getSaleProceedsCredit() == null) {
			salesCourseTicketsDetailsDto.setSaleProceedsCredit(0);
		}
		salesStaffDto.setSaleProceedsCredit(new Long(
				Math.round(salesCourseTicketsDetailsDto.getSaleProceedsCredit() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[金券]
		if (salesCourseTicketsDetailsDto.getSaleProceedsTicket() == null) {
			salesCourseTicketsDetailsDto.setSaleProceedsTicket(0);
		}
		salesStaffDto.setSaleProceedsTicket(new Long(
				Math.round(salesCourseTicketsDetailsDto.getSaleProceedsTicket() * salesStaffDto.getAllotmentRate()))
						.intValue());
		// 売上金額[売掛金]
		if (salesCourseTicketsDetailsDto.getSaleProceedsReceivable() == null) {
			salesCourseTicketsDetailsDto.setSaleProceedsReceivable(0);
		}
		salesStaffDto.setSaleProceedsReceivable(new Long(
				Math.round(salesCourseTicketsDetailsDto.getSaleProceedsReceivable() * salesStaffDto.getAllotmentRate()))
						.intValue());

		// 利用ポイント
		if (salesCourseTicketsDetailsDto.getUsePoint() == null) {
			salesCourseTicketsDetailsDto.setUsePoint(0);
		}
		int usePoint = new Long(
				Math.round(salesCourseTicketsDetailsDto.getUsePoint() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setUsePoint(usePoint);

		// 会計割引額
		if (salesCourseTicketsDetailsDto.getDiscountSales() == null) {
			salesCourseTicketsDetailsDto.setDiscountSales(0);
		}
		int discountSales = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountSales() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountSales(discountSales);

		// 商品割引額
		if (salesCourseTicketsDetailsDto.getDiscountGoods() == null) {
			salesCourseTicketsDetailsDto.setDiscountGoods(0);
		}
		int discountGoods = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountGoods() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountGoods(discountGoods);

		// 会計クーポン割引額
		if (salesCourseTicketsDetailsDto.getDiscountCouponSales() == null) {
			salesCourseTicketsDetailsDto.setDiscountCouponSales(0);
		}
		int discountCouponSales = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountCouponSales() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountCouponSales(discountCouponSales);

		// 商品クーポン割引額
		if (salesCourseTicketsDetailsDto.getDiscountCouponGoods() == null) {
			salesCourseTicketsDetailsDto.setDiscountCouponGoods(0);
		}
		int discountCouponGoods = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountCouponGoods() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountCouponGoods(discountCouponGoods);

		// 特定名目会計割引金額
		if (salesCourseTicketsDetailsDto.getSpecialDiscountSales() == null) {
			salesCourseTicketsDetailsDto.setSpecialDiscountSales(0);
		}
		int specialDiscountSales = new Long(
				Math.round(salesCourseTicketsDetailsDto.getSpecialDiscountSales() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setSpecialDiscountSales(specialDiscountSales);

		// 特定名目商品割引金額
		if (salesCourseTicketsDetailsDto.getSpecialDiscountGoods() == null) {
			salesCourseTicketsDetailsDto.setSpecialDiscountGoods(0);
		}
		int specialDiscountGoods = new Long(
				Math.round(salesCourseTicketsDetailsDto.getSpecialDiscountGoods() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setSpecialDiscountGoods(specialDiscountGoods);

		// 割引券会計割引金額
		if (salesCourseTicketsDetailsDto.getDiscountTicketSales() == null) {
			salesCourseTicketsDetailsDto.setDiscountTicketSales(0);
		}
		int discountTicketSales = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountTicketSales() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountTicketSales(discountTicketSales);

		// 割引券商品割引金額
		if (salesCourseTicketsDetailsDto.getDiscountTicketGoods() == null) {
			salesCourseTicketsDetailsDto.setDiscountTicketGoods(0);
		}
		int discountTicketGoods = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountTicketGoods() * salesStaffDto.getAllotmentRate()))
						.intValue();
		salesStaffDto.setDiscountTicketGoods(discountTicketGoods);

		// マイレージ割引額
		if (salesCourseTicketsDetailsDto.getDiscountKm() == null) {
			salesCourseTicketsDetailsDto.setDiscountKm(0);
		}
		int discountKm = new Long(
				Math.round(salesCourseTicketsDetailsDto.getDiscountKm() * salesStaffDto.getAllotmentRate())).intValue();
		salesStaffDto.setDiscountKm(discountKm);

		// 割引額
		int discount = discountSales + discountGoods + discountCouponSales + discountCouponGoods - usePoint
				+ specialDiscountSales + specialDiscountGoods + discountTicketSales + discountTicketGoods;
		salesStaffDto.setDiscount(discount);

		// 施術時間
		if (salesCourseTicketsDetailsDto.getWorkingMins() != null) {
			// salesStaffDto.setWorkingMins(inputSalesStaffDto.getWorkingMins());
			int workingMins = GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
			workingMins = new Long(Math.round(workingMins * salesStaffDto.getAllotmentRate())).intValue();
			salesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(workingMins));
		}

		// 販売チケット番号
		salesStaffDto.setSalesCourseTicketsNo(inputSalesStaffDto.getSctSalesCourseTicketsNo());
		// 回目
		salesStaffDto.setSalesRoundNo(inputSalesStaffDto.getSctSalesRoundNo());
		// 分配済みフラグ
		salesStaffDto.setAllotmentFlg(true);
		// 売上金額[利用チャージ]
		salesStaffDto.setSaleProceedsCharge(0);
		// 作業ポイント
		salesStaffDto.setWorkPoint(inputSalesStaffDto.getWorkPoint());

		return salesStaffDto;
	}

	/**
	 * 担当変更の値をリストに反映
	 *
	 * @param page
	 */
	public void setUserValue(Hmma02191Page page) {

		// 担当者変更をリストに反映
		// if ("0".equals(hmma02192PageReturnKbn)) {
		if (page.selectedSalesStaffDtoItems != null && page.selectedSalesStaffDtoItems.size() > 0) {

			String salSalesNo = "";
			String sadSalesDetailsNo = "";
			String sctSalesCourseTicketsNo = "";
			String sctSalesRoundNo = "";

			// 対象売上のリストを新しい担当者で作る
			List<SalesStaffDto> newSalesStaffDtoList = new ArrayList<SalesStaffDto>();
			for (int i = page.salesStaffDtoIndex; i < page.salesStaffDtoItems.size(); i++) {

				String currentSalSalesNo = "";
				String currentSadSalesDetailsNo = "";
				String currentSctSalesCourseTicketsNo = "";
				String currentSctSalesRoundNo = "";

				if (page.salesStaffDtoItems.get(i).getSalSalesNo() != null) {
					currentSalSalesNo = page.salesStaffDtoItems.get(i).getSalSalesNo().toString();
				} else {
					currentSalSalesNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSadSalesDetailsNo() != null) {
					currentSadSalesDetailsNo = page.salesStaffDtoItems.get(i).getSadSalesDetailsNo().toString();
				} else {
					currentSadSalesDetailsNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo() != null) {
					currentSctSalesCourseTicketsNo = page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo()
							.toString();
				} else {
					currentSctSalesCourseTicketsNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSctSalesRoundNo() != null) {
					currentSctSalesRoundNo = page.salesStaffDtoItems.get(i).getSctSalesRoundNo().toString();
				} else {
					currentSctSalesRoundNo = "";
				}

				// 売上がかわるまで
				if (!"".equals(salSalesNo) && !(salSalesNo.equals(currentSalSalesNo))) {
					break;
				}

				// 明細が変わるまで
				if (!(salSalesNo.equals(currentSalSalesNo) && sadSalesDetailsNo.equals(currentSadSalesDetailsNo)
						&& sctSalesCourseTicketsNo.equals(currentSctSalesCourseTicketsNo)
						&& sctSalesRoundNo.equals(currentSctSalesRoundNo))) {

					// 担当ごと
					for (SalesStaffDto selectedSalesStaffDto : page.selectedSalesStaffDtoItems) {

						SalesStaffDto newSalesStaffDto = new SalesStaffDto();

						newSalesStaffDto.setCompanyCd(page.salesStaffDtoItems.get(i).getCompanyCd());
						newSalesStaffDto.setOfficeCd(page.salesStaffDtoItems.get(i).getOfficeCd());
						newSalesStaffDto.setSalSalesNo(page.salesStaffDtoItems.get(i).getSalSalesNo());
						newSalesStaffDto.setSalOpenDate(page.salesStaffDtoItems.get(i).getSalOpenDate());
						newSalesStaffDto.setSalTermId(page.salesStaffDtoItems.get(i).getSalTermId());
						newSalesStaffDto.setSalKyaName(page.salesStaffDtoItems.get(i).getSalKyaName());
						newSalesStaffDto.setSadSalesDetailsNo(page.salesStaffDtoItems.get(i).getSadSalesDetailsNo());
						newSalesStaffDto.setSctSalesCourseTicketsNo(
								page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo());
						newSalesStaffDto.setSctSalesRoundNo(page.salesStaffDtoItems.get(i).getSctSalesRoundNo());
						newSalesStaffDto.setSadGoodsId(page.salesStaffDtoItems.get(i).getSadGoodsId());
						newSalesStaffDto.setSadGoodsName(page.salesStaffDtoItems.get(i).getSadGoodsName());
						newSalesStaffDto.setSadWorkingMins(page.salesStaffDtoItems.get(i).getSadWorkingMins());
						// 売上明細の売上金額
						newSalesStaffDto.setSadSaleProceeds(page.salesStaffDtoItems.get(i).getSadSaleProceeds());
						// スタッフ売上スタッフ名
						newSalesStaffDto.setHaUserName(selectedSalesStaffDto.getHaUserName());
						// スタッフ売上スタッフ性別
						newSalesStaffDto.setHaUserSex(selectedSalesStaffDto.getHaUserSex());
						// スタッフ売上スタッフ職種
						newSalesStaffDto.setUserRoleName(selectedSalesStaffDto.getUserRoleName());
						// スタッフ売上スタッフID
						newSalesStaffDto.setHaUserId(selectedSalesStaffDto.getHaUserId());
						// スタッフ売上端末ID
						newSalesStaffDto.setTermId(page.salesStaffDtoItems.get(i).getSalTermId());
						// スタッフ売上NO（登録済みの値は下の処理で入れる）
						newSalesStaffDto.setSalesStaffNo(null);
						// 登録区分（登録済みの値は下の処理で入れる）
						newSalesStaffDto.setRegistKbn("0");
						// スタッフ売上配分率
						newSalesStaffDto.setAllotmentRate(0.0);
						// スタッフ売上施術時間
						newSalesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(0));
						// スタッフ売上売上金額
						newSalesStaffDto.setSaleProceeds(0);
						// 分配済みフラグ
						newSalesStaffDto.setAllotmentFlg(false);
						// 予約開始時間
						newSalesStaffDto
								.setReservationStartTime(page.salesStaffDtoItems.get(i).getReservationStartTime());
						// 予約終了時間
						newSalesStaffDto.setReservationEndTime(page.salesStaffDtoItems.get(i).getReservationEndTime());
						// 商品担当者
						newSalesStaffDto
								.setSalesGoodsTantouName(page.salesStaffDtoItems.get(i).getSalesGoodsTantouName());
						// 工程詳細リスト
						newSalesStaffDto
								.setProcessDetailsDtoItems(page.salesStaffDtoItems.get(i).getProcessDetailsDtoItems());
						// スコア
						newSalesStaffDto.setWorkPoint(0.0F);

						// 販売済コースチケット店舗コード
						newSalesStaffDto.setSctOfficeCd(page.salesStaffDtoItems.get(i).getSctOfficeCd());
						// 販売済コースチケット端末ID
						newSalesStaffDto.setSctTermId(page.salesStaffDtoItems.get(i).getSctTermId());

						newSalesStaffDtoList.add(newSalesStaffDto);
					}
				}

				if (page.salesStaffDtoItems.get(i).getSalSalesNo() != null) {
					salSalesNo = page.salesStaffDtoItems.get(i).getSalSalesNo().toString();
				} else {
					salSalesNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSadSalesDetailsNo() != null) {
					sadSalesDetailsNo = page.salesStaffDtoItems.get(i).getSadSalesDetailsNo().toString();
				} else {
					sadSalesDetailsNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo() != null) {
					sctSalesCourseTicketsNo = page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo().toString();
				} else {
					sctSalesCourseTicketsNo = "";
				}
				if (page.salesStaffDtoItems.get(i).getSctSalesRoundNo() != null) {
					sctSalesRoundNo = page.salesStaffDtoItems.get(i).getSctSalesRoundNo().toString();
				} else {
					sctSalesRoundNo = "";
				}

			}

			// 分配率、金額など入力済みの値を設定
			for (SalesStaffDto newSalesStaffDto : newSalesStaffDtoList) {

				for (int i = page.salesStaffDtoIndex; i < page.salesStaffDtoItems.size(); i++) {

					// 変更前のリストからユーザを探して、値を取得し設定
					if (newSalesStaffDto.getSalSalesNo().equals(page.salesStaffDtoItems.get(i).getSalSalesNo())
							&& newSalesStaffDto.getSadSalesDetailsNo()
									.equals(page.salesStaffDtoItems.get(i).getSadSalesDetailsNo())
							&& newSalesStaffDto.getSctSalesCourseTicketsNo()
									.equals(page.salesStaffDtoItems.get(i).getSctSalesCourseTicketsNo())
							&& newSalesStaffDto.getSctSalesRoundNo()
									.equals(page.salesStaffDtoItems.get(i).getSctSalesRoundNo())
							&& newSalesStaffDto.getHaUserId().equals(page.salesStaffDtoItems.get(i).getHaUserId())) {

						// スタッフ売上端末ID
						newSalesStaffDto.setTermId(page.salesStaffDtoItems.get(i).getTermId());
						// スタッフ売上NO
						newSalesStaffDto.setSalesStaffNo(page.salesStaffDtoItems.get(i).getSalesStaffNo());
						// 登録区分
						newSalesStaffDto.setRegistKbn(page.salesStaffDtoItems.get(i).getRegistKbn());

						// 配分率は画面で保持していないので入れない
						// スタッフ売上配分率
						// newSalesStaffDto.setAllotmentRate(salesStaffDtoItems.get(i).getAllotmentRate());
						newSalesStaffDto.setAllotmentRate(null);

						// 入力基準が時間で合計施術時間がある
						if ("0".equals(page.inputStandard) && newSalesStaffDto.getSadWorkingMins() != null) {

							// スタッフ売上施術時間
							// newSalesStaffDto.setWorkingMins(salesStaffDtoItems.get(i).getWorkingMins());
							if (page.salesStaffDtoItems.get(i).getInputValHidden() != null) {
								newSalesStaffDto.setWorkingMins(
										GrDate.minuteToTimestamp(page.salesStaffDtoItems.get(i).getInputValHidden()));
							} else {
								newSalesStaffDto.setWorkingMins(GrDate.minuteToTimestamp(0));
							}
							// スタッフ売上売上金額
							// newSalesStaffDto.setSaleProceeds(salesStaffDtoItems.get(i).getSaleProceeds());
							newSalesStaffDto.setSaleProceeds(page.salesStaffDtoItems.get(i).getProceedsHidden());

							// 入力基準が金額
						} else {

							// スタッフ売上売上金額
							// newSalesStaffDto.setSaleProceeds(salesStaffDtoItems.get(i).getSaleProceeds());
							newSalesStaffDto.setSaleProceeds(page.salesStaffDtoItems.get(i).getInputValHidden());

						}

						// 分配済みフラグ
						newSalesStaffDto.setAllotmentFlg(page.salesStaffDtoItems.get(i).isAllotmentFlg());

						// スコア
						newSalesStaffDto.setWorkPoint(page.salesStaffDtoItems.get(i).getInputWorkPointValHidden());
					}

				}
			}

			// 売上リストの入れ替え
			int endIdx = 0;
			for (int i = page.salesStaffDtoIndex; i < page.salesStaffDtoItems.size(); i++) {
				// 売上が変わるまで
				if (!(page.salesStaffDtoItems.get(page.salesStaffDtoIndex).getSalSalesNo()
						.equals(page.salesStaffDtoItems.get(i).getSalSalesNo()))) {
					break;
				}
				endIdx++;
			}
			page.salesStaffDtoItems.subList(page.salesStaffDtoIndex, page.salesStaffDtoIndex + endIdx).clear();
			page.salesStaffDtoItems.addAll(page.salesStaffDtoIndex, newSalesStaffDtoList);

		}
	}

	/**
	 * 消費税を按分する
	 *
	 * @param consumptionTax
	 * @param rate
	 * @return
	 */
	private Integer divideConsumptionTax(Integer consumptionTax, Double rate) {

		BigDecimal bdTax = new BigDecimal(consumptionTax);
		BigDecimal bdRate = new BigDecimal(rate);
		bdTax = bdTax.multiply(bdRate);

		// 切り捨て
		bdTax.setScale(0, BigDecimal.ROUND_DOWN);
		return bdTax.intValue();
	}

	/**
	 * 按分したスタッフ売上消費税を更新する
	 */
	private void updateDivideStaffConsumptionTax(List<SalesDetailsDto> lstDivideTax) {
		for (SalesDetailsDto salesDetailsDto : lstDivideTax) {
			// 明細の消費税を取得する
			SalesDetailsTaxDto salesDetailsTaxDto = salesDetailTaxDao.selectById(salesDetailsDto.getCompanyCd(),
					salesDetailsDto.getOfficeCd(), salesDetailsDto.getSadTermId(), salesDetailsDto.getSalesNo(),
					salesDetailsDto.getSalesDetailsNo());
			if (null == salesDetailsTaxDto)
				continue;

			Integer salesDetailTax = salesDetailsTaxDto.getConsumptionTax();

			// 按分対象となるスタッフ売上を取得する
			List<SalesStaffDto> lstSalesStaffDto = salesStaffDao.selectListBySalesDetailNo(
					salesDetailsDto.getCompanyCd(), salesDetailsDto.getOfficeCd(), salesDetailsDto.getSadTermId(),
					salesDetailsDto.getSalesNo(), salesDetailsDto.getSalesDetailsNo());

			// スタッフ売上の消費税リストを取得する
			// 消費税の合計値を取得する
			Integer sumTax = 0;
			List<SalesStaffTaxDto> lstSalesStaffTaxDto = new ArrayList<SalesStaffTaxDto>();
			for (SalesStaffDto salesStaffDto : lstSalesStaffDto) {
				SalesStaffTaxDto salesStaffTaxDto = salesStaffTaxDao.selectById(salesStaffDto.getCompanyCd(),
						salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(), salesStaffDto.getSalesStaffNo(),
						salesStaffDto.getRegistKbn());
				if (null == salesStaffTaxDto) {
					sumTax = 0;
					break;
				}

				lstSalesStaffTaxDto.add(salesStaffTaxDto);
				sumTax += salesStaffTaxDto.getConsumptionTax();
			}
			if (0 == sumTax)
				continue;

			Integer diff = salesDetailTax - sumTax;
			boolean isUpdDivide = diff != 0 ? true : false;
			int pos = 0;
			while (0 != diff) {
				int minus = 1;
				if (diff < 0)
					minus = -1;
				SalesStaffTaxDto salesStaffTaxDto = lstSalesStaffTaxDto.get(pos);
				salesStaffTaxDto.setConsumptionTax(salesStaffTaxDto.getConsumptionTax() + (1 * minus));
				salesStaffTaxDto.setConsumptionTaxPrice(
						lstSalesStaffDto.get(pos).getSaleProceeds() - salesStaffTaxDto.getConsumptionTax());
				diff = diff - (1 * minus);
				pos++;
				if (pos >= lstSalesStaffTaxDto.size())
					pos = 0;
			}

			// 差分があった場合は更新
			if (isUpdDivide) {
				for (SalesStaffTaxDto salesStaffTaxDto : lstSalesStaffTaxDto) {
					salesStaffTaxDao.update(salesStaffTaxDto);
				}
			}
		}
	}

	/**
	 * 一日分の売上・売上明細・スタッフ売上を生成
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param openDate
	 */
	public void create1DayTempData(Integer companyCd, Integer officeCd, Timestamp openDate) {

		//テンポラリが残ってることがあるので、削除してから作成

		salesDao.delete1DayTemp();
		salesDao.create1DayTemp(companyCd, officeCd, openDate);

		salesDetailsDao.delete1DayTemp();
		salesDetailsDao.create1DayTemp(companyCd, officeCd, openDate);

		salesStaffDao.delete1DayTemp();
		salesStaffDao.create1DayTemp(companyCd, officeCd, openDate);
	}

	/**
	 * 一日分の売上・売上明細・スタッフ売上を削除
	 */
	public void delete1DayTempData() {
		salesDao.delete1DayTemp();
		salesDetailsDao.delete1DayTemp();
		salesStaffDao.delete1DayTemp();
	}
}
