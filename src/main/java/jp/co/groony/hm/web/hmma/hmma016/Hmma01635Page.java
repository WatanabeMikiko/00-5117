/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * メールテンプレートデータエクスポート
 * @author ootsubo
 *
 */
public class Hmma01635Page extends Hmma016Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * エクスポート項目フラグ（テンプレート名）
	 */
	@PageScope
	public boolean mptNameChk;
	
	/**
	 * エクスポート項目フラグ（件名）
	 */
	@PageScope
	public boolean mptTitleChk;
	
	/**
	 * エクスポート項目フラグ（本文）
	 */
	@PageScope
	public boolean mptTextChk;
	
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma01635Logic hmma01635Logic;
	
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
		
		// 入力項目設定
		this.settingInputList();
		
		return null;
	}
	
	/**
	 * 入力項目設定
	 *
	 */
	private void settingInputList() {
		
		this.mptNameChk = true;
		this.mptTitleChk = true;
		this.mptTextChk = true;
		
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// 画面表示項目を設定
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.hmMailTemplateDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.exportStatusName = mailTemplateDataTransitionDto.getMailTmpExportStatusName();
		this.exportDatetime = mailTemplateDataTransitionDto.getMailTmpExportDatetime();
		this.exportResult = mailTemplateDataTransitionDto.getMailTmpExportResult();
		
		// プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if( null != mailTemplateDataTransitionDto 
				&& ( HmConst.MAIL_TEMPLATE_IMPEXP_STS_IN.equals( mailTemplateDataTransitionDto.getMailTmpExportStatus() ) 
						|| HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE.equals( mailTemplateDataTransitionDto.getMailTmpExportStatus() ) ) ) {
			// ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}
		
		// 過去にCSV出力を行ったかどうか(出力されたCSVファイルが存在するかどうか)
		boolean exsistsCsvFile = 
			this.hmMailTemplateDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() );
		if( true == exsistsCsvFile ) {
			this.exportFileName = HmConst.MAIL_TEMPLATE_EXPORT_FNAME;
		}
		
		return null;
	}
	
	/**
	 * エクスポート
	 * @throws IOException 
	 */
	public Class doExport() throws IOException{
		
		this.hmma01635Logic.mailExport(this);
		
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
			HmConst.MAIL_FOLDER_NAME + 
			File.separator +
			HmConst.MPT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_FOLDER_NAME + 
			File.separator +
			HmConst.MAIL_TEMPLATE_EXPORT_FNAME;
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );
		
		return null;
	}
	
	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException 
	 */
	public MailTemplateDataTransitionDto ajaxGetProgress() throws IOException{
		
		MailTemplateDataTransitionDto dto = this.hmMailTemplateDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		
		return dto;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ダウンロードボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException 
	 */
	public String getDoDownloadLinkClass() throws IOException {

		if( this.hmMailTemplateDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
			// エクスポートファイルが存在する場合に有効。
			return "btn btn_6c";
		} else {
			return "btn btn_6c_disabled";
		}
	}
	
	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoDownloadDisabled() throws IOException {

		if( this.hmMailTemplateDataIOLogic.isExistMailExportFile( this.getHansokuUserDto().getCompanyCd() ) ) {
			// エクスポートファイルが存在する場合に有効。
			return false;
		} else {
			return true;
		}
	}
	
	/**
	 * フォルダクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpfLinksOnclick() {
		
		if( null != this.mpfRowItems
				&& null != this.mpfRowItems.get( this.mpfRowIndex ) ) {
			
			MailProFolderRowDto mpfRowDto = 
				this.mpfRowItems.get( this.mpfRowIndex );
			
			if( null != mpfRowDto.getMpfColItems()
					&& null != mpfRowDto.getMpfColItems().get( this.mpfColIndex ) ) {
				
				MailProFolderDto mpfColDto = 
					mpfRowDto.getMpfColItems().get( this.mpfColIndex );
				
				if( null != mpfColDto ) {
					
					if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfColDto.getMpfName() ) ) {
						return 	"selectYetSendFolder();";
					} else {
						return 	"selectMpf('hmma01635Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01635Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01635Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01635Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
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
