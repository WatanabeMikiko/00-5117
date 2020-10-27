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
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RepHmma021g0SummaryGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 月別売上実績集計表 ロジック
 * 
 * @author m.nishiki
 *
 */
public class Hmma021G1Logic extends Hmma021Logic {

	/**
	 * CSVカラムインデックス
	 */
	// 順位
	public Integer CSV_CELL_RANKINGNO;
	// 店舗名
	public Integer CSV_CELL_TH_TENPO_GROUP_NAME;
	// 柔整保険(新患)
	public Integer CSV_CELL_JUSEI_SINKAN_KYAKUSU;
	// 柔整保険(再診)
	public Integer CSV_CELL_JUSEI_SAISIN_KYAKUSU;
	// 柔整保険(再来)
	public Integer CSV_CELL_JUSEI_SAIRAI_KYAKUSU;
	// 柔整保険(合計)
	public Integer CSV_CELL_JUSEI_GOUKEI_KYAKUSU;
	// 鍼灸院内(新患)
	public Integer CSV_CELL_SINKYU_INNAI_SINKAN_KYAKUSU;
	// 鍼灸院内(再診)
	public Integer CSV_CELL_SINKYU_INNAI_SAISIN_KYAKUSU;
	// 鍼灸院内(再来)
	public Integer CSV_CELL_SINKYU_INNAI_SAIRAI_KYAKUSU;
	// 鍼灸院内(合計)
	public Integer CSV_CELL_SINKYU_INNAI_GOUKEI_KYAKUSU;
	// 鍼灸訪問(新患)
	public Integer CSV_CELL_SINKYU_HOUMON_SINKAN_KYAKUSU;
	// 鍼灸訪問(再診)
	public Integer CSV_CELL_SINKYU_HOUMON_SAISIN_KYAKUSU;
	// 鍼灸訪問(再来)
	public Integer CSV_CELL_SINKYU_HOUMON_SAIRAI_KYAKUSU;
	// 鍼灸訪問(合計)
	public Integer CSV_CELL_SINKYU_HOUMON_GOUKEI_KYAKUSU;
	// 交通事故(新患)
	public Integer CSV_CELL_JIKO_SINKAN_KYAKUSU;
	// 交通事故(再診)
	public Integer CSV_CELL_JIKO_SAISIN_KYAKUSU;
	// 交通事故(再来)
	public Integer CSV_CELL_JIKO_SAIRAI_KYAKUSU;
	// 交通事故(中止)
	public Integer CSV_CELL_JIKO_CHUUSI_KYAKUSU;
	// 交通事故(合計)
	public Integer CSV_CELL_JIKO_GOUKEI_KYAKUSU;
	// 総来店数
	public Integer CSV_CELL_TH_HEAD_COUNT;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 店舗来店集計表Dao
	 */
	public TenpoRaitenDao tenpoRaitenDao;

	// /**
	// * 店舗売上来店総括表Dao
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗来店集計表Dao
	 */
	public RepHmma021g0SummaryGroupDao summaryGroupDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 月別店舗来店実績取得
	 */
	public List<TenpoRaitenDto> selectJisseki(final Hmma021G1Page page, final HansokuUserDto huDto, boolean allFlg)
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

		// 月別売上実績取得
		List<TenpoRaitenDto> tjItems = null;
		// ケイズ版
		if (page.isCustomizeKeiz()) {
//			int cnt = 0;
			if (allFlg) {
				tjItems = this.tenpoRaitenDao.selectTenpoRaiten(huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup), null, true, firstDate, lastDate, 0, 0);
			} else {
				tjItems = this.tenpoRaitenDao.selectTenpoRaiten(huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup), null, true, firstDate, lastDate, (page.dispCntFrom - 1),
						(page.dispCntTo - page.dispCntFrom + 1));
//				cnt = (page.dispCntFrom - 1);
			}

			// 助成・生保・労災グループリスト取得 (商品グループIDと商品グループ名のみ)
			List<GoodsGroupDto> goodsGroupList = selectTenpoGroupInSubsidyEtc(huDto);

			for (TenpoRaitenDto dto : tjItems) {
				// 順位
				// dto.setRankingNo(cnt+1);

				// 柔整保険 合計
				dto.setJuseiGoukeiKyakusu(
						dto.getJuseiSinkanKyakusu() + dto.getJuseiSaisinKyakusu() + dto.getJuseiSairaiKyakusu());

				// 鍼灸院内 合計
				dto.setSinkyuInnaiGoukeiKyakusu(dto.getSinkyuInnaiSinkanKyakusu() + dto.getSinkyuInnaiSaisinKyakusu()
						+ dto.getSinkyuInnaiSairaiKyakusu());

				// 鍼灸訪問 合計
				dto.setSinkyuHoumonGoukeiKyakusu(dto.getSinkyuHoumonSinkanKyakusu() + dto.getSinkyuHoumonSaisinKyakusu()
						+ dto.getSinkyuHoumonSairaiKyakusu());

				// 交通事故 合計
				dto.setJikoGoukeiKyakusu(
						dto.getJikoSinkanKyakusu() + dto.getJikoSaisinKyakusu() + dto.getJikoSairaiKyakusu());

				// 助成・生保・労災
				List<GoodsGroupForKeizDto> headCntList = new ArrayList<GoodsGroupForKeizDto>();
				List<GoodsGroupForKeizDto> tmpDtoList = new ArrayList<GoodsGroupForKeizDto>();

				for (int i = 0; i < goodsGroupList.size(); i++) {
					GoodsGroupForKeizDto tmp = new GoodsGroupForKeizDto();
					tmp.setHeadCount((long) 0);
					headCntList.add(tmp);
				}

				tmpDtoList = this.tenpoRaitenDao.selectTenpoRaitenSubsidyEtcCnt(huDto.getCompanyCd(),
						dto.getThOfficeCd(), null, true, firstDate, lastDate);

				int icnt = 0;
				for (GoodsGroupDto gg : goodsGroupList) {
					for (GoodsGroupForKeizDto td : tmpDtoList) {
						if (gg.getGoodsGroup().equals(td.getGoodsGroupNo())) {
							GoodsGroupForKeizDto tmpd = new GoodsGroupForKeizDto();
							tmpd.setHeadCount(td.getHeadCount());
							headCntList.set(icnt, tmpd);
						}
					}
					icnt++;
				}
				dto.setSubsidyEtcItems(headCntList);

				dto.setUriageStartDate(firstDate);
				dto.setUriageEndDate(lastDate);
//				cnt++;
			}
		} else {
			if (allFlg) {
				tjItems = this.tenpoRaitenDao.selectTenpoRaitenForJyusei(huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup), null, true, firstDate, lastDate, 0, 0);
			} else {
				tjItems = this.tenpoRaitenDao.selectTenpoRaitenForJyusei(huDto.getCompanyCd(),
						Integer.valueOf(page.schTenpoGroup), null, true, firstDate, lastDate, (page.dispCntFrom - 1),
						(page.dispCntTo - page.dispCntFrom + 1));
			}

			for (TenpoRaitenDto dto : tjItems) {

				Integer groupCdBk = 0;
				Long sumHeadCnt = 0L;

				List<GoodsGroupForKeizDto> headCntList = new ArrayList<GoodsGroupForKeizDto>();

				for (RepHmma021g0SummaryGroupDto subGroup : (List<RepHmma021g0SummaryGroupDto>) page.groupHeaderDetailItems) {

					if (!groupCdBk.equals(subGroup.getGroupCd())) {
						sumHeadCnt = 0L;
						groupCdBk = subGroup.getGroupCd();
					}

					if (!GrStr.nullChanged(subGroup.getMedicalDetailKbn(), "0").equals("99")) {
						// 合計列じゃない場合は、来店人数を取得する
						GoodsGroupForKeizDto subItems = this.tenpoRaitenDao.selectTenpoRaitenSubItems(
								huDto.getCompanyCd(), dto.getThOfficeCd(), null, true, firstDate, lastDate,
								subGroup.getGroupCd(), subGroup.getMedicalDetailKbn(), subGroup.getGoodsGroup());

						if (subItems == null) {
							subItems = new GoodsGroupForKeizDto();
							subItems.setHeadCount(0L);
						}

						sumHeadCnt += subItems.getHeadCount();

						headCntList.add(subItems);
					} else {
						GoodsGroupForKeizDto subItems = new GoodsGroupForKeizDto();

						subItems.setHeadCount(sumHeadCnt);

						headCntList.add(subItems);
					}

				}

				dto.setSubsidyEtcItems(headCntList);

				dto.setUriageStartDate(firstDate);
				dto.setUriageEndDate(lastDate);
			}
		}

		return tjItems;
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
	public int selectJissekiCnt(Hmma021G1Page page, HansokuUserDto huDto) {

		return this.tenpoRaitenDao.selectTenpoRaitenCnt(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
	}

	/***
	 * 助成・生保・労災商品グループリスト取得
	 * 
	 * @author m.nishiki
	 *
	 * @param huDto
	 * @return List<GoodsGroupDto>
	 */
	public List<GoodsGroupDto> selectTenpoGroupInSubsidyEtc(HansokuUserDto huDto) {
		// 助成・生保・労災グループリスト取得 (商品グループIDと商品グループ名のみ)
		return this.tenpoRaitenDao.selectTenpoGroupInSubsidyEtc(huDto.getCompanyCd());
	}

	/***
	 * CSVファイルから助成・生保・労災商品グループリスト取得
	 *
	 * @param filePath
	 * @return List<GoodsGroupDto>
	 */
	public List<GoodsGroupDto> getTenpoGroupInSubsidyEtcByCsv(String filePath) {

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
		if (this.CSV_CELL_JIKO_GOUKEI_KYAKUSU == null || this.CSV_CELL_TH_HEAD_COUNT == null) {
			return new ArrayList<GoodsGroupDto>();
		}
		if (this.CSV_CELL_JIKO_GOUKEI_KYAKUSU + 1 == this.CSV_CELL_TH_HEAD_COUNT) {
			return new ArrayList<GoodsGroupDto>();
		}

		List<GoodsGroupDto> goodsGroupDtoList = new ArrayList<GoodsGroupDto>();
		GoodsGroupDto goodsGroupDto = null;
		// 「交通事故(合計)」から「総来店数」の間にある項目名を返す
		for (int i = this.CSV_CELL_JIKO_GOUKEI_KYAKUSU + 1; i < this.CSV_CELL_TH_HEAD_COUNT; i++) {
			goodsGroupDto = new GoodsGroupDto();
			goodsGroupDto.setGoodsGroupName(csvline[i]);
			goodsGroupDtoList.add(goodsGroupDto);
		}

		return goodsGroupDtoList;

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
	public int selectJissekiCnt(final Hmma021G0Page page, final HansokuUserDto huDto) {

		return this.tenpoRaitenDao.selectTenpoRaitenCnt(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
	}

	/***
	 * 集計グループ名取得
	 * 
	 * @author h.takahashi
	 *
	 * @param companyCd
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeader(Integer companyCd) {

		return this.summaryGroupDao.selectGroupHeaderByCompanyCd(companyCd);
	}

	/***
	 * 集計グループ詳細名取得
	 * 
	 * @author h.takahashi
	 *
	 * @param companyCd
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeaderDetail(Integer companyCd) {

		return this.summaryGroupDao.selectGroupHeaderDetailByCompanyCd(companyCd);
	}

	/**
	 *
	 * @param filePath
	 * @return
	 * @throws ParseException
	 * @throws IOException
	 */
	public List<TenpoRaitenDto> readCSVFile(Integer companyCd, String filePath, List<GoodsGroupDto> goodsGroupDtoList,
			String schTenpoGroup, Integer year, Integer month, boolean isCustomizeKeiz,
			List<RepHmma021g0SummaryGroupDto> groupHeaderDetailItems) throws ParseException {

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
		List<TenpoRaitenDto> tjItem = new ArrayList<TenpoRaitenDto>();
		TenpoRaitenDto tj = new TenpoRaitenDto();

		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			return tjItem;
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
			String thTenpoGroupName = csvline[CSV_CELL_TH_TENPO_GROUP_NAME];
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

			tj = new TenpoRaitenDto();

			// 順位
			tj.setRankingNo(strToInteger(csvline[CSV_CELL_RANKINGNO]));
			// 店舗名
			tj.setThTenpoGroupName(thTenpoGroupName);
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectByTenpoGroupName(companyCd, thTenpoGroupName);
			if (tenpoGroupDto != null) {
				tj.setThTenpoGroupNo(tenpoGroupDto.getTenpoGroupNo());
			}

			if (isCustomizeKeiz) {

				if (CSV_CELL_JUSEI_SINKAN_KYAKUSU != null) {

					// 柔整保険
					// 初診
					tj.setJuseiSinkanKyakusu(strToLong(csvline[CSV_CELL_JUSEI_SINKAN_KYAKUSU]));
					// 再診
					tj.setJuseiSaisinKyakusu(strToLong(csvline[CSV_CELL_JUSEI_SAISIN_KYAKUSU]));
					// 再来
					tj.setJuseiSairaiKyakusu(strToLong(csvline[CSV_CELL_JUSEI_SAIRAI_KYAKUSU]));
					// 合計
					tj.setJuseiGoukeiKyakusu(strToLong(csvline[CSV_CELL_JUSEI_GOUKEI_KYAKUSU]));

					// 鍼灸院内
					// 初診
					tj.setSinkyuInnaiSinkanKyakusu(strToLong(csvline[CSV_CELL_SINKYU_INNAI_SINKAN_KYAKUSU]));
					// 再診
					tj.setSinkyuInnaiSaisinKyakusu(strToLong(csvline[CSV_CELL_SINKYU_INNAI_SAISIN_KYAKUSU]));
					// 再来
					tj.setSinkyuInnaiSairaiKyakusu(strToLong(csvline[CSV_CELL_SINKYU_INNAI_SAIRAI_KYAKUSU]));
					// 合計
					tj.setSinkyuInnaiGoukeiKyakusu(strToLong(csvline[CSV_CELL_SINKYU_INNAI_GOUKEI_KYAKUSU]));

					// 鍼灸訪問
					// 初診
					tj.setSinkyuHoumonSinkanKyakusu(strToLong(csvline[CSV_CELL_SINKYU_HOUMON_SINKAN_KYAKUSU]));
					// 再診
					tj.setSinkyuHoumonSaisinKyakusu(strToLong(csvline[CSV_CELL_SINKYU_HOUMON_SAISIN_KYAKUSU]));
					// 再来
					tj.setSinkyuHoumonSairaiKyakusu(strToLong(csvline[CSV_CELL_SINKYU_HOUMON_SAIRAI_KYAKUSU]));
					// 合計
					tj.setSinkyuHoumonGoukeiKyakusu(strToLong(csvline[CSV_CELL_SINKYU_HOUMON_GOUKEI_KYAKUSU]));

					// 交通事故
					// 初診
					tj.setJikoSinkanKyakusu(strToLong(csvline[CSV_CELL_JIKO_SINKAN_KYAKUSU]));
					// 再診
					tj.setJikoSaisinKyakusu(strToLong(csvline[CSV_CELL_JIKO_SAISIN_KYAKUSU]));
					// 再来
					tj.setJikoSairaiKyakusu(strToLong(csvline[CSV_CELL_JIKO_SAIRAI_KYAKUSU]));
					// 中止
					tj.setJikoChuusiKyakusu(strToLong(csvline[CSV_CELL_JIKO_CHUUSI_KYAKUSU]));
					// 合計
					tj.setJikoGoukeiKyakusu(strToLong(csvline[CSV_CELL_JIKO_GOUKEI_KYAKUSU]));

					// 助成・生保・労災
					List<GoodsGroupForKeizDto> goodsGroupForKeizDtoList = new ArrayList<GoodsGroupForKeizDto>();
					GoodsGroupForKeizDto goodsGroupForKeizDto = null;
					int i = CSV_CELL_JIKO_GOUKEI_KYAKUSU;
					for (int n = 0; n < goodsGroupDtoList.size(); n++) {
						goodsGroupForKeizDto = new GoodsGroupForKeizDto();
						i++;
						goodsGroupForKeizDto.setHeadCount(strToLong(csvline[i]));
						goodsGroupForKeizDtoList.add(goodsGroupForKeizDto);
					}
					tj.setSubsidyEtcItems(goodsGroupForKeizDtoList);
				}
			} else {

				List<GoodsGroupForKeizDto> goodsGroupForKeizDtoList = new ArrayList<GoodsGroupForKeizDto>();
				GoodsGroupForKeizDto goodsGroupForKeizDto = null;
				int i = CSV_CELL_TH_TENPO_GROUP_NAME;
				for (int n = 0; n < groupHeaderDetailItems.size(); n++) {
					goodsGroupForKeizDto = new GoodsGroupForKeizDto();
					i++;
					goodsGroupForKeizDto.setHeadCount(strToLong(csvline[i]));
					goodsGroupForKeizDtoList.add(goodsGroupForKeizDto);
				}
				tj.setSubsidyEtcItems(goodsGroupForKeizDtoList);
			}

			// 総来院数
			tj.setThHeadCount(strToLong(csvline[CSV_CELL_TH_HEAD_COUNT]));

			tj.setUriageStartDate(firstDate);
			tj.setUriageEndDate(lastDate);

			tjItem.add(tj);
		}

		csvLines = null;

		return tjItem;

	}

	/**
	 * CSVカラムインデックス
	 */
	private void csvColumnIndex(String[] csvline) {

		if (csvline == null) {
			return;
		}
		for (int i = 0; i < csvline.length; i++) {

			if (HmConst.CSV_CELL_TITLE_RANKINGNO.equals(csvline[i])) {
				this.CSV_CELL_RANKINGNO = i;
			} else if (HmConst.CSV_CELL_TITLE_TH_TENPO_GROUP_NAME.equals(csvline[i])) {
				this.CSV_CELL_TH_TENPO_GROUP_NAME = i;
			} else if (HmConst.CSV_CELL_TITLE_JUSEI_SINKAN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JUSEI_SINKAN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JUSEI_SAISIN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JUSEI_SAISIN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JUSEI_SAIRAI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JUSEI_SAIRAI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JUSEI_GOUKEI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JUSEI_GOUKEI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SINKAN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_INNAI_SINKAN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAISIN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_INNAI_SAISIN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_INNAI_SAIRAI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_INNAI_SAIRAI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_INNAI_GOUKEI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_INNAI_GOUKEI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SINKAN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_HOUMON_SINKAN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAISIN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_HOUMON_SAISIN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_SAIRAI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_HOUMON_SAIRAI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_SINKYU_HOUMON_GOUKEI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_SINKYU_HOUMON_GOUKEI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JIKO_SINKAN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JIKO_SINKAN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JIKO_SAISIN_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JIKO_SAISIN_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JIKO_SAIRAI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JIKO_SAIRAI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JIKO_CHUUSI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JIKO_CHUUSI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_JIKO_GOUKEI_KYAKUSU.equals(csvline[i])) {
				this.CSV_CELL_JIKO_GOUKEI_KYAKUSU = i;
			} else if (HmConst.CSV_CELL_TITLE_TH_HEAD_COUNT.equals(csvline[i])) {
				this.CSV_CELL_TH_HEAD_COUNT = i;
			}
		}
	}

//	/**
//	 *
//	 * @param str
//	 * @return
//	 */
//	private Long strToLong(String str) {
//
//		if (GrStr.isBlank(str)) {
//			return 0l;
//		} else {
//			return new Long(str);
//		}
//	}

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

	/***
	 * DTOのリストから集計グループ名取得
	 *
	 * @param repHmma021g0SummaryGroupDtoList
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> getGroupHeaderByCsv(
			List<RepHmma021g0SummaryGroupDto> repHmma021g0SummaryGroupDtoList) {

		List<RepHmma021g0SummaryGroupDto> dtoList = new ArrayList<RepHmma021g0SummaryGroupDto>();

		if (repHmma021g0SummaryGroupDtoList == null || repHmma021g0SummaryGroupDtoList.size() == 0) {
			return dtoList;
		}

		String preGroupName = repHmma021g0SummaryGroupDtoList.get(0).getGroupName();
		int colSpan = 0;
		RepHmma021g0SummaryGroupDto dto = null;
		for (RepHmma021g0SummaryGroupDto repHmma021g0SummaryGroupDto : repHmma021g0SummaryGroupDtoList) {

			if (!preGroupName.equals(repHmma021g0SummaryGroupDto.getGroupName())) {

				dto = new RepHmma021g0SummaryGroupDto();
				dto.setGroupName(preGroupName);
				dto.setColSpan(colSpan);
				dtoList.add(dto);
				colSpan = 1;
			} else {
				colSpan++;
			}

			preGroupName = repHmma021g0SummaryGroupDto.getGroupName();
		}

		dto = new RepHmma021g0SummaryGroupDto();
		dto.setGroupName(preGroupName);
		dto.setColSpan(colSpan);
		dtoList.add(dto);

		return dtoList;
	}

	/***
	 * CSVファイルから集計グループ詳細名取得
	 *
	 * @param filePath
	 * @return
	 */
	public List<RepHmma021g0SummaryGroupDto> getGroupHeaderDetailByCsv(String filePath) {

		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			return new ArrayList<RepHmma021g0SummaryGroupDto>();
		}

		String[] csvline;
		if (csvLines.size() >= 3) {
			csvline = csvLines.get(2);
			this.csvColumnIndex(csvline);
		} else {
			return new ArrayList<RepHmma021g0SummaryGroupDto>();
		}

		// 項目が無い
		if (this.CSV_CELL_TH_TENPO_GROUP_NAME == null) {
			return new ArrayList<RepHmma021g0SummaryGroupDto>();
		}
		if (this.CSV_CELL_TH_TENPO_GROUP_NAME + 1 == csvline.length) {
			return new ArrayList<RepHmma021g0SummaryGroupDto>();
		}

		List<RepHmma021g0SummaryGroupDto> repHmma021g0SummaryGroupDtoList = new ArrayList<RepHmma021g0SummaryGroupDto>();
		RepHmma021g0SummaryGroupDto repHmma021g0SummaryGroupDto = null;
		// 「店舗名」より後の項目名を返す
		for (int i = this.CSV_CELL_TH_TENPO_GROUP_NAME + 1; i < csvline.length; i++) {
			if (csvline[i].indexOf("(") != -1 && csvline[i].indexOf(")") != -1) {
				repHmma021g0SummaryGroupDto = new RepHmma021g0SummaryGroupDto();
				repHmma021g0SummaryGroupDto.setGroupName(csvline[i].substring(0, csvline[i].indexOf("(")));
				repHmma021g0SummaryGroupDto
						.setDetailKbnName(csvline[i].substring(csvline[i].indexOf("(") + 1, csvline[i].indexOf(")")));
				repHmma021g0SummaryGroupDtoList.add(repHmma021g0SummaryGroupDto);
			}
		}

		return repHmma021g0SummaryGroupDtoList;
	}

}
