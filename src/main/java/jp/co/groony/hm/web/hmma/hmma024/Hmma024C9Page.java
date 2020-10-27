/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;
import jp.co.groony.hm.web.hmma.hmma017.HirePurchaseDataIoDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 販売済みチャージチケットインポートページ
 * @author ikemoto
 *
 */
public class Hmma024C9Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedReceivableFile;

	/**
	 * 項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> receivableColumnItems;

	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colReceivableOrderList;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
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
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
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
	public transient Hmma024C9Logic hmma024C9Logic;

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

		//ウイザード化のため画面初期表示でインポートを実行する
		this.hmma024C9Logic.importReceivable(this);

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

		// インポート情報取得
		SalesTicketsImportDataTransitionDto ticketsImportDataTransitionDto =
			this.hmma024C9Logic.selectTicketsImportDataTransitionDto(this.hansokuUserDto.getCompanyCd());

		//画面表示項目を設定
		this.importStatusName =
			true == GrStr.isBlank( ticketsImportDataTransitionDto.getTdtImportStatusName() ) ? "" : ticketsImportDataTransitionDto.getTdtImportStatusName();
		this.importFile = ticketsImportDataTransitionDto.getTdtImportFile();
		this.importDatetime = ticketsImportDataTransitionDto.getTdtImportDatetime();
		this.importResult = ticketsImportDataTransitionDto.getTdtImportResult();

		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != ticketsImportDataTransitionDto
				&& (HmConst.IMPORT_STATUS_INPECTED.equals( ticketsImportDataTransitionDto.getTdtImportStatus())
						|| HmConst.IMPORT_STATUS_IN.equals( ticketsImportDataTransitionDto.getTdtImportStatus()))) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}

		return null;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public HirePurchaseDataIoDto ajaxGetReceivableImportProgress() throws IOException{

		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto = this.hmma024C9Logic.selectTicketsImportDataTransitionDto(this.getHansokuUserDto().getCompanyCd());

		HirePurchaseDataIoDto hirePurchaseDataIoDto =
			new HirePurchaseDataIoDto(
					salesTicketsImportDataTransitionDto.getTdtImportStatusName(),
					salesTicketsImportDataTransitionDto.getTdtImportResult(),
					salesTicketsImportDataTransitionDto.getTdtImportPercent(),
					salesTicketsImportDataTransitionDto.getTdtImportDatetime(),
					salesTicketsImportDataTransitionDto.getTdtImportFile());

		return hirePurchaseDataIoDto;
	}

	/**
	 * 「インポート項目の選択」画面遷移処理
	 * @return
	 */
	public Class<?> doHmma024C6() {
		return Hmma024C6Page.class;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}
}