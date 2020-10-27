/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma02100Page;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 売掛金インポート（ファイルのアップロード）
 * @author k.watabe
 *
 */
public class Hmma017C2Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma017C2Logic hmma017C2Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma017C2";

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
	@Required(target="doHmma017C3")
	public UploadedFile uploadedReceivableFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 売掛金項目一覧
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
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma017C2Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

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
	 * 売上管理Top
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02100(){
		return Hmma02100Page.class;
	}

	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021E1() {
		return Hmma021E1Page.class;
	}

	/**
	 * 「インポート項目の選択」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C1() {
		return Hmma017C1Page.class;
	}

	/**
	 * 「CSVファイルのアップロード」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C2() {
		return null;
	}

	/**
	 * 「CSVデータの関連付け」画面遷移処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="receivableColumnItems,encode,uploadedReceivableFile,colReceivableOrderList,"+TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma017C3() {

		this.hmma017C2Logic.validateUploadFile(this.uploadedReceivableFile);

		//項目の関連付け画面に遷移
		return Hmma017C3Page.class;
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