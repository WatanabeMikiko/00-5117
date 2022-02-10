
package jp.co.groony.hm.web.hmma.hmma060;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import javax.mail.MessagingException;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

public class Hmma06005Page extends Hmma060Page {

	/**
	 * スタッフID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 日別勤怠データリスト
	 */
	@SubapplicationScope
	public List<HaUserAttendanceByDayDto> objItems;
	/**
	 * 日付リストインデックス
	 */
	@PageScope
	public Integer objIndex;

	/**
	 * 曜日コード
	 */
	@PageScope
	public String weekCd;

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 年 画面パラメータ(Hmma06000より)
	 */
	@PageScope
	public Integer year4Param;

	/**
	 * 月 画面パラメータ(Hmma06000より)
	 */
	@PageScope
	public Integer month4Param;

	/**
	 * 販促ユーザID 画面パラメータ(Hmma06000より)
	 */
	@PageScope
	public String  haUserId4Param;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * スタッフ 性別 スタイル 男性
	 */
	private static final String ICO_SEX_EP_MAN_NAME = "bis_man";
	/**
	 * スタッフ 性別 スタイル 女性
	 */
	private static final String ICO_SEX_EP_WOMAN_NAME = "bis_women";
	/**
	 * スタッフ 性別 スタイル その他
	 */
	private static final String ICO_SEX_EP_OTHER_NAME = "bis_other";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma06005Logic hmma06005Logic;

/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * 日付
	 */
	@PageScope
	public String openDateDisp;

	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 性別
	 */
	@PageScope
	public String haUserSex;

/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * workStartTimeStampingDisp
	 */
	@PageScope
	public String workStartTimeStampingDisp;
	/**
	 * workEndTimeStampingDisp
	 */
	@PageScope
	public String workEndTimeStampingDisp;
	/**
	 * workStartTimeShiftDisp
	 */
	@PageScope
	public String workStartTimeShiftDisp;
	/**
	 * workEndTimeShiftDisp
	 */
	@PageScope
	public String workEndTimeShiftDisp;
	/**
	 * workStartTimeRoundDisp
	 */
	@PageScope
	public String workStartTimeRoundDisp;
	/**
	 * workEndTimeRoundDisp
	 */
	@PageScope
	public String workEndTimeRoundDisp;
	/**
	 * 実働時間(表示用)
	 */
	@PageScope
	public String workTimeDisp;

	/**
	 * actualLaborWithoutDeemingDisp
	 */
	@PageScope
	public String actualLaborWithoutDeemingDisp;
	/**
	 * deemedActualLaborDisp
	 */
	@PageScope
	public String deemedActualLaborDisp;
	/**
	 * restTime1Disp
	 */
	@PageScope
	public String restTime1Disp;
	/**
	 * restTime2Disp
	 */
	@PageScope
	public String restTime2Disp;
	/**
	 * restTime3Disp
	 */
	@PageScope
	public String restTime3Disp;
	/**
	 * overtimeWorkDisp
	 */
	@PageScope
	public String overtimeWorkDisp;
	/**
	 * deemedOvertimeHoursDisp
	 */
	@PageScope
	public String deemedOvertimeHoursDisp;
	/**
	 * overtimeHoursWithoutDeemedDisp
	 */
	@PageScope
	public String overtimeHoursWithoutDeemedDisp;
	/**
	 * remainingDeemedOvertimeHoursDisp
	 */
	@PageScope
	public String remainingDeemedOvertimeHoursDisp;
	/**
	 * otherTimeDisp
	 */
	@PageScope
	public String otherTimeDisp;

	/**
	 * displayBreakTimeFlg
	 */
	@PageScope
	public boolean displayBreakTimeFlg;

/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma060_hmma06005";

	private static final String EDIT_PAGE_ID = "hmma_hmma060_hmma06006";


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * テンポラリフォルダ(エクスポート)
	 */
	@PageScope
	public String tmpFolder = "";


/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception, IOException, MessagingException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.titleValue="日別勤怠簿一覧";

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

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//スプレッド add 20210118 start
		this.displayBreakTimeFlg = this.isDeemedOvertime();
		//スプレッド add 20210118 end

		// 検索
		search();

		return null;
	}

	/**
	 * 検索処理
	 * @throws Exception
	 */
	public void search() throws Exception{

		// 勤怠対象ユーザを取得する
		HansokuUserDto hansokuUserDto = this.hmma06005Logic.selectHansokuUserDto( this.hansokuUserDto.getCompanyCd() , this.haUserId , this.year , this.month );
		this.haUserName = hansokuUserDto.getHaUserName();
		this.haUserSex = hansokuUserDto.getHaUserSex();

		// 勤怠情報を取得する
		this.objItems = this.hmma06005Logic.selectDailyUserAttendanceDtoExp( this.hansokuUserDto.getCompanyCd() , this.haUserId , this.year, this.month);
	}

	/**
	 * エクスポート
	 * @author m.kayahara
	 * @throws Exception
	 */
	public void doExport() throws Exception {

		// ファイルの生成
		hmma06005Logic.createExportFile(tmpFolder, this.hansokuUserDto.getCompanyCd(), haUserId, haUserName,
				year, month, displayBreakTimeFlg);

		// ファイルパスの取得
		String filename = hmma06005Logic.getExportResultDirectoryPath( this.hansokuUserDto.getCompanyCd() ) +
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
	 * 勤怠管理ページへ画面遷移
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE , properties="year,month,haUserId,tenpoGroup")
	public Class<?> doHmma06004() {
		return Hmma06004Page.class;
	}

	/**
	 * 日別日勤簿一覧ページへ画面遷移
	 * @return
	 */
	@TakeOver(type =  TakeOverType.INCLUDE , properties="year,month,haUserId,tenpoGroup")
	public Class<?> doHmma06006() {
		return Hmma06006Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrRowStyleClass() {
		//土曜日
		if( HmConst.WEEK_SATURDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SAT;

		//日曜日
		if( HmConst.WEEK_SUNDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SUN;

		//奇数行
		if((this.objIndex) % 2 == 0) return HmConst.CLASS_TABLE_ALT;

		return null;
	}

	/**
	 * 達成率の文字色
	 */
	/*
	 * public String getsrOverworkTimeEditFontStyleClass(){ if (
	 * objItems.get(objIndex).isOvertimeWorkEditFlg() ) { return
	 * HmConst.CLASS_F_RED; } return ""; }
	 */

	/**
	 * 性別 ICON 切替 ダイナミックプロパティ
	 * @return cssクラス名
	 */
	public String getIcoSexImgSrc() throws IOException {

		String iconName = ICO_SEX_EP_OTHER_NAME;
		if(GrStr.isBlank(this.haUserSex)) {
			iconName = ICO_SEX_EP_OTHER_NAME;
		} else if(HmConst.SEX_MAN.equals(this.haUserSex)) {
			iconName =  ICO_SEX_EP_MAN_NAME;
		} else if(HmConst.SEX_WOMAN.equals(this.haUserSex)) {
			iconName = ICO_SEX_EP_WOMAN_NAME;
		} else {
			iconName = ICO_SEX_EP_OTHER_NAME;
		}
		return this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma/icon/" + iconName + ".png";
	}

//	/**
//	 * 稼動時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isWorkTimeExist() throws IOException {
//		return hmma06005Logic.isWorkTimeExist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 稼動時間が無効かチェックする
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean isWorkTimeEnable() throws IOException {
//		return hmma06005Logic.isWorkTimeEnable( objItems.get(objIndex));
//	}
//
//	/**
//	 * 休憩時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isRestTime1Exist() throws IOException {
//		return hmma06005Logic.isRestTime1Exist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 休憩時間が無効かチェックする
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean isRestTime1Enable() throws IOException {
//		return hmma06005Logic.isRestTime1Enable( objItems.get(objIndex));
//	}
//
//	/**
//	 * 残業時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isOverworkTimeExist() throws IOException {
//		return hmma06005Logic.isOverworkTimeExist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 残業時間が無効かチェックする
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean isOverworkTimeEnable() throws IOException {
//		return hmma06005Logic.isOverworkTimeEnable( objItems.get(objIndex));
//	}
//
//
//	/**
//	 * 折衝・その他時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isOtherTimeExist() throws IOException {
//		return hmma06005Logic.isOtherTimeExist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 折衝・その他時間が無効かチェックする
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean isOtherTimeEnable() throws IOException {
//		return hmma06005Logic.isOtherTimeEnable( objItems.get(objIndex));
//	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 */
	public String getDoHmma06002LinkStyle() {
		// 権限なし
		if( !this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, EDIT_PAGE_ID, EDIT_PAGE_ID ) ){
			return "display:none;";
		}

		// 販促ユーザが存在するか
		if( !this.hmma06005Logic.isHansokuUserExist( this.hansokuUserDto.getCompanyCd() , this.haUserId) ) {
			return "display:none;";
		}
		return "display:block;";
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
	 * 編集ボタン表示・非表示
	 * @return true：表示、false：非表示
	 */
	public boolean isEditFlag() {
		return this.hmma06005Logic.isCheckByHaUserId(this.hansokuUserDto.getCompanyCd(), this.haUserId);
	}

//	/**
//	 * 休憩時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isRestTime2Exist() {
//		return hmma06005Logic.isRestTime2Exist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 休憩時間が無効かチェックする
//	 * @return
//	 * @throws IOException
//	 */
//	public boolean isRestTime2Enable() {
//		return hmma06005Logic.isRestTime2Enable( objItems.get(objIndex));
//	}
//
//	/**
//	 * 休憩時間が存在するかチェックする
//	 * @return cssクラス名
//	 */
//	public boolean isRestTime3Exist() throws IOException {
//		return hmma06005Logic.isRestTime3Exist(objItems.get(objIndex));
//	}
//
//	/**
//	 * 休憩時間が無効かチェックする
//	 * @return
//	 *
//	 */
//	public boolean isRestTime3Enable() {
//		return hmma06005Logic.isRestTime3Enable( objItems.get(objIndex));
//	}
//
//	public boolean isActualLaborWithoutDeemingExist() {
//		return hmma06005Logic.isActualLaborWithoutDeemingExist( objItems.get(objIndex));
//	}
//
//	public boolean isActualLaborWithoutDeemingEnable() {
//		return hmma06005Logic.isActualLaborWithoutDeemingEnable( objItems.get(objIndex));
//	}
//
//	public boolean isDeemedActualLaborExist() {
//		return hmma06005Logic.isDeemedActualLaborExist( objItems.get(objIndex));
//	}
//
//	public boolean isDeemedActualLaborEnable() {
//		return hmma06005Logic.isDeemedActualLaborEnable( objItems.get(objIndex));
//	}
//
//	public boolean isDeemedOvertimeHoursExist() {
//		return hmma06005Logic.isDeemedOvertimeHoursExist( objItems.get(objIndex));
//	}
//
//	public boolean isDeemedOvertimeHoursEnable() {
//		return hmma06005Logic.isDeemedOvertimeHoursEnable( objItems.get(objIndex));
//	}

//	public boolean isOvertimeHoursWithoutDeemedExist() {
//		return hmma06005Logic.isOvertimeHoursWithoutDeemedExist( objItems.get(objIndex));
//	}
//
//	public boolean isOvertimeHoursWithoutDeemedEnable() {
//		return hmma06005Logic.isOvertimeHoursWithoutDeemedEnable( objItems.get(objIndex));
//	}

//	public boolean isRemainingDeemedOvertimeHoursExist() {
//		return hmma06005Logic.isRemainingDeemedOvertimeHoursExist( objItems.get(objIndex));
//	}

//	public boolean isRemainingDeemedOvertimeHoursEnable() {
//		return hmma06005Logic.isRemainingDeemedOvertimeHoursEnable( objItems.get(objIndex));
//	}
}

