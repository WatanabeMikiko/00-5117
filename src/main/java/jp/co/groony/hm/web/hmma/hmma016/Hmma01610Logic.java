/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;






/**
 * メールテンプレート登録
 * @author ootsubo
 *
 */
public class Hmma01610Logic extends Hmma016Logic {

	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public Integer insertMpt( final Hmma01610Page page, final HansokuUserDto haUserDto )
	throws SRuntimeException, IOException {
		
		// テーブルDTOに登録情報を設定
		MailProTemplateDto mptDto = 
			this.setMptTableDto( page, haUserDto );
		
		this.mailProTemplateDao.insert( mptDto );
		Integer currMptNo = this.mailProTemplateDao.getCurrvalMptNoSeq();
		
		// 添付画像があれば、テンプレ添付ファイルテンポラリフォルダからテンプレ添付ファイルフォルダにコピーする
		if( true == page.mptTempImageFlg ) {
			this.copyMptFile( page.attachFileNameItems, page.attachFileNameHt, haUserDto, currMptNo, currMptNo );
		}
		
		return currMptNo;
	}
	
	/**
	 * 画面情報をメールテンプレテーブルDTOに設定
	 * @param  ページクラス
	 * @return メールテンプレテーブルDTO
	 */
	private MailProTemplateDto setMptTableDto( final Hmma01610Page page, final HansokuUserDto haUserDto ) {
		
		MailProTemplateDto mptDto = new MailProTemplateDto();
		
		mptDto.setCompanyCd( haUserDto.getCompanyCd() );
		mptDto.setMptName( page.mptNameInput );
		if( false == "common".equals( page.mptCatNoInput ) ) {
			mptDto.setMptCategoryNo( Integer.valueOf( page.mptCatNoInput ) );
		} else {
			mptDto.setMptCategoryNo( null );
		}
		mptDto.setMptTitle( page.mptTitleInput );
		if( null != page.attachFileNameItems
				&& 0 < page.attachFileNameItems.size() ) {
			
			String fileNames = null;
			for( int i=0; i<page.attachFileNameItems.size(); i++ ) {
				
				String filName = page.attachFileNameItems.get(i);
				
				if( i >= 1 && i <= page.attachFileNameItems.size() -1 ) {
					fileNames += ",";
				}
				
				if( null == fileNames ) {
					fileNames = filName;
				} else {
					fileNames += filName;
				}
			}
			mptDto.setMptImage( fileNames );
		}
		mptDto.setMptText( page.mptTextInput );
		mptDto.setMptFooter( page.mptFooterInput );
		mptDto.setMptMailFormat( page.smdTxtFormat );
		mptDto.setRegUser( haUserDto.getHaUserId() );
		mptDto.setRegDate( GrDate.getSysTimestamp() );
		mptDto.setUpdUser( haUserDto.getHaUserId() );
		mptDto.setTimestamp( GrDate.getSysTimestamp() );
		
		return mptDto;
	}
	
	/**
	 * html形式メール画像をテンポラリフォルダにアップロードする 
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Smgtmp( final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto ) throws IOException{
		
		// html画像テンポラリフォルダ作成
		String smdHtmlTempDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			huDto.getCompanyCd() + 
			File.separator + 
			HmConst.MAIL_FOLDER_NAME + 
			File.separator + 
			HmConst.MPT_FOLDER_NAME + 
			File.separator + 
			HmConst.TEMP_FOLDER_NAME + 
			File.separator + 
			tempDir + 
			File.separator + 
			HmConst.MAIL_HTML_IMG_FOLDER_NAME ;

		GrFile.makeDirectory( smdHtmlTempDir );

		String fileName = GrFile.getNoExtencionFileName( uploadedFile.getName() );
		String fileExt = GrFile.getExtention( uploadedFile.getName() );
		String uploadFileName = uploadedFile.getName();
		// 既に同名のファイルが存在する場合は別名でアップロードする。
		int idx = 1;
		while( true == GrFile.isExistFile( smdHtmlTempDir + File.separator + uploadFileName ) ) {
			uploadFileName = fileName + "_" + String.valueOf( idx ) + "." + fileExt;
			idx++;
		}
		// アップロード先パス（書き込み先）
		String wFilePath = 
			smdHtmlTempDir + 
			File.separator + 
			uploadFileName;
		// アップロード
		this.hmCommonLogic.uploadFile( uploadedFile, wFilePath );
		
		String ret = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + 
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			huDto.getCompanyCd() + 
			File.separator + 
			HmConst.MAIL_FOLDER_NAME + 
			File.separator + 
			HmConst.MPT_FOLDER_NAME + 
			File.separator + 
			HmConst.TEMP_FOLDER_NAME + 
			File.separator + 
			tempDir + 
			File.separator + 
			HmConst.MAIL_HTML_IMG_FOLDER_NAME +
			File.separator + 
			GrFile.getFileName( uploadFileName );
		
		return ret;
		
	}
	
	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveMptTmp( final Hmma01610Page page ) throws IOException{
		
		// テンポラリフォルダ
		String srcDir =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			page.getHansokuUserDto().getCompanyCd() + 
			File.separator + 
			HmConst.MAIL_FOLDER_NAME + 
			File.separator + 
			HmConst.MPT_FOLDER_NAME + 
			File.separator + 
			HmConst.TEMP_FOLDER_NAME + 
			File.separator + 
			page.smdHtmlTempDir;
		
		// メールテンプレフォルダ
		String destDir =
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			page.getHansokuUserDto().getCompanyCd() + 
			File.separator + 
			HmConst.MAIL_FOLDER_NAME + 
			File.separator + 
			HmConst.MPT_FOLDER_NAME + 
			File.separator + 
			page.currMptNo + 
			File.separator + 
			HmConst.MAIL_HTML_IMG_FOLDER_NAME;
		
		// フォルダ移動
		GrFile.moveDirectory( srcDir + File.separator +	HmConst.MAIL_HTML_IMG_FOLDER_NAME, destDir );
		// 一時フォルダの削除
		GrFile.del( srcDir );
	}
	
	/**
	 * テンプレ本文テキスト修正
	 * @throws IOException 
	 */
	public void updateBodyHtml( final Hmma01610Page page ) throws IOException{
		
		this.mailProTemplateDao.updateBodyText( page.mptTextInput, page.getHansokuUserDto().getCompanyCd(), page.currMptNo );
		
	}
}
