/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;


/**
 * シフトパターンインポートページ
 *
 * @author ube
 *
 */
public class Hmma090C7Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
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
	@SubapplicationScope
	public String year;

	/**
	 * 月
	 */
	@SubapplicationScope
	public String month;

	/**
	 * 担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;

	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * インポートタイプ
	 */
	@SubapplicationScope
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colOrderList;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C7";

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * インポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp importDatetime;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * インポートファイル名表示フラグ
	 */
	@PageScope
	public boolean fileNameDspFlg;

	/**
	 * インポート結果表示フラグ
	 */
	@PageScope
	public boolean resultDspFlg;

	/**
	 * インポートステータス
	 */
	@PageScope
	public String importStatus;

	/**
	 * インポート結果表示フラグ
	 */
	@PageScope
	public boolean progressDspFlg;

	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String importStatusName;
	/**
	 * インポート処理結果
	 */
	@PageScope
	public String importResult;
	/**
	 * 最終インポートファイル名
	 */
	@PageScope
	public String importFile;
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean impProgressDspFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090C7Logic hmma090C7Logic;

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

		this.fileNameDspFlg = true;

		//ウイザード化のため画面初期表示でインポートを実行する
		this.hmma090C7Logic.importShift( this );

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

		//画面表示項目を設定
		ShiftPatternTransitionDto sptDto = this.shiftPatternLogic.selShiftPatternTransition(this.getHansokuUserDto().getCompanyCd());
		this.importStatusName = sptDto.getSptImportStatusName();
		this.importFile = sptDto.getSptImportFile();
		this.importDatetime = sptDto.getSptImportDatetime();
		this.importResult = sptDto.getSptImportResult();

		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != sptDto &&
			(HmConst.GOODS_IMPEXP_STS_IN.equals(sptDto.getSptImportStatus()) || HmConst.GOODS_IMPEXP_STS_INDICATE.equals(sptDto.getSptImportStatus()))){
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}

		return null;
	}

	/**
	 * シフト表画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma09086() {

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

	/**
	 * [前のステップへ]ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="encode,importType,uploadedFile,colOrderList,"+TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma090C6() {

		//項目設定画面に遷移
		return Hmma090C6Page.class;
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
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}
}

