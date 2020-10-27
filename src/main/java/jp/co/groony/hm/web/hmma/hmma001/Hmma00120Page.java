/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ユーザ情報インポート前回の結果
 * @author ikemoto
 *
 */
public class Hmma00120Page extends Hmma001Page {
	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 最終インポートファイル名
	 */
	@PageScope
	public String importFile;
	/**
	 * インポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp importDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String importStatusName;
	/**
	 * 文字コードリスト
	 */
	@PageScope
	public List<FormListDto> impCharsetItems;
	/**
	 * インポートタイプリスト
	 */
	@PageScope
	public List<FormListDto> impTypeItems;
	/**
	 * インポート処理結果
	 */
	@PageScope
	public String importResult;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面表示項目を設定
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.hmHansokuUserLogic.selectHaUSerDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.importStatusName = haUserDataTransitionDto.getHaImportStatusName();
		this.importFile = haUserDataTransitionDto.getHaImportFile();
		this.importDatetime = haUserDataTransitionDto.getHaImportDatetime();
		this.importResult = haUserDataTransitionDto.getHaImportResult();
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
}
