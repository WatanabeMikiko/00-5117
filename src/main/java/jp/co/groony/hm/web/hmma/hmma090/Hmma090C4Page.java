/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrFile;


/**
 * シフトパターンインポート（ファイルのアップロード） ページクラス
 * @author ube
 *
 */
public class Hmma090C4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 商品項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> goodsColumnItems;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 予約可能年数
	 */
	private static final int CAN_RESERVE_YEARS = 5;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C4";

	public Hmma090C6Logic hmma090C6Logic;
/*----------------------------------------------*/
/* 画面入力項目									*/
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
	 * 文字コードリスト
	 */
	@PageScope
	public List<FormListDto> encodeItems;

	/**
	 * 文字コード
	 */
	@SubapplicationScope
	@Required(target="doHmma090C6")
	public String encode;

	/**
	 * インポートタイプリスト
	 */
	@PageScope
	public List<FormListDto> importTypeItems;

	/**
	 * インポートタイプ
	 */
	@SubapplicationScope
	@Required(target="doHmma090C6")
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma090C6")
	public UploadedFile uploadedFile;

//	/**
//	 * 年コンボボックス値
//	 */
//	@Required
//	@SubapplicationScope
//	public String yearVal;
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

//	/**
//	 * 月コンボボックス値
//	 */
//	@Required
//	@SubapplicationScope
//	public String monthVal;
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
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize()throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// 月コンボボックスの設定
		this.monthItems = this.getMonthList();
		// 年コンボボックスの設定
		this.yearItems = this.getYearList();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 文字コードリストを取得
		this.encodeItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GOODS_IMPORT_CHARSET );

		// インポートタイプリストを取得
		this.importTypeItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GOODS_IMPORT_TYPE );

		return null;
	}

	/**
	 * [次のステップへ]ボタン
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma090C6() {

		if( null != uploadedFile ) {
			String upfileName = GrFile.getFileName( uploadedFile.getName() );
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			// アップロードファイル種別チェック
			if( false == GrFile.isCSVFile( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp1173", args );
			}
		}

		return Hmma090C6Page.class;
	}

//	/**
//	 * 年月コンボボックス変更イベント処理
//	 */
//	public void doChangeYearMonth() throws IOException {
//
//		Calendar calendar = Calendar.getInstance();
//		int year = calendar.get(Calendar.YEAR);
//		if (yearLabel != null) {
//			for (FormListDto d : this.yearItems) {
//				if (d.getLabel().equals(yearLabel)) {
//					year = Integer.parseInt(d.getValue());
//					break;
//				}
//			}
//		}
//		if (this.monthLabel != null) {
//			for (FormListDto d : this.monthItems) {
//				if (d.getLabel().equals(monthLabel)) {
//					break;
//				}
//			}
//		}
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
	 * スタッフの休日設定
	 * @return Class
	 */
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

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}
}

