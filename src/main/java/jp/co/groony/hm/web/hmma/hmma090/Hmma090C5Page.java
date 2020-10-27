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
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.util.GrStr;


/**
 * シフトデータインポート前回の結果
 *
 * @author ube
 *
 */
public class Hmma090C5Page extends Hmma090Page {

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
	private static final String PAGE_ID = "hmma_hmma090_hmma090C5";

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
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		ShiftPatternTransitionDto sptDto = this.shiftPatternLogic.selShiftPatternTransition(this.getHansokuUserDto().getCompanyCd());

		if( sptDto == null ) {
			return null;
		}

		//画面表示項目を設定
		this.importStatusName = true == GrStr.isBlank( sptDto.getSptImportStatusName() ) ? "" : sptDto.getSptImportStatusName();
		this.importFile = sptDto.getSptImportFile();
		this.importDatetime = sptDto.getSptImportDatetime();
		this.importResult = sptDto.getSptImportResult();

		return null;
	}
}

