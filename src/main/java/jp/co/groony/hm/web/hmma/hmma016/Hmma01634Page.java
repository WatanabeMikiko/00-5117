/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メールテンプレートデータインポート
 * @author ootsubo
 *
 */
public class Hmma01634Page extends Hmma016Page {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01634Logic hmma01634Logic;
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 文字コード
	 */
	@PageScope
	@Required(target="doImport")
	public String impCharset;
	/**
	 * 文字コードリスト
	 */
	@SubapplicationScope
	public List<FormListDto> impCharsetItems;
	/**
	 * アップロードファイル
	 */
	@PageScope
	public UploadedFile uploadedFile;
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
	 * インポート処理結果
	 */
	@PageScope
	public String importResult;
	
/*----------------------------------------------*/
/* 保持・画面制御項目							*/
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
		
		// 入力項目設定
		this.settingInputList();
		
		return null;
	}
	
	/**
	 * 入力項目設定
	 *
	 */
	private void settingInputList() {
		
		// 文字コードリストを取得
		this.impCharsetItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_TEMPLATE_IMPORT_CHARSET );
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
		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = 
			this.hmMailTemplateDataIOLogic.selectMailDataTransition( this.getHansokuUserDto().getCompanyCd() );
		this.importStatusName = 
			true == GrStr.isBlank( mailTemplateDataTransitionDto.getMailTmpImportStatusName() ) ? "" : mailTemplateDataTransitionDto.getMailTmpImportStatusName();
		this.importFile = mailTemplateDataTransitionDto.getMailTmpImportFile();
		this.importDatetime = mailTemplateDataTransitionDto.getMailTmpImportDatetime();
		this.importResult = mailTemplateDataTransitionDto.getMailTmpImportResult();
		
		//プログレスバー表示フラグ設定
		this.impProgressDspFlg = false;
		if(null != mailTemplateDataTransitionDto 
				&& (HmConst.MAIL_TEMPLATE_IMPEXP_STS_IN.equals( mailTemplateDataTransitionDto.getMailTmpImportStatus() )
						|| HmConst.MAIL_TEMPLATE_IMPEXP_STS_INDICATE.equals( mailTemplateDataTransitionDto.getMailTmpImportStatus() ) ) ) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.impProgressDspFlg = true;
		}
		
		return null;
	}
	
	/**
	 * インポート
	 * @throws IOException 
	 */
	public Class doImport() throws IOException {
		
		this.hmma01634Logic.mailTemplateImport( this );
		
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
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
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
						return 	"selectMpf('hmma01634Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
					}
					
				} else {
					return 	"selectMpf('hmma01634Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
				}
			}
		}
		
		return 	"selectMpf('hmma01634Form'," + this.mpfRowIndex + ","	+ this.mpfColIndex + ");";
	}
	
	/**
	 * アプリクリック時のオンクリックイベント
	 * @return
	 */
	public String getMpaLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01634Form:selListMpaNoItems:" + this.selListMpaNoIndex + ":doSelMpa');";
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
