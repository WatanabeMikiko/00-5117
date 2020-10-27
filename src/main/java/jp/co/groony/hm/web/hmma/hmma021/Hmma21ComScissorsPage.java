/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 売上実績詳細表(シザーズ)共通処理
 * @author h.yamada
 *
 */
public class Hmma21ComScissorsPage extends Hmma021Page {

	/**
	 * CSVエクスポート（担当別実績集計表）
	 * @author h.yamada
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @patam goodsGroupItems 商品グループリスト
	 * @return
	 * @throws IOException
	 */
	protected void exportTantouSalesCSVScissors(String tmpFolder,
			List<SalesResultsTantouHikakuScissorsDto> srthItems
			,List<GoodsGroupDto> goodsGroupItems) throws IOException {

		if (srthItems == null || srthItems.size() <= 0) {
			return;
		}

		this.createTantouSalesExportFile(tmpFolder, srthItems, goodsGroupItems);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（担当別実績集計表）
	 * @author h.yamada
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @throws IOException
	 */
	private void createTantouSalesExportFile(String tmpFolder,
			List<SalesResultsTantouHikakuScissorsDto> srthItems
			,List<GoodsGroupDto> goodsGroupItems) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績開始日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("売上実績終了日");
		ttmpLine.add(GrDate.timestampToStr(srthItems.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("順位");
		ttmpLine.add("店舗名");
		ttmpLine.add("スタッフ名");
		ttmpLine.add("総売上(売上)");
		ttmpLine.add("総売上(客数)");
		ttmpLine.add("総売上(客単価)");
		ttmpLine.add("技術売上(売上)");
		ttmpLine.add("技術売上(客数)");
		ttmpLine.add("技術売上(客単価)");
		ttmpLine.add("店販売上(売上)");
		ttmpLine.add("店販売上(客数)");
		ttmpLine.add("店販売上(客単価)");
		ttmpLine.add("指名売上(売上)");
		ttmpLine.add("指名売上(客数)");
		ttmpLine.add("指名売上(客単価)");
		ttmpLine.add("フリー売上（売上）");
		ttmpLine.add("フリー売上（客数）");
		ttmpLine.add("フリー売上（客単価）");
		ttmpLine.add("男性客売上（売上）");
		ttmpLine.add("男性客売上（客数）");
		ttmpLine.add("男性客売上（客単価）");
		ttmpLine.add("女性客売上（売上）");
		ttmpLine.add("女性客売上（客数）");
		ttmpLine.add("女性客売上（客単価）");
		ttmpLine.add("性別不明売上(売上)");
		ttmpLine.add("性別不明売上(客数)");
		ttmpLine.add("性別不明売上(客単価)");
		ttmpLine.add("チャージチケット利用");
		ttmpLine.add("コースチケット利用");
		for(GoodsGroupDto dtoGoodsGrp : goodsGroupItems) {
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(売上)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(客数)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(客単価)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(チャージチケット利用)");
			ttmpLine.add(dtoGoodsGrp.getGoodsGroupName() + "(コースチケット利用)");
		}
		ttmpLine.add("新規客(売上)");
		ttmpLine.add("新規客(客数)");
		ttmpLine.add("新規客(客単価)");
		if (isCustomizeScissors()) {
			ttmpLine.add("再来客（売上）");
			ttmpLine.add("再来客（客数）");
			ttmpLine.add("再来客（客単価）");
			ttmpLine.add("固定客（売上）");
			ttmpLine.add("固定客（客数）");
			ttmpLine.add("固定客（客単価）");
			ttmpLine.add("ごぶさた客（売上）");
			ttmpLine.add("ごぶさた客（客数）");
			ttmpLine.add("ごぶさた客（客単価）");
		} else {
			ttmpLine.add("2回目客（売上）");
			ttmpLine.add("2回目客（客数）");
			ttmpLine.add("2回目客（客単価）");
			ttmpLine.add("3回以上客（売上）");
			ttmpLine.add("3回以上客（客数）");
			ttmpLine.add("3回以上客（客単価）");
			ttmpLine.add("来店間隔1年超客（売上）");
			ttmpLine.add("来店間隔1年超客（客数）");
			ttmpLine.add("来店間隔1年超客（客単価）");
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( SalesResultsTantouHikakuScissorsDto dto : srthItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行
			// 順位
			tmpLine.add(String.valueOf(dto.getRankingNo()));
			// 店舗名
			tmpLine.add(String.valueOf(dto.getThTenpoGroupName()));
			// スタッフ名
			tmpLine.add(String.valueOf(dto.getSrthHaUserName()));
			// 総売上
			tmpLine.add(String.valueOf(dto.getThSalTotal()));
			// 総客数
			tmpLine.add(String.valueOf(dto.getThHeadCount()));
			// 総客単価
			tmpLine.add(String.valueOf(dto.getThSalUnitPrice()));
			// 技術売上
			tmpLine.add(String.valueOf(dto.getGijutsuUriage()));
			// 技術客数
			tmpLine.add(String.valueOf(dto.getGijutsuKyakusu()));
			// 技術客単価
			tmpLine.add(String.valueOf(dto.getGijutsuTanka()));
			// 店販売上
			tmpLine.add(String.valueOf(dto.getTenpanUriage()));
			// 店販客数
			tmpLine.add(String.valueOf(dto.getTenpanKyakusu()));
			// 店販客単価
			tmpLine.add(String.valueOf(dto.getTenpanTanka()));
			// 指名技術売上
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuUriage()));
			// 指名技術客数
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuKyakusu()));
			// 指名技術客単価
			tmpLine.add(String.valueOf(dto.getShimeiGijutsuTanka()));
			// フリー技術売上
			tmpLine.add(String.valueOf(dto.getFreeGijutsuUriage()));
			// フリー技術客数
			tmpLine.add(String.valueOf(dto.getFreeGijutsuKyakusu()));
			// フリー技術客単価
			tmpLine.add(String.valueOf(dto.getFreeGijutsuTanka()));
			// 男性売上
			tmpLine.add(String.valueOf(dto.getManUriage()));
			// 男性客数
			tmpLine.add(String.valueOf(dto.getManKyakusu()));
			// 男性客単価
			tmpLine.add(String.valueOf(dto.getManTanka()));
			// 女性売上
			tmpLine.add(String.valueOf(dto.getWomanUriage()));
			// 女性客数
			tmpLine.add(String.valueOf(dto.getWomanKyakusu()));
			// 女性客単価
			tmpLine.add(String.valueOf(dto.getWomanTanka()));
			// 性別不明売上
			tmpLine.add(String.valueOf(dto.getOtherManUriage()));
			// 性別不明客数
			tmpLine.add(String.valueOf(dto.getOtherManKyakusu()));
			// 性別不明客単価
			tmpLine.add(String.valueOf(dto.getOtherManTanka()));
			// チャージチケット利用
			tmpLine.add(String.valueOf(dto.getChargeTicketsUsed()));
			// コースチケット利用
			tmpLine.add(String.valueOf(dto.getCourseTicketsUsed()));
			// 商品グループ
			for(SrthScissorsGoodsGroupDto dtoSrthGoodsGroup : dto.getGoodsGroupJissekiItems()) {
				// 売上
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupUriage()));
				// 客数
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupKyakusu()));
				// 単価
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupTanka()));
				// チャージチケット利用
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupChargeTicketsUsed()));
				// コースチケット利用
				tmpLine.add(String.valueOf(dtoSrthGoodsGroup.getGoodsGroupCourseTicketsUsed()));
			}
			// 新規売上
			tmpLine.add(String.valueOf(dto.getVisitFirstUriage()));
			// 新規客数
			tmpLine.add(String.valueOf(dto.getVisitFirstKyakusu()));
			// 新規客単価
			tmpLine.add(String.valueOf(dto.getVisitFirstTanka()));
			// 再来客売上
			tmpLine.add(String.valueOf(dto.getVisitSecondUriage()));
			// 再来客客数
			tmpLine.add(String.valueOf(dto.getVisitSecondKyakusu()));
			// 再来客客単価
			tmpLine.add(String.valueOf(dto.getVisitSecondTanka()));
			// 固定売上
			tmpLine.add(String.valueOf(dto.getVisitKoteiUriage()));
			// 固定客数
			tmpLine.add(String.valueOf(dto.getVisitKoteiKyakusu()));
			// 固定客単価
			tmpLine.add(String.valueOf(dto.getVisitKoteiTanka()));
			// ごぶさた客売上
			tmpLine.add(String.valueOf(dto.getVisitSilenceUriage()));
			// ごぶさた客客数
			tmpLine.add(String.valueOf(dto.getVisitSilenceKyakusu()));
			// ごぶさた客客単価
			tmpLine.add(String.valueOf(dto.getVisitSilenceTanka()));

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}
}
