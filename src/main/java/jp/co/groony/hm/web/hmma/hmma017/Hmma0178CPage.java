/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.SalesDataTransitionDto;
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
public class Hmma0178CPage extends Hmma017Page {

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
	public UploadedFile uploadedSalesFile;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedDetailFile;

	/**
	 * 売上明細項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesColumnItems;

	/**
	 * 売上項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesDetailColumnItems;


	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colSalesOrderList;


	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colDetailOrderList;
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
	public transient Hmma0178CLogic hmma0178CLogic;

	/**
	 * アプリ利用会社共通ロジック
	 */
	public transient CompanyLogic companyLogic;

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize()throws Exception {
		if (this.salesImportAuth == null) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}
		if (this.hmma0178CLogic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma0178CLogic.isPosUse(this.hansokuUserDto.getCompanyCd());

		this.fileNameDspFlg = true;

		//ウイザード化のため画面初期表示でインポートを実行する
		this.doImportCsv();

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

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

		// 会社情報取得
		SalesDataTransitionDto salesDataTransitionDto = this.hmSalesDataIOLogic.selSalesDataTransition(this.hansokuUserDto.getCompanyCd());

		//画面表示項目を設定
		this.importStatusName =
			true == GrStr.isBlank( salesDataTransitionDto.getSdtImportStatusName() ) ? "" : salesDataTransitionDto.getSdtImportStatusName();
		this.importResult = salesDataTransitionDto.getSdtImportResult();

		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != salesDataTransitionDto
				&& (HmConst.SALES_IMPEXP_STS_INDICATE.equals( salesDataTransitionDto.getSdtImportStatus() )
						|| HmConst.SALES_IMPEXP_STS_IN.equals( salesDataTransitionDto.getSdtImportStatus() ) ) ) {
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
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178C() {

		//項目設定画面に遷移
		return null;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178B() {

		//項目設定画面に遷移
		return Hmma0178BPage.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178A() {

		//項目設定画面に遷移
		return Hmma0178APage.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01789() {

		//項目設定画面に遷移
		return Hmma01789Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01788() {

		//項目設定画面に遷移
		return Hmma01788Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01787() {

		//項目設定画面に遷移
		return Hmma01787Page.class;
	}



	/**
	 * インポートボタン
	 * @return
	 */
	public Class doImportCsv()throws IOException {
		// インポート
		this.hmma0178CLogic.importSales( this );

		return null;
	}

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

