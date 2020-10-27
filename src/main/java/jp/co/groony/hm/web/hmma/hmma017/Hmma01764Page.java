/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 顧客データインポートページ
 * @author ootsubo
 *
 */
public class Hmma01764Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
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
	 * 顧客項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> kyaColumnItems;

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
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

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
	 * エクスポートファイル名表示フラグ
	 */
	@PageScope
	public boolean fileNameDspFlg;

	/**
	 * エクスポート結果表示フラグ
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

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01764Logic hmma01764Logic;

	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//権限設定
		this.setAuthority();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01764Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		this.fileNameDspFlg = true;

		//ウイザード化のため画面初期表示でインポートを実行する
		this.doImportCsv();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
/*
		// 文字コードリストを取得
		this.encodeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYKU_IMPORT_ENCODE );
		// インポートタイプリストを取得
		this.importTypeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYKU_IMPORT_TYPE );
*/
		// 会社情報取得
		CompanyDto companyDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransition(this.hansokuUserDto.getCompanyCd());

		//画面表示項目を設定
		this.importStatusName =
			true == GrStr.isBlank( companyDto.getKokyakuImportStatusName() ) ? "" : companyDto.getKokyakuImportStatusName();
		this.importFile = companyDto.getImportFile();
		this.importDatetime = companyDto.getInportDatetime();
		this.importResult = companyDto.getKokyakuImportResult();

		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != companyDto
				&& (HmConst.IMPORT_STATUS_INPECTED.equals( companyDto.getInportStatus() )
						|| HmConst.IMPORT_STATUS_IN.equals( companyDto.getInportStatus() ) ) ) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		// 一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * インポートボタン
	 * @return
	 */
	public Class doImportCsv()throws IOException {
		/*
		// ファイルアップロード
		this.hmma01764Logic.uploadKyaImpTmp(
				this.uploadedFile, this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId() );
		*/
		// インポート
		this.hmma01764Logic.importKokyaku( this );

		return null;
	}

//	/**
//	 * Ajaxエクスポートステータス取得
//	 * @return exportStatus
//	 */
//	public String ajaxStatus() {
//
//		// 存在チェック
//		CompanyDto companyDto =
//			this.companyLogic.getCompanyById( this.hansokuUserDto.getCompanyCd() );
//
//		String ret = null;
//		if( null != companyDto ) {
//			ret = companyDto.getInportStatus();
//		}
//
//		return ret;
//	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * インポートボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoHmma01790Disabled() {
		if( true == HmConst.EXPORT_STATUS_IN.equals( this.importStatus ) ) {
			return true;
		} else {
			return false;
		}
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

