/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma024;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 商品データインポート前回の結果
 * 
 * @author ootsubo
 *
 */
public class Hmma02493Page extends Hmma024Page {
	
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
	private static final String PAGE_ID = "hmma_hmma024_hmma02493";
	
	/**
	 * 商品データ移行管理TBL DAO
	 */
	public GoodsDataTransitionDao goodsDataTransitionDao;
	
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

		GoodsDataTransitionDto gdtDto = this.goodsLogic.selGoodsDataTransition(this.getHansokuUserDto().getCompanyCd());
		
		if( gdtDto == null ) {
			return null;
		}
		
		//画面表示項目を設定
		this.importStatusName = true == GrStr.isBlank( gdtDto.getGdtImportStatusName() ) ? "" : gdtDto.getGdtImportStatusName();
		this.importFile = gdtDto.getGdtImportFile();
		this.importDatetime = gdtDto.getGdtImportDatetime();
		this.importResult = gdtDto.getGdtImportResult();
		
		return null;
	}
}		

