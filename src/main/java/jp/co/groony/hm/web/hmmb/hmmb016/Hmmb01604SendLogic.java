/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailBccDto;
import jp.co.groony.hm.dto.MailCcDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailToDto;
import jp.co.groony.hm.dto.SaveMailToDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailDataDto;
import jp.co.groony.hm.dto.SmdLuceneIndexAddDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * ジョイントメールモバイル送信Logic
 * @author shimajiri;2010/09/09
 *
 */
public class Hmmb01604SendLogic extends Hmmb016Logic{

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * 送信元名称取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public String fromName( final Integer companyCd, final Integer mpaNo ) {

		MailProAppDto mpaDto = 
			this.mailProAppDao.selectById( companyCd, mpaNo );

		return mpaDto.getMpaName();
	}

	/**
	 * 下書きメール削除(論理削除)
	 *
	 */
	public void deleteSaveMail( final Hmmb01604SendPage page, final HansokuUserDto haUserDto ) throws IOException {

		SaveSendMailDto ssmDto = 
			this.saveSendMailDao.selectById( haUserDto.getCompanyCd(), page.selMpaNo, page.ssmNo );
		ssmDto.setSsmDelFlg( true );
		try {
			this.saveSendMailDao.update( ssmDto );
		} catch( NotSingleRowUpdatedRuntimeException e ) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * メール保存処理
	 *
	 */
	public int saveMail( final Hmmb01604SendPage page, final HansokuUserDto haUserDto ) throws IOException {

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
//		if( null != page.attachFileNameItems ) {
//			for( String fileName : page.attachFileNameItems ) {
//
//				String filePath = this.getAttachFilePath( page.attachFileNameHt, fileName, haUserDto );
//				if( null == filePath ) {
//					continue;
//				}
//				attaList.add( filePath );
//			}
//		}

//		boolean appendFlg = attaList.size() > 0 ? true : false;

		List<String> toInfoList = this.getMailAddressSaveFormat( page.mtToAddress );

		// 既存のデータの場合、DBデータとフォルダを削除して作り直す
		if( null != page.ssmNo ) {
			SaveSendMailDto ssmDto = 
				this.saveSendMailDao.selectById( haUserDto.getCompanyCd(), page.selMpaNo, page.ssmNo );
			
			// 10/12/20 ootsubo 論理削除に変更
//			this.saveSendMailDao.delete( ssmDto );
			this.saveSendMailDao.updateCompDelFlg( ssmDto.getCompanyCd(), ssmDto.getMpaNo(), ssmDto.getSsmNo() );
			
//			String filePath = 
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//				File.separator  +
//				HmConst.COMPANY_FOLDER_NAME +
//				File.separator +
//				ssmDto.getCompanyCd() +
//				File.separator + 
//				HmConst.MAIL_FOLDER_NAME +
//				File.separator  +
//				ssmDto.getMpaNo() +
//				File.separator +
//				HmConst.SAVE_MAIL_FOLDER_NAME +
//				File.separator +
//				ssmDto.getSsmNo();
//
//			GrFile.del( filePath );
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
//				appendFlg,
				false,
				page.mtToAddress,
				page.selfSendFlg,
				maxSsMNo,
				page.signatureText,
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

		// 本文部をtxtファイルに出力
		this.outputSsmBodyText( ssmDto, page.smdBodyText == null ? "" : page.smdBodyText );
    	
		return maxSsMNo;
	}
	/**
	 * メール送信
	 *
	 */
	public String mailSend( final Hmmb01604SendPage page, final HansokuUserDto haUserDto ) throws IOException {

		// 返信の場合
		String inReplyTo = null;
		String references = null;
		if( true == page.reFlg ) {
			// 受信に対する返信の場合
			if( false == page.smdFlg ) {
				if( true == page.reMailStatusChangeFlg ) {
					Integer mpsNo = 
						this.mailProStatDao.selectByMpsName( haUserDto.getCompanyCd(), page.selMpaNo, HmConst.MP_STD_STAT_END );
					// 排他制御しない
					this.receiptMailDataDao.updateStatus( haUserDto.getCompanyCd(), page.mdNo, mpsNo, haUserDto.getHaUserId(), GrDate.getSysTimestamp() );
				}
			}

			// 返信先情報設定
			inReplyTo = this.getMessageId( page.mdDto );
			references = this.getReferences( page.mdDto );
			if( true == GrStr.isBlank( references ) ) {
				references = inReplyTo;
			} else {
				references += " " + inReplyTo;
			}
		}

		// 送信者情報
		MailProAppDto mpaDto = 
			this.mailProAppDao.selectById( haUserDto.getCompanyCd(), page.selMpaNo );

		// 宛先(TO)
		List<String> toList = this.getSendMailInfoList( page.mtToAddress );
		List<String> toAddList = this.getMailAddressList( page.mtToAddress );
		// 宛先(CC)
		List<String> ccList = this.getSendMailInfoList( page.mtCcAddress );
		List<String> ccAddList = this.getMailAddressList( page.mtCcAddress );
		if( true == page.selfSendFlg ) {
			if( null == ccList ) {
				ccList = new ArrayList<String>();
			}
			if( null == ccAddList ) {
				ccAddList = new ArrayList<String>();
			}
			ccList.add( mpaDto.getMpaMailAddress() + "," + mpaDto.getMpaName() );
			ccAddList.add( mpaDto.getMpaMailAddress() );
			page.mtCcAddress = page.mtCcAddress == null ? "" : page.mtCcAddress;
			page.mtCcAddress += mpaDto.getMpaName() + "<" + mpaDto.getMpaMailAddress() +">;";
		}
		// 宛先(BCC)
		List<String> bccList = this.getSendMailInfoList( page.mtBccAddress );
		List<String> bccAddList = this.getMailAddressList( page.mtBccAddress );

		// 該当アプリの送信フォルダ番号取得
		Integer mpfNo = 
			this.mailProFolderDao.selectByMpfName( haUserDto.getCompanyCd(), mpaDto.getMpaNo(), HmConst.MP_STD_FOLDER_SEND );
		MailProFolderDto mailProFolderDto = 
			this.mailProFolderDao.selectById( haUserDto.getCompanyCd(), mpaDto.getMpaNo(), mpfNo );
		// 10/07/10 ootsubo ext3 ディレクトリ上限対応
		// 蓄積対象フォルダ内のファイル数チェック
		if( true == GrStr.isBlank( mailProFolderDto.getMpfStorageSendName() ) ) {
			int storageCnt = 
				this.sendMailDataDao.selectCntByMpf( 
						mailProFolderDto.getCompanyCd(), 
						mailProFolderDto.getMpaNo(), 
						mailProFolderDto.getMpfNo() );

			if( HmConst.MPF_DIRECTORY_LIMIT <= storageCnt ) {
				mailProFolderDto.setMpfStorageSendName( HmConst.SEND_MAIL_FOLDER_NAME + "2" );
				mailProFolderDto.setMpfStorageSendCnt( 1 );
			} else {
				mailProFolderDto.setMpfStorageSendName( HmConst.SEND_MAIL_FOLDER_NAME );
				mailProFolderDto.setMpfStorageSendCnt( storageCnt + 1 );
			}
		} else {
			if( HmConst.MPF_DIRECTORY_LIMIT <= mailProFolderDto.getMpfStorageSendCnt() ) {
				if( HmConst.SEND_MAIL_FOLDER_NAME.length() < mailProFolderDto.getMpfStorageSendName().length() ) {
					mailProFolderDto.setMpfStorageSendName( 
							HmConst.SEND_MAIL_FOLDER_NAME + ( Integer.parseInt( mailProFolderDto.getMpfStorageSendName().substring( 4 ) ) + 1 ) );
				} else {
					mailProFolderDto.setMpfStorageSendName( 
							mailProFolderDto.getMpfStorageSendName() + "2" );
				}
				mailProFolderDto.setMpfStorageSendCnt( 1 );
			} else {
				mailProFolderDto.setMpfStorageSendCnt( mailProFolderDto.getMpfStorageSendCnt() + 1 );
			}
		}
		this.mailProFolderDao.updateStorageInfoSend(
				mailProFolderDto.getCompanyCd(), mailProFolderDto.getMpaNo(), mailProFolderDto.getMpfNo(), 
				mailProFolderDto.getMpfStorageSendName(), mailProFolderDto.getMpfStorageSendCnt() );

		// 現在日付取得
		Timestamp nowTs = GrDate.getSysTimestamp();
//		// テンプレ番号取得
//		Integer mptNo = null;
//		if( null != page.refMptNo ) {
//		mptNo = page.refMptNo;
//		}
		// 添付ファイル設定
//		List<String> attaList = new ArrayList<String>();
//		if( null != page.attachFileNameItems ) {
//			for( String fileName : page.attachFileNameItems ) {
//
//				String filePath = this.getAttachFilePath( page.attachFileNameHt, fileName, haUserDto );
//				if( null == filePath ) {
//					continue;
//				}
//				attaList.add( filePath );
//			}
//		}
//		boolean appendFlg = attaList.size() > 0 ? true : false;

		// DB登録
		SendMailDataDto smdDto = 
			this.insSmd( 
					haUserDto.getCompanyCd(), 
					haUserDto.getHaUserId(),
					nowTs, 
					page.subject, 
					mpaDto.getMpaNo(),
//					appendFlg,
					false,
					null,
					mailProFolderDto,
					page.mtToAddress);
		this.insMailTo( 
				smdDto.getSmdNo(),
				haUserDto.getCompanyCd(), 
				haUserDto.getHaUserId(),
				page.mtToAddress);
		this.insMailCc( 
				smdDto.getSmdNo(),
				haUserDto.getCompanyCd(), 
				haUserDto.getHaUserId(),
				page.mtCcAddress);
		this.insMailBcc( 
				smdDto.getSmdNo(),
				haUserDto.getCompanyCd(), 
				haUserDto.getHaUserId(),
				page.mtBccAddress);

		// SMTPサーバ情報設定
		String account = GrStr.isBlank( mpaDto.getSmtpAccount() ) == true ? mpaDto.getMpaAccount() : mpaDto.getSmtpAccount();
		String password = GrStr.isBlank( mpaDto.getSmtpPassword() ) == true ? mpaDto.getMpaPassword() : mpaDto.getSmtpPassword();
		this.hmMailSender.setSmtpSvrInfo( 
				mpaDto.getSmtpServer(), 
				account, 
				password,
				mpaDto.getSmtpPort(),
				mpaDto.isSmtpAuth() == true ? "true" : "false",
						HmConst.CONTENT_TYPE_PLAIN,
						mpaDto.isSmtpsFlg() );
		// HTMLメールの場合に画像URLを絶対パスに変更
		String sendText = page.smdTextSend == null ? "" : page.smdTextSend;
		if( true == HmConst.SMG_SEND_FORMAT_HTML.equals( page.smdTxtFormat ) ) {
			// HTML内のファイルパスを取得
//			page.htmlImgFileList = this.hmCommonLogic.getFilePathFromHtmlImg2( sendText );
			sendText = sendText.replace( "../../../../hm_data/", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );

			// 09/09/10 ootsubo 
			// １の置換は意味が無いので２も実行
			// （tiny_mce.jsのバージョンアップによりエスケープシーケンス等の扱い等が変わったと思われる。）
			// １．
			String imgSrcPath = 
				this.hmProp.rPropStr( HmConst.HM_WEBAPP_ROOT_PROPKEY ) +
				"view/hmma/hmma016/hmma01633.html";
			sendText = sendText.replace( imgSrcPath, "hmma01633.html" );
			sendText = sendText.replace( "hmma01633.html?printType=2&amp;dataPath=", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );
			// ２．
			imgSrcPath = 
				"/hm/view/hmma/hmma016/hmma01633.html";
			sendText = sendText.replace( imgSrcPath, "hmma01633.html" );
			sendText = sendText.replace( "hmma01633.html?printType=2&dataPath=", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );
		}

		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				page.subject,					// 件名
				sendText == null ? "" : sendText,	// 内容
						toList, 						// 宛先(TO)
						ccList,							// 宛先(CC)
						bccList,						// 宛先(BCC)
						mpaDto.getMpaMailAddress(), 	// 送信者アドレス
						mpaDto.getMpaName(), 			// 送信者名
//						attaList,						// 添付ファイル
						null,
						null,
						page.confirmOpenFlg,
						inReplyTo,
						references
		);
		// 送信
		try {
			this.hmMailSender.send();
		} catch( Exception e ) {
			// 10/09/28 ootsubo
			// 例外をthrowしない為、ロールバックしないのでdb削除をここで行う。
			// to・cc・bccはcascadeにより削除される。
			this.sendMailDataDao.deleteById( haUserDto.getCompanyCd(), smdDto.getSmdNo() );

			// 未送信としてメール内容を保存
			this.saveMail( page, page.getHansokuUserDto() );
			return "Eapp1165";
		}

		if( true == HmConst.SMG_SEND_FORMAT_HTML.equals( page.smdTxtFormat ) ) {
			// 本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			page.smdTextSend = page.smdTextSend.replace( HmConst.RITCH_TEXT_SLUSH, "/" );
			page.smdTextSend = page.smdTextSend.replace( "\\", "/" );

//			// 一時フォルダからメールテンプレフォルダへHTML画像を移動
//			if( null != page.smdHtmlTempDir ) {
//				this.moveHtmlImgTmp( smdDto, page.smdHtmlTempDir );
//			}
//
//			String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.smdHtmlTempDir + "/";
//			String destStr = smdDto.getMpaNo() + "/" + smdDto.getMpfNo() + "/" + smdDto.getSmdStorageSendName() + "/" + smdDto.getSmdNo() + "/";
//			page.smdTextSend = page.smdTextSend.replace( srcStr, destStr );
		}

		// メール内容をXML形式で保存
		MailInfoDto miDto = 
			new MailInfoDto( 
					GrDate.timestampToStr( nowTs, "yyyy/MM/dd HH:mm:ss" ),						// 日時
					this.getMailAddressSaveFormat( page.mtToAddress ),							// 宛先(TO)情報
					toAddList,																	// 宛先(TO)アドレス
					this.getMailAddressSaveFormat( page.mtCcAddress ),							// 宛先(CC)情報
					ccAddList,																	// 宛先(CC)アドレス
					this.getMailAddressSaveFormat( page.mtBccAddress ),							// 宛先(BCC)情報
					bccAddList,																	// 宛先(BCC)アドレス
					mpaDto.getMpaName(),														// 差出人名
					mpaDto.getMpaMailAddress(),													// 差出人アドレス
					page.subject,																// 件名
					null,																		// 本文 
					SMD_SEND_FORMAT_TEXT.equals( page.smdTxtFormat ) == true ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML	// 本文部のコンテンツタイプ
			);
		this.outPutMailDataFile( miDto, mpaDto, mailProFolderDto, smdDto.getSmdNo(), null );

//		if( false == HmConst.SMG_SEND_FORMAT_HTML.equals( page.smdTxtFormat ) ) {
		// 本文部をtxtファイルに出力
		this.outputBodyText( smdDto, page.smdTextSend == null ? "" : page.smdTextSend );
//		} else {
//		// htmlを出力
//		this.outputHtml( smdDto, page.smdTextSend == null ? "" : page.smdTextSend );
		// 本文部をtxtファイルに出力
//		page.smdTextSend = page.smdTextSend.replace( "<br>", "\r\n" );
//		page.smdTextSend = page.smdTextSend.replace( "<br/>", "\r\n" );
//		page.smdTextSend = page.smdTextSend.replace( "<br />", "\r\n" );
//		this.outputBodyText( smdDto, GrStr.removeTags( page.smdTextSend == null ? "" : page.smdTextSend ) );
//		}

		// ヘッダ情報をtxtファイルに出力
		try {
			this.outputAllHeadersInfo( smdDto, this.hmMailSender.getHeaderText() );
		} catch( MessagingException e ) {
			// 何もしない
		}

		// luceneインデックス更新予定TBLへの登録を行う。
		this.insertLuceneIndexAdd( smdDto );

		return null;
	}
//	/**
//	 * 添付ファイルのパスを取得
//	 * @param ht
//	 * @param fileName
//	 * @param haUserDto
//	 * @return
//	 */
//	private String getAttachFilePath( final Hashtable<String, Integer> ht, final String fileName, final HansokuUserDto haUserDto ) {
//
//		try {
//			Integer idx = ht.get( fileName );
//
//			String attachFilePath = 
//				this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
//				HmConst.COMPANY_FOLDER_NAME + 
//				File.separator +
//				haUserDto.getCompanyCd() + 
//				File.separator +
//				HmConst.USER_FOLDER_NAME + 
//				File.separator +
//				haUserDto.getHaUserDataDir() + 
//				File.separator +
//				HmConst.SMD_TEMP_FOLDER_NAME + 
//				File.separator +
//				idx + 
//				File.separator +
//				fileName;
//
//			return attachFilePath;
//
//		} catch( Exception ex ) {
//			return null;
//		}
//	}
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
	 * 送信メールデータ登録
	 * @return カレントのsmdNoを返す
	 */
	private SendMailDataDto insSmd( final Integer companyCd, final String haUserId,  
			final Timestamp smdSendDate, final String smdSubject, 
			final Integer mpaNo, final boolean smdAppendFlg, 
			final Integer mptNo, final MailProFolderDto mailProFolderDto, final String mtToAddress ) {

		SendMailDataDto smdDto = new SendMailDataDto();

		String query = "SELECT NEXTVAL('send_mail_data_smd_no_" + companyCd + "_seq') AS seq";
		smdDto.setSmdNo( this.sendMailDataDao.getNextvalSendMailDataSmdNoSeq( query ) );

		smdDto.setCompanyCd( companyCd );
		smdDto.setSmdSendDate( smdSendDate );
		if( null != smdSubject && 950 <= smdSubject.length() ) {
			smdDto.setSmdSubject( smdSubject.substring( 0, 950 ) + "..." );
		} else {
			smdDto.setSmdSubject( smdSubject );
		}
		smdDto.setMpaNo( mpaNo );
		// 10/06/02 ootsubo 
		// 送信メールの担当者は、その宛先(顧客情報)の担当者ではなく、メール送信を行ったユーザを設定するよう修正。
		if( null != mtToAddress ) {
			List<String> atesakiList = Arrays.asList( mtToAddress.split( ";" ) );
			KokyakuDto kyaDto =
				this.kokyakuDao.selByMailAddress( companyCd, this.getAtesakiAddress( atesakiList.get(0) ) );
			if( null != kyaDto ) {
				smdDto.setHaUserId( kyaDto.getKyaTantouCd() );
			}
		}
		smdDto.setHaUserId( haUserId );
		smdDto.setSmdAppendFlg( smdAppendFlg );
		smdDto.setMpfNo( mailProFolderDto.getMpfNo() );
		smdDto.setSmdStorageSendName( mailProFolderDto.getMpfStorageSendName() );
		smdDto.setRegUser( haUserId );
		smdDto.setRegDate( GrDate.getSysTimestamp() );
		smdDto.setUpdUser( haUserId );
		smdDto.setTimestamp( GrDate.getSysTimestamp() );
		// 登録
		this.sendMailDataDao.insert( smdDto );

		return smdDto;
	}

	/**
	 * 宛先(TO)データ登録
	 * @return
	 */
	private void insMailTo( final Integer currvalSmdNo, final Integer companyCd, 
			final String haUserId, final String mtToAddress ) {

		if( null == mtToAddress ) {
			return;
		}

		List<String> atesakiList = Arrays.asList( mtToAddress.split( ";" ) );
		for( String atesakiStr : atesakiList ) {

			if( true == GrStr.isBlank( atesakiStr ) ) {
				continue;
			}

			MailToDto mtDto = new MailToDto();
			mtDto.setCompanyCd( companyCd );
			mtDto.setSmdNo( currvalSmdNo );
			mtDto.setMtName( this.getAtesakiName( atesakiStr ) );
			mtDto.setMtAddress( this.getAtesakiAddress( atesakiStr ) );
			if( true == GrStr.isBlank( mtDto.getMtName() ) ) {
				mtDto.setMtName( mtDto.getMtAddress() );
			}
			mtDto.setRegUser( haUserId );
			mtDto.setRegDate( GrDate.getSysTimestamp() );
			mtDto.setUpdUser( haUserId );
			mtDto.setTimestamp( GrDate.getSysTimestamp() );
			// 登録
			this.mailToDao.insert( mtDto );
		}
	}

	/**
	 * 宛先(CC)データ登録
	 * @return
	 */
	private void insMailCc( final Integer currvalSmdNo, final Integer companyCd, 
			final String haUserId, final String mtCcAddress ) {

		if( null == mtCcAddress ) {
			return;
		}

		List<String> atesakiList = Arrays.asList( mtCcAddress.split( ";" ) );
		for( String atesakiStr : atesakiList ) {

			if( true == GrStr.isBlank( atesakiStr ) ) {
				continue;
			}

			MailCcDto mcDto = new MailCcDto();
			mcDto.setCompanyCd( companyCd );
			mcDto.setSmdNo( currvalSmdNo );
			mcDto.setMcName( this.getAtesakiName( atesakiStr ) );
			mcDto.setMcAddress( this.getAtesakiAddress( atesakiStr ) );
			if( true == GrStr.isBlank( mcDto.getMcName() ) ) {
				mcDto.setMcName( mcDto.getMcAddress() );
			}
			mcDto.setRegUser( haUserId );
			mcDto.setRegDate( GrDate.getSysTimestamp() );
			mcDto.setUpdUser( haUserId );
			mcDto.setTimestamp( GrDate.getSysTimestamp() );
			// 登録
			this.mailCcDao.insert( mcDto );
		}
	}

	/**
	 * 宛先(BCC)データ登録
	 * @return
	 */
	private void insMailBcc( final Integer currvalSmdNo, final Integer companyCd, 
			final String haUserId, final String mtBccAddress ) {

		if( null == mtBccAddress ) {
			return;
		}

		List<String> atesakiList = Arrays.asList( mtBccAddress.split( ";" ) );
		for( String atesakiStr : atesakiList ) {

			if( true == GrStr.isBlank( atesakiStr ) ) {
				continue;
			}

			MailBccDto mbDto = new MailBccDto();
			mbDto.setCompanyCd( companyCd );
			mbDto.setSmdNo( currvalSmdNo );
			mbDto.setMbName( this.getAtesakiName( atesakiStr ) );
			mbDto.setMbAddress( this.getAtesakiAddress( atesakiStr ) );
			if( true == GrStr.isBlank( mbDto.getMbName() ) ) {
				mbDto.setMbName( mbDto.getMbAddress() );
			}
			mbDto.setRegUser( haUserId );
			mbDto.setRegDate( GrDate.getSysTimestamp() );
			mbDto.setUpdUser( haUserId );
			mbDto.setTimestamp( GrDate.getSysTimestamp() );
			// 登録
			this.mailBccDao.insert( mbDto );
		}
	}
//	/**
//	 * メール使用画像の一時フォルダを正規フォルダに移動する
//	 * @throws IOException、SRuntimeException
//	 */
//	private void moveHtmlImgTmp( final SendMailDataDto smdDto, final String smdHtmlTempDir ) throws IOException{
//
//		// テンポラリフォルダ
//		String srcDir =
//			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
//			File.separator +
//			HmConst.COMPANY_FOLDER_NAME + 
//			File.separator +
//			smdDto.getCompanyCd() + 
//			File.separator + 
//			HmConst.MAIL_FOLDER_NAME + 
//			File.separator + 
//			HmConst.TEMP_FOLDER_NAME + 
//			File.separator + 
//			smdHtmlTempDir;
//
//		// メール格納フォルダ
//		String destDir =
//			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
//			File.separator +
//			HmConst.COMPANY_FOLDER_NAME + 
//			File.separator +
//			smdDto.getCompanyCd() + 
//			File.separator + 
//			HmConst.MAIL_FOLDER_NAME + 
//			File.separator + 
//			smdDto.getMpaNo() + 
//			File.separator + 
//			smdDto.getMpfNo() +
//			File.separator + 
//			( smdDto.getSmdStorageSendName() == null ? HmConst.SEND_MAIL_FOLDER_NAME : smdDto.getSmdStorageSendName() ) +
//			File.separator +
//			smdDto.getSmdNo() + 
//			File.separator + 
//			HmConst.MAIL_HTML_IMG_FOLDER_NAME;
//
//		// フォルダ移動
//		GrFile.moveDirectory( srcDir + File.separator +	HmConst.MAIL_HTML_IMG_FOLDER_NAME, destDir );
//		// 一時フォルダの削除
//		GrFile.del( srcDir );
//	}

	/**
	 * メール内容をXML形式で保存
	 * @param miDto
	 * @throws IOException
	 */
	private void outPutMailDataFile( final MailInfoDto miDto, final MailProAppDto mpaDto, 
			final MailProFolderDto mailProFolderDto, final Integer smdNo, final List<String> attaList ) throws IOException {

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
			mailProFolderDto.getMpfNo() +
			File.separator +
			mailProFolderDto.getMpfStorageSendName() +
			File.separator +
			smdNo;

		GrFile.makeDirectory( filePass );

		// シリアライズ
		String serFileName = filePass + File.separator + smdNo + ".xml";
		GrFile.serialize( serFileName, miDto );

		// 添付ファイルも保存
//		for( String attachPath : attaList ) {
//			// 一時格納フォルダから送信データフォルダにコピー
//			String fileName = GrFile.getFileName( attachPath );
//			String destPath = filePass + File.separator + HmConst.ATTACH_FOLDER_NAME + File.separator + fileName;
//			GrFile.copyFile( attachPath, destPath );
//		}
	}
	/**
	 * 本文部をtxtファイルに出力
	 * (text/plain)
	 * @param message
	 */
	private void outputBodyText( final SendMailDataDto smdDto, final String body ) 
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		String bodyTxtFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
			File.separator +
			smdDto.getMpfNo() +
			File.separator +
			smdDto.getSmdStorageSendName() +
			File.separator +
			smdDto.getSmdNo() +
			File.separator +
			smdDto.getSmdNo() + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyTxtFilePath ), "utf-8" );

		fw.write( body );
		fw.close();
	}
//	/**
//	* htmlファイルを出力
//	* (text/html)
//	* @param message
//	*/
//	private void outputHtml( final SendMailDataDto smdDto, final String body ) 
//	throws UnsupportedEncodingException, FileNotFoundException, IOException {

//	String bodyHtmlFilePath =
//	this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
//	File.separator  +
//	HmConst.COMPANY_FOLDER_NAME +
//	File.separator +
//	smdDto.getCompanyCd() +
//	File.separator + 
//	HmConst.MAIL_FOLDER_NAME +
//	File.separator  +
//	smdDto.getMpaNo() +
//	File.separator +
//	smdDto.getMpfNo() +
//	File.separator +
//	smdDto.getSmdStorageSendName() +
//	File.separator +
//	smdDto.getSmdNo() +
//	File.separator +
//	smdDto.getSmdNo() + ".html";

//	Writer fw = new OutputStreamWriter( new FileOutputStream( bodyHtmlFilePath ), "utf-8" );

//	String writeBody =
//	"<html>\n" +
//	"<head>\n" +
//	"<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\"/>\n" +
//	"</head>\n" +
//	"<body>" +
//	body +
//	"</body>" +
//	"</html>";

//	fw.write( writeBody );
//	fw.close();
//	}

	/**
	 * ヘッダ情報をtxtファイルに出力
	 * @param message
	 */
	private void outputAllHeadersInfo( final SendMailDataDto smdDto, final String headerText ) 
	throws MessagingException, UnsupportedEncodingException, FileNotFoundException, IOException {

		String headerFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
			File.separator +
			smdDto.getMpfNo() +
			File.separator +
			smdDto.getSmdStorageSendName() +
			File.separator +
			smdDto.getSmdNo() +
			File.separator +
			HmConst.SEND_MAIL_HEADER_FILE_NAME + smdDto.getSmdNo() + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( headerFilePath ), "UTF-8" );

		fw.write( headerText );
		fw.close();
	}
	/**
	 * 送信メールluceneインデックス更新予定データ登録
	 * @param rmdDto
	 */
	private void insertLuceneIndexAdd( final SendMailDataDto smdDto ) throws IOException {

		SmdLuceneIndexAddDto dto = 
			this.smdLuceneIndexAddDao.selectById( smdDto.getCompanyCd(), smdDto.getMpaNo(), smdDto.getSmdNo() );
		if( null != dto ) {
			this.smdLuceneIndexAddDao.delete( dto );
		}

		SmdLuceneIndexAddDto sliaDto = new SmdLuceneIndexAddDto();
		sliaDto.setCompanyCd( smdDto.getCompanyCd() );
		sliaDto.setMpaNo( smdDto.getMpaNo() );
		sliaDto.setSmdNo( smdDto.getSmdNo() );
		sliaDto.setUpdKbn( HmConst.MAIL_LUCENE_INDEX_UPD_KBN_INS );
		sliaDto.setRegUser( "system" );
		sliaDto.setRegDate( GrDate.getSysTimestamp() );
		sliaDto.setUpdUser( "system" );
		sliaDto.setTimestamp( GrDate.getSysTimestamp() );
		// 10/07/14 ootsubo
		sliaDto.setMpfNo( smdDto.getMpfNo() );
		HmProp hmProp = new HmProp();
		String lucenePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			smdDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			smdDto.getMpaNo() +
			File.separator  +
			smdDto.getMpfNo() +
			File.separator  +
			smdDto.getSmdStorageSendName() +
			File.separator  +
			HmConst.LUCENE_ROOT;
		sliaDto.setLucenePath( lucenePath );
		sliaDto.setStorageSendName( smdDto.getSmdStorageSendName() );

		this.smdLuceneIndexAddDao.insert( sliaDto );
	}


}
