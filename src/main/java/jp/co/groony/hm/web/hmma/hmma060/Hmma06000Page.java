/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma060;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 勤怠管理一覧
 * @author katou
 *
 */
public class Hmma06000Page extends Hmma060Page{

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * スタッフ 性別 スタイル 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 スタイル 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 スタイル その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 年リスト（勤怠管理データ初年度～現年度まで）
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
	 * 検索条件（有効期限年）
	 */
	@SubapplicationScope
	public Integer schLimitDateYear06000;

	/**
	 * 検索条件（有効期限年）
	 */
	@PageScope
	public List<FormListDto> schLimitDateYear06000Items;

	/**
	 * 検索条件（有効期限月）
	 */
	@SubapplicationScope
	public Integer schLimitDateMonth06000;

	/**
	 * 検索条件（有効期限月）
	 */
	@PageScope
	public List<FormListDto> schLimitDateMonth06000Items;

	/**
	 * 所属店舗リスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 勤怠管理一覧のIndex
	 */
	@PageScope
	public int haUserAttendanceIndex;

	/**
	 * 勤怠管理一覧
	 */
	@PageScope
	public List<HaUserAttendanceDto> haUserAttendanceItems;

	/**
	 * 一覧項目（スタッフ名)
	 */
	@PageScope
	public String haUserName;

	/**
	 * 一覧項目（出勤日数）
	 */
	@PageScope
	public String attendanceDays;

	/**
	 * 一覧項目（月間実働時間）
	 */
	@PageScope
	public String workTimeDisp;

	// TODO ：置き換え
	/**
	 * 一覧項目（月間実働時間：時）
	 */
	@PageScope
	public Integer workTimeHourDisp;

	/**
	 * 一覧項目（月間実働時間：分）
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer workTimeMinitusDisp;

	// TODO ：置き換え
	/**
	 * 一覧項目（月間残業時間）
	 */
	@PageScope
	public String overworkTimeDisp;

	/**
	 * 一覧項目（月間残業時間：時）
	 */
	@PageScope
	public Integer overworkTimeHourDisp;

	/**
	 * 一覧項目（月間残業時間：時）
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer overworkTimeMinitusDisp;

	/**
	 * 一覧項目（月間折衝・その他時間）
	 */
	@PageScope
	public String otherTimeDisp;

	/**
	 * 一覧項目（月間折衝・その他時間：時）
	 */
	@PageScope
	public Integer otherTimeHourDisp;

	/**
	 * 一覧項目（月間折衝・その他時間：分）
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer otherTimeMinitusDisp;

	/**
	 * 性別
	 */
	@PageScope
	public String haUserSex;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit06000Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit06000Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	@PageScope
	public Integer customDeemedOvertimeHoursDisp;

	@PageScope
	public Integer customDeemedOvertimeMinutesDisp;

	/**
	 * 勤怠管理DTO
	 */
	@RedirectScope
	public HaUserAttendanceDto targetHaUserAttendanceDto;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 年（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer year4Param;

	/**
	 * 月（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public Integer month4Param;

	/**
	 * 販促ユーザーID（詳細画面パラメータ用）
	 */
	@SubapplicationScope
	public String haUserId4Param;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 表示フラグ
	 */
	@PageScope
	public boolean dispFlg;

	/**
	 * 勤怠管理一覧CSV tempフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page06000;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg06000;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum06000;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg06000;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg06000;

	/**
	 * 前のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevBlockFlg06000;

	/**
	 * 次のブロックへクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextBlockFlg06000;

	/**
	 * 勤怠管理一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum06000;
	/**
	 * 勤怠管理一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType06000;
	/**
	 * 勤怠管理一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit06000;

	/**
	 * monthlyDeemedActualWorkHourDisp
	 */
	@PageScope
	public Integer monthlyDeemedActualWorkHourDisp;

	/**
	 * monthlyDeemedActualWorkMinitusDisp
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer monthlyDeemedActualWorkMinitusDisp;

	/**
	 * actualWorkWithoutDeemedMonthlyHourDisp
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer actualWorkWithoutDeemedMonthlyHourDisp;

	/**
	 * actualWorkWithoutDeemedMonthlyMinitusDisp
	 */
	@PageScope
	public Integer actualWorkWithoutDeemedMonthlyMinitusDisp;

	/**
	 * monthlyOverTimeHourDisp
	 */
	@PageScope
	public Integer monthlyOverTimeHourDisp;

	/**
	 * monthlyOverTimeMinitusDisp
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer  monthlyOverTimeMinitusDisp;

	/**
	 * noOvertimeWithoutMonthHourDisp
	 */
	@PageScope
	public Integer noOvertimeWithoutMonthHourDisp;

	/**
	 * noOvertimeWithoutMonthMinitusDisp
	 */
	@PageScope
	@NumberConverter(pattern="00")
	public Integer noOvertimeWithoutMonthMinitusDisp;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma06000Logic Hmma06000Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma060_hmma06000";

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

		this.blnInitFlg = true;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){

			throw new SRuntimeException("Wapp0015");
		}

		//年リスト取得
		this.yearItems = this.Hmma06000Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));

		//tempフォルダパスの生成（エクスポート用）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" +  File.separator +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, true);
		}

		//比較表作成
		this.search(false);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	public Class<?> prerender() throws NumberFormatException, ParseException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit06000Items)
			this.pageLimit06000Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}

		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page06000 == null ? 0 : this.page06000;
		this.clkPrevFlg = this.clkPrevFlg06000 == null ? false : this.clkPrevFlg06000;
		this.clkNextFlg = this.clkNextFlg06000 == null ? false : this.clkNextFlg06000;
		this.clkPrevBlockFlg = this.clkPrevBlockFlg06000 == null ? false : this.clkPrevBlockFlg06000;
		this.clkNextBlockFlg = this.clkNextBlockFlg06000 == null ? false : this.clkNextBlockFlg06000;
		this.clkLastFlg = this.clkLastFlg06000 == null ? false : this.clkLastFlg06000;
		this.lastPageNum = this.lastPageNum06000 == null ? 0 : this.lastPageNum06000;

		this.page06000 = null;
		this.clkPrevFlg06000 = null;
		this.clkNextFlg06000 = null;
		this.clkPrevBlockFlg06000 = null;
		this.clkNextBlockFlg06000 = null;
		this.clkLastFlg06000 = null;
		this.lastPageNum06000 = null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 * @throws ParseException
	 */
	public void search( final boolean initPageFlg) throws NumberFormatException, ParseException {
		//初期検索
		if(GrStr.isBlank(this.sortType06000)){
			//デフォルトソートはユーザ名の昇順
			if(isSpredUserDispOrder()){
				this.sortType06000 = HmConst.SORT_HA_USER_DSP_ORDER_ASC;
				}else {
					this.sortType06000 = HmConst.SORT_HA_USERNAME_ASC;
			}
		}

		if(this.tenpoGroup == null){
			//店舗グループが未選択になった場合ソート設定
			if(isSpredUserDispOrder()){
					this.sortType06000 = HmConst.SORT_HA_USER_DSP_ORDER_ASC;
					}else {
						this.sortType06000 = HmConst.SORT_HA_USERNAME_ASC;
			}
		}

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.Hmma06000Logic.getHaUserAttendanceCnt(
				this.hansokuUserDto.getCompanyCd(),
				this.year,
				this.month, this.tenpoGroup);


		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.haUserAttendanceItems = this.Hmma06000Logic.getHaUserAttendanceDtoList(
				this.hansokuUserDto.getCompanyCd(),
				this.year,
				this.month, this.tenpoGroup,
				this.dispCntFrom,
				this.dispCntTo,
				this.sortType06000);
	}

	/**
	 * エクスポート
	 * @author m.kayahara
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException, ParseException {

		// ファイルの生成
		Hmma06000Logic.createExportFile(tmpFolder, this);

		// ファイルパスの取得
		String filename = Hmma06000Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
		                  File.separator + this.tmpFolder +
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
	 * 所属店舗で検索
	 *
	 * @return
	 */
	public Class doSerchTenpo() throws Exception {

		this.search(true);

		return null;
	}

	/**
	 * 自画面遷移
	 * @return
	 */
	public Class<?> doHmma06000() {

		return Hmma06000Page.class;
	}

	/**
	 * 日別出勤簿画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="year,month,haUserId,tenpoGroup")
	public Class<?> doHmma06001() {
		//パラメータの設定
    	haUserId = this.haUserAttendanceItems.get(this.haUserAttendanceIndex).getHaUserId();
    	return Hmma06001Page.class;
	}

	/**
	 * 日別出勤簿ボタンオンクリックイベント
	 * @return
	 */
	public String getDoHmma06001LinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma06000Form:haUserAttendanceItems:" + this.haUserAttendanceIndex + ":doHmma06001');";
	}


	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	public Class<?> doCreate() throws NumberFormatException, ParseException{

		//売上実績表作成
		this.search(true);

		return null;

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String gethaUserAttendanceRowStyleClass() {
		return (haUserAttendanceIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum06000 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum06000;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit06000;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit06000 = pageLimit;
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

/*----------------------------------------------*/
/* ダイナミックプロパティ								*/
/*----------------------------------------------*/
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma06000Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage060('06000','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage060('06000','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage060('06000','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage060('06000','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage060('06000','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage060('06000','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma06000Form:pageLimit06000Items:" + this.pageLimit06000Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 * @throws NumberFormatException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, NumberFormatException, ParseException {

		FormListDto formListDto =
			this.pageLimit06000Items.get( this.pageLimit06000Index );

		this.pageLimit06000 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit06000Items.get( this.pageLimit06000Index );

		if( null == this.pageLimit06000 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit06000 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 性別 ICON 切替 ダイナミックプロパティ
	 * @return cssクラス名
	 */
	public String getIcoSexStyleClass() {

		if(GrStr.isBlank(this.haUserSex)) {
			return ICO_SEX_EP_OTHER;
		} else if(HmConst.SEX_MAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_MAN;
		} else if(HmConst.SEX_WOMAN.equals(this.haUserSex)) {
			return ICO_SEX_EP_WOMAN;
		} else {
			return ICO_SEX_EP_OTHER;
		}
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

		/**
		 * HMMN用のレイアウトHTML指定
		 * @return
		 */
		public String getLayout(){

			return HmConst.HMMA_LAYOUT_HTML;
		}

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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			if(calMonth > nowMonth) ret += "calendarDisabled";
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
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",1)";
		}

		/**
		 * カレンダーの２月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarFebAOnclick() {
			int calMonth = Integer.valueOf(this.label + "02");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",2)";
		}

		/**
		 * カレンダーの３月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarMarAOnclick() {
			int calMonth = Integer.valueOf(this.label + "03");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",3)";
		}

		/**
		 * カレンダーの４月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarAprAOnclick() {
			int calMonth = Integer.valueOf(this.label + "04");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",4)";
		}

		/**
		 * カレンダーの５月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarMayAOnclick() {
			int calMonth = Integer.valueOf(this.label + "05");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",5)";
		}

		/**
		 * カレンダーの６月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarJunAOnclick() {
			int calMonth = Integer.valueOf(this.label + "06");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",6)";
		}

		/**
		 * カレンダーの７月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarJulAOnclick() {
			int calMonth = Integer.valueOf(this.label + "07");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",7)";
		}

		/**
		 * カレンダーの８月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarAugAOnclick() {
			int calMonth = Integer.valueOf(this.label + "08");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",8)";
		}

		/**
		 * カレンダーの９月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarSepAOnclick() {
			int calMonth = Integer.valueOf(this.label + "09");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",9)";
		}

		/**
		 * カレンダーの１０月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarOctAOnclick() {
			int calMonth = Integer.valueOf(this.label + "10");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",10)";
		}

		/**
		 * カレンダーの１１月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarNovAOnclick() {
			int calMonth = Integer.valueOf(this.label + "11");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",11)";
		}

		/**
		 * カレンダーの１２月のオンクリックダイナミックプロパティ
		 * @return
		 */
		public String getcalendarDecAOnclick() {
			int calMonth = Integer.valueOf(this.label + "12");
			int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
			if(calMonth > nowMonth) return "";
			return "selectMonthlyCalendar('hmma06000Form'," + this.label + ",12)";
		}

		public Class<?> doHmma06003(){
			return Hmma06003Page.class;
		}

		/**
		* スタッフ表示順カスタマイズ
		* @return
		*/
		public boolean isSpredUserDispOrder() {
			return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.SPREAD_USER_DISP_ORDER));
		}

		/**
		 * isActualWorkWithoutDeemedCustomizeShiftAttendence
		 * @return true or false
		 */
		public boolean isActualWorkWithoutDeemedCustomizeShiftAttendence() {
			return isHmmaOvertimeCustomize();
		}

		/**
		 * ismonthlyOverTimeHourCustomizeShiftAttendence
		 * @return true or false
		 */
		public boolean ismonthlyOverTimeHourCustomizeShiftAttendence() {
			return isHmmaOvertimeCustomize();
		}

		/**
		 * isNoOvertimeWithoutMonthCustomizeShiftAttendence
		 * @return true or false
		 */
		public boolean isNoOvertimeWithoutMonthCustomizeShiftAttendence() {
			return isHmmaOvertimeCustomize();
		}
}

