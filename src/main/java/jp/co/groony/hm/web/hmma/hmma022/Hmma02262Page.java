package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 継続率表－月別ページクラス
 */
public class Hmma02262Page extends Hmma022Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private final String PAGE_ID = "hmma_hmma022_hmma02262";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 開始年月
	 */
	@SubapplicationScope
	@Required(target="doAnalysis")
	@TimestampConverter(pattern="yyyy/MM",target="doAnalysis")
	public Date startDate02262;
	/**
	 * 継続率表リスト
	 */
	@PageScope
	public List<Hmma02262Dto> continueRateTableItems;
	/**
	 * 継続率表インデックス
	 */
	@PageScope
	public Integer continueRateTableIndex;
	/**
	 * 期間（何ヶ月）
	 */
	@PageScope
	@NumberConverter(pattern="00ヶ月")
	public Integer months;
	/**
	 * 初来店月
	 */
	@PageScope
	public Date firstVisitMonth;
	/**
	 * 初来店者（人数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer firstVisitors;	
	/**
	 * 開始年月
	 */
	@PageScope
	public Date startDate;
	/**
	 * 終了年月
	 */
	@PageScope
	public Date endDate;
	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;
	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd(E)")
	public Date reportDate;
	/**
	 * 継続率月リスト
	 */
	@PageScope
	public List<Hmma02262MonthsDto> continueVisitMonthItems;
	/**
	 * 継続率月インデックス
	 */
	@PageScope
	public Integer continueVisitMonthIndex;
	/**
	 * 継続来店月
	 */
	@PageScope
	public Date continueVisitMonth;
	/**
	 * 継続率リスト
	 */
	@PageScope
	public List<Hmma02262MonthsDto> continueRateItems;
	/**
	 * 継続率インデックス
	 */
	@PageScope
	public Integer continueRateIndex;
	/**
	 * 継続率
	 */
	@PageScope
	public Float continueRate;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;
	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer OfficeCd;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02262Logic hmma02262Logic;

	/*----------------------------------------------*/
	/* PDF印刷 */
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/**
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd()) {
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		//開始年月日設定
		if (this.startDate02262 == null) {
			this.startDate02262 = GrDate.strToDate3(GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(), - 11), "yyyy/MM/01"), "yyyy/MM/dd");
		}
		
		this.createContinuationRateTable();
		
		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws ParseException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//店舗グループ名設定
		this.setTenpoGroupName();

		return null;
	}

	/**
	 * 分析
	 * @return
	 */
	public Class<?> doAnalysis(){
		this.createContinuationRateTable();
		return null;
	}

	/**
	 * 継続率表作成
	 */
	private void createContinuationRateTable() {
		//開始年月日
		try {
			this.startDate = GrDate.strToDate(GrDate.dateToStr(this.startDate02262, "yyyy-MM-dd"));
		} catch (ParseException e1) {
			e1.printStackTrace();
			throw new SRuntimeException("Eapp0001");
		}
		//終了年月日
		this.endDate = GrDate.addMonth(this.startDate, 11);
		//報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		//作成日
		this.reportDate = GrDate.getSysDate();

		this.OfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		List<Hmma02262FirstVisitorsTempDto> firstVisitorsTempList = null;
		List<Hmma02262ContinueVisitorsTempDto> continueVisitorsTempList = null;
		try {
			this.hmma02262Logic.createContinuationTemp(this.hansokuUserDto.getCompanyCd(), this.OfficeCd, this.startDate, this.endDate);
			firstVisitorsTempList = this.hmma02262Logic.getFirstVisitorsTempList(this.hansokuUserDto.getCompanyCd(), this.OfficeCd);
			continueVisitorsTempList = this.hmma02262Logic.getContinueVisitorsTempList(this.hansokuUserDto.getCompanyCd(), this.OfficeCd);
		} finally {
			this.hmma02262Logic.deleteFirstVisitorsTempList();
			this.hmma02262Logic.deleteContinueVisitorsTempList();
		}

		Date currenttDate = (Date)this.startDate.clone();
		Date currenttDate2 = null;

		//見出し行の継続来店日を設定
		this.continueVisitMonthItems = new ArrayList<Hmma02262MonthsDto>();
 		Hmma02262MonthsDto continueVisitWeekDto = null;

 		this.continueRateTableItems = new ArrayList<Hmma02262Dto>();
		Hmma02262Dto continueRateTableDto = null;

 		List<Hmma02262MonthsDto> continueRateList = null;
 		Hmma02262MonthsDto continueRateDto = null;
 
		Hmma02262FirstVisitorsTempDto firstVisitorsTempDto = null;
		Hmma02262ContinueVisitorsTempDto continueVisitorsTempDto = null;

		Integer months = 0;
		while (currenttDate.compareTo(this.endDate) <= 0) {
			//見出し行の継続来店日を設定
			if (months > 0) {
				continueVisitWeekDto = new Hmma02262MonthsDto();
				continueVisitWeekDto.setContinueVisitMonth(currenttDate);
				this.continueVisitMonthItems.add(continueVisitWeekDto);
			}
			firstVisitorsTempDto = null;
			for (Hmma02262FirstVisitorsTempDto fvtDto: firstVisitorsTempList) {
				if (currenttDate.compareTo(fvtDto.getFirstVisitMonth()) == 0) {
					firstVisitorsTempDto = fvtDto;
					break;
				}
			}
			continueRateTableDto = new Hmma02262Dto();
			months++;
			//期間
			continueRateTableDto.setMonths(months);
			//初来店月
			continueRateTableDto.setFirstVisitMonth(currenttDate);
			//初来店者
			if (firstVisitorsTempDto != null) {
				continueRateTableDto.setFirstVisitors(firstVisitorsTempDto.getFirstVisitors());
			} else {
				continueRateTableDto.setFirstVisitors(0);
			}

			continueRateList = new ArrayList<Hmma02262MonthsDto>();
			currenttDate2 = GrDate.addMonth(this.startDate, 1);
			firstVisitors = 0;
			while (currenttDate2.compareTo(this.endDate) <= 0) {
				continueRateDto = new Hmma02262MonthsDto();
				//継続来店月
				continueRateDto.setContinueVisitMonth(currenttDate2);
				if (currenttDate.compareTo(currenttDate2) < 0) {
					continueVisitorsTempDto = null;
					for (Hmma02262ContinueVisitorsTempDto cvtDto: continueVisitorsTempList) {
						if (currenttDate.compareTo(cvtDto.getFirstVisitMonth()) == 0 && currenttDate2.compareTo(cvtDto.getContinueVisitMonth()) == 0) {
							continueVisitorsTempDto = cvtDto;
							//初来店月
							continueRateDto.setFirstVisitMonth(continueVisitorsTempDto.getFirstVisitMonth());
							break;
						}
					}
					//継続率
					if (continueVisitorsTempDto != null && continueVisitorsTempDto.getContinueVisitors() != null
							&& continueVisitorsTempDto.getFirstVisitors() != null && continueVisitorsTempDto.getFirstVisitors() != 0) {
						float fV = continueVisitorsTempDto.getFirstVisitors().floatValue();
						float cV = continueVisitorsTempDto.getContinueVisitors().floatValue();
						continueRateDto.setContinueRate(cV * 100 / fV);						
					} else {
						continueRateDto.setContinueRate(0F);						
					}
				}
				continueRateList.add(continueRateDto);
				currenttDate2 = GrDate.addMonth(currenttDate2, 1);
			}
			continueRateTableDto.setContinueRateItems(continueRateList);	//継続率リスト
			this.continueRateTableItems.add(continueRateTableDto);
			currenttDate = GrDate.addMonth(currenttDate, 1);
		}

	}

	/**
	 * RFM分析への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 店舗切替で店舗選択したとき
	 * @return
	 */
	public Class doSelectTenpoGroup() {
		this.createContinuationRateTable();
		return null;		
	}

	/**
	 * CSV出力
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException {
		this.createContinuationRateTable();
		this.exportCSV(this.tmpFolder);
	}

	/**
	 * CSV出力処理
	 * @param tmpFolder
	 * @throws IOException 
	 */
	private void exportCSV(String tmpFolder) throws IOException {

		this.createExportFile(tmpFolder);

		if (this.continueRateTableItems == null || this.continueRateTableItems.size() <= 0) {
			return;
		}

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

	private void createExportFile(String tmpFolder) throws IOException {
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
		ttmpLine.add("期間");
		ttmpLine.add("初来店月");
		ttmpLine.add("初来店者");
		for( Hmma02262MonthsDto dto : this.continueVisitMonthItems ) {
			//継続来店日
			ttmpLine.add(GrDate.dateToStr(dto.getContinueVisitMonth(), "yyyy年MM月"));			
		}

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( Hmma02262Dto dto : this.continueRateTableItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			//期間
			tmpLine.add(String.format("%02dヶ月", dto.getMonths()));

			// 初来店日
			tmpLine.add(GrDate.dateToStr(dto.getFirstVisitMonth(), "yyyy年MM月"));
			// 初来店者
			tmpLine.add(String.valueOf(dto.getFirstVisitors()) + "人");
			
			for( Hmma02262MonthsDto dto2 : dto.getContinueRateItems() ) {
				//継続率
				if (dto2.getContinueRate() == null) {
					tmpLine.add("－");					
				} else {
					tmpLine.add(String.format("%.1f", dto2.getContinueRate()) + "%");
				}
			}

			// CSV出力
			csvWriter.writeNext( tmpLine.toArray( new String[0] ) );
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * PDF出力
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		this.createContinuationRateTable();

		if (this.continueRateTableItems == null || this.continueRateTableItems.size() <= 0) {
			return null;
		}

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		String outputDate = GrDate.dateToStr(this.startDate, "yyyy年MM月") + "～" + GrDate.dateToStr(this.endDate, "yyyy年MM月");

		//pdfデータ生成
		hmma02262Logic.createPdf("継続率表　月別\n（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName, outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd(E)"), continueVisitMonthItems, continueRateTableItems);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ										*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 分析期間 の開始年月日を書式yyyy/MM/ddで出力
	 * @return
	 */
	public String getStartDateDisp() {
		return GrDate.dateToStr(this.startDate, "yyyy/MM");
	}

	/**
	 * 分析期間 の終了年月日を書式yyyy/MM/ddで出力
	 * @return
	 */
	public String getEndDateDisp() {
		return GrDate.dateToStr(this.endDate, "yyyy/MM");
	}

	/**
	 * 継続率表の行を偶数行だけ色を変更
	 * @return
	 */
	public String getContinueRateTableRowStyleClass() {
		String ret = "";
		if(( this.continueRateTableIndex + 1) % 2 == 0) ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 継続率表の期間を書式MM月 週で出力
	 * @return
	 */
	public String getWeekDisp() {
		return String.format("00ヶ月", this.months);
	}

	/**
	 * 継続率表の初来店週の年月日を書式yyyy年MM月dd～yyyy年MM月dd日で出力
	 * @return
	 */
	public String getFirstVisitMonthDisp() {
		String dispFormat  = "";
		if (continueRateTableIndex > 0) {
			Hmma02262Dto continueRateTableDto = this.continueRateTableItems.get(continueRateTableIndex -1);
			if (!GrDate.dateToStr(continueRateTableDto.getFirstVisitMonth(), "yyyy").equals(GrDate.dateToStr(firstVisitMonth, "yyyy"))) {
				dispFormat += "yyyy年";				
			}
			dispFormat += "MM月";				
		} else {
			dispFormat = "yyyy年MM月";
		}
		return GrDate.dateToStr(this.firstVisitMonth, dispFormat);
	}

	/**
	 * 継続率表の継続来店週の年月日を書式yyyy年MM月dd～yyyy年MM月dd日で出力
	 * @return
	 */
	public String getContinueVisitMonthDisp() {
		String dispFormat  = "";
		if (continueVisitMonthIndex > 0) {
			Hmma02262MonthsDto continueVisitDateDto = this.continueVisitMonthItems.get(continueVisitMonthIndex -1);
			if (!GrDate.dateToStr(continueVisitDateDto.getContinueVisitMonth(), "yyyy").equals(GrDate.dateToStr(continueVisitMonth, "yyyy"))) {
				dispFormat += "yyyy年";				
			}
			dispFormat += "'<br/>'MM月";				
		} else {
			dispFormat = "yyyy年'<br/>'MM月";
		}
		return GrDate.dateToStr(this.continueVisitMonth, dispFormat);
	}
	
	/**
	 * 初来店者（人数）を出力
	 * te-conditionsが肥大化するのでダイナミックプロパティにしないでタグを直接書き出す。
	 * @return
	 */
	public String getFirstVisitorsDisp() {
		if (this.firstVisitors == null) {
			return "－";
		}
		if (this.firstVisitors == 0) {
			return "0<span class=\"mTani\">人</span>";			
		}
		return "<a onclick=\"openFirstVisitorsDialog(" + this.OfficeCd + "," + GrDate.dateToStr(this.firstVisitMonth, "yyyyMMdd") + ");\">" 
				+ String.valueOf(this.firstVisitors) + "<span class=\"mTani\">人</span></a>";		
	}
	/**
	 * 継続率を小数点第一位未満四捨五入して出力
	 * @return
	 */
	public String getContinueRateDisp() {
		if (this.continueRate == null) {
			return "－";
		}
		if (this.continueRate == 0) {
			return "0.0<span class=\"mTani\">%</span>";			
		}
		return "<a onclick=\"openContinueVisitorsDialog(" + this.OfficeCd + "," + GrDate.dateToStr(this.firstVisitMonth, "yyyyMM")
		 	+ "," + GrDate.dateToStr(this.continueVisitMonth, "yyyyMM") + ");\">"
			+ String.format("%.1f", this.continueRate) + "<span class=\"mTani\">%</span></a>";
	}
}