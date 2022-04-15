/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 月別売上実績集計表 ロジック
 *
 * @author t.yasojima
 *
 */
public class Hmma021A1Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	private static Logger clog = Logger.getLogger(Hmma021A1Logic.class);

	/**
	 * 店舗売上実績Dao
	 */
	public TenpoJissekiDao tenpoJissekiDao;

	/**
	 * 店舗実績集計表グループDao
	 */
	public TenpoJissekiGroupDao tenpoJissekiGroupDao;

	/**
	 * 日付時刻フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 月別売上実績取得
	 */
	public List<TenpoJissekiDto> selectJisseki(final Hmma021A1Page page, final HansokuUserDto huDto, boolean allFlg,
			boolean isZeinuki, List<GoodsSectionDto> gsItems, boolean dispTicketUsed) throws ParseException {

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

		//page.realTimeSummaryFlg = this.isRealTimeSummary(huDto.getCompanyCd(), GrDate.timestampToStr(firstDate, "yyyyMMdd"));

		List<TenpoJissekiDto> tjItems;
		List<TenpoJissekiGroupDto> lstJissekiGroupDto;

		/*
		if (page.realTimeSummaryFlg) {

			// 売上テンポラリ作成
			this.tenpoJissekiDao.createSalesTemp(huDto.getCompanyCd(), null, true, firstDate, lastDate);
			this.tenpoJissekiDao.createSalesTempPkey();
			this.tenpoJissekiDao.createIdxSalesTemp1();

			// 商品テンポラリ作成
			this.tenpoJissekiDao.createGoodsOfPeriodTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createGoodsOfPeriodTempPkey();

			// 売上明細テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createSalesDetailsTempPkey();
			this.tenpoJissekiDao.createIdxSalesDetailsTemp1();

			// スタッフ予約テンポラリ作成
			this.tenpoJissekiDao.createReservationStaffTemp();
			this.tenpoJissekiDao.createReservationStaffTempPkey();
			this.tenpoJissekiDao.createIdxReservationStaffTemp1();

			// スタッフ売上テンポラリ作成（スタッフ売上予約テンポラリ作成でインデックスを使ってくれなくなるので主キー作成を下にずらしてます）
			this.tenpoJissekiDao.createSalesStaffTemp(huDto.getCompanyCd());
			this.tenpoJissekiDao.createIdxSalesStaffTemp1();

			// スタッフ売上予約テンポラリ作成
			this.tenpoJissekiDao.createSalesStaffReservationTemp();
			this.tenpoJissekiDao.createSalesStaffReservationTempPkey();
			this.tenpoJissekiDao.createIdxSalesStaffReservationTemp1();

			// スタッフ売上テンポラリ主キー作成
			this.tenpoJissekiDao.createSalesStaffTempPkey();

			// 売上明細-スタッフ売上予約結合テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsSalesStaffReservationTemp();
			this.tenpoJissekiDao.createSalesDetailsSalesStaffReservationTempPkey();

			// 売上明細-スタッフ予約結合テンポラリ作成
			this.tenpoJissekiDao.createSalesDetailsReservationStaffTemp();
			this.tenpoJissekiDao.createSalesDetailsReservationStaffTempPkey();

			// 店舗テンポラリ作成
			if (allFlg) {
				this.tenpoJissekiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup), 0, 0);
			} else {
				this.tenpoJissekiDao.createTenpoTemp(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup),
						(page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));
			}
			this.tenpoJissekiDao.createTenpoTempPkey();

			// 月別売上実績取得
			tjItems = this.tenpoJissekiDao.selectTenpoJisseki();

			// テンポラリテーブル削除
			this.tenpoJissekiDao.deleteSalesTemp();
			this.tenpoJissekiDao.deleteGoodsOfPeriodTemp();
			this.tenpoJissekiDao.deleteSalesDetailsTemp();
			this.tenpoJissekiDao.deleteReservationStaffTemp();
			this.tenpoJissekiDao.deleteSalesStaffTemp();
			this.tenpoJissekiDao.deleteSalesStaffReservationTemp();
			this.tenpoJissekiDao.deleteSalesDetailsSalesStaffReservationTemp();
			this.tenpoJissekiDao.deleteSalesDetailsReservationStaffTemp();
			this.tenpoJissekiDao.deleteTenpoTemp();

			// 部門ごとの売上を取得する
			lstJissekiGroupDto = tenpoJissekiGroupDao.selectSectionJisseki(huDto.getCompanyCd(),
					Integer.valueOf(page.schTenpoGroup), GrDate.timestampToStr(firstDate, "yyyyMMdd"),
					GrDate.timestampToStr(lastDate, "yyyyMMdd"), isZeinuki);
		} else {
*/
			// 売上集計作成
			// this.createSalesDailySummary(huDto.getCompanyCd(), null,
			// GrDate.timestampToStr(firstDate, "yyyyMMdd"),
			// GrDate.timestampToStr(lastDate, "yyyyMMdd"),
			// huDto.getHaUserId());

			// 月別売上実績取得
			tjItems = this.tenpoJissekiDao.selectTenpoJisseki2(huDto.getCompanyCd(),
					Integer.valueOf(page.schTenpoGroup), GrDate.timestampToStr(firstDate, "yyyyMMdd"),
					GrDate.timestampToStr(lastDate, "yyyyMMdd"), isZeinuki, dispTicketUsed);

			// 部門ごとの売上を取得する
			lstJissekiGroupDto = tenpoJissekiGroupDao.selectSectionJissekiSummary(huDto.getCompanyCd(),
					Integer.valueOf(page.schTenpoGroup), GrDate.timestampToStr(firstDate, "yyyyMMdd"),
					GrDate.timestampToStr(lastDate, "yyyyMMdd"), isZeinuki);

//		}

		for (TenpoJissekiDto dto : tjItems) {

			// 部門毎の売上を設定する
			// 値を初期化
			List<Integer> lstSectionSales = new ArrayList<Integer>();
			for (int i = 0; i < gsItems.size(); i++)
				lstSectionSales.add(0);

			int index = 0;
			for (GoodsSectionDto dtoSec : gsItems) {

				for (TenpoJissekiGroupDto dtoJissekiGrp : lstJissekiGroupDto) {
					if (dto.getThOfficeCd().equals(dtoJissekiGrp.getOfficeCd())
							&& dtoSec.getSectionCd().equals(dtoJissekiGrp.getSectionCd())) {
						lstSectionSales.set(index, dtoJissekiGrp.getSellGroupSales());
						break;
					}
				}
				index++;
			}

			dto.setGoodsSectionSalesItems(lstSectionSales);

			// 技術単価
			if (dto.getGijutsuUriage() > 0 && dto.getGijutsuKyakusu() > 0) {
				dto.setGijutsuTanka(new BigDecimal(dto.getGijutsuUriage() / dto.getGijutsuKyakusu()));
			} else {
				dto.setGijutsuTanka(BigDecimal.ZERO);
			}
			// 店販単価
			if (dto.getTenpanUriage() > 0 && dto.getTenpanKyakusu() > 0) {
				dto.setTenpanTanka(new BigDecimal(dto.getTenpanUriage() / dto.getTenpanKyakusu()));
			} else {
				dto.setTenpanTanka(BigDecimal.ZERO);
			}
			// 全体単価
			if (dto.getThSalTotal() > 0 && dto.getThHeadCount() > 0) {
				dto.setThSalTotalPerHeadCnt(new BigDecimal(dto.getThSalTotal() / dto.getThHeadCount()));
			} else {

				dto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			dto.setUriageStartDate(firstDate);
			dto.setUriageEndDate(lastDate);

			// 技術売上(チケット抜き）
			dto.setGijutsuTicketnukiUriage(dto.getGijutsuUriage() - dto.getTicketUriage());

			// 技術客数(チケット抜き）
			dto.setGijutsuTicketnukiKyakusu(dto.getGijutsuKyakusu() - dto.getTicketKyakusu());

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
	public int selectJissekiCnt(Hmma021A1Page page, HansokuUserDto huDto) {

		return this.tenpoJissekiDao.selectTenpoJissekiCnt(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
	}

	/**
	 * CSVファイル読み込み
	 *
	 * @param companyCd
	 * @param filePath
	 * @param gsItems
	 * @return
	 */
	public List<TenpoJissekiDto> readCSVData(Integer companyCd, String filePath, List<GoodsSectionDto> gsItems) {
		List<TenpoJissekiDto> tjItems = new ArrayList<TenpoJissekiDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			if (!new File(filePath).exists()) {
				return null;
			}
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return tjItems;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の3行は読み飛ばす
			if (rowCnt <= 3) {
				continue;
			}

			TenpoJissekiDto dto = new TenpoJissekiDto();
			int colIdx = 0;

			dto.setRankingNo(strToInteger(csvline[colIdx++])); // 順位
			dto.setThTenpoGroupName(csvline[colIdx++]); // 店舗名
			dto.setThSalTotal(strToLong(csvline[colIdx++])); // 総売上
			dto.setThHeadCount(strToLong(csvline[colIdx++])); // 総客数
			dto.setGijutsuUriage(strToLong(csvline[colIdx++])); // 技術売上(チケット込み)
			dto.setGijutsuKyakusu(strToLong(csvline[colIdx++])); // 技術客数(チケット込み)
			dto.setTenpanUriage(strToLong(csvline[colIdx++])); // 店販売上(社販込み)
			dto.setTenpanKyakusu(strToLong(csvline[colIdx++])); // 店販客数(社販込み)
			dto.setShimeiGijutsuUriage(strToLong(csvline[colIdx++])); // 指名技術売上
			dto.setShimeiGijutsuKyakusu(strToLong(csvline[colIdx++])); // 指名技術客数
			dto.setFreeGijutsuUriage(strToLong(csvline[colIdx++])); // フリー技術売上
			dto.setFreeGijutsuKyakusu(strToLong(csvline[colIdx++])); // フリー技術客数
			dto.setTicketUriage(strToLong(csvline[colIdx++])); // チケット売上
			dto.setTicketKyakusu(strToLong(csvline[colIdx++])); // チケット客数

			dto.setGijutsuTicketnukiUriage(strToLong(csvline[colIdx++])); // 技術売上(チケット抜き)
			dto.setGijutsuTicketnukiKyakusu(strToLong(csvline[colIdx++])); // 技術客数(チケット抜き)

			dto.setTenpanSyahannukiUriage(strToLong(csvline[colIdx++])); // 店販売上(社販抜き)
			dto.setTenpanSyahannukiKyakusu(strToLong(csvline[colIdx++])); // 店販客数(社販抜き)
			dto.setSyahanUriage(strToLong(csvline[colIdx++])); // 社販売上
			dto.setSyahanKonyusyasu(strToLong(csvline[colIdx++])); // 社販購入者数
			dto.setShimeiryoukinUriage(strToLong(csvline[colIdx++])); // 指名料金売上
			dto.setNyukaikinUriage(strToLong(csvline[colIdx++])); // 入会金売上
			dto.setCancellationFee(strToLong(csvline[colIdx++])); // 解約料売上

			dto.setSalPostage(strToLong(csvline[colIdx++])); // 送料
			dto.setSalSettlementFee(strToLong(csvline[colIdx++])); // 手数料

			dto.setAgainCount(strToLong(csvline[colIdx++])); // アゲイン数
			dto.setCancelCount(strToLong(csvline[colIdx++])); // キャンセル数

			dto.setTicketUsed(strToLong(csvline[colIdx++])); // チケット利用

			// 部門別売上
			if (gsItems != null) {
				List<Integer> goodsSectionSalesItems = new ArrayList<Integer>();
				for (int i = 0; i < gsItems.size(); i++) {
					goodsSectionSalesItems.add(strToInteger(csvline[colIdx++])); // 部門別売上(可変データ)
				}
				dto.setGoodsSectionSalesItems(goodsSectionSalesItems);
			}

			dto.setThSalTotalPerHeadCnt(strToBigDecimal(csvline[colIdx++])); // 全体客単価
			dto.setGijutsuTanka(strToBigDecimal(csvline[colIdx++])); // 技術客単価
			dto.setTenpanTanka(strToBigDecimal(csvline[colIdx++])); // 店販客単価
			dto.setSalesCash(strToLong(csvline[colIdx++])); // 現金売上
			dto.setSalesCashKyakusu(strToLong(csvline[colIdx++])); // 現金客数
			dto.setSalesCredit(strToLong(csvline[colIdx++])); // クレジット売上
			dto.setSalesCreditKyakusu(strToLong(csvline[colIdx++])); // クレジット客数
			dto.setSalesTicket(strToLong(csvline[colIdx++])); // 商品券売上
			dto.setSalesTicketKyakusu(strToLong(csvline[colIdx++])); // 商品券客数

			tjItems.add(dto);
		}

		return tjItems;
	}

	/**
	 * 部門情報読み込み
	 */
	public List<GoodsSectionDto> readGoodsSection(Integer companyCd, String filePath) {
		List<GoodsSectionDto> gsItems = new ArrayList<GoodsSectionDto>();
		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			clog.error("ファイル読み込みエラー", e);
			return gsItems;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の1行は読み飛ばす
			if (rowCnt <= 1) {
				continue;
			}

			GoodsSectionDto dto = new GoodsSectionDto();
			int colIdx = 0;

			// 部門コード
			dto.setSectionCd(strToInteger(csvline[colIdx++]));

			// 会社コード
			dto.setCompanyCd(strToInteger(csvline[colIdx++]));

			// 部門名
			dto.setSectionName(csvline[colIdx++]);

			// 略称名
			dto.setSectionNameShort(csvline[colIdx++]);

			// 表示順序
			dto.setDspOrder(strToInteger(csvline[colIdx++]));

			// 同期日時
			dto.setSyncKeyDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 登録ユーザー
			dto.setRegUser(csvline[colIdx++]);

			// 登録日付
			dto.setRegDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			// 更新ユーザー
			dto.setUpdUser(csvline[colIdx++]);

			// 更新日付
			dto.setUpdDate(GrDate.strToTimestamp(csvline[colIdx++], FORMAT_YYYYMMDDHHMM));

			gsItems.add(dto);
		}

		return gsItems;

	}

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Long strToLong(String str) {
	//
	// if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
	// return null;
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
	// if (GrStr.isBlank(str) || !GrStr.isNumeric(str)) {
	// return 0;
	// } else {
	// return new Integer(str);
	// }
	// }

	/**
	 *
	 * @param str
	 * @return
	 */
	private BigDecimal strToBigDecimal(String str) {

		if (GrStr.isBlank(str) || GrStr.isBlank(str.replace(",", "").replace("%", "").replace("-", ""))) {
			return null;
		} else {
			return new BigDecimal(str.replace(",", "").replace("%", ""));
		}
	}

}
