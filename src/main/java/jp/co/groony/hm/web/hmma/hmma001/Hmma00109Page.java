/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ユーザ情報インポート
 * @author ootsubo
 *
 */
public class Hmma00109Page extends Hmma001Page {
	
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
	public List<HanyouMastDto> usrColumnItems;
	
	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colOrderList;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00109Logic hmma00109Logic;
	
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
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//ウイザード化のため画面初期表示でインポートを実行する
		this.doImport();
		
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
		
		//画面表示項目を設定
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.hmHansokuUserLogic.selectHaUSerDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.importStatusName = haUserDataTransitionDto.getHaImportStatusName();
		this.importFile = haUserDataTransitionDto.getHaImportFile();
		this.importDatetime = haUserDataTransitionDto.getHaImportDatetime();
		this.importResult = haUserDataTransitionDto.getHaImportResult();
		
		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != haUserDataTransitionDto 
				&& (HmConst.HAUSER_IMPEXP_STS_IN.equals( haUserDataTransitionDto.getHaImportStatus() )
						|| HmConst.HAUSER_IMPEXP_STS_INDICATE.equals( haUserDataTransitionDto.getHaImportStatus() ) ) ) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}
		
		return null;
	}
	
	/**
	 * 一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class doHmma00100() {
		
		return Hmma00100Page.class;
	}
	
	/**
	 * インポート
	 * @throws IOException 
	 */
	public Class doImport() throws IOException{
		
		this.hmma00109Logic.haUserImport(this);
		
		return null;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
