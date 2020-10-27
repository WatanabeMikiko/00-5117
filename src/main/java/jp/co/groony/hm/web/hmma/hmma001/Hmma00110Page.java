/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 販促ユーザ情報エクスポート
 * @author ootsubo
 *
 */
public class Hmma00110Page extends Hmma001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * エクスポート項目フラグ（名前）
	 */
	@PageScope
	public boolean haUserNameChk;
	/**
	 * エクスポート項目フラグ（ログインID）
	 */
	@PageScope
	public boolean haUserIdChk;
	/**
	 * エクスポート項目フラグ（パスワード）
	 */
	@PageScope
	public boolean haPassChk;
	/**
	 * エクスポート項目フラグ（メールアドレス）
	 */
	@PageScope
	public boolean haUserMailChk;
	/**
	 * エクスポート項目フラグ（備考）
	 */
	@PageScope
	public boolean haUserBikouChk;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp exportDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;
	
	/**
	 * 最終エクスポートファイル名
	 */
	public String exportFileName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean expProgressDspFlg;

	/**
	 * 最強管理者フラグ
	 */
	public boolean haAdminUserFlg;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00110Logic hmma00110Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 必須項目オンチェック
		this.haUserNameChk = true;
		this.haUserIdChk = true;
		this.haPassChk = true;
		
		// レイアウト情報設定
		this.setInfoForLayout();

		// 画面表示項目を設定
		HaUserDataTransitionDto haUserDataTransitionDto = 
			this.hmHansokuUserLogic.selectHaUSerDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.exportStatusName = haUserDataTransitionDto.getHaExportStatusName();
		this.exportDatetime = haUserDataTransitionDto.getHaExportDatetime();
		this.exportResult = haUserDataTransitionDto.getHaExportResult();
		
		// プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if( null != haUserDataTransitionDto 
				&& ( HmConst.HAUSER_IMPEXP_STS_IN.equals( haUserDataTransitionDto.getHaExportStatus() ) 
						|| HmConst.HAUSER_IMPEXP_STS_INDICATE.equals( haUserDataTransitionDto.getHaExportStatus() ) ) ) {
			// ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}
		
		// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
		boolean exsistsCsvFile = 
			this.hmHansokuUserLogic.isExistHaUserExportFile( this.getHansokuUserDto().getCompanyCd() );
		if( true == exsistsCsvFile ) {
			this.exportFileName = HmConst.HAUSER_EXPORT_FNAME;
		}
		
		return null;
	}
	
	/**
	 * エクスポート
	 * @throws IOException 
	 */
	public Class doExport() throws IOException{
		
		this.hmma00110Logic.haUserExport(this);
		
		return null;
	}
	
	/**
	 * エクスポートファイルのダウンロード
	 * @throws IOException 
	 * @throws IOException 
	 */
	public Class doDownload() throws IOException {
		
		// 物理パスの生成
		String filePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.getHansokuUserDto().getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.HAUSER_EXPORT_FNAME;
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );
		
		return null;
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class doHmma00100() {

		//一覧画面に遷移
		return Hmma00100Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoDownloadLinkDisabled() throws IOException {

		if( this.hmHansokuUserLogic.isExistHaUserExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
	}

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
