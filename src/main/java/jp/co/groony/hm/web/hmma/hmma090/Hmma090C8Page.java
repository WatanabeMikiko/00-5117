/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;

/**
 * シフトパターンエクスポート
 * @author ube
 *
 */
public class Hmma090C8Page extends Hmma090Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 予約可能年数
	 */
	private static final int CAN_RESERVE_YEARS = 5;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 年コンボボックスラベル
	 */
	@SubapplicationScope
	public String yearLabel;
	/**
	 * 年コンボボックス
	 */
	@SubapplicationScope
	public List<FormListDto> yearItems;
	/**
	 * 月コンボボックスラベル
	 */
	@SubapplicationScope
	public String monthLabel;
	/**
	 * 月コンボボックス
	 */
	@SubapplicationScope
	public List<FormListDto> monthItems;

	/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 年
	 */
	@Required
	@SubapplicationScope
	public String year;

	/**
	 * 月
	 */
	@Required
	@SubapplicationScope
	public String month;

	/**
	 * 担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;

	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp exportDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean expProgressDspFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090C8Logic hmma090C8Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C8";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 月コンボボックスの設定
		this.monthItems = this.getMonthList();
		// 年コンボボックスの設定
		this.yearItems = this.getYearList();

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//画面表示項目を設定
		ShiftPatternTransitionDto gdtDto = this.shiftPatternLogic.selShiftPatternTransition(this.getHansokuUserDto().getCompanyCd());
		this.exportStatusName = gdtDto.getSptExportStatusName();
		this.exportDatetime = gdtDto.getSptExportDatetime();
		this.exportResult = gdtDto.getSptExportResult();

		//プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if(null != gdtDto &&
			(HmConst.GOODS_IMPEXP_STS_IN.equals(gdtDto.getSptExportStatus()) || HmConst.GOODS_IMPEXP_STS_INDICATE.equals(gdtDto.getSptExportStatus()))){
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}

		return null;
	}

	/**
	 * エクスポート
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException{

		this.hmma090C8Logic.shiftExport(this);

		return null;
	}

	/**
	 * エクスポートファイルのダウンロード
	 * @throws IOException
	 * @throws IOException
	 */
	public Class<?> doDownload() throws IOException{

		//物理パスの生成
		String filePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.SHIFT_EXPORT_FNAME;
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );

		return null;
	}

	/**
	 * エクスポートボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoExportLinkStyleClass(){
		if(!this.expProgressDspFlg) {
			return "btn btn_7c";
		} else {
			return "btn btn_7c_disabled";
		}
	}

	/**
	 * エクスポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoExportDisabled(){
		if(!this.expProgressDspFlg) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ダウンロードボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoDownloadLinkStyleClass() throws IOException {

		if(!this.expProgressDspFlg && this.shiftPatternLogic.isExistShiftExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return "btn btn_8c";
		} else {
			return "btn btn_8c_disabled";
		}
	}

	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoDownloadDisabled() throws IOException{

		if(!this.expProgressDspFlg && this.shiftPatternLogic.isExistShiftExportFile(this.getHansokuUserDto().getCompanyCd())){
			//エクスポートファイルが存在する場合に有効。
			return false;
		}else{
			return true;
		}
	}

	/**
	 * シフト表画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma09086() {

		if (prevHmma09083Flg) {
			return Hmma09083Page.class;
		}

		//c_paramからパラメータ参照
    	this.customizeShiftFlg = this.isCustomizeShift();
    	// true:シフト設定 新パターンを利用
    	if(this.customizeShiftFlg) {
    		return Hmma09087Page.class;
    	// false:シフト設定 旧パターンを利用
    	} else {
    		return Hmma09086Page.class;
    	}
	}

//	/**
//	 * シフトカスタマイズ判定を設定
//	 * @return
//	 */
//	public boolean isCustomizeShift() {
//		String hmmaCustomizeShift =
//			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_SHIFT);
//
//		if (HmConst.HM_CUSTOMIZE_SHIFT_ON.equals(hmmaCustomizeShift)) {
//			return false;
//		}
//		return true;
//	}

	/**
	 * 年コンボボックス設定
	 * @return 年コンボボックス
	 */
	private List<FormListDto> getYearList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		// 現在日付取得
		Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
		for (int i = 0; i < CAN_RESERVE_YEARS; i++) {
			String yearStr = String.valueOf(year + i);

			FormListDto dto = new FormListDto(yearStr, yearStr);
			formList.add(dto);
		}
		return formList;
	}

	/**
	 * 月コンボボックス設定
	 * @return 月コンボボックス
	 */
	private List<FormListDto> getMonthList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		for (int i = 1; i <= 12; i++) {
			String monthStr = String.valueOf(i);

			FormListDto dto = new FormListDto(monthStr, monthStr);
			formList.add(dto);
		}
		return formList;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
