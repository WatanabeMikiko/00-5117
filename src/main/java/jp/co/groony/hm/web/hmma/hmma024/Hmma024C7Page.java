/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 販売済みチャージチケットインポート（ファイルのアップロード）
 * @author ikemoto
 *
 */
public class Hmma024C7Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024C7Logic hmma024C7Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02400";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 文字コードリスト
	 */
	public List<FormListDto> encodeItems;

	/**
	 * 文字コード
	 */
	@SubapplicationScope
	@Required
	public String encode;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma024C8")
	public UploadedFile uploadedReceivableFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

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

		// レイアウト情報設定
		this.setInfoForLayout();

		// 文字コードリストを取得
		this.encodeItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GOODS_IMPORT_CHARSET );
		return null;
	}

	/**
	 * 「インポート項目の選択」画面遷移処理
	 * @return
	 */
	public Class<?> doHmma024C6() {
		return Hmma024C6Page.class;
	}

	/**
	 * 「CSVデータの関連付け」画面遷移処理
	 * @return
	 */
	public Class<?> doHmma024C8() {

		this.hmma024C7Logic.validateUploadFile(this.uploadedReceivableFile);

		//項目の関連付け画面に遷移
		return Hmma024C8Page.class;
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