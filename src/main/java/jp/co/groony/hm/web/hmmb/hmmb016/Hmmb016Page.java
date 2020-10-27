/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.hm.logic.HmMailDataIOLogic;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.logic.HmMailProDivideLogic;
import jp.co.groony.hm.logic.HmMailProFolderLogic;
import jp.co.groony.hm.logic.HmMailProStatLogic;
import jp.co.groony.hm.logic.HmMailTemplateDataIOLogic;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDto;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.mail.MailUtility;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメール - モバイル親Page
 * @author shimajiri;2010/08/31
 *
 */
public class Hmmb016Page extends HmmbPage{
	
	/**
	 * アドレス追加先：To
	 */
	public static final String ADDRESS_TO = "To";
	/**
	 * アドレス追加先：Cc
	 */
	public static final String ADDRESS_CC = "Cc";
	/**
	 * アドレス追加先：Bcc
	 */
	public static final String ADDRESS_BCC = "Bcc";
	
	/**
	 * 検索条件[状態]の項目値
	 */
	public static final String STAT_ALL_VALUE = "all";
	/**
	 * 検索条件[状態]の項目ラベル
	 */
	public static final String STAT_ALL_LABEL = "【全て表示】";
	
	/**
	 * @author shimajiri:2011/02/02
	 */
	@SubapplicationScope
	public String mpaName;
	
	/**
	 * メール番号
	 * (一覧画面から受け取る)
	 */
	@SubapplicationScope
	public Integer mdNo;

	/**
	 * アカウントNo
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public Integer selMpaNo;

	/**
	 * フォルダNo
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public Integer selMpfNo;

	/**
	 * メールNo
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public Integer mailNo;
	
	/**
	 * ジョイントメール一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType01602;
	
	/**
	 * ジョイントメール状況共通ロジック
	 */
	public transient HmMailProStatLogic hmMailProStatLogic;
	
	/**
	 * ジョイントメールフォルダ共通ロジック
	 */
	public transient HmMailProFolderLogic hmMailProFolderLogic;
	
	/**
	 * ジョイントメール振り分けルール共通ロジック
	 */
	public transient HmMailProDivideLogic hmMailProDivideLogic;
	
	/**
	 * 販促ユーザ共通ロジック
	 */
	public transient HmHansokuUserLogic hmHansokuUserLogic;
	
	/**
	 * メールデータ移行処理共通ロジック
	 */
	public transient HmMailDataIOLogic hmMailDataIOLogic;
	
	/**
	 * メールテンプレートデータ移行処理共通ロジック
	 */
	public transient HmMailTemplateDataIOLogic hmMailTemplateDataIOLogic;
	
	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;

	/**
	 * 送信データフラグ
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public boolean smdFlg;
	
	/**
	 * 更新対象メール情報
	 */
	@SubapplicationScope
	public MailDataDto mdDto;

	/**
	 * フォルダ番号
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String mpfNoInput;

	/**
	 * 状況番号
	 */
	@SubapplicationScope
	public String mpsNoInput;

	/**
	 * コメント
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String commentInput;
	
	/**
	 * 緊急有無
	 */
	@SubapplicationScope
	public boolean emgFlgInput;

	/**
	 * 開封状況
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String readedStsInput;
	
	/**
	 * メール情報更新日付
	 */
	@PageScope
	public String mailDataUpdDate;

	/**
	 * 販促ユーザ(担当者)ID
	 */
	@SubapplicationScope
	public String haUserIdInput;
	/**
	 * 最終更新者
	 */
	@SubapplicationScope
	public String dispUpdUser;
	
	/**
	 * 最終更新日時
	 */
	@SubapplicationScope
	public String dispUpdDate;
	/**
	 * 日時
	 */
	@SubapplicationScope
	public String mdDateDisp;
	
	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subjectDisp;
	
	/**
	 * 宛先(TO)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String toInfoDisp;
	
	/**
	 * 宛先(CC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String ccInfoDisp;
	
	/**
	 * 宛先(BCC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String bccInfoDisp;
	
	/**
	 * 差出人名
	 */
	@SubapplicationScope
	public String fromNameDisp;

	/**
	 * 差出人アドレス
	 */
	@SubapplicationScope
	public String fromAddressDisp;
	/**
	 * 本文(表示用)
	 */
	@SubapplicationScope
	public String bodyDisp;
	/**
	 * 本文(元の文字列)
	 */
	@SubapplicationScope
	public String body;
	/**
	 * アドレス帳登録許可フラグ
	 */
	@PageScope
	public boolean validateAddFlg;
	/**
	 * 本文部のコンテンツタイプ
	 */
	@SubapplicationScope
	public String bodyContentType;
	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String smdTxtFormat;
	
	/**
	 * 添付ファイル名リスト保持セッションキー
	 */
	public static final String ATTACHE_FILE_NAME_SAVE_01600 = "ATTACHE_FILE_NAME_SAVE_01600";
	
	/**
	 * メール一覧画面ID
	 */
	protected static final String HMMB01602_VIEWID = "hmmb01602.html";
	/**
	 * インポート・エクスポートのメール種類(受信)
	 */
	protected static final String RECEIVE_DATA = "1";
	/**
	 * 書式区分（テキスト）
	 */
	protected static final String SMD_SEND_FORMAT_TEXT = "1";
	/**
	 * 書式区分（HTML）
	 */
	protected static final String SMD_SEND_FORMAT_HTML = "2";
	
	/**
	 * ヘッダ情報ファイル パス
	 */
	@SubapplicationScope
	public String headTextPath;
	/**
	 * 本文(text)
	 */
	@SubapplicationScope
	public String bodyText;
	
	/**
	 * 履歴表示対象アドレスリスト
	 * ※送信データの内容表示時のみ使用
	 */
	@SubapplicationScope
	public List<FormListDto> histDispAddressItems;
	
	/**
	 * メール送信に失敗した際のエラーメッセージ番号
	 * 24→00,25で使用
	 */
	@SubapplicationScope
	public String mailSendErrorMsgNo;

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList ) 
	throws IOException {
		
		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );
		
		Integer max = null;
		for( String oldFileName : attachFileNameList ) {
			
			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );
			
			if( -1 < noExtNameOld.indexOf( noExtNameNew ) 
					&& extNew.equals( extOld ) ) {
				
				String numStr = 
					noExtNameOld.substring( noExtNameNew.length() );
				
				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}
				
				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {
					
					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}
		
		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}
	/**
	 * 返信先情報取得
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws MessagingException
	 */
	protected String getReplyToInfo( final Integer mpaNo, final Integer mpfNo, final String storageFolderName, final Integer mailNo ) {
		
		String ret = null;
		
		try {
		
			String headFilePath = 
	    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
	    		File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator + 
				HmConst.MAIL_FOLDER_NAME +
				File.separator +
				mpaNo +
				File.separator +
				mpfNo +
				File.separator +
				storageFolderName +
	    		File.separator +
	    		mailNo +
	    		File.separator +
	    		"header_" + mailNo + ".txt";
			
			if( true == GrFile.isExistFile( headFilePath ) ) {
				FileInputStream is = new FileInputStream( headFilePath );
				MimeMessage message = new MimeMessage( null, is );
			   	// 返信先情報
			   	InternetAddress addrReplyTo = null;
			   	String replyToAdd = null;
			   	String replyToName = null;
			   	
			   	try {
			   		
			   		try {
			   			addrReplyTo = (InternetAddress)message.getReplyTo()[0];
			   			replyToAdd = addrReplyTo.getAddress().replace( "\"", "" );
			   		} catch( Exception e ) {
			   			
			   		}
			   		
			   		String[] reply = message.getHeader( "Reply-To" );
			   		if( 0 <= reply[0].toLowerCase().indexOf( "=?iso-2022-jp?b?" ) ) {
			   			
			   			if( true == GrStr.isBlank( replyToAdd ) ) {
			   				replyToAdd = MailUtility.getAddressFromHeader( reply[0] );
				   		}
			   			replyToName =  GrStr.convForSomeEncode( MailUtility.jisToXWindowsIso2022Jp( reply[0] ) );
			   		} else {
			   			if( false == GrStr.isBlank( addrReplyTo.getPersonal() ) ) {
			   				replyToName = GrStr.convForSomeEncode( addrReplyTo.getPersonal() );
			   			} else if( false == GrStr.isBlank( replyToAdd ) ) {
			   				replyToName = replyToAdd;
			   			}
			   		}
			   	} catch( Exception e ) {
			   	}
			   	if( false == GrStr.isBlank( replyToName ) && false == GrStr.isBlank( replyToAdd ) ) {
			   		if( false == replyToName.equals( replyToAdd ) ) {
			   			ret = replyToName + "<" + replyToAdd + ">;";
			   		} else {
			   			ret = replyToAdd + ";";
			   		}
			   	} else if( true == GrStr.isBlank( replyToName ) && false == GrStr.isBlank( replyToAdd ) ) {
			   		ret = replyToAdd + ";";
			   	} else {
			   		ret = null;
			   	}
			}
		} catch( Exception e ) {
			
		}
		
		return ret;
	}
	
	/**
	 * 編集画面への遷移
	 * @return
	 */
	public Class doHmmb01604() {
		
		return Hmmb01604Page.class;
	}

}
