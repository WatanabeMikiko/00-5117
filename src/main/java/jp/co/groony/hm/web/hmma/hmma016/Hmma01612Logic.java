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

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;








/**
 * メールテンプレート編集
 * @author ootsubo
 *
 */
public class Hmma01612Logic extends Hmma016Logic {

	/**
	 * テンプレ情報更新
	 */
	public int doUpdate( final Hmma01612Page page, final HansokuUserDto haUserDto ) throws IOException {
		
		// テーブルDTOに登録情報を設定
		MailProTemplateDto mptDto = 
			this.setMptTableDto( page, haUserDto );
		
		// 更新
		int cnt = 0;
		try {
			// 10/12/20 ootsubo 更新対象は論理削除し、
			// 新たにinsertしてデータを作成するよう修正。
			mptDto.setMptCompDelFlg( true );
			cnt = this.mailProTemplateDao.updateLogicDelete( mptDto.getCompanyCd(), mptDto.getMptNo() );
		} catch ( NotSingleRowUpdatedRuntimeException e ) {
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		mptDto.setMptNo( null );
		mptDto.setMptCompDelFlg( false );
		mptDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		mptDto.setRegDate( GrDate.getSysTimestamp() );
		mptDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		mptDto.setTimestamp( GrDate.getSysTimestamp() );
		this.mailProTemplateDao.insert( mptDto );
		Integer newMptNo = this.mailProTemplateDao.getCurrvalMptNoSeq();
		
		// 画像に関する処理
		this.setMptFile( page, haUserDto, page.mptDtoEdit.getMptNo(), newMptNo );
		
		return cnt;
	}
	
	/**
	 * 画面情報をメールテンプレテーブルDTOに設定
	 * @param  ページクラス
	 * @return メールテンプレテーブルDTO
	 */
	private MailProTemplateDto setMptTableDto( final Hmma01612Page page, final HansokuUserDto haUserDto ) {
		
		MailProTemplateDto mptDto = new MailProTemplateDto();
		
		mptDto.setCompanyCd( haUserDto.getCompanyCd() );
		mptDto.setMptNo( page.mptDtoEdit.getMptNo() );
		mptDto.setMptCategoryNo( page.mptDtoEdit.getMptCategoryNo() );
		mptDto.setMptName( page.mptName );
		if( false == "common".equals( page.mptCategoryNo ) ) {
			mptDto.setMptCategoryNo( Integer.valueOf( page.mptCategoryNo ) );
		} else {
			mptDto.setMptCategoryNo( null );
		}
		mptDto.setMptTitle( page.mptTitle );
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
		mptDto.setMptText( page.mptText );
		mptDto.setMptFooter( page.mptFooter );
		mptDto.setMptMailFormat( page.smdTxtFormat );
		mptDto.setRegUser( page.mptDtoEdit.getRegUser() );
		mptDto.setRegDate( page.mptDtoEdit.getRegDate() );
		mptDto.setUpdUser( page.mptDtoEdit.getUpdUser() );
		mptDto.setTimestamp( page.mptDtoEdit.getTimestamp() );
		
		return mptDto;
	}
	
	/**
	 * 添付用ファイルに関する処理
	 * @param page
	 * @param hansokuHaUserDto
	 * @throws IOException
	 */
	private void setMptFile( final Hmma01612Page page, final HansokuUserDto haUserDto, final Integer srcMptNo, final Integer destMptNo ) 
	throws IOException {
		
		// 添付画像があれば、テンプレ添付ファイルテンポラリフォルダからテンプレ添付ファイルフォルダにコピーする
		if( true == page.mptImageFlg )  {
			this.copyMptFile( page.attachFileNameItems, page.attachFileNameHt, haUserDto, srcMptNo, destMptNo );
		}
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
	public void moveMptTmp( final Hmma01612Page page ) throws IOException{
		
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
			page.mptNo + 
			File.separator + 
			HmConst.MAIL_HTML_IMG_FOLDER_NAME;
		
		// フォルダ移動
		GrFile.moveDirectory( srcDir + File.separator +	HmConst.MAIL_HTML_IMG_FOLDER_NAME, destDir );
		// 一時フォルダの削除
		GrFile.del( srcDir );
	}
}
