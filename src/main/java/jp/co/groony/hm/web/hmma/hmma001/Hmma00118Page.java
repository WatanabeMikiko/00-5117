/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 販促ユーザインポート（ファイルのアップロード）
 * @author ikemoto
 *
 */
public class Hmma00118Page extends Hmma001Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザ項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> usrColumnItems;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00118Logic hmma00118Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma001_hmma00109";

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
	@Required(target="doHmma00119")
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
	@Required(target="doHmma00119")
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma00119")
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
		/*
		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}
		*/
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
			this.hmCommonLogic.getFormList( null, HmConst.HCD_USER_IMPORT_TYPE );

		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	public Class doHmma00100() {

		// 一覧画面に遷移
		return Hmma00100Page.class;
	}

	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	public Class doHmma00117() {

		//項目設定画面に遷移
		return Hmma00117Page.class;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	public Class doHmma00118() {
		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	public Class doHmma00119() {

		this.hmma00118Logic.validateUploadFile(this.uploadedFile);

		//項目の関連付け画面に遷移
		return Hmma00119Page.class;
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

