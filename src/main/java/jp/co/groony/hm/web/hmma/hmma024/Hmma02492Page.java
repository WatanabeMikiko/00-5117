/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 商品データインポートページ
 * 
 * @author ootsubo
 *
 */
public class Hmma02492Page extends Hmma024Page {
	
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
	 * 商品項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> goodsColumnItems;
	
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
	private static final String PAGE_ID = "hmma_hmma024_hmma02492";
	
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
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02492Logic hmma02492Logic;
		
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
		
		this.fileNameDspFlg = true;
		
		//ウイザード化のため画面初期表示でインポートを実行する
		this.hmma02492Logic.importGoods( this );
		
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

		
		//画面表示項目を設定
		GoodsDataTransitionDto gdtDto = this.goodsLogic.selGoodsDataTransition(this.getHansokuUserDto().getCompanyCd());
		this.importStatusName = gdtDto.getGdtImportStatusName();
		this.importFile = gdtDto.getGdtImportFile();
		this.importDatetime = gdtDto.getGdtImportDatetime();
		this.importResult = gdtDto.getGdtImportResult();
		
		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != gdtDto && 
			(HmConst.GOODS_IMPEXP_STS_IN.equals(gdtDto.getGdtImportStatus()) || HmConst.GOODS_IMPEXP_STS_INDICATE.equals(gdtDto.getGdtImportStatus()))){
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}
		
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<Hmma02400Page> doHmma02400() {
		
		// 一覧画面に遷移
		return Hmma02400Page.class;
	}
	
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}		

