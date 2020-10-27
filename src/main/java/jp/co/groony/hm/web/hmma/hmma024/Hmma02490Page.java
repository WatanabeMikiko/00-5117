/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 商品インポート（ファイルのアップロード） ページクラス
 * @author ootsubo
 *
 */
public class Hmma02490Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 商品項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> goodsColumnItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02490";

	public Hmma02401Logic hmma02401Logic;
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
	@Required(target="doHmma02491")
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
	@Required(target="doHmma02491")
	public String importType;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 店舗グループコード
	 */
	@SubapplicationScope
	@Required(target="doHmma02491")
	public String schTenpoGroup;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	@Required(target="doHmma02491")
	public UploadedFile uploadedFile;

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
		// インポートタイプリストを取得
		this.importTypeItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_GOODS_IMPORT_TYPE );
		//店舗グループリスト取得
		this.schTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupShortNameLis(
						this.getHansokuUserDto().getCompanyCd(),// 会社コード
						this.getHansokuUserDto().getHaUserId(), // 販促ユーザＩＤ
						true, 									// 所属権限グループ表示
						true,									// 権限内店舗グループ表示
						true); 									// 権限内単独店舗表示

		return null;
	}

	/**
	 * [前のステップへ]ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="goodsColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02404() {

		return Hmma02404Page.class;
	}

	/**
	 * [次のステップへ]ボタン
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="goodsColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02491() {

		if( null != uploadedFile ) {
			String upfileName = GrFile.getFileName( uploadedFile.getName() );
			// アップロードファイル名チェック
			if( true == GrFile.invalidName( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp0003", args );
			}
			// アップロードファイル種別チェック
			if( false == GrFile.isCSVFile( upfileName ) ) {
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException( "Wapp1173", args );
			}
		}

		return Hmma02491Page.class;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}
}

