/**
 * @author shimajiri;2010/09/08
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProTemplateDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.dto.SendMailSignatureDto;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ジョイントメール - モバイル送信画面
 * @author shimajiri;2010/09/08
 *
 */
public class Hmmb01604Page extends Hmmb016Page {

	/*----------------------------------------------*/
	/* 画面表示用項目								*/
	/*----------------------------------------------*/
	/**
	 * 送信先
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtToAddress;

	/**
	 * Cc
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtCcAddress;

	/**
	 * 自分のアドレスをCcに追加フラグ
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public boolean selfSendFlg;

	/**
	 * Bcc
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String mtBccAddress;

	/**
	 * 件名
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	@Required(target="doHmmb01604Send")
	public String subject;

	/**
	 * 本文
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String smdBodyText;
	
	/**
	 * 署名
	 * @author shimajiri;2010/09/08
	 */
	@SubapplicationScope
	public String signatureText;
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 
	 * @author shimajiri;2010/09/08
	 */
	public String smdTxtFormat;

	/**
	 * 署名
	 * @author shimajiri;2010/09/08
	 */
	public String selSignature;

	/**
	 * 署名りすと
	 * @author shimajiri;2010/09/08
	 */
	public List selSignatureItems;
	
	/**
	 * 返信フラグ
	 */
	@SubapplicationScope
	public boolean reFlg;

	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	@SubapplicationScope
	public boolean reMailStatusChangeFlg;
	/**
	 * メールテンプレートDTO
	 * ※テンプレ参照画面で設定する
	 */
	@SubapplicationScope
	public MailProTemplateDto refMptDto;
	
	/**
	 * メールテンプレート番号
	 */
	@SubapplicationScope
	public Integer refMptNo;
	
	/**
	 * メールテンプレート番号
	 * 選択画面から受け取る
	 */
	@PageScope
	public Integer selMptNo;
	
	/**
	 * 転送フラグ
	 */
	@SubapplicationScope
	public boolean fwFlg;
	
	/**
	 * 送信者のアプリNO
	 * 内容表示画面で設定される
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;
	
	/**
	 * 下書きメールアプリ番号
	 */
	@SubapplicationScope
	public Integer ssmMpaNo;
	
	/**
	 * 下書きメール番号
	 */
	@SubapplicationScope
	public Integer ssmNo;
	
	/**
	 * 下書きメールの署名ファイル有無
	 */
	@SubapplicationScope
	public boolean saveAppendFlg;
	
	/**
	 * 件名（01600からの遷移時のみ取得）
	 */
	@RedirectScope
	public String subjectReFw;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;
	
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;
	
	/**
	 * 開封確認要求フラグ
	 */
	@SubapplicationScope
	public boolean confirmOpenFlg;
	
	/**
	 * 選択する宛先の種別
	 * TO・CC・BCCのいずれかを表す。
	 * ※Hmmb01604AddPageとの間で受け渡す。
	 */
	@RedirectScope
	public String insAdd;
	
	/**
	 * 初期ページフラグ
	 * ※Hmmb01604Pageとの間で受け渡す。
	 */
	@RedirectScope
	public boolean initPageFlgHmmb01604Add;
	
	/**
	 * 返信メールを示すフラグ
	 */
	@SubapplicationScope
	public boolean reMailFlg;
	
	/**
	 * 未送信メールの編集を示すフラグ
	 */
	@SubapplicationScope
	public boolean saveSendMailFlg;
	
	/**
	 * メール内容表示画面(01603)にて、
	 * メール本文内のメールアドレスクリック時の遷移時に受け取る。
	 * 宛先として設定したら、すぐ揮発させる為Scopeは未指定。
	 */
	public String targetAddress;
	
	/**
	 * メール一覧画面上での選択されたメールインデックス
	 */
	@SubapplicationScope
	public int dispMailIndex;
	
	/**
	 * メール一覧画面上で表示される一覧件数(全ページ分)
	 */
	@SubapplicationScope
	public int hmmb01602AllDataCnt;
	
	/**
	 * 01602(メール一覧)ページ番号
	 */
	@SubapplicationScope
	public int pageNumHmmb01602;

	/**
	 * 01602(メール一覧)ページ番号表示限度数
	 */
	@SubapplicationScope
	public String pageLimHmmb01602;
	
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/09/02
	 */
	public transient Hmmb01604Logic hmmb01604Logic;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/09/08
	 * @return
	 */
	public Class initialize() throws IOException{
		if( ( 0 <= this.previousViewId.indexOf( "hmmb01604Add" ) 
				|| 0 <= this.previousViewId.indexOf( "hmmb01604Send" )
				|| 0 > this.previousViewId.indexOf( "hmmb016" ) ) 
				&& null == this.mailNo && null == this.ssmNo ) {
			
			// アドレス選択画面・送信内容確認画面・その他別アプリからの戻り遷移時は初期処理を行わない。
			
		} else if( null == this.mailNo && null == this.ssmNo ) {
			
			// 送信メール内容初期化
			this.clearSendMailInfo();
			
		} else if( null != this.ssmNo ){

			// 送信メール内容初期化
			this.clearSendMailInfo();
			// 未送信メールの編集を示すフラグ
			this.saveSendMailFlg = true;
			// 未送信メール編集時の初期設定
			this.initSendMailInfo( true );
			
		} else if( null != this.mailNo ){

			// 送信メール内容初期化
			this.clearSendMailInfo();
			// 返信メール編集時の初期設定
			// 返信メールを示すフラグ
			this.reMailFlg = true;
			this.initSendMailInfo( false );
			
		}
		
		// 送信先情報設定
//		this.initSettingToInfo();

		return null;
	}
	
	/**
	 * 新規メールに対して初期値を設定する際の処理
	 * (返信メール作成時・未送信メール編集時)
	 * @param yetSendFlg：未送信メールの編集を表すフラグ
	 * @throws IOException
	 */
	private void initSendMailInfo( final boolean yetSendFlg ) throws IOException {
		
		if( true == yetSendFlg ){
			this.settingSaveMailInfo();
		} else {
			this.settingReMailInfo();
			this.setSignature();
		}
		
		this.initSendMpaNo = null;
		this.saveAppendFlg = false;
		
		// 書式区分の初期設定
		if( null == this.smdTxtFormat ) {
			this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;	//テキスト
		}
		
		if( false == GrStr.isBlank( this.subjectReFw ) ) {
			this.subject = this.subjectReFw;
		}					
	}
	
	/**
	 * フォルダ一覧画面(01601)またはアドレス帳画面(01605)から遷移した際の初期設定
	 * @throws IOException
	 */
	private void clearSendMailInfo() throws IOException {
		
		// 新規メール作成
		this.mtToAddress = this.targetAddress == null ? null : this.targetAddress ;
		this.mtCcAddress = null;
		this.mtBccAddress = null;
		this.subject = null;
		this.smdBodyText = null;
		this.signatureText = null;
		this.reMailFlg = false;
		this.saveSendMailFlg = false;
		
		// 署名設定
		this.setSignature();
	}

//	/**
//	 * 送信先情報設定
//	 */
//	private void initSettingToInfo() {
//		
//		// アドレス
//		if(true == GrStr.isBlank( this.insAdd )){
//			return;
//		}
//		// 追加
//		if( true == ADDRESS_TO.equals(this.insAdd) && false == GrStr.isBlank( this.mailAddress ) ) {
//			// To
//			this.mtToAddress = (GrStr.isBlank(this.mtToAddress) == false ? this.mtToAddress : "" ) + this.mailAddress + ";";
//		}else if( true == ADDRESS_CC.equals(this.insAdd) && false == GrStr.isBlank( this.mailAddress ) ) {
//			// Cc
//			this.mtCcAddress = (GrStr.isBlank(this.mtCcAddress) == false ? this.mtCcAddress : "" ) + this.mailAddress + ";";
//		}else if( true == ADDRESS_BCC.equals(this.insAdd) && false == GrStr.isBlank( this.mailAddress ) ) {
//			// Bcc
//			this.mtBccAddress = (GrStr.isBlank(this.mtBccAddress) == false ? this.mtBccAddress : "" ) + this.mailAddress + ";";
//		}
//	}
	
	/**
	 * 描画前処理
	 * @author shimajiri;2010/09/08
	 * @return
	 */
	public Class prerender() throws IOException{
		if( null != this.refMptDto ) {
			this.setMptInfo();
		}
		
		this.selSignatureItems = 
			this.hmmb01604Logic.selectSignatureFormList( this.hansokuUserDto.getCompanyCd() );
		return null;
	}

	/**
	 * 署名設定
	 *
	 */
	private void setSignature() {
		
		if( null == this.selMpaNo ) {
			return;
		}
		SendMailSignatureDto smsDto = 
			this.hmmb01604Logic.setSignature( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		
		if( null == smsDto ) {
			this.signature = null;
		} else {
			this.signature = smsDto.getSmsText();
			
			if( true == GrStr.isBlank( this.selSignature ) ) {
				this.selSignature = smsDto.getSmsNo().toString();
			}
		}
		
		this.signatureText = this.signature;
		if( false == GrStr.isBlank( this.signature ) ) {
			String sigStr = this.signature.replace( "<", "&lt;"  );
			sigStr = sigStr.replace( ">", "&gt;" );
			sigStr = sigStr.replace( "\r\n", "<br/>" );
		}
	}
	
	/**
	 * テンプレート挿入処理
	 *
	 */
	private void setMptInfo() throws IOException {
		
		// 件名
		this.subject = GrStr.isBlank( this.refMptDto.getMptTitle() ) == true ? "" : this.refMptDto.getMptTitle();
		// 本文
		this.smdText = GrStr.isBlank( this.refMptDto.getMptText() ) == true ? "" : this.refMptDto.getMptText();
		
		// メール形式毎の設定
		this.smdTxtFormat = this.refMptDto.getMptMailFormat();
		// テキストの画面表示
		if( true == HmConst.SMG_SEND_FORMAT_TEXT.equals( this.smdTxtFormat) ) {
			if( false == this.refMptDto.isSaveAlreadyInputBody() ) {
				this.smdBodyText = this.smdText;
			} else {
				String body = true == GrStr.isBlank( this.smdBodyText ) ? "" : this.smdBodyText;
				this.smdBodyText = this.smdText + "\r\n\r\n" + body;
			}
		}
		
		this.refMptDto = null;
	}
	
	/**
	 * メール保存
	 * @return
	 */
	public Class doSaveMail() throws IOException {
		
		this.hmmb01604Logic.saveMail( this, this.hansokuUserDto );
		
		List<Object> olist = new ArrayList<Object>();
		olist.add(1);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
		
		if( null != this.ssmNo ) {
			return Hmmb01602Page.class;
		} else {
			return Hmmb01601Page.class;
		}
	}
	
	/**
	 * 内容取得（返信用）
	 * @author shimajiri;2010/09/08
	 * @return
	 * @throws IOException
	 */
	public String settingReMailInfo() throws IOException {
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmmb01604Logic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
			this.getMailInfo();
		}

		// 返信先情報設定
		String replyToInfo = 
			this.getReplyToInfo( this.mdDto.getMpaNo(), this.mdDto.getMpfNo(), this.mdDto.getStorageFolderName(), this.mailNo );
		if( false == GrStr.isBlank( replyToInfo ) ) {
			this.mtToAddress = replyToInfo;
		} else {
			if( true == GrStr.isBlank( this.fromNameDisp ) ) {
				this.mtToAddress = 	this.fromAddressDisp + ";";
				this.fromNameDisp = "";
			} else {
				this.mtToAddress = 
					this.fromNameDisp + "<" + this.fromAddressDisp + ">;";
			}
		}
		
		final String subjectDispTemp = GrStr.unSanitizing( this.subjectDisp );
		
		this.subject = "Re: " + subjectDispTemp;
		
		String bodyTemp =
			"-----Original Message-----" + "\r\n" +
			"From：" + this.fromNameDisp + "【" + this.fromAddressDisp + "】" + "\r\n" +
			"Date：" + this.mdDateDisp + "\r\n" +
			"Subject：" + subjectDispTemp + "\r\n\r\n" +
//				"To：" + this.toInfoDisp + "\r\n" +
//				"Cc：" + this.ccInfoDisp + "\r\n\r\n" +
			( this.bodyText == null ? "" : this.bodyText );
		
		String[] strs = bodyTemp.split("\r\n");
		String body = "";
		for( String str : strs ) {
			body += str.replace( str, "> " + str + "\r\n");
		}
		this.bodyText = GrStr.isBlank( this.bodyText ) == true ? "" : this.bodyText;
		this.smdBodyText = GrStr.unSanitizing( body );
		
		this.fwFlg = false;
		this.reFlg = true;
		
		if( null == this.mdDto ) {
			this.mdDto = this.hmmb01604Logic.getMailData( this, this.hansokuUserDto.getCompanyCd() );
			if( null == this.mdDto ) {
				return null;
			}
		}
		// 09/12/23 ootsubo 返信時のメール形式の初期値はtextとする。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;
		this.smdFlg = false;
		return null;
	}
	/**
	 * 内容取得（未送信用）
	 * @author shimajiri;2010/11/23
	 * @return
	 * @throws IOException
	 */
	public String settingSaveMailInfo() throws IOException {
		
		SaveSendMailDto ssmDto = 
			this.hmmb01604Logic.getSaveSendMail( this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.ssmNo );
		
	   	// メール情報格納ディレクトリパス
    	String saveMailDir = 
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
    		ssmDto.getSsmNo();
		// メール情報格納xmlファイルからメール情報を取得
    	if( false == GrFile.isExistFile( saveMailDir + File.separator + ssmDto.getSsmNo() + ".xml" ) ) {
    		throw new SRuntimeException( "Iapp1168" );
    	}
		MailInfoDto miDto = 
			(MailInfoDto)GrFile.deserialize( saveMailDir + File.separator + ssmDto.getSsmNo() + ".xml" );
		
		// 送信画面に渡す情報設定
		this.ssmMpaNo = ssmDto.getMpaNo();
		this.ssmNo = ssmDto.getSsmNo();
		this.saveAppendFlg = ssmDto.isSsmAppendFlg();
		this.mtToAddress = miDto.getSaveMailTo();
		this.mtCcAddress = miDto.getSaveMailCc();
		this.mtBccAddress = miDto.getSaveMailBcc();
		this.subject = ssmDto.getSsmSubject();

		// 本文内容取得
		String bodyTextFilePath = saveMailDir + File.separator + ssmDto.getSsmNo() + ".txt";
		boolean isTextFile = GrFile.isExistFile( bodyTextFilePath );
		if( true == isTextFile ) {
			this.smdBodyText = GrFile.getTextFile( bodyTextFilePath, "utf-8" );
			this.signatureText = ssmDto.getSsmSignature();
		}
		if( false == isTextFile ) {
			this.smdBodyText = miDto.getBody();
			this.signatureText = ssmDto.getSsmSignature();
		}
		
		this.selfSendFlg = ssmDto.isSelfSendFlg();
		this.reFlg = ssmDto.isReFlg();
		this.smdFlg = ssmDto.isSmdFlg();
		this.reMailStatusChangeFlg = ssmDto.isReMailStatusChangeFlg();
		this.mdNo = ssmDto.getReMdNo();
		this.smdTxtFormat = ssmDto.getSsmMailFormat();
		
		// 未送信メール編集時に不要なフラグは降ろす。
		this.fwFlg = false;
		this.reFlg = false;
		this.smdFlg = false;
		
		// モバイルでのメール送信形式はtext形式固定。
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;
		
		return null;
	}
	/**
	 * メール情報セット
	 * @author shimajiri;2010/09/09
	 * @throws IOException
	 */
	public void getMailInfo() throws IOException{
		// 更新時の排他制御の為にhiddenでtimestampを保持
		this.mailDataUpdDate = this.mdDto.getTimestamp().toString();
		
		// 画面入力項目にデータを渡す
		if( null != mdDto.getMpsNo() ) {
			this.mpsNoInput = this.mdDto.getMpsNo().toString();
		} else {
			this.mpsNoInput = null;
		}
		if( null != mdDto.getHaUserId() ) {
			this.haUserIdInput = this.mdDto.getHaUserId();
		} else {
			this.haUserIdInput = this.hansokuUserDto.getHaUserId();
		}
		this.emgFlgInput = this.mdDto.isEmgFlg();
		if( null != this.mdDto.getComment() ) {
			this.commentInput = this.mdDto.getComment();
		} else {
			this.commentInput = null;
		}
		if( null != this.mdDto.getMpfNo() ) {
			this.mpfNoInput = this.mdDto.getMpfNo().toString();
		}
		
		// 最終更新者と日時
		this.dispUpdUser = 
			this.hmmb01604Logic.selectHaUserName( 
					this.hansokuUserDto.getCompanyCd(), this.mdDto.getUpdUser() );
		this.dispUpdDate = GrDate.timestampToStr( this.mdDto.getTimestamp(), "yyyy年MM月dd日 HH時mm分ss秒" );
		
    	// メール情報格納ディレクトリパス
    	String mailDir = 
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator + 
    		this.mdDto.getStorageFolderName() + 
    		File.separator + 
    		this.mailNo;
    	
		// メール情報格納xmlファイルからメール情報を取得
		MailInfoDto miDto = null;
		try {
			miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + this.mailNo + ".xml" );
		} catch( Exception e ) {
			
			this.mdDateDisp = this.mdDto.getMdDateStr();					// 日時
			this.subjectDisp = GrStr.sanitizing( this.mdDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) );	// 件名
			this.fromAddressDisp = this.mdDto.getAddress();				// 差出人アド
			this.fromNameDisp = this.mdDto.getName();						// 差出人名
			
			// アドレス帳への登録許可判断
			this.validateAddFlg = 
				this.hmmb01604Logic.validateAddressAuth( this.hansokuUserDto, this.mdDto.getAddress() );
			
			boolean html = GrFile.isExistFile( mailDir + File.separator + this.mailNo + ".html" );
			// 本文部のコンテンツタイプ
			this.bodyContentType = html == false ? HmConst.CONTENT_TYPE_PLAIN : HmConst.CONTENT_TYPE_HTML;
			this.smdTxtFormat = html == false ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML;

		}
		if(miDto != null){
			
			// 本文部のコンテンツタイプ
			this.bodyContentType = miDto.getBodyContentType();
			this.smdTxtFormat = HmConst.CONTENT_TYPE_PLAIN.equals( miDto.getBodyContentType() ) ? SMD_SEND_FORMAT_TEXT : SMD_SEND_FORMAT_HTML;
			
			// 本文内容取得
			this.body = "";
			String bodyTextFilePath = mailDir + File.separator + this.mailNo + ".txt";
			if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
				this.bodyText = GrFile.getTextFile( bodyTextFilePath, "windows-31j" );
				this.body = this.bodyText;
			}else{
				this.bodyText = null;
			}
			
			this.mdDateDisp = 
				miDto.getDate() != null ? miDto.getDate() : "";					// 日時
			this.subjectDisp = 
				miDto.getSubject() != null ? GrStr.sanitizing( miDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) : "";	// 件名
			this.fromAddressDisp = 
				miDto.getSendAddress() != null ? miDto.getSendAddress() : "";	// 差出人アド
			this.fromNameDisp = 
				miDto.getSendName() != null ? miDto.getSendName() : "";			// 差出人名
			if( true == this.fromAddressDisp.equals( this.fromNameDisp ) ) {
				this.fromNameDisp = "";
			}
			// 宛先(TO)情報
			this.toInfoDisp = null;
			if( null != miDto.getToInfoList() ) {
				for( String str : miDto.getToInfoList() ) {
					if( null == this.toInfoDisp ) {
						this.toInfoDisp = str;
					} else {
						this.toInfoDisp += "、" + str;
					}
				}
			}
			this.toInfoDisp = this.toInfoDisp != null ? this.toInfoDisp : ""; 
			// 宛先(CC)情報
			this.ccInfoDisp = null;
			if( null != miDto.getCcInfoList() ) {
				for( String str : miDto.getCcInfoList() ) {
					if( null == this.ccInfoDisp ) {
						this.ccInfoDisp = str;
					} else {
						this.ccInfoDisp += "、" + str;
					}
				}
			}
			this.ccInfoDisp = this.ccInfoDisp != null ? this.ccInfoDisp : ""; 
			// 宛先(BCC)情報
			this.bccInfoDisp = null;
			if( null != miDto.getBccInfoList() ) {
				for( String str : miDto.getBccInfoList() ) {
					if( null == this.bccInfoDisp ) {
						this.bccInfoDisp = str;
					} else {
						this.bccInfoDisp += "、" + str;
					}
				}
			}
			this.bccInfoDisp = this.bccInfoDisp != null ? this.bccInfoDisp : ""; 
			
			// 本文
			if( false == GrFile.isExistFile( bodyTextFilePath ) ) {
				this.body = miDto.getBody();
			}
		}
		
		this.selMpaNo = this.mdDto.getMpaNo();
	}
	
	/**
	 * 送信画面
	 * @author shimajiri;2010/09/08
	 * @return
	 */
	public Class doHmmb01604Send() throws IOException {
		
		// 入力値チェック
		this.hmmb01604Logic.validateInputData( this );
		
		return Hmmb01604SendPage.class;
	}
	
	/**
	 * 各アプリ毎の署名の設定
	 * @return
	 */
	public Class doSelectSignature() {
		
		
		SendMailSignatureDto smsDto = 
			this.hmmb01604Logic.setSelSignature( this.hansokuUserDto.getCompanyCd(), this.selSignature );
		
		this.signature = null;
		if( null != smsDto ) {
			this.signature = smsDto.getSmsText();
		}
		this.signatureText = this.signature;
		
		return null;
	}
	
	/**
	 * 宛先(To)選択画面への遷移
	 * @return
	 */
	public Class doSelectTo() {
		
		this.insAdd = ADDRESS_TO;
		this.initPageFlgHmmb01604Add = true;
		
		return Hmmb01604AddPage.class;
	}
	
	/**
	 * 宛先(Cc)選択画面への遷移
	 * @return
	 */
	public Class doSelectCc() {
		
		this.insAdd = ADDRESS_CC;
		this.initPageFlgHmmb01604Add = true;
		
		return Hmmb01604AddPage.class;
	}
	
	/**
	 * 宛先(Bcc)選択画面への遷移
	 * @return
	 */
	public Class doSelectBcc() {
		
		this.insAdd = ADDRESS_BCC;
		this.initPageFlgHmmb01604Add = true;
		
		return Hmmb01604AddPage.class;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 書式区分で表示変更
	 * @author shimajiri;2010/09/08
	 * @return
	 */
	public String getsmdBodyTextDispStyle(){
		return true == HmConst.SMG_SEND_FORMAT_TEXT.equals( this.smdTxtFormat) ? "" : "display:none";
	}
	
	/*-Link変更-------------------------------------*/
	/**
	 * アカウントメニュー
	 * @author shimajiri;2010/09/10
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01601Href() throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01601.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo;
	}
	
	/**
	 * 内容表示画面へのリンク
	 * @author shimajiri;2010/09/08
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01603Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01603.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&mailNo=" + this.mailNo
		+ "&dispMailIndex=" + this.dispMailIndex
		+ "&hmmb01602AllDataCnt=" + this.hmmb01602AllDataCnt
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;
	}
	
	/**
	 * メール一覧画面へのリンク
	 * @return
	 * @throws IOException
	 */
	public String getGoHmmb01602Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&dispMailIndex=" + this.dispMailIndex
		+ "&hmmb01602AllDataCnt=" + this.hmmb01602AllDataCnt
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;
	}
//	
//	/**
//	 * メインメニュー
//	 * @author shimajiri;2010/09/02
//	 * @return
//	 * @throws IOException
//	 */
//	public String getgoHmmb00001Href()throws IOException{
//
//		return 
//		this.hmCommonLogic.getViewUrl() + 
//		"hmmb/hmmb000/hmmb00001.html"
//		+ this.getUrlDefaultParamHmmb();
//	}
	
	/**
	 * ジョイントメールtop（アカウント切り替え）
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01600Href()throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01600.html"
		+ this.getUrlDefaultParamHmmb();
		
	}

	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
}
