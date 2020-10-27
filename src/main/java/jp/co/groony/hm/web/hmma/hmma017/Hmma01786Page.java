/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;


import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.CompanyLogic;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;


/**
 * 顧客データインポート前回の結果
 * @author ootsubo
 *
 */
public class Hmma01786Page extends Hmma017Page {
	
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
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 会社情報取得
		CompanyDto companyDto = this.hmKokyakuDataIOLogic.selectKokyakuDataTransition(this.hansokuUserDto.getCompanyCd());
		
		//画面表示項目を設定
		this.importStatusName = 
			true == GrStr.isBlank( companyDto.getKokyakuImportStatusName() ) ? "" : companyDto.getKokyakuImportStatusName();
		this.importFile = companyDto.getImportFile();
		this.importDatetime = companyDto.getInportDatetime();
		this.importResult = companyDto.getKokyakuImportResult();
		
		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
}		

