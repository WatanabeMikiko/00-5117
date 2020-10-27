/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 売上インポート（ファイルのアップロード）
 * @author hamada
 *
 */
public class Hmma01789Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01789Logic hmma01789Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 文字コードリスト
	 */
	@PageScope
	public List<FormListDto> encodeItems;

	/**
	 * 文字コード
	 */
	@SubapplicationScope
	@Required(target="doHmma0178A")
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
	@Required(target="doHmma0178A")
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma0178A")
	public UploadedFile uploadedSalesFile;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma0178A")
	public UploadedFile uploadedDetailFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 売上項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> salesColumnItems;

	/**
	 * 売上明細項目一覧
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
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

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
		if (this.hmma01789Logic.chkAuthorityPassword(salesImportAuth) == false) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01789Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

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

		// 文字コードリストを取得
		this.encodeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYKU_IMPORT_ENCODE );
		// インポートタイプリストを取得
		this.importTypeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYKU_IMPORT_TYPE );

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
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01789() {
		return null;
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
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="salesColumnItems,salesDetailColumnItems,encode,importType,uploadedSalesFile,uploadedDetailFile,colSalesOrderList,colDetailOrderList,salesImportAuth,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma0178A() {

		this.hmma01789Logic.validateUploadFile(this.uploadedSalesFile);

		this.hmma01789Logic.validateUploadFile(this.uploadedDetailFile);


		//項目の関連付け画面に遷移
		return Hmma0178APage.class;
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

