/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 月別売上推計表 ロジック
 * 
 * @author nishiki
 *
 */
public class Hmma021H1Logic extends Hmma021Logic {

	/**
	 * CSVカラムインデックス
	 */
	// 順位
	public Integer CSV_21H1_CELL_RANKINGNO;
	// 院名
	public Integer CSV_21H1_CELL_TH_TENPO_GROUP_NAME;
	// 営業日数
	public Integer CSV_21H1_CELL_OPERATING_DAYS;
	// 累計窓口金額
	public Integer CSV_21H1_CELL_CUMULATIVE_SALES_PROCEEDS;
	// 窓口金額平均
	public Integer CSV_21H1_CELL_AVERAGE_SALES_PROCEEDS;
	// 仮売上合計
	public Integer CSV_21H1_CELL_TH_SUIKEI_TOTAL;
	// 来院数
	public Integer CSV_21H1_CELL_TH_HEAD_COUNT;
	// 仮売上客単価
	public Integer CSV_21H1_CELL_TH_SUIKEI_TANKA;
	// 来院数Av
	public Integer CSV_21H1_CELL_TH_HEAD_COUNT_AVE;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 店舗来店集計表Dao
	 */
	public TenpoSuikeiDao tenpoSuikeiDao;
	public GoodsGroupDao goodsGroupDao;

	// /**
	// * 店舗売上来店総括表Dao
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;
	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 月別店舗売上推計取得
	 */
	public List<TenpoSuikeiDto> selectJisseki(final Hmma021H1Page page, final HansokuUserDto huDto, boolean allFlg)
			throws ParseException {

		// 集計月作成（1日）
		Timestamp firstDate = GrDate
				.dateToTimestamp(GrDate.strToDate3(page.year + "/" + page.month + "/1", "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(page.year, page.month - 1, 1);
		int last;
		if (this.isThisMonth(page.year, page.month)) {
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));// 昨日
		} else {
			last = cal.getActualMaximum(Calendar.DATE);// 月末
		}
		cal.set(page.year, page.month - 1, last);
		Timestamp lastDate = new Timestamp(cal.getTimeInMillis());
		Timestamp tmpLastDate = lastDate;

		// 集計月が当月の場合
		Timestamp currentDate = new Timestamp(System.currentTimeMillis());
		if (currentDate.getTime() < lastDate.getTime()) {
			tmpLastDate = currentDate;
		}

		// 売上テンポラリ作成
		this.tenpoSuikeiDao.createSalesTemp(huDto.getCompanyCd(), null, true, firstDate, lastDate);
		this.tenpoSuikeiDao.createSalesTempPkey();
		this.tenpoSuikeiDao.createIdxSalesTemp1();

		// 商品テンポラリ作成
		this.tenpoSuikeiDao.createGoodsOfPeriodTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createGoodsOfPeriodTempPkey();

		// 売上明細テンポラリ作成
		this.tenpoSuikeiDao.createSalesDetailsTemp(huDto.getCompanyCd());
		this.tenpoSuikeiDao.createSalesDetailsTempPkey();
		this.tenpoSuikeiDao.createIdxSalesDetailsTemp1();

		// 店舗テンポラリ作成
		if (allFlg) {
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), 0, 0, true,
					firstDate, tmpLastDate);
		} else {
			this.tenpoSuikeiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup),
					(page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1), true, firstDate, tmpLastDate);
		}
		this.tenpoSuikeiDao.createTenpoTempPkey();

		// 月別店舗売上推計表取得
		List<TenpoSuikeiDto> tsItems = this.tenpoSuikeiDao.selectTenpoSuikeiBase(huDto.getCompanyCd(),
				Integer.valueOf(page.schTenpoGroup), true);
		List<GoodsGroupForKeizDto> ggfkItems = this.tenpoSuikeiDao.selectTenpoSuikeiTemp(huDto.getCompanyCd(),
				Integer.valueOf(page.schTenpoGroup));

		// テンポラリテーブル削除
		this.tenpoSuikeiDao.deleteSalesTemp();
		this.tenpoSuikeiDao.deleteGoodsOfPeriodTemp();
		this.tenpoSuikeiDao.deleteSalesDetailsTemp();
		this.tenpoSuikeiDao.deleteTenpoTemp();

		// 期間内の総日数算出
		long dateTimeFrom = firstDate.getTime();
		long dateTimeTo = tmpLastDate.getTime();

		// long dayDiff = ( dateTimeTo - dateTimeFrom ) / (1000 * 60 * 60 * 24
		// );
		long dayDiff;

		for (TenpoSuikeiDto ts : tsItems) {
			// 商品グループ名, 商品グループID, グループ毎売上(推計)を初期化

			// 格納用データ
			List<GoodsGroupForKeizDto> tempGoodsGroupItems = new ArrayList<GoodsGroupForKeizDto>();

			// 初期化
			for (GoodsGroupDto gg : page.ggItems) {
				GoodsGroupForKeizDto tempGoodsGroup = new GoodsGroupForKeizDto();
				tempGoodsGroup.setGoodsGroupNo(gg.getGoodsGroup());
				tempGoodsGroup.setThOfficeCd(ts.getThOfficeCd());
				// 途中に物販を設定
				if (gg.getDspOrder().equals(-1)) {
					tempGoodsGroup.setSuikeiUriage(ts.getTenpanUriage());
				} else {
					tempGoodsGroup.setSuikeiUriage(0L);
				}
				// tempGoodsGroup.setGoodsGroupName(gg.getGoodsGroupCutName());
				tempGoodsGroupItems.add(tempGoodsGroup);
			}
			ts.setGroupSuikeiUriageItems(tempGoodsGroupItems);

			// 営業日数格納
			if (dateTimeFrom < ts.getThOfficeStartDate().getTime()) {
				dayDiff = dateTimeTo - ts.getThOfficeStartDate().getTime();
			} else {
				dayDiff = dateTimeTo - dateTimeFrom;
			}

			dayDiff /= 1000 * 60 * 60 * 24; // ms ⇒ DAY
			ts.setOperatingDays(dayDiff - ts.getHolidayCount() + 1);

			if (0 >= ts.getOperatingDays()) {
				ts.setOperatingDays(0L);
				ts.setThSuikeiTotalAve(0L);
				ts.setThHeadCountAve(0L);
			} else {
				// 売上推計平均
				ts.setThSuikeiTotalAve(ts.getThSuikeiTotal() / ts.getOperatingDays());
				// 来院数平均
				ts.setThHeadCountAve(ts.getThHeadCount() / ts.getOperatingDays());
			}

			// 売上実績計上日
			ts.setUriageStartDate(firstDate);
			ts.setUriageEndDate(lastDate);

			// 累計窓口金額
			ts.setCumulativeSalesProceeds(ts.getThSalTotal());
			// 窓口金額平均
			if (0 != ts.getOperatingDays()) {
				ts.setAverageSalesProceeds((long) Math
						.round(ts.getCumulativeSalesProceeds().floatValue() / ts.getOperatingDays().floatValue()));
			} else {
				ts.setAverageSalesProceeds(0L);
			}

			if (0 != ts.getThHeadCount()) {
				ts.setThSuikeiTanka(
						(long) Math.round(ts.getThSuikeiTotal().floatValue() / ts.getThHeadCount().floatValue()));
			} else {
				ts.setThSuikeiTanka(0L);
			}
		}

		//
		for (GoodsGroupForKeizDto ggfk : ggfkItems) {
			for (TenpoSuikeiDto ts : tsItems) {
				if (ggfk.getThOfficeCd().equals(ts.getThOfficeCd())) {
					for (GoodsGroupForKeizDto dto : ts.getGroupSuikeiUriageItems()) {
						if (null != dto.getThOfficeCd() && dto.getGoodsGroupNo().equals(ggfk.getGoodsGroupNo())) {
							dto.setSuikeiUriage(ggfk.getSuikeiUriage());
							dto.setGoodsGroupName(ggfk.getGoodsGroupName()); // デバッグ用
							break;
						}
					}
				}
			}
		}

		// 1店舗のみ選択の場合は、選択合計行を付加しない
		if (page.allDataCnt == 1) {
			return tsItems;
		}

		// 合計行の追加
		addSumally(tsItems);

		return tsItems;
	}

	/**
	 * 合計行の追加
	 *
	 * @param tsItems
	 */
	private void addSumally(List<TenpoSuikeiDto> tsItems) {

		// 合計行を最初に追加
		TenpoSuikeiDto tsSum = new TenpoSuikeiDto();
		// 初期値
		tsSum.setRankingNo(null);
		tsSum.setThTenpoGroupName("合計");
		tsSum.setThSuikeiTotal(0L);
		tsSum.setThHeadCount(0L);
		tsSum.setTenpanUriage(0L);
		tsSum.setTotalLineFlg(true);
		tsSum.setCumulativeSalesProceeds(0L);
		tsSum.setAverageSalesProceeds(0L);
		List<GoodsGroupForKeizDto> lstSumGroupItems = new ArrayList<GoodsGroupForKeizDto>();
		List<GoodsGroupForKeizDto> lstTsGroupItems = tsItems.get(0).getGroupSuikeiUriageItems();
		for (GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
			GoodsGroupForKeizDto dtoAddItem = new GoodsGroupForKeizDto();
			dtoAddItem.setGoodsGroupName(dtoItems.getGoodsGroupName());
			dtoAddItem.setSuikeiUriage(0L);
			lstSumGroupItems.add(dtoAddItem);
		}
		tsSum.setGroupSuikeiUriageItems(lstSumGroupItems);

		// 加算
		tsSum.setOperatingDays(0L);
		for (TenpoSuikeiDto ts : tsItems) {
			tsSum.setThSuikeiTotal(tsSum.getThSuikeiTotal() + ts.getThSuikeiTotal());
			tsSum.setThHeadCount(tsSum.getThHeadCount() + ts.getThHeadCount());
			// tsSum.setTenpanUriage(tsSum.getTenpanUriage() +
			// ts.getTenpanUriage());
			if (ts.getOperatingDays() > tsSum.getOperatingDays()) {
				tsSum.setOperatingDays(ts.getOperatingDays());
			}
			// tsSum.setCumulativeSalesProceeds(tsSum.getCumulativeSalesProceeds()
			// + ts.getThSalTotal());
			tsSum.setCumulativeSalesProceeds(tsSum.getCumulativeSalesProceeds() + ts.getCumulativeSalesProceeds());

			lstTsGroupItems = ts.getGroupSuikeiUriageItems();
			int pos = 0;
			for (GoodsGroupForKeizDto dtoItems : lstTsGroupItems) {
				GoodsGroupForKeizDto dtoSum = tsSum.getGroupSuikeiUriageItems().get(pos);
				dtoSum.setSuikeiUriage(dtoSum.getSuikeiUriage() + dtoItems.getSuikeiUriage());
				pos++;
			}
		}

		if (0 >= tsSum.getOperatingDays()) {
			tsSum.setOperatingDays(0L);
			tsSum.setThSuikeiTotalAve(0L);
			tsSum.setThHeadCountAve(0L);
		} else {
			// 売上推計平均
			tsSum.setThSuikeiTotalAve(tsSum.getThSuikeiTotal() / tsSum.getOperatingDays());
			// 来院数平均
			tsSum.setThHeadCountAve(tsSum.getThHeadCount() / tsSum.getOperatingDays());
			// 窓口金額平均
			tsSum.setAverageSalesProceeds(tsSum.getCumulativeSalesProceeds() / tsSum.getOperatingDays());
		}

		if (0 != tsSum.getThHeadCount()) {
			tsSum.setThSuikeiTanka(
					(long) Math.round(tsSum.getThSuikeiTotal().floatValue() / tsSum.getThHeadCount().floatValue()));
		} else {
			tsSum.setThSuikeiTanka(0L);
		}

		tsItems.add(0, tsSum);

	}

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer tenpoGroupNo) {
		return this.goodsGroupDao.selectRelatedTenpoGroup(companyCd, tenpoGroupNo);
	}

	/***
	 * 店舗件数取得
	 * 
	 * @author kakuta
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectTenpoCnt(final Hmma021H1Page page, final HansokuUserDto huDto) {

		return this.tenpoSuikeiDao.selectTenpoSuikeiCnt(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
	}

	/***
	 * CSVファイルから商品グループリスト取得
	 *
	 * @param filePath
	 * @return List<GoodsGroupDto>
	 */
	public List<GoodsGroupDto> getGoodsGroupByCsv(String filePath) {

		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			return new ArrayList<GoodsGroupDto>();
		}

		String[] csvline;
		if (csvLines.size() >= 3) {
			csvline = csvLines.get(2);
			this.csvColumnIndex(csvline);
		} else {
			return new ArrayList<GoodsGroupDto>();
		}

		// 項目が無い
		if (this.CSV_21H1_CELL_TH_HEAD_COUNT_AVE == null) {
			return new ArrayList<GoodsGroupDto>();
		}
		if (this.CSV_21H1_CELL_TH_HEAD_COUNT_AVE + 1 == csvline.length) {
			return new ArrayList<GoodsGroupDto>();
		}

		List<GoodsGroupDto> goodsGroupDtoList = new ArrayList<GoodsGroupDto>();
		GoodsGroupDto goodsGroupDto = null;
		// 「来院数Av」より後の項目名を返す
		for (int i = this.CSV_21H1_CELL_TH_HEAD_COUNT_AVE + 1; i < csvline.length; i++) {
			goodsGroupDto = new GoodsGroupDto();
			goodsGroupDto.setGoodsGroupName(csvline[i]);
			goodsGroupDtoList.add(goodsGroupDto);
		}

		return goodsGroupDtoList;

	}

	/**
	 *
	 * @param filePath
	 * @return
	 * @throws ParseException
	 * @throws IOException
	 */
	public List<TenpoSuikeiDto> readCSVFile(Integer companyCd, String filePath, List<GoodsGroupDto> goodsGroupDtoList,
			String schTenpoGroup, Integer year, Integer month) throws ParseException {

		// 集計月作成（1日）
		Timestamp firstDate = GrDate.dateToTimestamp(GrDate.strToDate3(year + "/" + month + "/1", "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(year, month - 1, 1);
		int last;
		if (this.isThisMonth(year, month)) {
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));// 昨日
		} else {
			last = cal.getActualMaximum(Calendar.DATE);// 月末
		}
		cal.set(year, month - 1, last);
		Timestamp lastDate = new Timestamp(cal.getTimeInMillis());
		List<TenpoSuikeiDto> tsItem = new ArrayList<TenpoSuikeiDto>();
		TenpoSuikeiDto ts = new TenpoSuikeiDto();

		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			return tsItem;
		}

		// 店舗グループに所属する店舗
		List<OfficeDto> officeDtoList = officeDao.selectByTenpoGroupNo(companyCd, Integer.valueOf(schTenpoGroup));

		int rowCnt = 0;
		for (String[] csvline : csvLines) {

			rowCnt++;
			// 最初の3行は読み飛ばす
			if (rowCnt <= 3) {
				// タイトルからカラムのインデックスを設定
				if (rowCnt == 3) {
					this.csvColumnIndex(csvline);
				}
				continue;
			}

			// 店舗名
			String thTenpoGroupName = csvline[CSV_21H1_CELL_TH_TENPO_GROUP_NAME];
			// 選択された店舗グループに所属しない店舗は除外
			boolean existsFlg = false;
			for (OfficeDto officeDto : officeDtoList) {
				if (thTenpoGroupName.equals(officeDto.getOfName())) {
					existsFlg = true;
					break;
				}
			}
			if (!existsFlg) {
				continue;
			}

			ts = new TenpoSuikeiDto();

			// 順位
			ts.setRankingNo(strToInteger(csvline[CSV_21H1_CELL_RANKINGNO]));
			// 院名
			ts.setThTenpoGroupName(thTenpoGroupName);
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectByTenpoGroupName(companyCd, thTenpoGroupName);
			if (tenpoGroupDto != null) {
				ts.setThTenpoGroupNo(tenpoGroupDto.getTenpoGroupNo());
			}

			// 営業日数
			ts.setOperatingDays(strToLong(csvline[CSV_21H1_CELL_OPERATING_DAYS]));
			// 窓口金額
			ts.setCumulativeSalesProceeds(strToLong(csvline[CSV_21H1_CELL_CUMULATIVE_SALES_PROCEEDS]));
			ts.setAverageSalesProceeds(strToLong(csvline[CSV_21H1_CELL_AVERAGE_SALES_PROCEEDS]));
			// 合計値
			ts.setThSuikeiTotal(strToLong(csvline[CSV_21H1_CELL_TH_SUIKEI_TOTAL]));
			ts.setThHeadCount(strToLong(csvline[CSV_21H1_CELL_TH_HEAD_COUNT]));
			ts.setThSuikeiTanka(strToLong(csvline[CSV_21H1_CELL_TH_SUIKEI_TANKA]));
			// 平均値
			ts.setThHeadCountAve(strToLong(csvline[CSV_21H1_CELL_TH_HEAD_COUNT_AVE]));

			// 商品グループ
			List<GoodsGroupForKeizDto> goodsGroupForKeizDtoList = new ArrayList<GoodsGroupForKeizDto>();
			GoodsGroupForKeizDto goodsGroupForKeizDto = null;
			int i = CSV_21H1_CELL_TH_HEAD_COUNT_AVE;
			for (int n = 0; n < goodsGroupDtoList.size(); n++) {
				goodsGroupForKeizDto = new GoodsGroupForKeizDto();
				i++;
				goodsGroupForKeizDto.setSuikeiUriage(strToLong(csvline[i]));
				goodsGroupForKeizDtoList.add(goodsGroupForKeizDto);
			}
			ts.setGroupSuikeiUriageItems(goodsGroupForKeizDtoList);

			ts.setUriageStartDate(firstDate);
			ts.setUriageEndDate(lastDate);

			tsItem.add(ts);
		}

		csvLines = null;

		// 合計行の追加
		if (officeDtoList.size() > 1) {
			addSumally(tsItem);
		}

		return tsItem;

	}

	/**
	 * CSVカラムインデックス
	 */
	private void csvColumnIndex(String[] csvline) {

		if (csvline == null) {
			return;
		}
		for (int i = 0; i < csvline.length; i++) {

			if (HmConst.CSV_21H1_CELL_TITLE_RANKINGNO.equals(csvline[i])) {
				this.CSV_21H1_CELL_RANKINGNO = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_TH_TENPO_GROUP_NAME.equals(csvline[i])) {
				this.CSV_21H1_CELL_TH_TENPO_GROUP_NAME = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_OPERATING_DAYS.equals(csvline[i])) {
				this.CSV_21H1_CELL_OPERATING_DAYS = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS.equals(csvline[i])) {
				this.CSV_21H1_CELL_CUMULATIVE_SALES_PROCEEDS = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_AVERAGE_SALES_PROCEEDS.equals(csvline[i])) {
				this.CSV_21H1_CELL_AVERAGE_SALES_PROCEEDS = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TOTAL.equals(csvline[i])) {
				this.CSV_21H1_CELL_TH_SUIKEI_TOTAL = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT.equals(csvline[i])) {
				this.CSV_21H1_CELL_TH_HEAD_COUNT = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_TH_SUIKEI_TANKA.equals(csvline[i])) {
				this.CSV_21H1_CELL_TH_SUIKEI_TANKA = i;
			} else if (HmConst.CSV_21H1_CELL_TITLE_TH_HEAD_COUNT_AVE.equals(csvline[i])) {
				this.CSV_21H1_CELL_TH_HEAD_COUNT_AVE = i;
			}
		}
	}

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Long strToLong(String str) {
	//
	// if (GrStr.isBlank(str)) {
	// return 0l;
	// } else {
	// return new Long(str);
	// }
	// }

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Integer strToInteger(String str) {
	//
	// if (GrStr.isBlank(str)) {
	// return 0;
	// } else {
	// return new Integer(str);
	// }
	// }

}
