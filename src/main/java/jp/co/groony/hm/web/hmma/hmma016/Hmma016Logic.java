/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailLuceneAnalyzer;
import jp.co.groony.hm.HmMailLuceneUtil;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dao.MailBccDao;
import jp.co.groony.hm.dao.MailCcDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProDispSettingsDao;
import jp.co.groony.hm.dao.MailProDivideDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.MailToDao;
import jp.co.groony.hm.dao.MpaUserDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.RmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.SaveMailToDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SendMailSignatureDao;
import jp.co.groony.hm.dao.SmdLuceneIndexAddDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailProDispSettingsDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.MpaUserDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.queryParser.QueryParser;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.TopDocs;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ジョイントメール機能　スーパークラス
 * @author ootsubo
 *
 */
public class Hmma016Logic extends HmmaLogic {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * メールグループ未設定の呼称
	 */
	private static final String GRP_NO_SETTING = "グループ未設定";
	/**
	 * 書式区分（テキスト）
	 */
	protected static final String SMD_SEND_FORMAT_TEXT = "1";
	/**
	 * 書式区分（HTML）
	 */
	protected static final String SMD_SEND_FORMAT_HTML = "2";

/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	/**
	 * 検索条件[状態]の項目値
	 */
	public static final String STAT_ALL_VALUE = "all";
	/**
	 * 検索条件[状態]の項目ラベル
	 */
	public static final String STAT_ALL_LABEL = "【全て表示】";

	/**
	 * アプリ一覧の１行に対する表示列数
	 */
	public static final int MPA_COLS = 5;

	/**
	 * フォルダ一覧の１行に対する表示列数
	 */
	public static final int MPF_COLS = 5;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * ジョイントメール状況テーブルDAO
	 */
	public MailProStatDao mailProStatDao;

	/**
	 * ジョイントメールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * 受信メールデータテーブルDAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;

	/**
	 * 送信メールデータテーブルDAO
	 */
	public SendMailDataDao sendMailDataDao;

	/**
	 * メール宛先(TO)テーブルDAO
	 */
	public MailToDao mailToDao;

	/**
	 * メール宛先(CC)テーブルDAO
	 */
	public MailCcDao mailCcDao;

	/**
	 * メール宛先(BCC)テーブルDAO
	 */
	public MailBccDao mailBccDao;

	/**
	 * メールデータDAO
	 */
	public MailDataDao mailDataDao;

	/**
	 * メール基本データDAO
	 */
	public MailStdDataDao mailStdDataDao;

	/**
	 * メールテンプレートテーブルDAO
	 */
	public MailProTemplateDao mailProTemplateDao;

//	/**
//	 * メールグループテーブルDAO
//	 */
//	public MailGroupDao mailGroupDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * ユーザ操作権限DAO
	 */
	public UserServicePartDao userServicePartDao;

	/**
	 * 未送信メールデータテーブルDAO
	 */
	public SaveSendMailDao saveSendMailDao;

	/**
	 * 未送信メール宛先データテーブルDAO
	 */
	public SaveMailToDao saveMailToDao;

	/**
	 * 署名データテーブルDAO
	 */
	public SendMailSignatureDao sendMailSignatureDao;

	/**
	 * 送信メールluceneインデックス更新予定データTBL DAO
	 */
	public SmdLuceneIndexAddDao smdLuceneIndexAddDao;

	/**
	 * 受信メールluceneインデックス作成予定データTBL DAO
	 */
	public RmdLuceneIndexAddDao rmdLuceneIndexAddDao;

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * Lucene util
	 */
	public HmMailLuceneUtil hmMailLuceneUtil;

	/**
	 * 顧客グループ共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * 顧客グループ共通DAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * ジョイントメール振分テーブルDAO
	 */
	public MailProDivideDao mailProDivideDao;

	/**
	 * ジョイントメールでの画面表示設定TBL DAO
	 */
	public MailProDispSettingsDao mailProDispSettingsDao;
	
	/**
	 * メールアプリ参照権限TBL DAO
	 */
	public MpaUserDao mpaUserDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ユーザ情報取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public HansokuUserDto getHaUser( final Integer companyCd, final String haUserId ) {

		return this.hansokuUserDao.selectById( companyCd, haUserId );
	}

	/**
	 * ジョイントメールフォルダリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderRowDto> getMpfRowList
	( final Integer companyCd, final Integer mpaNo ) {

		List<MailProFolderDto> mpfList =
			this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null, false );

		return this.setMpfRowList( companyCd, mpaNo, mpfList );
	}

	/**
	 * ジョイントメールフォルダリストを指定した表示列数で整理する
	 * @param companyCd
	 * @return
	 */
	public List<MailProFolderRowDto> setMpfRowList( final Integer companyCd, final Integer mpaNo, final List<MailProFolderDto> mpfList ) {

		List<MailProFolderRowDto> mpfRowList = new ArrayList<MailProFolderRowDto>();
		MailProFolderRowDto mpfRowDto = new MailProFolderRowDto();
		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );

		if( mpfList == null || mpfList.size() <= 0 ) {
			return mpfRowList;
		}

        for( int i = 0; i < mpfList.size(); i++ ) {

        	if( 0 != i && 0 == ( i % MPF_COLS ) ) {

        		mpfRowList.add( mpfRowDto );
        		mpfRowDto = new MailProFolderRowDto();
        		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );
        	}

        	if( null != mpfList.get(i) &&
        			true == HmConst.MP_STD_FOLDER_YET_SEND.equals( mpfList.get(i).getMpfName() ) ) {
        		// 全件数取得
        		mpfList.get(i).setNotReadedCnt( this.selectDraftCnt( companyCd, mpaNo ) );
        	}

        	mpfRowDto.getMpfColItems().add( mpfList.get(i) );
        }

        if( mpfRowDto.getMpfColItems().size() > 0 ) {
        	mpfRowList.add( mpfRowDto );
        }

		return mpfRowList;
	}

	/**
	 * メールグループ名取得
	 * @return
	 */
	public String selectMailGrpName( final Integer mailGrpCd ) {

		if( null == mailGrpCd ) {
			return GRP_NO_SETTING;
		}

		KokyakuKanriGroupDto kokyakuKanriGroupDto =
			this.kokyakuKanriGroupDao.selectById( mailGrpCd );

		return kokyakuKanriGroupDto.getKokyakuGroupName() != null ? kokyakuKanriGroupDto.getKokyakuGroupName() : GRP_NO_SETTING;
	}

	/**
	 * 入力項目[フォルダリスト]に含めないフォルダの番号を取得
	 * @param smdFlg
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public Integer getNotInFolderNo( final boolean smdFlg,  final Integer companyCd,  final Integer mpaNo ) {

		if( false == smdFlg ) {
			return this.mailProFolderDao.selectByMpfName( companyCd, mpaNo, HmConst.MP_STD_FOLDER_SEND );
		} else {
			return this.mailProFolderDao.selectByMpfName( companyCd, mpaNo, HmConst.MP_STD_FOLDER_REC );
		}
	}

	/**
	 * フォルダ一覧取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderDto> getMpfList( final Integer companyCd, final Integer mpaNo, final boolean noYetSendFolder ) {

		return this.mailProFolderDao.selectByCompanyCdMpaNo( companyCd, mpaNo, null, noYetSendFolder );
	}
	
	/**
	 * アカウントの参照権限チェック
	 * @return
	 */
	public boolean checkMpaHaveAuthority(  final Integer companyCd, final Integer mpaNo, final String haUserId ) {
		
		MpaUserDto mpaUserDto = 
			this.mpaUserDao.selectById( companyCd, mpaNo, haUserId );
		
		if( null == mpaUserDto ) {
			return false;
		} else {
			return true;
		}
	}

/*----------------------------------------------*/
/* メソッド(01606、01624)						*/
/*----------------------------------------------*/
	/**
	 * 宛先となるメールアドレスと宛先名称をカンマ区切りの文字列で保持するリストを取得
	 * @return
	 */
	protected List<String> getSendMailInfoList( final String addressStr ) {

		if( null == addressStr ) {
			return null;
		}

		List<String> addressList = new ArrayList<String>();

		List<String> atesakiList = Arrays.asList( addressStr.split( ";" ) );
		for( String str : atesakiList ) {
			if( true == GrStr.isBlank( str ) ) {
				continue;
			}
			str = str.trim();
			if( true == GrStr.isMatchRegularExpression( str, HmConst.PATTERN_MAIL_ADDRESS ) ) {
				addressList.add( str );
			} else {
				int sta = str.indexOf("<");
				int end = str.indexOf(">");
				if( 0 > sta || 0 > end ) {
					Object[] args = { str };
					throw new SRuntimeException( "Wapp1165", args );
				}
				String name = str.substring( 0, sta );
				String address = str.substring( sta+1, end );
				if( false == GrStr.isMatchRegularExpression( address, HmConst.PATTERN_MAIL_ADDRESS ) ) {
					String errorStr = str;
					errorStr = errorStr.replace( "<", "&lt;" );
					errorStr = errorStr.replace( ">", "&gt;" );
					Object[] args = { str };
					throw new SRuntimeException( "Wapp1165", args );
				}
				addressList.add( address.trim() + "," + name );
			}
		}

		return addressList;
	}

	/**
	 * 宛先となるメールアドレスのリストを取得
	 * @return
	 */
	protected List<String> getMailAddressList( final String addressStr ) {

		if( null == addressStr ) {
			return null;
		}

		List<String> addressList = new ArrayList<String>();

		List<String> atesakiList = Arrays.asList( addressStr.split( ";" ) );
		for( String str : atesakiList ) {
			if( true == GrStr.isBlank( str ) ) {
				continue;
			}
			str = str.trim();
			if( true == GrStr.isMatchRegularExpression( str, HmConst.PATTERN_MAIL_ADDRESS ) ) {
				addressList.add( str );
			} else {
				int sta = str.indexOf("<");
				int end = str.indexOf(">");
				if( 0 > sta || 0 > end ) {
					Object[] args = { str };
					throw new SRuntimeException( "Wapp1165", args );
				}
				String address = str.substring( sta+1, end );
				if( false == GrStr.isMatchRegularExpression( address, HmConst.PATTERN_MAIL_ADDRESS ) ) {
					String errorStr = str;
					errorStr = errorStr.replace( "<", "&lt;" );
					errorStr = errorStr.replace( ">", "&gt;" );
					Object[] args = { str };
					throw new SRuntimeException( "Wapp1165", args );
				}
				addressList.add( address.trim() );
			}
		}

		return addressList;
	}

	/**
	 * 宛先となるメールアドレスをxmlに保存する形式で返す
	 * @return
	 */
	protected List<String> getMailAddressSaveFormat( final String addressStr ) {

		if( null == addressStr ) {
			return null;
		}

		List<String> addressList = new ArrayList<String>();

		List<String> atesakiList = Arrays.asList( addressStr.split( ";" ) );
		for( String str : atesakiList ) {
			str = str.trim();
			if( true == GrStr.isMatchRegularExpression( str, HmConst.PATTERN_MAIL_ADDRESS ) ) {
				addressList.add( str );
			} else {
				int sta = str.indexOf("<");
				int end = str.indexOf(">");
				if( 0 > sta && 0 > end ) {
					continue;
				}
				String address = str.substring( sta+1, end );
				String name = str.substring( 0, sta );
				if( true == GrStr.isBlank( name ) ) {
					addressList.add( address );
				} else {
					addressList.add( name + "【" + address + "】" );
				}
			}
		}

		return addressList;
	}

	/**
	 * 入力された宛先から、宛先の名称を返す。
	 * メールアドレス手入力の場合は、アドレスを返す。
	 * @return
	 */
	protected String getAtesakiName( String atesakiStr ) {

		if( null == atesakiStr ) {
			return null;
		}

		atesakiStr = atesakiStr.trim();
		if( true == GrStr.isMatchRegularExpression( atesakiStr, HmConst.PATTERN_MAIL_ADDRESS ) ) {
			return atesakiStr;
		} else {
			int sta = atesakiStr.indexOf("<");
			int end = atesakiStr.indexOf(">");
			if( 0 > sta && 0 > end ) {
				return atesakiStr;
			}
			return atesakiStr.substring( 0, sta );
		}
	}

	/**
	 * 入力された宛先から、宛先のアドレスを返す。
	 * @return
	 */
	protected String getAtesakiAddress( String atesakiStr ) {

		if( null == atesakiStr ) {
			return null;
		}

		atesakiStr = atesakiStr.trim();
		if( true == GrStr.isMatchRegularExpression( atesakiStr, HmConst.PATTERN_MAIL_ADDRESS ) ) {
			return atesakiStr;
		} else {
			int sta = atesakiStr.indexOf("<");
			int end = atesakiStr.indexOf(">");
			if( 0 > sta && 0 > end ) {
				return null;
			}
			return atesakiStr.substring( sta+1, end );
		}
	}

	/**
	 * 返信先情報取得(In-Reply-To)
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws MessagingException
	 */
	protected String getMessageId( final MailDataDto mdDto ) {

		String ret = null;

		try {

			String headFilePath =
	    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
	    		File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				mdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				mdDto.getMpaNo() +
				File.separator +
				mdDto.getMpfNo() +
				File.separator +
				mdDto.getStorageFolderName() +
	    		File.separator +
	    		mdDto.getMdNo() +
	    		File.separator +
	    		"header_" + mdDto.getMdNo() + ".txt";

			if( true == GrFile.isExistFile( headFilePath ) ) {
				FileInputStream is = new FileInputStream( headFilePath );
				MimeMessage message = new MimeMessage( null, is );

			   	try {

			   		try {
			   			ret = message.getHeader( "Message-Id" )[0];
			   		} catch( Exception e ) {
			   			ret = message.getMessageID();
			   		}
			   	} catch( Exception e ) {
			   	}
			}

		} catch( Exception e ) {

		}

		return ret;
	}

	/**
	 * 返信先情報取得(References)
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws MessagingException
	 */
	protected String getReferences( final MailDataDto mdDto ) {

		String ret = null;

		try {

			String headFilePath =
	    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
	    		File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				mdDto.getCompanyCd() +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				mdDto.getMpaNo() +
				File.separator +
				mdDto.getMpfNo() +
				File.separator +
				mdDto.getStorageFolderName() +
	    		File.separator +
	    		mdDto.getMdNo() +
	    		File.separator +
	    		"header_" + mdDto.getMdNo() + ".txt";

			if( true == GrFile.isExistFile( headFilePath ) ) {
				FileInputStream is = new FileInputStream( headFilePath );
				MimeMessage message = new MimeMessage( null, is );

		   		try {
		   			ret = message.getHeader( "References" )[0];
		   		} catch( Exception e ) {
		   			ret = "";
		   		}
			}

		} catch( Exception e ) {

		}

		return ret;
	}
	
	/**
	 * 本文部をtxtファイルに出力
	 * (text/plain)
	 * @param message
	 */
	protected void outputSsmBodyText( final SaveSendMailDto ssmDto, final String body )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		String bodyTxtFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			ssmDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			ssmDto.getMpaNo() +
    		File.separator +
    		HmConst.SAVE_MAIL_FOLDER_NAME +
    		File.separator +
    		ssmDto.getSsmNo() +
    		File.separator +
    		ssmDto.getSsmNo() + ".txt";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyTxtFilePath ), "utf-8" );

	    fw.write( body );
		fw.close();
	}

	/**
	 * htmlファイルを出力
	 * (text/html)
	 * @param message
	 */
	protected void outputSsmHtml( final SaveSendMailDto ssmDto, final String body )
	throws UnsupportedEncodingException, FileNotFoundException, IOException {

		String bodyHtmlFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			ssmDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			ssmDto.getMpaNo() +
    		File.separator +
    		HmConst.SAVE_MAIL_FOLDER_NAME +
    		File.separator +
    		ssmDto.getSsmNo() +
    		File.separator +
    		ssmDto.getSsmNo() + ".html";

		Writer fw = new OutputStreamWriter( new FileOutputStream( bodyHtmlFilePath ), "utf-8" );

		String writeBody =
			"<html>\n" +
			"<head>\n" +
			"<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\"/>\n" +
			"</head>\n" +
			"<body>" +
			body +
			"</body>" +
			"</html>";

	    fw.write( writeBody );
		fw.close();
	}

/*----------------------------------------------*/
/* mpt添付ファイル								*/
/*----------------------------------------------*/
	/**
	 * 添付用ファイルフォルダを削除する
	 * @throws IOException
	 */
	public void delMptFile( final HansokuUserDto loginUserDto, final Integer mptNo ) throws IOException {

		// 添付用ファイルフォルダ
		String mptFileDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			loginUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.MPT_FOLDER_NAME +
			File.separator +
			mptNo;

		GrFile.del(mptFileDir);
	}

	/**
	 * メールテンプレ添付ファイルテンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delMptFileTmpDir( final HansokuUserDto haUserDto ) throws IOException {

		// メールテンプレ添付ファイルテンポラリフォルダ
		String mptTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			haUserDto.getCompanyCd() +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			haUserDto.getHaUserDataDir() +
			File.separator +
			HmConst.MPT_TEMP_FOLDER_NAME;
		GrFile.del(mptTmpDir);
	}

	/**
	 * テンポラリフォルダから添付用ファイル格納フォルダに添付用ファイルをコピーする
	 *
	 * @throws IOException,SRuntimeExceptionhaUserDto
	 */
	public void copyMptFile
	( final List<String> attachFileNameItems, final Hashtable<String, Integer> attachFileNameHt,
			final HansokuUserDto haUserDto, final Integer srcMptNo, final Integer destMptNo ) throws IOException {

		// メールテンプレ添付ファイルフォルダが存在しなければ作成する
		String mptAttachDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +	// company
			haUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +		// mail
			HmConst.MPT_FOLDER_NAME +
			File.separator;
//		GrFile.delUnderDirectory( mptAttachDir + File.separator + srcMptNo, HmConst.MAIL_HTML_IMG_FOLDER_NAME );
		GrFile.makeDirectory(mptAttachDir + File.separator + destMptNo);

		for( String fileName : attachFileNameItems ) {

			String filePath = this.getAttachFilePath( attachFileNameHt, fileName, haUserDto, HmConst.MPT_TEMP_FOLDER_NAME );
			if( null == filePath ) {
				continue;
			}

			// コピー先（メールテンプレ添付ファイルフォルダ）
			String mptAttach =
				mptAttachDir + File.separator + destMptNo + File.separator + URLEncoder.encode( fileName, "utf-8" );

			// コピー
			GrFile.copyFile(filePath, mptAttach);
		}
	}

/*----------------------------------------------*/
/* smd添付ファイル								*/
/*----------------------------------------------*/
	/**
	 * 送信メール添付ファイルテンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delSmdFileTmpDir( final HansokuUserDto haUserDto ) throws IOException {

		// 送信メール添付ファイルテンポラリフォルダ
		String smdTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			haUserDto.getCompanyCd() +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			haUserDto.getHaUserDataDir() +
			File.separator +
			HmConst.SMD_TEMP_FOLDER_NAME;
		GrFile.del(smdTmpDir);
	}

	/**
	 * 送信メール添付ファイルテンポラリフォルダにファイルをアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadAttachFileTmp( final String haUserTmpDir, final UploadedFile uploadedFile, final String fileName ) throws IOException {

		GrFile.del(haUserTmpDir);
		GrFile.makeDirectory(haUserTmpDir);

		// アップロード先パス（書き込み先）
		String wFilePath = haUserTmpDir + File.separator + fileName;
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
	}
	
	/**
	 * 添付ファイルのパスを取得
	 * @param ht
	 * @param fileName
	 * @param haUserDto
	 * @return
	 */
	protected String getAttachFilePath
	( final Hashtable<String, Integer> ht, final String fileName, final HansokuUserDto haUserDto, final String tempFolderName ) 
	throws UnsupportedEncodingException {
		
		String encodedFileName = URLEncoder.encode( fileName, "utf-8" );

		try {
			Integer idx = ht.get( encodedFileName );

			String attachFilePath =
	    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				haUserDto.getCompanyCd() +
				File.separator +
				HmConst.USER_FOLDER_NAME +
				File.separator +
				haUserDto.getHaUserDataDir() +
				File.separator +
				tempFolderName +
				File.separator +
				idx;
			
			// ファイル名
			String sendFileName = fileName.toString();
			if( true == GrFile.isExistFile( attachFilePath + File.separator + URLEncoder.encode( fileName, "utf-8" ) ) ) {
				sendFileName = URLEncoder.encode( fileName, "utf-8" );
			}

			return attachFilePath + File.separator + sendFileName;
		} catch( Exception ex ) {
			return null;
		}
	}

	/**
	 * Lucene検索
	 * @param indexPath
	 * @param to
	 * @param from
	 * @param subject
	 * @param body
	 * @param date
	 * @param append
	 * @throws Exception
	 */
	public List<Integer> luceneSearch
	( final Integer companyCd, final Integer selMpaNo, final MailProFolderDto mpfDto, final boolean sendFlg, final String queryString ) throws IOException {

		if( null == queryString ) {
    		return new ArrayList<Integer>();
    	}

    	// 検索結果のメール番号リスト
    	List<Integer> mdNoList = new ArrayList<Integer>();

    	String storageFolderName = "";
    	String storageFolderNameIdx = "";
    	if( false == sendFlg ) {
    		storageFolderName = HmConst.RECV_MAIL_FOLDER_NAME;
    		storageFolderNameIdx = mpfDto.getMpfStorageRecvName() == null ? HmConst.RECV_MAIL_FOLDER_NAME :  mpfDto.getMpfStorageRecvName();
    	} else {
    		storageFolderName = HmConst.SEND_MAIL_FOLDER_NAME;
    		storageFolderNameIdx = mpfDto.getMpfStorageSendName() == null ? HmConst.SEND_MAIL_FOLDER_NAME :  mpfDto.getMpfStorageSendName();
    	}
		String targetFolderName = "";
		int idx = 1;
		if( storageFolderName.length() < storageFolderNameIdx.length() ) {
			idx = Integer.parseInt( storageFolderNameIdx.substring( storageFolderName.length() ) );
		}
		while( 1 <= idx ) {
			if( 1 < idx ) {
				targetFolderName = storageFolderName + idx;
			} else {
				targetFolderName = storageFolderName;
			}

			// Lucene情報格納ディレクトリルート
			String indexPath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator  +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyCd +
				File.separator +
				HmConst.MAIL_FOLDER_NAME +
				File.separator  +
				selMpaNo +
	    		File.separator +
	    		mpfDto.getMpfNo() +
	    		File.separator +
	    		targetFolderName +
	    		File.separator +
	    		HmConst.LUCENE_ROOT +
	    		File.separator +
	    		HmConst.LUCENE_INDEX_FOLDER;

	    	// IndexSearcher
	    	IndexSearcher searcher = null;
		    try {
				// IndexSearcherオブジェクトの生成
			    searcher = new IndexSearcher( indexPath );
		    	// 日本語アナライザの生成
				Analyzer analyzer = new HmMailLuceneAnalyzer( 1, 1 );

		    	QueryParser qp = new QueryParser( null, analyzer );
		    	Query query = qp.parse(queryString);
		        // 全文検索
		    	TopDocs td = searcher.search( query, 1 );
		    	if( 0 == td.totalHits ) {
		    		continue;
		    	}
		    	td = searcher.search( query, td.totalHits );
				for(int i=0 ;i < td.totalHits; i++) {
					// ドキュメントからコードを取得
					Document doc = searcher.doc( td.scoreDocs[i].doc ) ;
					String cd = doc.get( "filename" );
					// コードリストに追加
					mdNoList.add( new Integer(cd) );
				}

		    } catch( Exception e ) {
		    	continue;
		    } finally {
		    	idx--;
		    	if( null != searcher ) {
		    		searcher.close();
		    	}
		    }
		}

		return mdNoList;
	}

	/**
	 * メールデータ取得SQL
	 * 状態に関する条件部分
	 * @param mpsNo
	 * @param mpsNoStatEnd
	 * @param smdFlg
	 * @return
	 *
	 * " AND rmd.mps_no = " + Integer.valueOf( page.mpsNo );
	 * " AND ( rmd.mps_no is null or rmd.mps_no != " + mpsNo + ") ";
	 */
	public String getSelectSQLMpsNoCondition( final String mpsNo, final Integer mpsNoStatEnd, final boolean smdFlg ) {

		String ret = "";

		if( null != mpsNo
				&& true == GrStr.isMatchRegularExpression( mpsNo, "^[0-9]+$" ) ) {

			if( true == smdFlg ) {
				ret = " AND smd.mps_no = " + Integer.valueOf( mpsNo );
			} else {
				ret = " AND rmd.mps_no = " + Integer.valueOf( mpsNo );
			}

		} else if( null != mpsNo
				&& false == GrStr.isMatchRegularExpression( mpsNo, "^[0-9]+$" ) ) {

			// no operation

		} else if( null == mpsNo ) {

			if( true == smdFlg ) {
				ret = " AND ( smd.mps_no is null or smd.mps_no != " + mpsNoStatEnd + ") ";
			} else {
				ret = " AND ( rmd.mps_no is null or rmd.mps_no != " + mpsNoStatEnd + ") ";
			}
		}

		return ret;
	}

	/**
	 * メールテンプレ情報取得
	 * @param companyCd
	 * @param mptNo
	 * @return
	 */
	public MailProTemplateDto selectMpt( final Integer companyCd, final Integer mptNo ) {

		return this.mailProTemplateDao.selectById( companyCd, mptNo );
	}

	/**
	 * メール下書きデータ全件数取得
	 * @return
	 */
	public int selectDraftCnt( final Integer companyCd, final Integer mpaNo ) {

		return this.saveSendMailDao.selectDraftCntByMpaNo( companyCd, mpaNo );
	}

	/**
	 * 一覧表示項目設定取得
	 * @param page
	 * @return
	 */
	public MailProDispSettingsDto selectMailProDispSettings( final Integer companyCd, final String haUserId ) {

		return this.mailProDispSettingsDao.selectById( companyCd, haUserId );
	}

	/**
	 * 署名一覧取得
	 * @param
	 * @return
	 */
	public List<SendMailSignatureDto> selectSignature( final Integer companyCd ) {

		return this.sendMailSignatureDao.selectAllOnCompany( companyCd );
	}
	
	/**
	 * 未送信メールデータ登録
	 */
	protected SaveSendMailDto insSsm( final Integer companyCd, final String haUserId,
			final Timestamp smdSendDate, final String smdSubject,
			final Integer mpaNo, final boolean ssmAppendFlg,
			final String mtToAddress, final boolean selfSendFlg, final int maxSsMNo,
			final String signature, final boolean reFlg, final boolean smdFlg, final boolean reMailStatusChangeFlg,
			final Integer mdNo, final String smdTxtFormat) {

		SaveSendMailDto ssmDto = new SaveSendMailDto();

		ssmDto.setSsmNo( maxSsMNo );
		ssmDto.setCompanyCd( companyCd );
		if( null != smdSubject ) {
			if( 950 <= smdSubject.length() ) {
				ssmDto.setSsmSubject( smdSubject.substring( 0, 950 ) + "..." );
	    	} else {
	    		ssmDto.setSsmSubject( smdSubject );
	    	}
		}
		ssmDto.setMpaNo( mpaNo );
		ssmDto.setSsmAppendFlg( ssmAppendFlg );
		ssmDto.setSelfSendFlg( selfSendFlg );
		ssmDto.setSsmSignature( signature );
		ssmDto.setReFlg( reFlg );
		ssmDto.setSmdFlg( smdFlg );
		ssmDto.setReMailStatusChangeFlg( reMailStatusChangeFlg );
		ssmDto.setReMdNo( reFlg == true ? mdNo : null);
		ssmDto.setSsmMailFormat( smdTxtFormat );
		ssmDto.setRegUser( haUserId );
		ssmDto.setRegDate( GrDate.getSysTimestamp() );
		ssmDto.setUpdUser( haUserId );
		ssmDto.setTimestamp( GrDate.getSysTimestamp() );
		// 登録
		this.saveSendMailDao.insert( ssmDto );
		
		return ssmDto;
	}
	
	/**
	 * 対象のアドレスが顧客データとして登録されているかどうか
	 * @return
	 */
	public boolean isRealizeKokyakuData( Integer companyCd, String mailAddress ) {
		
		KokyakuDto kokyakuDto = 
			this.kokyakuDao.selByMailAddress( companyCd, mailAddress );
		
		if( null != kokyakuDto ) {
			return true;
		} else {
			return false;
		}
	}
	
}
