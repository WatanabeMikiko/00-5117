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
 * 顧客インポート（ファイルのアップロード）
 * @author ikemoto
 *
 */
public class Hmma01784Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 顧客項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> kyaColumnItems;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01784Logic hmma01784Logic;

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
	@Required(target="doHmma01785")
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
	@Required(target="doHmma01785")
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma01785")
	public UploadedFile uploadedFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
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

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//権限設定
		this.setAuthority();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01784Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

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
	 * 一つ前に戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01783() {

		//項目設定画面に遷移
		return Hmma01783Page.class;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01784() {
		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01785() {

		this.hmma01784Logic.validateUploadFile(this.uploadedFile);

		//項目の関連付け画面に遷移
		return Hmma01785Page.class;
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

