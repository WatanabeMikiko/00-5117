package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.NetSalesReportDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dto.NetSalesReportDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 担当別 純売上表-日別 ロジック
 *
 * @author y.matsuura
 *
 */
public class Hmma021O4Logic extends Hmma021Logic {


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品グループDao
	 */
	public NetSalesReportDao netSalesReportDao;
	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmma021O4Logic.class);

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 純売上集計
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	public List<NetSalesReportDto> selectDailyReport(Integer companyCd,Integer tenpoGroupNo,String startOpenDate,String endOpenDate, boolean isZeinuki, boolean isTanten){

		List<NetSalesReportDto> nsrItems = new ArrayList<NetSalesReportDto>();

		//集計取得
		nsrItems = this.netSalesReportDao.selectDailyNetSalesTantouTenpoNo(companyCd,tenpoGroupNo,startOpenDate,endOpenDate,isZeinuki,isTanten,true);

		return nsrItems;
	}

	/**
	 * 担当 コースチケット残高（日単位） 取得
	 *
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param startOpenDate	対象日付(開始)
	 * @param endOpenDate		対象日付(開始)
	 * @param isZeinuki		税抜表示判定
	 * @return コースチケット残高
	 */
	public List<NetSalesReportDto> selectCouseRemainingDays(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki) {

		List<NetSalesReportDto> saleProceeds = this.netSalesReportDao.selectStaffCouseRemainingDays(companyCd,tenpoGroupNo,startOpenDate,endOpenDate, isZeinuki);

		return saleProceeds;
	}

	/**
	 * 店舗 チャージチケット残高（日単位） 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット残高
	 */
	public Long selectchargeRemainingDays(Integer companyCd, Integer officeCd, Date date, String haUserId) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Long saleProceeds = this.netSalesReportDao.selectStaffChargeRemainingDays(companyCd, officeCd, tsDate, haUserId);

		return saleProceeds;
	}

	/**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String floatRoundHalfUp(Long totalSales ,Long count) {

		Float price = null;
		if (0 < count && 0 < totalSales) {
			price = (float) (totalSales) / (float) (count);
		}
		return price != null ? roundHalfUp(price.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	public String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param companyCd
	 * @param isTenpoGroupKbn
	 * @param netSalesReportItemsByPersonDay
	 * @throws IOException
	 */
	public String createExportFile(String tmpFolder, Integer companyCd, boolean isTenpoGroupKbn,
			List<NetSalesReportDto> netSalesReportItemsByPersonDay) throws IOException {

		CSVWriter csvWriter = null;
		String filename = null;
		try {

			String dir = getExportResultDirectoryPath(companyCd) + File.separator + tmpFolder;
			filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
			GrFile.del(filename);

			// ディレクトリの作成
			GrFile.makeDirectory(dir);

			// エクスポートCSVファイルライターの生成
			csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J"), ',');

			// タイトルデータ
			List<String> titleLine = new ArrayList<String>();
			// タイトル
			titleLine.add(isTenpoGroupKbn ? "日にち" : "店舗名");
			titleLine.add("担当名");
			titleLine.add("純売上");
			titleLine.add("売上");
			titleLine.add("売掛（未入金分）");
			titleLine.add("未消化残高");
			titleLine.add("売掛入金");
			titleLine.add("解約返金金額");
			titleLine.add("客単価");
			// CSV出力
			csvWriter.writeNext((String[]) titleLine.toArray(new String[0]));
			// 明細データ
			List<String> lineData = new ArrayList<String>();

			for (NetSalesReportDto netSalesReportItems : netSalesReportItemsByPersonDay) {

				lineData.add(isTenpoGroupKbn ? GrDate.dateToStr(netSalesReportItems.getNsOpenDate(), "yyyy/MM/dd")
						: netSalesReportItems.getOfNameDisp());
				lineData.add(netSalesReportItems.getHaUserName());
				lineData.add(String.valueOf(netSalesReportItems.getNetSales()));
				lineData.add(String.valueOf(netSalesReportItems.getUsedTicketsTechSales()));
				lineData.add(String.valueOf(netSalesReportItems.getBeforeReceivable()));
				lineData.add(String.valueOf(netSalesReportItems.getUsedTicketReceivable()));
				lineData.add(String.valueOf(netSalesReportItems.getPaymentReceivable()));
				lineData.add(String.valueOf(netSalesReportItems.getCanselTicketsSales()));
				lineData.add(netSalesReportItems.getPerCustomer());
				// CSV出力
				csvWriter.writeNext((String[]) lineData.toArray(new String[0]));
				lineData.clear();
			}
		} catch (Exception e) {
			clog.error("createExportFileでException発生", e);
			throw new SRuntimeException("Eapp0019");
		} finally {
			if (null != csvWriter) {
				csvWriter.close(); // エクスポートCSVファイルのクローズ
				csvWriter = null;
			}
		}

		return filename;
	}

	/**
	 * net sales information export processing result directory path
	 * 
	 * @param companyCd
	 * 
	 * @throws IOException
	 */
	private String getExportResultDirectoryPath(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.NET_SALES + File.separator
				+ HmConst.EXPORT_DATA_FOLDER_NAME;

		return ret;
	}
}
