/**
 * 売上管理
 * 集計帳票 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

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

/**
 * 集計帳票 担当別 画面
 *
 * @author abe
 *
 */
public class Hmma021D9Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021D9";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021D9Logic hmma021D9Logic;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/* Add start n.sinki */
	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean monthlySelected;
	/* Add end n.sinki */

	/**
	 * データ検索フラグ(検索を行っていない場合は false)
	 */
	@PageScope
	public boolean searchDataFlag;

	/**
	 * 店舗切替
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 担当者選択フラグ
	 */
	@PageScope
	public boolean haUserListSelected;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> schHaUserIdItems;

	/**
	 * 担当者
	 */
	@SubapplicationScope
	public String schHaUserId;

	/**
	 * 氏名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 職種
	 */
	@PageScope
	public String haUserRoleName;

	/*----------------------------------------------*/
	/* 検索条件										*/
	/*----------------------------------------------*/
	/**
	 * 店舗グループコード(Hmma021Page にて定義)
	 */
//	@SubapplicationScope
//	public String schTenpoGroup;

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta_2;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd_3;

	/**
	 * 出力開始日の曜日
	 */
	@PageScope
	public String stratWeekCd;

	/**
	 * 出力終了日の曜日
	 */
	@PageScope
	public String endWeekCd;

	/*----------------------------------------------*/
	/* PDF印刷										*/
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

	/*----------------------------------------------*/
	/* CSVエクスポート								*/
	/*----------------------------------------------*/
	/**
	 * CSVエクスポート時にtrue
	 */
	@PageScope
	public boolean csvExportFlg = false;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 集計データ
	 */
	@PageScope
	public List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems;

	/**
	 * 集計データインデックス
	 */
	@PageScope
	public Integer salReportTotalUpDtoIndex;

	/**
	 * 合計値
	 */
	@PageScope
	public SalesReportTotalUpDataDto totalReportDto;

	/**
	 * 合計値 施術時間
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalWorkingMins;
	/**
	 * 合計値 商品合計金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalGoodsDiscountSubtotal;
	/**
	 * 合計値 会計割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalDiscountAll;
	/**
	 * 合計値 売上金額[利用チャージ]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSaleProceedsCharge;
	/**
	 * 合計値 売上金額 - 売上金額[利用チャージ]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalSaleProceeds;
	/**
	 * 合計値 消費税額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalConsumptionTax;
	/**
	 * 合計値 コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalCourseUsed;
	
	/**
	 * 合計値 月会費利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long totalMonthlyUsed;

	/*----------------------------------------------*/
	/* Teeda用変数									*/
	/*----------------------------------------------*/
	/**
	 * salReportTotalUpDto
	 */
	@PageScope
	public SalesReportTotalUpDto salReportTotalUpDto;
//	/**
//	 * 店舗名
//	 */
//	@PageScope
//	public String of_name;
	/**
	 * 売上日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp sal_sales_date;
//	/**
//	 * 会員番号
//	 */
//	@PageScope
//	public String sal_kaiin_no;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kya_name;
//	/**
//	 * 社販
//	 */
//	@PageScope
//	public Boolean sal_company_sales_flag;
	/**
	 * 商品合計金額(小計)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_goods_discount_subtotal;
	/**
	 * 割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_discount_all;
	/**
	 * 売上金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sale_proceeds_charge;
	/**
	 * 売上金額 - 売上金額[利用チャージ]
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_sale_proceeds;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_course_used;
	/**
	 * 月額チケットを利用する
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_monthly_used;
	/**
	 * 施術時間
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sal_working_mins;
	/**
	 * 指名
	 */
	@PageScope
	public String sal_nominate_flg_name;
//	/**
//	 * 担当者
//	 */
//	@PageScope
//	public String sal_ha_user_name;
//	/**
//	 * 消費税額
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0;▲#,##0")
//	public Long sal_consumption_tax;
	/**
	 * 商品ごと施術時間(スタッフ売上 施術時間)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long sad_working_mins;

	/**
	 * 商品 List
	 */
	@PageScope
	public List<SalesReportTotalUpGoodsDto> salReportTotalUpGoodsDtoItems;
	/**
	 * salReportTotalUpGoodsDto Index
	 */
	@PageScope
	public Integer salReportTotalUpGoodsDtoIndex;
	/**
	 * SalesReportTotalUpGoodsDto
	 */
	@PageScope
	public SalesReportTotalUpGoodsDto salReportTotalUpGoodsDto;
	/**
	 * 商品名
	 */
	@PageScope
	public String sad_goods_name;
	/**
	 * 回目 + ". " + 販売時施術名称
	 */
	@PageScope
	public String sales_round_no_ctd_name;
	/**
	 * 数量
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_amount;


	/**
	 * 商品ごと技術/店販
	 */
	@PageScope
	public String gds_sales_kbn_name;

	/**
	 * 価格
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_price;
//	/**
//	 * 商品割引
//	 */
//	@PageScope
//	@NumberConverter(pattern="#,##0;▲#,##0")
//	public Integer sad_discount_all;
	/**
	 * 商品合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_goods_total;
	/**
	 * コースチケット利用
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_course_used;
	/**
	 * 月額チケットを利用する
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_monthly_used;

	/**
	 * 商品ごと単価
	 */
	@PageScope
	public String gds_unit_price;

	// 前受け機能対応にて追加（項目追加）

	/**
	 * 商品ごと割引
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_discount;

	/**
	 * 商品ごと商品売上
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer sad_proceeds;

	/**
	 * 組番号
	 */
	@PageScope
	public Integer salGroupNo;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;

	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	public Date reportDate;

	/**
	 * 作成日の曜日
	 */
	@PageScope
	public String reportWeekDsp;

	/**
	 * 単独店舗判定フラグ(店舗グループはfalse)
	 */
	@PageScope
	public boolean shopJudgment;



	/*----------------------------------------------*/
	/* メソッド 									*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<?> initialize() throws IOException, Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			// role_item_mapping に画面データ 登録必須
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//店舗グループセット
		this.initTenpoGroup(false);

		// 日付引継ぎ処理
		this.analyzeEnd_3 = this.analyzeEnd;

//		if(null == this.analyzeSta || null == this.analyzeEnd) {
//			// 出力対象月の開始、終了日付を生成 param_mastから Default値の取得
//			int startDayAgo = -6;	// Defaultは6日前
//			String daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021D9.report.start.day");
//			if(null != daysValue) {
//				startDayAgo = Integer.parseInt(daysValue);
//			}
//			int ouputDays = 6;	// Defaultは6日前から当日までの1週間
//			daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021D9.report.end.days" );
//			if(null != daysValue) {
//				ouputDays = Integer.parseInt(daysValue);
//			}
//			Calendar stCal = Calendar.getInstance();
//			stCal.add(Calendar.DATE, startDayAgo);	// 出力開始日
//			Calendar edCal = (Calendar)stCal.clone();
//			edCal.add(Calendar.DATE, ouputDays);	// 出力終了日 = 出力開始日 + 期間日数
//
//			this.analyzeSta = GrDate.rdownTimestamp(GrDate.calendarToTimestamp(stCal), "HOUR");
//			this.analyzeEnd = GrDate.rdownTimestamp(GrDate.calendarToTimestamp(edCal), "HOUR");
//		}

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 */
	public Class<?> prerender() {

		this.searchDataFlag = false;

		/* Add start n.shinki 担当別営業報告スタッフ表示 */
		this.schHaUserIdItems = null;
		/* Add end n.shinki 担当別営業報告スタッフ表示 */

		// 店舗切替時処理
		if( true == this.listSelected ){
			// 選択店舗グループ名取得
			if( !GrStr.isBlank(this.schTenpoGroup) )
				this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

			this.schHaUserId = null;
			this.schHaUserIdItems = null;
			this.haUserListSelected = false;
		}

		// 担当者リスト作成
		if(null == this.schHaUserIdItems) {
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.schHaUserIdItems = this.hmma021D9Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(), officeCd, this.analyzeSta, this.analyzeEnd);
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
			int exist=0;
			for ( int i = 0; i < this.schHaUserIdItems.size(); ++i ) {
				//選択されている担当者がリストに存在する場合
				if (this.schHaUserIdItems.get(i).getValue().equals(this.schHaUserId)){
					exist ++;
					break;
				}
			}
			if ( exist == 0 ){
				this.schHaUserId = null;
			}
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
		}

		// PDF印刷、CSVエクスポート以外
		if((true != this.pdfPrintFlg) && (true != this.csvExportFlg)) {
			// 担当者選択 or 出力ボタン押下
			if( (true == this.haUserListSelected) || (null != this.schHaUserId && false == this.haUserListSelected) ) {
				this.doSearch();
				this.searchDataFlag = true;
			}
			this.listSelected = false;
			this.haUserListSelected = false;
		}
		else {
			this.searchDataFlag = true;
		}

		if(true != this.searchDataFlag) {
			// 検索結果クリア
			this.salReportTotalUpDtoItems = null;
			this.totalReportDto = null;
		}

		// 日付引継ぎ処理
		this.kijyunDateStart = new Date(this.analyzeSta.getTime());
		this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		this.analyzeEnd_3 = this.analyzeEnd;
		if(this.analyzeSta_2 == null) {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
		}
		else {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
		}

		return null;
	}

	/**
	 * データ取得作成
	 * @return
	 */
	private void doSearch() {

		if(null == this.schHaUserId)
			return;

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 作成日の曜日
		this.reportWeekDsp = GrDate.getDayOfWeek( this.reportDate );

		// 出力開始日の曜日
		stratWeekCd = GrDate.getDayOfWeek( this.analyzeSta );
		// 出力終了日の曜日
		endWeekCd = GrDate.getDayOfWeek( this.analyzeEnd );

		// 出力期間チェック
		analyzeValidation(this.analyzeSta, this.analyzeEnd);

		// 会社コード
		Integer companyCd = this.hansokuUserDto.getCompanyCd();

		// 店舗コード
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 職種
		this.haUserRoleName = this.hmma021D9Logic.selectUserRoleName(companyCd, this.schHaUserId);

		// 氏名(担当者の氏名)
		this.haUserName = null;
		for(FormListDto userDto : this.schHaUserIdItems) {
			if(this.schHaUserId.equals(userDto.getValue())) {
				this.haUserName = userDto.getLabel();
				break;
			}
		}
		if(null == this.haUserName)
			return;

		this.salReportTotalUpDtoItems = this.hmma021D9Logic.selectSalesReportTotalUpData(companyCd, officeCd, this.schHaUserId, this.analyzeSta, this.analyzeEnd);

		this.totalReportDto = this.hmma021D9Logic.calcTotalUpData(this.salReportTotalUpDtoItems);

		// 合計値 施術時間
		this.totalWorkingMins = this.totalReportDto.getSal_working_mins();
		// 合計値 商品合計金額
		this.totalGoodsDiscountSubtotal = this.totalReportDto.getSal_goods_discount_subtotal();
		// 合計値 会計割引
		this.totalDiscountAll = this.totalReportDto.getSal_discount_all();
		// 合計値 売上金額[利用チャージ]
		this.totalSaleProceedsCharge = this.totalReportDto.getSale_proceeds_charge();
		// 合計値 売上金額 - 売上金額[利用チャージ]
		this.totalSaleProceeds = this.totalReportDto.getSal_sale_proceeds();
		// 合計値 消費税額
		this.totalConsumptionTax = this.totalReportDto.getSal_consumption_tax();
		// 合計値 コースチケット利用
		this.totalCourseUsed = this.totalReportDto.getSal_course_used();
		// 合計値 月会費利用
		this.totalMonthlyUsed = this.totalReportDto.getSal_monthly_used();
	}


	/**
	 * PDF印刷
	 *
	 * @return Class
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.hmma021D9Logic.createPdf( "担当売上報告－会計詳細（" + GrDate.dateToStr( this.analyzeSta, "yyyy/MM/dd") +  "～" + GrDate.dateToStr( this.analyzeEnd, "yyyy/MM/dd") + "）",
										this.tmpFolder,
										this.haUserName,		// 氏名
										this.haUserRoleName,	// 職種
										GrDate.dateToStr( this.analyzeSta, "yyyy/MM/dd") + "(" + this.stratWeekCd + ") ～ " + GrDate.dateToStr( this.analyzeEnd, "yyyy/MM/dd") + "(" + this.endWeekCd + ")",
										this.reportUserName,	// 報告者
										GrDate.dateToStr( this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",	// 作成日
										this.salReportTotalUpDtoItems,
										this.totalReportDto);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		this.csvExportFlg = false;


		this.hmma021D9Logic.createExportFile(this.tmpFolder, this.salReportTotalUpDtoItems, this.totalReportDto);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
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
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();


		this.csvExportFlg = true;
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta,final Timestamp analyzeEnd) {
		// 開始日入力チェック
		if(analyzeSta == null){
			throw new SRuntimeException("Eapp1214");
		}

		// 終了日入力チェック
		if(analyzeEnd == null){
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
		final long staLong = Long.valueOf( staStr );
		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
		final long endLong = Long.valueOf( endStr );
		if( staLong > endLong ) {
			throw new SRuntimeException( "Iapp1215" );
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		final long nowtimeLong = Long.valueOf( nowtimeStr );
		if( endLong > nowtimeLong ) {
			throw new SRuntimeException( "Iapp1216" );
		}

		// param_mastのデータ検索
		int limitDays = 31;		// Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam( null, null, "hmma021D9.report.limit.days");
		if( null != daysValue ) {
			limitDays = Integer.parseInt(daysValue);
		}

		// 開始日付から出力期間の限界の日付を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime( analyzeSta );
		staCal.add(Calendar.DATE, limitDays);
		java.util.Date limitDate = staCal.getTime();
		String limitDateStr = GrDate.dateToStr( limitDate, "yyyyMMdd" );
		long limitDateLong = Long.valueOf( limitDateStr );
		// 出力最大期間を超過している場合は入力エラー
		if( limitDateLong <= endLong ) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add( limitDays );
			throw new SRuntimeException( "Iapp1217", li.toArray() );
		}
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	public boolean isChkSalesRoundNoCtdName() {
		if (this.salReportTotalUpGoodsDtoItems.get(this.salReportTotalUpGoodsDtoIndex).getSales_round_no_ctd_name() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 店舗切り替えボタン表示可否判定
	 * @return true:表示、false:非表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			// 表示
			return true;
		}else{
			// 非表示
			return false;
		}

	}

	/**
	 * レシート番号
	 * @return
	 */
	public String getReceiptNo() {

		SalesReportTotalUpDataDto srtudDto = this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex);
		String receiptNo;
		try {
			if(srtudDto.getSal_group_sales_no() == null) {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSales_no().toString();
			} else {
				receiptNo = srtudDto.getOffice_cd().toString() + "-" + srtudDto.getSal_term_id() + "-" + srtudDto.getSal_group_sales_no().toString();
			}
		} catch (Exception e) {
			receiptNo = "";
		}
		return receiptNo;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return レイアウトファイル名
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 組客会計
	 * @return
	 */
	public boolean isSalesKumikyaku() {

		return this.hmma021D9Logic.isSalesKumikyaku(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));

	}

	/**
	 * 合算会計
	 *
	 * @return
	 */
	public boolean isSalesCombine() {

		return this.hmma021D9Logic.isSalesCombine(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));

	}

	/**
	 * 返品
	 *
	 * @param salReturnedResheetNo
	 * @return
	 */
	public boolean isReturnedSales() {

		return this.hmma021D9Logic.isReturnedSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * 返品レシート番号
	 *
	 * @return
	 */
	public String getReturnedSalesResheetNo() {

		return this.hmma021D9Logic.getReturnedSalesResheetNo(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * コースチケット解約
	 *
	 * @return
	 */
	public boolean isCancelCourseTicketsSales() {

		return this.hmma021D9Logic.isCancelCourseTicketsSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}

	/**
	 * チャージチケット解約
	 *
	 * @return
	 */
	public boolean isCancelChargeTicketsSales() {

		return this.hmma021D9Logic.isCancelChargeTicketsSales(this.salReportTotalUpDtoItems.get(this.salReportTotalUpDtoIndex));
	}
}
