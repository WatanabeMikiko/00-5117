/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.SaveMailToDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;



/**
 * メール送信
 * @author ootsubo
 *
 */
public class Hmma01606Logic extends Hmma016Logic {

	/**
	 * 署名内容の取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public SendMailSignatureDto setSignature( final Integer companyCd, final Integer mpaNo ) {

		MailProAppDto mpaDto =
			this.mailProAppDao.selectById( companyCd, mpaNo );
		if( null == mpaDto || null == mpaDto.getSmsNo() ) {
			return null;
		}

		SendMailSignatureDto smsDto =
			this.sendMailSignatureDao.selectById( companyCd, mpaDto.getSmsNo() );
		if( null == smsDto ) {
			return null;
		} else {
			return smsDto;
		}
	}

	/**
	 * 署名内容の取得(画面リストから選択時)
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public SendMailSignatureDto setSelSignature( final Integer companyCd, final String selSignature ) {

		if( true == GrStr.isBlank( selSignature ) ) {
			return null;
		}

		try {

			SendMailSignatureDto smsDto =
				this.sendMailSignatureDao.selectById( companyCd, Integer.valueOf( selSignature ) );
			if( null == smsDto ) {
				return null;
			} else {
				return smsDto;
			}
		} catch( Exception e ) {
			return null;
		}
	}

	/**
	 * 入力値チェック
	 *
	 */
	public void validateInputData( final Hmma01606Page page ) throws IOException {

		// 宛先が一つも入力されていない場合はエラー
		if( true == GrStr.isBlank( page.mtToAddress )
				&& true == GrStr.isBlank( page.mtCcAddress )
				&& true == GrStr.isBlank( page.mtBccAddress ) ) {
			throw new SRuntimeException( "Wapp1164" );
		}

		// 選択した添付ファイルを追加していない場合は追加操作を促す。
		if( null != page.attachFile ) {
			throw new SRuntimeException( "Wapp116a" );
		}

		// html上の画像ファイルの存在有無
		if( true == SMD_SEND_FORMAT_HTML.equals( page.smdTxtFormat ) ) {
			String bodyTemp =
				( page.smdBodyHtml + page.signatureHtml ).replace(
						"hmma01633.html?printType=2&amp;dataPath=",
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator );
			if( false == this.hmCommonLogic.isExistHtmlImg( bodyTemp ) ) {
				throw new SRuntimeException( "Eapp0041" );
			}
		}
	}

	/**
	 * メール保存処理
	 *
	 */
	public int saveMail( final Hmma01606Page page, final HansokuUserDto haUserDto ) throws IOException {

		// 送信者情報
		MailProAppDto mpaDto =
			this.mailProAppDao.selectById( haUserDto.getCompanyCd(), page.selMpaNo );

		// 宛先(TO)
		List<String> toAddList = this.getMailAddressList( page.mtToAddress );
		// 宛先(CC)
		List<String> ccAddList = this.getMailAddressList( page.mtCcAddress );
		if( true == page.selfSendFlg ) {
			if( null == ccAddList ) {
				ccAddList = new ArrayList<String>();
			}
			ccAddList.add( mpaDto.getMpaMailAddress() );
		}
		// 宛先(BCC)
		List<String> bccAddList = this.getMailAddressList( page.mtBccAddress );

		// 現在日付取得
		Timestamp nowTs = GrDate.getSysTimestamp();
		// 添付ファイル設定
		List<String> attaList = new ArrayList<String>();
		if( null != page.attachFileNameItems ) {
			for( String fileName : page.attachFileNameItems ) {

				String filePath = this.getAttachFilePath( page.attachFileNameHt, fileName, haUserDto, HmConst.SMD_TEMP_FOLDER_NAME );
				if( null == filePath ) {
					continue;
				}
				attaList.add( filePath );
			}
		}
		boolean appendFlg = attaList.size() > 0 ? true : false;

		List<String> toInfoList = this.getMailAddressSaveFormat( page.mtToAddress );

		// 既存のデータの場合、DBデータとフォルダを削除して作り直す
		if( null != page.ssmNo ) {
			SaveSendMailDto ssmDto =
				this.saveSendMailDao.selectById( haUserDto.getCompanyCd(), page.ssmMpaNo, page.ssmNo );

			// 10/12/20 ootsubo 論理削除に変更
//			this.saveSendMailDao.delete( ssmDto );
			this.saveSendMailDao.updateCompDelFlg( ssmDto.getCompanyCd(), ssmDto.getMpaNo(), ssmDto.getSsmNo() );

//			String filePath =
//        		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
//    			File.separator  +
//    			HmConst.COMPANY_FOLDER_NAME +
//    			File.separator +
//    			ssmDto.getCompanyCd() +
//    			File.separator +
//    			HmConst.MAIL_FOLDER_NAME +
//    			File.separator  +
//    			ssmDto.getMpaNo() +
//        		File.separator +
//        		HmConst.SAVE_MAIL_FOLDER_NAME +
//        		File.separator +
//        		ssmDto.getSsmNo();
//
//    	  	GrFile.del( filePath );
		}

		// DB登録
		String query = "SELECT NEXTVAL('save_send_mail_ssm_no_" + haUserDto.getCompanyCd() + "_seq') AS seq";
		int maxSsMNo = this.saveSendMailDao.getNextvalSaveSendMailSsmNoSeq( query );
		SaveSendMailDto ssmDto = this.insSsm(
				haUserDto.getCompanyCd(),
				haUserDto.getHaUserId(),
				nowTs,
				page.subject,
				mpaDto.getMpaNo(),
				appendFlg,
				page.mtToAddress,
				page.selfSendFlg,
				maxSsMNo,
				true == SMD_SEND_FORMAT_TEXT.equals( page.smdTxtFormat ) ? page.signatureText : page.signatureHtml,
				page.reFlg,
				page.smdFlg,
				page.reMailStatusChangeFlg,
				page.mdNo,
				page.smdTxtFormat);
		this.insMailTo(
				maxSsMNo,
				haUserDto.getCompanyCd(),
				mpaDto.getMpaNo(),
				haUserDto.getHaUserId(),
				page.mtToAddress);

        // メール内容をXML形式で保存
		String mailToInputSave = this.getSaveMailAddressInputList( page.mtToAddress );
		String mailCcInputSave = this.getSaveMailAddressInputList( page.mtCcAddress );
		String mailBccInputSave = this.getSaveMailAddressInputList( page.mtBccAddress );
    	MailInfoDto miDto =
    		new MailInfoDto(
    				GrDate.timestampToStr( nowTs, "yyyy/MM/dd HH:mm:ss" ),						// 日時
    				toInfoList,																	// 宛先(TO)情報
    				toAddList,																	// 宛先(TO)アドレス
    				this.getMailAddressSaveFormat( page.mtCcAddress ),							// 宛先(CC)情報
    				ccAddList,																	// 宛先(CC)アドレス
    				this.getMailAddressSaveFormat( page.mtBccAddress ),							// 宛先(BCC)情報
    				bccAddList,																	// 宛先(BCC)アドレス
    				mpaDto.getMpaName(),														// 差出人名
    				mpaDto.getMpaMailAddress(),													// 差出人アドレス
    				page.subject,																// 件名
    				null,																		// 本文
					true == SMD_SEND_FORMAT_TEXT.equals( page.smdTxtFormat ) ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML,		// 本文部のコンテンツタイプ
    				mailToInputSave,															// 保存メール情報の宛先(TO)
    				mailCcInputSave,															// 保存メール情報の宛先(CC)
    				mailBccInputSave															// 保存メール情報の宛先(BCC)

    				);
    	this.outPutMailDataFile( miDto, mpaDto, maxSsMNo, attaList );

    	// 本文
    	if( false == HmConst.SMG_SEND_FORMAT_HTML.equals( page.smdTxtFormat ) ) {
    		// 本文部をtxtファイルに出力
    		this.outputSsmBodyText( ssmDto, page.smdBodyText == null ? "" : page.smdBodyText );
    	} else {
        	// htmlを出力
        	this.outputSsmHtml( ssmDto, page.smdText == null ? "" : page.smdText );
    		// 本文部をtxtファイルに出力
        	page.smdText = page.smdText.replace( "<br>", "\r\n" );
    		page.smdText = page.smdText.replace( "<br/>", "\r\n" );
    		page.smdText = page.smdText.replace( "<br />", "\r\n" );
    		this.outputSsmBodyText( ssmDto, GrStr.removeTags( page.smdText == null ? "" : page.smdText ) );
    	}

    	return maxSsMNo;
	}

	/**
	 * メール内容をXML形式で保存
	 * @param miDto
	 * @throws IOException
	 */
	private void outPutMailDataFile( final MailInfoDto miDto, final MailProAppDto mpaDto,
			final Integer ssmNo, final List<String> attaList ) throws IOException {

	   	// メール情報保持xmlファイルパス
    	String filePass =
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			mpaDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mpaDto.getMpaNo() +
    		File.separator +
    		HmConst.SAVE_MAIL_FOLDER_NAME +
    		File.separator +
    		ssmNo;

    	GrFile.makeDirectory( filePass );

		// シリアライズ
		String serFileName = filePass + File.separator + ssmNo + ".xml";
    	GrFile.serialize( serFileName, miDto );

    	// 添付ファイルも保存
    	for( String attachPath : attaList ) {
			// 一時格納フォルダから送信データフォルダにコピー
    		String fileName = GrFile.getFileName( attachPath );
    		String destPath = filePass + File.separator + HmConst.ATTACH_FOLDER_NAME + File.separator + fileName;
			GrFile.copyFile( attachPath, destPath );
    	}
	}

	/**
	 * 宛先(TO)データ登録
	 * @return
	 */
	private void insMailTo( final Integer maxSsMNo, final Integer companyCd, final Integer mpaNo,
			final String haUserId, final String mtToAddress ) {

		if( null == mtToAddress ) {
			return;
		}

		int maxSmtNo =
    		this.saveMailToDao.selectMaxNo( companyCd, mpaNo, maxSsMNo ) + 1;

		List<String> atesakiList = Arrays.asList( mtToAddress.split( ";" ) );
		for( String atesakiStr : atesakiList ) {

			if( true == GrStr.isBlank( atesakiStr ) ) {
				continue;
			}

			SaveMailToDto smtDto = new SaveMailToDto();
			smtDto.setCompanyCd( companyCd );
			smtDto.setMpaNo( mpaNo );
			smtDto.setSsmNo( maxSsMNo );
			smtDto.setSmtNo( maxSmtNo );
			smtDto.setSmtName( this.getAtesakiName( atesakiStr ) );
			smtDto.setSmtAddress( this.getAtesakiAddress( atesakiStr ) );
			if( true == GrStr.isBlank( smtDto.getSmtName() ) ) {
				smtDto.setSmtName( smtDto.getSmtAddress() );
			}
			smtDto.setRegUser( haUserId );
			smtDto.setRegDate( GrDate.getSysTimestamp() );
			smtDto.setUpdUser( haUserId );
			smtDto.setTimestamp( GrDate.getSysTimestamp() );
			// 登録
			this.saveMailToDao.insert( smtDto );

			maxSmtNo++;
		}
	}

	/**
	 * 宛先となるメールアドレスのリストを取得
	 * @return
	 */
	private String getSaveMailAddressInputList( final String addressStr ) {

		if( null == addressStr ) {
			return null;
		}

		String ret = "";
		List<String> atesakiList = Arrays.asList( addressStr.split( ";" ) );
		for( String str : atesakiList ) {
			if( true == GrStr.isBlank( str ) ) {
				continue;
			}
			str = str.trim();

			ret += str + ";";
		}

		return true == GrStr.isBlank( ret ) ? null : ret;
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
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<FormListDto> selectSignatureFormList( final Integer companyCd ) {

		List<SendMailSignatureDto> li =
			this.sendMailSignatureDao.selectAllOnCompany( companyCd );

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		 for( SendMailSignatureDto sendMailSignatureDto : li ) {

			 final FormListDto fldto = new FormListDto( sendMailSignatureDto.getSmsName(), sendMailSignatureDto.getSmsNo().toString() );
			 formList.add(fldto);
		 }

	    return formList;
	}

	/**
	 * 下書きを取得
	 *
	 * @param companyCd
	 * @param mpaNo
	 * @param ssmNo
	 * @return
	 */
	public SaveSendMailDto getSaveSendMailDto(final Integer companyCd, final Integer mpaNo, final Integer ssmNo) {
		return saveSendMailDao.selectById(companyCd, mpaNo, ssmNo);
	}
}
