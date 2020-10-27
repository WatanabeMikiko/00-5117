/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 専用帳票出力
 * @author kakuta
 *
 */
public class Hmma021M0Page extends Hmma021Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 自画面ID
	 */
	private final String PAGE_ID = "hmma_hmma021_hmma021M0";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M0Logic hmma021M0Logic;

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 出力対象月
	 */
	@PageScope
	public String outputMonth;

	@PageScope
	public int selectableMinMonth;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		//年リスト取得
		this.yearItems = this.hmma021M0Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

		// MUSEカスタマイズ対応
		this.customizeMuseFlg = isCustomizeMuse();
		if (this.customizeMuseFlg) {
			this.selectableMinMonth = Integer.parseInt(GrDate.timestampToStr( GrDate.addMonthTs(GrDate.getSysTimestamp(), -13), "yyyyMM"));
		}

		// RINXカスタマイズ対応
		this.customizeRinxFlg = isCustomizeRinx();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		return null;
	}

	/**
	 * 画面権限チェック
	 *
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, PAGE_ID ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 年リスト+月リストから基準月セット
		if( this.month <= 9 ){
			this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		}else{
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}
		// 出力対象月
		this.outputMonth = this.kijyuntuki;

		// レイアウト情報設定
		this.setInfoForLayout();

		// 画面表示制御
		this.setDispObject();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 画面表示ボタン設定
	 *
	 */
	private void setDispObject() {

	}

	/**
	 * CSVエクスポート(営業月報)
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExportMonthlySales() throws IOException, ParseException {
		this.doExportMonthlySalesCSV(this.tmpFolder);
	}

	/**
	 * CSVエクスポート(営業月報)
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @throws IOException
	 * @throws ParseException
	 */
	protected void doExportMonthlySalesCSV(String tmpFolder) throws IOException, ParseException {

		List<OfficeDto> officeList = this.hmma021M0Logic.officeDao.selectByTenpoGroupNo(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo());

		if (officeList == null || officeList.size() <= 0) {
			return;
		}

		this.createMonthlySalesCSV(tmpFolder, officeList);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		downloadFile(filename);
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（営業月報）
	 *
	 * @param tmpFolder ﾃﾝﾎﾟﾗﾘﾌｫﾙﾀﾞ
	 * @param officeList 店舗DTOﾘｽﾄ
	 * @throws IOException
	 * @throws ParseException
	 */
	private void createMonthlySalesCSV(String tmpFolder,  List<OfficeDto> officeList) throws IOException, ParseException {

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

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);		// 当月始
		Calendar edCal = (Calendar)stCal.clone();
		if(this.isThisMonth()){
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")) );	//昨日
		}else{
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
		}

		Timestamp startTs = GrDate.calendarToTimestamp(stCal);
		Timestamp endTs = GrDate.calendarToTimestamp(edCal);
		String stDate = GrDate.timestampToStr(startTs, "yyyyMMdd");
		String edDate = GrDate.timestampToStr(endTs, "yyyyMMdd");

		List<String> tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("出力年月");
		tmpLine.add(GrDate.timestampToStr(startTs, "yyyy/MM"));
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		int visCnt = 0;
		for (OfficeDto officeDto: officeList) {

			//////////////////////////////////////////////////////////////
			// エクスポートループ
			//////////////////////////////////////////////////////////////

			tmpLine = new ArrayList<String>();	//1行
			tmpLine.add(officeDto.getOfName());
			tmpLine.add("");
			tmpLine.add(GrDate.timestampToStr(startTs, "yyyy年MM月"));
			tmpLine.add("");
			tmpLine.add("");
			tmpLine.add("客数");
			tmpLine.add("");
			tmpLine.add("");
			tmpLine.add("");
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			tmpLine = new ArrayList<String>();	//1行
			tmpLine.add("日付");
			tmpLine.add("曜日");
			tmpLine.add("売上");
			tmpLine.add("技術売上");
			tmpLine.add("店販売上");
			tmpLine.add("来店客数");
			tmpLine.add("来店客数累計");
			tmpLine.add("新規客数");
			tmpLine.add("リピーター数");
			tmpLine.add("キャンセル数");
			tmpLine.add("アゲイン数");
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			List<SalesMonthlySalesTotalDto> smstList = this.hmma021M0Logic.salesMonthlySalesTotalDao.selectTotal(
					this.hansokuUserDto.getCompanyCd(), officeDto.getOfficeCd(), stDate, edDate);
			visCnt = 0;
			for (SalesMonthlySalesTotalDto smstDto: smstList) {
				tmpLine = new ArrayList<String>();	//1行
				//日付
				tmpLine.add(GrDate.dateToStr(GrDate.strToTimestamp(smstDto.getOpenDate(), "yyyyMMdd"), "MM月dd日"));
				//曜日
				tmpLine.add(GrDate.getDayOfWeek(GrDate.strToTimestamp(smstDto.getOpenDate(), "yyyyMMdd")));
				//売上
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getTotalSales())));
				//技術売上
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getNominateTechSales())
						+ GrNumeric.n2z(smstDto.getFreeTechSales())
						+ GrNumeric.n2z(smstDto.getTicketSales())
						+ GrNumeric.n2z(smstDto.getNominateSales())
						+ GrNumeric.n2z(smstDto.getEntrancePriceSales())
						+ GrNumeric.n2z(smstDto.getCancellationPriceSales())));
				//店販売上
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getStoreSellSales())
						+ GrNumeric.n2z(smstDto.getCompanySales())));
				//来店客数
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getTotalVisitorCount())
						+ GrNumeric.n2z(smstDto.getCompanySalesCount())));
				//来店客数累計
				visCnt += GrNumeric.n2z(smstDto.getTotalVisitorCount())
						+ GrNumeric.n2z(smstDto.getCompanySalesCount());
				tmpLine.add(String.valueOf(visCnt));
				//新規客数
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getNewCustomertCount())));
				//リピーター数
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getRepeatCustomertCount())
						+ GrNumeric.n2z(smstDto.getCompanySalesCount())));
				//キャンセル数
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getCancelCount())));
				//アゲイン数
				tmpLine.add(String.valueOf(GrNumeric.n2z(smstDto.getAgainCount())));

				csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			}
			csvWriter.writeNext( new String[0] );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * CSVエクスポート(商品別売上月報)
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExportGoodsMonthlySales() throws IOException, ParseException {

		//商品別日別のリアルタイム集計
		this.hmma021M0Logic.goodsDailySalesTotal(this.getHansokuUserDto().getCompanyCd());

		//商品別月別のリアルタイム集計
		this.hmma021M0Logic.goodsMonthlySalesTotal(this.getHansokuUserDto().getCompanyCd());

		this.exportGoodsMonthlySalesCSV(this.tmpFolder);
	}

	/**
	 * CSVエクスポート(商品別売上月報)
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @throws IOException
	 * @throws ParseException
	 */
	protected void exportGoodsMonthlySalesCSV(String tmpFolder) throws IOException, ParseException {

		List<OfficeDto> officeList = this.hmma021M0Logic.officeDao.selectByTenpoGroupNo(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo());

		if (officeList == null || officeList.size() <= 0) {
			return;
		}

		this.createGoodsMonthlySalesCSV(tmpFolder, officeList);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		downloadFile(filename);
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（商品別売上月報）
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param srthItems エクスポートするデータ
	 * @param monthlyDataFlg 月別データフラグ
	 * @throws IOException
	 * @throws ParseException
	 */
	private void createGoodsMonthlySalesCSV(String tmpFolder,  List<OfficeDto> officeList) throws IOException, ParseException {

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

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);		// 当月始
		Calendar edCal = (Calendar)stCal.clone();
		if(this.isThisMonth()){
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")) );	//昨日
		}else{
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
		}

		Timestamp startTs = GrDate.calendarToTimestamp(stCal);
		Timestamp endTs = GrDate.calendarToTimestamp(edCal);
		Date stDate = GrDate.timestampToDate(startTs);
		Date edDate = GrDate.timestampToDate(endTs);
		Date wkDate = null;
		String stMonth = GrDate.timestampToStr(startTs, "yyyyMM");
		String edMonth = GrDate.timestampToStr(endTs, "yyyyMM");

		List<String> tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("出力年月");
		tmpLine.add(GrDate.timestampToStr(startTs, "yyyy/MM"));
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		boolean headFlg = false;;
		String goodsId = null;
		String goodsGroup = null;
		int cnt = 0;
		int cntTotal = 0;
		int headCountTotal = 0;
		long total = 0;
		float rate = 0;
		float rateTotal = 0;
		List<Integer> cntList = new ArrayList<Integer>();
		int idx = 0;

		for (OfficeDto officeDto: officeList) {

			//////////////////////////////////////////////////////////////
			// エクスポートループ
			//////////////////////////////////////////////////////////////

			tmpLine = new ArrayList<String>();	//1行
			tmpLine.add("コード");
			tmpLine.add(officeDto.getOfName());
			tmpLine.add("");
			tmpLine.add("");
			tmpLine.add("");
			tmpLine.add("");
			wkDate = (Date)stDate.clone();
			while (wkDate.compareTo(edDate) <= 0) {
				tmpLine.add(GrDate.dateToStr(wkDate, "d"));
				wkDate = GrDate.addDate(wkDate, 1);
				cntList.add(0);
			}
			tmpLine.add("");
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			tmpLine = new ArrayList<String>();	//1行
			tmpLine.add("");
			tmpLine.add("メニュー名");
			tmpLine.add(GrDate.dateToStr(stDate, "yyyy年MM月"));
			tmpLine.add("売上比率");
			tmpLine.add("客単価");
			tmpLine.add("販売数");
			wkDate = (Date)stDate.clone();
			while (wkDate.compareTo(edDate) <= 0) {
				tmpLine.add(GrDate.getDayOfWeek(wkDate));
				wkDate = GrDate.addDate(wkDate, 1);
				idx++;
			}
			tmpLine.add("合計");
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			List<SalesGoodsMonthlySalesTotalDto> sgmstList = this.hmma021M0Logic.salesGoodsMonthlySalesTotalDao.selectTotal(
					this.hansokuUserDto.getCompanyCd(), officeDto.getOfficeCd(), stMonth, edMonth, stDate, edDate);

			goodsId = null;
			total = 0;
			cntTotal = 0;
			rateTotal = 0;
			headCountTotal = 0;
			for (SalesGoodsMonthlySalesTotalDto sgmstDto: sgmstList) {
				if (goodsId == null || !goodsId.equals(sgmstDto.getGdsGoodsId())) {
					goodsId = sgmstDto.getGdsGoodsId();
					total += GrNumeric.n2z(sgmstDto.getGmtSalePrice());
					cntTotal += GrNumeric.n2z(sgmstDto.getGmtAmount());
				}
			}

			tmpLine = new ArrayList<String>();	//1行
			wkDate = (Date)stDate.clone();
			headFlg = true;

			goodsId = null;
			for (SalesGoodsMonthlySalesTotalDto sgmstDto: sgmstList) {

				if (goodsId == null) {
					goodsId = sgmstDto.getGdsGoodsId();
				}

				if (!goodsId.equals(sgmstDto.getGdsGoodsId())) {
					while (wkDate.compareTo(edDate) <= 0) {
						tmpLine.add("0");
						wkDate = GrDate.addDate(wkDate, 1);
						idx++;
					}
					tmpLine.add(String.valueOf(cnt));
					csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
					tmpLine = new ArrayList<String>();	//1行
					wkDate = (Date)stDate.clone();
					goodsId = sgmstDto.getGdsGoodsId();
					headFlg = true;
					cnt = 0;
				}

				if (headFlg) {
					idx = 0;
					//コード
					tmpLine.add(GrStr.n2b(sgmstDto.getGdsPublicGoodsCd()));
					//メニュー名
					tmpLine.add(GrStr.n2b(sgmstDto.getGdsGoodsName()));
					//月別売上高
					tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGmtSalePrice())));
					//売上比率
					if (total != 0) {
						rate = GrNumeric.n2z(sgmstDto.getGmtSalePrice()) / (float)total * 100;
						tmpLine.add(this.roundHalfUp(String.valueOf(rate),1) + "%");
					} else {
						tmpLine.add(String.valueOf(rate) + "%");
					}
					rateTotal += rate;
					//客単価
					if (sgmstDto.getGmtSalePrice() != null && sgmstDto.getGmtHeadCount() != null && sgmstDto.getGmtHeadCount() != 0) {
						tmpLine.add(String.valueOf(Math.round(sgmstDto.getGmtSalePrice().floatValue() / sgmstDto.getGmtHeadCount().floatValue())));
						headCountTotal +=  sgmstDto.getGmtHeadCount();
					} else {
						tmpLine.add("0");
					}
					headFlg = false;
					//販売数
					tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGmtAmount())));
				}
				//販売数
				if (sgmstDto.getGdtDate() != null) {
					while (wkDate.compareTo(sgmstDto.getGdtDate()) < 0) {
						tmpLine.add("0");
						wkDate = GrDate.addDate(wkDate, 1);
						idx++;
					}
				}
				tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGdtAmount())));
				cntList.set(idx, cntList.get(idx) + GrNumeric.n2z(sgmstDto.getGdtAmount()));
				cnt += GrNumeric.n2z(sgmstDto.getGdtAmount());
				wkDate = GrDate.addDate(wkDate, 1);
				idx++;
			}
			if (goodsId != null) {
				while (wkDate.compareTo(edDate) <= 0) {
					tmpLine.add("0");
					wkDate = GrDate.addDate(wkDate, 1);
				}
				//合計
				tmpLine.add(String.valueOf(cnt));
				csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			}
			csvWriter.writeNext( new String[0] );

			tmpLine = new ArrayList<String>();	//1行
			tmpLine.add("");
			tmpLine.add("合計");
			tmpLine.add(String.valueOf(total));
			tmpLine.add(this.roundHalfUp(String.valueOf(rateTotal),1) + "%");
			//客単価
			if (headCountTotal != 0) {
				tmpLine.add(String.valueOf(Math.round((float)total / (float)headCountTotal)));
			} else {
				tmpLine.add("0");
			}
			//販売数
			tmpLine.add(String.valueOf(cntTotal));
			int sumCnt = 0;
			for (int i = 0; i < cntList.size(); i++) {
				sumCnt += cntList.get(i);
				tmpLine.add(String.valueOf(cntList.get(i)));
				cntList.set(i, 0);
			}
			tmpLine.add(String.valueOf(sumCnt));
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			csvWriter.writeNext( new String[0] );

			List<SalesGoodsMonthlySalesTotalDto> sgmstList2 = this.hmma021M0Logic.salesGoodsMonthlySalesTotalDao.selectGroupTotal(
					this.hansokuUserDto.getCompanyCd(), officeDto.getOfficeCd(), stMonth, edMonth, stDate, edDate);
			goodsGroup = null;
			cnt = 0;

			tmpLine = new ArrayList<String>();	//1行
			wkDate = (Date)stDate.clone();
			headFlg = true;

			for (SalesGoodsMonthlySalesTotalDto sgmstDto: sgmstList2) {

				if (goodsGroup == null) {
					goodsGroup = sgmstDto.getGoodsGroup();
				}

				if (!goodsGroup.equals(sgmstDto.getGoodsGroup())) {
					while (wkDate.compareTo(edDate) <= 0) {
						tmpLine.add("0");
						wkDate = GrDate.addDate(wkDate, 1);
					}
					tmpLine.add(String.valueOf(cnt));
					csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
					tmpLine = new ArrayList<String>();	//1行
					wkDate = (Date)stDate.clone();
					goodsGroup = sgmstDto.getGoodsGroup();
					headFlg = true;
					cnt = 0;
				}

				if (headFlg) {
					//コード
					tmpLine.add(GrStr.n2b(sgmstDto.getGoodsGroup()));
					//メニュー名
					tmpLine.add(GrStr.n2b(sgmstDto.getGoodsGroupName()));
					//月別売上高
					tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGmtSalePrice())));
					//売上比率
					if (total != 0) {
						rate = GrNumeric.n2z(sgmstDto.getGmtSalePrice()) / (float)total * 100;
						tmpLine.add(this.roundHalfUp(String.valueOf(rate),1) + "%");
					} else {
						tmpLine.add(String.valueOf(rate) + "%");
					}
					rateTotal += rate;
					//客単価
					if (sgmstDto.getGmtSalePrice() != null && sgmstDto.getGmtHeadCount() != null && sgmstDto.getGmtHeadCount() != 0) {
						tmpLine.add(String.valueOf(Math.round(sgmstDto.getGmtSalePrice().floatValue() / sgmstDto.getGmtHeadCount().floatValue())));
					} else {
						tmpLine.add("0");
					}
					headFlg = false;
					//販売数
					tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGmtAmount())));
				}
				//販売数
				if (sgmstDto.getGdtDate() != null) {
					while (wkDate.compareTo(sgmstDto.getGdtDate()) < 0) {
						tmpLine.add("0");
						wkDate = GrDate.addDate(wkDate, 1);
					}
				}
				tmpLine.add(String.valueOf(GrNumeric.n2z(sgmstDto.getGdtAmount())));
				cnt += GrNumeric.n2z(sgmstDto.getGdtAmount());
				wkDate = GrDate.addDate(wkDate, 1);
			}
			if (goodsGroup != null) {
				while (wkDate.compareTo(edDate) <= 0) {
					tmpLine.add("0");
					wkDate = GrDate.addDate(wkDate, 1);
				}
				//合計
				tmpLine.add(String.valueOf(cnt));
				csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			}
			csvWriter.writeNext( new String[0] );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 * @param val 数値
	 * @param fraction 表示する小数点以下の桁数
	 * @return
	 */
    public String roundHalfUp(String val,int fraction){

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction,BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * CSVエクスポート(ｽﾀｯﾌ顧客商品別売上一覧)
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExportStaffKokyakuGoods() throws IOException, ParseException {

		this.createStaffKokyakuGoodsCSV();

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		downloadFile(filename);
	}

	/**
	 * エクスポートするデータのCSVファイルを作成（ｽﾀｯﾌ顧客商品別売上一覧）
	 *
	 * @throws IOException
	 * @throws ParseException
	 */
	private void createStaffKokyakuGoodsCSV() throws IOException, ParseException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);

		Timestamp startTs = GrDate.calendarToTimestamp(stCal);

		List<Map<String, String>> smstList = this.hmma021M0Logic.salesStaffDao.selectStaffKokyakuGoodsCsv(
				this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getTenpoGroupNo(), GrDate.timestampToStr(startTs, "yyyyMM"));

		List<String> tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("出力年月");
		tmpLine.add(GrDate.timestampToStr(startTs, "yyyy/MM"));
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		tmpLine = new ArrayList<String>();	//1行
		tmpLine.add("店舗名");
		tmpLine.add("施術担当");
		tmpLine.add("会員番号");
		tmpLine.add("顧客名");
		tmpLine.add("商品ｺｰﾄﾞ");
		tmpLine.add("商品名");
		tmpLine.add("購入日");
		tmpLine.add("販売価格");
		tmpLine.add("入金額(販売時点)");
		tmpLine.add("売掛金(販売時点)");
		tmpLine.add("配分率");
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

		for (Map<String, String> smstMap: smstList) {
			tmpLine = new ArrayList<String>();	//1行
			//店舗名
			tmpLine.add(smstMap.get("ofName"));
			//施術担当
			tmpLine.add(smstMap.get("haUserName"));
			//会員番号
			tmpLine.add(smstMap.get("kyaPublicKaiinNo"));
			//顧客名
			tmpLine.add(smstMap.get("kyaName"));
			//商品ｺｰﾄﾞ
			tmpLine.add(smstMap.get("gdsPublicGoodsCd"));
			//商品名
			tmpLine.add(smstMap.get("gdsGoodsName"));
			//購入日
			tmpLine.add(smstMap.get("salOpenDate"));
			//販売価格
			tmpLine.add(smstMap.get("saleProceeds"));
			//入金額(販売時点)
			tmpLine.add(smstMap.get("saleProceedsPayment"));
			//売掛金(販売時点)
			tmpLine.add(smstMap.get("saleProceedsReceivable"));
			//配分率
			tmpLine.add(smstMap.get("allotmentRate"));

			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}
		csvWriter.writeNext( new String[0] );

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
//		if(calMonth > yesterdayMonth) return "";
		if(calMonth > yesterdayMonth || this.customizeMuseFlg && calMonth < this.selectableMinMonth) return "";
		return "selectMonthlyCalendar('hmma021M0Form'," + this.label + ",12)";
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		if(GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return true;
//		}else{
//			return false;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0){
			return false;
		}else{
			return true;
		}

	}


	/**
	 * CSVエクスポート(スタッフ別売上専用集計)
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExportStaffSales() throws IOException, ParseException {

		// CSVファイルをダウンロード(ここでは既に存在するCSVファイルをダウンロードする)
		// CSVファイルの作成は時間がかかるため、月次バッチのHmma021M7STaskで出力する
		this.downloadStaffSalesCsv(this.tmpFolder);
	}

	/**
	 * CSVエクスポートメイン処理(スタッフ別売上専用集計)
	 * @param tmpFolder
	 * @throws IOException
	 * @throws ParseException
	 */
	private void downloadStaffSalesCsv(String tmpFolder) throws IOException, ParseException {
//		// 出力用CSV作成
//		String filePath = createStaffSalesCsv();

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1);		// 当月始
		Calendar edCal = (Calendar)stCal.clone();
		edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
		Timestamp startTs = GrDate.calendarToTimestamp(stCal);

		// 出力ファイル設定
		String tempFolder = this.hansokuUserDto.getCompanyCd() + File.separator + "Hmma021M7STask";
		String outputDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + tempFolder;
		String fileName = "expdata_" + GrDate.timestampToStr(startTs, "yyyyMM");
		String fileNameWithExtention = fileName +  ".csv";
		String filePath = outputDir + File.separator + fileNameWithExtention;

		if (new File(filePath).exists()) {
			// 作成したCSVをダウンロード
			downloadFile(filePath);
		}
	}

//	/**
//	 * CSV作成(スタッフ別売上専用集計)
//	 * @return
//	 * @throws IOException
//	 * @throws UnsupportedEncodingException
//	 * @throws FileNotFoundException
//	 */
//	private String createStaffSalesCsv() throws IOException {
//		// 検索対象月の日付を生成
//		Calendar stCal = Calendar.getInstance();
//		stCal.clear();
//		stCal.set(this.year, this.month - 1, 1);		// 当月始
//		Calendar edCal = (Calendar)stCal.clone();
//		edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末
//
//		Timestamp startTs = GrDate.calendarToTimestamp(stCal);
//		Timestamp endTs = GrDate.calendarToTimestamp(edCal);
//		Timestamp forMonthsAgo = GrDate.calendarToTimestamp(stCal);
//		forMonthsAgo = GrDate.addMonthTs(forMonthsAgo, -4);
//		String stMonth = GrDate.timestampToStr(startTs, "yyyyMM");
//
//		// 出力ファイル設定
//		String tempFolder = this.hansokuUserDto.getCompanyCd() + File.separator + "Hmma021M7STask";
//		String outputDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + tempFolder;
//		String fileName = "expdata_" + GrDate.timestampToStr(startTs, "yyyyMM");
//		String fileNameWithExtention = fileName +  ".csv";
//		String filePath = outputDir + File.separator + fileNameWithExtention;
//
//		// 指定月のファイル削除(再作成するため)
//		GrFile.del(filePath);
//
//		//ディレクトリの作成
//		GrFile.makeDirectory(dir);
//
//		// 過去ファイル削除(当月から指定した月数より前のファイルを削除)
//		deletePastFiles(startTs, -12, dir);
//
//		//エクスポートCSVファイルライターの生成
//		CSVWriter csvWriter =
//			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filePath), "windows-31J" ), ',');
//
//		List<Map<String, String>> dataList = this.hmma021M0Logic.salesStaffDao.selectStaffSales(
//				this.hansokuUserDto.getCompanyCd(),						// 企業コード
//				GrDate.timestampToStr(startTs, "yyyyMM"),				// カレンダー指定月
//				GrDate.timestampToStr(endTs, "yyyyMMdd"),				// カレンダー指定月(月末)
//				GrDate.timestampToStr(forMonthsAgo, "yyyyMMdd"));		// カレンダー指定月より4ヶ月前の1日
//
//		// 出力行初期化
//		List<String> tmpLine = new ArrayList<String>();
//
//		// ヘッダー部作成
//		createStaffSalesHeader(csvWriter, tmpLine);
//
//		// データ部作成
//		createStaffSalesData(csvWriter, tmpLine, dataList);
//
//		if( null != csvWriter ) {
//			csvWriter.flush();
//			csvWriter.close();	//エクスポートCSVファイルのクローズ
//		}
//		return filePath;
//	}
//
//	/**
//	 * 過去ファイルの削除(スタッフ別売上専用集計)
//	 * @param startTs
//	 * @param pastMonths
//	 * @param dir
//	 * @throws IOException
//	 */
//	private void deletePastFiles(Timestamp startTs, int pastMonths, String dir) throws IOException {
//		// 指定した月数前の日付を取得
//		Timestamp aYearAgo = GrDate.addMonthTs(startTs, pastMonths);
//
//		// 削除対象のファイルが格納されているディレクトリ
//		File rootDir = new File(dir);
//		// 対象ディレクトリからファイルの一覧を取得
//		File[] files = rootDir.listFiles();
//
//		for (File tmpFile : files) {
//			// ファイル名に設定されているYYYYMMが指定月数より前だったら削除する
//			String fileNameYearMonth = tmpFile.getName().split("_")[1]; // 拡張子付き
//			fileNameYearMonth = GrStr.substring(fileNameYearMonth, 0, fileNameYearMonth.lastIndexOf("."));
//
//			if (Integer.parseInt(fileNameYearMonth) < Integer.parseInt(GrDate.timestampToStr(aYearAgo, "yyyyMM"))) {
//				GrFile.del(tmpFile.getAbsolutePath());
//			}
//		}
//	}
//
//	/**
//	 * ヘッダー部作成(スタッフ別売上専用集計)
//	 * @param csvWriter
//	 * @param tmpLine
//	 */
//	private void createStaffSalesHeader(CSVWriter csvWriter, List<String> tmpLine) {
//		// 1行分初期化
//		tmpLine.clear();
//		// 1行データ作成
//		tmpLine.add("店舗名");
//		tmpLine.add("スタッフ名");
//		tmpLine.add("売上金額");
//		// 1行出力
//		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
//	}
//
//	/**
//	 * データ部作成(スタッフ別売上専用集計)
//	 * @param csvWriter
//	 * @param tmpLine
//	 * @param dataList
//	 */
//	private void createStaffSalesData(CSVWriter csvWriter, List<String> tmpLine, List<Map<String, String>> dataList) {
//		for (Map<String, String> map : dataList) {
//			// 1行分初期化
//			tmpLine.clear();
//			// 1行データ作成
//			tmpLine.add(map.get("officename"));
//			tmpLine.add(map.get("hauserid"));
//			tmpLine.add(String.valueOf(GrNumeric.n2z(map.get("proceeds"))));
//			// 1行出力
//			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
//		}
//	}

	/**
	 * ファイルダウンロード
	 * @param filePath
	 */
	private void downloadFile(String filePath) {
		final File file = new File(filePath);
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
	 * 専用帳票のTop画面にカレンダーを表示するかどうかを判断する
	 * @return trueの場合、カレンダーを表示する
	 */
	public boolean isEnabledCalendar() {
		boolean result = true;
		result &= !isCustomizeExpand(); // EXPAND様用画面ではカレンダーを表示しない
		result &= !isCustomizeRinx(); // Rinx様用画面ではカレンダーを表示しない
		return result;
	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * 新規管理表画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M7() {
		this.year = null;
		this.month = null;
		return super.doHmma021M7();
	}

	/**
	 * 追加表画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M8() {
		this.year = null;
		this.month = null;
		return super.doHmma021M8();
	}

	/**
	 * 日報画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021M9() {
		this.year = null;
		this.month = null;
		return super.doHmma021M9();
	}

	/**
	 * 月報画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021MA() {
		this.year = null;
		this.month = null;
		return super.doHmma021MA();
	}

	/**
	 * 集計表出力画面へ遷移
	 * @return
	 */
	public Class<?> doHmma021MB() {
		this.year = null;
		this.month = null;
		return super.doHmma021MB();
	}
}
