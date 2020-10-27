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
 * 継続率表－日別ページクラス
 */
public class Hmma02260Page extends Hmma022Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private final String PAGE_ID = "hmma_hmma022_hmma02260";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 開始年月日
	 */
	@SubapplicationScope
	@Required(target="doAnalysis")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doAnalysis")
	public Date startDate02260;
	/**
	 * 分析期間
	 */
	@SubapplicationScope
	@Required(target="doAnalysis")
	public Integer analysisPeriod02260;
	/**
	 * 継続率表リスト
	 */
	@PageScope
	public List<Hmma02260Dto> continueRateTableItems;
	/**
	 * 継続率表インデックス
	 */
	@PageScope
	public Integer continueRateTableIndex;
	/**
	 * 期間（何日目）
	 */
	@PageScope
	@NumberConverter(pattern="00日")
	public Integer days;
	/**
	 * 初来店日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日（E）")
	public Date firstVisitDate;
	/**
	 * 初来店者（人数）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public Integer firstVisitors;	
	/**
	 * 開始年月日
	 */
	@PageScope
	public Date startDate;
	/**
	 * 終了年月日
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
	 * 継続率年月日リスト
	 */
	@PageScope
	public List<Hmma02260DaysDto> continueVisitDateItems;
	/**
	 * 継続率年月日インデックス
	 */
	@PageScope
	public Integer continueVisitDateIndex;
	/**
	 * 継続来店日
	 */
	@PageScope
	public Date continueVisitDate;
	/**
	 * 継続率リスト
	 */
	@PageScope
	public List<Hmma02260DaysDto> continueRateItems;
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
	public transient Hmma02260Logic hmma02260Logic;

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

		//分析期間設定
		if (this.analysisPeriod02260 == null) {
			this.analysisPeriod02260 = 90;	//90日
		}

		//開始年月日設定
		if (this.startDate02260 == null) {
			this.startDate02260 = GrDate.addDate(GrDate.getSysDate(), - this.analysisPeriod02260 + 1);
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
			this.startDate = GrDate.strToDate(GrDate.dateToStr(this.startDate02260, "yyyy-MM-dd"));
		} catch (ParseException e1) {
			e1.printStackTrace();
			throw new SRuntimeException("Eapp0001");
		}
		//終了年月日
		this.endDate = GrDate.addDate(this.startDate, this.analysisPeriod02260 - 1);
		//報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		//作成日
		this.reportDate = GrDate.getSysDate();

		this.OfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		List<Hmma02260FirstVisitorsTempDto> firstVisitorsTempList = null;
		List<Hmma02260ContinueVisitorsTempDto> continueVisitorsTempList = null;
		try {
			this.hmma02260Logic.createContinuationTemp(this.hansokuUserDto.getCompanyCd(), this.OfficeCd, this.startDate, this.endDate);
			firstVisitorsTempList = this.hmma02260Logic.getFirstVisitorsTempList(this.hansokuUserDto.getCompanyCd(), this.OfficeCd);
			continueVisitorsTempList = this.hmma02260Logic.getContinueVisitorsTempList(this.hansokuUserDto.getCompanyCd(), this.OfficeCd);
		} finally {
			this.hmma02260Logic.deleteFirstVisitorsTempList();
			this.hmma02260Logic.deleteContinueVisitorsTempList();
		}
		
		Date currenttDate = null;;
		try {
			currenttDate = GrDate.strToDate(GrDate.dateToStr(this.startDate02260, "yyyy-MM-dd"));
		} catch (ParseException e) {
			e.printStackTrace();
			throw new SRuntimeException("Eapp0001");
		}
		Date currenttDate2 = null;

 		this.continueRateTableItems = new ArrayList<Hmma02260Dto>();
		Hmma02260Dto continueRateTableDto = null;

		this.continueVisitDateItems = new ArrayList<Hmma02260DaysDto>();
 		Hmma02260DaysDto continueVisitDateDto = null;

 		List<Hmma02260DaysDto> continueRateList = null;
 		Hmma02260DaysDto continueRateDto = null;

		Hmma02260FirstVisitorsTempDto firstVisitorsTempDto = null;
		Hmma02260ContinueVisitorsTempDto continueVisitorsTempDto = null;
 
		Integer days = 0;
		while (currenttDate.compareTo(this.endDate) <= 0) {
			//見出し行の継続来店日を設定
			if (days > 0) {
				continueVisitDateDto = new Hmma02260DaysDto();
				continueVisitDateDto.setContinueVisitDate(currenttDate);
				this.continueVisitDateItems.add(continueVisitDateDto);
			}
			firstVisitorsTempDto = null;
			for (Hmma02260FirstVisitorsTempDto fvtDto: firstVisitorsTempList) {
				if (currenttDate.compareTo(fvtDto.getFirstVisitDate()) == 0) {
					firstVisitorsTempDto = fvtDto;
					break;
				}
			}
			continueRateTableDto = new Hmma02260Dto();
			days++;
			//期間
			continueRateTableDto.setDays(days);
			//初来店日
			continueRateTableDto.setFirstVisitDate(currenttDate);
			//初来店者
			if (firstVisitorsTempDto != null) {
				continueRateTableDto.setFirstVisitors(firstVisitorsTempDto.getFirstVisitors());
			} else {
				continueRateTableDto.setFirstVisitors(0);
			}

			continueRateList = new ArrayList<Hmma02260DaysDto>();
			try {
				currenttDate2 = GrDate.addDate(GrDate.strToDate(GrDate.dateToStr(this.startDate02260, "yyyy-MM-dd")), 1);
			} catch (ParseException e) {
				e.printStackTrace();
				throw new SRuntimeException("Eapp0001");
			}
			firstVisitors = 0;
			while (currenttDate2.compareTo(this.endDate) <= 0) {
				continueRateDto = new Hmma02260DaysDto();
				//継続来店日
				continueRateDto.setContinueVisitDate(currenttDate2);
				if (currenttDate.compareTo(currenttDate2) < 0) {
					continueVisitorsTempDto = null;
					for (Hmma02260ContinueVisitorsTempDto cvtDto: continueVisitorsTempList) {
						if (currenttDate.compareTo(cvtDto.getFirstVisitDate()) == 0 && currenttDate2.compareTo(cvtDto.getContinueVisitDate()) == 0) {
							continueVisitorsTempDto = cvtDto;
							continueRateDto.setFirstVisitDate(continueVisitorsTempDto.getFirstVisitDate());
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
				currenttDate2 = GrDate.addDate(currenttDate2, 1);
			}
			continueRateTableDto.setContinueRateItems(continueRateList);	//継続率リスト
			this.continueRateTableItems.add(continueRateTableDto);
			currenttDate = GrDate.addDate(currenttDate, 1);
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
		ttmpLine.add("初来店日");
		ttmpLine.add("初来店者");
		for( Hmma02260DaysDto dto : this.continueVisitDateItems ) {
			//継続来店日
			ttmpLine.add(GrDate.dateToStr(dto.getContinueVisitDate(), "yyyy年MM月dd日（E）"));			
		}

		// CSV出力
		csvWriter.writeNext( ttmpLine.toArray( new String[0] ) );

		List<String> tmpLine = null;

		for( Hmma02260Dto dto : this.continueRateTableItems ) {

			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			tmpLine = new ArrayList<String>();	//1行

			// 期間
			tmpLine.add(String.format("%02d日", dto.getDays()));
			// 初来店日
			tmpLine.add(GrDate.dateToStr(dto.getFirstVisitDate(), "yyyy年MM月dd日（E）"));
			// 初来店者
			tmpLine.add(String.valueOf(dto.getFirstVisitors()) + "人");
			
			for( Hmma02260DaysDto dto2 : dto.getContinueRateItems() ) {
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

		String outputDate = GrDate.dateToStr(this.startDate, "yyyy年MM月dd日（E）") + "～" + GrDate.dateToStr(this.endDate, "yyyy年MM月dd日（E）");

		//pdfデータ生成
		hmma02260Logic.createPdf("継続率表　日別\n（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName, outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd(E)"), continueVisitDateItems, continueRateTableItems);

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
		return GrDate.dateToStr(this.startDate, "yyyy/MM/dd");
	}

	/**
	 * 分析期間 の終了年月日を書式yyyy/MM/ddで出力
	 * @return
	 */
	public String getEndDateDisp() {
		return GrDate.dateToStr(this.endDate, "yyyy/MM/dd");
	}

	/**
	 * 分析期間 の開始年月日を曜日(書式E)だけで出力
	 * @return
	 */
	public String getStartDateWeekDisp() {
		return GrDate.dateToStr(this.startDate, "E");
	}

	/**
	 * 分析期間 の終了年月日を曜日(書式E)だけで出力
	 * @return
	 */
	public String getEndDateWeekDisp() {
		return GrDate.dateToStr(this.endDate, "E");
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
	 * 継続率表の初来店年月日を書式yyyy年MM月dd日で出力
	 * 上隣と年月が同じ場合は年月を表示しない。
	 * @return
	 */
	public String getFirstVisitDateDisp() {
		String dispFormat  = "";
		if (continueRateTableIndex > 0) {
			Hmma02260Dto continueRateTableDto = this.continueRateTableItems.get(continueRateTableIndex -1);
			if (!GrDate.dateToStr(continueRateTableDto.getFirstVisitDate(), "yyyy").equals(GrDate.dateToStr(firstVisitDate, "yyyy"))) {
				dispFormat += "yyyy年";				
			}
			if (!GrDate.dateToStr(continueRateTableDto.getFirstVisitDate(), "MM").equals(GrDate.dateToStr(firstVisitDate, "MM"))) {
				dispFormat += "MM月";				
			}
			dispFormat += "dd日（E）";
		} else {
			dispFormat = "yyyy年MM月dd日（E）";
		}
		return GrDate.dateToStr(this.firstVisitDate, dispFormat);
	}

	/**
	 * 継続率表の継続来店年月日を書式yyyy年MM月dd日で出力
	 * 左隣と年月が同じ場合は年月を表示しない。
	 * @return
	 */
	public String getContinueVisitDateDisp() {
		String dispFormat  = "";
		if (continueVisitDateIndex > 0) {
			Hmma02260DaysDto continueVisitDateDto = this.continueVisitDateItems.get(continueVisitDateIndex -1);
			if (!GrDate.dateToStr(continueVisitDateDto.getContinueVisitDate(), "yyyy").equals(GrDate.dateToStr(continueVisitDate, "yyyy"))) {
				dispFormat += "yyyy年";				
			}
			if (!GrDate.dateToStr(continueVisitDateDto.getContinueVisitDate(), "MM").equals(GrDate.dateToStr(continueVisitDate, "MM"))) {
				dispFormat += "'<br/>'MM月'<br/>'";				
			} else {
				dispFormat += "'<br/><br/>'";				
			}
			dispFormat += "dd日'<br/>'（E）";
		} else {
			dispFormat = "yyyy年'<br/>'MM月'<br/>'dd日'<br/>'（E）";
		}
		return GrDate.dateToStr(this.continueVisitDate, dispFormat);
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
		return "<a onclick=\"openFirstVisitorsDialog(" + this.OfficeCd + "," + GrDate.dateToStr(this.firstVisitDate, "yyyyMMdd") + ");\">"
		+ String.valueOf(this.firstVisitors) + "<span class=\"mTani\">人</span></a>";		
	}

	/**
	 * 継続率を小数点第一位未満四捨五入して出力
	 * te-conditionsが肥大化するのでダイナミックプロパティにしないでタグを直接書き出す。
	 * @return
	 */
	public String getContinueRateDisp() {
		if (this.continueRate == null) {
			return "－";
		}
		if (this.continueRate == 0) {
			return "0.0<span class=\"mTani\">%</span>";			
		}
		return "<a onclick=\"openContinueVisitorsDialog(" + this.OfficeCd + "," + GrDate.dateToStr(this.firstVisitDate, "yyyyMMdd")
			+ "," + GrDate.dateToStr(this.continueVisitDate, "yyyyMMdd") + ");\">"
			+ String.format("%.1f", this.continueRate) + "<span class=\"mTani\">%</span></a>";
	}
}