/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.dao.GoodsMonthlySalesJissekiTotaleExpDao;
import jp.co.groony.hm.dao.GoodsMonthlySalesjissekiTotaleDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.hm.dto.HikakuJissekiSubDto;
import jp.co.groony.util.GrDate;

/**
 * 商品別売上集計表－月別
 * 
 * @author T.Ohuchi
 *
 */
public class Hmma021F2Logic extends Hmma021PdfLogic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 商品別月別売上集計TBL DAO（画面用）
	 */
	public GoodsMonthlySalesJissekiTotaleExpDao goodsMonthlySalesJissekiTotaleExpDao;

	/**
	 * 商品別月別売上集計TBL DAO
	 */
	public GoodsMonthlySalesjissekiTotaleDao goodsMonthlySalesJissekiTotaleDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗グループ取得処理
	 *
	 */
	protected List<HikakuJissekiDto> getTenpoGroup021F2Items(Integer companyCd, Integer officeCd, String schGoodsGroup,
			Integer cutGdsGoodsNameSize, SalesSKey skey1, Integer tenpoGroupNo) {

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		// 店舗グループリスト取得

		List<HikakuJissekiDto> tenpoGrpNameLis = goodsMonthlySalesJissekiTotaleExpDao.selectJissekiTotalTenpoGroup(
				companyCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize, openMonth1, tenpoGroupNo);

		return tenpoGrpNameLis;

	}

	/**
	 * 比較表取得
	 * 
	 * @param page
	 * @return
	 */
	protected List<HikakuJissekiDto> goodsHikakuListDataSet(Integer companyCd, Integer officeCd, String schGoodsGroup,
			Integer cutGdsGoodsNameSize, SalesSKey skey1, Integer tenpoGroupNo, String selGdsGoodsId,
			boolean isZeinuki) {

		// 商品グループは必須
		if (schGoodsGroup == null) {
			return null;
		}

		// 比較表合計
		this.totalCountClear();
		// 比較表最大値初期化
		this.maxDataClear();

		String openMonth1 = skey1.getSchOpenMonth().replaceAll("/", "");
		// 店舗グループリスト取得

		List<HikakuJissekiDto> hikakuLis = goodsMonthlySalesJissekiTotaleExpDao.selectJissekiTotal(companyCd, null,
				schGoodsGroup, cutGdsGoodsNameSize, openMonth1, tenpoGroupNo, selGdsGoodsId, isZeinuki);

		// //日付ごとの販売数合計
		// this.totalCount1 =
		// goodsMonthlySalesJissekiTotaleExpDao.getSumAmountByOpenDate(companyCd,
		// officeCd, schGoodsGroup, openMonth1);
		// //日ごとの最大販売数
		// this.max1 =
		// goodsMonthlySalesJissekiTotaleExpDao.getMaxAmountByOpenDate(companyCd,
		// officeCd, schGoodsGroup, openMonth1);

		return hikakuLis;
	}

	/**
	 * 商品別月別のリアルタイム集計
	 * 
	 * @param companyCd
	 */
	public void goodsMonthlySalesTotal(Integer companyCd) {

		// 処理対象売上日時
		Timestamp targetUpdDate = salesDetailsDao.getNoCommitGoodsMonthlyMaxUpdDate(companyCd);
		if (targetUpdDate != null) {
			String targetUpdDateStr = GrDate.timestampToStr(targetUpdDate, "yyyyMMddHHmmssS");

			// 集計データが存在する未集計売上(当日売上、返品)
			goodsMonthlySalesJissekiTotaleDao.updateTotal(targetUpdDateStr, companyCd);

			// 集計データが存在しない未集計売上（新規売上）
			goodsMonthlySalesJissekiTotaleDao.insertTotal(targetUpdDateStr, companyCd);

			// 購入客数更新
			goodsMonthlySalesJissekiTotaleDao.updateHeadCount(targetUpdDateStr, companyCd);

			// 処理した売上データの集計済みフラグを更新
			salesDetailsDao.updateGoodsMonthlySalesTotaleFlg(targetUpdDateStr, companyCd);
		}
	}

	/**
	 * 売上実績読み込み
	 */
	public Map<String, List<HikakuJissekiDto>> readCsvData(Integer companyCd, String filePath) {
		Map<String, List<HikakuJissekiDto>> resultMap = new HashMap<String, List<HikakuJissekiDto>>();

		List<HikakuJissekiDto> hikakuItems = new ArrayList<HikakuJissekiDto>();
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
			return null;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {
			rowCnt++;
			// 最初の1行は読み飛ばす
			if (rowCnt <= 1) {
				continue;
			}

			int colIdx = 0;
			// 2行目の場合、店舗名を保持
			if (rowCnt == 2) {
				// 可変列まで添え字を進める
				colIdx += 3;

				// 店舗グループ名称を横軸に表示させるリスト
				List<HikakuJissekiDto> tenpoGroup021F2Items = new ArrayList<HikakuJissekiDto>();
				// 文字列「販売数」「売上高合計」を横軸に表示させるリスト
				List<HikakuJissekiDto> title021F2Items = new ArrayList<HikakuJissekiDto>();

				HikakuJissekiDto hikakuJissekiDto2 = new HikakuJissekiDto();
				while (colIdx < csvline.length) {

					String tenpoGroupName = csvline[colIdx];
					// 一覧タイトル文字列
					if (colIdx % 2 == 1) {
						// 奇数列の場合
						HikakuJissekiDto hikakuJissekiDto = new HikakuJissekiDto();
						// ()内の店舗グループ名を設定
						hikakuJissekiDto.setThTenpoGroupName(
								tenpoGroupName.substring(tenpoGroupName.indexOf("(") + 1, tenpoGroupName.length() - 1));
						tenpoGroup021F2Items.add(hikakuJissekiDto);

						// 「販売数」を設定
						hikakuJissekiDto2.setThUriCnt(tenpoGroupName.substring(0, tenpoGroupName.indexOf("(")));
					} else {
						// 偶数列の場合
						// 「売上高合計」を設定
						hikakuJissekiDto2.setThUriTotal(tenpoGroupName.substring(0, tenpoGroupName.indexOf("(")));
						title021F2Items.add(hikakuJissekiDto2);

						// 初期化
						hikakuJissekiDto2 = new HikakuJissekiDto();
					}
					colIdx++;

				}

				resultMap.put("tenpoGroup021F2Items", tenpoGroup021F2Items);
				resultMap.put("title021F2Items", title021F2Items);

				continue;
			}

			colIdx = 0;
			HikakuJissekiDto hikakuJissekiDto = new HikakuJissekiDto();
			hikakuJissekiDto.setKbnName(csvline[colIdx++]);
			hikakuJissekiDto.setKbnCutNameDsp(hikakuJissekiDto.getKbnName());
			hikakuJissekiDto.setSalCnt1(strToLong(csvline[colIdx++]));
			hikakuJissekiDto.setSalTotal1(strToLong(csvline[colIdx++]));
			hikakuJissekiDto.setSrSalesTotalCntsItems(new ArrayList<HikakuJissekiSubDto>());
			while (colIdx < csvline.length) {
				HikakuJissekiSubDto hikakuJissekiSubDto = new HikakuJissekiSubDto();
				hikakuJissekiSubDto.setSalCnt2(strToLong(csvline[colIdx++])); // 販売数
				hikakuJissekiSubDto.setSalTotal2(strToLong(csvline[colIdx++])); // 売上高合計
				hikakuJissekiDto.getSrSalesTotalCntsItems().add(hikakuJissekiSubDto);
			}
			hikakuItems.add(hikakuJissekiDto);

		}

		resultMap.put("hikakuItems", hikakuItems);

		return resultMap;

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

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private BigDecimal strToBigDecimal(String str) {
	//
	// if (GrStr.isBlank(str) || GrStr.isBlank(str.replace(",", "").replace("%",
	// "").replace("-", ""))) {
	// return null;
	// } else {
	// return new BigDecimal(str.replace(",", "").replace("%", ""));
	// }
	// }
}
